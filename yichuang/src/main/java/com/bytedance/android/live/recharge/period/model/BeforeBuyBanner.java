package com.bytedance.android.live.recharge.period.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PeriodCardResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/recharge/period/model/BeforeBuyBanner;", "", "bgImg", "Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck$FlexImageStruct;", "textImg", "Lcom/bytedance/android/live/base/model/ImageModel;", "(Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck$FlexImageStruct;Lcom/bytedance/android/live/base/model/ImageModel;)V", "getBgImg", "()Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck$FlexImageStruct;", "setBgImg", "(Lcom/bytedance/android/livesdkapi/depend/model/FirstChargeCheck$FlexImageStruct;)V", "getTextImg", "()Lcom/bytedance/android/live/base/model/ImageModel;", "setTextImg", "(Lcom/bytedance/android/live/base/model/ImageModel;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.b.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class BeforeBuyBanner {

    /* renamed from: a, reason: from toString */
    @SerializedName("bg_img")
    private FirstChargeCheck.FlexImageStruct bgImg;

    /* renamed from: b, reason: from toString */
    @SerializedName("text_img")
    private ImageModel textImg;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BeforeBuyBanner() {
        /*
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.period.model.BeforeBuyBanner.<init>():void");
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, BeforeBuyBanner.class)) {
            return false;
        }
        BeforeBuyBanner beforeBuyBanner = (BeforeBuyBanner) ZeusTransformUtils.preCheckCast(other, BeforeBuyBanner.class, "com.byted.broadcast.lite");
        return l.a(this.bgImg, beforeBuyBanner.bgImg) && l.a(this.textImg, beforeBuyBanner.textImg);
    }

    public int hashCode() {
        FirstChargeCheck.FlexImageStruct flexImageStruct = this.bgImg;
        int hashCode = (flexImageStruct != null ? flexImageStruct.hashCode() : 0) * 31;
        ImageModel imageModel = this.textImg;
        return hashCode + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        return "BeforeBuyBanner(bgImg=" + this.bgImg + ", textImg=" + this.textImg + ")";
    }

    public BeforeBuyBanner(FirstChargeCheck.FlexImageStruct flexImageStruct, ImageModel imageModel) {
        this.bgImg = flexImageStruct;
        this.textImg = imageModel;
    }

    public /* synthetic */ BeforeBuyBanner(FirstChargeCheck.FlexImageStruct flexImageStruct, ImageModel imageModel, int i, g gVar) {
        this((i & 1) != 0 ? (FirstChargeCheck.FlexImageStruct) ZeusTransformUtils.preCheckCast((Object) null, FirstChargeCheck.FlexImageStruct.class, "com.byted.broadcast.lite") : flexImageStruct, (i & 2) != 0 ? (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite") : imageModel);
    }

    /* renamed from: b, reason: from getter */
    public final ImageModel getTextImg() {
        return this.textImg;
    }

    public final ImageModel a() {
        FirstChargeCheck.FlexImageStruct flexImageStruct = this.bgImg;
        if (flexImageStruct == null) {
            return null;
        }
        String uri = flexImageStruct != null ? flexImageStruct.getUri() : null;
        FirstChargeCheck.FlexImageStruct flexImageStruct2 = this.bgImg;
        return new ImageModel(uri, flexImageStruct2 != null ? flexImageStruct2.getUrlList() : null);
    }
}
