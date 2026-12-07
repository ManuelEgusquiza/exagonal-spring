package com.acme.payment.infrastructure.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.ReactiveMongoDatabaseFactory;
import org.springframework.data.mongodb.ReactiveMongoTransactionManager;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;
import org.springframework.transaction.reactive.TransactionalOperator;

@Configuration
@EnableReactiveMongoRepositories(
        basePackages = {
                "com.acme.payment.infrastructure.persistence.repository",
                "com.acme.payment.infrastructure.security"
        }
)
public class MongoConfiguration {

        /*@Bean
        public ReactiveMongoTransactionManager transactionManager(ReactiveMongoDatabaseFactory dbFactory) {
                return new ReactiveMongoTransactionManager(dbFactory);
        }*/

}
