package java.security;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class AllPermission extends Permission {
    public AllPermission() {
        super(String.EMPTY);
    }

    public AllPermission(String name, String actions) {
        super(String.EMPTY);
    }

    @Override // java.security.Permission
    public boolean implies(Permission p) {
        return true;
    }

    @Override // java.security.Permission
    public String getActions() {
        return null;
    }
}
