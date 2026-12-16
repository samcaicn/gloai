package com.bytedance.android.live.saas.middleware.sec;

import android.util.Log;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.mobsec.metasec.ml.MSManager;
import com.bytedance.mobsec.metasec.ml.MSManagerUtils;
import kotlin.Metadata;

/* compiled from: SdkSecImp2B.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/sec/SdkSecImp2B;", "Lcom/bytedance/android/live/saas/middleware/sec/ISecSdk;", "()V", "report", "", "scene", "", "Companion", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SdkSecImp2B implements ISecSdk {
    public static final String TAG = "SdkSecImp2B";

    @Override // com.bytedance.android.live.saas.middleware.sec.ISecSdk
    public void report(String scene) {
        IAppInfo appInfo = BDLiveSdk.getAppInfo();
        if (appInfo != null) {
            MSManager mSManager = MSManagerUtils.get(String.valueOf(appInfo.appId()));
            if (mSManager != null) {
                mSManager.report(scene);
            }
            Log.i(TAG, "report: " + scene);
        }
    }
}
