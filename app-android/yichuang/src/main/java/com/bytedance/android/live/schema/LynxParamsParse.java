package com.bytedance.android.live.schema;

import android.os.Parcelable;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.schema.convert.ParamsContext;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.convert.core.HybridParsing;
import com.bytedance.android.live.schema.helper.HybridParamHelper;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: LynxParamsParse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/schema/LynxParamsParse;", "Lcom/bytedance/android/live/schema/convert/HybridParamsParse;", "()V", "bottomPopParams", "Landroid/os/Parcelable;", "context", "Lcom/bytedance/android/live/schema/convert/ParamsContext;", "fullScreenParamsParse", "popupParamsParse", "popType", "Lcom/bytedance/android/live/schema/convert/PopupGraType;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LynxParamsParse {
    public Parcelable a(ParamsContext paramsContext) {
        HybridParsing hybridParsing;
        if (paramsContext == null || (hybridParsing = paramsContext.getD()) == null) {
            hybridParsing = new HybridParsing(paramsContext != null ? paramsContext.getF4278b() : null, paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4279c() : null);
        }
        BaseHybridParamVo a2 = HybridParamHelper.a(paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4278b() : null, paramsContext != null ? paramsContext.getF4279c() : null, null, 8, null);
        BaseHybridParamVo.b bVar = BaseHybridParamVo.b.LYNX;
        if (a2 != null) {
            a2.a(bVar);
        }
        String str = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("fallback_url", ""), String.class, "com.byted.broadcast.lite");
        boolean z = ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("abandon_coordinate", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1;
        String str2 = (String) ZeusTransformUtils.preCheckCast(hybridParsing.a("bundle_fallback_url", ""), String.class, "com.byted.broadcast.lite");
        return (Parcelable) ZeusTransformUtils.preCheckCast(new LynxHybridParamVo(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0 ? str2 : str, ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("lynx_thread", 0), Number.class, "com.byted.broadcast.lite")).intValue(), ((Number) ZeusTransformUtils.preCheckCast(hybridParsing.a("enable_lynx_bg", 0), Number.class, "com.byted.broadcast.lite")).intValue() == 1, 0, z, a2, 8, null), Parcelable.class, "com.byted.broadcast.lite");
    }

    public Parcelable a(ParamsContext paramsContext, PopupGraType popupGraType) {
        BaseHybridParamVo commonHybridParam;
        BaseHybridParamVo commonHybridParam2;
        l.d(popupGraType, "popType");
        int i = e.f4300a[popupGraType.ordinal()];
        if (i == 1) {
            return b(paramsContext);
        }
        if (i != 2) {
            throw new kotlin.l();
        }
        PopupHybridParamVo a2 = HybridParamHelper.a(paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4278b() : null, paramsContext != null ? paramsContext.getF4279c() : null);
        if (a2 != null && (commonHybridParam2 = a2.getCommonHybridParam()) != null) {
            commonHybridParam2.j(true);
        }
        if (a2 != null && (commonHybridParam = a2.getCommonHybridParam()) != null) {
            commonHybridParam.a(BaseHybridParamVo.b.LYNX);
        }
        if (a2 != null) {
            Parcelable a3 = a(paramsContext);
            if (a3 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.live.schema.vo.LynxHybridParamVo");
            }
            a2.a((LynxHybridParamVo) ZeusTransformUtils.preCheckCast(a3, LynxHybridParamVo.class, "com.byted.broadcast.lite"));
        }
        return (Parcelable) ZeusTransformUtils.preCheckCast(a2, Parcelable.class, "com.byted.broadcast.lite");
    }

    private final Parcelable b(ParamsContext paramsContext) {
        BaseHybridParamVo commonHybridParam;
        PopupHybridParamVo d = HybridParamHelper.d(paramsContext != null ? paramsContext.getF4277a() : null, paramsContext != null ? paramsContext.getF4278b() : null, paramsContext != null ? paramsContext.getF4279c() : null);
        if (d != null && (commonHybridParam = d.getCommonHybridParam()) != null) {
            commonHybridParam.j(true);
        }
        if (d != null) {
            d.a((int) an.e(an.b()));
        }
        if (d != null) {
            d.h(80);
        }
        if (d != null) {
            d.e(d.getRadius());
        }
        if (d != null) {
            d.d(d.getRadius());
        }
        if (d != null) {
            d.g(0);
        }
        if (d != null) {
            d.f(0);
        }
        if (d != null) {
            d.c(0);
        }
        String str = "getLynxPopVo: " + d;
        if (str == null) {
            str = "";
        }
        a.c("HybridParamHelper", str);
        return (Parcelable) ZeusTransformUtils.preCheckCast(d, Parcelable.class, "com.byted.broadcast.lite");
    }
}
