package com.bytedance.android.monitor.lynx.data.handler;

import com.bytedance.android.monitor.b_.a;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.bytedance.android.monitor.lynx.data.entity.LynxCommonData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LynxCommonDataHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/handler/LynxCommonDataHandler;", "Lcom/bytedance/android/monitor/lynx/data/handler/AbsMonitorDataHandler;", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxCommonData;", "()V", "createNewDataWithView", "view", "Lcom/lynx/tasm/LynxView;", "findLastDataWithView", "getNewData", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxCommonDataHandler extends AbsMonitorDataHandler<LynxCommonData> {
    @Override // com.bytedance.android.monitor.lynx.data.handler.IMonitorDataHandler
    public /* synthetic */ a a(LynxView lynxView) {
        return (a) ZeusTransformUtils.preCheckCast(c((LynxView) ZeusTransformUtils.preCheckCast(lynxView, LynxView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.bytedance.android.monitor.b_.a, com.bytedance.android.monitor.lynx.c.a.b] */
    @Override // com.bytedance.android.monitor.lynx.data.handler.AbsMonitorDataHandler
    /* renamed from: a, reason: avoid collision after fix types in other method */
    public /* synthetic */ LynxCommonData a2(LynxView lynxView) {
        return (a) ZeusTransformUtils.preCheckCast(e(lynxView), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.bytedance.android.monitor.b_.a, com.bytedance.android.monitor.lynx.c.a.b] */
    @Override // com.bytedance.android.monitor.lynx.data.handler.AbsMonitorDataHandler
    public /* synthetic */ LynxCommonData b(LynxView lynxView) {
        return (a) ZeusTransformUtils.preCheckCast(d(lynxView), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LynxCommonData c(LynxView lynxView) {
        String str;
        l.d(lynxView, "view");
        LynxMonitorConfig a = LynxMonitor.a.a().getB().a(lynxView);
        LynxCommonData lynxCommonData = new LynxCommonData();
        if (a == null || (str = a.getI()) == null) {
            str = "";
        }
        lynxCommonData.f = str;
        lynxCommonData.a(999);
        return lynxCommonData;
    }

    public synchronized LynxCommonData d(LynxView lynxView) {
        l.d(lynxView, "view");
        return (LynxCommonData) ZeusTransformUtils.preCheckCast(super.b(lynxView), LynxCommonData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public synchronized LynxCommonData e(LynxView lynxView) {
        l.d(lynxView, "view");
        return (LynxCommonData) ZeusTransformUtils.preCheckCast(super.a(lynxView), LynxCommonData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
