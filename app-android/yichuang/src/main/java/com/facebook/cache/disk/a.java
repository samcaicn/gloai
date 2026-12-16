package com.facebook.cache.disk;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.disk.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DefaultEntryEvictionComparatorSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements g {
    @Override // com.facebook.cache.disk.g
    public f a() {
        return new f() { // from class: com.facebook.cache.disk.a.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(c.a aVar, c.a aVar2) {
                return a((c.a) ZeusTransformUtils.preCheckCast(aVar, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (c.a) ZeusTransformUtils.preCheckCast(aVar2, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public int a(c.a aVar, c.a aVar2) {
                c.a aVar3 = (c.a) ZeusTransformUtils.wrapperContextForParams(aVar, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                c.a aVar4 = (c.a) ZeusTransformUtils.wrapperContextForParams(aVar2, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                long b = aVar3.b();
                long b2 = aVar4.b();
                if (b < b2) {
                    return -1;
                }
                return b2 == b ? 0 : 1;
            }
        };
    }
}
