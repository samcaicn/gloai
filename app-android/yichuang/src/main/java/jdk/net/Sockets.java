package jdk.net;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.DatagramSocket;
import java.net.MulticastSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import sun.net.ExtendedOptionsImpl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Sockets {
    private static Method dsiGetOption;
    private static Method dsiSetOption;
    private static final HashMap<Class<?>, Set<SocketOption<?>>> options = new HashMap<>();
    private static Method siGetOption;
    private static Method siSetOption;

    static {
        initOptionSets();
        AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: jdk.net.Sockets.1
            @Override // java.security.PrivilegedAction
            public Void run() {
                Sockets.initMethods();
                return null;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initMethods() {
        try {
            Class<?> clazz = Class.forName("java.net.SocketSecrets");
            siSetOption = clazz.getDeclaredMethod("setOption", Object.class, SocketOption.class, Object.class);
            siSetOption.setAccessible(true);
            siGetOption = clazz.getDeclaredMethod("getOption", Object.class, SocketOption.class);
            siGetOption.setAccessible(true);
            dsiSetOption = clazz.getDeclaredMethod("setOption", DatagramSocket.class, SocketOption.class, Object.class);
            dsiSetOption.setAccessible(true);
            dsiGetOption = clazz.getDeclaredMethod("getOption", DatagramSocket.class, SocketOption.class);
            dsiGetOption.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            throw new InternalError(e);
        }
    }

    private static <T> void invokeSet(Method method, Object socket, SocketOption<T> option, T value) throws IOException {
        try {
            method.invoke(null, socket, option, value);
        } catch (Exception e) {
            if (e instanceof InvocationTargetException) {
                Throwable t = ((InvocationTargetException) e).getTargetException();
                if (t instanceof IOException) {
                    throw ((IOException) t);
                }
                if (t instanceof RuntimeException) {
                    throw ((RuntimeException) t);
                }
            }
            throw new RuntimeException(e);
        }
    }

    private static <T> T invokeGet(Method method, Object obj, SocketOption<T> socketOption) throws IOException {
        try {
            return (T) method.invoke(null, obj, socketOption);
        } catch (Exception e) {
            if (e instanceof InvocationTargetException) {
                Throwable targetException = ((InvocationTargetException) e).getTargetException();
                if (targetException instanceof IOException) {
                    throw ((IOException) targetException);
                }
                if (targetException instanceof RuntimeException) {
                    throw ((RuntimeException) targetException);
                }
            }
            throw new RuntimeException(e);
        }
    }

    private Sockets() {
    }

    public static <T> void setOption(Socket s, SocketOption<T> name, T value) throws IOException {
        if (!isSupported(Socket.class, name)) {
            throw new UnsupportedOperationException(name.name());
        }
        invokeSet(siSetOption, s, name, value);
    }

    public static <T> T getOption(Socket socket, SocketOption<T> socketOption) throws IOException {
        if (!isSupported(Socket.class, socketOption)) {
            throw new UnsupportedOperationException(socketOption.name());
        }
        return (T) invokeGet(siGetOption, socket, socketOption);
    }

    public static <T> void setOption(ServerSocket s, SocketOption<T> name, T value) throws IOException {
        if (!isSupported(ServerSocket.class, name)) {
            throw new UnsupportedOperationException(name.name());
        }
        invokeSet(siSetOption, s, name, value);
    }

    public static <T> T getOption(ServerSocket serverSocket, SocketOption<T> socketOption) throws IOException {
        if (!isSupported(ServerSocket.class, socketOption)) {
            throw new UnsupportedOperationException(socketOption.name());
        }
        return (T) invokeGet(siGetOption, serverSocket, socketOption);
    }

    public static <T> void setOption(DatagramSocket s, SocketOption<T> name, T value) throws IOException {
        if (!isSupported(s.getClass(), name)) {
            throw new UnsupportedOperationException(name.name());
        }
        invokeSet(dsiSetOption, s, name, value);
    }

    public static <T> T getOption(DatagramSocket datagramSocket, SocketOption<T> socketOption) throws IOException {
        if (!isSupported(datagramSocket.getClass(), socketOption)) {
            throw new UnsupportedOperationException(socketOption.name());
        }
        return (T) invokeGet(dsiGetOption, datagramSocket, socketOption);
    }

    public static Set<SocketOption<?>> supportedOptions(Class<?> socketType) {
        Set<SocketOption<?>> set = options.get(socketType);
        if (set == null) {
            throw new IllegalArgumentException("unknown socket type");
        }
        return set;
    }

    private static boolean isSupported(Class<?> type, SocketOption<?> option) {
        Set<SocketOption<?>> options2 = supportedOptions(type);
        return options2.contains(option);
    }

    private static void initOptionSets() {
        boolean flowsupported = ExtendedOptionsImpl.flowSupported();
        Set<SocketOption<?>> set = new HashSet<>();
        set.add(StandardSocketOptions.SO_KEEPALIVE);
        set.add(StandardSocketOptions.SO_SNDBUF);
        set.add(StandardSocketOptions.SO_RCVBUF);
        set.add(StandardSocketOptions.SO_REUSEADDR);
        set.add(StandardSocketOptions.SO_LINGER);
        set.add(StandardSocketOptions.IP_TOS);
        set.add(StandardSocketOptions.TCP_NODELAY);
        if (flowsupported) {
            set.add(ExtendedSocketOptions.SO_FLOW_SLA);
        }
        options.put(Socket.class, Collections.unmodifiableSet(set));
        Set<SocketOption<?>> set2 = new HashSet<>();
        set2.add(StandardSocketOptions.SO_RCVBUF);
        set2.add(StandardSocketOptions.SO_REUSEADDR);
        set2.add(StandardSocketOptions.IP_TOS);
        options.put(ServerSocket.class, Collections.unmodifiableSet(set2));
        Set<SocketOption<?>> set3 = new HashSet<>();
        set3.add(StandardSocketOptions.SO_SNDBUF);
        set3.add(StandardSocketOptions.SO_RCVBUF);
        set3.add(StandardSocketOptions.SO_REUSEADDR);
        set3.add(StandardSocketOptions.IP_TOS);
        if (flowsupported) {
            set3.add(ExtendedSocketOptions.SO_FLOW_SLA);
        }
        options.put(DatagramSocket.class, Collections.unmodifiableSet(set3));
        Set<SocketOption<?>> set4 = new HashSet<>();
        set4.add(StandardSocketOptions.SO_SNDBUF);
        set4.add(StandardSocketOptions.SO_RCVBUF);
        set4.add(StandardSocketOptions.SO_REUSEADDR);
        set4.add(StandardSocketOptions.IP_TOS);
        set4.add(StandardSocketOptions.IP_MULTICAST_IF);
        set4.add(StandardSocketOptions.IP_MULTICAST_TTL);
        set4.add(StandardSocketOptions.IP_MULTICAST_LOOP);
        if (flowsupported) {
            set4.add(ExtendedSocketOptions.SO_FLOW_SLA);
        }
        options.put(MulticastSocket.class, Collections.unmodifiableSet(set4));
    }
}
