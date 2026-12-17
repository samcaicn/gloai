package com.android.org.bouncycastle.util;

import com.android.org.bouncycastle.math.ec.ECCurve;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.Map;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class Properties {
    public static final ThreadLocal threadProperties = new ThreadLocal();

    public static String getPropertyValue(final String str) {
        String str2;
        final int i = 0;
        String str3 = (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.android.org.bouncycastle.util.Properties.1
            @Override // java.security.PrivilegedAction
            public final Object run() {
                switch (i) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        return Security.getProperty(str);
                    default:
                        return System.getProperty(str);
                }
            }
        });
        if (str3 != null) {
            return str3;
        }
        Map map = (Map) threadProperties.get();
        if (map != null && (str2 = (String) map.get(str)) != null) {
            return str2;
        }
        final int i2 = 1;
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: com.android.org.bouncycastle.util.Properties.1
            @Override // java.security.PrivilegedAction
            public final Object run() {
                switch (i2) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        return Security.getProperty(str);
                    default:
                        return System.getProperty(str);
                }
            }
        });
    }

    public static boolean isOverrideSet(String str) {
        try {
            return isSetTrue(getPropertyValue(str));
        } catch (AccessControlException unused) {
            return false;
        }
    }

    public static boolean isOverrideSetTo(String str, boolean z) {
        try {
            String propertyValue = getPropertyValue(str);
            if (z) {
                return isSetTrue(propertyValue);
            }
            if (propertyValue != null && propertyValue.length() == 5) {
                if (propertyValue.charAt(0) != 'f' && propertyValue.charAt(0) != 'F') {
                    return false;
                }
                if (propertyValue.charAt(1) != 'a' && propertyValue.charAt(1) != 'A') {
                    return false;
                }
                if (propertyValue.charAt(2) != 'l' && propertyValue.charAt(2) != 'L') {
                    return false;
                }
                if (propertyValue.charAt(3) != 's' && propertyValue.charAt(3) != 'S') {
                    return false;
                }
                if (propertyValue.charAt(4) != 'e' && propertyValue.charAt(4) != 'E') {
                    return false;
                }
                return true;
            }
            return false;
        } catch (AccessControlException unused) {
            return false;
        }
    }

    public static boolean isSetTrue(String str) {
        if (str == null || str.length() != 4) {
            return false;
        }
        if (str.charAt(0) != 't' && str.charAt(0) != 'T') {
            return false;
        }
        if (str.charAt(1) != 'r' && str.charAt(1) != 'R') {
            return false;
        }
        if (str.charAt(2) != 'u' && str.charAt(2) != 'U') {
            return false;
        }
        if (str.charAt(3) != 'e' && str.charAt(3) != 'E') {
            return false;
        }
        return true;
    }
}
