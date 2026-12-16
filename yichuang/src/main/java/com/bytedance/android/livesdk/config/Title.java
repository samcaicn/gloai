package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: OneKeyAuthDialogTitleConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0002\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/config/Title;", "", "follow", "", "atTA", "report", "coupon", "redPackage", "ecomRedPacket", "jewelleryBox", "comment", "gift", "heart", "rankListFollow", "danmuku", "liveListCard", "livePopupCard", "audienceRanklist", "recharge", "other", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAtTA", "()Ljava/lang/String;", "getAudienceRanklist", "getComment", "getCoupon", "getDanmuku", "getEcomRedPacket", "getFollow", "getGift", "getHeart", "getJewelleryBox", "getLiveListCard", "getLivePopupCard", "getOther", "getRankListFollow", "getRecharge", "getRedPackage", "getReport", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.bi, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class Title {

    @SerializedName("follow")
    private final String a;

    @SerializedName("atTA")
    private final String b;

    @SerializedName("report")
    private final String c;

    @SerializedName("coupon")
    private final String d;

    @SerializedName("red_package")
    private final String e;

    @SerializedName("ecomRedPacket")
    private final String f;

    @SerializedName("jewelleryBox")
    private final String g;

    @SerializedName("comment")
    private final String h;

    @SerializedName("gift")
    private final String i;

    @SerializedName("heart")
    private final String j;

    @SerializedName("rankListFollow")
    private final String k;

    @SerializedName("danmuku")
    private final String l;

    @SerializedName("live_list_card")
    private final String m;

    @SerializedName("live_popup_card")
    private final String n;

    @SerializedName("audienceRanklist")
    private final String o;

    @SerializedName("recharge")
    private final String p;

    @SerializedName("other")
    private final String q;

    public Title() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public Title(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17) {
        kotlin.jvm.internal.l.d(str, "follow");
        kotlin.jvm.internal.l.d(str2, "atTA");
        kotlin.jvm.internal.l.d(str3, "report");
        kotlin.jvm.internal.l.d(str4, "coupon");
        kotlin.jvm.internal.l.d(str5, "redPackage");
        kotlin.jvm.internal.l.d(str6, "ecomRedPacket");
        kotlin.jvm.internal.l.d(str7, "jewelleryBox");
        kotlin.jvm.internal.l.d(str8, "comment");
        kotlin.jvm.internal.l.d(str9, "gift");
        kotlin.jvm.internal.l.d(str10, "heart");
        kotlin.jvm.internal.l.d(str11, "rankListFollow");
        kotlin.jvm.internal.l.d(str12, "danmuku");
        kotlin.jvm.internal.l.d(str13, "liveListCard");
        kotlin.jvm.internal.l.d(str14, "livePopupCard");
        kotlin.jvm.internal.l.d(str15, "audienceRanklist");
        kotlin.jvm.internal.l.d(str16, "recharge");
        kotlin.jvm.internal.l.d(str17, "other");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
        this.o = str15;
        this.p = str16;
        this.q = str17;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final String getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final String getG() {
        return this.g;
    }

    /* renamed from: h, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final String getI() {
        return this.i;
    }

    /* renamed from: j, reason: from getter */
    public final String getJ() {
        return this.j;
    }

    /* renamed from: k, reason: from getter */
    public final String getK() {
        return this.k;
    }

    /* renamed from: l, reason: from getter */
    public final String getN() {
        return this.n;
    }

    /* renamed from: m, reason: from getter */
    public final String getO() {
        return this.o;
    }

    /* renamed from: n, reason: from getter */
    public final String getP() {
        return this.p;
    }

    public /* synthetic */ Title(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "关联抖音后开启互动" : str, (i & 2) != 0 ? "关联抖音后解锁更多功能体验" : str2, (i & 4) != 0 ? "关联抖音后解锁更多功能体验" : str3, (i & 8) != 0 ? "关联抖音领优惠券" : str4, (i & 16) != 0 ? "关联抖音后开启互动" : str5, (i & 32) != 0 ? "关联抖音后开启互动" : str6, (i & 64) != 0 ? "关联抖音后开启互动" : str7, (i & 128) != 0 ? "关联抖音后开启互动" : str8, (i & 256) != 0 ? "关联抖音后开启互动" : str9, (i & 512) != 0 ? "关联抖音后开启互动" : str10, (i & 1024) != 0 ? "关联抖音后开启互动" : str11, (i & 2048) == 0 ? str12 : "关联抖音后开启互动", (i & 4096) != 0 ? "关联抖音后开始购物" : str13, (i & 8192) == 0 ? str14 : "关联抖音后开始购物", (i & 16384) != 0 ? "关联抖音后解锁更多功能体验" : str15, (i & 32768) != 0 ? "关联抖音后解锁更多功能体验" : str16, (i & 65536) != 0 ? "关联抖音后解锁更多功能体验" : str17);
    }

    /* renamed from: o, reason: from getter */
    public final String getQ() {
        return this.q;
    }
}
