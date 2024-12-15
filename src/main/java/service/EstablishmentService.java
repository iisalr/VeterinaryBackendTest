package service;

import java.util.ArrayList;
import java.util.List;
import model.EstablishmentTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 *
 * @author Sebastián Velázquez Guillén
 */
@Service
public class EstablishmentService {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public EstablishmentService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;

    }

    public EstablishmentTO getEstablishmentById(int idParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM establishment_table WHERE id_establishment = ?";

        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{idParam}, (rs, rowNum) -> new EstablishmentTO(
                    rs.getInt("id_establishment"),
                    rs.getString("name_establishment"),
                    rs.getString("location_establishment"),
                    rs.getString("phone_establishment"),
                    rs.getString("facebook_establishment"),
                    rs.getString("whatsapp_establishment"),
                    rs.getString("instagram_establishment"),
                    detailService.getDetailByCode(rs.getString("status_establishment"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return null;
        }
    }

    public List<EstablishmentTO> getAllEstablishment() {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM establishment_table";
        try {
            return jdbcTemplate.query(sql, (rs, rowNum) -> new EstablishmentTO(
                    rs.getInt("id_establishment"),
                    rs.getString("name_establishment"),
                    rs.getString("location_establishment"),
                    rs.getString("phone_establishment"),
                    rs.getString("facebook_establishment"),
                    rs.getString("whatsapp_establishment"),
                    rs.getString("instagram_establishment"),
                    detailService.getDetailByCode(rs.getString("status_establishment"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
    
    public List<EstablishmentTO> getEstablishmentActive() {
        DetailService detailService = new DetailService(jdbcTemplate);
        String sql = "SELECT * FROM establishment_table WHERE status_establishment = ?";
        try {
            return jdbcTemplate.query(sql, new Object[]{"ACTIVED_ESTABLISHMENT"}, (rs, rowNum) -> new EstablishmentTO(
                    rs.getInt("id_establishment"),
                    rs.getString("name_establishment"),
                    rs.getString("location_establishment"),
                    rs.getString("phone_establishment"),
                    rs.getString("facebook_establishment"),
                    rs.getString("whatsapp_establishment"),
                    rs.getString("instagram_establishment"),
                    detailService.getDetailByCode(rs.getString("status_establishment"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }

    public List<EstablishmentTO> getEstablishmentsBySearchAdmin(String searchParam, String statusParam) {
        DetailService detailService = new DetailService(jdbcTemplate);
        StringBuilder sql = new StringBuilder("SELECT * FROM establishment_table");
        List<Object> params = new ArrayList<>();
        boolean hasWhereClause = false;
        if (!searchParam.equals("EMPTY")) {
            searchParam = "%" + searchParam + "%";
            sql.append(" WHERE name_establishment LIKE ? ");
            params.add(searchParam);
            hasWhereClause = true;
        }
        if (!statusParam.equals("EMPTY")) {
            sql.append(hasWhereClause ? " AND" : " WHERE");
            sql.append(" status_establishment = ?");
            params.add(statusParam);
            hasWhereClause = true;
        }
        try {
            return jdbcTemplate.query(sql.toString(), params.isEmpty() ? null : params.toArray(), (rs, rowNum) -> new EstablishmentTO(
                    rs.getInt("id_establishment"),
                    rs.getString("name_establishment"),
                    rs.getString("location_establishment"),
                    rs.getString("phone_establishment"),
                    rs.getString("facebook_establishment"),
                    rs.getString("whatsapp_establishment"),
                    rs.getString("instagram_establishment"),
                    detailService.getDetailByCode(rs.getString("status_establishment"))
            ));
        } catch (DataAccessException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
            return List.of();
        }
    }
    
    public boolean updateEstablishment(EstablishmentTO establishment) {
        String sql = "UPDATE establishment_table "
                + "SET name_establishment = ?, location_establishment = ?, phone_establishment = ?, "
                + "facebook_establishment = ?, whatsapp_establishment = ?, instagram_establishment = ?, status_establishment = ? "
                + "WHERE id_establishment = ?";

        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    establishment.getNameEstablishment(),
                    establishment.getLocationEstablishment(),
                    establishment.getPhoneEstablishment(),
                    establishment.getFacebookEstablishment(),
                    establishment.getWhatsappEstablishment(),
                    establishment.getInstagramEstablishment(),
                    establishment.getStatusEstablishment().getCodeDetail(),
                    establishment.getIdEstablishment()
            );

            return rowsAffected > 0;
        } catch (DataAccessException e) {
            System.err.println("Error al actualizar el establecimiento: " + e.getMessage());
            return false;
        }
    }
    
    public boolean createEstablishment(EstablishmentTO establishment) {
        DetailService detailService = new  DetailService(jdbcTemplate);
        if (establishment.getStatusEstablishment() == null) {
            establishment.setStatusEstablishment(detailService.getDetailByCode("ACTIVED_ESTABLISHMENT"));
        }

        String sql = "INSERT INTO establishment_table "
                + "(name_establishment, location_establishment, phone_establishment, "
                + "facebook_establishment, whatsapp_establishment, instagram_establishment, status_establishment) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            int rowsAffected = jdbcTemplate.update(sql,
                    establishment.getNameEstablishment(),
                    establishment.getLocationEstablishment(),
                    establishment.getPhoneEstablishment(),
                    establishment.getFacebookEstablishment(),
                    establishment.getWhatsappEstablishment(),
                    establishment.getInstagramEstablishment(),
                    establishment.getStatusEstablishment().getCodeDetail()
            );

            return rowsAffected > 0;
        } catch (DataAccessException e) {
            System.err.println("Error al crear el establecimiento: " + e.getMessage());
            return false;
        }
    }
}