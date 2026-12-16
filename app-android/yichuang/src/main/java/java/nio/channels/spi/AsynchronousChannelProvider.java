package java.nio.channels.spi;

import java.io.IOException;
import java.nio.channels.AsynchronousChannelGroup;
import java.nio.channels.AsynchronousServerSocketChannel;
import java.nio.channels.AsynchronousSocketChannel;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import sun.nio.ch.DefaultAsynchronousChannelProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class AsynchronousChannelProvider {
    public abstract AsynchronousChannelGroup openAsynchronousChannelGroup(int i, ThreadFactory threadFactory) throws IOException;

    public abstract AsynchronousChannelGroup openAsynchronousChannelGroup(ExecutorService executorService, int i) throws IOException;

    public abstract AsynchronousServerSocketChannel openAsynchronousServerSocketChannel(AsynchronousChannelGroup asynchronousChannelGroup) throws IOException;

    public abstract AsynchronousSocketChannel openAsynchronousSocketChannel(AsynchronousChannelGroup asynchronousChannelGroup) throws IOException;

    private static Void checkPermission() {
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("asynchronousChannelProvider"));
            return null;
        }
        return null;
    }

    private AsynchronousChannelProvider(Void ignore) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AsynchronousChannelProvider() {
        this(checkPermission());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ProviderHolder {
        static final AsynchronousChannelProvider provider = load();

        /* renamed from: -$$Nest$smloadProviderAsService, reason: not valid java name */
        static /* bridge */ /* synthetic */ AsynchronousChannelProvider m189$$Nest$smloadProviderAsService() {
            return loadProviderAsService();
        }

        /* renamed from: -$$Nest$smloadProviderFromProperty, reason: not valid java name */
        static /* bridge */ /* synthetic */ AsynchronousChannelProvider m190$$Nest$smloadProviderFromProperty() {
            return loadProviderFromProperty();
        }

        private ProviderHolder() {
        }

        private static AsynchronousChannelProvider load() {
            return (AsynchronousChannelProvider) AccessController.doPrivileged(new PrivilegedAction<AsynchronousChannelProvider>() { // from class: java.nio.channels.spi.AsynchronousChannelProvider.ProviderHolder.1
                @Override // java.security.PrivilegedAction
                public AsynchronousChannelProvider run() {
                    AsynchronousChannelProvider p = ProviderHolder.m190$$Nest$smloadProviderFromProperty();
                    if (p != null) {
                        return p;
                    }
                    AsynchronousChannelProvider p2 = ProviderHolder.m189$$Nest$smloadProviderAsService();
                    if (p2 != null) {
                        return p2;
                    }
                    return DefaultAsynchronousChannelProvider.create();
                }
            });
        }

        private static AsynchronousChannelProvider loadProviderFromProperty() {
            String cn = System.getProperty("java.nio.channels.spi.AsynchronousChannelProvider");
            if (cn == null) {
                return null;
            }
            try {
                Object tmp = Class.forName(cn, true, ClassLoader.getSystemClassLoader()).newInstance();
                return (AsynchronousChannelProvider) tmp;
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

        private static AsynchronousChannelProvider loadProviderAsService() {
            ServiceLoader<AsynchronousChannelProvider> sl = ServiceLoader.load(AsynchronousChannelProvider.class, ClassLoader.getSystemClassLoader());
            Iterator<AsynchronousChannelProvider> i = sl.iterator();
            while (i.hasNext()) {
                try {
                    return i.next();
                } catch (ServiceConfigurationError sce) {
                    if (!(sce.getCause() instanceof SecurityException)) {
                        throw sce;
                    }
                }
            }
            return null;
        }
    }

    public static AsynchronousChannelProvider provider() {
        return ProviderHolder.provider;
    }
}
