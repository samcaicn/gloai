package com.android.internal.app;

import android.R;
import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.UserManager;
import android.util.Log;
import com.android.internal.app.AlertController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ConfirmUserCreationActivity extends AlertActivity implements DialogInterface.OnClickListener {
    private static final String TAG = "CreateUser";
    private static final String USER_TYPE = "android.os.usertype.full.SECONDARY";
    private String mAccountName;
    private PersistableBundle mAccountOptions;
    private String mAccountType;
    private boolean mCanProceed;
    private boolean mIsFirstClick;
    private UserManager mUserManager;
    private String mUserName;

    @Override // com.android.internal.app.AlertActivity, android.app.Activity
    public void onCreate(Bundle icicle) {
        super.onCreate(icicle);
        getWindow().addSystemFlags(524288);
        Intent intent = getIntent();
        this.mUserName = intent.getStringExtra("android.os.extra.USER_NAME");
        this.mAccountName = intent.getStringExtra("android.os.extra.USER_ACCOUNT_NAME");
        this.mAccountType = intent.getStringExtra("android.os.extra.USER_ACCOUNT_TYPE");
        this.mAccountOptions = (PersistableBundle) intent.getParcelableExtra("android.os.extra.USER_ACCOUNT_OPTIONS", PersistableBundle.class);
        this.mUserManager = (UserManager) getSystemService(UserManager.class);
        String message = checkUserCreationRequirements();
        if (message == null) {
            finish();
            return;
        }
        AlertController.AlertParams ap = this.mAlertParams;
        ap.mMessage = message;
        ap.mPositiveButtonText = getString(R.string.ok);
        ap.mPositiveButtonListener = this;
        if (this.mCanProceed) {
            ap.mNegativeButtonText = getString(R.string.cancel);
            ap.mNegativeButtonListener = this;
        }
        this.mIsFirstClick = true;
        setupAlert();
    }

    private String checkUserCreationRequirements() {
        String callingPackage = getCallingPackage();
        if (callingPackage == null) {
            throw new SecurityException("User Creation intent must be launched with startActivityForResult");
        }
        try {
            boolean accountExists = false;
            ApplicationInfo appInfo = getPackageManager().getApplicationInfo(callingPackage, 0);
            boolean cantCreateUser = this.mUserManager.hasUserRestriction("no_add_user") || !this.mUserManager.isAdminUser();
            boolean cantCreateAnyMoreUsers = !this.mUserManager.canAddMoreUsers(USER_TYPE);
            Account account = new Account(this.mAccountName, this.mAccountType);
            if (this.mAccountName != null && this.mAccountType != null && (AccountManager.get(this).someUserHasAccount(account) | this.mUserManager.someUserHasSeedAccount(this.mAccountName, this.mAccountType))) {
                accountExists = true;
            }
            this.mCanProceed = true;
            String appName = appInfo.loadLabel(getPackageManager()).toString();
            if (cantCreateUser) {
                setResult(1);
                return null;
            }
            if (!isUserPropertyWithinLimit(this.mUserName, 100) || !isUserPropertyWithinLimit(this.mAccountName, 500) || !isUserPropertyWithinLimit(this.mAccountType, 500) || (this.mAccountOptions != null && !this.mAccountOptions.isBundleContentsWithinLengthLimit(1000))) {
                setResult(1);
                Log.i(TAG, "User properties must not exceed their character limits");
                return null;
            }
            if (cantCreateAnyMoreUsers) {
                setResult(2);
                return null;
            }
            if (accountExists) {
                String message = getString(17041980, new Object[]{appName, this.mAccountName});
                return message;
            }
            String message2 = this.mAccountName;
            return getString(17041981, new Object[]{appName, message2});
        } catch (PackageManager.NameNotFoundException e) {
            throw new SecurityException("Cannot find the calling package");
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int which) {
        setResult(0);
        if (which == -1 && this.mCanProceed && this.mIsFirstClick) {
            this.mIsFirstClick = false;
            Log.i(TAG, "Ok, creating user");
            UserInfo user = this.mUserManager.createUser(this.mUserName, USER_TYPE, 0);
            if (user == null) {
                Log.e(TAG, "Couldn't create user");
                finish();
                return;
            } else {
                this.mUserManager.setSeedAccountData(user.id, this.mAccountName, this.mAccountType, this.mAccountOptions);
                setResult(-1);
            }
        }
        finish();
    }

    private boolean isUserPropertyWithinLimit(String property, int limit) {
        return property == null || property.length() <= limit;
    }
}
