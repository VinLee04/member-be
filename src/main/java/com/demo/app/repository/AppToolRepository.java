package com.demo.app.repository;

import com.demo.app.dto.common.IntStringRes;
import com.demo.app.dto.response.app_tool.AppToolManagementRes;
import com.demo.app.dto.response.app_tool.AppToolResponse;
import com.demo.app.dto.response.app_tool.AppToolShortInfoWithLogoRes;
import com.demo.app.entity.AppTool;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface AppToolRepository extends JpaRepository<AppTool, Integer> {
    boolean existsByNameIgnoreCase(String name);

    @Query(value = """
            select at.id,
                   at.name,
                   at.description,
                   at.logo,
                   if(at.is_accepted, 'ACCEPTED', 'REQUESTING')     'status',
                   at.requester_id    'requesterId',
                   u.username         'requesterName',
                   u.avatar           'requesterAvatar',
                   count(uat.user_id) 'totalUsage'
            from AppTools at
                     inner join Users u on at.requester_id = u.id
                     left join UserAppTools uat on at.id = uat.app_tool_id
            group by at.id
            order by at.id desc;
            """, nativeQuery = true)
    List<AppToolManagementRes> getAllAppToolsManagement();

    @Query(value = "SELECT at.id, at.name FROM AppTools at", nativeQuery = true)
    List<IntStringRes> getListIdAndName();

    @Query(value = "SELECT at.id, at.name, at.logo FROM AppTools at", nativeQuery = true)
    List<AppToolShortInfoWithLogoRes> getListIdAndNameAndLogo();


    @Query(value = "SELECT at.logo FROM AppTools at WHERE at.id IN(:ids) AND at.logo IS NOT NULL", nativeQuery = true)
    List<String> getListLogosByIds(@Param("ids") List<Integer> ids);

    @Modifying
    @Transactional
    @Query(value = "UPDATE AppTools at SET at.is_accepted = 1 WHERE at.id IN(:ids)" , nativeQuery = true)
    void acceptListByIds(@Param("ids") List<Integer> ids);
}