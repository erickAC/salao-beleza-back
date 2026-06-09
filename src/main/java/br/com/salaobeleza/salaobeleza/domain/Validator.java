package br.com.salaobeleza.salaobeleza.domain;

public interface Validator<T> {

  T validate(T t);

}
