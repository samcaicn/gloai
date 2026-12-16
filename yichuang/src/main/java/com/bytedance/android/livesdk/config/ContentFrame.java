package com.bytedance.android.livesdk.config;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: ContentFrame.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001e\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/config/ContentFrame;", "", "()V", "h", "", "getH", "()F", "setH", "(F)V", "w", "getW", "setW", "x", "getX", "setX", "y", "getY", "setY", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.config.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ContentFrame {

    @SerializedName("x")
    private float a;

    @SerializedName("y")
    private float b;

    @SerializedName("w")
    private float c;

    @SerializedName("h")
    private float d;

    /* renamed from: a, reason: from getter */
    public final float getA() {
        return this.a;
    }

    public final void a(float f) {
        this.a = f;
    }

    /* renamed from: b, reason: from getter */
    public final float getB() {
        return this.b;
    }

    public final void b(float f) {
        this.b = f;
    }

    /* renamed from: c, reason: from getter */
    public final float getC() {
        return this.c;
    }

    public final void c(float f) {
        this.c = f;
    }

    /* renamed from: d, reason: from getter */
    public final float getD() {
        return this.d;
    }

    public final void d(float f) {
        this.d = f;
    }
}
