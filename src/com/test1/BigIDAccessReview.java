package com.test1;

public class BigIDAccessReview {
	private long reviewId;
	private String reviewName;
	private String reviewScope;
	private String reviewerName;
	private String reviewStartDate;
	private String reviewEndDate;
	private String reviewOutcome;
	private String status;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public BigIDAccessReview() {

	}

	public BigIDAccessReview(long reviewId, String reviewName, String reviewScope, String reviewerName,
			String reviewStartDate, String reviewEndDate, String reviewOutcome, String status, String creationDate,
			String modifiedDate, String entityState) {
		super();
		this.reviewId = reviewId;
		this.reviewName = reviewName;
		this.reviewScope = reviewScope;
		this.reviewerName = reviewerName;
		this.reviewStartDate = reviewStartDate;
		this.reviewEndDate = reviewEndDate;
		this.reviewOutcome = reviewOutcome;
		this.status = status;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getReviewId() {
		return reviewId;
	}

	public void setReviewId(long reviewId) {
		this.reviewId = reviewId;
	}

	public String getReviewName() {
		return reviewName;
	}

	public void setReviewName(String reviewName) {
		this.reviewName = reviewName;
	}

	public String getReviewScope() {
		return reviewScope;
	}

	public void setReviewScope(String reviewScope) {
		this.reviewScope = reviewScope;
	}

	public String getReviewerName() {
		return reviewerName;
	}

	public void setReviewerName(String reviewerName) {
		this.reviewerName = reviewerName;
	}

	public String getReviewStartDate() {
		return reviewStartDate;
	}

	public void setReviewStartDate(String reviewStartDate) {
		this.reviewStartDate = reviewStartDate;
	}

	public String getReviewEndDate() {
		return reviewEndDate;
	}

	public void setReviewEndDate(String reviewEndDate) {
		this.reviewEndDate = reviewEndDate;
	}

	public String getReviewOutcome() {
		return reviewOutcome;
	}

	public void setReviewOutcome(String reviewOutcome) {
		this.reviewOutcome = reviewOutcome;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
