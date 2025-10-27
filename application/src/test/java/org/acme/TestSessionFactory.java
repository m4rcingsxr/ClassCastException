package org.acme;

import org.eclipse.microprofile.config.ConfigProvider;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.cfg.Configuration;

class TestSessionFactory {

  private static final String PORT = "quarkus.datasource.devservices.port";
  private static final String USERNAME = "quarkus.datasource.devservices.username";
  private static final String PASSWORD = "quarkus.datasource.devservices.password";
  private static final String PHYSICAL_NAMING_STRATEGY = "quarkus.hibernate-orm.physical-naming-strategy";

  final Class<?>[] annotatedClasses = {MyEntity.class};
  final SessionFactory sessionFactory;

  {
    this.sessionFactory = initializeSessionFactory();
  }


  public SessionFactory initializeSessionFactory() {
    String port = getConfigurationValue(PORT);
    String username = getConfigurationValue(USERNAME);
    String password = getConfigurationValue(PASSWORD);
    String namingStrategy = getConfigurationValue(PHYSICAL_NAMING_STRATEGY);
    String url = "jdbc:postgresql://localhost:" + port + "/quarkus";

    Configuration configuration = new Configuration();
    configuration.setProperty(AvailableSettings.JAKARTA_JDBC_URL, url);
    configuration.setProperty(AvailableSettings.JAKARTA_JDBC_USER, username);
    configuration.setProperty(AvailableSettings.JAKARTA_JDBC_PASSWORD, password);
    configuration.setProperty(AvailableSettings.SHOW_SQL, "true");
    configuration.setProperty(AvailableSettings.FORMAT_SQL, "true");
    configuration.setProperty(AvailableSettings.PHYSICAL_NAMING_STRATEGY, namingStrategy);
    configuration.setProperty(AvailableSettings.USE_SECOND_LEVEL_CACHE, "false");
    configuration.setProperty(AvailableSettings.PREFER_NATIVE_ENUM_TYPES, "true");
    configuration.setProperty(AvailableSettings.JDBC_TIME_ZONE, "UTC");
    configuration.addAnnotatedClasses(annotatedClasses);

    return configuration.buildSessionFactory();
  }

  String getConfigurationValue(String property) {
    return ConfigProvider.getConfig().getValue(property, String.class);
  }
}
