package android.app;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityOptionsExt {
    public static final int LAUNCH_SCENARIO_CANVAS = 2;
    public static final int LAUNCH_SCENARIO_DEFAULT = 0;
    public static final int LAUNCH_SCENARIO_FLEXIBLE = 1;
    public static final int LAUNCH_SCENARIO_SUB_DISPLAY = 3;

    default void setData(Bundle b) {
    }

    default void getData(Bundle b) {
    }

    default boolean isRPLaunch() {
        return false;
    }

    default void setRPLaunch(boolean rpLaunch) {
    }

    default int getZoomLaunchFlags() {
        return 0;
    }

    default void setZoomLaunchFlags(int zoomLaunchFlags) {
    }

    default void setLaunchedFromMultiSearch(boolean fromMultiSearch) {
    }

    default void resetLaunchParams() {
    }

    default boolean getLaunchedFromMultiSearch() {
        return false;
    }

    default void setLaunchedInSplitPosition(int launchedInSplitPosition) {
    }

    default int getLaunchedInSplitPosition() {
        return -1;
    }

    default void setRemoteTaskFlag(int remoteTaskFlag) {
    }

    default int getRemoteTaskFlag() {
        return -1;
    }

    default void setRemoteUuid(String remoteTaskUUID) {
    }

    default String getRemoteUuid() {
        return null;
    }

    default void setRemoteSecurityToken(String remoteSecurityToken) {
    }

    default String getRemoteSecurityToken() {
        return null;
    }

    default int getMultiAppFlags() {
        return 0;
    }

    default void setStartRecentReason(Bundle extraBundle, Bundle opts) {
    }

    default boolean isFlexibleSmartInnerTaskJump() {
        return false;
    }
}
