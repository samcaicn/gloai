package java.security;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class BasicPermission extends Permission implements Serializable {
    public BasicPermission(String name) {
        super(String.EMPTY);
    }

    public BasicPermission(String name, String actions) {
        super(String.EMPTY);
    }

    @Override // java.security.Permission
    public boolean implies(Permission p) {
        return true;
    }

    @Override // java.security.Permission
    public String getActions() {
        return String.EMPTY;
    }
}
