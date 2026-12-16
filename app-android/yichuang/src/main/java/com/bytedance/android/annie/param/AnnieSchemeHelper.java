package com.bytedance.android.annie.param;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.android.annie.scheme.convert.HybridType;
import com.bytedance.android.annie.scheme.convert.HybridTypeParam;
import com.bytedance.android.annie.scheme.convert.HybridUiType;
import com.bytedance.android.annie.scheme.convert.ParamsContext;
import com.bytedance.android.annie.scheme.convert.PopupGraType;
import com.bytedance.android.annie.scheme.convert.factory.HybridParamsFactory;
import com.bytedance.android.annie.scheme.helper.HybridParamHelper;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.scheme.vo.FragmentParamVo;
import com.bytedance.android.annie.scheme.vo.LynxHybridParamVo;
import com.bytedance.android.annie.scheme.vo.PageType;
import com.bytedance.android.annie.scheme.vo.PopupHybridParamVo;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.bytedance.android.annie.util.DebugUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: AnnieSchemeHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u001c\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J>\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002¨\u0006 "}, d2 = {"Lcom/bytedance/android/annie/param/AnnieSchemeHelper;", "", "()V", "convertFragmentParam2CardParam", "Lcom/bytedance/android/annie/scheme/vo/CardParamVo;", "fragmentParamVo", "Lcom/bytedance/android/annie/scheme/vo/FragmentParamVo;", "pageType", "Lcom/bytedance/android/annie/scheme/vo/PageType;", "convertPopupParam2FragmentParam", "popupHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/PopupHybridParamVo;", "hideStatusBar", "", "getFallbackBasicWebParamVo", "Lcom/bytedance/android/annie/scheme/vo/WebHybridParamVo;", "url", "", "getHybridCardParamByScheme", "uri", "Landroid/net/Uri;", "bundle", "Landroid/os/Bundle;", "getHybridFragmentParamsByScheme", "Landroid/os/Parcelable;", "getHybridType", "Lcom/bytedance/android/annie/scheme/convert/HybridType;", "getPopupHybridParamByScheme", "getPopupHybridParamVo", "hybridType", "popGraType", "Lcom/bytedance/android/annie/scheme/convert/PopupGraType;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.g.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieSchemeHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieSchemeHelper f1459a = new AnnieSchemeHelper();

    private AnnieSchemeHelper() {
    }

    @JvmStatic
    public static final Parcelable a(Uri uri, Bundle bundle) {
        BaseHybridParamVo commonHybridParam;
        BaseHybridParamVo commonHybridParam2;
        l.d(uri, "uri");
        HybridType b2 = f1459a.b(uri);
        String queryParameter = uri.getQueryParameter("url");
        if (b2 == HybridType.Lynx) {
            LynxHybridParamVo b3 = HybridParamHelper.b(queryParameter, uri, bundle, null, 8, null);
            if (b3 != null && (commonHybridParam2 = b3.getCommonHybridParam()) != null) {
                commonHybridParam2.f(true);
            }
            return (Parcelable) ZeusTransformUtils.preCheckCast(new FragmentParamVo(b3, null, b3 != null ? b3.getCommonHybridParam() : null), Parcelable.class, "com.byted.broadcast.lite");
        }
        WebHybridParamVo b4 = HybridParamHelper.b(queryParameter, uri, bundle);
        if (b4 != null && (commonHybridParam = b4.getCommonHybridParam()) != null) {
            commonHybridParam.f(true);
        }
        return (Parcelable) ZeusTransformUtils.preCheckCast(new FragmentParamVo(null, b4, b4 != null ? b4.getCommonHybridParam() : null), Parcelable.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final CardParamVo b(Uri uri, Bundle bundle) {
        BaseHybridParamVo commonHybridParam;
        BaseHybridParamVo commonHybridParam2;
        l.d(uri, "uri");
        HybridType b2 = f1459a.b(uri);
        String queryParameter = uri.getQueryParameter("url");
        if (b2 == HybridType.Lynx) {
            LynxHybridParamVo b3 = HybridParamHelper.b(queryParameter, uri, bundle, null, 8, null);
            if (b3 != null && (commonHybridParam2 = b3.getCommonHybridParam()) != null) {
                commonHybridParam2.f(true);
            }
            return new CardParamVo(b3, null, PageType.CARD);
        }
        WebHybridParamVo b4 = HybridParamHelper.b(queryParameter, uri, bundle);
        if (b4 != null && (commonHybridParam = b4.getCommonHybridParam()) != null) {
            commonHybridParam.f(true);
        }
        return new CardParamVo(null, b4, PageType.CARD);
    }

    @JvmStatic
    public static final PopupHybridParamVo a(Uri uri) {
        l.d(uri, "uri");
        if (!l.a("popup", uri.getQueryParameter("type"))) {
            DebugUtils.f1580a.a("Scheme params type error");
        }
        AnnieSchemeHelper annieSchemeHelper = f1459a;
        return a(annieSchemeHelper, annieSchemeHelper.b(uri), l.a("bottom", uri.getQueryParameter("gravity")) ? PopupGraType.BOTTOM : PopupGraType.OTHER, uri.getQueryParameter("url"), uri, null, 16, null);
    }

    private final HybridType b(Uri uri) {
        String queryParameter = uri.getQueryParameter("hybrid_type");
        return queryParameter != null ? l.a("lynx", queryParameter) ? HybridType.Lynx : HybridType.H5 : l.a("webcast_lynxview", uri.getHost()) ? HybridType.Lynx : HybridType.H5;
    }

    @JvmStatic
    public static final WebHybridParamVo a(String str) {
        l.d(str, "url");
        Uri parse = Uri.parse("sslocal://webcast_webview?type=card&hybrid_type=h5&url=" + Uri.encode(str));
        return HybridParamHelper.b(parse.getQueryParameter("url"), parse, null);
    }

    static /* synthetic */ PopupHybridParamVo a(AnnieSchemeHelper annieSchemeHelper, HybridType hybridType, PopupGraType popupGraType, String str, Uri uri, Bundle bundle, int i, Object obj) {
        if ((i & 4) != 0) {
            str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        String str2 = str;
        if ((i & 8) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, "com.byted.broadcast.lite");
        }
        Uri uri2 = uri;
        if ((i & 16) != 0) {
            bundle = (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, "com.byted.broadcast.lite");
        }
        return annieSchemeHelper.a(hybridType, popupGraType, str2, uri2, bundle);
    }

    private final PopupHybridParamVo a(HybridType hybridType, PopupGraType popupGraType, String str, Uri uri, Bundle bundle) {
        Parcelable a2 = HybridParamsFactory.a(new ParamsContext(str, uri, bundle, null, 8, null), new HybridTypeParam(hybridType, HybridUiType.POPUP, popupGraType));
        if (!ZeusTransformUtils.instanceOf(a2, PopupHybridParamVo.class)) {
            a2 = null;
        }
        return (PopupHybridParamVo) ZeusTransformUtils.preCheckCast(a2, PopupHybridParamVo.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final CardParamVo a(FragmentParamVo fragmentParamVo, PageType pageType) {
        l.d(fragmentParamVo, "fragmentParamVo");
        l.d(pageType, "pageType");
        return new CardParamVo(fragmentParamVo.getF1564a(), WebHybridParamVo.f1576a.a(fragmentParamVo.getF1566c()), pageType);
    }

    @JvmStatic
    public static final FragmentParamVo a(PopupHybridParamVo popupHybridParamVo, boolean z) {
        l.d(popupHybridParamVo, "popupHybridParamVo");
        BaseHybridParamVo commonHybridParam = popupHybridParamVo.getCommonHybridParam();
        if (commonHybridParam != null) {
            commonHybridParam.f(false);
        }
        if (commonHybridParam != null) {
            commonHybridParam.e(true);
        }
        if (commonHybridParam != null) {
            commonHybridParam.d(true);
        }
        if (commonHybridParam != null) {
            commonHybridParam.a(z);
        }
        if (popupHybridParamVo.getEnablePullUp()) {
            if (commonHybridParam != null) {
                commonHybridParam.c(popupHybridParamVo.getUpCloseIconPosition() != -1);
            }
            if (commonHybridParam != null) {
                commonHybridParam.g(popupHybridParamVo.getUpCloseIconPosition() == 1);
            }
            if (commonHybridParam != null) {
                commonHybridParam.h(true);
            }
        }
        return new FragmentParamVo(popupHybridParamVo.getLynxHybridParamVo(), WebHybridParamVo.f1576a.a(popupHybridParamVo.getCommonHybridParam()), commonHybridParam);
    }
}
