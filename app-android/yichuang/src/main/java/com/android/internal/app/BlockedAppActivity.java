package com.android.internal.app;

import android.R;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Slog;
import com.android.internal.accessibility.common.ShortcutConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class BlockedAppActivity extends AlertActivity {
    private static final String EXTRA_BLOCKED_PACKAGE = "com.android.internal.app.extra.BLOCKED_PACKAGE";
    private static final String EXTRA_SKIP_ALERT_DIALOG = "extra.skip_alert_dialog";
    private static final String PACKAGE_NAME = "com.android.internal.app";
    private static final String TAG = "BlockedAppActivity";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.app.AlertActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        int userId = intent.getIntExtra("android.intent.extra.USER_ID", -1);
        if (userId < 0) {
            Slog.wtf(TAG, "Invalid user: " + userId);
            finish();
            return;
        }
        String packageName = intent.getStringExtra(EXTRA_BLOCKED_PACKAGE);
        if (TextUtils.isEmpty(packageName)) {
            Slog.wtf(TAG, "Invalid package: " + packageName);
            finish();
            return;
        }
        boolean isSkipAlerDialog = intent.getIntExtra(EXTRA_SKIP_ALERT_DIALOG, -1) == 1;
        if (isSkipAlerDialog) {
            Slog.wtf(TAG, "should hide the alert dialog of the BlockedAppActivity");
            return;
        }
        CharSequence appLabel = getAppLabel(userId, packageName);
        this.mAlertParams.mTitle = getString(R.string.autofill_island);
        this.mAlertParams.mMessage = getString(R.string.autofill_first_name_re, new Object[]{appLabel});
        this.mAlertParams.mPositiveButtonText = getString(R.string.ok);
        setupAlert();
    }

    private CharSequence getAppLabel(int userId, String packageName) {
        PackageManager pm = getPackageManager();
        try {
            ApplicationInfo aInfo = pm.getApplicationInfoAsUser(packageName, 0, userId);
            return aInfo.loadLabel(pm);
        } catch (PackageManager.NameNotFoundException ne) {
            Slog.e(TAG, "Package " + packageName + " not found", ne);
            return packageName;
        }
    }

    public static Intent createIntent(int userId, String packageName) {
        return new Intent().setClassName(ShortcutConstants.CHOOSER_PACKAGE_NAME, BlockedAppActivity.class.getName()).putExtra("android.intent.extra.USER_ID", userId).putExtra(EXTRA_BLOCKED_PACKAGE, packageName);
    }
}
