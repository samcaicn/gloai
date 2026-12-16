package com.bytedance.android.live.saas.middleware.monitor;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: MonitorConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/monitor/MonitorConfig;", "", "monitorReport", "Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;", "standalone", "", "isToBVersion", "appId", "", "initEnable", "(Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;ZZLjava/lang/String;Z)V", "getAppId", "()Ljava/lang/String;", "getInitEnable", "()Z", "getMonitorReport", "()Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;", "setMonitorReport", "(Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;)V", "getStandalone", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class MonitorConfig {
    private final String appId;
    private final boolean initEnable;
    private final boolean isToBVersion;
    private IMonitorReport monitorReport;
    private final boolean standalone;

    public static /* synthetic */ MonitorConfig copy$default(MonitorConfig monitorConfig, IMonitorReport iMonitorReport, boolean z, boolean z2, String str, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            iMonitorReport = monitorConfig.monitorReport;
        }
        if ((i & 2) != 0) {
            z = monitorConfig.standalone;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            z2 = monitorConfig.isToBVersion;
        }
        boolean z5 = z2;
        if ((i & 8) != 0) {
            str = monitorConfig.appId;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            z3 = monitorConfig.initEnable;
        }
        return monitorConfig.copy(iMonitorReport, z4, z5, str2, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final IMonitorReport getMonitorReport() {
        return this.monitorReport;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getStandalone() {
        return this.standalone;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsToBVersion() {
        return this.isToBVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getInitEnable() {
        return this.initEnable;
    }

    public final MonitorConfig copy(IMonitorReport monitorReport, boolean standalone, boolean isToBVersion, String appId, boolean initEnable) {
        return new MonitorConfig(monitorReport, standalone, isToBVersion, appId, initEnable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, MonitorConfig.class)) {
            return false;
        }
        MonitorConfig monitorConfig = (MonitorConfig) ZeusTransformUtils.preCheckCast(other, MonitorConfig.class, "com.byted.broadcast.lite");
        return l.a(this.monitorReport, monitorConfig.monitorReport) && this.standalone == monitorConfig.standalone && this.isToBVersion == monitorConfig.isToBVersion && l.a(this.appId, monitorConfig.appId) && this.initEnable == monitorConfig.initEnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        IMonitorReport iMonitorReport = this.monitorReport;
        int hashCode = (iMonitorReport != null ? iMonitorReport.hashCode() : 0) * 31;
        boolean z = this.standalone;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.isToBVersion;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        String str = this.appId;
        int hashCode2 = (i4 + (str != null ? str.hashCode() : 0)) * 31;
        boolean z3 = this.initEnable;
        return hashCode2 + (z3 ? 1 : z3 ? 1 : 0);
    }

    public String toString() {
        return "MonitorConfig(monitorReport=" + this.monitorReport + ", standalone=" + this.standalone + ", isToBVersion=" + this.isToBVersion + ", appId=" + this.appId + ", initEnable=" + this.initEnable + ")";
    }

    public MonitorConfig(IMonitorReport iMonitorReport, boolean z, boolean z2, String str, boolean z3) {
        this.monitorReport = iMonitorReport;
        this.standalone = z;
        this.isToBVersion = z2;
        this.appId = str;
        this.initEnable = z3;
    }

    public final IMonitorReport getMonitorReport() {
        return this.monitorReport;
    }

    public final void setMonitorReport(IMonitorReport iMonitorReport) {
        this.monitorReport = iMonitorReport;
    }

    public final boolean getStandalone() {
        return this.standalone;
    }

    public final boolean isToBVersion() {
        return this.isToBVersion;
    }

    public /* synthetic */ MonitorConfig(IMonitorReport iMonitorReport, boolean z, boolean z2, String str, boolean z3, int i, g gVar) {
        this(iMonitorReport, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 16) != 0 ? true : z3);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final boolean getInitEnable() {
        return this.initEnable;
    }
}
