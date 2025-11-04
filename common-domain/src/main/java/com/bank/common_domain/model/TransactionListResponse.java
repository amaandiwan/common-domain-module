package com.bank.common_domain.model;

import java.util.List;

public class TransactionListResponse {

	private int totalCount; // or long, as per application
	// with getter and setter

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

	private List<TransactionResponse> transactions;

	public TransactionListResponse() {
	}

	public TransactionListResponse(List<TransactionResponse> transactions) {
		this.transactions = transactions;
	}

	public List<TransactionResponse> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<TransactionResponse> transactions) {
		this.transactions = transactions;
	}

}