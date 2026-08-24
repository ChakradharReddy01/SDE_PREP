package creational.builderpattern;


import lombok.Getter;
import lombok.Setter;

@Getter
public class DataStore2 {
    private String name;
    private String host;
    private int port;
    private String user;
    private String password;
    private Long id;
    private DatabaseType type;

    private DataStore2(){

    }

    public static DataStoreBuilder builder(){
        return new DataStoreBuilder();
    }


    //    @Setter
    public static class DataStoreBuilder {

        private DataStore2 dataStore;

        private DataStoreBuilder(){
            dataStore = new DataStore2();
        }


        public DataStoreBuilder withHost(String host){
            dataStore.host = host;
            return this;
        }
        public DataStoreBuilder offType(DatabaseType type){
            dataStore.type = type;
            return this;
        }

        public DataStoreBuilder mySql(){
            dataStore.type=DatabaseType.MYSQL;
            return this;
        }

        public DataStore2 build(){

            boolean isvalidate=false;
            try {
                isvalidate=validate();
            }catch (Exception e){
                throw new RuntimeException();
            }
            DataStore2 instance = new DataStore2();
            instance.name = dataStore.name;
            instance.host = dataStore.host;
            instance.port = dataStore.port;
            instance.type = dataStore.type;
            return instance;
        }

        public boolean validate(){
            if(dataStore.type==null){
                return false;
            }
            if(dataStore.host==null){
                return false;
            }
            return true;
        }
    }
}
