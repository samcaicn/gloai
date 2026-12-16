package com.android.ttcjpaysdk.base.ui;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJPayNewLoadingWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/CJPayNewLoadingWrapper;", "", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "loadingView", "Landroid/widget/ProgressBar;", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayNewLoadingWrapper {
    private final ProgressBar loadingView;

    public CJPayNewLoadingWrapper(View view) {
        Drawable drawable;
        l.d(view, "view");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_view, "id", "cj_pay_loading_view"));
        l.b(findViewById, "view.findViewById(R.id.cj_pay_loading_view)");
        ProgressBar progressBar = (ProgressBar) ZeusTransformUtils.preCheckCast(findViewById, ProgressBar.class, "com.byted.broadcast.lite");
        this.loadingView = progressBar;
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        boolean z = cJPaySettingsManager.getBrandPromotion().show_new_loading;
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        l.b(indeterminateDrawable, "loadingView.indeterminateDrawable");
        Rect bounds = indeterminateDrawable.getBounds();
        bounds = bounds == null ? new Rect() : bounds;
        if (z) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "view.context");
            drawable = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_gif_loading_animal, "drawable", "cj_pay_gif_loading_animal"));
        } else {
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context2, "view.context");
            drawable = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_bg_loading_circle, "drawable", "cj_pay_bg_loading_circle"));
        }
        progressBar.setIndeterminateDrawable(drawable);
        Drawable indeterminateDrawable2 = progressBar.getIndeterminateDrawable();
        l.b(indeterminateDrawable2, "loadingView.indeterminateDrawable");
        indeterminateDrawable2.setBounds(bounds);
        progressBar.setVisibility(4);
        progressBar.setVisibility(0);
        view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.base.ui.CJPayNewLoadingWrapper.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }
}
