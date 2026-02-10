package com.codewithhvt.shopmanagement.infra;

import com.codewithhvt.shopmanagement.domain.Shop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShopRepository extends JpaRepository<Shop, Long>
{
}
