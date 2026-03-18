import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

public class Project {

    private Integer id;
    private String name;
    private String description;
    private Double budget;
    private Date startDate;
    private Date endDate;
    private Set<Employee> employees = new HashSet<>();
    
    //Constructors
    public Project() {
    }
    public Project(Integer id, String name, Double budget, Date startDate, Date endDate) {
        this.id = id;
        this.name = name;
        this.budget = budget;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    //Getters and Setters
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Double getBudget() {
        return budget;
    }
    public void setBudget(Double budget) {
        this.budget = budget;
    }
    public Date getStartDate() {
        return startDate;
    }
    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }
    public Date getEndDate() {
        return endDate;
    }
    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    public Set<Employee> getEmployees() {
        return employees;
    }
    public void setEmployees(Set<Employee> employees) {

        this.employees = employees;
    }
    

    //toString and hashCode and equals
    @Override
    public String toString() {
        return "Project [budget=" + budget + ", endDate=" + endDate + ", id=" + id + ", name=" + name + ", startDate=" + startDate + "]";
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Project other = (Project) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }
}
