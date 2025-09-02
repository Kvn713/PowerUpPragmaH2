package co.com.pragma.crediya.r2dbc.repository;

import co.com.pragma.crediya.model.loantype.LoanType;
import co.com.pragma.crediya.model.loantype.gateways.LoanTypeRepository;
import co.com.pragma.crediya.r2dbc.entities.LoanTypeEntity;
import co.com.pragma.crediya.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class LoanTypeReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        LoanType/* change for domain model */,
        LoanTypeEntity/* change for adapter model */,
        String,
        LoanTypeReactiveRepository
        > implements LoanTypeRepository {
            private final LoanTypeReactiveRepository loanTypeReactiveRepository;
    public LoanTypeReactiveRepositoryAdapter(LoanTypeReactiveRepository repository, ObjectMapper mapper, LoanTypeReactiveRepository loanTypeReactiveRepository) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.mapBuilder(d, LoanType.LoanTypeBuilder.class).build());
        this.loanTypeReactiveRepository = loanTypeReactiveRepository;
    }

    @Override
    public Mono<LoanType> getById(Long id) {
        return super.findById(id.toString());
    }

    @Override
    public Mono<LoanType> getName(String name) {
        return loanTypeReactiveRepository.name(name);
    }
}
