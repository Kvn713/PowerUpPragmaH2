package co.com.pragma.crediya.r2dbc.repository;

import co.com.pragma.crediya.model.application.Application;
import co.com.pragma.crediya.model.application.gateways.ApplicationRepository;
import co.com.pragma.crediya.r2dbc.entities.ApplicationEntity;
import co.com.pragma.crediya.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public class ApplicationReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        Application/* change for domain model */,
        ApplicationEntity/* change for adapter model */,
        String,
        ApplicationReactiveRepository
        > implements ApplicationRepository {
    public ApplicationReactiveRepositoryAdapter(ApplicationReactiveRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, ApplicationEntity -> mapper.map(ApplicationEntity, Application.class));
    }

    @Override
    public Flux<Application> filterApplication(int offset, int limit, Long idLoanType, Long idStatus) {
        return repository.findApplications(offset, limit, idLoanType, idStatus)
                .map(this::toEntity);
       /* return Flux.merge(
                applicationReactiveRepository.findByIdStatus(1L),
                applicationReactiveRepository.findByIdStatus(2L),
                applicationReactiveRepository.findByIdStatus(3L));

        */
    }

}
