package org.shm171.dreamlandai.ai;
import lombok.AllArgsConstructor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


@AllArgsConstructor
public class APILoaderProvider {
    private final String fileName;
    public List<String> load(){
        try{
            return Files.readAllLines(Path.of(fileName))
                    .stream().map(String::trim)
                    .filter(String::isBlank)
                    .toList();
        }catch (IOException e){
            throw new IllegalStateException("API文件不存在或者不合法");
        }
    }
}
