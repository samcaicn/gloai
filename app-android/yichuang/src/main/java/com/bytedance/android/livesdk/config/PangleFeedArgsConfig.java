package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* compiled from: PangleFeedArgsConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/config/PangleFeedArgsConfig;", "", "channelId", "", "enterFromMerges", "", "enterMethods", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getChannelId", "()Ljava/lang/String;", "getEnterFromMerges", "()Ljava/util/List;", "getEnterMethods", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.ba, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class PangleFeedArgsConfig {
    public static final a a = new a(null);
    private static List<PangleFeedArgsConfig> e;

    /* renamed from: b, reason: from toString */
    @SerializedName("channel")
    private final String channelId;

    /* renamed from: c, reason: from toString */
    @SerializedName("enter_from_merges")
    private final List<String> enterFromMerges;

    /* renamed from: d, reason: from toString */
    @SerializedName("enter_methods")
    private final List<String> enterMethods;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PangleFeedArgsConfig.class)) {
            return false;
        }
        PangleFeedArgsConfig pangleFeedArgsConfig = (PangleFeedArgsConfig) ZeusTransformUtils.preCheckCast(other, PangleFeedArgsConfig.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.channelId, pangleFeedArgsConfig.channelId) && kotlin.jvm.internal.l.a(this.enterFromMerges, pangleFeedArgsConfig.enterFromMerges) && kotlin.jvm.internal.l.a(this.enterMethods, pangleFeedArgsConfig.enterMethods);
    }

    public int hashCode() {
        String str = this.channelId;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.enterFromMerges;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.enterMethods;
        return hashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "PangleFeedArgsConfig(channelId=" + this.channelId + ", enterFromMerges=" + this.enterFromMerges + ", enterMethods=" + this.enterMethods + ")";
    }

    public static final /* synthetic */ void a(List list) {
        e = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    /* renamed from: a, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    public final List<String> b() {
        return this.enterFromMerges;
    }

    public final List<String> c() {
        return this.enterMethods;
    }

    /* compiled from: PangleFeedArgsConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0002J*\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000bR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/config/PangleFeedArgsConfig$Companion;", "", "()V", "configs", "", "Lcom/bytedance/android/livesdk/config/PangleFeedArgsConfig;", "loadConfig", "", "matches", "", "channelId", "", "enterMethod", "enterFromMerge", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.config.ba$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final boolean a(String str, String str2, String str3) {
            if (str == null && str3 == null && str2 == null) {
                return false;
            }
            if (PangleFeedArgsConfig.e == null) {
                ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).a();
            }
            List list = PangleFeedArgsConfig.e;
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite");
            if (collection == null || collection.isEmpty()) {
                IAppLog appLog = BDLiveSdk.appLog();
                if (appLog != null) {
                    return appLog.isTob();
                }
                return false;
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                PangleFeedArgsConfig pangleFeedArgsConfig = (PangleFeedArgsConfig) ZeusTransformUtils.preCheckCast(it.next(), PangleFeedArgsConfig.class, "com.byted.broadcast.lite");
                if (pangleFeedArgsConfig.getChannelId() == null || !(!kotlin.jvm.internal.l.a(pangleFeedArgsConfig.getChannelId(), str))) {
                    if (pangleFeedArgsConfig.b() == null || kotlin.collections.s.a((Iterable) ZeusTransformUtils.preCheckCast(pangleFeedArgsConfig.b(), Iterable.class, "com.byted.broadcast.lite"), str3)) {
                        if (pangleFeedArgsConfig.c() == null || kotlin.collections.s.a((Iterable) ZeusTransformUtils.preCheckCast(pangleFeedArgsConfig.c(), Iterable.class, "com.byted.broadcast.lite"), str2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private final void a() {
            IAppLog appLog = BDLiveSdk.appLog();
            if (appLog == null || !appLog.isTob()) {
                return;
            }
            SettingKey<List<PangleFeedArgsConfig>> settingKey = LiveSettingKeys.LIVE_FEED_PANGLE_ARG_CONFIGS;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FEED_PANGLE_ARG_CONFIGS");
            PangleFeedArgsConfig.a((List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, "com.byted.broadcast.lite"));
        }
    }
}
