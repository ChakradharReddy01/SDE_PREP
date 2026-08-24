package creational.prototype;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


@Setter
@AllArgsConstructor
@Getter
public class BackgroundObject implements GraphicalObject{
    private int x,y,width,height;
    private BackgroundObjectType type;
//    private List<int> pixels=new

    @Override
    public BackgroundObject clone() {
        return new BackgroundObject(x,y,width,height,type);
    }
}
