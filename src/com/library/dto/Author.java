package com.library.dto;

public class Author {

	
	private int authorId;
	private String AuthorName;
	private String AuthorAddress;
	public Author() {
		
	}
	public Author(int authorId, String authorName, String authorAddress) {
		super();
		this.authorId = authorId;
		AuthorName = authorName;
		AuthorAddress = authorAddress;
	}
	public int getAuthorId() {
		return authorId;
	}
	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}
	public String getAuthorName() {
		return AuthorName;
	}
	public void setAuthorName(String authorName) {
		AuthorName = authorName;
	}
	public String getAuthorAddress() {
		return AuthorAddress;
	}
	public void setAuthorAddress(String authorAddress) {
		AuthorAddress = authorAddress;
	}
	@Override
	public String toString() {
		return "Author [authorId=" + authorId + ", AuthorName=" + AuthorName + ", AuthorAddress=" + AuthorAddress + "]";
	}
	
	
}

