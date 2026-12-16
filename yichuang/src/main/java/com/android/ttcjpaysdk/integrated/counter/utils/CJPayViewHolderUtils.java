package com.android.ttcjpaysdk.integrated.counter.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CJPayViewHolderUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayViewHolderUtils;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayViewHolderUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CJPayViewHolderUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J(\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bJ \u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006JL\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0006JB\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000bJ\u001e\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018J6\u0010+\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010J\u0016\u0010.\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eJ\u001e\u0010/\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u00100\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000e¨\u00061"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayViewHolderUtils$Companion;", "", "()V", "loadImage", "", "url", "", "view", "Landroid/widget/ImageView;", "maskView", "isEnable", "", "setIconSize", "iconLayout", "Landroid/view/ViewGroup;", "iconView", "Landroid/view/View;", "iconMaskView", "size", "", "setIconUrl", "setRecommendView", "context", "Landroid/content/Context;", "Landroid/widget/TextView;", "mark", "setSubTitleAndSubIcon", "subTitleView", "subTitleIconView", "subIconStr", "subTitleStr", "maxWidth", "isInsufficientCard", "balanceSubTitleStr", "setTitleWithEllipsize", "titleView", "recommendView", "title", "space", "", "isEllipsizeMiddle", "setTitleWithFakeBold", "isFakeBold", "updateDouYinIconSize", "paymentMethodInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "updateIESIconSize", "updateIconSize", "updateNewIESIconSize", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void setIconSize(ViewGroup iconLayout, View iconView, View iconMaskView, int size) {
            l.d(iconLayout, "iconLayout");
            l.d(iconView, "iconView");
            l.d(iconMaskView, "iconMaskView");
            if (size <= 0) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = iconLayout.getLayoutParams();
            layoutParams.height = size;
            layoutParams.width = size;
            ViewGroup.LayoutParams layoutParams2 = iconView.getLayoutParams();
            layoutParams2.height = size;
            layoutParams2.width = size;
            ViewGroup.LayoutParams layoutParams3 = iconMaskView.getLayoutParams();
            layoutParams3.height = size;
            layoutParams3.width = size;
        }

        public final void updateIconSize(Context context, PaymentMethodInfo paymentMethodInfo, ViewGroup iconLayout) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(paymentMethodInfo, "paymentMethodInfo");
            l.d(iconLayout, "iconLayout");
            ViewGroup.LayoutParams layoutParams = iconLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if ((!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.title, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.mark, CharSequence.class, "com.byted.broadcast.lite"))) && (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.sub_title, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.sub_title_icon, CharSequence.class, "com.byted.broadcast.lite")))) {
                layoutParams2.setMargins(CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 18.0f), CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 18.0f));
            } else {
                layoutParams2.setMargins(CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 16.0f));
            }
        }

        public final void updateDouYinIconSize(Context context, PaymentMethodInfo paymentMethodInfo, ViewGroup iconLayout, View iconView, View iconMaskView, View subTitleView) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(paymentMethodInfo, "paymentMethodInfo");
            l.d(iconLayout, "iconLayout");
            l.d(iconView, "iconView");
            l.d(iconMaskView, "iconMaskView");
            l.d(subTitleView, "subTitleView");
            ViewGroup.LayoutParams layoutParams = iconLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite");
            ViewGroup.LayoutParams layoutParams3 = iconView.getLayoutParams();
            if (layoutParams3 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            ViewGroup.LayoutParams layoutParams5 = iconMaskView.getLayoutParams();
            if (layoutParams5 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams5, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.sub_title, CharSequence.class, "com.byted.broadcast.lite"))) {
                layoutParams2.setMargins(CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 14.0f), CJPayBasicUtils.dipToPX(context2, 8.0f), CJPayBasicUtils.dipToPX(context2, 14.0f));
                return;
            }
            ViewGroup.LayoutParams layoutParams7 = subTitleView.getLayoutParams();
            if (layoutParams7 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams7, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = CJPayBasicUtils.dipToPX(context2, 6.0f);
            layoutParams4.gravity = 16;
            layoutParams6.gravity = 16;
            layoutParams2.height = CJPayBasicUtils.dipToPX(context2, 40.0f);
            layoutParams2.setMargins(CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 12.0f), CJPayBasicUtils.dipToPX(context2, 8.0f), CJPayBasicUtils.dipToPX(context2, 12.0f));
        }

        public final void updateIESIconSize(Context context, ViewGroup iconLayout) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(iconLayout, "iconLayout");
            ViewGroup.LayoutParams layoutParams = iconLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 12.0f), CJPayBasicUtils.dipToPX(context2, 4.0f), CJPayBasicUtils.dipToPX(context2, 12.0f));
        }

        public final void updateNewIESIconSize(Context context, ViewGroup iconLayout) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(iconLayout, "iconLayout");
            ViewGroup.LayoutParams layoutParams = iconLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 16.0f), CJPayBasicUtils.dipToPX(context2, 8.0f), CJPayBasicUtils.dipToPX(context2, 16.0f));
        }

        public final void setIconUrl(ImageView iconView, ImageView iconMaskView, String url, boolean isEnable) {
            l.d(iconView, "iconView");
            l.d(iconMaskView, "iconMaskView");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"))) {
                iconView.setTag(url);
                iconMaskView.setTag(url);
                ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).loadImage(url, iconView, iconMaskView, isEnable);
            } else {
                iconView.setTag(null);
                iconMaskView.setTag(null);
                iconView.setImageBitmap(null);
                iconMaskView.setVisibility(8);
            }
        }

        public final void loadImage(final String url, final ImageView view, final ImageView maskView, final boolean isEnable) {
            l.d(view, "view");
            l.d(maskView, "maskView");
            view.setImageBitmap(null);
            view.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_bg_payment_icon_unable, "drawable", "cj_pay_bg_payment_icon_unable"));
            ImageLoader.INSTANCE.getInstance().loadImage(url, (ImageLoader.OnImageLoaderStatusListener) ZeusTransformUtils.preCheckCast(new ImageLoader.OnImageLoaderStatusListener() { // from class: com.android.ttcjpaysdk.integrated.counter.utils.CJPayViewHolderUtils$Companion$loadImage$1
                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadSuccess(Bitmap bitmap) {
                    if (l.a(url, view.getTag())) {
                        view.setImageBitmap(bitmap);
                        view.setVisibility(0);
                        if (l.a(url, maskView.getTag())) {
                            if (isEnable) {
                                maskView.setVisibility(8);
                            } else {
                                maskView.setVisibility(0);
                            }
                        }
                    }
                }

                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadError(Bitmap bitmap) {
                    view.setVisibility(8);
                    view.setImageBitmap(null);
                }
            }, ImageLoader.OnImageLoaderStatusListener.class, "com.byted.broadcast.lite"));
        }

        public final boolean setTitleWithEllipsize(Context context, TextView titleView, TextView recommendView, String title, String mark, float space, boolean isEllipsizeMiddle) {
            int i;
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(titleView, "titleView");
            l.d(recommendView, "recommendView");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"))) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(mark, CharSequence.class, "com.byted.broadcast.lite"))) {
                    i = 0;
                } else {
                    int measureText = (int) recommendView.getPaint().measureText(mark);
                    if (measureText > CJPayBasicUtils.dipToPX(context2, 120.0f)) {
                        measureText = CJPayBasicUtils.dipToPX(context2, 120.0f);
                    }
                    i = measureText + CJPayBasicUtils.dipToPX(context2, 8.0f);
                }
                int screenWidth = (CJPayBasicUtils.getScreenWidth(context2) - i) - CJPayBasicUtils.dipToPX(context2, space);
                titleView.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
                titleView.setVisibility(0);
                titleView.setMaxWidth(screenWidth);
                if (isEllipsizeMiddle) {
                    titleView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                } else {
                    titleView.setEllipsize(TextUtils.TruncateAt.END);
                }
                titleView.setSingleLine(true);
            } else {
                titleView.setVisibility(8);
            }
            return false;
        }

        public final void setRecommendView(Context context, TextView view, String mark) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(view, "view");
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(mark, CharSequence.class, "com.byted.broadcast.lite"))) {
                view.setMaxWidth(CJPayBasicUtils.dipToPX(context2, 120.0f));
                view.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                view.setSingleLine(true);
                view.setVisibility(0);
                view.setText((CharSequence) ZeusTransformUtils.preCheckCast(mark, CharSequence.class, "com.byted.broadcast.lite"));
                return;
            }
            view.setVisibility(8);
        }

        public final boolean setSubTitleAndSubIcon(Context context, TextView subTitleView, TextView subTitleIconView, String subIconStr, String subTitleStr, int maxWidth, boolean isInsufficientCard, String balanceSubTitleStr) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(subTitleView, "subTitleView");
            l.d(subTitleIconView, "subTitleIconView");
            if (isInsufficientCard) {
                subTitleIconView.setVisibility(8);
                subTitleView.setVisibility(0);
                subTitleView.setMaxWidth(maxWidth);
                subTitleView.setEllipsize(TextUtils.TruncateAt.END);
                subTitleView.setSingleLine(true);
                subTitleView.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_card_insufficient, "string", "cj_pay_card_insufficient")), CharSequence.class, "com.byted.broadcast.lite"));
                return false;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(balanceSubTitleStr, CharSequence.class, "com.byted.broadcast.lite"))) {
                subTitleIconView.setVisibility(8);
                subTitleView.setVisibility(0);
                subTitleView.setMaxWidth(maxWidth);
                subTitleView.setEllipsize(TextUtils.TruncateAt.END);
                subTitleView.setSingleLine(true);
                subTitleView.setText((CharSequence) ZeusTransformUtils.preCheckCast(balanceSubTitleStr, CharSequence.class, "com.byted.broadcast.lite"));
                return false;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(subIconStr, CharSequence.class, "com.byted.broadcast.lite"))) {
                subTitleView.setVisibility(8);
                subTitleIconView.setVisibility(0);
                subTitleIconView.setMaxWidth(maxWidth);
                subTitleIconView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                subTitleIconView.setSingleLine(true);
                subTitleIconView.setText((CharSequence) ZeusTransformUtils.preCheckCast(subIconStr, CharSequence.class, "com.byted.broadcast.lite"));
                return false;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(subTitleStr, CharSequence.class, "com.byted.broadcast.lite"))) {
                subTitleIconView.setVisibility(8);
                subTitleView.setVisibility(0);
                subTitleView.setMaxWidth(maxWidth);
                subTitleView.setEllipsize(TextUtils.TruncateAt.END);
                subTitleView.setSingleLine(true);
                subTitleView.setText((CharSequence) ZeusTransformUtils.preCheckCast(subTitleStr, CharSequence.class, "com.byted.broadcast.lite"));
                return false;
            }
            subTitleView.setVisibility(8);
            subTitleIconView.setVisibility(8);
            return true;
        }

        public final void setTitleWithFakeBold(boolean isFakeBold, TextView titleView, TextView subTitleView) {
            l.d(titleView, "titleView");
            l.d(subTitleView, "subTitleView");
            TextPaint paint = titleView.getPaint();
            l.b(paint, "titleView.paint");
            paint.setFakeBoldText(isFakeBold);
            TextPaint paint2 = subTitleView.getPaint();
            l.b(paint2, "subTitleView.paint");
            paint2.setFakeBoldText(isFakeBold);
        }
    }
}
