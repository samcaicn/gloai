package com.bytedance.android.live.lynx.open.monitor;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: OpenLynxMonitorHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/lynx/open/monitor/OpenLynxMonitorHelper;", "", "()V", "getMonitorDelegate", "Lcom/bytedance/android/live/lynx/open/monitor/IOpenLynxMonitor;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.open.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenLynxMonitorHelper {
    public static final OpenLynxMonitorHelper a = new OpenLynxMonitorHelper();

    private OpenLynxMonitorHelper() {
    }

    public final IOpenLynxMonitor a() {
        return (IOpenLynxMonitor) ZeusTransformUtils.preCheckCast(OpenLynxMonitorDummy.a, IOpenLynxMonitor.class, "com.byted.broadcast.lite");
    }
}
