<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS
# Inventory Management Application

Customer: Starlight Custom PC Shop

This application was customized for a computer shop that sells custom computers made from individual computer parts.

Requirement C
File: src/main/resources/templates/mainscreen.html
Changed the shop name on the main screen to Starlight Custom PC Shop.

Requirement D
File: src/main/resources/templates/mainscreen.html
Added an About link on the main screen.

Requirement D
File: src/main/resources/templates/about.html
Created a custom About page with a heading, company description, and return link.

Requirement D
File: src/main/java/com/example/demo/controllers/AboutController.java
Added a controller that maps the About page to the about template.

Requirement E
File: src/main/java/com/example/demo/bootstrap/BootStrapData.java
Added sample inventory for five parts and five products. The sample data is only created when the database is empty.

Requirement F
File: src/main/resources/templates/mainscreen.html
Added a Buy Now button beside the product update and delete buttons.

Requirement F
File: src/main/java/com/example/demo/controllers/BuyNowController.java
Added logic to reduce product inventory by one and show success or failure messages.

Requirement G
File: src/main/java/com/example/demo/domain/Part.java
Added minInv and maxInv fields with getters and setters.

Requirement G
File: src/main/resources/templates/mainscreen.html
Added minimum and maximum inventory columns to the parts table.

Requirement G
File: src/main/resources/templates/InhousePartForm.html
Added input fields for minimum and maximum inventory.

Requirement G
File: src/main/resources/templates/OutsourcedPartForm.html
Added input fields for minimum and maximum inventory.

Requirement G
File: src/main/resources/application.properties
Renamed the database storage file to include the course code and student ID.

Requirement H
File: src/main/java/com/example/demo/validators/InventoryValidator.java
Added validation to make sure part inventory stays between the minimum and maximum values.

Requirement H
File: src/main/java/com/example/demo/domain/Part.java
Added the inventory validation annotation to the Part class.

Requirement I
File: src/test/java/com/example/demo/domain/PartTest.java
Added unit tests for the minimum and maximum inventory fields.
