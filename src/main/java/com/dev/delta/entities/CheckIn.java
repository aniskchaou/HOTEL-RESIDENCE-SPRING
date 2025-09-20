package com.dev.delta.entities;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "checkins")
public class CheckIn {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// Relations
	@ManyToOne
	@JoinColumn(name = "guest_type_id")
	private GuestType guestType;

	@ManyToOne
	@JoinColumn(name = "country_id")
	private Country country;

	@ManyToOne
	@JoinColumn(name = "city_id")
	private City city;

	@ManyToOne
	@JoinColumn(name = "room_id")
	private Room room;

	@ManyToOne
	@JoinColumn(name = "customer_id")
	private Customer customer;

	// Guest info
	@NotBlank
	private String fullName;

	@Email
	private String email;

	private String phone;

	private String address;

	private String gender;

	@Min(0)
	private int age = 0;

	private String idType;
	private String idNo;

	private String nationality;

	// Check-in details
	@NotNull
	private LocalDate checkIn;

	@NotNull
	private LocalDate checkOut;

	@Min(0)
	private int durationOfStay = 0;

	@Min(0)
	private int adults = 0;

	@Min(0)
	private int kids = 0;

	private String roomPlan = "";
	private String bookedBy = "";
	private String vehicleNumber = "";
	private String remark = "";
	private String specialRequests = "";

	// Other person details (companion)
	private String nameOtherPerson;
	private String genderOtherPerson;
	@Min(0)
	private int ageOtherPerson = 0;
	private String addressOtherPerson;
	private String idNoOtherPerson;

	// Payment & status
	@Min(0)
	private double advancePayment = 0.0;
	private String paymentStatus;   // Paid, Unpaid, Partial
	private String status = "Pending"; // Checked-in, Checked-out, Cancelled

	private double deposit = 0.0;

	// Digital services
	private boolean digitalCheckin = false;
	private boolean keyCardIssued = false;
	private String wifiDetails;
	private String welcomeMessage;
	private int loyaltyPoints = 0;

	// Staff & audit
	private String staff; // Employee handling the check-in
	private LocalDateTime checkinTime;
	private String audit;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	// Constructors
	public CheckIn() {
	}

	@PrePersist
	public void onCreate() {
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
		this.checkinTime = LocalDateTime.now();
	}

	@PreUpdate
	public void onUpdate() {
		this.updatedAt = LocalDateTime.now();
	}

	// Getters & Setters ...
	// (keep your existing ones, just update names for consistency)

	@Override
	public String toString() {
		return "CheckIn{" +
				"id=" + id +
				", fullName='" + fullName + '\'' +
				", email='" + email + '\'' +
				", phone='" + phone + '\'' +
				", checkIn=" + checkIn +
				", checkOut=" + checkOut +
				", room=" + room +
				", paymentStatus='" + paymentStatus + '\'' +
				", status='" + status + '\'' +
				", createdAt=" + createdAt +
				", updatedAt=" + updatedAt +
				'}';
	}

	public Long getId() {
		return id;
	}

	public GuestType getGuestType() {
		return guestType;
	}

	public Country getCountry() {
		return country;
	}

	public City getCity() {
		return city;
	}

	public Room getRoom() {
		return room;
	}

	public Customer getCustomer() {
		return customer;
	}

	public @NotBlank String getFullName() {
		return fullName;
	}

	public @Email String getEmail() {
		return email;
	}

	public String getPhone() {
		return phone;
	}

	public String getAddress() {
		return address;
	}

	public String getGender() {
		return gender;
	}

	@Min(0)
	public int getAge() {
		return age;
	}

	public String getIdType() {
		return idType;
	}

	public String getIdNo() {
		return idNo;
	}

	public String getNationality() {
		return nationality;
	}

	public @NotNull LocalDate getCheckIn() {
		return checkIn;
	}

	public @NotNull LocalDate getCheckOut() {
		return checkOut;
	}

	@Min(0)
	public int getDurationOfStay() {
		return durationOfStay;
	}

	@Min(0)
	public int getAdults() {
		return adults;
	}

	@Min(0)
	public int getKids() {
		return kids;
	}

	public String getRoomPlan() {
		return roomPlan;
	}

	public String getBookedBy() {
		return bookedBy;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public String getRemark() {
		return remark;
	}

	public String getSpecialRequests() {
		return specialRequests;
	}

	public String getNameOtherPerson() {
		return nameOtherPerson;
	}

	public String getGenderOtherPerson() {
		return genderOtherPerson;
	}

	@Min(0)
	public int getAgeOtherPerson() {
		return ageOtherPerson;
	}

	public String getAddressOtherPerson() {
		return addressOtherPerson;
	}

	public String getIdNoOtherPerson() {
		return idNoOtherPerson;
	}

	@Min(0)
	public double getAdvancePayment() {
		return advancePayment;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public String getStatus() {
		return status;
	}

	public double getDeposit() {
		return deposit;
	}

	public boolean isDigitalCheckin() {
		return digitalCheckin;
	}

	public boolean isKeyCardIssued() {
		return keyCardIssued;
	}

	public String getWifiDetails() {
		return wifiDetails;
	}

	public String getWelcomeMessage() {
		return welcomeMessage;
	}

	public int getLoyaltyPoints() {
		return loyaltyPoints;
	}

	public String getStaff() {
		return staff;
	}

	public LocalDateTime getCheckinTime() {
		return checkinTime;
	}

	public String getAudit() {
		return audit;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setGuestType(GuestType guestType) {
		this.guestType = guestType;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	public void setCity(City city) {
		this.city = city;
	}

	public void setRoom(Room room) {
		this.room = room;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public void setFullName(@NotBlank String fullName) {
		this.fullName = fullName;
	}

	public void setEmail(@Email String email) {
		this.email = email;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setAge(@Min(0) int age) {
		this.age = age;
	}

	public void setIdType(String idType) {
		this.idType = idType;
	}

	public void setIdNo(String idNo) {
		this.idNo = idNo;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}

	public void setCheckIn(@NotNull LocalDate checkIn) {
		this.checkIn = checkIn;
	}

	public void setCheckOut(@NotNull LocalDate checkOut) {
		this.checkOut = checkOut;
	}

	public void setDurationOfStay(@Min(0) int durationOfStay) {
		this.durationOfStay = durationOfStay;
	}

	public void setAdults(@Min(0) int adults) {
		this.adults = adults;
	}

	public void setKids(@Min(0) int kids) {
		this.kids = kids;
	}

	public void setRoomPlan(String roomPlan) {
		this.roomPlan = roomPlan;
	}

	public void setBookedBy(String bookedBy) {
		this.bookedBy = bookedBy;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public void setSpecialRequests(String specialRequests) {
		this.specialRequests = specialRequests;
	}

	public void setNameOtherPerson(String nameOtherPerson) {
		this.nameOtherPerson = nameOtherPerson;
	}

	public void setGenderOtherPerson(String genderOtherPerson) {
		this.genderOtherPerson = genderOtherPerson;
	}

	public void setAgeOtherPerson(@Min(0) int ageOtherPerson) {
		this.ageOtherPerson = ageOtherPerson;
	}

	public void setAddressOtherPerson(String addressOtherPerson) {
		this.addressOtherPerson = addressOtherPerson;
	}

	public void setIdNoOtherPerson(String idNoOtherPerson) {
		this.idNoOtherPerson = idNoOtherPerson;
	}

	public void setAdvancePayment(@Min(0) double advancePayment) {
		this.advancePayment = advancePayment;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setDeposit(double deposit) {
		this.deposit = deposit;
	}

	public void setDigitalCheckin(boolean digitalCheckin) {
		this.digitalCheckin = digitalCheckin;
	}

	public void setKeyCardIssued(boolean keyCardIssued) {
		this.keyCardIssued = keyCardIssued;
	}

	public void setWifiDetails(String wifiDetails) {
		this.wifiDetails = wifiDetails;
	}

	public void setWelcomeMessage(String welcomeMessage) {
		this.welcomeMessage = welcomeMessage;
	}

	public void setLoyaltyPoints(int loyaltyPoints) {
		this.loyaltyPoints = loyaltyPoints;
	}

	public void setStaff(String staff) {
		this.staff = staff;
	}

	public void setCheckinTime(LocalDateTime checkinTime) {
		this.checkinTime = checkinTime;
	}

	public void setAudit(String audit) {
		this.audit = audit;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}
