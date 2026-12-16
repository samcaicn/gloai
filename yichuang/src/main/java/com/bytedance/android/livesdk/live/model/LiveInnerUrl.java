package com.bytedance.android.livesdk.live.model;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: LiveInnerUrl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/live/model/LiveInnerUrl;", "", "key", "", "reqFrom", "innerUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInnerUrl", "()Ljava/lang/String;", "getKey", "getReqFrom", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class LiveInnerUrl {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("inner_url")
    private final String innerUrl;

    @SerializedName("key")
    private final String key;

    @SerializedName("req_from")
    private final String reqFrom;

    public static /* synthetic */ LiveInnerUrl copy$default(LiveInnerUrl liveInnerUrl, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = liveInnerUrl.key;
        }
        if ((i & 2) != 0) {
            str2 = liveInnerUrl.reqFrom;
        }
        if ((i & 4) != 0) {
            str3 = liveInnerUrl.innerUrl;
        }
        return liveInnerUrl.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component2, reason: from getter */
    public final String getReqFrom() {
        return this.reqFrom;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInnerUrl() {
        return this.innerUrl;
    }

    public final LiveInnerUrl copy(String key, String reqFrom, String innerUrl) {
        return new LiveInnerUrl(key, reqFrom, innerUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, LiveInnerUrl.class)) {
            return false;
        }
        LiveInnerUrl liveInnerUrl = (LiveInnerUrl) ZeusTransformUtils.preCheckCast(other, LiveInnerUrl.class, "com.byted.broadcast.lite");
        return l.a(this.key, liveInnerUrl.key) && l.a(this.reqFrom, liveInnerUrl.reqFrom) && l.a(this.innerUrl, liveInnerUrl.innerUrl);
    }

    public int hashCode() {
        String str = this.key;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.reqFrom;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.innerUrl;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "LiveInnerUrl(key=" + this.key + ", reqFrom=" + this.reqFrom + ", innerUrl=" + this.innerUrl + ")";
    }

    public LiveInnerUrl(String str, String str2, String str3) {
        this.key = str;
        this.reqFrom = str2;
        this.innerUrl = str3;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getReqFrom() {
        return this.reqFrom;
    }

    /* compiled from: LiveInnerUrl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/live/model/LiveInnerUrl$Companion;", "", "()V", "getInnerUrlSetting", "Lcom/bytedance/android/livesdk/live/model/LiveInnerUrl;", "enterMerge", "", "enterMethod", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.live.model.LiveInnerUrl$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final LiveInnerUrl a(String str, String str2) {
            SettingKey<List<LiveInnerUrl>> settingKey = LiveConfigSettingKeys.LIVE_DRAW_URLS;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_DRAW_URLS");
            List list = (List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite");
            if (af.a(list) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                return null;
            }
            String str3 = str + "_" + str2;
            LiveInnerUrl liveInnerUrl = (LiveInnerUrl) ZeusTransformUtils.preCheckCast((Object) null, LiveInnerUrl.class, "com.byted.broadcast.lite");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LiveInnerUrl liveInnerUrl2 = (LiveInnerUrl) ZeusTransformUtils.preCheckCast(it.next(), LiveInnerUrl.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(liveInnerUrl2 != null ? liveInnerUrl2.getKey() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                    if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(liveInnerUrl2 != null ? liveInnerUrl2.getKey() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return liveInnerUrl2;
                    }
                    if ((liveInnerUrl2 != null ? liveInnerUrl2.getKey() : null) == null || !n.b(liveInnerUrl2.getKey(), "*", false, 2, (Object) null) || !n.c(str3, n.a(liveInnerUrl2.getKey(), "*", "", false, 4, (Object) null), false, 2, (Object) null)) {
                        if ((liveInnerUrl2 != null ? liveInnerUrl2.getKey() : null) != null && n.c(liveInnerUrl2.getKey(), "*", false, 2, (Object) null) && n.b(str3, n.a(liveInnerUrl2.getKey(), "*", "", false, 4, (Object) null), false, 2, (Object) null)) {
                        }
                    }
                    liveInnerUrl = liveInnerUrl2;
                }
            }
            return liveInnerUrl;
        }
    }

    public final String getInnerUrl() {
        return this.innerUrl;
    }
}
