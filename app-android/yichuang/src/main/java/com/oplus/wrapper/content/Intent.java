package com.oplus.wrapper.content;

import com.oplus.wrapper.internal.telephony.IccCardConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Intent {
    private final android.content.Intent mTarget;
    public static final int FLAG_RECEIVER_INCLUDE_BACKGROUND = getFlagReceiverIncludeBackground();
    public static final String ACTION_CALL_PRIVILEGED = getActionCallPrivileged();
    public static final String EXTRA_USER_ID = getExtraUserId();
    public static final String EXTRA_TASK_ID = getExtraTaskId();
    public static final String EXTRA_SIM_STATE = getExtraSimState();
    public static final String SIM_STATE_LOADED = getSimStateLoaded();
    public static final String SIM_STATE_ABSENT = getSimStateAbsent();
    public static final String ACTION_USER_STARTED = getActionUserStarted();
    public static final String ACTION_USER_STOPPED = getActionUserStopped();
    public static final String ACTION_OVERLAY_CHANGED = getActionOverlayChanged();
    public static final String EXTRA_USER_HANDLE = getExtraUserHandle();
    public static final String ACTION_PREFERRED_ACTIVITY_CHANGED = getActionPreferredActivityChanged();
    public static final String ACTION_USER_REMOVED = getActionUserRemoved();
    public static final String ACTION_PRE_BOOT_COMPLETED = getPreBootCompleteAction();

    public Intent(android.content.Intent target) {
        this.mTarget = target;
    }

    private static int getFlagReceiverIncludeBackground() {
        return 16777216;
    }

    private static String getActionCallPrivileged() {
        return "android.intent.action.CALL_PRIVILEGED";
    }

    private static String getExtraUserId() {
        return "android.intent.extra.USER_ID";
    }

    private static String getExtraTaskId() {
        return "android.intent.extra.TASK_ID";
    }

    private static String getExtraSimState() {
        return IccCardConstants.INTENT_KEY_ICC_STATE;
    }

    private static String getSimStateLoaded() {
        return IccCardConstants.INTENT_VALUE_ICC_LOADED;
    }

    private static String getSimStateAbsent() {
        return IccCardConstants.INTENT_VALUE_ICC_ABSENT;
    }

    private static String getActionUserStarted() {
        return "android.intent.action.USER_STARTED";
    }

    private static String getActionUserStopped() {
        return "android.intent.action.USER_STOPPED";
    }

    private static String getActionOverlayChanged() {
        return "android.intent.action.OVERLAY_CHANGED";
    }

    private static String getExtraUserHandle() {
        return "android.intent.extra.user_handle";
    }

    private static String getActionPreferredActivityChanged() {
        return "android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED";
    }

    private static String getActionUserRemoved() {
        return "android.intent.action.USER_REMOVED";
    }

    private static String getPreBootCompleteAction() {
        return "android.intent.action.PRE_BOOT_COMPLETED";
    }

    public void prepareToLeaveUser(int userId) {
        this.mTarget.prepareToLeaveUser(userId);
    }

    public void fixUris(int contentUserHint) {
        this.mTarget.fixUris(contentUserHint);
    }
}
