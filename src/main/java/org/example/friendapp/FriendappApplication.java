package org.example.friendapp;

import org.example.friendapp.domain.Friend;
import org.example.friendapp.repository.FriendsRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FriendappApplication {

    public static void main(String[] args) {
        SpringApplication.run(FriendappApplication.class, args);
    }

    @Bean
    CommandLineRunner init(FriendsRepository friendsRepository) {
        return args -> {
//            friendsRepository.save(new Friend("정선우","sunwo04@naver.com"));
        };
    }
}
