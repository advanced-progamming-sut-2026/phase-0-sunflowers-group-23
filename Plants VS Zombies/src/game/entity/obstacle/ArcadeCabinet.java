package game.entity.obstacle;

//>>> its the cabinet that arcade zombie pushes

public class ArcadeCabinet {
    private int hitPoints;
    private InitialPause initialPause;
    private String jamStyle;
    private String PopAnimDeathAnim;


    //>>> helper inner classes :

    public static class InitialPause{
        public int max;
        public int min;

        public InitialPause(int max, int min) {
            this.max = max;
            this.min = min;
        }
    }
}
