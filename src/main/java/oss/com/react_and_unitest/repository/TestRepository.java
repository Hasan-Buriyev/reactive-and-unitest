package oss.com.react_and_unitest.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import oss.com.react_and_unitest.entity.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface TestRepository extends ReactiveCrudRepository<Test, Long> {

    @Query("""
              SELECT id, title, description, created_at, updated_at
              FROM tests
              WHERE title LIKE '%' || :q || '%'
            """)
    Flux<Test> searchByTitle(@Param("q") String q);


    @Modifying
    @Query("""
              INSERT INTO tests (title, description, created_at)
              VALUES (:title, :desc, SYSTIMESTAMP)
            """)
    Mono<Integer> insertRaw(@Param("title") String title, @Param("desc") String desc);

    @Query("""
              SELECT id, title, description, created_at, updated_at
              FROM tests
              ORDER BY id
              OFFSET :#{#pageable.offset} ROWS
              FETCH NEXT :#{#pageable.pageSize} ROWS ONLY
            """)
    Flux<Test> findPage(Pageable pageable);

}
