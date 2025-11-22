HospitalManagementSystem - Eclipse-ready (Java 17) - MySQL (manual JARs)

Configuration (pre-requisites):
- Java 17 installed
- MySQL server running
- Create database and import SQL file (hospitaldb.sql)
- Add required JARs to lib/ (list below)

Database (default):
- DB name: hospitaldb
- User: root
- Password: root

How to setup:
1. Start MySQL and create database:
   CREATE DATABASE hospitaldb;
2. Import SQL:
   Use MySQL Workbench or: mysql -u root -p hospitaldb < hospitaldb.sql
3. Add JARs (place into lib/ directory):
   - hibernate-core-5.6.15.Final.jar
   - hibernate-commons-annotations-5.1.2.Final.jar (if needed)
   - jakarta.persistence-api-2.2.3.jar or javax.persistence-api
   - mysql-connector-java-8.0.33.jar
   - slf4j-api-1.7.36.jar and slf4j-simple-1.7.36.jar
   - any other transitive dependencies for Hibernate (dom4j, byte-buddy, javassist, antlr, etc.)
   (Easiest: download a Hibernate distribution or use Maven to fetch these, then copy jars into lib/)

4. Import the project in Eclipse:
   File -> Import -> Existing Projects into Workspace -> select this folder

5. Add jars to project's Build Path:
   - Right click project -> Build Path -> Configure Build Path -> Libraries -> Add JARs -> select lib/*.jar

6. Run:
   - Run App.java as Java Application.
   - The CLI menu will appear.

Notes:
- Email notifications are simulated and printed to console.
- Passwords are hashed with SHA-256 + salt.
- If you want me to prepare the lib/ folder with actual jar files, I can list exact download links (you'll need to download them locally and drop into lib/) or I can produce a Maven pom instead.


