package com.kwai.opensdk.sdk.openapi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class KwaiHandlerActivity extends Activity {
    private void handlerIntent(Intent intent) {
        try {
            new KwaiOpenAPI(this).handleIntent(intent);
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        handlerIntent(getIntent());
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        handlerIntent(intent);
    }
}
