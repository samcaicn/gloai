package com.bytedance.android.annie.scheme.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CardParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "Landroid/os/Parcelable;", "lynxParamVo", "Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "webHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "pageType", "Lcom/bytedance/android/annie/scheme/vo/PageType;", "(Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;Lcom/bytedance/android/annie/scheme/vo/PageType;)V", "getLynxParamVo", "()Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "setLynxParamVo", "(Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;)V", "getPageType", "()Lcom/bytedance/android/annie/scheme/vo/PageType;", "setPageType", "(Lcom/bytedance/android/annie/scheme/vo/PageType;)V", "getWebHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "setWebHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;)V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CardParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private LynxHybridParamVo f1561a;

    /* renamed from: b, reason: collision with root package name */
    private WebHybridParamVo f1562b;

    /* renamed from: c, reason: collision with root package name */
    private PageType f1563c;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            l.d(parcel, "in");
            return new CardParamVo(parcel.readInt() != 0 ? (LynxHybridParamVo) ZeusTransformUtils.preCheckCast(LynxHybridParamVo.CREATOR.createFromParcel(parcel), LynxHybridParamVo.class, "com.byted.broadcast.lite") : null, parcel.readInt() != 0 ? (WebHybridParamVo) ZeusTransformUtils.preCheckCast(WebHybridParamVo.CREATOR.createFromParcel(parcel), WebHybridParamVo.class, "com.byted.broadcast.lite") : null, (PageType) ZeusTransformUtils.preCheckCast(Enum.valueOf(PageType.class, parcel.readString()), PageType.class, "com.byted.broadcast.lite"));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CardParamVo[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        LynxHybridParamVo lynxHybridParamVo = this.f1561a;
        if (lynxHybridParamVo != null) {
            parcel.writeInt(1);
            lynxHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        WebHybridParamVo webHybridParamVo = this.f1562b;
        if (webHybridParamVo != null) {
            parcel.writeInt(1);
            webHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.f1563c.name());
    }

    public CardParamVo(LynxHybridParamVo lynxHybridParamVo, WebHybridParamVo webHybridParamVo, PageType pageType) {
        l.d(pageType, "pageType");
        this.f1561a = lynxHybridParamVo;
        this.f1562b = webHybridParamVo;
        this.f1563c = pageType;
    }

    /* renamed from: a, reason: from getter */
    public final LynxHybridParamVo getF1561a() {
        return this.f1561a;
    }

    public final void a(WebHybridParamVo webHybridParamVo) {
        this.f1562b = webHybridParamVo;
    }

    /* renamed from: b, reason: from getter */
    public final WebHybridParamVo getF1562b() {
        return this.f1562b;
    }

    /* renamed from: c, reason: from getter */
    public final PageType getF1563c() {
        return this.f1563c;
    }
}
