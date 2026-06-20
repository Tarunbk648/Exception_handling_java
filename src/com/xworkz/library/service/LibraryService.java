package com.xworkz.library.service;

import com.xworkz.library.exception.DataNotValidatedexception;
import com.xworkz.library.exception.LibraryIdNotFoundException;
import com.xworkz.library.impl.LibraryDaoImpl;
import com.xworkz.library.library.Library;
import com.xworkz.library.libraryinterface.LibraryInterfaceDao;

public class LibraryService {
    LibraryInterfaceDao libraryInterface;

    public LibraryService(int size) {
        libraryInterface = new LibraryDaoImpl(size);
    }

    public boolean validateAndAddData(Library library){
            if (library != null) {
                if (library.getLibraryId() > 0 && library.getLibraryLocation() != null && library.getLibraryName() != null && library.getTotalbooks() > 0 && library.getLibrarianName() != null) {
                    return libraryInterface.addLibraryDetails(library);
                }
            }

        return false;
    }

    public void getLibraryIdByLibraryName(String name){
            if (name != null && !name.isEmpty()) {
                libraryInterface.getLibraryIdByLibraryName(name);

        }

}

    public void getLibraryLocationByLibraryName(String ref1) {
         if(ref1!=null && !ref1.isEmpty()){
             libraryInterface.getLibraryLocationByLibraryName(ref1);
         }
    }


    public void getLibrarianNameByLibraryId(int ref3) {
        if(ref3>0){
            libraryInterface.getLibrarianNameByLibraryId(ref3);
        }
    }


    public void updateLibraryLocationByLibraryName(String updateLocation, String libraryname) {
        if(libraryname!=null && !libraryname.isEmpty()){
            libraryInterface.updateLibraryLocationByLibraryName(updateLocation, libraryname);
        }

    }


    public void updateLibrarianNameByLibraryId(String name, int id) {
        if(id>0){
            libraryInterface.updateLibrarianNameByLibraryId(name, id);
        }

    }

    public void updateTotalBooksByLibraryName(int totalBook, String libraryName) {
        if(libraryName!=null && !libraryName.isEmpty()){
            libraryInterface.updateTotalBooksByLibraryName(totalBook, libraryName);
        }
    }

    public void deleteLibraryNameByLibraryId(int id1) {
        if(id1>0){
            libraryInterface.deleteLibraryNameByLibraryId(id1);
        }
    }

    public void deleteLibraryLocationByLibraryName(String n) {
        if(n!=null && !n.isEmpty()){
            libraryInterface.deleteLibraryLocationByLibraryName(n);
        }
    }

    public void deleteTotalBookByLibraryId(int i) {
        if(i>0){
            libraryInterface.deleteTotalBookByLibraryId(i);
        }
    }

    public void getLibraryInfoByLibraryId(int u) {
        if(u>0){
            libraryInterface.getLibraryInfoByLibraryId(u);
        }
    }

    public void getAllDetails() {
        libraryInterface.getAllDetails();
    }
}
