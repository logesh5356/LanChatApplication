package com.lanchat.serviceimpl;

import com.lanchat.model.Group;
import com.lanchat.model.GroupMember;
import com.lanchat.repository.GroupMemberRepository;
import com.lanchat.repository.GroupRepository;
import com.lanchat.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    @Override
    public Group createGroup(String groupName, Long createdBy, List<Long> memberIds) {
        Group group = new Group();
        group.setGroupName(groupName);
        group.setCreatedBy(createdBy);
        Group savedGroup = groupRepository.save(group);

        // Add creator and members
        List<GroupMember> members = new ArrayList<>();
        members.add(new GroupMember(null, savedGroup.getId(), createdBy)); // creator
        for (Long memberId : memberIds) {
            members.add(new GroupMember(null, savedGroup.getId(), memberId));
        }
        groupMemberRepository.saveAll(members);

        return savedGroup;
    }

    @Override
    public List<Group> getGroupsForUser(Long userId) {
        List<GroupMember> memberships = groupMemberRepository.findByUserId(userId);
        List<Group> groups = new ArrayList<>();
        for (GroupMember member : memberships) {
            groupRepository.findById(member.getGroupId()).ifPresent(groups::add);
        }
        return groups;
    }
    @Override
    public Group getGroupById(Long id) {
        return groupRepository.findById(id).orElse(null);
    }

}
