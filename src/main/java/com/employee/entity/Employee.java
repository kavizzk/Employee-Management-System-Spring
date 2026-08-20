package com.employee.entity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
@Entity
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message="Name is required")
	private String name;

	@Email(message="Enter valid email")
	@NotBlank(message="Email is required")
	@Column(unique = true)
	private String email;

	@Pattern(regexp="^[0-9]{10}$",message="Phone must contain 10 digits")
	private String phone;

	@NotBlank(message="Department is required")
	private String department;

	@NotBlank(message="Designation is required")
	private String designation;

	private LocalDate joiningDate;

	@Positive(message="Salary must be greater than zero")
	private Double salary;
	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
	private List<LeaveRequest> leaveRequests = new ArrayList<>();
	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
	private List<AssetRequest> assetRequests = new ArrayList<>();
	public Employee() {
	}
	public Employee(Integer id, String name, String email, String phone, String department,String designation, LocalDate joiningDate, Double salary) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.department = department;
		this.designation = designation;
		this.joiningDate = joiningDate;
		this.salary = salary;
	}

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public LocalDate getJoiningDate() {
		return joiningDate;
	}

	public void setJoiningDate(LocalDate joiningDate) {
		this.joiningDate = joiningDate;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public List<LeaveRequest> getLeaveRequests() {
		return leaveRequests;
	}

	public void setLeaveRequests(List<LeaveRequest> leaveRequests) {
		this.leaveRequests = leaveRequests;
	}

	public List<AssetRequest> getAssetRequests() {
		return assetRequests;
	}

	public void setAssetRequests(List<AssetRequest> assetRequests) {
		this.assetRequests = assetRequests;
	}
}
