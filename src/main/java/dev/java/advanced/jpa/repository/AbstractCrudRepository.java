package dev.java.advanced.jpa.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class AbstractCrudRepository<ID, T> {

    @PersistenceContext(name = "jpa-unit")
    protected EntityManager em;

    private Class<T> entityClass;

    protected AbstractCrudRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public T create(T entity) {
        em.persist(entity);
        return entity;
    }

    public T update(T entity) {
        return em.merge(entity);
    }

    public void delete(T entity) {
        T managed = em.contains(entity) ? entity : em.merge(entity);
        em.remove(managed);
    }

    public boolean deleteById(ID id) {
        Optional<T> entity = findById(id);
        entity.ifPresent(this::delete);
        return entity.isPresent();
    }

    public Optional<T> findById(ID id) {
        return Optional.ofNullable(em.find(entityClass, id));
    }

    public Optional<T> findByIdForUpdate(ID id) {
        Map<String, Object> hints = Map.of("jakarta.persistence.lock.timeout", 2000);
        return Optional.ofNullable(
            em.find(
                entityClass,
                id,
                LockModeType.PESSIMISTIC_WRITE,
                hints
            ));
    }

    public List<T> findAll() {
        return em.createQuery(
            "SELECT e FROM " + entityClass.getSimpleName() + " e",
            entityClass
        ).getResultList();
    }

    public long count() {
        return em.createQuery(
            "SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e",
            Long.class
        ).getSingleResult();
    }

}
