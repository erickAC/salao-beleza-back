package br.com.salaobeleza.salaobeleza.infra.configs;

import java.io.IOException;
import java.lang.reflect.Type;

import org.hibernate.type.descriptor.WrapperOptions;
import org.hibernate.type.descriptor.java.JavaType;
import org.hibernate.type.format.AbstractJsonFormatMapper;
import tools.jackson.core.JsonGenerator;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.json.JsonMapper;

public final class HibernateJsonMapper extends AbstractJsonFormatMapper {

  private final JsonMapper mapper;

  public HibernateJsonMapper() {
    this.mapper = JsonMapper.builder().build();
  }

  @Override public boolean supportsSourceType(Class<?> sourceType) {
    return JsonParser.class.isAssignableFrom(sourceType);
  }

  @Override public boolean supportsTargetType(Class<?> targetType) {
    return JsonGenerator.class.isAssignableFrom(targetType);
  }

  @Override public <T> void writeToTarget(T value, JavaType<T> javaType, Object target, WrapperOptions options)
      throws IOException {
    mapper.writerFor(mapper.constructType(javaType.getJavaType())).writeValue((JsonGenerator) target, value);
  }

  @Override public <T> T readFromSource(JavaType<T> javaType, Object source, WrapperOptions options)
      throws IOException {
    return mapper.readValue((JsonParser) source, mapper.constructType(javaType.getJavaType()));
  }

  @Override
  protected <T> T fromString(CharSequence charSequence, Type type) {
    return mapper.readValue(charSequence.toString(), mapper.constructType(type));
  }

  @Override
  protected <T> String toString(T value, Type type) {
    return mapper.writerFor(mapper.constructType(type)).writeValueAsString(value);
  }
}
