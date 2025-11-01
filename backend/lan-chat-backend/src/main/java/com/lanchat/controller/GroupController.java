package com.lanchat.controller;

import com.lanchat.model.Group;
import com.lanchat.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping("/create")
    public Group createGroup(@RequestParam String groupName,
                             @RequestParam Long createdBy,
                             @RequestParam List<Long> memberIds) {
        return groupService.createGroup(groupName, createdBy, memberIds);
    }

    @GetMapping("/user/{userId}")
    public List<Group> getUserGroups(@PathVariable Long userId) {
        return groupService.getGroupsForUser(userId);
    }
    @GetMapping("/{id}")
    public Group getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id);
    }

}
