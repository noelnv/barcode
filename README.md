# README #

This README would normally document whatever steps are necessary to get your application up and running.

### What is this repository for? ###

This is an Android app which simulates the scanning of barcode values.  When the values are submitted, they are formatted and saved to a MySQL database via JDBC connection.

### How do I get set up? ###

To set up the database:

1. Get Docker (https://www.docker.com/community-edition)
2. Start Docker
3. navigate to repo's db folder and run docker-compose up
4. go to localhost:8080 and login with root/admin
5. find the barcodes database.
6. Import SQL file in repo init_db.sql

To run the app:

1. Get Android Studio
2. Create a new virtual device.
3. Run the app on the virtual device.
4. You can adjust configuration settings, but default should work with the local Docker database instance.

