package com.oplus.wrapper.content;

import android.database.ContentObserver;
import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ContentResolver {
    public static final int NOTIFY_NO_DELAY = getNotifyNoDelay();
    private final android.content.ContentResolver mContentResolver;

    public ContentResolver(android.content.ContentResolver contentResolver) {
        this.mContentResolver = contentResolver;
    }

    private static int getNotifyNoDelay() {
        return 32768;
    }

    public void registerContentObserver(Uri uri, boolean notifyForDescendents, ContentObserver observer, int userHandle) {
        this.mContentResolver.registerContentObserver(uri, notifyForDescendents, observer, userHandle);
    }
}
