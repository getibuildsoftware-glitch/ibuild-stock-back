package com.ibuildsoftware.stock.repository;

import com.ibuildsoftware.stock.model.Category;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /*
     * Retrieves all categories for the company passed as a parameter
     */
    @Query("select c from Category c where c.company.id = :companyId")
    List<Category> findAll(@Param("companyId") Long companyId);

    /*Busca as categroias por partes ou nome completo passado por parametro e da empresa passada por parametro*/
    @Query(value = "select c.* from category c where c.company_id = :companyId "
            + "and unaccent(upper(trim(c.name))) "
            + "like unaccent(upper(concat('%', trim(:name), '%')))",
            nativeQuery = true)
    List<Category> findByName(@Param("name") String name, @Param("companyId") Long companyId);

    /*Retorna true se já existir categoria com o mesmo nome para a mesma empresa, no caso não podemso deixar salvar para não ficar repetido no banco de dados*/
    @Query(value = "select count(c.id) > 0 from category c where c.company_id = :companyId "
            + "and unaccent(upper(trim(c.name))) "
            + "= unaccent(upper(trim(:name)))",
            nativeQuery = true)
    boolean existsByName(@Param("name") String name, @Param("companyId") Long companyId);

    /*Verifica se existe outra categoria no banco de dados com o mesmo nome mas ID diferentes da que está tentando atualizar*/
    @Query(value = "select count(c.id) > 0 from category c where c.company_id = :companyId "
            + "and unaccent(upper(trim(c.name))) "
            + "= unaccent(upper(trim(:name))) and c.id <> :id",
            nativeQuery = true)
    boolean existsByNameAndIdNot(@Param("id") Long id, @Param("name") String name, @Param("companyId") Long companyId);

    /*Delete de um categoria de uma determinada empresa*/
    @Transactional
    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("delete from Category c where c.company.id = :companyId and c.id = :id")
    void deleteById(@Param("id") Long id, @Param("companyId") Long companyId);
}
