package com.ibuildsoftware.stock.model;

import org.hibernate.proxy.HibernateProxy;

public abstract class BaseEntity {

    public abstract Long getId();

    @Override
    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (other == null || classeDaEntidade(this) != classeDaEntidade(other)) {
            return false;
        }

        Long id = getId();
        return id != null && id.equals(((BaseEntity) other).getId());
    }

    @Override
    public final int hashCode() {
        return classeDaEntidade(this).hashCode();
    }

    /**
     * Entity class, including for an uninitialized proxy with no open session
     * ({@code Hibernate.getClassLazy} requires a session). This works because
     * the project does not use inheritance between entities: the proxy's mapped
     * class is the actual entity class.
     */
    private static Class<?> classeDaEntidade(Object objeto) {
        return objeto instanceof HibernateProxy proxy
                ? proxy.getHibernateLazyInitializer().getPersistentClass()
                : objeto.getClass();
    }
}
