package repository;

import entity.Food;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Repository
@Transactional
public class FoodRepository {
    @PersistenceContext  /*    @PersistenceContext is used in Spring (or Java EE/Jakarta EE) to inject an EntityManager automatically.
    The EntityManager is responsible for handling all database operations like saving, updating, deleting, and querying entities.
    OR Use @Autowired → for injecting Spring beans like services, repositories, and controllers     */
    private EntityManager entityManager;
    public void save(Food food){
       entityManager.persist(food);
    }
    public void  update(Food food){
        entityManager.merge(food);
    }
}
