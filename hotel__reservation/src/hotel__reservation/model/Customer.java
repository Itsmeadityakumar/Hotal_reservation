package hotel__reservation.model;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Customer {

	private  String foreName;
    private  String familyName;
    private  String email;


    public static boolean emailCheck(String email) {
        Pattern pat = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
        Matcher mat = pat.matcher(email);
        return mat.matches();
    }

    public Customer(String foreName, String familyName, String email) {
        if (foreName == null || familyName == null || email == null) {
            throw new IllegalArgumentException("Customer fields cannot be null");
        }
        if (!emailCheck(email)) {
            throw new IllegalArgumentException("Invalid email: " + email);
        }
        this.foreName = foreName.trim();
        this.familyName = familyName.trim();
        this.email = email.trim().toLowerCase();
    }

	@Override
	public String toString() {
		return "Customer [firstName=" + foreName + ", lastName=" + familyName + ", email=" + email + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(email, foreName, familyName);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return Objects.equals(email, other.email) && Objects.equals(foreName, other.foreName)
				&& Objects.equals(familyName, other.familyName);
	}

	public String getForeName() {
		return foreName;
	}

	public void setForeName(String foreName) {
		this.foreName = foreName;
	}

	public String getFamilyName() {
		return familyName;
	}

	public void setFamilyName(String familyName) {
		this.familyName = familyName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
