package com.sms.studentManagementSystem.model;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.AssertFalse;

@Entity
@Table(name="login_master")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long user_id;
	
	@Column(nullable = false, unique = true)
	private String username;
	
	@Column(nullable = false)
	private String password;
	
	@Column
	private boolean isActive;
	
	@Column
	private String created_by;
	
	@Column
	private String created_on;
	
	@Column
	private String updated_on;
	
	@Column
	private String updated_by;

	public Long getUser_id() {
		return user_id;
	}

	public void setUser_id(Long user_id) {
		this.user_id = user_id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public String getCreated_on() {
		return created_on;
	}

	public void setCreated_on(String created_on) {
		this.created_on = created_on;
	}

	public String getUpdated_on() {
		return updated_on;
	}

	public void setUpdated_on(String updated_on) {
		this.updated_on = updated_on;
	}

	public String getUpdated_by() {
		return updated_by;
	}

	public void setUpdated_by(String updated_by) {
		this.updated_by = updated_by;
	}

	@Override
	public int hashCode() {
		return Objects.hash(created_by, created_on, isActive, password, updated_by, updated_on, user_id, username);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		User other = (User) obj;
		return Objects.equals(created_by, other.created_by) && Objects.equals(created_on, other.created_on)
				&& isActive == other.isActive && Objects.equals(password, other.password)
				&& Objects.equals(updated_by, other.updated_by) && Objects.equals(updated_on, other.updated_on)
				&& Objects.equals(user_id, other.user_id) && Objects.equals(username, other.username);
	}

	@Override
	public String toString() {
		return "User [user_id=" + user_id + ", username=" + username + ", password=" + password + ", isActive="
				+ isActive + ", created_by=" + created_by + ", created_on=" + created_on + ", updated_on=" + updated_on
				+ ", updated_by=" + updated_by + "]";
	}

}
