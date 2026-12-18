package com.bytedance.android.monitor.lynx.data.handler;

import com.bytedance.android.monitor.b_.a;
import com.bytedance.android.monitor.lynx.data.entity.LynxLifecycleData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxLifeCycleDataHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/handler/LynxLifeCycleDataHandler;", "Lcom/bytedance/android/monitor/lynx/data/handler/AbsMonitorDataHandler;", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;", "()V", "getNewData", "view", "Lcom/lynx/tasm/LynxView;", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxLifeCycleDataHandler extends AbsMonitorDataHandler<LynxLifecycleData> {
    @Override // com.bytedance.android.monitor.lynx.data.handler.IMonitorDataHandler
    public /* synthetic */ a a(LynxView lynxView) {
        return (a) ZeusTransformUtils.preCheckCast(c((LynxView) ZeusTransformUtils.preCheckCast(lynxView, LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LynxLifecycleData c(LynxView lynxView) {
        l.d(lynxView, "view");
        return new LynxLifecycleData();
    }
}
