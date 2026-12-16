package sun.net.ftp;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ServiceConfigurationError;
import sun.net.ftp.impl.DefaultFtpClientProvider;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class FtpClientProvider {
    private static final Object lock = new Object();
    private static FtpClientProvider provider = null;

    /* renamed from: -$$Nest$smloadProviderAsService, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m537$$Nest$smloadProviderAsService() {
        return loadProviderAsService();
    }

    /* renamed from: -$$Nest$smloadProviderFromProperty, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m538$$Nest$smloadProviderFromProperty() {
        return loadProviderFromProperty();
    }

    public abstract FtpClient createFtpClient();

    /* JADX INFO: Access modifiers changed from: protected */
    public FtpClientProvider() {
        SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            sm.checkPermission(new RuntimePermission("ftpClientProvider"));
        }
    }

    private static boolean loadProviderFromProperty() {
        String cm = System.getProperty("sun.net.ftpClientProvider");
        if (cm == null) {
            return false;
        }
        try {
            Class<?> c = Class.forName(cm, true, null);
            provider = (FtpClientProvider) c.newInstance();
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | SecurityException x) {
            throw new ServiceConfigurationError(x.toString());
        }
    }

    private static boolean loadProviderAsService() {
        return false;
    }

    public static FtpClientProvider provider() {
        synchronized (lock) {
            if (provider != null) {
                return provider;
            }
            return (FtpClientProvider) AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: sun.net.ftp.FtpClientProvider.1
                @Override // java.security.PrivilegedAction
                public Object run() {
                    if (FtpClientProvider.m538$$Nest$smloadProviderFromProperty()) {
                        return FtpClientProvider.provider;
                    }
                    if (FtpClientProvider.m537$$Nest$smloadProviderAsService()) {
                        return FtpClientProvider.provider;
                    }
                    FtpClientProvider.provider = new DefaultFtpClientProvider();
                    return FtpClientProvider.provider;
                }
            });
        }
    }
}
