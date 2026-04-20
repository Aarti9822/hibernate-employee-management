package com.utility;

public class UserResponse {
	
	private String status;
	private int statudCode;
	private String message;
	
	
	public UserResponse() {
		// TODO Auto-generated constructor stub
	}
	
	


	public String getStatus() {
		return status;
	}




	public void setStatus(String status) {
		this.status = status;
	}




	public int getStatudCode() {
		return statudCode;
	}




	public void setStatudCode(int statudCode) {
		this.statudCode = statudCode;
	}




	public String getMessage() {
		return message;
	}




	public void setMessage(String message) {
		this.message = message;
	}




	public UserResponse(String status, int statudCode, String message) {
		super();
		this.status = status;
		this.statudCode = statudCode;
		this.message = message;
	}


	@Override
	public String toString() {
		return "Response [status=" + status + ", statudCode=" + statudCode + ", message=" + message + "]";
	}
	
	

}
