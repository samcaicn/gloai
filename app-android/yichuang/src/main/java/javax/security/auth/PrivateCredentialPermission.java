package javax.security.auth;

import java.security.Permission;
import java.security.Principal;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class PrivateCredentialPermission extends Permission {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PrivateCredentialPermission(String credentialClass, Set<Principal> principals) {
        super(String.EMPTY);
    }

    public PrivateCredentialPermission(String name, String actions) {
        super(String.EMPTY);
    }

    public String getCredentialClass() {
        return null;
    }

    public String[][] getPrincipals() {
        return null;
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
