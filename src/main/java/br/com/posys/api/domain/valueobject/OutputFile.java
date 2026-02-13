package br.com.posys.api.domain.valueobject;

import java.io.InputStream;

public class OutputFile {

	private InputStream file;
	private String contentType;
	private Long size;
	
	public InputStream getFile() {
		return file;
	}
	
	public void setFile(InputStream file) {
		this.file = file;
	}
	
	public String getContentType() {
		return contentType;
	}
	
	public void setContentType(String contentType) {
		this.contentType = contentType;
	}
	
	public Long getSize() {
		return size;
	}
	
	public void setSize(Long size) {
		this.size = size;
	}
}
