package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;

/* compiled from: AbsClipScreenMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR\"\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0011\u0010\u0006\"\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/ClipScreenParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/base/IParamModel;", "()V", "height", "", "getHeight", "()Ljava/lang/Double;", "setHeight", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "width", "getWidth", "setWidth", "x", "getX", "setX", "y", "getY", "setY", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ClipScreenParamModel {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("x")
    private Double f3013a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("y")
    private Double f3014b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("width")
    private Double f3015c;

    @SerializedName("height")
    private Double d;

    /* renamed from: a, reason: from getter */
    public final Double getF3013a() {
        return this.f3013a;
    }

    /* renamed from: b, reason: from getter */
    public final Double getF3014b() {
        return this.f3014b;
    }

    /* renamed from: c, reason: from getter */
    public final Double getF3015c() {
        return this.f3015c;
    }

    /* renamed from: d, reason: from getter */
    public final Double getD() {
        return this.d;
    }
}
