import java.util.Scanner;


class Main {

  // Class-level credentials   
       static String user_name = "Shaluka";
       static String password = "2003";
       static Scanner input = new Scanner(System.in);

       static String[] SupplierId = new String[0];
       static String[] SupplierName = new String[0];

       static String[] categoryName = new String[0];

       static String[][] item = new String[0][6];
    
    public static void login() {
        System.out.println("+----------------------------+");
        System.out.println("|          LOGIN PAGE        |");
        System.out.println("+----------------------------+");


        
         System.out.println("User Name: ");
         String entered_user_name = input.next();
      
            while (!entered_user_name.equals(user_name)) {
                 System.out.println("User Name is invalid. Please try again");
                 System.out.println("User Name: ");
                 entered_user_name = input.next();
            }            
                
         System.out.print("Enter Password: ");
         String entered_password = input.next();
            
            while (!entered_password.equals(password)) {
                      System.out.println("Incorrect password. Please try again");
                      System.out.println("Enter Password: ");
                      entered_password = input.next();
            }        
         System.out.println("Welcome "+ user_name);
         homepage();                                                  
        }
    

  public static void homepage(){
       
    // Menu Display

       while(true){
       System.out.printf("+-----------------------------------------------------------------------------------+%n");
       System.out.printf("|                      WELCOME TO IJSE STOCK MANAGMENT SYSTEM                       |%n"); 
       System.out.printf("+-----------------------------------------------------------------------------------+%n");

        System.out.printf("%-40s %s%n", "[1] Change the Credentials", "[2] Supplier Manage");
        System.out.printf("%-40s %s%n", "[3] Stock Manage", "[4] Log out");
        System.out.printf("%-40s%n", "[5] Exit the system");
        System.out.printf("%nEnter an option to continue >");
        
         String option=input.next();
         if(!option.matches("\\d+")) {
           System.out.println("Invalid option, please try again.\n");
           continue;
           }
        int newoption=Integer.parseInt(option);
         switch(newoption){
             case 1:
                 CredentialManage();
                 break;
             case 2:
                 SupplierManage();
                 break;
             case 3:   
                 StockManage();
                 break;
             case 4:
                 LogOut();
                 break;
             case 5:
                 the_exit_System();
                 return;// exit the loop
             default:
               System.out.println("Invalid option,plese try again");                  
               homepage();
               break;
         }
    }   
  }

 
  public static void CredentialManage(){
       System.out.printf("+-----------------------------------------------------------------------------------+%n");
       System.out.printf("|                           CREDENTIAL MANAGE                                       |%n");
       System.out.printf("+-----------------------------------------------------------------------------------+%n");
       
     
       System.out.print("\nEnter current user name to verfy it's you:");
       String user=input.next();

       while(!user.equals(user_name)){
          System.out.println("Incorrect user name");
          System.out.print("\nEnter current user name to verfy it's you :");
          user=input.next();
        }       
     
       System.out.print("\nEnter current password :");
       String current_password =input.next();

       while(!current_password.equals(password)){
          System.out.println("Password is incorrect.Please try again");
          System.out.print("\nEnter current password :");
          current_password =input.next();
         } 
      
      System.out.println("Enter new password");
      password=input.next();
      
      System.out.print("Password changed successfully!  Do you want to go to home page(Y/N):");
      String home=input.next(); 
      
      if(home.equalsIgnoreCase("Y")){
         homepage();
      }
       }      


  public static void LogOut(){
        login(); // log out  back 
    }   
   
  public static void the_exit_System(){
        System.out.println("--------------------------------");
        System.out.print("(Program exited with code:0)\nPress return to continue "); // exit
        System.exit(0);
    
    }

  
    public static void SupplierManage(){
       System.out.printf("+-----------------------------------------------------------------------------------+%n");
       System.out.printf("|                              SUPPLIER MANAGE                                      |%n");
       System.out.printf("+-----------------------------------------------------------------------------------+%n");
    
        System.out.printf("%-40s %s%n", "[1] Add supplier", "[2] Update supplier");
        System.out.printf("%-40s %s%n", "[3] Delete supplier", "[4] View supplier");
        System.out.printf("%-40s %s%n", "[5] Search supplier", "[6] Home page");

        System.out.printf("%nEnter an option to continue >");
         int select=input.nextInt(); // Entered number

        switch(select){
            case 1:
                addSupplier();
                break;
            case 2:
                 UpdateSupplier();
                 break;
            case 3:
                delelteSupplier();
                break;
            case 4:
                viewSupplier();
                break;
            case 5:
                searchSupplier();
                break;
            case 6:
                homepage();
                break;
            default:
                System.out.println("Invalid option.Please try again");   
                SupplierManage();
                break;     
        }
    } 


   public static void addSupplier(){
     System.out.printf("+-----------------------------------------------------------------------------------+%n");// switch eka athule thina case:2 run wena method eka
     System.out.printf("|                                 ADD SUPPLIER                                      |%n");
     System.out.printf("+-----------------------------------------------------------------------------------+%n");
    

       while (true) {
        System.out.print("\nEnter Supplier ID: ");
        String id = input.next();

        boolean duplicate = false;

        //  Check for duplicates using a for loop
        for (int i = 0; i < SupplierId.length; i++) {
            if (SupplierId[i].equals(id)) {
                duplicate = true;
                break;
            }
        }

        if (duplicate) {
            System.out.println(" Supplier ID already exists. Please try again.");
            continue; 
        }

        System.out.print("Enter Supplier Name: ");
        String name = input.next();

        //  Create new arrays 
        String[] newIds = new String[SupplierId.length + 1];
        String[] newNames = new String[SupplierName.length + 1];

        //  Copy old data to new arrays
        for (int i = 0; i < SupplierId.length; i++) {
            newIds[i] = SupplierId[i];
            newNames[i] = SupplierName[i];
        }
 
        //  Add new data
        newIds[SupplierId.length] = id;
        newNames[SupplierName.length] = name;

        //  Replaced old arrays
        SupplierId = newIds;
        SupplierName = newNames;

        System.out.println(" Supplier added successfully!");

        // Add again
        System.out.print("Do you want to add another supplier? (Y/N): ");
        String again = input.next();

         if (again.equalsIgnoreCase("Y")) {
            continue;
        } else if (again.equalsIgnoreCase("N")) {
            SupplierManage();
            break;
        } else {
            System.out.println("Invalid input. Returning to menu...");
            SupplierManage();
            break;
        }
    }
  }
    
  
  public static void UpdateSupplier(){   // update supplier method

     System.out.println("+------------------------------------------------------------------------------+");
     System.out.println("|                                UPDATE SUPPLIER                               |");
     System.out.println("+------------------------------------------------------------------------------+");     
    
     while(true){
          
       System.out.print("Enter Supplier id  :");
       
       String enter_sup_id=input.next();
       boolean found=false;
       int index=-1;

        for(int i=0;i<SupplierId.length;i++){
            if(SupplierId[i].equals(enter_sup_id)){
              index=i;
              found=true;
              break;
              }
          }

         if(!found){
            System.out.println("Can't find supplier id.Try again");
            continue;
         } 
        
        System.out.println("Curret name :"+SupplierName[index]);
        System.out.print("Enter new name :");
        SupplierName[index]=input.next();

        System.out.println("Supplier updated successfully! ...Do you want to update another supplier?(Y/N)");
        String user_option=input.next();

        if(user_option.equalsIgnoreCase("Y")){
          continue;
        
        } else if(!user_option.equalsIgnoreCase("N")){
            SupplierManage();
            break;
        
        }else{
            System.out.println("Ivalid input....Returning to supplier manage");
            SupplierManage();
            break;
        }
    }
  }  


  public static void delelteSupplier(){

    System.out.println("+------------------------------------------------------------------------------+");
    System.out.println("|                                DELETE SUPPLIER                               |");
    System.out.println("+------------------------------------------------------------------------------+");

    while(true){
    
     System.out.print("Supplier Id  :");
     String sup_id=input.next(); // user input id num
     int index=-1;
     boolean found=false;
      
        for(int i=0;i<SupplierId.length;i++){
            if(SupplierId[i].equals(sup_id)){
              index=i;
              found=true;
              break;

             } 
          }
    
    
     if(!found){
        System.out.println("Can't find supplier id.Try again");
        continue;
     } else{
        
        //Create new arrays one element 
        String []newIds=new String[SupplierId.length-1];
        String []newNames=new String[SupplierName.length-1];
        
        int j=0;

        for(int i=0;i<SupplierId.length;i++){
            if(i==index)continue;

                 newIds[j] = SupplierId[i];
                newNames[j] = SupplierName[i];
                j++;            
        }
         
            SupplierId = newIds;//rename old arrays
            SupplierName = newNames;

            System.out.println(" Supplier deleted successfully!.Do you want to delete another?(Y/N):");
            String user_selection=input.next();

            if(user_selection.equalsIgnoreCase("y")){
                continue;
            
            } else if(!user_selection.equalsIgnoreCase("N")){
                delelteSupplier();
                break;
            
            } else{
                System.out.println("Ivalid input....Returning to delete supplier.........");
                delelteSupplier();
                break;
         } 
      }
    }
  }  
   

   public static void viewSupplier(){

      System.out.println("+------------------------------------------------------------------------------------+");
      System.out.println("|                                      VIEW SUPPLIER                                 |");
      System.out.println("+------------------------------------------------------------------------------------+");

    if(SupplierId.length==0){
        System.out.println("No Suppliers found");
        return;
    }
        
      System.out.printf("+------------------------------+----------------------------------------------------+%n");
      System.out.printf("|         SUPPLIER ID          |               SUPPLIER NAME                        |%n");
      System.out.printf("+------------------------------+----------------------------------------------------+%n");

      for(int i=0;i<SupplierId.length;i++){
       System.out.printf("| %-28s | %-50s |%n", SupplierId[i], SupplierName[i]);
      }    

      System.out.printf("+------------------------------+----------------------------------------------------+");
      System.out.print("\nDo you want to go to supplier manage page?(Y/N)");
      
      String user_option_1=input.next();
       if(user_option_1.equalsIgnoreCase("Y")){
         SupplierManage();
          
       }else if(!user_option_1.equalsIgnoreCase("N")){
         viewSupplier();
         
       }else{
        System.out.println("Invalid input.....Returning to Serach Supplier");
        viewSupplier();
       }      
   }
 
   public static void searchSupplier(){

    System.out.println("+------------------------------------------------------------------------------+");
    System.out.println("|                                SEARCH SUPPLIER                               |");
    System.out.println("+------------------------------------------------------------------------------+");
   
  while (true) {
        System.out.print("\nEnter Supplier ID: ");
        String enter_id = input.next();
        boolean found = false;
        int index = -1;

        for (int i = 0; i < SupplierId.length; i++) {
            if (enter_id.equals(SupplierId[i])) {
                index = i;
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Supplier ID not found. Try again.");
            continue;
        }

        System.out.println("Supplier ID   : " + SupplierId[index]);
        System.out.println("Supplier Name : " + SupplierName[index]);

        System.out.print("\nDo you want to search another supplier? (Y/N): ");
        String user_type = input.next();

        if (user_type.equalsIgnoreCase("Y")) {
            continue;
        } else if (user_type.equalsIgnoreCase("N")) {
            SupplierManage();
            break; // exit the loop and return to menu
        } else {
            System.out.println("Invalid input. Returning to main menu...");
            searchSupplier(); 
            break;      
        } 
    } 
}  
    
 
   public static void StockManage(){
 
       System.out.println("+----------------------------------------------------------------------------------+");
       System.out.println("|                                   STOCK MANAGE                                   |");
       System.out.println("+----------------------------------------------------------------------------------+");
 
       System.out.printf("%-40s %s%n", "[1] Manage Item Categories", "[2] Add Item");
       System.out.printf("%-40s %s%n", "[3] Get Item Supplier Wise", "[4] View Item");
       System.out.printf("%-40s %s%n", "[5] Rank Item Per Unit Price", "[6] Home page");
 
       System.out.print("\nEnter an option to continue > ");
       int num=input.nextInt();
  
       switch(num){
         case 1:
             manageItemCategories();
             break;
 
         case 2:
             addItem();
             break;
 
         case 3:
             getItemSupplierWise();
             break;
 
         case 4:
             viewItem();
             break;
 
         case 5:
            ItemPerUnitePrice();
            break;
  
         case 6:
             homepage();
             break;
 
         default:
             System.out.println("Invalid input......");
              StockManage();                           
             break;           
        }
  }   
 
 
    public static void manageItemCategories(){
 
      System.out.printf("+-------------------------------------------------------------------------------------+%n");
      System.out.printf("|                              MANAGE ITEM CATEGORIES                                 |%n");
      System.out.printf("+-------------------------------------------------------------------------------------+%n");
         
        System.out.printf("%-40s %s%n", "[1] Add New Item Category", "[2] Delete Item Category");
        System.out.printf("%-40s %s%n", "[3] Update Item Category", "[4] Stock Manage");
 
       System.out.print("Enter an option to countinue >  ");
       
      int Enter_num=input.nextInt();
       switch(Enter_num){
        case 1:
            addNewItemCategory();
              break;
        case 2:
             deleteItemCategory();
             break;
        case                    3:
            updateItemCategory();
            break;
        case 4:
            StockManage();
            break;
        default:
            System.out.println("Ivalid input...");
            manageItemCategories();
            break;                 
      }
   }
   

   public static void addNewItemCategory(){

     System.out.printf("+-------------------------------------------------------------------------------------+%n");
     System.out.printf("|                                ADD NEW ITEM CATEGORY                                |%n");
     System.out.printf("+-------------------------------------------------------------------------------------+%n");
 
    while(true){
         
         System.out.print("\nEnter the new category item  : ");
         
         String input_category_name=input.next();
         boolean found=false;
         int index=-1;

        for(int i=0;i<categoryName.length;i++){
            if(categoryName[i].equals(input_category_name)){
                index=i;
                found=true;
                break;
            }
        }
    
      if(found){
        System.out.println(" Category already exists!... Try a different name");
        continue;
         }
     
      String []newCategory=new String[categoryName.length+1]; // add new category
      for(int i=0;i<categoryName.length;i++){
        newCategory[i] = categoryName[i];
      }
     
     newCategory[categoryName.length]=input_category_name;//add to last index
     categoryName=newCategory;

     System.out.println("Category added successfully !  Do you want to add another category? (Y/N): ");
     String option2=input.next();

     if(option2.equalsIgnoreCase("Y")){
        continue;
     } else if(option2.equalsIgnoreCase("N")){
        manageItemCategories();
        break;

     }else{
        System.out.println("Invlid ipnput.....Returning to add new item category ");
        addNewItemCategory();
        break;
     }
    }
   }

   
   public static void deleteItemCategory(){
     
     System.out.printf("+-------------------------------------------------------------------------------------+%n");
     System.out.printf("|                                 DELETE ITEM CATEGORY                                |%n");
     System.out.printf("+-------------------------------------------------------------------------------------+%n");

    while(true){
    
     System.out.print("Enter Item Category  :");
     String item=input.next(); //get user input id num
     int index=-1;
     boolean found=false;

      for(int i=0;i<categoryName.length;i++){
        if(item.equals(categoryName[i])){
            index=i;
            found=true;
            break;
        }
      }

      if(!found){
         System.out.println("Category not found...Try again");
         continue;
     }  
    
     String [] newcat=new String[categoryName.length-1];//romve one element
     int j=0;
     for(int i=0;i<categoryName.length;i++){
        if (i == index) continue;
        newcat[j]=categoryName[i];
        j++; 
     }
   
    categoryName = newcat;
    System.out.println("Delete Category Successfully.....Do you want to delete another?(Y/N) :");
    String option3=input.next();
    
    if(option3.equalsIgnoreCase("Y")){
        continue;
    
    }else if(option3.equalsIgnoreCase("N")){
     manageItemCategories();
     break;   
    
    }else{
        System.out.println("Invalid input....Returning to Manage Item Categories ");
        manageItemCategories();
        break;
       }  
     }
   }

   
   public static void updateItemCategory(){

     System.out.printf("+-------------------------------------------------------------------------------------+%n");
     System.out.printf("|                                 UPDATE ITEM CATEGORY                                |%n");
     System.out.printf("+-------------------------------------------------------------------------------------+%n");
     
       while(true){
          
       System.out.print("Enter Item Category  :");
       String enter_item_category=input.next();
       boolean found=false;
       int index=-1;


        
        for(int i=0;i<categoryName.length;i++){
            if(categoryName[i].equals(enter_item_category)){
              index=i;
              found=true;
              break;
              
              }
          }

         if(!found){
            System.out.println("Can't find Item Category id.Try again");
            continue;
         } 
        
        System.out.println("Curret Category name :"+ categoryName[index]);
        System.out.print("Enter new Category name :");
        categoryName[index]=input.next();

        System.out.println(" Category Name Updated successfully!...Do you want to update another Category Name?(Y/N)");
        String option3=input.next();

        if(option3.equalsIgnoreCase("Y")){
          continue;
        
        } else if(!option3.equalsIgnoreCase("N")){
            continue;
        
        }else{
            System.out.println("Ivalid input....Returning to supplier manage");
            SupplierManage();
            break;
        }
    }
   }

    public static void addItem(){

          System.out.printf("+-----------------------------------------------------------------------------------+%n");
          System.out.printf("|                                     ADD ITEM                                      |%n");
          System.out.printf("+-----------------------------------------------------------------------------------+%n");
    
    while(true){
        if(categoryName.length==0){
        System.out.println("OOPS.It's seems that you don't have any Item in the system");

        System.out.println("Do you want to add a new item?..(Y/N)");
        String option4=input.next();
        if(option4.equalsIgnoreCase("Y")){
            addNewItemCategory();
        }else{
          return;  
        }
      }
     
    if(SupplierName.length==0){
        System.out.println("OOPS.It's seems that you don't have any Suppliers in the System");
        System.out.println("\nDo you want to add Supplier..?(Y/N)");
        String choose=input.next();
        if(choose.equalsIgnoreCase("Y")){
            addSupplier();
        }else if(choose.equalsIgnoreCase("N")){
            return;
        }else{
            System.out.println("Invalid input.....Returning to add Item");
            addItem();
        }
    }

    System.out.println("Item Code :");
    String code=input.next();
    boolean yes=false;
    for(int i=0;i<item.length;i++){
        if(item [i][0].equals (code)){
            System.out.println("Alredy add...Try new item code");
            yes=true;
            break;
        }
    }
    if(!yes){
            itemGrow();
            int newIndex = item.length - 1;
            item[newIndex][0] = code;
            System.out.println("\n\nSupplier List :");
            
            System.out.printf("+------------+----------------------+----------------------+%n");
            System.out.printf("| %-10s | %-20s | %-20s |%n","#","SUPPLIER ID","SUPPLIER NAME");
            System.out.printf("+------------+----------------------+----------------------+%n");

            for(int i=0;i<SupplierName.length;i++){
                 System.out.printf("| %-10s | %-20s | %-20s |%n",i+1,SupplierId[i],SupplierName[i]);
            }
             
             System.out.printf("+------------+----------------------+----------------------+%n");
     
    
            System.out.print("\nEnter the supplier number > ");
            int numenter=input.nextInt();
             while(numenter< 1 || numenter > SupplierName.length){
                 System.out.println("Invalid supplier number. Please try again.");
                 continue;
             }
             item[newIndex][1] = SupplierName[numenter-1];

               System.out.println("\nItem Categories:");
               System.out.printf("+------------+----------------------+%n");
               System.out.printf("| %-10s | %-20s |%n","#","CATEGORY NAME");
               System.out.printf("+------------+----------------------+%n");

            for(int i = 0; i<categoryName.length; i++){
                System.out.printf("| %-10s | %-20s |%n",i+1,categoryName[i]);
                    }

                 System.out.printf("+------------+----------------------+%n");
    
       System.out.print("\nEnter Category Number >");    
       int category_num=input.nextInt();
         while(category_num < 1 || category_num > categoryName.length){
            System.out.println("Invalid number.....Please enter valid number");
            continue;
         }

         item[newIndex][2] = categoryName[category_num - 1];
            
            // Get other item details
            System.out.print("Description: ");
            item[newIndex][3] = input.next();
            
            System.out.print("Unit price: ");
            item[newIndex][4] = input.next();
            
            System.out.print("Qty on hand: ");
            item[newIndex][5] = input.next();
            
            System.out.println("Item added successfully!");

            System.out.println("Do you want to add another Item?(Y/N):");
            String choice=input.next();
            if(choice.equalsIgnoreCase("Y")){
                continue;
            }else if(choice.equalsIgnoreCase("N")){
                StockManage();
                break;
            }else{
                addItem();
                break;
            }
            }
    }
    }
 
public static void getItemSupplierWise() {
    System.out.printf("+-----------------------------------------------------------------------------------+%n");
    System.out.printf("|                                  SEARCH SUPPLIER                                  |%n");
    System.out.printf("+-----------------------------------------------------------------------------------+%n");

    while (true) {
        System.out.print("\nEnter Supplier ID: ");
        String enter_id = input.next();
        boolean found = false;
        int index = -1;

        for (int i = 0; i < SupplierId.length; i++) {
            if (enter_id.equals(SupplierId[i])) {
                index = i;
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Supplier ID not found. Try again.");
            continue;
        }

        System.out.println("Supplier Name : " + SupplierName[index]);

        boolean itemsFound = false;
        System.out.printf("+------------+------------------+------------+--------------+------------------+%n");
        System.out.printf("| %-10s | %-16s | %-10s | %-12s | %-16s |%n", 
                          "ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY");
        System.out.printf("+------------+------------------+------------+--------------+------------------+%n");

        for (int i = 0; i < item.length; i++) {
            if (item[i][1].equals(SupplierName[index])) {  // Changed to compare with SupplierId
                itemsFound = true;
                System.out.printf("| %-10s | %-16s | %-10s | %-12s | %-16s |%n",
                        item[i][0], item[i][3], item[i][4], item[i][5], item[i][2]);
            }
        }

        if (!itemsFound) {
            System.out.printf("| %-66s |%n", "No items found for this supplier");
        }

        System.out.printf("+------------+------------------+------------+--------------+------------------+%n");

        System.out.print("\nDo you want to search another supplier? (Y/N): ");
        String yn = input.next();

        if (yn.equalsIgnoreCase("Y")) {
            continue;
        } else {
            StockManage();
            break;
        }
    }
}

   public static void viewItem(){

        System.out.println("+-----------------------------------------------------------------------------+");
        System.out.println("|                                  VIWE ITEMS                                 |");
        System.out.println("+-----------------------------------------------------------------------------+\n\n");

        if (item.length == 0) {
            System.out.println("No items found!");
            }else {
          for(int i =0; i<categoryName.length; i++){
                    System.out.println(categoryName[i]+":");
                    System.out.printf("+------------+------------+------------+------------+------------+%n");
                    System.out.printf("| %-10s | %-10s | %-10s  | %-10s | %-10s |%n","SID","CODE","DESC","PRICE","QTY");
                    System.out.printf("+------------+------------+------------+------------+------------+%n");
          for (int j = 0; j < item.length; j++){
             if (item[j][2]==categoryName[i]){
                  double price = Double.parseDouble(item[j][4]);
                  System.out.printf("| %-10s | %-10s | %-10s  | %-10.1f | %-10s |%n",item[j][1],item[j][0],item[j][3],item[j][4],item[j][5]);
                        }
                    }
                    System.out.printf("+------------+------------+------------+------------+------------+%n");
                    System.out.println();                
                }
            }
         while(true){
                System.out.print("....Do you want to go to Stock Manage?(Y/N) ");
                String option = input.nextLine();
                   if (option.equals("Y")) {
                        StockManage();
                   }else if(option.equals("N")){
                            continue;
                   }else{
                    System.out.println("Invaid input........Return to");
                     continue;
            }
      }
    }

public static void ItemPerUnitePrice() {
    System.out.println("+-----------------------------------------------------------------------------------+");
    System.out.println("|                             RANK ITEMS PER UNIT PRICE                            |");
    System.out.println("+-----------------------------------------------------------------------------------+");

    if (item.length == 0) {
        System.out.println("No items found to rank!");
        return;
    }

    // original item array  modifying it
    String[][] sortedItems = new String[item.length][6];
    for (int i = 0; i < item.length; i++) {
        sortedItems[i] = item[i].clone();
    }

    // Bubble Sort based on unit price (index 4) in descending order
    for (int i = 0; i < sortedItems.length - 1; i++) {
        for (int j = 0; j < sortedItems.length - i - 1; j++) {
            double price1 = Double.parseDouble(sortedItems[j][4]);
            double price2 = Double.parseDouble(sortedItems[j + 1][4]);

            if (price1 < price2) {
            
                String[] temp = sortedItems[j];
                sortedItems[j] = sortedItems[j + 1];
                sortedItems[j + 1] = temp;
            }
        }
    }

    // Display sorted items
    System.out.printf("+-------+------------+------------------+------------+--------------+------------------+%n");
    System.out.printf("| %-5s | %-10s | %-16s | %-10s | %-12s | %-16s |%n",
            "RANK", "ITEM CODE", "DESCRIPTION", "UNIT PRICE", "QTY ON HAND", "CATEGORY");
    System.out.printf("+-------+------------+------------------+------------+--------------+------------------+%n");

    for (int i = 0; i < sortedItems.length; i++) {
        double unitPrice = Double.parseDouble(sortedItems[i][4]);
        System.out.printf("| %-5d | %-10s | %-16s | %-10.2f | %-12s | %-16s |%n",
                (i + 1), sortedItems[i][0], sortedItems[i][3],
                unitPrice, sortedItems[i][5], sortedItems[i][2]);
    }

    System.out.printf("+-------+------------+------------------+------------+--------------+------------------+%n");

    // Back to stock manage
    System.out.print("\nDo you want to return to Stock Manage? (Y/N): ");
    String option = input.next();
    if (option.equalsIgnoreCase("Y")) {
        StockManage();
    }
}

      public static void itemGrow(){
            String [][] temp = new String [item.length+1][6];
            for(int i = 0; i<item.length; i++){
                for(int j = 0; j<item[i].length; j++){
                    temp [i][j] = item [i][j];
                }
            }
            item = temp;
        }

   public static void main(String []args){
     login();
   }
}