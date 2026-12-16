package com.android.internal.app;

import android.R;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Slog;
import com.android.internal.accessibility.common.ShortcutConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class BlockedAppStreamingActivity extends AlertActivity {
    private static final String BLOCKED_COMPONENT_PLAYSTORE = "com.android.vending";
    private static final String BLOCKED_COMPONENT_SETTINGS = "com.android.settings";
    private static final String EXTRA_BLOCKED_ACTIVITY_INFO = "com.android.internal.app.extra.BLOCKED_ACTIVITY_INFO";
    private static final String EXTRA_STREAMED_DEVICE = "com.android.internal.app.extra.STREAMED_DEVICE";
    private static final String PACKAGE_NAME = "com.android.internal.app";
    private static final String TAG = "BlockedAppStreamingActivity";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.app.AlertActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        CharSequence appLabel = null;
        ActivityInfo activityInfo = (ActivityInfo) intent.getParcelableExtra(EXTRA_BLOCKED_ACTIVITY_INFO, ActivityInfo.class);
        if (activityInfo != null) {
            appLabel = activityInfo.loadLabel(getPackageManager());
        }
        if (TextUtils.isEmpty(appLabel)) {
            Slog.wtf(TAG, "Invalid activity info: " + activityInfo);
            finish();
            return;
        }
        CharSequence streamedDeviceName = intent.getCharSequenceExtra(EXTRA_STREAMED_DEVICE);
        if (!TextUtils.isEmpty(streamedDeviceName)) {
            if (TextUtils.equals(activityInfo.packageName, getPackageManager().getPermissionControllerPackageName())) {
                this.mAlertParams.mTitle = getString(R.string.autofill_save_never);
                this.mAlertParams.mMessage = getString(R.string.autofill_picker_no_suggestions);
            } else if (TextUtils.equals(activityInfo.packageName, BLOCKED_COMPONENT_PLAYSTORE)) {
                this.mAlertParams.mTitle = getString(R.string.autofill_save_no);
                this.mAlertParams.mMessage = getString(R.string.autofill_phone_suffix_separator_re, new Object[]{streamedDeviceName});
            } else if (TextUtils.equals(activityInfo.packageName, BLOCKED_COMPONENT_SETTINGS)) {
                this.mAlertParams.mTitle = getString(R.string.autofill_save_notnow);
                this.mAlertParams.mMessage = getString(R.string.autofill_postal_code, new Object[]{streamedDeviceName});
            } else {
                this.mAlertParams.mMessage = getString(R.string.autofill_phone_suffix_separator_re, new Object[]{streamedDeviceName});
            }
        } else {
            this.mAlertParams.mMessage = getString(R.string.autofill_first_name_re, new Object[]{appLabel});
        }
        this.mAlertParams.mPositiveButtonText = getString(R.string.ok);
        setupAlert();
    }

    public static Intent createIntent(ActivityInfo activityInfo, CharSequence streamedDeviceName) {
        return new Intent().setClassName(ShortcutConstants.CHOOSER_PACKAGE_NAME, BlockedAppStreamingActivity.class.getName()).putExtra(EXTRA_BLOCKED_ACTIVITY_INFO, activityInfo).putExtra(EXTRA_STREAMED_DEVICE, streamedDeviceName);
    }
}
