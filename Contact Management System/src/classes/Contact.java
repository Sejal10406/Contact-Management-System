package classes;

import java.util.Objects;

public class Contact {
	
	 public int contactId;
	 public String name;
	 public String mobileNo;
	 public String category;
	 
	 public Contact() {
		// TODO Auto-generated constructor stub
	}
	 
	
	 
	 public Contact(int contactId, String name, String mobileNo, String category) {
		 this.contactId = contactId;
		 this.name = name;
		 this.mobileNo = mobileNo;
		 this.category = category;
			 
	}


	 @Override
	public String toString() {
		return "Contact [contactId=" + contactId + ", name=" + name + ", mobileNo=" + mobileNo + ", category="
				+ category + "]";
	}



	 public void setContactId(int contactId){
		this.contactId = contactId;
	}
	 public void setName(String name) {
		this.name = name;
	}
	 public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	 public void setCategory(String category) {
		this.category = category;
	}
	 
	 public int getContactId() {
		return contactId;
	}
	 public String getName() {
		return name;
	}
	 public String getMobileNo() {
		return mobileNo;
	}
	 public String getCategory() {
		return category;
	}



	 @Override
	public int hashCode() {
		return Objects.hash(category, contactId, mobileNo, name);
	}



	 @Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Contact other = (Contact) obj;
		return Objects.equals(category, other.category) || contactId == other.contactId
				|| Objects.equals(mobileNo, other.mobileNo) || Objects.equals(name, other.name);
	}
	 
	 
}
