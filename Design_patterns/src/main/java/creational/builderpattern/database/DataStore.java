package creational.builderpattern;


import lombok.Getter;
import lombok.Setter;

@Getter
public class DataStore {
    private String name;
    private String host;
    private int port;
    private String user;
    private String password;
    private Long id;
    private DatabaseType type;

    private DataStore(){

    }

    public static DataStoreBuilder builder(){
        return new DataStoreBuilder();
    }


//    @Setter
    public static class DataStoreBuilder {
        private String name;
        private String host;
        private int port;
        private String user;
        private String password;
        private Long id;
        private DatabaseType type;


        public DataStoreBuilder withHost(String host){
            this.host = host;
            return this;
        }
        public DataStoreBuilder offType(DatabaseType type){
            this.type = type;
            return this;
        }

        public DataStoreBuilder mySql(){
            this.type=DatabaseType.MYSQL;
            return this;
        }

        public DataStore build(){

            boolean isvalidate=false;
            try {
                isvalidate=validate();
            }catch (Exception e){
                throw new RuntimeException();
            }
            DataStore dataStore = new DataStore();
            dataStore.name = name;
            dataStore.host = host;
            dataStore.port = port;
            dataStore.type = type;
            return dataStore;
        }

        public boolean validate(){
            if(type==null){
                return false;
            }
            if(host==null){
                return false;
            }
            return true;
        }
    }
}
