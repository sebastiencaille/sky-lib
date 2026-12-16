package ch.scaille.testing.testpilot;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Objects;

public class ComponentProxy<A extends Annotation> implements InvocationHandler {

    public interface ComponentLoader<A extends Annotation, C> {
        C loadElement(A annotation, String name, Object[] args, Class<?> returnClazz);
    }

    private final ComponentLoader<A, ?> componentLoader;
    private final Class<A> annotationClass;

    public ComponentProxy(Class<A> annotationClass, ComponentLoader<A, ?> componentLoader) {
        this.componentLoader = componentLoader;
        this.annotationClass = annotationClass;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) {
        return  componentLoader.loadElement(Objects.requireNonNull(method.getAnnotation(annotationClass), () -> "Method is not annotated: " + method.getName()),
                method.getName(), args, method.getReturnType());
    }

    public static <P, A extends Annotation, C> P forPage(Class<P> componentsIface, Class<A> annotationClass,
                                                      ComponentLoader<A, C> componentLoader) {
        return (P) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{ componentsIface }, new ComponentProxy(annotationClass, componentLoader));
    }

}
