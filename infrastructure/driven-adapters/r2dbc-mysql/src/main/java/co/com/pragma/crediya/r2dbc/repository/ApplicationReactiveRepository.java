package co.com.pragma.crediya.r2dbc.repository;

import co.com.pragma.crediya.r2dbc.entities.ApplicationEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

// TODO: This file is just an example, you should delete or modify it
public interface ApplicationReactiveRepository extends ReactiveCrudRepository<ApplicationEntity, String>, ReactiveQueryByExampleExecutor<ApplicationEntity> {

    @Query("""
            SELECT id_application, document, amount, term, email, loan_type, id_status, id_loan_type
            FROM Application
            WHERE id_status IN (1,2,3)
            AND (:idLoanType IS NULL OR id_loan_type = :idLoanType)
            AND (:idStatus IS NULL OR id_status = :idStatus)
            ORDER BY id_application
            LIMIT :limit OFFSET :offset
            """)
    Flux<ApplicationEntity> findApplications(
            @Param("offset") int offset,
            @Param("limit") int limit,
            @Param("idLoanType") Long idLoanType,
            @Param("idStatus") Long idStatus);

}
