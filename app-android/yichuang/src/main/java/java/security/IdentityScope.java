package java.security;

import java.util.Enumeration;

@Deprecated(forRemoval = true, since = "1.2")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class IdentityScope extends Identity {
    private static IdentityScope scope = null;
    private static final long serialVersionUID = -2337346281189773310L;

    public abstract void addIdentity(Identity identity) throws KeyManagementException;

    public abstract Identity getIdentity(String str);

    public abstract Identity getIdentity(PublicKey publicKey);

    public abstract Enumeration<Identity> identities();

    public abstract void removeIdentity(Identity identity) throws KeyManagementException;

    public abstract int size();

    private static void initializeSystemScope() {
        String classname = (String) AccessController.doPrivileged(new PrivilegedAction<String>() { // from class: java.security.IdentityScope.1
            @Override // java.security.PrivilegedAction
            public String run() {
                return Security.getProperty("system.scope");
            }
        });
        if (classname == null) {
            return;
        }
        try {
            scope = (IdentityScope) Class.forName(classname).newInstance();
        } catch (Exception e) {
            System.err.println("unable to establish a system scope from " + classname);
            e.printStackTrace();
        }
    }

    protected IdentityScope() {
        this("restoring...");
    }

    public IdentityScope(String name) {
        super(name);
    }

    public IdentityScope(String name, IdentityScope scope2) throws KeyManagementException {
        super(name, scope2);
    }

    public static IdentityScope getSystemScope() {
        if (scope == null) {
            initializeSystemScope();
        }
        return scope;
    }

    protected static void setSystemScope(IdentityScope scope2) {
        check("setSystemScope");
        scope = scope2;
    }

    public Identity getIdentity(Principal principal) {
        return getIdentity(principal.getName());
    }

    @Override // java.security.Identity, java.security.Principal
    public String toString() {
        return super.toString() + "[" + size() + "]";
    }

    private static void check(String directive) {
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkSecurityAccess(directive);
        }
    }
}
