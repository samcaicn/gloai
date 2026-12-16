package com.android.ttcjpaysdk.base.ui.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DyBrandLoadingView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0014\u001a\u00020\u0015J\r\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u0015J\u0010\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010\u001d\u001a\u00020\u0017J\u0006\u0010\u001e\u001a\u00020\u0015J\b\u0010\u001f\u001a\u00020\u0015H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/widget/DyBrandLoadingView;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "animator", "Landroid/animation/ValueAnimator;", "contextRef", "Ljava/lang/ref/WeakReference;", "dotsList", "", "Landroid/widget/ImageView;", "dyBrandLoading", "Landroid/widget/LinearLayout;", "loadingDialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "loadingMessage", "Landroid/widget/TextView;", "oldLoading", "Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTextLoadingView;", "hideLoading", "", "isShowing", "", "()Ljava/lang/Boolean;", "setLoadingBackground", "setLoadingMessage", "message", "", "showLoading", "showOldLoading", "startAnimation", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DyBrandLoadingView {
    private ValueAnimator animator;
    private WeakReference<Context> contextRef;
    private final List<ImageView> dotsList;
    private LinearLayout dyBrandLoading;
    private CJPayCommonDialog loadingDialog;
    private TextView loadingMessage;
    private CJPayTextLoadingView oldLoading;

    /* JADX WARN: Multi-variable type inference failed */
    public DyBrandLoadingView(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        List<ImageView> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.dotsList = list;
        WeakReference<Context> weakReference = new WeakReference<>(context2);
        this.contextRef = weakReference;
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
        if (context3 != null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from(context3), ZeusTransformUtils.mapRes(R.layout.cj_pay_dy_brand_loading_view_layout, "layout", "cj_pay_dy_brand_loading_view_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(it)\n…oading_view_layout, null)");
            View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dy_brand_loading_dot_iv1, "id", "dy_brand_loading_dot_iv1"));
            l.b(findViewById, "view.findViewById(R.id.dy_brand_loading_dot_iv1)");
            list.add(findViewById);
            View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dy_brand_loading_dot_iv2, "id", "dy_brand_loading_dot_iv2"));
            l.b(findViewById2, "view.findViewById(R.id.dy_brand_loading_dot_iv2)");
            list.add(findViewById2);
            View findViewById3 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dy_brand_loading_dot_iv3, "id", "dy_brand_loading_dot_iv3"));
            l.b(findViewById3, "view.findViewById(R.id.dy_brand_loading_dot_iv3)");
            list.add(findViewById3);
            this.loadingMessage = (TextView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.dy_brand_loading_message, "id", "dy_brand_loading_message")), TextView.class, "com.byted.broadcast.lite");
            this.dyBrandLoading = (LinearLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_douyin_brand_loading, "id", "cj_pay_douyin_brand_loading")), LinearLayout.class, "com.byted.broadcast.lite");
            this.oldLoading = (CJPayTextLoadingView) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_view, "id", "cj_pay_loading_view")), CJPayTextLoadingView.class, "com.byted.broadcast.lite");
            this.loadingDialog = new CJPayCommonDialog.DialogBuilder(context3, ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_Without_Layer, "style", "CJ_Pay_Dialog_Without_Layer")).setContentView(inflate).build();
        }
    }

    public final void setLoadingBackground() {
        Window window;
        CJPayCommonDialog cJPayCommonDialog = this.loadingDialog;
        if (cJPayCommonDialog == null || (window = cJPayCommonDialog.getWindow()) == null) {
            return;
        }
        window.setDimAmount(0.3f);
    }

    public final boolean showLoading() {
        CJPayCommonDialog cJPayCommonDialog;
        if (this.contextRef.get() != null && ZeusTransformUtils.instanceOf(this.contextRef.get(), Activity.class)) {
            Context context = this.contextRef.get();
            if (context == null) {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
            if (!((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing() && (cJPayCommonDialog = this.loadingDialog) != null && !cJPayCommonDialog.isShowing()) {
                CJPayCommonDialog cJPayCommonDialog2 = this.loadingDialog;
                if (cJPayCommonDialog2 != null) {
                    cJPayCommonDialog2.show();
                }
                LinearLayout linearLayout = this.dyBrandLoading;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                CJPayTextLoadingView cJPayTextLoadingView = this.oldLoading;
                if (cJPayTextLoadingView != null) {
                    cJPayTextLoadingView.setVisibility(8);
                }
                startAnimation();
                return true;
            }
        }
        return false;
    }

    public final void showOldLoading() {
        CJPayCommonDialog cJPayCommonDialog = this.loadingDialog;
        if (cJPayCommonDialog != null) {
            cJPayCommonDialog.show();
        }
        LinearLayout linearLayout = this.dyBrandLoading;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        CJPayTextLoadingView cJPayTextLoadingView = this.oldLoading;
        if (cJPayTextLoadingView != null) {
            cJPayTextLoadingView.setVisibility(0);
        }
        CJPayTextLoadingView cJPayTextLoadingView2 = this.oldLoading;
        if (cJPayTextLoadingView2 != null) {
            cJPayTextLoadingView2.show();
        }
    }

    public final void hideLoading() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        CJPayTextLoadingView cJPayTextLoadingView = this.oldLoading;
        if (cJPayTextLoadingView != null) {
            cJPayTextLoadingView.hide();
        }
        if (this.contextRef.get() == null || !ZeusTransformUtils.instanceOf(this.contextRef.get(), Activity.class)) {
            return;
        }
        Context context = this.contextRef.get();
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing()) {
            return;
        }
        try {
            CJPayCommonDialog cJPayCommonDialog = this.loadingDialog;
            if (cJPayCommonDialog != null) {
                cJPayCommonDialog.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setLoadingMessage(String message) {
        Object preCheckCast;
        Resources resources;
        TextView textView = this.loadingMessage;
        if (textView != null) {
            String str = null;
            if (message != null) {
                if (!(((CharSequence) ZeusTransformUtils.preCheckCast(message, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                    message = null;
                }
                if (message != null) {
                    preCheckCast = ZeusTransformUtils.preCheckCast(message, CharSequence.class, "com.byted.broadcast.lite");
                    textView.setText((CharSequence) preCheckCast);
                }
            }
            Context context = (Context) ZeusTransformUtils.preCheckCast(this.contextRef.get(), Context.class, "com.byted.broadcast.lite");
            if (context != null && (resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) != null) {
                str = resources.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_dy_pay, "string", "cj_pay_dy_pay"));
            }
            preCheckCast = ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            textView.setText((CharSequence) preCheckCast);
        }
    }

    public final Boolean isShowing() {
        CJPayCommonDialog cJPayCommonDialog = this.loadingDialog;
        if (cJPayCommonDialog != null) {
            return Boolean.valueOf(cJPayCommonDialog.isShowing());
        }
        return null;
    }

    private final void startAnimation() {
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 3);
        ofInt.setDuration(750L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.ttcjpaysdk.base.ui.widget.DyBrandLoadingView$startAnimation$$inlined$apply$lambda$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                List list;
                WeakReference weakReference;
                List list2;
                WeakReference weakReference2;
                Resources resources;
                Resources resources2;
                WeakReference weakReference3;
                List list3;
                WeakReference weakReference4;
                Resources resources3;
                Resources resources4;
                list = DyBrandLoadingView.this.dotsList;
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(it.next(), ImageView.class, "com.byted.broadcast.lite");
                    Drawable drawable = null;
                    if (Build.VERSION.SDK_INT >= 16) {
                        weakReference = DyBrandLoadingView.this.contextRef;
                        Context context = (Context) ZeusTransformUtils.preCheckCast(weakReference.get(), Context.class, "com.byted.broadcast.lite");
                        imageView.setBackground((context == null || (resources2 = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null) ? null : resources2.getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_dy_brand_loading_dot, "drawable", "cj_pay_dy_brand_loading_dot")));
                        l.b(valueAnimator, "it");
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if (animatedValue == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                        if (intValue >= 0 && 2 >= intValue) {
                            list2 = DyBrandLoadingView.this.dotsList;
                            Object animatedValue2 = valueAnimator.getAnimatedValue();
                            if (animatedValue2 != null) {
                                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(list2.get(((Integer) ZeusTransformUtils.preCheckCast(animatedValue2, Integer.class, "com.byted.broadcast.lite")).intValue()), ImageView.class, "com.byted.broadcast.lite");
                                weakReference2 = DyBrandLoadingView.this.contextRef;
                                Context context2 = (Context) ZeusTransformUtils.preCheckCast(weakReference2.get(), Context.class, "com.byted.broadcast.lite");
                                if (context2 != null && (resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) != null) {
                                    drawable = resources.getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_dy_brand_loading_dot_white, "drawable", "cj_pay_dy_brand_loading_dot_white"));
                                }
                                imageView2.setBackground(drawable);
                            } else {
                                throw new u("null cannot be cast to non-null type kotlin.Int");
                            }
                        }
                    } else {
                        weakReference3 = DyBrandLoadingView.this.contextRef;
                        Context context3 = (Context) ZeusTransformUtils.preCheckCast(weakReference3.get(), Context.class, "com.byted.broadcast.lite");
                        imageView.setBackgroundDrawable((context3 == null || (resources4 = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite")) == null) ? null : resources4.getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_dy_brand_loading_dot, "drawable", "cj_pay_dy_brand_loading_dot")));
                        l.b(valueAnimator, "it");
                        Object animatedValue3 = valueAnimator.getAnimatedValue();
                        if (animatedValue3 == null) {
                            throw new u("null cannot be cast to non-null type kotlin.Int");
                        }
                        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue3, Integer.class, "com.byted.broadcast.lite")).intValue();
                        if (intValue2 >= 0 && 2 >= intValue2) {
                            list3 = DyBrandLoadingView.this.dotsList;
                            Object animatedValue4 = valueAnimator.getAnimatedValue();
                            if (animatedValue4 == null) {
                                throw new u("null cannot be cast to non-null type kotlin.Int");
                            }
                            ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(list3.get(((Integer) ZeusTransformUtils.preCheckCast(animatedValue4, Integer.class, "com.byted.broadcast.lite")).intValue()), ImageView.class, "com.byted.broadcast.lite");
                            weakReference4 = DyBrandLoadingView.this.contextRef;
                            Context context4 = (Context) ZeusTransformUtils.preCheckCast(weakReference4.get(), Context.class, "com.byted.broadcast.lite");
                            if (context4 != null && (resources3 = ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite")) != null) {
                                drawable = resources3.getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_dy_brand_loading_dot_white, "drawable", "cj_pay_dy_brand_loading_dot_white"));
                            }
                            imageView3.setBackgroundDrawable(drawable);
                        }
                    }
                }
            }
        }, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        this.animator = ofInt;
        if (ofInt != null) {
            ofInt.start();
        }
    }
}
