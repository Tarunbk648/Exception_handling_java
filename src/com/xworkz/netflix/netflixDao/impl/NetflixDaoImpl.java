package com.xworkz.netflix.netflixDao.impl;

import com.xworkz.netflix.exception.NetflixHeroinsNotFoundException;
import com.xworkz.netflix.exception.NetflixMovieHerosNotFoundException;
import com.xworkz.netflix.exception.NetflixMovieNotFoundNotFoundException;
import com.xworkz.netflix.neflix.Netflix;
import com.xworkz.netflix.netflixDao.NetflixDao;

public class NetflixDaoImpl implements NetflixDao {
    Netflix[] netflix;
    int index;

    public NetflixDaoImpl(int size) {
        System.out.println("Implementation class constructor...");
        netflix = new Netflix[size];

    }

    @Override
    public boolean addNetflixDetails(Netflix netflix) {
        boolean isDataAdded = false;
        boolean isIdValid = false;
        boolean isMovieNameValid = false;
        boolean isHerosValid = false;
        boolean isHeroinsValid = false;

        int id = netflix.getNetflix_id();
        if (id > 0) {
            isIdValid = true;
        }

        String name = netflix.getMovie_name();
        if (name != null && !name.isEmpty()) {
            isMovieNameValid = true;
        }

        String[] heros = netflix.getHeros();
        if (heros != null) {
            isHerosValid = true;
        }

        String[] heroins = netflix.getHeroins();
        if (heroins != null) {
            isHeroinsValid = true;
        }

        System.out.println(isIdValid);
        System.out.println(isMovieNameValid);
        System.out.println(isHerosValid);
        System.out.println(isHeroinsValid);

        if (isIdValid && isMovieNameValid && isHerosValid && isHerosValid) {
            this.netflix[index++] = netflix;
            isDataAdded = true;
        }
        return isDataAdded;
    }

    @Override
    public void getMovieNameById(int id) {
        boolean isIdValid = false;
        if (id > 0) {
            try {
                for (int i = 0; i < netflix.length; i++) {
                    if (id == netflix[i].getNetflix_id()) {
                        String movie = netflix[i].getMovie_name();
                        System.out.println("The Id" + id + " its movie is " + movie);
                        isIdValid = true;
                    }
                }
                if (isIdValid == false) {
                    throw new NetflixMovieNotFoundNotFoundException("Movie name not found bcz of invalid id");
                }
            } catch (NetflixMovieNotFoundNotFoundException e) {
                System.err.println(e.getMessage());
            }
        }

    }

    @Override
    public void getHerosByMovieName(String name) {
        boolean isNameValid = false;
        try {
            if (name != null && !name.isEmpty()) {
                for (int i = 0; i < netflix.length; i++) {
                    if (name.equals(netflix[i].getMovie_name())) {
                        String[] heros = netflix[i].getHeros();
                        for (String hero : heros) {
                            System.out.println(hero);
                        }

                        isNameValid = true;
                    }
                }

            }


            if (isNameValid == false) {
                throw new NetflixMovieHerosNotFoundException("Heros not found bcz Movie name is not valid");
            }
        } catch (NetflixMovieHerosNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }

    @Override
    public void getHeroinsNameById(int id) {
        boolean isIdValidated = false;
        try {
            if (id > 0) {
                for (int i = 0; i < netflix.length; i++) {
                    if (id == netflix[i].getNetflix_id()) {
                        String[] heroins = netflix[i].getHeroins();
                        for (String beauty : heroins) {
                            System.out.println(beauty);
                        }
                        isIdValidated = true;
                    }
                }

            }
            if (isIdValidated == false) {
                throw new NetflixHeroinsNotFoundException("Heroins name not found bcz Id is NOT CORRECT!");
            }
        } catch (NetflixHeroinsNotFoundException e) {
            System.err.println(e.getMessage());
        }
    }


    @Override
    public void getDetails() {
        System.out.println("----GET ALL NETFLIX DETAILS----");
        for (Netflix netflix1 : netflix) {
            System.out.println(netflix1);
        }
    }
}
