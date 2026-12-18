package com.bytedance.android.livesdk.performance.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: LivePlayerStallManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements a {
    private final CopyOnWriteArrayList<a> a = new CopyOnWriteArrayList<>();

    public void a(a aVar) {
        this.a.addIfAbsent((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void b(a aVar) {
        this.a.remove((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdk.performance.c_.a
    public void a(Long l) {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(l);
        }
    }

    @Override // com.bytedance.android.livesdk.performance.c_.a
    public void b(Long l) {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(l);
        }
    }

    @Override // com.bytedance.android.livesdk.performance.c_.a
    public void c(Long l) {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(l);
        }
    }
}
