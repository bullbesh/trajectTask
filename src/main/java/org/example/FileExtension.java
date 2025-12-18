package org.example;

import org.apache.commons.io.FilenameUtils;

public class FileExtension {
    private String extension;

    public void SetExtension(String extension) throws Exception {
        FilePath path = new FilePath();
        this.extension = FilenameUtils.getExtension(path.getPath());
    }

    public String getExtension() {
        return extension;
    }
}
