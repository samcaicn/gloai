package com.android.server.backup;

import android.app.backup.BlobBackupHelper;
import android.content.pm.IShortcutService;
import android.os.ServiceManager;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ShortcutBackupHelper extends BlobBackupHelper {
    private static final int BLOB_VERSION = 1;
    private static final String KEY_USER_FILE = "shortcutuser.xml";
    private static final String TAG = "ShortcutBackupAgent";
    private final int mUserId;

    public ShortcutBackupHelper(int userId) {
        super(1, new String[]{KEY_USER_FILE});
        this.mUserId = userId;
    }

    private IShortcutService getShortcutService() {
        return IShortcutService.Stub.asInterface(ServiceManager.getService("shortcut"));
    }

    protected byte[] getBackupPayload(String key) {
        char c;
        switch (key.hashCode()) {
            case -792920646:
                if (key.equals(KEY_USER_FILE)) {
                    c = 0;
                    break;
                }
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                try {
                    return getShortcutService().getBackupPayload(this.mUserId);
                } catch (Exception e) {
                    Slog.wtf(TAG, "Backup failed", e);
                    return null;
                }
            default:
                Slog.w(TAG, "Unknown key: " + key);
                return null;
        }
    }

    protected void applyRestoredPayload(String key, byte[] payload) {
        char c;
        switch (key.hashCode()) {
            case -792920646:
                if (key.equals(KEY_USER_FILE)) {
                    c = 0;
                    break;
                }
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                try {
                    getShortcutService().applyRestore(payload, this.mUserId);
                    return;
                } catch (Exception e) {
                    Slog.wtf(TAG, "Restore failed", e);
                    return;
                }
            default:
                Slog.w(TAG, "Unknown key: " + key);
                return;
        }
    }
}
