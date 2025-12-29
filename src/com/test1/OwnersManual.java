package com.test1;

public class OwnersManual {
	private long manualId;
	private String productModel;
	private String productCategory;
	private String manualVersion;
	private String languageCode;
	private String documentFormat;
	private long totalPages;
	private String releaseDateString;
	private String supportedRegions;
	private String safetyLevel;
	private long maintenanceIntervalMonths;
	private String downloadUrl;
	private String status;

	public OwnersManual() {

	}

	public OwnersManual(long manualId, String productModel, String productCategory, String manualVersion,
			String languageCode, String documentFormat, long totalPages, String releaseDateString,
			String supportedRegions, String safetyLevel, long maintenanceIntervalMonths, String downloadUrl,
			String status) {
		super();
		this.manualId = manualId;
		this.productModel = productModel;
		this.productCategory = productCategory;
		this.manualVersion = manualVersion;
		this.languageCode = languageCode;
		this.documentFormat = documentFormat;
		this.totalPages = totalPages;
		this.releaseDateString = releaseDateString;
		this.supportedRegions = supportedRegions;
		this.safetyLevel = safetyLevel;
		this.maintenanceIntervalMonths = maintenanceIntervalMonths;
		this.downloadUrl = downloadUrl;
		this.status = status;
	}

	public long getManualId() {
		return manualId;
	}

	public void setManualId(long manualId) {
		this.manualId = manualId;
	}

	public String getProductModel() {
		return productModel;
	}

	public void setProductModel(String productModel) {
		this.productModel = productModel;
	}

	public String getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}

	public String getManualVersion() {
		return manualVersion;
	}

	public void setManualVersion(String manualVersion) {
		this.manualVersion = manualVersion;
	}

	public String getLanguageCode() {
		return languageCode;
	}

	public void setLanguageCode(String languageCode) {
		this.languageCode = languageCode;
	}

	public String getDocumentFormat() {
		return documentFormat;
	}

	public void setDocumentFormat(String documentFormat) {
		this.documentFormat = documentFormat;
	}

	public long getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(long totalPages) {
		this.totalPages = totalPages;
	}

	public String getReleaseDateString() {
		return releaseDateString;
	}

	public void setReleaseDateString(String releaseDateString) {
		this.releaseDateString = releaseDateString;
	}

	public String getSupportedRegions() {
		return supportedRegions;
	}

	public void setSupportedRegions(String supportedRegions) {
		this.supportedRegions = supportedRegions;
	}

	public String getSafetyLevel() {
		return safetyLevel;
	}

	public void setSafetyLevel(String safetyLevel) {
		this.safetyLevel = safetyLevel;
	}

	public long getMaintenanceIntervalMonths() {
		return maintenanceIntervalMonths;
	}

	public void setMaintenanceIntervalMonths(long maintenanceIntervalMonths) {
		this.maintenanceIntervalMonths = maintenanceIntervalMonths;
	}

	public String getDownloadUrl() {
		return downloadUrl;
	}

	public void setDownloadUrl(String downloadUrl) {
		this.downloadUrl = downloadUrl;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
