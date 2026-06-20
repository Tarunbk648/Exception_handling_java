package com.xworkz.library.libraryinterface;

import com.xworkz.library.library.Library;

public interface LibraryInterfaceDao {
    boolean addLibraryDetails(Library library);
    void getLibraryIdByLibraryName(String name);
    void getLibraryLocationByLibraryName(String name);
    void getLibrarianNameByLibraryId(int id);
    void updateLibraryLocationByLibraryName(String updateLocation, String libraryName);
    void updateLibrarianNameByLibraryId(String updateLibrarianName, int LibraryId);
    void updateTotalBooksByLibraryName(int updateTotalBooks, String libraryName);
    void deleteLibraryNameByLibraryId(int id);
    void deleteLibraryLocationByLibraryName(String name);
    void deleteTotalBookByLibraryId(int id);
    void getLibraryInfoByLibraryId(int id);
    void getAllDetails();

}
