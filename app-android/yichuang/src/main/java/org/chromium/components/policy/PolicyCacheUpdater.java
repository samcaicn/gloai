package org.chromium.components.policy;

import J.N;
import WV.AbstractC0721ah;
import WV.C1670pR;
import WV.C1916tI;
import WV.EnumC1852sI;
import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PolicyCacheUpdater {
    public static final List a;

    static {
        EnumC1852sI enumC1852sI = EnumC1852sI.a;
        Pair create = Pair.create("BrowserSignin", enumC1852sI);
        Pair create2 = Pair.create("CloudManagementEnrollmentToken", EnumC1852sI.c);
        Pair create3 = Pair.create("ChromeVariations", enumC1852sI);
        Pair create4 = Pair.create("SafeSitesFilterBehavior", enumC1852sI);
        EnumC1852sI enumC1852sI2 = EnumC1852sI.d;
        a = Arrays.asList(create, create2, create3, create4, Pair.create("URLAllowlist", enumC1852sI2), Pair.create("URLBlocklist", enumC1852sI2), Pair.create("FirstPartySetsEnabled", EnumC1852sI.b), Pair.create("FirstPartySetsOverrides", EnumC1852sI.e));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [WV.tI, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [WV.LU, java.lang.Object] */
    public static void cachePolicies(PolicyMap policyMap) {
        String str;
        C1916tI c1916tI = C1916tI.c;
        C1916tI c1916tI2 = c1916tI;
        if (c1916tI == null) {
            ?? obj = new Object();
            obj.b = new Object();
            C1916tI.c = obj;
            c1916tI2 = obj;
        }
        c1916tI2.b.getClass();
        C1670pR c = C1670pR.c();
        try {
            SharedPreferences.Editor edit = AbstractC0721ah.a.getSharedPreferences("Components.Policy", 0).edit();
            c.close();
            edit.clear();
            Iterator it = a.iterator();
            while (true) {
                Boolean bool = null;
                Integer num = null;
                if (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    String str2 = (String) pair.first;
                    int ordinal = ((EnumC1852sI) pair.second).ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                if (ordinal != 3) {
                                    if (ordinal == 4 && (str = (String) N.OJOO(6, policyMap.a, policyMap, str2)) != null) {
                                        edit.putString(str2, str);
                                    }
                                } else {
                                    String str3 = (String) N.OJOO(7, policyMap.a, policyMap, str2);
                                    if (str3 != null) {
                                        edit.putString(str2, str3);
                                    }
                                }
                            } else {
                                String str4 = (String) N.OJOO(8, policyMap.a, policyMap, str2);
                                if (str4 != null) {
                                    edit.putString(str2, str4);
                                }
                            }
                        } else {
                            long j = policyMap.a;
                            if (N.ZJOO(4, j, policyMap, str2)) {
                                bool = Boolean.valueOf(N.ZJOO(3, j, policyMap, str2));
                            }
                            if (bool != null) {
                                edit.putBoolean(str2, bool.booleanValue());
                            }
                        }
                    } else {
                        long j2 = policyMap.a;
                        if (N.ZJOO(4, j2, policyMap, str2)) {
                            num = Integer.valueOf(N.IJOO(2, j2, policyMap, str2));
                        }
                        if (num != null) {
                            edit.putInt(str2, num.intValue());
                        }
                    }
                } else {
                    C1670pR e = C1670pR.e();
                    try {
                        edit.apply();
                        e.close();
                        c1916tI2.a = null;
                        return;
                    } catch (Throwable th) {
                        try {
                            e.close();
                        } catch (Throwable unused) {
                        }
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                c.close();
            } catch (Throwable unused2) {
            }
            throw th2;
        }
    }
}
