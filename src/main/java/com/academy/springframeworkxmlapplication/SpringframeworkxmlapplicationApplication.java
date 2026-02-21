package com.academy.springframeworkxmlapplication;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringframeworkxmlapplicationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringframeworkxmlapplicationApplication.class, args);
		
		/*
		System.out.println("XML factory");
		//XML Factory
		
		DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
		XmlBeanDefinitionReader reader= new XmlBeanDefinitionReader (factory);
		reader.setValidationMode(XmlBeanDefinitionReader.VALIDATION_NONE);
		
		reader.loadBeanDefinitions("beans.xml");
		System.out.println("Creating bean of football");
		
		Football football = (Football) factory.getBean("football");
		System.out.println("FootBall Bean created");
		System.out.println(football.getPass());
		football.getPass();
		
		factory.destroySingletons();
		*/
		
		/*
		XML factory
		Creating bean of football
		Initializing Football Bean
		Football bean created
		Passing Variable 
		Destroying Football Bean */
		
		/* -------------------------------------------------------
		Application Context
		Initializing Football Bean
		Creating bean of football
		Bean created
		Destroying Football Bean */

		
		System.out.println("Application Context");
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext ();
		context.setValidating(false);
		context.setConfigLocation("beans.xml");
		context.refresh();
		
		System.out.println("Creating bean of football");
		Football football = (Football) context.getBean("football");
		System.out.println("Bean created");
		football.getPass();
		
		
		
		context.close();
		
		//@Autowired
		//Football football;
		
		//bydefault bean scope = singleton
		
	}

}
