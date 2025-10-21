#!/usr/bin/env bash

# Exit immediately if a command exits with a non-zero status
set -e

# Treat unset variables as an error when substituting
set -u

function create_databases() {
  database=$1
  password=$2
  user=$3

  echo "Creating database ${database} with user ${user}"

  psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" <<-EOSQL
    CREATE USER $user WITH ENCRYPTED PASSWORD '$password';
    CREATE DATABASE $database;
    GRANT ALL PRIVILEGES ON DATABASE $database TO $user;
EOSQL

  psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$database" <<-EOSQL
    GRANT ALL PRIVILEGES ON SCHEMA public TO $user;
    GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO $user;
    GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO $user;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL PRIVILEGES ON TABLES TO $user;
    ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL PRIVILEGES ON SEQUENCES TO $user;
EOSQL

  echo "Database ${database} created successfully."
}

if [ -n "$POSTGRES_DATABASES" ]; then
  echo "Creating Multiple Databases..."
  for db in $(echo "$POSTGRES_DATABASES" | tr ',' ' '); do
    database=$(echo "$db" | awk -F":" '{print $1}')
    password=$(echo "$db" | awk -F":" '{print $2}')
    user="${database}_user"

    if [[ -z "$password" ]]; then
      password='1115'
      echo "No password provided for database ${database} - using default."
    fi

    create_databases "$database" "$password" "$user"
  done

  echo "All databases created."
fi