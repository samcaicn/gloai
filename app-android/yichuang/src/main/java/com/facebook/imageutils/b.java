package com.facebook.imageutils;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.soloader.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: FrescoSoLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static a a;

    /* compiled from: FrescoSoLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(String str);
    }

    public static void a(Context context) throws IOException {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (a != null) {
            return;
        }
        p.a(context2, 0);
    }

    public static void a(String str) {
        a aVar = a;
        if (aVar != null) {
            aVar.a(str);
        } else {
            p.a(str);
        }
    }
}
