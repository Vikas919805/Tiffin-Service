package com.tiffin.app.controller;

import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@RestController
@RequestMapping("/api")
public class ImageController {

    //private final String uploadDir = "C:/uploads/";
	private final String uploadDir = System.getProperty("user.home") + "/uploads/";
	
	@PreAuthorize("hasRole('ADMIN')")
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String uploadImage(@RequestParam("file") MultipartFile file) {

        try {

            File dir = new File(uploadDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String fileName = file.getOriginalFilename();
            File saveFile = new File(uploadDir + fileName);

            file.transferTo(saveFile);

            return "Image uploaded successfully: " + fileName;

        } catch (IOException e) {
            return "Upload failed: " + e.getMessage();
        }
    }
}