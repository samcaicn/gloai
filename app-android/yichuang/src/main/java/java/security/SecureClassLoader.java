package java.security;

import java.nio.ByteBuffer;
import java.util.HashMap;
import sun.security.util.Debug;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SecureClassLoader extends ClassLoader {
    private static final Debug debug = Debug.getInstance("scl");
    private final boolean initialized;
    private final HashMap<CodeSource, ProtectionDomain> pdcache;

    static {
        ClassLoader.registerAsParallelCapable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SecureClassLoader(ClassLoader parent) {
        super(parent);
        this.pdcache = new HashMap<>(11);
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkCreateClassLoader();
        }
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SecureClassLoader() {
        this.pdcache = new HashMap<>(11);
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkCreateClassLoader();
        }
        this.initialized = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Class<?> defineClass(String name, byte[] b, int off, int len, CodeSource cs) {
        return defineClass(name, b, off, len, getProtectionDomain(cs));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Class<?> defineClass(String name, ByteBuffer b, CodeSource cs) {
        return defineClass(name, b, getProtectionDomain(cs));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public PermissionCollection getPermissions(CodeSource codesource) {
        check();
        return new Permissions();
    }

    private ProtectionDomain getProtectionDomain(CodeSource cs) {
        ProtectionDomain pd;
        if (cs == null) {
            return null;
        }
        synchronized (this.pdcache) {
            pd = this.pdcache.get(cs);
            if (pd == null) {
                PermissionCollection perms = getPermissions(cs);
                pd = new ProtectionDomain(cs, perms, this, null);
                this.pdcache.put(cs, pd);
                if (debug != null) {
                    debug.println(" getPermissions " + ((Object) pd));
                    debug.println(String.EMPTY);
                }
            }
        }
        return pd;
    }

    private void check() {
        if (!this.initialized) {
            throw new SecurityException("ClassLoader object not initialized");
        }
    }
}
