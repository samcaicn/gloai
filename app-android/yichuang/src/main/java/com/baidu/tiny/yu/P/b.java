package com.baidu.tiny.yu.P;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.os.Environment;
import com.baidu.tiny.Tiny;
import java.io.File;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class b {
    private ApplicationInfo e;
    private final HashMap<String, ActivityInfo> a = new HashMap<>();
    private final HashMap<String, ProviderInfo> b = new HashMap<>();
    private final HashMap<String, ProviderInfo> c = new HashMap<>();
    private final HashMap<String, ServiceInfo> d = new HashMap<>();
    private final HashMap<String, ActivityInfo> f = new HashMap<>();

    public b(PackageInfo packageInfo, String str, c cVar) {
        ActivityInfo[] activityInfoArr = packageInfo.activities;
        if (activityInfoArr != null) {
            for (ActivityInfo activityInfo : activityInfoArr) {
                activityInfo.applicationInfo.sourceDir = str;
                if (activityInfo.processName == null) {
                    activityInfo.processName = activityInfo.applicationInfo.processName;
                }
                if (activityInfo.processName == null) {
                    activityInfo.processName = activityInfo.packageName;
                }
                this.a.put(activityInfo.name, activityInfo);
            }
        }
        ProviderInfo[] providerInfoArr = packageInfo.providers;
        if (providerInfoArr != null) {
            for (ProviderInfo providerInfo : providerInfoArr) {
                if (providerInfo.processName == null) {
                    providerInfo.processName = providerInfo.applicationInfo.processName;
                }
                if (providerInfo.processName == null) {
                    providerInfo.processName = providerInfo.packageName;
                }
                this.b.put(providerInfo.name, providerInfo);
                this.c.put(providerInfo.authority, providerInfo);
            }
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (serviceInfo.processName == null) {
                    serviceInfo.processName = serviceInfo.applicationInfo.processName;
                }
                if (serviceInfo.processName == null) {
                    serviceInfo.processName = serviceInfo.packageName;
                }
                this.d.put(serviceInfo.name, serviceInfo);
            }
        }
        ActivityInfo[] activityInfoArr2 = packageInfo.receivers;
        if (activityInfoArr2 != null) {
            for (ActivityInfo activityInfo2 : activityInfoArr2) {
                if (activityInfo2.processName == null) {
                    activityInfo2.processName = activityInfo2.applicationInfo.processName;
                }
                if (activityInfo2.processName == null) {
                    activityInfo2.processName = activityInfo2.packageName;
                }
                this.f.put(activityInfo2.name, activityInfo2);
            }
        }
        com.baidu.tiny.yu.UD.yu.a.INS.a(cVar, a(str));
        this.e = packageInfo.applicationInfo;
        ApplicationInfo applicationInfo = this.e;
        if (applicationInfo.dataDir == null) {
            applicationInfo.dataDir = Environment.getDataDirectory() + File.separator + "data" + File.separator + this.e.packageName;
        }
        ab.yu.yu.ab.a.a(Tiny.TAG, "mApplication: " + this.e);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String a(java.lang.String r2) {
        /*
            r0 = 0
            com.baidu.tiny.yu.UD.ab.b r1 = new com.baidu.tiny.yu.UD.ab.b     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L21
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1f java.io.IOException -> L21
            java.lang.String r2 = r1.a()     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1c
            r1.close()     // Catch: java.io.IOException -> Le
            goto L18
        Le:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "tiny"
            ab.yu.yu.ab.a.d(r1, r0)
        L18:
            return r2
        L19:
            r2 = move-exception
            r0 = r1
            goto L39
        L1c:
            r2 = move-exception
            r0 = r1
            goto L22
        L1f:
            r2 = move-exception
            goto L39
        L21:
            r2 = move-exception
        L22:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L38
            if (r0 == 0) goto L35
            r0.close()     // Catch: java.io.IOException -> L2b
            goto L35
        L2b:
            r2 = move-exception
            java.lang.String r2 = r2.toString()
            java.lang.String r0 = "tiny"
            ab.yu.yu.ab.a.d(r0, r2)
        L35:
            java.lang.String r2 = ""
            return r2
        L38:
            r2 = move-exception
        L39:
            if (r0 == 0) goto L49
            r0.close()     // Catch: java.io.IOException -> L3f
            goto L49
        L3f:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "tiny"
            ab.yu.yu.ab.a.d(r1, r0)
        L49:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.tiny.yu.P.b.a(java.lang.String):java.lang.String");
    }

    public ProviderInfo[] b() {
        return (ProviderInfo[]) this.b.values().toArray(new ProviderInfo[0]);
    }

    public ApplicationInfo a() {
        return this.e;
    }
}
