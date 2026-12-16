package com.lynx.tasm.behavior.ui.image;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.f;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.utils.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.xml.transform.Transformer;

/* compiled from: ImageUrlRedirectUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static String a(Context context, String str) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, false);
    }

    public static String a(j jVar, String str) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, true);
    }

    private static String a(Context context, String str, boolean z) {
        f d;
        String a;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context2, j.class) || TextUtils.isEmpty(str)) {
            return str;
        }
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(context2), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            LLog.e("ImageUrlRedirectUtils", "redirecting url failed due to no context available");
            return str;
        }
        if (z) {
            d = jVar.e();
        } else {
            d = jVar.d();
        }
        return (d == null || (a = a(d, str, jVar.n())) == null) ? str : b(jVar, a);
    }

    public static void a(Context context, String str, String str2, float f, float f2, Transformer transformer, f.a aVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f.a aVar2 = (f.a) ZeusTransformUtils.wrapperContextForParams(aVar, f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        j jVar = (j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(context2), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar == null) {
            LLog.e("ImageUrlRedirectUtils", "load image failed due to no context available");
            return;
        }
        f d = jVar.d();
        if (d != null) {
            d.a(jVar, str, str2, f, f2, transformer, aVar2);
        } else {
            aVar2.a(null, null);
        }
    }

    private static String b(Context context, String str) {
        boolean z;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.startsWith("res:///")) {
            for (int i = 7; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt < '0' || charAt > '9') {
                    z = false;
                    break;
                }
            }
            z = true;
            if (!z) {
                int indexOf = str.indexOf(46);
                if (indexOf < 0) {
                    indexOf = str.length();
                }
                return "res:///" + ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str.substring(7, indexOf), "drawable", context2.getPackageName(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return str;
    }

    private static String a(f fVar, String str, String str2) {
        int lastIndexOf;
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TraceEvent.a("Interceptor.shouldRedirectImageUrl");
        String c = fVar2.c(str);
        TraceEvent.b("Interceptor.shouldRedirectImageUrl");
        if (c != null) {
            return c;
        }
        if (TextUtils.isEmpty(str) || !str.startsWith("./") || TextUtils.isEmpty(str2) || (lastIndexOf = str2.lastIndexOf("/")) <= 0) {
            return null;
        }
        String str3 = str2.substring(0, lastIndexOf) + str.substring(1);
        LLog.b("ImageUrlRedirectUtils", "shouldRedirectImageUrl use local image url:" + str3);
        if (str3.startsWith(HttpHost.DEFAULT_SCHEME_NAME) || str3.startsWith("file://") || str3.startsWith("content://") || str3.startsWith("res://") || str3.startsWith("data:")) {
            return str3;
        }
        if (str3.startsWith("assets:///")) {
            return str3.replace("assets:///", "asset:///");
        }
        if (str3.startsWith("assets://")) {
            return str3.replace("assets://", "asset:///");
        }
        if (str3.startsWith("asset:///")) {
            return str3;
        }
        return "file://" + str3;
    }
}
