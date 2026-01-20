package universityenrollmentsystem;

public class CourseCoordinator extends Person{
    private String facultyName;
    private String mainProgramme;
    private int maxAdvisees;

    public CourseCoordinator(String name,String surname){
        super(name,surname);
    }

    @Override

    public String getName(){
        return super.getName();
    }
    @Override
    public void setName(String name){
        super.setName(name);
    }
    @Override

    public String getSurname(){
        return super.getSurname();
    }
    @Override
    public void setSurname(String surname){
        super.setSurname(surname);
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public String getMainProgramme() {
        return mainProgramme;
    }

    public void setMainProgramme(String mainProgramme) {
        this.mainProgramme = mainProgramme;
    }

    public int getMaxAdvisees() {
        return maxAdvisees;
    }

    public void setMaxAdvisees(int maxAdvisees) {
        this.maxAdvisees = maxAdvisees;
    }

    @Override

    public String toString(){
        return "CourseCoordinator{Name:"+getName()+" "+
                "Surname:"+getSurname()+" "+
                "Faculty Name:"+facultyName+" "+
                "Main programme:"+mainProgramme+" "+
                "Max advisees:"+maxAdvisees+"}";
    }


    }

