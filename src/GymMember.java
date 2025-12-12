/**
 * Root class for the Gym app.An abstract class that contains the common
 * attributes and methods for all types of gym members.
 * The methods and fundtions can be acced by the derived classes.
 * 
 * @author: Shaurabh Koirala
 * @version: 1.0
 */

public abstract class GymMember {

  protected int id;
  protected String name;
  protected String location;
  protected String phone;
  protected String email;
  protected String gender;
  protected String DOB;
  protected String membershipStartDate;
  protected int attendance;
  protected double loyaltyPoints;
  protected boolean isActiveStatus;

  /**
   * * Constructor for GymMember class.
   * 
   * @param id                  this is the id of the member which is unique for
   *                            each member.
   * @param name                this include the name of the member.
   * @param location            this include the location of the member.
   * @param phone               this include the phone number of the member.
   * @param email               this include the email of the member.
   * @param gender              this is the gender of the member.
   * @param DOB                 this is the date of birth of the member.
   * @param membershipStartDate this is the date when the member joined the gym.
   */

  public GymMember(int id, String name, String location, String phone, String email, String gender,
      String DOB, String membershipStartDate) {

    this.id = id;
    this.name = name;
    this.location = location;
    this.phone = phone;
    this.email = email;
    this.gender = gender;
    this.DOB = DOB;
    this.membershipStartDate = membershipStartDate;
    this.isActiveStatus = false;
    this.attendance = 0;
    this.loyaltyPoints = 0.0;

  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getLocation() {
    return location;
  }

  public String getPhone() {
    return phone;
  }

  public String getEmail() {
    return email;
  }

  public String getGender() {
    return gender;
  }

  public String getDOB() {
    return DOB;
  }

  public String getMembershipStartDate() {
    return membershipStartDate;
  }

  public int getAttendance() {
    return attendance;
  }

  public double getLoyaltyPoints() {
    return loyaltyPoints;
  }

  public boolean getIsActiveStatus() {
    return isActiveStatus;
  }

  /**
   * * Abstract method to mark attendance.
   * This method will be implemented in the derived classes.
   */
  public abstract void markAttendance();

  /**
   * this method used in activating the membership of the member.
   * It sets the isActiveStatus to true.
   * 
   */
  public void activateMembership() {
    isActiveStatus = true;
  }

  /**
   * This method used in deactivating the membership of the member.
   * It sets the isActiveStatus to false.
   */
  public void deactivateMembership() {
    if (isActiveStatus) {
      this.isActiveStatus = false;
    }
  }

  /**
   * This method used in resetting the membership of the member.
   * It sets the isActiveStatus to false, attendance to 0 and loyaltyPoints to
   * 0.0.
   */
  public void resetMember() {
    this.isActiveStatus = false;
    this.attendance = 0;
    this.loyaltyPoints = 0.0;
  }

  /**
   * this method used in displaying the details of the member.
   */
  public void display() {
    System.out.println("ID: " + id);
    System.out.println("Name: " + name);
    System.out.println("Location: " + location);
    System.out.println("Phone: " + phone);
    System.out.println("Email: " + email);
    System.out.println("Gender: " + gender);
    System.out.println("DOB: " + DOB);
    System.out.println("Membership Start Date: " + membershipStartDate);
    System.out.println("Attendance: " + attendance);
    System.out.println("Loyalty Points: " + loyaltyPoints);
    System.out.println("Is Active Status: " + isActiveStatus);
  }
}
