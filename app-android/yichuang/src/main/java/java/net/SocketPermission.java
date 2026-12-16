package java.net;

import java.io.Serializable;
import java.security.Permission;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class SocketPermission extends Permission implements Serializable {
    public SocketPermission(String host, String action) {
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
