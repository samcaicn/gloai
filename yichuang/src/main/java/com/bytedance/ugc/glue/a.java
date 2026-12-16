package com.bytedance.ugc.glue;

import android.app.Application;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UGCGlue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static a a = new a();

    public void b(int i) {
    }

    public Application c() {
        return null;
    }

    public boolean d() {
        return false;
    }

    private static a e() {
        return a;
    }

    public static void a(int i) {
        e().b(i);
    }

    public static Application a() {
        return (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(e().c(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static boolean b() {
        return e().d();
    }
}
