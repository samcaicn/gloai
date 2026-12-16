package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.base.framework.BaseFragmentListener;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.theme.widget.CJPayLightTextView;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.android.ttcjpaysdk.base.ui.widget.ExtendRecyclerView;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.IntegratedFactory;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelData;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CreditPayMethods;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeData;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SingleBtnBox;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeSumInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDyPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import org.json.JSONObject;

/* compiled from: CJPayMethodFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001XB\u0005¢\u0006\u0002\u0010\u0004J \u0010\u001f\u001a\u00020 2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012H\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0014H\u0014J\u0012\u0010%\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010'\u001a\u00020\u001cH\u0014J\n\u0010(\u001a\u0004\u0018\u00010)H\u0014J\b\u0010*\u001a\u00020\u001cH\u0016J\n\u0010+\u001a\u0004\u0018\u00010,H\u0014J\u0010\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020/H\u0002J\u0010\u00100\u001a\u00020#2\u0006\u0010.\u001a\u00020/H\u0002J\u0006\u00101\u001a\u00020 J\b\u00102\u001a\u00020#H\u0007J\u0018\u00103\u001a\u00020#2\u0006\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020 H\u0016J\u0012\u00106\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u00107\u001a\u00020#H\u0002J\b\u00108\u001a\u00020#H\u0014J\b\u00109\u001a\u00020#H\u0002J\u001c\u0010:\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u00142\b\u0010;\u001a\u0004\u0018\u00010<H\u0014J\u0010\u0010=\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0011H\u0002J\b\u0010>\u001a\u00020#H\u0002J\b\u0010?\u001a\u00020#H\u0002J\b\u0010@\u001a\u00020 H\u0002J\u000e\u0010A\u001a\u00020#2\u0006\u0010B\u001a\u00020 J\b\u0010C\u001a\u00020#H\u0016J\u0010\u0010D\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0011H\u0002J\u000e\u0010E\u001a\u00020#2\u0006\u0010F\u001a\u00020\u001cJ\u0006\u0010G\u001a\u00020#J\u000e\u0010H\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0011J\u0012\u0010I\u001a\u00020#2\b\u0010J\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010K\u001a\u00020#2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u0010L\u001a\u00020#2\b\u0010J\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010M\u001a\u00020#2\b\u0010.\u001a\u0004\u0018\u00010NH\u0016J\u0012\u0010O\u001a\u00020#2\b\u0010J\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010P\u001a\u00020#2\b\u0010.\u001a\u0004\u0018\u00010QH\u0016J\u0018\u0010R\u001a\u00020#2\u0006\u0010S\u001a\u00020,2\u0006\u0010&\u001a\u00020\u0011H\u0002J\u0018\u0010T\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00112\u0006\u0010U\u001a\u00020,H\u0002J\u000e\u0010V\u001a\u00020#2\u0006\u0010W\u001a\u00020 R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Y"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment;", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CommonFragment;", "Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayConfirmPresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayConfirmView;", "()V", "CJPayDiscountTipsView", "Landroid/widget/TextView;", "actionListener", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment$ActionListener;", "getActionListener", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment$ActionListener;", "setActionListener", "(Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment$ActionListener;)V", "adapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayMethodAdapter;", "cardMethods", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "Lkotlin/collections/ArrayList;", "headerView", "Landroid/view/View;", "incomePayFailInfoIcon", "Landroid/widget/ImageView;", "incomePayFailTipsView", "Lcom/android/ttcjpaysdk/base/theme/widget/CJPayLightTextView;", "recyclerView", "Lcom/android/ttcjpaysdk/base/ui/widget/ExtendRecyclerView;", "showStyle", "", "wrapper", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseMethodWrapper;", "addAnotherMethodForNewCard", "", "cardMethodsList", "bindViews", "", "contentView", "clearCreditPayVoucherChoose", "info", "getContentViewLayoutId", "getModel", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "getOutAnim", "getSource", "", "handleError", "result", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterTradeConfirmResponseBean;", "handleSuccess", "hasVouchers", "hideLoading", "inOrOutWithAnimation", "isWithAnimation", "isShow", "initActions", "initCardMethodData", "initData", "initRecyclerView", "initViews", "savedInstanceState", "Landroid/os/Bundle;", "logCardClicked", "logPageShow", "measureAndTryAddAnotherNewCard", "measureIfScrollable", "refreshCardList", "isInsufficent", "refreshData", "refreshSelect", "setOutAnim", "outAnim", "setUnionPayDisable", "showLoading", "tradeConfirmFailure", "message", "tradeConfirmSuccess", "tradeCreateFailure", "tradeCreateSuccess", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "tradeQueryFailure", "tradeQuerySuccess", "Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean;", "walletCashierAddNewCardClick", "from", "walletCashierAddNewCardShow", "frontBankCode", "walletCashierMethodPageBackClick", "isShowInsufficient", "ActionListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayMethodFragment extends CommonFragment<CJPayConfirmPresenter> implements CJPayCounterContract.CJPayConfirmView {
    private TextView CJPayDiscountTipsView;
    private HashMap _$_findViewCache;
    private ActionListener actionListener;
    private CJPayMethodAdapter adapter;
    private ArrayList<PaymentMethodInfo> cardMethods = new ArrayList<>();
    private View headerView;
    private ImageView incomePayFailInfoIcon;
    private CJPayLightTextView incomePayFailTipsView;
    private ExtendRecyclerView recyclerView;
    private int showStyle;
    private BaseMethodWrapper wrapper;

    /* compiled from: CJPayMethodFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&J\b\u0010\u0011\u001a\u00020\u000fH&J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001aH&¨\u0006\u001b"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment$ActionListener;", "Lcom/android/ttcjpaysdk/base/framework/BaseFragmentListener;", "closeAll", "", "getCreditPayFailDesc", "", "getIncomeNotAvailableMsg", "getIncomePayFailDilogData", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "getIncomePayFailTipsMsg", "gotoBindCard", "gotoCombinePayFragment", "paymentType", "gotoConfirm", "isBalanceLimit", "", "isIncomePayFail", "isShowIncomePayFailTips", "onClickIconTips", "info", "setCheckoutResponseBean", "jsonObject", "Lorg/json/JSONObject;", "showOuterPayRiskInfoDialog", "activityInfo", "clickListener", "Landroid/view/View$OnClickListener;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ActionListener extends BaseFragmentListener {
        void closeAll();

        String getCreditPayFailDesc();

        String getIncomeNotAvailableMsg();

        IconTips getIncomePayFailDilogData();

        String getIncomePayFailTipsMsg();

        void gotoBindCard();

        void gotoCombinePayFragment(String paymentType);

        void gotoConfirm();

        boolean isBalanceLimit();

        boolean isIncomePayFail();

        boolean isShowIncomePayFailTips();

        void onClickIconTips(IconTips info);

        void setCheckoutResponseBean(JSONObject jsonObject);

        boolean showOuterPayRiskInfoDialog(String activityInfo, View.OnClickListener clickListener);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment, com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment, com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public String getSource() {
        return "支付收银台";
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void inOrOutWithAnimation(boolean isWithAnimation, boolean isShow) {
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initViews(View contentView, Bundle savedInstanceState) {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment, com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment
    public void refreshData() {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeCreateFailure(String message) {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeCreateSuccess(CounterResponseBean result) {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeQueryFailure(String message) {
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeQuerySuccess(TradeQueryBean result) {
    }

    public static final /* synthetic */ CJPayConfirmPresenter access$getPresenter(CJPayMethodFragment cJPayMethodFragment) {
        return (CJPayConfirmPresenter) ZeusTransformUtils.preCheckCast(cJPayMethodFragment.getPresenter(), CJPayConfirmPresenter.class, "com.byted.broadcast.lite");
    }

    public final ActionListener getActionListener() {
        return this.actionListener;
    }

    public final void setActionListener(ActionListener actionListener) {
        this.actionListener = (ActionListener) ZeusTransformUtils.wrapperContextForParams(actionListener, ActionListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public int getContentViewLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_method_layout, "layout", "cj_pay_fragment_integrated_method_layout");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void bindViews(View contentView) {
        l.d(contentView, "contentView");
        this.showStyle = ShareData.checkoutResponseBean != null ? ShareData.checkoutResponseBean.data.cashdesk_show_conf.show_style : 0;
        this.wrapper = IntegratedFactory.INSTANCE.getMethodWrapper(contentView, this.showStyle);
        initRecyclerView();
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initData() {
        BaseMethodWrapper baseMethodWrapper = this.wrapper;
        if (baseMethodWrapper != null) {
            baseMethodWrapper.bindData(ShareData.checkoutResponseBean);
        }
        initCardMethodData();
        CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
        if (cJPayMethodAdapter != null) {
            cJPayMethodAdapter.dataChangedNotify(this.cardMethods);
        }
        measureAndTryAddAnotherNewCard();
        logPageShow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean measureIfScrollable() {
        ExtendRecyclerView extendRecyclerView = this.recyclerView;
        if (extendRecyclerView != null ? extendRecyclerView.canScrollVertically(1) : false) {
            return true;
        }
        ExtendRecyclerView extendRecyclerView2 = this.recyclerView;
        return extendRecyclerView2 != null ? extendRecyclerView2.canScrollVertically(-1) : false;
    }

    private final void measureAndTryAddAnotherNewCard() {
        ExtendRecyclerView extendRecyclerView = this.recyclerView;
        if (extendRecyclerView != null) {
            extendRecyclerView.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$measureAndTryAddAnotherNewCard$1
                /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
                
                    r0 = r2.this$0.adapter;
                 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r2 = this;
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.this
                        boolean r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.access$measureIfScrollable(r0)
                        if (r0 == 0) goto L25
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.this
                        java.util.ArrayList r1 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.access$getCardMethods$p(r0)
                        boolean r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.access$addAnotherMethodForNewCard(r0, r1)
                        if (r0 == 0) goto L25
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.this
                        com.android.ttcjpaysdk.integrated.counter.adapter.CJPayMethodAdapter r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.access$getAdapter$p(r0)
                        if (r0 == 0) goto L25
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment r1 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.this
                        java.util.ArrayList r1 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.access$getCardMethods$p(r1)
                        r0.dataChangedNotify(r1)
                    L25:
                        boolean r0 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.isUnionPayAvailable
                        if (r0 != 0) goto L2e
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment r0 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.this
                        r0.setUnionPayDisable()
                    L2e:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$measureAndTryAddAnotherNewCard$1.run():void");
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean addAnotherMethodForNewCard(final ArrayList<PaymentMethodInfo> cardMethodsList) {
        PayTypeInfo payTypeInfo;
        SubPayTypeSumInfo subPayTypeSumInfo;
        SubPayTypeSumInfo.ZoneSplitInfo zoneSplitInfo;
        ViewTreeObserver viewTreeObserver;
        PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
        if (cJPayPayTypeItemInfo == null || (payTypeInfo = cJPayPayTypeItemInfo.paytype_info) == null || (subPayTypeSumInfo = payTypeInfo.sub_pay_type_sum_info) == null || (zoneSplitInfo = subPayTypeSumInfo.zone_split_info) == null) {
            return false;
        }
        CJPayDyPaymentMethodUtils.Companion companion = CJPayDyPaymentMethodUtils.INSTANCE;
        SubPayTypeInfo subPayTypeInfo = zoneSplitInfo.other_card_info;
        l.b(subPayTypeInfo, "zoneSplitInfo.other_card_info");
        final PaymentMethodInfo createPaymentMethodForNewCard = companion.createPaymentMethodForNewCard(subPayTypeInfo, false);
        cardMethodsList.add(createPaymentMethodForNewCard);
        final w.a aVar = new w.a();
        aVar.a = false;
        ExtendRecyclerView extendRecyclerView = this.recyclerView;
        if (extendRecyclerView == null || (viewTreeObserver = extendRecyclerView.getViewTreeObserver()) == null) {
            return true;
        }
        viewTreeObserver.addOnScrollChangedListener((ViewTreeObserver.OnScrollChangedListener) ZeusTransformUtils.preCheckCast(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$addAnotherMethodForNewCard$$inlined$let$lambda$1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                ExtendRecyclerView extendRecyclerView2;
                CJPayMethodAdapter cJPayMethodAdapter;
                extendRecyclerView2 = this.recyclerView;
                RecyclerView.LayoutManager layoutManager = extendRecyclerView2 != null ? extendRecyclerView2.getLayoutManager() : null;
                if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                    layoutManager = null;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
                if (linearLayoutManager != null) {
                    Integer valueOf = Integer.valueOf(linearLayoutManager.findLastCompletelyVisibleItemPosition());
                    int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
                    cJPayMethodAdapter = this.adapter;
                    Integer num = intValue == (cJPayMethodAdapter != null ? cJPayMethodAdapter.getItemCount() : 0) - 1 ? valueOf : null;
                    if (num != null) {
                        ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
                        if (aVar.a) {
                            return;
                        }
                        CJPayMethodFragment cJPayMethodFragment = this;
                        PaymentMethodInfo paymentMethodInfo = createPaymentMethodForNewCard;
                        String str = paymentMethodInfo.front_bank_code;
                        l.b(str, "bankCardInfo.front_bank_code");
                        cJPayMethodFragment.walletCashierAddNewCardShow(paymentMethodInfo, str);
                        aVar.a = true;
                    }
                }
            }
        }, ViewTreeObserver.OnScrollChangedListener.class, "com.byted.broadcast.lite"));
        return true;
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initActions(View contentView) {
        BaseMethodWrapper baseMethodWrapper = this.wrapper;
        if (baseMethodWrapper != null) {
            baseMethodWrapper.initActions();
        }
        CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
        if (cJPayMethodAdapter != null) {
            cJPayMethodAdapter.setOnMethodAdapterListener((CJPayMethodAdapter.OnMethodAdapterListener) ZeusTransformUtils.preCheckCast(new CJPayMethodFragment$initActions$1(this), CJPayMethodAdapter.OnMethodAdapterListener.class, "com.byted.broadcast.lite"));
        }
    }

    public final void showLoading(PaymentMethodInfo info) {
        l.d(info, "info");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            paymentMethodInfo.isShowLoading = false;
            if (l.a(paymentMethodInfo, info)) {
                paymentMethodInfo.isShowLoading = true;
            }
        }
        CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
        if (cJPayMethodAdapter != null) {
            cJPayMethodAdapter.dataChangedNotify(this.cardMethods);
        }
    }

    public final void hideLoading() {
        new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$hideLoading$1
            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList;
                CJPayMethodAdapter cJPayMethodAdapter;
                ArrayList<PaymentMethodInfo> arrayList2;
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayMethodFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity == null || !fragmentActivity.isFinishing()) {
                    ShareData shareData = CJPayMethodFragment.this.getShareData();
                    if (shareData != null) {
                        shareData.isMethodItemOnclickEnable = true;
                    }
                    arrayList = CJPayMethodFragment.this.cardMethods;
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        ((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite")).isShowLoading = false;
                    }
                    cJPayMethodAdapter = CJPayMethodFragment.this.adapter;
                    if (cJPayMethodAdapter != null) {
                        arrayList2 = CJPayMethodFragment.this.cardMethods;
                        cJPayMethodAdapter.dataChangedNotify(arrayList2);
                    }
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"), 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshSelect(PaymentMethodInfo info) {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            paymentMethodInfo.isChecked = false;
            if (l.a(paymentMethodInfo, info)) {
                paymentMethodInfo.isChecked = true;
            }
        }
        CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
        if (cJPayMethodAdapter != null) {
            cJPayMethodAdapter.dataChangedNotify(this.cardMethods);
        }
    }

    public final void setUnionPayDisable() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = i + 1;
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo.isUnionPay()) {
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                paymentMethodInfo.disableUnionPayBindCard(context != null ? context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_no_available_union_pay_card, "string", "cj_pay_no_available_union_pay_card")) : null);
                i2 = i;
            }
            i = i3;
        }
        if (i2 != -1) {
            ArrayList<PaymentMethodInfo> arrayList = this.cardMethods;
            arrayList.add(arrayList.remove(i2));
            CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
            if (cJPayMethodAdapter != null) {
                cJPayMethodAdapter.dataChangedNotify(this.cardMethods);
            }
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment
    public MvpModel getModel() {
        return (MvpModel) ZeusTransformUtils.preCheckCast(new CJPayCounterModel(), MvpModel.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x018c, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() > 0) == true) goto L95;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initRecyclerView() {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.initRecyclerView():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r1 != null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initCardMethodData() {
        /*
            r5 = this;
            java.util.ArrayList<com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo> r0 = r5.cardMethods
            r0.clear()
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper r0 = r5.wrapper
            r1 = 0
            if (r0 == 0) goto L17
            com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$ActionListener r2 = r5.actionListener
            if (r2 == 0) goto L13
            boolean r2 = r2.isBalanceLimit()
            goto L14
        L13:
            r2 = 0
        L14:
            r0.setBanlanceLimit(r2)
        L17:
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper r0 = r5.wrapper
            if (r0 == 0) goto L26
            com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$ActionListener r2 = r5.actionListener
            if (r2 == 0) goto L23
            boolean r1 = r2.isIncomePayFail()
        L23:
            r0.setIncomePayFailStatus(r1)
        L26:
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper r0 = r5.wrapper
            if (r0 == 0) goto L3a
            com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$ActionListener r1 = r5.actionListener
            if (r1 == 0) goto L35
            java.lang.String r1 = r1.getIncomeNotAvailableMsg()
            if (r1 == 0) goto L35
            goto L37
        L35:
            java.lang.String r1 = ""
        L37:
            r0.setIncomePayNotAvailableTips(r1)
        L3a:
            java.util.ArrayList<com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo> r0 = r5.cardMethods
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper r1 = r5.wrapper
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r1 == 0) goto L5b
            com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r3 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
            com.android.ttcjpaysdk.integrated.counter.beans.ShareData r4 = r5.getShareData()
            if (r4 == 0) goto L4f
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r4 = r4.selectPaymentMethodInfo
            if (r4 == 0) goto L4f
            goto L54
        L4f:
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r4 = new com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo
            r4.<init>()
        L54:
            java.util.ArrayList r1 = r1.getCardInfoList(r3, r4)
            if (r1 == 0) goto L5b
            goto L60
        L5b:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L60:
            java.lang.Class<java.util.Collection> r3 = java.util.Collection.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)
            java.util.Collection r1 = (java.util.Collection) r1
            r0.addAll(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.initCardMethodData():void");
    }

    public final void refreshCardList(boolean isInsufficent) {
        View view;
        ExtendRecyclerView extendRecyclerView;
        if (isInsufficent) {
            ShareData shareData = getShareData();
            if (shareData != null) {
                shareData.isShowInsufficient = true;
            }
            ExtendRecyclerView extendRecyclerView2 = this.recyclerView;
            if ((extendRecyclerView2 != null ? extendRecyclerView2.getHeaderViewsCount() : 0) > 0 && (view = this.headerView) != null && (extendRecyclerView = this.recyclerView) != null) {
                if (view == null) {
                    l.a();
                }
                extendRecyclerView.removeHeaderView(view);
            }
        }
        BaseMethodWrapper baseMethodWrapper = this.wrapper;
        if (baseMethodWrapper != null) {
            baseMethodWrapper.bindData(ShareData.checkoutResponseBean);
        }
        initCardMethodData();
        CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
        if (cJPayMethodAdapter != null) {
            cJPayMethodAdapter.dataChangedNotify(this.cardMethods);
        }
        measureAndTryAddAnotherNewCard();
    }

    public final boolean hasVouchers() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (CJPayPaymentMethodUtils.INSTANCE.isEnable(paymentMethodInfo) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierAddNewCardClick(String from, PaymentMethodInfo info) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", from);
            jSONObject.put("method", "addcard");
            CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
            BaseMethodWrapper baseMethodWrapper = this.wrapper;
            jSONObject.put("activity_info", companion.getDiscountReportInfo(info, baseMethodWrapper != null ? baseMethodWrapper.getFrontBankCode(info) : null));
            jSONObject.put("addcard_info", info.title);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_add_newcard_click", jSONObject);
    }

    private final void logPageShow() {
        BaseMethodWrapper baseMethodWrapper = this.wrapper;
        if (baseMethodWrapper != null) {
            ArrayList<PaymentMethodInfo> arrayList = this.cardMethods;
            ActionListener actionListener = this.actionListener;
            baseMethodWrapper.logPageShow(arrayList, actionListener != null ? actionListener.getIncomePayFailDilogData() : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(11:3|4|8|9|(7:22|(2:24|(2:29|30))(1:31)|13|(1:15)(1:21)|16|17|18)(1:11)|12|13|(0)(0)|16|17|18)|45|8|9|(0)(0)|12|13|(0)(0)|16|17|18) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0071, code lost:
    
        if (r1.equals(com.android.ttcjpaysdk.base.CJPayConstant.TT_CJ_PAY_KEY_FOR_ADD_SPECIFIC_BANK_CARD) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0021, code lost:
    
        if (r1.equals(com.android.ttcjpaysdk.base.CJPayConstant.TT_CJ_PAY_KEY_FOR_ADD_SPECIFIC_BANK_CARD) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (r1.equals(com.android.ttcjpaysdk.base.CJPayConstant.TT_CJ_PAY_KEY_FOR_ADD_NORMAL_BANK_CARD) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        r1 = "添加银行卡";
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085 A[Catch: Exception -> 0x0092, TryCatch #0 {Exception -> 0x0092, blocks: (B:9:0x004d, B:12:0x0076, B:13:0x0078, B:15:0x0085, B:16:0x008b, B:22:0x0057, B:27:0x0066, B:31:0x006d), top: B:8:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057 A[Catch: Exception -> 0x0092, TryCatch #0 {Exception -> 0x0092, blocks: (B:9:0x004d, B:12:0x0076, B:13:0x0078, B:15:0x0085, B:16:0x008b, B:22:0x0057, B:27:0x0066, B:31:0x006d), top: B:8:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logCardClicked(com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r7) {
        /*
            r6 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = r7.paymentType
            java.lang.String r2 = "addnormalcard"
            java.lang.String r3 = "addspecificcard"
            if (r1 != 0) goto Le
            goto L4b
        Le:
            int r4 = r1.hashCode()
            switch(r4) {
                case -1066391653: goto L3f;
                case -339185956: goto L33;
                case 674559759: goto L27;
                case 707136099: goto L1d;
                case 1066291160: goto L16;
                default: goto L15;
            }
        L15:
            goto L4b
        L16:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L4b
            goto L23
        L1d:
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L4b
        L23:
            java.lang.String r1 = "添加银行卡"
            goto L4d
        L27:
            java.lang.String r4 = "creditpay"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L4b
            java.lang.String r1 = "信用支付"
            goto L4d
        L33:
            java.lang.String r4 = "balance"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L4b
            java.lang.String r1 = "余额"
            goto L4d
        L3f:
            java.lang.String r4 = "quickpay"
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L4b
            java.lang.String r1 = "银行卡"
            goto L4d
        L4b:
            java.lang.String r1 = ""
        L4d:
            java.lang.String r4 = "icon_name"
            r0.put(r4, r1)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = r7.paymentType     // Catch: java.lang.Exception -> L92
            if (r1 != 0) goto L57
            goto L76
        L57:
            int r4 = r1.hashCode()     // Catch: java.lang.Exception -> L92
            r5 = 707136099(0x2a260a63, float:1.4747365E-13)
            if (r4 == r5) goto L6d
            r3 = 1066291160(0x3f8e4fd8, float:1.1118116)
            if (r4 == r3) goto L66
            goto L76
        L66:
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Exception -> L92
            if (r1 == 0) goto L76
            goto L73
        L6d:
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Exception -> L92
            if (r1 == 0) goto L76
        L73:
            java.lang.String r1 = "addcard"
            goto L78
        L76:
            java.lang.String r1 = r7.paymentType     // Catch: java.lang.Exception -> L92
        L78:
            java.lang.String r2 = "method"
            r0.put(r2, r1)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = "activity_info"
            com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils$Companion r2 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils.INSTANCE     // Catch: java.lang.Exception -> L92
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseMethodWrapper r3 = r6.wrapper     // Catch: java.lang.Exception -> L92
            if (r3 == 0) goto L8a
            java.lang.String r3 = r3.getFrontBankCode(r7)     // Catch: java.lang.Exception -> L92
            goto L8b
        L8a:
            r3 = 0
        L8b:
            org.json.JSONArray r7 = r2.getDiscountReportInfo(r7, r3)     // Catch: java.lang.Exception -> L92
            r0.put(r1, r7)     // Catch: java.lang.Exception -> L92
        L92:
            com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils$Companion r7 = com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils.INSTANCE
            java.lang.String r1 = "wallet_cashier_method_page_click"
            r7.onEvent(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment.logCardClicked(com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierAddNewCardShow(PaymentMethodInfo info, String frontBankCode) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_info", CJPayDiscountUtils.INSTANCE.getDiscountReportInfo(info, frontBankCode));
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_add_newcard_show", jSONObject);
    }

    public final void walletCashierMethodPageBackClick(boolean isShowInsufficient) {
        JSONObject jSONObject = new JSONObject();
        try {
            ActionListener actionListener = this.actionListener;
            IconTips incomePayFailDilogData = actionListener != null ? actionListener.getIncomePayFailDilogData() : null;
            if (isShowInsufficient) {
                jSONObject.put("error_info", "银行卡余额不足");
            } else {
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(incomePayFailDilogData != null ? incomePayFailDilogData.error_message : null, CharSequence.class, "com.byted.broadcast.lite"))) {
                    jSONObject.put("error_info", incomePayFailDilogData != null ? incomePayFailDilogData.error_message : null);
                }
            }
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_method_page_back_click", jSONObject);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeConfirmSuccess(CounterTradeConfirmResponseBean result) {
        if (result != null) {
            if (result.isResponseOk()) {
                handleSuccess(result);
            } else {
                handleError(result);
            }
        }
    }

    private final void handleSuccess(CounterTradeConfirmResponseBean result) {
        JSONObject jSONObject;
        ShareData.tradeConfirmResponseBean = result;
        ShareData.tradeConfirmResponseBean.data.pay_params.channel_data = (ChannelData) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(new JSONObject(ShareData.tradeConfirmResponseBean.data.pay_params.data), ChannelData.class), ChannelData.class, "com.byted.broadcast.lite");
        ActionListener actionListener = this.actionListener;
        if (actionListener != null) {
            actionListener.gotoBindCard();
        }
        try {
            jSONObject = new JSONObject(ShareData.tradeConfirmResponseBean.data.pay_params.data);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        ActionListener actionListener2 = this.actionListener;
        if (actionListener2 != null) {
            actionListener2.setCheckoutResponseBean(jSONObject);
        }
    }

    private final void handleError(CounterTradeConfirmResponseBean result) {
        hideLoading();
        String str = result.error.type;
        if (str != null && str.hashCode() == -1483538319 && str.equals("single_btn_box")) {
            String str2 = result.error.type_cnt;
            l.b(str2, "result.error.type_cnt");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                CJPayBasicUtils.displayToast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), result.error.msg);
                return;
            }
            SingleBtnBox singleBtnBox = (SingleBtnBox) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(result.error.type_cnt, SingleBtnBox.class), SingleBtnBox.class, "com.byted.broadcast.lite");
            if (singleBtnBox != null) {
                CJPayDialogUtils.initDialog(CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).setTitle(singleBtnBox.body_text).setSingleBtnStr(singleBtnBox.btn_text).setSingleBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment$handleError$$inlined$let$lambda$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CJPayMethodFragment.ActionListener actionListener = CJPayMethodFragment.this.getActionListener();
                        if (actionListener != null) {
                            actionListener.closeAll();
                        }
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite")).setWidth(270)).show();
                return;
            }
            return;
        }
        CJPayBasicUtils.displayToast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), result.error.msg);
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeConfirmFailure(String message) {
        hideLoading();
    }

    public final void setOutAnim(int outAnim) {
        BaseMethodWrapper baseMethodWrapper = this.wrapper;
        if (baseMethodWrapper != null) {
            baseMethodWrapper.setOutAnim(outAnim);
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public int getOutAnim() {
        BaseMethodWrapper baseMethodWrapper = this.wrapper;
        if (baseMethodWrapper != null) {
            return baseMethodWrapper.getOutAnim();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearCreditPayVoucherChoose(PaymentMethodInfo info) {
        Object obj;
        CreditPayMethods creditPayMethods;
        Object obj2;
        PayTypeData payTypeData;
        ArrayList<CreditPayMethods> arrayList;
        PayTypeData payTypeData2;
        ArrayList<CreditPayMethods> arrayList2;
        Object obj3;
        PayTypeData payTypeData3;
        PayTypeData payTypeData4;
        ArrayList<CreditPayMethods> arrayList3;
        Object obj4;
        Object obj5;
        Object obj6;
        PayTypeData payTypeData5;
        ArrayList<CreditPayMethods> arrayList4;
        PayTypeData payTypeData6;
        ArrayList<CreditPayMethods> arrayList5;
        Object obj7;
        if (info == null) {
            return;
        }
        int i = 0;
        Object obj8 = null;
        if (!l.a(info.paymentType, "creditpay")) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj5 = null;
                    break;
                } else {
                    obj5 = it.next();
                    if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj5, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, "creditpay")) {
                        break;
                    }
                }
            }
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj5, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo != null && (payTypeData6 = paymentMethodInfo.pay_type_data) != null && (arrayList5 = payTypeData6.credit_pay_methods) != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList5, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj7 = null;
                        break;
                    } else {
                        obj7 = it2.next();
                        if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(obj7, CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                            break;
                        }
                    }
                }
                CreditPayMethods creditPayMethods2 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(obj7, CreditPayMethods.class, "com.byted.broadcast.lite");
                if (creditPayMethods2 != null) {
                    creditPayMethods2.choose = false;
                }
            }
            CJPayMethodAdapter cJPayMethodAdapter = this.adapter;
            if (cJPayMethodAdapter != null) {
                cJPayMethodAdapter.notifyDataSetChanged();
            }
            ArrayList<SubPayTypeInfo> arrayList6 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList6, "ShareData.getCJPayPayTyp…fo.sub_pay_type_info_list");
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList6, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj6 = null;
                    break;
                } else {
                    obj6 = it3.next();
                    if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj6, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                        break;
                    }
                }
            }
            SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj6, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if (subPayTypeInfo == null || (payTypeData5 = subPayTypeInfo.pay_type_data) == null || (arrayList4 = payTypeData5.credit_pay_methods) == null) {
                return;
            }
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList4, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next = it4.next();
                if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(next, CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                    obj8 = next;
                    break;
                }
            }
            CreditPayMethods creditPayMethods3 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(obj8, CreditPayMethods.class, "com.byted.broadcast.lite");
            if (creditPayMethods3 != null) {
                creditPayMethods3.choose = false;
                return;
            }
            return;
        }
        Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it5.next();
                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, "creditpay")) {
                    break;
                }
            }
        }
        PaymentMethodInfo paymentMethodInfo2 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite");
        if (paymentMethodInfo2 == null || (payTypeData4 = paymentMethodInfo2.pay_type_data) == null || (arrayList3 = payTypeData4.credit_pay_methods) == null) {
            creditPayMethods = null;
        } else {
            Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it6.hasNext()) {
                    obj4 = null;
                    break;
                } else {
                    obj4 = it6.next();
                    if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(obj4, CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                        break;
                    }
                }
            }
            creditPayMethods = (CreditPayMethods) ZeusTransformUtils.preCheckCast(obj4, CreditPayMethods.class, "com.byted.broadcast.lite");
        }
        if (creditPayMethods == null) {
            Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it7.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = it7.next();
                    if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj2, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, "creditpay")) {
                        break;
                    }
                }
            }
            PaymentMethodInfo paymentMethodInfo3 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj2, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo3 != null && (payTypeData2 = paymentMethodInfo3.pay_type_data) != null && (arrayList2 = payTypeData2.credit_pay_methods) != null) {
                Iterator it8 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it8.hasNext()) {
                    int i2 = i + 1;
                    CreditPayMethods creditPayMethods4 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(it8.next(), CreditPayMethods.class, "com.byted.broadcast.lite");
                    creditPayMethods4.choose = l.a(creditPayMethods4.installment, "1");
                    if (l.a(creditPayMethods4.installment, "1")) {
                        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        Iterator it9 = ((Iterable) ZeusTransformUtils.preCheckCast(this.cardMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (true) {
                            if (!it9.hasNext()) {
                                obj3 = null;
                                break;
                            } else {
                                obj3 = it9.next();
                                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj3, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, "creditpay")) {
                                    break;
                                }
                            }
                        }
                        PaymentMethodInfo paymentMethodInfo4 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj3, PaymentMethodInfo.class, "com.byted.broadcast.lite");
                        ArrayList<CreditPayMethods> arrayList7 = (paymentMethodInfo4 == null || (payTypeData3 = paymentMethodInfo4.pay_type_data) == null) ? null : payTypeData3.credit_pay_methods;
                        if (arrayList7 == null) {
                            l.a();
                        }
                        ShareData.setCreditPayVoucherScrollPos(ShareData.getChooseCreditPayVoucherScrollPos(context, i, arrayList7.size()));
                    }
                    i = i2;
                }
            }
            CJPayMethodAdapter cJPayMethodAdapter2 = this.adapter;
            if (cJPayMethodAdapter2 != null) {
                cJPayMethodAdapter2.notifyDataSetChanged();
            }
            ArrayList<SubPayTypeInfo> arrayList8 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList8, "ShareData.getCJPayPayTyp…fo.sub_pay_type_info_list");
            Iterator it10 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList8, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it10.hasNext()) {
                    break;
                }
                Object next2 = it10.next();
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(next2, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                    obj8 = next2;
                    break;
                }
            }
            SubPayTypeInfo subPayTypeInfo2 = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj8, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if (subPayTypeInfo2 == null || (payTypeData = subPayTypeInfo2.pay_type_data) == null || (arrayList = payTypeData.credit_pay_methods) == null) {
                return;
            }
            Iterator it11 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it11.hasNext()) {
                CreditPayMethods creditPayMethods5 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(it11.next(), CreditPayMethods.class, "com.byted.broadcast.lite");
                creditPayMethods5.choose = l.a(creditPayMethods5.installment, "1");
            }
        }
    }
}
