public abstract class Church {
    // All churches have a name and some sort of assembly
    private Schedule assemblySchedule;
    private String name;

    public Church(String name, Schedule assemblySchedule) {
        this.name = name;
        this.assemblySchedule = assemblySchedule;
    }

    // To be implemented in subclasses
    public abstract String getAssemblySchedule();

    // Helper method to access the object when displaying schedule
    public Schedule getAssemblyObj() {
        return assemblySchedule;
    }

    public String getName() {
        return name;
    }
}