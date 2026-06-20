package com.xworkz.library;

import com.xworkz.library.library.Library;
import com.xworkz.library.service.LibraryService;

import java.util.Scanner;

public class LibraryExecutor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of library data to be added:");
        int size=sc.nextInt();
        LibraryService libraryService=new LibraryService(size);

        for(int i=0; i<size; i++){
            Library library= new Library();

            System.out.println("Enter the LibraryID:");
            int id= sc.nextInt();
            library.setLibraryId(id);
            sc.nextLine();

            System.out.println("Enter the LibraryName:");
            String name=sc.nextLine();
            library.setLibraryName(name);

            System.out.println("Enter the LibraryLocation:");
            String location=sc.nextLine();
            library.setLibraryLocation(location);

            System.out.println("Enter the TotalBooks:");
            int totalBooks=sc.nextInt();
            library.setTotalbooks(totalBooks);
            sc.nextLine();

            System.out.println("Enter the LibrarianName:");
            String nam=sc.nextLine();
            library.setLibrarianName(nam);

            libraryService.validateAndAddData(library);



        }
        String yesOrno=null;

        do{
            System.out.println("Press 1 to getLibraryIdByLibraryName");
            System.out.println("Press 2 to getLibraryLocationByLibraryName");
            System.out.println("Press 3 to getLibrarianNameByLibraryId");
            System.out.println("Press 4 to updateLibraryLocationByLibraryName");
            System.out.println("Press 5 to updateLibrarianNameByLibraryId");
            System.out.println("Press 6 to updateTotalBooksByLibraryName");
            System.out.println("Press 7 to deleteLibraryNameByLibraryId");
            System.out.println("Press 8 to deleteLibraryLocationByLibraryName");
            System.out.println("Press 9 to deleteTotalBookByLibraryId");
            System.out.println("Press 10 to getLibraryInfoByLibraryId");
            System.out.println("Press 11 to getAllDetails");

            int userOption= sc.nextInt();
            sc.nextLine();
            switch (userOption){
                case 1:
                    System.out.println("Enter a LibraryName to fetch LibraryId");
                    String ref=sc.nextLine();
                    libraryService.getLibraryIdByLibraryName(ref);
                    break;

                case 2:
                    System.out.println("Enter a LibraryName to fetch LibraryLocation");
                    String ref1=sc.nextLine();
                    libraryService.getLibraryLocationByLibraryName(ref1);
                    break;

                case 3:
                    System.out.println("Enter a LibraryId to fetch LibraryName");
                    int ref3=sc.nextInt();
                    libraryService.getLibrarianNameByLibraryId(ref3);
                    break;


                case 4:
                    System.out.println("Enter a LibraryName ");
                    String libraryname=sc.nextLine();
                    System.out.println("Enter a new LibraryLocation");
                    String updateLocation=sc.nextLine();
                    libraryService.updateLibraryLocationByLibraryName(updateLocation, libraryname);
                    break;


                case 5:
                    System.out.println("Enter a LibraryId");
                    int id=sc.nextInt();
                    System.out.println("Enter a new LibrarianName");
                    sc.nextLine();
                    String name =sc.nextLine();
                    libraryService.updateLibrarianNameByLibraryId(name, id);
                    break;

                case 6:
                    System.out.println("Enter a LibraryName");
                    String libraryName=sc.nextLine();
                    System.out.println("Enter a new TotalBook Count");
                    int totalBook=sc.nextInt();
                    libraryService.updateTotalBooksByLibraryName(totalBook, libraryName);
                    break;

                case 7:
                    System.out.println("Enter a LibraryId");
                    int id1=sc.nextInt();
                    libraryService.deleteLibraryNameByLibraryId(id1);
                    sc.nextLine();
                    break;

                case 8:
                    System.out.println("Enter a LibraryName");
                    String n= sc.nextLine();
                    libraryService.deleteLibraryLocationByLibraryName(n);
                    break;

                case 9:
                    System.out.println("Enter a LibraryId");
                    int i= sc.nextInt();
                    libraryService.deleteTotalBookByLibraryId(i);
                    sc.nextLine();
                    break;

                case 10:
                    System.out.println("Enter the patientId");
                    int u=sc.nextInt();
                    libraryService.getLibraryInfoByLibraryId(u);
                    break;

                case 11:
                    libraryService.getAllDetails();
                    break;


                default:
                    System.out.println("PLEASE ENTER A VALID DATA!!");



            }
            System.out.println("Do you want to continue?yesOrno");
            yesOrno=sc.next();
        }
        while(yesOrno.equalsIgnoreCase("yes"));
        sc.close();
    }
}
