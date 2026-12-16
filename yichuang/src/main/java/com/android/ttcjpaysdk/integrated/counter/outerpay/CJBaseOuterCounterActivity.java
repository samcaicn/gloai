package com.android.ttcjpaysdk.integrated.counter.outerpay;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.framework.event.CJOuterPayFinishedEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayTradeCreateResultEvent;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity;
import com.android.ttcjpaysdk.base.mvp.mvp.MvpModel;
import com.android.ttcjpaysdk.base.service.ICJPayIntegratedCounterService;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.android.ttcjpaysdk.base.ui.Utils.CJPayDyBrandLoadingUtils;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayCommonDialog;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogBuilder;
import com.android.ttcjpaysdk.base.ui.dialog.CJPayDialogUtils;
import com.android.ttcjpaysdk.base.ui.dialog.DialogExtensionsKt;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.CJPayBaseConstant;
import com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract;
import com.android.ttcjpaysdk.integrated.counter.activity.CJPayCounterActivity;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.OuterPayParamResponseBean;
import com.android.ttcjpaysdk.integrated.counter.model.CJPayCounterModel;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.integrated.counter.presenter.CJPayOuterPayPresenter;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayCommonParamsBuildUtils;
import com.android.ttcjpaysdk.ttcjpayapi.CJOuterPayCallback;
import com.android.ttcjpaysdk.util.CJDegradeUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: CJBaseOuterCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007J\b\u0010\u001b\u001a\u00020\u0017H\u0016J\b\u0010\u001c\u001a\u00020\u001dH&J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\u0007H\u0016J\u0012\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010%\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020\u0017H\u0002J\b\u0010)\u001a\u00020\u0017H&J\u001c\u0010*\u001a\u00020\u00172\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070+J\u001b\u0010,\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020/0.0-H\u0016¢\u0006\u0002\u00100J\u0012\u00101\u001a\u00020\u00172\b\u00102\u001a\u0004\u0018\u000103H\u0014J\u0010\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u00020/H\u0016J\u0018\u00106\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u0007H&J\u001a\u00109\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010\u00072\b\u0010;\u001a\u0004\u0018\u00010\u0007J$\u0010<\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00170@J\b\u0010A\u001a\u00020\u0017H\u0002J \u0010B\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0007H\u0002J\b\u0010D\u001a\u00020\u0017H\u0002R*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJBaseOuterCounterActivity;", "Lcom/android/ttcjpaysdk/base/mvp/base/MvpBaseActivity;", "Lcom/android/ttcjpaysdk/integrated/counter/presenter/CJPayOuterPayPresenter;", "Lcom/android/ttcjpaysdk/integrated/counter/CJPayCounterContract$CJOuterPayParamsView;", "()V", "dataMap", "", "", "getDataMap", "()Ljava/util/Map;", "setDataMap", "(Ljava/util/Map;)V", "errorDialog", "Lcom/android/ttcjpaysdk/base/ui/dialog/CJPayCommonDialog;", "ivAvatar", "Landroid/widget/ImageView;", "rootView", "Landroid/view/View;", "startTime", "", "tvNickname", "Landroid/widget/TextView;", "adjustViews", "", "bindViews", "fetchCreateParams", CJOuterPayManager.KEY_TOKEN, "finish", "getFromType", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager$OuterType;", "getLayoutId", "", "getModel", "Lcom/android/ttcjpaysdk/base/mvp/mvp/MvpModel;", "getOuterAppId", "getPayParamsFailure", "message", "getPayParamsSuccess", "result", "Lcom/android/ttcjpaysdk/integrated/counter/data/OuterPayParamResponseBean;", "initCJSDK", "initData", "notifyDYResult", "Landroid/util/Pair;", "observerableEvents", "", "Ljava/lang/Class;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "()[Ljava/lang/Class;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onEvent", NotificationCompat.CATEGORY_EVENT, "onPayFinished", NotificationCompat.CATEGORY_STATUS, "extra", "setUserInfo", CJOuterPayManager.KEY_NICKNAME, CJOuterPayManager.KEY_AVATAR, "showErrorDialog", "errCode", "errorMsg", "action", "Lkotlin/Function0;", "showUserInfo", "uploadDouyinCashierResult", "errorCode", "uploadOpenDouyinLoading", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class CJBaseOuterCounterActivity extends MvpBaseActivity<CJPayOuterPayPresenter> implements CJPayCounterContract.CJOuterPayParamsView {
    private HashMap _$_findViewCache;
    private Map<String, String> dataMap;
    private CJPayCommonDialog errorDialog;
    private ImageView ivAvatar;
    private View rootView;
    private long startTime;
    private TextView tvNickname;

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

    public abstract CJOuterPayManager.OuterType getFromType();

    public String getOuterAppId() {
        return "";
    }

    public abstract void initData();

    public abstract void onPayFinished(int status, String extra);

    public final Map<String, String> getDataMap() {
        return this.dataMap;
    }

    public final void setDataMap(Map<String, String> map) {
        this.dataMap = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity, com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initCJSDK();
        CJPayImmersedStatusBarUtils.adjustMaterialTheme((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
        this.startTime = System.currentTimeMillis();
        Intent intent = getIntent();
        Uri uri = intent != null ? (Uri) ZeusTransformUtils.preCheckCast(intent.getParcelableExtra(ICJPayIntegratedCounterService.INTENT_KEY_DATA_FROM_DY), Uri.class, "com.byted.broadcast.lite") : null;
        Uri uri2 = ZeusTransformUtils.instanceOf(uri, Uri.class) ? uri : null;
        if (uri2 != null) {
            this.dataMap = CJOuterPayManager.INSTANCE.uriQueryToMap(uri2);
        }
        initData();
    }

    private final void initCJSDK() {
        CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
        if (cJPayHostInfo != null) {
            cJPayHostInfo.setContext((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void bindViews() {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.root_layout, "id", "root_layout"));
        l.b(findViewById, "findViewById<ViewGroup>(R.id.root_layout)");
        this.rootView = findViewById;
        if (findViewById == null) {
            l.c("rootView");
        }
        findViewById.setBackgroundColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34")));
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite");
        View view = this.rootView;
        if (view == null) {
            l.c("rootView");
        }
        CJPayImmersedStatusBarUtils.adjustStatusBarLightMode(activity, view);
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.iv_avatar, "id", "iv_avatar"));
        l.b(findViewById2, "findViewById(R.id.iv_avatar)");
        this.ivAvatar = (ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.tv_nickname, "id", "tv_nickname"));
        l.b(findViewById3, "findViewById(R.id.tv_nickname)");
        this.tvNickname = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_activity_outer_counter, "layout", "cj_pay_activity_outer_counter");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public MvpModel getModel() {
        return (MvpModel) ZeusTransformUtils.preCheckCast(new CJPayCounterModel(), MvpModel.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public Class<? extends BaseEvent>[] observerableEvents() {
        return new Class[]{CJOuterPayFinishedEvent.class, CJPayTradeCreateResultEvent.class};
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJOuterPayParamsView
    public void getPayParamsSuccess(OuterPayParamResponseBean result) {
        if (result != null) {
            if (l.a(result.code, "CD0000")) {
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(result.params, CharSequence.class, "com.byted.broadcast.lite"))) {
                    CJPayHostInfo cJPayHostInfo = ShareData.hostInfo;
                    if (cJPayHostInfo != null) {
                        cJPayHostInfo.setRequestParams(result.getRequestParams());
                    }
                    CJDegradeUtils cJDegradeUtils = CJDegradeUtils.getInstance();
                    CJPayHostInfo cJPayHostInfo2 = ShareData.hostInfo;
                    String str = cJPayHostInfo2 != null ? cJPayHostInfo2.merchantId : null;
                    CJPayHostInfo cJPayHostInfo3 = ShareData.hostInfo;
                    if (cJDegradeUtils.isOuterPayNeedDegrade(str, cJPayHostInfo3 != null ? cJPayHostInfo3.appId : null)) {
                        CJDegradeUtils.getInstance().outerPayDegrade((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"), result.getRequestParams(), CJPayHostInfo.serverType, ShareData.hostInfo);
                        return;
                    }
                    Intent intent = new Intent((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), (Class<?>) CJPayCounterActivity.class);
                    intent.putExtra(CJPayBaseConstant.PARAM_CHECKOUT_ENTER_FROM_DY_OUTER, true);
                    intent.putExtra(CJPayBaseConstant.PARAM_DY_OUTER_TYPE, (Serializable) ZeusTransformUtils.preCheckCast(getFromType(), Serializable.class, "com.byted.broadcast.lite"));
                    intent.putExtra(CJPayBaseConstant.PARAM_DY_OUTER_APP_ID, getOuterAppId());
                    ZeusTransformUtils.startActivity(this, intent, "com.byted.broadcast.lite");
                    return;
                }
                showErrorDialog(result.code, result.msg, (Function0) ZeusTransformUtils.preCheckCast(new CJBaseOuterCounterActivity$getPayParamsSuccess$1(this), Function0.class, "com.byted.broadcast.lite"));
                return;
            }
            showErrorDialog(result.code, result.msg, (Function0) ZeusTransformUtils.preCheckCast(new CJBaseOuterCounterActivity$getPayParamsSuccess$2(this), Function0.class, "com.byted.broadcast.lite"));
            return;
        }
        String string = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_network_error, "string", "cj_pay_network_error"));
        l.b(string, "getString(R.string.cj_pay_network_error)");
        showErrorDialog("-9999", string, (Function0) ZeusTransformUtils.preCheckCast(new CJBaseOuterCounterActivity$getPayParamsSuccess$3(this), Function0.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.CJPayCounterContract.CJOuterPayParamsView
    public void getPayParamsFailure(String message) {
        CJPayDyBrandLoadingUtils.INSTANCE.hideLoading();
        String string = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_network_error, "string", "cj_pay_network_error"));
        l.b(string, "getString(R.string.cj_pay_network_error)");
        showErrorDialog("-9999", string, (Function0) ZeusTransformUtils.preCheckCast(new CJBaseOuterCounterActivity$getPayParamsFailure$1(this), Function0.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void notifyDYResult$default(CJBaseOuterCounterActivity cJBaseOuterCounterActivity, Pair pair, int i, Object obj) {
        CJBaseOuterCounterActivity cJBaseOuterCounterActivity2 = (CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJBaseOuterCounterActivity, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite");
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyDYResult");
        }
        if ((i & 1) != 0) {
            pair = CJOuterPayResult.INSTANCE.getCJ_PAY_PARAMS_QUERY_TOKEN_ERROR();
        }
        cJBaseOuterCounterActivity2.notifyDYResult(pair);
    }

    public final void notifyDYResult(Pair<String, String> result) {
        l.d(result, "result");
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        CJOuterPayCallback outerPayCallback = cJPayCallBackCenter.getOuterPayCallback();
        if (outerPayCallback != null) {
            outerPayCallback.onPayResult(CJOuterPayResult.getResult$default(CJOuterPayResult.INSTANCE, result, null, 2, null));
        }
        finish();
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void onEvent(final BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        if (ZeusTransformUtils.instanceOf(event, CJOuterPayFinishedEvent.class)) {
            onPayFinished(((CJOuterPayFinishedEvent) ZeusTransformUtils.preCheckCast(event, CJOuterPayFinishedEvent.class, "com.byted.broadcast.lite")).getStatus(), ((CJOuterPayFinishedEvent) ZeusTransformUtils.preCheckCast(event, CJOuterPayFinishedEvent.class, "com.byted.broadcast.lite")).getExtra());
        } else if (ZeusTransformUtils.instanceOf(event, CJPayTradeCreateResultEvent.class)) {
            runOnUiThread((Runnable) ZeusTransformUtils.preCheckCast(new Runnable(this) { // from class: com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity$onEvent$1
                final /* synthetic */ CJBaseOuterCounterActivity this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.this$0 = (CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite");
                }

                /* compiled from: CJBaseOuterCounterActivity.kt */
                @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
                /* renamed from: com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity$onEvent$1$1, reason: invalid class name */
                /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
                static final class AnonymousClass1 extends m implements Function0<ab> {
                    AnonymousClass1() {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m32invoke();
                        return ab.a;
                    }

                    /* renamed from: invoke, reason: collision with other method in class */
                    public final void m32invoke() {
                        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
                        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
                        CJOuterPayCallback outerPayCallback = cJPayCallBackCenter.getOuterPayCallback();
                        if (outerPayCallback != null) {
                            outerPayCallback.onPayResult(CJOuterPayResult.getResult$default(CJOuterPayResult.INSTANCE, CJOuterPayResult.INSTANCE.getCJ_PAY_CREATE_FAILED(), null, 2, null));
                        }
                        CJBaseOuterCounterActivity$onEvent$1.this.this$0.finish();
                    }
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CJPayDyBrandLoadingUtils.INSTANCE.hideLoading();
                    if (((CJPayTradeCreateResultEvent) ZeusTransformUtils.preCheckCast(event, CJPayTradeCreateResultEvent.class, "com.byted.broadcast.lite")).getResult()) {
                        ((CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite")).showUserInfo();
                        ((CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite")).uploadOpenDouyinLoading();
                        ((CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite")).uploadDouyinCashierResult("1", "", "");
                        return;
                    }
                    this.this$0.showErrorDialog(((CJPayTradeCreateResultEvent) ZeusTransformUtils.preCheckCast(event, CJPayTradeCreateResultEvent.class, "com.byted.broadcast.lite")).getErrCode(), ((CJPayTradeCreateResultEvent) ZeusTransformUtils.preCheckCast(event, CJPayTradeCreateResultEvent.class, "com.byted.broadcast.lite")).getErrMsg(), (Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function0.class, "com.byted.broadcast.lite"));
                }
            }, Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    public final void showErrorDialog(String errCode, String errorMsg, Function0<ab> action) {
        final Function0 function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(action, Function0.class, "com.byted.broadcast.lite");
        l.d(errCode, "errCode");
        l.d(errorMsg, "errorMsg");
        l.d(function0, "action");
        uploadOpenDouyinLoading();
        uploadDouyinCashierResult("0", errCode, errorMsg);
        if (this.errorDialog == null) {
            CJPayDialogBuilder defaultBuilder = CJPayDialogUtils.getDefaultBuilder((Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(errorMsg, CharSequence.class, "com.byted.broadcast.lite"))) {
                errorMsg = getString(ZeusTransformUtils.mapRes(R.string.cj_pay_network_error, "string", "cj_pay_network_error"));
            }
            this.errorDialog = CJPayDialogUtils.initDialog(defaultBuilder.setTitle(errorMsg).setSubTitle("").setLeftBtnStr("").setRightBtnStr("").setSingleBtnStr(getString(ZeusTransformUtils.mapRes(R.string.cj_pay_i_know, "string", "cj_pay_i_know"))).setLeftBtnListener(null).setRightBtnListener(null).setSingleBtnListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(this, function0) { // from class: com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity$showErrorDialog$1
                final /* synthetic */ Function0 $action;
                final /* synthetic */ CJBaseOuterCounterActivity this$0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    CJBaseOuterCounterActivity cJBaseOuterCounterActivity = (CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(this, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite");
                    Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
                    this.this$0 = cJBaseOuterCounterActivity;
                    this.$action = function02;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CJPayCommonDialog cJPayCommonDialog;
                    cJPayCommonDialog = ((CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite")).errorDialog;
                    if (cJPayCommonDialog != null) {
                        cJPayCommonDialog.dismiss();
                    }
                    this.$action.invoke();
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite")).setWidth(0).setHeight(0).setLeftBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_gray_202, "color", "cj_pay_color_gray_202"))).setLeftBtnBold(false).setRightBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setRightBtnBold(false).setSingleBtnColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.cj_pay_color_new_blue, "color", "cj_pay_color_new_blue"))).setSingleBtnBold(false).setThemeResId(ZeusTransformUtils.mapRes(R.style.CJ_Pay_Dialog_Without_Layer, "style", "CJ_Pay_Dialog_Without_Layer")));
        }
        CJPayCommonDialog cJPayCommonDialog = this.errorDialog;
        if (cJPayCommonDialog != null) {
            DialogExtensionsKt.showSafely((Dialog) ZeusTransformUtils.preCheckCast(cJPayCommonDialog, Dialog.class, "com.byted.broadcast.lite"), (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite"));
        }
    }

    public final void fetchCreateParams(String token) {
        CJPayDyBrandLoadingUtils.showLoading$default(CJPayDyBrandLoadingUtils.INSTANCE, (Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite"), null, 2, null);
        CJPayOuterPayPresenter cJPayOuterPayPresenter = (CJPayOuterPayPresenter) ZeusTransformUtils.preCheckCast(getPresenter(), CJPayOuterPayPresenter.class, "com.byted.broadcast.lite");
        if (cJPayOuterPayPresenter != null) {
            cJPayOuterPayPresenter.tradePayParams(token);
        }
    }

    public final void setUserInfo(String nickName, String avatar) {
        if (nickName != null) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? nickName : null) != null) {
                TextView textView = this.tvNickname;
                if (textView == null) {
                    l.c("tvNickname");
                }
                textView.setTag(1);
                TextView textView2 = this.tvNickname;
                if (textView2 == null) {
                    l.c("tvNickname");
                }
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, "com.byted.broadcast.lite"));
            }
        }
        if (avatar != null) {
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(avatar, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                avatar = null;
            }
            if (avatar != null) {
                ImageView imageView = this.ivAvatar;
                if (imageView == null) {
                    l.c("ivAvatar");
                }
                imageView.setTag(1);
                ImageLoader companion = ImageLoader.INSTANCE.getInstance();
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(this, Activity.class, "com.byted.broadcast.lite");
                ImageView imageView2 = this.ivAvatar;
                if (imageView2 == null) {
                    l.c("ivAvatar");
                }
                companion.loadImage(activity, avatar, imageView2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUserInfo() {
        TextView textView = this.tvNickname;
        if (textView == null) {
            l.c("tvNickname");
        }
        if (!l.a(textView.getTag(), 1)) {
            textView = null;
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        ImageView imageView = this.ivAvatar;
        if (imageView == null) {
            l.c("ivAvatar");
        }
        ImageView imageView2 = l.a(imageView.getTag(), 1) ? imageView : null;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
    }

    @Override // com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadOpenDouyinLoading() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("loading_time", System.currentTimeMillis() - this.startTime);
            jSONObject.put("result", "0");
            jSONObject.put("douyin_version", CJPayBasicUtils.getAppVersionName((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite")));
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_opendouyin_loading", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadDouyinCashierResult(String result, String errorCode, String errorMsg) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", result);
            jSONObject.put("error_code", errorCode);
            jSONObject.put("error_message", errorMsg);
            jSONObject.put("douyin_version", CJPayBasicUtils.getAppVersionName((Context) ZeusTransformUtils.preCheckCast(this, Context.class, "com.byted.broadcast.lite")));
        } catch (Exception unused) {
        }
        CJPayCommonParamsBuildUtils.INSTANCE.onEvent("wallet_cashier_douyincashier_result", jSONObject);
    }
}
