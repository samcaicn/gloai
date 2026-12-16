package com.bytedance.android.livesdk.gift.guide.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommentGiftGuideModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/gift/guide/model/CommentGiftGuideModel;", "", "()V", "bgAnimRes", "", "getBgAnimRes", "()Ljava/lang/String;", "setBgAnimRes", "(Ljava/lang/String;)V", "bgRes", "getBgRes", "setBgRes", "comment", "getComment", "setComment", "diamond", "", "getDiamond", "()I", "setDiamond", "(I)V", "diamondIcon", "Lcom/bytedance/android/livesdk/gift/platform/business/config/DiamondConfig;", "getDiamondIcon", "()Lcom/bytedance/android/livesdk/gift/platform/business/config/DiamondConfig;", "setDiamondIcon", "(Lcom/bytedance/android/livesdk/gift/platform/business/config/DiamondConfig;)V", "giftId", "", "getGiftId", "()J", "setGiftId", "(J)V", "giftImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "getGiftImage", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setGiftImage", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "show", "", "getShow", "()Z", "setShow", "(Z)V", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.guide.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommentGiftGuideModel {
    private boolean a;
    private String b;
    private String c;
    private ImageModel d;
    private DiamondConfig e;
    private int f;
    private long g;
    private String h = "";

    public final void a(boolean z) {
        this.a = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    public final void a(String str) {
        this.b = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final void b(String str) {
        this.c = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final void a(ImageModel imageModel) {
        this.d = imageModel;
    }

    /* renamed from: d, reason: from getter */
    public final ImageModel getD() {
        return this.d;
    }

    public final void a(DiamondConfig diamondConfig) {
        this.e = diamondConfig;
    }

    /* renamed from: e, reason: from getter */
    public final DiamondConfig getE() {
        return this.e;
    }

    public final void a(int i) {
        this.f = i;
    }

    /* renamed from: f, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public final void a(long j) {
        this.g = j;
    }

    /* renamed from: g, reason: from getter */
    public final long getG() {
        return this.g;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.h = str;
    }

    /* renamed from: h, reason: from getter */
    public final String getH() {
        return this.h;
    }
}
