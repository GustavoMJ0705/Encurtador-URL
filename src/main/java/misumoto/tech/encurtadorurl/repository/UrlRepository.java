package misumoto.tech.encurtadorurl.repository;


import misumoto.tech.encurtadorurl.controller.entities.UrlEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UrlRepository extends MongoRepository<UrlEntity, String> {
}
