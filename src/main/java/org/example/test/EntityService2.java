package org.example.test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Named;
import java.util.ArrayList;
import java.util.List;

@Named("entityService2")
public class EntityService2 implements IEntityService2 {

    @PersistenceContext
    private EntityManager em2;


    @Override
    @Transactional
    public void createEntity() {
        Parent parent= new Parent();
        parent.setName("Parent 1");
        parent.setId(1L);
        em2.persist(parent);

        Child child1 = new Child(); child1.setName("Child 1");
        child1.setId(1L);
        child1.setParent(parent);
        List<Child> childList = new ArrayList<>();
        childList.add(child1);
        parent.setChildren(childList);

    }

    @Transactional
    @Override
    public List<Child> fetchChild() {
        Parent fetched = em2.getReference(Parent.class, 1L);
        if(fetched!=null){
            System.out.println("Parents found, child size: " + fetched.getChildren().size());
            Child childFetched = em2.getReference(Child.class, 1L);
            if(childFetched !=null) {
                System.out.println("Child found, child id: " + childFetched.getId() + " parent ID : " + childFetched.getParentId());
            }
            return fetched.getChildren();
        }
        return null;
    }
}
