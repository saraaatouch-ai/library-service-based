package com.ensa.libraryservicebased.service;

import com.ensa.libraryservicebased.model.Member;
import org.springframework.stereotype.Service;
import java.util.Arrays;
import java.util.List;

@Service
public class MemberService {
    public List<Member> getMembers() {
        return Arrays.asList(
                new Member(1L, "Ahmed"),
                new Member(2L, "Sara")
        );
    }
}