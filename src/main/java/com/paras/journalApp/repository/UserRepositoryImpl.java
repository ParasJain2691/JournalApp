package com.paras.journalApp.repository;

import com.paras.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public class UserRepositoryImpl {


    @Autowired
    private MongoTemplate mongoTemplate;


    public List<User> getUserForSA(){
        Query query = new Query();
        Criteria criteria1 = Criteria.where("userName").is("paras");
        Criteria criteria2 = Criteria.where("SentimentAnalysis").is(true);

        query.addCriteria(new Criteria().andOperator(criteria1, criteria2));


        List<User> users = mongoTemplate.find(query, User.class);
        return users;
    }
}
