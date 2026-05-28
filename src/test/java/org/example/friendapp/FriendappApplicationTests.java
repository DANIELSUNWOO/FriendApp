package org.example.friendapp;

import org.example.friendapp.repository.FriendsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;

@SpringBootTest
class FriendappApplicationTests {

    @Autowired
    private FriendsRepository friendsRepository;

    @Test
    void contextLoads() {
    }

    @Test
    void paging(){
        friendsRepository.findAll(PageRequest.of(1, 2)).forEach(System.out::println);
    }
}
