package com.android.org.bouncycastle.crypto;

import java.security.Permission;
import java.util.HashSet;
import java.util.Set;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class CryptoServicesPermission extends Permission {
    private final Set actions;

    public CryptoServicesPermission(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.actions = hashSet;
        hashSet.add(str);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof CryptoServicesPermission) && this.actions.equals(((CryptoServicesPermission) obj).actions)) {
            return true;
        }
        return false;
    }

    @Override // java.security.Permission
    public final String getActions() {
        return this.actions.toString();
    }

    public final int hashCode() {
        return this.actions.hashCode();
    }

    @Override // java.security.Permission
    public final boolean implies(Permission permission) {
        if (permission instanceof CryptoServicesPermission) {
            CryptoServicesPermission cryptoServicesPermission = (CryptoServicesPermission) permission;
            if (getName().equals(cryptoServicesPermission.getName()) || this.actions.containsAll(cryptoServicesPermission.actions)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
