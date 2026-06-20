package com.xworkz.library.impl;

import com.xworkz.library.exception.*;
import com.xworkz.library.library.Library;
import com.xworkz.library.libraryinterface.LibraryInterfaceDao;

public class LibraryDaoImpl implements LibraryInterfaceDao {

    public Library[] library;
    int index;

    public LibraryDaoImpl(int size){
        System.out.println("Library impl class Constructor.....");
        library=new Library[size];
    }

    @Override
    public boolean addLibraryDetails(Library library){
        boolean isDataAdded=false;
        boolean isLibraryIdValid=false;
        boolean isLibraryNameValid=false;
        boolean isLibraryLocationValid=false;
        boolean isLibraryTotalBooksValid=false;
        boolean isLibrarianNameValid=false;

        int id= library.getLibraryId();
        if(id>0){
            isLibraryIdValid=true;
        }

        String name= library.getLibrarianName();
        if(name!=null && !name.isEmpty()){
            isLibraryNameValid=true;
        }

        String location=library.getLibraryLocation();
        if(location!=null && !location.isEmpty()){
            isLibraryLocationValid=true;
        }

        int totalBook= library.getTotalbooks();
        if(totalBook>0){
            isLibraryTotalBooksValid=true;
        }

        String librarianName= library.getLibrarianName();
        if(librarianName!=null && !librarianName.isEmpty()){
            isLibrarianNameValid=true;
        }

        if(isLibraryIdValid==true && isLibraryLocationValid==true && isLibraryNameValid==true && isLibraryTotalBooksValid==true && isLibrarianNameValid==true){
            this.library[index++]=library;
            isDataAdded=true;
        }
        return isDataAdded;
    }


    //getLibraryIdByLibraryName
    @Override
    public void getLibraryIdByLibraryName(String name) {
        boolean IsNameValid=false;
        try {
            if (name != null && !name.isEmpty()) {
                for (int i = 0; i < library.length; i++) {
                    if (name.equals(library[i].getLibraryName())) {
                        int id = library[i].getLibraryId();
                        System.out.println("The name of the library " + name + " and its id is " + id);
                        IsNameValid = true;
                        break;
                    }
                }
            }
            if (IsNameValid==false) {
                throw new LibraryIdNotFoundException("Id not found bcz the LibraryName is Invalid!");
            }
        } catch (LibraryIdNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


    //getLibraryLocationByLibraryName
    @Override
    public void getLibraryLocationByLibraryName(String name) {
        boolean isLibraryNameValid = false;
        try {
            if (name != null && !name.isEmpty()) {
                for (int i = 0; i < library.length; i++) {
                    if (name.equals(library[i].getLibraryName())) {
                        String location = library[i].getLibraryLocation();
                        System.out.println("The name of the library " + name + " and its location is " + location);
                        isLibraryNameValid = true;
                    }
                }
            }
            if (isLibraryNameValid == false) {
                throw new LibraryLocationNotFoundException("LibraryLocation not found bcz due to the invalid LibraryName!");
            }
        } catch (LibraryLocationNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


    //getLibrarianNameByLibraryId
    @Override
    public void getLibrarianNameByLibraryId(int id) {
        boolean isIdValid = false;
        try {
            if (id > 0) {
                for (int i = 0; i < library.length; i++) {
                    if (id == library[i].getLibraryId()) {
                        String librarianName = library[i].getLibrarianName();
                        System.out.println("The Library id " + id + " and its librarian are" + librarianName);
                        isIdValid = true;
                    }
                }
            }
            if (isIdValid == false) {
                throw new LibraryNameNotFoundException("LibraryName Not found bcz LibraryId is not correct!");
            }
        } catch (LibraryNameNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


    //updateLibraryLocationByLibraryName
    @Override
    public void updateLibraryLocationByLibraryName(String updateLocation, String libraryName) {
        boolean isLibraryNameValid = false;
        try {
            if (libraryName != null && !libraryName.isEmpty()) {
                for (int i = 0; i < library.length; i++) {
                    String existingLocation = library[i].getLibraryLocation();
                    if (libraryName.equals(library[i].getLibraryName())) {
                        library[i].setLibraryLocation(updateLocation);
                        System.out.println("The existing location " + existingLocation + " is updated to:" + library[i].getLibraryLocation());
                        isLibraryNameValid = true;
                    }
                }
            }
            if (isLibraryNameValid == false) {
                throw new UpdatedLibraryLocationNotFoundException("LibraryLocation NOT updated bcz LibraryName is not correct!");
            }
        } catch (UpdatedLibraryLocationNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


    //updateLibrarianNameByLibraryId
    @Override
    public void updateLibrarianNameByLibraryId(String updateLibrarianName, int LibraryId) {
        boolean isLibraryIdValid = false;
        try {
            if (LibraryId > 0) {
                for (int i = 0; i < library.length; i++) {
                    String existingLibrarianName = library[i].getLibrarianName();
                    if (LibraryId == library[i].getLibraryId()) {
                        library[i].setLibrarianName(updateLibrarianName);
                        System.out.println("The existing librarian Name " + existingLibrarianName + " is updated to " + library[i].getLibrarianName());
                        isLibraryIdValid = true;
                    }
                }
            }
            if (isLibraryIdValid == false) {
                throw new UpdatedLibraryNameNotFoundException("LibraryName Not updated bcz LibraryId is Not correct!");
            }
        } catch (UpdatedLibraryNameNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }



    //updateTotalBooksByLibraryName
    @Override
    public void updateTotalBooksByLibraryName(int updateTotalBooks, String libraryName) {
        boolean isLibraryNameValid = false;
        try {
            if (libraryName != null && !libraryName.isEmpty()) {
                for (int i = 0; i < library.length; i++) {
                    int existingbook = library[i].getTotalbooks();
                    if (libraryName.equals(library[i].getLibraryName())) {
                        library[i].setTotalbooks(updateTotalBooks);
                        System.out.println("The existing book " + existingbook + " is updated to " + library[i].getTotalbooks());
                        isLibraryNameValid = true;
                    }
                }
            }
            if (isLibraryNameValid == false) {
                throw new UpdatedTotalBooksNotFoundException("The TotalBooks is Not Updated bcz LibrayName is Not correct!");
            }

        } catch (UpdatedTotalBooksNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


        //deleteLibraryNameByLibraryId
    @Override
    public void deleteLibraryNameByLibraryId(int id) {
        boolean isLibraryIdValid = false;
        try {
            if (id > 0) {
                for (int i = 0; i < library.length; i++) {
                    if (id == library[i].getLibraryId()) {
                        library[i].setLibraryName(null);
                        System.out.println("The library id" + id + " and its name " + library[i].getLibraryName());
                        isLibraryIdValid = true;
                    }
                }
            }
            if (isLibraryIdValid == false) {
                throw new DeleteLibraryNameNotFoundException("LibraryName is Not deleted bcz LibraryId is not correct!");
            }
        } catch (DeleteLibraryNameNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }

    //deleteLibraryLocationByLibraryName
    @Override
    public void deleteLibraryLocationByLibraryName(String name) {
        boolean isLibraryNameValid = false;
        try {
            if (name != null && !name.isEmpty()) {
                for (int i = 0; i < library.length; i++) {
                    if (name.equals(library[i].getLibraryName())) {
                        library[i].setLibraryLocation(null);
                        System.out.println("The Library name " + name + " its location is" + library[i].getLibraryLocation());
                        isLibraryNameValid = true;
                    }
                }
            }
            if (isLibraryNameValid == false) {
                throw new DeleteLibraryLocationNotFoundException("LibraryLocation unable to delete bcz LibraryName doesn't match with the original content!");
            }
        } catch (DeleteLibraryLocationNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


    //deleteTotalBookByLibraryId
    @Override
    public void deleteTotalBookByLibraryId(int id) {
        boolean isLibraryIdValid = false;
        try {
            if (id > 0) {
                for (int i = 0; i < library.length; i++) {
                    if (id == library[i].getLibraryId()) {
                        library[i].setTotalbooks(0);
                        System.out.println("The LibraryId " + id + " total book list is" + library[i].getTotalbooks());
                        isLibraryIdValid = true;

                    }
                }
            }
            if (isLibraryIdValid == false) {
                throw new DeleteTotalBookNotFoundException("The TotalBook Unable to delete bcz LibraryId is Not correct!");
            }
        } catch (DeleteTotalBookNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }

    //getPatientInfoById
    @Override
    public void getLibraryInfoByLibraryId(int id) {
      boolean isLibraryIdValid=false;
      try{
        if(id>0){
            for(Library library1:library){
                if(id==library1.getLibraryId()){
                    System.out.println(library1);  //Particular library details print madutthe
                    isLibraryIdValid=true;
                }
            }
        }
        if(isLibraryIdValid==false){
            throw new GetLibraryInfoNotFoundException("LibraryInfo Not found bcz LibrayId Not correct! ");
        }
    } catch (GetLibraryInfoNotFoundException e) {
          System.err.println(e.getMessage());
      }}


    //getAllDetails
    @Override
    public void getAllDetails(){
        System.out.println("---GET ALL LIBRARY DETAILS-----");
        for(Library lib:library){
            System.out.println(lib);
        }
    }
}
