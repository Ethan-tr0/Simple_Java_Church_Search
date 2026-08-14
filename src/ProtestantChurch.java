public class ProtestantChurch extends Church {
    public ProtestantChurch(String name, Schedule assemblySchedule) {
        super(name, assemblySchedule);
    }

    @Override
    public String getAssemblySchedule() {
        return "Assembly schedule: " + this.getAssemblyObj();
    }
}