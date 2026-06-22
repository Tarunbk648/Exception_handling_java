package com.xworkz.netflix.service;

import com.xworkz.netflix.neflix.Netflix;
import com.xworkz.netflix.netflixDao.NetflixDao;
import com.xworkz.netflix.netflixDao.impl.NetflixDaoImpl;

public class NetflixService {
    NetflixDao netflixDao;

    public NetflixService(int size){
        netflixDao= new NetflixDaoImpl(size);

    }

    public boolean validateNetflixData(Netflix netflix){
        if(netflix!=null){
            if(netflix.getNetflix_id()>0 && netflix.getMovie_name()!=null && netflix.getHeros()!=null && netflix.getHeroins()!=null){
                return netflixDao.addNetflixDetails(netflix);
            }
        }
        return false;
    }

    public void getMovieNameById(int id){
        if(id>0){
            netflixDao.getMovieNameById(id);
        }
    }

    public void getHerosByMovieName(String name){
        if(name!=null && !name.isEmpty()){
            netflixDao.getHerosByMovieName(name);
        }
    }

    public void getHeroinsNameById(int id){
        if(id>0){
            netflixDao.getHeroinsNameById(id);
        }
    }


    public void getDetails(){
        netflixDao.getDetails();
    }
}
