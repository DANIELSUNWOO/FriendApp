package org.example.friendapp.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.friendapp.domain.Friend;
import org.example.friendapp.repository.FriendsRepository;
import org.example.friendapp.service.FriendService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/friend")
@RequiredArgsConstructor
@Slf4j
public class FriendController {
    private final FriendService friendService;
    private final FriendsRepository friendsRepository;

    //    /friend/add -- GET
    @GetMapping("/add")
    public String addForm(){
        return "friend/addForm";
    }

//    /friend/add -- POST
    @PostMapping("/add")
    public String add(@ModelAttribute Friend friend){

//        이값을 이용해서 서비스 쪽에 친구 저장해줘요.
        Friend savedFriend = friendService.saveFriend(friend);
        log.info("Friend saved successfully: {}", savedFriend.getName());

        return "redirect:/friend/list";
    }

//    /friend/list -- GET
    @GetMapping("/list")
    public String list(Model model, @PageableDefault(size = 5, sort = "id", direction = Sort.Direction.DESC) Pageable pageable){
//        Iterable<Friend> friends = friendService.getFriends();

        Page<Friend> friends = friendService.getFriends(pageable);
        model.addAttribute("friends", friends);


        return "friend/list";
    }

//    /friend/친구id -- GET
    @GetMapping("/{id}")
    public String view(@PathVariable("id") long id){
        return "friend/view";
    }

//    /friend/update/친구id -- GET
    @GetMapping("/update/{id}")
    public String update(@PathVariable("id") long id, Model model){
        Friend friend = friendService.getFriend(id);

        model.addAttribute("friend", friend);

        return "friend/updateForm";
    }

//    /friend/update -- post
    @PostMapping("/update")
    public String update(@ModelAttribute Friend friend){

        friendService.updateFriend(friend);

        return "redirect:/friend/list";
    }

//    /friend/delete -- GET
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") long id){
        Friend friend = friendService.getFriend(id);

        friendService.deleteFriend(friend);

        return "redirect:/friend/list";
    }


}

/*
친구등록 - 폼 /friend/add -- GET

/friend/add -- POST

/friend/list -- GET
/friend/친구id -- GET

/friend/update/친구id -- GET
/friend/update -- post

/friend/delete -- GET

 */