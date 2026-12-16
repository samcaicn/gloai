package com.oplus.flexiblewindow;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.ActivityThread;
import android.app.AppGlobals;
import android.app.Application;
import android.app.IActivityThreadExt;
import android.app.OplusActivityTaskManager;
import android.app.TaskInfo;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.Log;
import android.util.MergedConfiguration;
import android.view.Display;
import android.view.IRecentsAnimationController;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback;
import com.oplus.flexiblewindow.IMinimizedCallback;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplus.wrapper.view.IRecentsAnimationController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.IntPredicate;
import oplus.content.res.OplusExtraConfiguration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FlexibleWindowManager {
    public static final String ACTION_POCKET_STUDIO = "oplus.intent.action.pocket.studio.canvas";
    public static final String AVOID_MOVE_TO_FRONT = "android.activity.avoidMoveToFront";
    public static final int BIG_SCREEN_SMALLEST_SWDP = 600;
    public static final float CORNER_RADIUS_AMEND = 0.5f;
    public static final float CORNER_RADIUS_WEIGHT = 1.7f;
    private static final float DEFAULT_FLEXIBLE_WINDOW_RATIO = 1.7777778f;
    public static final int FLEXIBLE_ACTIVITY_BOUNDS_DEFAULT = 0;
    public static final int FLEXIBLE_ACTIVITY_BOUNDS_SMALL = 1;
    public static final int FLEXIBLE_ACTIVITY_POSITION_INVALID = -1;
    public static final int FLEXIBLE_ACTIVITY_POSITION_LEFT = 1;
    public static final int FLEXIBLE_ACTIVITY_POSITION_RIGHT = 2;
    public static final int FLEXIBLE_FIRST_SYSTEM_EVENT = 1000;
    public static final int FLEXIBLE_FIRST_TASK_EVENT = 2000;
    public static final int FLEXIBLE_POCKET_STUDIO_UNSUPPORTED = 0;
    public static final int FLEXIBLE_RESIZE_MODE_COMPAT = 2;
    public static final int FLEXIBLE_RESIZE_MODE_COMPAT_FULLSCREEN = 3;
    public static final int FLEXIBLE_RESIZE_MODE_FREEFORM = 4;
    public static final int FLEXIBLE_RESIZE_MODE_SPLITSCREEN = 1;
    private static final int FLEXIBLE_SPLIT_INVALID_SIZE = 2;
    public static final int FLEXIBLE_SYSTEM_EVENT_FREEFORM_FLING = 1004;
    public static final int FLEXIBLE_SYSTEM_EVENT_FREEFORM_MOVING_START = 1003;
    public static final int FLEXIBLE_SYSTEM_EVENT_FREEFORM_SCALE = 1005;
    public static final int FLEXIBLE_SYSTEM_EVENT_FULL_SCREEN = 1006;
    public static final int FLEXIBLE_SYSTEM_EVENT_HIDE_MENU = 1002;
    public static final int FLEXIBLE_SYSTEM_EVENT_SHOW_MENU = 1001;
    public static final int FLEXIBLE_TASK_CLOSE_EVENT = 2003;
    public static final int FLEXIBLE_TASK_FULL_EVENT = 2001;
    public static final int FLEXIBLE_TASK_MENU_DISMISS_EVENT = 2012;
    public static final int FLEXIBLE_TASK_MENU_SHOW_EVENT = 2011;
    public static final int FLEXIBLE_TASK_MINI_EVENT = 2002;
    public static final int FLEXIBLE_TASK_TRANSIT_OPEN_START = 101;
    public static final int FLEXIBLE_TASK_TRANSIT_TO_FRONT_START = 103;
    public static final int FLEXIBLE_WINDOW_DRAG_FLAG = 100;
    public static final int FLEXIBLE_WINDOW_FREEFORM_MODE = 1;
    public static final int FLEXIBLE_WINDOW_INVALID_MODE = -1;
    public static final String FLEXIBLE_WINDOW_MINI_RECT = "flexible_window_mini_rect";
    public static final int FLEXIBLE_WINDOW_SPLIT_SCREEN_MODE = 2;
    private static final String FORBID_SPLITSCREEN_FEATURE = "oplus.customize.splitscreen.disable";
    public static final String KEY_ACTIVITY_DISPATCH_TASK_INFO_CHANGE = "androidx.flexible.activityDispatchTaskInfoChange";
    public static final String KEY_ACTIVITY_NO_ANIM = "androidx.flexible.activityNoAnimation";
    public static final String KEY_CANVAS_FOCUS_INDEX = "androidx.flexible.focusIndex";
    public static final String KEY_CANVAS_INTENT_LIST = "androidx.flexible.intentList";
    public static final String KEY_CANVAS_LAYOUT_ORIENTATION = "androidx.flexible.layoutOrientation";
    public static final String KEY_CANVAS_TASK_ID_LIST = "androidx.flexible.taskIdList";
    public static final String KEY_CANVAS_USER_ID = "androidx.flexible.userId";
    public static final String KEY_CANVAS_USER_ID_LIST = "androidx.flexible.userIdList";
    public static final String KEY_CONTAINER_TASK_ACTIVITY_HASH = "flexible_container_task_activity_hash";
    public static final String KEY_CONTAINER_TASK_ACTIVITY_TOKEN = "flexible_container_task_activity_token";
    private static final String KEY_EXTRA_BUNDLE = "androidx.activity.extra";
    public static final String KEY_EXTRA_FLEXIBLE_WINDOW_RECT = "android.intent.extra.FLEXIBLE_WINDOW_RECT";
    public static final String KEY_EXTRA_TASK_RECOMMEND_ORIENTATION = "androidx.activity.TaskRecommendOrientation";
    public static final String KEY_FLEXIBLE_ACTIVITY_BOUNDS = "androidx.activity.FlexibleBounds";
    public static final String KEY_FLEXIBLE_ACTIVITY_DESCENDANT = "androidx.activity.FlexibleDescendant";
    public static final String KEY_FLEXIBLE_ACTIVITY_IS_FOLLOW = "androidx.activity.FlexibleIsFollow";
    public static final String KEY_FLEXIBLE_ACTIVITY_POSITION = "androidx.activity.FlexiblePosition";
    public static final String KEY_FLEXIBLE_APP_LOCKED = "flexible_embeed_task_app_locked";
    public static final String KEY_FLEXIBLE_APP_LOCK_LAUNCH_BY_CONTAINER = "flexible_app_lock_launch_by_container";
    public static final String KEY_FLEXIBLE_COMPAT_RATIO = "androidx.flexible.CompatRatio";
    public static final String KEY_FLEXIBLE_CONFIG_WITH_CONTAINER = "flexible_embeed_task_config_with_container";
    public static final String KEY_FLEXIBLE_IS_ORIGINAL_RESIZABLE = "androidx.flexible.IsOriginalResizable";
    public static final String KEY_FLEXIBLE_LAUNCH_BOUNDS = "androidx.flexible.LaunchBounds";
    public static final String KEY_FLEXIBLE_LAUNCH_FILLIN_BOUNDS = "androidx.flexible.LaunchFillInBounds";
    public static final String KEY_FLEXIBLE_LAUNCH_MAX_BOUNDS = "androidx.flexible.LaunchMaxBounds";
    public static final String KEY_FLEXIBLE_LAUNCH_PREDICT_BOUNDS = "androidx.flexible.LaunchPredictBounds";
    public static final String KEY_FLEXIBLE_LAUNCH_PREDICT_FILLIN_BOUNDS = "androidx.flexible.LaunchPredictFillInBounds";
    public static final String KEY_FLEXIBLE_LAUNCH_PREDICT_MAX_BOUNDS = "androidx.flexible.LaunchPredictMaxBounds";
    public static final String KEY_FLEXIBLE_LAUNCH_PREDICT_RESIZEABLE_MODE = "androidx.flexible.LaunchPredictResizeableMode";
    public static final String KEY_FLEXIBLE_LAUNCH_PREFERRED_BOUNDS = "androidx.flexible.LaunchPreferredBounds";
    public static final String KEY_FLEXIBLE_RESIZE_MODE = "androidx.flexible.ResizeMode";
    public static final String KEY_FLEXIBLE_SCREEN_ORIENTATION = "androidx.flexible.ScreenOrientation";
    public static final String KEY_FLEXIBLE_SMART_INNER_TASK_JUMP = "key_flexible_smart_inner_task_jump";
    public static final String KEY_FLEXIBLE_SPLIT_SUPPORT_MULTI_INSTANCE = "flexible_split_support_multi_instance";
    public static final String KEY_FLEXIBLE_STABLE_RECT = "androidx.flexible.StableRect";
    public static final String KEY_FLEXIBLE_START_ACTIVITY = "androidx.activity.StartFlexibleActivity";
    public static final String KEY_FLEXIBLE_TASK_SHOW_UNSUPPORTED_TOAST = "androidx.activity.ShowUnSupportToast";
    public static final String KEY_FLEXIBLE_TASK_STATE = "key_flexible_task_state";
    public static final String KEY_FLEXIBLE_VISUAL_BOUNDS = "androidx.flexible.VisualBounds";
    public static final String KEY_FLEXIBLE_WINDOW_METRICS_BOUNDS = "androidx.flexible.WindowMetricsBounds";
    public static final String KEY_INTENT_PKG_NAME = "androidx.flexible.packagename";
    private static final String KEY_INTERRUPT_START_ACTIVITY_SEQ_ID = "interrupt.transition.startActivity.seqId";
    public static final String KEY_LAUNCH_ADJACENT = "androidx.flexible.adjacent";
    public static final String KEY_LAUNCH_CONTAINER_TASK_ID = "androidx.activity.LaunchContainerTaskId";
    public static final String KEY_LAUNCH_EMBEDDED_TASK_ID = "androidx.activity.LaunchEmbeddedTaskId";
    public static final String KEY_LAUNCH_EXIT_MINIMIZED = "androidx.flexible.exitMinimized";
    public static final String KEY_LAUNCH_FLEXIBLE_TASK_ID = "androidx.activity.LaunchFlexibleTaskId";
    public static final String KEY_LAUNCH_NEW_TASK_FULLSCREEN = "androidx.flexible.newtask.fullscreen";
    public static final String KEY_LAUNCH_TASK_ADJUST_INPUT_METHOD = "androidx.activity.AdjustInputMethod";
    public static final String KEY_LAUNCH_TASK_CAPTION_NAME = "androidx.activity.CaptionName";
    public static final String KEY_LAUNCH_TASK_CHANGE_TO_SPLIT = "androidx.activity.ChangeToSplit";
    public static final String KEY_LAUNCH_TASK_CONTAINER = "androidx.activity.IsTaskContainer";
    public static final String KEY_LAUNCH_TASK_CORNER_RADIUS = "androidx.activity.LaunchCornerRadius";
    public static final String KEY_LAUNCH_TASK_EMBEDDED = "androidx.activity.LaunchEmbedded";
    public static final String KEY_LAUNCH_TASK_FOCUS_CHANGE_WITH_NONFLEXIBLE = "androidx.activity.FocusChangeWithNonFlexible";
    public static final String KEY_LAUNCH_TASK_HAS_CAPTION = "androidx.activity.HasCaption";
    public static final String KEY_LAUNCH_TASK_IGNORE_SYSTEM_BAR = "androidx.activity.IgnoreSystemBar";
    public static final String KEY_LAUNCH_TASK_IS_MINIMIZED = "key_flexible_is_minimized";
    public static final String KEY_LAUNCH_TASK_MAINTAIN_TASK_STATE = "androidx.activity.MaintainTaskState";
    public static final String KEY_LAUNCH_TASK_MAX_SCALE = "androidx.activity.MaxScale";
    public static final String KEY_LAUNCH_TASK_MIN_SCALE = "androidx.activity.MinScale";
    public static final String KEY_LAUNCH_TASK_NEED_DAFAULT_ANIMATION = "androidx.activity.NeedDefaultAnimation";
    public static final String KEY_LAUNCH_TASK_PREV_TASK_ID = "androidx.activity.PrevTaskId";
    public static final String KEY_LAUNCH_TASK_RESIZABLE = "androidx.activity.LaunchResizable";
    public static final String KEY_LAUNCH_TASK_SCALE = "androidx.activity.LaunchScale";
    public static final String KEY_LAUNCH_TASK_SCENARIO = "androidx.activity.LaunchScenario";
    public static final String KEY_LAUNCH_TASK_SHADOW_RADIUS = "androidx.activity.LaunchShadowRadius";
    public static final String KEY_LAUNCH_TASK_SHOW_WINDOW_RESIZE_BAR = "androidx.activity.ShowWindowResizeBar";
    public static final String KEY_LAUNCH_TASK_SIMULATED_DENSITY = "androidx.activity.SimulatedDensity";
    public static final String KEY_LAUNCH_TASK_SIMULATED_WIDTH = "androidx.activity.SimulatedWidth";
    public static final String KEY_LAUNCH_TASK_SUPPORT_RATIOS = "androidx.activity.SupportRatios";
    public static final String KEY_MASK_SHOWING = "androidx.flexible.minimized.mask.showing";
    public static final String KEY_MINIMIZED_CORNER_RADIUS = "androidx.flexible.minimized.corner.radius";
    public static final String KEY_MINIMIZED_CORNER_WEIGHT = "androidx.flexible.minimized.corner.weight";
    public static final String KEY_MINIMIZED_LOCATION_RECT = "androidx.flexible.minimized.location.rect";
    public static final String KEY_ONLY_SET_BOUNDS = "flexible_only_set_bounds";
    public static final String KEY_PARALLEL_WINDOW_MODE = "androidx.activity.ParallelWindowMode";
    public static final String KEY_REMOVE_TASK_DETACH = "flexible_key_remove_task_detach";
    public static final String KEY_RESIZE_FOR_ORIENTATION_CHANGE = "androidx.activity.ResizeForOrientationChange";
    public static final String KEY_SEND_USER_LEAVE_HINT = "sendUserLeaveHint";
    public static final String KEY_SOURCE_FLEXIBLE_TASK_ID = "androidx.activity.source_flexible_task_id";
    public static final String KEY_SUB_DISPLAY_START_FROM_EXTRA_LAUNCHER = "subDisplay.activity.StartFromExtraLauncher";
    public static final String KEY_SUPPORT_SPLIT_SCREEN_WINDOWING_MODE = "androidx.activity.SupportsSplitScreenWindowingMode";
    public static final String KEY_TASK_FRAME = "androidx.flexible.taskFrame";
    public static final String KEY_TASK_HANDLE_FRAME = "androidx.flexible.taskHandleFrame";
    public static final String KEY_TASK_VIEW_FRAME = "androidx.flexible.taskViewFrame";
    public static final String KEY_TO_RECENTS = "toRecents";
    public static final String KEY_ZOOM_TASK_SCALE_RECT = "androidx.activity.zoomScaleRect";
    public static final int LAUNCH_SCENARIO_CANVAS = 2;
    public static final int LAUNCH_SCENARIO_DEFAULT = 0;
    public static final int LAUNCH_SCENARIO_FLEXIBLE = 1;
    public static final int LAUNCH_SCENARIO_SUB_DISPLAY = 3;
    public static final int LAUNCH_TASK_MARGIN = 8;
    public static final int LAYOUT_ORIENTATION_HORIZONTAL = 2;
    public static final int LAYOUT_ORIENTATION_UNSET = 0;
    public static final int LAYOUT_ORIENTATION_VERTICAL = 1;
    public static final int MARGIN_GLOBAL_MODE = 16;
    public static final int MARGIN_SECURE_RESERVE = 56;
    public static final float MINIMIZED_BIG_SCREEN_SCALE = 0.89f;
    public static final int MINIMIZED_CORNER_RADIUS_LARGE_SCREEN = 19;
    public static final float MINIMIZED_CORNER_RADIUS_PHONE = 16.0f;
    public static final float MINIMIZED_PHONE_DISPLAY_RATIO = 0.06f;
    public static final String NEW_TASK_CHANGE_CALLIGUID_FLAG = "androidx.activity.NewTaskChangeCallingUidFlag";
    public static final String NEW_TASK_FORCE_LINK_FLAG = "androidx.activity.NewTaskForceLinkFlag";
    public static final String NEW_TASK_FORCE_LINK_PREV_TASK_ID = "androidx.activity.NewTaskForceLinkPrevTaskId";
    public static final String NEW_TASK_NEW_CANVAS_INTENT_FLAG = "androidx.activity.NewCanvasIntentFlag";
    public static final String NEW_TASK_REPLACED_TASK_ID = "androidx.activity.ReplacedTaskId";
    public static final String NEW_TASK_REPLACING_INTENT = "androidx.activity.NewReplacingIntent";
    public static final String NEW_TASK_REPLACING_USEID = "androidx.activity.NewReplacingUserId";
    public static final float OPEN_VISIBLE_PROPORTION = 0.03f;
    public static final String PACKAGE_POCKET_STUDIO_WINDOW_UI = "com.oplus.pscanvas";
    private static final String SETTINGS_FORBID_SPLITSCREEN = "forbid_splitscreen_by_ep";
    private static final String TAG = "FlexibleWindowManager";
    public static final int THREE_SPLIT_CORNER_RADIUS = 14;
    public static final int THREE_SPLIT_PADDING = 10;
    public static final int TWO_SPLIT_CORNER_RADIUS = 12;
    public static final String TYPE_TOGGLE_TO_FLEXIBLE_TASK = "type_toggle_to_flexible_task";
    public static final String TYPE_TOGGLE_TO_POCKET_STUDIO = "type_toggle_to_pocket_studio";
    private static volatile FlexibleWindowManager sInstance;
    private boolean mHasFSDFeature;
    private final boolean mHasFlexibleFreeformFeature;
    private boolean mHasPocketStudioFeature;
    private boolean mIsFlipDevice;
    private boolean mIsFoldDevice;
    private final ArrayMap<IEmbeddedWindowCallback, EmbeddedWindowContainerCallbackDelegate> mCallbackMap = new ArrayMap<>();
    private OplusActivityTaskManager mOAtms = OplusActivityTaskManager.getInstance();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface IMinimizedAnimationCallback {
        void hasShowMask(Bundle bundle);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface IEmbeddedWindowCallback {
        void adjustFlexiblePositionForIme(boolean z, int i);

        void autoScaleToOriginPosition();

        void notifyCanvasContainerReleaseTasks();

        void notifyDragStart();

        void notifyFlexibleTaskVanish(int i);

        void notifyFlexibleTaskVanish(ActivityManager.RunningTaskInfo runningTaskInfo);

        void notifyTaskToFullScreen(int i);

        void onCanvasPositionChanged();

        void onRecentsAnimationExecuting(boolean z, int i);

        void startReplaceSplitWhenNormalSplit(int i, Intent intent, int i2, int i3);

        void startThreeSplitFromNormalSplit(Intent intent, int i);

        default void notifyTaskRectOrientationChange(ActivityManager.RunningTaskInfo taskInfo, Rect rect) {
        }

        default void notifyTaskEmbeddedStatus(ActivityManager.RunningTaskInfo taskInfo, boolean isBind) {
        }

        default void notifyWindowStateHasDrawn(ActivityManager.RunningTaskInfo taskInfo) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class EmbeddedWindowContainerCallbackDelegate extends IEmbeddedWindowContainerCallback.Stub {
        private final IEmbeddedWindowCallback mCallBack;

        public EmbeddedWindowContainerCallbackDelegate(IEmbeddedWindowCallback callBack) {
            this.mCallBack = callBack;
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void adjustFlexiblePositionForIme(boolean imeVisible, int offset) {
            if (this.mCallBack != null) {
                this.mCallBack.adjustFlexiblePositionForIme(imeVisible, offset);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void onRecentsAnimationExecuting(boolean executing, int reorderMode) {
            if (this.mCallBack != null) {
                this.mCallBack.onRecentsAnimationExecuting(executing, reorderMode);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void autoScaleToOriginPosition() {
            if (this.mCallBack != null) {
                this.mCallBack.autoScaleToOriginPosition();
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void startThreeSplitFromNormalSplit(Intent intent, int userId) {
            if (this.mCallBack != null) {
                this.mCallBack.startThreeSplitFromNormalSplit(intent, userId);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void startReplaceSplitWhenNormalSplit(int taskId, Intent intent, int userId, int index) {
            if (this.mCallBack != null) {
                this.mCallBack.startReplaceSplitWhenNormalSplit(taskId, intent, userId, index);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyFlexibleTaskVanish(ActivityManager.RunningTaskInfo taskInfo) {
            if (this.mCallBack != null) {
                this.mCallBack.notifyFlexibleTaskVanish(taskInfo);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyCanvasContainerReleaseTasks() {
            if (this.mCallBack != null) {
                this.mCallBack.notifyCanvasContainerReleaseTasks();
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void onCanvasPositionChanged() {
            if (this.mCallBack != null) {
                this.mCallBack.onCanvasPositionChanged();
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyDragStart() {
            if (this.mCallBack != null) {
                this.mCallBack.notifyDragStart();
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyTaskToFullScreen(int taskId) {
            if (this.mCallBack != null) {
                this.mCallBack.notifyTaskToFullScreen(taskId);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyTaskRectOrientationChange(ActivityManager.RunningTaskInfo taskInfo, Rect rect) {
            this.mCallBack.notifyTaskRectOrientationChange(taskInfo, rect);
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyTaskEmbeddedStatus(ActivityManager.RunningTaskInfo taskInfo, boolean isBind) {
            if (this.mCallBack != null) {
                this.mCallBack.notifyTaskEmbeddedStatus(taskInfo, isBind);
            }
        }

        @Override // com.oplus.flexiblewindow.IEmbeddedWindowContainerCallback
        public void notifyWindowStateHasDrawn(ActivityManager.RunningTaskInfo taskInfo) {
            if (this.mCallBack != null) {
                this.mCallBack.notifyWindowStateHasDrawn(taskInfo);
            }
        }
    }

    private FlexibleWindowManager() {
        OplusFeatureConfigManager featureManager = OplusFeatureConfigManager.getInstance();
        this.mHasPocketStudioFeature = featureManager.hasFeature("oplus.software.pocketstudio.support");
        this.mIsFoldDevice = featureManager.hasFeature("oplus.hardware.type.fold");
        boolean z = true;
        this.mIsFlipDevice = featureManager.hasFeature("oplus.hardware.type.fold") && featureManager.hasFeature("oplus.software.fold_remap_display_disabled");
        if ((!this.mIsFoldDevice || !featureManager.hasFeature("oplus.software.fold_remap_display_disabled") || !featureManager.hasFeature("oplus.software.flexible.subdisplay.support")) && !SystemProperties.getBoolean("sys.debug.scale.sub_display", false)) {
            z = false;
        }
        this.mHasFSDFeature = z;
        this.mHasFlexibleFreeformFeature = featureManager.hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_FLEXIBLE_FREEFORM_SUPPORT);
    }

    public static FlexibleWindowManager getInstance() {
        if (sInstance == null) {
            synchronized (FlexibleWindowManager.class) {
                if (sInstance == null) {
                    sInstance = new FlexibleWindowManager();
                }
            }
        }
        return sInstance;
    }

    public boolean registerFlexibleWindowObserver(IFlexibleWindowObserver observer) {
        try {
            return this.mOAtms.registerFlexibleWindowObserver(observer);
        } catch (RemoteException e) {
            Log.e(TAG, "registerFlexibleWindowObserver remoteException ", e);
            return false;
        }
    }

    public boolean unregisterFlexibleWindowObserver(IFlexibleWindowObserver observer) {
        try {
            return this.mOAtms.unregisterFlexibleWindowObserver(observer);
        } catch (RemoteException e) {
            Log.e(TAG, "unregisterFlexibleWindowObserver remoteException ", e);
            return false;
        }
    }

    public Bundle calculateFlexibleWindowBounds(Intent intent, int appOrientation, int displayId) {
        try {
            if (intent == null || displayId == -1) {
                Log.e(TAG, "no intent or invalid display for calculating bounds");
                return new Bundle();
            }
            return this.mOAtms.calculateFlexibleWindowBounds(intent, appOrientation, displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "calculateFlexibleWindowBounds remoteException ", e);
            return new Bundle();
        }
    }

    public void setInterceptBackPressedOnTaskRoot(WindowContainerToken token, boolean interceptBackPressed) {
        try {
            ActivityTaskManager.getService().getWindowOrganizerController().getTaskOrganizerController().setInterceptBackPressedOnTaskRoot(token, interceptBackPressed);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void applyTransaction(WindowContainerTransaction windowContainerTransaction) {
        try {
            ActivityTaskManager.getService().getWindowOrganizerController().applyTransaction(windowContainerTransaction);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isSupportPocketStudio(Context context) {
        Context applicationContext;
        if (!this.mHasPocketStudioFeature || context == null || (applicationContext = context.getApplicationContext()) == null || applicationContext.getResources() == null || applicationContext.getResources().getConfiguration() == null) {
            return false;
        }
        if (!this.mIsFlipDevice) {
            return true;
        }
        Display display = ((WindowManager) applicationContext.getSystemService(WindowManager.class)).getDefaultDisplay();
        int height = display.getMode().getPhysicalHeight();
        int width = display.getMode().getPhysicalWidth();
        return ((float) Math.max(height, width)) / ((float) Math.min(height, width)) > 1.7777778f;
    }

    public boolean isInPocketStudio(int displayId) {
        try {
            return this.mOAtms.isInPocketStudio(displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "isInPocketStudio remoteException ", e);
            return false;
        }
    }

    public boolean isInPocketStudioForStandard(int displayId) {
        try {
            return this.mOAtms.isInPocketStudioForStandard(displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "isInPocketStudioForStandard remoteException ", e);
            return false;
        }
    }

    public Map<Integer, Rect> getPocketStudioTaskRegion(int displayId) {
        try {
            return this.mOAtms.getPocketStudioTaskRegion(displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "getPocketStudioTaskRegion remoteException ", e);
            return Collections.emptyMap();
        }
    }

    public void setMinimizedPocketStudio(boolean minimized, int displayId) {
        try {
            this.mOAtms.setMinimizedPocketStudio(minimized, displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "setMinimizedPocketStudio remoteException ", e);
        }
    }

    public boolean isMinimizedPocketStudio(int displayId) {
        try {
            return this.mOAtms.isMinimizedPocketStudio(displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "isMinimizedPocketStudio remoteException ", e);
            return false;
        }
    }

    public boolean isClickAtPocketStudioArea(int displayId, int rowX, int rowY) {
        try {
            return this.mOAtms.isClickAtPocketStudioArea(displayId, rowX, rowY);
        } catch (RemoteException e) {
            Log.e(TAG, "isClickAtPocketStudioArea remoteException ", e);
            return false;
        }
    }

    public void setFlexibleFrame(int taskId, Bundle bundle) {
        try {
            this.mOAtms.setFlexibleFrame(taskId, bundle);
        } catch (RemoteException e) {
            Log.e(TAG, "setFlexibleFrame remoteException ", e);
        }
    }

    public List<ActivityManager.RecentTaskInfo> getRecentEmbeddedTasksForContainer(int containerTaskId) {
        if (containerTaskId == -1) {
            return new ArrayList();
        }
        try {
            return this.mOAtms.getRecentEmbeddedTasksForContainer(containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "getRecentEmbeddedTasksForContainer remoteException ", e);
            return new ArrayList();
        }
    }

    public List<Integer> getEmbeddedChildren(int containerTaskId) {
        if (containerTaskId <= 0) {
            return new ArrayList();
        }
        try {
            return this.mOAtms.getEmbeddedChildren(containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "getEmbeddedChildren remoteException ", e);
            return new ArrayList();
        }
    }

    public void notifyEmbeddedTasksChangeFocus(boolean isStateSteady, int containerTaskId) {
        try {
            this.mOAtms.notifyEmbeddedTasksChangeFocus(isStateSteady, containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "notifyEmbeddedTasksChangeFocus remoteException ", e);
        }
    }

    public void notifyFlexibleSplitScreenStateChanged(String event, Bundle bundle, int containerTaskId) {
        try {
            this.mOAtms.notifyFlexibleSplitScreenStateChanged(event, bundle, containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "notifyEmbeddedTasksChangeFocus remoteException ", e);
        }
    }

    public void setEmbeddedContainerTask(int embeddedTaskId, int containerTaskId) {
        try {
            this.mOAtms.setEmbeddedContainerTask(embeddedTaskId, containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "setEmbeddedContainerTask remoteException ", e);
        }
    }

    public void updateTaskVisibility(WindowContainerToken windowContainerToken, int containerTaskId, boolean visible, boolean skipBackToPrevTask, boolean force) {
        try {
            this.mOAtms.updateTaskVisibility(windowContainerToken, containerTaskId, visible, skipBackToPrevTask, force);
        } catch (RemoteException e) {
            Log.e(TAG, "updateTaskVisibility remoteException ", e);
        }
    }

    public void removeEmbeddedContainerTask(int embeddedTaskId, int containerTaskId) {
        try {
            this.mOAtms.removeEmbeddedContainerTask(embeddedTaskId, containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "removeEmbeddedContainerTask remoteException ", e);
        }
    }

    public void exitFlexibleEmbeddedTask(int embeddedTaskId) {
        try {
            this.mOAtms.exitFlexibleEmbeddedTask(embeddedTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "removeEmbeddedContainerTask remoteException ", e);
        }
    }

    public void setFlexibleTaskEmbedding(int embeddedTaskId, boolean state) {
        try {
            this.mOAtms.setFlexibleTaskEmbedding(embeddedTaskId, state);
        } catch (RemoteException e) {
            Log.e(TAG, "setFlexibleTaskEmbedding remoteException ", e);
        }
    }

    public void resetFlexibleTask(int embeddedTaskId, boolean needResize, boolean doAnimation) {
        try {
            this.mOAtms.resetFlexibleTask(embeddedTaskId, needResize, doAnimation);
        } catch (RemoteException e) {
            Log.e(TAG, "resetFlexibleTask remoteException ", e);
        }
    }

    public void clearEmbeddedContainerTask(int[] embeddedTaskIdList, int containerTaskId) {
        if (embeddedTaskIdList == null) {
            return;
        }
        try {
            if (embeddedTaskIdList.length <= 0) {
                return;
            }
            this.mOAtms.clearEmbeddedContainerTask(embeddedTaskIdList, containerTaskId);
        } catch (RemoteException e) {
            Log.e(TAG, "clearEmbeddedContainerTask remoteException ", e);
        }
    }

    public boolean startFlexibleWindowForRecentTasks(int taskId, Rect rect) {
        if (hasForbidScreenScreenFeature()) {
            Log.i(TAG, "flexibleWindowForRecentTasks is disabled for enterprise order");
            return false;
        }
        if (isEnterpriseDisableSplitScreen()) {
            Log.i(TAG, "flexibleWindowForRecentTasks isEnterpriseDisableSplitScreen");
            return false;
        }
        Log.i(TAG, "flexibleWindowForRecentTasks taskId:" + taskId);
        try {
            return this.mOAtms.startFlexibleWindowForRecentTasks(taskId, rect);
        } catch (RemoteException e) {
            Log.e(TAG, "flexibleWindowForRecentTasks RemoteException");
            return false;
        }
    }

    private boolean hasForbidScreenScreenFeature() {
        try {
            return AppGlobals.getPackageManager().hasSystemFeature(FORBID_SPLITSCREEN_FEATURE, 0);
        } catch (RemoteException e) {
            Log.e(TAG, "hasForbidScreenScreenFeature RemoteException");
            return false;
        }
    }

    private boolean isEnterpriseDisableSplitScreen() {
        try {
            return Settings.Secure.getInt(AppGlobals.getInitialApplication().getContentResolver(), SETTINGS_FORBID_SPLITSCREEN, 0) == 1;
        } catch (Exception e) {
            Log.e(TAG, "isEnterpriseDisableSplitScreen error");
            return false;
        }
    }

    public void startActivityInTask(Intent intent, int taskId) {
        if (intent == null || taskId == -1) {
            return;
        }
        try {
            this.mOAtms.startActivityInTask(intent, taskId);
        } catch (RemoteException e) {
            Log.e(TAG, "startActivityInTask RemoteException");
        }
    }

    public int startAnyActivity(Intent intent, Bundle bundle) {
        if (intent == null) {
            return 102;
        }
        try {
            return this.mOAtms.startAnyActivity(intent, bundle);
        } catch (RemoteException e) {
            Log.e(TAG, "startAnyActivity RemoteException");
            return 102;
        }
    }

    private boolean isInAppInnerSplitScreen(int displayId) {
        try {
            return this.mOAtms.isInAppInnerSplitScreen(displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "isInAppInnerSplitScreen RemoteException");
            return false;
        }
    }

    public void registerEmbeddedWindowContainerCallback(IEmbeddedWindowCallback callback, int containerTaskId) {
        if (callback == null) {
            return;
        }
        synchronized (this.mCallbackMap) {
            if (this.mCallbackMap.get(callback) != null) {
                Log.e(TAG, "already register before");
                return;
            }
            EmbeddedWindowContainerCallbackDelegate delegate = new EmbeddedWindowContainerCallbackDelegate(callback);
            try {
                this.mOAtms.registerEmbeddedWindowContainerCallback(delegate, containerTaskId);
                this.mCallbackMap.put(callback, delegate);
            } catch (RemoteException e) {
                Log.e(TAG, "registerEmbeddedWindowContainerCallback remoteException " + e);
            }
        }
    }

    public void unregisterEmbeddedWindowContainerCallback(IEmbeddedWindowCallback callback, int containerTaskId) {
        if (callback == null) {
            return;
        }
        synchronized (this.mCallbackMap) {
            EmbeddedWindowContainerCallbackDelegate delegate = this.mCallbackMap.get(callback);
            if (delegate != null) {
                try {
                    this.mCallbackMap.remove(callback);
                    this.mOAtms.unregisterEmbeddedWindowContainerCallback(delegate, containerTaskId);
                } catch (RemoteException e) {
                    Log.e(TAG, "unregisterEmbeddedWindowContainerCallback remoteException " + e);
                }
            }
        }
    }

    public void startPocketStudio(Context context, List<Intent> intentList, int[] taskIdList, int[] userIdList, int focusIndex, Bundle bundle) {
        Bundle canvasExtra = new Bundle();
        canvasExtra.putInt(KEY_CANVAS_FOCUS_INDEX, focusIndex);
        startPocketStudio(context, intentList, taskIdList, userIdList, bundle, canvasExtra);
    }

    public void startPocketStudio(Context context, List<Intent> intentList, int[] taskIdList, int[] userIdList, Bundle activityBundle, Bundle canvasExtra) {
        int[] userIds;
        if (!isSupportPocketStudio(context)) {
            return;
        }
        if (context == null || intentList == null) {
            return;
        }
        if (intentList.size() < 2) {
            return;
        }
        if (userIdList != null && userIdList.length > 0 && ((userIds = canvasExtra.getIntArray("userIds")) == null || userIds.length == 0)) {
            canvasExtra.putIntArray("userIds", userIdList);
        }
        try {
            if (this.mOAtms.shouldSkipStartPocketStudio(intentList, canvasExtra)) {
                return;
            }
        } catch (RemoteException e) {
            Log.e(TAG, "startPocketStudio remoteException " + e);
        }
        Intent intent = new Intent(ACTION_POCKET_STUDIO);
        intent.setPackage(PACKAGE_POCKET_STUDIO_WINDOW_UI);
        intent.addCategory("android.intent.category.DEFAULT");
        if (userIdList != null && userIdList.length == intentList.size()) {
            String firstPkg = null;
            int firstUserId = -10000;
            boolean isMultiSplit = false;
            for (int i = 0; i < intentList.size(); i++) {
                Intent splitIntent = intentList.get(i);
                if (splitIntent != null && splitIntent.getComponent() != null && splitIntent.getComponent().getPackageName() != null) {
                    if (i == 0) {
                        firstPkg = splitIntent.getComponent().getPackageName();
                        firstUserId = userIdList[i];
                    } else if (splitIntent.getComponent().getPackageName().equals(firstPkg) && firstUserId == userIdList[i]) {
                        splitIntent.addFlags(134217728);
                        isMultiSplit = true;
                    }
                }
            }
            if (isMultiSplit) {
                intentList.get(0).addFlags(134217728);
            }
        } else {
            Log.w(TAG, "startPocketStudio invalid userIdList, intentList:" + intentList.size());
        }
        Bundle canvasIntentBundle = new Bundle();
        long startSeqId = 0;
        if (canvasExtra != null) {
            canvasIntentBundle = new Bundle(canvasExtra);
            Bundle extra = canvasExtra.getBundle(KEY_EXTRA_BUNDLE);
            startSeqId = extra != null ? extra.getLong(KEY_INTERRUPT_START_ACTIVITY_SEQ_ID) : 0L;
        }
        canvasIntentBundle.putParcelableList(KEY_CANVAS_INTENT_LIST, intentList);
        canvasIntentBundle.putIntArray(KEY_CANVAS_TASK_ID_LIST, taskIdList);
        canvasIntentBundle.putIntArray(KEY_CANVAS_USER_ID_LIST, userIdList);
        intent.putExtras(canvasIntentBundle);
        intent.addFlags(402653184);
        Bundle activityOption = activityBundle == null ? new Bundle() : activityBundle;
        if (activityOption.getBoolean(KEY_ACTIVITY_NO_ANIM, false)) {
            intent.addFlags(65536);
        }
        if (startSeqId != 0) {
            Bundle activityExtraBundle = new Bundle();
            activityOption.putBundle(KEY_EXTRA_BUNDLE, activityExtraBundle);
            activityExtraBundle.putLong(KEY_INTERRUPT_START_ACTIVITY_SEQ_ID, startSeqId);
        }
        intent.getIntentExt().addOplusFlags(16384);
        try {
            context.startActivityAsUser(intent, activityOption, UserHandle.CURRENT);
        } catch (ActivityNotFoundException e2) {
            Log.e(TAG, "startPocketStudio activity not found.");
        }
    }

    public boolean isPocketStudioMultiWindowSupported(TaskInfo taskInfo) {
        if (taskInfo == null) {
            return false;
        }
        return taskInfo.supportsPocketStudioMultiWindow;
    }

    public boolean isInFlexibleEmbedded(TaskInfo taskInfo) {
        if (taskInfo == null) {
            return false;
        }
        return taskInfo.isInFlexibleEmbedded;
    }

    public void setIsInFocusAnimating(boolean isInFocusAnimating) {
        try {
            this.mOAtms.setIsInFocusAnimating(isInFocusAnimating);
        } catch (RemoteException e) {
            Log.e(TAG, "setIsInFocusAnimating remoteException ", e);
        }
    }

    public Bundle setExtraBundle(ActivityOptions options, Bundle exBundle) {
        if (options == null || exBundle == null) {
            return null;
        }
        options.setExtraBundle(exBundle);
        return options.toBundle();
    }

    public static boolean isFlexibleActivitySuitable(Configuration configuration) {
        OplusExtraConfiguration extraConfiguration = getExtraConfiguration(configuration);
        return extraConfiguration != null && extraConfiguration.isFlexibleActivitySuitable();
    }

    public static boolean isFlexibleActivity(Configuration configuration) {
        OplusExtraConfiguration extraConfiguration = getExtraConfiguration(configuration);
        return (extraConfiguration == null || (extraConfiguration.getFlag() & 4) == 0) ? false : true;
    }

    public static List<Rect> layoutRectCalculate(List<Intent> intentList, Intent focus, int layoutOrientation, boolean panoramaMode) {
        if (intentList == null || intentList.size() == 0) {
            return new ArrayList();
        }
        try {
            int focusIndex = intentList.indexOf(focus);
            if (focusIndex < 0) {
                Log.w(TAG, "layoutRectCalculate focus intent invalid");
                focusIndex = 0;
            }
            return OplusActivityTaskManager.getService().calculateCanvasLayoutRect(intentList, focusIndex, layoutOrientation, panoramaMode);
        } catch (RemoteException e) {
            Log.e(TAG, "layoutRectCalculate RemoteException");
            return new ArrayList();
        }
    }

    public static List<Rect> layoutReplaceRectCalculate(List<Intent> intentList, Intent focusIntent, int replace, int displayId, boolean panoramaMode) {
        if (intentList == null || intentList.size() == 0) {
            return new ArrayList();
        }
        try {
            int focusIndex = intentList.indexOf(focusIntent);
            if (focusIndex < 0) {
                Log.w(TAG, "layoutRectCalculate focus intent invalid");
                focusIndex = 0;
            }
            return OplusActivityTaskManager.getService().calculateReplaceCanvasLayoutRect(intentList, focusIndex, replace, displayId, panoramaMode);
        } catch (RemoteException e) {
            Log.e(TAG, "layoutReplaceRectCalculate RemoteException");
            return new ArrayList();
        }
    }

    public static OplusExtraConfiguration getExtraConfiguration(Configuration configuration) {
        OplusBaseConfiguration baseConfiguration = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, configuration);
        if (baseConfiguration != null) {
            return baseConfiguration.getOplusExtraConfiguration();
        }
        return null;
    }

    public void adjustWindowFrame(WindowManager.LayoutParams attrs, Rect windowBounds, int windowingMode, Rect outDisplayFrame, Rect outParentFrame) {
        if (!ActivityThread.isSystem()) {
            return;
        }
        try {
            this.mOAtms.adjustWindowFrame(attrs, windowingMode, outDisplayFrame, outParentFrame);
        } catch (RemoteException e) {
            Log.e(TAG, "adjustWindowFrameForZoom remoteException");
        }
    }

    public boolean hasFSDFeature() {
        return this.mHasFSDFeature;
    }

    public void handleConfigurationChanged(Application application, Configuration config) {
        Configuration fakeDisplayConfiguration;
        if (!this.mHasFSDFeature || application == null) {
            return;
        }
        int scenario = config.getOplusExtraConfiguration().getScenario();
        int appDisplayId = application.getDisplayId();
        boolean shouldUpdate = false;
        if (scenario == 0 && appDisplayId == 1) {
            application.updateDisplay(0);
        } else if (scenario == 3 && appDisplayId == 0) {
            application.updateDisplay(1);
        }
        ActivityThread activityThread = ActivityThread.currentActivityThread();
        if (activityThread == null || ActivityThread.isSystem() || activityThread.getConfiguration() == null || (fakeDisplayConfiguration = activityThread.mOplusActivityThreadExt.getFakeDisplayConfiguration()) == null) {
            return;
        }
        int appScenario = fakeDisplayConfiguration.getOplusExtraConfiguration().getScenario();
        if ((appScenario == 3 || scenario == 3) && appScenario != scenario && fakeDisplayConfiguration.diff(config) != 0) {
            shouldUpdate = true;
        }
        if (shouldUpdate) {
            fakeDisplayConfiguration.updateFrom(config);
        }
    }

    public void hookHandleBindApplication(Configuration configuration) {
        ActivityThread activityThread;
        Configuration fakeDisplayConfiguration;
        if (this.mHasFSDFeature && configuration != null && (activityThread = ActivityThread.currentActivityThread()) != null && (fakeDisplayConfiguration = activityThread.mOplusActivityThreadExt.getFakeDisplayConfiguration()) != null && configuration != null && configuration.getOplusExtraConfiguration().getScenario() == 3) {
            fakeDisplayConfiguration.updateFrom(configuration);
        }
    }

    public boolean isFlipDevice() {
        return this.mIsFlipDevice;
    }

    public boolean isFlexibleTaskEnabled(int displayId) {
        try {
            return this.mOAtms.isFlexibleTaskEnabled(displayId);
        } catch (RemoteException e) {
            Log.e(TAG, "isFlexibleTaskEnabled remoteException ", e);
            return false;
        }
    }

    public boolean setFlexibleTaskEnabled(int displayId, boolean enabled) {
        try {
            return this.mOAtms.setFlexibleTaskEnabled(displayId, enabled);
        } catch (RemoteException e) {
            Log.e(TAG, "setFlexibleTaskEnabled remoteException ", e);
            return false;
        }
    }

    public Rect adjustEndAbsForFlexibleMinimizeIfNeed(TransitionInfo.Change change) {
        try {
            return this.mOAtms.adjustEndAbsForFlexibleMinimizeIfNeed(change);
        } catch (RemoteException e) {
            Log.e(TAG, "isInMinimized remoteException ", e);
            return null;
        }
    }

    public void resetNoReparentTask(int taskId) {
        try {
            this.mOAtms.resetNoReparentTask(taskId);
        } catch (RemoteException e) {
            Log.e(TAG, "resetNoReparentTask remoteException ", e);
        }
    }

    public Rect adjustEndAbsForFlexibleMinimize() {
        try {
            return this.mOAtms.adjustEndAbsForFlexibleMinimize();
        } catch (RemoteException e) {
            Log.e(TAG, "adjustEndAbsForFlexibleMinimize remoteException ", e);
            return null;
        }
    }

    public int getFlexibleMinimizedTaskId() {
        try {
            return this.mOAtms.getFlexibleMinimizedTaskId();
        } catch (RemoteException e) {
            Log.e(TAG, "getFlexibleMinimizedTaskId remoteException ", e);
            return -1;
        }
    }

    public boolean isFlexibleWindowScenario(final int scenario, int... excludeScenarios) {
        if (excludeScenarios == null || excludeScenarios.length == 0) {
            return scenario != 0;
        }
        boolean match = Arrays.stream(excludeScenarios).anyMatch(new IntPredicate() { // from class: com.oplus.flexiblewindow.FlexibleWindowManager$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return FlexibleWindowManager.lambda$isFlexibleWindowScenario$0(scenario, i);
            }
        });
        return !match && scenario > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$isFlexibleWindowScenario$0(int scenario, int s) {
        return s == scenario;
    }

    public boolean toggleFlexibleWindow(String toType) {
        try {
            return this.mOAtms.toggleFlexibleWindow(toType);
        } catch (RemoteException e) {
            Log.e(TAG, "toggleFlexibleWindow remoteException ", e);
            return false;
        }
    }

    public void modifyMaxBoundsIfNeed(Rect bounds, Configuration configuration) {
        Rect appBounds = configuration.windowConfiguration.getAppBounds();
        if (bounds == null || appBounds == null) {
            return;
        }
        boolean isInFlexibleWindow = configuration.windowConfiguration.getWindowingMode() == 100 || (configuration.getOplusExtraConfiguration() != null && isFlexibleWindowScenario(configuration.getOplusExtraConfiguration().getScenario(), 3));
        if (!isInFlexibleWindow) {
            return;
        }
        IActivityThreadExt oplusActivityThreadExt = ActivityThread.currentActivityThread().mOplusActivityThreadExt;
        if (!oplusActivityThreadExt.isNeedModifyMaxBounds()) {
            return;
        }
        int rotation = configuration.windowConfiguration.getRotation();
        int orientation = oplusActivityThreadExt.getModifyMaxBoundsOrientation();
        if (orientation != -1) {
            if (orientation == 0 && (rotation == 1 || rotation == 3)) {
                bounds.set(appBounds);
            } else if (orientation == 1 && (rotation == 0 || rotation == 2)) {
                bounds.set(appBounds);
            } else {
                Log.d(TAG, "modifyMaxBoundsIfNeed take no effect: bounds is remain");
                return;
            }
        } else {
            bounds.set(appBounds);
        }
        Log.d(TAG, "modifyMaxBoundsIfNeed take effect: bounds set appBounds");
    }

    public void applyViewLocationOffsetIfNeeded(ViewRootImpl viewRootImpl, int[] outLocation, boolean isWhiteList) {
        MergedConfiguration mergedConfiguration;
        if (this.mHasFlexibleFreeformFeature) {
            if ((0 == 0 && !isWhiteList) || (mergedConfiguration = viewRootImpl.getWrapper().getLastReportedMergedConfiguration()) == null || mergedConfiguration.getMergedConfiguration().getOplusExtraConfiguration().getScenario() != 1) {
                return;
            }
            Rect bounds = mergedConfiguration.getGlobalConfiguration().windowConfiguration.getBounds();
            outLocation[0] = outLocation[0] - bounds.left;
            outLocation[1] = outLocation[1] - bounds.top;
        }
    }

    public void notifyFlexibleTaskEvent(int taskId, int event, Bundle extra) {
        try {
            this.mOAtms.notifyFlexibleTaskEvent(taskId, event, extra);
        } catch (RemoteException e) {
            Log.e(TAG, "notifyFlexibleTaskEvent remoteException ", e);
        }
    }

    public void registerFlexibleTaskListener(IFlexibleTaskListener listener) {
        try {
            this.mOAtms.registerFlexibleTaskListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "registerFlexibleTaskListener remoteException ", e);
        }
    }

    public void unregisterFlexibleTaskListener(IFlexibleTaskListener listener) {
        try {
            this.mOAtms.unregisterFlexibleTaskListener(listener);
        } catch (RemoteException e) {
            Log.e(TAG, "unregisterFlexibleTaskListener remoteException ", e);
        }
    }

    public int getFlexibleWindowState(Activity activity) {
        if (activity == null) {
            return -1;
        }
        int newScenario = activity.getWrapper().getExtImpl().getScenario();
        if (activity.getWrapper().getExtImpl().isFlexibleTaskAndHasCaption()) {
            return 1;
        }
        if (newScenario != 2) {
            return -1;
        }
        return 2;
    }

    public int getFlexibleWindowState(TaskInfo taskInfo) {
        if (taskInfo == null || taskInfo.mOplusExtraBundle == null) {
            return -1;
        }
        if (taskInfo.mOplusExtraBundle.getInt(KEY_LAUNCH_TASK_SCENARIO) == 1 && taskInfo.mOplusExtraBundle.getBoolean(KEY_LAUNCH_TASK_HAS_CAPTION)) {
            return 1;
        }
        return taskInfo.mOplusExtraBundle.getInt(KEY_LAUNCH_TASK_SCENARIO) == 2 ? 2 : -1;
    }

    public Bundle getMinimizedInfo(Context context) {
        int cornerRadius;
        int displayWidth = context.getResources().getConfiguration().windowConfiguration.getMaxBounds().width();
        int displayHeight = context.getResources().getConfiguration().windowConfiguration.getMaxBounds().height();
        int min = Math.min(displayWidth, displayHeight);
        int displayMaxLength = Math.max(displayWidth, displayHeight);
        Rect rect = new Rect();
        if (CanvasCalculateLayoutRect.isPhoneDisplay(context)) {
            cornerRadius = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
            rect.set(0, 0, min, (int) (displayMaxLength * 0.06f));
        } else {
            cornerRadius = (int) (((context.getResources().getDisplayMetrics().density * 19.0f) + 0.5f) / 0.89f);
            if (CanvasCalculateLayoutRect.isTabletDevice() && TabletCanvasCalculateLayoutRectPolicy.getScreenOrientation(context.getResources().getConfiguration()) == 1) {
                int finalX = (int) ((displayWidth - (displayWidth * 0.89f)) * 0.5f);
                rect.set(finalX, 0, displayWidth - finalX, (int) (displayHeight * 0.03f));
            } else {
                float openScale = 0.89f;
                if (displayHeight < displayWidth && displayHeight > 0) {
                    openScale = (displayHeight * 0.89f) / displayWidth;
                }
                int finalY = (int) ((displayHeight - (displayMaxLength * openScale)) * 0.5f);
                rect.set(0, finalY, (int) (displayWidth * 0.03f), displayHeight - finalY);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putFloat(KEY_MINIMIZED_CORNER_WEIGHT, 1.7f);
        bundle.putInt(KEY_MINIMIZED_CORNER_RADIUS, cornerRadius);
        bundle.putParcelable(KEY_MINIMIZED_LOCATION_RECT, rect);
        return bundle;
    }

    public boolean notifyMinimizedReady(int taskId, Bundle bundle, IMinimizedAnimationCallback callback, IRecentsAnimationController wrapperRecentsController) {
        try {
            if (taskId <= 0) {
                Log.e(TAG, "invalid task id");
                return false;
            }
            MinimizedCallback minimizedCallback = null;
            if (callback != null) {
                minimizedCallback = new MinimizedCallback(callback);
            }
            android.view.IRecentsAnimationController recentsAnimationController = null;
            if (wrapperRecentsController != null) {
                recentsAnimationController = IRecentsAnimationController.Stub.asInterface(((IRecentsAnimationController.Stub) wrapperRecentsController).asBinder());
            }
            return OplusActivityTaskManager.getService().notifyMinimizedReady(taskId, bundle, minimizedCallback, recentsAnimationController);
        } catch (RemoteException e) {
            Log.e(TAG, "notifyMinimizedReady remoteException ", e);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class MinimizedCallback extends IMinimizedCallback.Stub {
        private IMinimizedAnimationCallback mCallBack;

        public MinimizedCallback(IMinimizedAnimationCallback callBack) {
            this.mCallBack = callBack;
        }

        @Override // com.oplus.flexiblewindow.IMinimizedCallback
        public void hasShowMask(Bundle bundle) {
            if (this.mCallBack != null) {
                this.mCallBack.hasShowMask(bundle);
            }
        }
    }
}
