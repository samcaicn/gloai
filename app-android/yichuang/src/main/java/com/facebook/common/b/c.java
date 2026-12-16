package com.facebook.common.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: DefaultSerialExecutorService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends b implements g {
    public c(Executor executor) {
        super("SerialExecutor", 1, (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new LinkedBlockingQueue());
    }

    @Override // com.facebook.common.b.b, java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        super.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
