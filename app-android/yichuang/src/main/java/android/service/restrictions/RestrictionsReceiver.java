package android.service.restrictions;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class RestrictionsReceiver extends BroadcastReceiver {
    private static final String TAG = "RestrictionsReceiver";

    public abstract void onRequestPermission(Context context, String str, String str2, String str3, PersistableBundle persistableBundle);

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.content.action.REQUEST_PERMISSION".equals(action)) {
            String packageName = intent.getStringExtra("android.content.extra.PACKAGE_NAME");
            String requestType = intent.getStringExtra("android.content.extra.REQUEST_TYPE");
            String requestId = intent.getStringExtra("android.content.extra.REQUEST_ID");
            PersistableBundle request = (PersistableBundle) intent.getParcelableExtra("android.content.extra.REQUEST_BUNDLE", PersistableBundle.class);
            onRequestPermission(context, packageName, requestType, requestId, request);
        }
    }
}
