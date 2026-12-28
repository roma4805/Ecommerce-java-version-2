package com.ecommerce.model;

import java.util.Collection;

/** Dépôt générique illustrant les principes PECS. */
public class Depot<T> {

    private final Collection<T> elements;

    public Depot(Collection<T> elements) {
        this.elements = elements;
    }

    /** extends : la source peut contenir T ou un sous-type de T. */
    public void ajouterTous(Collection<? extends T> sources) {
        elements.addAll(sources);
    }

    /** super : la destination doit accepter T ou un de ses super-types. */
    public void copierDans(Collection<? super T> destination) {
        destination.addAll(elements);
    }

    public Collection<T> getElements() {
        return elements;
    }
}
