package java.nio.channels.spi;

import java.io.IOException;
import java.net.ProtocolFamily;
import java.nio.channels.Channel;
import java.nio.channels.DatagramChannel;
import java.nio.channels.Pipe;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import sun.nio.ch.DefaultSelectorProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class SelectorProvider {
    private static final Object lock = new Object();
    private static SelectorProvider provider = null;

    /* renamed from: -$$Nest$smloadProviderAsService, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m193$$Nest$smloadProviderAsService() {
        return loadProviderAsService();
    }

    /* renamed from: -$$Nest$smloadProviderFromProperty, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m194$$Nest$smloadProviderFromProperty() {
        return loadProviderFromProperty();
    }

    public abstract DatagramChannel openDatagramChannel() throws IOException;

    public abstract DatagramChannel openDatagramChannel(ProtocolFamily protocolFamily) throws IOException;

    public abstract Pipe openPipe() throws IOException;

    public abstract AbstractSelector openSelector() throws IOException;

    public abstract ServerSocketChannel openServerSocketChannel() throws IOException;

    public abstract SocketChannel openSocketChannel() throws IOException;

    private static Void checkPermission() {
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("selectorProvider"));
            return null;
        }
        return null;
    }

    private SelectorProvider(Void ignore) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SelectorProvider() {
        this(checkPermission());
    }

    private static boolean loadProviderFromProperty() {
        String cn = System.getProperty("java.nio.channels.spi.SelectorProvider");
        if (cn == null) {
            return false;
        }
        try {
            Object tmp = Class.forName(cn, true, ClassLoader.getSystemClassLoader()).newInstance();
            provider = (SelectorProvider) tmp;
            return true;
        } catch (ClassNotFoundException x) {
            throw new ServiceConfigurationError(null, x);
        } catch (IllegalAccessException x2) {
            throw new ServiceConfigurationError(null, x2);
        } catch (InstantiationException x3) {
            throw new ServiceConfigurationError(null, x3);
        } catch (SecurityException x4) {
            throw new ServiceConfigurationError(null, x4);
        }
    }

    private static boolean loadProviderAsService() {
        ServiceLoader<SelectorProvider> sl = ServiceLoader.load(SelectorProvider.class, ClassLoader.getSystemClassLoader());
        Iterator<SelectorProvider> i = sl.iterator();
        while (i.hasNext()) {
            try {
                provider = i.next();
                return true;
            } catch (ServiceConfigurationError sce) {
                if (!(sce.getCause() instanceof SecurityException)) {
                    throw sce;
                }
            }
        }
        return false;
    }

    public static SelectorProvider provider() {
        synchronized (lock) {
            if (provider != null) {
                return provider;
            }
            return (SelectorProvider) AccessController.doPrivileged(new PrivilegedAction<SelectorProvider>() { // from class: java.nio.channels.spi.SelectorProvider.1
                @Override // java.security.PrivilegedAction
                public SelectorProvider run() {
                    if (SelectorProvider.m194$$Nest$smloadProviderFromProperty()) {
                        return SelectorProvider.provider;
                    }
                    if (SelectorProvider.m193$$Nest$smloadProviderAsService()) {
                        return SelectorProvider.provider;
                    }
                    SelectorProvider.provider = DefaultSelectorProvider.create();
                    return SelectorProvider.provider;
                }
            });
        }
    }

    public Channel inheritedChannel() throws IOException {
        return null;
    }
}
