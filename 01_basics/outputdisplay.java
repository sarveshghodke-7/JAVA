public class outputdisplay{
    public static void main([String] args) {

    }
}
// ------------------------------------------------------------------------------------------------------------------------//
// 2 Ways to take input:->
//              1] Using the Console class
//              2] Using the Scanner class
// ------------------------------------------------------------------------------------------------------------------------//
// 1] Using the Console class:->
//          Defined with System:- 2 methods:- 1] readLine, and 2] readPassword
//                          - readPassword doesn't echo characters on the Screen, it returns an array of char.
//                          - readLine returns a String (like Python input() ).
//      Eg:- Console cons = System.console();
//           String username = cons.readLine("Username: ");
//           char[] password = cons.readPassword("Password: ");
// -------------------------------------------------------------------------------------------------------------------------//
// 2] Using the Scanner Clas:->
//          -Allows more granular reading of the input
//          -Reads a full line, or an integer ...
//      Eg:- Scanner sc = new Scanner(System.in);
//           String name = sc.nextLine();
//           int age = sc.nextInt();
// -------------------------------------------------------------------------------------------------------------------------//

