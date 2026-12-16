package org.chromium.android_webview.services;

import WV.AbstractC0721ah;
import WV.AbstractC1409lM;
import WV.BinderC1920tM;
import WV.C1473mM;
import WV.C1856sM;
import WV.C1984uM;
import WV.InterfaceC1218iM;
import WV.RF;
import WV.UX;
import android.app.Service;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SafeModeService extends Service {
    public static final Object b = new Object();
    public static final C1984uM[] c;
    public static final long d;
    public static final C1856sM e;
    public final BinderC1920tM a;

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.uM, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [WV.sM, java.lang.Object] */
    static {
        ?? obj = new Object();
        obj.a = new byte[]{-16, -3, 108, 91, 65, 15, 37, -53, 37, -61, -75, 51, 70, -56, -105, 47, -82, 48, -8, -18, 116, 17, -33, -111, 4, Byte.MIN_VALUE, -83, 107, 45, 96, -37, -125};
        obj.b = new byte[]{25, 117, -78, -15, 113, 119, -68, -119, -91, -33, -13, 31, -98, 100, -90, -54, -30, -127, -91, 61, -63, -47, -43, -101, 29, 20, Byte.MAX_VALUE, -31, -56, 42, -6, 0};
        c = new C1984uM[]{obj};
        d = TimeUnit.DAYS.toMillis(30L);
        e = new Object();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.os.Binder, android.os.IInterface, WV.tM] */
    public SafeModeService() {
        ?? binder = new Binder();
        binder.attachInterface(binder, "org.chromium.android_webview.common.services.ISafeModeService");
        this.a = binder;
    }

    public static void a(List list) {
        int i;
        InterfaceC1218iM[] interfaceC1218iMArr;
        if (list != null && !list.isEmpty()) {
            i = 1;
        } else {
            i = 0;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(AbstractC0721ah.a.getSharedPreferences("webview_safemode_prefs", 0).getStringSet("SAFEMODE_ACTIONS", Collections.EMPTY_SET));
        HashSet hashSet2 = new HashSet(list);
        SharedPreferences.Editor edit = AbstractC0721ah.a.getSharedPreferences("webview_safemode_prefs", 0).edit();
        if (i != 0) {
            e.getClass();
            edit.putLong("LAST_MODIFIED_TIME", System.currentTimeMillis());
            edit.putStringSet("SAFEMODE_ACTIONS", hashSet2);
        } else {
            edit.clear();
        }
        edit.apply();
        Context context = AbstractC0721ah.a;
        context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, "org.chromium.android_webview.SafeModeState"), i, 1);
        HashMap hashMap = C1473mM.b;
        C1473mM c1473mM = AbstractC1409lM.a;
        InterfaceC1218iM[] interfaceC1218iMArr2 = c1473mM.a;
        InterfaceC1218iM[] interfaceC1218iMArr3 = null;
        if (interfaceC1218iMArr2 == null) {
            interfaceC1218iMArr = null;
        } else {
            interfaceC1218iMArr = (InterfaceC1218iM[]) Arrays.copyOf(interfaceC1218iMArr2, interfaceC1218iMArr2.length);
        }
        if (interfaceC1218iMArr != null) {
            InterfaceC1218iM[] interfaceC1218iMArr4 = c1473mM.a;
            if (interfaceC1218iMArr4 != null) {
                interfaceC1218iMArr3 = (InterfaceC1218iM[]) Arrays.copyOf(interfaceC1218iMArr4, interfaceC1218iMArr4.length);
            }
            if (interfaceC1218iMArr3 == null) {
                Log.w("cr_SafeModeActionsSetup", "Must registerActions() before calling executeNonEmbeddedActionsOnStateChange()");
                return;
            }
            for (InterfaceC1218iM interfaceC1218iM : interfaceC1218iMArr3) {
                if (interfaceC1218iM instanceof RF) {
                    ((RF) interfaceC1218iM).getClass();
                    boolean contains = hashSet.contains("fast_variations_seed");
                    boolean contains2 = hashSet2.contains("fast_variations_seed");
                    if (contains2 && !contains) {
                        AwVariationsSeedFetcher.a(true);
                    } else if (!contains2 && contains) {
                        int i2 = AwVariationsSeedFetcher.d;
                        JobScheduler jobScheduler = (JobScheduler) AbstractC0721ah.a.getSystemService("jobscheduler");
                        if (jobScheduler != null && jobScheduler.getPendingJob(83) != null) {
                            UX.b("Cancelling SafeMode seed download job.");
                            jobScheduler.cancel(83);
                        }
                    }
                }
            }
        }
    }

    public static boolean b() {
        long j = AbstractC0721ah.a.getSharedPreferences("webview_safemode_prefs", 0).getLong("LAST_MODIFIED_TIME", 0L);
        e.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - j;
        if (j2 < 0) {
            Log.w("cr_WebViewSafeMode", "Config timestamp is (" + j + ") but current time is (" + currentTimeMillis + "); disabling SafeMode");
            return true;
        }
        if (j2 < d) {
            return false;
        }
        return true;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.a;
    }
}
