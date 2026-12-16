package com.android.ttcjpaysdk.integrated.counter.outerpay;

import android.util.Pair;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.android.ttcjpaysdk.ttcjpayapi.CJOuterPayCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CJBrowserCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJBrowserCounterActivity;", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJBaseOuterCounterActivity;", "()V", "getFromType", "Lcom/android/ttcjpaysdk/integrated/counter/outerpay/CJOuterPayManager$OuterType;", "getOuterAppId", "", "initData", "", "onPayFinished", NotificationCompat.CATEGORY_STATUS, "", "extra", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJBrowserCounterActivity extends CJBaseOuterCounterActivity {
    private HashMap _$_findViewCache;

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
    public String getOuterAppId() {
        return "browser";
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity
    public CJOuterPayManager.OuterType getFromType() {
        return CJOuterPayManager.OuterType.TYPE_BROWSER;
    }

    @Override // com.android.ttcjpaysdk.integrated.counter.outerpay.CJBaseOuterCounterActivity
    public void initData() {
        Map<String, String> dataMap = getDataMap();
        if (dataMap != null) {
            setUserInfo((String) ZeusTransformUtils.preCheckCast(dataMap.get(CJOuterPayManager.KEY_NICKNAME), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(dataMap.get(CJOuterPayManager.KEY_AVATAR), String.class, "com.byted.broadcast.lite"));
            fetchCreateParams((String) ZeusTransformUtils.preCheckCast(dataMap.get(CJOuterPayManager.KEY_TOKEN), String.class, "com.byted.broadcast.lite"));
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
