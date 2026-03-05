package com.example.crm.service;

import java.util.ArrayList;
import java.util.List;

import com.example.crm.entity.MemberEntity;
import com.example.crm.model.MemberRecord;
import com.example.crm.repository.MembersRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MemberService {

    // MemberRopository를 불러서 사용하는 어노테이션 : @Inject
    @Inject
    private MembersRepository membersRepository;

    // 1. Member 생성
    public void createMember(MemberRecord member) {
        // MemberRecord 객체 -> MemberEntity 객체
        // createdAt은 DB에서 생성된 Timestamp을 불러서 변환.
        MemberEntity entity = new MemberEntity(member.name(), member.email(), member.role(), member.status());

        if (membersRepository.save(entity) != null) {
            System.out.println("repository saved!");
        }else {
            System.out.println("repository saved fail!");
        }
    
    }

    // 2. Member 정보 읽기
    // MemberEntity -> MemberRecord
    //  1) 전체
    public List<MemberRecord> listAll() {
        List<MemberEntity> memberList = membersRepository.findAll().toList();
        List<MemberRecord> list = new ArrayList<>();
        for(MemberEntity entity:memberList) {
            new MemberRecord(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getRole(),
                entity.getStatus(),
                entity.getCreatedAt().toLocalDateTime());
            
        }
        return list;
    }
    //  2) 일부(id) - primary key 값을 이용해서.
    public MemberRecord listbyId(Long id) {
        MemberEntity entity = membersRepository.findById(id).get();

        return  new MemberRecord(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getRole(),
                entity.getStatus(),
                entity.getCreatedAt().toLocalDateTime());
    }
    // 3. Member 정보 수정
    public void updateMember(MemberRecord member) {
        // MemberRecord 객체 -> MemberEntity 객체
        // createdAt은 DB에서 생성된 Timestamp을 불러서 변환.
        MemberEntity entity = new MemberEntity(
            member.id(),
            member.name(),
            member.email(),
            member.role(),
            member.status(),
            null, null, null);
        if (membersRepository.save(entity) != null) {
            System.out.println("repository saved(update)!");
        } else {
            System.out.println("repository saved fail(update)!!");
        }
    }

    // 4. Member 정보 삭제
     public void deleteMember(MemberRecord member) {
        membersRepository.deleteById(member.id());
     }

     public void deleteMemberById(long id) {
        membersRepository.deleteById(id);
     }

     // 5. 전체 데이터 갯수 알아오는 메서드
     public long countMembers() {
        return membersRepository.findAll().count();
     }

}
