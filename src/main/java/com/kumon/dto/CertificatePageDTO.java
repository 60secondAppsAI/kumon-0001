package com.kumon.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CertificatePageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<CertificateDTO> certificates;
}





