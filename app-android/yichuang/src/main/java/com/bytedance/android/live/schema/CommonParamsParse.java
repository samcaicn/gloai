package com.bytedance.android.live.schema;

import android.net.Uri;
import android.os.Parcelable;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.schema.convert.ParamsContext;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.convert.core.HybridParsing;
import com.bytedance.android.live.schema.helper.HybridParamHelper;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CommonParamsParse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/schema/CommonParamsParse;", "Lcom/bytedance/android/live/schema/convert/HybridParamsParse;", "()V", "fullScreenParamsParse", "Landroid/os/Parcelable;", "context", "Lcom/bytedance/android/live/schema/convert/ParamsContext;", "popupParamsParse", "popType", "Lcom/bytedance/android/live/schema/convert/PopupGraType;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CommonParamsParse {
    public Parcelable a(ParamsContext paramsContext) {
        HybridParsing hybridParsing;
        String str;
        int i;
        boolean z;
        String str2;
        Uri f4278b;
        if (paramsContext == null || (hybridParsing = paramsContext.getD()) == null) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF4278b() : null, paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4279c() : null);
        }
        if (paramsContext == null || (str = paramsContext.getF4277a()) == null) {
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
        boolean z2 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("pull_down_indicator_not_show", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z3 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_loading", 1), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z4 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_close", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_system_video_poster", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z6 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_status_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z7 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("hide_nav_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z8 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("enable_share", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z9 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_back", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z10 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("trans_status_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z11 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("pull_down_close", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("forbid_right_back", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            i = 0;
            z = true;
        } else {
            i = 0;
            z = false;
        }
        boolean z12 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("support_exchange_theme", Integer.valueOf(i)), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        if (paramsContext == null || (f4278b = paramsContext.getF4278b()) == null || (str2 = f4278b.toString()) == null) {
            str2 = "";
        }
        l.b(str2, "context?.uri?.toString() ?: \"\"");
        return (Parcelable) ZeusTransformUtils.preCheckCast(new BaseHybridParamVo(z6, null, null, null, z11, intValue3, z2, str11, z5, z4, z9, z8, z, null, false, z7, null, false, false, booleanValue, z10, str4, str6, Boolean.valueOf(l.a("is_from_out_scene", str8) || l.a("deeplink", str7)), str9, str12, intValue2, str10, z3, intValue, z12, str5, str3, str2, 483342, 0, null), Parcelable.class, "com.byted.broadcast.lite");
    }

    public Parcelable a(ParamsContext paramsContext, PopupGraType popupGraType) {
        BaseHybridParamVo.b bVar;
        l.d(popupGraType, "popType");
        HybridParsing hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF4278b() : null, paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4279c() : null);
        if (((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("use_host", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1) {
            bVar = BaseHybridParamVo.b.HOST_H5;
        } else {
            bVar = BaseHybridParamVo.b.H5;
        }
        BaseHybridParamVo.b bVar2 = bVar;
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("radius", 8), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("horizontal_radius", -1), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue3 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("height", Integer.valueOf(IBrowserService.DEFAULT_HALF_SCREEN_HEIGHT_DP_PORTRAIT)), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue4 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("width", 300), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("margin", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue6 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("height_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue7 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("width_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue8 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("horizontal_height", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue9 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("horizontal_width", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue10 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("horizontal_height_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue11 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("horizontal_width_percent", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        float floatValue = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("mask_alpha", Float.valueOf(0.0f)), Number.class, "com.byted.broadcast.lite")).floatValue();
        int intValue12 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("close_type", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_dim", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z2 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("mask_click_disable", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 0;
        boolean z3 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("open_animate", 1), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z4 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("landscape_custom_gravity", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z5 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("landscape_custom_height", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue13 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("rate_height", -1), Number.class, "com.byted.broadcast.lite")).intValue();
        String str = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("up_status_bar_bg_color", ""), String.class, "com.byted.broadcast.lite");
        boolean z6 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("landscape_custom_width", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        boolean z7 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("up_full_screen", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        int intValue14 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("up_offset_height", -1), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue15 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("up_height_percent", 70), Number.class, "com.byted.broadcast.lite")).intValue();
        int intValue16 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("close_icon_position", 0), Number.class, "com.byted.broadcast.lite")).intValue();
        boolean z8 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("window_floating", 1), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        String str2 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_animation_type", "bottom"), String.class, "com.byted.broadcast.lite");
        boolean z9 = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("auto_show_nav_bar", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        BaseHybridParamVo a2 = HybridParamHelper.a(paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4278b() : null, null, hybridParsing, 4, null);
        if (a2 != null) {
            a2.a(bVar2);
        }
        if (a2 != null) {
            a2.j(true);
        }
        PopupHybridParamVo popupHybridParamVo = new PopupHybridParamVo(intValue4, intValue3, intValue9, intValue8, intValue10, intValue11, intValue5, intValue, intValue2, 0, 0, 0, 0, 17, false, z5, z6, z4, z, z, z2, intValue6, intValue7, intValue13, z7, intValue14, intValue15, null, str, null, null, z3, z8, false, floatValue, intValue12, "right".equals(Integer.valueOf(intValue16)), intValue16, null, a2, z9, str2, 1744854528, 66, null);
        String str3 = "CommonParamsParse->getWebPopVo: " + popupHybridParamVo;
        if (str3 == null) {
            str3 = "";
        }
        a.c("tag_hybrid_parse", str3);
        return (Parcelable) ZeusTransformUtils.preCheckCast(popupHybridParamVo, Parcelable.class, "com.byted.broadcast.lite");
    }
}
