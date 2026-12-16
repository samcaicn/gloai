package com.android.ttcjpaysdk.integrated.counter.outerpay;

import android.util.Pair;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.CJOuterPayCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJDyPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJDyPayCounterActivity;", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJBaseOuterCounterActivity;", "()V", CJOuterPayManager.KEY_APP_ID, "", CJOuterPayManager.KEY_APP_NAME, "appPkg", CJOuterPayManager.KEY_AVATAR, "nickname", "outVersion", CJOuterPayManager.KEY_PAY_INFO, "Lorg/json/JSONObject;", CJOuterPayManager.KEY_TOKEN, "dispatchWithVersion", "", "getFromType", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager$OuterType;", "getOuterAppId", "initData", "onPayFinished", NotificationCompat.CATEGORY_STATUS, "", "extra", "startPay", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJDyPayCounterActivity extends CJBaseOuterCounterActivity {
    private HashMap _$_findViewCache;
    private JSONObject payInfo;
    private String outVersion = "";
    private String token = "";
    private String appName = "";
    private String appPkg = "";
    private String appId = "";
    private String nickname = "";
    private String avatar = "";

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity, com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity, com.android.ttcjpaysdk.base.mvp.base.MvpBaseActivity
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

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity
    public CJOuterPayManager.OuterType getFromType() {
        return CJOuterPayManager.OuterType.TYPE_THIRD_APP;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity
    /* renamed from: getOuterAppId, reason: from getter */
    public String getAppId() {
        return this.appId;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity
    public void initData() {
        Map<String, String> dataMap = getDataMap();
        if (dataMap != null) {
            String str = (String) ZeusTransformUtils.preCheckCast(dataMap.get(CJOuterPayManager.KEY_NICKNAME), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            this.nickname = str;
            String str2 = (String) ZeusTransformUtils.preCheckCast(dataMap.get(CJOuterPayManager.KEY_AVATAR), String.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = "";
            }
            this.avatar = str2;
            JSONObject safeInstance = KtSafeMethodExtensionKt.safeInstance((String) ZeusTransformUtils.preCheckCast(dataMap.get(CJOuterPayManager.KEY_PAY_INFO), String.class, "com.byted.broadcast.lite"));
            this.payInfo = safeInstance;
            if (safeInstance != null) {
                String optString = safeInstance.optString(CJOuterPayManager.KEY_VERSION);
                if (optString == null) {
                    optString = "";
                }
                this.outVersion = optString;
                String optString2 = safeInstance.optString(CJOuterPayManager.KEY_TOKEN);
                if (optString2 == null) {
                    optString2 = "";
                }
                this.token = optString2;
                String optString3 = safeInstance.optString(CJOuterPayManager.KEY_APP_NAME);
                if (optString3 == null) {
                    optString3 = "";
                }
                this.appName = optString3;
                String optString4 = safeInstance.optString(CJOuterPayManager.KEY_PKG_NAME);
                this.appPkg = optString4 != null ? optString4 : "";
                String optString5 = safeInstance.optString(CJOuterPayManager.KEY_APP_ID);
                l.b(optString5, "optString(KEY_APP_ID)");
                this.appId = optString5;
                ShareData.fromAppName = this.appName;
            }
            dispatchWithVersion();
        }
    }

    private final void dispatchWithVersion() {
        if (((CharSequence) ZeusTransformUtils.preCheckCast(this.outVersion, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            showErrorDialog("-98", "参数错误，请重试", (Function0) ZeusTransformUtils.preCheckCast(new CJDyPayCounterActivity$dispatchWithVersion$1(this), Function0.class, "com.byted.broadcast.lite"));
        } else if (this.outVersion.compareTo("1") <= 0) {
            startPay();
        } else {
            showErrorDialog("-99", "抖音版本过低，请升级后重试", (Function0) ZeusTransformUtils.preCheckCast(new CJDyPayCounterActivity$dispatchWithVersion$2(this), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    private final void startPay() {
        String str = this.outVersion;
        if (str.hashCode() == 49 && str.equals("1")) {
            setUserInfo(this.nickname, this.avatar);
            fetchCreateParams(this.token);
        }
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity
    public void onPayFinished(int status, String extra) {
        Pair<String, String> cj_pay_process_success;
        l.d(extra, "extra");
        if (status == 0) {
            cj_pay_process_success = CJOuterPayResult.INSTANCE.getCJ_PAY_PROCESS_SUCCESS();
        } else if (status == 1) {
            cj_pay_process_success = CJOuterPayResult.INSTANCE.getCJ_PAY_PROCESS_CANCEL();
        } else if (status == 2) {
            cj_pay_process_success = CJOuterPayResult.INSTANCE.getCJ_PAY_PROCESS_FAILED();
        } else {
            cj_pay_process_success = CJOuterPayResult.INSTANCE.getCJ_PAY_PROCESS_FAILED();
        }
        CJPayCallBackCenter cJPayCallBackCenter = CJPayCallBackCenter.getInstance();
        l.b(cJPayCallBackCenter, "CJPayCallBackCenter.getInstance()");
        CJOuterPayCallback outerPayCallback = cJPayCallBackCenter.getOuterPayCallback();
        if (outerPayCallback != null) {
            outerPayCallback.onPayResult(CJOuterPayResult.getResult$default(CJOuterPayResult.INSTANCE, cj_pay_process_success, null, 2, null));
        }
        finish();
    }
}
