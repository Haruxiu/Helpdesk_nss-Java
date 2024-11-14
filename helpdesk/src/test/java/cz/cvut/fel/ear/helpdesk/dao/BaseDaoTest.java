package cz.cvut.fel.ear.helpdesk.dao;

import cz.cvut.fel.ear.helpdesk.HelpdeskApplication;
import cz.cvut.fel.ear.helpdesk.entities.Status;
import cz.cvut.fel.ear.helpdesk.environment.Generator;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ComponentScan(basePackageClasses = HelpdeskApplication.class)
@ActiveProfiles("test")
public class BaseDaoTest {

    @Autowired
    TestEntityManager em;

    @Autowired
    StatusDao statusDao;
    @Test
    public void persistSpecifiedInstance(){
        final Status status = Generator.generateStatus();
        statusDao.persist(status);
        assertNotNull(status.getId());
        final Status res = em.find(Status.class, status.getId());
        assertNotNull(res);
        assertEquals(status.getId(), res.getId());
        assertEquals(status.getName(), res.getName());
    }

    @Test
    public void findSpecifiedInstanceById(){
        final Status status = Generator.generateStatus();
        em.persistAndFlush(status);
        assertNotNull(status.getId());
        final Status res = statusDao.find(status.getId());
        assertNotNull(res);
        assertEquals(status.getId(), res.getId());
        assertEquals(status.getName(), res.getName());
    }
    @Test
    public void findAllSavedInstances(){
        int instanceCnt = 5;
        final List<Status> expected = new ArrayList<>();
        for(int i = 0; i < instanceCnt; i++){
            Status st = Generator.generateStatus();
            em.persist(st);
            expected.add(st);
        }
        em.flush();
        final List<Status> res = statusDao.findAll();
        assertEquals(instanceCnt, res.size());
        for(int i = 0; i < instanceCnt; i++){
            assertEquals(expected.get(i).getId(), res.get(i).getId() );
        }
    }
    @Test
    public void updateExistingInstance() {
        final Status status = Generator.generateStatus();
        em.persistAndFlush(status);

        final Status update = new Status();
        update.setId(status.getId());
        final String newName = "New status name";
        update.setName(newName);
        statusDao.update(update);

        final Status result = statusDao.find(status.getId());
        assertNotNull(result);
        assertEquals(status.getName(), result.getName());
    }
    @Test
    public void removeRemovesSpecifiedInstance() {
        final Status status = Generator.generateStatus();
        em.persistAndFlush(status);
        assertNotNull(em.find(Status.class, status.getId()));
        em.detach(status);

        statusDao.remove(status);
        assertNull(em.find(Status.class, status.getId()));
    }
    @Test
    public void removeDoesNothingWhenInstanceDoesNotExist() {
        final Status cat = Generator.generateStatus();
        cat.setId(123L);
        assertNull(em.find(Status.class, cat.getId()));

        statusDao.remove(cat);
        assertNull(em.find(Status.class, cat.getId()));
    }
    @Test
    public void existsReturnsTrueForExistingIdentifier() {
        final Status cat = Generator.generateStatus();
        em.persistAndFlush(cat);
        assertTrue(statusDao.exists(cat.getId()));
        assertFalse(statusDao.exists(-1L));
    }

}
