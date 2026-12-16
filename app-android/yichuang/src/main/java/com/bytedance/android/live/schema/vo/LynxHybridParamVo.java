package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BE\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010 \u001a\u00020\u0005HÖ\u0001J\b\u0010!\u001a\u00020\u0003H\u0016J\u0019\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001d¨\u0006'"}, d2 = {"Lcom/bytedance/android/live/schema/vo/LynxHybridParamVo;", "Landroid/os/Parcelable;", "fallbackSchema", "", "lynxThreadStrategy", "", "isEnableLynxBg", "", "presetWidth", "abandonCoordinate", "commonHybridParam", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "(Ljava/lang/String;IZIZLcom/bytedance/android/live/schema/vo/BaseHybridParamVo;)V", "getAbandonCoordinate", "()Z", "setAbandonCoordinate", "(Z)V", "getCommonHybridParam", "()Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "setCommonHybridParam", "(Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;)V", "getFallbackSchema", "()Ljava/lang/String;", "setFallbackSchema", "(Ljava/lang/String;)V", "setEnableLynxBg", "getLynxThreadStrategy", "()I", "setLynxThreadStrategy", "(I)V", "getPresetWidth", "setPresetWidth", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.c.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxHybridParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("fallback_url")
    private String fallbackSchema;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("lynx_thread")
    private int lynxThreadStrategy;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("enable_lynx_bg")
    private boolean isEnableLynxBg;

    /* renamed from: d, reason: from toString */
    private int presetWidth;

    @SerializedName("abandon_coordinate")
    private boolean e;
    private BaseHybridParamVo f;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.c.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            l.d(parcel, "in");
            return new LynxHybridParamVo(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(BaseHybridParamVo.CREATOR.createFromParcel(parcel), BaseHybridParamVo.class, "com.byted.broadcast.lite") : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new LynxHybridParamVo[i];
        }
    }

    public LynxHybridParamVo() {
        this(null, 0, false, 0, false, null, 63, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeString(this.fallbackSchema);
        parcel.writeInt(this.lynxThreadStrategy);
        parcel.writeInt(this.isEnableLynxBg ? 1 : 0);
        parcel.writeInt(this.presetWidth);
        parcel.writeInt(this.e ? 1 : 0);
        BaseHybridParamVo baseHybridParamVo = this.f;
        if (baseHybridParamVo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            baseHybridParamVo.writeToParcel(parcel, 0);
        }
    }

    public LynxHybridParamVo(String str, int i, boolean z, int i2, boolean z2, BaseHybridParamVo baseHybridParamVo) {
        this.fallbackSchema = str;
        this.lynxThreadStrategy = i;
        this.isEnableLynxBg = z;
        this.presetWidth = i2;
        this.e = z2;
        this.f = baseHybridParamVo;
    }

    /* renamed from: a, reason: from getter */
    public final String getFallbackSchema() {
        return this.fallbackSchema;
    }

    /* renamed from: b, reason: from getter */
    public final int getLynxThreadStrategy() {
        return this.lynxThreadStrategy;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsEnableLynxBg() {
        return this.isEnableLynxBg;
    }

    public final void a(int i) {
        this.presetWidth = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getPresetWidth() {
        return this.presetWidth;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    public /* synthetic */ LynxHybridParamVo(String str, int i, boolean z, int i2, boolean z2, BaseHybridParamVo baseHybridParamVo, int i3, g gVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) == 0 ? z2 : false, (i3 & 32) != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast((Object) null, BaseHybridParamVo.class, "com.byted.broadcast.lite") : baseHybridParamVo);
    }

    /* renamed from: f, reason: from getter */
    public final BaseHybridParamVo getF() {
        return this.f;
    }

    public String toString() {
        return "LynxHybridParamVo(fallbackSchema=" + this.fallbackSchema + ", lynxThreadStrategy=" + this.lynxThreadStrategy + ", isEnableLynxBg=" + this.isEnableLynxBg + ", presetWidth=" + this.presetWidth + ", commonHybridParam=" + this.f + ')';
    }
}
