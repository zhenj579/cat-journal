package io.github.zhenj579.cat_journal.repository;

import io.github.zhenj579.cat_journal.entity.CatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CatRepository extends JpaRepository<CatEntity, Long> {
}
