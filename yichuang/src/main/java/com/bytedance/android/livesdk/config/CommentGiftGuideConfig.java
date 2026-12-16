package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

/* compiled from: CommentGiftGuideConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR&\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001e\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/config/CommentGiftGuideConfig;", "", "()V", "enableCommentGiftGuide", "", "getEnableCommentGiftGuide", "()Z", "setEnableCommentGiftGuide", "(Z)V", "giftGuideAnimList", "", "", "getGiftGuideAnimList", "()Ljava/util/List;", "setGiftGuideAnimList", "(Ljava/util/List;)V", "giftGuideBgList", "getGiftGuideBgList", "setGiftGuideBgList", "giftPriceRange", "", "getGiftPriceRange", "setGiftPriceRange", "maxDisplayTimePreDay", "getMaxDisplayTimePreDay", "()I", "setMaxDisplayTimePreDay", "(I)V", "maxNoTapTime", "getMaxNoTapTime", "setMaxNoTapTime", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentGiftGuideConfig {

    @SerializedName("enable_comment_gift_guide")
    private boolean a;

    @SerializedName("max_display_time_pre_day")
    private int b = 5;

    @SerializedName("max_no_tap_time")
    private int c = 100;

    @SerializedName("gift_price_range")
    private List<Integer> d = (List) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(kotlin.collections.s.b(new Integer[]{0, 100, 1000}), Collection.class, "com.byted.broadcast.lite")), List.class, "com.byted.broadcast.lite");

    @SerializedName("gift_guide_bg_list")
    private List<String> e = (List) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(kotlin.collections.s.b(new String[]{"https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/comment_gift_guide_bg_level1_new.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/comment_gift_guide_bg_level2_new.png", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/comment_gift_guide_bg_level3_new.png"}), Collection.class, "com.byted.broadcast.lite")), List.class, "com.byted.broadcast.lite");

    @SerializedName("gift_guide_anim_list")
    private List<String> f = (List) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast(kotlin.collections.s.b(new String[]{"", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/comment_gift_guide_low_level_effect.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/comment_gift_guide_high_level_effect.webp"}), Collection.class, "com.byted.broadcast.lite")), List.class, "com.byted.broadcast.lite");

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final int getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public final List<Integer> d() {
        return this.d;
    }

    public final List<String> e() {
        return this.e;
    }

    public final List<String> f() {
        return this.f;
    }
}
