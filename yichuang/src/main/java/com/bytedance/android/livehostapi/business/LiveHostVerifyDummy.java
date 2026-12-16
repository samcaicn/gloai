package com.bytedance.android.livehostapi.business;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.depend.ICaptchaCallback;
import com.bytedance.android.livehostapi.business.depend.OnZhimaVerifyListener;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LiveHostVerifyDummy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J$\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J$\u0010\u0015\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016J.\u0010\u0015\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J2\u0010\u001a\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livehostapi/business/LiveHostVerifyDummy;", "Lcom/bytedance/android/livehostapi/business/IHostVerify;", "()V", "dismissCaptcha", "", "getResultCode", "", "getReturnUrl", "", "getVerifyActivityIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "isSDKReady", "", "showCaptcha", "activity", "Landroid/app/Activity;", "errorCode", "callback", "Lcom/bytedance/android/livehostapi/business/depend/ICaptchaCallback;", "verifyForStartLive", "requestCode", "extra", "logBundle", "Landroid/os/Bundle;", "zhimaVerify", "map", "", "onVerifyResultListener", "Lcom/bytedance/android/livehostapi/business/depend/OnZhimaVerifyListener;", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveHostVerifyDummy implements IHostVerify {
    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public void dismissCaptcha() {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public int getResultCode() {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public String getReturnUrl() {
        return "";
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public Intent getVerifyActivityIntent(Context context) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.IHostReady
    public boolean isSDKReady() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public void showCaptcha(Activity activity, int errorCode, ICaptchaCallback callback) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public void verifyForStartLive(Activity activity, int requestCode, String extra) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public void verifyForStartLive(Activity activity, int requestCode, String extra, Bundle logBundle) {
    }

    @Override // com.bytedance.android.livehostapi.business.IHostVerify
    public void zhimaVerify(Activity activity, Map<String, String> map, OnZhimaVerifyListener onVerifyResultListener) {
    }

    public LiveHostVerifyDummy() {
        e.a((Class<IService>) IHostVerify.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }
}
