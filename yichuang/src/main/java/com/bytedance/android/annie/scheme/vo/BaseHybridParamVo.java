package com.bytedance.android.annie.scheme.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010\u0007\n\u0002\bo\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002¥\u0001Bí\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010!\u001a\u00020\u000b\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u000b\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u0007\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u000b\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u000b\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\b\b\u0002\u00100\u001a\u000201\u0012\b\b\u0002\u00102\u001a\u00020\u0007\u0012\b\b\u0002\u00103\u001a\u00020\u0003\u0012\b\b\u0002\u00104\u001a\u00020\u0003¢\u0006\u0002\u00105J\n\u0010\u009e\u0001\u001a\u00020\u000bHÖ\u0001J\t\u0010\u009f\u0001\u001a\u00020\u0007H\u0016J\u001e\u0010 \u0001\u001a\u00030¡\u00012\b\u0010¢\u0001\u001a\u00030£\u00012\u0007\u0010¤\u0001\u001a\u00020\u000bHÖ\u0001R\u001e\u0010.\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010+\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010B\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001a\u0010!\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00107\"\u0004\bD\u00109R\u001e\u0010)\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010;\"\u0004\bF\u0010=R\u001e\u00102\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001e\u0010-\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010;\"\u0004\bL\u0010=R \u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR\u001e\u0010/\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010;\"\u0004\bP\u0010=R\u001e\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010;\"\u0004\bR\u0010=R\u001e\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010;\"\u0004\bT\u0010=R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010H\"\u0004\bV\u0010JR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010H\"\u0004\bX\u0010JR\u001e\u0010#\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010;\"\u0004\bZ\u0010=R\u001a\u0010\u0019\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010;\"\u0004\b\\\u0010=R\u001e\u0010\u0016\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010;\"\u0004\b^\u0010=R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010;\"\u0004\b`\u0010=R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010;\"\u0004\bb\u0010=R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001e\u0010*\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u00107\"\u0004\bh\u00109R \u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010H\"\u0004\bj\u0010JR\u001a\u0010&\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010H\"\u0004\bl\u0010JR\u001a\u0010\u001a\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010;\"\u0004\bm\u0010=R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010q\u001a\u0004\b\u001e\u0010n\"\u0004\bo\u0010pR\u001a\u0010\u0018\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010;\"\u0004\br\u0010=R\u001a\u00104\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010;\"\u0004\bs\u0010=R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010H\"\u0004\bu\u0010JR\u001c\u0010(\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010H\"\u0004\bw\u0010JR\u001e\u00100\u001a\u0002018\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010;\"\u0004\b}\u0010=R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00107\"\u0004\b\u007f\u00109R \u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010;\"\u0005\b\u0081\u0001\u0010=R\u001c\u0010$\u001a\u00020\u000bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u00107\"\u0005\b\u0083\u0001\u00109R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010H\"\u0005\b\u0085\u0001\u0010JR \u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010;\"\u0005\b\u0087\u0001\u0010=R \u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010;\"\u0005\b\u0089\u0001\u0010=R \u0010,\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010;\"\u0005\b\u008b\u0001\u0010=R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010H\"\u0005\b\u008d\u0001\u0010JR\"\u0010\u001c\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010H\"\u0005\b\u008f\u0001\u0010JR \u0010%\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0090\u0001\u0010;\"\u0005\b\u0091\u0001\u0010=R\"\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010H\"\u0005\b\u0093\u0001\u0010JR \u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010;\"\u0005\b\u0095\u0001\u0010=R\"\u0010'\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010H\"\u0005\b\u0097\u0001\u0010JR\u001c\u00103\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010;\"\u0005\b\u0099\u0001\u0010=R\u001c\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010;\"\u0005\b\u009b\u0001\u0010=R\"\u0010\"\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010H\"\u0005\b\u009d\u0001\u0010J¨\u0006¦\u0001"}, d2 = {"Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "Landroid/os/Parcelable;", "hideStatusBar", "", "hybridType", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo$HybridType;", "monitorPageService", "", "fromLabel", "pullDownClose", "pullDownHeight", "", "pullDownIndicatorNotShow", "indicatorColor", "hidePoster", "showClose", "showBack", "enableShare", "forbidRightBack", "enableFontScale", "backgroundRes", "userWebViewTitle", "hideNavBar", "fromContainer", "isPopUp", "hideMore", "isFullScreen", "transStatusBar", "statusBarColor", "statusBarBgColor", "isOutUrl", "scene", "title", "bundleWebBgColor", "webBgColor", "hideLoading", "requestCode", "supportExchangeTheme", "injectJsonUrl", "url", "originSchema", "closePositionRight", "iconTheme", "autoShowNavBar", "showFloatLive", "disableInputScroll", "androidSoftInputMode", "enablePadAdapter", "padRatio", "", "containerBgColor", "usePIA", "isPullUpPopup", "(ZLcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo$HybridType;Ljava/lang/String;Ljava/lang/String;ZIZLjava/lang/String;ZZZZZLjava/lang/String;Ljava/lang/Integer;ZZLjava/lang/String;ZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIZZZIZFLjava/lang/String;ZZ)V", "getAndroidSoftInputMode", "()I", "setAndroidSoftInputMode", "(I)V", "getAutoShowNavBar", "()Z", "setAutoShowNavBar", "(Z)V", "getBackgroundRes", "()Ljava/lang/Integer;", "setBackgroundRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getBundleWebBgColor", "setBundleWebBgColor", "getClosePositionRight", "setClosePositionRight", "getContainerBgColor", "()Ljava/lang/String;", "setContainerBgColor", "(Ljava/lang/String;)V", "getDisableInputScroll", "setDisableInputScroll", "getEnableFontScale", "setEnableFontScale", "getEnablePadAdapter", "setEnablePadAdapter", "getEnableShare", "setEnableShare", "getForbidRightBack", "setForbidRightBack", "getFromContainer", "setFromContainer", "getFromLabel", "setFromLabel", "getHideLoading", "setHideLoading", "getHideMore", "setHideMore", "getHideNavBar", "setHideNavBar", "getHidePoster", "setHidePoster", "getHideStatusBar", "setHideStatusBar", "getHybridType", "()Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo$HybridType;", "setHybridType", "(Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo$HybridType;)V", "getIconTheme", "setIconTheme", "getIndicatorColor", "setIndicatorColor", "getInjectJsonUrl", "setInjectJsonUrl", "setFullScreen", "()Ljava/lang/Boolean;", "setOutUrl", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setPopUp", "setPullUpPopup", "getMonitorPageService", "setMonitorPageService", "getOriginSchema", "setOriginSchema", "getPadRatio", "()F", "setPadRatio", "(F)V", "getPullDownClose", "setPullDownClose", "getPullDownHeight", "setPullDownHeight", "getPullDownIndicatorNotShow", "setPullDownIndicatorNotShow", "getRequestCode", "setRequestCode", "getScene", "setScene", "getShowBack", "setShowBack", "getShowClose", "setShowClose", "getShowFloatLive", "setShowFloatLive", "getStatusBarBgColor", "setStatusBarBgColor", "getStatusBarColor", "setStatusBarColor", "getSupportExchangeTheme", "setSupportExchangeTheme", "getTitle", "setTitle", "getTransStatusBar", "setTransStatusBar", "getUrl", "setUrl", "getUsePIA", "setUsePIA", "getUserWebViewTitle", "setUserWebViewTitle", "getWebBgColor", "setWebBgColor", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "HybridType", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.c.a, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BaseHybridParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: A, reason: from toString */
    @SerializedName("title")
    private String title;

    /* renamed from: B, reason: from toString */
    private int bundleWebBgColor;

    /* renamed from: C, reason: from toString */
    @SerializedName("web_bg_color")
    private String webBgColor;

    /* renamed from: D, reason: from toString */
    @SerializedName("hide_loading")
    private boolean hideLoading;

    /* renamed from: E, reason: from toString */
    private int requestCode;

    /* renamed from: F, reason: from toString */
    @SerializedName("support_exchange_theme")
    private boolean supportExchangeTheme;

    /* renamed from: G, reason: from toString */
    private String injectJsonUrl;

    /* renamed from: H, reason: from toString */
    @SerializedName("url")
    private String url;

    /* renamed from: I, reason: from toString */
    private String originSchema;

    @SerializedName("close_position_right")
    private boolean J;

    @SerializedName("icon_theme")
    private int K;

    @SerializedName("auto_show_nav_bar")
    private boolean L;

    @SerializedName("show_float_live")
    private boolean M;

    @SerializedName("disable_input_scroll")
    private boolean N;

    @SerializedName("android_soft_input_mode")
    private int O;

    @SerializedName("enable_pad_adapter")
    private boolean P;

    @SerializedName("pad_ratio")
    private float Q;

    @SerializedName("container_bg_color")
    private String R;
    private boolean S;
    private boolean T;

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("hide_status_bar")
    private boolean hideStatusBar;

    /* renamed from: b, reason: collision with root package name and from toString */
    private b hybridType;

    /* renamed from: c, reason: collision with root package name */
    private String f1557c;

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

    @SerializedName("enable_font_scale")
    private String n;
    private Integer o;

    /* renamed from: p, reason: from toString */
    private boolean userWebViewTitle;

    /* renamed from: q, reason: from toString */
    @SerializedName("hide_nav_bar")
    private boolean hideNavBar;

    /* renamed from: r, reason: from toString */
    private String fromContainer;

    /* renamed from: s, reason: from toString */
    private boolean isPopUp;

    /* renamed from: t, reason: from toString */
    private boolean hideMore;

    /* renamed from: u, reason: from toString */
    private boolean isFullScreen;

    @SerializedName("trans_status_bar")
    private boolean v;

    /* renamed from: w, reason: from toString */
    @SerializedName("status_bar_color")
    private String statusBarColor;

    /* renamed from: x, reason: from toString */
    @SerializedName("status_bar_bg_color")
    private String statusBarBgColor;

    /* renamed from: y, reason: from toString */
    private Boolean isOutUrl;

    /* renamed from: z, reason: from toString */
    private String scene;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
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
            String readString4 = parcel.readString();
            Boolean bool = null;
            Integer valueOf = parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null;
            boolean z9 = parcel.readInt() != 0;
            boolean z10 = parcel.readInt() != 0;
            String readString5 = parcel.readString();
            boolean z11 = parcel.readInt() != 0;
            boolean z12 = parcel.readInt() != 0;
            boolean z13 = parcel.readInt() != 0;
            boolean z14 = parcel.readInt() != 0;
            String readString6 = parcel.readString();
            String readString7 = parcel.readString();
            if (parcel.readInt() != 0) {
                bool = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new BaseHybridParamVo(z, bVar, readString, readString2, z2, readInt, z3, readString3, z4, z5, z6, z7, z8, readString4, valueOf, z9, z10, readString5, z11, z12, z13, z14, readString6, readString7, bool, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt() != 0, parcel.readInt(), parcel.readInt() != 0, parcel.readFloat(), parcel.readString(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new BaseHybridParamVo[i];
        }
    }

    /* compiled from: BaseHybridParamVo.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo$HybridType;", "", "(Ljava/lang/String;I)V", "H5", "LYNX", "HOST_H5", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.c.a$b */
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
        this(false, null, null, null, false, 0, false, null, false, false, false, false, false, null, null, false, false, null, false, false, false, false, null, null, null, null, null, 0, null, false, 0, false, null, null, null, false, 0, false, false, false, 0, false, 0.0f, null, false, false, -1, 16383, null);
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
        parcel.writeString(this.f1557c);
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
        parcel.writeString(this.n);
        Integer num = this.o;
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
        parcel.writeInt(this.v ? 1 : 0);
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
        parcel.writeInt(this.J ? 1 : 0);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L ? 1 : 0);
        parcel.writeInt(this.M ? 1 : 0);
        parcel.writeInt(this.N ? 1 : 0);
        parcel.writeInt(this.O);
        parcel.writeInt(this.P ? 1 : 0);
        parcel.writeFloat(this.Q);
        parcel.writeString(this.R);
        parcel.writeInt(this.S ? 1 : 0);
        parcel.writeInt(this.T ? 1 : 0);
    }

    public BaseHybridParamVo(boolean z, b bVar, String str, String str2, boolean z2, int i, boolean z3, String str3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str4, Integer num, boolean z9, boolean z10, String str5, boolean z11, boolean z12, boolean z13, boolean z14, String str6, String str7, Boolean bool, String str8, String str9, int i2, String str10, boolean z15, int i3, boolean z16, String str11, String str12, String str13, boolean z17, int i4, boolean z18, boolean z19, boolean z20, int i5, boolean z21, float f, String str14, boolean z22, boolean z23) {
        l.d(bVar, "hybridType");
        l.d(str11, "injectJsonUrl");
        l.d(str14, "containerBgColor");
        this.hideStatusBar = z;
        this.hybridType = bVar;
        this.f1557c = str;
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
        this.n = str4;
        this.o = num;
        this.userWebViewTitle = z9;
        this.hideNavBar = z10;
        this.fromContainer = str5;
        this.isPopUp = z11;
        this.hideMore = z12;
        this.isFullScreen = z13;
        this.v = z14;
        this.statusBarColor = str6;
        this.statusBarBgColor = str7;
        this.isOutUrl = bool;
        this.scene = str8;
        this.title = str9;
        this.bundleWebBgColor = i2;
        this.webBgColor = str10;
        this.hideLoading = z15;
        this.requestCode = i3;
        this.supportExchangeTheme = z16;
        this.injectJsonUrl = str11;
        this.url = str12;
        this.originSchema = str13;
        this.J = z17;
        this.K = i4;
        this.L = z18;
        this.M = z19;
        this.N = z20;
        this.O = i5;
        this.P = z21;
        this.Q = f;
        this.R = str14;
        this.S = z22;
        this.T = z23;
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
    public /* synthetic */ BaseHybridParamVo(boolean r46, com.bytedance.android.annie.scheme.vo.BaseHybridParamVo.b r47, java.lang.String r48, java.lang.String r49, boolean r50, int r51, boolean r52, java.lang.String r53, boolean r54, boolean r55, boolean r56, boolean r57, boolean r58, java.lang.String r59, java.lang.Integer r60, boolean r61, boolean r62, java.lang.String r63, boolean r64, boolean r65, boolean r66, boolean r67, java.lang.String r68, java.lang.String r69, java.lang.Boolean r70, java.lang.String r71, java.lang.String r72, int r73, java.lang.String r74, boolean r75, int r76, boolean r77, java.lang.String r78, java.lang.String r79, java.lang.String r80, boolean r81, int r82, boolean r83, boolean r84, boolean r85, int r86, boolean r87, float r88, java.lang.String r89, boolean r90, boolean r91, int r92, int r93, kotlin.jvm.internal.g r94) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.scheme.vo.BaseHybridParamVo.<init>(boolean, com.bytedance.android.annie.i.c.a$b, java.lang.String, java.lang.String, boolean, int, boolean, java.lang.String, boolean, boolean, boolean, boolean, boolean, java.lang.String, java.lang.Integer, boolean, boolean, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.String, int, java.lang.String, boolean, int, boolean, java.lang.String, java.lang.String, java.lang.String, boolean, int, boolean, boolean, boolean, int, boolean, float, java.lang.String, boolean, boolean, int, int, kotlin.jvm.internal.g):void");
    }

    public final void a(b bVar) {
        l.d(bVar, "<set-?>");
        this.hybridType = bVar;
    }

    /* renamed from: b, reason: from getter */
    public final b getHybridType() {
        return this.hybridType;
    }

    public final void b(boolean z) {
        this.pullDownClose = z;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getPullDownClose() {
        return this.pullDownClose;
    }

    public final void a(int i) {
        this.pullDownHeight = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getPullDownHeight() {
        return this.pullDownHeight;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getPullDownIndicatorNotShow() {
        return this.pullDownIndicatorNotShow;
    }

    /* renamed from: f, reason: from getter */
    public final String getIndicatorColor() {
        return this.indicatorColor;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getHidePoster() {
        return this.hidePoster;
    }

    public final void c(boolean z) {
        this.showClose = z;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShowClose() {
        return this.showClose;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getShowBack() {
        return this.showBack;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getEnableShare() {
        return this.enableShare;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getForbidRightBack() {
        return this.forbidRightBack;
    }

    /* renamed from: l, reason: from getter */
    public final String getN() {
        return this.n;
    }

    public final void d(boolean z) {
        this.hideNavBar = z;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getHideNavBar() {
        return this.hideNavBar;
    }

    public final void e(boolean z) {
        this.isPopUp = z;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsPopUp() {
        return this.isPopUp;
    }

    public final void f(boolean z) {
        this.isFullScreen = z;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getV() {
        return this.v;
    }

    public final void a(String str) {
        this.statusBarColor = str;
    }

    /* renamed from: q, reason: from getter */
    public final String getStatusBarColor() {
        return this.statusBarColor;
    }

    public final void b(String str) {
        this.statusBarBgColor = str;
    }

    /* renamed from: r, reason: from getter */
    public final String getStatusBarBgColor() {
        return this.statusBarBgColor;
    }

    /* renamed from: s, reason: from getter */
    public final Boolean getIsOutUrl() {
        return this.isOutUrl;
    }

    /* renamed from: t, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    /* renamed from: u, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: v, reason: from getter */
    public final int getBundleWebBgColor() {
        return this.bundleWebBgColor;
    }

    /* renamed from: w, reason: from getter */
    public final String getWebBgColor() {
        return this.webBgColor;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getHideLoading() {
        return this.hideLoading;
    }

    /* renamed from: y, reason: from getter */
    public final boolean getSupportExchangeTheme() {
        return this.supportExchangeTheme;
    }

    public final void c(String str) {
        this.url = str;
    }

    /* renamed from: z, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: A, reason: from getter */
    public final String getOriginSchema() {
        return this.originSchema;
    }

    /* renamed from: B, reason: from getter */
    public final boolean getJ() {
        return this.J;
    }

    public final void g(boolean z) {
        this.J = z;
    }

    /* renamed from: C, reason: from getter */
    public final int getK() {
        return this.K;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getL() {
        return this.L;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getN() {
        return this.N;
    }

    /* renamed from: F, reason: from getter */
    public final int getO() {
        return this.O;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getP() {
        return this.P;
    }

    /* renamed from: H, reason: from getter */
    public final float getQ() {
        return this.Q;
    }

    /* renamed from: I, reason: from getter */
    public final String getR() {
        return this.R;
    }

    /* renamed from: J, reason: from getter */
    public final boolean getS() {
        return this.S;
    }

    /* renamed from: K, reason: from getter */
    public final boolean getT() {
        return this.T;
    }

    public final void h(boolean z) {
        this.T = z;
    }

    public String toString() {
        return "BaseHybridParamVo(hideStatusBar=" + this.hideStatusBar + ", hybridType=" + this.hybridType + ", monitorPageService=" + this.f1557c + ", fromLabel=" + this.fromLabel + ", pullDownClose=" + this.pullDownClose + ", pullDownHeight=" + this.pullDownHeight + ", pullDownIndicatorNotShow=" + this.pullDownIndicatorNotShow + ", indicatorColor=" + this.indicatorColor + ", hidePoster=" + this.hidePoster + ", showClose=" + this.showClose + ",showBack=" + this.showBack + ", enableShare=" + this.enableShare + ", forbidRightBack=" + this.forbidRightBack + ", backgroundRes=" + this.o + ", userWebViewTitle=" + this.userWebViewTitle + ", hideNavBar=" + this.hideNavBar + ", fromContainer=" + this.fromContainer + ", isPopUp=" + this.isPopUp + ", hideMore=" + this.hideMore + ", isFullScreen=" + this.isFullScreen + ", transStatusBar=" + this.v + ", statusBarColor=" + this.statusBarColor + ", statusBarBgColor=" + this.statusBarBgColor + ", isOutUrl=" + this.isOutUrl + ", scene=" + this.scene + ", title=" + this.title + ", bundleWebBgColor=" + this.bundleWebBgColor + ", webBgColor=" + this.webBgColor + ", hideLoading=" + this.hideLoading + ", requestCode=" + this.requestCode + ", supportExchangeTheme=" + this.supportExchangeTheme + ", injectJsonUrl=" + this.injectJsonUrl + ", url=" + this.url + ", originSchema=" + this.originSchema + ')';
    }
}
