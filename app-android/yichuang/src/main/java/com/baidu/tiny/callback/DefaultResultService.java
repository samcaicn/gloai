package com.baidu.tiny.callback;

import android.app.IntentService;
import android.content.Intent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class DefaultResultService extends IntentService {
    public static final String ACTION_INIT = "com.baidu.tiny.callback.action.init";
    public static final String EXTRA_INIT = "com.baidu.tiny.callback.extra.init";

    public DefaultResultService() {
        super("DefaultResultService");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent == null || !ACTION_INIT.equals(intent.getAction())) {
            return;
        }
        onInitialized(intent.getBooleanExtra(EXTRA_INIT, false));
    }

    public void onInitialized(boolean z) {
    }
}
