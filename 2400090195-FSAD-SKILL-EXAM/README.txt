2400090195-FSAD-SKILL-EXAM

Project: Maven Hibernate HQL on Ticket Entity
Package: com.klef.fsad.exam
Database: fsadexam

FILES INCLUDED:
1. Ticket.java        -> Entity class
2. ClientDemo.java    -> Insert and HQL update operations
3. hibernate.cfg.xml  -> Hibernate configuration
4. pom.xml            -> Maven dependencies

HOW TO RUN:
1. Create MySQL database:
   CREATE DATABASE fsadexam;

2. Open hibernate.cfg.xml and verify these credentials:
   username = root
   password = root
   Change them if your MySQL credentials are different.

3. Open terminal inside project folder and run:
   mvn clean compile
   mvn exec:java

WHAT THIS PROJECT DOES:
I.   Inserts a Ticket record using a persistent object.
II.  Updates Ticket name and status based on ID using HQL positional parameters.
III. Fetches and displays the updated record.

SAMPLE HQL USED:
update Ticket set name = ?1, status = ?2 where id = ?3
