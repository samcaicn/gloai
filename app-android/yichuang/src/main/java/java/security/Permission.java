package java.security;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Permission implements Guard, Serializable {
    private String name;

    public abstract String getActions();

    public abstract boolean implies(Permission permission);

    public Permission(String name) {
        this.name = name;
    }

    @Override // java.security.Guard
    public void checkGuard(Object object) throws SecurityException {
    }

    public final String getName() {
        return this.name;
    }

    public PermissionCollection newPermissionCollection() {
        return new Permissions();
    }
}
