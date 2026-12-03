/**
 * 
 */
package com.java.sms.beans;

/**
 * @author umpatil
 * This is the Student input method class which have all student basic attributes.
 */
public class Student {

	int studentId;
	String studentName;
	long studentContact;
	/**
	 * @return the studentId
	 */
	public int getStudentId() {
		return studentId;
	}
	
	public Student(int studentId, String studentName, long studentContact) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.studentContact = studentContact;
	}

	/**
	 * @param studentId the studentId to set
	 */
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	/**
	 * @return the studentName
	 */
	public String getStudentName() {
		return studentName;
	}
	/**
	 * @param studentName the studentName to set
	 */
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	/**
	 * @return the studentContact
	 */
	public long getStudentContact() {
		return studentContact;
	}
	/**
	 * @param studentContact the studentContact to set
	 */
	public void setStudentContact(long studentContact) {
		this.studentContact = studentContact;
	}
	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentContact=" + studentContact
				+ "]";
	}

}
