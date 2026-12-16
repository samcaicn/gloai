package com.bytedance.android.live.lynx.open.monitor;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.LynxView;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenLynxMonitorDummy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/lynx/open/monitor/OpenLynxMonitorDummy;", "Lcom/bytedance/android/live/lynx/open/monitor/IOpenLynxMonitor;", "()V", "addContext", "", "lynxView", "Lcom/lynx/tasm/LynxView;", "paramsMap", "", "", "", "registerMonitor", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.open.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenLynxMonitorDummy implements IOpenLynxMonitor {
    public static final OpenLynxMonitorDummy a = new OpenLynxMonitorDummy();

    @Override // com.bytedance.android.live.lynx.open.monitor.IOpenLynxMonitor
    public void a(LynxView lynxView) {
        l.d(lynxView, "lynxView");
    }

    private OpenLynxMonitorDummy() {
    }
}
