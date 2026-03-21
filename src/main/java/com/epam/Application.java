package com.epam;

import com.epam.config.ApplicationConfiguration;
import com.epam.service.PointCutTest;
import com.epam.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main( String[] args ) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfiguration.class);
        PointCutTest bean = context.getBean(PointCutTest.class);
        UserService userServiceBean = context.getBean(UserService.class);
        bean.exampleMethod();
        userServiceBean.getUser(-1);
        userServiceBean.saveUser("Umar");
    }
}
