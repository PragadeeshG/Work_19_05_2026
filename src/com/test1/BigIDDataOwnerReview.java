package com.test1;

public class BigIDDataOwnerReview {
	private long ownerId;
	private String ownerName;
	private String ownerEmail;
	private String businessUnit;
	private String regionName;
	private String managedAssetType;
	private String lastActiveDate;
	private String status;

	public BigIDDataOwnerReview() {

	}

	public BigIDDataOwnerReview(long ownerId, String ownerName, String ownerEmail, String businessUnit,
			String regionName, String managedAssetType, String lastActiveDate, String status) {
		super();
		this.ownerId = ownerId;
		this.ownerName = ownerName;
		this.ownerEmail = ownerEmail;
		this.businessUnit = businessUnit;
		this.regionName = regionName;
		this.managedAssetType = managedAssetType;
		this.lastActiveDate = lastActiveDate;
		this.status = status;
	}

	public long getOwnerId() {
		return ownerId;
	}

	public void setOwnerId(long ownerId) {
		this.ownerId = ownerId;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getOwnerEmail() {
		return ownerEmail;
	}

	public void setOwnerEmail(String ownerEmail) {
		this.ownerEmail = ownerEmail;
	}

	public String getBusinessUnit() {
		return businessUnit;
	}

	public void setBusinessUnit(String businessUnit) {
		this.businessUnit = businessUnit;
	}

	public String getRegionName() {
		return regionName;
	}

	public void setRegionName(String regionName) {
		this.regionName = regionName;
	}

	public String getManagedAssetType() {
		return managedAssetType;
	}

	public void setManagedAssetType(String managedAssetType) {
		this.managedAssetType = managedAssetType;
	}

	public String getLastActiveDate() {
		return lastActiveDate;
	}

	public void setLastActiveDate(String lastActiveDate) {
		this.lastActiveDate = lastActiveDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
