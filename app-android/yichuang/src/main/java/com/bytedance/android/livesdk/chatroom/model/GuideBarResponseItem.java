package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GuideBarResponseItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R \u0010\u001b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR \u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010$\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001e\u0010'\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/GuideBarResponseItem;", "", "()V", "buttonText", "", "getButtonText", "()Ljava/lang/String;", "setButtonText", "(Ljava/lang/String;)V", "mainText", "getMainText", "setMainText", "mainTextMap", "Lcom/bytedance/android/livesdk/chatroom/model/AuthGuideDialogTitle;", "getMainTextMap", "()Lcom/bytedance/android/livesdk/chatroom/model/AuthGuideDialogTitle;", "setMainTextMap", "(Lcom/bytedance/android/livesdk/chatroom/model/AuthGuideDialogTitle;)V", "showLimit", "", "getShowLimit", "()I", "setShowLimit", "(I)V", "showSecond", "getShowSecond", "setShowSecond", "subText", "getSubText", "setSubText", "thresholdConfig", "Lcom/bytedance/android/livesdk/chatroom/model/GuideBarThresholdConfig;", "getThresholdConfig", "()Lcom/bytedance/android/livesdk/chatroom/model/GuideBarThresholdConfig;", "setThresholdConfig", "(Lcom/bytedance/android/livesdk/chatroom/model/GuideBarThresholdConfig;)V", "toastText", "getToastText", "setToastText", "type", "getType", "setType", "Companion", "GuideBarType", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.model.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuideBarResponseItem {
    public static final a a = new a(null);

    @SerializedName("type")
    private int b;

    @SerializedName("main_text")
    private String c;

    @SerializedName("sub_text")
    private String d;

    @SerializedName("button_text")
    private String e;

    @SerializedName("show_second")
    private int f = 5;

    @SerializedName("show_limit")
    private int g = 1;

    @SerializedName("toast_text")
    private String h;

    @SerializedName("threshold_config")
    private GuideBarThresholdConfig i;

    @SerializedName("main_text_map")
    private AuthGuideDialogTitle j;

    /* compiled from: GuideBarResponseItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/GuideBarResponseItem$GuideBarType;", "", "type", "", "(Ljava/lang/String;II)V", "getType", "()I", "UnknownGuideBarType", "OauthBarType", "JumpNoticeAfterRejectOauth", "OauthConfidenceBar", "SilentOauthGuideBar", "CouponOauthBar", "CouponSilenceOauthBar5", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.model.t$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        UnknownGuideBarType(0),
        OauthBarType(1),
        JumpNoticeAfterRejectOauth(2),
        OauthConfidenceBar(3),
        SilentOauthGuideBar(4),
        CouponOauthBar(5),
        CouponSilenceOauthBar5(6);

        private final int i;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(int i) {
            this.i = i;
        }

        /* renamed from: getType, reason: from getter */
        public final int getI() {
            return this.i;
        }
    }

    /* renamed from: getType, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: a, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: b, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: d, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* renamed from: e, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* renamed from: f, reason: from getter */
    public final String getH() {
        return this.h;
    }

    public final void a(GuideBarThresholdConfig guideBarThresholdConfig) {
        this.i = guideBarThresholdConfig;
    }

    /* renamed from: g, reason: from getter */
    public final GuideBarThresholdConfig getI() {
        return this.i;
    }

    /* renamed from: h, reason: from getter */
    public final AuthGuideDialogTitle getJ() {
        return this.j;
    }

    /* compiled from: GuideBarResponseItem.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/model/GuideBarResponseItem$Companion;", "", "()V", "OauthBarType", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.model.t$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
