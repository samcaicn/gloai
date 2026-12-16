package com.bytedance.android.annie.scheme.vo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PopupHybridParamVo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bv\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001Bû\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0013\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u0010(\u001a\u00020\u0013\u0012\b\b\u0002\u0010)\u001a\u00020\u0013\u0012\b\b\u0002\u0010*\u001a\u00020\u0013\u0012\b\b\u0002\u0010+\u001a\u00020,\u0012\b\b\u0002\u0010-\u001a\u00020\u0003\u0012\b\b\u0002\u0010.\u001a\u00020\u0013\u0012\b\b\u0002\u0010/\u001a\u00020\u0003\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\b\u00102\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010#\u0012\b\b\u0002\u00105\u001a\u00020\u0003\u0012\b\b\u0002\u00106\u001a\u00020\u0013\u0012\b\b\u0002\u00107\u001a\u00020\u0003\u0012\b\b\u0002\u00108\u001a\u00020\u0003¢\u0006\u0002\u00109J\n\u0010§\u0001\u001a\u00020\u0003HÖ\u0001J\t\u0010¨\u0001\u001a\u00020#H\u0016J\u001e\u0010©\u0001\u001a\u00030ª\u00012\b\u0010«\u0001\u001a\u00030¬\u00012\u0007\u0010\u00ad\u0001\u001a\u00020\u0003HÖ\u0001R\u001a\u0010*\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001e\u0010\u0019\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R\u001a\u0010.\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\u001a\u0010-\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001e\u0010\u001f\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010;\"\u0004\bK\u0010=R\u001e\u0010\u001e\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010;\"\u0004\bM\u0010=R\u001c\u0010&\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001e\u0010\u0011\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010C\"\u0004\bS\u0010ER\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010C\"\u0004\bU\u0010ER\u001e\u0010\u001a\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010C\"\u0004\bW\u0010ER\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010C\"\u0004\bY\u0010ER\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010C\"\u0004\b[\u0010ER\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010C\"\u0004\b]\u0010ER\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010C\"\u0004\b_\u0010ER\u001e\u0010%\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010C\"\u0004\b`\u0010ER\u001e\u0010\u0016\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010;\"\u0004\bb\u0010=R\u001e\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010;\"\u0004\bd\u0010=R\u001e\u0010\u0015\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010;\"\u0004\bf\u0010=R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010C\"\u0004\bl\u0010ER\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010C\"\u0004\bn\u0010ER\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010C\"\u0004\bp\u0010ER\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001e\u0010(\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010;\"\u0004\bv\u0010=R\u001c\u0010'\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010O\"\u0004\bx\u0010QR\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010C\"\u0004\bz\u0010ER\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b{\u0010C\"\u0004\b|\u0010ER\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010C\"\u0004\b~\u0010ER\u001f\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010C\"\u0005\b\u0080\u0001\u0010ER \u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010C\"\u0005\b\u0082\u0001\u0010ER \u0010\u001c\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010C\"\u0005\b\u0084\u0001\u0010ER\u001e\u00104\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010O\"\u0005\b\u0086\u0001\u0010QR \u0010\u0017\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010;\"\u0005\b\u0088\u0001\u0010=R\u001c\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010;\"\u0005\b\u008a\u0001\u0010=R \u0010/\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010C\"\u0005\b\u008c\u0001\u0010ER \u00105\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008d\u0001\u0010C\"\u0005\b\u008e\u0001\u0010ER \u0010 \u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010C\"\u0005\b\u0090\u0001\u0010ER\"\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010O\"\u0005\b\u0092\u0001\u0010QR\u001e\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0093\u0001\u0010O\"\u0005\b\u0094\u0001\u0010QR \u00106\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010;\"\u0005\b\u0096\u0001\u0010=R \u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u0010;\"\u0005\b\u0098\u0001\u0010=R \u0010!\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0099\u0001\u0010C\"\u0005\b\u009a\u0001\u0010ER \u0010\u001d\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009b\u0001\u0010;\"\u0005\b\u009c\u0001\u0010=R \u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010C\"\u0005\b\u009e\u0001\u0010ER \u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009f\u0001\u0010C\"\u0005\b \u0001\u0010ER\u001c\u0010)\u001a\u00020\u0013X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¡\u0001\u0010;\"\u0005\b¢\u0001\u0010=R\u001c\u00107\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010C\"\u0005\b¤\u0001\u0010ER\u001c\u00108\u001a\u00020\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¥\u0001\u0010C\"\u0005\b¦\u0001\u0010E¨\u0006®\u0001"}, d2 = {"Lcom/bytedance/android/annie/scheme/vo/PopupHybridParamVo;", "Landroid/os/Parcelable;", "width", "", "height", "horizontalWidth", "horizontalHeight", "horizontalHeightPercent", "horizontalWidthPercent", "margin", "marginBottom", "marginRight", "radius", "radiusTopLeft", "radiusTopRight", "radiusBottomRight", "radiusBottomLeft", "gravity", "useBottomClose", "", "landScapeCustomHeight", "landScapeCustomWidth", "landScapeCustomGravity", "showDim", "showDimForce", "canceledOnTouchOutside", "heightPercent", "widthPercent", "rateHeight", "useRealScreenHeight", "enablePullUp", "disableNestedChildScroll", "upOffsetHeight", "usePlayerBottomHeight", "upStatusBarColor", "", "upStatusBarBgColor", "isAlreadyAdaptationUi", "extraData", "popUpType", "needAnimation", "windowFloating", "abandonCoordinate", "maskAlpha", "", "closeType", "closeIconPositionRight", "upCloseIconPosition", "lynxHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "commonHybridParam", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "showAnimationType", "upHeightPercent", "upTransStatusBar", "xOffset", "yOffset", "(IIIIIIIIIIIIIIIZZZZZZZIIIZZZIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZZZFIZILcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;Ljava/lang/String;IZII)V", "getAbandonCoordinate", "()Z", "setAbandonCoordinate", "(Z)V", "getCanceledOnTouchOutside", "setCanceledOnTouchOutside", "getCloseIconPositionRight", "setCloseIconPositionRight", "getCloseType", "()I", "setCloseType", "(I)V", "getCommonHybridParam", "()Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "setCommonHybridParam", "(Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;)V", "getDisableNestedChildScroll", "setDisableNestedChildScroll", "getEnablePullUp", "setEnablePullUp", "getExtraData", "()Ljava/lang/String;", "setExtraData", "(Ljava/lang/String;)V", "getGravity", "setGravity", "getHeight", "setHeight", "getHeightPercent", "setHeightPercent", "getHorizontalHeight", "setHorizontalHeight", "getHorizontalHeightPercent", "setHorizontalHeightPercent", "getHorizontalWidth", "setHorizontalWidth", "getHorizontalWidthPercent", "setHorizontalWidthPercent", "setAlreadyAdaptationUi", "getLandScapeCustomGravity", "setLandScapeCustomGravity", "getLandScapeCustomHeight", "setLandScapeCustomHeight", "getLandScapeCustomWidth", "setLandScapeCustomWidth", "getLynxHybridParamVo", "()Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;", "setLynxHybridParamVo", "(Lcom/bytedance/android/annie/scheme/vo/LynxHybridParamVo;)V", "getMargin", "setMargin", "getMarginBottom", "setMarginBottom", "getMarginRight", "setMarginRight", "getMaskAlpha", "()F", "setMaskAlpha", "(F)V", "getNeedAnimation", "setNeedAnimation", "getPopUpType", "setPopUpType", "getRadius", "setRadius", "getRadiusBottomLeft", "setRadiusBottomLeft", "getRadiusBottomRight", "setRadiusBottomRight", "getRadiusTopLeft", "setRadiusTopLeft", "getRadiusTopRight", "setRadiusTopRight", "getRateHeight", "setRateHeight", "getShowAnimationType", "setShowAnimationType", "getShowDim", "setShowDim", "getShowDimForce", "setShowDimForce", "getUpCloseIconPosition", "setUpCloseIconPosition", "getUpHeightPercent", "setUpHeightPercent", "getUpOffsetHeight", "setUpOffsetHeight", "getUpStatusBarBgColor", "setUpStatusBarBgColor", "getUpStatusBarColor", "setUpStatusBarColor", "getUpTransStatusBar", "setUpTransStatusBar", "getUseBottomClose", "setUseBottomClose", "getUsePlayerBottomHeight", "setUsePlayerBottomHeight", "getUseRealScreenHeight", "setUseRealScreenHeight", "getWidth", "setWidth", "getWidthPercent", "setWidthPercent", "getWindowFloating", "setWindowFloating", "getXOffset", "setXOffset", "getYOffset", "setYOffset", "describeContents", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.c.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PopupHybridParamVo implements Parcelable {
    public static final Parcelable.Creator CREATOR = new a();

    /* renamed from: A, reason: from toString */
    @SerializedName("up_full_screen")
    private boolean enablePullUp;

    @SerializedName("disable_nested_child_scroll")
    private boolean B;

    /* renamed from: C, reason: from toString */
    @SerializedName("up_offset_height")
    private int upOffsetHeight;

    @SerializedName("use_player_bottom_height")
    private int D;

    /* renamed from: E, reason: from toString */
    private String upStatusBarColor;

    /* renamed from: F, reason: from toString */
    @SerializedName("up_status_bar_bg_color")
    private String upStatusBarBgColor;

    /* renamed from: G, reason: from toString */
    @SerializedName("is_already_adaptation_ui")
    private int is_already_adaptation_ui;

    /* renamed from: H, reason: from toString */
    private String extraData;
    private String I;

    /* renamed from: J, reason: from toString */
    @SerializedName("open_animate")
    private boolean needAnimation;

    /* renamed from: K, reason: from toString */
    private boolean windowFloating;

    /* renamed from: L, reason: from toString */
    private boolean abandonCoordinate;

    /* renamed from: M, reason: from toString */
    @SerializedName("mask_alpha")
    private float maskAlpha;

    /* renamed from: N, reason: from toString */
    private int closeType;

    /* renamed from: O, reason: from toString */
    private boolean closeIconPositionRight;

    /* renamed from: P, reason: from toString */
    @SerializedName("close_icon_position")
    private int upCloseIconPosition;

    /* renamed from: Q, reason: from toString */
    private LynxHybridParamVo lynxHybridParamVo;

    /* renamed from: R, reason: from toString */
    private BaseHybridParamVo commonHybridParam;
    private String S;

    @SerializedName("up_height_percent")
    private int T;

    @SerializedName("up_trans_status_bar")
    private boolean U;
    private int V;
    private int W;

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

    @SerializedName("margin_bottom")
    private int h;

    @SerializedName("margin_right")
    private int i;

    /* renamed from: j, reason: from toString */
    @SerializedName("radius")
    private int radius;

    /* renamed from: k, reason: from toString */
    @SerializedName("radius_top_left")
    private int radiusTopLeft;

    /* renamed from: l, reason: from toString */
    @SerializedName("radius_top_right")
    private int radiusTopRight;

    /* renamed from: m, reason: from toString */
    @SerializedName("radius_bottom_right")
    private int radiusBottomRight;

    /* renamed from: n, reason: from toString */
    @SerializedName("radius_bottom_left")
    private int radiusBottomLeft;

    /* renamed from: o, reason: from toString */
    @SerializedName("gravity")
    private int gravity;

    /* renamed from: p, reason: from toString */
    @SerializedName("use_bottom_close")
    private boolean useBottomClose;

    /* renamed from: q, reason: from toString */
    @SerializedName("landscape_custom_height")
    private boolean landScapeCustomHeight;

    /* renamed from: r, reason: from toString */
    @SerializedName("landScape_custom_width")
    private boolean landScapeCustomWidth;

    /* renamed from: s, reason: from toString */
    @SerializedName("landScape_custom_gravity")
    private boolean landScapeCustomGravity;

    /* renamed from: t, reason: from toString */
    @SerializedName("show_dim")
    private boolean showDim;

    /* renamed from: u, reason: from toString */
    private boolean showDimForce;

    /* renamed from: v, reason: from toString */
    @SerializedName("mask_click_disable")
    private boolean canceledOnTouchOutside;

    /* renamed from: w, reason: from toString */
    @SerializedName("height_percent")
    private int heightPercent;

    /* renamed from: x, reason: from toString */
    @SerializedName("width_percent")
    private int widthPercent;

    /* renamed from: y, reason: from toString */
    @SerializedName("rate_height")
    private int rateHeight;

    @SerializedName("use_real_screen_height")
    private boolean z;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.i.c.f$a */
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
            int readInt15 = parcel.readInt();
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            boolean z3 = parcel.readInt() != 0;
            boolean z4 = parcel.readInt() != 0;
            boolean z5 = parcel.readInt() != 0;
            boolean z6 = parcel.readInt() != 0;
            boolean z7 = parcel.readInt() != 0;
            int readInt16 = parcel.readInt();
            int readInt17 = parcel.readInt();
            int readInt18 = parcel.readInt();
            boolean z8 = parcel.readInt() != 0;
            boolean z9 = parcel.readInt() != 0;
            boolean z10 = parcel.readInt() != 0;
            int readInt19 = parcel.readInt();
            int readInt20 = parcel.readInt();
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            int readInt21 = parcel.readInt();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            boolean z11 = parcel.readInt() != 0;
            boolean z12 = parcel.readInt() != 0;
            boolean z13 = parcel.readInt() != 0;
            float readFloat = parcel.readFloat();
            int readInt22 = parcel.readInt();
            boolean z14 = parcel.readInt() != 0;
            int readInt23 = parcel.readInt();
            if (parcel.readInt() != 0) {
                i = readInt12;
                lynxHybridParamVo = (LynxHybridParamVo) ZeusTransformUtils.preCheckCast(LynxHybridParamVo.CREATOR.createFromParcel(parcel), LynxHybridParamVo.class, "com.byted.broadcast.lite");
            } else {
                i = readInt12;
                lynxHybridParamVo = null;
            }
            return new PopupHybridParamVo(readInt, readInt2, readInt3, readInt4, readInt5, readInt6, readInt7, readInt8, readInt9, readInt10, readInt11, i, readInt13, readInt14, readInt15, z, z2, z3, z4, z5, z6, z7, readInt16, readInt17, readInt18, z8, z9, z10, readInt19, readInt20, readString, readString2, readInt21, readString3, readString4, z11, z12, z13, readFloat, readInt22, z14, readInt23, lynxHybridParamVo, parcel.readInt() != 0 ? (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(BaseHybridParamVo.CREATOR.createFromParcel(parcel), BaseHybridParamVo.class, "com.byted.broadcast.lite") : null, parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt());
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
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.radius);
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
        parcel.writeInt(this.z ? 1 : 0);
        parcel.writeInt(this.enablePullUp ? 1 : 0);
        parcel.writeInt(this.B ? 1 : 0);
        parcel.writeInt(this.upOffsetHeight);
        parcel.writeInt(this.D);
        parcel.writeString(this.upStatusBarColor);
        parcel.writeString(this.upStatusBarBgColor);
        parcel.writeInt(this.is_already_adaptation_ui);
        parcel.writeString(this.extraData);
        parcel.writeString(this.I);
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
        parcel.writeString(this.S);
        parcel.writeInt(this.T);
        parcel.writeInt(this.U ? 1 : 0);
        parcel.writeInt(this.V);
        parcel.writeInt(this.W);
    }

    public PopupHybridParamVo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i16, int i17, int i18, boolean z8, boolean z9, boolean z10, int i19, int i20, String str, String str2, int i21, String str3, String str4, boolean z11, boolean z12, boolean z13, float f, int i22, boolean z14, int i23, LynxHybridParamVo lynxHybridParamVo, BaseHybridParamVo baseHybridParamVo, String str5, int i24, boolean z15, int i25, int i26) {
        this.width = i;
        this.height = i2;
        this.horizontalWidth = i3;
        this.horizontalHeight = i4;
        this.e = i5;
        this.horizontalWidthPercent = i6;
        this.margin = i7;
        this.h = i8;
        this.i = i9;
        this.radius = i10;
        this.radiusTopLeft = i11;
        this.radiusTopRight = i12;
        this.radiusBottomRight = i13;
        this.radiusBottomLeft = i14;
        this.gravity = i15;
        this.useBottomClose = z;
        this.landScapeCustomHeight = z2;
        this.landScapeCustomWidth = z3;
        this.landScapeCustomGravity = z4;
        this.showDim = z5;
        this.showDimForce = z6;
        this.canceledOnTouchOutside = z7;
        this.heightPercent = i16;
        this.widthPercent = i17;
        this.rateHeight = i18;
        this.z = z8;
        this.enablePullUp = z9;
        this.B = z10;
        this.upOffsetHeight = i19;
        this.D = i20;
        this.upStatusBarColor = str;
        this.upStatusBarBgColor = str2;
        this.is_already_adaptation_ui = i21;
        this.extraData = str3;
        this.I = str4;
        this.needAnimation = z11;
        this.windowFloating = z12;
        this.abandonCoordinate = z13;
        this.maskAlpha = f;
        this.closeType = i22;
        this.closeIconPositionRight = z14;
        this.upCloseIconPosition = i23;
        this.lynxHybridParamVo = lynxHybridParamVo;
        this.commonHybridParam = baseHybridParamVo;
        this.S = str5;
        this.T = i24;
        this.U = z15;
        this.V = i25;
        this.W = i26;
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
    public final int getMargin() {
        return this.margin;
    }

    /* renamed from: g, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* renamed from: h, reason: from getter */
    public final int getI() {
        return this.i;
    }

    public final void c(int i) {
        this.radius = i;
    }

    /* renamed from: i, reason: from getter */
    public final int getRadius() {
        return this.radius;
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

    public final void i(int i) {
        this.heightPercent = i;
    }

    /* renamed from: v, reason: from getter */
    public final int getHeightPercent() {
        return this.heightPercent;
    }

    public final void j(int i) {
        this.widthPercent = i;
    }

    /* renamed from: w, reason: from getter */
    public final int getWidthPercent() {
        return this.widthPercent;
    }

    /* renamed from: x, reason: from getter */
    public final int getRateHeight() {
        return this.rateHeight;
    }

    /* renamed from: y, reason: from getter */
    public final boolean getZ() {
        return this.z;
    }

    public final void a(boolean z) {
        this.enablePullUp = z;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getEnablePullUp() {
        return this.enablePullUp;
    }

    /* renamed from: A, reason: from getter */
    public final boolean getB() {
        return this.B;
    }

    /* renamed from: B, reason: from getter */
    public final int getUpOffsetHeight() {
        return this.upOffsetHeight;
    }

    public final void k(int i) {
        this.upOffsetHeight = i;
    }

    /* renamed from: C, reason: from getter */
    public final int getD() {
        return this.D;
    }

    public final void l(int i) {
        this.D = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ PopupHybridParamVo(int r55, int r56, int r57, int r58, int r59, int r60, int r61, int r62, int r63, int r64, int r65, int r66, int r67, int r68, int r69, boolean r70, boolean r71, boolean r72, boolean r73, boolean r74, boolean r75, boolean r76, int r77, int r78, int r79, boolean r80, boolean r81, boolean r82, int r83, int r84, java.lang.String r85, java.lang.String r86, int r87, java.lang.String r88, java.lang.String r89, boolean r90, boolean r91, boolean r92, float r93, int r94, boolean r95, int r96, com.bytedance.android.annie.scheme.vo.LynxHybridParamVo r97, com.bytedance.android.annie.scheme.vo.BaseHybridParamVo r98, java.lang.String r99, int r100, boolean r101, int r102, int r103, int r104, int r105, kotlin.jvm.internal.g r106) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.scheme.vo.PopupHybridParamVo.<init>(int, int, int, int, int, int, int, int, int, int, int, int, int, int, int, boolean, boolean, boolean, boolean, boolean, boolean, boolean, int, int, int, boolean, boolean, boolean, int, int, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, boolean, boolean, boolean, float, int, boolean, int, com.bytedance.android.annie.i.c.d, com.bytedance.android.annie.i.c.a, java.lang.String, int, boolean, int, int, int, int, kotlin.jvm.internal.g):void");
    }

    /* renamed from: D, reason: from getter */
    public final String getUpStatusBarBgColor() {
        return this.upStatusBarBgColor;
    }

    /* renamed from: E, reason: from getter */
    public final int getIs_already_adaptation_ui() {
        return this.is_already_adaptation_ui;
    }

    /* renamed from: F, reason: from getter */
    public final String getI() {
        return this.I;
    }

    public final void a(String str) {
        this.I = str;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getNeedAnimation() {
        return this.needAnimation;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getWindowFloating() {
        return this.windowFloating;
    }

    /* renamed from: I, reason: from getter */
    public final float getMaskAlpha() {
        return this.maskAlpha;
    }

    /* renamed from: J, reason: from getter */
    public final int getUpCloseIconPosition() {
        return this.upCloseIconPosition;
    }

    /* renamed from: K, reason: from getter */
    public final LynxHybridParamVo getLynxHybridParamVo() {
        return this.lynxHybridParamVo;
    }

    public final void a(LynxHybridParamVo lynxHybridParamVo) {
        this.lynxHybridParamVo = lynxHybridParamVo;
    }

    /* renamed from: L, reason: from getter */
    public final BaseHybridParamVo getCommonHybridParam() {
        return this.commonHybridParam;
    }

    public final void a(BaseHybridParamVo baseHybridParamVo) {
        this.commonHybridParam = baseHybridParamVo;
    }

    /* renamed from: M, reason: from getter */
    public final int getT() {
        return this.T;
    }

    /* renamed from: N, reason: from getter */
    public final boolean getU() {
        return this.U;
    }

    /* renamed from: O, reason: from getter */
    public final int getV() {
        return this.V;
    }

    public final void m(int i) {
        this.V = i;
    }

    /* renamed from: P, reason: from getter */
    public final int getW() {
        return this.W;
    }

    public final void n(int i) {
        this.W = i;
    }

    public String toString() {
        return "PopupHybridParamVo(width=" + this.width + ", height=" + this.height + ", horizontalWidth=" + this.horizontalWidth + ", horizontalHeight=" + this.horizontalHeight + ",horizontalHeightPercent=" + this.e + ", horizontalWidthPercent=" + this.horizontalWidthPercent + ", margin=" + this.margin + ", radius=" + this.radius + ", radiusTopLeft=" + this.radiusTopLeft + ", radiusTopRight=" + this.radiusTopRight + ", radiusBottomRight=" + this.radiusBottomRight + ", radiusBottomLeft=" + this.radiusBottomLeft + ", gravity=" + this.gravity + ", useBottomClose=" + this.useBottomClose + ", landScapeCustomHeight=" + this.landScapeCustomHeight + ", landScapeCustomWidth=" + this.landScapeCustomWidth + ", landScapeCustomGravity=" + this.landScapeCustomGravity + ", showDim=" + this.showDim + ", showDimForce=" + this.showDimForce + ", canceledOnTouchOutside=" + this.canceledOnTouchOutside + ", heightPercent=" + this.heightPercent + ", widthPercent=" + this.widthPercent + ", rateHeight=" + this.rateHeight + ", enablePullUp=" + this.enablePullUp + ", upOffsetHeight=" + this.upOffsetHeight + ", upStatusBarColor=" + this.upStatusBarColor + ", upStatusBarBgColor=" + this.upStatusBarBgColor + ", extraData=" + this.extraData + ", popUpType=" + this.I + ", needAnimation=" + this.needAnimation + ", windowFloating=" + this.windowFloating + ", abandonCoordinate=" + this.abandonCoordinate + ", maskAlpha=" + this.maskAlpha + ", closeType=" + this.closeType + ", closeIconPositionRight=" + this.closeIconPositionRight + ", upCloseIconPosition=" + this.upCloseIconPosition + ", lynxHybridParamVo=" + this.lynxHybridParamVo + ", commonHybridParam=" + this.commonHybridParam + "),showAnimationType=" + this.S + ",is_already_adaptation_ui=" + this.is_already_adaptation_ui + ",disable_nested_child_scroll=" + this.B;
    }
}
