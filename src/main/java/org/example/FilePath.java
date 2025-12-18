package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class FilePath {
    private String path;

    public void setPath(String path) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        this.path = br.readLine();
    }

    public String getPath() {
        return path;
    }
}
