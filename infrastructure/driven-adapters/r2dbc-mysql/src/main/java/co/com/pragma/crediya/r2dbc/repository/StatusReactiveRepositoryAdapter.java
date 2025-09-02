package co.com.pragma.crediya.r2dbc.repository;

import co.com.pragma.crediya.model.status.Status;
import co.com.pragma.crediya.model.status.gateways.StatusRepository;
import co.com.pragma.crediya.r2dbc.entities.StatusEntity;
import co.com.pragma.crediya.r2dbc.helper.ReactiveAdapterOperations;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class StatusReactiveRepositoryAdapter extends ReactiveAdapterOperations<
        Status/* change for domain model */,
        StatusEntity/* change for adapter model */,
        String,
        StatusReactiveRepository
        > implements StatusRepository {
    public StatusReactiveRepositoryAdapter(StatusReactiveRepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.mapBuilder(d, Status.StatusBuilder.class).build());
    }

    @Override
    public Mono<Status> getById(Long id) {
        return super.findById(id.toString());
    }
}
