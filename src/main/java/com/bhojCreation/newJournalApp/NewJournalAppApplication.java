package com.bhojCreation.newJournalApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
@EnableTransactionManagement
public class NewJournalAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(NewJournalAppApplication.class, args);
	}
	@Bean
	public PlatformTransactionManager transactionManager(MongoDatabaseFactory db){
		return new MongoTransactionManager(db);
	}


}
