package com.android.internal.app;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.UserHandle;
import android.os.UserManager;
import android.telecom.TelecomManager;
import android.util.Log;
import com.android.internal.accessibility.common.ShortcutConstants;
import com.android.internal.hidden_from_bootclasspath.android.os.Flags;
import java.util.function.Supplier;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class UnlaunchableAppActivity extends Activity implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    private static final String EXTRA_UNLAUNCHABLE_REASON = "unlaunchable_reason";
    private static final String TAG = "UnlaunchableAppActivity";
    private static final int UNLAUNCHABLE_REASON_QUIET_MODE = 1;
    private final IUnlaunchableAppActivityExt mExt = (IUnlaunchableAppActivityExt) ExtLoader.type(IUnlaunchableAppActivityExt.class).create();
    private int mReason;
    private IntentSender mTarget;
    private TelecomManager mTelecomManager;
    private int mUserId;

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        boolean showEmergencyCallButton;
        AlertDialog.Builder builder;
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        Intent intent = getIntent();
        this.mTelecomManager = (TelecomManager) getSystemService(TelecomManager.class);
        this.mReason = intent.getIntExtra(EXTRA_UNLAUNCHABLE_REASON, -1);
        this.mUserId = intent.getIntExtra("android.intent.extra.user_handle", -10000);
        this.mTarget = (IntentSender) intent.getParcelableExtra("android.intent.extra.INTENT", IntentSender.class);
        String targetPackageName = intent.getStringExtra("android.intent.extra.PACKAGE_NAME");
        Log.i(TAG, "Unlaunchable activity for target package: " + targetPackageName);
        UserManager userManager = UserManager.get(this);
        if (this.mUserId == -10000) {
            Log.wtf(TAG, "Invalid user id: " + this.mUserId + ". Stopping.");
            finish();
            return;
        }
        if (!Flags.allowPrivateProfile() || !android.multiuser.Flags.enablePrivateSpaceFeatures() || userManager.isManagedProfile(this.mUserId)) {
            if (this.mReason != 1) {
                Log.wtf(TAG, "Invalid unlaunchable type: " + this.mReason);
                finish();
                return;
            }
            if (targetPackageName != null && targetPackageName.equals(this.mTelecomManager.getDefaultDialerPackage(UserHandle.of(this.mUserId)))) {
                showEmergencyCallButton = true;
            } else {
                showEmergencyCallButton = false;
            }
            if (showEmergencyCallButton) {
                builder = new AlertDialog.Builder(this, R.style.Animation.LockScreen);
                builder.setNeutralButton(17042123, this);
            } else {
                builder = new AlertDialog.Builder(this, this.mExt.adjustThemeResIdForDialog());
            }
            builder.setTitle(getDialogTitle()).setOnDismissListener(this).setPositiveButton(17042126, this).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null);
            AlertDialog dialog = builder.create();
            dialog.create();
            if (showEmergencyCallButton) {
                dialog.getWindow().findViewById(R.id.right_container).setPadding(0, 0, 0, 30);
                dialog.getWindow().findViewById(R.id.button3).setOutlineProvider(null);
            }
            getWindow().setHideOverlayWindows(true);
            dialog.getButton(-1).setFilterTouchesWhenObscured(true);
            dialog.show();
            return;
        }
        Log.e(TAG, "Unlaunchable activity for target package " + targetPackageName + " called for a non-managed-profile " + this.mUserId);
        finish();
    }

    private String getDialogTitle() {
        return ((DevicePolicyManager) getSystemService(DevicePolicyManager.class)).getResources().getString("Core.UNLAUNCHABLE_APP_WORK_PAUSED_TITLE", new Supplier() { // from class: com.android.internal.app.UnlaunchableAppActivity$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final Object get() {
                String lambda$getDialogTitle$0;
                lambda$getDialogTitle$0 = UnlaunchableAppActivity.this.lambda$getDialogTitle$0();
                return lambda$getDialogTitle$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$getDialogTitle$0() {
        return getString(17042125);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        finish();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int which) {
        if (this.mReason != 1) {
            return;
        }
        if (which == -1) {
            final UserManager userManager = UserManager.get(this);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.android.internal.app.UnlaunchableAppActivity$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    UnlaunchableAppActivity.this.lambda$onClick$1(userManager);
                }
            });
        } else if (which == -3) {
            launchEmergencyDialer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$1(UserManager userManager) {
        userManager.requestQuietModeEnabled(false, UserHandle.of(this.mUserId), this.mTarget);
    }

    private void launchEmergencyDialer() {
        startActivity(this.mTelecomManager.createLaunchEmergencyDialerIntent(null).setFlags(343932928));
    }

    private static final Intent createBaseIntent() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(ShortcutConstants.CHOOSER_PACKAGE_NAME, UnlaunchableAppActivity.class.getName()));
        intent.setFlags(276824064);
        return intent;
    }

    public static Intent createInQuietModeDialogIntent(int userId) {
        Intent intent = createBaseIntent();
        intent.putExtra(EXTRA_UNLAUNCHABLE_REASON, 1);
        intent.putExtra("android.intent.extra.user_handle", userId);
        return intent;
    }

    public static Intent createInQuietModeDialogIntent(int userId, IntentSender target, ResolveInfo resolveInfo) {
        Intent intent = createInQuietModeDialogIntent(userId);
        intent.putExtra("android.intent.extra.INTENT", target);
        if (resolveInfo != null) {
            intent.putExtra("android.intent.extra.PACKAGE_NAME", resolveInfo.getComponentInfo().packageName);
        }
        return intent;
    }
}
