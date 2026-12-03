# Local configuration

Copy `.env.example` to `.env` and supply a unique database password, object storage access and secret keys, and a random JWT signing secret of at least 32 bytes. Docker Compose reads this file. Export the same variables in the shell that starts the backend.

The public project includes the database schema. Provision application users privately with a BCrypt password hash and an appropriate role.
