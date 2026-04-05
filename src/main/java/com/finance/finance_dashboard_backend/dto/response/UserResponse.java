package com.finance.finance_dashboard_backend.dto.response;

import java.util.Set;

import lombok.Builder;




@Builder
public class UserResponse {
		private Long id;
	    private String username;

	   
	    private Set<String> roles;
	    
	    

		public UserResponse() {
			super();
			
		}
		

		public UserResponse(Long id, String username, Set<String> roles) {
			super();
			this.id = id;
			this.username = username;
			this.roles = roles;
		}


		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public Set<String> getRoles() {
			return roles;
		}

		public void setRoles(Set<String> roles) {
			this.roles = roles;
		}
	    
	
}
