package com.android.server;

import android.util.EventLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class DropboxLogTags {
    public static final int DROPBOX_FILE_COPY = 81002;

    private DropboxLogTags() {
    }

    public static void writeDropboxFileCopy(String filename, int size, String tag) {
        EventLog.writeEvent(DROPBOX_FILE_COPY, filename, Integer.valueOf(size), tag);
    }
}
