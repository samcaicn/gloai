package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveToBProperty.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveToBProperty;", "", "appId", "", "cacheTime", "", "cacheValue", "(Ljava/lang/String;JLjava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "setAppId", "(Ljava/lang/String;)V", "getCacheTime", "()J", "setCacheTime", "(J)V", "getCacheValue", "setCacheValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveToBProperty {
    private String appId;
    private long cacheTime;
    private String cacheValue;

    public LiveToBProperty() {
        this(null, 0L, null, 7, null);
    }

    public static /* synthetic */ LiveToBProperty copy$default(LiveToBProperty liveToBProperty, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveToBProperty.appId;
        }
        if ((i & 2) != 0) {
            j = liveToBProperty.cacheTime;
        }
        if ((i & 4) != 0) {
            str2 = liveToBProperty.cacheValue;
        }
        return liveToBProperty.copy(str, j, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCacheTime() {
        return this.cacheTime;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCacheValue() {
        return this.cacheValue;
    }

    public final LiveToBProperty copy(String appId, long cacheTime, String cacheValue) {
        kotlin.jvm.internal.l.d(appId, "appId");
        kotlin.jvm.internal.l.d(cacheValue, "cacheValue");
        return new LiveToBProperty(appId, cacheTime, cacheValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveToBProperty.class)) {
            return false;
        }
        LiveToBProperty liveToBProperty = (LiveToBProperty) ZeusTransformUtils.preCheckCast(other, LiveToBProperty.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.appId, liveToBProperty.appId) && this.cacheTime == liveToBProperty.cacheTime && kotlin.jvm.internal.l.a(this.cacheValue, liveToBProperty.cacheValue);
    }

    public int hashCode() {
        String str = this.appId;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + hashCode.hashCode(this.cacheTime)) * 31;
        String str2 = this.cacheValue;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LiveToBProperty(appId=" + this.appId + ", cacheTime=" + this.cacheTime + ", cacheValue=" + this.cacheValue + ")";
    }

    public LiveToBProperty(String str, long j, String str2) {
        kotlin.jvm.internal.l.d(str, "appId");
        kotlin.jvm.internal.l.d(str2, "cacheValue");
        this.appId = str;
        this.cacheTime = j;
        this.cacheValue = str2;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final void setAppId(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.appId = str;
    }

    public final long getCacheTime() {
        return this.cacheTime;
    }

    public final void setCacheTime(long j) {
        this.cacheTime = j;
    }

    public /* synthetic */ LiveToBProperty(String str, long j, String str2, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? "" : str2);
    }

    public final String getCacheValue() {
        return this.cacheValue;
    }

    public final void setCacheValue(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.cacheValue = str;
    }
}
