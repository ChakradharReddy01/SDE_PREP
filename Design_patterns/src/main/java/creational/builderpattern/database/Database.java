package creational.builderpattern.database;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@NoArgsConstructor
@Setter
@Getter
public class Database {
    private String name;
    private String host;
    private int port;
    private String user;
    private String password;
    private Long id;
    private DatabaseType type;




    public Database(String name, DatabaseType type, String host, int port, String user, String password, Long id) {

        this.host = host;

        if(port>2000){ //Constructor is wrong place for the validation
            throw new RuntimeException("Port must be less than or equal to 2000");
        }
        this.name = name;
        this.type = type;
        this.port = port;
        this.user = user;
        this.password = password;
        this.id = id;
    }



    //    TeleScoping pattern.......
    // Antipattern
    public Database(String host,Integer port,DatabaseType type){
        new Database(null,type,host,port,null,null,null);
    }


    public Database(DatabaseType type){
        new Database(null,null,type);
    }


    public Database(Map<String,Object> map){
        this.host=   (String) map.get("host");//.toString();
//        this.port=Integer.parseInt(map.get("port").toString());
        this.port=(Integer)map.get("port");
        this.type=(DatabaseType)map.get("type");


    }


}
