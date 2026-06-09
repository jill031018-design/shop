package com.human.shop.util;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import com.human.shop.vo.BoardFileVO;
import com.human.shop.vo.ProductFileVO;

public class ProdustFileUtil {

    public static List<ProductFileVO> saveFiles(MultipartFile[] files, String uploadPath) {
        // 파일 리스트 생성
        List<ProductFileVO> fileList = new ArrayList<>();
        // 업로드 폴더 생성
        File folder = new File(uploadPath);
        // 폴더가 없다면 만들어라
        if(!folder.exists()){
            folder.mkdirs();
        }
        for(MultipartFile file : files) {
            // 없으면 끝내라
            if(file.isEmpty()){
                continue;
            }

            try {
                String originalName = file.getOriginalFilename();
                // 파일명 중복 방지를 위해 랜덤으로 생성
                String uuid = UUID.randomUUID().toString();
                // 저장 파일명 생성
                String saveName = uuid+"_"+originalName;

                File saveFile = new File(
                    uploadPath+File.separator+saveName
                );
                //파일 저장
                file.transferTo(saveFile);
                //파일 정보 저장
                ProductFileVO fileVO = new ProductFileVO();
                fileVO.setOriginalName(originalName);
                fileVO.setSavedName(saveName);
                fileVO.setFilePath(uploadPath);
                fileVO.setFileSize(file.getSize());

                fileList.add(fileVO);
            } catch (Exception e) { //예외 처리
                e.printStackTrace();
            }
            
        }
        return fileList;

    }
    
}
