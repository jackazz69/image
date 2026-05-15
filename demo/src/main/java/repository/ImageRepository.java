package repository;

import io.spring.image.demo.domain.entity.Image;
import io.spring.image.demo.domain.enums.ImageExtension;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface ImageRepository extends JpaRepository<Image, String>, JpaSpecificationExecutor<Image> {
    default List<Image> findByExtensionAndNameOrTagsLike(ImageExtension extension, String query){
        Specification<Image> spec = whare(conjunction());
        if(extension !=null){
            spec = spec.anf(extensionEquals(extension));
        }
        if(StringUtils.hasText(query)){

            spec = spec.and(anyOf(name_list))
        }

        return findALL(spec);
    }
}