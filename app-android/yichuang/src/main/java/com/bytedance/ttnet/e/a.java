package com.bytedance.ttnet.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static a b;
    private Map<String, b> a = new ConcurrentHashMap();

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (b == null) {
                b = new a();
            }
            aVar = b;
        }
        return aVar;
    }

    public c a(String str, int i) throws Exception {
        b bVar = new b(str, i);
        this.a.put(bVar.e(), bVar);
        bVar.b();
        bVar.a();
        this.a.remove(bVar.e());
        return bVar.c();
    }

    public void a(String str, String str2, int i, int i2, int i3, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bVar != null) {
            bVar.a(new c(i, i2, i3, list2));
            bVar.d();
            this.a.remove(str);
        }
    }
}
