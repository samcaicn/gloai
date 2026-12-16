package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: InteractPlayViewConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001e\u0010\u0018\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR\u001e\u0010\u001b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u000eR\u001e\u0010\u001e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001e\u0010!\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/config/InteractPlayViewConfig;", "", "()V", "bigAlignModeConfig", "Lcom/bytedance/android/livesdk/config/InteractPlayViewAlignModeConfig;", "getBigAlignModeConfig", "()Lcom/bytedance/android/livesdk/config/InteractPlayViewAlignModeConfig;", "setBigAlignModeConfig", "(Lcom/bytedance/android/livesdk/config/InteractPlayViewAlignModeConfig;)V", "bottomMargin", "", "getBottomMargin", "()I", "setBottomMargin", "(I)V", "contentFrame", "Lcom/bytedance/android/livesdk/config/ContentFrame;", "getContentFrame", "()Lcom/bytedance/android/livesdk/config/ContentFrame;", "setContentFrame", "(Lcom/bytedance/android/livesdk/config/ContentFrame;)V", "leftMargin", "getLeftMargin", "setLeftMargin", "rightMargin", "getRightMargin", "setRightMargin", "scaleType", "getScaleType", "setScaleType", "smallAlignModeConfig", "getSmallAlignModeConfig", "setSmallAlignModeConfig", "topMargin", "getTopMargin", "setTopMargin", "Companion", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class InteractPlayViewConfig {
    public static final a a = new a(null);

    @SerializedName("scale_type")
    private int b;

    @SerializedName("content_frame")
    private ContentFrame c = new ContentFrame();

    @SerializedName("big")
    private InteractPlayViewAlignModeConfig d = new InteractPlayViewAlignModeConfig();

    @SerializedName("small")
    private InteractPlayViewAlignModeConfig e = new InteractPlayViewAlignModeConfig();

    @SerializedName("top_margin")
    private int f;

    @SerializedName("bottom_margin")
    private int g;

    @SerializedName("left_margin")
    private int h;

    @SerializedName("right_margin")
    private int i;

    /* renamed from: a, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final void a(int i) {
        this.b = i;
    }

    /* renamed from: b, reason: from getter */
    public final ContentFrame getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final InteractPlayViewAlignModeConfig getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final InteractPlayViewAlignModeConfig getE() {
        return this.e;
    }

    public final void b(int i) {
        this.f = i;
    }

    /* renamed from: e, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public final void c(int i) {
        this.g = i;
    }

    /* renamed from: f, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* renamed from: g, reason: from getter */
    public final int getH() {
        return this.h;
    }

    public final void d(int i) {
        this.i = i;
    }

    /* renamed from: h, reason: from getter */
    public final int getI() {
        return this.i;
    }

    /* compiled from: InteractPlayViewConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R-\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/config/InteractPlayViewConfig$Companion;", "", "()V", "defaultInteractPlayViewConfig", "Ljava/util/HashMap;", "", "Lcom/bytedance/android/livesdk/config/InteractPlayViewConfig;", "Lkotlin/collections/HashMap;", "getDefaultInteractPlayViewConfig", "()Ljava/util/HashMap;", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.config.l$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final HashMap<Integer, InteractPlayViewConfig> a() {
            HashMap<Integer, InteractPlayViewConfig> hashMap = new HashMap<>();
            InteractPlayViewConfig interactPlayViewConfig = new InteractPlayViewConfig();
            interactPlayViewConfig.a(1);
            interactPlayViewConfig.getC().c(1.0f);
            interactPlayViewConfig.b(140);
            interactPlayViewConfig.getD().a(1);
            interactPlayViewConfig.getE().a(1);
            interactPlayViewConfig.getC().b(LiveInitSettingKeys.get_LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(11, interactPlayViewConfig);
            InteractPlayViewConfig interactPlayViewConfig2 = new InteractPlayViewConfig();
            interactPlayViewConfig2.a(1);
            interactPlayViewConfig2.getC().c(1.0f);
            interactPlayViewConfig2.b(140);
            interactPlayViewConfig2.getD().a(1);
            interactPlayViewConfig2.getE().a(1);
            interactPlayViewConfig2.getC().b(LiveInitSettingKeys.get_LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(9, interactPlayViewConfig2);
            InteractPlayViewConfig interactPlayViewConfig3 = new InteractPlayViewConfig();
            interactPlayViewConfig3.a(2);
            interactPlayViewConfig3.getC().d(0.7375f);
            interactPlayViewConfig3.b(123);
            interactPlayViewConfig3.c(48);
            interactPlayViewConfig3.getD().a(5);
            interactPlayViewConfig3.getE().a(4);
            interactPlayViewConfig3.getC().b(0.2625f);
            interactPlayViewConfig3.getC().c(1.0f);
            interactPlayViewConfig3.d(0);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(10, interactPlayViewConfig3);
            InteractPlayViewConfig interactPlayViewConfig4 = new InteractPlayViewConfig();
            interactPlayViewConfig4.a(2);
            interactPlayViewConfig4.getC().d(1.0f);
            interactPlayViewConfig4.getD().a(5);
            interactPlayViewConfig4.getE().a(5);
            interactPlayViewConfig4.getC().c(1.0f);
            interactPlayViewConfig4.getC().a(0.0f);
            interactPlayViewConfig4.d(0);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(8, interactPlayViewConfig4);
            InteractPlayViewConfig interactPlayViewConfig5 = new InteractPlayViewConfig();
            interactPlayViewConfig5.a(2);
            interactPlayViewConfig5.getC().d(0.7375f);
            interactPlayViewConfig5.b(123);
            interactPlayViewConfig5.c(48);
            interactPlayViewConfig5.getD().a(5);
            interactPlayViewConfig5.getE().a(4);
            interactPlayViewConfig5.getC().b(0.2625f);
            interactPlayViewConfig5.getC().c(1.0f);
            interactPlayViewConfig5.d(0);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(12, interactPlayViewConfig5);
            InteractPlayViewConfig interactPlayViewConfig6 = new InteractPlayViewConfig();
            interactPlayViewConfig6.a(1);
            interactPlayViewConfig6.getC().c(1.0f);
            interactPlayViewConfig6.b(140);
            interactPlayViewConfig6.getD().a(1);
            interactPlayViewConfig6.getE().a(1);
            interactPlayViewConfig6.getC().b(LiveInitSettingKeys.get_LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(13, interactPlayViewConfig6);
            return hashMap;
        }
    }
}
