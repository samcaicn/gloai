package com.bytedance.android.live.schema.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: PopupHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bf\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bµ\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010$\u001a\u00020\u0012\u0012\b\b\u0002\u0010%\u001a\u00020\u0012\u0012\b\b\u0002\u0010&\u001a\u00020\u0012\u0012\b\b\u0002\u0010'\u001a\u00020(\u0012\b\b\u0002\u0010)\u001a\u00020\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\u0012\u0012\b\b\u0002\u0010+\u001a\u00020\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010-\u0012\b\u0010.\u001a\u0004\u0018\u00010/\u0012\b\b\u0002\u00100\u001a\u00020\u0012\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u00102J\n\u0010\u0093\u0001\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0094\u0001\u001a\u00020 H\u0016J\u001e\u0010\u0095\u0001\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u0003HÖ\u0001R\u001a\u0010&\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00100\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00104\"\u0004\b8\u00106R\u001e\u0010\u0018\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00104\"\u0004\b:\u00106R\u001a\u0010*\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00104\"\u0004\b<\u00106R\u001a\u0010)\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010.\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u001e\u0010\u001c\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00104\"\u0004\bF\u00106R\u001c\u0010\"\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010>\"\u0004\bL\u0010@R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010>\"\u0004\bN\u0010@R\u001e\u0010\u0019\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010>\"\u0004\bP\u0010@R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010>\"\u0004\bR\u0010@R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010>\"\u0004\bT\u0010@R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010>\"\u0004\bV\u0010@R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010>\"\u0004\bX\u0010@R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bY\u0010>\"\u0004\bZ\u0010@R\u001e\u0010\u0015\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u00104\"\u0004\b\\\u00106R\u001e\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u00104\"\u0004\b^\u00106R\u001e\u0010\u0014\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u00104\"\u0004\b`\u00106R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010>\"\u0004\bf\u0010@R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001e\u0010$\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u00104\"\u0004\bl\u00106R\u001c\u0010#\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010H\"\u0004\bn\u0010JR\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010>\"\u0004\bp\u0010@R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010>\"\u0004\br\u0010@R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010>\"\u0004\bt\u0010@R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010>\"\u0004\bv\u0010@R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010>\"\u0004\bx\u0010@R\u001e\u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010>\"\u0004\bz\u0010@R\u001c\u00101\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010H\"\u0004\b|\u0010JR\u001e\u0010\u0016\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u00104\"\u0004\b~\u00106R\u001b\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u00104\"\u0005\b\u0080\u0001\u00106R \u0010+\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010>\"\u0005\b\u0082\u0001\u0010@R \u0010\u001e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010>\"\u0005\b\u0084\u0001\u0010@R \u0010\u001d\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010>\"\u0005\b\u0086\u0001\u0010@R\"\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010H\"\u0005\b\u0088\u0001\u0010JR\u001e\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010H\"\u0005\b\u008a\u0001\u0010JR \u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u00104\"\u0005\b\u008c\u0001\u00106R \u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010>\"\u0005\b\u008e\u0001\u0010@R \u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010>\"\u0005\b\u0090\u0001\u0010@R\u001c\u0010%\u001a\u00020\u0012X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u00104\"\u0005\b\u0092\u0001\u00106¨\u0006\u009a\u0001"}, d2 = {"Lcom/bytedance/android/live/schema/vo/PopupHybridParamVo;", "Landroid/os/Parcelable;", "width", "", "height", "horizontalWidth", "horizontalHeight", "horizontalHeightPercent", "horizontalWidthPercent", "margin", "radius", "horizontalRadius", "radiusTopLeft", "radiusTopRight", "radiusBottomRight", "radiusBottomLeft", "gravity", "useBottomClose", "", "landScapeCustomHeight", "landScapeCustomWidth", "landScapeCustomGravity", "showDim", "showDimForce", "canceledOnTouchOutside", "heightPercent", "widthPercent", "rateHeight", "enablePullUp", "upOffsetHeight", "upHeightPercent", "upStatusBarColor", "", "upStatusBarBgColor", "extraData", "popUpType", "needAnimation", "windowFloating", "abandonCoordinate", "maskAlpha", "", "closeType", "closeIconPositionRight", "upCloseIconPosition", "lynxHybridParamVo", "Lcom/bytedance/android/live/schema/vo/LynxHybridParamVo;", "commonHybridParam", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "autoShowNavBar", "showAnimationType", "(IIIIIIIIIIIIIIZZZZZZZIIIZIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZFIZILcom/bytedance/android/live/schema/vo/LynxHybridParamVo;Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;ZLjava/lang/String;)V", "getAbandonCoordinate", "()Z", "setAbandonCoordinate", "(Z)V", "getAutoShowNavBar", "setAutoShowNavBar", "getCanceledOnTouchOutside", "setCanceledOnTouchOutside", "getCloseIconPositionRight", "setCloseIconPositionRight", "getCloseType", "()I", "setCloseType", "(I)V", "getCommonHybridParam", "()Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "setCommonHybridParam", "(Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;)V", "getEnablePullUp", "setEnablePullUp", "getExtraData", "()Ljava/lang/String;", "setExtraData", "(Ljava/lang/String;)V", "getGravity", "setGravity", "getHeight", "setHeight", "getHeightPercent", "setHeightPercent", "getHorizontalHeight", "setHorizontalHeight", "getHorizontalHeightPercent", "setHorizontalHeightPercent", "getHorizontalRadius", "setHorizontalRadius", "getHorizontalWidth", "setHorizontalWidth", "getHorizontalWidthPercent", "setHorizontalWidthPercent", "getLandScapeCustomGravity", "setLandScapeCustomGravity", "getLandScapeCustomHeight", "setLandScapeCustomHeight", "getLandScapeCustomWidth", "setLandScapeCustomWidth", "getLynxHybridParamVo", "()Lcom/bytedance/android/live/schema/vo/LynxHybridParamVo;", "setLynxHybridParamVo", "(Lcom/bytedance/android/live/schema/vo/LynxHybridParamVo;)V", "getMargin", "setMargin", "getMaskAlpha", "()F", "setMaskAlpha", "(F)V", "getNeedAnimation", "setNeedAnimation", "getPopUpType", "setPopUpType", "getRadius", "setRadius", "getRadiusBottomLeft", "setRadiusBottomLeft", "getRadiusBottomRight", "setRadiusBottomRight", "getRadiusTopLeft", "setRadiusTopLeft", "getRadiusTopRight", "setRadiusTopRight", "getRateHeight", "setRateHeight", "getShowAnimationType", "setShowAnimationType", "getShowDim", "setShowDim", "getShowDimForce", "setShowDimForce", "getUpCloseIconPosition", "setUpCloseIconPosition", "getUpHeightPercent", "setUpHeightPercent", "getUpOffsetHeight", "setUpOffsetHeight", "getUpStatusBarBgColor", "setUpStatusBarBgColor", "getUpStatusBarColor", "setUpStatusBarColor", "getUseBottomClose", "setUseBottomClose", "getWidth", "setWidth", "getWidthPercent", "setWidthPercent", "getWindowFloating", "setWindowFloating", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.c.c, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PopupHybridParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    @SerializedName("up_height_percent")
    private int A;

    /* renamed from: B, reason: from toString */
    private String upStatusBarColor;

    /* renamed from: C, reason: from toString */
    @SerializedName("up_status_bar_bg_color")
    private String upStatusBarBgColor;

    /* renamed from: D, reason: from toString */
    private String extraData;
    private String E;

    /* renamed from: F, reason: from toString */
    @SerializedName("open_animate")
    private boolean needAnimation;

    /* renamed from: G, reason: from toString */
    private boolean windowFloating;

    /* renamed from: H, reason: from toString */
    private boolean abandonCoordinate;

    /* renamed from: I, reason: from toString */
    @SerializedName("mask_alpha")
    private float maskAlpha;

    /* renamed from: J, reason: from toString */
    private int closeType;

    /* renamed from: K, reason: from toString */
    private boolean closeIconPositionRight;

    /* renamed from: L, reason: from toString */
    @SerializedName("close_icon_position")
    private int upCloseIconPosition;

    /* renamed from: M, reason: from toString */
    private LynxHybridParamVo lynxHybridParamVo;

    /* renamed from: N, reason: from toString */
    private BaseHybridParamVo commonHybridParam;

    /* renamed from: O, reason: from toString */
    private boolean autoShowNavBar;
    private String P;

    /* renamed from: a, reason: collision with root package name and from toString */
    @SerializedName("width")
    private int width;

    /* renamed from: b, reason: collision with root package name and from toString */
    @SerializedName("height")
    private int height;

    /* renamed from: c, reason: collision with root package name and from toString */
    @SerializedName("horizontal_width")
    private int horizontalWidth;

    /* renamed from: d, reason: from toString */
    @SerializedName("horizontal_height")
    private int horizontalHeight;

    @SerializedName("horizontal_height_percent")
    private int e;

    /* renamed from: f, reason: from toString */
    @SerializedName("horizontal_width_percent")
    private int horizontalWidthPercent;

    /* renamed from: g, reason: from toString */
    @SerializedName("margin")
    private int margin;

    /* renamed from: h, reason: from toString */
    @SerializedName("radius")
    private int radius;

    @SerializedName("horizontal_radius")
    private int i;

    /* renamed from: j, reason: from toString */
    @SerializedName("radius_top_left")
    private int radiusTopLeft;

    /* renamed from: k, reason: from toString */
    @SerializedName("radius_top_right")
    private int radiusTopRight;

    /* renamed from: l, reason: from toString */
    @SerializedName("radius_bottom_right")
    private int radiusBottomRight;

    /* renamed from: m, reason: from toString */
    @SerializedName("radius_bottom_left")
    private int radiusBottomLeft;

    /* renamed from: n, reason: from toString */
    @SerializedName("gravity")
    private int gravity;

    /* renamed from: o, reason: from toString */
    @SerializedName("use_bottom_close")
    private boolean useBottomClose;

    /* renamed from: p, reason: from toString */
    @SerializedName("landscape_custom_height")
    private boolean landScapeCustomHeight;

    /* renamed from: q, reason: from toString */
    @SerializedName("landScape_custom_width")
    private boolean landScapeCustomWidth;

    /* renamed from: r, reason: from toString */
    @SerializedName("landScape_custom_gravity")
    private boolean landScapeCustomGravity;

    /* renamed from: s, reason: from toString */
    @SerializedName("show_dim")
    private boolean showDim;

    /* renamed from: t, reason: from toString */
    private boolean showDimForce;

    /* renamed from: u, reason: from toString */
    @SerializedName("mask_click_disable")
    private boolean canceledOnTouchOutside;

    /* renamed from: v, reason: from toString */
    @SerializedName("height_percent")
    private int heightPercent;

    /* renamed from: w, reason: from toString */
    @SerializedName("width_percent")
    private int widthPercent;

    /* renamed from: x, reason: from toString */
    @SerializedName("rate_height")
    private int rateHeight;

    /* renamed from: y, reason: from toString */
    @SerializedName("up_full_screen")
    private boolean enablePullUp;

    /* renamed from: z, reason: from toString */
    @SerializedName("up_offset_height")
    private int upOffsetHeight;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.i.c.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            int i;
            LynxHybridParamVo lynxHybridParamVo;
            l.d(parcel, "in");
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            int readInt5 = parcel.readInt();
            int readInt6 = parcel.readInt();
            int readInt7 = parcel.readInt();
            int readInt8 = parcel.readInt();
            int readInt9 = parcel.readInt();
            int readInt10 = parcel.readInt();
            int readInt11 = parcel.readInt();
            int readInt12 = parcel.readInt();
            int readInt13 = parcel.readInt();
            int readInt14 = parcel.readInt();
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0;
            boolean z4 = parcel.readInt() != 0;
            boolean z5 = parcel.readInt() != 0;
            boolean z6 = parcel.readInt() != 0;
            boolean z7 = parcel.readInt() != 0;
            int readInt15 = parcel.readInt();
            int readInt16 = parcel.readInt();
            int readInt17 = parcel.readInt();
            boolean z8 = parcel.readInt() != 0;
            int readInt18 = parcel.readInt();
            int readInt19 = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            boolean z9 = parcel.readInt() != 0;
            boolean z10 = parcel.readInt() != 0;
            boolean z11 = parcel.readInt() != 0;
            float readFloat = parcel.readFloat();
            int readInt20 = parcel.readInt();
            boolean z12 = parcel.readInt() != 0;
            int readInt21 = parcel.readInt();
            if (parcel.readInt() != 0) {
                i = readInt12;
                lynxHybridParamVo = (LynxHybridParamVo) ZeusTransformUtils.preCheckCast(LynxHybridParamVo.CREATOR.createFromParcel(parcel), LynxHybridParamVo.class, "com.byted.broadcast.lite");
            } else {
                i = readInt12;
                lynxHybridParamVo = null;
            }
            return new PopupHybridParamVo(readInt, readInt2, readInt3, readInt4, readInt5, readInt6, readInt7, readInt8, readInt9, readInt10, readInt11, i, readInt13, readInt14, z, z2, z3, z4, z5, z6, z7, readInt15, readInt16, readInt17, z8, readInt18, readInt19, readString, readString2, readString3, readString4, z9, z10, z11, readFloat, readInt20, z12, readInt21, lynxHybridParamVo, parcel.readInt() != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(BaseHybridParamVo.CREATOR.createFromParcel(parcel), BaseHybridParamVo.class, "com.byted.broadcast.lite") : null, parcel.readInt() != 0, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new PopupHybridParamVo[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeInt(this.horizontalWidth);
        parcel.writeInt(this.horizontalHeight);
        parcel.writeInt(this.e);
        parcel.writeInt(this.horizontalWidthPercent);
        parcel.writeInt(this.margin);
        parcel.writeInt(this.radius);
        parcel.writeInt(this.i);
        parcel.writeInt(this.radiusTopLeft);
        parcel.writeInt(this.radiusTopRight);
        parcel.writeInt(this.radiusBottomRight);
        parcel.writeInt(this.radiusBottomLeft);
        parcel.writeInt(this.gravity);
        parcel.writeInt(this.useBottomClose ? 1 : 0);
        parcel.writeInt(this.landScapeCustomHeight ? 1 : 0);
        parcel.writeInt(this.landScapeCustomWidth ? 1 : 0);
        parcel.writeInt(this.landScapeCustomGravity ? 1 : 0);
        parcel.writeInt(this.showDim ? 1 : 0);
        parcel.writeInt(this.showDimForce ? 1 : 0);
        parcel.writeInt(this.canceledOnTouchOutside ? 1 : 0);
        parcel.writeInt(this.heightPercent);
        parcel.writeInt(this.widthPercent);
        parcel.writeInt(this.rateHeight);
        parcel.writeInt(this.enablePullUp ? 1 : 0);
        parcel.writeInt(this.upOffsetHeight);
        parcel.writeInt(this.A);
        parcel.writeString(this.upStatusBarColor);
        parcel.writeString(this.upStatusBarBgColor);
        parcel.writeString(this.extraData);
        parcel.writeString(this.E);
        parcel.writeInt(this.needAnimation ? 1 : 0);
        parcel.writeInt(this.windowFloating ? 1 : 0);
        parcel.writeInt(this.abandonCoordinate ? 1 : 0);
        parcel.writeFloat(this.maskAlpha);
        parcel.writeInt(this.closeType);
        parcel.writeInt(this.closeIconPositionRight ? 1 : 0);
        parcel.writeInt(this.upCloseIconPosition);
        LynxHybridParamVo lynxHybridParamVo = this.lynxHybridParamVo;
        if (lynxHybridParamVo != null) {
            parcel.writeInt(1);
            lynxHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        BaseHybridParamVo baseHybridParamVo = this.commonHybridParam;
        if (baseHybridParamVo != null) {
            parcel.writeInt(1);
            baseHybridParamVo.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.autoShowNavBar ? 1 : 0);
        parcel.writeString(this.P);
    }

    public PopupHybridParamVo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i15, int i16, int i17, boolean z8, int i18, int i19, String str, String str2, String str3, String str4, boolean z9, boolean z10, boolean z11, float f, int i20, boolean z12, int i21, LynxHybridParamVo lynxHybridParamVo, BaseHybridParamVo baseHybridParamVo, boolean z13, String str5) {
        this.width = i;
        this.height = i2;
        this.horizontalWidth = i3;
        this.horizontalHeight = i4;
        this.e = i5;
        this.horizontalWidthPercent = i6;
        this.margin = i7;
        this.radius = i8;
        this.i = i9;
        this.radiusTopLeft = i10;
        this.radiusTopRight = i11;
        this.radiusBottomRight = i12;
        this.radiusBottomLeft = i13;
        this.gravity = i14;
        this.useBottomClose = z;
        this.landScapeCustomHeight = z2;
        this.landScapeCustomWidth = z3;
        this.landScapeCustomGravity = z4;
        this.showDim = z5;
        this.showDimForce = z6;
        this.canceledOnTouchOutside = z7;
        this.heightPercent = i15;
        this.widthPercent = i16;
        this.rateHeight = i17;
        this.enablePullUp = z8;
        this.upOffsetHeight = i18;
        this.A = i19;
        this.upStatusBarColor = str;
        this.upStatusBarBgColor = str2;
        this.extraData = str3;
        this.E = str4;
        this.needAnimation = z9;
        this.windowFloating = z10;
        this.abandonCoordinate = z11;
        this.maskAlpha = f;
        this.closeType = i20;
        this.closeIconPositionRight = z12;
        this.upCloseIconPosition = i21;
        this.lynxHybridParamVo = lynxHybridParamVo;
        this.commonHybridParam = baseHybridParamVo;
        this.autoShowNavBar = z13;
        this.P = str5;
    }

    /* renamed from: a, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    public final void a(int i) {
        this.width = i;
    }

    /* renamed from: b, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final void b(int i) {
        this.height = i;
    }

    /* renamed from: c, reason: from getter */
    public final int getHorizontalWidth() {
        return this.horizontalWidth;
    }

    /* renamed from: d, reason: from getter */
    public final int getHorizontalHeight() {
        return this.horizontalHeight;
    }

    /* renamed from: e, reason: from getter */
    public final int getE() {
        return this.e;
    }

    /* renamed from: f, reason: from getter */
    public final int getHorizontalWidthPercent() {
        return this.horizontalWidthPercent;
    }

    /* renamed from: g, reason: from getter */
    public final int getMargin() {
        return this.margin;
    }

    public final void c(int i) {
        this.radius = i;
    }

    /* renamed from: h, reason: from getter */
    public final int getRadius() {
        return this.radius;
    }

    /* renamed from: i, reason: from getter */
    public final int getI() {
        return this.i;
    }

    public final void d(int i) {
        this.radiusTopLeft = i;
    }

    /* renamed from: j, reason: from getter */
    public final int getRadiusTopLeft() {
        return this.radiusTopLeft;
    }

    public final void e(int i) {
        this.radiusTopRight = i;
    }

    /* renamed from: k, reason: from getter */
    public final int getRadiusTopRight() {
        return this.radiusTopRight;
    }

    public final void f(int i) {
        this.radiusBottomRight = i;
    }

    /* renamed from: l, reason: from getter */
    public final int getRadiusBottomRight() {
        return this.radiusBottomRight;
    }

    public final void g(int i) {
        this.radiusBottomLeft = i;
    }

    /* renamed from: m, reason: from getter */
    public final int getRadiusBottomLeft() {
        return this.radiusBottomLeft;
    }

    public final void h(int i) {
        this.gravity = i;
    }

    /* renamed from: n, reason: from getter */
    public final int getGravity() {
        return this.gravity;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getUseBottomClose() {
        return this.useBottomClose;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getLandScapeCustomHeight() {
        return this.landScapeCustomHeight;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getLandScapeCustomWidth() {
        return this.landScapeCustomWidth;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getLandScapeCustomGravity() {
        return this.landScapeCustomGravity;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getShowDim() {
        return this.showDim;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getShowDimForce() {
        return this.showDimForce;
    }

    /* renamed from: u, reason: from getter */
    public final boolean getCanceledOnTouchOutside() {
        return this.canceledOnTouchOutside;
    }

    /* renamed from: v, reason: from getter */
    public final int getHeightPercent() {
        return this.heightPercent;
    }

    /* renamed from: w, reason: from getter */
    public final int getWidthPercent() {
        return this.widthPercent;
    }

    /* renamed from: x, reason: from getter */
    public final int getRateHeight() {
        return this.rateHeight;
    }

    public final void a(boolean z) {
        this.enablePullUp = z;
    }

    /* renamed from: y, reason: from getter */
    public final boolean getEnablePullUp() {
        return this.enablePullUp;
    }

    public final void i(int i) {
        this.upOffsetHeight = i;
    }

    /* renamed from: z, reason: from getter */
    public final int getUpOffsetHeight() {
        return this.upOffsetHeight;
    }

    /* renamed from: A, reason: from getter */
    public final int getA() {
        return this.A;
    }

    public /* synthetic */ PopupHybridParamVo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i15, int i16, int i17, boolean z8, int i18, int i19, String str, String str2, String str3, String str4, boolean z9, boolean z10, boolean z11, float f, int i20, boolean z12, int i21, LynxHybridParamVo lynxHybridParamVo, BaseHybridParamVo baseHybridParamVo, boolean z13, String str5, int i22, int i23, g gVar) {
        this((i22 & 1) != 0 ? 0 : i, (i22 & 2) != 0 ? 0 : i2, (i22 & 4) != 0 ? 0 : i3, (i22 & 8) != 0 ? 0 : i4, (i22 & 16) != 0 ? 0 : i5, (i22 & 32) != 0 ? 0 : i6, (i22 & 64) != 0 ? 0 : i7, (i22 & 128) != 0 ? 0 : i8, (i22 & 256) != 0 ? -1 : i9, (i22 & 512) != 0 ? 0 : i10, (i22 & 1024) != 0 ? 0 : i11, (i22 & 2048) != 0 ? 0 : i12, (i22 & 4096) != 0 ? 0 : i13, (i22 & 8192) != 0 ? 0 : i14, (i22 & 16384) != 0 ? false : z, (32768 & i22) != 0 ? false : z2, (65536 & i22) != 0 ? false : z3, (131072 & i22) != 0 ? false : z4, (262144 & i22) != 0 ? true : z5, (i22 & 524288) != 0 ? true : z6, (i22 & 1048576) != 0 ? true : z7, (i22 & 2097152) != 0 ? 0 : i15, (i22 & 4194304) != 0 ? 0 : i16, (i22 & 8388608) != 0 ? -1 : i17, (i22 & 16777216) != 0 ? false : z8, (i22 & 33554432) != 0 ? -1 : i18, (67108864 & i22) != 0 ? 70 : i19, (134217728 & i22) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (268435456 & i22) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str2, (536870912 & i22) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str3, (1073741824 & i22) != 0 ? "" : str4, (i22 & Integer.MIN_VALUE) != 0 ? true : z9, (i23 & 1) != 0 ? true : z10, (i23 & 2) != 0 ? false : z11, (i23 & 4) != 0 ? 0.0f : f, (i23 & 8) != 0 ? 0 : i20, (i23 & 16) != 0 ? false : z12, (i23 & 32) != 0 ? 0 : i21, (i23 & 64) != 0 ? (LynxHybridParamVo) ZeusTransformUtils.preCheckCast((Object) null, LynxHybridParamVo.class, "com.byted.broadcast.lite") : lynxHybridParamVo, baseHybridParamVo, (i23 & 256) != 0 ? false : z13, (i23 & 512) != 0 ? "bottom" : str5);
    }

    /* renamed from: B, reason: from getter */
    public final String getUpStatusBarBgColor() {
        return this.upStatusBarBgColor;
    }

    /* renamed from: C, reason: from getter */
    public final String getE() {
        return this.E;
    }

    public final void a(String str) {
        this.E = str;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getNeedAnimation() {
        return this.needAnimation;
    }

    public final void b(boolean z) {
        this.needAnimation = z;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getWindowFloating() {
        return this.windowFloating;
    }

    /* renamed from: F, reason: from getter */
    public final float getMaskAlpha() {
        return this.maskAlpha;
    }

    /* renamed from: G, reason: from getter */
    public final int getCloseType() {
        return this.closeType;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getCloseIconPositionRight() {
        return this.closeIconPositionRight;
    }

    /* renamed from: I, reason: from getter */
    public final int getUpCloseIconPosition() {
        return this.upCloseIconPosition;
    }

    /* renamed from: J, reason: from getter */
    public final LynxHybridParamVo getLynxHybridParamVo() {
        return this.lynxHybridParamVo;
    }

    public final void a(LynxHybridParamVo lynxHybridParamVo) {
        this.lynxHybridParamVo = lynxHybridParamVo;
    }

    /* renamed from: K, reason: from getter */
    public final BaseHybridParamVo getCommonHybridParam() {
        return this.commonHybridParam;
    }

    public final void a(BaseHybridParamVo baseHybridParamVo) {
        this.commonHybridParam = baseHybridParamVo;
    }

    /* renamed from: L, reason: from getter */
    public final boolean getAutoShowNavBar() {
        return this.autoShowNavBar;
    }

    public String toString() {
        return "PopupHybridParamVo(width=" + this.width + ", height=" + this.height + ", horizontalWidth=" + this.horizontalWidth + ", horizontalHeight=" + this.horizontalHeight + ",horizontalHeightPercent=" + this.e + ", horizontalWidthPercent=" + this.horizontalWidthPercent + ", margin=" + this.margin + ", radius=" + this.radius + ", radiusTopLeft=" + this.radiusTopLeft + ", radiusTopRight=" + this.radiusTopRight + ", radiusBottomRight=" + this.radiusBottomRight + ", radiusBottomLeft=" + this.radiusBottomLeft + ", gravity=" + this.gravity + ", useBottomClose=" + this.useBottomClose + ", landScapeCustomHeight=" + this.landScapeCustomHeight + ", landScapeCustomWidth=" + this.landScapeCustomWidth + ", landScapeCustomGravity=" + this.landScapeCustomGravity + ", showDim=" + this.showDim + ", showDimForce=" + this.showDimForce + ", canceledOnTouchOutside=" + this.canceledOnTouchOutside + ", heightPercent=" + this.heightPercent + ", widthPercent=" + this.widthPercent + ", rateHeight=" + this.rateHeight + ", enablePullUp=" + this.enablePullUp + ", upOffsetHeight=" + this.upOffsetHeight + ", upStatusBarColor=" + this.upStatusBarColor + ", upStatusBarBgColor=" + this.upStatusBarBgColor + ", extraData=" + this.extraData + ", popUpType=" + this.E + ", needAnimation=" + this.needAnimation + ", windowFloating=" + this.windowFloating + ", abandonCoordinate=" + this.abandonCoordinate + ", maskAlpha=" + this.maskAlpha + ", closeType=" + this.closeType + ", closeIconPositionRight=" + this.closeIconPositionRight + ", upCloseIconPosition=" + this.upCloseIconPosition + ", autoShowNavBar=" + this.autoShowNavBar + ",lynxHybridParamVo=" + this.lynxHybridParamVo + ", commonHybridParam=" + this.commonHybridParam + "),showAnimationType=" + this.P;
    }
}
