package com.android.server.backup;

import android.app.backup.BlobBackupHelper;
import android.companion.ICompanionDeviceManager;
import android.os.ServiceManager;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class CompanionBackupHelper extends BlobBackupHelper {
    private static final int BLOB_VERSION = 1;
    private static final String KEY_COMPANION = "companion";
    private static final String TAG = "CompanionBackupHelper";
    private final int mUserId;

    public CompanionBackupHelper(int userId) {
        super(1, new String[]{KEY_COMPANION});
        this.mUserId = userId;
    }

    protected byte[] getBackupPayload(String key) {
        if (!KEY_COMPANION.equals(key)) {
            return null;
        }
        try {
            ICompanionDeviceManager cdm = ICompanionDeviceManager.Stub.asInterface(ServiceManager.getService("companiondevice"));
            byte[] payload = cdm.getBackupPayload(this.mUserId);
            return payload;
        } catch (Exception e) {
            Slog.e(TAG, "Error getting backup from CompanionDeviceManager.", e);
            return null;
        }
    }

    protected void applyRestoredPayload(String key, byte[] payload) {
        Slog.i(TAG, "Got companion backup data.");
        if (KEY_COMPANION.equals(key)) {
            try {
                ICompanionDeviceManager cdm = ICompanionDeviceManager.Stub.asInterface(ServiceManager.getService("companiondevice"));
                cdm.applyRestoredPayload(payload, this.mUserId);
            } catch (Exception e) {
                Slog.e(TAG, "Error applying restored payload to CompanionDeviceManager.", e);
            }
        }
    }
}
