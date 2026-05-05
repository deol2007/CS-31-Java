/***************************************************************************
* Name: Sarika Deol
* Project 2: Manage a list of courses
* Date: 10/27/2025
* Description: Course class that encapsulates id, units and title for a course.
***************************************************************************/
import java.util.Objects;

//class to represent a course with id, number of units and title
public class Course {
    private String id;
    private int units;
    private String title;
    private static int count = 0;

    // constructor initializes empty course and increments count
    public Course() {
        this("", 0, "");
    }

    /** Construct a course with given id, units and title.
     * @param id course identifier
     * @param units number of units
     * @param title course title
     */
    public Course(String id, int units, String title) {
        this.id = id;
        this.units = units;
        this.title = title;
        count++;
    }

    //get the course id
    public String getId() { return id; }

    //get number of units.
    public int getUnits() { return units; }

    //get course title
    public String getTitle() { return title; }

    //set course id
    public void setId(String id) { this.id = id; }

    //set number of units
    public void setUnits(int units) { this.units = units; }

    //set course title
    public void setTitle(String title) { this.title = title; }

    //returns the number of Course instances created
    public static int getCount() { return count; }

    //produce a single-line representation suitable for printing
    @Override
    public String toString() {
        return id + " " + units + " " + title;
    }

    //produce a line suitable for writing back to courses.txt
    public String toFileString() {
        return id + " " + units + " " + title;
    }

    //equals method
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return units == course.units && Objects.equals(id, course.id) && Objects.equals(title, course.title);
    }
    //haskCode method
    @Override
    public int hashCode() {
        return Objects.hash(id, units, title);
    }
}
