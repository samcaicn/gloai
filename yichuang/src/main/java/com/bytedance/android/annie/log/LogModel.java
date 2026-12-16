package com.bytedance.android.annie.log;

import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import defpackage.C$r8$backportedMethods$utility$Long$1$hashCode;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LogModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003JA\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/bytedance/android/annie/log/LogModel;", "", "aLogParam", "Lcom/bytedance/android/annie/log/BaseLogModel;", "debugLog", "context", "Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "tag", "", "time", "", "(Lcom/bytedance/android/annie/log/BaseLogModel;Lcom/bytedance/android/annie/log/BaseLogModel;Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;Ljava/lang/String;J)V", "getALogParam", "()Lcom/bytedance/android/annie/log/BaseLogModel;", "setALogParam", "(Lcom/bytedance/android/annie/log/BaseLogModel;)V", "getContext", "()Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;", "setContext", "(Lcom/bytedance/android/annie/api/monitor/CommonLifecycle;)V", "getDebugLog", "setDebugLog", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "getTime", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.e.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class LogModel {

    /* renamed from: a, reason: collision with root package name and from toString */
    private BaseLogModel aLogParam;

    /* renamed from: b, reason: collision with root package name and from toString */
    private BaseLogModel debugLog;

    /* renamed from: c, reason: collision with root package name and from toString */
    private CommonLifecycle context;

    /* renamed from: d, reason: from toString */
    private String tag;

    /* renamed from: e, reason: from toString */
    private final long time;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LogModel.class)) {
            return false;
        }
        LogModel logModel = (LogModel) ZeusTransformUtils.preCheckCast(other, LogModel.class, "com.byted.broadcast.lite");
        return l.a(this.aLogParam, logModel.aLogParam) && l.a(this.debugLog, logModel.debugLog) && l.a(this.context, logModel.context) && l.a(this.tag, logModel.tag) && this.time == logModel.time;
    }

    public int hashCode() {
        BaseLogModel baseLogModel = this.aLogParam;
        int hashCode = (baseLogModel != null ? baseLogModel.hashCode() : 0) * 31;
        BaseLogModel baseLogModel2 = this.debugLog;
        int hashCode2 = (hashCode + (baseLogModel2 != null ? baseLogModel2.hashCode() : 0)) * 31;
        CommonLifecycle commonLifecycle = this.context;
        int hashCode3 = (hashCode2 + (commonLifecycle != null ? commonLifecycle.hashCode() : 0)) * 31;
        String str = this.tag;
        return ((hashCode3 + (str != null ? str.hashCode() : 0)) * 31) + C$r8$backportedMethods$utility$Long$1$hashCode.hashCode(this.time);
    }

    public String toString() {
        return "LogModel(aLogParam=" + this.aLogParam + ", debugLog=" + this.debugLog + ", context=" + this.context + ", tag=" + this.tag + ", time=" + this.time + ")";
    }

    public LogModel(BaseLogModel baseLogModel, BaseLogModel baseLogModel2, CommonLifecycle commonLifecycle, String str, long j) {
        l.d(str, "tag");
        this.aLogParam = baseLogModel;
        this.debugLog = baseLogModel2;
        this.context = commonLifecycle;
        this.tag = str;
        this.time = j;
    }

    public /* synthetic */ LogModel(BaseLogModel baseLogModel, BaseLogModel baseLogModel2, CommonLifecycle commonLifecycle, String str, long j, int i, g gVar) {
        this((i & 1) != 0 ? (BaseLogModel) ZeusTransformUtils.preCheckCast((Object) null, BaseLogModel.class, "com.byted.broadcast.lite") : baseLogModel, (i & 2) != 0 ? (BaseLogModel) ZeusTransformUtils.preCheckCast((Object) null, BaseLogModel.class, "com.byted.broadcast.lite") : baseLogModel2, (i & 4) != 0 ? (CommonLifecycle) ZeusTransformUtils.preCheckCast((Object) null, CommonLifecycle.class, "com.byted.broadcast.lite") : commonLifecycle, str, (i & 16) != 0 ? System.currentTimeMillis() : j);
    }

    /* renamed from: a, reason: from getter */
    public final BaseLogModel getALogParam() {
        return this.aLogParam;
    }

    /* renamed from: b, reason: from getter */
    public final BaseLogModel getDebugLog() {
        return this.debugLog;
    }

    public final CommonLifecycle getContext() {
        return this.context;
    }
}
