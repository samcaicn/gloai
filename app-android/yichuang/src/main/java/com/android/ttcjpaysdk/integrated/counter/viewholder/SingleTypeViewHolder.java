package com.android.ttcjpaysdk.integrated.counter.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.theme.widget.CJPayCircleCheckBox;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayViewHolderUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.k;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: SingleTypeViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000201H\u0014J\u0010\u00105\u001a\u0002062\u0006\u00100\u001a\u000201H\u0004J\u0012\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000109H\u0002J\b\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020;H\u0016J\b\u0010=\u001a\u00020;H\u0016J\u0010\u0010>\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0016J\u0010\u0010?\u001a\u00020/2\u0006\u0010@\u001a\u000206H\u0002J\u0018\u0010A\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u0010B\u001a\u000206H\u0002J\u0010\u0010C\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0019X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\bR\u0014\u0010\u001e\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\bR\u0014\u0010 \u001a\u00020!X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020%X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0014\u0010*\u001a\u00020%X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0014\u0010,\u001a\u00020%X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010'¨\u0006D"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/viewholder/SingleTypeViewHolder;", "Lcom/android/ttcjpaysdk/integrated/counter/viewholder/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "arrowView", "Landroid/widget/ImageView;", "getArrowView", "()Landroid/widget/ImageView;", "checkboxView", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCircleCheckBox;", "getCheckboxView", "()Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCircleCheckBox;", "contentLayout", "Landroid/widget/LinearLayout;", "getContentLayout", "()Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "dividerView", "getDividerView", "()Landroid/view/View;", "iconLayout", "Landroid/widget/FrameLayout;", "getIconLayout", "()Landroid/widget/FrameLayout;", "iconMaskView", "getIconMaskView", "iconView", "getIconView", "loadingView", "Landroid/widget/ProgressBar;", "getLoadingView", "()Landroid/widget/ProgressBar;", "recommendView", "Landroid/widget/TextView;", "getRecommendView", "()Landroid/widget/TextView;", "subTitleView", "getSubTitleView", "subTitleViewIcon", "getSubTitleViewIcon", "titleView", "getTitleView", "bindData", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "getClickListener", "Landroid/view/View$OnClickListener;", "paymentMethodInfo", "getIsEnable", "", "getIsInsufficient", "cardNo", "", "getSubTitleColorRes", "", "getTitleColorRes", "getUnableColorRes", "loaderIcon", "updateLoading", "isLoading", "updateViewEnableColor", "subTitleColorSameToTitle", "updateViewForFromType", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SingleTypeViewHolder extends BaseViewHolder {
    private final ImageView arrowView;
    private final CJPayCircleCheckBox checkboxView;
    private final LinearLayout contentLayout;
    private final Context context;
    private final View dividerView;
    private final FrameLayout iconLayout;
    private final ImageView iconMaskView;
    private final ImageView iconView;
    private final ProgressBar loadingView;
    private final TextView recommendView;
    private final TextView subTitleView;
    private final TextView subTitleViewIcon;
    private final TextView titleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleTypeViewHolder(View view) {
        super(view);
        l.d(view, "itemView");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "itemView.context");
        this.context = ZeusTransformUtils.wrapperContext(context, "com.byted.broadcast.lite");
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_icon_layout, "id", "cj_pay_payment_method_icon_layout"));
        l.b(findViewById, "itemView.findViewById(R.…yment_method_icon_layout)");
        this.iconLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_icon, "id", "cj_pay_payment_method_icon"));
        l.b(findViewById2, "itemView.findViewById(R.…_pay_payment_method_icon)");
        this.iconView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_icon_unable_mask, "id", "cj_pay_payment_method_icon_unable_mask"));
        l.b(findViewById3, "itemView.findViewById(R.…_method_icon_unable_mask)");
        this.iconMaskView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite");
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_content_layout, "id", "cj_pay_payment_method_content_layout"));
        l.b(findViewById4, "itemView.findViewById(R.…nt_method_content_layout)");
        this.contentLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById4, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_title, "id", "cj_pay_payment_method_title"));
        l.b(findViewById5, "itemView.findViewById(R.…pay_payment_method_title)");
        this.titleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_recommend_icon, "id", "cj_pay_payment_method_recommend_icon"));
        l.b(findViewById6, "itemView.findViewById(R.…nt_method_recommend_icon)");
        this.recommendView = (TextView) ZeusTransformUtils.preCheckCast(findViewById6, TextView.class, "com.byted.broadcast.lite");
        View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_sub_title, "id", "cj_pay_payment_method_sub_title"));
        l.b(findViewById7, "itemView.findViewById(R.…payment_method_sub_title)");
        this.subTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById7, TextView.class, "com.byted.broadcast.lite");
        View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_sub_title_icon, "id", "cj_pay_payment_method_sub_title_icon"));
        l.b(findViewById8, "itemView.findViewById(R.…nt_method_sub_title_icon)");
        this.subTitleViewIcon = (TextView) ZeusTransformUtils.preCheckCast(findViewById8, TextView.class, "com.byted.broadcast.lite");
        View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_arrow, "id", "cj_pay_payment_method_arrow"));
        l.b(findViewById9, "itemView.findViewById(R.…pay_payment_method_arrow)");
        this.arrowView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById9, ImageView.class, "com.byted.broadcast.lite");
        View findViewById10 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_loading, "id", "cj_pay_payment_method_loading"));
        l.b(findViewById10, "itemView.findViewById(R.…y_payment_method_loading)");
        this.loadingView = (ProgressBar) ZeusTransformUtils.preCheckCast(findViewById10, ProgressBar.class, "com.byted.broadcast.lite");
        View findViewById11 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_checkbox, "id", "cj_pay_payment_method_checkbox"));
        l.b(findViewById11, "itemView.findViewById(R.…_payment_method_checkbox)");
        this.checkboxView = (CJPayCircleCheckBox) ZeusTransformUtils.preCheckCast(findViewById11, CJPayCircleCheckBox.class, "com.byted.broadcast.lite");
        View findViewById12 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_bottom_divider, "id", "cj_pay_bottom_divider"));
        l.b(findViewById12, "itemView.findViewById(R.id.cj_pay_bottom_divider)");
        this.dividerView = findViewById12;
    }

    public final Context getContext() {
        return this.context;
    }

    public final FrameLayout getIconLayout() {
        return this.iconLayout;
    }

    public final ImageView getIconView() {
        return this.iconView;
    }

    public final ImageView getIconMaskView() {
        return this.iconMaskView;
    }

    public final LinearLayout getContentLayout() {
        return this.contentLayout;
    }

    public final TextView getTitleView() {
        return this.titleView;
    }

    public final TextView getRecommendView() {
        return this.recommendView;
    }

    public final TextView getSubTitleView() {
        return this.subTitleView;
    }

    public final TextView getSubTitleViewIcon() {
        return this.subTitleViewIcon;
    }

    public final ImageView getArrowView() {
        return this.arrowView;
    }

    public final ProgressBar getLoadingView() {
        return this.loadingView;
    }

    public final CJPayCircleCheckBox getCheckboxView() {
        return this.checkboxView;
    }

    public final View getDividerView() {
        return this.dividerView;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.viewholder.BaseViewHolder
    public void bindData(PaymentMethodInfo info) {
        String str;
        List a2;
        l.d(info, "info");
        super.bindData(info);
        CJPayViewHolderUtils.INSTANCE.setIconSize((ViewGroup) ZeusTransformUtils.preCheckCast(this.iconLayout, ViewGroup.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.iconView, View.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.iconMaskView, View.class, "com.byted.broadcast.lite"), CJPayBasicUtils.dipToPX(this.context, 24.0f));
        loaderIcon(info);
        if ((!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.title, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.mark, CharSequence.class, "com.byted.broadcast.lite"))) && (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.sub_title, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.sub_title_icon, CharSequence.class, "com.byted.broadcast.lite")))) {
            ViewGroup.LayoutParams layoutParams = this.iconLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 18.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 18.0f));
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.iconLayout.getLayoutParams();
            if (layoutParams2 == null) {
                throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            }
            ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f));
        }
        boolean titleWithEllipsize = CJPayViewHolderUtils.INSTANCE.setTitleWithEllipsize(this.context, this.titleView, this.recommendView, info.title, info.mark, 120.0f, l.a("quickpay", info.paymentType));
        CJPayViewHolderUtils.INSTANCE.setRecommendView(this.context, this.recommendView, info.mark);
        CJPayViewHolderUtils.Companion companion = CJPayViewHolderUtils.INSTANCE;
        Context context = this.context;
        TextView textView = this.subTitleView;
        TextView textView2 = this.subTitleViewIcon;
        String str2 = info.sub_title_icon;
        String str3 = info.sub_title;
        int screenWidth = CJPayBasicUtils.getScreenWidth(this.context) - CJPayBasicUtils.dipToPX(this.context, 108.0f);
        boolean isInsufficient = getIsInsufficient(info.card_no);
        if (titleWithEllipsize) {
            String str4 = info.title;
            l.b(str4, "info.title");
            List c2 = new k("[（|）|(|)]").c((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"), 0);
            if (!c2.isEmpty()) {
                ListIterator listIterator = c2.listIterator(c2.size());
                while (listIterator.hasPrevious()) {
                    if (!(((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(listIterator.previous(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite")).length() == 0)) {
                        a2 = s.d((Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite"), listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            a2 = s.a();
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite");
            if (collection == null) {
                throw new u("null cannot be cast to non-null type java.util.Collection<T>");
            }
            Object[] array = collection.toArray(new String[collection.size()]);
            if (array == null) {
                throw new u("null cannot be cast to non-null type kotlin.Array<T>");
            }
            str = ((String[]) array)[1];
        } else {
            str = null;
        }
        companion.setSubTitleAndSubIcon(context, textView, textView2, str2, str3, screenWidth, isInsufficient, str);
        updateViewEnableColor(info, titleWithEllipsize);
        updateViewForFromType(info);
        this.dividerView.setVisibility(0);
        updateLoading(info.isLoading);
    }

    public void loaderIcon(PaymentMethodInfo info) {
        l.d(info, "info");
        CJPayViewHolderUtils.INSTANCE.setIconUrl(this.iconView, this.iconMaskView, info.icon_url, getIsEnable(info));
    }

    private final void updateViewEnableColor(PaymentMethodInfo info, boolean subTitleColorSameToTitle) {
        boolean isEnable = getIsEnable(info);
        CJPayUIStyleUtils.INSTANCE.updateLabelStyle(this.recommendView, this.context, isEnable, 5);
        CJPayUIStyleUtils.INSTANCE.updateLabelStyle(this.subTitleViewIcon, this.context, isEnable, 5);
        if (isEnable) {
            int subTitleColorRes = getSubTitleColorRes();
            int titleColorRes = getTitleColorRes();
            this.titleView.setTextColor(titleColorRes);
            try {
                if (ShareData.checkoutResponseBean != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.checkoutResponseBean.data.cashdesk_show_conf.theme.pay_type_msg_color, CharSequence.class, "com.byted.broadcast.lite"))) {
                    this.subTitleView.setTextColor(subTitleColorSameToTitle ? titleColorRes : Color.parseColor(ShareData.checkoutResponseBean.data.cashdesk_show_conf.theme.pay_type_msg_color));
                } else {
                    this.subTitleView.setTextColor(subTitleColorSameToTitle ? titleColorRes : subTitleColorRes);
                }
            } catch (Exception unused) {
                TextView textView = this.subTitleView;
                if (subTitleColorSameToTitle) {
                    subTitleColorRes = titleColorRes;
                }
                textView.setTextColor(subTitleColorRes);
            }
            this.checkboxView.setEnabled(true);
            this.itemView.setOnClickListener(getClickListener(info));
            this.checkboxView.setOnClickListener(getClickListener(info));
            this.checkboxView.setWithCircleWhenUnchecked(true);
            this.checkboxView.setChecked(info.isChecked);
            return;
        }
        int unableColorRes = getUnableColorRes();
        this.titleView.setTextColor(unableColorRes);
        this.subTitleView.setTextColor(unableColorRes);
        this.checkboxView.setEnabled(false);
        this.itemView.setOnClickListener(null);
        this.checkboxView.setOnClickListener(null);
        this.checkboxView.setWithCircleWhenUnchecked(false);
        this.checkboxView.setChecked(false);
    }

    public int getTitleColorRes() {
        return ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34"));
    }

    public int getSubTitleColorRes() {
        return ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_153, "color", "cj_pay_color_gray_153"));
    }

    public int getUnableColorRes() {
        return ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_202, "color", "cj_pay_color_gray_202"));
    }

    private final void updateViewForFromType(PaymentMethodInfo info) {
        if (l.a("balance", info.paymentType)) {
            this.arrowView.setVisibility(8);
            if (info.isCardAvailable()) {
                this.checkboxView.setVisibility(0);
            } else {
                this.checkboxView.setVisibility(8);
            }
        } else if (l.a("quickpay", info.paymentType)) {
            if (info.isCardInactive()) {
                this.arrowView.setVisibility(0);
                this.checkboxView.setVisibility(8);
            } else if (info.isCardAvailable() && !getIsInsufficient(info.card_no)) {
                this.arrowView.setVisibility(8);
                this.checkboxView.setVisibility(0);
            } else {
                this.arrowView.setVisibility(8);
                this.checkboxView.setVisibility(8);
            }
        } else if (l.a("qrcode", info.paymentType)) {
            this.arrowView.setVisibility(0);
            this.checkboxView.setVisibility(8);
        } else {
            this.arrowView.setVisibility(8);
            this.checkboxView.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = this.dividerView.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        ((RelativeLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, RelativeLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(this.context, 16.0f), 0, 0, 0);
    }

    private final void updateLoading(boolean isLoading) {
        if (this.arrowView.getVisibility() == 0) {
            if (isLoading) {
                this.arrowView.setVisibility(8);
                this.loadingView.setVisibility(0);
            } else {
                this.arrowView.setVisibility(0);
                this.loadingView.setVisibility(8);
            }
        }
    }

    public View.OnClickListener getClickListener(final PaymentMethodInfo paymentMethodInfo) {
        l.d(paymentMethodInfo, "paymentMethodInfo");
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.viewholder.SingleTypeViewHolder$getClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayConfirmAdapter.OnConfirmAdapterListener onConfirmAdapterListener = SingleTypeViewHolder.this.getOnConfirmAdapterListener();
                if (onConfirmAdapterListener != null) {
                    onConfirmAdapterListener.onSelectPaymentMethodInfo(paymentMethodInfo);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public final boolean getIsEnable(PaymentMethodInfo info) {
        l.d(info, "info");
        return (info.isCardAvailable() || info.isCardInactive()) && !getIsInsufficient(info.card_no);
    }

    private final boolean getIsInsufficient(String cardNo) {
        return CJPayPaymentMethodUtils.INSTANCE.getIsInsufficient(cardNo);
    }
}
