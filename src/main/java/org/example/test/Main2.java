package org.example.test;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.inject.Inject;
import javax.inject.Named;
import java.util.List;

@Named("main2Bean")
public class Main2 {

    @Inject
    @Named("entityService2")
    private IEntityService2 entityService;

    public void createEntity(){
        entityService.createEntity();
    }

    public List<Child> fetchEntity(){
        return  entityService.fetchChild();
    }

    public static void main(String[] args) {
        System.out.println("Logger: " + org.slf4j.LoggerFactory.getILoggerFactory().getClass());
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(BeanFactory.class, PersistenceConfig.class);
        Main2 main2 = applicationContext.getBean(Main2.class);
        main2.createEntity();
        List<Child> children = main2.fetchEntity();
        if(children!=null && children.size()>0){
            System.out.println("Child Id: = " + children.get(0).getId());
        }
    }
}