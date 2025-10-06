package com.example.edu_tech.helpermethods;

import com.example.edu_tech.vo.APIResponseVO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class HelperMethods {

    public ResponseEntity<APIResponseVO> postapiResponseVOResponseEntity(Object obj){
        APIResponseVO apiResponseVO=new APIResponseVO();
        apiResponseVO.setResponse(obj.getClass().getSimpleName()+"Data Can be Saved Successfully");
        apiResponseVO.setStatusCode(201);
        apiResponseVO.setLocalDateTime(LocalDateTime.now());
        return ResponseEntity.ok(apiResponseVO);
    }



}
