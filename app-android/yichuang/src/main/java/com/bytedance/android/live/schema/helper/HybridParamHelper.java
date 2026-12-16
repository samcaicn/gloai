package com.bytedance.android.live.schema.helper;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.schema.convert.HybridType;
import com.bytedance.android.live.schema.convert.HybridTypeParam;
import com.bytedance.android.live.schema.convert.HybridUiType;
import com.bytedance.android.live.schema.convert.ParamsContext;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.convert.core.HybridParsing;
import com.bytedance.android.live.schema.convert.factory.HybridParamsFactory;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: HybridParamHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J:\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J:\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J*\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J.\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J:\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J.\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J.\u0010\u0017\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J.\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/schema/helper/HybridParamHelper;", "", "()V", "TAG", "", "convertFullScreenVo", "Landroid/os/Bundle;", "bundle", "convertLynxFullVo", "convertWebDialogVo", "getBaseVo", "Lcom/bytedance/android/live/schema/vo/BaseHybridParamVo;", "url", "uri", "Landroid/net/Uri;", "hybridParsing", "Lcom/bytedance/android/live/schema/convert/core/HybridParsing;", "getHybridPopVo", "Lcom/bytedance/android/live/schema/vo/PopupHybridParamVo;", "getLynxBottomPopVo", "getLynxFullScreenVo", "Lcom/bytedance/android/live/schema/vo/LynxHybridParamVo;", "getLynxPopVo", "getWebBottomPopVo", "getWebFullScreenVo", "Lcom/bytedance/android/live/schema/vo/WebHybridParamVo;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.i.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridParamHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridParamHelper f4283a = new HybridParamHelper();

    private HybridParamHelper() {
    }

    @JvmStatic
    public static final PopupHybridParamVo a(String str, Uri uri, Bundle bundle) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, null, 8, null), new HybridTypeParam(HybridType.COMMON, HybridUiType.POPUP, null, 4, null));
        if (!ZeusTransformUtils.instanceOf(a2, PopupHybridParamVo.class)) {
            a2 = null;
        }
        return (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(a2, PopupHybridParamVo.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ BaseHybridParamVo a(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing, int i, Object obj) {
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        if ((i & 8) != 0) {
            hybridParsing = (HybridParsing) ZeusTransformUtils.preCheckCast((Object) null, HybridParsing.class, "com.byted.broadcast.lite");
        }
        return a(str, uri, bundle, hybridParsing);
    }

    @JvmStatic
    public static final BaseHybridParamVo a(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, hybridParsing), new HybridTypeParam(HybridType.COMMON, HybridUiType.FULLSCREEN, null, 4, null));
        if (!ZeusTransformUtils.instanceOf(a2, BaseHybridParamVo.class)) {
            a2 = null;
        }
        return (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(a2, BaseHybridParamVo.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final BaseHybridParamVo a(String str, String str2, Bundle bundle, HybridParsing hybridParsing) {
        try {
            Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, Uri.parse(str2), bundle, hybridParsing), new HybridTypeParam(HybridType.COMMON, HybridUiType.FULLSCREEN, null, 4, null));
            if (!ZeusTransformUtils.instanceOf(a2, BaseHybridParamVo.class)) {
                a2 = null;
            }
            return (BaseHybridParamVo) ZeusTransformUtils.preCheckCast(a2, BaseHybridParamVo.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            a.b("HybridParamHelper", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            return null;
        }
    }

    public static /* synthetic */ WebHybridParamVo a(String str, Uri uri, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        return b(str, uri, bundle);
    }

    @JvmStatic
    public static final WebHybridParamVo b(String str, Uri uri, Bundle bundle) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, null, 8, null), new HybridTypeParam(HybridType.H5, HybridUiType.FULLSCREEN, PopupGraType.OTHER));
        if (!ZeusTransformUtils.instanceOf(a2, WebHybridParamVo.class)) {
            a2 = null;
        }
        return (WebHybridParamVo) ZeusTransformUtils.preCheckCast(a2, WebHybridParamVo.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ PopupHybridParamVo b(String str, Uri uri, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        return c(str, uri, bundle);
    }

    @JvmStatic
    public static final PopupHybridParamVo c(String str, Uri uri, Bundle bundle) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, null, 8, null), new HybridTypeParam(HybridType.H5, HybridUiType.POPUP, PopupGraType.BOTTOM));
        if (!ZeusTransformUtils.instanceOf(a2, PopupHybridParamVo.class)) {
            a2 = null;
        }
        return (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(a2, PopupHybridParamVo.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ LynxHybridParamVo b(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing, int i, Object obj) {
        if ((i & 1) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        if ((i & 2) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        if ((i & 8) != 0) {
            hybridParsing = (HybridParsing) ZeusTransformUtils.preCheckCast((Object) null, HybridParsing.class, "com.byted.broadcast.lite");
        }
        return b(str, uri, bundle, hybridParsing);
    }

    @JvmStatic
    public static final LynxHybridParamVo b(String str, Uri uri, Bundle bundle, HybridParsing hybridParsing) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, hybridParsing), new HybridTypeParam(HybridType.Lynx, HybridUiType.FULLSCREEN, PopupGraType.OTHER));
        if (!ZeusTransformUtils.instanceOf(a2, LynxHybridParamVo.class)) {
            a2 = null;
        }
        return (LynxHybridParamVo) ZeusTransformUtils.preCheckCast(a2, LynxHybridParamVo.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final PopupHybridParamVo d(String str, Uri uri, Bundle bundle) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, null, 8, null), new HybridTypeParam(HybridType.Lynx, HybridUiType.POPUP, PopupGraType.OTHER));
        if (!ZeusTransformUtils.instanceOf(a2, PopupHybridParamVo.class)) {
            a2 = null;
        }
        return (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(a2, PopupHybridParamVo.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final PopupHybridParamVo e(String str, Uri uri, Bundle bundle) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, null, 8, null), new HybridTypeParam(HybridType.Lynx, HybridUiType.POPUP, PopupGraType.BOTTOM));
        if (!ZeusTransformUtils.instanceOf(a2, PopupHybridParamVo.class)) {
            a2 = null;
        }
        return (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(a2, PopupHybridParamVo.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final Bundle a(Bundle bundle) {
        if (bundle != null && bundle.get("hybrid_web_vo") == null) {
            a.c("tag_hybrid_parse", "HybridParamHelper->checkFullScreenVo: webHybridParamVo is null");
            WebHybridParamVo a2 = a(bundle.getString("url"), null, bundle, 2, null);
            bundle.putParcelable("hybrid_web_vo", (Parcelable) ZeusTransformUtils.preCheckCast(a2, Parcelable.class, "com.byted.broadcast.lite"));
            bundle.putParcelable("hybrid_pop_vo", (Parcelable) ZeusTransformUtils.preCheckCast(a2 != null ? a2.getCommonHybridParam() : null, Parcelable.class, "com.byted.broadcast.lite"));
        }
        return bundle;
    }

    @JvmStatic
    public static final Bundle b(Bundle bundle) {
        if (bundle != null && bundle.get("hybrid_pop_vo") == null) {
            a.c("tag_hybrid_parse", "HybridParamHelper->checkFullScreenVo: webHybridParamVo is null");
            bundle.putParcelable("hybrid_pop_vo", (Parcelable) ZeusTransformUtils.preCheckCast(b(bundle.getString("url"), null, bundle, 2, null), Parcelable.class, "com.byted.broadcast.lite"));
        }
        return bundle;
    }

    @JvmStatic
    public static final Bundle c(Bundle bundle) {
        if (bundle == null) {
            return bundle;
        }
        Object obj = bundle.get("hybrid_pop_vo");
        Object obj2 = bundle.get("hybrid_lynx_vo");
        if (obj == null && obj2 == null) {
            a.c("tag_hybrid_parse", "HybridParamHelper->checkLynxFullVo: lynxHybridParamVo or commonVo is null");
            LynxHybridParamVo b2 = b(bundle.getString("url"), null, bundle, null, 10, null);
            bundle.putParcelable("hybrid_lynx_vo", (Parcelable) ZeusTransformUtils.preCheckCast(b2, Parcelable.class, "com.byted.broadcast.lite"));
            bundle.putParcelable("hybrid_pop_vo", (Parcelable) ZeusTransformUtils.preCheckCast(b2 != null ? b2.getF() : null, Parcelable.class, "com.byted.broadcast.lite"));
        }
        return bundle;
    }
}
