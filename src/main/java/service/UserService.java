package service;

import java.util.ArrayList;
import java.util.List;
import model.UserTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class UserService {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    public UserTO getUserById(Integer idUserParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        if (idUserParam == null && idUserParam <= 0) {
            throw new IllegalArgumentException("Los valores no pueden estar vacíos");
        }
        String sql = "SELECT * FROM user_table WHERE id_user = ?";
        try {
            UserTO user = jdbcTemplate.queryForObject(sql, new Object[]{idUserParam}, (rs, rowNum) -> new UserTO(
                    rs.getInt("id_user"),
                    rs.getString("name_user"),
                    rs.getString("email_user"),
                    rs.getString("id_document_user"),
                    rs.getString("phone_user"),
                    detailService.getDetailByCode(rs.getString("type_user")),
                    rs.getString("image_user"),
                    rs.getString("password_user"),
                    detailService.getDetailByCode(rs.getString("status_user"))
            ));
            return user;
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            return null;
        }
    }
    
    public Integer getUserByMail(String emailUserParam) {
        if (!StringUtils.hasText(emailUserParam)) {
            throw new IllegalArgumentException("Los valores no pueden estar vacíos");
        }
        String sql = "SELECT id_user FROM user_table WHERE email_user = ?";
        try {
            Integer userId = jdbcTemplate.queryForObject(sql, new Object[]{emailUserParam}, (rs, rowNum) -> rs.getInt("id_user"));
            return userId;
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            return null;
        }
    }

    public List<UserTO> getAllUsers() {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM user_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new UserTO(
                    rs.getInt("id_user"),
                    rs.getString("name_user"),
                    rs.getString("email_user"),
                    rs.getString("id_document_user"),
                    rs.getString("phone_user"),
                    detailService.getDetailByCode(rs.getString("type_user")),
                    rs.getString("image_user"),
                    detailService.getDetailByCode(rs.getString("status_user"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public List<UserTO> getUsersBySearch(String searchParam, String statusParam, String rolParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        StringBuilder sql = new StringBuilder("SELECT * FROM user_table");
        List<Object> params = new ArrayList<>();
        boolean hasWhereClause = false;
        if (!searchParam.equals("EMPTY")) {
            searchParam = "%" + searchParam + "%";
            sql.append(" WHERE (email_user LIKE ? OR name_user LIKE ? OR id_document_user LIKE ? OR phone_user LIKE ?)");
            params.add(searchParam);
            params.add(searchParam);
            params.add(searchParam);
            params.add(searchParam);
            hasWhereClause = true;
        }
        if (!statusParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" status_user = ?");
            params.add(statusParam);
            hasWhereClause = true;
        }
        if (!rolParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" type_user = ?");
            params.add(rolParam);
        }
        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(), (rs, rowNum) -> new UserTO(
                    rs.getInt("id_user"),
                    rs.getString("name_user"),
                    rs.getString("email_user"),
                    rs.getString("id_document_user"),
                    rs.getString("phone_user"),
                    detailService.getDetailByCode(rs.getString("type_user")),
                    rs.getString("image_user"),
                    detailService.getDetailByCode(rs.getString("status_user"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public UserTO getVerifiedUser(String userParam, String passwordParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        if (!StringUtils.hasText(userParam) || !StringUtils.hasText(passwordParam)) {
            throw new IllegalArgumentException("Los valores no pueden estar vacíos");
        }
        String sql = "SELECT * FROM user_table WHERE (email_user = ? OR id_document_user = ? OR phone_user = ?)";
        try {
            UserTO user = jdbcTemplate.queryForObject(sql, new Object[]{userParam, userParam, userParam}, (rs, rowNum) -> new UserTO(
                    rs.getInt("id_user"),
                    rs.getString("name_user"),
                    rs.getString("email_user"),
                    rs.getString("id_document_user"),
                    rs.getString("phone_user"),
                    detailService.getDetailByCode(rs.getString("type_user")),
                    rs.getString("image_user"),
                    rs.getString("password_user"),
                    detailService.getDetailByCode(rs.getString("status_user"))
            ));
            if (user != null && passwordEncoder.matches(passwordParam, user.getPasswordUser())) {
                return user;
            } else {
                return null;
            }
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado: " + e.getMessage());
            return null;
        }
    }

    public Integer createUser(UserTO user) {
        if (!validateCreateUserData(user)) {
            throw new IllegalArgumentException("Datos de usuario inválidos o incompletos");
        }
        String encodedPassword = passwordEncoder.encode(user.getPasswordUser());
        user.setPasswordUser(encodedPassword);

        String sql = "INSERT INTO user_table (name_user, email_user, id_document_user, phone_user, "
                + "image_user, password_user) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    user.getNameUser(),
                    user.getEmailUser(),
                    user.getIdDocumentUser(),
                    user.getPhoneUser(),
                    user.getImageUser(),
                    user.getPasswordUser()
            );
            if (rowsAffected > 0) {
                return rowsAffected;
            }
            return null;
        } catch (DataAccessException e) {
            System.err.println("Error al crear el usuario: " + e.getMessage());
            throw new RuntimeException("Error al crear el usuario", e);
        }
    }

    public UserTO updateUser(UserTO user) {
        if (user == null || user.getIdUser() <= 0) {
            throw new IllegalArgumentException("Usuario inválido o ID faltante");
        }
        if(!user.getPasswordUser().startsWith("$")){
            String encodedPassword = passwordEncoder.encode(user.getPasswordUser());
            user.setPasswordUser(encodedPassword);
        }
        

        String sql = "UPDATE user_table SET name_user = ?, email_user = ?, id_document_user = ?, "
                + "phone_user = ?, type_user = ?, image_user = ?, password_user = ?, status_user = ? "
                + "WHERE id_user = ?";

        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    user.getNameUser(),
                    user.getEmailUser(),
                    user.getIdDocumentUser(),
                    user.getPhoneUser(),
                    user.getTypeUser().getCodeDetail(),
                    user.getImageUser(),
                    user.getPasswordUser(),
                    user.getStatusUser().getCodeDetail(),
                    user.getIdUser()
            );
            if (rowsAffected > 0) {
                return this.getUserById(user.getIdUser());
            } else {
                return null;
            }
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar el usuario: " + e.getMessage());
            throw new RuntimeException("Error al actualizar el usuario", e);
        }
    }
    
    public Integer updatePassword(Integer idParam, String passwordParam) {
        if (idParam == null || idParam <= 0) {
            throw new IllegalArgumentException("ID inválido o faltante");
        }
        if (passwordParam.isEmpty() || passwordParam.equals("")) {
            throw new IllegalArgumentException("Contrasena invalida");
        }
        
        String encodedPassword = passwordEncoder.encode(passwordParam);

        String sql = "UPDATE user_table SET password_user = ? WHERE id_user = ?";

        try {
            int rowsAffected = jdbcTemplate.update(sql,encodedPassword, idParam);
            if (rowsAffected > 0) {
                return rowsAffected;
            } else {
                return null;
            }
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar el usuario: " + e.getMessage());
            throw new RuntimeException("Error al actualizar el usuario", e);
        }
    }

    private boolean validateCreateUserData(UserTO user) {
        return user != null
                && StringUtils.hasText(user.getNameUser())
                && StringUtils.hasText(user.getEmailUser())
                && StringUtils.hasText(user.getIdDocumentUser())
                && StringUtils.hasText(user.getPhoneUser())
                && StringUtils.hasText(user.getPasswordUser());
    }

}
