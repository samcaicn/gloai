package com.oplus.flexiblewindow;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.app.Application;
import android.app.OplusActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Slog;
import android.util.SparseArray;
import android.view.FlexibleTaskExtraViewManager;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceSession;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.window.TaskSnapshot;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.TransitionAnimation;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FlexibleTaskView extends SurfaceView implements SurfaceHolder.Callback, EmbeddedWindowTaskOrganizer.TaskListener, Application.ActivityLifecycleCallbacks {
    private static final String BACKGROUND_COLOR = "#FFFFFFFF";
    private static final String BACKGROUND_COLOR_NIGHT = "#FF000000";
    private static final long CLEAR_BACKGROUND_DELAY = 100;
    private static final long CLEAR_BACKGROUND_DELAY_FOR_WINDOW_DRAWN = 200;
    private static final long CLEAR_BITMAP_BACKGROUND_TIMEOUT = 1000;
    private static final int CONTAINER_TYPE_DEFAULTT = 0;
    public static final int CONTAINER_TYPE_OPLUS_NORMAL_APP_FOR_VIEW = 1;
    private static final float DELTA = 0.01f;
    private static final String HAS_DRAWN_WINDOW = "hasDrawnWindow";
    public static final String KEY_ALLOW_TASK_DETACH_FROM_EMBEDDING = "allow_task_detach_from_embedding";
    public static final String KEY_BACKGROUND_COLOR = "background_color";
    public static final String KEY_CONTAINER_TYPE = "key_container_type";
    public static final String KEY_CORNE_RADIUS = "cornerRadius";
    public static final String KEY_FLEXIBLE_EMBEDDING = "flexible_embedding";
    public static final String KEY_INTENT = "intent";
    public static final String KEY_INTERCEPT_BACK_KEY = "key_intercept_back_key";
    public static final String KEY_INTERCEPT_INPUT_EVENT = "intercept_input_event";
    public static final String KEY_LAUNCH_BOUNDS = "launchBounds";
    public static final String KEY_NEED_ROTATE_TASK_LEASH = "need_rotate_task_leash";
    public static final String KEY_REPARENT_ALIGN = "reparent_align";
    public static final String KEY_SCENARIO = "scenario";
    public static final String KEY_SHADOW_RADIUS = "shadowRadius";
    public static final String KEY_SHOW_SURFACE_CORNER_RADIUS = "show_surface_corner_radius";
    public static final String KEY_SUPER_LOCK = "super_locked";
    public static final String KEY_TASK_ID = "taskId";
    public static final String KEY_USER_BACKGROUND_COLOR = "use_default_background_color";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_ZORDER_ON_TOP = "zorder_on_top";
    private static final int MATRIX_LENGTH = 9;
    private static final float ONE = 1.0f;
    private static final int REORDER_MOVE_TO_ORIGINAL_POSITION = 2;
    public static final int REPARENT_ALIGN_CENTER = 2;
    public static final int REPARENT_ALIGN_START = 1;
    private static final int ROTATION_ANGLE_90 = 90;
    private static final int STACK_SIZE = 8;
    private static final String TENCENT_SGAMEACTIVITY = "com.tencent.tmgp.sgame.SGameActivity";
    private static final String WECHAT_SHARE_PACKAGE = "com.tencent.mm/.ui.tools.ShareImgUI";
    private static final float ZERO = 0.0f;
    private boolean mAllowInterceptBackKey;
    private boolean mAllowTaskDetachFromEmbedding;
    private int mBackgroundColor;
    private Runnable mClearBackground;
    private volatile int mContainerTaskId;
    private int mContainerType;
    private float mCornerRadius;
    private boolean mEnforceStart;
    private boolean mEnforceTaskInvisible;
    private Executor mExecutor;
    private View mExtraViewLayout;
    private FlexibleTaskExtraViewManager mExtraViewManager;
    private FlexibleOnComputeInternalInsetsListener mFlexibleOnComputeInternalInsetsListener;
    private boolean mHasResetRunnable;
    private volatile Intent mIntent;
    private boolean mInterceptInputEvent;
    private boolean mIsConfigChangeWithContainer;
    private boolean mIsWorkExecutor;
    private volatile WindowContainerToken mLastTaskToken;
    private volatile Rect mLaunchBounds;
    private WindowManager.LayoutParams mLayoutParams;
    private Rect mLayoutRect;
    private Listener mListener;
    private Executor mListenerExecutor;
    private boolean mNeedRotateTaskLeash;
    private int mOrientation;
    private boolean mPaused;
    private Rect mPendingLaunchBounds;
    private Region mRegion;
    private boolean mRemoveTaskWhenDetach;
    private int mReparentAlign;
    private Rect mReparentLaunchBound;
    private int mScenario;
    private float mShadowRadius;
    private boolean mShowSurfaceCornerRadius;
    private int mSnapshotColor;
    private boolean mStartEmbedd;
    private boolean mSuperLocked;
    private volatile boolean mSurfaceCreated;
    private SparseArray<TaskFlexibleFrameInfo> mTaskFlexibleFrames;
    private volatile int mTaskId;
    private ActivityManager.RunningTaskInfo mTaskInfo;
    private volatile SurfaceControl mTaskLeash;
    private volatile WindowContainerToken mTaskToken;
    private final int[] mTmpLocation;
    private final Rect mTmpRect;
    private final Rect mTmpRootRect;
    private SurfaceControl.Transaction mTransaction;
    private boolean mUserDefaultBackgroudColor;
    private int mUserId;
    private boolean mZoderControlByTaskView;
    private static final String TAG = FlexibleTaskView.class.getSimpleName();
    private static final HashMap<Context, EmbeddedWindowTaskOrganizer> mTaskOrganizerMap = new HashMap<>();
    private static boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (getBackground() != null) {
            Slog.d(TAG, "clear background:" + getBackground() + " this:" + Integer.toHexString(System.identityHashCode(this)));
        }
        setBackground(null);
    }

    public void setEnforceStart(boolean mEnforceStart) {
        this.mEnforceStart = mEnforceStart;
    }

    public FlexibleTaskView(Context context) {
        this(context, null);
    }

    public FlexibleTaskView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public FlexibleTaskView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public FlexibleTaskView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes, true);
        this.mTmpRect = new Rect();
        this.mTmpRootRect = new Rect();
        this.mTmpLocation = new int[2];
        this.mContainerType = 0;
        this.mTransaction = new SurfaceControl.Transaction();
        this.mTaskFlexibleFrames = new SparseArray<>();
        this.mTaskId = -1;
        this.mBackgroundColor = Color.rgb(49, 49, 49);
        this.mSnapshotColor = 0;
        this.mRegion = new Region();
        this.mLayoutRect = new Rect();
        this.mReparentLaunchBound = new Rect();
        this.mPaused = false;
        this.mFlexibleOnComputeInternalInsetsListener = new FlexibleOnComputeInternalInsetsListener();
        this.mSuperLocked = false;
        this.mZoderControlByTaskView = true;
        this.mIsConfigChangeWithContainer = false;
        this.mInterceptInputEvent = false;
        this.mUserDefaultBackgroudColor = true;
        this.mContainerTaskId = -1;
        this.mNeedRotateTaskLeash = false;
        this.mStartEmbedd = false;
        this.mOrientation = -1;
        this.mAllowTaskDetachFromEmbedding = false;
        this.mEnforceStart = false;
        this.mClearBackground = new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$new$0();
            }
        };
        if (Looper.myLooper() == null) {
            throw new AndroidRuntimeException("flexibleTaskView may only be run on Looper threads");
        }
        this.mExecutor = new HandlerExecutor(new Handler(Looper.myLooper()));
        this.mOrientation = context.getResources().getConfiguration().orientation;
        this.mContainerTaskId = getContainerTaskId();
    }

    public void init(Bundle bundle) {
        if (bundle == null) {
            throw new IllegalArgumentException("Expected non-null bundle params");
        }
        int scenario = bundle.getInt(KEY_SCENARIO, 0);
        float cornerRadius = bundle.getFloat(KEY_CORNE_RADIUS, 0.0f);
        float shadowRadius = bundle.getFloat(KEY_SHADOW_RADIUS, 0.0f);
        Rect launchBounds = (Rect) bundle.getParcelable(KEY_LAUNCH_BOUNDS, Rect.class);
        Intent intent = (Intent) bundle.getParcelable(KEY_INTENT, Intent.class);
        int taskId = bundle.getInt(KEY_TASK_ID, -1);
        int userId = bundle.getInt(KEY_USER_ID, getContext().getUserId());
        this.mAllowTaskDetachFromEmbedding = bundle.getBoolean(KEY_ALLOW_TASK_DETACH_FROM_EMBEDDING, false);
        this.mSuperLocked = bundle.getBoolean(KEY_SUPER_LOCK, false);
        this.mZoderControlByTaskView = bundle.getBoolean(KEY_ZORDER_ON_TOP, true);
        this.mInterceptInputEvent = bundle.getBoolean(KEY_INTERCEPT_INPUT_EVENT, false);
        this.mUserDefaultBackgroudColor = bundle.getBoolean(KEY_USER_BACKGROUND_COLOR, true);
        this.mBackgroundColor = bundle.getInt(KEY_BACKGROUND_COLOR, this.mBackgroundColor);
        this.mShowSurfaceCornerRadius = bundle.getBoolean(KEY_SHOW_SURFACE_CORNER_RADIUS, false);
        this.mNeedRotateTaskLeash = bundle.getBoolean(KEY_NEED_ROTATE_TASK_LEASH, false);
        this.mAllowInterceptBackKey = bundle.getBoolean(KEY_INTERCEPT_BACK_KEY, false);
        this.mContainerType = bundle.getInt(KEY_CONTAINER_TYPE, 0);
        this.mRemoveTaskWhenDetach = bundle.getBoolean(FlexibleWindowManager.KEY_REMOVE_TASK_DETACH, false);
        this.mIsConfigChangeWithContainer = bundle.getBoolean(FlexibleWindowManager.KEY_FLEXIBLE_CONFIG_WITH_CONTAINER, this.mContainerType == 1);
        this.mReparentAlign = bundle.getInt(KEY_REPARENT_ALIGN, 0);
        if (this.mReparentAlign < 0 || this.mReparentAlign > 2) {
            this.mReparentAlign = 0;
        }
        if (DEBUG) {
            Slog.d(TAG, "init bundle " + bundle.toString() + ",extra:" + (intent != null ? intent.getExtras() : null) + ",hash:" + (intent != null ? Integer.valueOf(intent.hashCode()) : null));
        }
        if (this.mSuperLocked) {
            this.mStartEmbedd = this.mSuperLocked;
        }
        init(scenario, cornerRadius, shadowRadius, launchBounds, intent, taskId, userId);
    }

    public void init(int scenario, float cornerRadius, float shadowRadius, Rect launchBounds, Intent intent, int userId) {
        if (intent == null) {
            throw new IllegalArgumentException("Expected non-null intent params");
        }
        init(scenario, cornerRadius, shadowRadius, launchBounds, intent, -1, userId);
    }

    public void init(int scenario, float cornerRadius, float shadowRadius, Rect launchBounds, int taskId) {
        if (taskId <= -1) {
            throw new IllegalArgumentException("Expected valid taskId params");
        }
        init(scenario, cornerRadius, shadowRadius, launchBounds, null, taskId, getContext().getUserId());
    }

    public void init(int scenario, float cornerRadius, float shadowRadius, Rect launchBounds, Intent intent, int taskId, int userId) {
        if (scenario <= 0) {
            throw new IllegalArgumentException("Expected greater than zero scenario params");
        }
        if (intent == null && taskId <= -1) {
            throw new IllegalArgumentException("Expected intent or taskId params should be valid");
        }
        if (launchBounds == null || launchBounds.isEmpty()) {
            throw new IllegalArgumentException("Expected non-empty launchBounds params");
        }
        this.mScenario = scenario;
        this.mCornerRadius = cornerRadius;
        setShadowRadius(shadowRadius);
        this.mLaunchBounds = new Rect(launchBounds);
        adjustLaunchBounds(intent, this.mLaunchBounds);
        this.mTaskFlexibleFrames.clear();
        this.mIntent = intent;
        this.mTaskId = taskId;
        this.mUserId = userId;
        setUseAlpha();
        setCornerRadius(cornerRadius);
        setTaskViewCornerRadius(cornerRadius);
        if (!this.mShowSurfaceCornerRadius) {
            getWrapper().getExtImpl().setShowSurfaceCornerRadius(false);
        }
        getHolder().addCallback(this);
        getHolder().setFormat(-3);
    }

    public void setShadowRadius(float shadowRadius) {
        this.mShadowRadius = shadowRadius;
        setElevation(this.mShadowRadius);
    }

    private boolean isSurfaceControlValid() {
        boolean z;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            z = getSurfaceControl() != null && getSurfaceControl().isValid();
        }
        return z;
    }

    public void setListener(Executor executor, Listener listener) {
        if (this.mListener != null && listener != null) {
            throw new IllegalStateException("Trying to set a listener when one has already been set");
        }
        this.mListener = listener;
        this.mListenerExecutor = executor;
    }

    public void setWorkExecutor(Executor workExecutor) {
        if (workExecutor == null) {
            throw new IllegalStateException("Trying to set a setWorkExecutor null");
        }
        this.mExecutor = workExecutor;
        this.mIsWorkExecutor = true;
    }

    private void startActivity(Intent fillInIntent, Bundle options) {
        try {
            fillInIntent.addFlags(65536);
            getContext().startActivityAsUser(fillInIntent, options, new UserHandle(this.mUserId));
            if (DEBUG) {
                Slog.d(TAG, "startActivity intent=" + fillInIntent);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void startActivityFromRecents(int taskId, Bundle options) {
        try {
            ActivityTaskManager.getService().startActivityFromRecents(taskId, options);
            if (DEBUG) {
                Slog.d(TAG, "startActivityFromRecents taskId=" + taskId);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void startActivityFromRecentsForFlexible(int taskId, Bundle options) {
        try {
            OplusActivityTaskManager.getService().startActivityFromRecentsForFlexible(taskId, options);
            if (DEBUG) {
                Slog.d(TAG, "startActivityFromRecentsForFlexible taskId=" + taskId);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void putPackageNameAndUserId(Bundle bundle) {
        String pkgName = null;
        if (this.mIntent != null && this.mIntent.getComponent() != null) {
            pkgName = this.mIntent.getComponent().getPackageName();
        }
        if (this.mIntent != null && pkgName == null) {
            pkgName = this.mIntent.getPackage();
        }
        if (pkgName == null) {
            Slog.d(TAG, "prepareActivityOptions pkgName is null");
        } else {
            bundle.putString(FlexibleWindowManager.KEY_INTENT_PKG_NAME, pkgName);
            bundle.putInt(FlexibleWindowManager.KEY_CANVAS_USER_ID, this.mUserId);
        }
    }

    private ActivityOptions prepareActivityOptions() {
        final Binder launchCookie = new Binder();
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$prepareActivityOptions$1(launchCookie);
            }
        });
        ActivityOptions options = ActivityOptions.makeCustomAnimation(getContext(), 0, 0);
        options.setLaunchCookie(launchCookie);
        this.mLaunchBounds.offsetTo(0, 0);
        options.setLaunchBounds(this.mLaunchBounds);
        options.setLaunchDisplayId(getContext().getDisplayId());
        Bundle bundle = new Bundle();
        bundle.putInt(FlexibleWindowManager.KEY_LAUNCH_TASK_SCENARIO, this.mScenario);
        bundle.putBoolean(FlexibleWindowManager.KEY_REMOVE_TASK_DETACH, this.mRemoveTaskWhenDetach);
        bundle.putInt(FlexibleWindowManager.KEY_LAUNCH_CONTAINER_TASK_ID, this.mContainerTaskId);
        bundle.putInt(KEY_CONTAINER_TYPE, this.mContainerType);
        bundle.putBoolean(FlexibleWindowManager.KEY_LAUNCH_TASK_EMBEDDED, true);
        Activity activity = unwrap(getContext());
        bundle.putBinder(FlexibleWindowManager.KEY_CONTAINER_TASK_ACTIVITY_TOKEN, activity != null ? activity.getActivityToken() : null);
        bundle.putBoolean(FlexibleWindowManager.KEY_ACTIVITY_NO_ANIM, true);
        bundle.putBoolean(FlexibleWindowManager.KEY_FLEXIBLE_CONFIG_WITH_CONTAINER, this.mIsConfigChangeWithContainer);
        bundle.putBoolean(KEY_INTERCEPT_INPUT_EVENT, this.mInterceptInputEvent);
        bundle.putBoolean(KEY_ALLOW_TASK_DETACH_FROM_EMBEDDING, this.mAllowTaskDetachFromEmbedding);
        bundle.putBoolean(KEY_SUPER_LOCK, this.mSuperLocked);
        int forceLinkTaskId = this.mIntent.getIntExtra(FlexibleWindowManager.NEW_TASK_FORCE_LINK_PREV_TASK_ID, -1);
        if (forceLinkTaskId != -1) {
            this.mIntent.removeExtra(FlexibleWindowManager.NEW_TASK_FORCE_LINK_PREV_TASK_ID);
            bundle.putInt(FlexibleWindowManager.NEW_TASK_FORCE_LINK_PREV_TASK_ID, forceLinkTaskId);
            if (WECHAT_SHARE_PACKAGE.equals(EmbeddedWindowTaskOrganizer.getComponentName(this.mIntent))) {
                this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlexibleTaskView.this.lambda$prepareActivityOptions$2(launchCookie);
                    }
                });
            }
        }
        putPackageNameAndUserId(bundle);
        options.setExtraBundle(bundle);
        return options;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareActivityOptions$1(Binder launchCookie) {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (getTaskOrganizer() != null) {
                getTaskOrganizer().setPendingLaunchCookieListener(launchCookie, this, this.mTaskId);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$prepareActivityOptions$2(Binder launchCookie) {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (getTaskOrganizer() != null) {
                getTaskOrganizer().addNewTaskForceLinkCookie(launchCookie);
            }
        }
    }

    private EmbeddedWindowTaskOrganizer getTaskOrganizer() {
        EmbeddedWindowTaskOrganizer embeddedWindowTaskOrganizer;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            embeddedWindowTaskOrganizer = mTaskOrganizerMap.get(getContext());
        }
        return embeddedWindowTaskOrganizer;
    }

    public Rect getLaunchBounds() {
        return this.mLaunchBounds;
    }

    public void setFlexibleFrame() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskInfo == null) {
                if (DEBUG) {
                    Slog.d(TAG, "no need set flexible frame when task is null");
                }
                return;
            }
            if (!this.mSurfaceCreated) {
                if (DEBUG) {
                    Slog.d(TAG, "no need set flexible frame when surface is destroyed");
                    return;
                }
                return;
            }
            Rect frame = calculateFrame();
            Rect handleFrame = calculateHandleFrame();
            if (DEBUG) {
                synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                    int taskId = this.mTaskInfo != null ? this.mTaskInfo.taskId : this.mTaskId;
                    Slog.d(TAG, "set flexible frame for task=" + taskId + ", frame=" + frame + ", lastReportedFrame=" + (this.mTaskFlexibleFrames.get(taskId) == null ? null : this.mTaskFlexibleFrames.get(taskId).getLastReportedFrame()) + ", handleFrame=" + handleFrame + ", mLastReportedHandleFrame=" + (this.mTaskFlexibleFrames.get(taskId) != null ? this.mTaskFlexibleFrames.get(taskId).getLastReportedHandleFrame() : null));
                }
            }
            setFlexibleFrameBundle(frame, handleFrame, new Rect(this.mTmpRect));
        }
    }

    private boolean isTaskMatchView() {
        if (this.mReparentAlign > 0) {
            return true;
        }
        int launchBoundsWidth = this.mLaunchBounds.width();
        int taskViewWidth = getWidth();
        float scaleX = taskViewWidth / launchBoundsWidth;
        int launchBoundsHeight = this.mLaunchBounds.height();
        int taskViewHeight = getHeight();
        float scaleY = taskViewHeight / launchBoundsHeight;
        return !((scaleX == 0.0f || scaleY == 0.0f) && this.mScenario == 1) && Math.abs(scaleX - scaleY) < DELTA;
    }

    private Rect calculateFrame() {
        getBoundsOnScreen(this.mTmpRect);
        int launchBoundsWidth = this.mLaunchBounds.width();
        int taskViewWidth = this.mTmpRect.width();
        float scaleX = taskViewWidth / launchBoundsWidth;
        int launchBoundsHeight = this.mLaunchBounds.height();
        int taskViewHeight = this.mTmpRect.height();
        float scaleY = taskViewHeight / launchBoundsHeight;
        Rect frame = new Rect();
        if (Math.abs(scaleX - scaleY) >= DELTA) {
            if (this.mReparentAlign > 0) {
                float maxScale = Math.max(scaleX, scaleY);
                int tx = 0;
                int ty = 0;
                if (this.mReparentAlign == 2) {
                    tx = (int) ((taskViewWidth - (launchBoundsWidth * maxScale)) / 2.0f);
                    ty = (int) ((taskViewHeight - (launchBoundsHeight * maxScale)) / 2.0f);
                }
                frame.set(this.mLaunchBounds);
                frame.scale(maxScale);
                frame.offsetTo(this.mTmpRect.left + tx, this.mTmpRect.top + ty);
            } else {
                float width = scaleX <= scaleY ? taskViewWidth : (this.mLaunchBounds.width() * taskViewHeight) / launchBoundsHeight;
                float height = scaleX <= scaleY ? (this.mLaunchBounds.height() * taskViewWidth) / launchBoundsWidth : taskViewHeight;
                float tx2 = (taskViewWidth - width) / 2.0f;
                float ty2 = (taskViewHeight - height) / 2.0f;
                frame.set((int) (this.mTmpRect.left + tx2), (int) (this.mTmpRect.top + ty2), (int) (this.mTmpRect.left + tx2 + width), (int) (this.mTmpRect.top + ty2 + height));
            }
        } else {
            frame.set(this.mTmpRect);
        }
        return frame;
    }

    private Rect calculateHandleFrame() {
        Rect handleFrame = new Rect();
        if (this.mExtraViewLayout != null && this.mRegion != null) {
            Rect touchBounds = this.mRegion.getBounds();
            float scale = (this.mTmpRect.width() * 1.0f) / this.mLayoutParams.width;
            handleFrame.set(this.mTmpRect.centerX() - ((int) ((touchBounds.width() / 2) * scale)), this.mTmpRect.top, this.mTmpRect.centerX() + ((int) ((touchBounds.width() / 2) * scale)), this.mTmpRect.top + ((int) (touchBounds.height() * scale)));
            if (this.mExtraViewLayout.getVisibility() != 0) {
                handleFrame.setEmpty();
            }
        }
        return handleFrame;
    }

    private void setFlexibleFrameBundle(Rect frame, Rect handleFrame, Rect taskViewFrame) {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskInfo == null) {
                return;
            }
            int taskId = this.mTaskInfo.taskId;
            TaskFlexibleFrameInfo info = this.mTaskFlexibleFrames.get(taskId);
            if (info == null || !frame.equals(info.getLastReportedFrame()) || !handleFrame.equals(info.getLastReportedHandleFrame()) || (!taskViewFrame.isEmpty() && !taskViewFrame.equals(info.getLastReportedTaskViewFrame()))) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(FlexibleWindowManager.KEY_TASK_FRAME, frame);
                bundle.putParcelable(FlexibleWindowManager.KEY_TASK_HANDLE_FRAME, handleFrame);
                bundle.putParcelable(FlexibleWindowManager.KEY_TASK_VIEW_FRAME, taskViewFrame);
                FlexibleWindowManager.getInstance().setFlexibleFrame(taskId, bundle);
                if (info == null) {
                    TaskFlexibleFrameInfo frameInfo = new TaskFlexibleFrameInfo(taskId, frame, handleFrame, taskViewFrame);
                    this.mTaskFlexibleFrames.put(taskId, frameInfo);
                } else {
                    info.setLastReportedFrame(frame);
                    info.setLastReportedHandleFrame(handleFrame);
                    info.setLastReportedTaskViewFrame(taskViewFrame);
                }
            }
        }
    }

    public void setExtraViewInfo(View layout, WindowManager.LayoutParams lp, Region region) {
        this.mExtraViewLayout = layout;
        this.mLayoutParams = lp;
        this.mRegion = region;
        setExtraView();
        setFlexibleFrame();
    }

    public void resize(final Rect bounds) {
        if (this.mIsWorkExecutor) {
            this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$resize$3(bounds);
                }
            });
        } else {
            lambda$resize$3(bounds);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: resizeInner, reason: merged with bridge method [inline-methods] */
    public void lambda$resize$3(Rect bounds) {
        resizeInner(bounds, false);
    }

    private void resizeInner(Rect bounds, boolean isForce) {
        Slog.d(TAG, "resize for mTaskToken=" + this.mTaskToken + ", bounds:" + bounds + " mLaunchBounds:" + this.mLaunchBounds + " layoutRect:" + new Rect(this.mLeft, this.mTop, this.mRight, this.mBottom) + " mLayoutRect:" + this.mLayoutRect + " isForce:" + isForce);
        if (bounds == null || bounds.isEmpty()) {
            return;
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken == null) {
                this.mPendingLaunchBounds = new Rect(bounds);
                return;
            }
            this.mPendingLaunchBounds = null;
            if (unwrap(getContext()).isFinishing()) {
                Slog.d(TAG, "resize return when activity is finishing " + getContext());
                return;
            }
            boolean isChanged = !bounds.equals(this.mLaunchBounds) || isForce;
            if (isChanged) {
                synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                    if (this.mTaskToken != null) {
                        WindowContainerTransaction wct = new WindowContainerTransaction();
                        bounds.offsetTo(0, 0);
                        wct.setBounds(this.mTaskToken, bounds);
                        this.mLaunchBounds = new Rect(bounds);
                        if (getTaskOrganizer() != null) {
                            getTaskOrganizer().applyTransaction(wct);
                        }
                    }
                }
            }
            Rect layoutRect = new Rect(this.mLeft, this.mTop, this.mRight, this.mBottom);
            if (isChanged || !layoutRect.equals(this.mLayoutRect)) {
                reparentInner();
                if (isTaskMatchView() && !this.mEnforceTaskInvisible) {
                    setBackgroundSafety(null, getBackground() instanceof BitmapDrawable ? CLEAR_BACKGROUND_DELAY : 0L);
                }
                this.mLayoutRect.set(layoutRect);
            }
            setExtraView();
        }
    }

    public void release() {
        performRelease();
    }

    protected void finalize() throws Throwable {
        try {
            performRelease();
        } finally {
            super.finalize();
        }
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onTaskReparent(ActivityManager.RunningTaskInfo taskInfo, SurfaceControl surfaceControl) {
        if (DEBUG) {
            Slog.d(TAG, "onTaskReparent taskInfo:" + taskInfo);
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            this.mLastTaskToken = this.mTaskToken;
            this.mTaskInfo = taskInfo;
            this.mTaskLeash = surfaceControl;
            this.mTaskToken = taskInfo.token;
        }
        reparentInner();
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onTaskReplaced(ActivityManager.RunningTaskInfo taskInfo, SurfaceControl surfaceControl) {
        if (DEBUG) {
            Slog.d(TAG, "onTaskReplaced taskInfo:" + taskInfo);
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            this.mTaskInfo = taskInfo;
            this.mTaskLeash = surfaceControl;
            this.mTaskToken = taskInfo.token;
            if (isLinkTaskHappened(taskInfo)) {
                int preTaskId = this.mTaskInfo.mOplusExtraBundle.getInt(FlexibleWindowManager.KEY_LAUNCH_TASK_PREV_TASK_ID);
                FlexibleWindowManager.getInstance().updateTaskVisibility(this.mLastTaskToken, this.mContainerTaskId, false, true, true);
                if (DEBUG) {
                    Slog.d(TAG, "onTaskReplaced: linkTaskHappened preTaskId=" + preTaskId + ", mContainerTaskId=" + this.mContainerTaskId + ", mTaskInfo=" + this.mTaskInfo);
                }
            }
            this.mLastTaskToken = this.mTaskToken;
        }
        this.mTaskId = taskInfo.taskId;
        this.mIntent = taskInfo.baseIntent;
        this.mUserId = taskInfo.userId;
        if (this.mListener != null) {
            final int taskId = taskInfo.taskId;
            this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$onTaskReplaced$4(taskId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskReplaced$4(int taskId) {
        this.mListener.onTaskReplaced(taskId, this.mIntent, this.mUserId);
    }

    private boolean isLinkTaskHappened(ActivityManager.RunningTaskInfo taskInfo) {
        return (taskInfo == null || taskInfo.mOplusExtraBundle == null || taskInfo.mOplusExtraBundle.getInt(FlexibleWindowManager.KEY_LAUNCH_TASK_PREV_TASK_ID) == -1 || taskInfo.token.equals(this.mLastTaskToken)) ? false : true;
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onTaskRectOrientationChanged(final ActivityManager.RunningTaskInfo taskInfo, final Rect rect) {
        if (DEBUG) {
            Slog.d(TAG, "onTaskRectOrientationChanged taskInfo:" + taskInfo + ", rect:" + rect);
        }
        if (this.mListener != null) {
            this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$onTaskRectOrientationChanged$5(taskInfo, rect);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskRectOrientationChanged$5(ActivityManager.RunningTaskInfo taskInfo, Rect rect) {
        this.mListener.onTaskRectOrientationChanged(taskInfo, rect);
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public Intent getIntent() {
        return this.mIntent;
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onTaskAppeared(final ActivityManager.RunningTaskInfo taskInfo, SurfaceControl leash) {
        if (taskInfo == null) {
            return;
        }
        boolean deferClearBackground = (taskInfo.mOplusExtraBundle == null || taskInfo.mOplusExtraBundle.getBoolean(HAS_DRAWN_WINDOW, true)) ? false : true;
        boolean shouldResetBackground = taskInfo.isVisible && isTaskMatchView() && !this.mEnforceTaskInvisible;
        Rect appBounds = new Rect();
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            try {
                try {
                    if (isLinkTaskHappened(taskInfo)) {
                        int preTaskId = taskInfo.mOplusExtraBundle.getInt(FlexibleWindowManager.KEY_LAUNCH_TASK_PREV_TASK_ID);
                        FlexibleWindowManager.getInstance().removeEmbeddedContainerTask(preTaskId, this.mContainerTaskId);
                        if (DEBUG) {
                            Slog.d(TAG, "onTaskAppeared: linkTaskHappened preTaskId=" + preTaskId + ", mContainerTaskId=" + this.mContainerTaskId + ", taskInfo=" + taskInfo);
                        }
                    }
                    this.mLastTaskToken = this.mTaskToken;
                    this.mTaskInfo = taskInfo;
                    this.mTaskToken = taskInfo.token;
                    this.mTaskLeash = leash;
                    this.mHasResetRunnable = false;
                    this.mTaskId = taskInfo.taskId;
                    if (this.mSuperLocked && taskInfo.configuration != null && taskInfo.configuration.windowConfiguration != null && (appBounds = taskInfo.configuration.windowConfiguration.getAppBounds()) != null && appBounds.width() > appBounds.height()) {
                        this.mLaunchBounds = appBounds;
                        this.mNeedRotateTaskLeash = true;
                    }
                    if (DEBUG) {
                        Slog.d(TAG, "onTaskAppeared: taskId=" + taskInfo.taskId + ", shouldResetBackground=" + shouldResetBackground + ", deferClearBackground=" + deferClearBackground + ", mLastTaskToken=" + this.mTaskToken + ", mTaskToken=" + this.mTaskToken + ", mTaskLeash=" + this.mTaskLeash + ", mSurfaceCreated=" + this.mSurfaceCreated + ", appBounds=" + appBounds + ", mLaunchBounds=" + this.mLaunchBounds + ", mPendingLaunchBounds=" + this.mPendingLaunchBounds + ", this=" + this);
                    }
                    if (this.mSurfaceCreated) {
                        if (DEBUG) {
                            Slog.d(TAG, "onTaskAppeared: reparent task when surface is created, this=" + this);
                        }
                        if (this.mPendingLaunchBounds != null && !this.mPendingLaunchBounds.isEmpty() && !this.mLaunchBounds.equals(this.mPendingLaunchBounds)) {
                            this.mLaunchBounds.set(this.mPendingLaunchBounds);
                            resizeInner(this.mLaunchBounds, true);
                            this.mPendingLaunchBounds = null;
                        }
                        reparentInner();
                        if (shouldResetBackground) {
                            setBackgroundSafety(null, getBackground() instanceof BitmapDrawable ? CLEAR_BACKGROUND_DELAY : 0L);
                        }
                    } else {
                        FlexibleWindowManager.getInstance().updateTaskVisibility(this.mTaskToken, this.mContainerTaskId, false, true, !isAttachedToWindow());
                    }
                    if (this.mAllowInterceptBackKey) {
                        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                            if (getTaskOrganizer() != null && this.mTaskToken != null) {
                                getTaskOrganizer().setInterceptBackPressedOnTaskRoot(this.mTaskToken, true);
                            }
                        }
                    }
                    if (taskInfo.taskDescription != null && this.mUserDefaultBackgroudColor) {
                        post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                FlexibleTaskView.this.lambda$onTaskAppeared$6(taskInfo);
                            }
                        });
                    }
                    if (this.mListener != null) {
                        final int taskId = taskInfo.taskId;
                        final ComponentName baseActivity = taskInfo.baseActivity;
                        this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda7
                            @Override // java.lang.Runnable
                            public final void run() {
                                FlexibleTaskView.this.lambda$onTaskAppeared$7(taskId, baseActivity);
                            }
                        });
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskAppeared$6(ActivityManager.RunningTaskInfo taskInfo) {
        setResizeBackgroundColor(taskInfo.taskDescription.getBackgroundColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskAppeared$7(int taskId, ComponentName baseActivity) {
        this.mListener.onTaskCreated(taskId, baseActivity);
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onTaskVanished(ActivityManager.RunningTaskInfo taskInfo) {
        if (DEBUG) {
            Slog.d(TAG, "onTaskVanished: taskId=" + taskInfo.taskId + ", mTaskToken=" + this.mTaskToken + ", taskInfo.token=" + taskInfo.token + ", mTaskLeash=" + this.mTaskLeash + ", this=" + this + ", caller=" + Debug.getCallers(8));
        }
        this.mTaskId = -1;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken == null || taskInfo.token.equals(this.mTaskToken)) {
                if (this.mListener != null) {
                    final int taskId = taskInfo.taskId;
                    this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$onTaskVanished$8(taskId);
                        }
                    });
                }
                synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                    if (this.mTaskLeash != null) {
                        this.mTransaction.reparent(this.mTaskLeash, null).setScale(this.mTaskLeash, 1.0f, 1.0f).apply();
                    }
                }
                resetBeforeRelease();
                resetTaskInfo();
                synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                    if (this.mExtraViewManager != null) {
                        this.mExtraViewManager.release();
                        this.mExtraViewManager = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskVanished$8(int taskId) {
        this.mListener.onTaskRemovalStarted(taskId);
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onTaskInfoChanged(final ActivityManager.RunningTaskInfo taskInfo, SurfaceControl leash) {
        boolean isNeedClearBackground;
        boolean deferClearBackground;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            isNeedClearBackground = taskInfo.isVisible && isTaskMatchView() && !this.mEnforceTaskInvisible;
            deferClearBackground = (taskInfo.mOplusExtraBundle == null || taskInfo.mOplusExtraBundle.getBoolean(HAS_DRAWN_WINDOW, true)) ? false : true;
        }
        long j = CLEAR_BACKGROUND_DELAY;
        if (isNeedClearBackground) {
            if (this.mScenario != 2 || !(getBackground() instanceof BitmapDrawable)) {
                setBackgroundSafety(null, getBackground() instanceof BitmapDrawable ? 100L : 0L);
            } else {
                setBackgroundSafety(null, 1000L);
            }
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            this.mTaskInfo = taskInfo;
        }
        if (taskInfo.taskDescription != null && this.mUserDefaultBackgroudColor) {
            post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$onTaskInfoChanged$9(taskInfo);
                }
            });
        }
        Rect taskBounds = taskInfo.configuration.windowConfiguration.getBounds();
        if (this.mContainerType == 1) {
            taskBounds = getResources().getConfiguration().windowConfiguration.getBounds();
        }
        final Rect bounds = taskBounds;
        if (DEBUG) {
            Slog.d(TAG, "onTaskInfoChanged: taskId=" + taskInfo.taskId + ", isNeedClearBackground=" + isNeedClearBackground + ", deferClearBackground=" + deferClearBackground + ", mSurfaceCreated=" + this.mSurfaceCreated + ", isVisible=" + taskInfo.isVisible + ", mLaunchBounds=" + this.mLaunchBounds + ", bounds=" + bounds + ", taskOrientation=" + taskInfo.getConfiguration() + ", containerOrientation=" + getResources().getConfiguration() + ", this=" + this);
        }
        if (this.mSurfaceCreated && taskInfo.isVisible) {
            if (!this.mLaunchBounds.equals(bounds) || this.mSuperLocked) {
                this.mLaunchBounds.set(bounds);
                setFlexibleFrame();
                if (this.mContainerType == 1) {
                    resizeInner(bounds, true);
                }
                if (this.mListener != null) {
                    final int taskId = taskInfo.taskId;
                    final ComponentName topActivity = taskInfo.topActivity != null ? taskInfo.topActivity : taskInfo.baseActivity;
                    this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda12
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$onTaskInfoChanged$10(taskId, topActivity, bounds);
                        }
                    });
                }
                if (this.mReparentLaunchBound.equals(bounds) || this.mContainerType == 1 || getHandler() == null) {
                    return;
                }
                final boolean clearBackground = isTaskMatchView() && !this.mEnforceTaskInvisible;
                if (Looper.myLooper() != getHandler().getLooper()) {
                    post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda13
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$onTaskInfoChanged$11(clearBackground);
                        }
                    });
                    return;
                }
                reparentTaskView();
                this.mTransaction.apply();
                if (clearBackground) {
                    if (!(getBackground() instanceof BitmapDrawable)) {
                        j = 0;
                    }
                    setBackgroundSafety(null, j);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskInfoChanged$9(ActivityManager.RunningTaskInfo taskInfo) {
        setResizeBackgroundColor(taskInfo.taskDescription.getBackgroundColor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskInfoChanged$10(int taskId, ComponentName topActivity, Rect bounds) {
        this.mListener.onTaskChanged(taskId, topActivity, new Rect(bounds));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTaskInfoChanged$11(boolean clearBackground) {
        reparentTaskView();
        this.mTransaction.apply();
        if (clearBackground) {
            setBackgroundSafety(null, getBackground() instanceof BitmapDrawable ? CLEAR_BACKGROUND_DELAY : 0L);
        }
    }

    private void reparentTaskView() {
        this.mReparentLaunchBound.set(this.mLaunchBounds);
        if (this.mNeedRotateTaskLeash) {
            reparentRotate();
        } else if (this.mReparentAlign > 0) {
            reparentAlign();
        } else {
            reparentDefault();
        }
    }

    @Override // com.oplus.flexiblewindow.EmbeddedWindowTaskOrganizer.TaskListener
    public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo taskInfo) {
        if (DEBUG) {
            Slog.d(TAG, "onBackPressedOnTaskRoot: taskId=" + taskInfo.taskId + ", mTaskToken=" + this.mTaskToken + ", taskInfo.token=" + taskInfo.token + ", mAllowInterceptBackKey:" + this.mAllowInterceptBackKey + ", this=" + this);
        }
        if (!this.mAllowInterceptBackKey) {
            return;
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken != null && taskInfo.token.equals(this.mTaskToken)) {
                if (this.mListener != null) {
                    final int taskId = taskInfo.taskId;
                    this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda22
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$onBackPressedOnTaskRoot$12(taskId);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressedOnTaskRoot$12(int taskId) {
        this.mListener.onBackPressedOnTaskRoot(taskId);
    }

    @Override // android.view.View
    public String toString() {
        String str;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            str = "TaskView->" + hashCode() + ", bind taskId=" + (this.mTaskInfo != null ? Integer.valueOf(this.mTaskInfo.taskId) : "null") + "identityHashCode:" + System.identityHashCode(this) + "->" + super.toString();
        }
        return str;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        if (unwrap(getContext()).isFinishing()) {
            Slog.d(TAG, "surfaceCreated return when activity is finishing " + getContext());
            return;
        }
        this.mSurfaceCreated = true;
        if (getBackground() == null && this.mUserDefaultBackgroudColor) {
            setViewSnapshot(true);
        }
        Slog.d(TAG, "surfaceCreated: mTaskToken=" + this.mTaskToken + ", mTaskLeash=" + this.mTaskLeash + ", mSurfaceCreated=" + this.mSurfaceCreated + ", this=" + this);
        registerTaskOrganizer();
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$surfaceCreated$13();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$surfaceCreated$13() {
        if (this.mScenario == 2) {
            if (unwrap(getContext()).isResumed() || this.mPaused || this.mEnforceStart) {
                this.mEnforceStart = false;
                lambda$setTaskVisibility$23();
                return;
            }
            return;
        }
        if (this.mContainerType == 1) {
            if (unwrap(getContext()).isResumed()) {
                lambda$setTaskVisibility$23();
                return;
            }
            return;
        }
        lambda$setTaskVisibility$23();
    }

    private int getContainerTaskId() {
        Activity activity = unwrap(getContext());
        if (activity == null) {
            return -1;
        }
        return activity.getTaskId();
    }

    private int getEmbeddedTaskId(int originTaskId) {
        if (originTaskId > 0 || this.mContainerType != 1) {
            return originTaskId;
        }
        List<Integer> list = FlexibleWindowManager.getInstance().getEmbeddedChildren(this.mContainerTaskId);
        if (list == null) {
            return originTaskId;
        }
        int size = list.size();
        if (size > 0) {
            return list.get(size - 1).intValue();
        }
        return originTaskId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startActivityAndReparent, reason: merged with bridge method [inline-methods] */
    public void lambda$setTaskVisibility$23() {
        boolean isRemoved = getViewRootImpl() == null || getViewRootImpl().getWrapper().isRemoved();
        if (isRemoved || !this.mSurfaceCreated || this.mEnforceTaskInvisible) {
            if (DEBUG) {
                Slog.d(TAG, "startActivityAndReparent return , mSurfaceCreated:" + this.mSurfaceCreated);
                return;
            }
            return;
        }
        boolean isStartSuccess = false;
        if (this.mSuperLocked && !this.mStartEmbedd) {
            return;
        }
        Bundle bundle = prepareActivityOptions().toBundle();
        bundle.putInt("android:activity.mZoomLaunchFlags", 8);
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            this.mTaskId = getEmbeddedTaskId(this.mTaskId);
        }
        if (this.mTaskId != -1) {
            if (this.mContainerType != 1) {
                try {
                    ActivityOptions options = ActivityOptions.fromBundle(bundle);
                    options.getExtraBundle().putBoolean(FlexibleWindowManager.KEY_ACTIVITY_DISPATCH_TASK_INFO_CHANGE, true);
                    startActivityFromRecents(this.mTaskId, options.toBundle());
                    isStartSuccess = true;
                } catch (Exception e) {
                    if (DEBUG) {
                        Slog.d(TAG, "startActivityFromRecents: Task " + this.mTaskId + " not found.");
                    }
                    FlexibleWindowManager.getInstance().removeEmbeddedContainerTask(this.mTaskId, this.mContainerTaskId);
                }
            } else {
                try {
                    startActivityFromRecentsForFlexible(this.mTaskId, bundle);
                    isStartSuccess = true;
                } catch (Exception e2) {
                    if (DEBUG) {
                        Slog.d(TAG, "startActivityFromRecentsForFlexible: Task " + this.mTaskId + " not found.");
                    }
                    FlexibleWindowManager.getInstance().removeEmbeddedContainerTask(this.mTaskId, this.mContainerTaskId);
                }
            }
        }
        if (!isStartSuccess && this.mIntent != null) {
            this.mTaskId = -1;
            try {
                this.mIntent.getIntentExt().addOplusFlags(2048);
                startActivity(this.mIntent, bundle);
                isStartSuccess = true;
            } catch (Exception e3) {
                if (DEBUG) {
                    Slog.d(TAG, "startActivity exception happened: " + e3);
                }
            }
            if (!isStartSuccess && this.mIntent != null) {
                try {
                    bundle.putInt(FlexibleWindowManager.KEY_CANVAS_USER_ID, this.mUserId);
                    int startStatus = FlexibleWindowManager.getInstance().startAnyActivity(this.mIntent, bundle);
                    Slog.d(TAG, "startAnyActivity result:" + startStatus);
                    if (startStatus == 0) {
                        isStartSuccess = true;
                    }
                } catch (Exception e4) {
                    if (DEBUG) {
                        Slog.d(TAG, "startAnyActivity exception happened: " + e4);
                    }
                }
            }
        }
        if (DEBUG) {
            Slog.d(TAG, "startActivityAndReparent mTaskId:" + this.mTaskId + ",isStartSuccess:" + isStartSuccess + (this.mIntent != null ? Integer.valueOf(this.mIntent.hashCode()) : null));
        }
        if (this.mListener != null) {
            final boolean initSuccess = isStartSuccess;
            this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$startActivityAndReparent$14(initSuccess);
                }
            });
        }
        if (!isStartSuccess) {
            return;
        }
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$startActivityAndReparent$15();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startActivityAndReparent$14(boolean initSuccess) {
        this.mListener.onInitialized(initSuccess);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startActivityAndReparent$15() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken == null) {
                return;
            }
            if (DEBUG) {
                Slog.d(TAG, "surfaceCreated: reparent task when surface is created, this=" + this);
            }
            reparentInner();
            updateTaskVisibility();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Slog.d(TAG, "surfaceDestroyed this=" + this);
        this.mSurfaceCreated = false;
        this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$surfaceDestroyed$16();
            }
        });
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mExtraViewManager != null) {
                this.mExtraViewManager.release();
                this.mExtraViewManager = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$surfaceDestroyed$16() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken == null) {
                return;
            }
            Slog.d(TAG, "surfaceDestroyed containerTaskId=" + this.mContainerTaskId + ",mTaskInfo:" + this.mTaskInfo + ",mTaskToken:" + this.mTaskToken + ",isAttachedToWindow:" + isAttachedToWindow());
            if (!this.mSuperLocked) {
                synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                    boolean isTaskRemoved = this.mRemoveTaskWhenDetach && !isAttachedToWindow();
                    if (this.mTaskToken != null && !isTaskRemoved) {
                        FlexibleWindowManager.getInstance().updateTaskVisibility(this.mTaskToken, this.mContainerTaskId, false, true, !isAttachedToWindow());
                    }
                }
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Slog.d(TAG, "onAttachedToWindow for this=" + this);
        getViewTreeObserver().addOnComputeInternalInsetsListener(this.mFlexibleOnComputeInternalInsetsListener);
        ((Application) getContext().getApplicationContext()).registerActivityLifecycleCallbacks(this);
    }

    private void resetBeforeRelease() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mScenario == 1) {
                FlexibleWindowManager.getInstance().removeEmbeddedContainerTask(this.mTaskInfo != null ? this.mTaskInfo.taskId : this.mTaskId, this.mContainerTaskId);
                this.mTaskId = -1;
            }
            if (getTaskOrganizer() != null && this.mTaskToken != null) {
                getTaskOrganizer().setInterceptBackPressedOnTaskRoot(this.mTaskToken, false);
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Slog.d(TAG, "onDetachedFromWindow for this=" + this + ", context=" + getContext() + ",mTaskInfo:" + this.mTaskInfo + ",mRemoveTaskWhenDetach:" + this.mRemoveTaskWhenDetach + ",mTaskToken:" + this.mTaskToken + ",getTaskOrganizer():" + getTaskOrganizer());
        resetBeforeRelease();
        release();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mFlexibleOnComputeInternalInsetsListener);
        ((Application) getContext().getApplicationContext()).unregisterActivityLifecycleCallbacks(this);
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mContainerType == 1 || (getTaskOrganizer() != null && getTaskOrganizer().isEmptyListener())) {
                Slog.d(TAG, "onDetachedFromWindow end for this = " + this + ", context=" + getContext() + " stop organizer");
                releaseTaskOrganizer();
            }
        }
    }

    private void registerTaskOrganizer() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            EmbeddedWindowTaskOrganizer organizer = mTaskOrganizerMap.get(getContext());
            if (organizer == null) {
                organizer = new EmbeddedWindowTaskOrganizer(this.mExecutor);
                mTaskOrganizerMap.put(getContext(), organizer);
            }
            organizer.start();
            this.mExecutor = organizer.getExecutor();
            if (DEBUG) {
                Slog.d(TAG, "registerTaskOrganizer for this=" + this + ", organizer=" + organizer + ", context=" + getContext());
            }
        }
    }

    private void unregisterTaskOrganizer() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            EmbeddedWindowTaskOrganizer organizer = getTaskOrganizer();
            if (organizer != null) {
                organizer.removeListener(this);
                organizer.stop();
                this.mTaskFlexibleFrames.clear();
                if (DEBUG) {
                    Slog.d(TAG, "unregisterTaskOrganizer for this=" + this + ", organizer=" + organizer + ", context=" + getContext());
                }
            }
        }
    }

    private void releaseTaskOrganizer() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            EmbeddedWindowTaskOrganizer organizer = getTaskOrganizer();
            if (organizer != null) {
                organizer.clearAll();
                organizer.stop();
                mTaskOrganizerMap.remove(getContext());
                if (DEBUG) {
                    Slog.d(TAG, "releaseTaskOrganizer for this=" + this + ", organizer=" + organizer + ", context=" + getContext());
                }
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setVisibility(final int visibility) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.setVisibility(visibility);
        } else {
            post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$setVisibility$17(visibility);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setVisibility$17(int visibility) {
        super.setVisibility(visibility);
    }

    private void reparentInner() {
        if (getHandler() == null) {
            return;
        }
        if (Looper.myLooper() == getHandler().getLooper()) {
            reparent();
        } else {
            post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.reparent();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reparent() {
        if (!isSurfaceControlValid() || getVisibility() != 0 || !this.mSurfaceCreated) {
            if (DEBUG) {
                Slog.d(TAG, "reparent surface null, or view not VISIBLE");
                return;
            }
            return;
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskLeash == null) {
                if (DEBUG) {
                    Slog.d(TAG, "reparent return, mTaskLeash is null");
                }
                return;
            }
            setTaskViewCornerRadius(this.mCornerRadius);
            reparentTaskView();
            updateLeashVisibilityForAppLock();
            setEmbeddedContainerTask();
            setExtraView();
            setFlexibleFrame();
            this.mLayoutRect.set(this.mLeft, this.mTop, this.mRight, this.mBottom);
        }
    }

    private void reparentRotate() {
        int launchBoundsWidth = this.mLaunchBounds.width();
        int taskViewWidth = getWidth();
        float scaleX = taskViewWidth / launchBoundsWidth;
        int launchBoundsHeight = this.mLaunchBounds.height();
        int taskViewHeight = getHeight();
        float scaleY = taskViewHeight / launchBoundsHeight;
        float minScale = Math.min(scaleX, scaleY);
        float width = this.mLaunchBounds.width() * minScale;
        float height = this.mLaunchBounds.height() * minScale;
        float tx = (taskViewWidth - width) / 2.0f;
        float ty = (taskViewHeight - height) / 2.0f;
        if (Math.abs(scaleX - scaleY) >= DELTA) {
            if (this.mUserDefaultBackgroudColor) {
                setBackgroundColorSafety(this.mBackgroundColor);
            }
            if (this.mZoderControlByTaskView) {
                setZOrderOnTop(true);
            }
        } else {
            tx = 0.0f;
            ty = 0.0f;
            if (this.mZoderControlByTaskView) {
                setZOrderOnTop(false);
            }
        }
        float cropScale = Math.max(minScale, 1.0f);
        if (DEBUG) {
            Slog.d(TAG, "reparentTaskView, launchBoundsWidth=" + this.mLaunchBounds.width() + ", launchBoundsHeight=" + this.mLaunchBounds.height() + ", taskViewWidth=" + taskViewWidth + ", taskViewHeight=" + taskViewHeight + ", cropScale=" + cropScale + ", getSurfaceControl()=" + getSurfaceControl() + ", getVisibility=" + getVisibility() + ", this=" + this);
        }
        Matrix matrix = new Matrix();
        float minScale2 = taskViewWidth / this.mLaunchBounds.height();
        matrix.reset();
        matrix.setTranslate(0.0f, -taskViewWidth);
        matrix.preScale(minScale2, minScale2);
        matrix.postRotate(90.0f);
        this.mTransaction.setCornerRadius(getSurfaceControl(), this.mCornerRadius);
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            try {
                try {
                    if (this.mTaskLeash != null) {
                        try {
                            this.mTransaction.reparent(this.mTaskLeash, getSurfaceControl()).setWindowCrop(this.mTaskLeash, (int) (this.mLaunchBounds.width() * cropScale), (int) (this.mLaunchBounds.height() * cropScale)).setPosition(this.mTaskLeash, tx, ty).setMatrix(this.mTaskLeash, matrix, new float[9]).show(this.mTaskLeash).apply();
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    private void reparentAlign() {
        float tx;
        float ty;
        if (this.mZoderControlByTaskView) {
            setZOrderOnTop(false);
        }
        int launchBoundsWidth = this.mLaunchBounds.width();
        int taskViewWidth = getWidth();
        float scaleX = taskViewWidth / launchBoundsWidth;
        int launchBoundsHeight = this.mLaunchBounds.height();
        int taskViewHeight = getHeight();
        float scaleY = taskViewHeight / launchBoundsHeight;
        float maxScale = Math.max(scaleX, scaleY);
        if (this.mReparentAlign != 2) {
            tx = 0.0f;
            ty = 0.0f;
        } else {
            float tx2 = (taskViewWidth - (launchBoundsWidth * maxScale)) / 2.0f;
            float ty2 = (taskViewHeight - (launchBoundsHeight * maxScale)) / 2.0f;
            tx = tx2;
            ty = ty2;
        }
        if (DEBUG) {
            Slog.d(TAG, "reparentTaskView, launchBoundsWidth=" + this.mLaunchBounds.width() + ", launchBoundsHeight=" + this.mLaunchBounds.height() + ", taskViewWidth=" + taskViewWidth + ", taskViewHeight=" + taskViewHeight + ", maxScale=" + maxScale + ", getSurfaceControl()=" + getSurfaceControl() + ", tx=" + tx + ", ty=" + ty + ", this=" + this);
        }
        this.mTransaction.reparent(this.mTaskLeash, getSurfaceControl()).setPosition(this.mTaskLeash, tx, ty).setMatrix(this.mTaskLeash, maxScale, 0.0f, 0.0f, maxScale).setWindowCrop(this.mTaskLeash, this.mLaunchBounds.width(), this.mLaunchBounds.height());
    }

    private void reparentDefault() {
        int launchBoundsWidth = this.mLaunchBounds.width();
        int taskViewWidth = getWidth();
        float scaleX = taskViewWidth / launchBoundsWidth;
        int launchBoundsHeight = this.mLaunchBounds.height();
        int taskViewHeight = getHeight();
        float scaleY = taskViewHeight / launchBoundsHeight;
        float minScale = Math.min(scaleX, scaleY);
        float width = launchBoundsWidth * minScale;
        float height = launchBoundsHeight * minScale;
        float tx = (taskViewWidth - width) / 2.0f;
        float ty = (taskViewHeight - height) / 2.0f;
        if (Math.abs(scaleX - scaleY) >= DELTA) {
            if (this.mUserDefaultBackgroudColor) {
                setBackgroundColorSafety(this.mBackgroundColor);
            }
            if (this.mZoderControlByTaskView) {
                setZOrderOnTop(true);
            }
        } else {
            tx = 0.0f;
            ty = 0.0f;
            if (this.mZoderControlByTaskView) {
                setZOrderOnTop(false);
            }
        }
        float tx2 = tx;
        float ty2 = ty;
        if (DEBUG) {
            Slog.d(TAG, "reparentTaskView, launchBoundsWidth=" + this.mLaunchBounds.width() + ", launchBoundsHeight=" + this.mLaunchBounds.height() + ", taskViewWidth=" + taskViewWidth + ", taskViewHeight=" + taskViewHeight + ", getSurfaceControl()=" + getSurfaceControl() + ", getVisibility=" + getVisibility() + ", this=" + this);
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            try {
                try {
                    if (this.mTaskLeash != null) {
                        this.mTransaction.reparent(this.mTaskLeash, getSurfaceControl()).setPosition(this.mTaskLeash, tx2, ty2).setMatrix(this.mTaskLeash, minScale, 0.0f, 0.0f, minScale).setWindowCrop(this.mTaskLeash, this.mLaunchBounds.width(), this.mLaunchBounds.height());
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    private void setEmbeddedContainerTask() {
        int taskId = -1;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskInfo != null) {
                taskId = this.mTaskInfo.taskId;
            }
        }
        if (taskId != -1) {
            if (DEBUG) {
                Slog.d(TAG, "setEmbeddedContainerTask set containerTaskId=" + this.mContainerTaskId + " for task: " + taskId);
            }
            FlexibleWindowManager.getInstance().setEmbeddedContainerTask(taskId, this.mContainerTaskId);
        }
    }

    private void updateLeashVisibilityForAppLock() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            boolean isAccessMode = (this.mTaskInfo == null || this.mTaskInfo.mOplusExtraBundle == null || !this.mTaskInfo.mOplusExtraBundle.getBoolean(FlexibleWindowManager.KEY_FLEXIBLE_APP_LOCKED)) ? false : true;
            String packageName = null;
            if (this.mTaskInfo != null && this.mTaskInfo.baseActivity != null) {
                packageName = this.mTaskInfo.baseActivity.getPackageName();
            }
            if (this.mTaskLeash != null) {
                if (isAccessMode && !TextUtils.isEmpty(packageName) && !OPlusAccessControlManager.getInstance().isEncryptPass(packageName, this.mUserId)) {
                    this.mTransaction.setAlpha(this.mTaskLeash, 0.0f).hide(this.mTaskLeash).apply();
                } else {
                    this.mTransaction.setAlpha(this.mTaskLeash, 1.0f).show(this.mTaskLeash).apply();
                }
            }
        }
    }

    private void setExtraView() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mExtraViewManager != null) {
                this.mExtraViewManager.release();
            }
            Configuration configuration = new Configuration();
            if (this.mTaskInfo != null) {
                configuration = this.mTaskInfo.getConfiguration();
            }
            if (this.mExtraViewManager == null) {
                this.mExtraViewManager = new FlexibleTaskExtraViewManager(getContext(), configuration, new SurfaceSession());
            }
            if (isSurfaceControlValid()) {
                this.mExtraViewManager.setView(getContext(), getSurfaceControl(), this.mExtraViewLayout, this.mLayoutParams, this.mRegion);
            }
        }
    }

    private void setTaskViewCornerRadius(final float cornerRadius) {
        if (cornerRadius != 0.0f) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.oplus.flexiblewindow.FlexibleTaskView.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), cornerRadius);
                }
            });
            setClipToOutline(true);
        }
    }

    public void detachFromTaskView() {
        if (DEBUG) {
            Slog.d(TAG, "detachFromTaskView: taskId= " + this.mTaskId + ", this=" + this);
        }
        if (this.mTaskId == -1) {
            return;
        }
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken == null) {
                return;
            }
            if (DEBUG) {
                synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                    int taskId = this.mTaskInfo != null ? this.mTaskInfo.taskId : this.mTaskId;
                    Slog.d(TAG, "removeEmbeddedContainerTask remove containerTaskId= " + this.mContainerTaskId + " for task: " + taskId);
                }
            }
            synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                if (getTaskOrganizer() != null && this.mTaskToken != null) {
                    getTaskOrganizer().setInterceptBackPressedOnTaskRoot(this.mTaskToken, false);
                }
            }
            FlexibleWindowManager.getInstance().removeEmbeddedContainerTask(this.mTaskId, this.mContainerTaskId);
            FlexibleWindowManager.getInstance().resetFlexibleTask(this.mTaskId, false, true);
            this.mTaskId = -1;
            resetTaskInfo();
            synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                if (this.mExtraViewManager != null) {
                    this.mExtraViewManager.release();
                    this.mExtraViewManager = null;
                }
            }
        }
    }

    public void interceptBackPressedOnTaskRoot(boolean intercept) {
        this.mAllowInterceptBackKey = intercept;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken != null && getTaskOrganizer() != null) {
                getTaskOrganizer().setInterceptBackPressedOnTaskRoot(this.mTaskToken, intercept);
            }
        }
    }

    private Activity unwrap(Context context) {
        while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (Activity) context;
    }

    private void performRelease() {
        if (DEBUG) {
            Slog.d(TAG, "performRelease this=" + this);
        }
        resetTaskInfo();
        this.mSuperLocked = false;
        this.mStartEmbedd = false;
        if (this.mListener != null) {
            this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$performRelease$18();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performRelease$18() {
        this.mListener.onReleased();
    }

    private void resetTaskInfo() {
        Executor executor;
        Runnable runnable;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            try {
                try {
                    if (DEBUG) {
                        Slog.d(TAG, "resetTaskInfo taskOrganizer: " + getTaskOrganizer());
                    }
                    if (getTaskOrganizer() != null) {
                        getTaskOrganizer().removeListener(this);
                    }
                    this.mHasResetRunnable = true;
                    executor = this.mExecutor;
                    runnable = new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda23
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$resetTaskInfo$19();
                        }
                    };
                } catch (Exception e) {
                    Slog.e(TAG, "remove task organizer listener error", e);
                    this.mHasResetRunnable = true;
                    executor = this.mExecutor;
                    runnable = new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda23
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$resetTaskInfo$19();
                        }
                    };
                }
                executor.execute(runnable);
            } catch (Throwable th) {
                this.mHasResetRunnable = true;
                this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda23
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlexibleTaskView.this.lambda$resetTaskInfo$19();
                    }
                });
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetTaskInfo$19() {
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mHasResetRunnable) {
                this.mLastTaskToken = null;
                this.mTaskInfo = null;
                this.mTaskToken = null;
                this.mTaskLeash = null;
                Slog.d(TAG, "resetTaskInfo end");
            }
            this.mHasResetRunnable = false;
        }
    }

    public void onActivityConfigurationChanged(Activity activity) {
        int newOrientation;
        super.onActivityConfigurationChanged(activity);
        if (activity == null || this.mOrientation == (newOrientation = activity.getResources().getConfiguration().orientation)) {
            return;
        }
        this.mOrientation = newOrientation;
        if (this.mScenario == 1 && isTaskMatchView() && !this.mEnforceTaskInvisible) {
            setBackgroundSafety(null, 0L);
        }
    }

    private void updateTaskVisibility() {
        updateTaskVisibility(this.mSurfaceCreated);
    }

    private void updateTaskVisibility(boolean isTaskVisible) {
        final int taskId;
        synchronized (EmbeddedWindowTaskOrganizer.mLock) {
            if (this.mTaskToken != null) {
                WindowContainerTransaction wct = new WindowContainerTransaction();
                boolean z = true;
                wct.setHidden(this.mTaskToken, !isTaskVisible);
                if (DEBUG) {
                    String str = TAG;
                    StringBuilder append = new StringBuilder().append("updateTaskVisibility set hidden=");
                    if (this.mSurfaceCreated) {
                        z = false;
                    }
                    Slog.d(str, append.append(z).append(" for task: ").append(this.mTaskInfo).toString());
                }
                if (getTaskOrganizer() != null) {
                    getTaskOrganizer().applyTransaction(wct);
                }
            }
        }
        if (this.mListener != null) {
            synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                if (this.mTaskInfo != null) {
                    taskId = this.mTaskInfo.taskId;
                } else {
                    taskId = -1;
                }
            }
            if (taskId == -1) {
                return;
            }
            this.mListenerExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$updateTaskVisibility$20(taskId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTaskVisibility$20(int taskId) {
        this.mListener.onTaskVisibilityChanged(taskId, this.mSurfaceCreated);
    }

    public void setTaskVisibility(boolean isTaskVisible) {
        if (!this.mSurfaceCreated || this.mEnforceTaskInvisible == (!isTaskVisible)) {
            return;
        }
        this.mEnforceTaskInvisible = !isTaskVisible;
        if (!isTaskVisible) {
            setViewSnapshot(false);
            if (this.mIsWorkExecutor) {
                this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda19
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlexibleTaskView.this.lambda$setTaskVisibility$21();
                    }
                });
                return;
            } else {
                post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda20
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlexibleTaskView.this.lambda$setTaskVisibility$22();
                    }
                });
                return;
            }
        }
        if (this.mIsWorkExecutor) {
            this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$setTaskVisibility$23();
                }
            });
        } else {
            lambda$setTaskVisibility$23();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTaskVisibility$21() {
        updateTaskVisibility(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTaskVisibility$22() {
        updateTaskVisibility(false);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface Listener {
        default void onInitialized(boolean isStartSuccess) {
        }

        default void onReleased() {
        }

        default void onTaskCreated(int taskId, ComponentName name) {
        }

        default void onTaskChanged(int taskId, ComponentName name, Rect rect) {
        }

        default void onTaskVisibilityChanged(int taskId, boolean visible) {
        }

        default void onTaskRemovalStarted(int taskId) {
        }

        default void onBackPressedOnTaskRoot(int taskId) {
        }

        default void updateTouchRegion(Region region) {
        }

        default void onTaskReplaced(int taskId, Intent intent, int userId) {
        }

        default void onTaskRectOrientationChanged(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.mPaused = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (activity == unwrap(getContext())) {
            if (DEBUG) {
                Slog.d(TAG, "onActivityResumed, surfaceCreated:" + this.mSurfaceCreated);
            }
            if (this.mSurfaceCreated) {
                if (this.mContainerType == 1 || (isTaskMatchView() && !this.mEnforceTaskInvisible)) {
                    setBackgroundSafety(null, 0L);
                }
                this.mExecutor.execute(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda27
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlexibleTaskView.this.lambda$onActivityResumed$24();
                    }
                });
            }
        }
        this.mPaused = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityResumed$24() {
        if (!this.mSuperLocked) {
            synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                if (this.mTaskInfo == null) {
                    return;
                }
                lambda$setTaskVisibility$23();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (activity == unwrap(getContext())) {
            setViewSnapshot(false);
        }
        this.mPaused = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (DEBUG) {
            Slog.d(TAG, "onActivityStopped " + activity);
        }
        if (activity == unwrap(getContext()) && this.mContainerType != 1) {
            unregisterTaskOrganizer();
        }
        this.mPaused = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (DEBUG) {
            Slog.d(TAG, "onActivityDestroyed " + activity);
        }
        if (activity == unwrap(getContext()) && this.mScenario != 1) {
            releaseTaskOrganizer();
        }
    }

    public void onRecentsAnimationExecuting(boolean executing, int reorderMode) {
        if (DEBUG) {
            synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                Slog.d(TAG, "onRecentsAnimationExecuting executing: " + executing + ", reorderMode: " + reorderMode + ", mTaskId: " + (this.mTaskInfo != null ? this.mTaskInfo.taskId : -1) + ", mSurfaceCreated: " + this.mSurfaceCreated + ", surface is valid: " + (getSurfaceControl() != null && getSurfaceControl().isValid()));
            }
        }
        if (this.mSurfaceCreated && isSurfaceControlValid()) {
            if (executing) {
                if (this.mShowSurfaceCornerRadius) {
                    this.mTransaction.setCornerRadius(getSurfaceControl(), 0.0f).apply();
                }
                float scaleX = getWidth() / this.mLaunchBounds.width();
                float scaleY = getHeight() / this.mLaunchBounds.height();
                if (Math.abs(scaleX - scaleY) >= DELTA) {
                    setOutlineProvider(null);
                    setClipToOutline(true);
                    return;
                }
                return;
            }
            if (reorderMode == 2) {
                if (this.mShowSurfaceCornerRadius) {
                    this.mTransaction.setCornerRadius(getSurfaceControl(), this.mCornerRadius).apply();
                }
                float scaleX2 = getWidth() / this.mLaunchBounds.width();
                float scaleY2 = getHeight() / this.mLaunchBounds.height();
                if (Math.abs(scaleX2 - scaleY2) >= DELTA) {
                    setTaskViewCornerRadius(this.mCornerRadius);
                }
            }
        }
    }

    private void setViewSnapshot(boolean useCache) {
        Drawable drawable;
        if (DEBUG) {
            synchronized (EmbeddedWindowTaskOrganizer.mLock) {
                Slog.d(TAG, "setViewSnapshot mSurfaceCreated: " + this.mSurfaceCreated + ", surface is valid: " + (getSurfaceControl() != null && getSurfaceControl().isValid()) + ", taskleash is valid: " + (this.mTaskLeash != null && this.mTaskLeash.isValid()) + ", mTaskId: " + (this.mTaskInfo != null ? this.mTaskInfo.taskId : -1));
            }
        }
        Bitmap bitmap = getSnapBitMap(useCache);
        if (bitmap == null) {
            if (DEBUG) {
                Slog.d(TAG, "bitmap null");
            }
            drawable = new ColorDrawable((this.mSnapshotColor <= 0 || !isTaskMatchView()) ? this.mBackgroundColor : this.mSnapshotColor);
        } else {
            drawable = new BitmapDrawable(getBgBitmap(bitmap));
        }
        setBackgroundSafety(drawable, 0L);
        if (DEBUG) {
            Slog.d(TAG, "setViewSnapshot getWindowVisibility() == VISIBLE && isShown() : " + (getWindowVisibility() == 0 && isShown()));
        }
    }

    private Bitmap getBgBitmap(Bitmap bitmap) {
        int tx;
        int ty;
        float scaleX = getWidth() / this.mLaunchBounds.width();
        float scaleY = getHeight() / this.mLaunchBounds.height();
        boolean isTaskNotMatchView = Math.abs(scaleX - scaleY) >= DELTA;
        if (isTaskNotMatchView) {
            if (this.mReparentAlign > 0) {
                Picture picture = new Picture();
                Canvas canvas = picture.beginRecording(getWidth(), getHeight());
                float maxScale = Math.max(scaleX, scaleY);
                int width = (int) (getWidth() / maxScale);
                int height = (int) (getHeight() / maxScale);
                if (this.mReparentAlign != 2) {
                    tx = 0;
                    ty = 0;
                } else {
                    tx = (this.mLaunchBounds.width() - width) / 2;
                    ty = (this.mLaunchBounds.height() - height) / 2;
                }
                canvas.drawBitmap(bitmap, new Rect(tx, ty, tx + width, ty + height), new Rect(0, 0, getWidth(), getHeight()), (Paint) null);
                picture.endRecording();
                if (picture.getWidth() <= 0 || picture.getHeight() <= 0) {
                    Slog.d(TAG, "picture.getWidth =" + picture.getWidth() + "picture.getHeight()" + picture.getHeight());
                    return null;
                }
                Bitmap bgBitmap = Bitmap.createBitmap(picture);
                return bgBitmap;
            }
            Picture picture2 = new Picture();
            Canvas canvas2 = picture2.beginRecording(getWidth(), getHeight());
            canvas2.drawColor(this.mBackgroundColor);
            float minScale = Math.min(scaleX, scaleY);
            int width2 = (int) (this.mLaunchBounds.width() * minScale);
            int height2 = (int) (this.mLaunchBounds.height() * minScale);
            int tx2 = (getWidth() - width2) / 2;
            int ty2 = (getHeight() - height2) / 2;
            canvas2.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(tx2, ty2, tx2 + width2, ty2 + height2), (Paint) null);
            picture2.endRecording();
            if (picture2.getWidth() <= 0 || picture2.getHeight() <= 0) {
                Slog.d(TAG, "picture.getWidth =" + picture2.getWidth() + "picture.getHeight()" + picture2.getHeight());
                return null;
            }
            Bitmap bgBitmap2 = Bitmap.createBitmap(picture2);
            return bgBitmap2;
        }
        Picture picture3 = new Picture();
        Canvas canvas3 = picture3.beginRecording(bitmap.getWidth(), bitmap.getHeight());
        boolean isDarkMode = isDarkMode(unwrap(getContext()));
        int curColor = Color.parseColor(isDarkMode ? BACKGROUND_COLOR_NIGHT : BACKGROUND_COLOR);
        canvas3.drawColor(curColor);
        canvas3.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
        picture3.endRecording();
        if (picture3.getWidth() <= 0 || picture3.getHeight() <= 0) {
            Slog.d(TAG, "picture.getWidth =" + picture3.getWidth() + "picture.getHeight()" + picture3.getHeight());
            return null;
        }
        Bitmap bgBitmap3 = Bitmap.createBitmap(picture3);
        return bgBitmap3;
    }

    private static boolean isDarkMode(Context context) {
        Context appContext = context != null ? context.getApplicationContext() : null;
        Resources resources = appContext != null ? appContext.getResources() : null;
        Configuration config = resources != null ? resources.getConfiguration() : null;
        int uiMode = config != null ? config.uiMode : 0;
        int mode = uiMode & 48;
        if (mode != 32) {
            return false;
        }
        return true;
    }

    private boolean notMatchBounds(TaskSnapshot taskSnapshot) {
        Point size = taskSnapshot.getTaskSize();
        if (size == null || size.x == 0 || size.y == 0) {
            return true;
        }
        float ratio1 = size.x / size.y;
        float ratio2 = this.mLaunchBounds.width() / this.mLaunchBounds.height();
        return Math.abs(ratio1 - ratio2) >= DELTA;
    }

    private Bitmap getSnapBitMap(boolean useCache) {
        HardwareBuffer buffer;
        try {
            TaskSnapshot taskSnapshot = OplusActivityTaskManager.getService().getEmbeddedTaskSnapshot(this.mIntent, this.mTaskToken, useCache, true);
            if (taskSnapshot == null) {
                return null;
            }
            Bitmap thumbnail = null;
            try {
                buffer = taskSnapshot.getHardwareBuffer();
                try {
                } catch (Throwable th) {
                    if (buffer != null) {
                        try {
                            buffer.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IllegalArgumentException e) {
                if (DEBUG) {
                    Slog.d(TAG, "wrapHardwareBuffer IllegalArgumentException");
                }
            }
            if (notMatchBounds(taskSnapshot)) {
                float bgColor = TransitionAnimation.getBorderLuma(buffer, taskSnapshot.getColorSpace());
                if (DEBUG) {
                    Slog.i(TAG, "getSnapBitMap snapshot color: " + bgColor + " " + Integer.toHexString(System.identityHashCode(this)) + " snapshot size:" + taskSnapshot.getTaskSize());
                }
                if (bgColor >= 0.0f) {
                    this.mSnapshotColor = Color.rgb(bgColor, bgColor, bgColor);
                }
                if (buffer != null) {
                    buffer.close();
                }
                return null;
            }
            if (buffer != null) {
                thumbnail = Bitmap.wrapHardwareBuffer(buffer, taskSnapshot.getColorSpace());
            }
            if (buffer != null) {
                buffer.close();
            }
            return thumbnail;
        } catch (RemoteException e2) {
            if (DEBUG) {
                Slog.d(TAG, "takeTaskSnapshot error");
            }
            return null;
        }
    }

    private void adjustLaunchBounds(Intent intent, Rect launchBounds) {
        if (this.mSuperLocked && intent != null && intent.getComponent() != null && launchBounds.width() < launchBounds.height() && TENCENT_SGAMEACTIVITY.equals(intent.getComponent().getClassName())) {
            this.mLaunchBounds.set(0, 0, launchBounds.height(), launchBounds.width());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class FlexibleOnComputeInternalInsetsListener implements ViewTreeObserver.OnComputeInternalInsetsListener {
        private FlexibleOnComputeInternalInsetsListener() {
        }

        public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo inoutInfo) {
            if (FlexibleTaskView.this.mInterceptInputEvent) {
                return;
            }
            if (inoutInfo.touchableRegion.isEmpty()) {
                inoutInfo.setTouchableInsets(3);
                View root = FlexibleTaskView.this.getRootView();
                root.getLocationInWindow(FlexibleTaskView.this.mTmpLocation);
                FlexibleTaskView.this.mTmpRootRect.set(FlexibleTaskView.this.mTmpLocation[0], FlexibleTaskView.this.mTmpLocation[1], root.getWidth(), root.getHeight());
                inoutInfo.touchableRegion.set(FlexibleTaskView.this.mTmpRootRect);
            }
            FlexibleTaskView.this.getBoundsOnScreen(FlexibleTaskView.this.mTmpRect);
            Rect rootWindowBound = FlexibleTaskView.this.getContext().getResources().getConfiguration().windowConfiguration.getBounds();
            int densityDpi = FlexibleTaskView.this.getContext().getResources().getConfiguration().densityDpi;
            int bias = densityDpi / 160;
            FlexibleTaskView.this.mTmpRect.inset(bias, bias);
            boolean insideScreen = rootWindowBound.contains(FlexibleTaskView.this.mTmpRect);
            if (!insideScreen) {
                return;
            }
            FlexibleTaskView.this.mTmpRect.inset(-bias, -bias);
            inoutInfo.touchableRegion.op(FlexibleTaskView.this.mTmpRect, Region.Op.DIFFERENCE);
            if (FlexibleTaskView.this.mListener != null) {
                FlexibleTaskView.this.mListener.updateTouchRegion(inoutInfo.touchableRegion);
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        boolean result = super.gatherTransparentRegion(region);
        if (region != null && this.mCornerRadius > 0.0f) {
            Rect maxBounds = getContext().getResources().getConfiguration().windowConfiguration.getMaxBounds();
            region.op(maxBounds.left, maxBounds.top, maxBounds.right, maxBounds.bottom, Region.Op.DIFFERENCE);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class TaskFlexibleFrameInfo {
        private Rect mLastReportedFrame;
        private Rect mLastReportedHandleFrame;
        private Rect mLastReportedTaskViewFrame;
        private int mTaskId;

        TaskFlexibleFrameInfo(int taskId, Rect lastReportedFrame, Rect lastReportedHandleFrame, Rect lastReportedTaskViewFrame) {
            this.mTaskId = taskId;
            this.mLastReportedFrame = lastReportedFrame;
            this.mLastReportedHandleFrame = lastReportedHandleFrame;
            this.mLastReportedTaskViewFrame = lastReportedTaskViewFrame;
        }

        public int getTaskId() {
            return this.mTaskId;
        }

        public void setTaskId(int taskId) {
            this.mTaskId = taskId;
        }

        public Rect getLastReportedFrame() {
            return this.mLastReportedFrame;
        }

        public void setLastReportedFrame(Rect lastReportedFrame) {
            this.mLastReportedFrame = lastReportedFrame;
        }

        public Rect getLastReportedHandleFrame() {
            return this.mLastReportedHandleFrame;
        }

        public void setLastReportedHandleFrame(Rect lastReportedHandleFrame) {
            this.mLastReportedHandleFrame = lastReportedHandleFrame;
        }

        public Rect getLastReportedTaskViewFrame() {
            return this.mLastReportedTaskViewFrame;
        }

        public void setLastReportedTaskViewFrame(Rect lastReportedTaskViewFrame) {
            this.mLastReportedTaskViewFrame = lastReportedTaskViewFrame;
        }
    }

    private void setBackgroundColorSafety(final int backgroundColor) {
        if (DEBUG) {
            Slog.i(TAG, "setBackgroundColorSafety backgroundColor: " + backgroundColor + " this:" + Integer.toHexString(System.identityHashCode(this)));
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.mClearBackground);
            if (handler.getLooper().getThread() == Thread.currentThread()) {
                setBackgroundColor(backgroundColor);
                return;
            } else {
                post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        FlexibleTaskView.this.lambda$setBackgroundColorSafety$25(backgroundColor);
                    }
                });
                return;
            }
        }
        post(new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$setBackgroundColorSafety$26(backgroundColor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBackgroundColorSafety$25(int backgroundColor) {
        setBackgroundColor(backgroundColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBackgroundColorSafety$26(int backgroundColor) {
        setBackgroundColor(backgroundColor);
    }

    private void setBackgroundSafety(final Drawable background, long delayMillis) {
        if (DEBUG) {
            Slog.i(TAG, "setBackgroundSafety for " + Integer.toHexString(System.identityHashCode(this)) + "{#" + this.mTaskId + "}, setBackground:" + background + ", lastBackground:" + getBackground() + ", delayMillis:" + delayMillis);
        }
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.mClearBackground);
            if (handler.getLooper().getThread() == Thread.currentThread()) {
                if (getBackground() == null && background == null) {
                    return;
                }
                if (delayMillis == 0) {
                    setBackground(background);
                    return;
                } else {
                    postDelayed(background == null ? this.mClearBackground : new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda28
                        @Override // java.lang.Runnable
                        public final void run() {
                            FlexibleTaskView.this.lambda$setBackgroundSafety$27(background);
                        }
                    }, delayMillis);
                    return;
                }
            }
            postDelayed(background == null ? this.mClearBackground : new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda29
                @Override // java.lang.Runnable
                public final void run() {
                    FlexibleTaskView.this.lambda$setBackgroundSafety$28(background);
                }
            }, delayMillis);
            return;
        }
        postDelayed(background == null ? this.mClearBackground : new Runnable() { // from class: com.oplus.flexiblewindow.FlexibleTaskView$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                FlexibleTaskView.this.lambda$setBackgroundSafety$29(background);
            }
        }, delayMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBackgroundSafety$27(Drawable background) {
        setBackground(background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBackgroundSafety$28(Drawable background) {
        setBackground(background);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setBackgroundSafety$29(Drawable background) {
        setBackground(background);
    }
}
