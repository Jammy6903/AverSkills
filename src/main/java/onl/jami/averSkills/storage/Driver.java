package onl.jami.averSkills.storage;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class Driver {

    public static MongoClient client;

    public static void initDb(String uri) {
        client = MongoClients.create(uri);
    }
}
