package com.monitor.cloudmessage.g.c;

import android.text.TextUtils;
import com.apmplus.sdk.cloudmessage.SDKCloudManager;
import com.apmplus.sdk.cloudmessage.b.d;
import com.apmplus.sdk.cloudmessage.b.e;
import com.apmplus.sdk.cloudmessage.b.f;
import com.monitor.cloudmessage.config.SDKCloudInitConfig;
import com.monitor.cloudmessage.f.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CloudMessageUploadService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    public static String a = "UTF-8";
    public static String b = "filetype";
    public static String c = "text/plain";

    /* renamed from: d, reason: collision with root package name */
    public static Map<String, String> f152d = new HashMap();

    public static boolean a(String str, File file, String str2, String str3, String str4, long j) {
        return a(str, (String) ZeusTransformUtils.preCheckCast(b.a(str).c.getCloudUploadUrls().get(0), String.class, "com.byted.broadcast.lite"), file, 1, str2, str3, str4, j, null);
    }

    private static boolean a(String str, String str2, File file, int i, String str3, String str4, String str5, long j, HashMap<String, String> hashMap) {
        if (TextUtils.isEmpty(str2) || file == null || !file.exists()) {
            throw new IllegalArgumentException("url and file not be null ");
        }
        HashMap hashMap2 = new HashMap();
        if (!TextUtils.isEmpty(b.a(str).c.getToken())) {
            hashMap2.put(com.monitor.cloudmessage.b.a.b, b.a(str).c.getAid());
            hashMap2.put(com.monitor.cloudmessage.b.a.c, b.a(str).c.getToken());
        }
        SDKCloudManager.getInstance();
        e eVar = SDKCloudManager.getSDKCloud(str).getCloudMessageManager().f129f;
        SDKCloudInitConfig sDKCloudInitConfig = b.a(str).c;
        try {
            f a2 = eVar.a(str2, a, hashMap2);
            a2.a("status", String.valueOf(i));
            a2.a("cid", str4);
            a2.a("err_msg", str5);
            a2.a("operate_time", String.valueOf(j));
            if (sDKCloudInitConfig != null) {
                a2.a("aid", sDKCloudInitConfig.getAid());
                a2.a("update_version_code", sDKCloudInitConfig.getUpdateVersionCode());
                if (sDKCloudInitConfig.getDynamicParams() != null) {
                    a2.a("uid", sDKCloudInitConfig.getDynamicParams().getUserId());
                }
            }
            if (i == 2 || i == 3 || (i == 0 && hashMap != null && !hashMap.isEmpty())) {
                String a3 = com.monitor.cloudmessage.h.f.a(b.a(str).a());
                HashMap hashMap3 = new HashMap();
                hashMap3.put(b, "command_commonparams");
                a2.a("fileCommon", "common_params.txt", a3, c, hashMap3);
                String a4 = com.monitor.cloudmessage.h.f.a(hashMap);
                HashMap hashMap4 = new HashMap();
                hashMap4.put(b, "command_specificparams");
                a2.a("fileSpecific", "specific_params.txt", a4, c, hashMap4);
            }
            HashMap hashMap5 = new HashMap();
            hashMap5.put(b, str3);
            a2.a("file", file, c, hashMap5);
            d a5 = a2.a();
            if (a5 != null) {
                return a5.a == 200;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean a(String str, String str2, int i, String str3, String str4, long j, HashMap<String, String> hashMap) {
        HashMap hashMap2 = new HashMap();
        if (!TextUtils.isEmpty(b.a(str).c.getToken())) {
            hashMap2.put(com.monitor.cloudmessage.b.a.b, b.a(str).c.getAid());
            hashMap2.put(com.monitor.cloudmessage.b.a.c, b.a(str).c.getToken());
        }
        SDKCloudManager.getInstance();
        e eVar = SDKCloudManager.getSDKCloud(str).getCloudMessageManager().f129f;
        SDKCloudInitConfig sDKCloudInitConfig = b.a(str).c;
        try {
            f a2 = eVar.a(str2, a, hashMap2);
            a2.a("status", String.valueOf(i));
            a2.a("cid", str3);
            a2.a("err_msg", str4);
            a2.a("operate_time", String.valueOf(j));
            a2.a("aid", str);
            if (sDKCloudInitConfig != null) {
                a2.a("update_version_code", sDKCloudInitConfig.getUpdateVersionCode());
                if (sDKCloudInitConfig.getDynamicParams() != null) {
                    a2.a("uid", sDKCloudInitConfig.getDynamicParams().getUserId());
                }
            }
            if (i == 2 || i == 3 || (i == 0 && hashMap != null && !hashMap.isEmpty())) {
                String a3 = com.monitor.cloudmessage.h.f.a(b.a(str).a());
                HashMap hashMap3 = new HashMap();
                hashMap3.put(b, "command_commonparams");
                a2.a("fileCommon", "common_params.txt", a3, c, hashMap3);
                String a4 = com.monitor.cloudmessage.h.f.a(hashMap);
                HashMap hashMap4 = new HashMap();
                hashMap4.put(b, "command_specificparams");
                a2.a("fileSpecific", "specific_params.txt", a4, c, hashMap4);
            }
            d a5 = a2.a();
            if (a5 != null) {
                return a5.a == 200;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(com.monitor.cloudmessage.g.b.a aVar) {
        int i = 0;
        boolean z = false;
        while (i < aVar.h.size()) {
            File file = new File((String) ZeusTransformUtils.preCheckCast(aVar.h.get(i), String.class, "com.byted.broadcast.lite"));
            if (file.exists()) {
                int i2 = i < aVar.h.size() - 1 ? 1 : 2;
                if (aVar.g()) {
                    i2 = aVar.k();
                }
                boolean a2 = a(aVar.p, (String) ZeusTransformUtils.preCheckCast(b.a(aVar.p).c.getCloudUploadUrls().get(0), String.class, "com.byted.broadcast.lite"), file, i2, aVar.a(), aVar.j(), aVar.l(), aVar.m(), aVar.n());
                if (a2 && aVar.d()) {
                    file.delete();
                }
                z = i == 0 ? a2 : z && a2;
            }
            i++;
        }
        return z;
    }

    public static boolean a(com.monitor.cloudmessage.g.b.b bVar) {
        return a(bVar.p, (String) ZeusTransformUtils.preCheckCast(b.a(bVar.p).c.getCloudUploadUrls().get(0), String.class, "com.byted.broadcast.lite"), bVar.k(), bVar.j(), bVar.l(), bVar.m(), bVar.n());
    }
}
