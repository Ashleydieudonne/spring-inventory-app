C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.
- Changed the title and header to "Joe's Gaming Store" lines: 14, 27, file: mainscreen.html
- Changed the background color to light blue line: 24, file: mainscreen.html
- Changed 'parts' to 'game tops' line: 29, file: mainscreen.html
- Changed 'products' to 'tables' line: 61, file: mainscreen.html
- Aligned all text to the center lines: 17-20, mainscreen.html
D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.
- added the about.html file in the templates folder
- created a controller for the about.html file in the controllers folder called AboutPageController
- created a button to go to the about.html file line: 28, file: mainscreen.html
- created a button to go to the mainscreen.html file line: 24, file: about.html
E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.
- add five parts and five products to the inventory lines: 42 - 70 & 87 - 97, file: BootStrapData
F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
  •  The “Buy Now” button must be next to the buttons that update and delete products. 
- lines: 58 & 95, file: mainscreen.html
  •  The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
- I created two controllers (BuyPartController & BuyProductController) with all the necessary logic located in the controllers folder
  •  Display a message that indicates the success or failure of a purchase. 
- I created four files: partpurchasefailures.html, partpurchasesuccess.html, productpurchasefailures.html, and productpurchasesuccess.html
that display messages verifying whether a purchase was successful or not