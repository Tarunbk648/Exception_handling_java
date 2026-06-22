package com.xworkz.netflix.netflixDao;

import com.xworkz.netflix.neflix.Netflix;

public interface NetflixDao {
    boolean addNetflixDetails(Netflix netflix);
    void getMovieNameById(int id);
    void getHerosByMovieName(String name);
    void getHeroinsNameById(int id);
    void getDetails();
}
