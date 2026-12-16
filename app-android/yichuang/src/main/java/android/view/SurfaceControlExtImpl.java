package android.view;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.oplus.view.IOplusWindowManagerConstans;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SurfaceControlExtImpl implements ISurfaceControlExt {
    public static final int ANIMATION_TYPE_APP_TRANSITION = 1;
    public static final int ANIMATION_TYPE_INVALID = -1;
    public static final int ANIMATION_TYPE_NONE = 0;
    public static final int ANIMATION_TYPE_PAIR_TASK = 3;
    public static final int ANIMATION_TYPE_RECENTS = 2;
    private static final boolean DEBUG = false;
    public static final String STRING_ANIMATION_TYPE_APP_TRANSITION = "app_transition";
    public static final String STRING_ANIMATION_TYPE_RECENTS = "recents_animation";
    public static final String STRING_PAIR_TASK_ANIMATION = "PairTaskAnimationContainer";
    private static final String TAG = "SurfaceControl";
    private static final int TYPE_ANIMATION_LEASH = 8;
    private static final String TYPE_SYSTEM_ONSCREEN_FINGERPRINT = "type=" + String.valueOf(IOplusWindowManagerConstans.BaseLayoutParams.TYPE_SYSTEM_ONSCREEN_FINGERPRINT);
    private static final int TYPE_TRANSITION_ROOT = 7;
    private static final int TYPE_WINDOW_ACTIVITY_RECORD = 3;
    private static final int TYPE_WINDOW_TASK = 1;
    private static final int TYPE_WINDOW_TASK_FRAGMENT = 2;
    private static final int TYPE_WINDOW_TDA = 6;
    private static final int TYPE_WINDOW_WINDOW_STATE = 5;
    private static final int TYPE_WINDOW_WINDOW_TOKEN = 4;
    private int mSurfaceControlType;
    private int mAnimationType = -1;
    private int mLayerId = -1;
    private float mLastAlpha = -1.0f;
    private float mLastX = 0.0f;
    private float mLastY = 0.0f;

    public SurfaceControlExtImpl(Object base) {
    }

    public int getAnimationType(SurfaceControl sc) {
        if (this.mAnimationType == -1) {
            this.mAnimationType = animationStringToType(sc.toString());
        }
        return this.mAnimationType;
    }

    private int animationStringToType(String desc) {
        if (desc.contains(STRING_ANIMATION_TYPE_APP_TRANSITION)) {
            return 1;
        }
        if (desc.contains(STRING_ANIMATION_TYPE_RECENTS)) {
            return 2;
        }
        if (desc.contains(STRING_PAIR_TASK_ANIMATION)) {
            return 3;
        }
        return 0;
    }

    public boolean isFingerprintType(String name) {
        if (name != null && name.contains(TYPE_SYSTEM_ONSCREEN_FINGERPRINT)) {
            return true;
        }
        return false;
    }

    public void updateSurfaceControlInfo(String name, SparseIntArray metadata) {
        try {
            if (!DynamicLoggerObserver.isSystemProcess()) {
                return;
            }
            DynamicLoggerObserver.enableDynamicLoggerIfNeeded();
        } catch (Exception e) {
            Log.e(TAG, "updateSurfaceControlInfo error: " + e.getMessage());
        }
    }

    private void updateSurfaceControlInfo(String name) {
        if (TextUtils.isEmpty(name)) {
            return;
        }
        if (name.startsWith("Task=")) {
            setSurfaceControlType(1);
            return;
        }
        if (name.startsWith("Transition Root")) {
            setSurfaceControlType(7);
            return;
        }
        if (name.startsWith("WindowToken{")) {
            setSurfaceControlType(4);
        } else if (name.startsWith("ActivityRecord{")) {
            setSurfaceControlType(3);
        } else if (name.startsWith("animation-leash")) {
            setSurfaceControlType(3);
        }
    }

    public void setSurfaceControlType(int sfType) {
        this.mSurfaceControlType = sfType;
    }

    public boolean isLogToolRun() {
        return DynamicLoggerObserver.isLogToolRun();
    }

    public boolean logAlpha(float alpha) {
        boolean result = false;
        if (DynamicLoggerObserver.isLogToolRun() && ((alpha == 0.0f || alpha == 1.0f) && this.mLastAlpha != alpha)) {
            result = true;
        }
        this.mLastAlpha = alpha;
        return result;
    }

    public boolean logPosition(float x, float y) {
        boolean result = false;
        if (DynamicLoggerObserver.isLogToolRun()) {
            if (x != this.mLastX && (x == 0.0f || this.mLastX == 0.0f)) {
                result = true;
            } else if (y != this.mLastY && (y == 0.0f || this.mLastY == 0.0f)) {
                result = true;
            } else if (Math.abs(x - this.mLastX) > 50.0f || Math.abs(y - this.mLastY) > 50.0f) {
                result = true;
            }
        }
        this.mLastX = x;
        this.mLastY = y;
        return result;
    }

    public void setLayerId(int layerId) {
        this.mLayerId = layerId;
    }

    public int getLayerId() {
        return this.mLayerId;
    }
}
