package com.bytedance.android.annie.scheme;

import android.net.Uri;
import android.os.Parcelable;
import com.bytedance.android.annie.scheme.convert.ParamsContext;
import com.bytedance.android.annie.scheme.convert.PopupGraType;
import com.bytedance.android.annie.scheme.convert.core.HybridParsing;
import com.bytedance.android.annie.scheme.helper.HybridParamHelper;
import com.bytedance.android.annie.scheme.helper.LiveSchemaUtil;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.PopupHybridParamVo;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.live.browser.IBrowserService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommonParamsParse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/scheme/CommonParamsParse;", "Lcom/bytedance/android/annie/scheme/convert/HybridParamsParse;", "()V", "fullScreenParamsParse", "Landroid/os/Parcelable;", "context", "Lcom/bytedance/android/annie/scheme/convert/ParamsContext;", "popupParamsParse", "popType", "Lcom/bytedance/android/annie/scheme/convert/PopupGraType;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommonParamsParse {
    public Parcelable a(ParamsContext paramsContext) {
        HybridParsing hybridParsing;
        String str;
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        String str2;
        Uri f1546b;
        if (paramsContext == null || (hybridParsing = paramsContext.getD()) == null) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1547c() : null);
        }
        if (paramsContext == null || (str = paramsContext.getF1545a()) == null) {
            str = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("url", ""), String.class, "com.byted.broadcast.lite");
        }
        String str3 = str;
        String str4 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("status_bar_color", ""), String.class, "com.byted.broadcast.lite");
        String str5 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("inject_json_url", ""), String.class, "com.byted.broadcast.lite");
        String str6 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("status_bar_bg_color", ""), String.class, "com.byted.broadcast.lite");
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("request_code", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        String str7 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("enter_from", ""), String.class, "com.byted.broadcast.lite");
        String str8 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("is_out_url", ""), String.class, "com.byted.broadcast.lite");
        String str9 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("is_out_scene", ""), String.class, "com.byted.broadcast.lite");
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_web_view_background_color", -1), Number.class, "com.byted.broadcast.lite")).intValue();
        String str10 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("web_bg_color", ""), String.class, "com.byted.broadcast.lite");
        String str11 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("pull_down_indicator_color", ""), String.class, "com.byted.broadcast.lite");
        int intValue3 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("pull_down_height", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(hybridParsing.a("is_fullScreen", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        String str12 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("title", ""), String.class, "com.byted.broadcast.lite");
        boolean z5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("pull_down_indicator_not_show", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z6 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_loading", 1), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z7 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_close", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z8 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_system_video_poster", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z9 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_status_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z10 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_nav_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z11 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("enable_share", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z12 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_back", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z13 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("trans_status_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z14 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("pull_down_close", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z15 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("forbid_right_back", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        String str13 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("enable_font_scale", ""), String.class, "com.byted.broadcast.lite");
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("support_exchange_theme", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            i = 0;
            z = true;
        } else {
            i = 0;
            z = false;
        }
        int intValue4 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("icon_theme", Integer.valueOf(i)), Number.class, "com.byted.broadcast.lite")).intValue();
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_float_live", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            i2 = 0;
            z2 = true;
        } else {
            i2 = 0;
            z2 = false;
        }
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("auto_show_nav_bar", Integer.valueOf(i2)), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            i3 = 0;
            z3 = true;
        } else {
            i3 = 0;
            z3 = false;
        }
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("disable_input_scroll", Integer.valueOf(i3)), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            i4 = -1;
            z4 = true;
        } else {
            i4 = -1;
            z4 = false;
        }
        int intValue5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("android_soft_input_mode", Integer.valueOf(i4)), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z16 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("enable_pad_adapter", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        float floatValue = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("pad_ratio", Float.valueOf(0.47368422f)), Number.class, "com.byted.broadcast.lite")).floatValue();
        String str14 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("container_bg_color", ""), String.class, "com.byted.broadcast.lite");
        boolean z17 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("use_pia", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        if (paramsContext == null || (f1546b = paramsContext.getF1546b()) == null || (str2 = f1546b.toString()) == null) {
            str2 = "";
        }
        l.b(str2, "context?.uri?.toString() ?: \"\"");
        return (Parcelable) ZeusTransformUtils.preCheckCast(new BaseHybridParamVo(z9, null, null, null, z14, intValue3, z5, str11, z8, z7, z12, z11, z15, str13, null, false, z10, null, false, false, booleanValue, z13, str4, str6, Boolean.valueOf(l.a("is_from_out_scene", str8) || l.a("deeplink", str7)), str9, str12, intValue2, str10, z6, intValue, z, str5, str3, str2, false, intValue4, z3, z2, z4, intValue5, z16, floatValue, str14, z17, false, 966670, 8200, null), Parcelable.class, "com.byted.broadcast.lite");
    }

    public Parcelable a(ParamsContext paramsContext, PopupGraType popupGraType) {
        HybridParsing hybridParsing;
        BaseHybridParamVo.b bVar;
        l.d(popupGraType, "popType");
        if (!LiveSchemaUtil.a()) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1547c() : null);
        } else if (paramsContext == null || (hybridParsing = paramsContext.getD()) == null) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1547c() : null);
        }
        HybridParsing hybridParsing2 = hybridParsing;
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("use_host", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            bVar = BaseHybridParamVo.b.HOST_H5;
        } else {
            bVar = BaseHybridParamVo.b.H5;
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("radius", 8), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("height", Integer.valueOf(IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT)), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue3 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("width", 300), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue4 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("margin", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("margin_bottom", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue6 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("margin_right", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue7 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("height_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue8 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("width_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue9 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("horizontal_height", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue10 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("horizontal_width", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue11 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("horizontal_height_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue12 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("horizontal_width_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        float floatValue = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("mask_alpha", Float.valueOf(0.0f)), Number.class, "com.byted.broadcast.lite")).floatValue();
        int intValue13 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("close_type", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("show_dim", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z2 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("mask_click_disable", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 0;
        boolean z3 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("open_animate", 1), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z4 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("landscape_custom_gravity", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("landscape_custom_height", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue14 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("rate_height", -1), Number.class, "com.byted.broadcast.lite")).intValue();
        String str = (String) ZeusTransformUtils.preCheckCast(hybridParsing2.a("up_status_bar_bg_color", ""), String.class, "com.byted.broadcast.lite");
        boolean z6 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("landscape_custom_width", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z7 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("up_full_screen", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue15 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("up_offset_height", -1), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z8 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("disable_nested_child_scroll", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue16 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("close_icon_position", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z9 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("window_floating", 1), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        String str2 = (String) ZeusTransformUtils.preCheckCast(hybridParsing2.a("show_animation_type", "bottom"), String.class, "com.byted.broadcast.lite");
        boolean z10 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("use_real_screen_height", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue17 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("up_height_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z11 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("up_trans_status_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue18 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing2.a("is_already_adaptation_ui", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        BaseHybridParamVo a2 = HybridParamHelper.a(paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1546b() : null, null, hybridParsing2, 4, null);
        if (a2 != null) {
            a2.a(bVar);
        }
        if (a2 != null) {
            a2.e(true);
        }
        PopupHybridParamVo popupHybridParamVo = new PopupHybridParamVo(intValue3, intValue2, intValue10, intValue9, intValue11, intValue12, intValue4, intValue5, intValue6, intValue, 0, 0, 0, 0, 17, false, z5, z6, z4, z, z, z2, intValue7, intValue8, intValue14, z10, z7, z8, intValue15, 0, null, str, intValue18, null, null, z3, z9, false, floatValue, intValue13, "right".equals(Integer.valueOf(intValue16)), intValue16, null, a2, str2, intValue17, z11, 0, 0, 1610660864, 99366, null);
        ALogger aLogger = ALogger.f1693a;
        String str3 = "CommonParamsParse->getWebPopVo: " + popupHybridParamVo;
        if (str3 == null) {
            str3 = "";
        }
        aLogger.b("tag_hybrid_parse", str3);
        return (Parcelable) ZeusTransformUtils.preCheckCast(popupHybridParamVo, Parcelable.class, "com.byted.broadcast.lite");
    }
}
