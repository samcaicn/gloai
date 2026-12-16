package com.lynx.react.bridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GuardedRunnable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class d implements Runnable {
    private final e a;

    public abstract void a();

    public d(e eVar) {
        this.a = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (RuntimeException e) {
            this.a.a(e);
        }
    }
}
