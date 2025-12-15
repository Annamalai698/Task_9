package org.example;


import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class mongodb {
    public static void main(String[] args) {
        try(MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017")){
            MongoDatabase mongoDatabase = mongoClient.getDatabase("task_db");
            MongoCollection<Document> collection = mongoDatabase.getCollection("products");
            System.out.println("Connected Successfully!");
            for (Document doc : collection.find()) {
                System.out.println(doc.toJson());
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }
}

