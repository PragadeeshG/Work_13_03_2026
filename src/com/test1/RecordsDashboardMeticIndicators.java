package com.test1;

public class RecordsDashboardMeticIndicators {
	private String identifierCode;
	private String identifierName;
	private String parameters;
	private String dailyUpdates;
	private String reportStatus;
	private String emailReport;
	private String bypassCount;
	private Integer clientCert;
	private String azureConn;
	private String validDataSample;
	private String entityState;

	public RecordsDashboardMeticIndicators() {

	}

	public RecordsDashboardMeticIndicators(String identifierCode, String identifierName, String parameters,
			String dailyUpdates, String reportStatus, String emailReport, String bypassCount, Integer clientCert,
			String azureConn, String validDataSample, String entityState) {
		super();
		this.identifierCode = identifierCode;
		this.identifierName = identifierName;
		this.parameters = parameters;
		this.dailyUpdates = dailyUpdates;
		this.reportStatus = reportStatus;
		this.emailReport = emailReport;
		this.bypassCount = bypassCount;
		this.clientCert = clientCert;
		this.azureConn = azureConn;
		this.validDataSample = validDataSample;
		this.entityState = entityState;
	}

	public String getIdentifierCode() {
		return identifierCode;
	}

	public void setIdentifierCode(String identifierCode) {
		this.identifierCode = identifierCode;
	}

	public String getIdentifierName() {
		return identifierName;
	}

	public void setIdentifierName(String identifierName) {
		this.identifierName = identifierName;
	}

	public String getParameters() {
		return parameters;
	}

	public void setParameters(String parameters) {
		this.parameters = parameters;
	}

	public String getDailyUpdates() {
		return dailyUpdates;
	}

	public void setDailyUpdates(String dailyUpdates) {
		this.dailyUpdates = dailyUpdates;
	}

	public String getReportStatus() {
		return reportStatus;
	}

	public void setReportStatus(String reportStatus) {
		this.reportStatus = reportStatus;
	}

	public String getEmailReport() {
		return emailReport;
	}

	public void setEmailReport(String emailReport) {
		this.emailReport = emailReport;
	}

	public String getBypassCount() {
		return bypassCount;
	}

	public void setBypassCount(String bypassCount) {
		this.bypassCount = bypassCount;
	}

	public Integer getClientCert() {
		return clientCert;
	}

	public void setClientCert(Integer clientCert) {
		this.clientCert = clientCert;
	}

	public String getAzureConn() {
		return azureConn;
	}

	public void setAzureConn(String azureConn) {
		this.azureConn = azureConn;
	}

	public String getValidDataSample() {
		return validDataSample;
	}

	public void setValidDataSample(String validDataSample) {
		this.validDataSample = validDataSample;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
