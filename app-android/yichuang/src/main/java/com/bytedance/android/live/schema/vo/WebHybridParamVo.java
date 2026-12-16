package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: WebHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 22\u00020\u0001:\u00012Bm\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\b\u0010,\u001a\u00020\tH\u0016J\u0019\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R \u0010\f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001a\"\u0004\b\"\u0010\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010\u0014¨\u00063"}, d2 = {"Lcom/bytedance/android/live/schema/vo/WebHybridParamVo;", "Landroid/os/Parcelable;", "saleShowStatus", "", "noHardwareAccelerated", "", "enableAppCache", "useReceivedTitle", "headStr", "", "loadNoCache", "OfflineEnable", "referer", "useAnnie", "commonHybridParam", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "(IZZZLjava/lang/String;ZZLjava/lang/String;ZLcom/bytedance/android/live/schema/vo/BaseHybridParamVo;)V", "getOfflineEnable", "()Z", "setOfflineEnable", "(Z)V", "getCommonHybridParam", "()Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "getEnableAppCache", "setEnableAppCache", "getHeadStr", "()Ljava/lang/String;", "setHeadStr", "(Ljava/lang/String;)V", "getLoadNoCache", "setLoadNoCache", "getNoHardwareAccelerated", "setNoHardwareAccelerated", "getReferer", "setReferer", "getSaleShowStatus", "()I", "setSaleShowStatus", "(I)V", "getUseAnnie", "setUseAnnie", "getUseReceivedTitle", "setUseReceivedTitle", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Companion", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.c.d, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebHybridParamVo implements Parcelable {

    /* renamed from: b, reason: collision with root package name and from toString */
    private int saleShowStatus;

    /* renamed from: c, reason: collision with root package name and from toString */
    private boolean noHardwareAccelerated;
    private boolean d;

    /* renamed from: e, reason: from toString */
    private boolean useReceivedTitle;

    /* renamed from: f, reason: from toString */
    private String headStr;

    /* renamed from: g, reason: from toString */
    private boolean loadNoCache;

    /* renamed from: h, reason: from toString */
    private boolean OfflineEnable;

    /* renamed from: i, reason: from toString */
    @SerializedName("referer")
    private String referer;
    private boolean j;

    /* renamed from: k, reason: from toString */
    private final BaseHybridParamVo commonHybridParam;

    /* renamed from: a, reason: collision with root package name */
    public static final a f4297a = new a(null);
    public static final Parcelable.Creator CREATOR = new b();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.c.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            l.d(parcel, "in");
            return new WebHybridParamVo(parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(BaseHybridParamVo.CREATOR.createFromParcel(parcel), BaseHybridParamVo.class, "com.byted.broadcast.lite") : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new WebHybridParamVo[i];
        }
    }

    @JvmStatic
    public static final WebHybridParamVo a(BaseHybridParamVo baseHybridParamVo) {
        return f4297a.a(baseHybridParamVo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeInt(this.saleShowStatus);
        parcel.writeInt(this.noHardwareAccelerated ? 1 : 0);
        parcel.writeInt(this.d ? 1 : 0);
        parcel.writeInt(this.useReceivedTitle ? 1 : 0);
        parcel.writeString(this.headStr);
        parcel.writeInt(this.loadNoCache ? 1 : 0);
        parcel.writeInt(this.OfflineEnable ? 1 : 0);
        parcel.writeString(this.referer);
        parcel.writeInt(this.j ? 1 : 0);
        BaseHybridParamVo baseHybridParamVo = this.commonHybridParam;
        if (baseHybridParamVo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            baseHybridParamVo.writeToParcel(parcel, 0);
        }
    }

    public WebHybridParamVo(int i, boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5, String str2, boolean z6, BaseHybridParamVo baseHybridParamVo) {
        this.saleShowStatus = i;
        this.noHardwareAccelerated = z;
        this.d = z2;
        this.useReceivedTitle = z3;
        this.headStr = str;
        this.loadNoCache = z4;
        this.OfflineEnable = z5;
        this.referer = str2;
        this.j = z6;
        this.commonHybridParam = baseHybridParamVo;
    }

    /* renamed from: a, reason: from getter */
    public final int getSaleShowStatus() {
        return this.saleShowStatus;
    }

    public final void a(boolean z) {
        this.noHardwareAccelerated = z;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getNoHardwareAccelerated() {
        return this.noHardwareAccelerated;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getD() {
        return this.d;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getUseReceivedTitle() {
        return this.useReceivedTitle;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeadStr() {
        return this.headStr;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getLoadNoCache() {
        return this.loadNoCache;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getOfflineEnable() {
        return this.OfflineEnable;
    }

    /* renamed from: h, reason: from getter */
    public final String getReferer() {
        return this.referer;
    }

    public /* synthetic */ WebHybridParamVo(int i, boolean z, boolean z2, boolean z3, String str, boolean z4, boolean z5, String str2, boolean z6, BaseHybridParamVo baseHybridParamVo, int i2, g gVar) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? true : z5, (i2 & 128) != 0 ? "" : str2, (i2 & 256) != 0 ? false : z6, baseHybridParamVo);
    }

    public final void b(boolean z) {
        this.j = z;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }

    /* renamed from: j, reason: from getter */
    public final BaseHybridParamVo getCommonHybridParam() {
        return this.commonHybridParam;
    }

    /* compiled from: WebHybridParamVo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/schema/vo/WebHybridParamVo$Companion;", "", "()V", "create", "Lcom/bytedance/android/live/schema/vo/WebHybridParamVo;", "commonHybridParam", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final WebHybridParamVo a(BaseHybridParamVo baseHybridParamVo) {
            return new WebHybridParamVo(-1, false, false, false, "", false, true, null, false, baseHybridParamVo, 384, null);
        }
    }

    public String toString() {
        return "WebHybridParamVo(saleShowStatus=" + this.saleShowStatus + ", noHardwareAccelerated=" + this.noHardwareAccelerated + ", enableAppCache=" + this.d + ", useReceivedTitle=" + this.useReceivedTitle + ", headStr=" + this.headStr + ", loadNoCache=" + this.loadNoCache + ", OfflineEnable=" + this.OfflineEnable + ", referer=" + this.referer + ", commonHybridParam=" + this.commonHybridParam + ')';
    }
}
