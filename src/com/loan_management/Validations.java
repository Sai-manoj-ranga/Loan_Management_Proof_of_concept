
package com.loan_management;

public class Validations {

    private int age;
    private String gender;
    private String mobile_Number;
    private String email_Id;
    private String aadhar_Number;
    private String pan_Number;
    private int credit_Score;
    private double salary;
    private double landArea;
    private String businessName;
    private String businessType;
    private String businessRegistration;
    private int businessExperience;
    private double annualTurnover;
    private String qualification;
    private String studName;
    private String courseName;
    private String institutionName;
    private String studyLocation;
    private double percentage;
    private int courseDuration;
    private String coApplicantName;
    private double coApplicantSalary;
    private int coApplicantCreditScore;
    private String vBrand;
    private String vModel;
    private String showRoomAdmin;
    private String showLocation;
    
    
    public String getShowRoomAdmin() {
		return showRoomAdmin;
	}

	public void setShowRoomAdmin(String showRoomAdmin) {
		this.showRoomAdmin = showRoomAdmin;
	}

	public String getShowLocation() {
		return showLocation;
	}

	public void setShowLocation(String showLocation) {
		this.showLocation = showLocation;
	}

	public String getvBrand() {
		return vBrand;
	}

	public void setvBrand(String vBrand) {
		this.vBrand = vBrand;
	}

	public String getvModel() {
		return vModel;
	}

	public void setvModel(String vModel) {
		this.vModel = vModel;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getInstitutionName() {
		return institutionName;
	}

	public void setInstitutionName(String institutionName) {
		this.institutionName = institutionName;
	}

	public String getStudyLocation() {
		return studyLocation;
	}

	public void setStudyLocation(String studyLocation) {
		this.studyLocation = studyLocation;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public int getCourseDuration() {
		return courseDuration;
	}

	public void setCourseDuration(int courseDuration) {
		this.courseDuration = courseDuration;
	}

	public String getCoApplicantName() {
		return coApplicantName;
	}

	public void setCoApplicantName(String coApplicantName) {
		this.coApplicantName = coApplicantName;
	}

	public double getCoApplicantSalary() {
		return coApplicantSalary;
	}

	public void setCoApplicantSalary(double coApplicantSalary) {
		this.coApplicantSalary = coApplicantSalary;
	}

	public int getCoApplicantCreditScore() {
		return coApplicantCreditScore;
	}

	public void setCoApplicantCreditScore(int coApplicantCreditScore) {
		this.coApplicantCreditScore = coApplicantCreditScore;
	}

	public String getBusinessName() {
		return businessName;
	}

	public void setBusinessName(String businessName) {
		this.businessName = businessName;
	}

	public String getBusinessType() {
		return businessType;
	}

	public void setBusinessType(String businessType) {
		this.businessType = businessType;
	}

	public String getBusinessRegistration() {
		return businessRegistration;
	}

	public void setBusinessRegistration(String businessRegistration) {
		this.businessRegistration = businessRegistration;
	}

	public int getBusinessExperience() {
		return businessExperience;
	}

	public void setBusinessExperience(int businessExperience) {
		this.businessExperience = businessExperience;
	}

	public double getAnnualTurnover() {
		return annualTurnover;
	}

	public void setAnnualTurnover(double annualTurnover) {
		this.annualTurnover = annualTurnover;
	}

	public double getLandArea() {
		return landArea;
	}

	public void setLandArea(double landArea) {
		this.landArea = landArea;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public int getAge() {
        return age;
    }

    public boolean setAge(int age) {
        if (age >=18 && age <= 75) {
            this.age = age;
            return true;
        }
        return false;
    }

    public String getGender() {
        return gender;
    }

    public boolean setGender(String gender) {
        if (gender != null &&
            (gender.equalsIgnoreCase("Male") ||
             gender.equalsIgnoreCase("Female") ||
             gender.equalsIgnoreCase("Trans"))) {

            this.gender = gender;
            return true;
        }
        return false;
    }

    public String getMobile_Number() {
        return mobile_Number;
    }

    public boolean setMobile_Number(String mobile_Number) {
        if (mobile_Number != null &&
            mobile_Number.matches("[6-9][0-9]{9}")) {

            this.mobile_Number = mobile_Number;
            return true;
        }
        return false;
    }

    public String getEmail_Id() {
        return email_Id;
    }

    public boolean setEmail_Id(String email_Id) {
        if (email_Id != null &&
            email_Id.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            this.email_Id = email_Id;
            return true;
        }
        return false;
    }

    public String getAadhar_Number() {
        return aadhar_Number;
    }

    public boolean setAadhar_Number(String aadhar_Number) {
        if (aadhar_Number != null &&
            aadhar_Number.matches("[2-9][0-9]{11}")) {

            this.aadhar_Number = aadhar_Number;
            return true;
        }
        return false;
    }

    public String getPan_Number() {
        if (pan_Number != null) {
            return pan_Number;
        }
        return null;
    }

    public boolean setPan_Number(String pan_Number) {
        if (pan_Number != null &&
            pan_Number.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {

            this.pan_Number = pan_Number;
            return true;
        }
        return false;
    }
	public int getCredit_Score() {
		return credit_Score;
	}
	public boolean setCredit_Score(int credit_Score) {
		if(credit_Score>300&&credit_Score<=900) {
			this.credit_Score = credit_Score;	
			return true;
		}
		return false;
	}

	public String getStudName() {
		return studName;
	}

	public void setStudName(String studName) {
		this.studName = studName;
	}
}
