public class OrthodoxChurch extends ApostolicChurch {
    public OrthodoxChurch(String name, Schedule assemblySchedule, Schedule confessionSchedule) {
        super(name, assemblySchedule, confessionSchedule);
    }

    @Override
    public String getAssemblySchedule() {
        return "Divine Liturgy schedule: " + this.getAssemblyObj();
    }
}