public abstract class ApostolicChurch extends Church {
    private Schedule confessionSchedule;

    // All apostolic churches have some confession and a schedule for it
    public ApostolicChurch(String name, Schedule assemblySchedule, Schedule confessionSchedule) {
        super(name, assemblySchedule);
        this.confessionSchedule = confessionSchedule;
    }

    public String getConfessionSchedule() {
        return "Confession schedule: " + confessionSchedule;
    }
}