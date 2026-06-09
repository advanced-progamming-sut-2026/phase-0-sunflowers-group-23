package common.model.offset;

public class ShadowOffset extends Offset{
    public double z;

    public ShadowOffset(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }
}
// >>> This class is for Rendering game, and it gets used in RenderComponent in game.component
