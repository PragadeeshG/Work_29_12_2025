package com.test1;

public class SafetyInformation {
	private long safetyInfoId;
	private String productModel;
	private String hazardCategory;
	private String riskDescription;
	private String severityLevel;
	private String affectedComponents;
	private String preventiveMeasures;
	private String emergencyInstructions;
	private String regulatoryStandard;
	private String recallReference;
	private String issuedBy;
	private String issuedString;
	private String lastReviewedBy;
	private String lastReviewedString;

	public SafetyInformation() {

	}

	public SafetyInformation(long safetyInfoId, String productModel, String hazardCategory, String riskDescription,
			String severityLevel, String affectedComponents, String preventiveMeasures, String emergencyInstructions,
			String regulatoryStandard, String recallReference, String issuedBy, String issuedString,
			String lastReviewedBy, String lastReviewedString) {
		super();
		this.safetyInfoId = safetyInfoId;
		this.productModel = productModel;
		this.hazardCategory = hazardCategory;
		this.riskDescription = riskDescription;
		this.severityLevel = severityLevel;
		this.affectedComponents = affectedComponents;
		this.preventiveMeasures = preventiveMeasures;
		this.emergencyInstructions = emergencyInstructions;
		this.regulatoryStandard = regulatoryStandard;
		this.recallReference = recallReference;
		this.issuedBy = issuedBy;
		this.issuedString = issuedString;
		this.lastReviewedBy = lastReviewedBy;
		this.lastReviewedString = lastReviewedString;
	}

	public long getSafetyInfoId() {
		return safetyInfoId;
	}

	public void setSafetyInfoId(long safetyInfoId) {
		this.safetyInfoId = safetyInfoId;
	}

	public String getProductModel() {
		return productModel;
	}

	public void setProductModel(String productModel) {
		this.productModel = productModel;
	}

	public String getHazardCategory() {
		return hazardCategory;
	}

	public void setHazardCategory(String hazardCategory) {
		this.hazardCategory = hazardCategory;
	}

	public String getRiskDescription() {
		return riskDescription;
	}

	public void setRiskDescription(String riskDescription) {
		this.riskDescription = riskDescription;
	}

	public String getSeverityLevel() {
		return severityLevel;
	}

	public void setSeverityLevel(String severityLevel) {
		this.severityLevel = severityLevel;
	}

	public String getAffectedComponents() {
		return affectedComponents;
	}

	public void setAffectedComponents(String affectedComponents) {
		this.affectedComponents = affectedComponents;
	}

	public String getPreventiveMeasures() {
		return preventiveMeasures;
	}

	public void setPreventiveMeasures(String preventiveMeasures) {
		this.preventiveMeasures = preventiveMeasures;
	}

	public String getEmergencyInstructions() {
		return emergencyInstructions;
	}

	public void setEmergencyInstructions(String emergencyInstructions) {
		this.emergencyInstructions = emergencyInstructions;
	}

	public String getRegulatoryStandard() {
		return regulatoryStandard;
	}

	public void setRegulatoryStandard(String regulatoryStandard) {
		this.regulatoryStandard = regulatoryStandard;
	}

	public String getRecallReference() {
		return recallReference;
	}

	public void setRecallReference(String recallReference) {
		this.recallReference = recallReference;
	}

	public String getIssuedBy() {
		return issuedBy;
	}

	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}

	public String getIssuedString() {
		return issuedString;
	}

	public void setIssuedString(String issuedString) {
		this.issuedString = issuedString;
	}

	public String getLastReviewedBy() {
		return lastReviewedBy;
	}

	public void setLastReviewedBy(String lastReviewedBy) {
		this.lastReviewedBy = lastReviewedBy;
	}

	public String getLastReviewedString() {
		return lastReviewedString;
	}

	public void setLastReviewedString(String lastReviewedString) {
		this.lastReviewedString = lastReviewedString;
	}

}
