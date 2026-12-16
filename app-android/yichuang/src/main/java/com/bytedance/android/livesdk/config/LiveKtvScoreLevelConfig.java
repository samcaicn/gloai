package com.bytedance.android.livesdk.config;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LiveKtvScoreLevelConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveKtvScoreLevelConfig;", "", "name", "", "max", "", "min", IHostAction.BUNDLE_URL, "(Ljava/lang/String;FFLjava/lang/String;)V", "getMax", "()F", "setMax", "(F)V", "getMin", "setMin", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getUrl", "setUrl", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.ag, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveKtvScoreLevelConfig {
    public static final a a = new a(null);

    @SerializedName("name")
    private String b;

    @SerializedName("max")
    private float c;

    @SerializedName("min")
    private float d;

    @SerializedName(IHostAction.BUNDLE_URL)
    private String e;

    public LiveKtvScoreLevelConfig() {
        this(null, 0.0f, 0.0f, null, 15, null);
    }

    @JvmStatic
    public static final List<LiveKtvScoreLevelConfig> a() {
        return a.a();
    }

    @JvmStatic
    public static final List<LiveKtvScoreLevelConfig> b() {
        return a.b();
    }

    public LiveKtvScoreLevelConfig(String str, float f, float f2, String str2) {
        kotlin.jvm.internal.l.d(str, "name");
        kotlin.jvm.internal.l.d(str2, IHostAction.BUNDLE_URL);
        this.b = str;
        this.c = f;
        this.d = f2;
        this.e = str2;
    }

    public /* synthetic */ LiveKtvScoreLevelConfig(String str, float f, float f2, String str2, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? "" : str2);
    }

    /* compiled from: LiveKtvScoreLevelConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/config/LiveKtvScoreLevelConfig$Companion;", "", "()V", "KEY_LEVEL_A", "", "KEY_LEVEL_B", "KEY_LEVEL_C", "KEY_LEVEL_D", "KEY_LEVEL_S", "KEY_LEVEL_SS", "KEY_LEVEL_SSS", "KEY_SCORE_GOOD", "KEY_SCORE_GREAT", "KEY_SCORE_PERFECT", "getDefaultScoreRate", "", "Lcom/bytedance/android/livesdk/config/LiveKtvScoreLevelConfig;", "getDefaultSentenceRate", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.config.ag$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final List<LiveKtvScoreLevelConfig> a() {
            List<LiveKtvScoreLevelConfig> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            list.add(new LiveKtvScoreLevelConfig("perfect", 100.0f, 95.0f, null, 8, null));
            list.add(new LiveKtvScoreLevelConfig("great", 95.0f, 80.0f, null, 8, null));
            list.add(new LiveKtvScoreLevelConfig("good", 80.0f, 60.0f, null, 8, null));
            return list;
        }

        @JvmStatic
        public final List<LiveKtvScoreLevelConfig> b() {
            List<LiveKtvScoreLevelConfig> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            list.add(new LiveKtvScoreLevelConfig("sss", 1.0f, 0.95f, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_sss.webp"));
            list.add(new LiveKtvScoreLevelConfig("ss", 0.95f, 0.9f, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_ss.webp"));
            list.add(new LiveKtvScoreLevelConfig("s", 0.9f, 0.85f, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_s.webp"));
            list.add(new LiveKtvScoreLevelConfig("a", 0.85f, 0.7f, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_a.webp"));
            list.add(new LiveKtvScoreLevelConfig("b", 0.7f, 0.5f, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_b.webp"));
            list.add(new LiveKtvScoreLevelConfig("c", 0.5f, 0.3f, "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_c.webp"));
            list.add(new LiveKtvScoreLevelConfig("d", 0.3f, 0.0f, "http://slf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_score_rating_d.webp"));
            return list;
        }
    }
}
