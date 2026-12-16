package com.bytedance.android.live.saas.middleware.monitor;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MonitorContext2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/monitor/MonitorContext2B;", "", "()V", "mMonitorReport", "Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;", "getMMonitorReport", "()Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;", "sdkAppId", "", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MonitorContext2B {
    public static final MonitorContext2B INSTANCE = new MonitorContext2B();
    private static final IMonitorReport mMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(new ApmInsightStrategy(), IMonitorReport.class, "com.byted.broadcast.lite");
    public static final String sdkAppId = "219989";

    private MonitorContext2B() {
    }

    public final IMonitorReport getMMonitorReport() {
        return mMonitorReport;
    }
}
