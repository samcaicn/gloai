package org.chromium.ui.accessibility;

import WV.AbstractC0721ah;
import WV.C0870d0;
import android.util.Pair;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class AccessibilityState {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static C0870d0 j;
    public static boolean k;
    public static Boolean l;
    public static AccessibilityManager m;
    public static ArrayList n;
    public static final Set o = Collections.newSetFromMap(new WeakHashMap());
    public static int p = 250;

    public static AccessibilityManager a() {
        AccessibilityManager accessibilityManager = m;
        if (accessibilityManager == null) {
            AccessibilityManager accessibilityManager2 = (AccessibilityManager) AbstractC0721ah.a.getSystemService("accessibility");
            m = accessibilityManager2;
            return accessibilityManager2;
        }
        return accessibilityManager;
    }

    public static Pair b() {
        boolean z;
        if (!k) {
            e();
        }
        ArrayList arrayList = n;
        if (arrayList != null && !arrayList.isEmpty()) {
            boolean contains = n.contains("com.google.android.marvin.talkback/.TalkBackService");
            boolean z2 = false;
            if (n.size() == 1) {
                z = true;
            } else {
                z = false;
            }
            Boolean valueOf = Boolean.valueOf(contains);
            if (contains && z) {
                z2 = true;
            }
            return new Pair(valueOf, Boolean.valueOf(z2));
        }
        Boolean bool = Boolean.FALSE;
        return new Pair(bool, bool);
    }

    public static boolean c() {
        if (!k) {
            e();
        }
        return j.h;
    }

    public static HashSet d() {
        if (!k) {
            e();
        }
        HashSet hashSet = new HashSet();
        int i2 = b;
        while (i2 != 0) {
            int numberOfTrailingZeros = 1 << Integer.numberOfTrailingZeros(i2);
            hashSet.add(Integer.valueOf(numberOfTrailingZeros));
            i2 &= ~numberOfTrailingZeros;
        }
        return hashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x023a, code lost:
    
        if (((java.lang.String) r7.get(0)).equals("android/com.android.server.autofill.AutofillCompatAccessibilityService") != false) goto L87;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f7 A[LOOP:3: B:129:0x02f1->B:131:0x02f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b9  */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.Runnable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e() {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.chromium.ui.accessibility.AccessibilityState.e():void");
    }

    public static int getAccessibilityServiceCapabilitiesMask() {
        if (!k) {
            e();
        }
        return e;
    }

    public static int getAccessibilityServiceEventTypeMask() {
        if (!k) {
            e();
        }
        return b;
    }

    public static int getAccessibilityServiceFeedbackTypeMask() {
        if (!k) {
            e();
        }
        return c;
    }

    public static int getAccessibilityServiceFlagsMask() {
        if (!k) {
            e();
        }
        return d;
    }

    public static String[] getAccessibilityServiceIds() {
        if (!k) {
            e();
        }
        return (String[]) n.toArray(new String[0]);
    }
}
