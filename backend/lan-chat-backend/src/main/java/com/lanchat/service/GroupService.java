package com.lanchat.service;

import com.lanchat.model.Group;
import com.lanchat.model.GroupMember;

import java.util.List;

public interface GroupService {
    Group createGroup(String groupName, Long createdBy, List<Long> memberIds);
    List<Group> getGroupsForUser(Long userId);
    Group getGroupById(Long id);

}
