package com.android.ttcjpaysdk.ttcjpayapi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.CJPayPageLoadTrace;
import com.android.ttcjpaysdk.base.CJPayPerformance;
import com.android.ttcjpaysdk.base.SourceManager;
import com.android.ttcjpaysdk.base.TTCJPayBaseUtils;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayNetworkErrorAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.framework.event.CJPayMiniAppCallbackEvent;
import com.android.ttcjpaysdk.base.framework.event.ErrorNetworkRefresh;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.serverevent.mssdk.CJPayMSSDKConstant;
import com.android.ttcjpaysdk.base.serverevent.mssdk.CJPayMSSDKManager;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayAliPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayAlipayAuthService;
import com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayFastPayService;
import com.android.ttcjpaysdk.base.service.ICJPayFingerprintService;
import com.android.ttcjpaysdk.base.service.ICJPayFrontBindCardService;
import com.android.ttcjpaysdk.base.service.ICJPayFrontCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayFrontMyBankCardService;
import com.android.ttcjpaysdk.base.service.ICJPayGeckoService;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService;
import com.android.ttcjpaysdk.base.service.ICJPayMultiProcessService;
import com.android.ttcjpaysdk.base.service.ICJPayOCRService;
import com.android.ttcjpaysdk.base.service.ICJPayRealNameAuthService;
import com.android.ttcjpaysdk.base.service.ICJPayRechargeService;
import com.android.ttcjpaysdk.base.service.ICJPayServiceRetCallBack;
import com.android.ttcjpaysdk.base.service.ICJPayWXPaymentService;
import com.android.ttcjpaysdk.base.service.ICJPayWithdrawService;
import com.android.ttcjpaysdk.base.service.IFastPayFailureCallback;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.base.service.bean.H5SchemeParamBuilder;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.settings.abtest.CJPayABExperimentKt;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.android.ttcjpaysdk.base.utils.CJPayThreadUtils;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay;
import com.android.ttcjpaysdk.util.CJDegradeUtils;
import com.android.ttcjpaysdk.util.CJPayPreLoadUtils;
import com.bytedance.dataplatform.ExperimentManager;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.k;
import kotlin.t;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: TTCJPayUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ê\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u0082\u00022\u00020\u0001:\u0002\u0082\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J$\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J.\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ&\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u0010J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0010J\u0006\u0010%\u001a\u00020\u0010J\u0012\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u0012H\u0002J(\u0010'\u001a\u00020\u00102\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\u0012H\u0007J\u001e\u0010-\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u000200J\u0006\u00101\u001a\u00020\u0010J\u000e\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020)J\u0006\u00104\u001a\u00020\u0010J\u0006\u00105\u001a\u00020\u0010J\u000e\u00106\u001a\u00020\u00102\u0006\u00103\u001a\u00020)J2\u00107\u001a\u00020\u00102\b\u00108\u001a\u0004\u0018\u00010\u00122\u0006\u00109\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\n2\u0006\u0010<\u001a\u000200H\u0002J\u0006\u0010=\u001a\u00020\u0012J\u001a\u0010>\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010@0?J\u0006\u0010A\u001a\u00020\u0012J\u0012\u0010B\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010C\u001a\u00020\bH\u0002J,\u0010D\u001a&\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010Ej\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u0001`FH\u0002J\u0006\u0010G\u001a\u00020\u0012J&\u0010H\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\u0006\u0010 \u001a\u00020IJ\u001a\u0010J\u001a\u00020\u00102\b\u00109\u001a\u0004\u0018\u00010\u00122\u0006\u0010:\u001a\u00020\u0012H\u0002J\u0006\u0010K\u001a\u00020\u0010J\u0006\u0010L\u001a\u00020\u0010J\u0010\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u0012H\u0002J.\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u00122\b\u0010Q\u001a\u0004\u0018\u00010\u00122\b\u0010R\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0002J\u0006\u0010S\u001a\u00020\u0010J.\u0010T\u001a\u00020\u00102\b\u0010U\u001a\u0004\u0018\u00010\u00122\b\u0010V\u001a\u0004\u0018\u00010\u00122\b\u0010W\u001a\u0004\u0018\u00010\u00122\b\u0010X\u001a\u0004\u0018\u00010\u0012J8\u0010T\u001a\u00020\u00102\b\u0010U\u001a\u0004\u0018\u00010\u00122\b\u0010V\u001a\u0004\u0018\u00010\u00122\b\u0010W\u001a\u0004\u0018\u00010\u00122\b\u0010X\u001a\u0004\u0018\u00010\u00122\b\u0010Y\u001a\u0004\u0018\u00010\u0012J\u000e\u0010Z\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u0012J\u0018\u0010Z\u001a\u00020\u00102\u0006\u0010[\u001a\u00020\u00122\u0006\u0010\\\u001a\u00020)H\u0002J6\u0010]\u001a\u00020\u00102\b\u0010U\u001a\u0004\u0018\u00010\u00122\b\u0010^\u001a\u0004\u0018\u0001002\b\u0010_\u001a\u0004\u0018\u0001002\u0006\u0010`\u001a\u00020)2\b\u0010a\u001a\u0004\u0018\u00010\u0012J:\u0010b\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010U\u001a\u00020\u00122\u0006\u0010`\u001a\u00020)2\u0006\u0010c\u001a\u00020\n2\u0006\u0010d\u001a\u00020\u00122\u0006\u0010e\u001a\u00020)H\u0007J.\u0010b\u001a\u00020\u00102\u0006\u0010U\u001a\u00020\u00122\u0006\u0010`\u001a\u00020)2\u0006\u0010c\u001a\u00020\n2\u0006\u0010d\u001a\u00020\u00122\u0006\u0010e\u001a\u00020)J\u0010\u0010f\u001a\u00020\u00102\b\u0010g\u001a\u0004\u0018\u00010hJ\u0018\u0010f\u001a\u00020\u00102\u0006\u0010i\u001a\u00020\u00122\b\u0010g\u001a\u0004\u0018\u00010hJ.\u0010j\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u00122\u0006\u0010 \u001a\u00020lJ>\u0010j\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\u00122\u0006\u0010n\u001a\u00020\u00122\u0006\u0010 \u001a\u00020lJF\u0010j\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00122\u0006\u0010k\u001a\u00020\u00122\u0006\u0010m\u001a\u00020\u00122\u0006\u0010n\u001a\u00020\u00122\u0006\u0010o\u001a\u00020\u00122\u0006\u0010 \u001a\u00020lJ:\u0010p\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010q\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010rH\u0007J@\u0010s\u001a\u00020\u00102\b\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010u\u001a\u00020)2\b\u0010v\u001a\u0004\u0018\u00010\u00122\b\u0010w\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010xJO\u0010s\u001a\u00020\u00102\b\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010u\u001a\u00020)2\b\u0010v\u001a\u0004\u0018\u00010\u00122\b\u0010w\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010y\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010x¢\u0006\u0002\u0010zJJ\u0010s\u001a\u00020\u00102\b\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010u\u001a\u00020)2\b\u0010v\u001a\u0004\u0018\u00010\u00122\b\u0010w\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010&\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010xJY\u0010s\u001a\u00020\u00102\b\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010u\u001a\u00020)2\b\u0010v\u001a\u0004\u0018\u00010\u00122\b\u0010w\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010&\u001a\u0004\u0018\u00010\u00122\b\u0010y\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010x¢\u0006\u0002\u0010{J@\u0010|\u001a\u00020\u00102\b\u0010t\u001a\u0004\u0018\u00010\u00122\u0006\u0010u\u001a\u00020)2\b\u0010v\u001a\u0004\u0018\u00010\u00122\b\u0010w\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010 \u001a\u0004\u0018\u00010xJ2\u0010}\u001a\u0004\u0018\u00010\u00002\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010~\u001a\u0004\u0018\u00010\u00122\b\u0010\u007f\u001a\u0004\u0018\u00010\u0012H\u0007J=\u0010}\u001a\u0004\u0018\u00010\u00002\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010~\u001a\u0004\u0018\u00010\u00122\b\u0010\u007f\u001a\u0004\u0018\u00010\u00122\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0012H\u0007J>\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010+\u001a\u0004\u0018\u00010\u00122\b\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010~\u001a\u0004\u0018\u00010\u00122\b\u0010\u007f\u001a\u0004\u0018\u00010\u00122\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0012H\u0007J\t\u0010\u0082\u0001\u001a\u00020\u0000H\u0007J\u0007\u0010\u0083\u0001\u001a\u00020\u0010J\u0007\u0010\u0084\u0001\u001a\u00020\u0010J\t\u0010\u0085\u0001\u001a\u00020\u0010H\u0007J\u0007\u0010\u0086\u0001\u001a\u00020\u0010J\t\u0010\u0087\u0001\u001a\u00020\u0010H\u0002J\t\u0010\u0088\u0001\u001a\u00020\u0010H\u0002J\u0011\u0010\u0089\u0001\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010\u0012J\u001e\u0010\u008a\u0001\u001a\u00020\u00002\u0015\u0010\u008b\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020)\u0018\u00010?J\u0011\u0010\u008c\u0001\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\u0012J\u0011\u0010\u008d\u0001\u001a\u00020\u00002\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001J\u0014\u0010\u0090\u0001\u001a\u00020\u00002\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0012H\u0007J\u0011\u0010\u0092\u0001\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0015\u0010\u0093\u0001\u001a\u00020\u00002\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0007J\u0012\u0010\u0096\u0001\u001a\u00020\u00002\u0007\u0010\u0097\u0001\u001a\u00020\u0012H\u0007J\u0011\u0010\u0098\u0001\u001a\u00020\u00002\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u00002\b\u0010R\u001a\u0004\u0018\u00010\u0012J\u0015\u0010\u009c\u0001\u001a\u00020\u00002\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001H\u0007J0\u0010\u009f\u0001\u001a\u00020\u00002'\u0010 \u0001\u001a\"\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010Ej\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u0001`FJ\u0015\u0010¡\u0001\u001a\u0004\u0018\u00010\u00002\n\u0010¢\u0001\u001a\u0005\u0018\u00010£\u0001J\u0010\u0010¤\u0001\u001a\u00020\u00102\u0007\u0010¥\u0001\u001a\u00020\nJ\u0011\u0010¦\u0001\u001a\u00020\u00002\b\u0010§\u0001\u001a\u00030¨\u0001J\u0012\u0010©\u0001\u001a\u00020\u00002\u0007\u0010ª\u0001\u001a\u00020)H\u0002J\u0010\u0010«\u0001\u001a\u00020\u00002\u0007\u0010¬\u0001\u001a\u00020\nJ\u0010\u0010\u00ad\u0001\u001a\u00020\u00002\u0007\u0010 \u001a\u00030®\u0001J\u0011\u0010¯\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0012\u0010°\u0001\u001a\u00020\u00102\t\u0010±\u0001\u001a\u0004\u0018\u00010\u0012J\u0012\u0010²\u0001\u001a\u00020\u00002\t\u0010³\u0001\u001a\u0004\u0018\u00010\u0012J\u0012\u0010´\u0001\u001a\u00020\u00002\u0007\u0010µ\u0001\u001a\u00020\nH\u0007J\u0012\u0010¶\u0001\u001a\u00020\u00002\u0007\u0010·\u0001\u001a\u00020\nH\u0007J\u0012\u0010¸\u0001\u001a\u00020\u00002\u0007\u0010¹\u0001\u001a\u00020\nH\u0007J\u0010\u0010º\u0001\u001a\u00020\u00002\u0007\u0010»\u0001\u001a\u00020\nJ\u0010\u0010¼\u0001\u001a\u00020\u00002\u0007\u0010½\u0001\u001a\u00020\nJ\u0010\u0010¾\u0001\u001a\u00020\u00002\u0007\u0010¿\u0001\u001a\u00020\nJ\u0012\u0010À\u0001\u001a\u00020\u00002\t\u0010Á\u0001\u001a\u0004\u0018\u00010\u0012J!\u0010Â\u0001\u001a\u00020\u0000\"\u0005\b\u0000\u0010Ã\u00012\u0011\u0010Ä\u0001\u001a\f\u0012\u0005\u0012\u0003HÃ\u0001\u0018\u00010Å\u0001J\u001e\u0010Æ\u0001\u001a\u00020\u00002\u0015\u0010Ç\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010?J\u0011\u0010È\u0001\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0012J\u0013\u0010É\u0001\u001a\u00020\u00002\n\u0010Ê\u0001\u001a\u0005\u0018\u00010Ë\u0001J\u0010\u0010Ì\u0001\u001a\u00020\u00002\u0007\u0010Í\u0001\u001a\u00020\nJ\u0013\u0010Î\u0001\u001a\u00020\u00002\n\u0010Ä\u0001\u001a\u0005\u0018\u00010Ï\u0001J\u0013\u0010Ð\u0001\u001a\u00020\u00102\n\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ò\u0001J\u0013\u0010Ó\u0001\u001a\u00020\u00002\n\u0010Ô\u0001\u001a\u0005\u0018\u00010Õ\u0001J\u0015\u0010Ö\u0001\u001a\u00020\u00002\n\u0010×\u0001\u001a\u0005\u0018\u00010Ø\u0001H\u0007J\u0013\u0010Ù\u0001\u001a\u00020\u00002\n\u0010Ú\u0001\u001a\u0005\u0018\u00010Û\u0001J\u0013\u0010Ü\u0001\u001a\u00020\u00002\b\u0010Ý\u0001\u001a\u00030Þ\u0001H\u0002J\u0011\u0010ß\u0001\u001a\u00020\u00002\b\u0010à\u0001\u001a\u00030á\u0001J \u0010â\u0001\u001a\u00020\u00002\u0017\u0010ã\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010?J!\u0010ä\u0001\u001a\u00020\u00002\u0018\u0010å\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010æ\u0001J\u0010\u0010ç\u0001\u001a\u00020\u00002\u0007\u0010è\u0001\u001a\u00020)J\u0012\u0010é\u0001\u001a\u00020\u00002\u0007\u0010ê\u0001\u001a\u00020)H\u0007J\u0011\u0010ë\u0001\u001a\u00020\u00002\b\u0010ì\u0001\u001a\u00030í\u0001J\u0010\u0010î\u0001\u001a\u00020\u00002\u0007\u0010ï\u0001\u001a\u00020\u0012J\u0013\u0010ð\u0001\u001a\u00020\u00002\n\u0010Ä\u0001\u001a\u0005\u0018\u00010ñ\u0001J\u0012\u0010ò\u0001\u001a\u00020\u00002\t\u0010ó\u0001\u001a\u0004\u0018\u000100J\u0012\u0010ô\u0001\u001a\u00020\u00002\t\u0010õ\u0001\u001a\u0004\u0018\u00010\u0012J\"\u0010ö\u0001\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010÷\u0001\u001a\u00030ø\u00012\u0007\u0010 \u001a\u00030Þ\u0001J\u0012\u0010ù\u0001\u001a\u00020\u00102\u0007\u0010ú\u0001\u001a\u00020\u0012H\u0007J\u0010\u0010û\u0001\u001a\u00020\u00102\u0007\u0010ú\u0001\u001a\u00020\u0012J\u0012\u0010ü\u0001\u001a\u00020\u00002\u0007\u0010ý\u0001\u001a\u00020)H\u0007J(\u0010þ\u0001\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\t\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00122\u0006\u0010u\u001a\u00020)H\u0002J.\u0010\u0080\u0002\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0081\u0002\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J8\u0010\u0080\u0002\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0081\u0002\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0083\u0002"}, d2 = {"Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayUtils;", "", "()V", "generalPayCallback", "Lcom/android/ttcjpaysdk/ttcjpayapi/IGeneralPay;", "hostInfo", "Lcom/android/ttcjpaysdk/base/CJPayHostInfo;", "mReleaseAllCallBack", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayReleaseAll;", "remoteDataHasInit", "", "getRemoteDataHasInit", "()Z", "setRemoteDataHasInit", "(Z)V", "addTrackInfo", "", "ext", "", "aliPay", "context", "Landroid/content/Context;", "data", "onPayResultCallback", "Lcom/android/ttcjpaysdk/base/service/ICJPayBasisPaymentService$OnPayResultCallback;", "onResultCallback", "Lcom/android/ttcjpaysdk/base/service/ICJPayBasisPaymentService$OnResultCallback;", "authAlipay", "activity", "Landroid/app/Activity;", "authInfo", "isShowLoading", "callback", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayAlipayAuthCallback;", "bdPay", "closeSDK", "doRefreshOnNetworkError", "execute", "from", "executeAggregatePayment", "amount", "", "tradeName", CJOuterPayManager.KEY_APP_ID, "merchantId", "executeCloseAndCallback", "method", "params", "Lorg/json/JSONObject;", "executeWithdraw", "fastPay", "heightInPx", "fastPayHideLoading", "fastPayOnlySendRequest", "fastPayShowLoading", "frontPay", "tradeInfo", "source", "bindCardInfo", "closeWebview", "frontInfo", "getBioType", "getCJPayXBridgeMethods", "", "Ljava/lang/Class;", "getJailBreak", "getOnPayResultCallback", "getReleaseAllCallBack", "getRequestParamsMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getSDKVersion", "handleXBridgeMethod", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "independentBindCard", "init", "initMini", "logCallExecute", "eventName", "monitorCounterParams", "counterType", "aid", "did", "myBankCard", "openH5", "url", "title", "isTransTitleBar", "statusBarColor", "backButtonColor", "openH5ByScheme", "scheme", "callbackId", "openH5CashDesk", "orderInfo", "channelInfo", "payCashDeskType", "navigationBarColor", "openH5ModalView", "enableAnim", "bgColor", "showLoading", "openOCR", "callBack", "Lcom/android/ttcjpaysdk/base/service/ICJPayServiceRetCallBack;", "rule", "openRealNameAuth", "eventTrack", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayRealNameAuthCallback;", "theme", "scene", "style", "openRealNameSetPassword", "channelOrderInfo", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayRealNamePasswordCallback;", "pay", "sdkInfo", NotificationCompat.CATEGORY_SERVICE, "subWay", "referer", "Lcom/android/ttcjpaysdk/ttcjpayapi/IH5PayCallback;", "needOriginErrorCode", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/android/ttcjpaysdk/ttcjpayapi/IH5PayCallback;)V", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/android/ttcjpaysdk/ttcjpayapi/IH5PayCallback;)V", "payFromSubProcess", "preLoadCheckoutCounterData", "uId", "firstDefaultPayType", "exts", "preLoadCheckoutCounterDataForH5", "privateFetchSettings", "recharge", "registerCJPayXbridge", "releaseAll", "releaseAllFromSubProcess", "releaseHostInfo", "releaseService", "setAid", "setAnimationResourceMap", "animationResourceMap", "setAppId", "setBlockDialog", "blockDialog", "Lcom/android/ttcjpaysdk/ttcjpayapi/IBlockDialog;", "setBoeEnv", "value", "setContext", "setCustomActionListener", "customActionListener", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICustomActionListener;", "setCustomUA", "ua", "setCustomerServiceCallback", "customerServiceCallback", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICustomerServiceCallback;", "setDid", "setEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayEvent;", "setExtraHeaderMap", "extraHeaderMap", "setFaceLive", "faceLive", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayDoFaceLive;", "setFollowSystemTheme", "isFollow", "setFontScale", "fontScale", "", "setFromFastPay", "fromFastPayType", "setGameNewStyle", "isNewGameStyle", "setH5NotificationCallback", "Lcom/android/ttcjpaysdk/ttcjpayapi/IH5NotificationCallback;", "setHostInfo", "setInheritTheme", "inheritTheme", "setIntegratedHostDomain", "integratedDomain", "setIsAggregatePayment", "isPreload", "setIsBalancePaymentExposed", "isExposed", "setIsHideStatusBar", "isHide", "setIsTransCheckoutCounterActivityWhenLoading", "isTransCheckoutCounterActivityWhenLoading", "setIsUsingGecko", "isUsingGecko", "setIsUsingTTNet", "isUsingTTNet", "setLanguageTypeStr", "languageTypeStr", "setLoadingAdapter", "T", "adapter", "Lcom/android/ttcjpaysdk/base/adapter/TTCJPayLoadingAdapter;", "setLoginToken", "loginTokenMap", "setMerchantId", "setMonitor", "monitor", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayMonitor;", "setNeedLoading", "needLoading", "setNetworkErrorAdapter", "Lcom/android/ttcjpaysdk/base/adapter/TTCJPayNetworkErrorAdapter;", "setNetworkInterceptor", "interceptor", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "setObserver", "observer", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayObserver;", "setOpenSchemeCallback", "openSchemeInterface", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayOpenSchemeInterface;", "setOpenSchemeWithContextCallback", "openSchemeWithContextCallback", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayOpenSchemeWithContextInterface;", "setOuterPayCallback", "outerPayCallback", "Lcom/android/ttcjpaysdk/ttcjpayapi/CJOuterPayCallback;", "setPhoneCarrierService", "phoneCarrierService", "Lcom/android/ttcjpaysdk/ttcjpayapi/ITTCJPayPhoneCarrierService;", "setRequestParams", "requestParams", "setRiskInfoParams", "riskInfoParams", "", "setScreenOrientationType", "screenOrientationType", "setServerType", "type", "setTitleBitmap", "bitmap", "Landroid/graphics/Bitmap;", "setTitleStr", "titleStr", "setToastAdapter", "Lcom/android/ttcjpaysdk/base/adapter/TTCJPayToastAdapter;", "setTrackInfo", "trackInfoJson", "setUid", "uid", "startOuterPay", "uri", "Landroid/net/Uri;", "tradeManager", "smchId", "tradeRecord", "updateLoginStatus", NotificationCompat.CATEGORY_STATUS, "uploadWalletCashierSdk", "payParams", "wxPay", "wxPayType", "Companion", "integrated-api_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TTCJPayUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final g singleInstance$delegate = h.a(k.a, (Function0) ZeusTransformUtils.preCheckCast(TTCJPayUtils$Companion$singleInstance$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));
    private IGeneralPay generalPayCallback;
    private CJPayHostInfo hostInfo;
    private final ICJPayReleaseAll mReleaseAllCallBack;
    private volatile boolean remoteDataHasInit;

    @JvmStatic
    public static final TTCJPayUtils getInstance() {
        return INSTANCE.getInstance();
    }

    public static final TTCJPayUtils getSingleInstance() {
        return INSTANCE.getSingleInstance();
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils preLoadCheckoutCounterData(String appId, String merchantId, String uId, String firstDefaultPayType) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils preLoadCheckoutCounterData(String appId, String merchantId, String uId, String firstDefaultPayType, String exts) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils preLoadCheckoutCounterDataForH5(String appId, String merchantId, String uId, String firstDefaultPayType, String exts) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils privateFetchSettings() {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setCustomUA(String ua) {
        l.d(ua, "ua");
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setIsAggregatePayment(boolean isPreload) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setIsBalancePaymentExposed(boolean isExposed) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setIsHideStatusBar(boolean isHide) {
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils updateLoginStatus(int status) {
        return this;
    }

    private TTCJPayUtils() {
        this.hostInfo = new CJPayHostInfo();
        this.generalPayCallback = (IGeneralPay) ZeusTransformUtils.preCheckCast(new IGeneralPay() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$generalPayCallback$1
            @Override // com.android.ttcjpaysdk.ttcjpayapi.IGeneralPay
            public final void pay(Activity activity, String str, int i, String str2, String str3, String str4, String str5, CJPayHostInfo cJPayHostInfo, IGeneralPay.IGeneralPayCallback iGeneralPayCallback) {
                Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
                final IGeneralPay.IGeneralPayCallback iGeneralPayCallback2 = (IGeneralPay.IGeneralPayCallback) ZeusTransformUtils.wrapperContextForParams(iGeneralPayCallback, IGeneralPay.IGeneralPayCallback.class, "com.byted.broadcast.lite");
                IH5PayCallback iH5PayCallback = new IH5PayCallback(iGeneralPayCallback2) { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$generalPayCallback$1$payCallback$1
                    final /* synthetic */ IGeneralPay.IGeneralPayCallback $callback;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.$callback = (IGeneralPay.IGeneralPayCallback) ZeusTransformUtils.wrapperContextForParams(iGeneralPayCallback2, IGeneralPay.IGeneralPayCallback.class, "com.byted.broadcast.lite");
                    }

                    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
                    public void onResult(int code, String msg) {
                        IGeneralPay.IGeneralPayCallback iGeneralPayCallback3 = this.$callback;
                        if (iGeneralPayCallback3 != null) {
                            iGeneralPayCallback3.onResult(code, msg);
                        }
                    }
                };
                TTCJPayUtils.this.hostInfo = cJPayHostInfo;
                TTCJPayUtils.this.setContext((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"));
                TTCJPayUtils.this.pay(str, i, str2, str3, str4, str5, (IH5PayCallback) ZeusTransformUtils.preCheckCast(iH5PayCallback, IH5PayCallback.class, "com.byted.broadcast.lite"));
            }
        }, IGeneralPay.class, "com.byted.broadcast.lite");
        this.mReleaseAllCallBack = (ICJPayReleaseAll) ZeusTransformUtils.preCheckCast(new ICJPayReleaseAll() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$mReleaseAllCallBack$1
            @Override // com.android.ttcjpaysdk.ttcjpayapi.ICJPayReleaseAll
            public final void onReleaseAll() {
                TTCJPayUtils.INSTANCE.getInstance().releaseAll();
            }
        }, ICJPayReleaseAll.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ TTCJPayUtils(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: TTCJPayUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u0004H\u0007R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayUtils$Companion;", "", "()V", "singleInstance", "Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayUtils;", "singleInstance$annotations", "getSingleInstance", "()Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayUtils;", "singleInstance$delegate", "Lkotlin/Lazy;", "getInstance", "integrated-api_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        static final /* synthetic */ kotlin.c.h[] $$delegatedProperties = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(Companion.class), "singleInstance", "getSingleInstance()Lcom/android/ttcjpaysdk/ttcjpayapi/TTCJPayUtils;")), kotlin.c.h.class, "com.byted.broadcast.lite")};

        @JvmStatic
        public static /* synthetic */ void singleInstance$annotations() {
        }

        public final TTCJPayUtils getSingleInstance() {
            g gVar = TTCJPayUtils.singleInstance$delegate;
            Companion companion = TTCJPayUtils.INSTANCE;
            kotlin.c.h hVar = $$delegatedProperties[0];
            return (TTCJPayUtils) ZeusTransformUtils.preCheckCast(gVar.a(), TTCJPayUtils.class, "com.byted.broadcast.lite");
        }

        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final TTCJPayUtils getInstance() {
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).getSingleInstance();
        }
    }

    public final boolean getRemoteDataHasInit() {
        return this.remoteDataHasInit;
    }

    public final void setRemoteDataHasInit(boolean z) {
        this.remoteDataHasInit = z;
    }

    public final TTCJPayUtils setHostInfo(CJPayHostInfo hostInfo) {
        this.hostInfo = hostInfo;
        return this;
    }

    public final TTCJPayUtils setExtraHeaderMap(HashMap<String, String> extraHeaderMap) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.extraHeaderMap = extraHeaderMap;
        }
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setServerType(int type) {
        CJPayHostInfo.serverType = type;
        return this;
    }

    public final TTCJPayUtils setContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.setContext(context2);
        }
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setGeneralPay(this.generalPayCallback);
        return this;
    }

    public final TTCJPayUtils setFontScale(float fontScale) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.setFontScale(fontScale);
        }
        return this;
    }

    public final TTCJPayUtils setRequestParams(Map<String, String> requestParams) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(requestParams, Map.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.setRequestParams(map);
        }
        return this;
    }

    public final TTCJPayUtils setRiskInfoParams(Map<String, String> riskInfoParams) {
        Map<String, String> map = (Map) ZeusTransformUtils.wrapperContextForParams(riskInfoParams, Map.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.setRiskInfoParams(map);
        }
        return this;
    }

    public final TTCJPayUtils setLanguageTypeStr(String languageTypeStr) {
        CJPayHostInfo.languageTypeStr = languageTypeStr;
        return this;
    }

    public final TTCJPayUtils setLoginToken(Map<String, String> loginTokenMap) {
        CJPayHostInfo.INSTANCE.setLoginToken((Map) ZeusTransformUtils.wrapperContextForParams(loginTokenMap, Map.class, "com.byted.broadcast.lite"));
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setBoeEnv(String value) {
        CJPayHostInfo.boeEnv = value;
        return this;
    }

    public final TTCJPayUtils setMerchantId(String merchantId) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.merchantId = merchantId;
        }
        return this;
    }

    public final TTCJPayUtils setAppId(String appId) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.appId = appId;
        }
        return this;
    }

    public final TTCJPayUtils setUid(String uid) {
        CJPayHostInfo.uid = uid;
        return this;
    }

    public final TTCJPayUtils setAid(String aid) {
        CJPayHostInfo.aid = aid;
        return this;
    }

    public final TTCJPayUtils setDid(String did) {
        CJPayHostInfo.did = did;
        return this;
    }

    public final TTCJPayUtils setTitleStr(String titleStr) {
        l.d(titleStr, "titleStr");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.titleStr = titleStr;
        }
        return this;
    }

    public final TTCJPayUtils setIsUsingTTNet(boolean isUsingTTNet) {
        CJPayHostInfo.isUsingTTNet = isUsingTTNet;
        CJPayNetworkManager.setUsingTTNet(isUsingTTNet);
        return this;
    }

    public final TTCJPayUtils setIsUsingGecko(boolean isUsingGecko) {
        CJPayHostInfo.isUsingGecko = isUsingGecko;
        return this;
    }

    public final TTCJPayUtils setScreenOrientationType(int screenOrientationType) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.mScreenOrientationType = Integer.valueOf(screenOrientationType);
        }
        CJPayHostInfo.screenOrientationType = Integer.valueOf(screenOrientationType);
        return this;
    }

    public final TTCJPayUtils setGameNewStyle(boolean isNewGameStyle) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.isGameNewStyle = isNewGameStyle;
        }
        return this;
    }

    public final TTCJPayUtils setTitleBitmap(Bitmap bitmap) {
        l.d(bitmap, "bitmap");
        CJPayHostInfo.titleBitmap = bitmap;
        return this;
    }

    public final TTCJPayUtils setNeedLoading(boolean needLoading) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.needLoading = needLoading;
        }
        return this;
    }

    public final TTCJPayUtils setIsTransCheckoutCounterActivityWhenLoading(boolean isTransCheckoutCounterActivityWhenLoading) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.isTransCheckoutCounterActivityWhenLoading = isTransCheckoutCounterActivityWhenLoading;
        }
        return this;
    }

    public final void setFollowSystemTheme(boolean isFollow) {
        CJPayHostInfo.isFollowSystemTheme = isFollow;
    }

    public final void setInheritTheme(String inheritTheme) {
        CJPayHostInfo.inheritTheme = inheritTheme;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TTCJPayUtils setFromFastPay(int fromFastPayType) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.fromFastPayType = Integer.valueOf(fromFastPayType);
        }
        return this;
    }

    public final TTCJPayUtils setMonitor(TTCJPayMonitor monitor) {
        TTCJPayMonitor tTCJPayMonitor = (TTCJPayMonitor) ZeusTransformUtils.wrapperContextForParams(monitor, TTCJPayMonitor.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setMonitor(tTCJPayMonitor);
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setEvent(TTCJPayEvent event) {
        TTCJPayEvent tTCJPayEvent = (TTCJPayEvent) ZeusTransformUtils.wrapperContextForParams(event, TTCJPayEvent.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setEvent(tTCJPayEvent);
        return this;
    }

    public final TTCJPayUtils setObserver(TTCJPayObserver observer) {
        TTCJPayObserver tTCJPayObserver = (TTCJPayObserver) ZeusTransformUtils.wrapperContextForParams(observer, TTCJPayObserver.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setObserver(tTCJPayObserver);
        return this;
    }

    public final TTCJPayUtils setFaceLive(TTCJPayDoFaceLive faceLive) {
        TTCJPayDoFaceLive tTCJPayDoFaceLive = (TTCJPayDoFaceLive) ZeusTransformUtils.wrapperContextForParams(faceLive, TTCJPayDoFaceLive.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setFaceLive(tTCJPayDoFaceLive);
        return this;
    }

    public final TTCJPayUtils setBlockDialog(IBlockDialog blockDialog) {
        IBlockDialog iBlockDialog = (IBlockDialog) ZeusTransformUtils.wrapperContextForParams(blockDialog, IBlockDialog.class, "com.byted.broadcast.lite");
        l.d(iBlockDialog, "blockDialog");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setBlockDialog(iBlockDialog);
        return this;
    }

    public final TTCJPayUtils setH5NotificationCallback(IH5NotificationCallback callback) {
        IH5NotificationCallback iH5NotificationCallback = (IH5NotificationCallback) ZeusTransformUtils.wrapperContextForParams(callback, IH5NotificationCallback.class, "com.byted.broadcast.lite");
        l.d(iH5NotificationCallback, "callback");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setH5NotificationCallback(iH5NotificationCallback);
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setCustomActionListener(ICustomActionListener customActionListener) {
        ICustomActionListener iCustomActionListener = (ICustomActionListener) ZeusTransformUtils.wrapperContextForParams(customActionListener, ICustomActionListener.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setCustomActionListener(iCustomActionListener);
        return this;
    }

    public final TTCJPayUtils setPhoneCarrierService(ITTCJPayPhoneCarrierService phoneCarrierService) {
        ITTCJPayPhoneCarrierService iTTCJPayPhoneCarrierService = (ITTCJPayPhoneCarrierService) ZeusTransformUtils.wrapperContextForParams(phoneCarrierService, ITTCJPayPhoneCarrierService.class, "com.byted.broadcast.lite");
        l.d(iTTCJPayPhoneCarrierService, "phoneCarrierService");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setPhoneCarrierService(iTTCJPayPhoneCarrierService);
        return this;
    }

    private final TTCJPayUtils setOuterPayCallback(CJOuterPayCallback outerPayCallback) {
        CJOuterPayCallback cJOuterPayCallback = (CJOuterPayCallback) ZeusTransformUtils.wrapperContextForParams(outerPayCallback, CJOuterPayCallback.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setOuterPayCallback(cJOuterPayCallback);
        return this;
    }

    public final TTCJPayUtils setToastAdapter(TTCJPayToastAdapter adapter) {
        TTCJPayToastAdapter tTCJPayToastAdapter = (TTCJPayToastAdapter) ZeusTransformUtils.wrapperContextForParams(adapter, TTCJPayToastAdapter.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setToastAdapter(tTCJPayToastAdapter);
        return this;
    }

    @Deprecated(message = "this function is deprecated!")
    public final TTCJPayUtils setOpenSchemeCallback(TTCJPayOpenSchemeInterface openSchemeInterface) {
        TTCJPayOpenSchemeInterface tTCJPayOpenSchemeInterface = (TTCJPayOpenSchemeInterface) ZeusTransformUtils.wrapperContextForParams(openSchemeInterface, TTCJPayOpenSchemeInterface.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setOpenSchemeInterface(tTCJPayOpenSchemeInterface);
        return this;
    }

    public final TTCJPayUtils setOpenSchemeWithContextCallback(TTCJPayOpenSchemeWithContextInterface openSchemeWithContextCallback) {
        TTCJPayOpenSchemeWithContextInterface tTCJPayOpenSchemeWithContextInterface = (TTCJPayOpenSchemeWithContextInterface) ZeusTransformUtils.wrapperContextForParams(openSchemeWithContextCallback, TTCJPayOpenSchemeWithContextInterface.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setOpenSchemeWithContextInterface(tTCJPayOpenSchemeWithContextInterface);
        return this;
    }

    public final <T> TTCJPayUtils setLoadingAdapter(TTCJPayLoadingAdapter<T> adapter) {
        TTCJPayLoadingAdapter tTCJPayLoadingAdapter = (TTCJPayLoadingAdapter) ZeusTransformUtils.wrapperContextForParams(adapter, TTCJPayLoadingAdapter.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setLoadingAdapter(tTCJPayLoadingAdapter);
        return this;
    }

    public final TTCJPayUtils setNetworkErrorAdapter(TTCJPayNetworkErrorAdapter adapter) {
        TTCJPayNetworkErrorAdapter tTCJPayNetworkErrorAdapter = (TTCJPayNetworkErrorAdapter) ZeusTransformUtils.wrapperContextForParams(adapter, TTCJPayNetworkErrorAdapter.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setNetworkErrorAdapter(tTCJPayNetworkErrorAdapter);
        return this;
    }

    public final TTCJPayUtils setCustomerServiceCallback(ICustomerServiceCallback customerServiceCallback) {
        ICustomerServiceCallback iCustomerServiceCallback = (ICustomerServiceCallback) ZeusTransformUtils.wrapperContextForParams(customerServiceCallback, ICustomerServiceCallback.class, "com.byted.broadcast.lite");
        l.d(iCustomerServiceCallback, "customerServiceCallback");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setCustomerServiceCallback(iCustomerServiceCallback);
        return this;
    }

    public final TTCJPayUtils setTrackInfo(JSONObject trackInfoJson) {
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setTrackInfo(trackInfoJson);
        return this;
    }

    public final void init() {
        CJPayThreadUtils.getInstance().runOnWorkThread((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$init$1

            /* compiled from: TTCJPayUtils.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
            /* renamed from: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$init$1$1, reason: invalid class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            static final class AnonymousClass1 extends m implements Function0<ab> {
                AnonymousClass1() {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m36invoke();
                    return ab.a;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m36invoke() {
                    ExperimentManager.addExtraParameter(ak.a(t.a("cj_pay_sdk_version", TTCJPayUtils.this.getSDKVersion())));
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                ICJPayReleaseAll mReleaseAllCallBack;
                Context context = CJPayHostInfo.applicationContext;
                if (context != null) {
                    CJPayPerformance.getInstance().init(context);
                    CJPayPerformance.getInstance().initByModule("com.android.ttcjpaysdk.ttcjpayapi");
                    if (ActivityCompat.checkSelfPermission(context, "android.permission.INTERNET") == 0 && ActivityCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
                        mReleaseAllCallBack = TTCJPayUtils.INSTANCE.getInstance().getMReleaseAllCallBack();
                        cJPayCallBackCenter.init(mReleaseAllCallBack);
                        if (!TTCJPayUtils.this.getRemoteDataHasInit()) {
                            TTCJPayUtils.this.setRemoteDataHasInit(true);
                            CJPaySettingsManager.getInstance().fetchNewSettings("newcjpaysdk", CJPayBasicUtils.getSettingsVersion(), null);
                            ICJPayGeckoService iCJPayGeckoService = (ICJPayGeckoService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayGeckoService.class), ICJPayGeckoService.class, "com.byted.broadcast.lite");
                            if (iCJPayGeckoService != null) {
                                iCJPayGeckoService.initWebOffline(CJPayHostInfo.aid, CJPayHostInfo.did, context);
                            }
                        }
                        CJPayABExperimentKt.tryGetWithNoClassDefCatch((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
                        CJPayPreLoadUtils.INSTANCE.getInstance().preLoad();
                        CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_INITIALIZATION_EVENT);
                    }
                }
            }
        }, Runnable.class, "com.byted.broadcast.lite"));
    }

    public final void initMini() {
        Context context = CJPayHostInfo.applicationContext;
        if (context != null && ActivityCompat.checkSelfPermission(context, "android.permission.INTERNET") == 0 && ActivityCompat.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            CJPaySettingsManager.getInstance().fetchNewSettings("newcjpaysdk", CJPayBasicUtils.getSettingsVersion(), null);
        }
    }

    public final void closeSDK() {
        releaseAll();
        TTCJPayBaseUtils.finishAll();
    }

    @Deprecated(message = "this function is deprecated!")
    public final void releaseAll() {
        releaseHostInfo();
        CJPayHostInfo.INSTANCE.release();
        CJPayCallBackCenter.getInstance().release();
        SourceManager.release();
        releaseService();
    }

    private final void releaseService() {
        ICJPayFingerprintService iCJPayFingerprintService = (ICJPayFingerprintService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFingerprintService.class), ICJPayFingerprintService.class, "com.byted.broadcast.lite");
        if (iCJPayFingerprintService != null) {
            iCJPayFingerprintService.release();
        }
    }

    public final void doRefreshOnNetworkError() {
        EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new ErrorNetworkRefresh(), BaseEvent.class, "com.byted.broadcast.lite"));
    }

    public final void setNetworkInterceptor(Interceptor interceptor) {
        CJPayNetworkManager.addTTNetInterceptor((Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, "com.byted.broadcast.lite"));
    }

    public final String getSDKVersion() {
        String realVersion = CJPayBasicUtils.getRealVersion();
        l.b(realVersion, "CJPayBasicUtils.getRealVersion()");
        return realVersion;
    }

    public final String getBioType() {
        String bioTypeInfo = CJPayBasicUtils.getBioTypeInfo();
        l.b(bioTypeInfo, "CJPayBasicUtils.getBioTypeInfo()");
        return bioTypeInfo;
    }

    public final String getJailBreak() {
        String jailBreakInfo = CJPayBasicUtils.getJailBreakInfo();
        l.b(jailBreakInfo, "CJPayBasicUtils.getJailBreakInfo()");
        return jailBreakInfo;
    }

    public final void payFromSubProcess(String sdkInfo, int service, String subWay, String referer, String ext, IH5PayCallback callback) {
        IH5PayCallback iH5PayCallback = (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(callback, IH5PayCallback.class, "com.byted.broadcast.lite");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        cJPayCallBackCenter.setH5PayCallback(iH5PayCallback);
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        ICJPayMultiProcessService iCJPayMultiProcessService = (ICJPayMultiProcessService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayMultiProcessService.class), ICJPayMultiProcessService.class, "com.byted.broadcast.lite");
        if (iCJPayMultiProcessService != null) {
            iCJPayMultiProcessService.pay(context, CJPayHostInfo.INSTANCE.toJson(this.hostInfo), sdkInfo, service, subWay, referer, ext);
        }
        releaseHostInfo();
    }

    public final void releaseAllFromSubProcess() {
        ((ICJPayMultiProcessService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayMultiProcessService.class), ICJPayMultiProcessService.class, "com.byted.broadcast.lite")).stop(CJPayHostInfo.applicationContext);
        releaseAll();
    }

    public final void execute() {
        execute(IGeneralPay.FromNative);
    }

    private final void logCallExecute(String eventName) {
        Map<String, String> requestParams;
        Map<String, String> requestParams2;
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        String str = null;
        String str2 = (cJPayHostInfo == null || (requestParams2 = cJPayHostInfo.getRequestParams()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(requestParams2.get("merchant_id"), String.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        if (cJPayHostInfo2 != null && (requestParams = cJPayHostInfo2.getRequestParams()) != null) {
            str = (String) ZeusTransformUtils.preCheckCast(requestParams.get("app_id"), String.class, "com.byted.broadcast.lite");
        }
        CJPayCallBackCenter.getInstance().onEvent(eventName, CJPayParamsUtils.getCommonLogParams(str2, str));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(1:3)(1:78)|4|(1:6)(1:77)|7|(1:9)(1:76)|10|(1:12)|13|(1:15)(1:75)|16|(3:18|(1:20)(1:66)|(3:22|(1:24)(1:65)|(2:26|(10:43|(1:45)(1:64)|46|(1:48)(1:63)|49|(1:51)|52|(3:54|(1:56)|57)(2:60|(1:62))|58|59)(5:32|33|34|35|(2:37|38)(1:40)))))|67|68|69|70|(1:72)|58|59) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void execute(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils.execute(java.lang.String):void");
    }

    @Deprecated(message = "this function is deprecated!", replaceWith = @ReplaceWith(expression = "execute()", imports = {}))
    public final void executeAggregatePayment(int amount, String tradeName, String appId, String merchantId) {
        l.d(tradeName, "tradeName");
        l.d(appId, CJOuterPayManager.KEY_APP_ID);
        l.d(merchantId, "merchantId");
        execute();
    }

    private final void independentBindCard(String source, String bindCardInfo) {
        ICJPayFrontBindCardService iCJPayFrontBindCardService;
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
        if (context != null) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            if ((cJPayHostInfo2 != null ? cJPayHostInfo2.getRequestParams() : null) != null) {
                CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
                if ((cJPayHostInfo3 != null ? cJPayHostInfo3.getRiskInfoParams() : null) != null) {
                    if (((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, Activity.class) ? context : null, Activity.class, "com.byted.broadcast.lite")) != null && (iCJPayFrontBindCardService = (ICJPayFrontBindCardService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFrontBindCardService.class), ICJPayFrontBindCardService.class, "com.byted.broadcast.lite")) != null) {
                        iCJPayFrontBindCardService.startIndependentFrontBindCardProcess((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), false, source, bindCardInfo, "card_sign", 9, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                    }
                    releaseHostInfo();
                }
            }
        }
        CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_INDEPENDENT_BIND_CARD_REQUEST_PARAMS_ILLEGAL);
        if (resultCode != null) {
            resultCode.notifyPayResult();
        }
        releaseHostInfo();
    }

    public final boolean startOuterPay(Activity activity, Uri uri, CJOuterPayCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        CJOuterPayCallback cJOuterPayCallback = (CJOuterPayCallback) ZeusTransformUtils.wrapperContextForParams(callback, CJOuterPayCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(uri, "uri");
        l.d(cJOuterPayCallback, "callback");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if ((cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null) == null) {
            return false;
        }
        setOuterPayCallback(cJOuterPayCallback);
        ICJPayIntegratedCounterService iCJPayIntegratedCounterService = (ICJPayIntegratedCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayIntegratedCounterService.class), ICJPayIntegratedCounterService.class, "com.byted.broadcast.lite");
        if (iCJPayIntegratedCounterService != null) {
            iCJPayIntegratedCounterService.startOuterPayActivity(activity2, uri, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
        return true;
    }

    public final void openH5CashDesk(String url, JSONObject orderInfo, JSONObject channelInfo, int payCashDeskType, String navigationBarColor) {
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        H5ParamBuilder h5ParamBuilder = new H5ParamBuilder();
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        H5ParamBuilder hostInfo = h5ParamBuilder.setContext(cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null).setUrl(url).setOrderInfo(orderInfo).setChannelInfo(channelInfo).setScreenType(payCashDeskType).setNavigationBarColor(navigationBarColor).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5CashDesk(hostInfo);
        }
        releaseHostInfo();
    }

    public final void bdPay() {
        Map<String, String> requestParams;
        CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.BD_COUNTER, CJPayPageLoadTrace.Section.START);
        String str = CJPayHostInfo.aid;
        String str2 = CJPayHostInfo.did;
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        monitorCounterParams("追光收银台", str, str2, cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
        CJDegradeUtils cJDegradeUtils = CJDegradeUtils.getInstance();
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        String str3 = cJPayHostInfo2 != null ? cJPayHostInfo2.merchantId : null;
        CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
        if (!cJDegradeUtils.isBDCashdeskNeedDegrade(str3, cJPayHostInfo3 != null ? cJPayHostInfo3.appId : null)) {
            CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
        }
        CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
        Context context = cJPayHostInfo4 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo4.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        if (context != null) {
            CJPayHostInfo cJPayHostInfo5 = this.hostInfo;
            if ((cJPayHostInfo5 != null ? cJPayHostInfo5.getRequestParams() : null) != null) {
                CJPayHostInfo cJPayHostInfo6 = this.hostInfo;
                if ((cJPayHostInfo6 != null ? cJPayHostInfo6.getRiskInfoParams() : null) != null) {
                    CJPayHostInfo cJPayHostInfo7 = this.hostInfo;
                    if ((cJPayHostInfo7 != null ? cJPayHostInfo7.getRequestParams() : null) != null) {
                        CJPayHostInfo cJPayHostInfo8 = this.hostInfo;
                        if (cJPayHostInfo8 == null || (requestParams = cJPayHostInfo8.getRequestParams()) == null || !requestParams.isEmpty()) {
                            CJDegradeUtils cJDegradeUtils2 = CJDegradeUtils.getInstance();
                            CJPayHostInfo cJPayHostInfo9 = this.hostInfo;
                            String str4 = cJPayHostInfo9 != null ? cJPayHostInfo9.merchantId : null;
                            CJPayHostInfo cJPayHostInfo10 = this.hostInfo;
                            if (cJDegradeUtils2.isBDCashdeskNeedDegrade(str4, cJPayHostInfo10 != null ? cJPayHostInfo10.appId : null)) {
                                CJDegradeUtils.getInstance().bdPayDegrade(this.hostInfo);
                            } else {
                                ICJPayCounterService iCJPayCounterService = (ICJPayCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayCounterService.class), ICJPayCounterService.class, "com.byted.broadcast.lite");
                                if (iCJPayCounterService != null) {
                                    iCJPayCounterService.startCJPayCheckoutCounterActivity(context, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                                }
                            }
                            releaseHostInfo();
                        }
                        return;
                    }
                    return;
                }
            }
        }
        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
        releaseHostInfo();
    }

    private final void frontPay(String tradeInfo, String source, String bindCardInfo, boolean closeWebview, JSONObject frontInfo) {
        CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.EC_COUNTER, CJPayPageLoadTrace.Section.START);
        CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        if (context != null) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            if ((cJPayHostInfo2 != null ? cJPayHostInfo2.getRiskInfoParams() : null) != null) {
                ICJPayFrontCounterService iCJPayFrontCounterService = (ICJPayFrontCounterService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFrontCounterService.class), ICJPayFrontCounterService.class, "com.byted.broadcast.lite");
                if (l.a("standard", frontInfo.optString("cashier_scene"))) {
                    if (iCJPayFrontCounterService != null) {
                        iCJPayFrontCounterService.startFrontStandardCounterActivity(context, tradeInfo, CJPayHostInfo.INSTANCE.toJson(this.hostInfo), source, bindCardInfo, closeWebview, frontInfo);
                    }
                } else if (iCJPayFrontCounterService != null) {
                    iCJPayFrontCounterService.startFrontETCounterActivity(context, tradeInfo, CJPayHostInfo.INSTANCE.toJson(this.hostInfo), source, bindCardInfo, closeWebview);
                }
                releaseHostInfo();
            }
        }
        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
        releaseHostInfo();
    }

    private final void addTrackInfo(String ext) {
        if (ext != null) {
            try {
                JSONObject optJSONObject = new JSONObject(ext).optJSONObject("track_info");
                CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
                l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
                cJPayCallBackCenter.setTrackInfo(optJSONObject);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0246 A[Catch: Exception -> 0x029d, TryCatch #3 {Exception -> 0x029d, blocks: (B:85:0x0225, B:87:0x023a, B:92:0x0246, B:94:0x0252, B:95:0x0259, B:97:0x0277, B:99:0x027b, B:100:0x028c), top: B:84:0x0225 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0259 A[Catch: Exception -> 0x029d, TryCatch #3 {Exception -> 0x029d, blocks: (B:85:0x0225, B:87:0x023a, B:92:0x0246, B:94:0x0252, B:95:0x0259, B:97:0x0277, B:99:0x027b, B:100:0x028c), top: B:84:0x0225 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pay(java.lang.String r20, int r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback r26) {
        /*
            Method dump skipped, instructions count: 1726
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils.pay(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x031f A[Catch: Exception -> 0x038c, TryCatch #0 {Exception -> 0x038c, blocks: (B:123:0x02eb, B:125:0x0308, B:127:0x0313, B:128:0x0319, B:130:0x031f, B:132:0x0333, B:134:0x0339, B:136:0x0347, B:138:0x035c, B:139:0x0361, B:141:0x0362, B:142:0x0367, B:147:0x036e, B:149:0x037b, B:151:0x0387), top: B:122:0x02eb }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x037b A[Catch: Exception -> 0x038c, TryCatch #0 {Exception -> 0x038c, blocks: (B:123:0x02eb, B:125:0x0308, B:127:0x0313, B:128:0x0319, B:130:0x031f, B:132:0x0333, B:134:0x0339, B:136:0x0347, B:138:0x035c, B:139:0x0361, B:141:0x0362, B:142:0x0367, B:147:0x036e, B:149:0x037b, B:151:0x0387), top: B:122:0x02eb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pay(java.lang.String r18, int r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.Boolean r24, com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback r25) {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils.pay(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback):void");
    }

    private final ICJPayBasisPaymentService.OnPayResultCallback getOnPayResultCallback(final String ext) {
        return (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.preCheckCast(new ICJPayBasisPaymentService.OnPayResultCallback() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$getOnPayResultCallback$1
            @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
            public void onDisplayCMBEnterToast(Context context, String enterInfo) {
            }

            @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
            public void onSuccess(int resultCode) {
                CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
                if (resultCode2 != null) {
                    resultCode2.notifyPayResult();
                }
            }

            @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
            public void onFailure(int resultCode) {
                CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
                if (resultCode2 != null) {
                    resultCode2.notifyPayResult();
                }
            }

            @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
            public void onCancel(int resultCode) {
                CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(resultCode);
                if (resultCode2 != null) {
                    resultCode2.notifyPayResult();
                }
            }

            @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
            public void onShowErrorInfo(Context context, String errorInfo) {
                CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_RESULT_FAILED);
                if (resultCode != null) {
                    resultCode.notifyPayResult();
                }
            }

            @Override // com.android.ttcjpaysdk.base.service.ICJPayBasisPaymentService.OnPayResultCallback
            public void onEvent(String event, String jsonData) {
                l.d(event, NotificationCompat.CATEGORY_EVENT);
                try {
                    if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(ext, CharSequence.class, "com.byted.broadcast.lite"))) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(ext).getJSONObject("track_info");
                    if (jSONObject != null) {
                        jSONObject.put("aid", CJPayHostInfo.aid);
                        jSONObject.put("os_name", "Android" + Build.VERSION.RELEASE);
                        jSONObject.put("app_platform", "native");
                        jSONObject.put("cjpay_sdk_version", CJPayBasicUtils.getRealVersion());
                        jSONObject.put("caijing_source", "");
                        jSONObject.put("params_for_special", "tppp");
                        jSONObject.put("is_chaselight", "1");
                    } else {
                        jSONObject = null;
                    }
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(jsonData, CharSequence.class, "com.byted.broadcast.lite"))) {
                        JSONObject jSONObject2 = new JSONObject(jsonData);
                        if (jSONObject != null) {
                            Iterator<String> keys = jSONObject2.keys();
                            while (keys.hasNext()) {
                                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                                jSONObject.put(str, jSONObject2.get(str));
                            }
                        }
                    }
                    CJPayCallBackCenter.getInstance().onEvent(event, jSONObject);
                } catch (Exception unused) {
                }
            }
        }, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite");
    }

    public final void pay(String sdkInfo, int service, String subWay, String referer, String ext, IH5PayCallback callback) {
        pay(sdkInfo, service, subWay, referer, ext, IGeneralPay.FromNative, (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(callback, IH5PayCallback.class, "com.byted.broadcast.lite"));
        releaseHostInfo();
    }

    public final void pay(String sdkInfo, int service, String subWay, String referer, String ext, Boolean needOriginErrorCode, IH5PayCallback callback) {
        pay(sdkInfo, service, subWay, referer, ext, IGeneralPay.FromNative, needOriginErrorCode, (IH5PayCallback) ZeusTransformUtils.wrapperContextForParams(callback, IH5PayCallback.class, "com.byted.broadcast.lite"));
        releaseHostInfo();
    }

    public final void wxPay(Context context, String data, String wxPayType, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback, ICJPayBasisPaymentService.OnResultCallback onResultCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback2 = (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.wrapperContextForParams(onPayResultCallback, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite");
        ICJPayBasisPaymentService.OnResultCallback onResultCallback2 = (ICJPayBasisPaymentService.OnResultCallback) ZeusTransformUtils.wrapperContextForParams(onResultCallback, ICJPayBasisPaymentService.OnResultCallback.class, "com.byted.broadcast.lite");
        l.d(wxPayType, "wxPayType");
        ICJPayWXPaymentService iCJPayWXPaymentService = (ICJPayWXPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWXPaymentService.class), ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
        if (iCJPayWXPaymentService != null) {
            iCJPayWXPaymentService.pay(context2, data, wxPayType, onPayResultCallback2, onResultCallback2, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        releaseHostInfo();
    }

    public final void aliPay(Context context, String data, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback, ICJPayBasisPaymentService.OnResultCallback onResultCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback2 = (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.wrapperContextForParams(onPayResultCallback, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite");
        ICJPayBasisPaymentService.OnResultCallback onResultCallback2 = (ICJPayBasisPaymentService.OnResultCallback) ZeusTransformUtils.wrapperContextForParams(onResultCallback, ICJPayBasisPaymentService.OnResultCallback.class, "com.byted.broadcast.lite");
        ICJPayAliPaymentService iCJPayAliPaymentService = (ICJPayAliPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAliPaymentService.class, "com.byted.broadcast.lite");
        if (iCJPayAliPaymentService != null) {
            iCJPayAliPaymentService.pay(context2, data, "", onPayResultCallback2, onResultCallback2, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        releaseHostInfo();
    }

    public final void wxPay(Context context, String data, String wxPayType, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback2 = (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.wrapperContextForParams(onPayResultCallback, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite");
        l.d(wxPayType, "wxPayType");
        ICJPayWXPaymentService iCJPayWXPaymentService = (ICJPayWXPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWXPaymentService.class), ICJPayWXPaymentService.class, "com.byted.broadcast.lite");
        if (iCJPayWXPaymentService != null) {
            iCJPayWXPaymentService.pay(context2, data, wxPayType, onPayResultCallback2, null, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        releaseHostInfo();
    }

    public final void aliPay(Context context, String data, ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayBasisPaymentService.OnPayResultCallback onPayResultCallback2 = (ICJPayBasisPaymentService.OnPayResultCallback) ZeusTransformUtils.wrapperContextForParams(onPayResultCallback, ICJPayBasisPaymentService.OnPayResultCallback.class, "com.byted.broadcast.lite");
        ICJPayAliPaymentService iCJPayAliPaymentService = (ICJPayAliPaymentService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAliPaymentService.class, "com.byted.broadcast.lite");
        if (iCJPayAliPaymentService != null) {
            iCJPayAliPaymentService.pay(context2, data, "", onPayResultCallback2, null, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        releaseHostInfo();
    }

    public final void executeWithdraw() {
        CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.WITHDRAW, CJPayPageLoadTrace.Section.START);
        CJDegradeUtils cJDegradeUtils = CJDegradeUtils.getInstance();
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        String str = cJPayHostInfo != null ? cJPayHostInfo.merchantId : null;
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        if (cJDegradeUtils.isWithDrawNeedDegrade(str, cJPayHostInfo2 != null ? cJPayHostInfo2.appId : null)) {
            CJDegradeUtils.getInstance().withDrawDegrade(this.hostInfo);
        } else {
            CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
            Context context = cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
            if (context != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(CJPayHostInfo.did, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(CJPayHostInfo.aid, CharSequence.class, "com.byted.broadcast.lite"))) {
                CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
                if ((cJPayHostInfo4 != null ? cJPayHostInfo4.getRiskInfoParams() : null) != null) {
                    ICJPayWithdrawService iCJPayWithdrawService = (ICJPayWithdrawService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayWithdrawService.class), ICJPayWithdrawService.class, "com.byted.broadcast.lite");
                    if (iCJPayWithdrawService != null) {
                        iCJPayWithdrawService.startCJPayWithdrawActivity(context, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                    }
                    CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
                }
            }
            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
            CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
        }
        releaseHostInfo();
    }

    public final void openH5(String url, String title, String isTransTitleBar, String statusBarColor) {
        openH5(url, title, isTransTitleBar, statusBarColor, null);
    }

    public final void openH5(String url, String title, String isTransTitleBar, String statusBarColor, String backButtonColor) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        if (context != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"))) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            if ((cJPayHostInfo2 != null ? cJPayHostInfo2.getRiskInfoParams() : null) != null) {
                ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
                H5ParamBuilder hostInfo = new H5ParamBuilder().setContext(context).setUrl(url).setTitle(title).setIsTransTitleBar(isTransTitleBar).setStatusBarColor(statusBarColor).setBackButtonColor(backButtonColor).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                if (iCJPayH5Service != null) {
                    iCJPayH5Service.startH5(hostInfo);
                }
                releaseHostInfo();
            }
        }
        CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED).notifyPayResult();
        releaseHostInfo();
    }

    public final void openH5ModalView(String url, int payCashDeskType, boolean enableAnim, String bgColor, int showLoading) {
        l.d(url, "url");
        l.d(bgColor, "bgColor");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        H5ParamBuilder hostInfo = new H5ParamBuilder().setContext(context).setUrl(url).setScreenType(payCashDeskType).setEnableAnim(enableAnim).setModalViewBgcolor(bgColor).setShowLoading(showLoading == 1).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5ModalView(hostInfo);
        }
        releaseHostInfo();
    }

    @Deprecated(message = "this function is deprecated!")
    public final void openH5ModalView(Context context, String url, int payCashDeskType, boolean enableAnim, String bgColor, int showLoading) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(url, "url");
        l.d(bgColor, "bgColor");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        H5ParamBuilder hostInfo = new H5ParamBuilder().setContext(context2).setUrl(url).setScreenType(payCashDeskType).setEnableAnim(enableAnim).setModalViewBgcolor(bgColor).setShowLoading(showLoading == 1).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5ModalView(hostInfo);
        }
        releaseHostInfo();
    }

    private final void openH5ByScheme(String scheme, int callbackId) {
        String str;
        CJPayHostInfo cJPayHostInfo;
        CJPayHostInfo cJPayHostInfo2;
        CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
        Context context = cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        if (context != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(scheme, CharSequence.class, "com.byted.broadcast.lite"))) {
            CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
            if ((cJPayHostInfo4 != null ? cJPayHostInfo4.getRiskInfoParams() : null) != null) {
                Uri parse = Uri.parse(scheme);
                String str2 = "";
                if (parse != null) {
                    str2 = parse.getQueryParameter("merchant_id");
                    str = parse.getQueryParameter("app_id");
                    String queryParameter = parse.getQueryParameter("inherit_theme");
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")) && (cJPayHostInfo2 = this.hostInfo) != null) {
                        cJPayHostInfo2.merchantId = str2;
                    }
                    if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && (cJPayHostInfo = this.hostInfo) != null) {
                        cJPayHostInfo.appId = str;
                    }
                    setInheritTheme(queryParameter);
                } else {
                    str = "";
                }
                if (n.b(scheme, "sslocal://cjpay/bankcardlist", false, 2, (Object) null)) {
                    if (parse != null) {
                        myBankCard();
                    }
                } else if (n.b(scheme, "sslocal://cjpay/bdtopupdesk", false, 2, (Object) null)) {
                    if (parse != null) {
                        setRequestParams((Map) ZeusTransformUtils.preCheckCast(getRequestParamsMap(), Map.class, "com.byted.broadcast.lite"));
                        recharge();
                    }
                } else if (n.b(scheme, "sslocal://cjpay/bdwithdrawaldesk", false, 2, (Object) null)) {
                    if (parse != null) {
                        setRequestParams((Map) ZeusTransformUtils.preCheckCast(getRequestParamsMap(), Map.class, "com.byted.broadcast.lite"));
                        executeWithdraw();
                    }
                } else if (n.b(scheme, "sslocal://cjpay/quickbindsign", false, 2, (Object) null)) {
                    EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayMiniAppCallbackEvent(CJPayMiniAppCallbackEvent.INSTANCE.getHAS_CARD(), scheme), BaseEvent.class, "com.byted.broadcast.lite"));
                } else if (n.b(scheme, "sslocal://cjpay/bindcardpage", false, 2, (Object) null)) {
                    EventManager.INSTANCE.notify((BaseEvent) ZeusTransformUtils.preCheckCast(new CJPayMiniAppCallbackEvent(CJPayMiniAppCallbackEvent.INSTANCE.getNONE_CARD(), scheme), BaseEvent.class, "com.byted.broadcast.lite"));
                } else {
                    String queryParameter2 = parse != null ? parse.getQueryParameter("enter_from") : null;
                    String queryParameter3 = parse != null ? parse.getQueryParameter("url") : null;
                    ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
                    if (l.a("deeplink", queryParameter2) && iCJPayH5Service != null && !iCJPayH5Service.isWhiteUrl(queryParameter3)) {
                        try {
                            JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(str2, str);
                            commonLogParams.put("url", queryParameter3);
                            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_h5_illegal_from_deep_link", commonLogParams);
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    H5SchemeParamBuilder hostInfo = new H5SchemeParamBuilder().setCallbackId(callbackId).setContext(context).setUrl(scheme).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                    if (iCJPayH5Service != null) {
                        iCJPayH5Service.startH5ByScheme(hostInfo);
                    }
                }
                releaseHostInfo();
            }
        }
        CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_H5_TRIGGER_FAILED);
        if (resultCode != null) {
            resultCode.notifyPayResult();
        }
        releaseHostInfo();
    }

    public final void openH5ByScheme(String scheme) {
        l.d(scheme, "scheme");
        openH5ByScheme(scheme, -1);
    }

    public final void handleXBridgeMethod(Context context, String method, JSONObject params, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(method, "method");
        l.d(params, "params");
        l.d(iCJPayXBridgeCallback, "callback");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.handleXBridgeMethod(context2, method, params, iCJPayXBridgeCallback);
        }
    }

    public final void registerCJPayXbridge() {
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service == null || iCJPayH5Service == null) {
            return;
        }
        iCJPayH5Service.registerXBridgeMethods();
    }

    public final Map<String, Class<? extends Object>> getCJPayXBridgeMethods() {
        Map<String, Class> xBridgeMethods;
        Map<String, Class<? extends Object>> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null && (xBridgeMethods = iCJPayH5Service.getXBridgeMethods()) != null) {
            if (!(!xBridgeMethods.isEmpty())) {
                xBridgeMethods = null;
            }
            if (xBridgeMethods != null) {
                map.putAll(xBridgeMethods);
            }
        }
        return map;
    }

    public final void executeCloseAndCallback(Context context, String method, JSONObject params) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(method, "method");
        l.d(params, "params");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.handleCloseCallback(context2, params);
        }
    }

    private final HashMap<String, String> getRequestParamsMap() {
        HashMap<String, String> hashMap = new HashMap<>();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        map.put("app_id", cJPayHostInfo != null ? cJPayHostInfo.appId : null);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        map2.put("merchant_id", cJPayHostInfo2 != null ? cJPayHostInfo2.merchantId : null);
        return hashMap;
    }

    public final void recharge() {
        CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.RECHARGE, CJPayPageLoadTrace.Section.START);
        CJDegradeUtils cJDegradeUtils = CJDegradeUtils.getInstance();
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        String str = cJPayHostInfo != null ? cJPayHostInfo.merchantId : null;
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        if (cJDegradeUtils.isRechargeNeedDegrade(str, cJPayHostInfo2 != null ? cJPayHostInfo2.appId : null)) {
            CJDegradeUtils.getInstance().rechargeDegrade(this.hostInfo);
        } else {
            CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
            Context context = cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
            if (context != null) {
                CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
                if ((cJPayHostInfo4 != null ? cJPayHostInfo4.getRiskInfoParams() : null) != null) {
                    ICJPayRechargeService iCJPayRechargeService = (ICJPayRechargeService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayRechargeService.class), ICJPayRechargeService.class, "com.byted.broadcast.lite");
                    if (iCJPayRechargeService != null) {
                        iCJPayRechargeService.startCJPayRechargeActivity(context, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                    }
                    CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
                }
            }
            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
            CJPayMSSDKManager.report(CJPayMSSDKConstant.TT_CJ_PAY_CASHDESK_REQUEST_EVENT);
        }
        releaseHostInfo();
    }

    public final void myBankCard() {
        CJDegradeUtils cJDegradeUtils = CJDegradeUtils.getInstance();
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        String str = cJPayHostInfo != null ? cJPayHostInfo.merchantId : null;
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        if (cJDegradeUtils.isMyBankCardListNeedDegrade(str, cJPayHostInfo2 != null ? cJPayHostInfo2.appId : null)) {
            CJDegradeUtils.getInstance().myBankCardListDegrade(this.hostInfo);
        } else {
            CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
            Context context = cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
            if (context != null) {
                CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
                if ((cJPayHostInfo4 != null ? cJPayHostInfo4.getRiskInfoParams() : null) != null) {
                    CJPayPageLoadTrace.getInstance().report(CJPayPageLoadTrace.Page.MY_CARD, CJPayPageLoadTrace.Section.START);
                    ICJPayFrontMyBankCardService iCJPayFrontMyBankCardService = (ICJPayFrontMyBankCardService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFrontMyBankCardService.class), ICJPayFrontMyBankCardService.class, "com.byted.broadcast.lite");
                    if (iCJPayFrontMyBankCardService != null) {
                        iCJPayFrontMyBankCardService.startFrontMyBankCard(context, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
                    }
                }
            }
            CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL).notifyPayResult();
        }
        releaseHostInfo();
    }

    public final void tradeRecord(String smchId) {
        l.d(smchId, "smchId");
        StringBuilder sb = new StringBuilder();
        sb.append(CJPayParamsUtils.getBDServerDomain());
        sb.append("/usercenter/transaction/list?merchant_id=");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        sb.append(cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
        sb.append("&app_id=");
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        sb.append(cJPayHostInfo2 != null ? cJPayHostInfo2.appId : null);
        sb.append("&smch_id=");
        sb.append(smchId);
        String sb2 = sb.toString();
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        H5ParamBuilder h5ParamBuilder = new H5ParamBuilder();
        CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
        H5ParamBuilder hostInfo = h5ParamBuilder.setContext(cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null).setUrl(sb2).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5(hostInfo);
        }
        releaseHostInfo();
    }

    public final void tradeManager(String smchId) {
        l.d(smchId, "smchId");
        StringBuilder sb = new StringBuilder();
        sb.append(CJPayParamsUtils.getBDServerDomain());
        sb.append("/usercenter/paymng?merchant_id=");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        sb.append(cJPayHostInfo != null ? cJPayHostInfo.merchantId : null);
        sb.append("&app_id=");
        CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
        sb.append(cJPayHostInfo2 != null ? cJPayHostInfo2.appId : null);
        sb.append("&smch_id=");
        sb.append(smchId);
        String sb2 = sb.toString();
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        H5ParamBuilder h5ParamBuilder = new H5ParamBuilder();
        CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
        H5ParamBuilder hostInfo = h5ParamBuilder.setContext(cJPayHostInfo3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo3.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null).setUrl(sb2).setHostInfo(CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        if (iCJPayH5Service != null) {
            iCJPayH5Service.startH5(hostInfo);
        }
        releaseHostInfo();
    }

    public final void openRealNameAuth(Activity activity, String merchantId, String appId, String eventTrack, TTCJPayRealNameAuthCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        TTCJPayRealNameAuthCallback tTCJPayRealNameAuthCallback = (TTCJPayRealNameAuthCallback) ZeusTransformUtils.wrapperContextForParams(callback, TTCJPayRealNameAuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(merchantId, "merchantId");
        l.d(appId, CJOuterPayManager.KEY_APP_ID);
        l.d(eventTrack, "eventTrack");
        l.d(tTCJPayRealNameAuthCallback, "callback");
        openRealNameAuth(activity2, merchantId, appId, eventTrack, "auth", "", "", tTCJPayRealNameAuthCallback);
    }

    public final void openRealNameAuth(Activity activity, String merchantId, String appId, String eventTrack, String theme, String scene, TTCJPayRealNameAuthCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        TTCJPayRealNameAuthCallback tTCJPayRealNameAuthCallback = (TTCJPayRealNameAuthCallback) ZeusTransformUtils.wrapperContextForParams(callback, TTCJPayRealNameAuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(merchantId, "merchantId");
        l.d(appId, CJOuterPayManager.KEY_APP_ID);
        l.d(eventTrack, "eventTrack");
        l.d(theme, "theme");
        l.d(scene, "scene");
        l.d(tTCJPayRealNameAuthCallback, "callback");
        openRealNameAuth(activity2, merchantId, appId, eventTrack, theme, scene, "", tTCJPayRealNameAuthCallback);
    }

    public final void openRealNameAuth(Activity activity, String merchantId, String appId, String eventTrack, String theme, String scene, String style, TTCJPayRealNameAuthCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        TTCJPayRealNameAuthCallback tTCJPayRealNameAuthCallback = (TTCJPayRealNameAuthCallback) ZeusTransformUtils.wrapperContextForParams(callback, TTCJPayRealNameAuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(merchantId, "merchantId");
        l.d(appId, CJOuterPayManager.KEY_APP_ID);
        l.d(eventTrack, "eventTrack");
        l.d(theme, "theme");
        l.d(scene, "scene");
        l.d(style, "style");
        l.d(tTCJPayRealNameAuthCallback, "callback");
        ICJPayRealNameAuthService iCJPayRealNameAuthService = (ICJPayRealNameAuthService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayRealNameAuthService.class), ICJPayRealNameAuthService.class, "com.byted.broadcast.lite");
        if (iCJPayRealNameAuthService != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("merchantId", merchantId).put(CJOuterPayManager.KEY_APP_ID, appId).put("theme", theme).put("scene", scene).put("style", style);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            iCJPayRealNameAuthService.startCJPayRealNameAuthActivity((Context) ZeusTransformUtils.preCheckCast(activity2, Context.class, "com.byted.broadcast.lite"), jSONObject.toString(), eventTrack, tTCJPayRealNameAuthCallback, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        releaseHostInfo();
    }

    public final void openOCR(String rule, ICJPayServiceRetCallBack callBack) {
        Map<String, String> riskInfoParams;
        ICJPayServiceRetCallBack iCJPayServiceRetCallBack = (ICJPayServiceRetCallBack) ZeusTransformUtils.wrapperContextForParams(callBack, ICJPayServiceRetCallBack.class, "com.byted.broadcast.lite");
        l.d(rule, "rule");
        ICJPayOCRService iCJPayOCRService = (ICJPayOCRService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayOCRService.class), ICJPayOCRService.class, "com.byted.broadcast.lite");
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        String obj = (cJPayHostInfo == null || (riskInfoParams = cJPayHostInfo.getRiskInfoParams()) == null) ? null : riskInfoParams.toString();
        JSONObject jSONObject = new JSONObject();
        if (iCJPayOCRService != null) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            Context context = cJPayHostInfo2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
            CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
            String str = cJPayHostInfo3 != null ? cJPayHostInfo3.merchantId : null;
            CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
            iCJPayOCRService.startOCR(context, str, cJPayHostInfo4 != null ? cJPayHostInfo4.appId : null, rule, jSONObject.toString(), obj, CJPayHostInfo.INSTANCE.toJson(this.hostInfo), iCJPayServiceRetCallBack);
        }
    }

    public final void openOCR(ICJPayServiceRetCallBack callBack) {
        ICJPayServiceRetCallBack iCJPayServiceRetCallBack = (ICJPayServiceRetCallBack) ZeusTransformUtils.wrapperContextForParams(callBack, ICJPayServiceRetCallBack.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("min_length", 13);
            jSONObject.put("max_length", 23);
        } catch (Exception unused) {
        }
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "rule.toString()");
        openOCR(jSONObject2, iCJPayServiceRetCallBack);
    }

    @Deprecated(message = "this function is deprecated!")
    public final void openRealNameSetPassword(Activity activity, String merchantId, String appId, String channelOrderInfo, TTCJPayRealNamePasswordCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        TTCJPayRealNamePasswordCallback tTCJPayRealNamePasswordCallback = (TTCJPayRealNamePasswordCallback) ZeusTransformUtils.wrapperContextForParams(callback, TTCJPayRealNamePasswordCallback.class, "com.byted.broadcast.lite");
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        if (iCJPayH5Service != null) {
            iCJPayH5Service.openH5SetPassword(activity2, merchantId, appId, channelOrderInfo, tTCJPayRealNamePasswordCallback, CJPayHostInfo.INSTANCE.toJson(this.hostInfo));
        }
        releaseHostInfo();
    }

    public final void authAlipay(Activity activity, String authInfo, boolean isShowLoading, TTCJPayAlipayAuthCallback callback) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        TTCJPayAlipayAuthCallback tTCJPayAlipayAuthCallback = (TTCJPayAlipayAuthCallback) ZeusTransformUtils.wrapperContextForParams(callback, TTCJPayAlipayAuthCallback.class, "com.byted.broadcast.lite");
        l.d(activity2, "activity");
        l.d(authInfo, "authInfo");
        l.d(tTCJPayAlipayAuthCallback, "callback");
        ICJPayAlipayAuthService iCJPayAlipayAuthService = (ICJPayAlipayAuthService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayAliPaymentService.class), ICJPayAlipayAuthService.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(authInfo, CharSequence.class, "com.byted.broadcast.lite")) && iCJPayAlipayAuthService != null) {
            iCJPayAlipayAuthService.authAlipay(activity2, authInfo, isShowLoading, tTCJPayAlipayAuthCallback);
        }
        releaseHostInfo();
    }

    public final void fastPay(int heightInPx) {
        Map<String, String> requestParams;
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        if (context != null) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            if ((cJPayHostInfo2 != null ? cJPayHostInfo2.getRequestParams() : null) != null) {
                CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
                if ((cJPayHostInfo3 != null ? cJPayHostInfo3.getRiskInfoParams() : null) != null) {
                    CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
                    if (cJPayHostInfo4 != null && (requestParams = cJPayHostInfo4.getRequestParams()) != null && !(!requestParams.isEmpty())) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("params_for_special", "tppp");
                        } catch (Exception unused) {
                        }
                        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_illegal_execute_params", jSONObject);
                        CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL);
                        if (resultCode != null) {
                            resultCode.notifyPayResult();
                            return;
                        }
                        return;
                    }
                    ICJPayFastPayService iCJPayFastPayService = (ICJPayFastPayService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFastPayService.class), ICJPayFastPayService.class, "com.byted.broadcast.lite");
                    if (iCJPayFastPayService != null) {
                        CJPayHostInfo cJPayHostInfo5 = this.hostInfo;
                        iCJPayFastPayService.fastPay(context, cJPayHostInfo5 != null ? cJPayHostInfo5.getRequestParams() : null, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY, heightInPx, CJPayHostInfo.INSTANCE.toJson(this.hostInfo), (IFastPayFailureCallback) ZeusTransformUtils.preCheckCast(new IFastPayFailureCallback() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$fastPay$1
                            @Override // com.android.ttcjpaysdk.base.service.IFastPayFailureCallback
                            public void openCommonCashier(int source) {
                                TTCJPayUtils.this.setFromFastPay(source);
                                TTCJPayUtils.this.execute();
                            }
                        }, IFastPayFailureCallback.class, "com.byted.broadcast.lite"));
                        return;
                    }
                    return;
                }
            }
        }
        CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL);
        if (resultCode2 != null) {
            resultCode2.notifyPayResult();
        }
    }

    public final void fastPayShowLoading(int heightInPx) {
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        Context context = cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null;
        if (context == null) {
            CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL);
            if (resultCode != null) {
                resultCode.notifyPayResult();
                return;
            }
            return;
        }
        ICJPayFastPayService iCJPayFastPayService = (ICJPayFastPayService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFastPayService.class), ICJPayFastPayService.class, "com.byted.broadcast.lite");
        if (iCJPayFastPayService != null) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            iCJPayFastPayService.fastPayShowLoading(context, cJPayHostInfo2 != null ? cJPayHostInfo2.getRequestParams() : null, CJPayConstant.TT_CJ_PAY_KEY_FOR_BYTEPAY, heightInPx, CJPayHostInfo.INSTANCE.toJson(this.hostInfo), (IFastPayFailureCallback) ZeusTransformUtils.preCheckCast(new IFastPayFailureCallback() { // from class: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils$fastPayShowLoading$1
                @Override // com.android.ttcjpaysdk.base.service.IFastPayFailureCallback
                public void openCommonCashier(int source) {
                    TTCJPayUtils.this.setFromFastPay(source);
                    TTCJPayUtils.this.execute();
                }
            }, IFastPayFailureCallback.class, "com.byted.broadcast.lite"));
        }
    }

    public final void fastPayHideLoading() {
        ICJPayFastPayService iCJPayFastPayService = (ICJPayFastPayService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFastPayService.class), ICJPayFastPayService.class, "com.byted.broadcast.lite");
        if (iCJPayFastPayService != null) {
            iCJPayFastPayService.fastPayHideLoading();
        }
    }

    public final void fastPayOnlySendRequest() {
        Map<String, String> requestParams;
        CJPayHostInfo cJPayHostInfo = this.hostInfo;
        if ((cJPayHostInfo != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(cJPayHostInfo.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite") : null) != null) {
            CJPayHostInfo cJPayHostInfo2 = this.hostInfo;
            if ((cJPayHostInfo2 != null ? cJPayHostInfo2.getRequestParams() : null) != null) {
                CJPayHostInfo cJPayHostInfo3 = this.hostInfo;
                if ((cJPayHostInfo3 != null ? cJPayHostInfo3.getRiskInfoParams() : null) != null) {
                    CJPayHostInfo cJPayHostInfo4 = this.hostInfo;
                    if (cJPayHostInfo4 != null && (requestParams = cJPayHostInfo4.getRequestParams()) != null && !(!requestParams.isEmpty())) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("params_for_special", "tppp");
                        } catch (Exception unused) {
                        }
                        CJPayCallBackCenter.getInstance().onEvent("wallet_rd_illegal_execute_params", jSONObject);
                        CJPayCallBackCenter resultCode = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL);
                        if (resultCode != null) {
                            resultCode.notifyPayResult();
                            return;
                        }
                        return;
                    }
                    ICJPayFastPayService iCJPayFastPayService = (ICJPayFastPayService) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayFastPayService.class), ICJPayFastPayService.class, "com.byted.broadcast.lite");
                    if (iCJPayFastPayService != null) {
                        CJPayHostInfo cJPayHostInfo5 = this.hostInfo;
                        iCJPayFastPayService.fastPayOnlySendRequest(cJPayHostInfo5 != null ? cJPayHostInfo5.getRequestParams() : null);
                        return;
                    }
                    return;
                }
            }
        }
        CJPayCallBackCenter resultCode2 = CJPayCallBackCenter.getInstance().setResultCode(TTCJPayResult.TT_CJ_PAY_REQUEST_PARAMS_ILLEGAL);
        if (resultCode2 != null) {
            resultCode2.notifyPayResult();
        }
    }

    private final void releaseHostInfo() {
        this.hostInfo = new CJPayHostInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: getReleaseAllCallBack, reason: from getter */
    public final ICJPayReleaseAll getMReleaseAllCallBack() {
        return this.mReleaseAllCallBack;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0097, code lost:
    
        if ((((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, java.lang.CharSequence.class, "com.byted.broadcast.lite")).length() == 0) != false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void monitorCounterParams(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r11 == 0) goto L44
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r3, r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L16
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            if (r3 == 0) goto L44
            if (r12 == 0) goto L44
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r3, r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L2b
            r3 = 1
            goto L2c
        L2b:
            r3 = 0
        L2c:
            if (r3 == 0) goto L44
            if (r13 == 0) goto L44
            java.lang.Class<java.lang.CharSequence> r3 = java.lang.CharSequence.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, r3, r2)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto L40
            r3 = 1
            goto L41
        L40:
            r3 = 0
        L41:
            if (r3 == 0) goto L44
            return
        L44:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.util.List r3 = (java.util.List) r3
            if (r11 == 0) goto L66
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r11, r4, r2)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            int r11 = r11.length()
            if (r11 != 0) goto L63
            r11 = 1
            goto L64
        L63:
            r11 = 0
        L64:
            if (r11 == 0) goto L6b
        L66:
            java.lang.String r11 = "aid"
            r3.add(r11)
        L6b:
            if (r12 == 0) goto L80
            java.lang.Class<java.lang.CharSequence> r11 = java.lang.CharSequence.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r11, r2)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            int r11 = r11.length()
            if (r11 != 0) goto L7d
            r11 = 1
            goto L7e
        L7d:
            r11 = 0
        L7e:
            if (r11 == 0) goto L85
        L80:
            java.lang.String r11 = "did"
            r3.add(r11)
        L85:
            if (r13 == 0) goto L99
            java.lang.Class<java.lang.CharSequence> r11 = java.lang.CharSequence.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r13, r11, r2)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            int r11 = r11.length()
            if (r11 != 0) goto L96
            goto L97
        L96:
            r0 = 0
        L97:
            if (r0 == 0) goto L9e
        L99:
            java.lang.String r11 = "merchantId"
            r3.add(r11)
        L9e:
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lcd
            r11.<init>()     // Catch: java.lang.Exception -> Lcd
            java.lang.String r12 = "counter_type"
            r11.put(r12, r10)     // Catch: java.lang.Exception -> Lcd
            java.lang.String r10 = "missing_params"
            java.lang.Class<java.lang.Iterable> r12 = java.lang.Iterable.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r12, r2)     // Catch: java.lang.Exception -> Lcd
            r0 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch: java.lang.Exception -> Lcd
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 63
            r8 = 0
            java.lang.String r12 = kotlin.collections.s.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lcd
            r11.put(r10, r12)     // Catch: java.lang.Exception -> Lcd
            com.android.ttcjpaysdk.base.CJPayCallBackCenter r10 = com.android.ttcjpaysdk.base.CJPayCallBackCenter.getInstance()     // Catch: java.lang.Exception -> Lcd
            java.lang.String r12 = "wallet_rd_checkout_counter_params_verify"
            r10.onMonitor(r12, r11)     // Catch: java.lang.Exception -> Lcd
        Lcd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils.monitorCounterParams(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    private final String uploadWalletCashierSdk(String ext, String payParams, int service) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        if (ext != null) {
            try {
                if (((CharSequence) ZeusTransformUtils.preCheckCast(ext, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                    jSONObject4 = new JSONObject(ext);
                    JSONObject optJSONObject = jSONObject4.optJSONObject("track_info");
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                    }
                    jSONObject3 = optJSONObject;
                }
            } catch (Exception unused) {
                jSONObject = jSONObject2;
                CJPayCallBackCenter.getInstance().onEvent("wallet_cashier_by_sdk", jSONObject, jSONObject3);
                return ext;
            }
        }
        String optString = jSONObject3.optString("app_id");
        String optString2 = jSONObject3.optString("merchant_id");
        CJPayCallBackCenter.getInstance().setAppId(optString);
        CJPayCallBackCenter.getInstance().setMerchantId(optString2);
        CJPayCallBackCenter.getInstance().setService(String.valueOf(service));
        if (service == 10) {
            jSONObject3.remove("app_id");
            jSONObject3.remove("merchant_id");
            jSONObject4.remove("track_info");
            jSONObject4.put("track_info", jSONObject3);
            ext = jSONObject4.toString();
        }
        jSONObject = CJPayParamsUtils.getCommonLogParams(optString2, optString);
        l.b(jSONObject, "CJPayParamsUtils.getComm…Params(merchantId, appId)");
        try {
            jSONObject.put(NotificationCompat.CATEGORY_SERVICE, service);
            if (payParams == null) {
                payParams = "";
            }
            jSONObject.put("pay_params", payParams);
        } catch (Exception unused2) {
            jSONObject2 = jSONObject;
            jSONObject = jSONObject2;
            CJPayCallBackCenter.getInstance().onEvent("wallet_cashier_by_sdk", jSONObject, jSONObject3);
            return ext;
        }
        CJPayCallBackCenter.getInstance().onEvent("wallet_cashier_by_sdk", jSONObject, jSONObject3);
        return ext;
    }

    public final TTCJPayUtils setAnimationResourceMap(Map<String, Integer> animationResourceMap) {
        CJPayHostInfo.animationResourceMap = (Map) ZeusTransformUtils.wrapperContextForParams(animationResourceMap, Map.class, "com.byted.broadcast.lite");
        return this;
    }

    public final TTCJPayUtils setIntegratedHostDomain(String integratedDomain) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(integratedDomain, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || charSequence.length() == 0) && (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(integratedDomain, CharSequence.class, "com.byted.broadcast.lite"))) && n.b(integratedDomain, "https:", false, 2, (Object) null)) {
            CJPayHostInfo.integratedHostDomain = integratedDomain;
        }
        return this;
    }
}
