package com.codewithhvt.shopmanagement.infra;

import com.codewithhvt.shopmanagement.domain.Help;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HelpRepository extends JpaRepository<Help, Long>
{
    @Query("select h from Help h where "+
            "h.createdUser.staffId = :staffId " +
            "And (:parentHelpId is null or h.parentHelpId.helpId = :parentHelpId ) " +
            "And (:status is null or h.status = :status ) " +
            "And (:type is null or h.type = :type ) " +
            "And (:shopId is null or h.createdUser.shop.shopId = :shopId )"
    )
    List<Help> findStaffHelp(
            @Param("staffId") Long staffId,
            @Param("parentHelpId") Long parentHelpId,
            @Param("status") String status,
            @Param("type") String type,
            @Param("shopId") Long shopId
    );

}
