package creational.builderpattern;
import creational.builderpattern.database.DataStore;
import creational.builderpattern.database.Database;
import creational.builderpattern.database.DatabaseType;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DatabaseBuilderTest {

//    @Test
//    public void testDatabaseBuilder() {
//        Database database = Database.builder()
//                .mysql()
//                .withName("test")
//                .withUrl("localhost", 8080)
//                .build();
//
//        assertNotNull(database, "If build method is called, database object should not be null");
//        assertEquals("test", database.getName(), "If name is set, on fetching it should be the same");
//        assertEquals(DatabaseType.MYSQL, database.getType(), "If mysql is set, on fetching it should be the same");
//    }


    @Test
    public void TestInvalidPort(){
        Integer port=20001;
        new Database("localhost", DatabaseType.MONGODB, "host", port, "user", "password", 1L);
    }

    @Test
    public void testSetter(){
        Database database = new Database();
        database.setHost("localhost");
        database.setPort(3306);
        assertEquals("localhost", database.getHost(), "If host setter called, host should be localhost");
    }


    @Test
    public void testHashMap(){
        Map<String,Object> map = new HashMap<>();
        map.put("host","localhost");
        map.put("port","3306");
        map.put("type",DatabaseType.MONGODB);
        Database database = new Database(map);
        assertEquals("localhost", database.getHost(), "If host setter called, host should be localhost");
        assertEquals(DatabaseType.MONGODB, database.getType(), "If host setter called, host should be localhost");
        assertEquals(3306, database.getPort(), "If port setter called, port should be 3306");


    }

    @Test
    public void testDatabaseBuilder(){
        DataStore dataStore=DataStore.builder().mySql()
//                offType(DatabaseType.MONGODB)
                .withHost("localhost").build();
//        dataStore.setHost("localhost");
//        dataStore.setPort(3306);
//        dataStore.setType(DatabaseType.MONGODB);
//        DataStore ds=dataStore.build();
        assertEquals("localhost", dataStore.getHost(), "If host setter called, host should be localhost");
        assertEquals(DatabaseType.MYSQL,
                dataStore.getType(),
                "If host setter called, host should be localhost");
    }

//    @Test(expected = RuntimeException.class)
//    public void testDatabaseBuilder2(){
//        DataStore.builder().build();
//    }


}