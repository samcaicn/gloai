package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\bo\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u007fBó\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010 \u001a\u00020\u000b\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u000b\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0007\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010(J\t\u0010x\u001a\u00020\u000bHÖ\u0001J\b\u0010y\u001a\u00020\u0007H\u0016J\u0019\u0010z\u001a\u00020{2\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u000bHÖ\u0001R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010 \u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00109\"\u0004\b=\u0010;R\u001e\u0010\"\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00103\"\u0004\b?\u00105R\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00103\"\u0004\bA\u00105R\u001e\u0010\u0015\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00103\"\u0004\bC\u00105R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00103\"\u0004\bE\u00105R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00103\"\u0004\bG\u00105R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR \u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00109\"\u0004\bM\u0010;R\u001a\u0010%\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00109\"\u0004\bO\u0010;R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u00103\"\u0004\bP\u00105R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010T\u001a\u0004\b\u001d\u0010Q\"\u0004\bR\u0010SR\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u00103\"\u0004\bU\u00105R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u00109\"\u0004\bW\u0010;R\u001c\u0010'\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u00109\"\u0004\bY\u0010;R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u00103\"\u0004\b[\u00105R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010/\"\u0004\b]\u00101R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u00103\"\u0004\b_\u00105R\u001a\u0010#\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010/\"\u0004\ba\u00101R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u00109\"\u0004\bc\u0010;R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u00103\"\u0004\be\u00105R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u00103\"\u0004\bg\u00105R \u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u00109\"\u0004\bi\u0010;R \u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u00109\"\u0004\bk\u0010;R\u001e\u0010$\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u00103\"\u0004\bm\u00105R \u0010\u001f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00109\"\u0004\bo\u0010;R\u001e\u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u00103\"\u0004\bq\u00105R \u0010&\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u00109\"\u0004\bs\u0010;R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00103\"\u0004\bu\u00105R \u0010!\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u00109\"\u0004\bw\u0010;¨\u0006\u0080\u0001"}, d2 = {"Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "Landroid/os/Parcelable;", "hideStatusBar", "", "hybridType", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo$HybridType;", "monitorPageService", "", "fromLabel", "pullDownClose", "pullDownHeight", "", "pullDownIndicatorNotShow", "indicatorColor", "hidePoster", "showClose", "showBack", "enableShare", "forbidRightBack", "backgroundRes", "userWebViewTitle", "hideNavBar", "fromContainer", "isPopUp", "hideMore", "isFullScreen", "transStatusBar", "statusBarColor", "statusBarBgColor", "isOutUrl", "scene", "title", "bundleWebBgColor", "webBgColor", "hideLoading", "requestCode", "supportExchangeTheme", "injectJsonUrl", "url", "originSchema", "(ZLcom/bytedance/android/live/schema/vo/BaseHybridParamVo$HybridType;Ljava/lang/String;Ljava/lang/String;ZIZLjava/lang/String;ZZZZZLjava/lang/Integer;ZZLjava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundRes", "()Ljava/lang/Integer;", "setBackgroundRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBundleWebBgColor", "()I", "setBundleWebBgColor", "(I)V", "getEnableShare", "()Z", "setEnableShare", "(Z)V", "getForbidRightBack", "setForbidRightBack", "getFromContainer", "()Ljava/lang/String;", "setFromContainer", "(Ljava/lang/String;)V", "getFromLabel", "setFromLabel", "getHideLoading", "setHideLoading", "getHideMore", "setHideMore", "getHideNavBar", "setHideNavBar", "getHidePoster", "setHidePoster", "getHideStatusBar", "setHideStatusBar", "getHybridType", "()Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo$HybridType;", "setHybridType", "(Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo$HybridType;)V", "getIndicatorColor", "setIndicatorColor", "getInjectJsonUrl", "setInjectJsonUrl", "setFullScreen", "()Ljava/lang/Boolean;", "setOutUrl", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setPopUp", "getMonitorPageService", "setMonitorPageService", "getOriginSchema", "setOriginSchema", "getPullDownClose", "setPullDownClose", "getPullDownHeight", "setPullDownHeight", "getPullDownIndicatorNotShow", "setPullDownIndicatorNotShow", "getRequestCode", "setRequestCode", "getScene", "setScene", "getShowBack", "setShowBack", "getShowClose", "setShowClose", "getStatusBarBgColor", "setStatusBarBgColor", "getStatusBarColor", "setStatusBarColor", "getSupportExchangeTheme", "setSupportExchangeTheme", "getTitle", "setTitle", "getTransStatusBar", "setTransStatusBar", "getUrl", "setUrl", "getUserWebViewTitle", "setUserWebViewTitle", "getWebBgColor", "setWebBgColor", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "HybridType", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.c.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BaseHybridParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: A, reason: from toString */
    private int bundleWebBgColor;

    /* renamed from: B, reason: from toString */
    @SerializedName("web_bg_color")
    private String webBgColor;

    /* renamed from: C, reason: from toString */
    @SerializedName("hide_loading")
    private boolean hideLoading;

    /* renamed from: D, reason: from toString */
    private int requestCode;

    /* renamed from: E, reason: from toString */
    @SerializedName("support_exchange_theme")
    private boolean supportExchangeTheme;

    /* renamed from: F, reason: from toString */
    private String injectJsonUrl;

    /* renamed from: G, reason: from toString */
    @SerializedName("url")
    private String url;

    /* renamed from: H, reason: from toString */
    private String originSchema;

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("hide_status_bar")
    private boolean hideStatusBar;

    /* renamed from: b, reason: collision with root package name and from toString */
    private b hybridType;

    /* renamed from: c, reason: collision with root package name */
    private String f4287c;

    /* renamed from: d, reason: from toString */
    private String fromLabel;

    /* renamed from: e, reason: from toString */
    @SerializedName("pull_down_close")
    private boolean pullDownClose;

    /* renamed from: f, reason: from toString */
    @SerializedName("pull_down_height")
    private int pullDownHeight;

    /* renamed from: g, reason: from toString */
    @SerializedName("pull_down_indicator_not_show")
    private boolean pullDownIndicatorNotShow;

    /* renamed from: h, reason: from toString */
    @SerializedName("pull_down_indicator_color")
    private String indicatorColor;

    /* renamed from: i, reason: from toString */
    @SerializedName("hide_poster")
    private boolean hidePoster;

    /* renamed from: j, reason: from toString */
    @SerializedName("show_close")
    private boolean showClose;

    /* renamed from: k, reason: from toString */
    @SerializedName("show_back")
    private boolean showBack;

    /* renamed from: l, reason: from toString */
    @SerializedName("enable_share")
    private boolean enableShare;

    /* renamed from: m, reason: from toString */
    @SerializedName("forbid_right_back")
    private boolean forbidRightBack;
    private Integer n;

    /* renamed from: o, reason: from toString */
    private boolean userWebViewTitle;

    /* renamed from: p, reason: from toString */
    @SerializedName("hide_nav_bar")
    private boolean hideNavBar;

    /* renamed from: q, reason: from toString */
    private String fromContainer;

    /* renamed from: r, reason: from toString */
    private boolean isPopUp;

    /* renamed from: s, reason: from toString */
    private boolean hideMore;

    /* renamed from: t, reason: from toString */
    private boolean isFullScreen;

    @SerializedName("trans_status_bar")
    private boolean u;

    /* renamed from: v, reason: from toString */
    @SerializedName("status_bar_color")
    private String statusBarColor;

    /* renamed from: w, reason: from toString */
    @SerializedName("status_bar_bg_color")
    private String statusBarBgColor;

    /* renamed from: x, reason: from toString */
    private Boolean isOutUrl;

    /* renamed from: y, reason: from toString */
    private String scene;

    /* renamed from: z, reason: from toString */
    @SerializedName("title")
    private String title;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean bool;
            l.d(parcel, "in");
            boolean z = parcel.readInt() != 0;
            b bVar = (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, parcel.readString()), b.class, "com.byted.broadcast.lite");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            boolean z2 = parcel.readInt() != 0;
            int readInt = parcel.readInt();
            boolean z3 = parcel.readInt() != 0;
            String readString3 = parcel.readString();
            boolean z4 = parcel.readInt() != 0;
            boolean z5 = parcel.readInt() != 0;
            boolean z6 = parcel.readInt() != 0;
            boolean z7 = parcel.readInt() != 0;
            boolean z8 = parcel.readInt() != 0;
            Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            boolean z9 = parcel.readInt() != 0;
            boolean z10 = parcel.readInt() != 0;
            String readString4 = parcel.readString();
            boolean z11 = parcel.readInt() != 0;
            boolean z12 = parcel.readInt() != 0;
            boolean z13 = parcel.readInt() != 0;
            boolean z14 = parcel.readInt() != 0;
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            if (parcel.readInt() != 0) {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            } else {
                bool = null;
            }
            return new BaseHybridParamVo(z, bVar, readString, readString2, z2, readInt, z3, readString3, z4, z5, z6, z7, z8, valueOf, z9, z10, readString4, z11, z12, z13, z14, readString5, readString6, bool, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BaseHybridParamVo[i];
        }
    }

    /* compiled from: BaseHybridParamVo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo$HybridType;", "", "(Ljava/lang/String;I)V", "H5", "LYNX", "HOST_H5", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b {
        H5,
        LYNX,
        HOST_H5;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    public BaseHybridParamVo() {
        this(false, null, null, null, false, 0, false, null, false, false, false, false, false, null, false, false, null, false, false, false, false, null, null, null, null, null, 0, null, false, 0, false, null, null, null, -1, 3, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeInt(this.hideStatusBar ? 1 : 0);
        parcel.writeString(this.hybridType.name());
        parcel.writeString(this.f4287c);
        parcel.writeString(this.fromLabel);
        parcel.writeInt(this.pullDownClose ? 1 : 0);
        parcel.writeInt(this.pullDownHeight);
        parcel.writeInt(this.pullDownIndicatorNotShow ? 1 : 0);
        parcel.writeString(this.indicatorColor);
        parcel.writeInt(this.hidePoster ? 1 : 0);
        parcel.writeInt(this.showClose ? 1 : 0);
        parcel.writeInt(this.showBack ? 1 : 0);
        parcel.writeInt(this.enableShare ? 1 : 0);
        parcel.writeInt(this.forbidRightBack ? 1 : 0);
        Integer num = this.n;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.userWebViewTitle ? 1 : 0);
        parcel.writeInt(this.hideNavBar ? 1 : 0);
        parcel.writeString(this.fromContainer);
        parcel.writeInt(this.isPopUp ? 1 : 0);
        parcel.writeInt(this.hideMore ? 1 : 0);
        parcel.writeInt(this.isFullScreen ? 1 : 0);
        parcel.writeInt(this.u ? 1 : 0);
        parcel.writeString(this.statusBarColor);
        parcel.writeString(this.statusBarBgColor);
        Boolean bool = this.isOutUrl;
        if (bool != null) {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.scene);
        parcel.writeString(this.title);
        parcel.writeInt(this.bundleWebBgColor);
        parcel.writeString(this.webBgColor);
        parcel.writeInt(this.hideLoading ? 1 : 0);
        parcel.writeInt(this.requestCode);
        parcel.writeInt(this.supportExchangeTheme ? 1 : 0);
        parcel.writeString(this.injectJsonUrl);
        parcel.writeString(this.url);
        parcel.writeString(this.originSchema);
    }

    public BaseHybridParamVo(boolean z, b bVar, String str, String str2, boolean z2, int i, boolean z3, String str3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Integer num, boolean z9, boolean z10, String str4, boolean z11, boolean z12, boolean z13, boolean z14, String str5, String str6, Boolean bool, String str7, String str8, int i2, String str9, boolean z15, int i3, boolean z16, String str10, String str11, String str12) {
        l.d(bVar, "hybridType");
        l.d(str10, "injectJsonUrl");
        this.hideStatusBar = z;
        this.hybridType = bVar;
        this.f4287c = str;
        this.fromLabel = str2;
        this.pullDownClose = z2;
        this.pullDownHeight = i;
        this.pullDownIndicatorNotShow = z3;
        this.indicatorColor = str3;
        this.hidePoster = z4;
        this.showClose = z5;
        this.showBack = z6;
        this.enableShare = z7;
        this.forbidRightBack = z8;
        this.n = num;
        this.userWebViewTitle = z9;
        this.hideNavBar = z10;
        this.fromContainer = str4;
        this.isPopUp = z11;
        this.hideMore = z12;
        this.isFullScreen = z13;
        this.u = z14;
        this.statusBarColor = str5;
        this.statusBarBgColor = str6;
        this.isOutUrl = bool;
        this.scene = str7;
        this.title = str8;
        this.bundleWebBgColor = i2;
        this.webBgColor = str9;
        this.hideLoading = z15;
        this.requestCode = i3;
        this.supportExchangeTheme = z16;
        this.injectJsonUrl = str10;
        this.url = str11;
        this.originSchema = str12;
    }

    public final void a(boolean z) {
        this.hideStatusBar = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getHideStatusBar() {
        return this.hideStatusBar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ BaseHybridParamVo(boolean r35, com.bytedance.android.live.schema.vo.BaseHybridParamVo.b r36, java.lang.String r37, java.lang.String r38, boolean r39, int r40, boolean r41, java.lang.String r42, boolean r43, boolean r44, boolean r45, boolean r46, boolean r47, java.lang.Integer r48, boolean r49, boolean r50, java.lang.String r51, boolean r52, boolean r53, boolean r54, boolean r55, java.lang.String r56, java.lang.String r57, java.lang.Boolean r58, java.lang.String r59, java.lang.String r60, int r61, java.lang.String r62, boolean r63, int r64, boolean r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, int r69, int r70, kotlin.jvm.internal.g r71) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.schema.vo.BaseHybridParamVo.<init>(boolean, com.bytedance.android.live.i.c.a$b, java.lang.String, java.lang.String, boolean, int, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.Integer, boolean, boolean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, int, java.lang.String, boolean, int, boolean, java.lang.String, java.lang.String, java.lang.String, int, int, kotlin.jvm.internal.g):void");
    }

    public final void a(b bVar) {
        l.d(bVar, "<set-?>");
        this.hybridType = bVar;
    }

    /* renamed from: b, reason: from getter */
    public final b getHybridType() {
        return this.hybridType;
    }

    public final void a(String str) {
        this.f4287c = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getF4287c() {
        return this.f4287c;
    }

    public final void b(String str) {
        this.fromLabel = str;
    }

    /* renamed from: d, reason: from getter */
    public final String getFromLabel() {
        return this.fromLabel;
    }

    public final void b(boolean z) {
        this.pullDownClose = z;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getPullDownClose() {
        return this.pullDownClose;
    }

    public final void a(int i) {
        this.pullDownHeight = i;
    }

    /* renamed from: f, reason: from getter */
    public final int getPullDownHeight() {
        return this.pullDownHeight;
    }

    public final void c(boolean z) {
        this.pullDownIndicatorNotShow = z;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getPullDownIndicatorNotShow() {
        return this.pullDownIndicatorNotShow;
    }

    public final void c(String str) {
        this.indicatorColor = str;
    }

    /* renamed from: h, reason: from getter */
    public final String getIndicatorColor() {
        return this.indicatorColor;
    }

    public final void d(boolean z) {
        this.hidePoster = z;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getHidePoster() {
        return this.hidePoster;
    }

    public final void e(boolean z) {
        this.showClose = z;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getShowClose() {
        return this.showClose;
    }

    public final void f(boolean z) {
        this.showBack = z;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getShowBack() {
        return this.showBack;
    }

    public final void g(boolean z) {
        this.enableShare = z;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getEnableShare() {
        return this.enableShare;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getForbidRightBack() {
        return this.forbidRightBack;
    }

    public final void a(Integer num) {
        this.n = num;
    }

    /* renamed from: n, reason: from getter */
    public final Integer getN() {
        return this.n;
    }

    public final void h(boolean z) {
        this.userWebViewTitle = z;
    }

    public final void i(boolean z) {
        this.hideNavBar = z;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getHideNavBar() {
        return this.hideNavBar;
    }

    public final void d(String str) {
        this.fromContainer = str;
    }

    public final void j(boolean z) {
        this.isPopUp = z;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsPopUp() {
        return this.isPopUp;
    }

    public final void k(boolean z) {
        this.isFullScreen = z;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getU() {
        return this.u;
    }

    public final void e(String str) {
        this.statusBarColor = str;
    }

    /* renamed from: s, reason: from getter */
    public final String getStatusBarColor() {
        return this.statusBarColor;
    }

    public final void f(String str) {
        this.statusBarBgColor = str;
    }

    /* renamed from: t, reason: from getter */
    public final String getStatusBarBgColor() {
        return this.statusBarBgColor;
    }

    /* renamed from: u, reason: from getter */
    public final Boolean getIsOutUrl() {
        return this.isOutUrl;
    }

    /* renamed from: v, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    /* renamed from: w, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final void b(int i) {
        this.bundleWebBgColor = i;
    }

    /* renamed from: x, reason: from getter */
    public final int getBundleWebBgColor() {
        return this.bundleWebBgColor;
    }

    public final void g(String str) {
        this.webBgColor = str;
    }

    /* renamed from: y, reason: from getter */
    public final String getWebBgColor() {
        return this.webBgColor;
    }

    public final void l(boolean z) {
        this.hideLoading = z;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getHideLoading() {
        return this.hideLoading;
    }

    /* renamed from: A, reason: from getter */
    public final boolean getSupportExchangeTheme() {
        return this.supportExchangeTheme;
    }

    /* renamed from: B, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final void h(String str) {
        this.url = str;
    }

    /* renamed from: C, reason: from getter */
    public final String getOriginSchema() {
        return this.originSchema;
    }

    public final void i(String str) {
        this.originSchema = str;
    }

    public String toString() {
        return "BaseHybridParamVo(hideStatusBar=" + this.hideStatusBar + ", hybridType=" + this.hybridType + ", monitorPageService=" + this.f4287c + ", fromLabel=" + this.fromLabel + ", pullDownClose=" + this.pullDownClose + ", pullDownHeight=" + this.pullDownHeight + ", pullDownIndicatorNotShow=" + this.pullDownIndicatorNotShow + ", indicatorColor=" + this.indicatorColor + ", hidePoster=" + this.hidePoster + ", showClose=" + this.showClose + ",showBack=" + this.showBack + ", enableShare=" + this.enableShare + ", forbidRightBack=" + this.forbidRightBack + ", backgroundRes=" + this.n + ", userWebViewTitle=" + this.userWebViewTitle + ", hideNavBar=" + this.hideNavBar + ", fromContainer=" + this.fromContainer + ", isPopUp=" + this.isPopUp + ", hideMore=" + this.hideMore + ", isFullScreen=" + this.isFullScreen + ", transStatusBar=" + this.u + ", statusBarColor=" + this.statusBarColor + ", statusBarBgColor=" + this.statusBarBgColor + ", isOutUrl=" + this.isOutUrl + ", scene=" + this.scene + ", title=" + this.title + ", bundleWebBgColor=" + this.bundleWebBgColor + ", webBgColor=" + this.webBgColor + ", hideLoading=" + this.hideLoading + ", requestCode=" + this.requestCode + ", supportExchangeTheme=" + this.supportExchangeTheme + ", injectJsonUrl=" + this.injectJsonUrl + ", url=" + this.url + ", originSchema=" + this.originSchema + ')';
    }
}
