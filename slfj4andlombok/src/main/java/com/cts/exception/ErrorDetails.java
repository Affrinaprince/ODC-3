package com.cts.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

 // @Data includes @Setter @Getter @AllArgsConstructor @NoArgsConstructor
@Data   
@AllArgsConstructor
public class ErrorDetails {
	private int statusCode;
	private String message;
	private String details;
}
