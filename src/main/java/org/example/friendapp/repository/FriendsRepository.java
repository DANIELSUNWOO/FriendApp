package org.example.friendapp.repository;

import org.example.friendapp.domain.Friend;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface FriendsRepository extends
        CrudRepository<Friend, Long>,
        PagingAndSortingRepository<Friend, Long> {
}
