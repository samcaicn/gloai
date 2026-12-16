package com.oplus.wrapper.content;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ClipDescription {
    public static final String MIMETYPE_APPLICATION_SHORTCUT = getMimetypeApplicationShortcut();
    public static final String MIMETYPE_APPLICATION_ACTIVITY = getMimetypeApplicationActivity();
    public static final String MIMETYPE_APPLICATION_TASK = getMimetypeApplicationTask();
    public static final String EXTRA_PENDING_INTENT = getExtraPendingIntent();
    public static final String EXTRA_LOGGING_INSTANCE_ID = getExtraLoggingInstanceId();

    private ClipDescription() {
    }

    private static String getMimetypeApplicationShortcut() {
        return "application/vnd.android.shortcut";
    }

    private static String getMimetypeApplicationActivity() {
        return "application/vnd.android.activity";
    }

    private static String getMimetypeApplicationTask() {
        return "application/vnd.android.task";
    }

    private static String getExtraPendingIntent() {
        return "android.intent.extra.PENDING_INTENT";
    }

    private static String getExtraLoggingInstanceId() {
        return "android.intent.extra.LOGGING_INSTANCE_ID";
    }
}
