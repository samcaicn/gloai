package java.security;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ProtectionDomain {
    public ProtectionDomain(CodeSource codesource, PermissionCollection permissions) {
    }

    public ProtectionDomain(CodeSource codesource, PermissionCollection permissions, ClassLoader classloader, Principal[] principals) {
    }

    public final CodeSource getCodeSource() {
        return null;
    }

    public final ClassLoader getClassLoader() {
        return null;
    }

    public final Principal[] getPrincipals() {
        return null;
    }

    public final PermissionCollection getPermissions() {
        return null;
    }

    public boolean implies(Permission permission) {
        return true;
    }
}
