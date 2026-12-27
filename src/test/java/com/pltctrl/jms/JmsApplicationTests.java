package com.pltctrl.jms;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:jms;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"jms.admin.matricula=000001",
		"jms.admin.password=123456"
})
class JmsApplicationTests {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void contextLoads() {
	}

	@Test
	void flywayAppliesInitialSchemaMigration() {
		Integer appliedMigrations = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM \"flyway_schema_history\" WHERE \"version\" = '1' AND \"success\" = TRUE",
				Integer.class);

		Assertions.assertNotNull(appliedMigrations);
		Assertions.assertEquals(1, appliedMigrations);
	}

	@Test
	void flywayAppliesInventoryModelMigration() {
		Integer appliedMigrations = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM \"flyway_schema_history\" WHERE \"version\" = '2' AND \"success\" = TRUE",
				Integer.class);

		Assertions.assertNotNull(appliedMigrations);
		Assertions.assertEquals(1, appliedMigrations);
	}

	@Test
	void flywayAppliesUserSecurityMigration() {
		Integer appliedMigrations = jdbcTemplate.queryForObject(
				"SELECT COUNT(*) FROM \"flyway_schema_history\" WHERE \"version\" = '3' AND \"success\" = TRUE",
				Integer.class);

		Assertions.assertNotNull(appliedMigrations);
		Assertions.assertEquals(1, appliedMigrations);
	}

}
