package com.android.ttcjpaysdk.integrated.counter.wrapper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.ttcjpaysdk.base.framework.BaseWrapper;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayTradeQueryLiveHeart;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BaseCompleteWrapper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001:\u0002BCB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u00101\u001a\u000202H&J\b\u00103\u001a\u000202H&J\b\u00104\u001a\u00020\u0005H&J\b\u00105\u001a\u000202H&J\b\u00106\u001a\u000202H&J\b\u00107\u001a\u000202H&J\u0010\u00108\u001a\u0002022\u0006\u00109\u001a\u00020&H&J\b\u0010:\u001a\u000202H&J\b\u0010;\u001a\u000202H&J\b\u0010<\u001a\u000202H&J\b\u0010=\u001a\u000202H&J\b\u0010>\u001a\u000202H&J\b\u0010?\u001a\u000202H\u0016J\u0010\u0010@\u001a\u0002022\u0006\u0010A\u001a\u00020\u000eH&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006D"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper;", "Lcom/android/ttcjpaysdk/base/framework/BaseWrapper;", "contentView", "Landroid/view/View;", "resId", "", "(Landroid/view/View;I)V", "actionListener", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;", "getActionListener", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;", "setActionListener", "(Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;)V", "mIsTradeQueryLiveHeartStart", "", "getMIsTradeQueryLiveHeartStart", "()Z", "setMIsTradeQueryLiveHeartStart", "(Z)V", "mOnCompleteWrapperListener", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnCompleteWrapperListener;", "getMOnCompleteWrapperListener", "()Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnCompleteWrapperListener;", "setMOnCompleteWrapperListener", "(Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnCompleteWrapperListener;)V", "mTradeQueryLiveHeart", "Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart;", "getMTradeQueryLiveHeart", "()Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart;", "setMTradeQueryLiveHeart", "(Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayTradeQueryLiveHeart;)V", "onQueryConnectingListener", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnQueryConnectingListener;", "getOnQueryConnectingListener", "()Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnQueryConnectingListener;", "setOnQueryConnectingListener", "(Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnQueryConnectingListener;)V", "paymentType", "", "getPaymentType", "()Ljava/lang/String;", "setPaymentType", "(Ljava/lang/String;)V", "queryResponseBean", "Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean;", "getQueryResponseBean", "()Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean;", "setQueryResponseBean", "(Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean;)V", "bindData", "", "bindViews", "getContentViewLayoutId", "initActions", "onStart", "onStop", "processErrorStatus", "errorCode", "processFailStatus", "processNetworkTimeoutStatus", "processProcessingStatus", "processSuccessStatus", "processTimeoutStatus", "releaseQuery", "setLoadingViewAndStatusBar", "isShow", "OnCompleteWrapperListener", "OnQueryConnectingListener", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class BaseCompleteWrapper extends BaseWrapper {
    private CJPayCompleteFragment.ActionListener actionListener;
    private boolean mIsTradeQueryLiveHeartStart;
    private OnCompleteWrapperListener mOnCompleteWrapperListener;
    private CJPayTradeQueryLiveHeart mTradeQueryLiveHeart;
    private OnQueryConnectingListener onQueryConnectingListener;
    private String paymentType;
    private TradeQueryBean queryResponseBean;

    /* compiled from: BaseCompleteWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnCompleteWrapperListener;", "", "onPayButtonClick", "", "str", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnCompleteWrapperListener {
        void onPayButtonClick(String str);
    }

    /* compiled from: BaseCompleteWrapper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseCompleteWrapper$OnQueryConnectingListener;", "", "setQueryConnecting", "", "isConnecting", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnQueryConnectingListener {
        void setQueryConnecting(boolean isConnecting);
    }

    public abstract void bindData();

    public abstract void bindViews();

    /* renamed from: getContentViewLayoutId */
    public abstract int getResId();

    public abstract void initActions();

    public abstract void onStart();

    public abstract void onStop();

    public abstract void processErrorStatus(String errorCode);

    public abstract void processFailStatus();

    public abstract void processNetworkTimeoutStatus();

    public abstract void processProcessingStatus();

    public abstract void processSuccessStatus();

    public abstract void processTimeoutStatus();

    public abstract void setLoadingViewAndStatusBar(boolean isShow);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCompleteWrapper(View view, int i) {
        super(view);
        l.d(view, "contentView");
        ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), i, (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public final TradeQueryBean getQueryResponseBean() {
        return this.queryResponseBean;
    }

    public final void setQueryResponseBean(TradeQueryBean tradeQueryBean) {
        this.queryResponseBean = tradeQueryBean;
    }

    public final CJPayCompleteFragment.ActionListener getActionListener() {
        return this.actionListener;
    }

    public final void setActionListener(CJPayCompleteFragment.ActionListener actionListener) {
        this.actionListener = (CJPayCompleteFragment.ActionListener) ZeusTransformUtils.wrapperContextForParams(actionListener, CJPayCompleteFragment.ActionListener.class, "com.byted.broadcast.lite");
    }

    public final CJPayTradeQueryLiveHeart getMTradeQueryLiveHeart() {
        return this.mTradeQueryLiveHeart;
    }

    public final void setMTradeQueryLiveHeart(CJPayTradeQueryLiveHeart cJPayTradeQueryLiveHeart) {
        this.mTradeQueryLiveHeart = cJPayTradeQueryLiveHeart;
    }

    public final boolean getMIsTradeQueryLiveHeartStart() {
        return this.mIsTradeQueryLiveHeartStart;
    }

    public final void setMIsTradeQueryLiveHeartStart(boolean z) {
        this.mIsTradeQueryLiveHeartStart = z;
    }

    public final OnQueryConnectingListener getOnQueryConnectingListener() {
        return this.onQueryConnectingListener;
    }

    public final void setOnQueryConnectingListener(OnQueryConnectingListener onQueryConnectingListener) {
        this.onQueryConnectingListener = (OnQueryConnectingListener) ZeusTransformUtils.wrapperContextForParams(onQueryConnectingListener, OnQueryConnectingListener.class, "com.byted.broadcast.lite");
    }

    public final OnCompleteWrapperListener getMOnCompleteWrapperListener() {
        return this.mOnCompleteWrapperListener;
    }

    public final void setMOnCompleteWrapperListener(OnCompleteWrapperListener onCompleteWrapperListener) {
        this.mOnCompleteWrapperListener = (OnCompleteWrapperListener) ZeusTransformUtils.wrapperContextForParams(onCompleteWrapperListener, OnCompleteWrapperListener.class, "com.byted.broadcast.lite");
    }

    public final String getPaymentType() {
        return this.paymentType;
    }

    public final void setPaymentType(String str) {
        this.paymentType = str;
    }

    public void releaseQuery() {
        CJPayTradeQueryLiveHeart cJPayTradeQueryLiveHeart = this.mTradeQueryLiveHeart;
        if (cJPayTradeQueryLiveHeart != null) {
            cJPayTradeQueryLiveHeart.stop();
        }
        OnQueryConnectingListener onQueryConnectingListener = this.onQueryConnectingListener;
        if (onQueryConnectingListener != null) {
            onQueryConnectingListener.setQueryConnecting(false);
        }
    }
}
