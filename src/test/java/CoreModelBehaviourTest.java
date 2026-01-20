import org.junit.Test;
import universityenrollmentsystem.Person;
import universityenrollmentsystem.Student;

import static org.junit.Assert.assertEquals;

public class CoreModelBehaviourTest {
    @Test

    public void testPersonSurname(){
        Person p1=new Person("Alice","Brown");
        assertEquals("Brown",p1.getSurname());
        p1.setSurname("Smith");
        assertEquals("Smith",p1.getSurname());


    }

    @Test
    public void testStudentConstructor(){
        Student s1=new Student("Ravindu","Ranasinghe");
        s1.setCourseTitle("CS");
        assertEquals("CS",s1.getCourseTitle());
        s1.setModulesEnrolled(4);
        assertEquals(4,s1.getModulesEnrolled());
        
    }
}
