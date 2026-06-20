package com.xworkz.library.library;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Library {
    private int libraryId;
    private String libraryName;
    private String libraryLocation;
    private int  totalbooks;
    private String librarianName;


}
