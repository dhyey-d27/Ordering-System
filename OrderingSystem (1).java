import java.util.Scanner;

public class OrderingSystem {
  static double total = 0.0;
  static int[] cart = new int[100];
  static int cartCount = 0;

  public static void printMenu() {
    System.out.println("Menu: ");
    System.out.println("");
    System.out.println("Pizzas: ");
    System.out.println("1. Vinnie(Plain) The Classic $18.00");
    System.out.println("2. Pepperoni 'Roni' $22.00");
    System.out.println("3. 'The Gramps' $24.00");
    System.out.println("4. Bella $28.00");
    System.out.println("5. Sausage Pie $21.00");
    System.out.println("6. Artichoke $20.00");
    System.out.println("7. Mushroom 'Shroom' $20.00");
    System.out.println("8. Sgt. Peppers $24.00");
    System.out.println("9. The Hulk $24.00");
    System.out.println("10. White Pie $19.00");
    System.out.println("11. The Mistake $24.00");
    System.out.println("12. The Critic $26.00");
    System.out.println("13. Eggplant Pie $20.00");
    System.out.println("14. Veggie Pie $24.00");
    System.out.println("");
    System.out.println("Parms: ");
    System.out.println("15. Chicken Parm $22.00");
    System.out.println("16. Eggplant Parm $21.00");
    System.out.println("17. Meatball Parm $18.00");
    System.out.println("");
    System.out.println("Sandwiches: ");
    System.out.println("18. Jersey Boy $16.00");
    System.out.println("19. The Club $15.00");
    System.out.println("20. Chicken Parm $13.00");
    System.out.println("21. Eggplant Parm $12.00");
    System.out.println("22. Meatball Parm $12.00");
    System.out.println("23. Meatball $11.00");
    System.out.println("24. C. Cutlet, Mozzarella, Rabes $14.00");
    System.out.println("25. C. Cutlet, Mozzarella, Roast Peppers $13.00");
    System.out.println("");
    System.out.println("Pasta: ");
    System.out.println("26. Spaghetti & Meatballs $18.00");
    System.out.println("27. Penne, Broccolli Rabe & Sausage $19.00");
    System.out.println("28. Rigatoni & Vodka $16.00");
    System.out.println("");
    System.out.println("Wings: ");
    System.out.println("29. Buffalo 12pcs (Medium Heat) $15.00");
    System.out.println("30. Mango Habanero 12pcs (Medium Heat) $15.00");
    System.out.println("31. Hot 12pcs (High Heat) $15.00");
    System.out.println("32. BBQ 12pcs $15.00");
    System.out.println("");
    System.out.println("Salads: ");
    System.out.println("33. House Salad $13.00");
    System.out.println("34. Caesar Salad $12.00");
    System.out.println("35. Iceberg Salad $11.00");
    System.out.println("36. Artichoke Salad $14.00");
    System.out.println("37. Arugula Salad $13.00");
    System.out.println("38. Baby Spinach Salad $13.00");
    System.out.println("");
    System.out.println("Soups: ");
    System.out.println("39. Pasta Fagioli $8.00");
    System.out.println("40. Lenti Soup $8.00");
    System.out.println("41. Chicken Soup $9.00");
    System.out.println("");
  }

  public static void takeout() {
    int i = 0;
    System.out.println("Welcome To Vinnie's Pan Pizza!");
    System.out.println("This Is Our Takeout System");
    System.out.println("Please select from the following options");
    System.out.println("1. View Menu");
    System.out.println("2. Order");
    System.out.println("3. View Cart");
    System.out.println("4. Exit");
    System.out.println("Enter your choice: ");
    System.out.println("Please enter a number between 1 and 3");
    Scanner input = new Scanner(System.in);
    int choice = input.nextInt();
    if (choice == 1) {
      printMenu();
    }

    else if (choice == 2) {
      System.out.println("Order: ");
      System.out.println("Please enter the number of the item you would like to order: ");
      int order = input.nextInt();
      if (order == 1) {
        System.out.println("You have ordered Vinnie(Plain) The Classic for $18.00");
        Main.cart[cartCount] = 1;
        cartCount++;
        total += 18.00;
      } else if (order == 2) {
        System.out.println("You have ordered The Pepperoni 'Roni' for $22.00");
        Main.cart[cartCount] = 2;
        cartCount++;
        total += 22.00;
      } else if (order == 3) {
        System.out.println("You have ordered 'The Gramps' for $24.00");
        Main.cart[cartCount] = 3;
        cartCount++;
        total += 24.00;
      } else if (order == 4) {
        System.out.println("You have ordered The Bella for $28.00");
        Main.cart[cartCount] = 4;
        cartCount++;
        total += 28.00;
      } else if (order == 5) {
        System.out.println("You have ordered a Sausage Pie for $21.00");
        Main.cart[cartCount] = 5;
        cartCount++;
        total += 21.00;
      } else if (order == 6) {
        System.out.println("You have ordered The Artichoke for $20.00");
        Main.cart[cartCount] = 6;
        cartCount++;
        total += 20.00;
      } else if (order == 7) {
        System.out.println("You have ordered The Mushroom 'Shroom' for $20.00");
        Main.cart[cartCount] = 7;
        cartCount++;
        total += 20.00;
      } else if (order == 8) {
        System.out.println("You have ordered The Sgt. Peppers for $24.00");
        Main.cart[cartCount] = 8;
        cartCount++;
        total += 24.00;
      } else if (order == 9) {
        System.out.println("You have ordered The Hulk for $24.00");
        Main.cart[cartCount] = 9;
        cartCount++;
        total += 24.00;
      } else if (order == 10) {
        System.out.println("You have ordered a White Pie for $19.00");
        Main.cart[cartCount] = 10;
        cartCount++;
        total += 19.00;
      } else if (order == 11) {
        System.out.println("You have ordered The Mistake for $24.00");
        Main.cart[cartCount] = 11;
        cartCount++;
        total += 24.00;
      } else if (order == 12) {
        System.out.println("You have ordered The Critic for $26.00");
        Main.cart[cartCount] = 12;
        cartCount++;
        total += 26.00;
      } else if (order == 13) {
        System.out.println("You have ordered an Eggplant Pie for $20.00");
        Main.cart[cartCount] = 13;
        cartCount++;
        total += 20.00;
      } else if (order == 14) {
        System.out.println("You have ordered a Veggie Pie for $24.00");
        Main.cart[cartCount] = 14;
        cartCount++;
        total += 24.00;
      } else if (order == 15) {
        System.out.println("You have ordered a Chicken Parm for $22.00");
        Main.cart[cartCount] = 15;
        cartCount++;
        total += 22.00;
      } else if (order == 16) {
        System.out.println("You have ordered an Eggplant Parm for $21.00");
        Main.cart[cartCount] = 16;
        cartCount++;
        total += 21.00;
      } else if (order == 17) {
        System.out.println("You have ordered a Meatball Parm for $18.00");
        Main.cart[cartCount] = 17;
        cartCount++;
        total += 18.00;
      } else if (order == 18) {
        System.out.println("You have ordered a Jersey Boy Sandwich for $16.00");
        Main.cart[cartCount] = 18;
        cartCount++;
        total += 16.00;
      } else if (order == 19) {
        System.out.println("You have ordered The Club Sandwich for $15.00");
        Main.cart[cartCount] = 19;
        cartCount++;
        total += 15.00;
      } else if (order == 20) {
        System.out.println("You have ordered a Chicken Parm Sandwich for $13.00");
        Main.cart[cartCount] = 20;
        cartCount++;
        total += 13.00;
      } else if (order == 21) {
        System.out.println("You have ordered Eggplant Parm for $12.00");
        Main.cart[cartCount] = 21;
        cartCount++;
        total += 12.00;
      } else if (order == 22) {
        System.out.println("You have ordered Meatball Parm Sandwich for $12.00");
        Main.cart[cartCount] = 22;
        cartCount++;
        total += 12.00;
      } else if (order == 23) {
        System.out.println("You have ordered Meatball Sandwich for $11.00");
        Main.cart[cartCount] = 23;
        cartCount++;
        total += 11.00;
      } else if (order == 24) {
        System.out.println("You have ordered C. Cutlet, Mozzarella, Rabes Sandwich for $14.00");
        Main.cart[cartCount] = 24;
        cartCount++;
        total += 14.00;
      } else if (order == 25) {
        System.out.println("You have ordered C. Cutlet, Mozzarella, Roast Peppers Sandwich for $13.00");
        Main.cart[cartCount] = 25;
        cartCount++;
        total += 13.00;
      } else if (order == 26) {
        System.out.println("You have ordered a Spaghetti & Meatballs Pasta for $18.00");
        Main.cart[cartCount] = 26;
        cartCount++;
        total += 18.00;
      } else if (order == 27) {
        System.out.println("You have ordered Penne, Broccolli Rabe & Sausage Pasta for $19.00");
        Main.cart[cartCount] = 27;
        cartCount++;
        total += 19.00;
      } else if (order == 28) {
        System.out.println("You have ordered Rigatoni & Vodka Pasta for $16.00");
        Main.cart[cartCount] = 28;
        cartCount++;
        total += 16.00;
      } else if (order == 29) {
        System.out.println("You have ordered Buffalo Wings for $15.00");
        Main.cart[cartCount] = 29;
        cartCount++;
        total += 15.00;
      } else if (order == 30) {
        System.out.println("You have ordered Mango Habanero Wings for $15.00");
        Main.cart[cartCount] = 30;
        cartCount++;
        total += 15.00;
      } else if (order == 31) {
        System.out.println("You have ordered Hot Wings for $15.00");
        Main.cart[cartCount] = 31;
        cartCount++;
        total += 15.00;
      } else if (order == 32) {
        System.out.println("You have ordered BBQ Wings for $15.00");
        Main.cart[cartCount] = 32;
        cartCount++;
        total += 15.00;
      } else if (order == 33) {
        System.out.println("You have ordered a House Salad for $13.00");
        Main.cart[cartCount] = 33;
        cartCount++;
        total += 13.00;
      } else if (order == 34) {
        System.out.println("You have ordered a Caesar Salad for $12.00");
        Main.cart[cartCount] = 34;
        cartCount++;
        total += 12.00;
      } else if (order == 35) {
        System.out.println("You have ordered an Iceberg Salad for $11.00");
        Main.cart[cartCount] = 35;
        cartCount++;
        total += 11.00;
      } else if (order == 36) {
        System.out.println("You have ordered an Artichoke Salad for $14.00");
        Main.cart[cartCount] = 36;
        cartCount++;
        total += 14.00;
      } else if (order == 37) {
        System.out.println("You have ordered an Arugula Salad for $13.00");
        Main.cart[cartCount] = 37;
        cartCount++;
        total += 13.00;
      } else if (order == 38) {
        System.out.println("You have ordered a Baby Spinach Salad for $13.00");
        Main.cart[cartCount] = 38;
        cartCount++;
        total += 13.00;
      } else if (order == 39) {
        System.out.println("You have ordered Pasta Fagioli Soup for $8.00");
        Main.cart[cartCount] = 39;
        cartCount++;
        total += 8.00;
      } else if (order == 40) {
        System.out.println("You have ordered Lenti Soup for $8.00");
        Main.cart[cartCount] = 40;
        cartCount++;
        total += 8.00;
      } else if (order == 41) {
        System.out.println("You have ordered Chicken Soup for $9.00");
        Main.cart[cartCount] = 41;
        cartCount++;
        total += 9.00;
      } else {
        System.out.println("Invalid order. Please try again.");
      }

    }

    else if (choice == 3) {
      viewCart();
    }

    else if (choice == 4) {
      System.out.println("Thank you for visiting Vinnie's Pan Pizza!");
    }

    else {
      System.out.println("Invalid choice. Please try again.");
      takeout();
    }
  }

  public static void viewCart() {
    System.out.println("Your cart: ");
    for (int j = 0; j < cartCount; j++) {
      System.out.println(getItemName(cart[j]));
    }

  }

  public static String getItemName(int itemNumber) {
    switch (itemNumber) {
      case 1:
        return "Vinnie(Plain) The Classic $18.00";
      case 2:
        return "Pepperoni 'Roni' $22.00";
      case 3:
        return "'The Gramps' $24.00";
      case 4:
        return "Bella $28.00";
      case 5:
        return "Sausage Pie $21.00";
      case 6:
        return "Artichoke $20.00";
      case 7:
        return "Mushroom 'Shroom' $20.00";
      case 8:
        return "Sgt. Peppers $24.00";
      case 9:
        return "The Hulk $24.00";
      case 10:
        return "White Pie $19.00";
      case 11:
        return "The Mistake $24.00";
      case 12:
        return "The Critic $26.00";
      case 13:
        return "Eggplant Pie $20.00";
      case 14:
        return "Veggie Pie $24.00";
      case 15:
        return "Chicken Parm $22.00";
      case 16:
        return "Eggplant Parm $21.00";
      case 17:
        return "Meatball Parm $18.00";
      case 18:
        return "Jersey Boy $16.00";
      case 19:
        return "The Club $15.00";
      case 20:
        return "Chicken Parm $13.00";
      case 21:
        return "Eggplant Parm $12.00";
      case 22:
        return "Meatball Parm $12.00";
      case 23:
        return "Meatball $11.00";
      case 24:
        return "C. Cutlet, Mozzarella, Rabes $14.00";
      case 25:
        return "C. Cutlet, Mozzarella, Roast Peppers $13.00";
      case 26:
        return "Spaghetti & Meatballs $18.00";
      case 27:
        return "Penne, Broccolli Rabe & Sausage $19.00";
      case 28:
        return "Rigatoni & Vodka $16.00";
      case 29:
        return "Buffalo 12pcs (Medium Heat) $15.00";
      case 30:
        return "Mango Habanero 12pcs (Medium Heat) $15.00";
      case 31:
        return "Hot 12pcs (High Heat) $15.00";
      case 32:
        return "BBQ 12pcs $15.00";
      case 33:
        return "House Salad $13.00";
      case 34:
        return "Caesar Salad $12.00";
      case 35:
        return "Iceberg Salad $11.00";
      case 36:
        return "Artichoke Salad $14.00";
      case 37:
        return "Arugula Salad $13.00";
      case 38:
        return "Baby Spinach Salad $13.00";
      case 39:
        return "Pasta Fagioli $8.00";
      case 40:
        return "Lenti Soup $8.00";
      case 41:
        return "Chicken Soup $9.00";
      default:
        return "Unknown Item";
    }
  }

  public static void main(String[] args) {
    takeout();
    boolean done = false;
    while (!done) {
      System.out.println("Would you like to order more? (y/n)");
      Scanner input = new Scanner(System.in);
      String answer = input.nextLine();
      if (answer.equals("y")) {
        takeout();
      }
      if (answer.equals("n")) {
        System.out.println("Your total is: $" + total + "0");
        System.out.println("Would you like to pay with cash or card? (cash/card)");
        String payment = input.nextLine();
        if (payment.equals("cash")) {
          System.out.println("Please enter the amount of cash you would like to pay with: ");
          double cash = input.nextDouble();
          if (cash >= total) {
            System.out.println("Thank you for your purchase!");
            System.out.print("Your change is: $");
            System.out.printf("%2f", (cash - total));
            System.out.println("0");
          } else {
            System.out.println("You do not have enough cash to pay for your order.");
          }
        } else if (payment.equals("card")) {
          System.out.println("Please enter your card number: ");
          String cardNumber = input.nextLine();
          System.out.println("Please enter your card's expiration date: ");
          String expirationDate = input.nextLine();
          System.out.println("Please enter your card's CVV: ");
          String cvv = input.nextLine();
        }

        System.out.println("Thank you for visiting Vinnie's Pan Pizza!");
        System.out.println("Your order will be ready in " + cartCount * 5 + " minutes.");
        done = true;
      }
    }
  }
}