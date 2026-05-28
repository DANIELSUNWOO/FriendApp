package org.example.friendapp.service;

import lombok.RequiredArgsConstructor;
import org.example.friendapp.domain.Friend;
import org.example.friendapp.repository.FriendsRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Iterator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendService {
    private final FriendsRepository friendsRepository;

//    친구 목록을 보여주는 메서드
    @Transactional(readOnly = true)
    public Iterable<Friend> getFriends() {
        return friendsRepository.findAll();
    }

//    페이지에 해당하는 목록 가져오는 메소드
    @Transactional(readOnly = true)
    public Page<Friend> getFriends(Pageable pageable) {
        return friendsRepository.findAll(pageable);
    }

    @Transactional
    public Friend saveFriend(Friend friend) {
//        우리는 친구를 등록하기 위한 조건 같은 것이 있다면, 여기에서 판단
//        조건에 모두 만족 한다면... 친구 정보를 DB에 저장할거에요.

        return friendsRepository.save(friend);
    }

    @Transactional
    public Friend getFriend(long id) {
        return friendsRepository.findById(id).orElseThrow();

    }

    @Transactional
    public Friend updateFriend(Friend friend) {
        return friendsRepository.save(friend);
    }

    @Transactional
    public Friend deleteFriend(Friend friend) {
        friendsRepository.delete(friend);
        return friend;
    }

}

