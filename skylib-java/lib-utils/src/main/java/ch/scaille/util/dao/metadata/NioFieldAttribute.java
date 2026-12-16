package ch.scaille.util.dao.metadata;

import org.jspecify.annotations.Nullable;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;

public class NioFieldAttribute<T, V> extends FieldAttribute<T, V> {

    private final MethodHandle getter;
    @Nullable
    private final MethodHandle setter;

    public NioFieldAttribute(String name, Field field) {
        super(name, field);
        try {
            getter = MethodHandles.lookup().findGetter(field.getDeclaringClass(), field.getName(), field.getType());
            if (!isReadOnly()) {
                setter = MethodHandles.lookup().findSetter(field.getDeclaringClass(), field.getName(), field.getType());
            } else {
                setter = null;
            }
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new IllegalStateException("Cannot find getter/setter for " + name, e);
        }
    }

    @Nullable
    @Override
    public Object getValueOf(T from) {
        try {
            return getter.bindTo(from).invoke();
        } catch (Throwable e) {
            throw new IllegalStateException("Cannot invoker getter", e);
        }
    }

    @Override
    public void setValueOf(T to, @Nullable Object value) {
        try {
            if (isReadOnly() || setter == null) {
                throw new IllegalStateException("Attribute " + getDeclaringType().getName() + '.' + getName() + " is read-only");
            }
            setter.bindTo(to).invoke(value);
        } catch (Throwable e) {
            throw new IllegalStateException("Cannot invoker setter", e);
        }
    }

}
