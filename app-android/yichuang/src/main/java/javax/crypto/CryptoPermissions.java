package javax.crypto;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.security.Permission;
import java.security.PermissionCollection;
import java.util.Enumeration;
import javax.crypto.CryptoPolicyParser;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
final class CryptoPermissions extends PermissionCollection implements Serializable {
    /* JADX INFO: Access modifiers changed from: package-private */
    public void load(InputStream in) throws IOException, CryptoPolicyParser.ParsingException {
    }

    boolean isEmpty() {
        return true;
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        return true;
    }

    @Override // java.security.PermissionCollection
    public Enumeration elements() {
        return null;
    }

    CryptoPermissions getMinimum(CryptoPermissions other) {
        return null;
    }

    PermissionCollection getPermissionCollection(String alg) {
        return null;
    }
}
