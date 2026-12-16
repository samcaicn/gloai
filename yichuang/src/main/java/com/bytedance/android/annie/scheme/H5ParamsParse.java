package com.bytedance.android.annie.scheme;

import android.os.Parcelable;
import com.bytedance.android.annie.scheme.convert.ParamsContext;
import com.bytedance.android.annie.scheme.convert.PopupGraType;
import com.bytedance.android.annie.scheme.convert.core.HybridParsing;
import com.bytedance.android.annie.scheme.helper.HybridParamHelper;
import com.bytedance.android.annie.scheme.helper.LiveSchemaUtil;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.PopupHybridParamVo;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.util.ResUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: H5ParamsParse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/scheme/H5ParamsParse;", "Lcom/bytedance/android/annie/scheme/convert/HybridParamsParse;", "()V", "bottomPopParams", "Landroid/os/Parcelable;", "context", "Lcom/bytedance/android/annie/scheme/convert/ParamsContext;", "fullScreenParamsParse", "popupParamsParse", "popType", "Lcom/bytedance/android/annie/scheme/convert/PopupGraType;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.i.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class H5ParamsParse {
    public Parcelable a(ParamsContext paramsContext) {
        HybridParsing hybridParsing;
        if (!LiveSchemaUtil.a()) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1547c() : null);
        } else if (paramsContext == null || (hybridParsing = paramsContext.getD()) == null) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1547c() : null);
        }
        WebHybridParamVo webHybridParamVo = new WebHybridParamVo(((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_sale_show_status", -1), Number.class, "com.byted.broadcast.lite")).intValue(), ((Boolean) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_no_hw_acceleration", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_enable_app_cache", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_user_webview_title", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("wap_headers", ""), String.class, "com.byted.broadcast.lite"), ((Boolean) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_load_no_cache", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Boolean) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_live_webview_offline_enable", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue(), ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("disable_host_jsb_method", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1, (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("referer", ""), String.class, "com.byted.broadcast.lite"), HybridParamHelper.a(paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1547c() : null, hybridParsing));
        String str = "H5ParamsParse->getFullScreenVo: " + webHybridParamVo;
        ALogger.f1693a.b("tag_hybrid_parse", str != null ? str : "");
        return (Parcelable) ZeusTransformUtils.preCheckCast(webHybridParamVo, Parcelable.class, "com.byted.broadcast.lite");
    }

    public Parcelable a(ParamsContext paramsContext, PopupGraType popupGraType) {
        l.d(popupGraType, "popType");
        int i = c.f1554a[popupGraType.ordinal()];
        if (i == 1) {
            return b(paramsContext);
        }
        if (i == 2) {
            return (Parcelable) ZeusTransformUtils.preCheckCast(HybridParamHelper.a(paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1547c() : null), Parcelable.class, "com.byted.broadcast.lite");
        }
        throw new kotlin.l();
    }

    private final Parcelable b(ParamsContext paramsContext) {
        HybridParsing hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1545a() : null, null, 4, null);
        PopupHybridParamVo a2 = HybridParamHelper.a(paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1546b() : null, paramsContext != null ? paramsContext.getF1547c() : null);
        if (a2 != null && a2.getIs_already_adaptation_ui() == 0) {
            a2.a((int) ResUtil.f1589a.a(ResUtil.f1589a.b()));
        }
        if (a2 != null) {
            a2.h(80);
        }
        if (a2 != null) {
            a2.l(((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("use_player_bottom_height", 0), Number.class, "com.byted.broadcast.lite")).intValue());
        }
        String str = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("show_from", ""), String.class, "com.byted.broadcast.lite");
        BaseHybridParamVo a3 = HybridParamHelper.a(paramsContext != null ? paramsContext.getF1545a() : null, paramsContext != null ? paramsContext.getF1546b() : null, null, hybridParsing, 4, null);
        if (a3 != null) {
            a3.e(true);
        }
        if (a2 != null) {
            a2.a(a3);
        }
        if (a2 != null) {
            a2.a(str);
        }
        String str2 = "H5ParamsParse->bottomPopParams: " + a2;
        ALogger.f1693a.b("tag_hybrid_parse", str2 != null ? str2 : "");
        return (Parcelable) ZeusTransformUtils.preCheckCast(a2, Parcelable.class, "com.byted.broadcast.lite");
    }
}
