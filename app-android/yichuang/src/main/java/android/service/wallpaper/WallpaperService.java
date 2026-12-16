package android.service.wallpaper;

import android.animation.AnimationHandler;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SystemApi;
import android.app.IWallpaperManagerExt;
import android.app.Service;
import android.app.WallpaperColors;
import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.content.Intent;
import android.graphics.BLASTBufferQueue;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.HardwareBuffer;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.SettingsStringUtil;
import android.service.timezone.TimeZoneProviderService;
import android.service.wallpaper.IWallpaperEngine;
import android.service.wallpaper.IWallpaperService;
import android.service.wallpaper.WallpaperService;
import android.telephony.DataFailCause;
import android.telephony.SmsManager;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.MergedConfiguration;
import android.util.Slog;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.WindowRelayoutResult;
import android.window.ActivityWindowInfo;
import android.window.ClientWindowFrames;
import android.window.ScreenCapture;
import com.android.internal.os.HandlerCaller;
import com.android.internal.view.BaseIWindow;
import com.android.internal.view.BaseSurfaceHolder;
import com.android.window.flags.Flags;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class WallpaperService extends Service {
    private static final long DEFAULT_UPDATE_SCREENSHOT_DURATION = 60000;
    private static final long DIMMING_ANIMATION_DURATION_MS = 300;
    private static final int DO_ATTACH = 10;
    private static final int DO_DETACH = 20;
    private static final int DO_IN_AMBIENT_MODE = 50;
    private static final int DO_SET_DESIRED_SIZE = 30;
    private static final int DO_SET_DISPLAY_PADDING = 40;
    private static final int MIN_BITMAP_SCREENSHOT_WIDTH = 64;
    static final float MIN_PAGE_ALLOWED_MARGIN = 0.05f;
    private static final int MSG_REFRESH_VISIBILITY = 10011;
    private static final int MSG_REPORT_SHOWN = 10150;
    private static final int MSG_REQUEST_WALLPAPER_COLORS = 10050;
    private static final int MSG_RESIZE_PREVIEW = 10110;
    private static final int MSG_TOUCH_EVENT = 10040;
    private static final int MSG_UPDATE_DIMMING = 10200;
    private static final int MSG_UPDATE_SCREEN_TURNING_ON = 10170;
    private static final int MSG_UPDATE_SURFACE = 10000;
    private static final int MSG_VISIBILITY_CHANGED = 10010;
    private static final int MSG_WALLPAPER_COMMAND = 10025;
    private static final int MSG_WALLPAPER_FLAGS_CHANGED = 10210;
    private static final int MSG_WALLPAPER_OFFSETS = 10020;
    private static final int MSG_WINDOW_MOVED = 10035;
    private static final int MSG_WINDOW_RESIZED = 10030;
    private static final int MSG_ZOOM = 10100;
    private static final int NOTIFY_COLORS_RATE_LIMIT_MS = 1000;
    private static final long PRESERVE_VISIBLE_TIMEOUT_MS = 1000;
    private static final int PROCESS_LOCAL_COLORS_INTERVAL_MS = 2000;
    public static final String SERVICE_INTERFACE = "android.service.wallpaper.WallpaperService";
    public static final String SERVICE_META_DATA = "android.service.wallpaper";
    static final String TAG = "WallpaperService";
    public static final long WEAROS_WALLPAPER_HANDLES_SCALING = 272527315;
    private Handler mBackgroundHandler;
    private HandlerThread mBackgroundThread;
    private boolean mIsWearOs;
    static boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final RectF LOCAL_COLOR_BOUNDS = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    private static final boolean ENABLE_WALLPAPER_DIMMING = SystemProperties.getBoolean("persist.debug.enable_wallpaper_dimming", true);
    private final ArrayMap<IBinder, IWallpaperEngineWrapper> mActiveEngines = new ArrayMap<>();
    public IWallpaperServiceExt mOplusWallpaperServiceExt = (IWallpaperServiceExt) ExtLoader.type(IWallpaperServiceExt.class).base(this).create();
    private IWallpaperManagerExt mWallpaperManagerExt = (IWallpaperManagerExt) ExtLoader.type(IWallpaperManagerExt.class).create();

    public abstract Engine onCreateEngine();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public static final class WallpaperCommand {
        String action;
        Bundle extras;
        boolean sync;
        int x;
        int y;
        int z;

        WallpaperCommand() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public class Engine {
        SurfaceControl mBbqSurfaceControl;
        BLASTBufferQueue mBlastBufferQueue;
        HandlerCaller mCaller;
        private final Supplier<Long> mClockFunction;
        IWallpaperConnection mConnection;
        boolean mCreated;
        int mCurHeight;
        int mCurWidth;
        int mCurWindowFlags;
        int mCurWindowPrivateFlags;
        private float mCustomDimAmount;
        private float mDefaultDimAmount;
        boolean mDestroyed;
        final Rect mDispatchedContentInsets;
        DisplayCutout mDispatchedDisplayCutout;
        final Rect mDispatchedStableInsets;
        private Display mDisplay;
        private Context mDisplayContext;
        private final DisplayManager.DisplayListener mDisplayListener;
        private int mDisplayState;
        boolean mDrawingAllowed;
        private IEngineExt mEngineExt;
        private IEngineWrapper mEngineWrapper;
        boolean mFixedSizeAllowed;
        int mFormat;
        private boolean mFrozenRequested;
        private final Handler mHandler;
        int mHeight;
        IWallpaperEngineWrapper mIWallpaperEngine;
        boolean mInitializing;
        WallpaperInputEventReceiver mInputEventReceiver;
        final InsetsState mInsetsState;
        boolean mIsCreating;
        boolean mIsInAmbientMode;
        private boolean mIsScreenTurningOn;
        private long mLastColorInvalidation;
        private long mLastProcessLocalColorsTimestamp;
        private Bitmap mLastScreenshot;
        private final Point mLastSurfaceSize;
        final WindowManager.LayoutParams mLayout;
        private final ArraySet<RectF> mLocalColorAreas;
        private final ArraySet<RectF> mLocalColorsToAdd;
        final Object mLock;
        final MergedConfiguration mMergedConfiguration;
        private final Runnable mNotifyColorsChanged;
        boolean mOffsetMessageEnqueued;
        boolean mOffsetsChanged;
        MotionEvent mPendingMove;
        boolean mPendingSync;
        private float mPendingXOffset;
        private float mPendingXOffsetStep;
        private float mPendingYOffset;
        private float mPendingYOffsetStep;
        private int mPixelCopyCount;
        boolean mPreserveVisible;
        Rect mPreviewSurfacePosition;
        private float mPreviousWallpaperDimAmount;
        private AtomicBoolean mProcessLocalColorsPending;
        WindowRelayoutResult mRelayoutResult;
        boolean mReportedVisible;
        private boolean mResetWindowPages;
        private Point mScreenshotSize;
        private SurfaceControl mScreenshotSurfaceControl;
        IWindowSession mSession;
        boolean mShouldDimByDefault;
        SurfaceControl mSurfaceControl;
        boolean mSurfaceCreated;
        final BaseSurfaceHolder mSurfaceHolder;
        private final Point mSurfaceSize;
        final Bundle mSyncSeqIdBundle;
        final InsetsSourceControl.Array mTempControls;
        private final Matrix mTmpMatrix;
        private final float[] mTmpValues;
        int mType;
        boolean mVisible;
        private float mWallpaperDimAmount;
        int mWidth;
        final ClientWindowFrames mWinFrames;
        final BaseIWindow mWindow;
        int mWindowFlags;
        private EngineWindowPage[] mWindowPages;
        int mWindowPrivateFlags;
        IBinder mWindowToken;
        float mZoom;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
        public final class WallpaperInputEventReceiver extends InputEventReceiver {
            public WallpaperInputEventReceiver(InputChannel inputChannel, Looper looper) {
                super(inputChannel, looper);
            }

            public void onInputEvent(InputEvent event) {
                boolean handled = false;
                try {
                    if (!(event instanceof MotionEvent)) {
                        Trace.traceBegin(4L, "WallpaperInputEventReceiver");
                    }
                    if ((event instanceof MotionEvent) && (event.getSource() & 2) != 0) {
                        MotionEvent dup = MotionEvent.obtainNoHistory((MotionEvent) event);
                        Engine.this.dispatchPointer(dup);
                        handled = true;
                    }
                } finally {
                    finishInputEvent(event, false);
                    if (!(event instanceof MotionEvent)) {
                        Trace.traceEnd(4L);
                    }
                }
            }
        }

        public Engine(WallpaperService this$0) {
            this(new Supplier() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda6
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Long.valueOf(SystemClock.elapsedRealtime());
                }
            }, Handler.getMain());
            this.mEngineExt.setWallpaperService(this$0);
        }

        public Engine(Supplier<Long> clockFunction, Handler handler) {
            this.mInitializing = true;
            this.mFrozenRequested = false;
            this.mZoom = 0.0f;
            this.mWindowFlags = 16;
            this.mWindowPrivateFlags = 4;
            this.mCurWindowFlags = this.mWindowFlags;
            this.mCurWindowPrivateFlags = this.mWindowPrivateFlags;
            this.mWinFrames = new ClientWindowFrames();
            this.mDispatchedContentInsets = new Rect();
            this.mDispatchedStableInsets = new Rect();
            this.mDispatchedDisplayCutout = DisplayCutout.NO_CUTOUT;
            this.mInsetsState = new InsetsState();
            this.mTempControls = new InsetsSourceControl.Array();
            this.mMergedConfiguration = new MergedConfiguration();
            this.mSyncSeqIdBundle = Flags.windowSessionRelayoutInfo() ? null : new Bundle();
            this.mSurfaceControl = new SurfaceControl();
            this.mRelayoutResult = Flags.windowSessionRelayoutInfo() ? new WindowRelayoutResult(this.mWinFrames, this.mMergedConfiguration, this.mSurfaceControl, this.mInsetsState, this.mTempControls) : null;
            this.mSurfaceSize = new Point();
            this.mLastSurfaceSize = new Point();
            this.mTmpMatrix = new Matrix();
            this.mTmpValues = new float[9];
            this.mLayout = new WindowManager.LayoutParams();
            this.mLock = new Object();
            this.mLocalColorAreas = new ArraySet<>(4);
            this.mLocalColorsToAdd = new ArraySet<>(4);
            this.mProcessLocalColorsPending = new AtomicBoolean(false);
            this.mPixelCopyCount = 0;
            this.mWindowPages = new EngineWindowPage[0];
            this.mNotifyColorsChanged = new Runnable() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    WallpaperService.Engine.this.notifyColorsChanged();
                }
            };
            this.mCustomDimAmount = 0.0f;
            this.mWallpaperDimAmount = 0.0f;
            this.mPreviousWallpaperDimAmount = this.mWallpaperDimAmount;
            this.mDefaultDimAmount = 0.0f;
            this.mScreenshotSize = new Point();
            this.mSurfaceHolder = new BaseSurfaceHolder() { // from class: android.service.wallpaper.WallpaperService.Engine.1
                {
                    this.mRequestedFormat = 2;
                }

                public boolean onAllowLockCanvas() {
                    return Engine.this.mDrawingAllowed;
                }

                public void onRelayoutContainer() {
                    Message msg = Engine.this.mCaller.obtainMessage(10000);
                    Engine.this.mCaller.sendMessage(msg);
                }

                public void onUpdateSurface() {
                    Message msg = Engine.this.mCaller.obtainMessage(10000);
                    Engine.this.mCaller.sendMessage(msg);
                }

                public boolean isCreating() {
                    return Engine.this.mIsCreating;
                }

                public void setFixedSize(int width, int height) {
                    if (!Engine.this.mFixedSizeAllowed && !Engine.this.mIWallpaperEngine.mIsPreview) {
                        throw new UnsupportedOperationException("Wallpapers currently only support sizing from layout");
                    }
                    super.setFixedSize(width, height);
                }

                public void setKeepScreenOn(boolean screenOn) {
                    throw new UnsupportedOperationException("Wallpapers do not support keep screen on");
                }

                private void prepareToDraw() {
                    if (Engine.this.mDisplayState == 3 || Engine.this.mDisplayState == 4) {
                        try {
                            Engine.this.mSession.pokeDrawLock(Engine.this.mWindow);
                        } catch (RemoteException e) {
                        }
                    }
                }

                public Canvas lockCanvas() {
                    prepareToDraw();
                    return super.lockCanvas();
                }

                public Canvas lockCanvas(Rect dirty) {
                    prepareToDraw();
                    return super.lockCanvas(dirty);
                }

                public Canvas lockHardwareCanvas() {
                    prepareToDraw();
                    return super.lockHardwareCanvas();
                }
            };
            this.mWindow = new BaseIWindow() { // from class: android.service.wallpaper.WallpaperService.Engine.2
                public void resized(ClientWindowFrames clientWindowFrames, boolean z, MergedConfiguration mergedConfiguration, InsetsState insetsState, boolean z2, boolean z3, int i, int i2, boolean z4, ActivityWindowInfo activityWindowInfo) {
                    if (Engine.this.mDisplay != null && WallpaperService.this.mOplusWallpaperServiceExt.blockReportResizeForWallpaper(Engine.this.mWinFrames, clientWindowFrames, Engine.this.mMergedConfiguration, mergedConfiguration, Engine.this.mDisplay.getDisplayId(), i, z, z2, Engine.this.mSurfaceControl)) {
                        return;
                    }
                    if (WallpaperService.DEBUG) {
                        Log.d(WallpaperService.TAG, "resized: reportDraw = " + z + ", mergedConfiguration: " + mergedConfiguration);
                    }
                    Message obtainMessageIO = Engine.this.mCaller.obtainMessageIO(10030, z ? 1 : 0, mergedConfiguration);
                    Engine.this.mIWallpaperEngine.mPendingResizeCount.incrementAndGet();
                    Engine.this.mCaller.sendMessage(obtainMessageIO);
                }

                public void moved(int newX, int newY) {
                    Message msg = Engine.this.mCaller.obtainMessageII(10035, newX, newY);
                    Engine.this.mCaller.sendMessage(msg);
                }

                public void dispatchAppVisibility(boolean z) {
                    if (!Engine.this.mIWallpaperEngine.mIsPreview) {
                        WallpaperService.this.mOplusWallpaperServiceExt.onDispatchAppVisibility(z, WallpaperService.DEBUG);
                        Engine.this.mCaller.sendMessage(Engine.this.mCaller.obtainMessageI(10010, z ? 1 : 0));
                    }
                }

                public void dispatchWallpaperOffsets(float x, float y, float xStep, float yStep, float zoom, boolean sync) {
                    synchronized (Engine.this.mLock) {
                        Engine.this.mPendingXOffset = x;
                        Engine.this.mPendingYOffset = y;
                        Engine.this.mPendingXOffsetStep = xStep;
                        Engine.this.mPendingYOffsetStep = yStep;
                        if (sync) {
                            Engine.this.mPendingSync = true;
                        }
                        if (!Engine.this.mOffsetMessageEnqueued) {
                            Engine.this.mOffsetMessageEnqueued = true;
                            Message msg = Engine.this.mCaller.obtainMessage(10020);
                            Engine.this.mCaller.sendMessage(msg);
                        }
                        Message msg2 = Engine.this.mCaller.obtainMessageI(WallpaperService.MSG_ZOOM, Float.floatToIntBits(zoom));
                        Engine.this.mCaller.sendMessage(msg2);
                    }
                }

                public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras, boolean sync) {
                    synchronized (Engine.this.mLock) {
                        if (WallpaperService.DEBUG) {
                            Log.v(WallpaperService.TAG, "Dispatch wallpaper command: " + x + ", " + y);
                        }
                        WallpaperCommand cmd = new WallpaperCommand();
                        cmd.action = action;
                        cmd.x = x;
                        cmd.y = y;
                        cmd.z = z;
                        cmd.extras = extras;
                        cmd.sync = sync;
                        Message msg = Engine.this.mCaller.obtainMessage(10025);
                        msg.obj = cmd;
                        Engine.this.mEngineExt.sendWallpaperCommandMsg(Engine.this.mCaller, msg, cmd);
                    }
                }
            };
            this.mEngineExt = (IEngineExt) ExtLoader.type(IEngineExt.class).base(this).create();
            this.mDisplayListener = new DisplayManager.DisplayListener() { // from class: android.service.wallpaper.WallpaperService.Engine.4
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int displayId) {
                    if (Engine.this.mDisplay.getDisplayId() == displayId) {
                        boolean forceReport = (Flags.noVisibilityEventOnDisplayStateChange() || !WallpaperService.this.mIsWearOs || Engine.this.mDisplay.getState() == 4) ? false : true;
                        Engine.this.reportVisibility(forceReport);
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int displayId) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int displayId) {
                }
            };
            this.mEngineWrapper = new EngineWrapper();
            this.mClockFunction = clockFunction;
            this.mHandler = handler;
        }

        public SurfaceHolder getSurfaceHolder() {
            return this.mSurfaceHolder;
        }

        public int getWallpaperFlags() {
            return this.mIWallpaperEngine.mWhich;
        }

        public int getDesiredMinimumWidth() {
            return this.mIWallpaperEngine.mReqWidth;
        }

        public int getDesiredMinimumHeight() {
            return this.mIWallpaperEngine.mReqHeight;
        }

        public boolean isVisible() {
            return this.mReportedVisible;
        }

        public boolean supportsLocalColorExtraction() {
            return false;
        }

        public boolean isPreview() {
            return this.mIWallpaperEngine.mIsPreview;
        }

        @SystemApi
        public boolean isInAmbientMode() {
            return this.mIsInAmbientMode;
        }

        public boolean shouldZoomOutWallpaper() {
            return WallpaperService.this.mIsWearOs && !CompatChanges.isChangeEnabled(WallpaperService.WEAROS_WALLPAPER_HANDLES_SCALING);
        }

        public boolean shouldWaitForEngineShown() {
            return false;
        }

        public void reportEngineShown(boolean waitForEngineShown) {
            if (this.mIWallpaperEngine.mShownReported || this.mEngineExt.reportEngineShown(this.mIWallpaperEngine, waitForEngineShown)) {
                return;
            }
            Trace.beginSection("WPMS.reportEngineShown-" + waitForEngineShown);
            Log.d(WallpaperService.TAG, "reportEngineShown: shouldWait=" + waitForEngineShown);
            if (!waitForEngineShown) {
                Message message = this.mCaller.obtainMessage(WallpaperService.MSG_REPORT_SHOWN);
                this.mCaller.removeMessages(WallpaperService.MSG_REPORT_SHOWN);
                this.mCaller.sendMessage(message);
            } else if (!this.mCaller.hasMessages(WallpaperService.MSG_REPORT_SHOWN)) {
                Message message2 = this.mCaller.obtainMessage(WallpaperService.MSG_REPORT_SHOWN);
                this.mCaller.sendMessageDelayed(message2, TimeUnit.SECONDS.toMillis(5L));
            }
            Trace.endSection();
        }

        public void setTouchEventsEnabled(boolean enabled) {
            int i;
            if (enabled) {
                i = this.mWindowFlags & (-17);
            } else {
                i = this.mWindowFlags | 16;
            }
            this.mWindowFlags = i;
            if (this.mCreated) {
                updateSurface(false, false, false);
            }
        }

        public void setOffsetNotificationsEnabled(boolean enabled) {
            int i;
            if (enabled) {
                i = this.mWindowPrivateFlags | 4;
            } else {
                i = this.mWindowPrivateFlags & (-5);
            }
            this.mWindowPrivateFlags = i;
            if (this.mCreated) {
                updateSurface(false, false, false);
            }
        }

        public void setShowForAllUsers(boolean show) {
            int i;
            if (show) {
                i = this.mWindowPrivateFlags | 16;
            } else {
                i = this.mWindowPrivateFlags & (-17);
            }
            this.mWindowPrivateFlags = i;
            if (this.mCreated) {
                updateSurface(false, false, false);
            }
        }

        public void setFixedSizeAllowed(boolean allowed) {
            this.mFixedSizeAllowed = allowed;
        }

        public float getZoom() {
            return this.mZoom;
        }

        public void onCreate(SurfaceHolder surfaceHolder) {
        }

        public void onDestroy() {
        }

        public void onVisibilityChanged(boolean visible) {
        }

        public void onApplyWindowInsets(WindowInsets insets) {
        }

        public void onTouchEvent(MotionEvent event) {
        }

        public void onOffsetsChanged(float xOffset, float yOffset, float xOffsetStep, float yOffsetStep, int xPixelOffset, int yPixelOffset) {
        }

        public Bundle onCommand(String action, int x, int y, int z, Bundle extras, boolean resultRequested) {
            this.mEngineExt.onCommand(action, x, y, z, extras, resultRequested);
            return null;
        }

        @SystemApi
        public void onAmbientModeChanged(boolean inAmbientMode, long animationDuration) {
        }

        public void onDimAmountChanged(float dimAmount) {
        }

        public void onDesiredSizeChanged(int desiredWidth, int desiredHeight) {
        }

        public void onSurfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        }

        public void onSurfaceRedrawNeeded(SurfaceHolder holder) {
        }

        public void onSurfaceCreated(SurfaceHolder holder) {
        }

        public void onSurfaceDestroyed(SurfaceHolder holder) {
        }

        public void onWallpaperFlagsChanged(int which) {
        }

        public void onZoomChanged(float zoom) {
        }

        public void notifyColorsChanged() {
            if (this.mDestroyed) {
                Log.i(WallpaperService.TAG, "Ignoring notifyColorsChanged(), Engine has already been destroyed.");
                return;
            }
            long now = this.mClockFunction.get().longValue();
            if (now - this.mLastColorInvalidation < 1000) {
                Log.w(WallpaperService.TAG, "This call has been deferred. You should only call notifyColorsChanged() once every 1.0 seconds.");
                if (!this.mHandler.hasCallbacks(this.mNotifyColorsChanged)) {
                    this.mHandler.postDelayed(this.mNotifyColorsChanged, 1000L);
                    return;
                }
                return;
            }
            this.mLastColorInvalidation = now;
            this.mHandler.removeCallbacks(this.mNotifyColorsChanged);
            try {
                WallpaperColors newColors = onComputeColors();
                if (this.mConnection != null) {
                    this.mConnection.onWallpaperColorsChanged(newColors, this.mDisplay.getDisplayId());
                } else {
                    Log.w(WallpaperService.TAG, "Can't notify system because wallpaper connection was not established.");
                }
                this.mResetWindowPages = true;
                processLocalColors();
            } catch (RemoteException e) {
                Log.w(WallpaperService.TAG, "Can't notify system because wallpaper connection was lost.", e);
            }
        }

        public WallpaperColors onComputeColors() {
            return null;
        }

        public void notifyLocalColorsChanged(List<RectF> regions, List<WallpaperColors> colors) throws RuntimeException {
            for (int i = 0; i < regions.size() && i < colors.size(); i++) {
                WallpaperColors color = colors.get(i);
                RectF area = regions.get(i);
                if (color == null || area == null) {
                    if (WallpaperService.DEBUG) {
                        Log.e(WallpaperService.TAG, "notifyLocalColorsChanged null values. color: " + color + " area " + area);
                    }
                } else {
                    try {
                        this.mConnection.onLocalWallpaperColorsChanged(area, color, this.mDisplayContext.getDisplayId());
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            WallpaperColors primaryColors = this.mIWallpaperEngine.mWallpaperManager.getWallpaperColors(1);
            setPrimaryWallpaperColors(primaryColors);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPrimaryWallpaperColors(WallpaperColors colors) {
            if (colors == null) {
                return;
            }
            int colorHints = colors.getColorHints();
            this.mShouldDimByDefault = (colorHints & 1) == 0 && (colorHints & 2) == 0;
            updateWallpaperDimming(this.mCustomDimAmount);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateWallpaperDimming(float dimAmount) {
            this.mCustomDimAmount = Math.min(1.0f, dimAmount);
            this.mWallpaperDimAmount = !this.mShouldDimByDefault ? this.mCustomDimAmount : Math.max(this.mDefaultDimAmount, this.mCustomDimAmount);
            if (!WallpaperService.ENABLE_WALLPAPER_DIMMING || this.mBbqSurfaceControl == null || !this.mBbqSurfaceControl.isValid() || this.mWallpaperDimAmount == this.mPreviousWallpaperDimAmount) {
                return;
            }
            final SurfaceControl.Transaction surfaceControlTransaction = new SurfaceControl.Transaction();
            if (!isPreview()) {
                Log.v(WallpaperService.TAG, "Setting wallpaper dimming: " + this.mWallpaperDimAmount);
                ValueAnimator animator = ValueAnimator.ofFloat(this.mPreviousWallpaperDimAmount, this.mWallpaperDimAmount);
                animator.setDuration(WallpaperService.DIMMING_ANIMATION_DURATION_MS);
                animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        WallpaperService.Engine.this.lambda$updateWallpaperDimming$0(surfaceControlTransaction, valueAnimator);
                    }
                });
                animator.addListener(new AnimatorListenerAdapter() { // from class: android.service.wallpaper.WallpaperService.Engine.3
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        Engine.this.updateSurface(false, false, true);
                    }
                });
                animator.start();
            } else {
                Log.v(WallpaperService.TAG, "Setting wallpaper dimming: 0");
                surfaceControlTransaction.setAlpha(this.mBbqSurfaceControl, 1.0f).apply();
                updateSurface(false, false, true);
            }
            this.mPreviousWallpaperDimAmount = this.mWallpaperDimAmount;
            this.mLastColorInvalidation = 0L;
            if (Flags.offloadColorExtraction()) {
                onDimAmountChanged(this.mWallpaperDimAmount);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateWallpaperDimming$0(SurfaceControl.Transaction surfaceControlTransaction, ValueAnimator va) {
            float dimValue = ((Float) va.getAnimatedValue()).floatValue();
            if (this.mBbqSurfaceControl != null && this.mBbqSurfaceControl.isValid()) {
                surfaceControlTransaction.setAlpha(this.mBbqSurfaceControl, 1.0f - dimValue).apply();
            }
        }

        public void setCreated(boolean created) {
            this.mCreated = created;
        }

        protected void dump(String prefix, FileDescriptor fd, PrintWriter out, String[] args) {
            int pendingCount;
            out.print(prefix);
            out.print("mInitializing=");
            out.print(this.mInitializing);
            out.print(" mDestroyed=");
            out.println(this.mDestroyed);
            out.print(prefix);
            out.print("mVisible=");
            out.print(this.mVisible);
            out.print(" mReportedVisible=");
            out.println(this.mReportedVisible);
            out.print(" mIsScreenTurningOn=");
            out.println(this.mIsScreenTurningOn);
            out.print(prefix);
            out.print("mDisplay=");
            out.println(this.mDisplay);
            out.print(prefix);
            out.print("mCreated=");
            out.print(this.mCreated);
            out.print(" mSurfaceCreated=");
            out.print(this.mSurfaceCreated);
            out.print(" mIsCreating=");
            out.print(this.mIsCreating);
            out.print(" mDrawingAllowed=");
            out.println(this.mDrawingAllowed);
            out.print(prefix);
            out.print("mWidth=");
            out.print(this.mWidth);
            out.print(" mCurWidth=");
            out.print(this.mCurWidth);
            out.print(" mHeight=");
            out.print(this.mHeight);
            out.print(" mCurHeight=");
            out.println(this.mCurHeight);
            out.print(prefix);
            out.print("mType=");
            out.print(this.mType);
            out.print(" mWindowFlags=");
            out.print(this.mWindowFlags);
            out.print(" mCurWindowFlags=");
            out.println(this.mCurWindowFlags);
            out.print(prefix);
            out.print("mWindowPrivateFlags=");
            out.print(this.mWindowPrivateFlags);
            out.print(" mCurWindowPrivateFlags=");
            out.println(this.mCurWindowPrivateFlags);
            out.print(prefix);
            out.println("mWinFrames=");
            out.println(this.mWinFrames);
            out.print(prefix);
            out.print("mConfiguration=");
            out.println(this.mMergedConfiguration.getMergedConfiguration());
            out.print(prefix);
            out.print("mLayout=");
            out.println(this.mLayout);
            out.print(prefix);
            out.print("mZoom=");
            out.println(this.mZoom);
            out.print(prefix);
            out.print("mPreviewSurfacePosition=");
            out.println(this.mPreviewSurfacePosition);
            if (this.mIWallpaperEngine != null && (pendingCount = this.mIWallpaperEngine.mPendingResizeCount.get()) != 0) {
                out.print(prefix);
                out.print("mPendingResizeCount=");
                out.println(pendingCount);
            }
            if (this.mPreserveVisible) {
                out.print(prefix);
                out.print("mPreserveVisible=true");
            }
            synchronized (this.mLock) {
                out.print(prefix);
                out.print("mPendingXOffset=");
                out.print(this.mPendingXOffset);
                out.print(" mPendingXOffset=");
                out.println(this.mPendingXOffset);
                out.print(prefix);
                out.print("mPendingXOffsetStep=");
                out.print(this.mPendingXOffsetStep);
                out.print(" mPendingXOffsetStep=");
                out.println(this.mPendingXOffsetStep);
                out.print(prefix);
                out.print("mOffsetMessageEnqueued=");
                out.print(this.mOffsetMessageEnqueued);
                out.print(" mPendingSync=");
                out.println(this.mPendingSync);
                if (this.mPendingMove != null) {
                    out.print(prefix);
                    out.print("mPendingMove=");
                    out.println(this.mPendingMove);
                }
            }
        }

        public void setZoom(float zoom) {
            boolean updated = false;
            synchronized (this.mLock) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "mZoom: " + this.mZoom + " updated: " + zoom);
                }
                if (this.mIsInAmbientMode) {
                    this.mZoom = 0.0f;
                }
                if (Float.compare(zoom, this.mZoom) != 0) {
                    this.mZoom = zoom;
                    updated = true;
                }
            }
            if (updated && !this.mDestroyed) {
                onZoomChanged(this.mZoom);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void dispatchPointer(MotionEvent event) {
            if (event.isTouchEvent()) {
                synchronized (this.mLock) {
                    if (event.getAction() == 2) {
                        this.mPendingMove = event;
                    } else {
                        this.mPendingMove = null;
                    }
                }
                Message msg = this.mCaller.obtainMessageO(10040, event);
                this.mCaller.sendMessage(msg);
                return;
            }
            event.recycle();
        }

        /* JADX WARN: Removed duplicated region for block: B:185:0x0ad1  */
        /* JADX WARN: Removed duplicated region for block: B:188:0x0ae4 A[Catch: RemoteException -> 0x0afe, TryCatch #18 {RemoteException -> 0x0afe, blocks: (B:237:0x0a52, B:240:0x0a62, B:256:0x0a5e, B:183:0x0ac8, B:186:0x0ad8, B:188:0x0ae4, B:189:0x0af2, B:190:0x0afd, B:191:0x0ad4), top: B:152:0x071b }] */
        /* JADX WARN: Removed duplicated region for block: B:191:0x0ad4 A[Catch: RemoteException -> 0x0afe, TryCatch #18 {RemoteException -> 0x0afe, blocks: (B:237:0x0a52, B:240:0x0a62, B:256:0x0a5e, B:183:0x0ac8, B:186:0x0ad8, B:188:0x0ae4, B:189:0x0af2, B:190:0x0afd, B:191:0x0ad4), top: B:152:0x071b }] */
        /* JADX WARN: Removed duplicated region for block: B:247:0x0b6a  */
        /* JADX WARN: Removed duplicated region for block: B:249:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void updateSurface(boolean r59, boolean r60, boolean r61) {
            /*
                Method dump skipped, instructions count: 2991
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: android.service.wallpaper.WallpaperService.Engine.updateSurface(boolean, boolean, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void resizePreview(Rect position) {
            if (position != null) {
                this.mSurfaceHolder.setFixedSize(position.width(), position.height());
            }
        }

        private void reposition() {
            if (this.mPreviewSurfacePosition == null) {
                return;
            }
            if (WallpaperService.DEBUG) {
                Log.i(WallpaperService.TAG, "reposition: rect: " + this.mPreviewSurfacePosition);
            }
            this.mTmpMatrix.setTranslate(this.mPreviewSurfacePosition.left, this.mPreviewSurfacePosition.top);
            this.mTmpMatrix.postScale(this.mPreviewSurfacePosition.width() / this.mCurWidth, this.mPreviewSurfacePosition.height() / this.mCurHeight);
            this.mTmpMatrix.getValues(this.mTmpValues);
            SurfaceControl.Transaction t = new SurfaceControl.Transaction();
            t.setPosition(this.mSurfaceControl, this.mPreviewSurfacePosition.left, this.mPreviewSurfacePosition.top);
            t.setMatrix(this.mSurfaceControl, this.mTmpValues[0], this.mTmpValues[3], this.mTmpValues[1], this.mTmpValues[4]);
            t.apply();
        }

        void attach(IWallpaperEngineWrapper wrapper) {
            if (WallpaperService.DEBUG) {
                Log.v(WallpaperService.TAG, "attach: " + this + " wrapper=" + wrapper);
            }
            if (this.mDestroyed) {
                return;
            }
            this.mIWallpaperEngine = wrapper;
            this.mCaller = wrapper.mCaller;
            this.mConnection = wrapper.mConnection;
            this.mWindowToken = wrapper.mWindowToken;
            this.mSurfaceHolder.setSizeFromLayout();
            this.mInitializing = true;
            this.mSession = WindowManagerGlobal.getWindowSession();
            this.mWindow.setSession(this.mSession);
            this.mLayout.packageName = WallpaperService.this.getPackageName();
            this.mIWallpaperEngine.mDisplayManager.registerDisplayListener(this.mDisplayListener, this.mCaller.getHandler());
            this.mDisplay = this.mIWallpaperEngine.mDisplay;
            this.mDisplayContext = WallpaperService.this.createDisplayContext(this.mDisplay).createWindowContext(DataFailCause.MIP_FA_MISSING_NAI, null);
            this.mDisplayState = this.mDisplay.getCommittedState();
            this.mMergedConfiguration.setOverrideConfiguration(this.mDisplayContext.getResources().getConfiguration());
            Log.v(WallpaperService.TAG, "onCreate(): " + this);
            Trace.beginSection("WPMS.Engine.onCreate");
            onCreate(this.mSurfaceHolder);
            Trace.endSection();
            this.mIWallpaperEngine.mWallpaperServiceHelper.registerSetingsContentObserver(this.mDisplayContext);
            this.mInitializing = false;
            this.mReportedVisible = false;
            Trace.beginSection("WPMS.Engine.updateSurface");
            updateSurface(false, false, false);
            Trace.endSection();
        }

        public Context getDisplayContext() {
            return this.mDisplayContext;
        }

        public void doAmbientModeChanged(boolean inAmbientMode, long animationDuration) {
            if (!this.mDestroyed) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "onAmbientModeChanged(" + inAmbientMode + ", " + animationDuration + "): " + this);
                }
                this.mIsInAmbientMode = inAmbientMode;
                if (this.mCreated) {
                    onAmbientModeChanged(inAmbientMode, animationDuration);
                }
            }
        }

        void doDesiredSizeChanged(int desiredWidth, int desiredHeight) {
            if (!this.mDestroyed) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "onDesiredSizeChanged(" + desiredWidth + SmsManager.REGEX_PREFIX_DELIMITER + desiredHeight + "): " + this);
                }
                this.mIWallpaperEngine.mReqWidth = desiredWidth;
                this.mIWallpaperEngine.mReqHeight = desiredHeight;
                onDesiredSizeChanged(desiredWidth, desiredHeight);
                doOffsetsChanged(true);
            }
        }

        void doDisplayPaddingChanged(Rect padding) {
            if (!this.mDestroyed) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "onDisplayPaddingChanged(" + padding + "): " + this);
                }
                if (!this.mIWallpaperEngine.mDisplayPadding.equals(padding)) {
                    this.mIWallpaperEngine.mDisplayPadding.set(padding);
                    updateSurface(true, false, false);
                }
            }
        }

        void onScreenTurningOnChanged(boolean isScreenTurningOn) {
            if (!this.mDestroyed) {
                this.mIsScreenTurningOn = isScreenTurningOn;
                reportVisibility(false);
            }
        }

        void doVisibilityChanged(boolean visible) {
            if (!this.mDestroyed) {
                this.mVisible = visible;
                reportVisibility(false);
                if (this.mReportedVisible) {
                    processLocalColors();
                    return;
                }
                return;
            }
            AnimationHandler.requestAnimatorsEnabled(visible, this);
        }

        void reportVisibility(boolean forceReport) {
            boolean supportsAmbientMode;
            if (this.mScreenshotSurfaceControl != null && this.mVisible) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "Frozen so don't report visibility change");
                    return;
                }
                return;
            }
            if (!this.mDestroyed) {
                this.mDisplayState = this.mDisplay == null ? 0 : this.mDisplay.getCommittedState();
                boolean visible = true;
                boolean displayFullyOn = Display.isOnState(this.mDisplayState) && !this.mIsScreenTurningOn;
                if (this.mIWallpaperEngine.mInfo == null) {
                    supportsAmbientMode = false;
                } else {
                    supportsAmbientMode = this.mIWallpaperEngine.mInfo.supportsAmbientMode();
                }
                if (WallpaperService.this.mOplusWallpaperServiceExt.isSecondaryDisplay(this.mDisplay)) {
                    displayFullyOn = this.mDisplayState != 1;
                }
                if ((!this.mVisible || (!displayFullyOn && !supportsAmbientMode)) && !this.mPreserveVisible) {
                    visible = false;
                }
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "reportVisibility mReportedVisible=" + this.mReportedVisible + " mVisible=" + this.mVisible + " mDisplayState=" + this.mDisplayState);
                }
                if (this.mReportedVisible != visible || forceReport) {
                    this.mReportedVisible = visible;
                    if (WallpaperService.DEBUG) {
                        Log.v(WallpaperService.TAG, "onVisibilityChanged(" + visible + "): " + this + " forceReport=" + forceReport);
                    }
                    if (visible) {
                        doOffsetsChanged(false);
                        updateSurface(false, false, false);
                    }
                    onVisibilityChanged(visible);
                    if (this.mReportedVisible && this.mFrozenRequested) {
                        if (WallpaperService.DEBUG) {
                            Log.v(WallpaperService.TAG, "Freezing wallpaper after visibility update");
                        }
                        freeze();
                    }
                    AnimationHandler.requestAnimatorsEnabled(visible, this);
                }
            }
        }

        void doOffsetsChanged(boolean always) {
            float xOffset;
            float yOffset;
            float xOffsetStep;
            float yOffsetStep;
            boolean sync;
            int i;
            int xPixels;
            if (this.mDestroyed) {
                return;
            }
            if (!always && !this.mOffsetsChanged) {
                return;
            }
            synchronized (this.mLock) {
                xOffset = this.mPendingXOffset;
                yOffset = this.mPendingYOffset;
                xOffsetStep = this.mPendingXOffsetStep;
                yOffsetStep = this.mPendingYOffsetStep;
                sync = this.mPendingSync;
                i = 0;
                this.mPendingSync = false;
                this.mOffsetMessageEnqueued = false;
            }
            if (this.mSurfaceCreated) {
                if (this.mReportedVisible) {
                    if (WallpaperService.DEBUG) {
                        Log.v(WallpaperService.TAG, "Offsets change in " + this + ": " + xOffset + SmsManager.REGEX_PREFIX_DELIMITER + yOffset);
                    }
                    int availw = this.mIWallpaperEngine.mReqWidth - this.mCurWidth;
                    if (availw <= 0) {
                        xPixels = 0;
                    } else {
                        xPixels = -((int) ((availw * xOffset) + 0.5f));
                    }
                    int availh = this.mIWallpaperEngine.mReqHeight - this.mCurHeight;
                    if (availh > 0) {
                        i = -((int) ((availh * yOffset) + 0.5f));
                    }
                    int yPixels = i;
                    onOffsetsChanged(xOffset, yOffset, xOffsetStep, yOffsetStep, xPixels, yPixels);
                } else {
                    this.mOffsetsChanged = true;
                }
            }
            if (sync) {
                try {
                    if (WallpaperService.DEBUG) {
                        Log.v(WallpaperService.TAG, "Reporting offsets change complete");
                    }
                    this.mSession.wallpaperOffsetsComplete(this.mWindow.asBinder());
                } catch (RemoteException e) {
                }
            }
            processLocalColors();
        }

        private void processLocalColors() {
            if (this.mProcessLocalColorsPending.compareAndSet(false, true)) {
                final long now = this.mClockFunction.get().longValue();
                long timeSinceLastColorProcess = now - this.mLastProcessLocalColorsTimestamp;
                final long timeToWait = Math.max(0L, 2000 - timeSinceLastColorProcess);
                this.mHandler.postDelayed(new Runnable() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        WallpaperService.Engine.this.lambda$processLocalColors$1(now, timeToWait);
                    }
                }, timeToWait);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$processLocalColors$1(long now, long timeToWait) {
            this.mLastProcessLocalColorsTimestamp = now + timeToWait;
            this.mProcessLocalColorsPending.set(false);
            processLocalColorsInternal();
        }

        private void processLocalColorsInternal() {
            float xOffsetStep;
            float xOffset;
            int xCurrentPage;
            int xPages;
            int xPage;
            if (supportsLocalColorExtraction()) {
                return;
            }
            synchronized (this.mLock) {
                float xOffset2 = this.mPendingXOffset;
                float xOffsetStep2 = this.mPendingXOffsetStep;
                float wallpaperDimAmount = this.mWallpaperDimAmount;
                if (WallpaperService.DEBUG) {
                    Log.d(WallpaperService.TAG, "processLocalColors " + xOffset2 + " of step " + xOffsetStep2);
                }
                if (xOffset2 % xOffsetStep2 <= WallpaperService.MIN_PAGE_ALLOWED_MARGIN && this.mSurfaceHolder.getSurface().isValid()) {
                    if (!validStep(xOffsetStep2)) {
                        if (WallpaperService.DEBUG) {
                            Log.w(WallpaperService.TAG, "invalid offset step " + xOffsetStep2);
                        }
                        xOffset = 0.0f;
                        xOffsetStep = 1.0f;
                        xCurrentPage = 0;
                        xPages = 1;
                    } else {
                        int xPages2 = Math.round(1.0f / xOffsetStep2) + 1;
                        xOffsetStep = 1.0f / xPages2;
                        float shrink = (xPages2 - 1) / xPages2;
                        xOffset = xOffset2 * shrink;
                        xCurrentPage = Math.round(xOffset / xOffsetStep);
                        xPages = xPages2;
                    }
                    if (WallpaperService.DEBUG) {
                        Log.d(WallpaperService.TAG, "xPages " + xPages + " xPage " + xCurrentPage);
                        Log.d(WallpaperService.TAG, "xOffsetStep " + xOffsetStep + " xOffset " + xOffset);
                    }
                    float finalXOffsetStep = xOffsetStep;
                    float finalXOffset = xOffset;
                    resetWindowPages();
                    int xPage2 = xCurrentPage;
                    if (this.mWindowPages.length == 0 || this.mWindowPages.length != xPages) {
                        this.mWindowPages = new EngineWindowPage[xPages];
                        initWindowPages(this.mWindowPages, finalXOffsetStep);
                    }
                    if (this.mLocalColorsToAdd.size() != 0) {
                        Iterator<RectF> it = this.mLocalColorsToAdd.iterator();
                        while (it.hasNext()) {
                            RectF colorArea = it.next();
                            if (WallpaperService.this.isValid(colorArea)) {
                                this.mLocalColorAreas.add(colorArea);
                                int colorPage = getRectFPage(colorArea, finalXOffsetStep);
                                EngineWindowPage currentPage = this.mWindowPages[colorPage];
                                currentPage.setLastUpdateTime(0L);
                                currentPage.removeColor(colorArea);
                            }
                        }
                        this.mLocalColorsToAdd.clear();
                    }
                    if (xPage2 < this.mWindowPages.length) {
                        xPage = xPage2;
                    } else {
                        if (WallpaperService.DEBUG) {
                            Log.e(WallpaperService.TAG, "error xPage >= mWindowPages.length page: " + xPage2);
                            Log.e(WallpaperService.TAG, "error on page " + xPage2 + " out of " + xPages);
                            Log.e(WallpaperService.TAG, "error on xOffsetStep " + finalXOffsetStep + " xOffset " + finalXOffset);
                        }
                        xPage = this.mWindowPages.length - 1;
                    }
                    EngineWindowPage current = this.mWindowPages[xPage];
                    Set<RectF> areas = new HashSet<>(current.getAreas());
                    updatePage(current, areas, xPage, xPages, wallpaperDimAmount);
                }
            }
        }

        private void initWindowPages(EngineWindowPage[] windowPages, float step) {
            for (int i = 0; i < windowPages.length; i++) {
                windowPages[i] = new EngineWindowPage();
            }
            this.mLocalColorAreas.addAll((ArraySet<? extends RectF>) this.mLocalColorsToAdd);
            this.mLocalColorsToAdd.clear();
            Iterator<RectF> it = this.mLocalColorAreas.iterator();
            while (it.hasNext()) {
                RectF area = it.next();
                if (!WallpaperService.this.isValid(area)) {
                    this.mLocalColorAreas.remove(area);
                } else {
                    int pageNum = getRectFPage(area, step);
                    windowPages[pageNum].addArea(area);
                }
            }
        }

        void updatePage(final EngineWindowPage currentPage, final Set<RectF> areas, final int pageIndx, final int numPages, final float wallpaperDimAmount) {
            int i;
            String str;
            int height;
            int width;
            String str2;
            final long current = SystemClock.elapsedRealtime() - 60000;
            long lapsed = current - currentPage.getLastUpdateTime();
            if (lapsed < 60000) {
                return;
            }
            Surface surface = this.mSurfaceHolder.getSurface();
            if (surface.isValid()) {
                boolean widthIsLarger = this.mSurfaceSize.x > this.mSurfaceSize.y;
                if (widthIsLarger) {
                    i = this.mSurfaceSize.x;
                } else {
                    i = this.mSurfaceSize.y;
                }
                int smaller = i;
                float ratio = 64.0f / smaller;
                int width2 = (int) (this.mSurfaceSize.x * ratio);
                int height2 = (int) (this.mSurfaceSize.y * ratio);
                if (width2 <= 0) {
                    str = WallpaperService.TAG;
                    height = height2;
                    width = width2;
                } else if (height2 <= 0) {
                    str = WallpaperService.TAG;
                    height = height2;
                    width = width2;
                } else {
                    final int pixelCopyCount = this.mPixelCopyCount;
                    this.mPixelCopyCount = pixelCopyCount + 1;
                    Trace.beginAsyncSection("WallpaperService#pixelCopy", pixelCopyCount);
                    final Bitmap screenShot = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                    try {
                        str2 = WallpaperService.TAG;
                    } catch (IllegalArgumentException e) {
                        str2 = WallpaperService.TAG;
                    }
                    try {
                        PixelCopy.request(surface, screenShot, new PixelCopy.OnPixelCopyFinishedListener() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda1
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i2) {
                                WallpaperService.Engine.this.lambda$updatePage$2(pixelCopyCount, currentPage, areas, pageIndx, numPages, wallpaperDimAmount, screenShot, current, i2);
                            }
                        }, WallpaperService.this.mBackgroundHandler);
                        return;
                    } catch (IllegalArgumentException e2) {
                        Log.w(str2, "Cancelling processLocalColors: exception caught during PixelCopy");
                        return;
                    }
                }
                Log.e(str, "wrong width and height values of bitmap " + width + " " + height);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updatePage$2(int pixelCopyCount, EngineWindowPage currentPage, Set areas, int pageIndx, int numPages, float wallpaperDimAmount, Bitmap finalScreenShot, long current, int res) {
            Trace.endAsyncSection("WallpaperService#pixelCopy", pixelCopyCount);
            if (WallpaperService.DEBUG) {
                Log.d(WallpaperService.TAG, "result of pixel copy is: " + (res == 0 ? TimeZoneProviderService.TEST_COMMAND_RESULT_SUCCESS_KEY : "FAILURE"));
            }
            if (res != 0) {
                Bitmap lastBitmap = currentPage.getBitmap();
                currentPage.setBitmap(this.mLastScreenshot);
                Bitmap lastScreenshot = this.mLastScreenshot;
                if (lastScreenshot != null && !Objects.equals(lastBitmap, lastScreenshot)) {
                    updatePageColors(currentPage, areas, pageIndx, numPages, wallpaperDimAmount);
                }
                return;
            }
            this.mLastScreenshot = finalScreenShot;
            currentPage.setBitmap(finalScreenShot);
            currentPage.setLastUpdateTime(current);
            updatePageColors(currentPage, areas, pageIndx, numPages, wallpaperDimAmount);
        }

        private void updatePageColors(EngineWindowPage page, Set<RectF> areas, int pageIndx, int numPages, float wallpaperDimAmount) {
            if (page.getBitmap() == null) {
                return;
            }
            if (!WallpaperService.this.mBackgroundHandler.getLooper().isCurrentThread()) {
                throw new IllegalStateException("ProcessLocalColors should be called from the background thread");
            }
            Trace.beginSection("WallpaperService#updatePageColors");
            if (WallpaperService.DEBUG) {
                Log.d(WallpaperService.TAG, "updatePageColorsLocked for page " + pageIndx + " with areas " + page.getAreas().size() + " and bitmap size of " + page.getBitmap().getWidth() + " x " + page.getBitmap().getHeight());
            }
            Iterator<RectF> it = areas.iterator();
            while (it.hasNext()) {
                final RectF area = it.next();
                if (area != null) {
                    RectF subArea = generateSubRect(area, pageIndx, numPages);
                    Bitmap b = page.getBitmap();
                    int x = Math.round(b.getWidth() * subArea.left);
                    int y = Math.round(b.getHeight() * subArea.top);
                    int width = Math.round(b.getWidth() * subArea.width());
                    int height = Math.round(b.getHeight() * subArea.height());
                    try {
                        Bitmap target = Bitmap.createBitmap(b, x, y, width, height);
                        final WallpaperColors color = WallpaperColors.fromBitmap(target, wallpaperDimAmount);
                        target.recycle();
                        WallpaperColors currentColor = page.getColors(area);
                        Iterator<RectF> it2 = it;
                        if (WallpaperService.DEBUG) {
                            Log.d(WallpaperService.TAG, "getting local bitmap area x " + x + " y " + y + " width " + width + " height " + height + " for sub area " + subArea + " and with page " + pageIndx + " of " + numPages);
                        }
                        if (currentColor == null || !color.equals(currentColor)) {
                            page.addWallpaperColors(area, color);
                            if (WallpaperService.DEBUG) {
                                Log.d(WallpaperService.TAG, "onLocalWallpaperColorsChanged local color callback for area" + area + " for page " + pageIndx + " of " + numPages);
                            }
                            this.mHandler.post(new Runnable() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WallpaperService.Engine.this.lambda$updatePageColors$3(area, color);
                                }
                            });
                        }
                        it = it2;
                    } catch (Exception e) {
                        Log.e(WallpaperService.TAG, "Error creating page local color bitmap", e);
                        it = it;
                    }
                }
            }
            Trace.endSection();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updatePageColors$3(RectF area, WallpaperColors color) {
            try {
                this.mConnection.onLocalWallpaperColorsChanged(area, color, this.mDisplayContext.getDisplayId());
            } catch (RemoteException e) {
                Log.e(WallpaperService.TAG, "Error calling Connection.onLocalWallpaperColorsChanged", e);
            }
        }

        private RectF generateSubRect(RectF in, int pageInx, int numPages) {
            float minLeft = pageInx / numPages;
            float maxRight = (pageInx + 1) / numPages;
            float left = in.left;
            float right = in.right;
            if (left < minLeft) {
                left = minLeft;
            }
            if (right > maxRight) {
                right = maxRight;
            }
            float left2 = (numPages * left) % 1.0f;
            float right2 = (numPages * right) % 1.0f;
            if (right2 == 0.0f) {
                right2 = 1.0f;
            }
            return new RectF(left2, in.top, right2, in.bottom);
        }

        private void resetWindowPages() {
            if (!supportsLocalColorExtraction() && this.mResetWindowPages) {
                this.mResetWindowPages = false;
                for (int i = 0; i < this.mWindowPages.length; i++) {
                    this.mWindowPages[i].setLastUpdateTime(0L);
                }
            }
        }

        private int getRectFPage(RectF area, float step) {
            if (!WallpaperService.this.isValid(area) || !validStep(step)) {
                return 0;
            }
            int pages = Math.round(1.0f / step);
            int page = Math.round(area.centerX() * pages);
            return page == pages ? pages - 1 : page == this.mWindowPages.length ? this.mWindowPages.length - 1 : page;
        }

        public void addLocalColorsAreas(final List<RectF> regions) {
            if (supportsLocalColorExtraction()) {
                return;
            }
            if (WallpaperService.DEBUG) {
                Log.d(WallpaperService.TAG, "addLocalColorsAreas adding local color areas " + regions);
            }
            WallpaperService.this.mBackgroundHandler.post(new Runnable() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    WallpaperService.Engine.this.lambda$addLocalColorsAreas$4(regions);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addLocalColorsAreas$4(List regions) {
            synchronized (this.mLock) {
                this.mLocalColorsToAdd.addAll(regions);
            }
            processLocalColors();
        }

        public void removeLocalColorsAreas(final List<RectF> regions) {
            if (supportsLocalColorExtraction()) {
                return;
            }
            WallpaperService.this.mBackgroundHandler.post(new Runnable() { // from class: android.service.wallpaper.WallpaperService$Engine$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WallpaperService.Engine.this.lambda$removeLocalColorsAreas$5(regions);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removeLocalColorsAreas$5(List regions) {
            synchronized (this.mLock) {
                float step = this.mPendingXOffsetStep;
                this.mLocalColorsToAdd.removeAll(regions);
                this.mLocalColorAreas.removeAll(regions);
                if (validStep(step)) {
                    for (int i = 0; i < this.mWindowPages.length; i++) {
                        for (int j = 0; j < regions.size(); j++) {
                            this.mWindowPages[i].removeArea((RectF) regions.get(j));
                        }
                    }
                }
            }
        }

        private Rect fixRect(Bitmap b, Rect r) {
            int i;
            int width;
            if (r.left >= r.right || r.left >= b.getWidth() || r.left > 0) {
                i = 0;
            } else {
                i = r.left;
            }
            r.left = i;
            if (r.left >= r.right || r.right > b.getWidth()) {
                width = b.getWidth();
            } else {
                width = r.right;
            }
            r.right = width;
            return r;
        }

        private boolean validStep(float step) {
            return !Float.isNaN(step) && step > 0.0f && step <= 1.0f;
        }

        void doCommand(WallpaperCommand cmd) {
            Bundle result;
            if (!this.mDestroyed) {
                if ("android.wallpaper.freeze".equals(cmd.action) || "android.wallpaper.unfreeze".equals(cmd.action)) {
                    updateFrozenState(!"android.wallpaper.unfreeze".equals(cmd.action));
                } else if ("android.wallpaper.displayswitch".equals(cmd.action)) {
                    handleDisplaySwitch(cmd.z == 1);
                    return;
                }
                result = onCommand(cmd.action, cmd.x, cmd.y, cmd.z, cmd.extras, cmd.sync);
            } else {
                result = null;
            }
            if (cmd.sync) {
                try {
                    if (WallpaperService.DEBUG) {
                        Log.v(WallpaperService.TAG, "Reporting command complete");
                    }
                    this.mSession.wallpaperCommandComplete(this.mWindow.asBinder(), result);
                } catch (RemoteException e) {
                }
            }
        }

        private void handleDisplaySwitch(boolean startToSwitch) {
            if (startToSwitch && this.mReportedVisible) {
                this.mPreserveVisible = true;
                this.mCaller.removeMessages(10011);
                this.mCaller.sendMessageDelayed(this.mCaller.obtainMessage(10011), 1000L);
            } else if (!startToSwitch && this.mPreserveVisible) {
                this.mPreserveVisible = false;
                this.mCaller.removeMessages(10011);
                reportVisibility(false);
            }
        }

        private void updateFrozenState(boolean frozenRequested) {
            if (this.mIWallpaperEngine.mInfo == null && frozenRequested) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "Ignoring the freeze command for static wallpapers");
                    return;
                }
                return;
            }
            this.mFrozenRequested = frozenRequested;
            boolean isFrozen = this.mScreenshotSurfaceControl != null;
            if (this.mFrozenRequested == isFrozen) {
                return;
            }
            if (this.mFrozenRequested) {
                freeze();
            } else {
                unfreeze();
            }
        }

        private void freeze() {
            if (!this.mReportedVisible || this.mDestroyed || !showScreenshotOfWallpaper()) {
                return;
            }
            doVisibilityChanged(false);
            this.mVisible = true;
        }

        private void unfreeze() {
            cleanUpScreenshotSurfaceControl();
            if (this.mVisible) {
                doVisibilityChanged(true);
            }
        }

        private void cleanUpScreenshotSurfaceControl() {
            if (this.mScreenshotSurfaceControl != null) {
                new SurfaceControl.Transaction().remove(this.mScreenshotSurfaceControl).show(this.mBbqSurfaceControl).apply();
                this.mScreenshotSurfaceControl = null;
            }
        }

        void scaleAndCropScreenshot() {
            if (this.mScreenshotSurfaceControl == null) {
                return;
            }
            if (this.mScreenshotSize.x <= 0 || this.mScreenshotSize.y <= 0) {
                Log.w(WallpaperService.TAG, "Unexpected screenshot size: " + this.mScreenshotSize);
                return;
            }
            float scaleFactor = Math.max(1.0f, Math.max(this.mSurfaceSize.x / this.mScreenshotSize.x, this.mSurfaceSize.y / this.mScreenshotSize.y));
            int diffX = ((int) (this.mScreenshotSize.x * scaleFactor)) - this.mSurfaceSize.x;
            int diffY = ((int) (this.mScreenshotSize.y * scaleFactor)) - this.mSurfaceSize.y;
            if (WallpaperService.DEBUG) {
                Log.v(WallpaperService.TAG, "Adjusting screenshot: scaleFactor=" + scaleFactor + " diffX=" + diffX + " diffY=" + diffY + " mSurfaceSize=" + this.mSurfaceSize + " mScreenshotSize=" + this.mScreenshotSize);
            }
            new SurfaceControl.Transaction().setMatrix(this.mScreenshotSurfaceControl, scaleFactor, 0.0f, 0.0f, scaleFactor).setWindowCrop(this.mScreenshotSurfaceControl, new Rect(diffX / 2, diffY / 2, (diffX / 2) + this.mScreenshotSize.x, (diffY / 2) + this.mScreenshotSize.y)).setPosition(this.mScreenshotSurfaceControl, (-diffX) / 2, (-diffY) / 2).apply();
        }

        private boolean showScreenshotOfWallpaper() {
            if (this.mDestroyed || this.mSurfaceControl == null || !this.mSurfaceControl.isValid()) {
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "Failed to screenshot wallpaper: surface isn't valid");
                }
                return false;
            }
            Rect bounds = new Rect(0, 0, this.mSurfaceSize.x, this.mSurfaceSize.y);
            if (bounds.isEmpty()) {
                Log.w(WallpaperService.TAG, "Failed to screenshot wallpaper: surface bounds are empty");
                return false;
            }
            if (this.mScreenshotSurfaceControl != null) {
                Log.e(WallpaperService.TAG, "Screenshot is unexpectedly not null");
                cleanUpScreenshotSurfaceControl();
            }
            ScreenCapture.ScreenshotHardwareBuffer screenshotBuffer = ScreenCapture.captureLayers(new ScreenCapture.LayerCaptureArgs.Builder(this.mSurfaceControl).setUid(Process.myUid()).setChildrenOnly(false).setSourceCrop(bounds).build());
            if (screenshotBuffer == null) {
                Log.w(WallpaperService.TAG, "Failed to screenshot wallpaper: screenshotBuffer is null");
                return false;
            }
            HardwareBuffer hardwareBuffer = screenshotBuffer.getHardwareBuffer();
            SurfaceControl.Transaction t = new SurfaceControl.Transaction();
            this.mScreenshotSurfaceControl = new SurfaceControl.Builder().setName("Wallpaper snapshot for engine " + this).setFormat(hardwareBuffer.getFormat()).setParent(this.mSurfaceControl).setSecure(screenshotBuffer.containsSecureLayers()).setCallsite("WallpaperService.Engine.showScreenshotOfWallpaper").setBLASTLayer().build();
            this.mScreenshotSize.set(this.mSurfaceSize.x, this.mSurfaceSize.y);
            t.setBuffer(this.mScreenshotSurfaceControl, hardwareBuffer);
            t.setColorSpace(this.mScreenshotSurfaceControl, screenshotBuffer.getColorSpace());
            t.setLayer(this.mScreenshotSurfaceControl, Integer.MAX_VALUE);
            t.show(this.mScreenshotSurfaceControl);
            t.hide(this.mBbqSurfaceControl);
            t.apply();
            return true;
        }

        void reportSurfaceDestroyed() {
            if (this.mSurfaceCreated) {
                this.mSurfaceCreated = false;
                this.mSurfaceHolder.ungetCallbacks();
                SurfaceHolder.Callback[] callbacks = this.mSurfaceHolder.getCallbacks();
                if (callbacks != null) {
                    for (SurfaceHolder.Callback c : callbacks) {
                        c.surfaceDestroyed(this.mSurfaceHolder);
                    }
                }
                Log.v(WallpaperService.TAG, "onSurfaceDestroyed(" + this.mSurfaceHolder + "): " + this);
                onSurfaceDestroyed(this.mSurfaceHolder);
            }
        }

        public void detach() {
            if (this.mDestroyed) {
                return;
            }
            AnimationHandler.removeRequestor(this);
            this.mDestroyed = true;
            if (this.mIWallpaperEngine != null && this.mIWallpaperEngine.mDisplayManager != null) {
                this.mIWallpaperEngine.mDisplayManager.unregisterDisplayListener(this.mDisplayListener);
            }
            if (this.mVisible) {
                this.mVisible = false;
                if (WallpaperService.DEBUG) {
                    Log.v(WallpaperService.TAG, "onVisibilityChanged(false): " + this);
                }
                onVisibilityChanged(false);
            }
            reportSurfaceDestroyed();
            if (WallpaperService.DEBUG) {
                Log.v(WallpaperService.TAG, "onDestroy(): " + this);
            }
            onDestroy();
            if (this.mIWallpaperEngine != null && this.mIWallpaperEngine.mWallpaperServiceHelper != null) {
                this.mIWallpaperEngine.mWallpaperServiceHelper.unregisterSettingsContentObserver(this.mDisplayContext);
            }
            if (this.mCreated) {
                try {
                    Log.v(WallpaperService.TAG, "Removing window and destroying surface " + this.mSurfaceHolder.getSurface() + " of: " + this);
                    if (this.mInputEventReceiver != null) {
                        this.mInputEventReceiver.dispose();
                        this.mInputEventReceiver = null;
                    }
                    this.mSession.remove(this.mWindow.asBinder());
                } catch (RemoteException e) {
                }
                this.mSurfaceHolder.mSurface.release();
                if (this.mBlastBufferQueue != null) {
                    this.mBlastBufferQueue.destroy();
                    this.mBlastBufferQueue = null;
                }
                if (this.mBbqSurfaceControl != null) {
                    new SurfaceControl.Transaction().remove(this.mBbqSurfaceControl).apply();
                    this.mBbqSurfaceControl = null;
                }
                this.mCreated = false;
            }
            if (this.mSurfaceControl != null) {
                this.mSurfaceControl.release();
                this.mSurfaceControl = null;
                this.mRelayoutResult = null;
            }
        }

        private Surface getOrCreateBLASTSurface(int width, int height, int format) {
            if (WallpaperService.DEBUG) {
                Log.d(WallpaperService.TAG, "getOrCreateBLASTSurface: width = " + width + ", height = " + height + ", mBlastBufferQueue = " + this.mBlastBufferQueue);
            }
            if (this.mBlastBufferQueue == null) {
                this.mBlastBufferQueue = new BLASTBufferQueue("Wallpaper", this.mBbqSurfaceControl, width, height, format);
                Surface ret = this.mBlastBufferQueue.createSurface();
                return ret;
            }
            this.mBlastBufferQueue.update(this.mBbqSurfaceControl, width, height, format);
            return null;
        }

        public IEngineWrapper getWrapper() {
            return this.mEngineWrapper;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
        public class EngineWrapper implements IEngineWrapper {
            public EngineWrapper() {
            }

            @Override // android.service.wallpaper.IEngineWrapper
            public SurfaceControl getBBQSurfaceControl() {
                return Engine.this.mBbqSurfaceControl;
            }
        }
    }

    public Looper onProvideEngineLooper() {
        return super.getMainLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValid(RectF area) {
        return area != null && area.bottom > area.top && area.left < area.right && LOCAL_COLOR_BOUNDS.contains(area);
    }

    private boolean inRectFRange(float number) {
        return number >= 0.0f && number <= 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public class IWallpaperEngineWrapper extends IWallpaperEngine.Stub implements HandlerCaller.Callback {
        private final HandlerCaller mCaller;
        final IWallpaperConnection mConnection;
        final Display mDisplay;
        final int mDisplayId;
        final DisplayManager mDisplayManager;
        Engine mEngine;
        final WallpaperInfo mInfo;
        final boolean mIsPreview;
        boolean mReportDraw;
        int mReqHeight;
        int mReqWidth;
        boolean mShownReported;
        final WallpaperManager mWallpaperManager;
        IWallpaperServiceExt mWallpaperServiceHelper;
        int mWhich;
        final IBinder mWindowToken;
        final int mWindowType;
        final AtomicInteger mPendingResizeCount = new AtomicInteger();
        final Rect mDisplayPadding = new Rect();

        IWallpaperEngineWrapper(WallpaperService service, IWallpaperConnection conn, IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, Rect padding, int displayId, int which, WallpaperInfo info) {
            this.mWallpaperServiceHelper = WallpaperService.this.mOplusWallpaperServiceExt;
            this.mWallpaperManager = (WallpaperManager) WallpaperService.this.getSystemService(WallpaperManager.class);
            this.mCaller = new HandlerCaller(service, service.onProvideEngineLooper(), this, true);
            this.mConnection = conn;
            this.mWindowToken = windowToken;
            this.mWindowType = windowType;
            this.mIsPreview = isPreview;
            this.mReqWidth = reqWidth;
            this.mReqHeight = reqHeight;
            this.mDisplayPadding.set(padding);
            this.mDisplayId = displayId;
            this.mWhich = which;
            this.mInfo = info;
            this.mDisplayManager = (DisplayManager) WallpaperService.this.getSystemService(DisplayManager.class);
            this.mDisplay = this.mDisplayManager.getDisplay(this.mDisplayId);
            if (this.mDisplay == null) {
                throw new IllegalArgumentException("Cannot find display with id" + this.mDisplayId);
            }
            Message msg = this.mCaller.obtainMessage(10);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void setDesiredSize(int width, int height) {
            Message msg = this.mCaller.obtainMessageII(30, width, height);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void setDisplayPadding(Rect padding) {
            Message msg = this.mCaller.obtainMessageO(40, padding);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void setVisibility(boolean z) {
            this.mCaller.sendMessage(this.mCaller.obtainMessageI(10010, z ? 1 : 0));
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void setWallpaperFlags(int which) {
            if (which == this.mWhich) {
                return;
            }
            this.mWhich = which;
            Message msg = this.mCaller.obtainMessageI(WallpaperService.MSG_WALLPAPER_FLAGS_CHANGED, which);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void setInAmbientMode(boolean z, long j) throws RemoteException {
            this.mCaller.sendMessage(this.mCaller.obtainMessageIO(50, z ? 1 : 0, Long.valueOf(j)));
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void dispatchPointer(MotionEvent event) {
            if (this.mEngine != null) {
                this.mEngine.dispatchPointer(event);
            } else {
                event.recycle();
            }
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void dispatchWallpaperCommand(String action, int x, int y, int z, Bundle extras) {
            if (this.mEngine != null) {
                this.mEngine.mWindow.dispatchWallpaperCommand(action, x, y, z, extras, false);
            }
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void setZoomOut(float scale) {
            Message msg = this.mCaller.obtainMessageI(WallpaperService.MSG_ZOOM, Float.floatToIntBits(scale));
            this.mCaller.sendMessage(msg);
        }

        public void reportShown() {
            if (this.mEngine == null) {
                Log.i(WallpaperService.TAG, "Can't report null engine as shown.");
                return;
            }
            if (this.mEngine.mDestroyed) {
                Log.i(WallpaperService.TAG, "Engine was destroyed before we could draw.");
                return;
            }
            if (!this.mShownReported) {
                this.mShownReported = true;
                Trace.beginSection("WPMS.mConnection.engineShown");
                try {
                    this.mConnection.engineShown(this);
                    Log.d(WallpaperService.TAG, "Wallpaper has updated the surface:" + this.mInfo);
                } catch (RemoteException e) {
                    Log.w(WallpaperService.TAG, "Wallpaper host disappeared", e);
                }
                Trace.endSection();
            }
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void requestWallpaperColors() {
            Message msg = this.mCaller.obtainMessage(10050);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void addLocalColorsAreas(List<RectF> regions) {
            this.mEngine.addLocalColorsAreas(regions);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void removeLocalColorsAreas(List<RectF> regions) {
            this.mEngine.removeLocalColorsAreas(regions);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void applyDimming(float dimAmount) throws RemoteException {
            Message msg = this.mCaller.obtainMessageI(WallpaperService.MSG_UPDATE_DIMMING, Float.floatToIntBits(dimAmount));
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void destroy() {
            Message msg = this.mCaller.obtainMessage(20);
            this.mCaller.getHandler().removeCallbacksAndMessages(null);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void resizePreview(Rect position) {
            Message msg = this.mCaller.obtainMessageO(WallpaperService.MSG_RESIZE_PREVIEW, position);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public SurfaceControl mirrorSurfaceControl() {
            if (this.mEngine == null) {
                return null;
            }
            return SurfaceControl.mirrorSurface(this.mEngine.mSurfaceControl);
        }

        private void doAttachEngine() {
            Trace.beginSection("WPMS.onCreateEngine");
            Engine engine = WallpaperService.this.onCreateEngine();
            Trace.endSection();
            this.mEngine = engine;
            Trace.beginSection("WPMS.mConnection.attachEngine-" + this.mDisplayId);
            try {
                Log.i(WallpaperService.TAG, "attach Engine mDisplayId: " + this.mDisplayId);
                this.mConnection.attachEngine(this, this.mDisplayId);
                Trace.endSection();
                this.mWallpaperServiceHelper.addEngine(engine);
                Trace.beginSection("WPMS.engine.attach");
                engine.attach(this);
            } catch (RemoteException e) {
                engine.detach();
                Log.w(WallpaperService.TAG, "Wallpaper host disappeared", e);
            } catch (IllegalStateException e2) {
                Log.w(WallpaperService.TAG, "Connector instance already destroyed, can't attach engine to non existing connector", e2);
            } finally {
                Trace.endSection();
            }
        }

        private void doDetachEngine() {
            this.mWallpaperServiceHelper.removeEngine(this.mEngine);
            if (this.mEngine != null && !this.mEngine.mDestroyed) {
                this.mEngine.detach();
                synchronized (WallpaperService.this.mActiveEngines) {
                    for (IWallpaperEngineWrapper engineWrapper : WallpaperService.this.mActiveEngines.values()) {
                        if (engineWrapper.mEngine != null && engineWrapper.mEngine.mVisible) {
                            engineWrapper.mEngine.doVisibilityChanged(false);
                            engineWrapper.mEngine.doVisibilityChanged(true);
                        }
                    }
                }
            }
        }

        public void updateScreenTurningOn(boolean isScreenTurningOn) {
            Message msg = this.mCaller.obtainMessageBO(WallpaperService.MSG_UPDATE_SCREEN_TURNING_ON, isScreenTurningOn, (Object) null);
            this.mCaller.sendMessage(msg);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void onScreenTurningOn() throws RemoteException {
            updateScreenTurningOn(true);
        }

        @Override // android.service.wallpaper.IWallpaperEngine
        public void onScreenTurnedOn() throws RemoteException {
            updateScreenTurningOn(false);
        }

        public void executeMessage(Message message) {
            switch (message.what) {
                case 10:
                    Trace.beginSection("WPMS.DO_ATTACH");
                    doAttachEngine();
                    Trace.endSection();
                    return;
                case 20:
                    Trace.beginSection("WPMS.DO_DETACH");
                    doDetachEngine();
                    Trace.endSection();
                    return;
                case 30:
                    this.mEngine.doDesiredSizeChanged(message.arg1, message.arg2);
                    return;
                case 40:
                    this.mEngine.doDisplayPaddingChanged((Rect) message.obj);
                    return;
                case 50:
                    this.mEngine.doAmbientModeChanged(message.arg1 != 0, ((Long) message.obj).longValue());
                    return;
                case 10000:
                    this.mEngine.updateSurface(true, false, true);
                    return;
                case 10010:
                    if (WallpaperService.DEBUG) {
                        Log.v(WallpaperService.TAG, "Visibility change in " + this.mEngine + ": " + message.arg1);
                    }
                    this.mEngine.doVisibilityChanged(message.arg1 != 0);
                    return;
                case 10011:
                    this.mEngine.mPreserveVisible = false;
                    this.mEngine.reportVisibility(false);
                    return;
                case 10020:
                    this.mEngine.doOffsetsChanged(true);
                    return;
                case 10025:
                    WallpaperCommand cmd = (WallpaperCommand) message.obj;
                    this.mEngine.doCommand(cmd);
                    return;
                case 10030:
                    handleResized((MergedConfiguration) message.obj, message.arg1 != 0);
                    return;
                case 10035:
                    return;
                case 10040:
                    boolean skip = false;
                    MotionEvent ev = (MotionEvent) message.obj;
                    if (ev.getAction() == 2) {
                        synchronized (this.mEngine.mLock) {
                            if (this.mEngine.mPendingMove == ev) {
                                this.mEngine.mPendingMove = null;
                            } else {
                                skip = true;
                            }
                        }
                    }
                    if (!skip) {
                        if (WallpaperService.DEBUG) {
                            Log.v(WallpaperService.TAG, "Delivering touch event: " + ev);
                        }
                        this.mEngine.onTouchEvent(ev);
                    }
                    ev.recycle();
                    return;
                case 10050:
                    if (this.mConnection != null) {
                        try {
                            WallpaperColors colors = this.mEngine.onComputeColors();
                            this.mEngine.setPrimaryWallpaperColors(colors);
                            this.mConnection.onWallpaperColorsChanged(colors, this.mDisplayId);
                            return;
                        } catch (RemoteException e) {
                            return;
                        }
                    }
                    return;
                case WallpaperService.MSG_ZOOM /* 10100 */:
                    this.mEngine.setZoom(Float.intBitsToFloat(message.arg1));
                    return;
                case WallpaperService.MSG_RESIZE_PREVIEW /* 10110 */:
                    this.mEngine.resizePreview((Rect) message.obj);
                    return;
                case WallpaperService.MSG_REPORT_SHOWN /* 10150 */:
                    Trace.beginSection("WPMS.MSG_REPORT_SHOWN");
                    reportShown();
                    Trace.endSection();
                    return;
                case WallpaperService.MSG_UPDATE_SCREEN_TURNING_ON /* 10170 */:
                    if (WallpaperService.DEBUG) {
                        Log.v(WallpaperService.TAG, message.arg1 != 0 ? "Screen turning on" : "Screen turned on");
                    }
                    this.mEngine.onScreenTurningOnChanged(message.arg1 != 0);
                    return;
                case WallpaperService.MSG_UPDATE_DIMMING /* 10200 */:
                    this.mEngine.updateWallpaperDimming(Float.intBitsToFloat(message.arg1));
                    return;
                case WallpaperService.MSG_WALLPAPER_FLAGS_CHANGED /* 10210 */:
                    this.mEngine.onWallpaperFlagsChanged(message.arg1);
                    return;
                default:
                    Log.w(WallpaperService.TAG, "Unknown message type " + message.what);
                    return;
            }
        }

        private void handleResized(MergedConfiguration config, boolean reportDraw) {
            int pendingCount = config != null ? this.mPendingResizeCount.decrementAndGet() : -1;
            if (reportDraw) {
                this.mReportDraw = true;
            }
            if (pendingCount > 0) {
                if (WallpaperService.DEBUG) {
                    Log.d(WallpaperService.TAG, "Skip outdated resize, bounds=" + config.getMergedConfiguration().windowConfiguration.getMaxBounds() + " pendingCount=" + pendingCount);
                    return;
                }
                return;
            }
            if (config != null) {
                if (WallpaperService.DEBUG) {
                    Log.d(WallpaperService.TAG, "Update config from resized, bounds=" + config.getMergedConfiguration().windowConfiguration.getMaxBounds());
                }
                this.mEngine.mMergedConfiguration.setTo(config);
            }
            this.mEngine.updateSurface(true, false, this.mReportDraw);
            this.mReportDraw = false;
            this.mEngine.doOffsetsChanged(true);
            this.mEngine.scaleAndCropScreenshot();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    class IWallpaperServiceWrapper extends IWallpaperService.Stub {
        private final WallpaperService mTarget;

        public IWallpaperServiceWrapper(WallpaperService context) {
            this.mTarget = context;
        }

        @Override // android.service.wallpaper.IWallpaperService
        public void attach(IWallpaperConnection conn, IBinder windowToken, int windowType, boolean isPreview, int reqWidth, int reqHeight, Rect padding, int displayId, int which, WallpaperInfo info) {
            Trace.beginSection("WPMS.ServiceWrapper.attach");
            IWallpaperEngineWrapper engineWrapper = new IWallpaperEngineWrapper(this.mTarget, conn, windowToken, windowType, isPreview, reqWidth, reqHeight, padding, displayId, which, info);
            synchronized (WallpaperService.this.mActiveEngines) {
                WallpaperService.this.mActiveEngines.put(windowToken, engineWrapper);
            }
            Slog.v(WallpaperService.TAG, "IWallpaperServiceWrapper Attaching window token " + windowToken);
            Trace.endSection();
        }

        @Override // android.service.wallpaper.IWallpaperService
        public void detach(IBinder windowToken) {
            IWallpaperEngineWrapper engineWrapper;
            synchronized (WallpaperService.this.mActiveEngines) {
                engineWrapper = (IWallpaperEngineWrapper) WallpaperService.this.mActiveEngines.remove(windowToken);
            }
            if (engineWrapper == null) {
                Log.w(WallpaperService.TAG, "Engine for window token " + windowToken + " already detached");
            } else {
                Slog.v(WallpaperService.TAG, "IWallpaperServiceWrapper Detaching window token " + windowToken);
                engineWrapper.destroy();
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        Trace.beginSection("WPMS.onCreate");
        this.mBackgroundThread = new HandlerThread("DefaultWallpaperLocalColorExtractor");
        this.mBackgroundThread.start();
        this.mBackgroundHandler = new Handler(this.mBackgroundThread.getLooper());
        this.mIsWearOs = getPackageManager().hasSystemFeature("android.hardware.type.watch");
        super.onCreate();
        this.mOplusWallpaperServiceExt.setWallpaperService(this);
        Trace.endSection();
    }

    @Override // android.app.Service
    public void onDestroy() {
        Trace.beginSection("WPMS.onDestroy");
        super.onDestroy();
        synchronized (this.mActiveEngines) {
            for (IWallpaperEngineWrapper engineWrapper : this.mActiveEngines.values()) {
                engineWrapper.destroy();
            }
            this.mActiveEngines.clear();
        }
        if (this.mBackgroundThread != null) {
            this.mBackgroundThread.quitSafely();
        }
        Trace.endSection();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.mOplusWallpaperServiceExt.onBind(intent);
        this.mOplusWallpaperServiceExt.setWallpaperService(this);
        this.mOplusWallpaperServiceExt.registerLogSwitchObserver(this);
        return new IWallpaperServiceWrapper(this);
    }

    @Override // android.app.Service
    protected void dump(FileDescriptor fd, PrintWriter out, String[] args) {
        out.print("State of wallpaper ");
        out.print(this);
        out.println(SettingsStringUtil.DELIMITER);
        synchronized (this.mActiveEngines) {
            for (IWallpaperEngineWrapper engineWrapper : this.mActiveEngines.values()) {
                Engine engine = engineWrapper.mEngine;
                if (engine == null) {
                    Slog.w(TAG, "Engine for wrapper " + engineWrapper + " not attached");
                } else {
                    out.print("  Engine ");
                    out.print(engine);
                    out.println(SettingsStringUtil.DELIMITER);
                    engine.dump("    ", fd, out, args);
                }
            }
        }
    }
}
