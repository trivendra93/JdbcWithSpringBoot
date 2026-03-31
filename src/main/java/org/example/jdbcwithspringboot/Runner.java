package org.example.jdbcwithspringboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Runner implements CommandLineRunner {
    @Autowired
    private TempleDao templeDao;
    @Override
    public void run(String... args) throws Exception {


        Temple t=new Temple();
//        t.setTid(9);
//        t.setTname("badrachalam");
//        templeDao.insert(t);
        System.out.println("runs successfully");
//        t.setTname("golentemple");
//        templeDao.update(t,7);
        System.out.println("updated successfully");
        //templeDao.updatemethod(5);
        System.out.println("------ GET ALL ------");
        templeDao.getAll().forEach(System.out::println);
    }

}
