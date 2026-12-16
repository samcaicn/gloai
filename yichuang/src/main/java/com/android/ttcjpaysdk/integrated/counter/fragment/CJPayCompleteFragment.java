package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.TTCJPayBaseUtils;
import com.android.ttcjpaysdk.base.framework.BaseFragmentListener;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.ui.data.CJPayButtonInfo;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayCompletePresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayTradeQueryLiveHeart;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper;
import com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteDialogNormalWrapper;
import com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteFullScreenNormalWrapper;
import com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenIESNewWrapper;
import com.android.ttcjpaysdk.integrated.counter.wrapper.CompleteHalfScreenNormalWrapper;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayCompleteFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u000278B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0018\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0012\u0010\u001d\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u001e\u001a\u00020\u0010H\u0014J\u001c\u0010\u001f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u0010H\u0016J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u001bH\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\b\u0010&\u001a\u00020\u0010H\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J\u0012\u0010(\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010*\u001a\u00020\u0010H\u0016J\u0010\u0010+\u001a\u00020\u00102\u0006\u0010,\u001a\u00020\u0014H\u0002J\b\u0010-\u001a\u00020\u0010H\u0002J\u0012\u0010.\u001a\u00020\u00102\b\u0010/\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u00100\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u0018H\u0002J\u0010\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u0018H\u0002J\u0018\u00106\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0018H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment;", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CommonFragment;", "Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayCompletePresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayQueryView;", "()V", "actionListener", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;", "getActionListener", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;", "setActionListener", "(Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;)V", "queryResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean;", "wrapper", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper;", "bindViews", "", "contentView", "Landroid/view/View;", "getContentViewLayoutId", "", "getModel", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "getSource", "", "inOrOutWithAnimation", "isWithAnimation", "", "isShow", "initActions", "initData", "initViews", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onHiddenChanged", "hidden", "onResume", "onStart", "onStop", "processQueryData", "responseBean", "refreshData", "setPayBaseApiData", "resultCode", "setResultData", "tradeQueryFailure", "message", "tradeQuerySuccess", "result", "uploadApplyFinishPageIconClickLog", "iconName", "uploadApplyFinishPageImpLog", NotificationCompat.CATEGORY_STATUS, "uploadApplyResultImp", "ActionListener", "WrapperFactory", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCompleteFragment extends CommonFragment<CJPayCompletePresenter> implements CJPayCounterContract.CJPayQueryView {
    private HashMap _$_findViewCache;
    private ActionListener actionListener;
    private TradeQueryBean queryResponseBean;
    private BaseCompleteWrapper wrapper;

    /* compiled from: CJPayCompleteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;", "Lcom/android/ttcjpaysdk/base/framework/BaseFragmentListener;", "backToConfirmFragment", "", "getCheckList", "", "toErrorDialog", "info", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ActionListener extends BaseFragmentListener {
        void backToConfirmFragment();

        String getCheckList();

        void toErrorDialog(CJPayButtonInfo info);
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

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment
    public void refreshData() {
    }

    public static final /* synthetic */ CJPayCompletePresenter access$getPresenter(CJPayCompleteFragment cJPayCompleteFragment) {
        return (CJPayCompletePresenter) ZeusTransformUtils.preCheckCast(cJPayCompleteFragment.getPresenter(), CJPayCompletePresenter.class, "com.byted.broadcast.lite");
    }

    public final ActionListener getActionListener() {
        return this.actionListener;
    }

    public final void setActionListener(ActionListener actionListener) {
        this.actionListener = (ActionListener) ZeusTransformUtils.wrapperContextForParams(actionListener, ActionListener.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public int getContentViewLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_complete_layout, "layout", "cj_pay_fragment_integrated_complete_layout");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void bindViews(View contentView) {
        l.d(contentView, "contentView");
        BaseCompleteWrapper wrapper = WrapperFactory.INSTANCE.getWrapper(contentView);
        this.wrapper = wrapper;
        if (wrapper == null) {
            l.c("wrapper");
        }
        wrapper.bindViews();
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper.setActionListener(this.actionListener);
        BaseCompleteWrapper baseCompleteWrapper2 = this.wrapper;
        if (baseCompleteWrapper2 == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper2.setMTradeQueryLiveHeart(new CJPayTradeQueryLiveHeart(500, (ShareData.checkoutResponseBean == null || ShareData.checkoutResponseBean.data.cashdesk_show_conf.query_result_time_s <= 0) ? 5 : ShareData.checkoutResponseBean.data.cashdesk_show_conf.query_result_time_s));
        BaseCompleteWrapper baseCompleteWrapper3 = this.wrapper;
        if (baseCompleteWrapper3 == null) {
            l.c("wrapper");
        }
        CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = baseCompleteWrapper3.getMTradeQueryLiveHeart();
        if (mTradeQueryLiveHeart != null) {
            mTradeQueryLiveHeart.setOnTradeQueryListener((CJPayTradeQueryLiveHeart.OnTradeQueryListener) ZeusTransformUtils.preCheckCast(new CJPayTradeQueryLiveHeart.OnTradeQueryListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment$bindViews$1
                @Override // com.android.ttcjpaysdk.integrated.counter.utils.CJPayTradeQueryLiveHeart.OnTradeQueryListener
                public void onTradeQuery(Map<String, String> params) {
                    Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
                    CJPayCompletePresenter access$getPresenter = CJPayCompleteFragment.access$getPresenter(CJPayCompleteFragment.this);
                    if (access$getPresenter != null) {
                        access$getPresenter.tradeQuery(map, null);
                    }
                }
            }, CJPayTradeQueryLiveHeart.OnTradeQueryListener.class, "com.byted.broadcast.lite"));
        }
        BaseCompleteWrapper baseCompleteWrapper4 = this.wrapper;
        if (baseCompleteWrapper4 == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper4.setOnQueryConnectingListener((BaseCompleteWrapper.OnQueryConnectingListener) ZeusTransformUtils.preCheckCast(new BaseCompleteWrapper.OnQueryConnectingListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment$bindViews$2
            @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper.OnQueryConnectingListener
            public void setQueryConnecting(boolean isConnecting) {
                CJPayCompleteFragment.this.setIsQueryConnecting(isConnecting);
            }
        }, BaseCompleteWrapper.OnQueryConnectingListener.class, "com.byted.broadcast.lite"));
        BaseCompleteWrapper baseCompleteWrapper5 = this.wrapper;
        if (baseCompleteWrapper5 == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper5.setMOnCompleteWrapperListener((BaseCompleteWrapper.OnCompleteWrapperListener) ZeusTransformUtils.preCheckCast(new BaseCompleteWrapper.OnCompleteWrapperListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment$bindViews$3
            @Override // com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper.OnCompleteWrapperListener
            public void onPayButtonClick(String str) {
                l.d(str, "str");
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayCompleteFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity != null) {
                    fragmentActivity.onBackPressed();
                }
                CJPayCompleteFragment.this.uploadApplyFinishPageIconClickLog(str);
            }
        }, BaseCompleteWrapper.OnCompleteWrapperListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (kotlin.jvm.internal.l.a("alipay", r3) != false) goto L24;
     */
    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initData() {
        /*
            r5 = this;
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper r0 = r5.wrapper
            java.lang.String r1 = "wrapper"
            if (r0 != 0) goto La
            kotlin.jvm.internal.l.c(r1)
        La:
            r0.bindData()
            com.android.ttcjpaysdk.base.CJPayCallBackCenter r0 = com.android.ttcjpaysdk.base.CJPayCallBackCenter.getInstance()
            java.lang.String r2 = "CJPayCallBackCenter.getInstance()"
            kotlin.jvm.internal.l.b(r0, r2)
            com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult r0 = r0.getPayResult()
            r2 = 1
            if (r0 == 0) goto L5a
            int r0 = r0.getCode()
            if (r0 != 0) goto L5a
            com.android.ttcjpaysdk.integrated.counter.beans.ShareData r0 = r5.getShareData()
            r3 = 0
            if (r0 == 0) goto L31
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r0 = r0.selectPaymentMethodInfo
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.paymentType
            goto L32
        L31:
            r0 = r3
        L32:
            java.lang.String r4 = "wx"
            boolean r0 = kotlin.jvm.internal.l.a(r4, r0)
            if (r0 != 0) goto L4f
            com.android.ttcjpaysdk.integrated.counter.beans.ShareData r0 = r5.getShareData()
            if (r0 == 0) goto L47
            com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo r0 = r0.selectPaymentMethodInfo
            if (r0 == 0) goto L47
            java.lang.String r3 = r0.paymentType
        L47:
            java.lang.String r0 = "alipay"
            boolean r0 = kotlin.jvm.internal.l.a(r0, r3)
            if (r0 == 0) goto L5a
        L4f:
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper r0 = r5.wrapper
            if (r0 != 0) goto L56
            kotlin.jvm.internal.l.c(r1)
        L56:
            r0.setLoadingViewAndStatusBar(r2)
            goto L64
        L5a:
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseCompleteWrapper r0 = r5.wrapper
            if (r0 != 0) goto L61
            kotlin.jvm.internal.l.c(r1)
        L61:
            r0.setLoadingViewAndStatusBar(r2)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment.initData():void");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initActions(View contentView) {
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper.initActions();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        if (hidden) {
            return;
        }
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper.setLoadingViewAndStatusBar(false);
        super.onHiddenChanged(hidden);
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        if (baseCompleteWrapper.getMTradeQueryLiveHeart() != null) {
            BaseCompleteWrapper baseCompleteWrapper2 = this.wrapper;
            if (baseCompleteWrapper2 == null) {
                l.c("wrapper");
            }
            if (baseCompleteWrapper2.getMIsTradeQueryLiveHeartStart()) {
                return;
            }
            BaseCompleteWrapper baseCompleteWrapper3 = this.wrapper;
            if (baseCompleteWrapper3 == null) {
                l.c("wrapper");
            }
            baseCompleteWrapper3.setMIsTradeQueryLiveHeartStart(true);
            setIsQueryConnecting(true);
            BaseCompleteWrapper baseCompleteWrapper4 = this.wrapper;
            if (baseCompleteWrapper4 == null) {
                l.c("wrapper");
            }
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = baseCompleteWrapper4.getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart != null) {
                mTradeQueryLiveHeart.start();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper.onStop();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment, com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
        if (baseCompleteWrapper == null) {
            l.c("wrapper");
        }
        baseCompleteWrapper.releaseQuery();
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment
    public MvpModel getModel() {
        return (MvpModel) ZeusTransformUtils.preCheckCast(new CJPayCounterModel(), MvpModel.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayQueryView
    public void tradeQuerySuccess(TradeQueryBean result) {
        if (result != null) {
            this.queryResponseBean = result;
            BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
            if (baseCompleteWrapper == null) {
                l.c("wrapper");
            }
            baseCompleteWrapper.setQueryResponseBean(result);
            BaseCompleteWrapper baseCompleteWrapper2 = this.wrapper;
            if (baseCompleteWrapper2 == null) {
                l.c("wrapper");
            }
            baseCompleteWrapper2.setPaymentType(result.data.trade_info.ptcode);
            if (l.a(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_LOGIN_INVALID, result.code)) {
                BaseCompleteWrapper baseCompleteWrapper3 = this.wrapper;
                if (baseCompleteWrapper3 == null) {
                    l.c("wrapper");
                }
                CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = baseCompleteWrapper3.getMTradeQueryLiveHeart();
                if (mTradeQueryLiveHeart != null) {
                    mTradeQueryLiveHeart.stop();
                }
                CJPayCallBackCenter.getInstance().setResultCode(108);
                TTCJPayBaseUtils.finishAll();
                setIsQueryConnecting(false);
            } else {
                processQueryData(result);
            }
        } else {
            processQueryData(null);
        }
        BaseCompleteWrapper baseCompleteWrapper4 = this.wrapper;
        if (baseCompleteWrapper4 == null) {
            l.c("wrapper");
        }
        CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = baseCompleteWrapper4.getMTradeQueryLiveHeart();
        if (mTradeQueryLiveHeart2 != null) {
            mTradeQueryLiveHeart2.setMIsQueryConnecting(false);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayQueryView
    public void tradeQueryFailure(String message) {
        processQueryData(null);
        setIsQueryConnecting(false);
    }

    private final void processQueryData(TradeQueryBean responseBean) {
        try {
            setResultData();
            if (responseBean == null) {
                BaseCompleteWrapper baseCompleteWrapper = this.wrapper;
                if (baseCompleteWrapper == null) {
                    l.c("wrapper");
                }
                baseCompleteWrapper.processNetworkTimeoutStatus();
                uploadApplyResultImp("网络异常", "0");
                return;
            }
            if (!l.a(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_SUCCEED, responseBean.code)) {
                BaseCompleteWrapper baseCompleteWrapper2 = this.wrapper;
                if (baseCompleteWrapper2 == null) {
                    l.c("wrapper");
                }
                String str = responseBean.code;
                l.b(str, "responseBean.code");
                baseCompleteWrapper2.processErrorStatus(str);
                BaseCompleteWrapper baseCompleteWrapper3 = this.wrapper;
                if (baseCompleteWrapper3 == null) {
                    l.c("wrapper");
                }
                CJPayTradeQueryLiveHeart mTradeQueryLiveHeart = baseCompleteWrapper3.getMTradeQueryLiveHeart();
                if (mTradeQueryLiveHeart == null || !mTradeQueryLiveHeart.isLastRequest()) {
                    return;
                }
                uploadApplyResultImp("支付处理中", "0");
                return;
            }
            if (responseBean.data.trade_info == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(responseBean.data.trade_info.status, CharSequence.class, "com.byted.broadcast.lite"))) {
                BaseCompleteWrapper baseCompleteWrapper4 = this.wrapper;
                if (baseCompleteWrapper4 == null) {
                    l.c("wrapper");
                }
                baseCompleteWrapper4.processProcessingStatus();
                BaseCompleteWrapper baseCompleteWrapper5 = this.wrapper;
                if (baseCompleteWrapper5 == null) {
                    l.c("wrapper");
                }
                CJPayTradeQueryLiveHeart mTradeQueryLiveHeart2 = baseCompleteWrapper5.getMTradeQueryLiveHeart();
                if (mTradeQueryLiveHeart2 == null || !mTradeQueryLiveHeart2.isLastRequest()) {
                    return;
                }
                uploadApplyResultImp("支付处理中", "0");
                return;
            }
            String str2 = responseBean.data.trade_info.status;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -1149187101:
                        if (str2.equals("SUCCESS")) {
                            BaseCompleteWrapper baseCompleteWrapper6 = this.wrapper;
                            if (baseCompleteWrapper6 == null) {
                                l.c("wrapper");
                            }
                            baseCompleteWrapper6.processSuccessStatus();
                            uploadApplyResultImp("支付成功", "1");
                            return;
                        }
                        break;
                    case -595928767:
                        if (str2.equals("TIMEOUT")) {
                            BaseCompleteWrapper baseCompleteWrapper7 = this.wrapper;
                            if (baseCompleteWrapper7 == null) {
                                l.c("wrapper");
                            }
                            baseCompleteWrapper7.processTimeoutStatus();
                            uploadApplyResultImp("支付超时", "0");
                            return;
                        }
                        break;
                    case 2150174:
                        if (str2.equals("FAIL")) {
                            BaseCompleteWrapper baseCompleteWrapper8 = this.wrapper;
                            if (baseCompleteWrapper8 == null) {
                                l.c("wrapper");
                            }
                            baseCompleteWrapper8.processFailStatus();
                            uploadApplyResultImp("支付失败", "0");
                            return;
                        }
                        break;
                    case 907287315:
                        if (str2.equals("PROCESSING")) {
                            BaseCompleteWrapper baseCompleteWrapper9 = this.wrapper;
                            if (baseCompleteWrapper9 == null) {
                                l.c("wrapper");
                            }
                            baseCompleteWrapper9.processProcessingStatus();
                            BaseCompleteWrapper baseCompleteWrapper10 = this.wrapper;
                            if (baseCompleteWrapper10 == null) {
                                l.c("wrapper");
                            }
                            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart3 = baseCompleteWrapper10.getMTradeQueryLiveHeart();
                            if (mTradeQueryLiveHeart3 == null || !mTradeQueryLiveHeart3.isLastRequest()) {
                                return;
                            }
                            uploadApplyResultImp("支付处理中", "0");
                            return;
                        }
                        break;
                }
            }
            BaseCompleteWrapper baseCompleteWrapper11 = this.wrapper;
            if (baseCompleteWrapper11 == null) {
                l.c("wrapper");
            }
            baseCompleteWrapper11.processProcessingStatus();
            BaseCompleteWrapper baseCompleteWrapper12 = this.wrapper;
            if (baseCompleteWrapper12 == null) {
                l.c("wrapper");
            }
            CJPayTradeQueryLiveHeart mTradeQueryLiveHeart4 = baseCompleteWrapper12.getMTradeQueryLiveHeart();
            if (mTradeQueryLiveHeart4 == null || !mTradeQueryLiveHeart4.isLastRequest()) {
                return;
            }
            uploadApplyResultImp("支付处理中", "0");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void setResultData() {
        TradeQueryBean tradeQueryBean;
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || (tradeQueryBean = this.queryResponseBean) == null) {
            return;
        }
        if (tradeQueryBean != null) {
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            String jsonString = tradeQueryBean.data.trade_info.toJsonString();
            l.b(jsonString, "queryInfo.data.trade_info.toJsonString()");
            map.put("trade_info", jsonString);
            String str = CJPayBaseConstant.CJ_PAY_PAY_SIGN;
            l.b(str, "CJPayBaseConstant.CJ_PAY_PAY_SIGN");
            map.put("sign", str);
            map.put("sign_type", "MD5");
            CJPayCallBackCenter.getInstance().setCallBackInfo(map);
        }
        if (tradeQueryBean == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(tradeQueryBean.data.trade_info.status, CharSequence.class, "com.byted.broadcast.lite"))) {
            setPayBaseApiData(TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING);
            return;
        }
        String str2 = tradeQueryBean.data.trade_info.status;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1149187101:
                    if (str2.equals("SUCCESS")) {
                        setPayBaseApiData(0);
                        return;
                    }
                    break;
                case -595928767:
                    if (str2.equals("TIMEOUT")) {
                        setPayBaseApiData(TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT);
                        return;
                    }
                    break;
                case 2150174:
                    if (str2.equals("FAIL")) {
                        setPayBaseApiData(TTCJPayResult.TT_CJ_PAY_RESULT_FAILED);
                        return;
                    }
                    break;
                case 907287315:
                    if (str2.equals("PROCESSING")) {
                        setPayBaseApiData(TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING);
                        return;
                    }
                    break;
            }
        }
        setPayBaseApiData(TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING);
    }

    private final void setPayBaseApiData(int resultCode) {
        TradeQueryBean.CJPayTradeQueryData cJPayTradeQueryData;
        TradeInfo tradeInfo;
        CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
        if (resultCode2 != null) {
            CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
            TradeQueryBean tradeQueryBean = this.queryResponseBean;
            resultCode2.setCallBackInfo(companion.getFinalCallBackInfo((tradeQueryBean == null || (cJPayTradeQueryData = tradeQueryBean.data) == null || (tradeInfo = cJPayTradeQueryData.trade_info) == null) ? null : tradeInfo.ptcode));
        }
    }

    private final void uploadApplyResultImp(String status, String result) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", result);
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, status);
            ActionListener actionListener = this.actionListener;
            jSONObject.put("risk_type", actionListener != null ? actionListener.getCheckList() : null);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "wallet_cashier_result", jSONObject);
        uploadApplyFinishPageImpLog(status);
    }

    private final void uploadApplyFinishPageImpLog(String status) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(NotificationCompat.CATEGORY_STATUS, status);
            jSONObject.put("result", status);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_pay_finish_page_imp", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadApplyFinishPageIconClickLog(String iconName) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("icon_name", iconName);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_pay_finish_page_icon_click", jSONObject);
    }

    /* compiled from: CJPayCompleteFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$WrapperFactory;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class WrapperFactory {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* compiled from: CJPayCompleteFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$WrapperFactory$Companion;", "", "()V", "getWrapper", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper;", "contentView", "Landroid/view/View;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(g gVar) {
                this();
            }

            public final BaseCompleteWrapper getWrapper(View contentView) {
                l.d(contentView, "contentView");
                if (CJPayUIStyleUtils.INSTANCE.isQueryOnlyWithoutUI()) {
                    return (BaseCompleteWrapper) ZeusTransformUtils.preCheckCast(new CompleteDialogNormalWrapper(contentView, ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_dialog_complete_layout, "layout", "cj_pay_fragment_integrated_dialog_complete_layout")), BaseCompleteWrapper.class, "com.byted.broadcast.lite");
                }
                if (CJPayUIStyleUtils.INSTANCE.isFullScreenResultStyle()) {
                    return (BaseCompleteWrapper) ZeusTransformUtils.preCheckCast(new CompleteFullScreenNormalWrapper(contentView, ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_full_screen_complete_layout, "layout", "cj_pay_fragment_integrated_full_screen_complete_layout")), BaseCompleteWrapper.class, "com.byted.broadcast.lite");
                }
                if ((ShareData.checkoutResponseBean != null ? ShareData.checkoutResponseBean.data.cashdesk_show_conf.show_style : 0) == 5) {
                    return (BaseCompleteWrapper) ZeusTransformUtils.preCheckCast(new CompleteHalfScreenIESNewWrapper(contentView, ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_half_screen_complete_layout, "layout", "cj_pay_fragment_integrated_half_screen_complete_layout")), BaseCompleteWrapper.class, "com.byted.broadcast.lite");
                }
                return (BaseCompleteWrapper) ZeusTransformUtils.preCheckCast(new CompleteHalfScreenNormalWrapper(contentView, ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_half_screen_complete_layout, "layout", "cj_pay_fragment_integrated_half_screen_complete_layout")), BaseCompleteWrapper.class, "com.byted.broadcast.lite");
            }
        }
    }
}
