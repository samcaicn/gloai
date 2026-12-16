package android.app;

import android.app.AppOpsManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IAppOpsManagerExt {
    public static final int CUSTOM_NUM_OP = 10004;
    public static final int OP_BACKGROUND_START_ACTIVITY = 10003;
    public static final int OP_CUSTOM_NONE = 10000;
    public static final int OP_DIRECTION_SENSORS = 10002;
    public static final int OP_GET_INSTALLED_APPS = 10001;
    public static final int[] sCustomOpToSwitch = {10001, 10002, 10003};
    public static final String OPSTR_GET_INSTALLED_APPS = "android:get_installed_apps";
    public static final String OPSTR_DIRECTION_SENSORS = "android:direction_sensors";
    public static final String OPSTR_BACKGROUND_START_ACTIVITY = "android:background_start_activity";
    public static final String[] sCustomOpToString = {OPSTR_GET_INSTALLED_APPS, OPSTR_DIRECTION_SENSORS, OPSTR_BACKGROUND_START_ACTIVITY};
    public static final String[] sCustomOpNames = {"GET_INSTALLED_APPS", "DIRECTION_SENSORS", "BACKGROUND_START_ACTIVITY"};
    public static final int[] sCustomRuntimeOps = {10001, 10002, 10003};
    public static final String[] sCustomOpPerms = {"com.android.permission.GET_INSTALLED_APPS", null, null};
    public static final String[] sCustomOpRestrictions = {null, null, null};
    public static final AppOpsManager.RestrictionBypass[] sCustomOpAllowSystemRestrictionBypass = {null, null, null};
    public static final int[] sCustomOpDefaultMode = {3, 3, 3};
    public static final boolean[] sCustomOpDisableReset = {false, false, false};
    public static final HashMap<String, Integer> sCustomOpStrToOp = new HashMap<String, Integer>() { // from class: android.app.IAppOpsManagerExt.1
        {
            put(IAppOpsManagerExt.OPSTR_GET_INSTALLED_APPS, 10001);
            put(IAppOpsManagerExt.OPSTR_DIRECTION_SENSORS, 10002);
            put(IAppOpsManagerExt.OPSTR_BACKGROUND_START_ACTIVITY, 10003);
        }
    };

    default void putCustomRuntimeOps(Map<String, Integer> map) {
    }

    default void putCustomOpStrToOp(Map<String, Integer> map) {
    }

    default Integer getCustomOpToSwitch(int op) {
        return null;
    }

    default Integer getCustomOpToDefaultMode(int op) {
        return null;
    }

    default String getCustomOpToName(int op) {
        return null;
    }

    default String getCustomOpToPermission(int op) {
        return null;
    }

    default String getCustomOpToPublicName(int op) {
        return null;
    }

    default String getCustomOpToRestriction(int op) {
        return null;
    }

    default String getCustomPermissionToOp(Integer opCode) {
        return null;
    }

    default Integer getCustomStrDebugOpToOp(String op) {
        return null;
    }

    default boolean getCustomOpAllowReset(int op) {
        return false;
    }

    default String[] getAllOpStrs(String[] strs) {
        return strs;
    }

    default AppOpsManager.RestrictionBypass getCustomOpAllowSystemBypassRestriction(int op) {
        return null;
    }

    default boolean onCustomOpChanged(AppOpsManager.OnOpChangedListener callback, int op, String packageName) {
        return false;
    }
}
