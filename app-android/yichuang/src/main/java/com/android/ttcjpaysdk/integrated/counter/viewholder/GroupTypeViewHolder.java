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
import android.widget.TextView;
import com.android.ttcjpaysdk.base.framework.listener.CJPayDebouncingOnClickListener;
import com.android.ttcjpaysdk.base.theme.widget.CJPayCircleCheckBox;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.QuickPay;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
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

/* compiled from: GroupTypeViewHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0016J\u0010\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020VH\u0002J\u0010\u0010Z\u001a\u00020X2\u0006\u0010Y\u001a\u00020VH\u0002J\u0010\u0010[\u001a\u00020X2\u0006\u0010Y\u001a\u00020VH\u0002J\u0010\u0010\\\u001a\u0002052\u0006\u0010U\u001a\u00020VH\u0002J\u0012\u0010]\u001a\u0002052\b\u0010^\u001a\u0004\u0018\u00010_H\u0002J\b\u0010`\u001a\u00020aH\u0016J0\u0010b\u001a\u00020T2\u0006\u0010Q\u001a\u00020\u001d2\u0006\u0010I\u001a\u00020\u001d2\u0006\u0010M\u001a\u00020\u001d2\u0006\u0010O\u001a\u00020\u001d2\u0006\u0010c\u001a\u00020_H\u0002J\u0012\u0010d\u001a\u0002052\b\u0010U\u001a\u0004\u0018\u00010VH\u0002J\u0012\u0010e\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010VH\u0002J\u001a\u0010f\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010g\u001a\u000205H\u0002J\u0018\u0010h\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010i\u001a\u000205H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0014\u0010&\u001a\u00020'X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001bR\u0014\u0010,\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0018R\u0014\u0010.\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0018R\u0014\u00100\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\bR\u0014\u00102\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\bR\u001a\u00104\u001a\u000205X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00106\"\u0004\b7\u00108R\u0014\u00109\u001a\u00020'X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010)R\u0014\u0010;\u001a\u00020\u0016X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0018R\u0014\u0010=\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\bR\u0014\u0010?\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\bR\u0014\u0010A\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u001fR\u0014\u0010C\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u001fR\u0014\u0010E\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u001fR\u0014\u0010G\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bH\u0010\u001fR\u0014\u0010I\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u001fR\u0014\u0010K\u001a\u00020\u0003X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u001bR\u0014\u0010M\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u001fR\u0014\u0010O\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u001fR\u0014\u0010Q\u001a\u00020\u001dX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u001f¨\u0006j"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/viewholder/GroupTypeViewHolder;", "Lcom/android/ttcjpaysdk/integrated/counter/viewholder/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "arrowView", "Landroid/widget/ImageView;", "getArrowView", "()Landroid/widget/ImageView;", "checkboxView", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCircleCheckBox;", "getCheckboxView", "()Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCircleCheckBox;", "contentLayout", "Landroid/widget/LinearLayout;", "getContentLayout", "()Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "detailSectionViewLayout", "Landroid/widget/FrameLayout;", "getDetailSectionViewLayout", "()Landroid/widget/FrameLayout;", "discountBannerArrow", "getDiscountBannerArrow", "()Landroid/view/View;", "discountBannerButton", "Landroid/widget/TextView;", "getDiscountBannerButton", "()Landroid/widget/TextView;", "discountBannerLayout", "Landroid/view/ViewGroup;", "getDiscountBannerLayout", "()Landroid/view/ViewGroup;", "discountBannerTextView", "getDiscountBannerTextView", "discountLoading", "Landroid/widget/ProgressBar;", "getDiscountLoading", "()Landroid/widget/ProgressBar;", "dividerView", "getDividerView", "guideSectionViewLayout", "getGuideSectionViewLayout", "iconLayout", "getIconLayout", "iconMaskView", "getIconMaskView", "iconView", "getIconView", "isDetailContentSingle", "", "()Z", "setDetailContentSingle", "(Z)V", "loadingView", "getLoadingView", "mergeIconLayout", "getMergeIconLayout", "mergeIconMaskView", "getMergeIconMaskView", "mergeIconView", "getMergeIconView", "mergeRecommendView", "getMergeRecommendView", "mergeSubTitleView", "getMergeSubTitleView", "mergeSubTitleViewIcon", "getMergeSubTitleViewIcon", "mergeTitleView", "getMergeTitleView", "recommendView", "getRecommendView", "sectionDividerView", "getSectionDividerView", "subTitleView", "getSubTitleView", "subTitleViewIcon", "getSubTitleViewIcon", "titleView", "getTitleView", "bindData", "", "info", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "getBannerLayoutClickListener", "Landroid/view/View$OnClickListener;", "paymentMethodInfo", "getClickListener", "getDetailSectionViewLayoutClickListener", "getIsEnable", "getIsInsufficient", "cardNo", "", "getTitleColorRes", "", "setDiscountsInfoWithLength", "label", "updateDiscountBanner", "updateDiscountLabel", "updateDividerForFromType", "isShowDiscountBanner", "updateViewEnableColor", "subTitleColorSameToTitle", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class GroupTypeViewHolder extends BaseViewHolder {
    private final ImageView arrowView;
    private final CJPayCircleCheckBox checkboxView;
    private final LinearLayout contentLayout;
    private final Context context;
    private final FrameLayout detailSectionViewLayout;
    private final View discountBannerArrow;
    private final TextView discountBannerButton;
    private final ViewGroup discountBannerLayout;
    private final TextView discountBannerTextView;
    private final ProgressBar discountLoading;
    private final View dividerView;
    private final FrameLayout guideSectionViewLayout;
    private final FrameLayout iconLayout;
    private final ImageView iconMaskView;
    private final ImageView iconView;
    private boolean isDetailContentSingle;
    private final ProgressBar loadingView;
    private final FrameLayout mergeIconLayout;
    private final ImageView mergeIconMaskView;
    private final ImageView mergeIconView;
    private final TextView mergeRecommendView;
    private final TextView mergeSubTitleView;
    private final TextView mergeSubTitleViewIcon;
    private final TextView mergeTitleView;
    private final TextView recommendView;
    private final View sectionDividerView;
    private final TextView subTitleView;
    private final TextView subTitleViewIcon;
    private final TextView titleView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTypeViewHolder(View view) {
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
        View findViewById13 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_icon_layout, "id", "cj_pay_payment_method_merge_icon_layout"));
        l.b(findViewById13, "itemView.findViewById(R.…method_merge_icon_layout)");
        this.mergeIconLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById13, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById14 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_icon, "id", "cj_pay_payment_method_merge_icon"));
        l.b(findViewById14, "itemView.findViewById(R.…ayment_method_merge_icon)");
        this.mergeIconView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById14, ImageView.class, "com.byted.broadcast.lite");
        View findViewById15 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_icon_unable_mask, "id", "cj_pay_payment_method_merge_icon_unable_mask"));
        l.b(findViewById15, "itemView.findViewById(R.…d_merge_icon_unable_mask)");
        this.mergeIconMaskView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById15, ImageView.class, "com.byted.broadcast.lite");
        View findViewById16 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_guide_section, "id", "cj_pay_payment_guide_section"));
        l.b(findViewById16, "itemView.findViewById(R.…ay_payment_guide_section)");
        this.guideSectionViewLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById16, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById17 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_middle_divider, "id", "cj_pay_middle_divider"));
        l.b(findViewById17, "itemView.findViewById(R.id.cj_pay_middle_divider)");
        this.sectionDividerView = findViewById17;
        View findViewById18 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_detail_section, "id", "cj_pay_payment_detail_section"));
        l.b(findViewById18, "itemView.findViewById(R.…y_payment_detail_section)");
        this.detailSectionViewLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById18, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById19 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_title, "id", "cj_pay_payment_method_merge_title"));
        l.b(findViewById19, "itemView.findViewById(R.…yment_method_merge_title)");
        this.mergeTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById19, TextView.class, "com.byted.broadcast.lite");
        View findViewById20 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_recommend_icon, "id", "cj_pay_payment_method_merge_recommend_icon"));
        l.b(findViewById20, "itemView.findViewById(R.…hod_merge_recommend_icon)");
        this.mergeRecommendView = (TextView) ZeusTransformUtils.preCheckCast(findViewById20, TextView.class, "com.byted.broadcast.lite");
        View findViewById21 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_sub_title, "id", "cj_pay_payment_method_merge_sub_title"));
        l.b(findViewById21, "itemView.findViewById(R.…t_method_merge_sub_title)");
        this.mergeSubTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById21, TextView.class, "com.byted.broadcast.lite");
        View findViewById22 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_method_merge_sub_title_icon, "id", "cj_pay_payment_method_merge_sub_title_icon"));
        l.b(findViewById22, "itemView.findViewById(R.…hod_merge_sub_title_icon)");
        this.mergeSubTitleViewIcon = (TextView) ZeusTransformUtils.preCheckCast(findViewById22, TextView.class, "com.byted.broadcast.lite");
        View findViewById23 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_discount_more_layout, "id", "cj_pay_discount_more_layout"));
        l.b(findViewById23, "itemView.findViewById(R.…pay_discount_more_layout)");
        this.discountBannerLayout = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById23, ViewGroup.class, "com.byted.broadcast.lite");
        View findViewById24 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_icon_discount_more_arrow, "id", "cj_pay_icon_discount_more_arrow"));
        l.b(findViewById24, "itemView.findViewById(R.…icon_discount_more_arrow)");
        this.discountBannerArrow = findViewById24;
        View findViewById25 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_discount_more_tv, "id", "cj_pay_discount_more_tv"));
        l.b(findViewById25, "itemView.findViewById(R.….cj_pay_discount_more_tv)");
        this.discountBannerTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById25, TextView.class, "com.byted.broadcast.lite");
        View findViewById26 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_discount_more_btn, "id", "cj_pay_discount_more_btn"));
        l.b(findViewById26, "itemView.findViewById(R.…cj_pay_discount_more_btn)");
        this.discountBannerButton = (TextView) ZeusTransformUtils.preCheckCast(findViewById26, TextView.class, "com.byted.broadcast.lite");
        View findViewById27 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_discount_more_loading, "id", "cj_pay_discount_more_loading"));
        l.b(findViewById27, "itemView.findViewById(R.…ay_discount_more_loading)");
        this.discountLoading = (ProgressBar) ZeusTransformUtils.preCheckCast(findViewById27, ProgressBar.class, "com.byted.broadcast.lite");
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

    public final FrameLayout getMergeIconLayout() {
        return this.mergeIconLayout;
    }

    public final ImageView getMergeIconView() {
        return this.mergeIconView;
    }

    public final ImageView getMergeIconMaskView() {
        return this.mergeIconMaskView;
    }

    public final FrameLayout getGuideSectionViewLayout() {
        return this.guideSectionViewLayout;
    }

    public final View getSectionDividerView() {
        return this.sectionDividerView;
    }

    public final FrameLayout getDetailSectionViewLayout() {
        return this.detailSectionViewLayout;
    }

    public final TextView getMergeTitleView() {
        return this.mergeTitleView;
    }

    public final TextView getMergeRecommendView() {
        return this.mergeRecommendView;
    }

    public final TextView getMergeSubTitleView() {
        return this.mergeSubTitleView;
    }

    public final TextView getMergeSubTitleViewIcon() {
        return this.mergeSubTitleViewIcon;
    }

    public final ViewGroup getDiscountBannerLayout() {
        return this.discountBannerLayout;
    }

    public final View getDiscountBannerArrow() {
        return this.discountBannerArrow;
    }

    public final TextView getDiscountBannerTextView() {
        return this.discountBannerTextView;
    }

    public final TextView getDiscountBannerButton() {
        return this.discountBannerButton;
    }

    public final ProgressBar getDiscountLoading() {
        return this.discountLoading;
    }

    /* renamed from: isDetailContentSingle, reason: from getter */
    public final boolean getIsDetailContentSingle() {
        return this.isDetailContentSingle;
    }

    public final void setDetailContentSingle(boolean z) {
        this.isDetailContentSingle = z;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.viewholder.BaseViewHolder
    public void bindData(PaymentMethodInfo info) {
        String str;
        List a2;
        l.d(info, "info");
        super.bindData(info);
        CJPayViewHolderUtils.INSTANCE.setIconSize((ViewGroup) ZeusTransformUtils.preCheckCast(this.mergeIconLayout, ViewGroup.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.mergeIconView, View.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.mergeIconMaskView, View.class, "com.byted.broadcast.lite"), CJPayBasicUtils.dipToPX(this.context, 24.0f));
        CJPayViewHolderUtils.INSTANCE.setIconUrl(this.mergeIconView, this.mergeIconMaskView, info.tt_icon_url, true);
        CJPayViewHolderUtils.INSTANCE.setTitleWithEllipsize(this.context, this.mergeTitleView, this.mergeRecommendView, info.tt_title, info.tt_mark, 120.0f, false);
        CJPayUIStyleUtils.INSTANCE.updateLabelStyle(this.mergeRecommendView, this.context, getIsEnable(info), 5);
        CJPayViewHolderUtils.INSTANCE.setRecommendView(this.context, this.mergeRecommendView, info.tt_mark);
        CJPayViewHolderUtils.INSTANCE.setSubTitleAndSubIcon(this.context, this.mergeSubTitleView, this.mergeSubTitleViewIcon, info.tt_sub_title_icon, info.tt_sub_title, CJPayBasicUtils.getScreenWidth(this.context) - CJPayBasicUtils.dipToPX(this.context, 96.0f), false, null);
        CJPayUIStyleUtils.INSTANCE.updateLabelStyle(this.mergeSubTitleViewIcon, this.context, getIsEnable(info), 5);
        if ((!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.tt_title, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.tt_mark, CharSequence.class, "com.byted.broadcast.lite"))) && (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.tt_sub_title, CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.tt_sub_title_icon, CharSequence.class, "com.byted.broadcast.lite")))) {
            ViewGroup.LayoutParams layoutParams = this.mergeIconLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 18.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 18.0f));
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.mergeIconLayout.getLayoutParams();
            if (layoutParams2 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f));
        }
        CJPayViewHolderUtils.INSTANCE.setIconSize((ViewGroup) ZeusTransformUtils.preCheckCast(this.iconLayout, ViewGroup.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.iconView, View.class, "com.byted.broadcast.lite"), (View) ZeusTransformUtils.preCheckCast(this.iconMaskView, View.class, "com.byted.broadcast.lite"), CJPayBasicUtils.dipToPX(this.context, 24.0f));
        if (l.a("addcard", info.paymentType)) {
            this.iconView.setTag(null);
            this.iconMaskView.setTag(null);
            this.iconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_add_new_style, "drawable", "cj_pay_icon_add_new_style"));
            this.iconMaskView.setVisibility(8);
            this.iconLayout.setVisibility(0);
            this.contentLayout.setPadding(CJPayBasicUtils.dipToPX(this.context, 30.0f), 0, 0, 0);
        } else if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.icon_url, CharSequence.class, "com.byted.broadcast.lite"))) {
            this.iconView.setTag(info.icon_url);
            this.iconMaskView.setTag(info.icon_url);
            CJPayViewHolderUtils.INSTANCE.loadImage(info.icon_url, this.iconView, this.iconMaskView, getIsEnable(info));
            this.iconLayout.setVisibility(8);
            this.contentLayout.setPadding(0, 0, 0, 0);
        } else {
            this.iconView.setTag(null);
            this.iconMaskView.setTag(null);
            this.iconView.setImageBitmap(null);
            this.iconMaskView.setVisibility(8);
            this.iconLayout.setVisibility(8);
            this.contentLayout.setPadding(0, 0, 0, 0);
        }
        boolean titleWithEllipsize = CJPayViewHolderUtils.INSTANCE.setTitleWithEllipsize(this.context, this.titleView, this.recommendView, info.title, info.mark, l.a("addcard", info.paymentType) ? 130.0f : 120.0f, l.a("quickpay", info.paymentType));
        CJPayViewHolderUtils.INSTANCE.setRecommendView(this.context, this.recommendView, info.mark);
        this.checkboxView.setWithCircleWhenUnchecked(true);
        this.checkboxView.setChecked(info.isChecked);
        this.mergeTitleView.setTextColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34")));
        updateViewEnableColor(info, titleWithEllipsize);
        if (CJPayConfirmAdapter.INSTANCE.isLoading()) {
            this.arrowView.setVisibility(8);
            this.loadingView.setVisibility(0);
        } else {
            this.arrowView.setVisibility(0);
            this.loadingView.setVisibility(8);
        }
        CJPayViewHolderUtils.Companion companion = CJPayViewHolderUtils.INSTANCE;
        Context context = this.context;
        TextView textView = this.subTitleView;
        TextView textView2 = this.subTitleViewIcon;
        String str2 = info.sub_title_icon;
        String str3 = info.sub_title;
        int screenWidth = CJPayBasicUtils.getScreenWidth(this.context) - (l.a("addcard", info.paymentType) ? CJPayBasicUtils.dipToPX(this.context, 122.0f) : CJPayBasicUtils.dipToPX(this.context, 96.0f));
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
        this.isDetailContentSingle = companion.setSubTitleAndSubIcon(context, textView, textView2, str2, str3, screenWidth, isInsufficient, str);
        updateDiscountLabel(info);
        boolean updateDiscountBanner = updateDiscountBanner(info);
        this.detailSectionViewLayout.setOnClickListener(getDetailSectionViewLayoutClickListener(info));
        this.arrowView.setOnClickListener(getDetailSectionViewLayoutClickListener(info));
        if (l.a("addcard", info.paymentType)) {
            if (info.is_hide_merge_guide_section) {
                this.guideSectionViewLayout.setVisibility(8);
            } else {
                this.guideSectionViewLayout.setVisibility(0);
            }
        } else {
            this.guideSectionViewLayout.setVisibility(0);
        }
        if (!this.isDetailContentSingle) {
            ViewGroup.LayoutParams layoutParams3 = this.arrowView.getLayoutParams();
            if (layoutParams3 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(0, CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f));
            ViewGroup.LayoutParams layoutParams4 = this.loadingView.getLayoutParams();
            if (layoutParams4 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(0, CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f));
        } else {
            ViewGroup.LayoutParams layoutParams5 = this.arrowView.getLayoutParams();
            if (layoutParams5 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams5, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(0, CJPayBasicUtils.dipToPX(this.context, 11.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 11.0f));
            ViewGroup.LayoutParams layoutParams6 = this.loadingView.getLayoutParams();
            if (layoutParams6 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams6, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).setMargins(0, CJPayBasicUtils.dipToPX(this.context, 11.0f), CJPayBasicUtils.dipToPX(this.context, 16.0f), CJPayBasicUtils.dipToPX(this.context, 11.0f));
        }
        updateDividerForFromType(info, updateDiscountBanner);
    }

    private final boolean updateDiscountBanner(PaymentMethodInfo info) {
        if (ShareData.checkoutResponseBean == null || info == null) {
            return false;
        }
        QuickPay.PromotionInfo promotionInfo = CJPayDiscountUtils.INSTANCE.getPromotionInfo(ShareData.checkoutResponseBean);
        boolean z = (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner_button_label, CharSequence.class, "com.byted.broadcast.lite"))) ? false : true;
        if (z) {
            this.discountBannerLayout.setVisibility(0);
            this.discountBannerArrow.setVisibility(0);
            this.discountBannerTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner, CharSequence.class, "com.byted.broadcast.lite"));
            this.discountBannerButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner_button_label, CharSequence.class, "com.byted.broadcast.lite"));
            this.discountBannerLayout.setOnClickListener(getBannerLayoutClickListener(info));
        } else {
            this.discountBannerLayout.setVisibility(8);
            this.discountBannerArrow.setVisibility(8);
            this.discountBannerLayout.setOnClickListener(null);
        }
        if (CJPayConfirmAdapter.INSTANCE.isBannerLoading()) {
            this.discountLoading.setVisibility(0);
            this.discountBannerButton.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            this.discountLoading.setVisibility(8);
            this.discountBannerButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(promotionInfo.card_banner_button_label, CharSequence.class, "com.byted.broadcast.lite"));
        }
        return z;
    }

    private final void updateDiscountLabel(PaymentMethodInfo info) {
        if (info == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(info.mark, CharSequence.class, "com.byted.broadcast.lite"))) {
            this.subTitleViewIcon.setText((CharSequence) ZeusTransformUtils.preCheckCast(info.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"));
            return;
        }
        TextView textView = this.titleView;
        TextView textView2 = this.recommendView;
        TextView textView3 = this.subTitleView;
        TextView textView4 = this.subTitleViewIcon;
        String str = info.voucher_info.vouchers_label;
        l.b(str, "info.voucher_info.vouchers_label");
        setDiscountsInfoWithLength(textView, textView2, textView3, textView4, str);
    }

    private final void setDiscountsInfoWithLength(TextView titleView, TextView recommendView, TextView subTitleView, TextView subTitleViewIcon, String label) {
        titleView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (((int) recommendView.getPaint().measureText(label)) > (CJPayBasicUtils.getScreenWidth(this.context) - CJPayBasicUtils.dipToPX(this.context, 160.0f)) - titleView.getMeasuredWidth()) {
            subTitleView.setVisibility(8);
            subTitleViewIcon.setVisibility(0);
            subTitleViewIcon.setText((CharSequence) ZeusTransformUtils.preCheckCast(label, CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            subTitleViewIcon.setVisibility(8);
            recommendView.setVisibility(0);
            recommendView.setText((CharSequence) ZeusTransformUtils.preCheckCast(label, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    private final void updateDividerForFromType(PaymentMethodInfo info, boolean isShowDiscountBanner) {
        if ((info != null && !getIsEnable(info)) || isShowDiscountBanner) {
            this.dividerView.setVisibility(8);
        } else {
            this.dividerView.setVisibility(0);
        }
    }

    private final void updateViewEnableColor(PaymentMethodInfo info, boolean subTitleColorSameToTitle) {
        boolean isEnable = getIsEnable(info);
        CJPayUIStyleUtils.INSTANCE.updateLabelStyle(this.recommendView, this.context, isEnable, 5);
        CJPayUIStyleUtils.INSTANCE.updateLabelStyle(this.subTitleViewIcon, this.context, isEnable, 5);
        if (isEnable) {
            int titleColorRes = getTitleColorRes();
            this.titleView.setTextColor(titleColorRes);
            try {
                if (ShareData.checkoutResponseBean != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.checkoutResponseBean.data.cashdesk_show_conf.theme.pay_type_msg_color, CharSequence.class, "com.byted.broadcast.lite"))) {
                    this.subTitleView.setTextColor(subTitleColorSameToTitle ? titleColorRes : Color.parseColor(ShareData.checkoutResponseBean.data.cashdesk_show_conf.theme.pay_type_msg_color));
                } else {
                    this.subTitleView.setTextColor(subTitleColorSameToTitle ? titleColorRes : Color.parseColor("#999999"));
                }
            } catch (Exception unused) {
                TextView textView = this.subTitleView;
                if (!subTitleColorSameToTitle) {
                    titleColorRes = Color.parseColor("#999999");
                }
                textView.setTextColor(titleColorRes);
            }
            this.checkboxView.setEnabled(true);
            this.itemView.setOnClickListener(getClickListener(info));
            this.checkboxView.setOnClickListener(getClickListener(info));
            return;
        }
        this.titleView.setTextColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_202, "color", "cj_pay_color_gray_202")));
        this.subTitleView.setTextColor(ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_202, "color", "cj_pay_color_gray_202")));
        this.checkboxView.setEnabled(true);
        this.itemView.setOnClickListener(getClickListener(info));
        this.checkboxView.setOnClickListener(getClickListener(info));
    }

    private final View.OnClickListener getClickListener(final PaymentMethodInfo paymentMethodInfo) {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.viewholder.GroupTypeViewHolder$getClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayConfirmAdapter.OnConfirmAdapterListener onConfirmAdapterListener = GroupTypeViewHolder.this.getOnConfirmAdapterListener();
                if (onConfirmAdapterListener != null) {
                    onConfirmAdapterListener.onSelectPaymentMethodInfo(paymentMethodInfo);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final View.OnClickListener getBannerLayoutClickListener(final PaymentMethodInfo paymentMethodInfo) {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.viewholder.GroupTypeViewHolder$getBannerLayoutClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayConfirmAdapter.OnConfirmAdapterListener onConfirmAdapterListener = GroupTypeViewHolder.this.getOnConfirmAdapterListener();
                if (onConfirmAdapterListener != null) {
                    onConfirmAdapterListener.onClickBanner(paymentMethodInfo);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final View.OnClickListener getDetailSectionViewLayoutClickListener(final PaymentMethodInfo paymentMethodInfo) {
        return (View.OnClickListener) ZeusTransformUtils.preCheckCast(new CJPayDebouncingOnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.viewholder.GroupTypeViewHolder$getDetailSectionViewLayoutClickListener$1
            @Override // com.android.ttcjpaysdk.base.framework.listener.CJPayDebouncingOnClickListener
            public void doClick(View v) {
                CJPayConfirmAdapter.OnConfirmAdapterListener onConfirmAdapterListener = GroupTypeViewHolder.this.getOnConfirmAdapterListener();
                if (onConfirmAdapterListener != null) {
                    onConfirmAdapterListener.onSelectDetail(paymentMethodInfo);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    private final boolean getIsEnable(PaymentMethodInfo info) {
        return info.isCardAvailable() && !getIsInsufficient(info.card_no);
    }

    private final boolean getIsInsufficient(String cardNo) {
        return CJPayPaymentMethodUtils.INSTANCE.getIsInsufficient(cardNo);
    }

    public int getTitleColorRes() {
        return ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34"));
    }
}
