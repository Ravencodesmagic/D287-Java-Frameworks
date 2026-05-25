<strong>** DO NOT DISTRIBUTE OR PUBLICLY POST SOLUTIONS TO THESE LABS. MAKE ALL FORKS OF THIS REPOSITORY WITH SOLUTION CODE PRIVATE. PLEASE REFER TO THE STUDENT CODE OF CONDUCT AND ETHICAL EXPECTATIONS FOR COLLEGE OF INFORMATION TECHNOLOGY STUDENTS FOR SPECIFICS. ** </strong>

# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS
# Inventory Management Application

Customer: Starlight Custom PC Shop

This application was customized for a computer shop that sells custom computers made from individual computer parts.

Requirement C
File: src/main/resources/templates/mainscreen.html
Lines: 19-20
Changed the shop name on the main screen to Starlight Custom PC Shop.

Requirement D
File: src/main/resources/templates/mainscreen.html
Lines: 20
Added an About link on the main screen.

Requirement D
File: src/main/resources/templates/about.html
Lines: 10-201
Created a custom About page with a heading, company description, and return link.

Requirement D
File: src/main/java/com/example/demo/controllers/AboutController.java
Lines: 1-13
Added a controller that maps the About page to the about template.

Requirement E
File: src/main/java/com/example/demo/bootstrap/BootStrapData.java
Lines: 31-75
Added sample inventory for five parts and five products. The sample data is only created when the database is empty.

Requirement F
File: src/main/resources/templates/mainscreen.html
Lines: 97-101
Added a Buy Now button beside the product update and delete buttons.

Requirement F
File: src/main/java/com/example/demo/controllers/BuyNowController.java
Lines: 1-42
Added logic to reduce product inventory by one and show success or failure messages.

Requirement G
File: src/main/java/com/example/demo/domain/Part.java
Lines: 30-31, 87-104
Added minInv and maxInv fields with getters and setters.

Requirement G
File: src/main/resources/templates/mainscreen.html
Lines: 50-51, 59-60
Added minimum and maximum inventory columns to the parts table.

Requirement G
File: src/main/resources/templates/InhousePartForm.html
Lines: 22-23
Added input fields for minimum and maximum inventory.

Requirement G
File: src/main/resources/templates/OutsourcedPartForm.html
Lines: 23-24
Added input fields for minimum and maximum inventory.

Requirement G
File: src/main/resources/application.properties
Line: 6
Renamed the database storage file to include the course code and student ID.

Requirement H
File: src/main/java/com/example/demo/validators/InventoryValidator.java
Lines: 1-40
Added validation to make sure part inventory stays between the minimum and maximum values.

Requirement H
File: src/main/java/com/example/demo/validators/ValidInventory.java
Lines: 1-16
Change: Added custom validation annotation for inventory validation.

Requirement H
File: src/main/java/com/example/demo/domain/Part.java
Line: 18
Added the inventory validation annotation to the Part class.

Requirement I
File: src/test/java/com/example/demo/domain/PartTest.java
Lines: 159-170
Added unit tests for the minimum and maximum inventory fields.

Requirement J
File: README.md
Lines: 1-end of file
Maintained professional communication throughout the documentation using clear descriptions, proper grammar, consistent formatting, and concise explanations of all code modifications.