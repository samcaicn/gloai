package com.bytedance.android.livesdk.gift.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: GiftTip.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/gift/model/GiftTip;", "", "displayText", "Lcom/bytedance/android/livesdkapi/message/Text;", "backgroundColor", "", "perfixImage", "Lcom/bytedance/android/live/base/model/ImageModel;", "(Lcom/bytedance/android/livesdkapi/message/Text;Ljava/lang/String;Lcom/bytedance/android/live/base/model/ImageModel;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "livebase_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.model.i, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* data */ class GiftTip {

    /* renamed from: a, reason: from toString */
    @SerializedName("display_text")
    public Text displayText;

    /* renamed from: b, reason: from toString */
    @SerializedName("background_color")
    public String backgroundColor;

    /* renamed from: c, reason: from toString */
    @SerializedName("prefix_image")
    public ImageModel perfixImage;

    public GiftTip() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, GiftTip.class)) {
            return false;
        }
        GiftTip giftTip = (GiftTip) ZeusTransformUtils.preCheckCast(other, GiftTip.class, "com.byted.broadcast.lite");
        return kotlin.jvm.internal.l.a(this.displayText, giftTip.displayText) && kotlin.jvm.internal.l.a(this.backgroundColor, giftTip.backgroundColor) && kotlin.jvm.internal.l.a(this.perfixImage, giftTip.perfixImage);
    }

    public int hashCode() {
        Text text = this.displayText;
        int hashCode = (text != null ? text.hashCode() : 0) * 31;
        String str = this.backgroundColor;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        ImageModel imageModel = this.perfixImage;
        return hashCode2 + (imageModel != null ? imageModel.hashCode() : 0);
    }

    public String toString() {
        return "GiftTip(displayText=" + this.displayText + ", backgroundColor=" + this.backgroundColor + ", perfixImage=" + this.perfixImage + ")";
    }

    public GiftTip(Text text, String str, ImageModel imageModel) {
        this.displayText = text;
        this.backgroundColor = str;
        this.perfixImage = imageModel;
    }

    public /* synthetic */ GiftTip(Text text, String str, ImageModel imageModel, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (Text) ZeusTransformUtils.preCheckCast((Object) null, Text.class, "com.byted.broadcast.lite") : text, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 4) != 0 ? (ImageModel) ZeusTransformUtils.preCheckCast((Object) null, ImageModel.class, "com.byted.broadcast.lite") : imageModel);
    }
}
