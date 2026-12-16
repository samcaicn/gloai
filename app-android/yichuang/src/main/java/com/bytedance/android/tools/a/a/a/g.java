package com.bytedance.android.tools.a.a.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: StringProtoAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    public static int a(int i, String str) {
        int b = com.bytedance.android.tools.a.a.a.b(str);
        return b + com.bytedance.android.tools.a.a.a.e(b) + com.bytedance.android.tools.a.a.a.e((i << 3) | 0);
    }

    public static void a(com.bytedance.android.tools.a.a.a aVar, int i, String str) {
        aVar.b((i << 3) | 2);
        aVar.b(com.bytedance.android.tools.a.a.a.b(str));
        aVar.a(str);
    }

    public static int a(int i, List<String> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            i2 += a(i, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return i2;
    }

    public static void a(com.bytedance.android.tools.a.a.a aVar, int i, List<String> list) {
        Iterator it = ((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            a(aVar, i, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }
}
