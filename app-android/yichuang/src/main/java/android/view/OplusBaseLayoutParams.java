package android.view;

import android.os.Parcel;
import android.view.ViewGroup;
import com.oplus.view.OplusLayoutParams;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class OplusBaseLayoutParams extends ViewGroup.LayoutParams {
    public static final int BACK_GESTURE_EXCLUSION_NO_RESTRICTION = 1;
    public static final int BACK_GESTURE_RESTRICTION_DEFAULT = 0;
    public static final int BACK_SWITCH_APP_GESTURE_DISABLED = 2;
    public static final int DEFAULT_STATUS_BAR = 0;
    public static final int DISABLE_STATUS_BAR = 1;
    public static final int ENABLE_STATUS_BAR = 2;
    public static final int FLAG_AMEND_DROP_CUSTOM_ANIMATION = 2048;
    public static final int FLAG_DISABLE_STATUS_BAR = 1048576;
    public static final int FLAG_ENABLE_STATUS_BAR = 2097152;
    public static final int FLAG_FLEXIBLE_ACTIVITY = 2;
    public static final int FLAG_FLEXIBLE_WINDOW_MODE_CANVAS = 128;
    public static final int FLAG_FLEXIBLE_WINDOW_MODE_FLOAT = 16;
    public static final int FLAG_FLEXIBLE_WINDOW_MODE_MINIMIZED = 256;
    public static final int FLAG_FORCE_OVERRIDE_ORIENTATION_ON_SUB_DISPLAY = 8;
    public static final int FLAG_FORCE_SHOW_ON_SUB_DISPLAY = 4;
    public static final int FLAG_IGNORE_HOME_KEY = 33554432;
    public static final int FLAG_IGNORE_HOME_MENU = 16777216;
    public static final int FLAG_IMENU_KEY = 67108864;
    public static final int FLAG_SET_CORNER_RADIUS = 32;
    public static final int FLAG_SET_SHADOW_RADIUS = 64;
    public static final int FLAG_STARTING_WINDOW_BIG_ICON = 768;
    public static final int FLAG_WINDOW_EXPAND_TOUCH_REGION = 512;
    public static final int IGNORE_HOME_KEY = 2;
    public static final int IGNORE_HOME_MENU_KEY = 1;
    public static final int IGNORE_MENU_KEY = 3;
    public static final int OPLUS_FLAG_WINDOW_DEFAULT = 0;
    public static final int OPLUS_FLAG_WINDOW_USER_DEFINED_TOAST = 1;
    public static final int PRIVATE_FLAG_BOTTOM_ALERT_DIALOG = 16777216;
    public static final int PRIVATE_FLAG_NAVIGATION_BAR_LIGHT = Integer.MIN_VALUE;
    public static final int TYPE_DRAG_SCREEN_BACKGROUND = 2301;
    public static final int TYPE_DRAG_SCREEN_FOREGROUND = 2302;
    public static final int TYPE_SYSTEM_BLACKSCREEN_OVERLAY = 2099;
    public static final int TYPE_SYSTEM_DRAGDROP_OVERLAY = 2098;
    public static final int UNSET_ANY_KEY = 0;
    public int backGestureRestriction;
    public int ignoreHomeMenuKey;
    public int isDisableStatusBar;
    public final OplusLayoutParams mOplusLayoutParams;
    public int navigationBarColor;
    public int navigationBarVisibility;
    public int oplusFlags;

    public OplusBaseLayoutParams() {
        this.ignoreHomeMenuKey = 0;
        this.isDisableStatusBar = 0;
        this.navigationBarVisibility = 0;
        this.navigationBarColor = 0;
        this.oplusFlags = 0;
        this.backGestureRestriction = 0;
        this.mOplusLayoutParams = new OplusLayoutParams();
    }

    public OplusBaseLayoutParams(int w, int h) {
        super(w, h);
        this.ignoreHomeMenuKey = 0;
        this.isDisableStatusBar = 0;
        this.navigationBarVisibility = 0;
        this.navigationBarColor = 0;
        this.oplusFlags = 0;
        this.backGestureRestriction = 0;
        this.mOplusLayoutParams = new OplusLayoutParams();
    }

    public void writeToParcel(Parcel out, int parcelableFlags) {
        out.writeInt(this.ignoreHomeMenuKey);
        out.writeInt(this.isDisableStatusBar);
        this.mOplusLayoutParams.writeToParcel(out, parcelableFlags);
        out.writeInt(this.oplusFlags);
        out.writeInt(this.backGestureRestriction);
    }

    public void readFromParcel(Parcel in) {
        this.ignoreHomeMenuKey = in.readInt();
        this.isDisableStatusBar = in.readInt();
        this.mOplusLayoutParams.readFromParcel(in);
        this.oplusFlags = in.readInt();
        this.backGestureRestriction = in.readInt();
    }

    public final int copyFrom(OplusBaseLayoutParams o) {
        int changes = 0;
        if (this.ignoreHomeMenuKey != o.ignoreHomeMenuKey) {
            this.ignoreHomeMenuKey = o.ignoreHomeMenuKey;
        }
        if (this.isDisableStatusBar != o.isDisableStatusBar) {
            this.isDisableStatusBar = o.isDisableStatusBar;
        }
        if (!this.mOplusLayoutParams.equals(o.mOplusLayoutParams)) {
            this.mOplusLayoutParams.set(o.mOplusLayoutParams);
            changes = 0 | 16384;
        }
        if (this.oplusFlags != o.oplusFlags) {
            this.oplusFlags = o.oplusFlags;
        }
        if (this.backGestureRestriction != o.backGestureRestriction) {
            this.backGestureRestriction = o.backGestureRestriction;
        }
        return changes;
    }

    public String toString(String prefix) {
        StringBuilder sb = new StringBuilder(128);
        if (this.isDisableStatusBar != 0) {
            sb.append(" isDisableStatusBar=");
            sb.append(this.isDisableStatusBar);
        }
        sb.append(this.mOplusLayoutParams);
        if (this.oplusFlags != 0) {
            sb.append(" oplusFlags=");
            sb.append(this.oplusFlags);
        }
        if (this.backGestureRestriction != 0) {
            sb.append(" backGestureRestriction=");
            sb.append(this.backGestureRestriction);
        }
        return sb.toString();
    }
}
