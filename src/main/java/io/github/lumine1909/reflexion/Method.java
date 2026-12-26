package io.github.lumine1909.reflexion;

import io.github.lumine1909.reflexion.exception.OperationException;

import java.lang.invoke.MethodHandle;

/**
 * A high-performance wrapper around {@link java.lang.reflect.Method} or {@link java.lang.reflect.Constructor} backed by {@link MethodHandle}.
 *
 * <p>This abstraction provides:
 * <ul>
 *   <li>Fast invocation via inlined {@link MethodHandle#invokeExact}</li>
 *   <li>Fallback to uninlined {@link MethodHandle#invokeExact}</li>
 *   <li>Automatic handling of static, virtual, special methods and constructor</li>
 *   <li>Varargs spreading for high-arity methods</li>
 * </ul>
 *
 * <p>All reflective failures are wrapped in {@link OperationException}.</p>
 *
 * @param <T> the method return type
 */
public interface Method<T> {

    int STATIC = 1;
    int NO_INSTANCE = 2;

    /**
     * Looks up a method by name, return type, and parameter types
     * from the given class.
     *
     * @param clazz      declaring class
     * @param name       method name
     * @param returnType expected return type
     * @param paramTypes parameter types
     * @param <T>        return type
     * @return a {@link Method} wrapper
     * @throws io.github.lumine1909.reflexion.exception.NotFoundException if field not found
     */
    static <T> Method<T> of(java.lang.Class<?> clazz, String name, java.lang.Class<T> returnType, java.lang.Class<?>... paramTypes) {
        return io.github.lumine1909.reflexion.Class.of(clazz).getMethod(name, returnType, paramTypes);
    }

    /**
     * Looks up a method by name, return type, and parameter types from given class.
     *
     * @param clazz      declaring class
     * @param name       method name
     * @param flag       method flag
     * @param returnType expected return type
     * @param paramTypes parameter types
     * @param <T>        return type
     * @return a {@link Method} wrapper
     */
    static <T> Method<T> of(java.lang.Class<?> clazz, String name, int flag, java.lang.Class<T> returnType, java.lang.Class<?>... paramTypes) {
        return io.github.lumine1909.reflexion.Class.of(clazz).getMethod(name, flag, returnType, paramTypes);
    }

    /**
     * Looks up a method by name, return type, and parameter types from given class name.
     *
     * @param className  fully-qualified class name
     * @param name       method name
     * @param returnType expected return type
     * @param paramTypes parameter types
     * @param <T>        return type
     * @return a {@link Method} wrapper
     */
    static <T> Method<T> of(String className, String name, java.lang.Class<T> returnType, java.lang.Class<?>... paramTypes) {
        return io.github.lumine1909.reflexion.Class.forName(className).getMethod(name, returnType, paramTypes);
    }

    /**
     * Looks up a method by name, return type, and parameter types from the given class name.
     *
     * @param className  fully-qualified class name
     * @param name       method name
     * @param flag       method flag
     * @param returnType expected return type
     * @param paramTypes parameter types
     * @param <T>        return type
     * @return a {@link Method} wrapper or {@code null} if not found
     */
    static <T> Method<T> of(String className, String name, int flag, java.lang.Class<T> returnType, java.lang.Class<?>... paramTypes) {
        io.github.lumine1909.reflexion.Class<?> clazz = io.github.lumine1909.reflexion.Class.forName(className, flag);
        return clazz == null ? null : clazz.getMethod(name, flag, returnType, paramTypes);
    }

    Invoker<T> invoker();

    /**
     * Invokes the underlying method.
     *
     * <p>For instance methods, {@code instance} must be non-null.
     * For static methods, {@code instance} is ignored and may be {@code null}.</p>
     *
     * @param instance target instance, or {@code null} for static methods
     * @param args     method arguments
     * @return invocation result
     * @throws OperationException if invocation fails
     */
    default T invoke(Object instance, Object... args) {
        return invoker().invoke(instance, args);
    }

    default T invoke(Object instance) {
        return invoker().invoke(instance);
    }

    default T invoke(Object instance, Object arg0) {
        return invoker().invoke(instance, arg0);
    }

    default T invoke(Object instance, Object arg0, Object arg1) {
        return invoker().invoke(instance, arg0, arg1);
    }

    default T invoke(Object instance, Object arg0, Object arg1, Object arg2) {
        return invoker().invoke(instance, arg0, arg1, arg2);
    }

    default T invoke(Object instance, Object arg0, Object arg1, Object arg2, Object arg3) {
        return invoker().invoke(instance, arg0, arg1, arg2, arg3);
    }

    /**
     * Returns wrapped Java {@link java.lang.reflect.Method} object.
     *
     * @return wrapped Java method, nullable
     */
    default java.lang.reflect.Method javaMethod() {
        return invoker().javaMethod();
    }

    /**
     * Returns wrapped Java {@link MethodHandle} object.
     *
     * @return wrapped method handle
     */
    default MethodHandle handle() {
        return invoker().handle();
    }

    /**
     * Returns number of parameters declared by this method.
     *
     * @return method parameter count
     */
    default int paramCount() {
        return invoker().paramCount();
    }

    /**
     * Returns whether this method is static.
     *
     * @return {@code true} if this method is static
     */
    default boolean isStatic() {
        return invoker().isStatic();
    }
}