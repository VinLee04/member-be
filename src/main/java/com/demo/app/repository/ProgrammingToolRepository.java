package com.demo.app.repository;

import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.response.programming_tool.ProgrammingToolManagementRes;
import com.demo.app.entity.ProgrammingTool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProgrammingToolRepository extends JpaRepository<ProgrammingTool, Integer> {
    boolean existsByNameIgnoreCase(String name);

    @Query(value = """
            select pt.id,
                   pt.name,
                   pt.description,
                   if(pt.is_accepted, 'ACCEPTED', 'REQUESTING')     'status',
                   pt.requester_id    'requesterId',
                   u.username         'requesterName',
                   u.avatar           'requesterAvatar',
                   count(upt.user_id) 'totalUsage'
            from ProgrammingTools pt
                     inner join Users u on pt.requester_id = u.id
                     left join UserProgrammingTools upt on pt.id = upt.programming_tool_id
            group by pt.id
            order by pt.id desc;
            """, nativeQuery = true)
    List<ProgrammingToolManagementRes> getAllProgrammingToolsManagement();

    @Query(value = "SELECT pt.id, pt.name FROM ProgrammingTools pt", nativeQuery = true)
    List<IntStringRes> getListIdAndName();

    @Modifying
    @Transactional
    @Query(value = "UPDATE ProgrammingTools pt SET pt.is_accepted = 1 WHERE pt.id IN(:ids)", nativeQuery = true)
    void acceptListByIds(List<Integer> ids);
}