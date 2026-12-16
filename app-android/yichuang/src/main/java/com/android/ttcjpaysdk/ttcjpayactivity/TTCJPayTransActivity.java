package com.android.ttcjpaysdk.ttcjpayactivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.framework.BaseActivity;
import com.android.ttcjpaysdk.integrated.counter.utils.CJPayScreenOrientationUtil;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class TTCJPayTransActivity extends BaseActivity {
    private TTCJPayResult mResult;
    Map<String, String> payRequestParams = null;
    Map<String, String> loginTokenMapParams = null;
    String languageTypeStrParams = "cn";
    boolean isTransCheckoutCounterActivityWhenLoading = false;
    Map<String, String> riskInfoParams = null;
    String titleParams = "";
    int screenOrientationType = 0;
    int serverType = 1;
    boolean isHideStatusBar = false;
    HashMap<String, String> extraHeaderParams = null;
    TTCJPayObserver observer = new TTCJPayObserver(this) { // from class: com.android.ttcjpaysdk.ttcjpayactivity.TTCJPayTransActivity.1
        final /* synthetic */ TTCJPayTransActivity this$0;

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public void onEvent(String str, Map<String, String> map) {
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public void onMonitor(String str, int i, JSONObject jSONObject) {
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public void onWebViewInit(WeakReference<WebView> weakReference) {
        }

        {
            this.this$0 = (TTCJPayTransActivity) ZeusTransformUtils.wrapperContextForParams(this, TTCJPayTransActivity.class, "com.byted.broadcast.lite");
        }

        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
        public void onPayCallback(TTCJPayResult tTCJPayResult) {
            TTCJPayTransActivity.access$002(this.this$0, tTCJPayResult);
            int code = TTCJPayTransActivity.access$000(this.this$0).getCode();
            if (code != 0) {
                if (code == 108) {
                    TTCJPayUtils.getInstance().updateLoginStatus(2);
                    Intent intent = new Intent((Context) this.this$0, (Class<?>) TTCJPayTransActivity.class);
                    intent.setFlags(603979776);
                    ZeusTransformUtils.startActivity(this.this$0, intent, "com.byted.broadcast.lite");
                    return;
                }
                if (code != 109 && code != 112 && code != 113) {
                    switch (code) {
                        case TTCJPayResult.TT_CJ_PAY_RESULT_PROCESSING /* 101 */:
                        case TTCJPayResult.TT_CJ_PAY_RESULT_FAILED /* 102 */:
                        case TTCJPayResult.TT_CJ_PAY_RESULT_TIMEOUT /* 103 */:
                        case TTCJPayResult.TT_CJ_PAY_RESULT_CANCELED /* 104 */:
                        case TTCJPayResult.TT_CJ_PAY_CHECKOUT_COUNTER_TRIGGER_FAILED /* 105 */:
                            break;
                        default:
                            return;
                    }
                }
            }
            Intent intent2 = new Intent((Context) this.this$0, (Class<?>) TTCJPayTransActivity.class);
            intent2.setFlags(603979776);
            ZeusTransformUtils.startActivity(this.this$0, intent2, "com.byted.broadcast.lite");
        }
    };

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity
    public boolean isActivityPortrait() {
        return false;
    }

    static /* synthetic */ TTCJPayResult access$000(TTCJPayTransActivity tTCJPayTransActivity) {
        return ((TTCJPayTransActivity) ZeusTransformUtils.wrapperContextForParams(tTCJPayTransActivity, TTCJPayTransActivity.class, "com.byted.broadcast.lite")).mResult;
    }

    static /* synthetic */ TTCJPayResult access$002(TTCJPayTransActivity tTCJPayTransActivity, TTCJPayResult tTCJPayResult) {
        ((TTCJPayTransActivity) ZeusTransformUtils.wrapperContextForParams(tTCJPayTransActivity, TTCJPayTransActivity.class, "com.byted.broadcast.lite")).mResult = tTCJPayResult;
        return tTCJPayResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.core.app.ComponentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        configOnePixelWindow();
        initData();
        if (this.payRequestParams != null) {
            TTCJPayUtils.getInstance().setContext(this).setServerType(this.serverType).setRequestParams(this.payRequestParams).setLanguageTypeStr(this.languageTypeStrParams).setIsTransCheckoutCounterActivityWhenLoading(this.isTransCheckoutCounterActivityWhenLoading).setRiskInfoParams(this.riskInfoParams).setServerType(this.serverType).setTitleStr(this.titleParams).setObserver(this.observer).setScreenOrientationType(this.screenOrientationType).setLoginToken(this.loginTokenMapParams).setExtraHeaderMap(this.extraHeaderParams).setIsHideStatusBar(this.isHideStatusBar).setIsAggregatePayment(false).execute();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        super.onStart();
        if (CJPayHostInfo.screenOrientationType.intValue() == 2) {
            CJPayScreenOrientationUtil.getInstance().start(this);
        }
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        super.onResume();
        if (this.mResult != null) {
            Intent intent = new Intent();
            intent.putExtra("TTCJPayKeyPayResultParams", this.mResult);
            ZeusTransformUtils.setResult(this, -1, intent, "com.byted.broadcast.lite");
            TTCJPayUtils.getInstance().releaseAll();
            finish();
        }
    }

    private void initData() {
        if (getIntent() != null) {
            Intent intent = getIntent();
            if (intent.hasExtra("TTCJPayKeyServerTypeParams")) {
                this.serverType = intent.getIntExtra("TTCJPayKeyServerTypeParams", 1);
            }
            if (intent.hasExtra("TTCJPayKeyPayRequestParams")) {
                this.payRequestParams = (HashMap) ZeusTransformUtils.preCheckCast(intent.getSerializableExtra("TTCJPayKeyPayRequestParams"), HashMap.class, "com.byted.broadcast.lite");
            }
            if (intent.hasExtra("TTCJPayKeyLoginTokenParams")) {
                this.loginTokenMapParams = (HashMap) ZeusTransformUtils.preCheckCast(intent.getSerializableExtra("TTCJPayKeyLoginTokenParams"), HashMap.class, "com.byted.broadcast.lite");
            }
        }
    }

    private void configOnePixelWindow() {
        Window window = getWindow();
        window.setGravity(51);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        attributes.height = 1;
        attributes.width = 1;
        window.setAttributes(attributes);
    }

    @Override // com.android.ttcjpaysdk.base.framework.BaseActivity
    public int getLayout() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_activity_integrated_counter_layout, "layout", "cj_pay_activity_integrated_counter_layout");
    }
}
