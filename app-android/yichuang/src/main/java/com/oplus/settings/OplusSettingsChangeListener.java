package com.oplus.settings;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class OplusSettingsChangeListener extends ContentObserver {
    public abstract void onSettingsChange(boolean z, String str, int i);

    public OplusSettingsChangeListener(Handler handler) {
        super(handler);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean selfChange) {
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean selfChange, Uri uri) {
        filterUserId(selfChange, uri);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean selfChange, Uri uri, int userId) {
        filterUserId(selfChange, uri);
    }

    private void filterUserId(boolean selfChange, Uri uri) {
        try {
            int id = Integer.valueOf(uri.getQueryParameter(OplusSettingsConfig.PARAMS_USER_ID)).intValue();
            if (OplusSettings.isSystemProcess()) {
                onSettingsChange(selfChange, uri.getPath(), id);
            } else if (id != UserHandle.myUserId()) {
                Log.w("CSListener", "filterUserId else selfChange=" + selfChange + " uri=" + uri.toString());
            } else {
                onSettingsChange(selfChange, uri.getPath(), id);
            }
        } catch (Exception e) {
            Log.e("CSListener", "filterUserId ERROR selfChange=" + selfChange + " uri=" + uri.toString(), e);
        }
    }
}
