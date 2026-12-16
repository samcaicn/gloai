package com.android.ttcjpaysdk.integrated.counter.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.CJPayPageLoadTrace;
import com.android.ttcjpaysdk.base.CJPayPerformance;
import com.android.ttcjpaysdk.base.framework.BaseActivity;
import com.android.ttcjpaysdk.base.framework.BaseFragmentListener;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayAliPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.ICJPayWXPaymentService;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.service.bean.H5SchemeParamBuilder;
import com.android.ttcjpaysdk.base.ui.data.CJPayPayInfo;
import com.android.ttcjpaysdk.base.ui.data.CJPayRetainUtils;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.base.ui.data.RetainInfo;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayEncryptUtil;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.IntegratedFactory;
import com.android.ttcjpaysdk.integrated.counter.adapter.CJPayConfirmAdapter;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelInfo;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelResult;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CreditPayMethods;
import com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeData;
import com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.QrCodeData;
import com.android.ttcjpaysdk.integrated.counter.data.SingleBtnBox;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeQueryBean;
import com.android.ttcjpaysdk.integrated.counter.data.TypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayConfirmPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayDiscountUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper;
import com.android.ttcjpaysdk.ttcjpayapi.ICustomActionListener;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: CJPayConfirmFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 £\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0004¢\u0001£\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0014J\b\u0010)\u001a\u00020\u0010H\u0002J\u0012\u0010*\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010\u001eH\u0002J\u0006\u0010,\u001a\u00020&J\b\u0010-\u001a\u00020&H\u0002J\b\u0010.\u001a\u00020&H\u0002J\u0006\u0010/\u001a\u00020&J\b\u00100\u001a\u00020&H\u0002J\u001a\u00101\u001a\u00020&2\b\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u00020\u000eH\u0002J\b\u00105\u001a\u00020\u000eH\u0002J\b\u00106\u001a\u00020\u000eH\u0002J\b\u00107\u001a\u00020\u000eH\u0002J\b\u00108\u001a\u00020!H\u0014J\n\u00109\u001a\u0004\u0018\u00010:H\u0014J\n\u0010;\u001a\u0004\u0018\u00010\u000eH\u0014J8\u0010<\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u001f2\u001a\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dj\n\u0012\u0004\u0012\u00020\u001e\u0018\u0001`\u001fH\u0002J\u0012\u0010=\u001a\u00020&2\b\u0010>\u001a\u0004\u0018\u00010\u000eH\u0002J\u0006\u0010?\u001a\u00020\u0010J4\u0010@\u001a\u00020&2\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u000e2\b\u0010E\u001a\u0004\u0018\u00010\u000e2\b\u0010F\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010G\u001a\u00020&2\u0006\u0010H\u001a\u00020IH\u0002J\u0006\u0010J\u001a\u00020&J\u0010\u0010K\u001a\u00020&2\u0006\u0010H\u001a\u00020IH\u0002J\b\u0010L\u001a\u00020&H\u0002J\u0006\u0010M\u001a\u00020&J\b\u0010N\u001a\u00020&H\u0007J\u0006\u0010O\u001a\u00020&J\u0006\u0010P\u001a\u00020&J\u0018\u0010Q\u001a\u00020&2\u0006\u0010R\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\u0010H\u0016J\u0012\u0010T\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010U\u001a\u00020&H\u0014J\b\u0010V\u001a\u00020&H\u0002J\b\u0010W\u001a\u00020&H\u0002J\u001c\u0010X\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0015J\b\u0010[\u001a\u00020\u0010H\u0002J\u0010\u0010\\\u001a\u00020\u000e2\u0006\u0010]\u001a\u00020^H\u0002J\b\u0010_\u001a\u00020&H\u0002J\b\u0010`\u001a\u00020\u0010H\u0002J\b\u0010a\u001a\u00020&H\u0016J\b\u0010b\u001a\u00020&H\u0017J\u000e\u0010c\u001a\u00020&2\u0006\u0010d\u001a\u00020!J\u000e\u0010e\u001a\u00020&2\u0006\u0010f\u001a\u00020\u000eJ\u0010\u0010g\u001a\u00020&2\u0006\u0010h\u001a\u00020\u0010H\u0016J\b\u0010i\u001a\u00020&H\u0002J\b\u0010j\u001a\u00020&H\u0002J\b\u0010k\u001a\u00020&H\u0002J\b\u0010l\u001a\u00020&H\u0002J\b\u0010m\u001a\u00020&H\u0002J$\u0010n\u001a\u00020&2\b\u0010o\u001a\u0004\u0018\u00010\u000e2\u0006\u0010p\u001a\u00020\u00102\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u000eJ\b\u0010r\u001a\u00020&H\u0016J\u0006\u0010s\u001a\u00020&J\b\u0010t\u001a\u00020&H\u0002J\b\u0010u\u001a\u00020&H\u0002J\b\u0010v\u001a\u00020&H\u0002J\u000e\u0010w\u001a\u00020&2\u0006\u0010x\u001a\u00020\u000eJ4\u0010y\u001a\u00020&2\b\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u000e2\b\u0010E\u001a\u0004\u0018\u00010\u000e2\b\u0010F\u001a\u0004\u0018\u00010\u000eJ\u0006\u0010z\u001a\u00020&J\u000e\u0010z\u001a\u00020&2\u0006\u0010{\u001a\u00020!J\b\u0010|\u001a\u00020&H\u0002J\u0010\u0010}\u001a\u00020&2\u0006\u0010+\u001a\u00020\u001eH\u0002J\u0012\u0010~\u001a\u00020&2\b\b\u0002\u0010\u007f\u001a\u00020\u0010H\u0002J\u0007\u0010\u0080\u0001\u001a\u00020&J\u0010\u0010\u0081\u0001\u001a\u00020&2\u0007\u0010\u0082\u0001\u001a\u00020!J\u0014\u0010\u0083\u0001\u001a\u00020&2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u000eH\u0002J\u0013\u0010\u0085\u0001\u001a\u00020&2\b\u0010+\u001a\u0004\u0018\u00010IH\u0002J\u0014\u0010\u0086\u0001\u001a\u00020&2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000eH\u0016J\u0013\u0010\u0088\u0001\u001a\u00020&2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\u0014\u0010\u0089\u0001\u001a\u00020&2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000eH\u0016J\u0014\u0010\u008a\u0001\u001a\u00020&2\t\u0010H\u001a\u0005\u0018\u00010\u008b\u0001H\u0016J\u0014\u0010\u008c\u0001\u001a\u00020&2\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u000eH\u0016J\u0014\u0010\u008d\u0001\u001a\u00020&2\t\u0010H\u001a\u0005\u0018\u00010\u008e\u0001H\u0016J\u0007\u0010\u008f\u0001\u001a\u00020&J\t\u0010\u0090\u0001\u001a\u00020&H\u0002J\u0012\u0010\u0091\u0001\u001a\u00020&2\u0007\u0010\u0092\u0001\u001a\u00020\u000eH\u0002J\t\u0010\u0093\u0001\u001a\u00020&H\u0002J\t\u0010\u0094\u0001\u001a\u00020&H\u0002J\u0012\u0010\u0095\u0001\u001a\u00020&2\u0007\u0010\u0096\u0001\u001a\u00020\u000eH\u0002J\t\u0010\u0097\u0001\u001a\u00020&H\u0002J\t\u0010\u0098\u0001\u001a\u00020&H\u0002J\t\u0010\u0099\u0001\u001a\u00020&H\u0002J$\u0010\u009a\u0001\u001a\u00020&2\u0007\u0010\u009b\u0001\u001a\u00020\u00102\u0007\u0010\u009c\u0001\u001a\u00020\u00102\u0007\u0010\u009d\u0001\u001a\u00020\u000eH\u0002J\u001b\u0010\u009e\u0001\u001a\u00020&2\u0007\u0010\u009c\u0001\u001a\u00020\u00102\u0007\u0010\u009d\u0001\u001a\u00020\u000eH\u0002J\u0012\u0010\u009f\u0001\u001a\u00020&2\u0007\u0010 \u0001\u001a\u00020\u000eH\u0002J\t\u0010¡\u0001\u001a\u00020&H\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u001dj\b\u0012\u0004\u0012\u00020\u001e`\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¤\u0001"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment;", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CommonFragment;", "Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayConfirmPresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayConfirmView;", "()V", "actionListener", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$ActionListener;", "getActionListener", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$ActionListener;", "setActionListener", "(Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$ActionListener;)V", "adapter", "Lcom/android/ttcjpaysdk/integrated/counter/adapter/CJPayConfirmAdapter;", "combinePayLimitedCardId", "", "hasVoucherForKeepDialog", "", "isFristBlock", "isInitFinish", "isShowKeepDialog", "isTriggerWXCancelOrFail", "isWxBankCardBanner", "keepDialog", "Landroid/app/Dialog;", "mIsTriggerAliPayAlready", "mIsTriggerWxPayAlready", "mWXNativePayTipDialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "paymentMethods", "Ljava/util/ArrayList;", "Lcom/android/ttcjpaysdk/integrated/counter/data/PaymentMethodInfo;", "Lkotlin/collections/ArrayList;", "queryTimes", "", "showStyle", "wrapper", "Lcom/android/ttcjpaysdk/integrated/counter/wrapper/BaseConfirmWrapper;", "bindViews", "", "contentView", "Landroid/view/View;", "checkNetwork", "clearCreditPayVoucherChoose", "info", "doOpenAccountByIncomeFinish", "executeBindCard", "executeCardSign", "executePayConfirmViewOnClick", "executeQrCodePay", "executeThirdPay", "channelInfo", "Lcom/android/ttcjpaysdk/integrated/counter/data/ChannelInfo;", "payType", "getActivityLabel", "getBusinessPayType", "getBusinessScene", "getContentViewLayoutId", "getModel", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "getSource", "getSubPayList", "goToH5ActivateCreditPay", "activateUrl", "handleBackPressed", "handleCombineBalanceLimit", "params", "Lorg/json/JSONObject;", "isPayNewCard", "combinePayType", "errorCode", "errorMessage", "handleError", "result", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterTradeConfirmResponseBean;", "handleMorePayMethodClick", "handleSuccess", "hideItemLoading", "hideLayer", "hideLoading", "hideLoadingNotDelayed", "hidePayNewCardLoading", "inOrOutWithAnimation", "isWithAnimation", "isShow", "initActions", "initData", "initDyPayListener", "initPaymentMethodData", "initViews", "savedInstanceState", "Landroid/os/Bundle;", "isBlock", "keepDialogTitle", "inContext", "Landroid/content/Context;", "logMorePaymentMethodClick", "needNewKeepDialog", "onDestroyView", "onResume", "onScreenOrientationSet", "orientation", "onTimeChange", "time", "onVisibilityChange", "visible", "paymentConfirmExecuteFingerprint", "paymentConfirmExecuteWithPwd", "paymentConfirmExecuteWithoutPwd", "processPayCancelOrFailed", "processPaySucceed", "processRoutineErrorCode", "toastMsg", "isTriggerTradeCreate", "code", "refreshData", "refreshSelectData", "releasePaySession", "selectVerifyMethod", "setOuterPayTitle", "setTitle", "text", "showCombinePayLimitDialog", "showConfirmLoading", "type", "showConfirmWxNativePayCompletedDialog", "showItemLoading", "showKeepDialog", "isNewTypeKeepDialog", "showLayer", "showLoading", "loadingType", "showRealNameDialog", "url", "test", "tradeConfirmFailure", "message", "tradeConfirmSuccess", "tradeCreateFailure", "tradeCreateSuccess", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "tradeQueryFailure", "tradeQuerySuccess", "Lcom/android/ttcjpaysdk/integrated/counter/data/TradeQueryBean;", "updateDataAndView", "wallerCashierLookCouponClick", "walletCashierAddNewCardClick", "from", "walletCashierChooseMethodClick", "walletCashierCombineClick", "walletCashierConfirmClick", "iconName", "walletCashierImp", "walletCashierMoreMethodClick", "walletCashierWxCardClick", "walletPasswordKeepPopClick", "buttonName", "hasVoucher", "activityLabel", "walletPasswordKeepPopShow", "walletWxPayCompletedDialogClick", "clickButton", "walletWxPayCompletedDialogShow", "ActionListener", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayConfirmFragment extends CommonFragment<CJPayConfirmPresenter> implements CJPayCounterContract.CJPayConfirmView {
    private HashMap _$_findViewCache;
    private ActionListener actionListener;
    private CJPayConfirmAdapter adapter;
    private boolean hasVoucherForKeepDialog;
    private boolean isInitFinish;
    private boolean isShowKeepDialog;
    private boolean isTriggerWXCancelOrFail;
    private boolean isWxBankCardBanner;
    private Dialog keepDialog;
    private volatile boolean mIsTriggerAliPayAlready;
    private volatile boolean mIsTriggerWxPayAlready;
    private CJPayCommonDialog mWXNativePayTipDialog;
    private int showStyle;
    private BaseConfirmWrapper wrapper;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TAG;
    private static final String TAG = TAG;
    private ArrayList<PaymentMethodInfo> paymentMethods = new ArrayList<>();
    private int queryTimes = 1;
    private String combinePayLimitedCardId = "";
    private boolean isFristBlock = true;

    /* compiled from: CJPayConfirmFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\nH&J\u000f\u0010\u000b\u001a\u0004\u0018\u00010\nH&¢\u0006\u0002\u0010\fJ\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H&J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH&J\b\u0010\u001b\u001a\u00020\u0003H&J\b\u0010\u001c\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\b\u0010\u001e\u001a\u00020\u0003H&¨\u0006\u001f"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$ActionListener;", "Lcom/android/ttcjpaysdk/base/framework/BaseFragmentListener;", "closeAll", "", "gotoBindCard", "gotoCombinePayFragment", "gotoCompleteFragment", "gotoMethodFragment", "gotoQrCodeFragment", "isBackButtonPressed", "", "isLocalEnableFingerprint", "()Ljava/lang/Boolean;", "onClickIconTips", "info", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "onCombinePayLimitDialogClick", "viewType", "", "setCheckoutResponseBean", "jsonObject", "Lorg/json/JSONObject;", "showOuterPayRiskInfoDialog", "activityInfo", "", "clickListener", "Landroid/view/View$OnClickListener;", "startPayWithoutPwd", "startVerifyFingerprint", "startVerifyForCardSign", "startVerifyForPwd", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface ActionListener extends BaseFragmentListener {
        void closeAll();

        void gotoBindCard();

        void gotoCombinePayFragment();

        void gotoCompleteFragment();

        void gotoMethodFragment();

        void gotoQrCodeFragment();

        boolean isBackButtonPressed();

        Boolean isLocalEnableFingerprint();

        void onClickIconTips(IconTips info);

        void onCombinePayLimitDialogClick(int viewType);

        void setCheckoutResponseBean(JSONObject jsonObject);

        boolean showOuterPayRiskInfoDialog(String activityInfo, View.OnClickListener clickListener);

        void startPayWithoutPwd();

        void startVerifyFingerprint();

        void startVerifyForCardSign();

        void startVerifyForPwd();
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

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment
    public void refreshData() {
    }

    public static final /* synthetic */ CJPayConfirmPresenter access$getPresenter(CJPayConfirmFragment cJPayConfirmFragment) {
        return (CJPayConfirmPresenter) ZeusTransformUtils.preCheckCast(cJPayConfirmFragment.getPresenter(), CJPayConfirmPresenter.class, "com.byted.broadcast.lite");
    }

    public final ActionListener getActionListener() {
        return this.actionListener;
    }

    public final void setActionListener(ActionListener actionListener) {
        this.actionListener = (ActionListener) ZeusTransformUtils.wrapperContextForParams(actionListener, ActionListener.class, "com.byted.broadcast.lite");
    }

    /* compiled from: CJPayConfirmFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment$Companion;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String getTAG() {
            return CJPayConfirmFragment.TAG;
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public int getContentViewLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_fragment_integrated_confirm_layout, "layout", "cj_pay_fragment_integrated_confirm_layout");
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void bindViews(View contentView) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        MultiPayTypeItems multiPayTypeItems;
        MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
        l.d(contentView, "contentView");
        if (isBlock()) {
            return;
        }
        CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
        this.showStyle = (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null) ? 0 : cashDeskShowConf.show_style;
        this.wrapper = IntegratedFactory.INSTANCE.getConfirmWrapper(contentView, this.showStyle);
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        int i = this.showStyle;
        CounterResponseBean counterResponseBean2 = ShareData.checkoutResponseBean;
        this.adapter = new CJPayConfirmAdapter(context, i, counterResponseBean2 != null ? counterResponseBean2.getPayItemsShowNum() : 0);
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null && (recyclerView2 = baseConfirmWrapper.getRecyclerView()) != null) {
            recyclerView2.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager(this.mContext), RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null && (recyclerView = baseConfirmWrapper2.getRecyclerView()) != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(this.adapter, RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        }
        this.isInitFinish = true;
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initData() {
        if (isBlock()) {
            return;
        }
        initPaymentMethodData();
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            ShareData shareData = getShareData();
            baseConfirmWrapper.setPaymentMethodInfo(shareData != null ? shareData.selectPaymentMethodInfo : null);
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.bindData(ShareData.checkoutResponseBean);
        }
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.dataChangedNotify(this.paymentMethods);
        }
        if (ShareData.isFromOuterPay) {
            setOuterPayTitle();
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initViews(View contentView, Bundle savedInstanceState) {
        if (isBlock()) {
            return;
        }
        CJPayPerformance.getInstance().startFpsTraceForDelayStop("wallet_rd_counter_integrated_enter", true, CJPayPerformance.FPS_START_DELAY);
        new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$initViews$1
            @Override // java.lang.Runnable
            public final void run() {
                BaseConfirmWrapper baseConfirmWrapper;
                if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity == null) {
                        l.a();
                    }
                    l.b(fragmentActivity, "activity!!");
                    if (fragmentActivity.isFinishing()) {
                        return;
                    }
                }
                baseConfirmWrapper = CJPayConfirmFragment.this.wrapper;
                if (baseConfirmWrapper != null) {
                    ShareData shareData = CJPayConfirmFragment.this.getShareData();
                    baseConfirmWrapper.scrollToPos(shareData != null ? shareData.selectPaymentMethodInfo : null);
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"), 100L);
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void initActions(View contentView) {
        if (isBlock()) {
            return;
        }
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setOnConfirmWrapperListener((BaseConfirmWrapper.OnConfirmWrapperListener) ZeusTransformUtils.preCheckCast(new CJPayConfirmFragment$initActions$1(this), BaseConfirmWrapper.OnConfirmWrapperListener.class, "com.byted.broadcast.lite"));
        }
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.setOnConfirmAdapterListener((CJPayConfirmAdapter.OnConfirmAdapterListener) ZeusTransformUtils.preCheckCast(new CJPayConfirmFragment$initActions$2(this), CJPayConfirmAdapter.OnConfirmAdapterListener.class, "com.byted.broadcast.lite"));
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.initActions();
        }
        initDyPayListener();
        walletCashierImp();
    }

    private final void initDyPayListener() {
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.setOnDyPayConfirmAdapterListener((CJPayConfirmAdapter.OnDyPayConfirmAdapterListener) ZeusTransformUtils.preCheckCast(new CJPayConfirmFragment$initDyPayListener$1(this), CJPayConfirmAdapter.OnDyPayConfirmAdapterListener.class, "com.byted.broadcast.lite"));
        }
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setOnDyPayConfirmWrapperListener((BaseConfirmWrapper.OnDyPayConfirmWrapperListener) ZeusTransformUtils.preCheckCast(new CJPayConfirmFragment$initDyPayListener$2(this), BaseConfirmWrapper.OnDyPayConfirmWrapperListener.class, "com.byted.broadcast.lite"));
        }
        CJPayConfirmAdapter cJPayConfirmAdapter2 = this.adapter;
        if (cJPayConfirmAdapter2 != null) {
            cJPayConfirmAdapter2.setOnConfirmBannerAdapterListener((CJPayConfirmAdapter.OnConfirmBannerAdapterListener) ZeusTransformUtils.preCheckCast(new CJPayConfirmFragment$initDyPayListener$3(this), CJPayConfirmAdapter.OnConfirmBannerAdapterListener.class, "com.byted.broadcast.lite"));
        }
    }

    public final void doOpenAccountByIncomeFinish() {
        BaseConfirmWrapper.OnDyPayConfirmWrapperListener onDyPayConfirmWrapperListener;
        ShareData.getCJPayPayTypeItemInfo().user_info.auth_status = "1";
        ShareData.getCJPayPayTypeItemInfo().user_info.is_new_user = false;
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper == null || (onDyPayConfirmWrapperListener = baseConfirmWrapper.getOnDyPayConfirmWrapperListener()) == null) {
            return;
        }
        onDyPayConfirmWrapperListener.onPayConfirmClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRealNameDialog(final String url) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            String string = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_pay_real_name_title, "string", "cj_pay_income_pay_real_name_title"));
            l.b(string, "it.resources.getString(R…come_pay_real_name_title)");
            String string2 = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_common_dialog_cancel, "string", "cj_pay_common_dialog_cancel"));
            l.b(string2, "it.resources.getString(R…pay_common_dialog_cancel)");
            String string3 = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_pay_real_name_ok, "string", "cj_pay_income_pay_real_name_ok"));
            l.b(string3, "it.resources.getString(R…_income_pay_real_name_ok)");
            View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showRealNameDialog$$inlined$let$lambda$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context2 == null) {
                        throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseActivity");
                    }
                    ((BaseActivity) ZeusTransformUtils.preCheckCast(context2, BaseActivity.class, "com.byted.broadcast.lite")).dismissCommonDialog();
                    CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("button_name", "取消");
                    companion.onEvent("wallet_cashier_identified_pop_click", jSONObject);
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
            View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showRealNameDialog$$inlined$let$lambda$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str = url;
                    ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
                    if (iCJPayH5Service != null) {
                        iCJPayH5Service.startH5(new H5ParamBuilder().setContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).setUrl(str).setHostInfo(CJPayHostInfo.INSTANCE.toJson(ShareData.hostInfo)));
                    }
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    if (context2 == null) {
                        throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseActivity");
                    }
                    ((BaseActivity) ZeusTransformUtils.preCheckCast(context2, BaseActivity.class, "com.byted.broadcast.lite")).dismissCommonDialog();
                    CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("button_name", "去认证");
                    companion.onEvent("wallet_cashier_identified_pop_click", jSONObject);
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite");
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context2 == null) {
                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseActivity");
            }
            CJPayDialogBuilder rightBtnListener = CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast((BaseActivity) ZeusTransformUtils.preCheckCast(context2, BaseActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).setTitle(string).setLeftBtnStr(string2).setRightBtnStr(string3).setLeftBtnListener(onClickListener).setRightBtnListener(onClickListener2);
            Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context3 == null) {
                throw new u("null cannot be cast to non-null type com.android.ttcjpaysdk.base.framework.BaseActivity");
            }
            ((BaseActivity) ZeusTransformUtils.preCheckCast(context3, BaseActivity.class, "com.byted.broadcast.lite")).showCommonDialog(rightBtnListener);
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_identified_pop_imp", null);
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (isBlock()) {
            return;
        }
        ShareData.releaseSelectMethodInfoWithoutCheckbox();
        new Handler(Looper.getMainLooper()).post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$onResume$1
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                ChannelResult channelResult;
                ChannelInfo channelInfo;
                boolean z5;
                if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    if (fragmentActivity == null || !fragmentActivity.isFinishing()) {
                        z = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                        if (!z) {
                            z5 = CJPayConfirmFragment.this.mIsTriggerAliPayAlready;
                            if (!z5) {
                                return;
                            }
                        }
                        z2 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                        if (z2) {
                            CJPayPerformance.getInstance().endKeepPage("微信");
                        }
                        z3 = CJPayConfirmFragment.this.mIsTriggerAliPayAlready;
                        if (z3) {
                            CJPayPerformance.getInstance().endKeepPage("支付宝");
                        }
                        CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                        if (l.a((counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null) ? null : channelInfo.trade_type, CJPayConstant.TT_CJ_PAY_KEY_FOR_CHANNEL_MWEB)) {
                            CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
                            l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
                            TTCJPayResult payResult = cJPayCallBackCenter.getPayResult();
                            if (payResult != null && payResult.getCode() == 0) {
                                CJPayConfirmFragment.this.processPaySucceed();
                                return;
                            }
                        }
                        z4 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                        if (z4) {
                            CJPayConfirmFragment.this.mIsTriggerWxPayAlready = false;
                            CJPayConfirmPresenter access$getPresenter = CJPayConfirmFragment.access$getPresenter(CJPayConfirmFragment.this);
                            if (access$getPresenter != null) {
                                access$getPresenter.tradeQuery();
                            }
                        }
                    }
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CommonFragment, com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        CJPayCommonDialog cJPayCommonDialog = this.mWXNativePayTipDialog;
        if (cJPayCommonDialog != null) {
            cJPayCommonDialog.dismiss();
        }
        releasePaySession();
        CJPayPerformance.getInstance().stopFpsTrace("wallet_rd_counter_integrated_enter");
        _$_clearFindViewByIdCache();
    }

    private final void releasePaySession() {
        ICJPayAliPaymentService iCJPayAliPaymentService = (ICJPayAliPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAliPaymentService.class, "com.byted.broadcast.lite");
        ICJPayWXPaymentService iCJPayWXPaymentService = (ICJPayWXPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWXPaymentService.class), ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
        if (iCJPayAliPaymentService != null) {
            iCJPayAliPaymentService.releasePaySession();
        }
        if (iCJPayWXPaymentService != null) {
            iCJPayWXPaymentService.releasePaySession();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processPaySucceed() {
        CJPayCommonDialog cJPayCommonDialog = this.mWXNativePayTipDialog;
        if (cJPayCommonDialog != null && cJPayCommonDialog != null) {
            cJPayCommonDialog.dismiss();
        }
        this.mIsTriggerWxPayAlready = false;
        this.mIsTriggerAliPayAlready = false;
        ActionListener actionListener = this.actionListener;
        if (actionListener != null) {
            actionListener.gotoCompleteFragment();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processPayCancelOrFailed() {
        CJPayCommonDialog cJPayCommonDialog = this.mWXNativePayTipDialog;
        if (cJPayCommonDialog != null && cJPayCommonDialog != null) {
            cJPayCommonDialog.dismiss();
        }
        this.mIsTriggerWxPayAlready = false;
        this.mIsTriggerAliPayAlready = false;
    }

    private final void showConfirmWxNativePayCompletedDialog() {
        Resources resources;
        Resources resources2;
        Resources resources3;
        if (this.mWXNativePayTipDialog == null) {
            final ICJPayWXPaymentService iCJPayWXPaymentService = (ICJPayWXPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWXPaymentService.class), ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
            CJPayDialogBuilder defaultBuilder = CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
            Context context = CJPayHostInfo.applicationContext;
            String str = null;
            CJPayDialogBuilder title = defaultBuilder.setTitle((context == null || (resources3 = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite")) == null) ? null : resources3.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_is_return, "string", "cj_pay_is_return")));
            Context context2 = CJPayHostInfo.applicationContext;
            CJPayDialogBuilder leftBtnStr = title.setLeftBtnStr((context2 == null || (resources2 = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) == null) ? null : resources2.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_retry, "string", "cj_pay_retry")));
            Context context3 = CJPayHostInfo.applicationContext;
            if (context3 != null && (resources = ZeusTransformUtils.getResources(context3, "com.byted.broadcast.lite")) != null) {
                str = resources.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_return, "string", "cj_pay_return"));
            }
            this.mWXNativePayTipDialog = CJPayDialogUtils.initDialog(leftBtnStr.setRightBtnStr(str).setLeftBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this, iCJPayWXPaymentService) { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showConfirmWxNativePayCompletedDialog$builder$1
                final /* synthetic */ ICJPayWXPaymentService $wxService;
                final /* synthetic */ CJPayConfirmFragment this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    ICJPayWXPaymentService iCJPayWXPaymentService2 = (ICJPayWXPaymentService) ZeusTransformUtils.wrapperContextForParams(iCJPayWXPaymentService, ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$wxService = iCJPayWXPaymentService2;
                }

                /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
                
                    r2 = r1.this$0.mWXNativePayTipDialog;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.view.View r2) {
                    /*
                        r1 = this;
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r2 = r1.this$0
                        java.lang.String r0 = "继续支付"
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.access$walletWxPayCompletedDialogClick(r2, r0)
                        com.android.ttcjpaysdk.base.service.ICJPayWXPaymentService r2 = r1.$wxService
                        if (r2 == 0) goto Lf
                        r2.endSession()
                    Lf:
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r2 = r1.this$0
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r2 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.access$getMWXNativePayTipDialog$p(r2)
                        if (r2 == 0) goto L22
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r2 = r1.this$0
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r2 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.access$getMWXNativePayTipDialog$p(r2)
                        if (r2 == 0) goto L22
                        r2.dismiss()
                    L22:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showConfirmWxNativePayCompletedDialog$builder$1.onClick(android.view.View):void");
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite")).setRightBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this, iCJPayWXPaymentService) { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showConfirmWxNativePayCompletedDialog$builder$2
                final /* synthetic */ ICJPayWXPaymentService $wxService;
                final /* synthetic */ CJPayConfirmFragment this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    ICJPayWXPaymentService iCJPayWXPaymentService2 = (ICJPayWXPaymentService) ZeusTransformUtils.wrapperContextForParams(iCJPayWXPaymentService, ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
                    this.this$0 = this;
                    this.$wxService = iCJPayWXPaymentService2;
                }

                /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
                
                    r3 = r2.this$0.mWXNativePayTipDialog;
                 */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onClick(android.view.View r3) {
                    /*
                        r2 = this;
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r3 = r2.this$0
                        java.lang.String r0 = "返回"
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.access$walletWxPayCompletedDialogClick(r3, r0)
                        com.android.ttcjpaysdk.base.service.ICJPayWXPaymentService r3 = r2.$wxService
                        if (r3 == 0) goto Lf
                        r3.endSession()
                    Lf:
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r3 = r2.this$0
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r3 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.access$getMWXNativePayTipDialog$p(r3)
                        if (r3 == 0) goto L22
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r3 = r2.this$0
                        com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog r3 = com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.access$getMWXNativePayTipDialog$p(r3)
                        if (r3 == 0) goto L22
                        r3.dismiss()
                    L22:
                        com.android.ttcjpaysdk.base.CJPayCallBackCenter r3 = com.android.ttcjpaysdk.base.CJPayCallBackCenter.getInstance()
                        r0 = 101(0x65, float:1.42E-43)
                        r3.setResultCode(r0)
                        com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r3 = r2.this$0
                        androidx.fragment.app.FragmentActivity r3 = r3.getActivity()
                        java.lang.String r0 = "com.byted.broadcast.lite"
                        android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r0)
                        java.lang.Class<androidx.fragment.app.FragmentActivity> r1 = androidx.fragment.app.FragmentActivity.class
                        java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r1, r0)
                        androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
                        if (r3 == 0) goto L44
                        r3.onBackPressed()
                    L44:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showConfirmWxNativePayCompletedDialog$builder$2.onClick(android.view.View):void");
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite")).setWidth(270).setHeight(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED));
        }
        CJPayCommonDialog cJPayCommonDialog = this.mWXNativePayTipDialog;
        if (cJPayCommonDialog == null) {
            l.a();
        }
        if (cJPayCommonDialog.isShowing() || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            l.a();
        }
        l.b(fragmentActivity, "activity!!");
        if (fragmentActivity.isFinishing()) {
            return;
        }
        CJPayCommonDialog cJPayCommonDialog2 = this.mWXNativePayTipDialog;
        if (cJPayCommonDialog2 != null) {
            cJPayCommonDialog2.show();
        }
        walletWxPayCompletedDialogShow();
    }

    public final void updateDataAndView() {
        ArrayList<PaymentMethodInfo> arrayList;
        PaymentMethodInfo paymentMethodInfo;
        ArrayList<PaymentMethodInfo> subPayList = getSubPayList(this.paymentMethods);
        this.paymentMethods.clear();
        ArrayList<PaymentMethodInfo> arrayList2 = this.paymentMethods;
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper == null || (arrayList = baseConfirmWrapper.getBindSelectMethodInfoList((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ShareData.checkoutResponseBean, getShareData(), subPayList)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            ShareData shareData = getShareData();
            baseConfirmWrapper2.refreshFloatingBanner((shareData == null || (paymentMethodInfo = shareData.selectDetailMethodInfo) == null) ? null : paymentMethodInfo.paymentType);
        }
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.dataChangedNotify(this.paymentMethods);
        }
        BaseConfirmWrapper baseConfirmWrapper3 = this.wrapper;
        if (baseConfirmWrapper3 != null) {
            ShareData shareData2 = getShareData();
            baseConfirmWrapper3.setPaymentMethodInfo(shareData2 != null ? shareData2.selectDetailMethodInfo : null);
        }
        BaseConfirmWrapper baseConfirmWrapper4 = this.wrapper;
        if (baseConfirmWrapper4 != null) {
            baseConfirmWrapper4.initDefaultSelectMethodInfo(this.paymentMethods, getShareData());
        }
        BaseConfirmWrapper baseConfirmWrapper5 = this.wrapper;
        if (baseConfirmWrapper5 != null) {
            baseConfirmWrapper5.updateData();
        }
        BaseConfirmWrapper baseConfirmWrapper6 = this.wrapper;
        if (baseConfirmWrapper6 != null) {
            ShareData shareData3 = getShareData();
            baseConfirmWrapper6.scrollToPos(shareData3 != null ? shareData3.selectDetailMethodInfo : null);
        }
    }

    private final ArrayList<PaymentMethodInfo> getSubPayList(ArrayList<PaymentMethodInfo> paymentMethods) {
        if (paymentMethods == null) {
            return null;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (l.a(paymentMethodInfo.paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                return paymentMethodInfo.subMethodInfo;
            }
        }
        return null;
    }

    public final void refreshSelectData() {
        initData();
    }

    public final void executePayConfirmViewOnClick() {
        ShareData shareData;
        ChannelResult channelResult;
        ChannelInfo channelInfo;
        ChannelData channelData;
        UserInfo userInfo;
        ChannelResult channelResult2;
        ChannelResult channelResult3;
        if (!checkNetwork() || ShareData.tradeConfirmResponseBean == null) {
            return;
        }
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        int methodShowType = baseConfirmWrapper != null ? baseConfirmWrapper.getMethodShowType() : 0;
        if (methodShowType == 3 || methodShowType == 4 || ((shareData = getShareData()) != null && shareData.isAddBankCard)) {
            executeBindCard();
            ShareData shareData2 = getShareData();
            if (shareData2 != null && shareData2.isAddBankCard) {
                walletCashierAddNewCardClick("收银台一级页");
            } else {
                walletCashierAddNewCardClick("收银台一级页确认按钮");
            }
            walletCashierConfirmClick("添加新卡支付");
        } else if (ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.need_resign_card) {
            executeCardSign();
            walletCashierConfirmClick("去激活");
        } else {
            String str = null;
            r4 = null;
            ChannelInfo channelInfo2 = null;
            r4 = null;
            ChannelInfo channelInfo3 = null;
            str = null;
            str = null;
            str = null;
            str = null;
            if (methodShowType == 5) {
                CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                if (counterTradeConfirmResponseBean != null && (channelResult3 = counterTradeConfirmResponseBean.data) != null) {
                    channelInfo2 = channelResult3.pay_params;
                }
                executeThirdPay(channelInfo2, "wx");
                hideLoading();
                walletCashierConfirmClick("确认支付");
            } else if (methodShowType == 6) {
                CounterTradeConfirmResponseBean counterTradeConfirmResponseBean2 = ShareData.tradeConfirmResponseBean;
                if (counterTradeConfirmResponseBean2 != null && (channelResult2 = counterTradeConfirmResponseBean2.data) != null) {
                    channelInfo3 = channelResult2.pay_params;
                }
                executeThirdPay(channelInfo3, "alipay");
                hideLoading();
                walletCashierConfirmClick("确认支付");
            } else {
                CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_confirm_pswd_type_sdk", new JSONObject());
                CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_confirm_loading", new JSONObject());
                CounterTradeConfirmResponseBean counterTradeConfirmResponseBean3 = ShareData.tradeConfirmResponseBean;
                if (counterTradeConfirmResponseBean3 != null && (channelResult = counterTradeConfirmResponseBean3.data) != null && (channelInfo = channelResult.pay_params) != null && (channelData = channelInfo.channel_data) != null && (userInfo = channelData.user_info) != null) {
                    str = userInfo.pwd_check_way;
                }
                if (l.a(UserInfo.PWD_NOT_CHECK_PWD, String.valueOf(str))) {
                    walletCashierConfirmClick("免密支付");
                    paymentConfirmExecuteWithoutPwd();
                } else {
                    selectVerifyMethod();
                    hideLoading();
                    walletCashierConfirmClick("确认支付");
                }
            }
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.setPayConfirmViewEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBusinessScene() {
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        int methodShowType = baseConfirmWrapper != null ? baseConfirmWrapper.getMethodShowType() : 0;
        if (methodShowType == 3 || methodShowType == 4) {
            return CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_NEWCARD;
        }
        ShareData shareData = getShareData();
        return (shareData == null || !shareData.isAddBankCard) ? methodShowType == 2 ? CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_BANKCARD : (methodShowType == 5 || methodShowType == 6) ? "" : (methodShowType == 1 || methodShowType == 11) ? CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_BANKCARD : (methodShowType == 7 || methodShowType == 12) ? CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_BALANCE : methodShowType == BaseConfirmWrapper.SelectPayTypeEnum.QrCodePay.getValue() ? "" : methodShowType == BaseConfirmWrapper.SelectPayTypeEnum.INCOMEPay.getValue() ? CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_INCOME : methodShowType == BaseConfirmWrapper.SelectPayTypeEnum.CREDITPay.getValue() ? CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_CREDIT : "" : CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_NEWCARD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBusinessPayType() {
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        int methodShowType = baseConfirmWrapper != null ? baseConfirmWrapper.getMethodShowType() : 0;
        return methodShowType == 5 ? "wx" : methodShowType == 6 ? "alipay" : methodShowType == BaseConfirmWrapper.SelectPayTypeEnum.QrCodePay.getValue() ? "qrcode" : methodShowType == BaseConfirmWrapper.SelectPayTypeEnum.SelectNone.getValue() ? "" : CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY;
    }

    private final void goToH5ActivateCreditPay(String activateUrl) {
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5ByScheme(new H5SchemeParamBuilder().setContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).setUrl(activateUrl).setHostInfo(CJPayHostInfo.INSTANCE.toJson(ShareData.hostInfo)));
        }
    }

    private final void executeThirdPay(ChannelInfo channelInfo, String payType) {
        Resources resources;
        String str = null;
        if ((channelInfo != null ? channelInfo.channel_data : null) != null) {
            ChannelData channelData = channelInfo.channel_data;
            ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback = new ICJPayBasisPaymentService.OnPayResultCallback() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$executeThirdPay$onPayResultCallback$1
                @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                public void onDisplayCMBEnterToast(Context context, String enterInfo) {
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                public void onSuccess(int resultCode) {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    PaymentMethodInfo paymentMethodInfo;
                    CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
                    if (resultCode2 != null) {
                        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                        ShareData shareData = CJPayConfirmFragment.this.getShareData();
                        resultCode2.setCallBackInfo(companion.getFinalCallBackInfo((shareData == null || (paymentMethodInfo = shareData.selectPaymentMethodInfo) == null) ? null : paymentMethodInfo.paymentType));
                    }
                    z = CJPayConfirmFragment.this.mIsTriggerAliPayAlready;
                    if (!z) {
                        z3 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                        if (!z3) {
                            return;
                        }
                    }
                    CJPayPerformance cJPayPerformance = CJPayPerformance.getInstance();
                    z2 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                    cJPayPerformance.endKeepPage(z2 ? "微信" : "支付宝");
                    CJPayConfirmFragment.this.processPaySucceed();
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                public void onFailure(int resultCode) {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    PaymentMethodInfo paymentMethodInfo;
                    CJPayConfirmFragment.this.isTriggerWXCancelOrFail = true;
                    CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
                    if (resultCode2 != null) {
                        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                        ShareData shareData = CJPayConfirmFragment.this.getShareData();
                        resultCode2.setCallBackInfo(companion.getFinalCallBackInfo((shareData == null || (paymentMethodInfo = shareData.selectPaymentMethodInfo) == null) ? null : paymentMethodInfo.paymentType));
                    }
                    z = CJPayConfirmFragment.this.mIsTriggerAliPayAlready;
                    if (!z) {
                        z3 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                        if (!z3) {
                            return;
                        }
                    }
                    CJPayPerformance cJPayPerformance = CJPayPerformance.getInstance();
                    z2 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                    cJPayPerformance.endKeepPage(z2 ? "微信" : "支付宝");
                    CJPayConfirmFragment.this.processPayCancelOrFailed();
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                public void onCancel(int resultCode) {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    PaymentMethodInfo paymentMethodInfo;
                    CJPayConfirmFragment.this.isTriggerWXCancelOrFail = true;
                    CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
                    if (resultCode2 != null) {
                        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                        ShareData shareData = CJPayConfirmFragment.this.getShareData();
                        resultCode2.setCallBackInfo(companion.getFinalCallBackInfo((shareData == null || (paymentMethodInfo = shareData.selectPaymentMethodInfo) == null) ? null : paymentMethodInfo.paymentType));
                    }
                    z = CJPayConfirmFragment.this.mIsTriggerAliPayAlready;
                    if (!z) {
                        z3 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                        if (!z3) {
                            return;
                        }
                    }
                    CJPayPerformance cJPayPerformance = CJPayPerformance.getInstance();
                    z2 = CJPayConfirmFragment.this.mIsTriggerWxPayAlready;
                    cJPayPerformance.endKeepPage(z2 ? "微信" : "支付宝");
                    CJPayConfirmFragment.this.processPayCancelOrFailed();
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                public void onShowErrorInfo(Context context, String errorInfo) {
                    CJPayBasicUtils.displayToast((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), errorInfo);
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
                public void onEvent(String event, String jsonData) {
                    l.d(event, NotificationCompat.CATEGORY_EVENT);
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(jsonData, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject = new JSONObject(jsonData);
                    } catch (Exception unused) {
                    }
                    CJPayCommonParamsBuildUtils.INSTANCE.onEvent(event, jSONObject);
                }
            };
            int hashCode = payType.hashCode();
            if (hashCode == -1414960566) {
                if (payType.equals("alipay")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_info", new JSONObject(channelInfo.data));
                    jSONObject.put("pay_way", 2);
                    JSONObject put = new JSONObject().put("data", jSONObject);
                    l.b(put, "JSONObject().put(\"data\", infoJo)");
                    ICJPayAliPaymentService iCJPayAliPaymentService = (ICJPayAliPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAliPaymentService.class, "com.byted.broadcast.lite");
                    if (iCJPayAliPaymentService != null) {
                        iCJPayAliPaymentService.executePay((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "", put, (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.preCheckCast(onPayResultCallback, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite"), null);
                    }
                    this.mIsTriggerAliPayAlready = true;
                    CJPayPerformance.getInstance().startKeepPage("支付宝");
                    return;
                }
                return;
            }
            if (hashCode == 3809 && payType.equals("wx")) {
                String str2 = channelData.app_id;
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return;
                }
                ICJPayWXPaymentService iCJPayWXPaymentService = (ICJPayWXPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWXPaymentService.class), ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
                if (iCJPayWXPaymentService != null ? iCJPayWXPaymentService.isWXUnInstalled((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str2) : true) {
                    Context context = CJPayHostInfo.applicationContext;
                    Context context2 = CJPayHostInfo.applicationContext;
                    if (context2 != null && (resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite")) != null) {
                        str = resources.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_wx_un_install, "string", "cj_pay_wx_un_install"));
                    }
                    CJPayBasicUtils.displayToastInternal(context, str, ShareData.checkoutResponseBean == null ? -1 : ShareData.checkoutResponseBean.data.cashdesk_show_conf.show_style);
                    return;
                }
                if (l.a(CJPayConstant.TT_CJ_PAY_KEY_FOR_CHANNEL_MWEB, channelInfo.trade_type) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(channelData.mweb_url, CharSequence.class, "com.byted.broadcast.lite"))) {
                    ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
                    if (iCJPayH5Service != null) {
                        iCJPayH5Service.openH5ForWXPay((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), new JSONObject(channelInfo.data), CJPayHostInfo.INSTANCE.toJson(ShareData.hostInfo));
                    }
                    CJPayCallBackCenter.getInstance().setResultCode(0);
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sdk_info", new JSONObject(channelInfo.data));
                    jSONObject2.put("pay_way", 1);
                    JSONObject put2 = new JSONObject().put("data", jSONObject2);
                    if (iCJPayWXPaymentService != null) {
                        iCJPayWXPaymentService.executePay((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str2, put2, (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.preCheckCast(onPayResultCallback, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite"), null);
                    }
                }
                this.mIsTriggerWxPayAlready = true;
                CJPayPerformance.getInstance().startKeepPage("微信");
            }
        }
    }

    private final void executeQrCodePay() {
        ActionListener actionListener = this.actionListener;
        if (actionListener != null) {
            actionListener.gotoQrCodeFragment();
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseFragment
    public MvpModel getModel() {
        return (MvpModel) ZeusTransformUtils.preCheckCast(new CJPayCounterModel(), MvpModel.class, "com.byted.broadcast.lite");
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

    private final void test(CounterTradeConfirmResponseBean info) {
        ChannelResult channelResult;
        ChannelInfo channelInfo;
        JSONObject jSONObject = new JSONObject();
        String str = null;
        try {
            if (info != null && (channelResult = info.data) != null && (channelInfo = channelResult.pay_params) != null) {
                str = channelInfo.data;
            }
            JSONObject jSONObject2 = new JSONObject(str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("business_scene", "Pre_Pay_PayAfterUse");
            jSONObject3.put("real_trade_amount", "479.00");
            jSONObject3.put("origin_trade_amount", "500.00");
            jSONObject3.put("voucher_msg", "营销文案立减/随机立减地方");
            jSONObject3.put("voucher_type", "10");
            jSONObject3.put("trade_desc", "哈哈哈哈哈");
            jSONObject3.put("pay_name", "放心花");
            jSONObject2.optJSONObject("user_info").put("pay_after_use_active", false);
            jSONObject2.optJSONObject("user_info").put("has_signed_cards", true);
            jSONObject2.put("pay_info", jSONObject3);
            jSONObject.put("zg_info", jSONObject2);
        } catch (Exception unused) {
        }
        TTCJPayUtils.INSTANCE.getInstance().setContext((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).setServerType(CJPayHostInfo.serverType).setAid(CJPayHostInfo.aid).setUid(CJPayHostInfo.uid).setLoginToken(CJPayHostInfo.INSTANCE.getLoginToken()).setDid(CJPayHostInfo.did).setObserver((TTCJPayObserver) ZeusTransformUtils.preCheckCast(new TTCJPayObserver() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$test$1
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onMonitor(String serviceName, int status, JSONObject logExtr) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onWebViewInit(WeakReference<WebView> webViewRef) {
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onPayCallback(TTCJPayResult result) {
                Context context = CJPayHostInfo.applicationContext;
                StringBuilder sb = new StringBuilder();
                sb.append("result=");
                sb.append(result != null ? Integer.valueOf(result.getCode()) : null);
                Toast.makeText(context, (CharSequence) ZeusTransformUtils.preCheckCast(sb.toString(), CharSequence.class, "com.byted.broadcast.lite"), 1).show();
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String action, Map<String, String> paramMap) {
                Log.e("onEvent", "action:" + action + "    param:" + ((Map) ZeusTransformUtils.wrapperContextForParams(paramMap, Map.class, "com.byted.broadcast.lite")));
            }
        }, TTCJPayObserver.class, "com.byted.broadcast.lite")).pay(jSONObject.toString(), 10, "", "", "", (IH5PayCallback) ZeusTransformUtils.preCheckCast(new IH5PayCallback() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$test$2
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
            public void onResult(int code, String msg) {
                Log.e("dpk", "result code: " + code);
            }
        }, IH5PayCallback.class, "com.byted.broadcast.lite"));
        hideLoading();
    }

    private final void handleSuccess(CounterTradeConfirmResponseBean result) {
        JSONObject jSONObject;
        CounterTradeConfirmResponseBean counterTradeConfirmResponseBean;
        ChannelResult channelResult;
        ChannelInfo channelInfo;
        ChannelData channelData;
        CJPayPayInfo cJPayPayInfo;
        ChannelResult channelResult2;
        ChannelInfo channelInfo2;
        ChannelData channelData2;
        CJPayPayInfo cJPayPayInfo2;
        ChannelResult channelResult3;
        ChannelInfo channelInfo3;
        ChannelData channelData3;
        CJPayPayInfo cJPayPayInfo3;
        ShareData.tradeConfirmResponseBean = result;
        String str = ShareData.tradeConfirmResponseBean.data.pay_params.ptcode;
        if (str != null && str.hashCode() == -951532658 && str.equals("qrcode")) {
            ShareData.tradeConfirmResponseBean.data.pay_params.qrcode_data = (QrCodeData) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(new JSONObject(ShareData.tradeConfirmResponseBean.data.pay_params.data), QrCodeData.class), QrCodeData.class, "com.byted.broadcast.lite");
            executeQrCodePay();
            hideLoading();
            return;
        }
        ShareData.tradeConfirmResponseBean.data.pay_params.channel_data = (ChannelData) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(new JSONObject(ShareData.tradeConfirmResponseBean.data.pay_params.data), ChannelData.class), ChannelData.class, "com.byted.broadcast.lite");
        try {
            jSONObject = new JSONObject(ShareData.tradeConfirmResponseBean.data.pay_params.data);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        ActionListener actionListener = this.actionListener;
        if (actionListener != null) {
            actionListener.setCheckoutResponseBean(jSONObject);
        }
        if (this.isWxBankCardBanner) {
            ActionListener actionListener2 = this.actionListener;
            if (actionListener2 != null) {
                actionListener2.gotoBindCard();
            }
            this.isWxBankCardBanner = false;
            return;
        }
        CounterTradeConfirmResponseBean counterTradeConfirmResponseBean2 = ShareData.tradeConfirmResponseBean;
        String str2 = null;
        if (l.a(CJPayBaseConstant.CJ_PAY_BUSINESS_SCENE_PRE_PAY_CREDIT, (counterTradeConfirmResponseBean2 == null || (channelResult3 = counterTradeConfirmResponseBean2.data) == null || (channelInfo3 = channelResult3.pay_params) == null || (channelData3 = channelInfo3.channel_data) == null || (cJPayPayInfo3 = channelData3.pay_info) == null) ? null : cJPayPayInfo3.business_scene) && (counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean) != null && (channelResult = counterTradeConfirmResponseBean.data) != null && (channelInfo = channelResult.pay_params) != null && (channelData = channelInfo.channel_data) != null && (cJPayPayInfo = channelData.pay_info) != null && !cJPayPayInfo.is_credit_activate) {
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean3 = ShareData.tradeConfirmResponseBean;
            if (counterTradeConfirmResponseBean3 != null && (channelResult2 = counterTradeConfirmResponseBean3.data) != null && (channelInfo2 = channelResult2.pay_params) != null && (channelData2 = channelInfo2.channel_data) != null && (cJPayPayInfo2 = channelData2.pay_info) != null) {
                str2 = cJPayPayInfo2.credit_activate_url;
            }
            goToH5ActivateCreditPay(str2);
            hideLoading();
            BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
            if (baseConfirmWrapper != null) {
                baseConfirmWrapper.setPayConfirmViewEnabled(true);
                return;
            }
            return;
        }
        executePayConfirmViewOnClick();
    }

    private final void handleError(CounterTradeConfirmResponseBean result) {
        hideLoading();
        ShareData.releaseSelectMethodInfoWithoutCheckbox();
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
                CJPayDialogUtils.initDialog(CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).setTitle(singleBtnBox.body_text).setSingleBtnStr(singleBtnBox.btn_text).setSingleBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$handleError$$inlined$let$lambda$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CJPayConfirmFragment.ActionListener actionListener = CJPayConfirmFragment.this.getActionListener();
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
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setPayConfirmViewEnabled(true);
        }
        ShareData.releaseSelectMethodInfoWithoutCheckbox();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeCreateSuccess(CounterResponseBean result) {
        BaseConfirmWrapper baseConfirmWrapper;
        hideLoading();
        if (result == null || (baseConfirmWrapper = this.wrapper) == null) {
            return;
        }
        baseConfirmWrapper.updateData();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeCreateFailure(String message) {
        hideLoading();
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setPayConfirmViewEnabled(true);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeQuerySuccess(TradeQueryBean result) {
        TradeQueryBean.CJPayTradeQueryData cJPayTradeQueryData;
        TradeInfo tradeInfo;
        String str = (result == null || (cJPayTradeQueryData = result.data) == null || (tradeInfo = cJPayTradeQueryData.trade_info) == null) ? null : tradeInfo.status;
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != -1149187101) {
                if (hashCode == 907287315 && str.equals("PROCESSING")) {
                    int i = this.queryTimes;
                    if (i == 2) {
                        this.queryTimes = 1;
                        showConfirmWxNativePayCompletedDialog();
                        return;
                    }
                    this.queryTimes = i + 1;
                    CJPayConfirmPresenter cJPayConfirmPresenter = (CJPayConfirmPresenter) ZeusTransformUtils.preCheckCast(getPresenter(), CJPayConfirmPresenter.class, "com.byted.broadcast.lite");
                    if (cJPayConfirmPresenter != null) {
                        cJPayConfirmPresenter.tradeQuery();
                        return;
                    }
                    return;
                }
            } else if (str.equals("SUCCESS")) {
                processPaySucceed();
                return;
            }
        }
        processPayCancelOrFailed();
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayConfirmView
    public void tradeQueryFailure(String message) {
        processPayCancelOrFailed();
    }

    public final void onTimeChange(String time) {
        l.d(time, "time");
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.onTimeChange(time);
        }
    }

    private final void initPaymentMethodData() {
        ArrayList<PaymentMethodInfo> arrayList;
        this.paymentMethods.clear();
        ArrayList<PaymentMethodInfo> arrayList2 = this.paymentMethods;
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper == null || (arrayList = baseConfirmWrapper.getConfirmPayList(ShareData.checkoutResponseBean)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.initDefaultSelectMethodInfo(this.paymentMethods, getShareData());
        }
        BaseConfirmWrapper baseConfirmWrapper3 = this.wrapper;
        if (baseConfirmWrapper3 != null) {
            ShareData shareData = getShareData();
            baseConfirmWrapper3.setPaymentMethodInfo(shareData != null ? shareData.selectPaymentMethodInfo : null);
        }
        BaseConfirmWrapper baseConfirmWrapper4 = this.wrapper;
        if (baseConfirmWrapper4 != null) {
            baseConfirmWrapper4.setPayConfirmViewEnabled(baseConfirmWrapper4 != null ? baseConfirmWrapper4.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(this.paymentMethods, List.class, "com.byted.broadcast.lite")) : false);
        }
    }

    private final boolean checkNetwork() {
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || CJPayBasicUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return true;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            l.a();
        }
        l.b(fragmentActivity, "activity!!");
        CJPayBasicUtils.displayToastInternal(context, ZeusTransformUtils.getResources(fragmentActivity, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_network_error, "string", "cj_pay_network_error")), ShareData.tradeConfirmResponseBean == null ? -1 : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.cashdesk_show_conf.show_style);
        return false;
    }

    private final void paymentConfirmExecuteWithPwd() {
        if (ShareData.tradeConfirmResponseBean == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !CJPayBasicUtils.isClickValid()) {
            return;
        }
        ActionListener actionListener = this.actionListener;
        if (actionListener != null) {
            actionListener.startVerifyForPwd();
        }
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setPayConfirmViewEnabled(baseConfirmWrapper != null ? baseConfirmWrapper.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(this.paymentMethods, List.class, "com.byted.broadcast.lite")) : false);
        }
    }

    private final void paymentConfirmExecuteWithoutPwd() {
        ActionListener actionListener;
        if (ShareData.tradeConfirmResponseBean == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !CJPayBasicUtils.isClickValid() || (actionListener = this.actionListener) == null) {
            return;
        }
        actionListener.startPayWithoutPwd();
    }

    private final void paymentConfirmExecuteFingerprint() {
        if (ShareData.tradeConfirmResponseBean == null || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || !CJPayBasicUtils.isClickValid()) {
            return;
        }
        ActionListener actionListener = this.actionListener;
        if (actionListener != null) {
            actionListener.startVerifyFingerprint();
        }
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setPayConfirmViewEnabled(baseConfirmWrapper != null ? baseConfirmWrapper.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(this.paymentMethods, List.class, "com.byted.broadcast.lite")) : false);
        }
    }

    private final void selectVerifyMethod() {
        String str;
        if (ShareData.tradeConfirmResponseBean == null || (str = ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.user_info.pwd_check_way) == null) {
            return;
        }
        int hashCode = str.hashCode();
        if (hashCode == 48) {
            if (str.equals("0")) {
                paymentConfirmExecuteWithPwd();
            }
        } else if (hashCode == 49 && str.equals("1")) {
            ActionListener actionListener = this.actionListener;
            if (l.a(actionListener != null ? actionListener.isLocalEnableFingerprint() : null, true)) {
                paymentConfirmExecuteFingerprint();
            } else {
                paymentConfirmExecuteWithPwd();
            }
        }
    }

    private final void executeBindCard() {
        ShareData shareData;
        PaymentMethodInfo paymentMethodInfo;
        PaymentMethodInfo paymentMethodInfo2;
        PaymentMethodInfo paymentMethodInfo3;
        if (ShareData.tradeConfirmResponseBean != null && ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.paytype_info.quick_pay.discount_banks.size() > 0) {
            ActionListener actionListener = this.actionListener;
            if (actionListener != null) {
                actionListener.gotoMethodFragment();
                return;
            }
            return;
        }
        ShareData shareData2 = getShareData();
        if ((shareData2 == null || !shareData2.isAddBankCard) && (shareData = getShareData()) != null) {
            ShareData shareData3 = getShareData();
            String str = null;
            String str2 = (shareData3 == null || (paymentMethodInfo3 = shareData3.selectPaymentMethodInfo) == null) ? null : paymentMethodInfo3.card_add_ext;
            ShareData shareData4 = getShareData();
            String str3 = (shareData4 == null || (paymentMethodInfo2 = shareData4.selectPaymentMethodInfo) == null) ? null : paymentMethodInfo2.front_bank_code;
            ShareData shareData5 = getShareData();
            if (shareData5 != null && (paymentMethodInfo = shareData5.selectPaymentMethodInfo) != null) {
                str = paymentMethodInfo.card_type_name;
            }
            shareData.setBindCardVoucher(str2, str3, str);
        }
        ActionListener actionListener2 = this.actionListener;
        if (actionListener2 != null) {
            actionListener2.gotoBindCard();
        }
    }

    private final void executeCardSign() {
        ActionListener actionListener;
        if (CJPayBasicUtils.isClickValid() && (actionListener = this.actionListener) != null) {
            actionListener.startVerifyForCardSign();
        }
    }

    public final void showLoading(int loadingType) {
        BaseConfirmWrapper baseConfirmWrapper;
        if (loadingType != 1) {
            if (loadingType == 3 && (baseConfirmWrapper = this.wrapper) != null) {
                baseConfirmWrapper.showLoading(true);
                return;
            }
            return;
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.updatePayConfirmContent(true);
        }
        BaseConfirmWrapper baseConfirmWrapper3 = this.wrapper;
        if (baseConfirmWrapper3 != null) {
            baseConfirmWrapper3.showConfirmLoading(true);
        }
        ShareData shareData = getShareData();
        if (shareData != null) {
            shareData.isItemOnclickEnable = false;
        }
    }

    public final void hideLoading() {
        if (this.isInitFinish) {
            new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$hideLoading$1
                @Override // java.lang.Runnable
                public final void run() {
                    CJPayConfirmAdapter cJPayConfirmAdapter;
                    BaseConfirmWrapper baseConfirmWrapper;
                    CJPayConfirmAdapter cJPayConfirmAdapter2;
                    CJPayConfirmAdapter cJPayConfirmAdapter3;
                    CJPayConfirmAdapter cJPayConfirmAdapter4;
                    if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(CJPayConfirmFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                        if (fragmentActivity == null) {
                            l.a();
                        }
                        l.b(fragmentActivity, "activity!!");
                        if (fragmentActivity.isFinishing()) {
                            return;
                        }
                    }
                    ShareData shareData = CJPayConfirmFragment.this.getShareData();
                    if (shareData != null) {
                        shareData.isItemOnclickEnable = true;
                    }
                    ShareData shareData2 = CJPayConfirmFragment.this.getShareData();
                    if (shareData2 == null || !shareData2.isAddBankCard) {
                        cJPayConfirmAdapter = CJPayConfirmFragment.this.adapter;
                        if (cJPayConfirmAdapter != null) {
                            cJPayConfirmAdapter.hideDyPayAddNewCardLoading();
                        }
                        baseConfirmWrapper = CJPayConfirmFragment.this.wrapper;
                        if (baseConfirmWrapper != null) {
                            baseConfirmWrapper.hideLoading();
                        }
                    } else {
                        cJPayConfirmAdapter2 = CJPayConfirmFragment.this.adapter;
                        if (cJPayConfirmAdapter2 != null) {
                            cJPayConfirmAdapter2.hideLoading();
                        }
                        cJPayConfirmAdapter3 = CJPayConfirmFragment.this.adapter;
                        if (cJPayConfirmAdapter3 != null) {
                            cJPayConfirmAdapter3.hideBannerLoading();
                        }
                        cJPayConfirmAdapter4 = CJPayConfirmFragment.this.adapter;
                        if (cJPayConfirmAdapter4 != null) {
                            cJPayConfirmAdapter4.hideWxBankCardLoading();
                        }
                    }
                    CJPayConfirmFragment.this.hideItemLoading();
                }
            }, Runnable.class, "com.byted.broadcast.lite"), 500L);
        }
    }

    public final void hideLoadingNotDelayed() {
        if (this.isInitFinish) {
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) != null) {
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity == null) {
                    l.a();
                }
                l.b(fragmentActivity, "activity!!");
                if (fragmentActivity.isFinishing()) {
                    return;
                }
            }
            ShareData shareData = getShareData();
            if (shareData != null) {
                shareData.isItemOnclickEnable = true;
            }
            ShareData shareData2 = getShareData();
            if (shareData2 != null && shareData2.isAddBankCard) {
                CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
                if (cJPayConfirmAdapter != null) {
                    cJPayConfirmAdapter.hideLoading();
                }
                CJPayConfirmAdapter cJPayConfirmAdapter2 = this.adapter;
                if (cJPayConfirmAdapter2 != null) {
                    cJPayConfirmAdapter2.hideBannerLoading();
                }
            } else {
                BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
                if (baseConfirmWrapper != null) {
                    baseConfirmWrapper.hideLoading();
                }
            }
            hideItemLoading();
        }
    }

    public final void hidePayNewCardLoading() {
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.hideLoading();
        }
    }

    public final void showConfirmLoading() {
        showConfirmLoading(3);
    }

    public final void showConfirmLoading(int type) {
        showLoading(type);
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setTitleData();
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.setBackVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showItemLoading(PaymentMethodInfo info) {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            paymentMethodInfo.isLoading = false;
            if (l.a(paymentMethodInfo, info)) {
                paymentMethodInfo.isLoading = true;
            }
        }
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.dataChangedNotify(this.paymentMethods);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideItemLoading() {
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite")).isLoading = false;
        }
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.dataChangedNotify(this.paymentMethods);
        }
    }

    public static /* synthetic */ void processRoutineErrorCode$default(CJPayConfirmFragment cJPayConfirmFragment, String str, boolean z, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "";
        }
        cJPayConfirmFragment.processRoutineErrorCode(str, z, str2);
    }

    public final void processRoutineErrorCode(String toastMsg, boolean isTriggerTradeCreate, String code) {
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.hideLoading();
        }
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 != null) {
            baseConfirmWrapper2.setPayConfirmViewEnabled(baseConfirmWrapper2 != null ? baseConfirmWrapper2.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(this.paymentMethods, List.class, "com.byted.broadcast.lite")) : false);
        }
        BaseConfirmWrapper baseConfirmWrapper3 = this.wrapper;
        if (baseConfirmWrapper3 != null) {
            baseConfirmWrapper3.setBackVisible(true);
        }
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(toastMsg, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("CD002104", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(code, CharSequence.class, "com.byted.broadcast.lite"))) {
            CJPayBasicUtils.displayToastInternal((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), toastMsg, 0);
        }
        hideLoading();
        setIsQueryConnecting(false);
    }

    public final void onScreenOrientationSet(int orientation) {
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.executeAdjustOnScreenChanged(null);
        }
    }

    public final void showLayer() {
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.showLayer();
        }
    }

    public final void hideLayer() {
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.hideLayer();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleBackPressed() {
        /*
            r5 = this;
            com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$ActionListener r0 = r5.actionListener
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L22
            boolean r3 = r0.isBackButtonPressed()
            if (r3 != 0) goto L1a
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper r3 = r5.wrapper
            if (r3 == 0) goto L15
            boolean r3 = r3.getIsLeftCloseClicked()
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L1a
            r3 = 1
            goto L1b
        L1a:
            r3 = 0
        L1b:
            if (r3 == 0) goto L1e
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L22
            return r1
        L22:
            com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils$Companion r0 = com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils.INSTANCE
            boolean r0 = r0.isDouyinStyle()
            if (r0 != 0) goto L3a
            com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils$Companion r0 = com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils.INSTANCE
            boolean r0 = r0.isNormalStyle()
            if (r0 != 0) goto L3a
            com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils$Companion r0 = com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils.INSTANCE
            boolean r0 = r0.isNewDyPayStyle()
            if (r0 == 0) goto L9e
        L3a:
            com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean r0 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.checkoutResponseBean
            if (r0 == 0) goto L4b
            com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems r0 = r0.data
            if (r0 == 0) goto L4b
            com.android.ttcjpaysdk.integrated.counter.data.TradeInfo r0 = r0.trade_info
            if (r0 == 0) goto L4b
            java.lang.String r0 = r0.trade_no
            if (r0 == 0) goto L4b
            goto L4d
        L4b:
            java.lang.String r0 = ""
        L4d:
            java.lang.String r0 = com.android.ttcjpaysdk.base.utils.CJPayEncryptUtil.md5Encrypt(r0)
            com.android.ttcjpaysdk.base.utils.CJPayKeepDialogHelpUtils r3 = com.android.ttcjpaysdk.base.utils.CJPayKeepDialogHelpUtils.INSTANCE
            java.lang.String r4 = "hashedTradeNo"
            kotlin.jvm.internal.l.b(r0, r4)
            boolean r3 = r3.isSameTradeNo(r0)
            if (r3 != 0) goto L66
            boolean r3 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.isFromOuterPay
            if (r3 == 0) goto L9e
            boolean r3 = r5.isShowKeepDialog
            if (r3 != 0) goto L9e
        L66:
            r5.isShowKeepDialog = r2
            com.android.ttcjpaysdk.base.utils.CJPayKeepDialogHelpUtils r3 = com.android.ttcjpaysdk.base.utils.CJPayKeepDialogHelpUtils.INSTANCE
            r3.updateTradeNoInSp(r0)
            boolean r0 = r5.needNewKeepDialog()
            if (r0 == 0) goto L8f
            com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo r0 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.getCJPayPayTypeItemInfo()
            if (r0 == 0) goto L81
            com.android.ttcjpaysdk.base.ui.data.RetainInfo r0 = r0.retain_info
            if (r0 == 0) goto L81
            boolean r0 = r0.show_retain_window
            if (r0 == 0) goto L9e
        L81:
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper r0 = r5.wrapper
            if (r0 == 0) goto L9e
            boolean r0 = r0.isDyPaySelected()
            if (r0 != r2) goto L9e
            r5.showKeepDialog(r2)
            return r2
        L8f:
            com.android.ttcjpaysdk.integrated.counter.data.PayTypeItemInfo r0 = com.android.ttcjpaysdk.integrated.counter.beans.ShareData.getCJPayPayTypeItemInfo()
            if (r0 == 0) goto La7
            com.android.ttcjpaysdk.base.ui.data.RetainInfo r0 = r0.retain_info
            if (r0 == 0) goto La7
            boolean r0 = r0.show_retain_window
            if (r0 == 0) goto L9e
            goto La7
        L9e:
            com.android.ttcjpaysdk.integrated.counter.wrapper.BaseConfirmWrapper r0 = r5.wrapper
            if (r0 == 0) goto La6
            boolean r1 = r0.handleBackPressed()
        La6:
            return r1
        La7:
            r5.showKeepDialog(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.handleBackPressed():boolean");
    }

    private final void walletCashierImp() {
        MultiPayTypeItems multiPayTypeItems;
        ArrayList<TypeItems> arrayList;
        JSONObject jSONObject = new JSONObject();
        try {
            int i = 1;
            if (CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
                jSONObject.put("is_cut", CJPayDiscountUtils.INSTANCE.getNewDyPayIsShowCut(this.paymentMethods) ? 1 : 0);
                jSONObject.put("is_combine", CJPayDiscountUtils.INSTANCE.hasCombineBanner() ? 1 : 0);
                String wxCardBanner = CJPayDiscountUtils.INSTANCE.getWxCardBanner();
                String str = "";
                if (wxCardBanner == null) {
                    wxCardBanner = "";
                }
                jSONObject.put("wxcard_title", wxCardBanner);
                String recommendBanner = CJPayDiscountUtils.INSTANCE.getRecommendBanner();
                if (recommendBanner == null) {
                    recommendBanner = "";
                }
                jSONObject.put("recommend_title", recommendBanner);
                CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
                if (counterResponseBean != null && (multiPayTypeItems = counterResponseBean.data) != null && (arrayList = multiPayTypeItems.paytype_items) != null) {
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it.hasNext()) {
                        TypeItems typeItems = (TypeItems) ZeusTransformUtils.preCheckCast(it.next(), TypeItems.class, "com.byted.broadcast.lite");
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(typeItems.ptcode, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY, CharSequence.class, "com.byted.broadcast.lite"))) {
                            if (typeItems.mark_array != null && typeItems.mark_array.size() > 0) {
                                ArrayList<String> arrayList2 = typeItems.mark_array;
                                l.b(arrayList2, "it.mark_array");
                                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                                int i2 = 0;
                                while (it2.hasNext()) {
                                    int i3 = i2 + 1;
                                    str = str + ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"));
                                    ArrayList<String> arrayList3 = typeItems.mark_array;
                                    l.b(arrayList3, "it.mark_array");
                                    if (i2 != s.a((List) ZeusTransformUtils.preCheckCast(arrayList3, List.class, "com.byted.broadcast.lite"))) {
                                        str = str + ",";
                                    }
                                    i2 = i3;
                                }
                            }
                            if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(typeItems.mark, CharSequence.class, "com.byted.broadcast.lite"))) {
                                str = typeItems.mark;
                                l.b(str, "it.mark");
                            }
                        }
                    }
                }
                jSONObject.put("byte_title", str);
            } else {
                if (!CJPayDiscountUtils.INSTANCE.getIsShowCut(this.paymentMethods)) {
                    i = 0;
                }
                jSONObject.put("is_cut", i);
            }
            jSONObject.put("campaign_info", CJPayDiscountUtils.INSTANCE.getAllDiscountForConfirm(this.paymentMethods));
        } catch (Exception unused) {
        }
        JSONObject onEvent = CJPayCommonParamsBuildUtils.INSTANCE.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "wallet_cashier_imp", jSONObject);
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        ICustomActionListener customActionListener = cJPayCallBackCenter.getCustomActionListener();
        if (customActionListener != null) {
            ICustomActionListener.ActionType actionType = ICustomActionListener.ActionType.CASHIER_IMP;
            Map<String, String> Json2Map = CJPayBasicUtils.Json2Map(onEvent);
            l.b(Json2Map, "CJPayBasicUtils.Json2Map(jsonParams)");
            customActionListener.onAction(actionType, Json2Map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierChooseMethodClick() {
        JSONObject jSONObject = new JSONObject();
        try {
            ShareData shareData = getShareData();
            PaymentMethodInfo paymentMethodInfo = shareData != null ? shareData.selectPaymentMethodInfo : null;
            if (paymentMethodInfo != null) {
                CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
                jSONObject.put("activity_info", companion.getDiscountReportInfo(paymentMethodInfo, baseConfirmWrapper != null ? baseConfirmWrapper.getFrontBankCode(paymentMethodInfo) : null));
            }
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "wallet_cashier_choose_method_click", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierMoreMethodClick() {
        JSONObject jSONObject = new JSONObject();
        try {
            ShareData shareData = getShareData();
            PaymentMethodInfo paymentMethodInfo = shareData != null ? shareData.selectPaymentMethodInfo : null;
            if (paymentMethodInfo != null) {
                CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
                jSONObject.put("activity_info", companion.getDiscountReportInfo(paymentMethodInfo, baseConfirmWrapper != null ? baseConfirmWrapper.getFrontBankCode(paymentMethodInfo) : null));
            }
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_more_method_click", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wallerCashierLookCouponClick() {
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_look_coupon_click", new JSONObject());
    }

    private final void walletCashierAddNewCardClick(String from) {
        PaymentMethodInfo paymentMethodInfo;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("from", from);
            jSONObject.put("method", "addcard");
            ShareData shareData = getShareData();
            String str = null;
            PaymentMethodInfo paymentMethodInfo2 = shareData != null ? shareData.selectPaymentMethodInfo : null;
            if (paymentMethodInfo2 != null) {
                CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
                jSONObject.put("activity_info", companion.getDiscountReportInfo(paymentMethodInfo2, baseConfirmWrapper != null ? baseConfirmWrapper.getFrontBankCode(paymentMethodInfo2) : null));
            }
            ShareData shareData2 = getShareData();
            if (shareData2 != null && (paymentMethodInfo = shareData2.selectPaymentMethodInfo) != null) {
                str = paymentMethodInfo.title;
            }
            jSONObject.put("addcard_info", str);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_add_newcard_click", jSONObject);
    }

    private final void walletCashierConfirmClick(String iconName) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("icon_name", iconName);
            ShareData shareData = getShareData();
            PaymentMethodInfo paymentMethodInfo = shareData != null ? shareData.selectPaymentMethodInfo : null;
            if (paymentMethodInfo != null) {
                CJPayDiscountUtils.Companion companion = CJPayDiscountUtils.INSTANCE;
                BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
                jSONObject.put("activity_info", companion.getDiscountReportInfo(paymentMethodInfo, baseConfirmWrapper != null ? baseConfirmWrapper.getFrontBankCode(paymentMethodInfo) : null));
            }
            jSONObject.put("is_combine_page", "0");
        } catch (Exception unused) {
        }
        JSONObject onEvent = CJPayCommonParamsBuildUtils.INSTANCE.onEvent((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "wallet_cashier_confirm_click", jSONObject);
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        ICustomActionListener customActionListener = cJPayCallBackCenter.getCustomActionListener();
        if (customActionListener != null) {
            ICustomActionListener.ActionType actionType = ICustomActionListener.ActionType.CASHIER_CONFIRM_CLICK;
            Map<String, String> Json2Map = CJPayBasicUtils.Json2Map(onEvent);
            l.b(Json2Map, "CJPayBasicUtils.Json2Map(jsonParams)");
            customActionListener.onAction(actionType, Json2Map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletWxPayCompletedDialogClick(String clickButton) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clickButton", clickButton);
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_rd_wxpay_complete_dialog_click", jSONObject);
        } catch (Exception unused) {
        }
    }

    private final void walletWxPayCompletedDialogShow() {
        try {
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_rd_wxpay_complete_dialog_show", new JSONObject());
        } catch (Exception unused) {
        }
    }

    public final void handleMorePayMethodClick() {
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.clearAdapterShowNum();
        }
        logMorePaymentMethodClick();
    }

    private final void logMorePaymentMethodClick() {
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_more_fold_click", new JSONObject());
    }

    private final boolean isBlock() {
        if (ShareData.checkoutResponseBean != null) {
            return false;
        }
        if (!this.isFristBlock) {
            return true;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
        this.isFristBlock = false;
        return true;
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseFragment
    public void onVisibilityChange(boolean visible) {
        super.onVisibilityChange(visible);
        if (visible) {
            CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.INTEGRATED_COUNTER, CJPayPageLoadTrace.Section.END);
        }
    }

    public final void showCombinePayLimitDialog(final JSONObject params, final boolean isPayNewCard, final String combinePayType, final String errorCode, final String errorMessage) {
        l.d(combinePayType, "combinePayType");
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            l.b(fragmentActivity, "it");
            if (!(!fragmentActivity.isFinishing())) {
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                l.b(fragmentActivity, "it");
                new CombinePayLimitedDialog((Context) ZeusTransformUtils.preCheckCast(fragmentActivity, Context.class, "com.byted.broadcast.lite"), 0, 2, null).setDialogInfo(params).setListener((CombinePayLimitedDialog.OnCombinePayDialogListener) ZeusTransformUtils.preCheckCast(new CombinePayLimitedDialog.OnCombinePayDialogListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showCombinePayLimitDialog$$inlined$let$lambda$1
                    @Override // com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog.OnCombinePayDialogListener
                    public void onCloseClick() {
                        CJPayConfirmFragment.ActionListener actionListener = CJPayConfirmFragment.this.getActionListener();
                        if (actionListener != null) {
                            actionListener.onCombinePayLimitDialogClick(0);
                        }
                        CJPayConfirmFragment.this.combinePayLimitedCardId = "";
                        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                        JSONObject jSONObject = new JSONObject();
                        String str = errorCode;
                        if (str == null) {
                            str = "";
                        }
                        jSONObject.put("error_code", str);
                        String str2 = errorMessage;
                        jSONObject.put("error_message", str2 != null ? str2 : "");
                        jSONObject.put("button_name", "关闭");
                        if (isPayNewCard) {
                            jSONObject.put("method", combinePayType + "_addcard");
                        } else {
                            jSONObject.put("method", combinePayType + "_quickpay");
                        }
                        companion.onEvent("wallet_cashier_combineno_pop_click", jSONObject);
                    }

                    @Override // com.android.ttcjpaysdk.base.ui.dialog.CombinePayLimitedDialog.OnCombinePayDialogListener
                    public void onConfirmClick(String str) {
                        BaseConfirmWrapper baseConfirmWrapper;
                        BaseConfirmWrapper.OnConfirmWrapperListener onConfirmWrapperListener;
                        l.d(str, "btnName");
                        CJPayConfirmFragment.ActionListener actionListener = CJPayConfirmFragment.this.getActionListener();
                        if (actionListener != null) {
                            actionListener.onCombinePayLimitDialogClick(1);
                        }
                        CJPayConfirmFragment.this.combinePayLimitedCardId = "";
                        baseConfirmWrapper = CJPayConfirmFragment.this.wrapper;
                        if (baseConfirmWrapper != null && (onConfirmWrapperListener = baseConfirmWrapper.getOnConfirmWrapperListener()) != null) {
                            onConfirmWrapperListener.onPayConfirmClick();
                        }
                        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                        JSONObject jSONObject = new JSONObject();
                        String str2 = errorCode;
                        if (str2 == null) {
                            str2 = "";
                        }
                        jSONObject.put("error_code", str2);
                        String str3 = errorMessage;
                        jSONObject.put("error_message", str3 != null ? str3 : "");
                        jSONObject.put("button_name", str);
                        if (isPayNewCard) {
                            jSONObject.put("method", combinePayType + "_addcard");
                        } else {
                            jSONObject.put("method", combinePayType + "_quickpay");
                        }
                        companion.onEvent("wallet_cashier_combineno_pop_click", jSONObject);
                    }
                }, CombinePayLimitedDialog.OnCombinePayDialogListener.class, "com.byted.broadcast.lite")).show();
                CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                JSONObject jSONObject = new JSONObject();
                if (errorCode == null) {
                    errorCode = "";
                }
                jSONObject.put("error_code", errorCode);
                if (errorMessage == null) {
                    errorMessage = "";
                }
                jSONObject.put("error_message", errorMessage);
                if (isPayNewCard) {
                    jSONObject.put("method", combinePayType + "_addcard");
                } else {
                    jSONObject.put("method", combinePayType + "_quickpay");
                }
                companion.onEvent("wallet_cashier_combineno_pop_show", jSONObject);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierCombineClick() {
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_combine_click", new JSONObject());
    }

    public final void handleCombineBalanceLimit(JSONObject params, boolean isPayNewCard, String combinePayType, String errorCode, String errorMessage) {
        String str;
        BaseConfirmWrapper baseConfirmWrapper;
        PaymentMethodInfo bytePayCardInfo;
        ArrayList<PaymentMethodInfo> arrayList;
        l.d(combinePayType, "combinePayType");
        if (params == null || (str = params.optString("bank_card_id")) == null) {
            str = "";
        }
        this.combinePayLimitedCardId = str;
        JSONObject optJSONObject = params != null ? params.optJSONObject("combine_limit_button") : null;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.combinePayLimitedCardId, CharSequence.class, "com.byted.broadcast.lite")) || (baseConfirmWrapper = this.wrapper) == null || (bytePayCardInfo = baseConfirmWrapper.getBytePayCardInfo(this.combinePayLimitedCardId)) == null) {
            return;
        }
        ShareData shareData = getShareData();
        if (shareData != null) {
            shareData.selectDetailMethodInfo = bytePayCardInfo;
        }
        this.paymentMethods.clear();
        ArrayList<PaymentMethodInfo> arrayList2 = this.paymentMethods;
        BaseConfirmWrapper baseConfirmWrapper2 = this.wrapper;
        if (baseConfirmWrapper2 == null || (arrayList = baseConfirmWrapper2.getConfirmPayList(ShareData.checkoutResponseBean)) == null) {
            arrayList = new ArrayList<>();
        }
        arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
        Iterator<PaymentMethodInfo> it = this.paymentMethods.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(it.next(), PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (l.a(paymentMethodInfo.paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                paymentMethodInfo.isChecked = true;
                paymentMethodInfo.subMethodInfo.set(0, bytePayCardInfo);
                ShareData shareData2 = getShareData();
                if (shareData2 != null) {
                    shareData2.selectPaymentMethodInfo = bytePayCardInfo;
                }
                ShareData shareData3 = getShareData();
                if (shareData3 != null) {
                    shareData3.selectDetailMethodInfo = bytePayCardInfo;
                }
            } else {
                paymentMethodInfo.isChecked = false;
            }
        }
        BaseConfirmWrapper baseConfirmWrapper3 = this.wrapper;
        if (baseConfirmWrapper3 != null) {
            ShareData shareData4 = getShareData();
            baseConfirmWrapper3.setPaymentMethodInfo(shareData4 != null ? shareData4.selectPaymentMethodInfo : null);
        }
        BaseConfirmWrapper baseConfirmWrapper4 = this.wrapper;
        if (baseConfirmWrapper4 != null) {
            baseConfirmWrapper4.setPayConfirmViewEnabled(baseConfirmWrapper4 != null ? baseConfirmWrapper4.isPayConfirmEnable((List) ZeusTransformUtils.preCheckCast(this.paymentMethods, List.class, "com.byted.broadcast.lite")) : false);
        }
        BaseConfirmWrapper baseConfirmWrapper5 = this.wrapper;
        if (baseConfirmWrapper5 != null) {
            baseConfirmWrapper5.bindData(ShareData.checkoutResponseBean);
        }
        CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
        if (cJPayConfirmAdapter != null) {
            cJPayConfirmAdapter.dataChangedNotify(this.paymentMethods);
        }
        showCombinePayLimitDialog(optJSONObject, isPayNewCard, combinePayType, errorCode, errorMessage);
    }

    private final String keepDialogTitle(Context inContext) {
        Context context = (Context) ZeusTransformUtils.wrapperContextForParams(inContext, Context.class, "com.byted.broadcast.lite");
        if (CJPayPaymentMethodUtils.INSTANCE.hasVoucher(ShareData.checkoutResponseBean)) {
            this.hasVoucherForKeepDialog = true;
            String string = context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_keep_window_title_discount, "string", "cj_pay_keep_window_title_discount"));
            l.b(string, "inContext.getString(R.st…ep_window_title_discount)");
            return string;
        }
        this.hasVoucherForKeepDialog = false;
        String string2 = context.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_keep_window_title_no_discount, "string", "cj_pay_keep_window_title_no_discount"));
        l.b(string2, "inContext.getString(R.st…window_title_no_discount)");
        return string2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletPasswordKeepPopClick(boolean buttonName, boolean hasVoucher, String activityLabel) {
        JSONObject jSONObject = new JSONObject();
        int i = 1;
        try {
            jSONObject.put("button_name", buttonName ? 1 : 0);
            if (!hasVoucher) {
                i = 0;
            }
            jSONObject.put("is_discount", i);
            jSONObject.put("activity_label", activityLabel);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_keep_pop_click", jSONObject);
    }

    private final void walletPasswordKeepPopShow(boolean hasVoucher, String activityLabel) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_discount", hasVoucher ? 1 : 0);
            jSONObject.put("activity_label", activityLabel);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_keep_pop_show", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierWxCardClick() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bank_name", CJPayDiscountUtils.INSTANCE.getWxBannerBankCard());
            jSONObject.put("bank_type", CJPayDiscountUtils.INSTANCE.getWxBannerBankType());
            String wxCardBanner = CJPayDiscountUtils.INSTANCE.getWxCardBanner();
            if (wxCardBanner == null) {
                wxCardBanner = "";
            }
            jSONObject.put("wxcard_title", wxCardBanner);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_wxcard_click", jSONObject);
    }

    private final boolean needNewKeepDialog() {
        RetainInfo retainInfo;
        RetainInfo retainInfo2;
        PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
        String str = null;
        if ((cJPayPayTypeItemInfo != null ? cJPayPayTypeItemInfo.retain_info : null) != null) {
            PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((cJPayPayTypeItemInfo2 == null || (retainInfo2 = cJPayPayTypeItemInfo2.retain_info) == null) ? null : retainInfo2.retain_msg_text, CharSequence.class, "com.byted.broadcast.lite"))) {
                PayTypeItemInfo cJPayPayTypeItemInfo3 = ShareData.getCJPayPayTypeItemInfo();
                if (cJPayPayTypeItemInfo3 != null && (retainInfo = cJPayPayTypeItemInfo3.retain_info) != null) {
                    str = retainInfo.title;
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
        }
        return false;
    }

    static /* synthetic */ void showKeepDialog$default(CJPayConfirmFragment cJPayConfirmFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        cJPayConfirmFragment.showKeepDialog(z);
    }

    private final void showKeepDialog(final boolean isNewTypeKeepDialog) {
        RetainInfo retainInfo;
        MultiPayTypeItems multiPayTypeItems;
        TradeInfo tradeInfo;
        String str;
        String str2;
        String str3;
        RetainInfo retainInfo2;
        RetainInfo retainInfo3;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        String str4 = "";
        if (context != null) {
            if (isNewTypeKeepDialog) {
                this.hasVoucherForKeepDialog = true;
                CJPayKeepDialog cJPayKeepDialog = new CJPayKeepDialog(context);
                PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
                if (cJPayPayTypeItemInfo == null || (retainInfo3 = cJPayPayTypeItemInfo.retain_info) == null || (str2 = retainInfo3.title) == null) {
                    str2 = "";
                }
                CJPayKeepDialog title = cJPayKeepDialog.setTitle(str2);
                PayTypeItemInfo cJPayPayTypeItemInfo2 = ShareData.getCJPayPayTypeItemInfo();
                if (cJPayPayTypeItemInfo2 == null || (retainInfo2 = cJPayPayTypeItemInfo2.retain_info) == null || (str3 = retainInfo2.retain_msg_text) == null) {
                    str3 = "";
                }
                Dialog dialog = (Dialog) ZeusTransformUtils.preCheckCast(title.setMsg(str3), Dialog.class, "com.byted.broadcast.lite");
                this.keepDialog = dialog;
                if (!ZeusTransformUtils.instanceOf(dialog, CJPayKeepDialog.class)) {
                    dialog = null;
                }
                CJPayKeepDialog cJPayKeepDialog2 = (CJPayKeepDialog) ZeusTransformUtils.preCheckCast(dialog, CJPayKeepDialog.class, "com.byted.broadcast.lite");
                if (cJPayKeepDialog2 != null) {
                    cJPayKeepDialog2.setActionListener((CJPayKeepDialog.KeepDialogActionListener) ZeusTransformUtils.preCheckCast(new CJPayKeepDialog.KeepDialogActionListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showKeepDialog$$inlined$let$lambda$1
                        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog.KeepDialogActionListener
                        public void onAnotherVerify() {
                        }

                        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog.KeepDialogActionListener
                        public void onClose() {
                            Dialog dialog2;
                            boolean z;
                            String activityLabel;
                            dialog2 = CJPayConfirmFragment.this.keepDialog;
                            if (dialog2 != null) {
                                dialog2.dismiss();
                            }
                            CJPayConfirmFragment.ActionListener actionListener = CJPayConfirmFragment.this.getActionListener();
                            if (actionListener != null) {
                                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                                actionListener.closeAll();
                            }
                            CJPayConfirmFragment cJPayConfirmFragment = CJPayConfirmFragment.this;
                            z = cJPayConfirmFragment.hasVoucherForKeepDialog;
                            activityLabel = CJPayConfirmFragment.this.getActivityLabel();
                            cJPayConfirmFragment.walletPasswordKeepPopClick(false, z, activityLabel);
                        }

                        @Override // com.android.ttcjpaysdk.base.ui.dialog.CJPayKeepDialog.KeepDialogActionListener
                        public void onContinue() {
                            Dialog dialog2;
                            boolean z;
                            String activityLabel;
                            dialog2 = CJPayConfirmFragment.this.keepDialog;
                            if (dialog2 != null) {
                                dialog2.dismiss();
                            }
                            CJPayConfirmFragment cJPayConfirmFragment = CJPayConfirmFragment.this;
                            z = cJPayConfirmFragment.hasVoucherForKeepDialog;
                            activityLabel = CJPayConfirmFragment.this.getActivityLabel();
                            cJPayConfirmFragment.walletPasswordKeepPopClick(true, z, activityLabel);
                        }
                    }, CJPayKeepDialog.KeepDialogActionListener.class, "com.byted.broadcast.lite"));
                }
            } else {
                this.keepDialog = (Dialog) ZeusTransformUtils.preCheckCast(new CJPayCommonDialog.DialogBuilder(context, ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer")).setLeftText(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_keep_window_cancel, "string", "cj_pay_keep_window_cancel"))).setTitle(keepDialogTitle(context)).setRightText(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_keep_window_keep, "string", "cj_pay_keep_window_keep"))).setLeftColor(ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_161823_opacity_50, "color", "cj_pay_color_gray_161823_opacity_50"))).setRightIsBold(true).setLeftListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showKeepDialog$$inlined$let$lambda$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Dialog dialog2;
                        boolean z;
                        dialog2 = CJPayConfirmFragment.this.keepDialog;
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                        CJPayConfirmFragment.ActionListener actionListener = CJPayConfirmFragment.this.getActionListener();
                        if (actionListener != null) {
                            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                            actionListener.closeAll();
                        }
                        CJPayConfirmFragment cJPayConfirmFragment = CJPayConfirmFragment.this;
                        z = cJPayConfirmFragment.hasVoucherForKeepDialog;
                        cJPayConfirmFragment.walletPasswordKeepPopClick(false, z, "");
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite")).setRightListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment$showKeepDialog$$inlined$let$lambda$3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Dialog dialog2;
                        boolean z;
                        dialog2 = CJPayConfirmFragment.this.keepDialog;
                        if (dialog2 != null) {
                            dialog2.dismiss();
                        }
                        CJPayConfirmFragment cJPayConfirmFragment = CJPayConfirmFragment.this;
                        z = cJPayConfirmFragment.hasVoucherForKeepDialog;
                        cJPayConfirmFragment.walletPasswordKeepPopClick(true, z, "");
                    }
                }, View.OnClickListener.class, "com.byted.broadcast.lite")).build(), Dialog.class, "com.byted.broadcast.lite");
            }
        }
        Dialog dialog2 = this.keepDialog;
        if (dialog2 == null || dialog2 == null || dialog2.isShowing()) {
            return;
        }
        Dialog dialog3 = this.keepDialog;
        if (dialog3 != null) {
            dialog3.show();
        }
        PayTypeItemInfo cJPayPayTypeItemInfo3 = ShareData.getCJPayPayTypeItemInfo();
        if (cJPayPayTypeItemInfo3 != null && (retainInfo = cJPayPayTypeItemInfo3.retain_info) != null) {
            RetainInfo retainInfo4 = isNewTypeKeepDialog ? retainInfo : null;
            if (retainInfo4 != null) {
                retainInfo4.retain_type = CJPayRetainUtils.INSTANCE.getRetainType(1);
                CJPayConfirmPresenter cJPayConfirmPresenter = (CJPayConfirmPresenter) ZeusTransformUtils.preCheckCast(getPresenter(), CJPayConfirmPresenter.class, "com.byted.broadcast.lite");
                if (cJPayConfirmPresenter != null) {
                    cJPayConfirmPresenter.eventUpload(CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(retainInfo4, CJPayObject.class, "com.byted.broadcast.lite")));
                }
                CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
                if (counterResponseBean != null && (multiPayTypeItems = counterResponseBean.data) != null && (tradeInfo = multiPayTypeItems.trade_info) != null && (str = tradeInfo.trade_no) != null) {
                    str4 = str;
                }
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, "com.byted.broadcast.lite"))) {
                    CJPayRetainUtils.INSTANCE.saveRetainInfoToSp(CJPayEncryptUtil.md5Encrypt(str4), (String) ZeusTransformUtils.preCheckCast(CJPayRetainUtils.INSTANCE.getRetainFromList().get(0), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(CJPayRetainUtils.INSTANCE.getRetainTypeList().get(1), String.class, "com.byted.broadcast.lite"));
                }
            }
        }
        walletPasswordKeepPopShow(this.hasVoucherForKeepDialog, getActivityLabel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearCreditPayVoucherChoose(PaymentMethodInfo info) {
        Object obj;
        ArrayList<PaymentMethodInfo> arrayList;
        Object obj2;
        CreditPayMethods creditPayMethods;
        Object obj3;
        PayTypeData payTypeData;
        ArrayList<CreditPayMethods> arrayList2;
        ArrayList<PaymentMethodInfo> arrayList3;
        PaymentMethodInfo paymentMethodInfo;
        PayTypeData payTypeData2;
        ArrayList<CreditPayMethods> arrayList4;
        Object obj4;
        ArrayList<PaymentMethodInfo> arrayList5;
        PaymentMethodInfo paymentMethodInfo2;
        PayTypeData payTypeData3;
        ArrayList<CreditPayMethods> arrayList6;
        Object obj5;
        Object obj6;
        ArrayList<PaymentMethodInfo> arrayList7;
        Object obj7;
        Object obj8;
        PayTypeData payTypeData4;
        ArrayList<CreditPayMethods> arrayList8;
        ArrayList<PaymentMethodInfo> arrayList9;
        PaymentMethodInfo paymentMethodInfo3;
        PayTypeData payTypeData5;
        ArrayList<CreditPayMethods> arrayList10;
        Object obj9;
        if (info == null) {
            return;
        }
        int i = 0;
        Object obj10 = null;
        if (!l.a(info.paymentType, "creditpay")) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj6 = null;
                    break;
                } else {
                    obj6 = it.next();
                    if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj6, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                        break;
                    }
                }
            }
            PaymentMethodInfo paymentMethodInfo4 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj6, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo4 == null || (arrayList7 = paymentMethodInfo4.subMethodInfo) == null || !(!((Collection) ZeusTransformUtils.preCheckCast(arrayList7, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
                return;
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj7 = null;
                    break;
                } else {
                    obj7 = it2.next();
                    if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj7, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                        break;
                    }
                }
            }
            PaymentMethodInfo paymentMethodInfo5 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj7, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo5 != null && (arrayList9 = paymentMethodInfo5.subMethodInfo) != null && (paymentMethodInfo3 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(arrayList9.get(0), PaymentMethodInfo.class, "com.byted.broadcast.lite")) != null && (payTypeData5 = paymentMethodInfo3.pay_type_data) != null && (arrayList10 = payTypeData5.credit_pay_methods) != null) {
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList10, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj9 = null;
                        break;
                    } else {
                        obj9 = it3.next();
                        if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(obj9, CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                            break;
                        }
                    }
                }
                CreditPayMethods creditPayMethods2 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(obj9, CreditPayMethods.class, "com.byted.broadcast.lite");
                if (creditPayMethods2 != null) {
                    creditPayMethods2.choose = false;
                }
            }
            CJPayConfirmAdapter cJPayConfirmAdapter = this.adapter;
            if (cJPayConfirmAdapter != null) {
                cJPayConfirmAdapter.dataChangedNotify(this.paymentMethods);
            }
            ArrayList<SubPayTypeInfo> arrayList11 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList11, "getCJPayPayTypeItemInfo(…fo.sub_pay_type_info_list");
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList11, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj8 = null;
                    break;
                } else {
                    obj8 = it4.next();
                    if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj8, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                        break;
                    }
                }
            }
            SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj8, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if (subPayTypeInfo == null || (payTypeData4 = subPayTypeInfo.pay_type_data) == null || (arrayList8 = payTypeData4.credit_pay_methods) == null) {
                return;
            }
            Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList8, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next = it5.next();
                if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(next, CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                    obj10 = next;
                    break;
                }
            }
            CreditPayMethods creditPayMethods3 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(obj10, CreditPayMethods.class, "com.byted.broadcast.lite");
            if (creditPayMethods3 != null) {
                creditPayMethods3.choose = false;
                return;
            }
            return;
        }
        Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it6.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it6.next();
                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    break;
                }
            }
        }
        PaymentMethodInfo paymentMethodInfo6 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj, PaymentMethodInfo.class, "com.byted.broadcast.lite");
        if (paymentMethodInfo6 == null || (arrayList = paymentMethodInfo6.subMethodInfo) == null || !(!((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            return;
        }
        Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it7.hasNext()) {
                obj2 = null;
                break;
            } else {
                obj2 = it7.next();
                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj2, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                    break;
                }
            }
        }
        PaymentMethodInfo paymentMethodInfo7 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj2, PaymentMethodInfo.class, "com.byted.broadcast.lite");
        if (paymentMethodInfo7 == null || (arrayList5 = paymentMethodInfo7.subMethodInfo) == null || (paymentMethodInfo2 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(arrayList5.get(0), PaymentMethodInfo.class, "com.byted.broadcast.lite")) == null || (payTypeData3 = paymentMethodInfo2.pay_type_data) == null || (arrayList6 = payTypeData3.credit_pay_methods) == null) {
            creditPayMethods = null;
        } else {
            Iterator it8 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList6, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it8.hasNext()) {
                    obj5 = null;
                    break;
                } else {
                    obj5 = it8.next();
                    if (((CreditPayMethods) ZeusTransformUtils.preCheckCast(obj5, CreditPayMethods.class, "com.byted.broadcast.lite")).choose) {
                        break;
                    }
                }
            }
            creditPayMethods = (CreditPayMethods) ZeusTransformUtils.preCheckCast(obj5, CreditPayMethods.class, "com.byted.broadcast.lite");
        }
        if (creditPayMethods == null) {
            Iterator it9 = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it9.hasNext()) {
                    obj3 = null;
                    break;
                } else {
                    obj3 = it9.next();
                    if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj3, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                        break;
                    }
                }
            }
            PaymentMethodInfo paymentMethodInfo8 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj3, PaymentMethodInfo.class, "com.byted.broadcast.lite");
            if (paymentMethodInfo8 != null && (arrayList3 = paymentMethodInfo8.subMethodInfo) != null && (paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(arrayList3.get(0), PaymentMethodInfo.class, "com.byted.broadcast.lite")) != null && (payTypeData2 = paymentMethodInfo.pay_type_data) != null && (arrayList4 = payTypeData2.credit_pay_methods) != null) {
                Iterator it10 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList4, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it10.hasNext()) {
                    int i2 = i + 1;
                    CreditPayMethods creditPayMethods4 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(it10.next(), CreditPayMethods.class, "com.byted.broadcast.lite");
                    creditPayMethods4.choose = l.a(creditPayMethods4.installment, "1");
                    if (l.a(creditPayMethods4.installment, "1")) {
                        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                        Iterator it11 = ((Iterable) ZeusTransformUtils.preCheckCast(this.paymentMethods, Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                obj4 = null;
                                break;
                            } else {
                                obj4 = it11.next();
                                if (l.a(((PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj4, PaymentMethodInfo.class, "com.byted.broadcast.lite")).paymentType, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY)) {
                                    break;
                                }
                            }
                        }
                        PaymentMethodInfo paymentMethodInfo9 = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(obj4, PaymentMethodInfo.class, "com.byted.broadcast.lite");
                        ArrayList<PaymentMethodInfo> arrayList12 = paymentMethodInfo9 != null ? paymentMethodInfo9.subMethodInfo : null;
                        if (arrayList12 == null) {
                            l.a();
                        }
                        ShareData.setCreditPayVoucherScrollPos(ShareData.getChooseCreditPayVoucherScrollPos(context, i, arrayList12.size()));
                    }
                    i = i2;
                }
            }
            CJPayConfirmAdapter cJPayConfirmAdapter2 = this.adapter;
            if (cJPayConfirmAdapter2 != null) {
                cJPayConfirmAdapter2.dataChangedNotify(this.paymentMethods);
            }
            ArrayList<SubPayTypeInfo> arrayList13 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList13, "getCJPayPayTypeItemInfo(…fo.sub_pay_type_info_list");
            Iterator it12 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList13, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it12.hasNext()) {
                    break;
                }
                Object next2 = it12.next();
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(next2, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                    obj10 = next2;
                    break;
                }
            }
            SubPayTypeInfo subPayTypeInfo2 = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj10, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if (subPayTypeInfo2 == null || (payTypeData = subPayTypeInfo2.pay_type_data) == null || (arrayList2 = payTypeData.credit_pay_methods) == null) {
                return;
            }
            Iterator it13 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it13.hasNext()) {
                CreditPayMethods creditPayMethods5 = (CreditPayMethods) ZeusTransformUtils.preCheckCast(it13.next(), CreditPayMethods.class, "com.byted.broadcast.lite");
                creditPayMethods5.choose = l.a(creditPayMethods5.installment, "1");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getActivityLabel() {
        RetainInfo retainInfo;
        PayTypeItemInfo cJPayPayTypeItemInfo = ShareData.getCJPayPayTypeItemInfo();
        if (cJPayPayTypeItemInfo == null || (retainInfo = cJPayPayTypeItemInfo.retain_info) == null) {
            return "";
        }
        String str = retainInfo.retain_msg_text;
        int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), '$', 0, false, 6, (Object) null);
        int b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), '$', 0, false, 6, (Object) null);
        if (a2 == -1 || a2 >= b2) {
            return "";
        }
        int i = a2 + 1;
        if (str == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str.substring(i, b2);
        l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    public final void setTitle(String text) {
        l.d(text, "text");
        BaseConfirmWrapper baseConfirmWrapper = this.wrapper;
        if (baseConfirmWrapper != null) {
            baseConfirmWrapper.setTitle(text);
        }
    }

    private final void setOuterPayTitle() {
        String str = ShareData.fromAppName;
        MerchantInfo merchantInfo = ShareData.getCJPayPayTypeItemInfo().merchant_info;
        String str2 = ShareData.dyOuterType == CJOuterPayManager.OuterType.TYPE_THIRD_APP ? merchantInfo.merchant_short_to_customer : merchantInfo.merchant_name;
        String stringRes = getStringRes((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.cj_pay_counter_merchant, "string", "cj_pay_counter_merchant"));
        l.b(str, CJOuterPayManager.KEY_APP_NAME);
        boolean z = true;
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            l.b(str2, "merchantName");
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                z = false;
            }
        }
        if (((CJPayConfirmFragment) ZeusTransformUtils.preCheckCast(z ? this : null, CJPayConfirmFragment.class, "com.byted.broadcast.lite")) != null) {
            setTitle(str + str2 + stringRes);
        }
    }
}
