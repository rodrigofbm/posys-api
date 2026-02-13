package br.com.posys.api.domain.usecase;

import java.io.InputStream;
import java.util.UUID;

public interface FileStorage {
	default String generateFileName(String originalName) {
		return UUID.randomUUID() + "_" + originalName;
	}

	CustomFile get(String fileName);

	void upload(NewFile file);

	void remove(String fileName);

	void replace(String fileToRemove, NewFile newFile);

	class NewFile {
		private String fileName;
		private String contentType;
		private Long size;
		private InputStream inputStream;

		public String getFileName() {
			return fileName;
		}

		public void setFileName(String fileName) {
			this.fileName = fileName;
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

		public InputStream getInputStream() {
			return inputStream;
		}

		public void setInputStream(InputStream inputStream) {
			this.inputStream = inputStream;
		}
	}

	class CustomFile {
		private InputStream file;
		private String url;
		private String contentType;
		private Long size;

		public InputStream getFile() {
			return file;
		}

		public void setFile(InputStream file) {
			this.file = file;
		}

		public String getUrl() {
			return url;
		}

		public void setUrl(String url) {
			this.url = url;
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

		public boolean hasUrl() {
			return url != null;
		}

		public boolean hasFile() {
			return file != null;
		}
	}
}
