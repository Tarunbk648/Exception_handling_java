package com.xworkz.netflix;

import com.xworkz.netflix.netflixDao.impl.NetflixDaoImpl;
import com.xworkz.netflix.neflix.Netflix;
import com.xworkz.netflix.netflixDao.NetflixDao;
import com.xworkz.netflix.service.NetflixService;

import java.util.Scanner;

public class NetflixExecutor {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the number of data to be added");
        int size= sc.nextInt();
        NetflixService netflixService=new NetflixService(size);

        for(int i=0; i<size; i++){
         Netflix netflix=new Netflix();

            System.out.println("Enter the netflix id");
            int id= sc.nextInt();
            netflix.setNetflix_id(id);
            sc.nextLine();

            System.out.println("Enter the movie names");
            String name= sc.nextLine();
            netflix.setMovie_name(name);

            System.out.println("Enter heros names:");
            String input = sc.nextLine();
            String[] heros = input.split(",");  //here split("-")--> inside(-)this symbol is only used to split the string whenever this symbol occurs in the string values(input values) NOT TO PRINT IN A CONSOLE
            netflix.setHeros(heros);

            //split("-") tells Java--->"Whenever you find a -(symbol), cut the string there." --->So Java takes:--->Ram-Charan-Varun--->and cuts at each - ---->Ram | Charan | Varun--->
            //Then it creates an array:
            //heros[0] = "Ram";
            //heros[1] = "Charan";
            //heros[2] = "Varun";

            //That's why your output is:
            //Ram
            //Charan
            //Varun




            //You entered--->Ram Charan Varun-->Code is still--->String[] heros = input.split("-");--->Now Java looks for (-) but cannot find any.
            //Since there is nothing to split on, the whole string becomes one element:
            //heros[0] = "Ram Charan Varun";

            //Array contents only one element treated three word as one value
            //["Ram Charan Varun"]


            System.out.println("Enter the Heroins names");
            String heroins=sc.nextLine();
            String[] beauties=heroins.split(",");
            netflix.setHeroins(beauties);

            netflixService.validateNetflixData(netflix);
        }
        String yesOrNo=null;

        do{
            System.out.println("Press 1 to getMovieNameById");
            System.out.println("Press 2 to getHerosByMovieName");
            System.out.println("Press 3 to getHeroinsNameById");
            System.out.println("Press 4 to getAllDetails");

            int option= sc.nextInt();
            sc.nextLine();
            switch (option){
                case 1:
                    System.out.println("Enter a NetflixId to get MovieName");
                    int netflixid= sc.nextInt();
                    netflixService.getMovieNameById(netflixid);
                    sc.nextLine();
                    break;

                case 2:
                    System.out.println("Enter the MovieName to get Heros");
                    String movieName=sc.nextLine();
                    netflixService.getHerosByMovieName(movieName);
                    break;

                case 3:
                    System.out.println("Enter the id to getHeroins");
                    int id=sc.nextInt();
                    netflixService.getHeroinsNameById(id);
                    sc.nextLine();
                    break;

                case 4:
                    netflixService.getDetails();
                    break;


                default:
                    System.out.println("Please enter the valid option");

            }
            System.out.println("Do you want to continue?yesOrno");
            yesOrNo=sc.next();

        }while (yesOrNo.equalsIgnoreCase("yes"));
            sc.close();

    }
}
