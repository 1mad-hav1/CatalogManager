package com.litmus7.catalogmanager.dto;

import java.time.LocalDate;

public class Catalog {
	
	private int catalogId;
	private String catalogName;
	private LocalDate startDate;
	private LocalDate endDate;
	private boolean isActive;
	
	public Catalog(int catalogId, String catalogName, LocalDate startDate, LocalDate endDate, boolean isActive) {
		this.catalogId = catalogId;
		this.catalogName = catalogName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.isActive = isActive;
	}
	
	public int getCatalogId() {
		return catalogId;
	}
	public void setCatalogId(int catalogId) {
		this.catalogId = catalogId;
	}
	public String getCatalogName() {
		return catalogName;
	}
	public void setCatalogName(String catalogName) {
		this.catalogName = catalogName;
	}
	public LocalDate getStartDate() {
		return startDate;
	}
	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}
	public LocalDate getEndDate() {
		return endDate;
	}
	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}
	public boolean isActive() {
		return isActive;
	}
	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	@Override
	public String toString() {
		return "Catalog [catalogId=" + catalogId + ", catalogName=" + catalogName + ", startDate=" + startDate
				+ ", endDate=" + endDate + ", isActive=" + isActive + "]";
	}
	
	
	
}
