package com.bytedance.e.c;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.e.c.a_.a_.b;
import com.bytedance.e.c.a_.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: SecLinkFacade.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static Context a = null;
    private static com.bytedance.e.c.c.a b = null;
    private static boolean c = false;
    private static com.bytedance.e.c.a_.a d;

    public static void a(Context context, String str, String str2, String str3) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            throw new RuntimeException("context can not be null.");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("aid can not be empty.");
        }
        if (TextUtils.isEmpty(str3)) {
            throw new RuntimeException("host can not be empty.");
        }
        a = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.e.c.c.a aVar = new com.bytedance.e.c.c.a();
        b = aVar;
        aVar.a(str);
        b.b(str2);
        b.c(str3);
        c = true;
    }

    public static com.bytedance.e.c.a_.a a() {
        return d;
    }

    public static Context getContext() {
        return a;
    }

    public static boolean b() {
        return c;
    }

    public static void a(long j) {
        com.bytedance.e.c.b.a.a().a(j);
    }

    public static com.bytedance.e.c.c.a c() {
        return b;
    }

    public static boolean a(String str) {
        return c().d(str);
    }

    public static void a(List<String> list) {
        c().a((List<String>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static c a(WebView webView, String str) {
        return new b(webView, str);
    }
}
