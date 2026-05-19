package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BarangayManagementSystem {

	static class DatabaseConnection {
		private static final String URL = "jdbc:mysql://localhost:3307/barangay_db";
		private static final String USER = "root";
		private static final String PASSWORD = "root";

		public static Connection getConnection() throws SQLException {
			return DriverManager.getConnection(URL, USER, PASSWORD);
		}
	}

	static class Resident {
		
		private int id;
		private String firstName;
		private String middleName;
		private String lastName;
		private String birthDate;
		private String gender;
		private String civilStatus;
		private String address;
		private String contactNumber;
		private String occupation;
		private String voterID;

		public Resident(int id, String firstName, String middleName, String lastName,
				String birthDate, String gender, String civilStatus, String address,
				String contactNumber, String occupation, String voterID) {
			this.id = id;
			this.firstName = firstName;
			this.middleName = middleName;
			this.lastName = lastName;
			this.birthDate = birthDate;
			this.gender = gender;
			this.civilStatus = civilStatus;
			this.address = address;
			this.contactNumber = contactNumber;
			this.occupation = occupation;
			this.voterID = voterID;
		}
		
		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getFirstName() {
			return firstName;
		}

		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}

		public String getMiddleName() {
			return middleName;
		}

		public void setMiddleName(String middleName) {
			this.middleName = middleName;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		public String getBirthDate() {
			return birthDate;
		}

		public void setBirthDate(String birthDate) {
			this.birthDate = birthDate;
		}

		public String getGender() {
			return gender;
		}

		public void setGender(String gender) {
			this.gender = gender;
		}

		public String getCivilStatus() {
			return civilStatus;
		}

		public void setCivilStatus(String civilStatus) {
			this.civilStatus = civilStatus;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getContactNumber() {
			return contactNumber;
		}

		public void setContactNumber(String contactNumber) {
			this.contactNumber = contactNumber;
		}

		public String getOccupation() {
			return occupation;
		}

		public void setOccupation(String occupation) {
			this.occupation = occupation;
		}

		public String getVoterID() {
			return voterID;
		}

		public void setVoterID(String voterID) {
			this.voterID = voterID;
		}
	}

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			int choice;

			do {
				System.out.println("\nBarangay Management System");
				System.out.println("1. Add New Resident");
				System.out.println("2. View Resident");
				System.out.println("3. View All Residents");
				System.out.println("4. Update Resident");
				System.out.println("5. Delete Resident");
				System.out.println("6. Exit");
				System.out.print("Enter your choice: ");

				choice = scanner.nextInt();
				scanner.nextLine(); // Consume newline

				if (choice == 1) {
					System.out.println("\nEnter Resident Details:");

					System.out.print("What is your first name?: ");
					String firstName = scanner.nextLine();

					System.out.print("What is your middle name?: ");
					String middleName = scanner.nextLine();

					System.out.print("What is your last name?: ");
					String lastName = scanner.nextLine();

					System.out.print("When is your birthday? (YYYY-MM-DD): ");
					String birthDate = scanner.nextLine();

					System.out.print("What is your gender? (M/F): ");
					String gender = scanner.nextLine();

					System.out.print("What is your civil status?: ");
					String civilStatus = scanner.nextLine();

					System.out.print("Where do you live? (Complete Address): ");
					String address = scanner.nextLine();

					System.out.print("What is your contact number?: ");
					String contactNumber = scanner.nextLine();

					System.out.print("What is your occupation?: ");
					String occupation = scanner.nextLine();

					System.out.print("Do you have a Voter ID? If yes, what is the number?: ");
					String voterID = scanner.nextLine();

					Resident resident = new Resident(0, firstName, middleName, lastName, birthDate,
							gender, civilStatus, address, contactNumber,
							occupation, voterID);

					String sql = "INSERT INTO residents (first_name, middle_name, last_name, birth_date, " +
							"gender, civil_status, address, contact_number, occupation, voter_id) " +
							"VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

					try (Connection conn = DatabaseConnection.getConnection();
							PreparedStatement pstmt = conn.prepareStatement(sql)) {

						pstmt.setString(1, resident.getFirstName());
						pstmt.setString(2, resident.getMiddleName());
						pstmt.setString(3, resident.getLastName());
						pstmt.setString(4, resident.getBirthDate());
						pstmt.setString(5, resident.getGender());
						pstmt.setString(6, resident.getCivilStatus());
						pstmt.setString(7, resident.getAddress());
						pstmt.setString(8, resident.getContactNumber());
						pstmt.setString(9, resident.getOccupation());
						pstmt.setString(10, resident.getVoterID());

						pstmt.executeUpdate();
						System.out.println("Resident record added successfully!");

					} catch (SQLException e) {
						System.out.println("Error adding resident record: " + e.getMessage());
					}
				} else if (choice == 2) {
					System.out.print("\nEnter Resident ID: ");
					int id = scanner.nextInt();

					Resident resident = null;
					String sql = "SELECT * FROM residents WHERE id = ?";

					try (Connection conn = DatabaseConnection.getConnection();
							PreparedStatement pstmt = conn.prepareStatement(sql)) {

						pstmt.setInt(1, id);
						ResultSet rs = pstmt.executeQuery();

						if (rs.next()) {
							resident = new Resident(
									rs.getInt("id"),
									rs.getString("first_name"),
									rs.getString("middle_name"),
									rs.getString("last_name"),
									rs.getString("birth_date"),
									rs.getString("gender"),
									rs.getString("civil_status"),
									rs.getString("address"),
									rs.getString("contact_number"),
									rs.getString("occupation"),
									rs.getString("voter_id")
									);
						}

					} catch (SQLException e) {
						System.out.println("Error retrieving resident record: " + e.getMessage());
					}
					if (resident != null) {
						System.out.println("\nResident Details:");
						System.out.println("ID: " + resident.getId());
						System.out.println("Name: " + resident.getFirstName() + " " + 
								resident.getMiddleName() + " " + resident.getLastName());
						System.out.println("Birth Date: " + resident.getBirthDate());
						System.out.println("Gender: " + resident.getGender());
						System.out.println("Civil Status: " + resident.getCivilStatus());
						System.out.println("Address: " + resident.getAddress());
						System.out.println("Contact Number: " + resident.getContactNumber());
						System.out.println("Occupation: " + resident.getOccupation());
						System.out.println("Voter ID: " + resident.getVoterID());
					} else {
						System.out.println("No resident found with ID: " + id);
					}
				} else if (choice == 3) {
					List<Resident> residents = new ArrayList<>();
					String sql = "SELECT * FROM residents";

					try (Connection conn = DatabaseConnection.getConnection();
							Statement stmt = conn.createStatement();
							ResultSet rs = stmt.executeQuery(sql)) {

						while (rs.next()) {
							residents.add(new Resident(
									rs.getInt("id"),
									rs.getString("first_name"),
									rs.getString("middle_name"),
									rs.getString("last_name"),
									rs.getString("birth_date"),
									rs.getString("gender"),
									rs.getString("civil_status"),
									rs.getString("address"),
									rs.getString("contact_number"),
									rs.getString("occupation"),
									rs.getString("voter_id")
									));
						}

					} catch (SQLException e) {
						System.out.println("Error retrieving resident records: " + e.getMessage());
					}

					if (residents.isEmpty()) {
						System.out.println("\nNo residents found.");
						return;
					}

					System.out.println("\nAll Residents:");
					for (Resident resident : residents) {
						System.out.println("\nResident Details:");
						System.out.println("ID: " + resident.getId());
						System.out.println("Name: " + resident.getFirstName() + " " + 
								resident.getMiddleName() + " " + resident.getLastName());
						System.out.println("Birth Date: " + resident.getBirthDate());
						System.out.println("Gender: " + resident.getGender());
						System.out.println("Civil Status: " + resident.getCivilStatus());
						System.out.println("Address: " + resident.getAddress());
						System.out.println("Contact Number: " + resident.getContactNumber());
						System.out.println("Occupation: " + resident.getOccupation());
						System.out.println("Voter ID: " + resident.getVoterID());
						System.out.println("------------------------");
					}
				} else if (choice == 4) {
					System.out.print("\nEnter Resident ID to update: ");
					int id = scanner.nextInt();
					scanner.nextLine(); // Consume newline

					Resident resident = null;
					String residentSsql = "SELECT * FROM residents WHERE id = ?";

					try (Connection conn = DatabaseConnection.getConnection();
							PreparedStatement pstmt = conn.prepareStatement(residentSsql)) {

						pstmt.setInt(1, id);
						ResultSet rs = pstmt.executeQuery();

						if (rs.next()) {
							resident = new Resident(
									rs.getInt("id"),
									rs.getString("first_name"),
									rs.getString("middle_name"),
									rs.getString("last_name"),
									rs.getString("birth_date"),
									rs.getString("gender"),
									rs.getString("civil_status"),
									rs.getString("address"),
									rs.getString("contact_number"),
									rs.getString("occupation"),
									rs.getString("voter_id")
									);
						}

					} catch (SQLException e) {
						System.out.println("Error retrieving resident record: " + e.getMessage());
					}
					if (resident == null) {
						System.out.println("No resident found with ID: " + id);
						return;
					}

					System.out.println("\nCurrent Record:");
					System.out.println("\nResident Details:");
					System.out.println("ID: " + resident.getId());
					System.out.println("Name: " + resident.getFirstName() + " " + 
							resident.getMiddleName() + " " + resident.getLastName());
					System.out.println("Birth Date: " + resident.getBirthDate());
					System.out.println("Gender: " + resident.getGender());
					System.out.println("Civil Status: " + resident.getCivilStatus());
					System.out.println("Address: " + resident.getAddress());
					System.out.println("Contact Number: " + resident.getContactNumber());
					System.out.println("Occupation: " + resident.getOccupation());
					System.out.println("Voter ID: " + resident.getVoterID());
					System.out.println("------------------------");
					System.out.println("\nEnter new details (press Enter to keep current value):");

					System.out.print("What is your new first name? [" + resident.getFirstName() + "]: ");
					String firstName = scanner.nextLine();
					if (!firstName.isEmpty()) {
						resident.setFirstName(firstName);
					}

					System.out.print("What is your new middle name? [" + resident.getMiddleName() + "]: ");
					String middleName = scanner.nextLine();
					if (!middleName.isEmpty()) {
						resident.setMiddleName(middleName);
					}

					System.out.print("What is your new last name? [" + resident.getLastName() + "]: ");
					String lastName = scanner.nextLine();
					if (!lastName.isEmpty()) {
						resident.setLastName(lastName);
					}

					System.out.print("When is your birthday? [" + resident.getBirthDate() + "]: ");
					String birthDate = scanner.nextLine();
					if (!birthDate.isEmpty()) {
						resident.setBirthDate(birthDate);
					}

					System.out.print("What is your gender? [" + resident.getGender() + "]: ");
					String gender = scanner.nextLine();
					if (!gender.isEmpty()) {
						resident.setGender(gender);
					}

					System.out.print("What is your civil status? [" + resident.getCivilStatus() + "]: ");
					String civilStatus = scanner.nextLine();
					if (!civilStatus.isEmpty()) {
						resident.setCivilStatus(civilStatus);
					}

					System.out.print("Where do you live? [" + resident.getAddress() + "]: ");
					String address = scanner.nextLine();
					if (!address.isEmpty()) {
						resident.setAddress(address);
					}

					System.out.print("What is your contact number? [" + resident.getContactNumber() + "]: ");
					String contactNumber = scanner.nextLine();
					if (!contactNumber.isEmpty()) {
						resident.setContactNumber(contactNumber);
					}

					System.out.print("What is your occupation? [" + resident.getOccupation() + "]: ");
					String occupation = scanner.nextLine();
					if (!occupation.isEmpty()) {
						resident.setOccupation(occupation);
					}

					System.out.print("What is your Voter ID number? [" + resident.getVoterID() + "]: ");
					String voterID = scanner.nextLine();
					if (!voterID.isEmpty()) {
						resident.setVoterID(voterID);
					}

					String sql = "UPDATE residents SET first_name = ?, middle_name = ?, last_name = ?, " +
							"birth_date = ?, gender = ?, civil_status = ?, address = ?, " +
							"contact_number = ?, occupation = ?, voter_id = ? WHERE id = ?";

					try (Connection conn = DatabaseConnection.getConnection();
							PreparedStatement pstmt = conn.prepareStatement(sql)) {

						pstmt.setString(1, resident.getFirstName());
						pstmt.setString(2, resident.getMiddleName());
						pstmt.setString(3, resident.getLastName());
						pstmt.setString(4, resident.getBirthDate());
						pstmt.setString(5, resident.getGender());
						pstmt.setString(6, resident.getCivilStatus());
						pstmt.setString(7, resident.getAddress());
						pstmt.setString(8, resident.getContactNumber());
						pstmt.setString(9, resident.getOccupation());
						pstmt.setString(10, resident.getVoterID());
						pstmt.setInt(11, resident.getId());

						int rowsAffected = pstmt.executeUpdate();
						if (rowsAffected > 0) {
							System.out.println("Resident record updated successfully!");
						} else {
							System.out.println("No resident found with ID: " + resident.getId());
						}

					} catch (SQLException e) {
						System.out.println("Error updating resident record: " + e.getMessage());
					}
				} else if (choice == 5) {
					System.out.print("\nEnter Resident ID to delete: ");
					int id = scanner.nextInt();

					System.out.print("Are you sure you want to delete this resident? (y/n): ");
					String confirm = scanner.next();

					if (confirm.equalsIgnoreCase("y")) {
						String sql = "DELETE FROM residents WHERE id = ?";

						try (Connection conn = DatabaseConnection.getConnection();
								PreparedStatement pstmt = conn.prepareStatement(sql)) {

							pstmt.setInt(1, id);

							int rowsAffected = pstmt.executeUpdate();
							if (rowsAffected > 0) {
								System.out.println("Resident record deleted successfully!");
							} else {
								System.out.println("No resident found with ID: " + id);
							}

						} catch (SQLException e) {
							System.out.println("Error deleting resident record: " + e.getMessage());
						}
					} else {
						System.out.println("Deletion cancelled.");
					}
				} else if (choice == 6) {
					System.out.println("Goodbye!");
				} else {
					System.out.println("Invalid choice. Please try again.");
				}
			} while (choice != 6);
		}
	}
}