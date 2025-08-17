package com.practice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.Entity.Account;

public interface AccountRepository extends JpaRepository<Account,Long>{

}
