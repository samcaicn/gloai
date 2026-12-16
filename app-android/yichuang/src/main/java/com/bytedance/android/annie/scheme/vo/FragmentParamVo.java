package com.bytedance.android.annie.scheme.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FragmentParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0016HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/annie/scheme/vo/FragmentParamVo;", "Landroid/os/Parcelable;", "lynxParamVo", "Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "webHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "baseHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "(Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;)V", "getBaseHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "setBaseHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;)V", "getLynxParamVo", "()Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "setLynxParamVo", "(Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;)V", "getWebHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "setWebHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;)V", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.c.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FragmentParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private LynxHybridParamVo f1564a;

    /* renamed from: b, reason: collision with root package name */
    private WebHybridParamVo f1565b;

    /* renamed from: c, reason: collision with root package name */
    private BaseHybridParamVo f1566c;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            l.d(parcel, "in");
            return new FragmentParamVo(parcel.readInt() != 0 ? (LynxHybridParamVo) ZeusTransformUtils.preCheckCast(LynxHybridParamVo.CREATOR.createFromParcel(parcel), LynxHybridParamVo.class, "com.byted.broadcast.lite") : null, parcel.readInt() != 0 ? (WebHybridParamVo) ZeusTransformUtils.preCheckCast(WebHybridParamVo.CREATOR.createFromParcel(parcel), WebHybridParamVo.class, "com.byted.broadcast.lite") : null, parcel.readInt() != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(BaseHybridParamVo.CREATOR.createFromParcel(parcel), BaseHybridParamVo.class, "com.byted.broadcast.lite") : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new FragmentParamVo[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        LynxHybridParamVo lynxHybridParamVo = this.f1564a;
        if (lynxHybridParamVo != null) {
            parcel.writeInt(1);
            lynxHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        WebHybridParamVo webHybridParamVo = this.f1565b;
        if (webHybridParamVo != null) {
            parcel.writeInt(1);
            webHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        BaseHybridParamVo baseHybridParamVo = this.f1566c;
        if (baseHybridParamVo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            baseHybridParamVo.writeToParcel(parcel, 0);
        }
    }

    public FragmentParamVo(LynxHybridParamVo lynxHybridParamVo, WebHybridParamVo webHybridParamVo, BaseHybridParamVo baseHybridParamVo) {
        this.f1564a = lynxHybridParamVo;
        this.f1565b = webHybridParamVo;
        this.f1566c = baseHybridParamVo;
    }

    /* renamed from: a, reason: from getter */
    public final LynxHybridParamVo getF1564a() {
        return this.f1564a;
    }

    /* renamed from: b, reason: from getter */
    public final WebHybridParamVo getF1565b() {
        return this.f1565b;
    }

    /* renamed from: c, reason: from getter */
    public final BaseHybridParamVo getF1566c() {
        return this.f1566c;
    }
}
