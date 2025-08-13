package com.saas.customer_information.utility;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.stereotype.Component;

/**
 * This component provides a bridge between Spring-managed beans and non-Spring-managed
 * classes like JPA Entity Listeners. It allows the BaseEntityListener to access
 * the SecurityUtil bean.
 */
@Component
@RequiredArgsConstructor
public class EntityListenerInjector {

    private final ListableBeanFactory beanFactory;

    private static EntityListenerInjector instance;

    @PostConstruct
    public void init() {
        instance = this;
    }

    /**
     * Retrieves a Spring-managed bean of the specified type.
     *
     * @param beanType The class of the bean to retrieve.
     * @param <T> The type of the bean.
     * @return The Spring-managed bean instance.
     */
    public static <T> T get(Class<T> beanType) {
        if (instance == null) {
            // This can happen in unit tests if the context is not loaded
            return null;
        }
        return instance.beanFactory.getBean(beanType);
    }
}