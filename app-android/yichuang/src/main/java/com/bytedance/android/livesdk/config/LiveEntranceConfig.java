package com.bytedance.android.livesdk.config;

import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveEntranceConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0006\u0010\u0014\u001a\u00020\u0010J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveEntranceConfig;", "", "icon", "", "feedUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getFeedUrl", "()Ljava/lang/String;", "setFeedUrl", "(Ljava/lang/String;)V", "getIcon", "setIcon", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isValid", "toString", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.w, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveEntranceConfig {

    /* renamed from: a, reason: from toString */
    @SerializedName("icon")
    private String icon;

    /* renamed from: b, reason: from toString */
    @SerializedName(IHostFeed.KEY_FEED_URL)
    private String feedUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveEntranceConfig() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.config.LiveEntranceConfig.<init>():void");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveEntranceConfig.class)) {
            return false;
        }
        LiveEntranceConfig liveEntranceConfig = (LiveEntranceConfig) ZeusTransformUtils.preCheckCast(other, LiveEntranceConfig.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.icon, liveEntranceConfig.icon) && kotlin.jvm.internal.l.a(this.feedUrl, liveEntranceConfig.feedUrl);
    }

    public int hashCode() {
        String str = this.icon;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.feedUrl;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LiveEntranceConfig(icon=" + this.icon + ", feedUrl=" + this.feedUrl + ")";
    }

    public LiveEntranceConfig(String str, String str2) {
        this.icon = str;
        this.feedUrl = str2;
    }

    public /* synthetic */ LiveEntranceConfig(String str, String str2, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? "" : str2);
    }
}
