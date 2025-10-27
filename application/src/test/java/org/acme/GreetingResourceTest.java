package org.acme;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;

@QuarkusTest
class GreetingResourceTest {

  TestSessionFactory factoryManager = new TestSessionFactory();

  @Test
  void testHelloEndpoint() {
    persistEntity();
    getEntity();
  }

  public void persistEntity() {

    MyEntity myEntity = new MyEntity();
    myEntity.gender = Gender.MALE;
    myEntity.field = "Alice";

    factoryManager.sessionFactory.inStatelessTransaction(session -> {
      session.insert(myEntity);
    });
  }

  public void getEntity() {
    TestSessionFactory factoryManager = new TestSessionFactory();

    factoryManager.sessionFactory.inStatelessSession(session -> {
      MyEntity found = session.get(MyEntity.class, 1L);
      System.out.println("Fetched entity: " + found);
    });
  }
}
