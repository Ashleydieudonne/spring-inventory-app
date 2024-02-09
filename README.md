C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
- 
- Changed the title and header to "Joe's Gaming Store" lines: 14, 27, file: mainscreen.html
- Changed the background color to light blue line: 24, file: mainscreen.html
- Changed 'parts' to 'game tops' line: 29, file: mainscreen.html
- Changed 'products' to 'tables' line: 61, file: mainscreen.html
- Aligned all text to the center lines: 17-20, mainscreen.html

D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.**
- 
- added the about.html file in the templates folder
- created a controller for the about.html file in the controllers folder called AboutPageController
- created a button to go to the about.html file line: 28, file: mainscreen.html
- created a button to go to the mainscreen.html file line: 24, file: about.html

E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
- 
- add five parts and five products to the inventory lines: 42 - 70 & 87 - 97, file: BootStrapData


F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
- 
  •  The “Buy Now” button must be next to the buttons that update and delete products. 
- lines: 58 & 95, file: mainscreen.html
  •  The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
- I created two controllers (BuyPartController & BuyProductController) with all the necessary logic located in the controllers folder
  •  Display a message that indicates the success or failure of a purchase. 
- I created four files: partpurchasefailures.html, partpurchasesuccess.html, productpurchasefailures.html, and productpurchasesuccess.html
that display messages verifying whether a purchase was successful or not

G.  Modify the parts to track maximum and minimum inventory by doing the following:
-
  •  Add additional fields to the part entity for maximum and minimum inventory.
- I add two new variables minInv & maxInv lines: 33-39 Getters & Setters on lines: 95-107, file: Part.java in domain folder
  •  Modify the sample inventory to include the maximum and minimum fields.
- lines: 57-58, 67-68, 77-78, 87-88, 97-98 file: BootStrapData 
  •  Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
- lines: 26-31, file: InhousePartForm.html & lines: 27-32 file: OutsourcedPartForm.html
  •  Rename the file the persistent storage is saved to.
- Renamed the database file in my user directory and renamed it to new-name in line: 6, file: application.properties
  •  Modify the code to enforce that the inventory is between or at the minimum and maximum value.
- I added logic via if statements to enforce that inventory is between max and min values for each part lines: 42-47, file: AddInhousePartController.java
lines: 43-48, file: AddoutsourcedPartController.java and created my own method called invCheck() to achieve this lines: 126, file: Part.java

H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
- 
  •  Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
- I created a method called invCheck() (line: 126, file: Part.java) that checks whether a input value for a parts inventory is between the max and min values. it is set up
so that it causes an error message to pop up if it isn't between the min and max values lines: 43-48, file: AddoutsourcedPartController.java &  lines: 42-47, file: AddInhousePartController.java
  •  Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
- I added the necessary logic to the AddProductController.java file to decrement a parts inventory if it is added to a product(lines:140-149) and increment 
its inventory if it is then removed (lines: 170 - 176).
- I also added the logic in the EnufPartsValidator.java to display an error message if adding a part to a product causes the parts inventory to go below its minimum inventory value lines: 43-50
  •  Display error messages when adding and updating parts if the inventory is greater than the maximum.
- I created a method called invCheck() (line: 126, file: Part.java) that checks whether a input value for a parts inventory is between the max and min values. it is set up
  so that it causes an error message to pop up if it isn't between the min and max values lines: 43-48, file: AddoutsourcedPartController.java &  lines: 42-47, file: AddInhousePartController.java

I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.
-
- You can find the tests I added on lines: 106 - 140 in PartTest Class for my maxInv and minInv fields

J.  Remove the class files for any unused validators in order to clean your code.
-
- I deleted the DeletePartValidator because it had 0 usages 