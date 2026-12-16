package com.bytedance.lighten.loader;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;

/* compiled from: FrameSerialExecutorService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class j extends com.facebook.common.b.b {
    public j(Executor executor, int i) {
        super("FixSizeSerialExecutor", 1, (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new i(i));
    }

    @Override // com.facebook.common.b.b, java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        super.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
