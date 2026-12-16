package com.android.ttcjpaysdk.base.ui.Utils;

import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.ui.widget.DyBrandLoadingView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayDyBrandLoadingUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/Utils/CJPayDyBrandLoadingUtils;", "", "()V", "dyBrandLoadingView", "Lcom/android/ttcjpaysdk/base/ui/widget/DyBrandLoadingView;", "hideLoading", "", "showLoading", "", "context", "Landroid/content/Context;", "loadingMessage", "", "showOldLoading", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayDyBrandLoadingUtils {
    public static final CJPayDyBrandLoadingUtils INSTANCE = new CJPayDyBrandLoadingUtils();
    private static DyBrandLoadingView dyBrandLoadingView;

    private CJPayDyBrandLoadingUtils() {
    }

    public static /* synthetic */ boolean showLoading$default(CJPayDyBrandLoadingUtils cJPayDyBrandLoadingUtils, Context context, String str, int i, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            str = "";
        }
        return cJPayDyBrandLoadingUtils.showLoading(context2, str);
    }

    public final boolean showLoading(Context context, String loadingMessage) {
        DyBrandLoadingView dyBrandLoadingView2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        if (!cJPaySettingsManager.getBrandPromotion().show_new_loading || context2 == null || !ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            return false;
        }
        DyBrandLoadingView dyBrandLoadingView3 = dyBrandLoadingView;
        if (dyBrandLoadingView3 != null) {
            if (l.a(dyBrandLoadingView3 != null ? dyBrandLoadingView3.isShowing() : null, true) && (dyBrandLoadingView2 = dyBrandLoadingView) != null) {
                dyBrandLoadingView2.hideLoading();
            }
            dyBrandLoadingView = (DyBrandLoadingView) ZeusTransformUtils.preCheckCast((Object) null, DyBrandLoadingView.class, "com.byted.broadcast.lite");
        }
        DyBrandLoadingView dyBrandLoadingView4 = new DyBrandLoadingView(context2);
        dyBrandLoadingView = dyBrandLoadingView4;
        if (dyBrandLoadingView4 != null) {
            dyBrandLoadingView4.setLoadingMessage(loadingMessage);
        }
        DyBrandLoadingView dyBrandLoadingView5 = dyBrandLoadingView;
        if (dyBrandLoadingView5 != null) {
            return dyBrandLoadingView5.showLoading();
        }
        return false;
    }

    public final void showOldLoading(Context context) {
        DyBrandLoadingView dyBrandLoadingView2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || !ZeusTransformUtils.instanceOf(context2, Activity.class)) {
            return;
        }
        DyBrandLoadingView dyBrandLoadingView3 = dyBrandLoadingView;
        if (dyBrandLoadingView3 != null) {
            if (l.a(dyBrandLoadingView3 != null ? dyBrandLoadingView3.isShowing() : null, true) && (dyBrandLoadingView2 = dyBrandLoadingView) != null) {
                dyBrandLoadingView2.hideLoading();
            }
            dyBrandLoadingView = (DyBrandLoadingView) ZeusTransformUtils.preCheckCast((Object) null, DyBrandLoadingView.class, "com.byted.broadcast.lite");
        }
        DyBrandLoadingView dyBrandLoadingView4 = new DyBrandLoadingView(context2);
        dyBrandLoadingView = dyBrandLoadingView4;
        if (dyBrandLoadingView4 != null) {
            dyBrandLoadingView4.showOldLoading();
        }
    }

    public final void hideLoading() {
        DyBrandLoadingView dyBrandLoadingView2 = dyBrandLoadingView;
        if (dyBrandLoadingView2 != null) {
            dyBrandLoadingView2.hideLoading();
        }
        dyBrandLoadingView = (DyBrandLoadingView) ZeusTransformUtils.preCheckCast((Object) null, DyBrandLoadingView.class, "com.byted.broadcast.lite");
    }
}
