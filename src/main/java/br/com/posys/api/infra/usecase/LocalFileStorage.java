package br.com.posys.api.infra.usecase;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import br.com.posys.api.core.storage.StorageProperties;
import br.com.posys.api.domain.usecase.FileStorage;
import br.com.posys.api.infra.exception.StorageException;

import org.springframework.util.FileCopyUtils;
import org.springframework.util.StringUtils;

public class LocalFileStorage implements FileStorage {
	private final StorageProperties storageProperties;

	public LocalFileStorage(StorageProperties storageProperties) {
		this.storageProperties = storageProperties;
	}

	@Override
	public CustomFile get(String fileName) {
		try {
			var file = new File(storageProperties.getLocal().getPhotosDirectory(), fileName);
			var myFile = new CustomFile();
			myFile.setFile(new FileInputStream(file));
			return myFile;
		} catch (Exception e) {
			throw new StorageException("Não foi possível recuperar arquivo", e);
		}
	}

	@Override
	public void upload(NewFile file) {
		try {
			var fileName = file.getFileName();
			var path = Path.of(storageProperties.getLocal().getPhotosDirectory(), fileName);

			FileCopyUtils.copy(file.getInputStream(), Files.newOutputStream(path));
		} catch (Exception e) {
			throw new StorageException("Não foi possível armazenar arquivo", e);
		}
	}

	@Override
	public void remove(String fileName) {
		try {
			var path = Path.of(storageProperties.getLocal().getPhotosDirectory(), fileName);

			Files.deleteIfExists(path);
		} catch (Exception e) {
			throw new StorageException("Não foi possível remover arquivo", e);
		}
	}

	@Override
	public void replace(String fileToRemove, NewFile newFile) {
		if(StringUtils.hasText(fileToRemove))
			remove(fileToRemove);

		upload(newFile);
	}
}
