package com.bytedance.android.annie.scheme.vo;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.FrameMetricsAggregator;
import com.bytedance.android.latch.Latch;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LynxHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fJ\t\u00101\u001a\u00020\u0005HÖ\u0001J\b\u00102\u001a\u00020\u0003H\u0016J\u0019\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0005HÖ\u0001R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\"\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001a\u0010\u000b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010\u0013¨\u00068"}, d2 = {"Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "Landroid/os/Parcelable;", "fallbackSchema", "", "lynxThreadStrategy", "", "loadTaro", "", "presetWidth", "abandonCoordinate", "createViewAsync", "sendDataUseString", "commonHybridParam", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "isSetScreenSize", "(Ljava/lang/String;IZIZZZLcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;Z)V", "getAbandonCoordinate", "()Z", "setAbandonCoordinate", "(Z)V", "getCommonHybridParam", "()Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "setCommonHybridParam", "(Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;)V", "getCreateViewAsync", "setCreateViewAsync", "getFallbackSchema", "()Ljava/lang/String;", "setFallbackSchema", "(Ljava/lang/String;)V", "setSetScreenSize", "latchProcess", "Lcom/bytedance/android/latch/Latch$Process;", "latchProcess$annotations", "()V", "getLatchProcess", "()Lcom/bytedance/android/latch/Latch$Process;", "setLatchProcess", "(Lcom/bytedance/android/latch/Latch$Process;)V", "getLoadTaro", "setLoadTaro", "getLynxThreadStrategy", "()I", "setLynxThreadStrategy", "(I)V", "getPresetWidth", "setPresetWidth", "getSendDataUseString", "setSendDataUseString", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.c.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxHybridParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private transient Latch.d f1567a;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("fallback_url")
    private String fallbackSchema;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("lynx_thread")
    private int lynxThreadStrategy;

    /* renamed from: d, reason: from toString */
    @SerializedName("load_taro")
    private boolean loadTaro;

    /* renamed from: e, reason: from toString */
    @SerializedName("preset_width")
    private int presetWidth;

    /* renamed from: f, reason: from toString */
    @SerializedName("abandon_coordinate")
    private boolean abandonCoordinate;

    /* renamed from: g, reason: from toString */
    private boolean createViewAsync;

    /* renamed from: h, reason: from toString */
    private boolean sendDataUseString;

    /* renamed from: i, reason: from toString */
    private BaseHybridParamVo commonHybridParam;

    /* renamed from: j, reason: from toString */
    @SerializedName("screen_size_adaptation")
    private boolean isSetScreenSize;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            l.d(parcel, "in");
            return new LynxHybridParamVo(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(BaseHybridParamVo.CREATOR.createFromParcel(parcel), BaseHybridParamVo.class, "com.byted.broadcast.lite") : null, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new LynxHybridParamVo[i];
        }
    }

    public LynxHybridParamVo() {
        this(null, 0, false, 0, false, false, false, null, false, FrameMetricsAggregator.EVERY_DURATION, null);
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
        parcel.writeInt(this.loadTaro ? 1 : 0);
        parcel.writeInt(this.presetWidth);
        parcel.writeInt(this.abandonCoordinate ? 1 : 0);
        parcel.writeInt(this.createViewAsync ? 1 : 0);
        parcel.writeInt(this.sendDataUseString ? 1 : 0);
        BaseHybridParamVo baseHybridParamVo = this.commonHybridParam;
        if (baseHybridParamVo != null) {
            parcel.writeInt(1);
            baseHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.isSetScreenSize ? 1 : 0);
    }

    public LynxHybridParamVo(String str, int i, boolean z, int i2, boolean z2, boolean z3, boolean z4, BaseHybridParamVo baseHybridParamVo, boolean z5) {
        this.fallbackSchema = str;
        this.lynxThreadStrategy = i;
        this.loadTaro = z;
        this.presetWidth = i2;
        this.abandonCoordinate = z2;
        this.createViewAsync = z3;
        this.sendDataUseString = z4;
        this.commonHybridParam = baseHybridParamVo;
        this.isSetScreenSize = z5;
    }

    /* renamed from: b, reason: from getter */
    public final String getFallbackSchema() {
        return this.fallbackSchema;
    }

    /* renamed from: c, reason: from getter */
    public final int getLynxThreadStrategy() {
        return this.lynxThreadStrategy;
    }

    public final void a(int i) {
        this.presetWidth = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getPresetWidth() {
        return this.presetWidth;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getAbandonCoordinate() {
        return this.abandonCoordinate;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getCreateViewAsync() {
        return this.createViewAsync;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getSendDataUseString() {
        return this.sendDataUseString;
    }

    public /* synthetic */ LynxHybridParamVo(String str, int i, boolean z, int i2, boolean z2, boolean z3, boolean z4, BaseHybridParamVo baseHybridParamVo, boolean z5, int i3, g gVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? true : z, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast((Object) null, BaseHybridParamVo.class, "com.byted.broadcast.lite") : baseHybridParamVo, (i3 & 256) == 0 ? z5 : false);
    }

    /* renamed from: h, reason: from getter */
    public final BaseHybridParamVo getCommonHybridParam() {
        return this.commonHybridParam;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsSetScreenSize() {
        return this.isSetScreenSize;
    }

    /* renamed from: a, reason: from getter */
    public final Latch.d getF1567a() {
        return this.f1567a;
    }

    public final void a(Latch.d dVar) {
        this.f1567a = (Latch.d) ZeusTransformUtils.wrapperContextForParams(dVar, Latch.d.class, "com.byted.broadcast.lite");
    }

    public String toString() {
        return "LynxHybridParamVo(fallbackSchema=" + this.fallbackSchema + ", lynxThreadStrategy=" + this.lynxThreadStrategy + ", loadTaro=" + this.loadTaro + ", presetWidth=" + this.presetWidth + ", abandonCoordinate=" + this.abandonCoordinate + ", createViewAsync=" + this.createViewAsync + ", sendDataUseString=" + this.sendDataUseString + ", commonHybridParam=" + this.commonHybridParam + ", isSetScreenSize=" + this.isSetScreenSize + ')';
    }
}
