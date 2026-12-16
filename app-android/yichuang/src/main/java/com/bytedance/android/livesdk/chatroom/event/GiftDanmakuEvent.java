package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: GiftDanmakuEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/event/GiftDanmakuEvent;", "", "giftUniqueKey", "", "isSelfSend", "", "giftIcon", "Lcom/bytedance/android/live/base/model/ImageModel;", "giftDescription", "giftBackgroundResId", "", "giftGroupCount", "giftComboCount", "isBigGift", "(Ljava/lang/String;ZLcom/bytedance/android/live/base/model/ImageModel;Ljava/lang/String;IIIZ)V", "debugInfo", "getDebugInfo", "()Ljava/lang/String;", "getGiftBackgroundResId", "()I", "getGiftComboCount", "getGiftDescription", "getGiftGroupCount", "getGiftIcon", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getGiftUniqueKey", "()Z", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.event.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GiftDanmakuEvent {
    private final String a;
    private final String b;
    private final boolean c;
    private final ImageModel d;
    private final String e;
    private final int f;
    private final int g;
    private final int h;
    private final boolean i;

    public GiftDanmakuEvent(String str, boolean z, ImageModel imageModel, String str2, int i, int i2, int i3, boolean z2) {
        kotlin.jvm.internal.l.d(str, "giftUniqueKey");
        kotlin.jvm.internal.l.d(str2, "giftDescription");
        this.b = str;
        this.c = z;
        this.d = imageModel;
        this.e = str2;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = z2;
        this.a = "uniqueKey: " + str + ", desc: " + str2 + ", combo: " + i3 + ", big: " + z2;
    }

    /* renamed from: b, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final ImageModel getD() {
        return this.d;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final int getF() {
        return this.f;
    }

    /* renamed from: g, reason: from getter */
    public final int getG() {
        return this.g;
    }

    /* renamed from: h, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    /* renamed from: a, reason: from getter */
    public final String getA() {
        return this.a;
    }
}
