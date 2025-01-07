#!/bin/sh

# Function to check if Derby server is ready
check_derby_ready() {
  while ! nc -z localhost 1527; do
    echo "Waiting for Derby to start..."
    sleep 2
  done
}

# Check if the initialization flag file exists
if [ ! -f /app/db_initialized ]; then
    echo "Initializing database..."
    java -Dderby.stream.error.field=java.lang.System.out org.apache.derby.drda.NetworkServerControl start -h 0.0.0.0 &
    check_derby_ready  # Wait for Derby to be ready

    # Run the init.sql script with proper connection URL and credentials
    echo "CONNECT 'jdbc:derby://localhost:1527/${DB_NAME};create=true';" > /app/create_and_init.sql
    echo "CALL SYSCS_UTIL.SYSCS_SET_DATABASE_PROPERTY('derby.user.${DB_USER}', '${DB_PASSWORD}');" >> /app/create_and_init.sql
    echo "CALL SYSCS_UTIL.SYSCS_SET_DATABASE_PROPERTY('derby.connection.requireAuthentication', 'true');" >> /app/create_and_init.sql
    echo "CALL SYSCS_UTIL.SYSCS_SET_DATABASE_PROPERTY('derby.authentication.provider', 'BUILTIN');" >> /app/create_and_init.sql
    echo "CALL SYSCS_UTIL.SYSCS_SET_DATABASE_PROPERTY('derby.database.sqlAuthorization', 'true');" >> /app/create_and_init.sql
    echo "CONNECT 'jdbc:derby://localhost:1527/${DB_NAME};user=${DB_USER};password=${DB_PASSWORD}';" >> /app/create_and_init.sql
    java -cp ${DERBY_LIB}/derbytools.jar org.apache.derby.tools.ij /app/create_and_init.sql

    echo "Database initialized."
    touch /app/db_initialized  # Create a flag file to indicate initialization is done
else
    echo "Database already initialized."
    java -Dderby.stream.error.field=java.lang.System.out org.apache.derby.drda.NetworkServerControl start -h 0.0.0.0
fi

# Keep the server running
tail -f /dev/null
