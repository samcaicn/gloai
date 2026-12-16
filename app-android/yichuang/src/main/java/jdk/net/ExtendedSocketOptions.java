package jdk.net;

import java.io.FileDescriptor;
import java.net.SocketException;
import java.net.SocketOption;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import jdk.internal.access.JavaIOFileDescriptorAccess;
import jdk.internal.access.SharedSecrets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class ExtendedSocketOptions {
    private static final JavaIOFileDescriptorAccess fdAccess;
    public static final SocketOption<SocketFlow> SO_FLOW_SLA = new ExtSocketOption("SO_FLOW_SLA", SocketFlow.class);
    public static final SocketOption<Boolean> TCP_QUICKACK = new ExtSocketOption("TCP_QUICKACK", Boolean.class);
    public static final SocketOption<Integer> TCP_KEEPIDLE = new ExtSocketOption("TCP_KEEPIDLE", Integer.class);
    public static final SocketOption<Integer> TCP_KEEPINTERVAL = new ExtSocketOption("TCP_KEEPINTERVAL", Integer.class);
    public static final SocketOption<Integer> TCP_KEEPCOUNT = new ExtSocketOption("TCP_KEEPCOUNT", Integer.class);
    private static final PlatformSocketOptions platformSocketOptions = PlatformSocketOptions.get();
    private static final boolean flowSupported = platformSocketOptions.flowSupported();
    private static final boolean quickAckSupported = platformSocketOptions.quickAckSupported();
    private static final boolean keepAliveOptSupported = platformSocketOptions.keepAliveOptionsSupported();
    private static final Set<SocketOption<?>> extendedOptions = options();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class ExtSocketOption<T> implements SocketOption<T> {
        private final String name;
        private final Class<T> type;

        ExtSocketOption(String name, Class<T> type) {
            this.name = name;
            this.type = type;
        }

        @Override // java.net.SocketOption
        public String name() {
            return this.name;
        }

        @Override // java.net.SocketOption
        public Class<T> type() {
            return this.type;
        }

        public String toString() {
            return this.name;
        }
    }

    private ExtendedSocketOptions() {
    }

    static {
        sun.net.ext.ExtendedSocketOptions.register(new sun.net.ext.ExtendedSocketOptions(extendedOptions) { // from class: jdk.net.ExtendedSocketOptions.1
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // sun.net.ext.ExtendedSocketOptions
            public void setOption(FileDescriptor fd, SocketOption<?> option, Object value) throws SocketException {
                SecurityManager sm = System.getSecurityManager();
                if (sm != null) {
                    sm.checkPermission(new NetworkPermission("setOption." + option.name()));
                }
                if (fd == null || !fd.valid()) {
                    throw new SocketException("socket closed");
                }
                if (option == ExtendedSocketOptions.SO_FLOW_SLA) {
                    SocketFlow flow = (SocketFlow) ExtendedSocketOptions.checkValueType(value, option.type());
                    ExtendedSocketOptions.setFlowOption(fd, flow);
                    return;
                }
                if (option == ExtendedSocketOptions.TCP_QUICKACK) {
                    ExtendedSocketOptions.setQuickAckOption(fd, ((Boolean) value).booleanValue());
                    return;
                }
                if (option == ExtendedSocketOptions.TCP_KEEPCOUNT) {
                    ExtendedSocketOptions.setTcpkeepAliveProbes(fd, ((Integer) value).intValue());
                } else if (option == ExtendedSocketOptions.TCP_KEEPIDLE) {
                    ExtendedSocketOptions.setTcpKeepAliveTime(fd, ((Integer) value).intValue());
                } else {
                    if (option == ExtendedSocketOptions.TCP_KEEPINTERVAL) {
                        ExtendedSocketOptions.setTcpKeepAliveIntvl(fd, ((Integer) value).intValue());
                        return;
                    }
                    throw new InternalError("Unexpected option " + ((Object) option));
                }
            }

            @Override // sun.net.ext.ExtendedSocketOptions
            public Object getOption(FileDescriptor fd, SocketOption<?> option) throws SocketException {
                SecurityManager sm = System.getSecurityManager();
                if (sm != null) {
                    sm.checkPermission(new NetworkPermission("getOption." + option.name()));
                }
                if (fd == null || !fd.valid()) {
                    throw new SocketException("socket closed");
                }
                if (option == ExtendedSocketOptions.SO_FLOW_SLA) {
                    SocketFlow flow = SocketFlow.create();
                    ExtendedSocketOptions.getFlowOption(fd, flow);
                    return flow;
                }
                if (option == ExtendedSocketOptions.TCP_QUICKACK) {
                    return ExtendedSocketOptions.getQuickAckOption(fd);
                }
                if (option == ExtendedSocketOptions.TCP_KEEPCOUNT) {
                    return Integer.valueOf(ExtendedSocketOptions.getTcpkeepAliveProbes(fd));
                }
                if (option == ExtendedSocketOptions.TCP_KEEPIDLE) {
                    return Integer.valueOf(ExtendedSocketOptions.getTcpKeepAliveTime(fd));
                }
                if (option == ExtendedSocketOptions.TCP_KEEPINTERVAL) {
                    return Integer.valueOf(ExtendedSocketOptions.getTcpKeepAliveIntvl(fd));
                }
                throw new InternalError("Unexpected option " + ((Object) option));
            }
        });
        fdAccess = SharedSecrets.getJavaIOFileDescriptorAccess();
    }

    static Set<SocketOption<?>> options() {
        Set<SocketOption<?>> options = new HashSet<>();
        if (flowSupported) {
            options.add(SO_FLOW_SLA);
        }
        if (quickAckSupported) {
            options.add(TCP_QUICKACK);
        }
        if (keepAliveOptSupported) {
            options.addAll(Set.of(TCP_KEEPCOUNT, TCP_KEEPIDLE, TCP_KEEPINTERVAL));
        }
        return Collections.unmodifiableSet(options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T checkValueType(Object obj, Class<?> type) {
        if (!type.isAssignableFrom(obj.getClass())) {
            String s = "Found: " + ((Object) obj.getClass()) + ", Expected: " + ((Object) type);
            throw new IllegalArgumentException(s);
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setFlowOption(FileDescriptor fd, SocketFlow f) throws SocketException {
        int status = platformSocketOptions.setFlowOption(fdAccess.get(fd), f.priority(), f.bandwidth());
        f.status(status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void getFlowOption(FileDescriptor fd, SocketFlow f) throws SocketException {
        int status = platformSocketOptions.getFlowOption(fdAccess.get(fd), f);
        f.status(status);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setQuickAckOption(FileDescriptor fd, boolean enable) throws SocketException {
        platformSocketOptions.setQuickAck(fdAccess.get(fd), enable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object getQuickAckOption(FileDescriptor fd) throws SocketException {
        return Boolean.valueOf(platformSocketOptions.getQuickAck(fdAccess.get(fd)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTcpkeepAliveProbes(FileDescriptor fd, int value) throws SocketException {
        platformSocketOptions.setTcpkeepAliveProbes(fdAccess.get(fd), value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTcpKeepAliveTime(FileDescriptor fd, int value) throws SocketException {
        platformSocketOptions.setTcpKeepAliveTime(fdAccess.get(fd), value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setTcpKeepAliveIntvl(FileDescriptor fd, int value) throws SocketException {
        platformSocketOptions.setTcpKeepAliveIntvl(fdAccess.get(fd), value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getTcpkeepAliveProbes(FileDescriptor fd) throws SocketException {
        return platformSocketOptions.getTcpkeepAliveProbes(fdAccess.get(fd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getTcpKeepAliveTime(FileDescriptor fd) throws SocketException {
        return platformSocketOptions.getTcpKeepAliveTime(fdAccess.get(fd));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getTcpKeepAliveIntvl(FileDescriptor fd) throws SocketException {
        return platformSocketOptions.getTcpKeepAliveIntvl(fdAccess.get(fd));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class PlatformSocketOptions {
        private static final PlatformSocketOptions instance = create();

        protected PlatformSocketOptions() {
        }

        private static PlatformSocketOptions newInstance(String cn) {
            try {
                return (PlatformSocketOptions) Class.forName(cn).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ReflectiveOperationException x) {
                throw new AssertionError(x);
            }
        }

        private static PlatformSocketOptions create() {
            return new PlatformSocketOptions();
        }

        static PlatformSocketOptions get() {
            return instance;
        }

        int setFlowOption(int fd, int priority, long bandwidth) throws SocketException {
            throw new UnsupportedOperationException("unsupported socket option");
        }

        int getFlowOption(int fd, SocketFlow f) throws SocketException {
            throw new UnsupportedOperationException("unsupported socket option");
        }

        boolean flowSupported() {
            return false;
        }

        void setQuickAck(int fd, boolean on) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_QUICKACK option");
        }

        boolean getQuickAck(int fd) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_QUICKACK option");
        }

        boolean quickAckSupported() {
            return false;
        }

        boolean keepAliveOptionsSupported() {
            return false;
        }

        void setTcpkeepAliveProbes(int fd, int value) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_KEEPCNT option");
        }

        void setTcpKeepAliveTime(int fd, int value) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_KEEPIDLE option");
        }

        void setTcpKeepAliveIntvl(int fd, int value) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_KEEPINTVL option");
        }

        int getTcpkeepAliveProbes(int fd) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_KEEPCNT option");
        }

        int getTcpKeepAliveTime(int fd) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_KEEPIDLE option");
        }

        int getTcpKeepAliveIntvl(int fd) throws SocketException {
            throw new UnsupportedOperationException("unsupported TCP_KEEPINTVL option");
        }
    }
}
