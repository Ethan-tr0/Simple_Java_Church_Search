public class CatholicChurch extends ApostolicChurch {
    public CatholicChurch(String name, Schedule assemblySchedule, Schedule confessionSchedule) {
        super(name, assemblySchedule, confessionSchedule);
    }

    @Override
    public String getAssemblySchedule() {
        return "Catholic Mass schedule: " + this.getAssemblyObj();
    }

}