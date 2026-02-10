package com.codewithhvt.shopmanagement.infra;

import com.codewithhvt.shopmanagement.domain.Staff;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StaffRepository extends JpaRepository<Staff, Long>
{
    @Query("Select s from Staff s where "+
            "s.status = :status " +
            "And (:staffCode is null or s.staffCode = :staffCode) " +
            "AND (:staffName IS NULL OR lower(s.staffName) LIKE lower(concat('%', :staffName, '%'))) "+
            "And (:tel is null or s.tel = :tel) " +
            "And (:shopId is null or s.shop.shopId = :shopId) " +
            "And (:helpId is null or s.staffId in (select h.createdUser.staffId from Help h where h.helpId = :helpId)) " +
            "And (:idNo is null or s.idNo = :idNo) "
    )
    List<Staff> findStaff(@Param("status") String status,
                          @Param("staffCode") String staffCode,
                          @Param("staffName") String staffName,
                          @Param("tel") String tel,
                          @Param("shopId") Long shopId,
                          @Param("helpId") Long helpId,
                          @Param("idNo") String idNo);

    Optional<Staff> findById(Long staffId);
}
