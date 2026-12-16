package com.android.ttcjpaysdk.integrated.counter.wrapper;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.TTCJPayBaseUtils;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.theme.widget.CJPayCustomButton;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayFontUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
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
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CompleteHalfScreenNormalWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020$H\u0016J\b\u0010&\u001a\u00020$H\u0016J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020$H\u0016J\b\u0010,\u001a\u00020$H\u0002J\b\u0010-\u001a\u00020$H\u0016J\b\u0010.\u001a\u00020$H\u0016J\u0010\u0010/\u001a\u00020$2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020$H\u0016J\b\u00103\u001a\u00020$H\u0016J\b\u00104\u001a\u00020$H\u0016J\b\u00105\u001a\u00020$H\u0016J\b\u00106\u001a\u00020$H\u0016J\u0010\u00107\u001a\u00020$2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020$H\u0016J\u0010\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u000209H\u0002J\b\u0010=\u001a\u00020$H\u0002J\b\u0010>\u001a\u00020$H\u0002J \u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u0002092\u0006\u0010B\u001a\u000209H\u0002J0\u0010C\u001a\u00020$2\u0006\u0010D\u001a\u00020\u00052\u0006\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u0002012\u0006\u0010A\u001a\u0002092\u0006\u0010B\u001a\u000209H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\nX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/CompleteHalfScreenNormalWrapper;", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper;", "contentView", "Landroid/view/View;", "resId", "", "(Landroid/view/View;I)V", "mBackView", "Landroid/widget/ImageView;", "mDetailInfoTip", "Landroid/widget/TextView;", "mLoadingLayout", "Landroid/widget/LinearLayout;", "mLoadingOuterLayout", "Landroid/widget/FrameLayout;", "mMiddleTitleView", "getMMiddleTitleView", "()Landroid/widget/TextView;", "setMMiddleTitleView", "(Landroid/widget/TextView;)V", "mPayStatusButtonShadowView", "mPayStatusButtonView", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayCustomButton;", "mPayStatusIconLayout", "getMPayStatusIconLayout", "()Landroid/widget/FrameLayout;", "setMPayStatusIconLayout", "(Landroid/widget/FrameLayout;)V", "mPayStatusIconView", "mPayStatusLayout", "mPayStatusTextLayout", "mPayStatusTextView", "mPayTotalUnitView", "mPayTotalValueView", "mRootView", "backToConfirmDelay", "", "bindData", "bindViews", "delayClosePage", "time", "", "getContentViewLayoutId", "initActions", "initLoadingView", "onStart", "onStop", "processErrorStatus", "errorCode", "", "processFailStatus", "processNetworkTimeoutStatus", "processProcessingStatus", "processSuccessStatus", "processTimeoutStatus", "setLoadingViewAndStatusBar", "isShow", "", "setTitleData", "updatePayStatusView", "isEnable", "updateResultStyle", "updateResultStyleForWxH5Processing", "updateView", "type", "isDefaultBackToCashDesk", "isShowStatusButton", "updateViewByButtonInfo", "iconResId", "iconBgColorId", "defaultStatusStr", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CompleteHalfScreenNormalWrapper extends BaseCompleteWrapper {
    private ImageView mBackView;
    private TextView mDetailInfoTip;
    private LinearLayout mLoadingLayout;
    private FrameLayout mLoadingOuterLayout;
    private TextView mMiddleTitleView;
    private TextView mPayStatusButtonShadowView;
    private CJPayCustomButton mPayStatusButtonView;
    private FrameLayout mPayStatusIconLayout;
    private ImageView mPayStatusIconView;
    private LinearLayout mPayStatusLayout;
    private LinearLayout mPayStatusTextLayout;
    private TextView mPayStatusTextView;
    private TextView mPayTotalUnitView;
    private TextView mPayTotalValueView;
    private LinearLayout mRootView;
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
    public CompleteHalfScreenNormalWrapper(View view, int i) {
        super(view, i);
        l.d(view, "contentView");
        this.resId = i;
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_payment_complete_root_view, "id", "cj_pay_payment_complete_root_view"));
        l.b(findViewById, "contentView.findViewById…yment_complete_root_view)");
        this.mRootView = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_back_view, "id", "cj_pay_back_view"));
        l.b(findViewById2, "contentView.findViewById(R.id.cj_pay_back_view)");
        this.mBackView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_middle_title, "id", "cj_pay_middle_title"));
        l.b(findViewById3, "contentView.findViewById(R.id.cj_pay_middle_title)");
        this.mMiddleTitleView = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_layout, "id", "cj_pay_status_layout"));
        l.b(findViewById4, "contentView.findViewById….id.cj_pay_status_layout)");
        this.mPayStatusLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById4, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById5 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_icon_layout, "id", "cj_pay_status_icon_layout"));
        l.b(findViewById5, "contentView.findViewById…j_pay_status_icon_layout)");
        this.mPayStatusIconLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById5, FrameLayout.class, "com.byted.broadcast.lite");
        View findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_icon, "id", "cj_pay_status_icon"));
        l.b(findViewById6, "contentView.findViewById(R.id.cj_pay_status_icon)");
        this.mPayStatusIconView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById6, ImageView.class, "com.byted.broadcast.lite");
        View findViewById7 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_text_layout, "id", "cj_pay_status_text_layout"));
        l.b(findViewById7, "contentView.findViewById…j_pay_status_text_layout)");
        this.mPayStatusTextLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(findViewById7, LinearLayout.class, "com.byted.broadcast.lite");
        View findViewById8 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_view, "id", "cj_pay_status_view"));
        l.b(findViewById8, "contentView.findViewById(R.id.cj_pay_status_view)");
        this.mPayStatusTextView = (TextView) ZeusTransformUtils.preCheckCast(findViewById8, TextView.class, "com.byted.broadcast.lite");
        View findViewById9 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_status_button, "id", "cj_pay_status_button"));
        l.b(findViewById9, "contentView.findViewById….id.cj_pay_status_button)");
        this.mPayStatusButtonView = (CJPayCustomButton) ZeusTransformUtils.preCheckCast(findViewById9, CJPayCustomButton.class, "com.byted.broadcast.lite");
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
        View findViewById15 = view.findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_detail_info, "id", "cj_pay_detail_info"));
        l.b(findViewById15, "contentView.findViewById(R.id.cj_pay_detail_info)");
        this.mDetailInfoTip = (TextView) ZeusTransformUtils.preCheckCast(findViewById15, TextView.class, "com.byted.broadcast.lite");
    }

    public final TextView getMMiddleTitleView() {
        return this.mMiddleTitleView;
    }

    public final void setMMiddleTitleView(TextView textView) {
        l.d(textView, "<set-?>");
        this.mMiddleTitleView = textView;
    }

    public final FrameLayout getMPayStatusIconLayout() {
        return this.mPayStatusIconLayout;
    }

    public final void setMPayStatusIconLayout(FrameLayout frameLayout) {
        l.d(frameLayout, "<set-?>");
        this.mPayStatusIconLayout = frameLayout;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void bindViews() {
        this.mBackView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_titlebar_left_close, "drawable", "cj_pay_icon_titlebar_left_close"));
        this.mPayStatusButtonView.setEnabled(true);
        updatePayStatusView(true);
        initLoadingView();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void bindData() {
        setTitleData();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void initActions() {
        this.mBackView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenNormalWrapper$initActions$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteHalfScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                if (mOnCompleteWrapperListener != null) {
                    mOnCompleteWrapperListener.onPayButtonClick("返回");
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    /* renamed from: getContentViewLayoutId, reason: from getter */
    public int getResId() {
        return this.resId;
    }

    private final void initLoadingView() {
        this.mLoadingOuterLayout.setVisibility(0);
        this.mLoadingLayout.setVisibility(0);
        this.mLoadingOuterLayout.setPadding(0, CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 100.0f), 0, 0);
    }

    private final void updateView(int type, boolean isDefaultBackToCashDesk, boolean isShowStatusButton) {
        ChannelResult channelResult;
        ChannelInfo channelInfo;
        TradeQueryBean.CJPayTradeQueryData cJPayTradeQueryData;
        TradeInfo tradeInfo;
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
                    this.mPayTotalValueView.setVisibility(0);
                    this.mPayTotalUnitView.setVisibility(0);
                } else {
                    this.mPayTotalValueView.setVisibility(8);
                    this.mPayTotalUnitView.setVisibility(8);
                }
            } else if (type == 2) {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    TradeQueryBean queryResponseBean3 = getQueryResponseBean();
                    String str = null;
                    if (l.a((queryResponseBean3 == null || (cJPayTradeQueryData = queryResponseBean3.data) == null || (tradeInfo = cJPayTradeQueryData.trade_info) == null) ? null : tradeInfo.ptcode, "wx")) {
                        CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                        if (counterTradeConfirmResponseBean != null && (channelResult = counterTradeConfirmResponseBean.data) != null && (channelInfo = channelResult.pay_params) != null) {
                            str = channelInfo.trade_type;
                        }
                        if (l.a(str, CJPayConstant.TT_CJ_PAY_KEY_FOR_CHANNEL_MWEB)) {
                            updateResultStyleForWxH5Processing();
                            backToConfirmDelay();
                        }
                    }
                }
                int mapRes3 = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_processing, "drawable", "cj_pay_icon_pay_processing");
                int mapRes4 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_blue_4c99f3, "color", "cj_pay_color_blue_4c99f3");
                Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context3, "context");
                String string2 = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_processing, "string", "cj_pay_integrated_processing"));
                l.b(string2, "context.resources.getStr…ay_integrated_processing)");
                updateViewByButtonInfo(mapRes3, mapRes4, string2, isDefaultBackToCashDesk, isShowStatusButton);
                updateResultStyle();
            } else if (type == 3) {
                int mapRes5 = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_timeout, "drawable", "cj_pay_icon_pay_timeout");
                int mapRes6 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_orange, "color", "cj_pay_color_orange");
                Context context4 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context4, "context");
                String string3 = ZeusTransformUtils.getResources(context4, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_timeout, "string", "cj_pay_integrated_timeout"));
                l.b(string3, "context.resources.getStr…j_pay_integrated_timeout)");
                updateViewByButtonInfo(mapRes5, mapRes6, string3, isDefaultBackToCashDesk, isShowStatusButton);
                updateResultStyle();
            } else if (type == 4) {
                int mapRes7 = ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_failed, "drawable", "cj_pay_icon_pay_failed");
                int mapRes8 = ZeusTransformUtils.mapRes(R.color.cj_pay_color_red, "color", "cj_pay_color_red");
                Context context5 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context5, "context");
                String string4 = ZeusTransformUtils.getResources(context5, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_failed, "string", "cj_pay_integrated_failed"));
                l.b(string4, "context.resources.getStr…cj_pay_integrated_failed)");
                updateViewByButtonInfo(mapRes7, mapRes8, string4, isDefaultBackToCashDesk, isShowStatusButton);
                updateResultStyle();
            } else if (type == 5) {
                this.mPayStatusIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pay_timeout, "drawable", "cj_pay_icon_pay_timeout"));
                FrameLayout frameLayout2 = this.mPayStatusIconLayout;
                Context context6 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context6, "context");
                frameLayout2.setBackgroundColor(ZeusTransformUtils.getResources(context6, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_orange, "color", "cj_pay_color_orange")));
                TextView textView2 = this.mPayStatusTextView;
                Context context7 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context7, "context");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context7, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_integrated_network_timeout, "string", "cj_pay_integrated_network_timeout")), CharSequence.class, "com.byted.broadcast.lite"));
                this.mPayStatusButtonShadowView.setVisibility(0);
                CJPayCustomButton cJPayCustomButton = this.mPayStatusButtonView;
                Context context8 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayCustomButton.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                l.b(context8, "context");
                cJPayCustomButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context8, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_i_know, "string", "cj_pay_i_know")), CharSequence.class, "com.byted.broadcast.lite"));
                cJPayCustomButton.setVisibility(0);
                cJPayCustomButton.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenNormalWrapper$updateView$$inlined$apply$lambda$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CJPayCustomButton cJPayCustomButton2;
                        BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteHalfScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                        if (mOnCompleteWrapperListener != null) {
                            cJPayCustomButton2 = CompleteHalfScreenNormalWrapper.this.mPayStatusButtonView;
                            mOnCompleteWrapperListener.onPayButtonClick(cJPayCustomButton2.getText().toString());
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite"));
                updateResultStyle();
            }
            releaseQuery();
            this.mBackView.setVisibility(0);
        }
    }

    private final void updateResultStyle() {
        this.mPayTotalValueView.setVisibility(8);
        this.mPayTotalUnitView.setVisibility(8);
        if (this.mDetailInfoTip == null || getQueryResponseBean() == null) {
            return;
        }
        TradeQueryBean queryResponseBean = getQueryResponseBean();
        if (queryResponseBean == null) {
            l.a();
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(queryResponseBean.data.trade_info.trade_status_desc_msg, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.mDetailInfoTip;
            TradeQueryBean queryResponseBean2 = getQueryResponseBean();
            if (queryResponseBean2 == null) {
                l.a();
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(queryResponseBean2.data.trade_info.trade_status_desc_msg, CharSequence.class, "com.byted.broadcast.lite"));
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            textView.setTextColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_153, "color", "cj_pay_color_gray_153")));
            textView.setVisibility(0);
            return;
        }
        this.mDetailInfoTip.setVisibility(8);
    }

    private final void updateResultStyleForWxH5Processing() {
        this.mPayStatusIconView.setImageResource(ZeusTransformUtils.mapRes(R.drawable.cj_pay_cry_face_icon, "drawable", "cj_pay_cry_face_icon"));
        this.mPayStatusTextLayout.setVisibility(8);
        this.mPayStatusButtonView.setVisibility(8);
        this.mPayStatusButtonShadowView.setVisibility(8);
        TextView textView = this.mDetailInfoTip;
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        sb.append(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_query_result_not_success, "string", "cj_pay_query_result_not_success")));
        sb.append("\n");
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context2, "context");
        sb.append(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_going_to_confirm, "string", "cj_pay_going_to_confirm")));
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"));
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(textView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context3, "context");
        textView.setTextColor(ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_161823_opacity_75, "color", "cj_pay_color_gray_161823_opacity_75")));
        textView.setVisibility(0);
    }

    public void updateViewByButtonInfo(int iconResId, int iconBgColorId, String defaultStatusStr, boolean isDefaultBackToCashDesk, boolean isShowStatusButton) {
        l.d(defaultStatusStr, "defaultStatusStr");
        this.mPayStatusIconView.setImageResource(iconResId);
        FrameLayout frameLayout = this.mPayStatusIconLayout;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        frameLayout.setBackgroundColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(iconBgColorId));
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.mPayStatusTextView.setText((CharSequence) ZeusTransformUtils.preCheckCast(defaultStatusStr, CharSequence.class, "com.byted.broadcast.lite"));
        CJPayCustomButton cJPayCustomButton = this.mPayStatusButtonView;
        Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context2, "context");
        cJPayCustomButton.setText((CharSequence) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_i_know, "string", "cj_pay_i_know")), CharSequence.class, "com.byted.broadcast.lite"));
        this.mPayStatusButtonView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenNormalWrapper$updateViewByButtonInfo$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayCustomButton cJPayCustomButton2;
                BaseCompleteWrapper.OnCompleteWrapperListener mOnCompleteWrapperListener = CompleteHalfScreenNormalWrapper.this.getMOnCompleteWrapperListener();
                if (mOnCompleteWrapperListener != null) {
                    cJPayCustomButton2 = CompleteHalfScreenNormalWrapper.this.mPayStatusButtonView;
                    mOnCompleteWrapperListener.onPayButtonClick(cJPayCustomButton2.getText().toString());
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
        if (this.mPayStatusButtonView == null) {
            return;
        }
        Typeface dinFontTypeface = CJPayFontUtils.getDinFontTypeface((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        if (dinFontTypeface != null) {
            this.mPayTotalUnitView.setTypeface(dinFontTypeface);
        }
        this.mPayStatusButtonView.setEnabled(isEnable);
        this.mPayStatusButtonView.setVisibility(0);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processNetworkTimeoutStatus() {
        updateView(5, false, false);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processErrorStatus(String errorCode) {
        CJPayTradeQueryLiveHeart mTradeQueryLiveHeart;
        l.d(errorCode, "errorCode");
        if (errorCode.hashCode() == 623413620 && errorCode.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_LOGIN_INVALID)) {
            releaseQuery();
            CJPayCallBackCenter.getInstance().setResultCode(108);
            TTCJPayBaseUtils.finishAll();
            return;
        }
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart2 == null) {
                l.a();
            }
            if (mTradeQueryLiveHeart2.isLastRequest()) {
                updateView(2, false, true);
                return;
            }
        }
        if (getMTradeQueryLiveHeart() == null || (mTradeQueryLiveHeart = getMTradeQueryLiveHeart()) == null) {
            return;
        }
        mTradeQueryLiveHeart.goOnQuerying();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processProcessingStatus() {
        if (getMTradeQueryLiveHeart() != null) {
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart == null) {
                l.a();
            }
            if (mTradeQueryLiveHeart.isLastRequest()) {
                updateView(2, false, true);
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
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processSuccessStatus() {
        updateView(1, false, false);
        int i = ShareData.checkoutResponseBean != null ? (int) ShareData.checkoutResponseBean.data.cashdesk_show_conf.remain_time_s : -1;
        if (i > 0) {
            delayClosePage(i * 1000);
            return;
        }
        if (i != 0 || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        ((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper
    public void processTimeoutStatus() {
        updateView(3, true, true);
    }

    public void setTitleData() {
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

    private final void delayClosePage(long time) {
        this.mRootView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenNormalWrapper$delayClosePage$1
            @Override // java.lang.Runnable
            public final void run() {
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteHalfScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteHalfScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing() || ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteHalfScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteHalfScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context2 == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite")).onBackPressed();
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"), time);
    }

    private final void backToConfirmDelay() {
        this.mRootView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenNormalWrapper$backToConfirmDelay$1
            @Override // java.lang.Runnable
            public final void run() {
                CJPayCompleteFragment.ActionListener actionListener;
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteHalfScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CompleteHalfScreenNormalWrapper.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context == null) {
                        throw new u("null cannot be cast to non-null type android.app.Activity");
                    }
                    if (((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite")).isFinishing() || (actionListener = CompleteHalfScreenNormalWrapper.this.getActionListener()) == null) {
                        return;
                    }
                    actionListener.backToConfirmFragment();
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"), 1500L);
    }
}
