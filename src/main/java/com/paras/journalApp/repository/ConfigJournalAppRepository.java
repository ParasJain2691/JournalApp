package com.paras.journalApp.repository;

import com.paras.journalApp.entity.ConfigJournalAppEntity;
import com.paras.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ConfigJournalAppRepository extends MongoRepository<ConfigJournalAppEntity, ObjectId> {

}
