package com.oplus.wrapper.app.admin;

import android.content.ComponentName;
import android.content.Intent;
import android.os.UserHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DevicePolicyManager {
    private final android.app.admin.DevicePolicyManager mDevicePolicyManager;
    public static final int STATE_USER_UNMANAGED = getStateUserUnmanaged();
    public static final int STATE_USER_SETUP_INCOMPLETE = getStateUserSetupIncomplete();
    public static final int STATE_USER_SETUP_COMPLETE = getStateUserSetupComplete();
    public static final int STATE_USER_SETUP_FINALIZED = getStateUserSetupFinalized();
    public static final int STATE_USER_PROFILE_COMPLETE = getStateUserProfileComplete();
    public static final int STATE_USER_PROFILE_FINALIZED = getStateUserProfileFinalized();

    public DevicePolicyManager(android.app.admin.DevicePolicyManager devicePolicyManager) {
        this.mDevicePolicyManager = devicePolicyManager;
    }

    public boolean packageHasActiveAdmins(String packageName) {
        return this.mDevicePolicyManager.packageHasActiveAdmins(packageName);
    }

    public boolean isDeviceManaged() {
        return this.mDevicePolicyManager.isDeviceManaged();
    }

    public ComponentName getProfileOwnerAsUser(UserHandle user) {
        return this.mDevicePolicyManager.getProfileOwnerAsUser(user);
    }

    public Intent createProvisioningIntentFromNfcIntent(Intent nfcIntent) {
        return this.mDevicePolicyManager.createProvisioningIntentFromNfcIntent(nfcIntent);
    }

    public int getUserProvisioningState() {
        return this.mDevicePolicyManager.getUserProvisioningState();
    }

    public boolean getScreenCaptureDisabled(ComponentName admin, int userHandle) {
        return this.mDevicePolicyManager.getScreenCaptureDisabled(admin, userHandle);
    }

    private static int getStateUserUnmanaged() {
        return 0;
    }

    private static int getStateUserSetupIncomplete() {
        return 1;
    }

    private static int getStateUserSetupComplete() {
        return 2;
    }

    private static int getStateUserSetupFinalized() {
        return 3;
    }

    private static int getStateUserProfileComplete() {
        return 4;
    }

    private static int getStateUserProfileFinalized() {
        return 5;
    }
}
