package com.android.ttcjpaysdk.integrated.counter.wrapper;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.TTCJPayBaseUtils;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayFontUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayIntegratedAdBannerCarouselView;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelInfo;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelResult;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayTradeQueryLiveHeart;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CompleteFullScreenNormalWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010)\u001a\u00020*2\u0016\u0010+\u001a\u0012\u0012\u0004\u0012\u00020-0,j\b\u0012\u0004\u0012\u00020-`.H\u0002J\b\u0010/\u001a\u00020*H\u0002J\b\u00100\u001a\u00020*H\u0002J\b\u00101\u001a\u00020*H\u0016J\b\u00102\u001a\u00020*H\u0016J\u0010\u00103\u001a\u00020*2\u0006\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u00020*H\u0002J\b\u00108\u001a\u00020*H\u0016J\b\u00109\u001a\u00020*H\u0002J\b\u0010:\u001a\u00020*H\u0016J\b\u0010;\u001a\u00020*H\u0016J\u0010\u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020*H\u0016J\b\u0010@\u001a\u00020*H\u0016J\b\u0010A\u001a\u00020*H\u0016J\b\u0010B\u001a\u00020*H\u0016J\b\u0010C\u001a\u00020*H\u0016J\u0010\u0010D\u001a\u00020*2\u0006\u0010E\u001a\u00020\u0010H\u0016J\b\u0010F\u001a\u00020*H\u0002J\b\u0010G\u001a\u00020*H\u0002J\u0010\u0010H\u001a\u00020*2\u0006\u0010I\u001a\u00020\u0010H\u0002J\b\u0010J\u001a\u00020*H\u0002J\b\u0010K\u001a\u00020*H\u0002J \u0010L\u001a\u00020*2\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u0010H\u0002J0\u0010P\u001a\u00020*2\u0006\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020>2\u0006\u0010N\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u0010H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/CompleteFullScreenNormalWrapper;", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper;", "contentView", "Landroid/view/View;", "resId", "", "(Landroid/view/View;I)V", "mBackView", "Landroid/widget/ImageView;", "mBottomAdBannerCarouselView", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayIntegratedAdBannerCarouselView;", "mBottomBannerTipLayout", "Landroid/widget/LinearLayout;", "mBottomBannerTipView", "Landroid/widget/TextView;", "mIsFollowed", "", "mLoadingLayout", "mLoadingOuterLayout", "Landroid/widget/FrameLayout;", "mMiddleTitleView", "mOriginalValueLayout", "Landroid/widget/RelativeLayout;", "mOriginalValueView", "mPayCouponAndPaymentContentLayout", "mPayStatusButtonShadowView", "mPayStatusButtonView", "mPayStatusIconLayout", "mPayStatusIconView", "mPayStatusLayout", "mPayStatusTextView", "mPayTotalUnitView", "mPayTotalValueLayout", "mPayTotalValueView", "mRecommendFocusButtonView", "mRecommendFocusIconView", "mRecommendFocusLayout", "mRecommendFocusSubTitleView", "mRecommendFocusTitleView", "mRootView", "mTitleBarView", "addCouponAndPaymentContentItem", "", "payInfoList", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean$PayInfo;", "Lkotlin/collections/ArrayList;", "backToConfirmDelay", "bindCouponAndPaymentContentData", "bindData", "bindViews", "delayClosePage", "time", "", "getContentViewLayoutId", "hideBannerView", "initActions", "initLoadingView", "onStart", "onStop", "processErrorStatus", "errorCode", "", "processFailStatus", "processNetworkTimeoutStatus", "processProcessingStatus", "processSuccessStatus", "processTimeoutStatus", "setLoadingViewAndStatusBar", "isShow", "setStatusBarColor", "setTitleData", "updatePayStatusView", "isEnable", "updatePayValueView", "updatePaymentAndBannerData", "updateView", "type", "isDefaultBackToCashDesk", "isShowStatusButton", "updateViewByButtonInfo", "iconResId", "iconBgColorId", "defaultStatusStr", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CompleteFullScreenNormalWrapper extends BaseCompleteWrapper {
    private ImageView mBackView;
    private CJPayIntegratedAdBannerCarouselView mBottomAdBannerCarouselView;
    private LinearLayout mBottomBannerTipLayout;
    private TextView mBottomBannerTipView;
    private volatile boolean mIsFollowed;
    private LinearLayout mLoadingLayout;
    private FrameLayout mLoadingOuterLayout;
    private TextView mMiddleTitleView;
    private RelativeLayout mOriginalValueLayout;
    private TextView mOriginalValueView;
    private LinearLayout mPayCouponAndPaymentContentLayout;
    private TextView mPayStatusButtonShadowView;
    private TextView mPayStatusButtonView;
    private FrameLayout mPayStatusIconLayout;
    private ImageView mPayStatusIconView;
    private LinearLayout mPayStatusLayout;
    private TextView mPayStatusTextView;
    private TextView mPayTotalUnitView;
    private RelativeLayout mPayTotalValueLayout;
    private TextView mPayTotalValueView;
    private TextView mRecommendFocusButtonView;
    private ImageView mRecommendFocusIconView;
    private FrameLayout mRecommendFocusLayout;
    private TextView mRecommendFocusSubTitleView;
    private TextView mRecommendFocusTitleView;
    private LinearLayout mRootView;
    private FrameLayout mTitleBarView;
    private final int resId;

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void onStart() {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void onStop() {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void setLoadingViewAndStatusBar(boolean isShow) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompleteFullScreenNormalWrapper(View view, int i) {
        super(view, i);
        l.d(view, "contentView");
        this.resId = i;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_complete_root_view, "id", "cj_pay_payment_complete_root_view"));
        l.b(findViewById, "contentView.findViewById…yment_complete_root_view)");
        this.mRootView = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_back_view, "id", "cj_pay_back_view"));
        l.b(findViewById2, "contentView.findViewById(R.id.cj_pay_back_view)");
        this.mBackView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_titlebar_root_view, "id", "cj_pay_titlebar_root_view"));
        l.b(findViewById3, "contentView.findViewById…j_pay_titlebar_root_view)");
        this.mTitleBarView = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById3, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_middle_title, "id", "cj_pay_middle_title"));
        l.b(findViewById4, "contentView.findViewById(R.id.cj_pay_middle_title)");
        this.mMiddleTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_layout, "id", "cj_pay_status_layout"));
        l.b(findViewById5, "contentView.findViewById….id.cj_pay_status_layout)");
        this.mPayStatusLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById5, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_icon_layout, "id", "cj_pay_status_icon_layout"));
        l.b(findViewById6, "contentView.findViewById…j_pay_status_icon_layout)");
        this.mPayStatusIconLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById6, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_icon, "id", "cj_pay_status_icon"));
        l.b(findViewById7, "contentView.findViewById(R.id.cj_pay_status_icon)");
        this.mPayStatusIconView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById7, ImageView.class, "com.byted.broadcast.lite");
        View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_view, "id", "cj_pay_status_view"));
        l.b(findViewById8, "contentView.findViewById(R.id.cj_pay_status_view)");
        this.mPayStatusTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById8, TextView.class, "com.byted.broadcast.lite");
        View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_button, "id", "cj_pay_status_button"));
        l.b(findViewById9, "contentView.findViewById….id.cj_pay_status_button)");
        this.mPayStatusButtonView = (TextView) ZeusTransformUtils.preCheckCast(findViewById9, TextView.class, "com.byted.broadcast.lite");
        View findViewById10 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_button_shadow, "id", "cj_pay_status_button_shadow"));
        l.b(findViewById10, "contentView.findViewById…pay_status_button_shadow)");
        this.mPayStatusButtonShadowView = (TextView) ZeusTransformUtils.preCheckCast(findViewById10, TextView.class, "com.byted.broadcast.lite");
        View findViewById11 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_outer_layout, "id", "cj_pay_loading_outer_layout"));
        l.b(findViewById11, "contentView.findViewById…pay_loading_outer_layout)");
        this.mLoadingOuterLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById11, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById12 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_layout, "id", "cj_pay_loading_layout"));
        l.b(findViewById12, "contentView.findViewById…id.cj_pay_loading_layout)");
        this.mLoadingLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById12, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById13 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_total_unit, "id", "cj_pay_total_unit"));
        l.b(findViewById13, "contentView.findViewById(R.id.cj_pay_total_unit)");
        this.mPayTotalUnitView = (TextView) ZeusTransformUtils.preCheckCast(findViewById13, TextView.class, "com.byted.broadcast.lite");
        View findViewById14 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_total_value, "id", "cj_pay_total_value"));
        l.b(findViewById14, "contentView.findViewById(R.id.cj_pay_total_value)");
        this.mPayTotalValueView = (TextView) ZeusTransformUtils.preCheckCast(findViewById14, TextView.class, "com.byted.broadcast.lite");
        View findViewById15 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_total_value_layout, "id", "cj_pay_total_value_layout"));
        l.b(findViewById15, "contentView.findViewById…j_pay_total_value_layout)");
        this.mPayTotalValueLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById15, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById16 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_total_original_value_layout, "id", "cj_pay_total_original_value_layout"));
        l.b(findViewById16, "contentView.findViewById…al_original_value_layout)");
        this.mOriginalValueLayout = (RelativeLayout) ZeusTransformUtils.preCheckCast(findViewById16, RelativeLayout.class, "com.byted.broadcast.lite");
        View findViewById17 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_total_original_value, "id", "cj_pay_total_original_value"));
        l.b(findViewById17, "contentView.findViewById…pay_total_original_value)");
        this.mOriginalValueView = (TextView) ZeusTransformUtils.preCheckCast(findViewById17, TextView.class, "com.byted.broadcast.lite");
        View findViewById18 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_coupon_and_payment_content_layout, "id", "cj_pay_coupon_and_payment_content_layout"));
        l.b(findViewById18, "contentView.findViewById…d_payment_content_layout)");
        this.mPayCouponAndPaymentContentLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById18, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById19 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_recommend_focus_layout, "id", "cj_pay_recommend_focus_layout"));
        l.b(findViewById19, "contentView.findViewById…y_recommend_focus_layout)");
        this.mRecommendFocusLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById19, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById20 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_recommend_focus_icon, "id", "cj_pay_recommend_focus_icon"));
        l.b(findViewById20, "contentView.findViewById…pay_recommend_focus_icon)");
        this.mRecommendFocusIconView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById20, ImageView.class, "com.byted.broadcast.lite");
        View findViewById21 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_recommend_focus_title, "id", "cj_pay_recommend_focus_title"));
        l.b(findViewById21, "contentView.findViewById…ay_recommend_focus_title)");
        this.mRecommendFocusTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById21, TextView.class, "com.byted.broadcast.lite");
        View findViewById22 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_recommend_focus_sub_title, "id", "cj_pay_recommend_focus_sub_title"));
        l.b(findViewById22, "contentView.findViewById…ecommend_focus_sub_title)");
        this.mRecommendFocusSubTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById22, TextView.class, "com.byted.broadcast.lite");
        View findViewById23 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_recommend_focus_btn, "id", "cj_pay_recommend_focus_btn"));
        l.b(findViewById23, "contentView.findViewById…_pay_recommend_focus_btn)");
        this.mRecommendFocusButtonView = (TextView) ZeusTransformUtils.preCheckCast(findViewById23, TextView.class, "com.byted.broadcast.lite");
        View findViewById24 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_bottom_banner_tip_layout, "id", "cj_pay_bottom_banner_tip_layout"));
        l.b(findViewById24, "contentView.findViewById…bottom_banner_tip_layout)");
        this.mBottomBannerTipLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById24, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById25 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_bottom_banner_tip, "id", "cj_pay_bottom_banner_tip"));
        l.b(findViewById25, "contentView.findViewById…cj_pay_bottom_banner_tip)");
        this.mBottomBannerTipView = (TextView) ZeusTransformUtils.preCheckCast(findViewById25, TextView.class, "com.byted.broadcast.lite");
        View findViewById26 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_bottom_banner_view, "id", "cj_pay_bottom_banner_view"));
        l.b(findViewById26, "contentView.findViewById…j_pay_bottom_banner_view)");
        this.mBottomAdBannerCarouselView = (CJPayIntegratedAdBannerCarouselView) ZeusTransformUtils.preCheckCast(findViewById26, CJPayIntegratedAdBannerCarouselView.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    /* renamed from: getContentViewLayoutId, reason: from getter */
    public int getResId() {
        return this.resId;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void bindViews() {
        this.mBackView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_titlebar_left_close, "drawable", "cj_pay_icon_titlebar_left_close"));
        updatePayStatusView(true);
        initLoadingView();
        setStatusBarColor();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void bindData() {
        setTitleData();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void initActions() {
        this.mBackView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper$initActions$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteFullScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                if (mOnCompleteWrapperListener != null) {
                    mOnCompleteWrapperListener.onPayButtonClick("返回");
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processSuccessStatus() {
        updateView(1, false, false);
        this.mBackView.setVisibility(8);
        this.mPayStatusButtonView.setVisibility(0);
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            TextView textView = this.mPayStatusButtonView;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_result_completed_tip, "string", "cj_pay_integrated_result_completed_tip")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.mPayStatusButtonView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper$processSuccessStatus$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextView textView2;
                BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteFullScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                if (mOnCompleteWrapperListener != null) {
                    textView2 = CompleteFullScreenNormalWrapper.this.mPayStatusButtonView;
                    mOnCompleteWrapperListener.onPayButtonClick(textView2.getText().toString());
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        updatePaymentAndBannerData();
        int i = ShareData.checkoutResponseBean != null ? (int) ShareData.checkoutResponseBean.data.cashdesk_show_conf.remain_time_s : -1;
        if (i > 0) {
            delayClosePage(i * 1000);
            return;
        }
        if (i != 0 || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processProcessingStatus() {
        ChannelResult channelResult;
        ChannelInfo channelInfo;
        TradeQueryBean.CJPayTradeQueryData cJPayTradeQueryData;
        TradeInfo tradeInfo;
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart == null) {
                l.a();
            }
            if (mTradeQueryLiveHeart.isLastRequest()) {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    TradeQueryBean queryResponseBean = getQueryResponseBean();
                    String str = null;
                    if (l.a((queryResponseBean == null || (cJPayTradeQueryData = queryResponseBean.data) == null || (tradeInfo = cJPayTradeQueryData.trade_info) == null) ? null : tradeInfo.ptcode, "wx")) {
                        CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                        if (counterTradeConfirmResponseBean != null && (channelResult = counterTradeConfirmResponseBean.data) != null && (channelInfo = channelResult.pay_params) != null) {
                            str = channelInfo.trade_type;
                        }
                        if (l.a(str, CJPayConstant.TT_CJ_PAY_KEY_FOR_CHANNEL_MWEB)) {
                            backToConfirmDelay();
                            return;
                        }
                    }
                }
                updateView(2, false, false);
                updatePaymentAndBannerData();
                return;
            }
        }
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart2 == null) {
                l.a();
            }
            mTradeQueryLiveHeart2.goOnQuerying();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processFailStatus() {
        updateView(4, false, false);
        updatePaymentAndBannerData();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processErrorStatus(String errorCode) {
        l.d(errorCode, "errorCode");
        if (errorCode.hashCode() == 623413620 && errorCode.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_LOGIN_INVALID)) {
            releaseQuery();
            CJPayCallBackCenter.getInstance().setResultCode(108);
            TTCJPayBaseUtils.finishAll();
            return;
        }
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart == null) {
                l.a();
            }
            if (mTradeQueryLiveHeart.isLastRequest()) {
                updateView(2, false, true);
                hideBannerView();
                return;
            }
        }
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart2 == null) {
                l.a();
            }
            mTradeQueryLiveHeart2.goOnQuerying();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processNetworkTimeoutStatus() {
        updateView(5, false, false);
        hideBannerView();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processTimeoutStatus() {
        updateView(3, true, true);
        updatePaymentAndBannerData();
    }

    private final void delayClosePage(long time) {
        this.mRootView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper$delayClosePage$1
            @Override // java.lang.Runnable
            public final void run() {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteFullScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteFullScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteFullScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteFullScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context2 == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"), time);
    }

    private final void backToConfirmDelay() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context2, "context");
        sb.append(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_query_result_not_success, "string", "cj_pay_query_result_not_success")));
        sb.append("，");
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context3, "context");
        sb.append(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_going_to_confirm, "string", "cj_pay_going_to_confirm")));
        CJPayBasicUtils.displayToast(context, sb.toString(), 0);
        this.mRootView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper$backToConfirmDelay$1
            @Override // java.lang.Runnable
            public final void run() {
                CJPayCompleteFragment.ActionListener actionListener;
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteFullScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteFullScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context4 == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    if (((Activity) ZeusTransformUtils.preCheckCast(context4, Activity.class, "com.byted.broadcast.lite")).isFinishing() || (actionListener = CompleteFullScreenNormalWrapper.this.getActionListener()) == null) {
                        return;
                    }
                    actionListener.backToConfirmFragment();
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"), 1500L);
    }

    private final void hideBannerView() {
        this.mPayStatusButtonView.setVisibility(8);
        this.mPayStatusButtonShadowView.setVisibility(8);
        this.mPayTotalValueLayout.setVisibility(8);
        this.mOriginalValueLayout.setVisibility(8);
        this.mPayCouponAndPaymentContentLayout.setVisibility(8);
    }

    private final void addCouponAndPaymentContentItem(ArrayList<TradeQueryBean.PayInfo> payInfoList) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.mPayCouponAndPaymentContentLayout.removeAllViews();
        if (payInfoList.size() > 0) {
            int size = payInfoList.size();
            for (int i = 0; i < size; i++) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.cj_pay_item_coupon_and_payment_layout, "layout", "cj_pay_item_coupon_and_payment_layout"), (ViewGroup) null, "com.byted.broadcast.lite");
                l.b(inflate, "LayoutInflater.from(cont…and_payment_layout, null)");
                View findViewById = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_left_title, "id", "cj_pay_left_title"));
                l.b(findViewById, "root.findViewById(R.id.cj_pay_left_title)");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
                View findViewById2 = inflate.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_right_title, "id", "cj_pay_right_title"));
                l.b(findViewById2, "root.findViewById(R.id.cj_pay_right_title)");
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((TradeQueryBean.PayInfo) ZeusTransformUtils.preCheckCast(payInfoList.get(i), TradeQueryBean.PayInfo.class, "com.byted.broadcast.lite")).name, CharSequence.class, "com.byted.broadcast.lite"))) {
                    textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(((TradeQueryBean.PayInfo) ZeusTransformUtils.preCheckCast(payInfoList.get(i), TradeQueryBean.PayInfo.class, "com.byted.broadcast.lite")).name, CharSequence.class, "com.byted.broadcast.lite"));
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((TradeQueryBean.PayInfo) ZeusTransformUtils.preCheckCast(payInfoList.get(i), TradeQueryBean.PayInfo.class, "com.byted.broadcast.lite")).desc, CharSequence.class, "com.byted.broadcast.lite"))) {
                    textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(((TradeQueryBean.PayInfo) ZeusTransformUtils.preCheckCast(payInfoList.get(i), TradeQueryBean.PayInfo.class, "com.byted.broadcast.lite")).desc, CharSequence.class, "com.byted.broadcast.lite"));
                    textView2.setVisibility(0);
                } else {
                    textView2.setVisibility(8);
                }
                if (l.a("1", ((TradeQueryBean.PayInfo) ZeusTransformUtils.preCheckCast(payInfoList.get(i), TradeQueryBean.PayInfo.class, "com.byted.broadcast.lite")).color_type)) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context, "context");
                    textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_153, "color", "cj_pay_color_gray_153")));
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context2, "context");
                    textView2.setTextColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_red, "color", "cj_pay_color_red")));
                } else {
                    Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context3, "context");
                    textView.setTextColor(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_153, "color", "cj_pay_color_gray_153")));
                    Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context4, "context");
                    textView2.setTextColor(ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34")));
                }
                this.mPayCouponAndPaymentContentLayout.addView(inflate, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void bindCouponAndPaymentContentData() {
        if (this.mPayCouponAndPaymentContentLayout == null) {
            return;
        }
        if (getQueryResponseBean() != null) {
            TradeQueryBean queryResponseBean = getQueryResponseBean();
            if (queryResponseBean == null) {
                l.a();
            }
            if (queryResponseBean.data.payment_desc_infos.size() > 0) {
                TradeQueryBean queryResponseBean2 = getQueryResponseBean();
                if (queryResponseBean2 == null) {
                    l.a();
                }
                ArrayList<TradeQueryBean.PayInfo> arrayList = queryResponseBean2.data.payment_desc_infos;
                l.b(arrayList, "queryResponseBean!!.data.payment_desc_infos");
                addCouponAndPaymentContentItem(arrayList);
                this.mPayCouponAndPaymentContentLayout.setVisibility(0);
                return;
            }
        }
        this.mPayCouponAndPaymentContentLayout.setVisibility(8);
    }

    private final void updatePaymentAndBannerData() {
        updatePayValueView();
        bindCouponAndPaymentContentData();
    }

    private final void setStatusBarColor() {
        ViewGroup.LayoutParams layoutParams = this.mTitleBarView.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite");
        layoutParams2.topMargin = CJPayBasicUtils.getStatusBarHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.mTitleBarView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    private final void initLoadingView() {
        this.mLoadingOuterLayout.setVisibility(0);
        this.mLoadingLayout.setVisibility(0);
        this.mLoadingOuterLayout.setPadding(0, (CJPayBasicUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 153.0f)) / 2, 0, 0);
    }

    private final void updateView(int type, boolean isDefaultBackToCashDesk, boolean isShowStatusButton) {
        if ((getQueryResponseBean() != null || type == 5) && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            this.mLoadingOuterLayout.setVisibility(8);
            this.mPayStatusLayout.setVisibility(0);
            if (type == 1) {
                int mapRes = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_succeed, "drawable", "cj_pay_icon_pay_succeed");
                int mapRes2 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_green, "color", "cj_pay_color_green");
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context, "context");
                String string = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_succeed, "string", "cj_pay_integrated_succeed"));
                l.b(string, "context.resources.getStr…j_pay_integrated_succeed)");
                updateViewByButtonInfo(mapRes, mapRes2, string, isDefaultBackToCashDesk, isShowStatusButton);
                CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
                l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
                if (cJPaySettingsManager.getBrandPromotion().show_new_loading) {
                    this.mPayStatusIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_gif_result_success_loading_animal, "drawable", "cj_pay_gif_result_success_loading_animal"));
                    Drawable drawable = this.mPayStatusIconView.getDrawable();
                    if (drawable == null) {
                        throw new u("null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                    }
                    ((AnimationDrawable) ZeusTransformUtils.preCheckCast(drawable, AnimationDrawable.class, "com.byted.broadcast.lite")).start();
                } else {
                    this.mPayStatusIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_succeed, "drawable", "cj_pay_icon_pay_succeed"));
                    FrameLayout frameLayout = this.mPayStatusIconLayout;
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context2, "context");
                    frameLayout.setBackgroundColor(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_green, "color", "cj_pay_color_green")));
                }
            } else if (type == 2) {
                int mapRes3 = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_processing, "drawable", "cj_pay_icon_pay_processing");
                int mapRes4 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_blue_4c99f3, "color", "cj_pay_color_blue_4c99f3");
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context3, "context");
                String string2 = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_processing, "string", "cj_pay_integrated_processing"));
                l.b(string2, "context.resources.getStr…ay_integrated_processing)");
                updateViewByButtonInfo(mapRes3, mapRes4, string2, isDefaultBackToCashDesk, isShowStatusButton);
            } else if (type == 3) {
                int mapRes5 = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_timeout, "drawable", "cj_pay_icon_pay_timeout");
                int mapRes6 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_orange, "color", "cj_pay_color_orange");
                Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context4, "context");
                String string3 = ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_timeout, "string", "cj_pay_integrated_timeout"));
                l.b(string3, "context.resources.getStr…j_pay_integrated_timeout)");
                updateViewByButtonInfo(mapRes5, mapRes6, string3, isDefaultBackToCashDesk, isShowStatusButton);
            } else if (type == 4) {
                int mapRes7 = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_failed, "drawable", "cj_pay_icon_pay_failed");
                int mapRes8 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_red, "color", "cj_pay_color_red");
                Context context5 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context5, "context");
                String string4 = ZeusTransformUtils.getResources(context5, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_failed, "string", "cj_pay_integrated_failed"));
                l.b(string4, "context.resources.getStr…cj_pay_integrated_failed)");
                updateViewByButtonInfo(mapRes7, mapRes8, string4, isDefaultBackToCashDesk, isShowStatusButton);
            } else if (type == 5) {
                this.mPayStatusIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_timeout, "drawable", "cj_pay_icon_pay_timeout"));
                FrameLayout frameLayout2 = this.mPayStatusIconLayout;
                Context context6 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context6, "context");
                frameLayout2.setBackgroundColor(ZeusTransformUtils.getResources(context6, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_orange, "color", "cj_pay_color_orange")));
                TextView textView = this.mPayStatusTextView;
                Context context7 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context7, "context");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context7, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_network_timeout, "string", "cj_pay_integrated_network_timeout")), CharSequence.class, "com.byted.broadcast.lite"));
                this.mPayStatusButtonShadowView.setVisibility(0);
                TextView textView2 = this.mPayStatusButtonView;
                Context context8 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context8, "context");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context8, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_i_know, "string", "cj_pay_i_know")), CharSequence.class, "com.byted.broadcast.lite"));
                textView2.setVisibility(0);
                textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper$updateView$$inlined$apply$lambda$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TextView textView3;
                        BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteFullScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                        if (mOnCompleteWrapperListener != null) {
                            textView3 = CompleteFullScreenNormalWrapper.this.mPayStatusButtonView;
                            mOnCompleteWrapperListener.onPayButtonClick(textView3.getText().toString());
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
            releaseQuery();
            this.mBackView.setVisibility(0);
        }
    }

    private final void updatePayValueView() {
        if (getQueryResponseBean() == null || this.mPayTotalValueView == null || this.mPayTotalValueLayout == null) {
            return;
        }
        TradeQueryBean queryResponseBean = getQueryResponseBean();
        if (queryResponseBean == null) {
            l.a();
        }
        if (queryResponseBean.data.trade_info.amount > 0) {
            TextView textView = this.mPayTotalValueView;
            TradeQueryBean queryResponseBean2 = getQueryResponseBean();
            if (queryResponseBean2 == null) {
                l.a();
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(CJPayBasicUtils.getValueStr(queryResponseBean2.data.trade_info.amount), CharSequence.class, "com.byted.broadcast.lite"));
            this.mPayTotalValueLayout.setVisibility(0);
            return;
        }
        this.mPayTotalValueLayout.setVisibility(8);
    }

    private final void updateViewByButtonInfo(int iconResId, int iconBgColorId, String defaultStatusStr, boolean isDefaultBackToCashDesk, boolean isShowStatusButton) {
        this.mPayStatusIconView.setImageResource(iconResId);
        FrameLayout frameLayout = this.mPayStatusIconLayout;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        frameLayout.setBackgroundColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(iconBgColorId));
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.mPayStatusTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(defaultStatusStr, CharSequence.class, "com.byted.broadcast.lite"));
        TextView textView = this.mPayStatusButtonView;
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context2, "context");
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_i_know, "string", "cj_pay_i_know")), CharSequence.class, "com.byted.broadcast.lite"));
        this.mPayStatusButtonView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper$updateViewByButtonInfo$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextView textView2;
                BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteFullScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                if (mOnCompleteWrapperListener != null) {
                    textView2 = CompleteFullScreenNormalWrapper.this.mPayStatusButtonView;
                    mOnCompleteWrapperListener.onPayButtonClick(textView2.getText().toString());
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
        if (isShowStatusButton) {
            this.mPayStatusButtonView.setVisibility(0);
            this.mPayStatusButtonShadowView.setVisibility(0);
        } else {
            this.mPayStatusButtonView.setVisibility(8);
            this.mPayStatusButtonShadowView.setVisibility(8);
        }
    }

    private final void updatePayStatusView(boolean isEnable) {
        TextView textView = this.mPayStatusButtonView;
        if (textView == null) {
            return;
        }
        textView.setEnabled(isEnable);
        Typeface dinFontTypeface = CJPayFontUtils.getDinFontTypeface((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (dinFontTypeface != null) {
            this.mPayTotalUnitView.setTypeface(dinFontTypeface);
        }
        this.mPayStatusButtonView.setTextColor(Color.parseColor(isEnable ? "#2a90d7" : "#999999"));
    }

    private final void setTitleData() {
        CharSequence charSequence;
        TextView textView = this.mMiddleTitleView;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cJPayHostInfo != null ? cJPayHostInfo.titleStr : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(cJPayHostInfo2 != null ? cJPayHostInfo2.titleStr : null, CharSequence.class, "com.byted.broadcast.lite");
        } else {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_payment_result, "string", "cj_pay_integrated_payment_result")), CharSequence.class, "com.byted.broadcast.lite");
        }
        textView.setText(charSequence);
    }
}
