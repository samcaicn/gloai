package com.android.ttcjpaysdk.integrated.counter.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.CJPayPageLoadTrace;
import com.android.ttcjpaysdk.base.TTCJPayBaseUtils;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.CJPayActivityManager;
import com.android.ttcjpaysdk.base.framework.event.CJOuterPayFinishedEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayBindCardPayEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAfterGetFaceDataEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFastPayOpenSuccessEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishAllSingleFragmentActivityEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivateEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayForgetPasswordCardEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayOpenAccountByIncomeFinishedEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayTradeCreateResultEvent;
import com.android.ttcjpaysdk.base.framework.event.UnionLoginFinishEvent;
import com.android.ttcjpaysdk.base.framework.event.UnionPayBindCardCloseEvent;
import com.android.ttcjpaysdk.base.framework.manager.CJPayFragmentManager;
import com.android.ttcjpaysdk.base.json.CJPayJsonParser;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayBindCardService;
import com.android.ttcjpaysdk.base.service.ICJPayCombineCallback;
import com.android.ttcjpaysdk.base.service.ICJPayCombineService;
import com.android.ttcjpaysdk.base.service.ICJPayCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedQrCodeService;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedQrCodeServiceCallback;
import com.android.ttcjpaysdk.base.service.ICJPayNewCardCallback;
import com.android.ttcjpaysdk.base.service.ICJPayServiceCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyCardSignCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyFingerprintCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyOneStepPaymentCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyResultCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayVerifyService;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.ui.data.CJPayButtonInfo;
import com.android.ttcjpaysdk.base.ui.data.CJPayKeepDialogInfo;
import com.android.ttcjpaysdk.base.ui.data.CJPayPayInfo;
import com.android.ttcjpaysdk.base.ui.data.IconTips;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayTipsDialog;
import com.android.ttcjpaysdk.base.ui.widget.CJPayTextLoadingView;
import com.android.ttcjpaysdk.base.utils.CJPayActivityUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.CJPayUIStyleUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelData;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelInfo;
import com.android.ttcjpaysdk.integrated.counter.data.ChannelResult;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.CounterTradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.MerchantInfo;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.android.ttcjpaysdk.integrated.counter.data.PaymentMethodInfo;
import com.android.ttcjpaysdk.integrated.counter.data.QuickPay;
import com.android.ttcjpaysdk.integrated.counter.data.RiskInfo;
import com.android.ttcjpaysdk.integrated.counter.data.SubPayTypeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.TradeConfirmResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.TradeInfo;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment;
import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayMethodFragment;
import com.android.ttcjpaysdk.integrated.counter.manager.CJPayCountdownManager;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayCounterPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayErrorDialogUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayPaymentMethodUtils;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil;
import com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.collections.ak;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.n;
import org.json.JSONObject;

/* compiled from: CJPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ç\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0007\u000f\u00122Z]ek\u0018\u0000 ì\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002ì\u0001B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010t\u001a\u00020uH\u0016J\b\u0010v\u001a\u00020uH\u0014J\b\u0010w\u001a\u00020uH\u0016J\b\u0010x\u001a\u00020uH\u0003J\u0010\u0010y\u001a\u00020u2\u0006\u0010z\u001a\u00020{H\u0002J\u0018\u0010|\u001a\u00020u2\u0006\u0010}\u001a\u00020,2\u0006\u0010~\u001a\u00020,H\u0002J\b\u0010\u007f\u001a\u00020uH\u0002J\t\u0010\u0080\u0001\u001a\u00020uH\u0016J\t\u0010\u0081\u0001\u001a\u00020uH\u0002J\t\u0010\u0082\u0001\u001a\u00020uH\u0002J\t\u0010\u0083\u0001\u001a\u00020{H\u0016J\f\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0014J\u0014\u0010\u0086\u0001\u001a\u00020u2\t\b\u0002\u0010\u0087\u0001\u001a\u00020:H\u0002J\t\u0010\u0088\u0001\u001a\u00020uH\u0002J\t\u0010\u0089\u0001\u001a\u00020uH\u0002J\t\u0010\u008a\u0001\u001a\u00020uH\u0002J\t\u0010\u008b\u0001\u001a\u00020:H\u0016J\t\u0010\u008c\u0001\u001a\u00020:H\u0002J\t\u0010\u008d\u0001\u001a\u00020:H\u0002J\t\u0010\u008e\u0001\u001a\u00020:H\u0002J\t\u0010\u008f\u0001\u001a\u00020:H\u0002J\t\u0010\u0090\u0001\u001a\u00020:H\u0002J\t\u0010\u0091\u0001\u001a\u00020:H\u0002J\t\u0010\u0092\u0001\u001a\u00020:H\u0002J\t\u0010\u0093\u0001\u001a\u00020:H\u0002J\t\u0010\u0094\u0001\u001a\u00020uH\u0002J\t\u0010\u0095\u0001\u001a\u00020uH\u0002J\t\u0010\u0096\u0001\u001a\u00020uH\u0002J\u001f\u0010\u0097\u0001\u001a\u00020u2\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010,2\t\u0010\u0099\u0001\u001a\u0004\u0018\u00010,H\u0002J\"\u0010\u009a\u0001\u001a\u0015\u0012\u000e\u0012\f\u0012\u0007\b\u0001\u0012\u00030\u009d\u00010\u009c\u0001\u0018\u00010\u009b\u0001H\u0016¢\u0006\u0003\u0010\u009e\u0001J\t\u0010\u009f\u0001\u001a\u00020uH\u0016J\u0015\u0010 \u0001\u001a\u00020u2\n\u0010¡\u0001\u001a\u0005\u0018\u00010¢\u0001H\u0014J\t\u0010£\u0001\u001a\u00020uH\u0014J\u0013\u0010¤\u0001\u001a\u00020u2\b\u0010¥\u0001\u001a\u00030\u009d\u0001H\u0016J\u001e\u0010¦\u0001\u001a\u00020:2\u0007\u0010§\u0001\u001a\u00020{2\n\u0010¥\u0001\u001a\u0005\u0018\u00010¨\u0001H\u0016J\u0015\u0010©\u0001\u001a\u00020u2\n\u0010ª\u0001\u001a\u0005\u0018\u00010«\u0001H\u0014J\u0014\u0010¬\u0001\u001a\u00020u2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010,H\u0016J\u0012\u0010®\u0001\u001a\u00020u2\u0007\u0010¯\u0001\u001a\u00020{H\u0002J\t\u0010°\u0001\u001a\u00020uH\u0014J\t\u0010±\u0001\u001a\u00020uH\u0014J-\u0010²\u0001\u001a\u00020u2\u0007\u0010³\u0001\u001a\u00020,2\u0007\u0010´\u0001\u001a\u00020,2\u0007\u0010µ\u0001\u001a\u00020,2\u0007\u0010¶\u0001\u001a\u00020,H\u0002J\u0014\u0010·\u0001\u001a\u00020u2\t\u0010¸\u0001\u001a\u0004\u0018\u00010,H\u0002J\t\u0010¹\u0001\u001a\u00020uH\u0002J\t\u0010º\u0001\u001a\u00020uH\u0002J\u0013\u0010»\u0001\u001a\u00020u2\n\u0010¼\u0001\u001a\u0005\u0018\u00010½\u0001J\u0010\u0010¾\u0001\u001a\u00020u2\u0007\u0010¿\u0001\u001a\u00020:J\u0012\u0010À\u0001\u001a\u00020u2\t\u0010Á\u0001\u001a\u0004\u0018\u00010,J\u001b\u0010Â\u0001\u001a\u00020:2\u0006\u0010}\u001a\u00020,2\n\u0010Ã\u0001\u001a\u0005\u0018\u00010Ä\u0001J\u0012\u0010Å\u0001\u001a\u00020u2\t\u0010Æ\u0001\u001a\u0004\u0018\u00010<J\t\u0010Ç\u0001\u001a\u00020uH\u0002J\t\u0010È\u0001\u001a\u00020uH\u0002J\t\u0010É\u0001\u001a\u00020uH\u0002J\u0007\u0010Ê\u0001\u001a\u00020uJ*\u0010Ë\u0001\u001a\u00020u2\u0007\u0010\u00ad\u0001\u001a\u00020,2\t\u0010Ì\u0001\u001a\u0004\u0018\u00010,2\u000b\b\u0002\u0010Í\u0001\u001a\u0004\u0018\u00010\u0018H\u0002J\t\u0010Î\u0001\u001a\u00020uH\u0002J%\u0010Ï\u0001\u001a\u00020u2\b\u0010Ð\u0001\u001a\u00030Ñ\u00012\b\u0010Ò\u0001\u001a\u00030Ó\u00012\b\u0010Ô\u0001\u001a\u00030Õ\u0001J\u0007\u0010Ö\u0001\u001a\u00020uJ\u0007\u0010×\u0001\u001a\u00020uJ\u0007\u0010Ø\u0001\u001a\u00020uJ\u0013\u0010Ù\u0001\u001a\u00020u2\b\u0010Ú\u0001\u001a\u00030Û\u0001H\u0002J\t\u0010Ü\u0001\u001a\u00020uH\u0002J\u0012\u0010Ý\u0001\u001a\u00020u2\t\b\u0002\u0010\u0087\u0001\u001a\u00020:J\u0007\u0010Þ\u0001\u001a\u00020uJ\t\u0010ß\u0001\u001a\u00020uH\u0002J\t\u0010à\u0001\u001a\u00020uH\u0002J\t\u0010á\u0001\u001a\u00020uH\u0002J&\u0010â\u0001\u001a\u00020u2\u0007\u0010Í\u0001\u001a\u00020,2\u0007\u0010ã\u0001\u001a\u00020:2\t\b\u0002\u0010\u0087\u0001\u001a\u00020:H\u0002J\u001d\u0010ä\u0001\u001a\u00020u2\t\u0010å\u0001\u001a\u0004\u0018\u00010,2\u0007\u0010\u0087\u0001\u001a\u00020:H\u0016J\u001e\u0010æ\u0001\u001a\u00020u2\n\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ç\u00012\u0007\u0010\u0087\u0001\u001a\u00020:H\u0016J\u0011\u0010è\u0001\u001a\u00020u2\u0006\u0010~\u001a\u00020,H\u0002J\u0011\u0010é\u0001\u001a\u00020u2\u0006\u0010}\u001a\u00020,H\u0002J\u001a\u0010ê\u0001\u001a\u00020u2\u0006\u0010~\u001a\u00020,2\u0007\u0010¿\u0001\u001a\u00020:H\u0002J\u0012\u0010ë\u0001\u001a\u00020u2\u0007\u0010¿\u0001\u001a\u00020:H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u001b\u0010\u0014\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0015\u0010\u000bR\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b$\u0010%R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0004\n\u0002\u00103R\u001d\u00104\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\r\u001a\u0004\b5\u0010\u000bR\u000e\u00107\u001a\u000208X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010=\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010.\"\u0004\b?\u00100R\u000e\u0010@\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010D\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u000e\u0010H\u001a\u00020IX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010J\u001a\u0004\u0018\u00010KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010P\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010T\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\r\u001a\u0004\bV\u0010WR\u0010\u0010Y\u001a\u00020ZX\u0082\u0004¢\u0006\u0004\n\u0002\u0010[R\u0010\u0010\\\u001a\u00020]X\u0082\u0004¢\u0006\u0004\n\u0002\u0010^R\u001d\u0010_\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\r\u001a\u0004\b`\u0010\u000bR\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010d\u001a\u00020eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010fR\u001d\u0010g\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010\r\u001a\u0004\bh\u0010\u000bR\u0010\u0010j\u001a\u00020kX\u0082\u0004¢\u0006\u0004\n\u0002\u0010lR\u000e\u0010m\u001a\u00020nX\u0082.¢\u0006\u0002\n\u0000R.\u0010o\u001a\"\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u00010pj\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,\u0018\u0001`qX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010r\u001a\u0004\u0018\u00010sX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006í\u0001"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity;", "Lcom/android/ttcjpaysdk/base/mvp/base/MvpBaseActivity;", "Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayCounterPresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJPayCreateView;", "Lcom/android/ttcjpaysdk/base/service/ICJPayServiceCallBack;", "()V", "activityRootView", "Landroid/view/View;", "amountUpgradeGuideFragment", "Landroidx/fragment/app/Fragment;", "getAmountUpgradeGuideFragment", "()Landroid/support/v4/app/Fragment;", "amountUpgradeGuideFragment$delegate", "Lkotlin/Lazy;", "cardSignCallBack", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$cardSignCallBack$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$cardSignCallBack$1;", "combineCallback", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$combineCallback$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$combineCallback$1;", "combinePayFragment", "getCombinePayFragment", "combinePayFragment$delegate", "combinePayLimitedParams", "Lorg/json/JSONObject;", "combineService", "Lcom/android/ttcjpaysdk/base/service/ICJPayCombineService;", "completeActionListener", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment$ActionListener;", "completeFragment", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment;", "getCompleteFragment", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment;", "completeFragment$delegate", "confirmFragment", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment;", "getConfirmFragment", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment;", "confirmFragment$delegate", "countdownManager", "Lcom/android/ttcjpaysdk/integrated/counter/manager/CJPayCountdownManager;", "counterService", "Lcom/android/ttcjpaysdk/base/service/ICJPayCounterService;", "creditPayActivateFailDesc", "", "getCreditPayActivateFailDesc", "()Ljava/lang/String;", "setCreditPayActivateFailDesc", "(Ljava/lang/String;)V", "fingerCallBack", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$fingerCallBack$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$fingerCallBack$1;", "fingerprintGuideFragment", "getFingerprintGuideFragment", "fingerprintGuideFragment$delegate", "fragmentManager", "Lcom/android/ttcjpaysdk/base/framework/manager/CJPayFragmentManager;", "hasIncomePayTransToBalance", "", "incomePayFailDialogContent", "Lcom/android/ttcjpaysdk/base/ui/data/IconTips;", "incomePayFailTipsInMethod", "getIncomePayFailTipsInMethod", "setIncomePayFailTipsInMethod", "incomePayNotAvailableTips", "isBackButtonPressed", "isBalanceLimitStatus", "isIncomePayFailStatus", "isShowIncomePayFailTips", "()Z", "setShowIncomePayFailTips", "(Z)V", "loadingView", "Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTextLoadingView;", "mDyOuterType", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager$OuterType;", "mExitOuterPayDialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "mFromDyOuter", "mHasShowRiskDialog", "mInvokeFrom", "mOuterPayRiskDialog", "mScreenOrientationUtil", "Lcom/android/ttcjpaysdk/integrated/counter/utils/CJPayScreenOrientationUtil;", "methodFragment", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment;", "getMethodFragment", "()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment;", "methodFragment$delegate", "oneStepPaymentCallBack", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$oneStepPaymentCallBack$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$oneStepPaymentCallBack$1;", "paramsCallBack", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$paramsCallBack$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$paramsCallBack$1;", "passwordFreeGuideFragment", "getPasswordFreeGuideFragment", "passwordFreeGuideFragment$delegate", "qrCodeService", "Lcom/android/ttcjpaysdk/base/service/ICJPayIntegratedQrCodeService;", "qrCodeServiceCallback", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$qrCodeServiceCallback$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$qrCodeServiceCallback$1;", "quickPayCompleteFragment", "getQuickPayCompleteFragment", "quickPayCompleteFragment$delegate", "resultCallBack", "com/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$resultCallBack$1", "Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$resultCallBack$1;", "shareData", "Lcom/android/ttcjpaysdk/integrated/counter/beans/ShareData;", "shareParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "verifyService", "Lcom/android/ttcjpaysdk/base/service/ICJPayVerifyService;", "adjustViews", "", "beforeSetContentView", "bindViews", "closeAll", "delayBackPressed", "remainTime", "", "dismissDialogAndLogClickEvent", "activityInfo", "buttonName", "executePayment", "finish", "finishOtherCounterActivity", "getIntentData", "getLayoutId", "getModel", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "gotoBindCardForNative", "isCombinePay", "handleCombinePayErrorResult", "initStatusBar", "initVerifyComponents", "isActivityPortrait", "isBackPressed", "isCombineFragment", "isCompleteFragment", "isConfirmFragment", "isFingerprintGuideFragment", "isMethodFragment", "isPasswordFreeGuideFragment", "isQrCodeFragment", "logActivityOnCreate", "logActivityOnNewIntent", "logActivitySendTradeCreate", "logCashierImpFailed", "errorCode", "errorMsg", "observerableEvents", "", "Ljava/lang/Class;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "()[Ljava/lang/Class;", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onEvent", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "keyCode", "Landroid/view/KeyEvent;", "onNewIntent", "intent", "Landroid/content/Intent;", "onResult", "result", "onScreenOrientationSet", "orientation", "onStart", "onStop", "processCreditPayActivate", "code", "amountStr", "successDesc", "activateFailDesc", "setInsufficientCardId", "cardId", "setScreenOrientation", "setVerifyPayMethod", "showErrorDialog", "info", "Lcom/android/ttcjpaysdk/base/ui/data/CJPayButtonInfo;", "showExitDialog", "hasVouchers", "showMethodFragmentForInsufficient", "insufficientTipStr", "showOuterPayRiskInfoDialog", "rightClickListener", "Landroid/view/View$OnClickListener;", "showTipsDailog", "tips", "startVerifyFingerprint", "startVerifyForCardSign", "startVerifyForOnestepPayment", "startVerifyForPwd", "switchBindCardPay", "checkList", "params", "toAmountUpgradeGuide", "toCombinePay", "source", "Lcom/android/ttcjpaysdk/base/service/ICJPayCombineService$CombinePaySource;", "errorType", "Lcom/android/ttcjpaysdk/base/service/ICJPayCombineService$CombinePayErrorType;", "combinePayType", "Lcom/android/ttcjpaysdk/base/service/ICJPayCombineService$CombineType;", "toComplete", "toConfirm", "toConfirmAgain", "toFastPayGuideMore", "data", "Ljava/io/Serializable;", "toFingerprintGuide", "toFrontBindCard", "toMethod", "toPasswordFreeGuide", "toQrCode", "toQuickPayConfirm", "tradeCreate", "updateDataAndView", "tradeCreateFailure", "message", "tradeCreateSuccess", "Lcom/android/ttcjpaysdk/integrated/counter/data/CounterResponseBean;", "uploadKeepPopClickLog", "uploadRiskControlPopImpClick", "walletCashierMethodKeepPopClick", "walletCashierMethodKeepPopShow", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayCounterActivity extends MvpBaseActivity<CJPayCounterPresenter> implements ICJPayServiceCallBack, CJPayCounterContract.CJPayCreateView {
    private HashMap _$_findViewCache;
    private View activityRootView;
    private JSONObject combinePayLimitedParams;
    private ICJPayCombineService combineService;
    private CJPayCountdownManager countdownManager;
    private ICJPayCounterService counterService;
    private CJPayFragmentManager fragmentManager;
    private boolean hasIncomePayTransToBalance;
    private IconTips incomePayFailDialogContent;
    private boolean isBackButtonPressed;
    private boolean isBalanceLimitStatus;
    private boolean isIncomePayFailStatus;
    private boolean isShowIncomePayFailTips;
    private CJPayTextLoadingView loadingView;
    private CJOuterPayManager.OuterType mDyOuterType;
    private CJPayCommonDialog mExitOuterPayDialog;
    private boolean mFromDyOuter;
    private boolean mHasShowRiskDialog;
    private String mInvokeFrom;
    private CJPayCommonDialog mOuterPayRiskDialog;
    private ICJPayIntegratedQrCodeService qrCodeService;
    private ShareData shareData;
    private HashMap<String, String> shareParams;
    private ICJPayVerifyService verifyService;
    static final /* synthetic */ h[] $$delegatedProperties = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "confirmFragment", "getConfirmFragment()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayConfirmFragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "methodFragment", "getMethodFragment()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayMethodFragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "completeFragment", "getCompleteFragment()Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "combinePayFragment", "getCombinePayFragment()Landroid/support/v4/app/Fragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "quickPayCompleteFragment", "getQuickPayCompleteFragment()Landroid/support/v4/app/Fragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "fingerprintGuideFragment", "getFingerprintGuideFragment()Landroid/support/v4/app/Fragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "passwordFreeGuideFragment", "getPasswordFreeGuideFragment()Landroid/support/v4/app/Fragment;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(CJPayCounterActivity.class), "amountUpgradeGuideFragment", "getAmountUpgradeGuideFragment()Landroid/support/v4/app/Fragment;")), h.class, "com.byted.broadcast.lite")};

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = TAG;
    private static final String TAG = TAG;
    private CJPayScreenOrientationUtil mScreenOrientationUtil = CJPayScreenOrientationUtil.INSTANCE.getInstance();
    private String incomePayNotAvailableTips = "";
    private String incomePayFailTipsInMethod = "";
    private String creditPayActivateFailDesc = "";
    private final g confirmFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$confirmFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final g methodFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$methodFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final g completeFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$completeFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final CJPayCounterActivity$combineCallback$1 combineCallback = new ICJPayCombineCallback(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$combineCallback$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void setCheckoutResponseBean(JSONObject jsonObject) {
            ICJPayCounterService iCJPayCounterService;
            CJPayHostInfo createBDHostInfo = CJPayCommonParamsBuildUtils.INSTANCE.createBDHostInfo();
            iCJPayCounterService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
            if (iCJPayCounterService != null) {
                iCJPayCounterService.setCheckoutResponseBean(jsonObject, CJPayHostInfo.INSTANCE.toJson(createBDHostInfo));
            }
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void startVerifyForCardSign() {
            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).startVerifyForCardSign();
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void startPayWithoutPwd() {
            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).startVerifyForOnestepPayment();
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public Boolean isLocalEnableFingerprint() {
            ICJPayVerifyService iCJPayVerifyService;
            iCJPayVerifyService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).verifyService;
            if (iCJPayVerifyService != null) {
                return Boolean.valueOf(iCJPayVerifyService.isLocalEnableFingerprint((Context) ZeusTransformUtils.preCheckCast(this.this$0, Context.class, "com.byted.broadcast.lite"), CJPayPaymentMethodUtils.INSTANCE.getUserInfo(ShareData.checkoutResponseBean).uid, true));
            }
            return null;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void startVerifyFingerprint() {
            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).startVerifyFingerprint();
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void startVerifyForPwd() {
            this.this$0.startVerifyForPwd();
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void gotoBindCard() {
            this.this$0.toFrontBindCard(true);
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayCombineCallback
        public void gotoMethodFragment() {
            this.this$0.toMethod();
        }
    };
    private final g combinePayFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$combinePayFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private CJPayCompleteFragment.ActionListener completeActionListener = (CJPayCompleteFragment.ActionListener) ZeusTransformUtils.preCheckCast(new CJPayCompleteFragment.ActionListener(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$completeActionListener$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment.ActionListener
        public void toErrorDialog(CJPayButtonInfo info) {
            l.d(info, "info");
            this.this$0.showErrorDialog(info);
        }

        @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment.ActionListener
        public void backToConfirmFragment() {
            this.this$0.toConfirm();
        }

        @Override // com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment.ActionListener
        public String getCheckList() {
            ICJPayVerifyService iCJPayVerifyService;
            String checkList;
            iCJPayVerifyService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).verifyService;
            return (iCJPayVerifyService == null || (checkList = iCJPayVerifyService.getCheckList()) == null) ? "" : checkList;
        }
    }, CJPayCompleteFragment.ActionListener.class, "com.byted.broadcast.lite");
    private final g quickPayCompleteFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$quickPayCompleteFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final g fingerprintGuideFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$fingerprintGuideFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final g passwordFreeGuideFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$passwordFreeGuideFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final g amountUpgradeGuideFragment$delegate = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$amountUpgradeGuideFragment$2(this), Function0.class, "com.byted.broadcast.lite"));
    private final CJPayCounterActivity$qrCodeServiceCallback$1 qrCodeServiceCallback = new ICJPayIntegratedQrCodeServiceCallback(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$qrCodeServiceCallback$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedQrCodeServiceCallback
        public void gotoCompleteFragment() {
            this.this$0.toComplete();
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayIntegratedQrCodeServiceCallback
        public void closeAll() {
            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT);
            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).closeAll();
        }
    };
    private final CJPayCounterActivity$resultCallBack$1 resultCallBack = new ICJPayVerifyResultCallBack(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$resultCallBack$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x000c, code lost:
        
            r0 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).shareParams;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyResultCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onSuccess(java.util.Map<java.lang.String, java.lang.String> r3, org.json.JSONObject r4) {
            /*
                r2 = this;
                java.lang.Class<java.util.Map> r0 = java.util.Map.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                java.util.Map r3 = (java.util.Map) r3
                if (r3 == 0) goto L17
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                java.util.HashMap r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getShareParams$p(r0)
                if (r0 == 0) goto L17
                r0.putAll(r3)
            L17:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r3 = r2.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCounterService r3 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCounterService$p(r3)
                if (r3 == 0) goto L22
                r3.bindTradeQueryData(r4)
            L22:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r3 = r2.this$0
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$toQuickPayConfirm(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$resultCallBack$1.onSuccess(java.util.Map, org.json.JSONObject):void");
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyResultCallBack
        public void onFailed(JSONObject responseBean, JSONObject verifyParams) {
            ICJPayCombineService iCJPayCombineService;
            ICJPayCombineService iCJPayCombineService2;
            ICJPayCombineService iCJPayCombineService3;
            ICJPayCombineService iCJPayCombineService4;
            Fragment combinePayFragment;
            CJPayMethodFragment methodFragment;
            Fragment combinePayFragment2;
            String str;
            String string;
            CJPayConfirmFragment confirmFragment;
            ICJPayCombineService iCJPayCombineService5;
            ICJPayCombineService.CombineType combineType;
            String payType;
            IconTips iconTips;
            IconTips iconTips2;
            IconTips iconTips3;
            IconTips iconTips4;
            IconTips iconTips5;
            IconTips iconTips6;
            ArrayList<IconTips.ContentInfo> arrayList;
            String optString;
            Fragment combinePayFragment3;
            CJPayConfirmFragment confirmFragment2;
            CJPayConfirmFragment confirmFragment3;
            TradeConfirmResponseBean tradeConfirmResponseBean = (TradeConfirmResponseBean) ZeusTransformUtils.preCheckCast(CJPayJsonParser.fromJson(responseBean, TradeConfirmResponseBean.class), TradeConfirmResponseBean.class, "com.byted.broadcast.lite");
            String str2 = tradeConfirmResponseBean != null ? tradeConfirmResponseBean.code : null;
            if (str2 == null) {
                return;
            }
            int hashCode = str2.hashCode();
            if (hashCode == -1849928834) {
                if (str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INSUFFICIENT)) {
                    if (!l.a(CJPayBaseConstant.CJ_PAY_KEY_FOR_COMBINE, tradeConfirmResponseBean.pay_type)) {
                        this.this$0.showMethodFragmentForInsufficient(tradeConfirmResponseBean.msg);
                        return;
                    }
                    iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                    String selectedCardNo = iCJPayCombineService != null ? iCJPayCombineService.getSelectedCardNo() : null;
                    CJPayPaymentMethodUtils.INSTANCE.addCombineCardInsufficientList(selectedCardNo);
                    CJPayPaymentMethodUtils.INSTANCE.addCardInsufficientList(selectedCardNo);
                    iCJPayCombineService2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                    if (iCJPayCombineService2 != null) {
                        iCJPayCombineService2.setErrorType(ICJPayCombineService.CombinePayErrorType.OldCardInsufficentError);
                    }
                    iCJPayCombineService3 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                    if ((iCJPayCombineService3 != null ? iCJPayCombineService3.getPaySource() : null) == ICJPayCombineService.CombinePaySource.FromConfirmFragment) {
                        CJPayFragmentManager access$getFragmentManager$p = CJPayCounterActivity.access$getFragmentManager$p(this.this$0);
                        combinePayFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getCombinePayFragment();
                        access$getFragmentManager$p.finishFragmentRightNow(combinePayFragment, false);
                        CJPayFragmentManager access$getFragmentManager$p2 = CJPayCounterActivity.access$getFragmentManager$p(this.this$0);
                        methodFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getMethodFragment();
                        access$getFragmentManager$p2.startFragment((Fragment) ZeusTransformUtils.preCheckCast(methodFragment, Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
                        CJPayFragmentManager access$getFragmentManager$p3 = CJPayCounterActivity.access$getFragmentManager$p(this.this$0);
                        combinePayFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getCombinePayFragment();
                        access$getFragmentManager$p3.startFragment(combinePayFragment2, CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
                    }
                    iCJPayCombineService4 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                    if (iCJPayCombineService4 != null) {
                        iCJPayCombineService4.refreshCombinePayHeader();
                    }
                    ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).handleCombinePayErrorResult();
                    return;
                }
                return;
            }
            if (hashCode == -1849928830) {
                if (str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_WRONG_CARD_INFO)) {
                    this.this$0.showErrorDialog(tradeConfirmResponseBean.button_info);
                    return;
                }
                return;
            }
            String str3 = "";
            if (hashCode != -1849928772) {
                switch (hashCode) {
                    case -1849927873:
                        if (str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INCOME_CD005102)) {
                            this.this$0.setShowIncomePayFailTips(true);
                            CJPayCounterActivity cJPayCounterActivity = this.this$0;
                            String str4 = tradeConfirmResponseBean.change_pay_type_desc;
                            l.b(str4, "channelInfo.change_pay_type_desc");
                            cJPayCounterActivity.setIncomePayFailTipsInMethod(str4);
                            CJPayCounterActivity cJPayCounterActivity2 = this.this$0;
                            String str5 = tradeConfirmResponseBean.unavailable_pay_type_sub_title;
                            if (str5 == null) {
                                str5 = this.this$0.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_not_available, "string", "cj_pay_income_not_available"));
                                l.b(str5, "getString(R.string.cj_pay_income_not_available)");
                            }
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity2, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayNotAvailableTips = str5;
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent = tradeConfirmResponseBean.icon_tips;
                            iconTips = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                            if (iconTips != null) {
                                iconTips.error_code = tradeConfirmResponseBean != null ? tradeConfirmResponseBean.code : null;
                            }
                            iconTips2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                            if (iconTips2 != null) {
                                iconTips2.error_message = tradeConfirmResponseBean.biz_fail_reason;
                            }
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isIncomePayFailStatus = true;
                            this.this$0.toMethod();
                            return;
                        }
                        return;
                    case -1849927872:
                        if (str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INCOME_CD005103)) {
                            JSONObject optJSONObject = responseBean != null ? responseBean.optJSONObject("hint_info") : null;
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent = new IconTips();
                            iconTips3 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                            if (iconTips3 != null) {
                                if (optJSONObject != null && (optString = optJSONObject.optString(NotificationCompat.CATEGORY_MESSAGE, "")) != null) {
                                    str3 = optString;
                                }
                                iconTips3.title = str3;
                            }
                            IconTips.ContentInfo contentInfo = new IconTips.ContentInfo();
                            iconTips4 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                            if (iconTips4 != null && (arrayList = iconTips4.content_list) != null) {
                                arrayList.add(contentInfo);
                            }
                            iconTips5 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                            if (iconTips5 != null) {
                                iconTips5.error_code = tradeConfirmResponseBean != null ? tradeConfirmResponseBean.code : null;
                            }
                            iconTips6 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent;
                            if (iconTips6 != null) {
                                iconTips6.error_message = tradeConfirmResponseBean.biz_fail_reason;
                            }
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).hasIncomePayTransToBalance = true;
                            CJPayCounterActivity.tradeCreate$default(this.this$0, "", true, false, 4, null);
                            return;
                        }
                        return;
                    case -1849927871:
                        if (!str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_COMBINE_PAY_CD005104)) {
                            return;
                        }
                        break;
                    case -1849927870:
                        if (str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_COMBINE_PAY_CD005105)) {
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combinePayLimitedParams = responseBean;
                            CJPayFragmentManager access$getFragmentManager$p4 = CJPayCounterActivity.access$getFragmentManager$p(this.this$0);
                            combinePayFragment3 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getCombinePayFragment();
                            access$getFragmentManager$p4.finishFragmentRightNow(combinePayFragment3, false);
                            toConfirm();
                            CJPayCounterActivity.tradeCreate$default(this.this$0, "", true, false, 4, null);
                            confirmFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
                            confirmFragment2.hideLayer();
                            confirmFragment3 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
                            confirmFragment3.hideLoading();
                            return;
                        }
                        return;
                    default:
                        switch (hashCode) {
                            case -1849927843:
                                if (!str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INCOME_CD005111)) {
                                    return;
                                }
                                break;
                            case -1849927842:
                                if (!str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INCOME_CD005112)) {
                                    return;
                                }
                                break;
                            case -1849927841:
                                if (!str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INCOME_CD005113)) {
                                    return;
                                }
                                break;
                            case -1849927840:
                                if (!str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INCOME_CD005114)) {
                                    return;
                                }
                                break;
                            default:
                                return;
                        }
                        if (l.a("balance", tradeConfirmResponseBean.pay_type)) {
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isBalanceLimitStatus = true;
                            this.this$0.setShowIncomePayFailTips(true);
                            CJPayCounterActivity cJPayCounterActivity3 = this.this$0;
                            String str6 = tradeConfirmResponseBean.change_pay_type_desc;
                            l.b(str6, "channelInfo.change_pay_type_desc");
                            cJPayCounterActivity3.setIncomePayFailTipsInMethod(str6);
                            CJPayCounterActivity cJPayCounterActivity4 = this.this$0;
                            String str7 = tradeConfirmResponseBean.unavailable_pay_type_sub_title;
                            if (str7 == null) {
                                str7 = this.this$0.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_not_available, "string", "cj_pay_income_not_available"));
                                l.b(str7, "getString(R.string.cj_pay_income_not_available)");
                            }
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity4, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayNotAvailableTips = str7;
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent = tradeConfirmResponseBean.icon_tips;
                            this.this$0.toMethod();
                            return;
                        }
                        if (l.a("income", tradeConfirmResponseBean.pay_type)) {
                            this.this$0.setShowIncomePayFailTips(true);
                            CJPayCounterActivity cJPayCounterActivity5 = this.this$0;
                            String str8 = tradeConfirmResponseBean.change_pay_type_desc;
                            l.b(str8, "channelInfo.change_pay_type_desc");
                            cJPayCounterActivity5.setIncomePayFailTipsInMethod(str8);
                            CJPayCounterActivity cJPayCounterActivity6 = this.this$0;
                            String str9 = tradeConfirmResponseBean.unavailable_pay_type_sub_title;
                            if (str9 == null) {
                                str9 = this.this$0.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_not_available, "string", "cj_pay_income_not_available"));
                                l.b(str9, "getString(R.string.cj_pay_income_not_available)");
                            }
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity6, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayNotAvailableTips = str9;
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayFailDialogContent = tradeConfirmResponseBean.icon_tips;
                            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isIncomePayFailStatus = true;
                            this.this$0.toMethod();
                            return;
                        }
                        return;
                }
            } else if (!str2.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_COMBINE_PAY_LIMITED)) {
                return;
            }
            if (responseBean == null || (str = responseBean.optString("combine_type", "")) == null) {
                str = "";
            }
            CJPayCounterActivity cJPayCounterActivity7 = this.this$0;
            if (responseBean == null || (string = responseBean.optString("unavailable_pay_type_sub_title", "")) == null) {
                string = this.this$0.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_not_available, "string", "cj_pay_income_not_available"));
                l.b(string, "getString(R.string.cj_pay_income_not_available)");
            }
            ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity7, CJPayCounterActivity.class, "com.byted.broadcast.lite")).incomePayNotAvailableTips = string;
            if (l.a(ICJPayCombineService.CombineType.BalanceAndBankCard.getType(), str)) {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isBalanceLimitStatus = true;
            } else if (l.a(ICJPayCombineService.CombineType.IncomeAndBankCard.getType(), str)) {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isIncomePayFailStatus = true;
            }
            toConfirm();
            confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("combine_limit_button", responseBean != null ? responseBean.optJSONObject("combine_limit_button") : null);
            jSONObject.put("bank_card_id", responseBean != null ? responseBean.optString("bank_card_id", "") : null);
            iCJPayCombineService5 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
            confirmFragment.handleCombineBalanceLimit(jSONObject, false, (iCJPayCombineService5 == null || (combineType = iCJPayCombineService5.getCombineType()) == null || (payType = combineType.getPayType()) == null) ? "" : payType, tradeConfirmResponseBean.code, tradeConfirmResponseBean.biz_fail_reason);
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyResultCallBack
        public void onLoginFailed() {
            CJPayCallBackCenter.getInstance().setResultCode(108);
            TTCJPayBaseUtils.finishAll();
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyResultCallBack
        public void toConfirm() {
            this.this$0.toConfirmAgain();
        }
    };
    private final CJPayCounterActivity$cardSignCallBack$1 cardSignCallBack = new ICJPayVerifyCardSignCallBack(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$cardSignCallBack$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyCardSignCallBack
        public void onCardSignStart() {
            boolean isCombineFragment;
            CJPayConfirmFragment confirmFragment;
            CJPayConfirmFragment confirmFragment2;
            ICJPayCombineService iCJPayCombineService;
            ICJPayCombineService iCJPayCombineService2;
            isCombineFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isCombineFragment();
            if (isCombineFragment) {
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                if (iCJPayCombineService != null) {
                    iCJPayCombineService.isQueryConnecting(true);
                }
                iCJPayCombineService2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                if (iCJPayCombineService2 != null) {
                    iCJPayCombineService2.showBtnLoading();
                }
            }
            confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            confirmFragment.setIsQueryConnecting(true);
            confirmFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            confirmFragment2.showLoading(1);
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyCardSignCallBack
        public void onCardSignFailed(String msg) {
            boolean isCombineFragment;
            CJPayConfirmFragment confirmFragment;
            CJPayConfirmFragment confirmFragment2;
            ICJPayCombineService iCJPayCombineService;
            ICJPayCombineService iCJPayCombineService2;
            isCombineFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isCombineFragment();
            if (isCombineFragment) {
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                if (iCJPayCombineService != null) {
                    iCJPayCombineService.hideBtnLoading();
                }
                iCJPayCombineService2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                if (iCJPayCombineService2 != null) {
                    ICJPayCombineService.DefaultImpls.processRoutineErrorCode$default(iCJPayCombineService2, msg, false, null, 4, null);
                }
            }
            confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            confirmFragment.hideLoading();
            confirmFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            CJPayConfirmFragment.processRoutineErrorCode$default(confirmFragment2, msg, false, null, 4, null);
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyCardSignCallBack
        public void onCardSignSuccess() {
            boolean isCombineFragment;
            CJPayConfirmFragment confirmFragment;
            CJPayConfirmFragment confirmFragment2;
            ICJPayCombineService iCJPayCombineService;
            ICJPayCombineService iCJPayCombineService2;
            isCombineFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).isCombineFragment();
            if (isCombineFragment) {
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                if (iCJPayCombineService != null) {
                    iCJPayCombineService.hideBtnLoading();
                }
                iCJPayCombineService2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                if (iCJPayCombineService2 != null) {
                    ICJPayCombineService.DefaultImpls.processRoutineErrorCode$default(iCJPayCombineService2, "", false, null, 4, null);
                }
            }
            confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            confirmFragment.hideLoading();
            confirmFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
            CJPayConfirmFragment.processRoutineErrorCode$default(confirmFragment2, "", false, null, 4, null);
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
        
            r0 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r1.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyCardSignCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTradeConfirmStart() {
            /*
                r1 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r1.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                if (r0 == 0) goto L13
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r1.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r0 == 0) goto L13
                r0.showBigLoading()
            L13:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r1.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r0.showConfirmLoading()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$cardSignCallBack$1.onTradeConfirmStart():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
        
            r1 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyCardSignCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTradeConfirmFailed(java.lang.String r8) {
            /*
                r7 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                if (r0 == 0) goto L18
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r1 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r1 == 0) goto L18
                r3 = 1
                r4 = 0
                r5 = 4
                r6 = 0
                r2 = r8
                com.android.ttcjpaysdk.base.service.ICJPayCombineService.DefaultImpls.processRoutineErrorCode$default(r1, r2, r3, r4, r5, r6)
            L18:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r1 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r3 = 1
                r4 = 0
                r5 = 4
                r6 = 0
                r2 = r8
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.processRoutineErrorCode$default(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$cardSignCallBack$1.onTradeConfirmFailed(java.lang.String):void");
        }
    };
    private final CJPayCounterActivity$oneStepPaymentCallBack$1 oneStepPaymentCallBack = new ICJPayVerifyOneStepPaymentCallBack(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$oneStepPaymentCallBack$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
        
            r2 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r1.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
        
            r2 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r1.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyOneStepPaymentCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTradeConfirmStart(int r2) {
            /*
                r1 = this;
                r0 = 1
                if (r2 == r0) goto L29
                r0 = 2
                if (r2 == r0) goto L29
                r0 = 3
                if (r2 == r0) goto L45
                r0 = 4
                if (r2 == r0) goto L45
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r2 = r1.this$0
                boolean r2 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r2)
                if (r2 == 0) goto L1f
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r2 = r1.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r2 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r2)
                if (r2 == 0) goto L1f
                r2.showBigLoading()
            L1f:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r2 = r1.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r2 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r2)
                r2.showConfirmLoading()
                goto L45
            L29:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r2 = r1.this$0
                boolean r2 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r2)
                if (r2 == 0) goto L3c
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r2 = r1.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r2 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r2)
                if (r2 == 0) goto L3c
                r2.showBigLoading()
            L3c:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r2 = r1.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r2 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r2)
                r2.showConfirmLoading()
            L45:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$oneStepPaymentCallBack$1.onTradeConfirmStart(int):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
        
            r1 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyOneStepPaymentCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTradeConfirmFailed(java.lang.String r8) {
            /*
                r7 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                if (r0 == 0) goto L18
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r1 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r1 == 0) goto L18
                r3 = 1
                r4 = 0
                r5 = 4
                r6 = 0
                r2 = r8
                com.android.ttcjpaysdk.base.service.ICJPayCombineService.DefaultImpls.processRoutineErrorCode$default(r1, r2, r3, r4, r5, r6)
            L18:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r1 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r3 = 1
                r4 = 0
                r5 = 4
                r6 = 0
                r2 = r8
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.processRoutineErrorCode$default(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$oneStepPaymentCallBack$1.onTradeConfirmFailed(java.lang.String):void");
        }
    };
    private final CJPayCounterActivity$fingerCallBack$1 fingerCallBack = new ICJPayVerifyFingerprintCallBack(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$fingerCallBack$1
        final /* synthetic */ CJPayCounterActivity this$0;

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
        
            r0 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyFingerprintCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onFingerprintStart() {
            /*
                r2 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                if (r0 == 0) goto L13
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r0 == 0) goto L13
                r0.showBtnLoading()
            L13:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r1 = 1
                r0.showLoading(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$fingerCallBack$1.onFingerprintStart():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
        
            r1 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyFingerprintCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onFingerprintCancel(java.lang.String r8) {
            /*
                r7 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                if (r0 == 0) goto L18
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r1 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r1 == 0) goto L18
                r3 = 0
                r4 = 0
                r5 = 4
                r6 = 0
                r2 = r8
                com.android.ttcjpaysdk.base.service.ICJPayCombineService.DefaultImpls.processRoutineErrorCode$default(r1, r2, r3, r4, r5, r6)
            L18:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r7.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r1 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r3 = 0
                r4 = 0
                r5 = 4
                r6 = 0
                r2 = r8
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment.processRoutineErrorCode$default(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$fingerCallBack$1.onFingerprintCancel(java.lang.String):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
        
            r0 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyFingerprintCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTradeConfirmStart() {
            /*
                r2 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                if (r0 == 0) goto L13
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r0 == 0) goto L13
                r0.showBtnLoading()
            L13:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r1 = 1
                r0.showLoading(r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$fingerCallBack$1.onTradeConfirmStart():void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0009, code lost:
        
            r0 = ((com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity) com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2.this$0, com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
         */
        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyFingerprintCallBack
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onTradeConfirmFailed(java.lang.String r3, java.lang.String r4) {
            /*
                r2 = this;
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                boolean r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$isCombineFragment(r0)
                r1 = 0
                if (r0 == 0) goto L14
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                com.android.ttcjpaysdk.base.service.ICJPayCombineService r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getCombineService$p(r0)
                if (r0 == 0) goto L14
                r0.processRoutineErrorCode(r3, r1, r4)
            L14:
                com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity r0 = r2.this$0
                com.android.ttcjpaysdk.integrated.counter.fragment.CJPayConfirmFragment r0 = com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.access$getConfirmFragment$p(r0)
                r0.processRoutineErrorCode(r3, r1, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$fingerCallBack$1.onTradeConfirmFailed(java.lang.String, java.lang.String):void");
        }
    };
    private final CJPayCounterActivity$paramsCallBack$1 paramsCallBack = new ICJPayVerifyParamsCallBack(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$paramsCallBack$1
        final /* synthetic */ CJPayCounterActivity this$0;

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public int getNoPwdPayStyle() {
            return 0;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject parseTradeConfirmResponse(JSONObject response) {
            return response;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getMethod() {
            String str = CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo.paymentType;
            l.b(str, "shareData.selectPaymentMethodInfo.paymentType");
            return str;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public boolean isBindCard() {
            return CJPayPaymentMethodUtils.INSTANCE.getCardListSize(ShareData.checkoutResponseBean) > 0;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getTradeConfirmParams() {
            ICJPayCombineService iCJPayCombineService;
            if (ShareData.isIsCombinePay()) {
                CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                Object selectedCardInfo = iCJPayCombineService != null ? iCJPayCombineService.getSelectedCardInfo() : null;
                return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(companion.getTradeConfirmParams(counterTradeConfirmResponseBean, (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(selectedCardInfo, PaymentMethodInfo.class) ? selectedCardInfo : null, PaymentMethodInfo.class, "com.byted.broadcast.lite")), CJPayObject.class, "com.byted.broadcast.lite"));
            }
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(CJPayCommonParamsBuildUtils.INSTANCE.getTradeConfirmParams(ShareData.tradeConfirmResponseBean, CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo), CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getCardSignBizContentParams() {
            ICJPayCombineService iCJPayCombineService;
            if (ShareData.isIsCombinePay()) {
                CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
                CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                Object selectedCardInfo = iCJPayCombineService != null ? iCJPayCombineService.getSelectedCardInfo() : null;
                return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(companion.getCardSignBizContentParams(counterTradeConfirmResponseBean, (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(selectedCardInfo, PaymentMethodInfo.class) ? selectedCardInfo : null, PaymentMethodInfo.class, "com.byted.broadcast.lite")), CJPayObject.class, "com.byted.broadcast.lite"));
            }
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(CJPayCommonParamsBuildUtils.INSTANCE.getCardSignBizContentParams(ShareData.tradeConfirmResponseBean, CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo), CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getProcessInfo() {
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.process_info, CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getHttpRiskInfo(boolean resetIdentityToken) {
            RiskInfo httpRiskInfo = CJPayCommonParamsBuildUtils.INSTANCE.getHttpRiskInfo();
            if (httpRiskInfo != null) {
                return httpRiskInfo.toJson();
            }
            return null;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getAppId() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.merchant_info.app_id;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getMerchantId() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.merchant_info.merchant_id;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getButtonColor() {
            CJPayThemeManager cJPayThemeManager = CJPayThemeManager.getInstance();
            l.b(cJPayThemeManager, "CJPayThemeManager.getInstance()");
            if (cJPayThemeManager.getThemeInfo() == null) {
                return "";
            }
            CJPayThemeManager cJPayThemeManager2 = CJPayThemeManager.getInstance();
            l.b(cJPayThemeManager2, "CJPayThemeManager.getInstance()");
            return cJPayThemeManager2.getThemeInfo().linkTextInfo.textColor;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getKeepDialogInfo() {
            String str;
            String str2;
            boolean isBackButtonPressed;
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CJPayPayInfo cJPayPayInfo;
            ChannelResult channelResult2;
            ChannelInfo channelInfo2;
            ChannelData channelData2;
            MerchantInfo merchantInfo;
            String str3;
            ChannelResult channelResult3;
            ChannelInfo channelInfo3;
            ChannelData channelData3;
            TradeInfo tradeInfo;
            MultiPayTypeItems multiPayTypeItems;
            TradeInfo tradeInfo2;
            PaymentMethodInfo paymentMethodInfo = CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo;
            CJPayKeepDialogInfo cJPayKeepDialogInfo = new CJPayKeepDialogInfo();
            if (paymentMethodInfo != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(paymentMethodInfo.voucher_info.vouchers_label, CharSequence.class, "com.byted.broadcast.lite"))) {
                cJPayKeepDialogInfo.mHasVoucher = true;
            } else {
                cJPayKeepDialogInfo.mHasVoucher = false;
            }
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            String str4 = "";
            if (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (tradeInfo2 = multiPayTypeItems.trade_info) == null || (str = tradeInfo2.trade_no) == null) {
                str = "";
            }
            cJPayKeepDialogInfo.tradeNoSp = str;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            if (counterTradeConfirmResponseBean == null || (channelResult3 = counterTradeConfirmResponseBean.data) == null || (channelInfo3 = channelResult3.pay_params) == null || (channelData3 = channelInfo3.channel_data) == null || (tradeInfo = channelData3.trade_info) == null || (str2 = tradeInfo.trade_no) == null) {
                str2 = "";
            }
            cJPayKeepDialogInfo.tradeNoTp = str2;
            cJPayKeepDialogInfo.mShouldShow = true;
            isBackButtonPressed = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getIsBackButtonPressed();
            cJPayKeepDialogInfo.mIsBackButtonPressed = isBackButtonPressed;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean2 = ShareData.tradeConfirmResponseBean;
            if (counterTradeConfirmResponseBean2 != null && (channelResult2 = counterTradeConfirmResponseBean2.data) != null && (channelInfo2 = channelResult2.pay_params) != null && (channelData2 = channelInfo2.channel_data) != null && (merchantInfo = channelData2.merchant_info) != null && (str3 = merchantInfo.jh_merchant_id) != null) {
                str4 = str3;
            }
            cJPayKeepDialogInfo.jh_merchant_id = str4;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean3 = ShareData.tradeConfirmResponseBean;
            cJPayKeepDialogInfo.retain_info = (counterTradeConfirmResponseBean3 == null || (channelResult = counterTradeConfirmResponseBean3.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null || (cJPayPayInfo = channelData.pay_info) == null) ? null : cJPayPayInfo.retain_info;
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(cJPayKeepDialogInfo, CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getMobileMask() {
            PaymentMethodInfo paymentMethodInfo = CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo;
            if (paymentMethodInfo != null) {
                return paymentMethodInfo.mobile_mask;
            }
            return null;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getBankName() {
            ICJPayCombineService iCJPayCombineService;
            if (ShareData.isIsCombinePay()) {
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                Object selectedCardInfo = iCJPayCombineService != null ? iCJPayCombineService.getSelectedCardInfo() : null;
                if (!ZeusTransformUtils.instanceOf(selectedCardInfo, PaymentMethodInfo.class)) {
                    selectedCardInfo = null;
                }
                PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(selectedCardInfo, PaymentMethodInfo.class, "com.byted.broadcast.lite");
                if (paymentMethodInfo != null) {
                    return paymentMethodInfo.front_bank_code_name;
                }
                return null;
            }
            PaymentMethodInfo paymentMethodInfo2 = CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo;
            if (paymentMethodInfo2 != null) {
                return paymentMethodInfo2.front_bank_code_name;
            }
            return null;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getCardNoMask() {
            ICJPayCombineService iCJPayCombineService;
            if (ShareData.isIsCombinePay()) {
                iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
                Object selectedCardInfo = iCJPayCombineService != null ? iCJPayCombineService.getSelectedCardInfo() : null;
                if (!ZeusTransformUtils.instanceOf(selectedCardInfo, PaymentMethodInfo.class)) {
                    selectedCardInfo = null;
                }
                PaymentMethodInfo paymentMethodInfo = (PaymentMethodInfo) ZeusTransformUtils.preCheckCast(selectedCardInfo, PaymentMethodInfo.class, "com.byted.broadcast.lite");
                if (paymentMethodInfo != null) {
                    return paymentMethodInfo.card_no_mask;
                }
                return null;
            }
            PaymentMethodInfo paymentMethodInfo2 = CJPayCounterActivity.access$getShareData$p(this.this$0).selectPaymentMethodInfo;
            if (paymentMethodInfo2 != null) {
                return paymentMethodInfo2.card_no_mask;
            }
            return null;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public boolean isCardInactive() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            return (counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null || !channelData.need_resign_card) ? false : true;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getRealName() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.user_info.m_name;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getMobile() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.user_info.mobile;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getCertificateType() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.user_info.certificate_type;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getUid() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.user_info.uid;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getPayUid() {
            return ShareData.tradeConfirmResponseBean == null ? "" : ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.user_info.pay_uid;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public View.OnClickListener getErrorDialogClickListener(int action, Dialog dialog, Activity activity, String jumpUrl, String appId, String merchantId, View.OnClickListener onErrorDialogBtnClick) {
            return CJPayCommonParamsBuildUtils.INSTANCE.getErrorDialogClickListener(action, dialog, (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), jumpUrl, appId, merchantId, (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onErrorDialogBtnClick, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getCommonLogParams() {
            ICJPayCounterService iCJPayCounterService;
            CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
            iCJPayCounterService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).counterService;
            return companion.getCommonLogParams(iCJPayCounterService != null ? iCJPayCounterService.getSource() : null);
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getOneStepGuideInfoParams() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast((counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null) ? null : channelData.nopwd_guide_info, CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getTradeNo() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            TradeInfo tradeInfo;
            String str;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            return (counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null || (tradeInfo = channelData.trade_info) == null || (str = tradeInfo.trade_no) == null) ? "" : str;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public int getQueryResultTimes() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            ChannelData.CJPayResultPageShowConf cJPayResultPageShowConf;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            if (counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null || (cJPayResultPageShowConf = channelData.result_page_show_conf) == null) {
                return 0;
            }
            return cJPayResultPageShowConf.query_result_times;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getNoPwdPayInfo() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast((counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null) ? null : channelData.secondary_confirm_info, CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getPayInfo() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast((counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null) ? null : channelData.pay_info, CJPayObject.class, "com.byted.broadcast.lite"));
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public int getShowNoPwdButton() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            if (counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null) {
                return 0;
            }
            return channelData.show_no_pwd_button;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public String getTradeNoForOneStep() {
            MultiPayTypeItems multiPayTypeItems;
            TradeInfo tradeInfo;
            String str;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (tradeInfo = multiPayTypeItems.trade_info) == null || (str = tradeInfo.trade_no) == null) ? "" : str;
        }

        @Override // com.android.ttcjpaysdk.base.service.ICJPayVerifyParamsCallBack
        public JSONObject getTopRightBtnInfo() {
            ChannelResult channelResult;
            ChannelInfo channelInfo;
            ChannelData channelData;
            CounterTradeConfirmResponseBean counterTradeConfirmResponseBean = ShareData.tradeConfirmResponseBean;
            return CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast((counterTradeConfirmResponseBean == null || (channelResult = counterTradeConfirmResponseBean.data) == null || (channelInfo = channelResult.pay_params) == null || (channelData = channelInfo.channel_data) == null) ? null : channelData.top_right_btn_info, CJPayObject.class, "com.byted.broadcast.lite"));
        }
    };

    private final Fragment getAmountUpgradeGuideFragment() {
        g gVar = this.amountUpgradeGuideFragment$delegate;
        h hVar = $$delegatedProperties[7];
        return (Fragment) ZeusTransformUtils.preCheckCast(gVar.a(), Fragment.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Fragment getCombinePayFragment() {
        g gVar = this.combinePayFragment$delegate;
        h hVar = $$delegatedProperties[3];
        return (Fragment) ZeusTransformUtils.preCheckCast(gVar.a(), Fragment.class, "com.byted.broadcast.lite");
    }

    private final CJPayCompleteFragment getCompleteFragment() {
        g gVar = this.completeFragment$delegate;
        h hVar = $$delegatedProperties[2];
        return (CJPayCompleteFragment) ZeusTransformUtils.preCheckCast(gVar.a(), CJPayCompleteFragment.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CJPayConfirmFragment getConfirmFragment() {
        g gVar = this.confirmFragment$delegate;
        h hVar = $$delegatedProperties[0];
        return (CJPayConfirmFragment) ZeusTransformUtils.preCheckCast(gVar.a(), CJPayConfirmFragment.class, "com.byted.broadcast.lite");
    }

    private final Fragment getFingerprintGuideFragment() {
        g gVar = this.fingerprintGuideFragment$delegate;
        h hVar = $$delegatedProperties[5];
        return (Fragment) ZeusTransformUtils.preCheckCast(gVar.a(), Fragment.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CJPayMethodFragment getMethodFragment() {
        g gVar = this.methodFragment$delegate;
        h hVar = $$delegatedProperties[1];
        return (CJPayMethodFragment) ZeusTransformUtils.preCheckCast(gVar.a(), CJPayMethodFragment.class, "com.byted.broadcast.lite");
    }

    private final Fragment getPasswordFreeGuideFragment() {
        g gVar = this.passwordFreeGuideFragment$delegate;
        h hVar = $$delegatedProperties[6];
        return (Fragment) ZeusTransformUtils.preCheckCast(gVar.a(), Fragment.class, "com.byted.broadcast.lite");
    }

    private final Fragment getQuickPayCompleteFragment() {
        g gVar = this.quickPayCompleteFragment$delegate;
        h hVar = $$delegatedProperties[4];
        return (Fragment) ZeusTransformUtils.preCheckCast(gVar.a(), Fragment.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void adjustViews() {
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity
    public boolean isActivityPortrait() {
        return false;
    }

    public static final /* synthetic */ CJPayFragmentManager access$getFragmentManager$p(CJPayCounterActivity cJPayCounterActivity) {
        CJPayFragmentManager cJPayFragmentManager = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite")).fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        return cJPayFragmentManager;
    }

    public static final /* synthetic */ ShareData access$getShareData$p(CJPayCounterActivity cJPayCounterActivity) {
        ShareData shareData = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite")).shareData;
        if (shareData == null) {
            l.c("shareData");
        }
        return shareData;
    }

    /* renamed from: isShowIncomePayFailTips, reason: from getter */
    public final boolean getIsShowIncomePayFailTips() {
        return this.isShowIncomePayFailTips;
    }

    public final void setShowIncomePayFailTips(boolean z) {
        this.isShowIncomePayFailTips = z;
    }

    public final String getIncomePayFailTipsInMethod() {
        return this.incomePayFailTipsInMethod;
    }

    public final void setIncomePayFailTipsInMethod(String str) {
        l.d(str, "<set-?>");
        this.incomePayFailTipsInMethod = str;
    }

    public final String getCreditPayActivateFailDesc() {
        return this.creditPayActivateFailDesc;
    }

    public final void setCreditPayActivateFailDesc(String str) {
        l.d(str, "<set-?>");
        this.creditPayActivateFailDesc = str;
    }

    /* compiled from: CJPayCounterActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/activity/CJPayCounterActivity$Companion;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String getTAG() {
            return CJPayCounterActivity.TAG;
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void onEvent(final BaseEvent event) {
        ICJPayBindCardService iCJPayBindCardService;
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        super.onEvent(event);
        if (ZeusTransformUtils.instanceOf(event, CJPayBindCardPayEvent.class)) {
            JSONObject params = ((CJPayBindCardPayEvent) ZeusTransformUtils.preCheckCast(event, CJPayBindCardPayEvent.class, "com.byted.broadcast.lite")).getParams();
            switchBindCardPay(((CJPayBindCardPayEvent) ZeusTransformUtils.preCheckCast(event, CJPayBindCardPayEvent.class, "com.byted.broadcast.lite")).getCode(), params != null ? params.optString("check_list") : null, ((CJPayBindCardPayEvent) ZeusTransformUtils.preCheckCast(event, CJPayBindCardPayEvent.class, "com.byted.broadcast.lite")).getParams());
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayForgetPasswordCardEvent.class)) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayFinishAllSingleFragmentActivityEvent.class)) {
            closeAll();
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayFastPayOpenSuccessEvent.class)) {
            CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
            if (cJPayFragmentManager == null) {
                l.c("fragmentManager");
            }
            cJPayFragmentManager.finishAllFragment(true, CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
            closeAll();
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayOpenAccountByIncomeFinishedEvent.class)) {
            getConfirmFragment().doOpenAccountByIncomeFinish();
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, UnionLoginFinishEvent.class)) {
            tradeCreate$default(this, "", true, false, 4, null);
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayFinishH5ActivateEvent.class)) {
            processCreditPayActivate(((CJPayFinishH5ActivateEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivateEvent.class, "com.byted.broadcast.lite")).getCode(), ((CJPayFinishH5ActivateEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivateEvent.class, "com.byted.broadcast.lite")).getAmount(), ((CJPayFinishH5ActivateEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivateEvent.class, "com.byted.broadcast.lite")).getSuccessDesc(), ((CJPayFinishH5ActivateEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivateEvent.class, "com.byted.broadcast.lite")).getActivateFailDesc());
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayConfirmAfterGetFaceDataEvent.class)) {
            if (((CJPayConfirmAfterGetFaceDataEvent) ZeusTransformUtils.preCheckCast(event, CJPayConfirmAfterGetFaceDataEvent.class, "com.byted.broadcast.lite")).source != 1006 || (iCJPayBindCardService = (ICJPayBindCardService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayBindCardService.class), ICJPayBindCardService.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            CJPayMethodFragment methodFragment = getMethodFragment();
            ShareData shareData = this.shareData;
            if (shareData == null) {
                l.c("shareData");
            }
            PaymentMethodInfo paymentMethodInfo = shareData.unionPayMethodInfo;
            l.b(paymentMethodInfo, "shareData.unionPayMethodInfo");
            methodFragment.showLoading(paymentMethodInfo);
            iCJPayBindCardService.gotoCheckFaceForUnionBind((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"), ((CJPayConfirmAfterGetFaceDataEvent) ZeusTransformUtils.preCheckCast(event, CJPayConfirmAfterGetFaceDataEvent.class, "com.byted.broadcast.lite")).getFaceCheckParams(), (ICJPayBindCardService.OnFaceCompareCallback) ZeusTransformUtils.preCheckCast(new ICJPayBindCardService.OnFaceCompareCallback(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$onEvent$$inlined$let$lambda$1
                final /* synthetic */ CJPayCounterActivity this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
                }

                @Override // com.android.ttcjpaysdk.base.service.ICJPayBindCardService.OnFaceCompareCallback
                public final void onFaceCompare() {
                    CJPayMethodFragment methodFragment2;
                    methodFragment2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getMethodFragment();
                    methodFragment2.hideLoading();
                }
            }, ICJPayBindCardService.OnFaceCompareCallback.class, "com.byted.broadcast.lite"));
            return;
        }
        if (!ZeusTransformUtils.instanceOf(event, UnionPayBindCardCloseEvent.class) || ((UnionPayBindCardCloseEvent) ZeusTransformUtils.preCheckCast(event, UnionPayBindCardCloseEvent.class, "com.byted.broadcast.lite")).getHasBindableCard()) {
            return;
        }
        ShareData.isUnionPayAvailable = false;
        getMethodFragment().setUnionPayDisable();
        ICJPayCombineService iCJPayCombineService = this.combineService;
        if (iCJPayCombineService != null) {
            iCJPayCombineService.setUnionPayDisable();
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity, com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle savedInstanceState) {
        finishOtherCounterActivity();
        getIntentData();
        super.onCreate(savedInstanceState);
        logActivityOnCreate();
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        logActivityOnNewIntent();
    }

    private final void logActivityOnCreate() {
        Map<String, String> requestParams;
        Map<String, String> requestParams2;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        String str = null;
        String str2 = (cJPayHostInfo == null || (requestParams2 = cJPayHostInfo.getRequestParams()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(requestParams2.get("merchant_id"), String.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
        if (cJPayHostInfo2 != null && (requestParams = cJPayHostInfo2.getRequestParams()) != null) {
            str = (String) ZeusTransformUtils.preCheckCast(requestParams.get("app_id"), String.class, "com.byted.broadcast.lite");
        }
        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_cashier_activity_on_create", CJPayParamsUtils.getCommonLogParams(str2, str));
    }

    private final void logActivityOnNewIntent() {
        Map<String, String> requestParams;
        Map<String, String> requestParams2;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        String str = null;
        String str2 = (cJPayHostInfo == null || (requestParams2 = cJPayHostInfo.getRequestParams()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(requestParams2.get("merchant_id"), String.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
        if (cJPayHostInfo2 != null && (requestParams = cJPayHostInfo2.getRequestParams()) != null) {
            str = (String) ZeusTransformUtils.preCheckCast(requestParams.get("app_id"), String.class, "com.byted.broadcast.lite");
        }
        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_cashier_activity_on_new_intent", CJPayParamsUtils.getCommonLogParams(str2, str));
    }

    private final void logActivitySendTradeCreate() {
        Map<String, String> requestParams;
        Map<String, String> requestParams2;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        String str = null;
        String str2 = (cJPayHostInfo == null || (requestParams2 = cJPayHostInfo.getRequestParams()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(requestParams2.get("merchant_id"), String.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
        if (cJPayHostInfo2 != null && (requestParams = cJPayHostInfo2.getRequestParams()) != null) {
            str = (String) ZeusTransformUtils.preCheckCast(requestParams.get("app_id"), String.class, "com.byted.broadcast.lite");
        }
        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_cashier_activity_send_trade_create", CJPayParamsUtils.getCommonLogParams(str2, str));
    }

    private final void getIntentData() {
        if (getIntent() != null) {
            boolean booleanExtra = getIntent().getBooleanExtra(CJPayBaseConstant.PARAM_CHECKOUT_ENTER_FROM_DY_OUTER, false);
            this.mFromDyOuter = booleanExtra;
            ShareData.isFromOuterPay = booleanExtra;
            Serializable serializableExtra = getIntent().getSerializableExtra(CJPayBaseConstant.PARAM_DY_OUTER_TYPE);
            if (!ZeusTransformUtils.instanceOf(serializableExtra, CJOuterPayManager.OuterType.class)) {
                serializableExtra = null;
            }
            CJOuterPayManager.OuterType outerType = (CJOuterPayManager.OuterType) ZeusTransformUtils.preCheckCast(serializableExtra, CJOuterPayManager.OuterType.class, "com.byted.broadcast.lite");
            this.mDyOuterType = outerType;
            ShareData.dyOuterType = outerType;
            ShareData.outAppId = getIntent().getStringExtra(CJPayBaseConstant.PARAM_DY_OUTER_APP_ID);
            this.mInvokeFrom = getIntent().getStringExtra(CJPayBaseConstant.INVOKE_FROM);
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public Class<? extends BaseEvent>[] observerableEvents() {
        return new Class[]{CJPayBindCardPayEvent.class, CJPayForgetPasswordCardEvent.class, CJPayFinishAllSingleFragmentActivityEvent.class, CJPayFastPayOpenSuccessEvent.class, CJPayOpenAccountByIncomeFinishedEvent.class, UnionLoginFinishEvent.class, CJPayFinishH5ActivateEvent.class, CJPayConfirmAfterGetFaceDataEvent.class, UnionPayBindCardCloseEvent.class};
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity
    public void beforeSetContentView() {
        super.beforeSetContentView();
        setScreenOrientation();
    }

    static /* synthetic */ void switchBindCardPay$default(CJPayCounterActivity cJPayCounterActivity, String str, String str2, JSONObject jSONObject, int i, Object obj) {
        CJPayCounterActivity cJPayCounterActivity2 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
        }
        cJPayCounterActivity2.switchBindCardPay(str, str2, jSONObject);
    }

    private final void switchBindCardPay(String result, String checkList, JSONObject params) {
        String str;
        String string;
        String str2;
        String str3;
        String str4;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(result, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        int hashCode = result.hashCode();
        if (hashCode != 53) {
            switch (hashCode) {
                case -1849927871:
                    if (!result.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_COMBINE_PAY_CD005104)) {
                        return;
                    }
                    break;
                case -1849927870:
                    if (result.equals(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_COMBINE_PAY_CD005105)) {
                        this.combinePayLimitedParams = params;
                        toConfirm();
                        tradeCreate$default(this, "", true, false, 4, null);
                        getConfirmFragment().hideLayer();
                        getConfirmFragment().hideLoading();
                        return;
                    }
                    return;
                default:
                    switch (hashCode) {
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
                            if (result.equals("0")) {
                                ICJPayCounterService iCJPayCounterService = this.counterService;
                                if (iCJPayCounterService != null) {
                                    iCJPayCounterService.bindTradeQueryData(params != null ? params.optJSONObject("trade_query_response") : null);
                                }
                                toQuickPayConfirm();
                                return;
                            }
                            return;
                        case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                            if (result.equals("1")) {
                                if (params == null || (str2 = params.optString("pay_type", "")) == null) {
                                    str2 = "";
                                }
                                if (params == null || (str3 = params.optString("code", "")) == null) {
                                    str3 = "";
                                }
                                if (!l.a(CJPayBaseConstant.CJ_PAY_KEY_FOR_COMBINE, str2)) {
                                    tradeCreate$default(this, "", true, false, 4, null);
                                    getConfirmFragment().hideLayer();
                                    getConfirmFragment().hideLoading();
                                    return;
                                }
                                if (!l.a(CJPayBaseConstant.CJPayBaseResponseCode.RESPONSE_INSUFFICIENT, str3)) {
                                    ICJPayCombineService iCJPayCombineService = this.combineService;
                                    if (iCJPayCombineService != null) {
                                        iCJPayCombineService.setErrorType(ICJPayCombineService.CombinePayErrorType.NewCardOtherError);
                                    }
                                    tradeCreate("", true, true);
                                    return;
                                }
                                if (params == null || (str4 = params.optString("bank_card_id", "")) == null) {
                                    str4 = "";
                                }
                                CJPayPaymentMethodUtils.INSTANCE.addCombineCardInsufficientList(str4);
                                CJPayPaymentMethodUtils.INSTANCE.addCardInsufficientList(str4);
                                ICJPayCombineService iCJPayCombineService2 = this.combineService;
                                if (iCJPayCombineService2 != null) {
                                    iCJPayCombineService2.setErrorType(ICJPayCombineService.CombinePayErrorType.NewCardInsufficentError);
                                }
                                ICJPayCombineService iCJPayCombineService3 = this.combineService;
                                if ((iCJPayCombineService3 != null ? iCJPayCombineService3.getPaySource() : null) == ICJPayCombineService.CombinePaySource.FromConfirmFragment) {
                                    CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
                                    if (cJPayFragmentManager == null) {
                                        l.c("fragmentManager");
                                    }
                                    cJPayFragmentManager.finishFragmentRightNow(getCombinePayFragment(), false);
                                    CJPayFragmentManager cJPayFragmentManager2 = this.fragmentManager;
                                    if (cJPayFragmentManager2 == null) {
                                        l.c("fragmentManager");
                                    }
                                    cJPayFragmentManager2.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getMethodFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
                                    CJPayFragmentManager cJPayFragmentManager3 = this.fragmentManager;
                                    if (cJPayFragmentManager3 == null) {
                                        l.c("fragmentManager");
                                    }
                                    cJPayFragmentManager3.startFragment(getCombinePayFragment(), CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
                                }
                                ICJPayCombineService iCJPayCombineService4 = this.combineService;
                                if (iCJPayCombineService4 != null) {
                                    iCJPayCombineService4.refreshCombinePayHeader();
                                }
                                ICJPayCombineService iCJPayCombineService5 = this.combineService;
                                if (iCJPayCombineService5 != null) {
                                    iCJPayCombineService5.refreshCardList();
                                }
                                tradeCreate("", true, true);
                                return;
                            }
                            return;
                        case 50:
                            if (result.equals("2")) {
                                tradeCreate$default(this, "force_quickpay_default", true, false, 4, null);
                                return;
                            }
                            return;
                        case CJPayImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
                            if (result.equals(UserInfo.PWD_NOT_CHECK_PWD)) {
                                toConfirm();
                                return;
                            }
                            return;
                        default:
                            return;
                    }
            }
        } else if (!result.equals("5")) {
            return;
        }
        if (params == null || (str = params.optString("combine_type", "")) == null) {
            str = "";
        }
        if (params == null || (string = params.optString("unavailable_pay_type_sub_title", "")) == null) {
            string = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_income_not_available, "string", "cj_pay_income_not_available"));
            l.b(string, "this.resources.getString…pay_income_not_available)");
        }
        this.incomePayNotAvailableTips = string;
        if (l.a(ICJPayCombineService.CombineType.BalanceAndBankCard.getType(), str)) {
            this.isBalanceLimitStatus = true;
        } else if (l.a(ICJPayCombineService.CombineType.IncomeAndBankCard.getType(), str)) {
            this.isIncomePayFailStatus = true;
        }
        this.combinePayLimitedParams = params;
        CJPayFragmentManager cJPayFragmentManager4 = this.fragmentManager;
        if (cJPayFragmentManager4 == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager4.finishFragmentRightNow(getCombinePayFragment(), false);
        tradeCreate$default(this, "", true, false, 4, null);
        getConfirmFragment().hideLayer();
        getConfirmFragment().hideLoading();
    }

    public static /* synthetic */ void toFrontBindCard$default(CJPayCounterActivity cJPayCounterActivity, boolean z, int i, Object obj) {
        CJPayCounterActivity cJPayCounterActivity2 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            z = false;
        }
        cJPayCounterActivity2.toFrontBindCard(z);
    }

    public final void toFrontBindCard(boolean isCombinePay) {
        if (!CJPayBasicUtils.isClickValid() || ShareData.tradeConfirmResponseBean == null) {
            return;
        }
        if (l.a("1", ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.paytype_info.quick_pay.enable_bind_card)) {
            gotoBindCardForNative(isCombinePay);
            return;
        }
        getConfirmFragment().hideLoading();
        getMethodFragment().hideLoading();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.paytype_info.quick_pay.enable_bind_card_msg, CharSequence.class, "com.byted.broadcast.lite"))) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite");
            QuickPay quickPay = ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.paytype_info.quick_pay;
            CJPayBasicUtils.displayToastInternal(context, quickPay != null ? quickPay.enable_bind_card_msg : null, ShareData.tradeConfirmResponseBean != null ? ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.cashdesk_show_conf.show_style : -1);
            return;
        }
        CJPayBasicUtils.displayToastInternal((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_add_bank_card_num_excess, "string", "cj_pay_add_bank_card_num_excess")), ShareData.tradeConfirmResponseBean != null ? ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.cashdesk_show_conf.show_style : -1);
    }

    static /* synthetic */ void gotoBindCardForNative$default(CJPayCounterActivity cJPayCounterActivity, boolean z, int i, Object obj) {
        CJPayCounterActivity cJPayCounterActivity2 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            z = false;
        }
        cJPayCounterActivity2.gotoBindCardForNative(z);
    }

    private final void gotoBindCardForNative(boolean isCombinePay) {
        if (ShareData.tradeConfirmResponseBean == null) {
            return;
        }
        ICJPayBindCardService iCJPayBindCardService = (ICJPayBindCardService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayBindCardService.class), ICJPayBindCardService.class, "com.byted.broadcast.lite");
        if (iCJPayBindCardService != null) {
            iCJPayBindCardService.setPayNewCardCallback((ICJPayNewCardCallback) ZeusTransformUtils.preCheckCast(new CJPayCounterActivity$gotoBindCardForNative$1(this, isCombinePay), ICJPayNewCardCallback.class, "com.byted.broadcast.lite"));
        }
        if (iCJPayBindCardService != null) {
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite");
            JSONObject jsonObject = CJPayJsonParser.toJsonObject((CJPayObject) ZeusTransformUtils.preCheckCast(ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.process_info, CJPayObject.class, "com.byted.broadcast.lite"));
            ICJPayBindCardService.SourceType sourceType = ICJPayBindCardService.SourceType.Pay;
            ShareData shareData = this.shareData;
            if (shareData == null) {
                l.c("shareData");
            }
            iCJPayBindCardService.startBindCardProcess(activity, jsonObject, sourceType, "", shareData.getBindCardVoucher(), CJPayHostInfo.INSTANCE.toJson(CJPayCommonParamsBuildUtils.INSTANCE.createBDHostInfo()), (ICJPayServiceCallBack) ZeusTransformUtils.preCheckCast(this, ICJPayServiceCallBack.class, "com.byted.broadcast.lite"));
        }
        ShareData shareData2 = this.shareData;
        if (shareData2 == null) {
            l.c("shareData");
        }
        shareData2.bindCardVoucher = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_activity_integrated_counter_layout, "layout", "cj_pay_activity_integrated_counter_layout");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public MvpModel getModel() {
        return (MvpModel) ZeusTransformUtils.preCheckCast(new CJPayCounterModel(), MvpModel.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void tradeCreate$default(CJPayCounterActivity cJPayCounterActivity, String str, boolean z, boolean z2, int i, Object obj) {
        CJPayCounterActivity cJPayCounterActivity2 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            z2 = false;
        }
        cJPayCounterActivity2.tradeCreate(str, z, z2);
    }

    private final void tradeCreate(String params, boolean updateDataAndView, boolean isCombinePay) {
        ShareData shareData = this.shareData;
        if (shareData == null) {
            l.c("shareData");
        }
        shareData.updateDataAndView = updateDataAndView;
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(params, CharSequence.class, "com.byted.broadcast.lite"))) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(NotificationCompat.CATEGORY_SERVICE, params);
        }
        CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.INTEGRATED_COUNTER, CJPayPageLoadTrace.Section.NETWORK);
        if (updateDataAndView) {
        }
        CJPayCounterPresenter cJPayCounterPresenter = (CJPayCounterPresenter) ZeusTransformUtils.preCheckCast(getPresenter(), CJPayCounterPresenter.class, "com.byted.broadcast.lite");
        if (cJPayCounterPresenter != null) {
            cJPayCounterPresenter.tradeCreate((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), isCombinePay);
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void bindViews() {
        this.shareData = new ShareData();
        this.fragmentManager = new CJPayFragmentManager((FragmentActivity) ZeusTransformUtils.preCheckCast(this, FragmentActivity.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container"));
        CJPayCountdownManager cJPayCountdownManager = new CJPayCountdownManager((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
        this.countdownManager = cJPayCountdownManager;
        if (cJPayCountdownManager == null) {
            l.c("countdownManager");
        }
        cJPayCountdownManager.setOnCountdownListener((CJPayCountdownManager.OnCountdownListener) ZeusTransformUtils.preCheckCast(new CJPayCountdownManager.OnCountdownListener(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$bindViews$1
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.manager.CJPayCountdownManager.OnCountdownListener
            public void onClickIKnowButton() {
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT);
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).closeAll();
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.manager.CJPayCountdownManager.OnCountdownListener
            public void onTimeChange(String text) {
                boolean z;
                CJPayConfirmFragment confirmFragment;
                l.d(text, "text");
                z = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).mFromDyOuter;
                if (z) {
                    return;
                }
                confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
                confirmFragment.onTimeChange(text);
            }
        }, CJPayCountdownManager.OnCountdownListener.class, "com.byted.broadcast.lite"));
        initStatusBar();
        setHalfTranslucent();
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_loading_view, "id", "cj_pay_loading_view"));
        l.b(findViewById, "findViewById(R.id.cj_pay_loading_view)");
        this.loadingView = (CJPayTextLoadingView) ZeusTransformUtils.preCheckCast(findViewById, CJPayTextLoadingView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_activity_root_view, "id", "cj_pay_single_fragment_activity_root_view"));
        l.b(findViewById2, "findViewById(R.id.cj_pay…gment_activity_root_view)");
        this.activityRootView = findViewById2;
        executePayment();
        initVerifyComponents();
        logActivitySendTradeCreate();
    }

    private final void setScreenOrientation() {
        Integer num;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        Integer num2 = cJPayHostInfo != null ? cJPayHostInfo.mScreenOrientationType : null;
        if (num2 != null && num2.intValue() == 0) {
            setRequestedOrientation(1);
            return;
        }
        CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
        Integer num3 = cJPayHostInfo2 != null ? cJPayHostInfo2.mScreenOrientationType : null;
        int i = 0;
        if (num3 != null && num3.intValue() == 1) {
            setRequestedOrientation(0);
            return;
        }
        CJPayHostInfo cJPayHostInfo3 = ShareData.hostInfo;
        Integer num4 = cJPayHostInfo3 != null ? cJPayHostInfo3.mScreenOrientationType : null;
        if (num4 != null && num4.intValue() == -1) {
            setRequestedOrientation(8);
            return;
        }
        CJPayHostInfo cJPayHostInfo4 = ShareData.hostInfo;
        Integer num5 = cJPayHostInfo4 != null ? cJPayHostInfo4.mScreenOrientationType : null;
        if (num5 != null && num5.intValue() == 3) {
            setRequestedOrientation(3);
            return;
        }
        CJPayScreenOrientationUtil cJPayScreenOrientationUtil = this.mScreenOrientationUtil;
        CJPayHostInfo cJPayHostInfo5 = ShareData.hostInfo;
        if (cJPayHostInfo5 != null && (num = cJPayHostInfo5.mScreenOrientationType) != null) {
            i = num.intValue();
        }
        cJPayScreenOrientationUtil.setScreenOrientationType(i);
        this.mScreenOrientationUtil.setOnRequestedOrientationListener((CJPayScreenOrientationUtil.OnRequestedOrientationListener) ZeusTransformUtils.preCheckCast(new CJPayScreenOrientationUtil.OnRequestedOrientationListener(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$setScreenOrientation$1
            final /* synthetic */ CJPayCounterActivity this$0;

            @Override // com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil.OnRequestedOrientationListener
            public void onScreenOrientationRotation(int rotation) {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil.OnRequestedOrientationListener
            public void onRequestedOrientationSet(int orientation) {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).onScreenOrientationSet(orientation);
            }
        }, CJPayScreenOrientationUtil.OnRequestedOrientationListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onScreenOrientationSet(int orientation) {
        if (isCompleteFragment() || !isConfirmFragment()) {
            return;
        }
        getConfirmFragment().onScreenOrientationSet(orientation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6.creditPayActivateFailDesc, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() > 0) != false) goto L38;
     */
    @Override // androidx.fragment.app.FragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBackPressed() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.onBackPressed():void");
    }

    private final void delayBackPressed(int remainTime) {
        if (remainTime > 0) {
            new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$delayBackPressed$1
                final /* synthetic */ CJPayCounterActivity this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CJPayCounterActivity cJPayCounterActivity = this.this$0;
                    if (cJPayCounterActivity == null || cJPayCounterActivity.isFinishing()) {
                        return;
                    }
                    this.this$0.onBackPressed();
                }
            }, Runnable.class, "com.byted.broadcast.lite"), remainTime * 1000);
        }
    }

    private final boolean isCompleteFragment() {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container"));
        return l.a(findFragmentById, getCompleteFragment()) || l.a(findFragmentById, getQuickPayCompleteFragment());
    }

    private final boolean isFingerprintGuideFragment() {
        return l.a(getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container")), getFingerprintGuideFragment());
    }

    private final boolean isPasswordFreeGuideFragment() {
        return l.a(getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container")), getPasswordFreeGuideFragment());
    }

    private final boolean isConfirmFragment() {
        return l.a(getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container")), getConfirmFragment());
    }

    private final boolean isMethodFragment() {
        return l.a(getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container")), getMethodFragment());
    }

    private final boolean isQrCodeFragment() {
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container"));
        ICJPayIntegratedQrCodeService iCJPayIntegratedQrCodeService = this.qrCodeService;
        return l.a(findFragmentById, iCJPayIntegratedQrCodeService != null ? iCJPayIntegratedQrCodeService.getFragment() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCombineFragment() {
        return l.a(getSupportFragmentManager().findFragmentById(ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container")), getCombinePayFragment());
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void finish() {
        super.finish();
        CJPayActivityUtils.executeActivityFadeInOrOutAnimation((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity, com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onDestroy() {
        ShareData.isUnionPayAvailable = true;
        ShareData.creditPayActivateCode = "";
        ShareData.setCreditPayVoucherScrollPos(-1);
        CJPayCountdownManager cJPayCountdownManager = this.countdownManager;
        if (cJPayCountdownManager == null) {
            l.c("countdownManager");
        }
        cJPayCountdownManager.onDestroy();
        ICJPayVerifyService iCJPayVerifyService = this.verifyService;
        if (iCJPayVerifyService != null) {
            iCJPayVerifyService.release();
        }
        ICJPayCounterService iCJPayCounterService = this.counterService;
        if (iCJPayCounterService != null) {
            iCJPayCounterService.release();
        }
        ICJPayIntegratedQrCodeService iCJPayIntegratedQrCodeService = this.qrCodeService;
        if (iCJPayIntegratedQrCodeService != null) {
            iCJPayIntegratedQrCodeService.release();
        }
        ICJPayCombineService iCJPayCombineService = this.combineService;
        if (iCJPayCombineService != null) {
            iCJPayCombineService.release();
        }
        List<Activity> list = ShareData.counterActivities;
        if (list != null) {
            list.remove(this);
        }
        super.onDestroy();
        ICJPayBindCardService iCJPayBindCardService = (ICJPayBindCardService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayBindCardService.class), ICJPayBindCardService.class, "com.byted.broadcast.lite");
        if (iCJPayBindCardService != null) {
            iCJPayBindCardService.release();
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        CJPayScreenOrientationUtil cJPayScreenOrientationUtil;
        super.onStart();
        CJPayCountdownManager cJPayCountdownManager = this.countdownManager;
        if (cJPayCountdownManager == null) {
            l.c("countdownManager");
        }
        cJPayCountdownManager.onStart();
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        Integer num = cJPayHostInfo != null ? cJPayHostInfo.mScreenOrientationType : null;
        if (num == null || num.intValue() != 2 || (cJPayScreenOrientationUtil = this.mScreenOrientationUtil) == null) {
            return;
        }
        cJPayScreenOrientationUtil.start((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        super.onStop();
        CJPayCountdownManager cJPayCountdownManager = this.countdownManager;
        if (cJPayCountdownManager == null) {
            l.c("countdownManager");
        }
        cJPayCountdownManager.onStop();
    }

    public final void startVerifyForPwd() {
        setVerifyPayMethod();
        if (CJPayUIStyleUtils.INSTANCE.isFullScreenStyle()) {
            ICJPayVerifyService iCJPayVerifyService = this.verifyService;
            if (iCJPayVerifyService != null) {
                iCJPayVerifyService.start(CJPayBaseConstant.VERIFY_TYPE_PWD, CJPayBaseConstant.START_ANIM_DONN_UP, CJPayBaseConstant.START_ANIM_DONN_UP, true);
                return;
            }
            return;
        }
        ICJPayVerifyService iCJPayVerifyService2 = this.verifyService;
        if (iCJPayVerifyService2 != null) {
            iCJPayVerifyService2.start(CJPayBaseConstant.VERIFY_TYPE_PWD, CJPayBaseConstant.START_ANIM_RIGHT_LEFT, CJPayBaseConstant.START_ANIM_RIGHT_LEFT, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startVerifyForCardSign() {
        setVerifyPayMethod();
        if (CJPayUIStyleUtils.INSTANCE.isFullScreenStyle()) {
            ICJPayVerifyService iCJPayVerifyService = this.verifyService;
            if (iCJPayVerifyService != null) {
                iCJPayVerifyService.start(CJPayBaseConstant.VERIFY_TYPE_CARD_SIGN, CJPayBaseConstant.START_ANIM_DONN_UP, CJPayBaseConstant.START_ANIM_DONN_UP, true);
            }
        } else {
            ICJPayVerifyService iCJPayVerifyService2 = this.verifyService;
            if (iCJPayVerifyService2 != null) {
                iCJPayVerifyService2.start(CJPayBaseConstant.VERIFY_TYPE_CARD_SIGN, CJPayBaseConstant.START_ANIM_RIGHT_LEFT, CJPayBaseConstant.START_ANIM_RIGHT_LEFT, false);
            }
        }
        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
        String str = CJPayHostInfo.aid;
        String str2 = CJPayHostInfo.did;
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        companion.monitorInterfaceParams("聚合_cardSign", "wallet_rd_cardsign_interface_params_verify", str, str2, cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startVerifyFingerprint() {
        setVerifyPayMethod();
        if (CJPayUIStyleUtils.INSTANCE.isFullScreenStyle()) {
            ICJPayVerifyService iCJPayVerifyService = this.verifyService;
            if (iCJPayVerifyService != null) {
                iCJPayVerifyService.start(CJPayBaseConstant.VERIFY_TYPE_FINGERPRINT, CJPayBaseConstant.START_ANIM_DONN_UP, CJPayBaseConstant.START_ANIM_DONN_UP, true);
                return;
            }
            return;
        }
        ICJPayVerifyService iCJPayVerifyService2 = this.verifyService;
        if (iCJPayVerifyService2 != null) {
            iCJPayVerifyService2.start(CJPayBaseConstant.VERIFY_TYPE_FINGERPRINT, CJPayBaseConstant.START_ANIM_RIGHT_LEFT, CJPayBaseConstant.START_ANIM_RIGHT_LEFT, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startVerifyForOnestepPayment() {
        setVerifyPayMethod();
        if (CJPayUIStyleUtils.INSTANCE.isFullScreenStyle()) {
            ICJPayVerifyService iCJPayVerifyService = this.verifyService;
            if (iCJPayVerifyService != null) {
                iCJPayVerifyService.start(CJPayBaseConstant.VERIFY_TYPE_ONE_STEP_PAYMENT, CJPayBaseConstant.START_ANIM_DONN_UP, CJPayBaseConstant.START_ANIM_DONN_UP, false);
                return;
            }
            return;
        }
        ICJPayVerifyService iCJPayVerifyService2 = this.verifyService;
        if (iCJPayVerifyService2 != null) {
            iCJPayVerifyService2.start(CJPayBaseConstant.VERIFY_TYPE_ONE_STEP_PAYMENT, CJPayBaseConstant.START_ANIM_NONE, CJPayBaseConstant.START_ANIM_NONE, false);
        }
    }

    private final void setVerifyPayMethod() {
        ICJPayVerifyService iCJPayVerifyService;
        if (isCombineFragment()) {
            ICJPayCombineService iCJPayCombineService = this.combineService;
            String currentMethod = iCJPayCombineService != null ? iCJPayCombineService.getCurrentMethod() : null;
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(currentMethod, CharSequence.class, "com.byted.broadcast.lite")) || (iCJPayVerifyService = this.verifyService) == null) {
                return;
            }
            iCJPayVerifyService.setPayMethod(currentMethod);
            return;
        }
        ICJPayVerifyService iCJPayVerifyService2 = this.verifyService;
        if (iCJPayVerifyService2 != null) {
            iCJPayVerifyService2.setPayMethod(null);
        }
    }

    private final void initStatusBar() {
        getWindow().setSoftInputMode(3);
        if (Build.VERSION.SDK_INT >= 21) {
            getWindow().addFlags(Integer.MIN_VALUE);
            Window window = getWindow();
            l.b(window, "window");
            window.setStatusBarColor(Color.parseColor("#00000000"));
            Window window2 = getWindow();
            l.b(window2, "window");
            View decorView = window2.getDecorView();
            l.b(decorView, "window.decorView");
            decorView.setSystemUiVisibility(9216);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Window window3 = getWindow();
            l.b(window3, "window");
            WindowManager.LayoutParams attributes = window3.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            Window window4 = getWindow();
            l.b(window4, "window");
            window4.setAttributes(attributes);
        }
    }

    private final void executePayment() {
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        if ((cJPayHostInfo != null && cJPayHostInfo.isTransCheckoutCounterActivityWhenLoading) || this.mFromDyOuter) {
            CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
            if (cJPayHostInfo2 != null) {
                cJPayHostInfo2.isTransCheckoutCounterActivityWhenLoading = false;
            }
            View view = this.activityRootView;
            if (view == null) {
                l.c("activityRootView");
            }
            view.setBackgroundColor(Color.parseColor("#01000000"));
            CJPayTextLoadingView cJPayTextLoadingView = this.loadingView;
            if (cJPayTextLoadingView == null) {
                l.c("loadingView");
            }
            cJPayTextLoadingView.hide();
        } else {
            View view2 = this.activityRootView;
            if (view2 == null) {
                l.c("activityRootView");
            }
            view2.setBackgroundColor(Color.parseColor("#56000000"));
            CJPayHostInfo cJPayHostInfo3 = ShareData.hostInfo;
            if (cJPayHostInfo3 != null && cJPayHostInfo3.needLoading) {
                CJPayTextLoadingView cJPayTextLoadingView2 = this.loadingView;
                if (cJPayTextLoadingView2 == null) {
                    l.c("loadingView");
                }
                cJPayTextLoadingView2.show();
            }
        }
        tradeCreate$default(this, "", false, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeAll() {
        ICJPayIntegratedQrCodeService iCJPayIntegratedQrCodeService;
        int i;
        if (this.mFromDyOuter) {
            CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
            l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
            if (cJPayCallBackCenter.getPayResult() != null) {
                CJPayCallBackCenter cJPayCallBackCenter2 = CJPayCallBackCenter.getInstance();
                l.b(cJPayCallBackCenter2, "CJPayCallBackCenter.getInstance()");
                TTCJPayResult payResult = cJPayCallBackCenter2.getPayResult();
                l.b(payResult, "CJPayCallBackCenter.getInstance().payResult");
                int code = payResult.getCode();
                if (code == 0) {
                    i = 0;
                } else if (code == 104) {
                    i = 1;
                }
                EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJOuterPayFinishedEvent(i, null, 2, null), BaseEvent.class, "com.byted.broadcast.lite"));
                ShareData.fromAppName = "";
            }
            i = 2;
            EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJOuterPayFinishedEvent(i, null, 2, null), BaseEvent.class, "com.byted.broadcast.lite"));
            ShareData.fromAppName = "";
        }
        ICJPayVerifyService iCJPayVerifyService = this.verifyService;
        if (iCJPayVerifyService != null) {
            iCJPayVerifyService.release();
        }
        if (isMethodFragment()) {
            getMethodFragment().setOutAnim(CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
        } else if (isQrCodeFragment() && (iCJPayIntegratedQrCodeService = this.qrCodeService) != null) {
            iCJPayIntegratedQrCodeService.setOutAnim(CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
        }
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.finishAllFragment(true);
        CJPayCountdownManager cJPayCountdownManager = this.countdownManager;
        if (cJPayCountdownManager == null) {
            l.c("countdownManager");
        }
        cJPayCountdownManager.stopTimeCountDown(true);
        new Handler(Looper.getMainLooper()).postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$closeAll$1
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public final void run() {
                CJPayCounterActivity cJPayCounterActivity = this.this$0;
                if (cJPayCounterActivity == null || cJPayCounterActivity.isFinishing()) {
                    return;
                }
                this.this$0.finish();
                CJPayCallBackCenter.getInstance().notifyPayResult();
            }
        }, Runnable.class, "com.byted.broadcast.lite"), 300L);
    }

    public final void toMethod() {
        getConfirmFragment().showLayer();
        if (CJPayUIStyleUtils.INSTANCE.isFullScreenStyle()) {
            CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
            if (cJPayFragmentManager == null) {
                l.c("fragmentManager");
            }
            cJPayFragmentManager.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getMethodFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
            return;
        }
        CJPayFragmentManager cJPayFragmentManager2 = this.fragmentManager;
        if (cJPayFragmentManager2 == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager2.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getMethodFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    public final void toCombinePay(ICJPayCombineService.CombinePaySource source, ICJPayCombineService.CombinePayErrorType errorType, ICJPayCombineService.CombineType combinePayType) {
        l.d(source, "source");
        l.d(errorType, "errorType");
        l.d(combinePayType, "combinePayType");
        ICJPayCombineService iCJPayCombineService = this.combineService;
        if (iCJPayCombineService != null) {
            iCJPayCombineService.setPaySource(source);
        }
        ICJPayCombineService iCJPayCombineService2 = this.combineService;
        if (iCJPayCombineService2 != null) {
            iCJPayCombineService2.setErrorType(errorType);
        }
        ICJPayCombineService iCJPayCombineService3 = this.combineService;
        if (iCJPayCombineService3 != null) {
            iCJPayCombineService3.setCombineType(combinePayType);
        }
        ShareData.setCombineType(combinePayType.getType());
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.startFragment(getCombinePayFragment(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    public final void toComplete() {
        if (CJPayUIStyleUtils.INSTANCE.isQueryOnlyWithoutUI()) {
            CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
            if (cJPayFragmentManager == null) {
                l.c("fragmentManager");
            }
            cJPayFragmentManager.hideFragment((Fragment) ZeusTransformUtils.preCheckCast(getConfirmFragment(), Fragment.class, "com.byted.broadcast.lite"));
        }
        CJPayFragmentManager cJPayFragmentManager2 = this.fragmentManager;
        if (cJPayFragmentManager2 == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager2.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getCompleteFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
    }

    public final void toConfirm() {
        CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.INTEGRATED_COUNTER, CJPayPageLoadTrace.Section.RENDERING);
        if (CJPayUIStyleUtils.INSTANCE.isIESStyle() || CJPayUIStyleUtils.INSTANCE.isNewDyPayStyle()) {
            if (CJPayCommonParamsBuildUtils.INSTANCE.isLandscape(null, (Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"))) {
                CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
                if (cJPayFragmentManager == null) {
                    l.c("fragmentManager");
                }
                cJPayFragmentManager.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getConfirmFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
                return;
            }
            CJPayFragmentManager cJPayFragmentManager2 = this.fragmentManager;
            if (cJPayFragmentManager2 == null) {
                l.c("fragmentManager");
            }
            cJPayFragmentManager2.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getConfirmFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
            return;
        }
        if (CJPayUIStyleUtils.INSTANCE.isGStyle()) {
            CJPayFragmentManager cJPayFragmentManager3 = this.fragmentManager;
            if (cJPayFragmentManager3 == null) {
                l.c("fragmentManager");
            }
            cJPayFragmentManager3.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getConfirmFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_FADE(), CJPayFragmentManager.INSTANCE.getANIM_FADE());
            return;
        }
        CJPayFragmentManager cJPayFragmentManager4 = this.fragmentManager;
        if (cJPayFragmentManager4 == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager4.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getConfirmFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
    }

    public final void toConfirmAgain() {
        ICJPayVerifyService iCJPayVerifyService = this.verifyService;
        if (iCJPayVerifyService != null) {
            iCJPayVerifyService.stop();
        }
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.startFragment((Fragment) ZeusTransformUtils.preCheckCast(getConfirmFragment(), Fragment.class, "com.byted.broadcast.lite"), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toQuickPayConfirm() {
        ICJPayCounterService iCJPayCounterService = this.counterService;
        if (iCJPayCounterService != null) {
            if (iCJPayCounterService == null) {
                l.a();
            }
            if (iCJPayCounterService.getCompleteRemainTime() == 0) {
                CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
                if (cJPayFragmentManager == null) {
                    l.c("fragmentManager");
                }
                cJPayFragmentManager.finishAllFragment(false);
                CJPayFragmentManager cJPayFragmentManager2 = this.fragmentManager;
                if (cJPayFragmentManager2 == null) {
                    l.c("fragmentManager");
                }
                cJPayFragmentManager2.startFragment(getQuickPayCompleteFragment(), CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_NONE());
                return;
            }
        }
        ICJPayCounterService iCJPayCounterService2 = this.counterService;
        if (iCJPayCounterService2 != null) {
            if (iCJPayCounterService2 == null) {
                l.a();
            }
            if (iCJPayCounterService2.getCompleteShowStyle() == 1) {
                CJPayFragmentManager cJPayFragmentManager3 = this.fragmentManager;
                if (cJPayFragmentManager3 == null) {
                    l.c("fragmentManager");
                }
                cJPayFragmentManager3.startFragment(getQuickPayCompleteFragment(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
                return;
            }
        }
        CJPayFragmentManager cJPayFragmentManager4 = this.fragmentManager;
        if (cJPayFragmentManager4 == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager4.startFragment(getQuickPayCompleteFragment(), CJPayFragmentManager.INSTANCE.getANIM_NONE(), CJPayFragmentManager.INSTANCE.getANIM_VERTICAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toFingerprintGuide() {
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.startFragment(getFingerprintGuideFragment(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toPasswordFreeGuide() {
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.startFragment(getPasswordFreeGuideFragment(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toAmountUpgradeGuide() {
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.startFragment(getAmountUpgradeGuideFragment(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toFastPayGuideMore(Serializable data) {
        Serializable serializable = (Serializable) ZeusTransformUtils.wrapperContextForParams(data, Serializable.class, "com.byted.broadcast.lite");
        ICJPayCounterService iCJPayCounterService = this.counterService;
        Fragment fragment = null;
        if (iCJPayCounterService != null) {
            CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
            ICJPayCounterService iCJPayCounterService2 = this.counterService;
            fragment = iCJPayCounterService.getFastPayGuideMoreFragment(companion.getCommonLogParams(iCJPayCounterService2 != null ? iCJPayCounterService2.getSource() : null), serializable);
        }
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        cJPayFragmentManager.startFragment(fragment, CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toQrCode() {
        CJPayFragmentManager cJPayFragmentManager = this.fragmentManager;
        if (cJPayFragmentManager == null) {
            l.c("fragmentManager");
        }
        ICJPayIntegratedQrCodeService iCJPayIntegratedQrCodeService = this.qrCodeService;
        cJPayFragmentManager.startFragment(iCJPayIntegratedQrCodeService != null ? iCJPayIntegratedQrCodeService.getFragment() : null, CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL(), CJPayFragmentManager.INSTANCE.getANIM_HORIZONTAL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r0 != null ? r0.getErrorType() : null) == com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePayErrorType.OldCardInsufficentError) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if ((r0 != null ? r0.getErrorType() : null) == com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePayErrorType.OldCardInsufficentError) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        if ((r0 != null ? r0.getErrorType() : null) == com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePayErrorType.OldCardOtherError) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        r0 = r4.combineService;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
    
        if (r0 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        r0 = r0.getErrorType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a4, code lost:
    
        if (r0 == com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePayErrorType.NewCardOtherError) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        r0 = r4.combineService;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a8, code lost:
    
        if (r0 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        r0 = r0.getErrorType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b2, code lost:
    
        if (r0 != com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePayErrorType.OldCardOtherError) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00af, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b4, code lost:
    
        r0 = r4.combineService;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b6, code lost:
    
        if (r0 == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b8, code lost:
    
        r1 = r0.getPaySource();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00be, code lost:
    
        if (r1 != com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePaySource.FromMethodFragment) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c0, code lost:
    
        getMethodFragment().refreshCardList(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00a1, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0096, code lost:
    
        if ((r0 != null ? r0.getPaySource() : null) != com.android.ttcjpaysdk.base.service.ICJPayCombineService.CombinePaySource.FromConfirmFragment) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleCombinePayErrorResult() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity.handleCombinePayErrorResult():void");
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayCreateView
    public void tradeCreateSuccess(CounterResponseBean result, boolean isCombinePay) {
        ICJPayCombineService.CombineType combineType;
        String payType;
        CJPayCallBackCenter resultCode;
        ICJPayVerifyService iCJPayVerifyService = this.verifyService;
        if (iCJPayVerifyService != null) {
            if (!iCJPayVerifyService.isRelease()) {
                iCJPayVerifyService = null;
            }
            if (iCJPayVerifyService != null) {
                initVerifyComponents();
            }
        }
        if (result != null) {
            if (!result.isResponseOk()) {
                logCashierImpFailed(result.code, result.error.msg);
                if (l.a("CA3100", result.code)) {
                    CJPayCallBackCenter.getInstance().setResultCode(108);
                } else if (l.a("CA3001", result.code)) {
                    CJPayCallBackCenter.getInstance().setCallBackInfo((Map) ZeusTransformUtils.preCheckCast(ak.c(new n[]{new n("toast_msg", result.error.msg)}), Map.class, "com.byted.broadcast.lite"));
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED);
                } else {
                    CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED);
                }
                if (this.mFromDyOuter) {
                    EventManager eventManager = EventManager.INSTANCE;
                    String str = result.code;
                    l.b(str, "result.code");
                    String str2 = result.error.msg;
                    l.b(str2, "result.error.msg");
                    eventManager.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayTradeCreateResultEvent(false, str, str2), BaseEvent.class, "com.byted.broadcast.lite"));
                }
                if (l.a(this.mInvokeFrom, IGeneralPay.FromH5)) {
                    CJPayActivityManager.INSTANCE.finishAllWithOutH5page((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
                    return;
                } else {
                    CJPayActivityManager.INSTANCE.finishAll((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            if (result.isResponseOk()) {
                CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
                l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
                if (cJPayCallBackCenter.getH5PayCallback() == null && (resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_PROGRESS_BAR_HIDE)) != null) {
                    resultCode.notifyPayResult();
                }
                CJPayCallBackCenter cJPayCallBackCenter2 = CJPayCallBackCenter.getInstance();
                l.b(cJPayCallBackCenter2, "CJPayCallBackCenter.getInstance()");
                cJPayCallBackCenter2.setTraceId(result.data.fe_metrics.optString("trace_id"));
                ShareData.setCJPayPayTypeItemInfo(null);
                ShareData.checkoutResponseBean = result;
                CJPayTextLoadingView cJPayTextLoadingView = this.loadingView;
                if (cJPayTextLoadingView == null) {
                    l.c("loadingView");
                }
                cJPayTextLoadingView.hide();
                if (this.mFromDyOuter) {
                    EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayTradeCreateResultEvent(true, "", ""), BaseEvent.class, "com.byted.broadcast.lite"));
                }
                JSONObject jSONObject = this.combinePayLimitedParams;
                if (jSONObject != null) {
                    toConfirmAgain();
                    CJPayConfirmFragment confirmFragment = getConfirmFragment();
                    ICJPayCombineService iCJPayCombineService = this.combineService;
                    confirmFragment.handleCombineBalanceLimit(jSONObject, true, (iCJPayCombineService == null || (combineType = iCJPayCombineService.getCombineType()) == null || (payType = combineType.getPayType()) == null) ? "" : payType, jSONObject.optString("code"), jSONObject.optString("biz_fail_reason"));
                    return;
                }
                if (this.hasIncomePayTransToBalance) {
                    getConfirmFragment().refreshSelectData();
                    toConfirmAgain();
                    showTipsDailog(this.incomePayFailDialogContent);
                    this.hasIncomePayTransToBalance = false;
                    return;
                }
                ShareData shareData = this.shareData;
                if (shareData == null) {
                    l.c("shareData");
                }
                if (!shareData.updateDataAndView) {
                    toConfirm();
                } else if (isCombinePay) {
                    handleCombinePayErrorResult();
                } else {
                    toConfirm();
                    getConfirmFragment().refreshSelectData();
                }
                CJPayCountdownManager cJPayCountdownManager = this.countdownManager;
                if (cJPayCountdownManager == null) {
                    l.c("countdownManager");
                }
                cJPayCountdownManager.init();
                return;
            }
            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED);
            if (l.a(this.mInvokeFrom, IGeneralPay.FromH5)) {
                CJPayActivityManager.INSTANCE.finishAllWithOutH5page((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
                return;
            } else {
                CJPayActivityManager.INSTANCE.finishAll((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
                return;
            }
        }
        logCashierImpFailed(String.valueOf(TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED), "result == null");
        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED);
        if (this.mFromDyOuter) {
            EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayTradeCreateResultEvent(false, "", "logId："), BaseEvent.class, "com.byted.broadcast.lite"));
        }
        if (l.a(this.mInvokeFrom, IGeneralPay.FromH5)) {
            CJPayActivityManager.INSTANCE.finishAllWithOutH5page((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
        } else {
            CJPayActivityManager.INSTANCE.finishAll((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJPayCreateView
    public void tradeCreateFailure(String message, boolean isCombinePay) {
        CJPayTextLoadingView cJPayTextLoadingView = this.loadingView;
        if (cJPayTextLoadingView == null) {
            l.c("loadingView");
        }
        cJPayTextLoadingView.hide();
        CJPayBasicUtils.displayToastInternal((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_network_error, "string", "cj_pay_network_error")), 0);
        logCashierImpFailed(String.valueOf(109), message);
        CJPayCallBackCenter.getInstance().setResultCode(109);
        if (this.mFromDyOuter) {
            EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayTradeCreateResultEvent(false, "", "errMsg：" + message), BaseEvent.class, "com.byted.broadcast.lite"));
        }
        if (l.a(this.mInvokeFrom, IGeneralPay.FromH5)) {
            CJPayActivityManager.INSTANCE.finishAllWithOutH5page((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
        } else {
            CJPayActivityManager.INSTANCE.finishAll((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.android.ttcjpaysdk.base.service.ICJPayServiceCallBack
    public void onResult(String result) {
        runOnUiThread((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$onResult$1
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // java.lang.Runnable
            public final void run() {
                CJPayConfirmFragment confirmFragment;
                CJPayMethodFragment methodFragment;
                confirmFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getConfirmFragment();
                confirmFragment.hideLoading();
                methodFragment = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).getMethodFragment();
                methodFragment.hideLoading();
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }

    private final void initVerifyComponents() {
        this.shareParams = new HashMap<>();
        ShareData.insufficientCardIds = new ArrayList<>();
        ShareData.combineInsufficientCardIds = new ArrayList<>();
        this.counterService = (ICJPayCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayCounterService.class), ICJPayCounterService.class, "com.byted.broadcast.lite");
        ICJPayIntegratedQrCodeService iCJPayIntegratedQrCodeService = (ICJPayIntegratedQrCodeService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayIntegratedQrCodeService.class), ICJPayIntegratedQrCodeService.class, "com.byted.broadcast.lite");
        this.qrCodeService = iCJPayIntegratedQrCodeService;
        if (iCJPayIntegratedQrCodeService != null) {
            iCJPayIntegratedQrCodeService.setCallBack((ICJPayIntegratedQrCodeServiceCallback) ZeusTransformUtils.preCheckCast(this.qrCodeServiceCallback, ICJPayIntegratedQrCodeServiceCallback.class, "com.byted.broadcast.lite"));
        }
        ICJPayVerifyService iCJPayVerifyService = (ICJPayVerifyService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayVerifyService.class), ICJPayVerifyService.class, "com.byted.broadcast.lite");
        this.verifyService = iCJPayVerifyService;
        if (iCJPayVerifyService != null) {
            iCJPayVerifyService.initVerifyComponents((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.id.cj_pay_single_fragment_container, "id", "cj_pay_single_fragment_container"), (ICJPayVerifyParamsCallBack) ZeusTransformUtils.preCheckCast(this.paramsCallBack, ICJPayVerifyParamsCallBack.class, "com.byted.broadcast.lite"), (ICJPayVerifyResultCallBack) ZeusTransformUtils.preCheckCast(this.resultCallBack, ICJPayVerifyResultCallBack.class, "com.byted.broadcast.lite"), (ICJPayVerifyCardSignCallBack) ZeusTransformUtils.preCheckCast(this.cardSignCallBack, ICJPayVerifyCardSignCallBack.class, "com.byted.broadcast.lite"), (ICJPayVerifyFingerprintCallBack) ZeusTransformUtils.preCheckCast(this.fingerCallBack, ICJPayVerifyFingerprintCallBack.class, "com.byted.broadcast.lite"), (ICJPayVerifyOneStepPaymentCallBack) ZeusTransformUtils.preCheckCast(this.oneStepPaymentCallBack, ICJPayVerifyOneStepPaymentCallBack.class, "com.byted.broadcast.lite"));
        }
        ICJPayCombineService iCJPayCombineService = (ICJPayCombineService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayCombineService.class), ICJPayCombineService.class, "com.byted.broadcast.lite");
        this.combineService = iCJPayCombineService;
        if (iCJPayCombineService != null) {
            iCJPayCombineService.setCallBack((ICJPayCombineCallback) ZeusTransformUtils.preCheckCast(this.combineCallback, ICJPayCombineCallback.class, "com.byted.broadcast.lite"));
        }
    }

    public final void showMethodFragmentForInsufficient(String insufficientTipStr) {
        ShareData shareData = this.shareData;
        if (shareData == null) {
            l.c("shareData");
        }
        PaymentMethodInfo paymentMethodInfo = shareData.selectPaymentMethodInfo;
        setInsufficientCardId(paymentMethodInfo != null ? paymentMethodInfo.card_no : null);
        ShareData.insufficientTipStr = insufficientTipStr;
        toMethod();
    }

    public final void showErrorDialog(CJPayButtonInfo info) {
        if (info == null) {
            return;
        }
        CJPayErrorDialogUtils.OnErrorDialogBtnClick onErrorDialogBtnClick = new CJPayErrorDialogUtils.OnErrorDialogBtnClick(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$showErrorDialog$onErrorDialogBtnClick$1
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // com.android.ttcjpaysdk.integrated.counter.utils.CJPayErrorDialogUtils.OnErrorDialogBtnClick
            public void onClickBtn() {
                this.this$0.dismissCommonDialog();
            }
        };
        CJPayDialogBuilder width = CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite")).setLeftBtnListener(CJPayErrorDialogUtils.getErrorClickListener(info.left_button_action, this.mCommonDialog, (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"), (CJPayErrorDialogUtils.OnErrorDialogBtnClick) ZeusTransformUtils.preCheckCast(onErrorDialogBtnClick, CJPayErrorDialogUtils.OnErrorDialogBtnClick.class, "com.byted.broadcast.lite"))).setRightBtnListener(CJPayErrorDialogUtils.getErrorClickListener(info.right_button_action, this.mCommonDialog, (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"), (CJPayErrorDialogUtils.OnErrorDialogBtnClick) ZeusTransformUtils.preCheckCast(onErrorDialogBtnClick, CJPayErrorDialogUtils.OnErrorDialogBtnClick.class, "com.byted.broadcast.lite"))).setSingleBtnListener(CJPayErrorDialogUtils.getErrorClickListener(info.action, this.mCommonDialog, (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"), (CJPayErrorDialogUtils.OnErrorDialogBtnClick) ZeusTransformUtils.preCheckCast(onErrorDialogBtnClick, CJPayErrorDialogUtils.OnErrorDialogBtnClick.class, "com.byted.broadcast.lite"))).setWidth(300);
        width.setButtonInfo(info);
        showCommonDialog(width);
    }

    public final void showExitDialog(final boolean hasVouchers) {
        int i;
        String str;
        CJPayCommonDialog cJPayCommonDialog;
        Resources resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
        if (hasVouchers) {
            i = R.string.cj_pay_combine_exit_voucher_dialog_title;
            str = "cj_pay_combine_exit_voucher_dialog_title";
        } else {
            i = R.string.cj_pay_combine_exit_dialog_title;
            str = "cj_pay_combine_exit_dialog_title";
        }
        this.mCommonDialog = CJPayDialogUtils.initDialog(CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite")).setTitle(resources.getString(ZeusTransformUtils.mapRes(i, "string", str))).setLeftBtnStr(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_combine_exit_dialog_leftbtn, "string", "cj_pay_combine_exit_dialog_leftbtn"))).setLeftBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_161823_opacity_50, "color", "cj_pay_color_gray_161823_opacity_50"))).setRightBtnStr(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.cj_pay_combine_exit_dialog_rightbtn, "string", "cj_pay_combine_exit_dialog_rightbtn"))).setRightBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setLeftBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$showExitDialog$1
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED);
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).closeAll();
                CJPayCommonDialog cJPayCommonDialog2 = this.this$0.mCommonDialog;
                if (cJPayCommonDialog2 != null) {
                    cJPayCommonDialog2.dismiss();
                }
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).walletCashierMethodKeepPopClick("放弃", hasVouchers);
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite")).setRightBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$showExitDialog$2
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CJPayCommonDialog cJPayCommonDialog2 = this.this$0.mCommonDialog;
                if (cJPayCommonDialog2 != null) {
                    cJPayCommonDialog2.dismiss();
                }
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).walletCashierMethodKeepPopClick("继续支付", hasVouchers);
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite")));
        if (isFinishing() || (cJPayCommonDialog = this.mCommonDialog) == null || cJPayCommonDialog.isShowing()) {
            return;
        }
        CJPayCommonDialog cJPayCommonDialog2 = this.mCommonDialog;
        if (cJPayCommonDialog2 == null) {
            l.a();
        }
        cJPayCommonDialog2.show();
        walletCashierMethodKeepPopShow(hasVouchers);
    }

    private final void walletCashierMethodKeepPopShow(boolean hasVouchers) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_discount", hasVouchers ? 1 : 0);
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_method_keep_pop_show", jSONObject);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walletCashierMethodKeepPopClick(String buttonName, boolean hasVouchers) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_name", buttonName);
            jSONObject.put("is_discount", hasVouchers ? 1 : 0);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_method_keep_pop_click", jSONObject);
    }

    private final void setInsufficientCardId(String cardId) {
        ArrayList<String> arrayList;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(cardId, CharSequence.class, "com.byted.broadcast.lite")) || (arrayList = ShareData.insufficientCardIds) == null) {
            return;
        }
        arrayList.add(0, cardId);
    }

    private final void finishOtherCounterActivity() {
        if (ShareData.counterActivities != null) {
            Iterator<Activity> it = ShareData.counterActivities.iterator();
            while (it.hasNext()) {
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(it.next(), Activity.class, "com.byted.broadcast.lite");
                if (activity != null && !activity.isFinishing()) {
                    activity.finish();
                    if (((CJPayCounterActivity) ZeusTransformUtils.preCheckCast(activity, CJPayCounterActivity.class, "com.byted.broadcast.lite")).mFromDyOuter) {
                        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJOuterPayFinishedEvent(1, null, 2, null), BaseEvent.class, "com.byted.broadcast.lite"));
                    } else {
                        CJPayCallBackCenter.getInstance().notifyPayResult();
                    }
                }
            }
            ShareData.counterActivities.clear();
        }
        ShareData.counterActivities.add(this);
    }

    public final void showTipsDailog(IconTips tips) {
        new CJPayTipsDialog((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), 0, 2, null).setData(tips).show();
        CJPayCommonParamsBuildUtils.Companion companion = CJPayCommonParamsBuildUtils.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        if (tips != null) {
            jSONObject.put("error_code", TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(tips.error_code, CharSequence.class, "com.byted.broadcast.lite")) ? "0" : tips.error_code);
            jSONObject.put("error_message", TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(tips.error_code, CharSequence.class, "com.byted.broadcast.lite")) ? "正常" : tips.error_message);
        }
        companion.onEvent("wallet_cashier_incomeinfo_pop_imp", jSONObject);
    }

    public final boolean showOuterPayRiskInfoDialog(final String activityInfo, View.OnClickListener rightClickListener) {
        final View.OnClickListener onClickListener = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(rightClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        l.d(activityInfo, "activityInfo");
        if (!this.mFromDyOuter || this.mHasShowRiskDialog || ShareData.checkoutResponseBean == null || ShareData.checkoutResponseBean.data.cashdesk_show_conf.popup_info.isEmpty()) {
            return false;
        }
        this.mHasShowRiskDialog = true;
        CJPayCommonDialog initDialog = CJPayDialogUtils.initDialog(CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite")).setTitle(ShareData.checkoutResponseBean.data.cashdesk_show_conf.popup_info.title).setSubTitle(ShareData.checkoutResponseBean.data.cashdesk_show_conf.popup_info.content).setLeftBtnStr(getString(ZeusTransformUtils.mapRes(R.string.cj_pay_return, "string", "cj_pay_return"))).setRightBtnStr(getString(ZeusTransformUtils.mapRes(R.string.cj_pay_exit_casher_continue_pay, "string", "cj_pay_exit_casher_continue_pay"))).setSingleBtnStr("").setLeftBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$showOuterPayRiskInfoDialog$1
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).dismissDialogAndLogClickEvent(activityInfo, "0");
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).closeAll();
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite")).setRightBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this, activityInfo, onClickListener) { // from class: com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity$showOuterPayRiskInfoDialog$2
            final /* synthetic */ String $activityInfo;
            final /* synthetic */ View.OnClickListener $rightClickListener;
            final /* synthetic */ CJPayCounterActivity this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                CJPayCounterActivity cJPayCounterActivity = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJPayCounterActivity.class, "com.byted.broadcast.lite");
                View.OnClickListener onClickListener2 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
                this.this$0 = cJPayCounterActivity;
                this.$rightClickListener = onClickListener2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).dismissDialogAndLogClickEvent(this.$activityInfo, "1");
                View.OnClickListener onClickListener2 = this.$rightClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view);
                }
            }
        }, View.OnClickListener.class, "com.byted.broadcast.lite")).setSingleBtnListener(null).setWidth(270).setHeight(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED).setLeftBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setLeftBtnBold(false).setRightBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setRightBtnBold(false).setSingleBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setSingleBtnBold(false).setThemeResId(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_With_Layer, "style", "CJ_Pay_Dialog_With_Layer")));
        this.mOuterPayRiskDialog = initDialog;
        if (initDialog != null) {
            if (initDialog != null) {
                initDialog.show();
            }
            uploadRiskControlPopImpClick(activityInfo);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialogAndLogClickEvent(String activityInfo, String buttonName) {
        CJPayCommonDialog cJPayCommonDialog = this.mOuterPayRiskDialog;
        if (cJPayCommonDialog != null && cJPayCommonDialog != null) {
            cJPayCommonDialog.dismiss();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_name", buttonName);
            jSONObject.put("activity_info", activityInfo);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_riskcontrol_pop_click", jSONObject);
    }

    private final void uploadRiskControlPopImpClick(String activityInfo) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_info", activityInfo);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_riskcontrol_pop_imp", jSONObject);
    }

    private final void uploadKeepPopClickLog(String buttonName) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("button_name", buttonName);
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_keep_pop_click", jSONObject);
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            this.isBackButtonPressed = true;
        }
        return super.onKeyDown(keyCode, event);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: isBackPressed, reason: from getter */
    public final boolean getIsBackButtonPressed() {
        return this.isBackButtonPressed;
    }

    private final void processCreditPayActivate(String code, String amountStr, String successDesc, String activateFailDesc) {
        int i;
        ShareData.creditPayActivateCode = code;
        int hashCode = code.hashCode();
        Object obj = null;
        if (hashCode != 48) {
            if (hashCode != 1445) {
                if (hashCode == 1446 && code.equals("-3")) {
                    toMethod();
                    if (!(((CharSequence) ZeusTransformUtils.preCheckCast(activateFailDesc, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                        activateFailDesc = null;
                    }
                    if (activateFailDesc == null) {
                        activateFailDesc = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_credit_pay_activate_timeout_tip, "string", "cj_pay_credit_pay_activate_timeout_tip"));
                        l.b(activateFailDesc, "getString(R.string.cj_pa…pay_activate_timeout_tip)");
                    }
                    this.creditPayActivateFailDesc = activateFailDesc;
                    ArrayList<SubPayTypeInfo> arrayList = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
                    l.b(arrayList, "getCJPayPayTypeItemInfo(…fo.sub_pay_type_info_list");
                    Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(next, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                            obj = next;
                            break;
                        }
                    }
                    SubPayTypeInfo subPayTypeInfo = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
                    if (subPayTypeInfo != null) {
                        subPayTypeInfo.status = "0";
                        return;
                    }
                    return;
                }
            } else if (code.equals("-2")) {
                ShareData.creditPayActivateCode = "";
                return;
            }
        } else if (code.equals("0")) {
            try {
                i = Integer.parseInt(amountStr);
            } catch (Exception unused) {
                i = -1;
            }
            if (i < ShareData.tradeConfirmResponseBean.data.pay_params.channel_data.pay_info.real_trade_amount_raw) {
                ShareData.creditPayActivateCode = "-4";
                String string = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_credit_pay_insufficient_tip, "string", "cj_pay_credit_pay_insufficient_tip"));
                l.b(string, "getString(R.string.cj_pa…dit_pay_insufficient_tip)");
                this.creditPayActivateFailDesc = string;
                toMethod();
                ArrayList<SubPayTypeInfo> arrayList2 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
                l.b(arrayList2, "getCJPayPayTypeItemInfo(…fo.sub_pay_type_info_list");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(next2, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                        obj = next2;
                        break;
                    }
                }
                SubPayTypeInfo subPayTypeInfo2 = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
                if (subPayTypeInfo2 != null) {
                    subPayTypeInfo2.status = "0";
                    return;
                }
                return;
            }
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(successDesc, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                successDesc = null;
            }
            if (successDesc == null) {
                successDesc = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_credit_pay_activate_success_toast, "string", "cj_pay_credit_pay_activate_success_toast"));
            }
            CJPayBasicUtils.displayToast((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), successDesc);
            ArrayList<SubPayTypeInfo> arrayList3 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
            l.b(arrayList3, "getCJPayPayTypeItemInfo(…fo.sub_pay_type_info_list");
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList3, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next3 = it3.next();
                if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(next3, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                    obj = next3;
                    break;
                }
            }
            SubPayTypeInfo subPayTypeInfo3 = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
            if (subPayTypeInfo3 != null) {
                subPayTypeInfo3.status = "1";
            }
            getConfirmFragment().executePayConfirmViewOnClick();
            return;
        }
        toMethod();
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(activateFailDesc, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
            activateFailDesc = null;
        }
        if (activateFailDesc == null) {
            activateFailDesc = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_credit_pay_activate_fail_tip, "string", "cj_pay_credit_pay_activate_fail_tip"));
            l.b(activateFailDesc, "getString(R.string.cj_pa…it_pay_activate_fail_tip)");
        }
        this.creditPayActivateFailDesc = activateFailDesc;
        ArrayList<SubPayTypeInfo> arrayList4 = ShareData.getCJPayPayTypeItemInfo().paytype_info.sub_pay_type_sum_info.sub_pay_type_info_list;
        l.b(arrayList4, "getCJPayPayTypeItemInfo(…fo.sub_pay_type_info_list");
        Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(arrayList4, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next4 = it4.next();
            if (l.a(((SubPayTypeInfo) ZeusTransformUtils.preCheckCast(next4, SubPayTypeInfo.class, "com.byted.broadcast.lite")).sub_pay_type, "credit_pay")) {
                obj = next4;
                break;
            }
        }
        SubPayTypeInfo subPayTypeInfo4 = (SubPayTypeInfo) ZeusTransformUtils.preCheckCast(obj, SubPayTypeInfo.class, "com.byted.broadcast.lite");
        if (subPayTypeInfo4 != null) {
            subPayTypeInfo4.status = "0";
        }
    }

    private final void logCashierImpFailed(String errorCode, String errorMsg) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", errorCode);
            CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_imp_failed", jSONObject.put("error_msg", errorMsg));
        } catch (Exception unused) {
        }
    }
}
