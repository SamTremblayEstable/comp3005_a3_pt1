
## Demo Video
A demo video can be found [here](https://cmailcarletonca-my.sharepoint.com/:v:/g/personal/samueltremblayestabl_cmail_carleton_ca/Ec2rDKR6oFtPtTc8Z_GbMZMBJnD9am45_TfmP7v-PgZAjA?e=lA4BhJ&nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJTdHJlYW1XZWJBcHAiLCJyZWZlcnJhbFZpZXciOiJTaGFyZURpYWxvZy1MaW5rIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXcifX0%3D)

## Running the app

### DB Setup

You can use ```create.sql``` to create the students table in postgres.

You can then use ```insert.sql``` to populate the students table with dummy data.


### Installation and Configuration


To run the application, you must first download ```comp3005a3-pt1.jar``` and install a compatible JAVA runtime.

Create a file called ```.env``` and put it in the same directory as ```comp3005a3-pt1.jar```

In ```.env```, you must put on the first three lines and in order top-down (see ```example.env```):
1. The url to your database that you initalized earlier.
2. The username for a user with CRUD access to this database.
3. the password for this user.


### Actually Running the App

Once these setup steps are done, run ```comp3005a3-pt1.jar``` from the directory where you put ```.env```  
This can be done with:
```bash
    java -jar comp3005a3-pt1.jar
```

### Commands

The CLI has 5 available commands:
1. ```QUIT```: quit the application.
2. ```GAS``` : get all students : lists out all rows from the students table.
3. ```AS <first_name> <last_name> <email> <enrollment_date>```: add student : inserts a student with the specified values into the students table.
4. ```USE <student_id> <email>``` : update student email : updates the email field of the specified student.
5. ```DS <student_id>``` : deletes the specified student from the students table.

Inputting an invalid command will output a help message describing the available commands, similar to above.

## Dependencies
a compatible JAVA runtime environment and JVM are needed. The following was used:  
```
openjdk 23.0.1 2024-10-15  
OpenJDK Runtime Environment (build 23.0.1+11-39)  
OpenJDK 64-Bit Server VM (build 23.0.1+11-39, mixed mode, sharing)
```
The connection to postgres requires the postgresql jdbc drive.
It should be included in the provided ```comp3005a3-pt1.jar```, but if you have to recompile from source, you can find it  [here](https://jdbc.postgresql.org/download/).
 
If you are getting ```ClassNotFoundException``` for ```org.postgresql.Driver```
Make sure you install the driver's jar, and that it is on your classpath when compiling and running the app.


