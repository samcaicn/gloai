package com.kwai.opensdk.sdk.openapi;

import android.app.Activity;
import android.os.Bundle;
import com.kwai.opensdk.sdk.utils.LogUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class KwaiRouterActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LogUtil.d("KwaiRouterActivity", "create KwaiRouterActivity and finish");
        if (!KwaiOpenAPI.isKwaiOpenApiInit) {
            try {
                LogUtil.d("KwaiRouterActivity", "start launch intent");
                startActivity(getPackageManager().getLaunchIntentForPackage(getPackageName()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        finish();
    }
}
