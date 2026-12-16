package com.android.internal.display;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.hardware.display.BrightnessInfo;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.MathUtils;
import android.util.Slog;
import android.view.Display;
import java.io.PrintWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class BrightnessSynchronizer {
    private static final boolean DEBUG = false;
    public static final float EPSILON = 1.0E-4f;
    private static final int MSG_RUN_UPDATE = 1;
    private static final String TAG = "BrightnessSynchronizer";
    private static final long WAIT_FOR_RESPONSE_MILLIS = 200;
    private final BrightnessSyncObserver mBrightnessSyncObserver;
    private final Clock mClock;
    private final Context mContext;
    private BrightnessUpdate mCurrentUpdate;
    private DisplayManager mDisplayManager;
    private final Handler mHandler;
    private final boolean mIntRangeUserPerceptionEnabled;
    private float mLatestFloatBrightness;
    private int mLatestIntBrightness;
    private BrightnessUpdate mPendingUpdate;
    private static final Uri BRIGHTNESS_URI = Settings.System.getUriFor("screen_brightness");
    private static int sBrightnessUpdateCount = 1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public interface Clock {
        long uptimeMillis();
    }

    public BrightnessSynchronizer(Context context, boolean intRangeUserPerceptionEnabled) {
        this(context, Looper.getMainLooper(), new Clock() { // from class: com.android.internal.display.BrightnessSynchronizer$$ExternalSyntheticLambda0
            @Override // com.android.internal.display.BrightnessSynchronizer.Clock
            public final long uptimeMillis() {
                return SystemClock.uptimeMillis();
            }
        }, intRangeUserPerceptionEnabled);
    }

    public BrightnessSynchronizer(Context context, Looper looper, Clock clock, boolean intRangeUserPerceptionEnabled) {
        this.mContext = context;
        this.mClock = clock;
        this.mBrightnessSyncObserver = new BrightnessSyncObserver();
        this.mHandler = new BrightnessSynchronizerHandler(looper);
        this.mIntRangeUserPerceptionEnabled = intRangeUserPerceptionEnabled;
    }

    public void startSynchronizing() {
        if (this.mDisplayManager == null) {
            this.mDisplayManager = (DisplayManager) this.mContext.getSystemService(DisplayManager.class);
        }
        if (this.mBrightnessSyncObserver.isObserving()) {
            Slog.wtf(TAG, "Brightness sync observer requesting synchronization a second time.");
            return;
        }
        this.mLatestFloatBrightness = getScreenBrightnessFloat();
        this.mLatestIntBrightness = getScreenBrightnessInt();
        Slog.i(TAG, "Initial brightness readings: " + this.mLatestIntBrightness + "(int), " + this.mLatestFloatBrightness + "(float)");
        if (!Float.isNaN(this.mLatestFloatBrightness)) {
            this.mPendingUpdate = new BrightnessUpdate(2, this.mLatestFloatBrightness);
        } else if (this.mLatestIntBrightness != -1) {
            this.mPendingUpdate = new BrightnessUpdate(1, this.mLatestIntBrightness);
        } else {
            float defaultBrightness = this.mContext.getResources().getFloat(R.dimen.default_app_widget_padding_right);
            this.mPendingUpdate = new BrightnessUpdate(2, defaultBrightness);
            Slog.i(TAG, "Setting initial brightness to default value of: " + defaultBrightness);
        }
        this.mBrightnessSyncObserver.startObserving(this.mHandler);
        this.mHandler.sendEmptyMessageAtTime(1, this.mClock.uptimeMillis());
    }

    public void dump(PrintWriter pw) {
        pw.println(TAG);
        pw.println("  mLatestIntBrightness=" + this.mLatestIntBrightness);
        pw.println("  mLatestFloatBrightness=" + this.mLatestFloatBrightness);
        pw.println("  mCurrentUpdate=" + this.mCurrentUpdate);
        pw.println("  mPendingUpdate=" + this.mPendingUpdate);
        pw.println("  mIntRangeUserPerceptionEnabled=" + this.mIntRangeUserPerceptionEnabled);
    }

    public static float brightnessIntToFloat(int brightnessInt) {
        if (brightnessInt == 0) {
            return -1.0f;
        }
        if (brightnessInt == -1) {
            return Float.NaN;
        }
        return MathUtils.constrainedMap(0.0f, 1.0f, 1.0f, 255.0f, brightnessInt);
    }

    public static int brightnessFloatToInt(float brightnessFloat) {
        return Math.round(brightnessFloatToIntRange(brightnessFloat));
    }

    public static float brightnessFloatToIntRange(float brightnessFloat) {
        if (floatEquals(brightnessFloat, -1.0f)) {
            return 0.0f;
        }
        if (Float.isNaN(brightnessFloat)) {
            return -1.0f;
        }
        return MathUtils.constrainedMap(1.0f, 255.0f, 0.0f, 1.0f, brightnessFloat);
    }

    private void handleBrightnessChangeFloat(float brightness) {
        this.mLatestFloatBrightness = brightness;
        handleBrightnessChange(2, brightness);
    }

    private void handleBrightnessChangeInt(int brightness) {
        this.mLatestIntBrightness = brightness;
        handleBrightnessChange(1, brightness);
    }

    private void handleBrightnessChange(int type, float brightness) {
        boolean swallowUpdate = this.mCurrentUpdate != null && this.mCurrentUpdate.swallowUpdate(type, brightness);
        BrightnessUpdate prevUpdate = null;
        if (!swallowUpdate) {
            prevUpdate = this.mPendingUpdate;
            this.mPendingUpdate = new BrightnessUpdate(type, brightness);
        }
        runUpdate();
        if (!swallowUpdate && this.mPendingUpdate != null) {
            Slog.i(TAG, "New PendingUpdate: " + this.mPendingUpdate + ", prev=" + prevUpdate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runUpdate() {
        do {
            if (this.mCurrentUpdate != null) {
                this.mCurrentUpdate.update();
                if (!this.mCurrentUpdate.isRunning()) {
                    if (this.mCurrentUpdate.isCompleted()) {
                        if (this.mCurrentUpdate.madeUpdates()) {
                            Slog.i(TAG, "Completed Update: " + this.mCurrentUpdate);
                        }
                        this.mCurrentUpdate = null;
                    }
                } else {
                    return;
                }
            }
            if (this.mCurrentUpdate == null && this.mPendingUpdate != null) {
                this.mCurrentUpdate = this.mPendingUpdate;
                this.mPendingUpdate = null;
            }
        } while (this.mCurrentUpdate != null);
    }

    private float getScreenBrightnessFloat() {
        return this.mDisplayManager.getBrightness(0);
    }

    private int getScreenBrightnessInt() {
        return Settings.System.getIntForUser(this.mContext.getContentResolver(), "screen_brightness", -1, -2);
    }

    public static boolean floatEquals(float a, float b) {
        if (a == b) {
            return true;
        }
        return (Float.isNaN(a) && Float.isNaN(b)) || Math.abs(a - b) < 1.0E-4f;
    }

    public static boolean floatCompare(float a, float b, boolean less) {
        if (less) {
            if (a < b) {
                return true;
            }
        } else if (a > b) {
            return true;
        }
        return floatEquals(a, b);
    }

    public static float brightnessIntSettingToFloat(Context context, int brightnessInt) {
        BrightnessInfo info;
        if (brightnessInt == 0) {
            return -1.0f;
        }
        if (brightnessInt == -1) {
            return Float.NaN;
        }
        float userPerceptionBrightness = MathUtils.norm(1.0f, 255.0f, brightnessInt);
        float linearBrightness = BrightnessUtils.convertGammaToLinear(userPerceptionBrightness);
        Display display = context.getDisplay();
        if (display == null || (info = display.getBrightnessInfo()) == null) {
            return Float.NaN;
        }
        return MathUtils.lerp(info.brightnessMinimum, info.brightnessMaximum, linearBrightness);
    }

    public static int brightnessFloatToIntSetting(Context context, float brightnessFloat) {
        Display display;
        BrightnessInfo info;
        if (floatEquals(brightnessFloat, -1.0f)) {
            return 0;
        }
        if (Float.isNaN(brightnessFloat) || (display = context.getDisplay()) == null || (info = display.getBrightnessInfo()) == null) {
            return -1;
        }
        float linearBrightness = MathUtils.norm(info.brightnessMinimum, info.brightnessMaximum, brightnessFloat);
        float userPerceptionBrightness = BrightnessUtils.convertLinearToGamma(linearBrightness);
        float intBrightness = MathUtils.lerp(1.0f, 255.0f, userPerceptionBrightness);
        return Math.round(intBrightness);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public class BrightnessUpdate {
        private static final int STATE_COMPLETED = 3;
        private static final int STATE_NOT_STARTED = 1;
        private static final int STATE_RUNNING = 2;
        static final int TYPE_FLOAT = 2;
        static final int TYPE_INT = 1;
        private final float mBrightness;
        private int mConfirmedTypes;
        private int mId;
        private final int mSourceType;
        private int mState;
        private long mTimeUpdated;
        private int mUpdatedTypes;

        BrightnessUpdate(int sourceType, float brightness) {
            int i = BrightnessSynchronizer.sBrightnessUpdateCount;
            BrightnessSynchronizer.sBrightnessUpdateCount = i + 1;
            this.mId = i;
            this.mSourceType = sourceType;
            this.mBrightness = brightness;
            this.mTimeUpdated = 0L;
            this.mUpdatedTypes = 0;
            this.mConfirmedTypes = 0;
            this.mState = 1;
        }

        public String toString() {
            return "{[" + this.mId + "] " + toStringLabel(this.mSourceType, this.mBrightness) + ", mUpdatedTypes=" + this.mUpdatedTypes + ", mConfirmedTypes=" + this.mConfirmedTypes + ", mTimeUpdated=" + this.mTimeUpdated + "}";
        }

        void update() {
            if (this.mState == 1) {
                this.mState = 2;
                int brightnessInt = getBrightnessAsInt();
                if (BrightnessSynchronizer.this.mLatestIntBrightness != brightnessInt) {
                    BrightnessSynchronizer.this.mLatestIntBrightness = brightnessInt;
                    this.mUpdatedTypes |= 1;
                }
                float brightnessFloat = getBrightnessAsFloat();
                if (!BrightnessSynchronizer.floatEquals(BrightnessSynchronizer.this.mLatestFloatBrightness, brightnessFloat)) {
                    BrightnessSynchronizer.this.mDisplayManager.setBrightness(0, brightnessFloat);
                    BrightnessSynchronizer.this.mLatestFloatBrightness = brightnessFloat;
                    this.mUpdatedTypes |= 2;
                }
                if (this.mUpdatedTypes != 0) {
                    Slog.i(BrightnessSynchronizer.TAG, "[" + this.mId + "] New Update " + toStringLabel(this.mSourceType, this.mBrightness) + " set brightness values: " + toStringLabel(this.mUpdatedTypes & 2, brightnessFloat) + " " + toStringLabel(this.mUpdatedTypes & 1, brightnessInt));
                    BrightnessSynchronizer.this.mHandler.sendEmptyMessageAtTime(1, BrightnessSynchronizer.this.mClock.uptimeMillis() + BrightnessSynchronizer.WAIT_FOR_RESPONSE_MILLIS);
                }
                this.mTimeUpdated = BrightnessSynchronizer.this.mClock.uptimeMillis();
            }
            if (this.mState == 2) {
                if (this.mConfirmedTypes == this.mUpdatedTypes || this.mTimeUpdated + BrightnessSynchronizer.WAIT_FOR_RESPONSE_MILLIS < BrightnessSynchronizer.this.mClock.uptimeMillis()) {
                    this.mState = 3;
                }
            }
        }

        boolean swallowUpdate(int type, float brightness) {
            if ((this.mUpdatedTypes & type) != type || (this.mConfirmedTypes & type) != 0) {
                return false;
            }
            boolean floatUpdateConfirmed = type == 2 && BrightnessSynchronizer.floatEquals(getBrightnessAsFloat(), brightness);
            boolean intUpdateConfirmed = type == 1 && getBrightnessAsInt() == ((int) brightness);
            if (!floatUpdateConfirmed && !intUpdateConfirmed) {
                return false;
            }
            this.mConfirmedTypes |= type;
            Slog.i(BrightnessSynchronizer.TAG, "Swallowing update of " + toStringLabel(type, brightness) + " by update: " + this);
            return true;
        }

        boolean isRunning() {
            return this.mState == 2;
        }

        boolean isCompleted() {
            return this.mState == 3;
        }

        boolean madeUpdates() {
            return this.mUpdatedTypes != 0;
        }

        private int getBrightnessAsInt() {
            if (this.mSourceType == 1) {
                return (int) this.mBrightness;
            }
            if (BrightnessSynchronizer.this.mIntRangeUserPerceptionEnabled) {
                return BrightnessSynchronizer.brightnessFloatToIntSetting(BrightnessSynchronizer.this.mContext, this.mBrightness);
            }
            return BrightnessSynchronizer.brightnessFloatToInt(this.mBrightness);
        }

        private float getBrightnessAsFloat() {
            if (this.mSourceType == 2) {
                return this.mBrightness;
            }
            if (BrightnessSynchronizer.this.mIntRangeUserPerceptionEnabled) {
                return BrightnessSynchronizer.brightnessIntSettingToFloat(BrightnessSynchronizer.this.mContext, (int) this.mBrightness);
            }
            return BrightnessSynchronizer.brightnessIntToFloat((int) this.mBrightness);
        }

        private String toStringLabel(int type, float brightness) {
            return type == 1 ? ((int) brightness) + "(i)" : type == 2 ? brightness + "(f)" : "";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    class BrightnessSynchronizerHandler extends Handler {
        BrightnessSynchronizerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    BrightnessSynchronizer.this.runUpdate();
                    return;
                default:
                    super.handleMessage(msg);
                    return;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    private class BrightnessSyncObserver {
        private boolean mIsObserving;
        private final DisplayManager.DisplayListener mListener;

        private BrightnessSyncObserver() {
            this.mListener = new DisplayManager.DisplayListener() { // from class: com.android.internal.display.BrightnessSynchronizer.BrightnessSyncObserver.1
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int displayId) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int displayId) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int displayId) {
                }
            };
        }

        private ContentObserver createBrightnessContentObserver(Handler handler) {
            return new ContentObserver(handler) { // from class: com.android.internal.display.BrightnessSynchronizer.BrightnessSyncObserver.2
                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange, Uri uri) {
                }
            };
        }

        boolean isObserving() {
            return this.mIsObserving;
        }

        void startObserving(Handler handler) {
            ContentResolver cr = BrightnessSynchronizer.this.mContext.getContentResolver();
            cr.registerContentObserver(BrightnessSynchronizer.BRIGHTNESS_URI, false, createBrightnessContentObserver(handler), -1);
            BrightnessSynchronizer.this.mDisplayManager.registerDisplayListener(this.mListener, handler, 8L);
            this.mIsObserving = true;
        }
    }
}
