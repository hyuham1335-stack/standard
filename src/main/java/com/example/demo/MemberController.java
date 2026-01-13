package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class MemberController {

    private final List<CreateMemberRequest> members = new ArrayList<>();

    @PostMapping("/api/sign-up")
    public ResponseEntity<String> singUp(@Valid @RequestBody CreateMemberRequest request){
        if(members.size() > 10) {
            return ResponseEntity.badRequest().build();
        }
        members.add(request);
        return ResponseEntity.ok().body("회원가입 완료");
    }

    @GetMapping("/api/check")
    public ResponseEntity<String> check(@RequestParam String name){
        if(name == null || name.length() < 2){
            throw new WrongNameInputException(ErrorCode.WRONG_NAME_INPUT, HttpStatus.BAD_REQUEST);
        }

        for( CreateMemberRequest member : members ){
            if(member.getName().equals(name)){
                throw new AlreadyExistsMemberException(ErrorCode.ALREADY_EXISTS, HttpStatus.CONFLICT);
            }
        }
        return ResponseEntity.ok().body("사용 가능한 이름입니다.");
    }
}
