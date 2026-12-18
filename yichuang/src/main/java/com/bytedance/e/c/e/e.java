package com.bytedance.e.c.e;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.e.c.d.d;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLEncoder;
import java.util.concurrent.Future;

/* compiled from: SecLinkHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    public static String a(String str, String str2) {
        return a(str, str2, -1);
    }

    public static String a(String str, String str2, int i) {
        com.bytedance.e.c.c.a c = com.bytedance.e.c.a_.c();
        if (c == null || TextUtils.isEmpty(str) || a(str) || !b(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(a());
        if (i > 0) {
            sb.append("/middle-page");
        }
        sb.append("?");
        sb.append("aid=");
        sb.append(c.a());
        sb.append("&");
        sb.append("lang=");
        sb.append(c.b());
        sb.append("&");
        sb.append("scene=");
        sb.append(str2);
        sb.append("&jumper_version=1");
        sb.append("&");
        sb.append("target=");
        sb.append(URLEncoder.encode(str));
        if (i > 0) {
            sb.append("&");
            sb.append("type=");
            sb.append(i);
        }
        return sb.toString();
    }

    public static String a() {
        return com.bytedance.e.c.a_.c().c();
    }

    public static boolean a(String str) {
        return str.startsWith(a());
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(HttpHost.DEFAULT_SCHEME_NAME) || str.startsWith("https")) {
                if (!a(str)) {
                    return true;
                }
            } else if (TextUtils.isEmpty(Uri.parse(str).getScheme())) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (str2.equals(str)) {
                return true;
            }
            if (str2.equals(str + "/")) {
                return true;
            }
        }
        return false;
    }

    public static void a(String str, String str2, int i, com.bytedance.e.c.d.a aVar) {
        com.bytedance.e.c.d.c.a().a(new d.a().a(com.bytedance.e.c.a_.c().a()).d(com.bytedance.e.c.a_.c().b()).c(str).b(str2).a((com.bytedance.e.c.d.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.e.c.d.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i).a());
    }

    public static Future<com.bytedance.e.c.d.b> a(String str, String str2, int i, boolean z) {
        return com.bytedance.e.c.d.c.a().b(new d.a().a(com.bytedance.e.c.a_.c().a()).d(com.bytedance.e.c.a_.c().b()).c(str).b(str2).a(i).a(z).a());
    }
}
