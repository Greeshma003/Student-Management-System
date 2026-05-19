package RestApis.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<students,Long> {

    // SELECT * FROM students WHERE name = ?
    List<students> findByName(String name);

    // SELECT * FROM students WHERE email = ?
    Optional<students> findByEmail(String email);

    // SELECT * FROM students WHERE name = ? AND email = ?
    Optional<students> findByNameAndEmail(String name, String email);

    // SELECT * FROM students WHERE name = ? OR email = ?
    List<students> findByNameOrEmail(String name, String email);

    // SELECT * FROM students WHERE name LIKE '%value%'
    List<students> findByNameContaining(String name);

    // SELECT * FROM students WHERE name LIKE 'value%'
    List<students> findByNameStartingWith(String name);

    // SELECT * FROM students WHERE name LIKE '%value'
    List<students> findByNameEndingWith(String name);

    // SELECT count(*) FROM students WHERE name = ?
    Long countByName(String name);

    // DELETE FROM students WHERE name = ?
    void deleteByName(String name);

    // SELECT * FROM students WHERE name = ? ORDER BY email ASC
    List<students> findByNameOrderByEmailAsc(String name);

}
