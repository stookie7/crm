package com.example.crm.repository;

import com.example.crm.entity.MemberEntity;

import jakarta.data.repository.CrudRepository;
import jakarta.data.repository.Repository;

@Repository
public interface MembersRepository extends CrudRepository<MemberEntity, Long> {
  
    // [day 41 수업 참조]
    // member 정보에 대한 생성(C)조회(R)수정(U)삭제(D)
    // save() - 생성, 수정 => @insert, @update
    // findAll() - 전체 정보 읽기, findById() - 특정 Id를 이용한 읽기 => @Find
    // delete() - 삭제 entity 객체, deleteById() - entity객체의 id값으로 삭제 => @delete
}
