public class LGProjectorAdapter implements Projector
{
    private LGProjector lgprojector;

    public LGProjector (LGProjector lgprojector)
    {
        this.lgprojector = lgprojector;
    }

    public void turnOn()
    {
        lgProjecor.enable(0);
    }
}