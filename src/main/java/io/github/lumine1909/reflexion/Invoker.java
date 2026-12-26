package io.github.lumine1909.reflexion;

import io.github.lumine1909.reflexion.exception.OperationException;
import io.github.lumine1909.reflexion.internal.InvokerUtil;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.util.function.Supplier;

import static io.github.lumine1909.reflexion.Method.NO_INSTANCE;
import static io.github.lumine1909.reflexion.Method.STATIC;

public final class Invoker<T> {

    private final java.lang.reflect.Method javaMethod;
    private final int paramCount;
    private final int flag;
    private final MethodHandle handle;
    private final Supplier<MethodHandle> invoker;

    Invoker(java.lang.reflect.Method javaMethod, int paramCount, int flag, MethodHandle handle) {
        this.javaMethod = javaMethod;
        this.paramCount = paramCount;
        this.flag = flag;
        this.handle = handle;
        this.invoker = InvokerUtil.inline(convert(handle, paramCount, (flag & NO_INSTANCE) == NO_INSTANCE));
    }

    private static MethodHandle convert(MethodHandle handle, int paramCount, boolean noInstance) {
        if (noInstance) {
            handle = MethodHandles.dropArguments(handle, 0, Object.class);
        }
        if (paramCount > 4) {
            handle = handle.asSpreader(Object[].class, handle.type().parameterCount() - 1);
        }
        return handle;
    }

    @SuppressWarnings("unchecked")
    T invoke(Object instance, Object... args) {
        try {
            return (T) invoker.get().invokeExact(instance, args);
        } catch (Throwable t) {
            throw new OperationException(t);
        }
    }

    @SuppressWarnings("unchecked")
    T invoke(Object instance) {
        try {
            return (T) invoker.get().invokeExact(instance);
        } catch (Throwable t) {
            throw new OperationException(t);
        }
    }

    @SuppressWarnings("unchecked")
    T invoke(Object instance, Object arg0) {
        try {
            return (T) invoker.get().invokeExact(instance, arg0);
        } catch (Throwable t) {
            throw new OperationException(t);
        }
    }

    @SuppressWarnings("unchecked")
    T invoke(Object instance, Object arg0, Object arg1) {
        try {
            return (T) invoker.get().invokeExact(instance, arg0, arg1);
        } catch (Throwable t) {
            throw new OperationException(t);
        }
    }

    @SuppressWarnings("unchecked")
    T invoke(Object instance, Object arg0, Object arg1, Object arg2) {
        try {
            return (T) invoker.get().invokeExact(instance, arg0, arg1, arg2);
        } catch (Throwable t) {
            throw new OperationException(t);
        }
    }

    @SuppressWarnings("unchecked")
    T invoke(Object instance, Object arg0, Object arg1, Object arg2, Object arg3) {
        try {
            return (T) invoker.get().invokeExact(instance, arg0, arg1, arg2, arg3);
        } catch (Throwable t) {
            throw new OperationException(t);
        }
    }

    java.lang.reflect.Method javaMethod() {
        return javaMethod;
    }

    MethodHandle handle() {
        return handle;
    }

    int paramCount() {
        return paramCount;
    }

    boolean isStatic() {
        return (flag & STATIC) == STATIC;
    }
}