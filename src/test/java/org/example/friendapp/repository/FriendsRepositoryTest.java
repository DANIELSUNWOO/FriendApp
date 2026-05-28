package org.example.friendapp.repository;

import org.example.friendapp.domain.Friend;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static jdk.dynalink.linker.support.Guards.isNotNull;
import static org.assertj.core.api.Assertions.*;
@SpringBootTest
@Transactional
class FriendsRepositoryTest {
    @Autowired
    private FriendsRepository friendsRepository;

    @Test
    void save(){
        Friend friend = new Friend("모모카","pieac@gmail.com");
        Friend savedFriend = friendsRepository.save(friend);

        assertThat(savedFriend.getId()).isNotNull();
    }
}