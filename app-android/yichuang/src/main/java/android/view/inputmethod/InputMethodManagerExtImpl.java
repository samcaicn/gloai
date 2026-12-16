package android.view.inputmethod;

import android.app.Activity;
import android.app.AppGlobals;
import android.app.OplusActivityTaskManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.OplusPackageManager;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.DisplayInfo;
import android.view.FlexibleTaskFrameChangeCallback;
import android.view.ImeFocusController;
import android.view.InsetsController;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.IInputMethodManagerExt;
import com.android.internal.inputmethod.IRemoteInputConnection;
import com.android.internal.policy.DecorView;
import com.android.internal.policy.PhoneWindow;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.util.OplusInputMethodUtil;
import com.oplus.zoomwindow.IOplusZoomStateListener;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import com.oplus.zoomwindow.OplusZoomWindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputMethodManagerExtImpl implements IInputMethodManagerExt, ViewRootImpl.ConfigChangedCallback, FlexibleTaskFrameChangeCallback {
    private static final String CLASS_FLUTTER_VIEW = "io.flutter.embedding.android.FlutterView";
    private static final int DEFAULT_SCENARIO = -1;
    private static final int FORCE_DISABLE_SHOW_FORCE_SOFTINPUT = 701;
    private static final float PHONE_DISPLAY_RATIO = 1.7f;
    private static final String TAG = "InputMethodManager";
    private static final long TIMEOUT_TOUCH_MILLIS = 500;
    private Bundle mBundle;
    private ViewRootImpl mCurRootView;
    private boolean mForceNewFocusOnce;
    private boolean mHasFrameCallback;
    private InputMethodManager mInputMethodManager;
    private int mInvalidateInputSeq;
    private boolean mIsFlexibleTaskAndHasCaption;
    private boolean mIsRegist;
    private int mLastTouchDeviceId;
    private long mLastTouchTime;
    private int mStartInputFlagsByShow;
    private String mStartInputImeId;
    private int mStartInputResultCode;
    private int mStartInputSeq;
    private static final Interpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    private static OplusPackageManager sPackageManager = null;
    private static int sScenario = -1;
    private static int sWindowingMode = 0;
    private final Runnable mCheckFocusRunnable = new Runnable() { // from class: android.view.inputmethod.InputMethodManagerExtImpl.1
        @Override // java.lang.Runnable
        public void run() {
            if (InputMethodManagerExtImpl.this.mCurRootView != null && InputMethodManagerExtImpl.this.mCurRootView.getView() != null && InputMethodManagerExtImpl.this.mCurRootView.getView().hasImeFocus() && InputMethodManagerExtImpl.this.mCurRootView.getView().hasWindowFocus()) {
                OplusInputMethodUtil.logDebug(InputMethodManagerExtImpl.TAG, "mCheckFocusRunnable checkFocus");
                InputMethodManagerExtImpl.this.mInputMethodManager.checkFocus();
            }
        }
    };
    private final Runnable mRestartInputRunnable = new Runnable() { // from class: android.view.inputmethod.InputMethodManagerExtImpl.2
        @Override // java.lang.Runnable
        public void run() {
            if (InputMethodManagerExtImpl.this.mCurRootView != null && InputMethodManagerExtImpl.this.mCurRootView.getView() != null && InputMethodManagerExtImpl.this.mCurRootView.getView().hasImeFocus() && InputMethodManagerExtImpl.this.mCurRootView.getView().hasWindowFocus()) {
                OplusInputMethodUtil.logDebug(InputMethodManagerExtImpl.TAG, "mRestartInputRunnable restartInput");
                InputMethodManagerExtImpl.this.mInputMethodManager.getWrapper().restartInput();
            }
        }
    };
    private final Matrix mMatrix = new Matrix();
    private int mZoomX = 0;
    private int mZoomY = 0;
    private float mZoomScale = 1.0f;
    private Rect mFlexibleFrame = new Rect();
    private float mFlexibleScale = 1.0f;
    private IOplusZoomStateListener mListener = new IOplusZoomStateListener.Stub() { // from class: android.view.inputmethod.InputMethodManagerExtImpl.3
        @Override // com.oplus.zoomwindow.IOplusZoomStateListener
        public void onZoomWindowShow(OplusZoomWindowInfo info) throws RemoteException {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomStateListener
        public void onZoomStateChanged(OplusZoomWindowInfo info) throws RemoteException {
            InputMethodManagerExtImpl.this.mZoomX = info.zoomRect.left;
            InputMethodManagerExtImpl.this.mZoomY = info.zoomRect.top;
            InputMethodManagerExtImpl.this.mZoomScale = info.scale;
            InputMethodManagerExtImpl.this.mMatrix.reset();
            InputMethodManagerExtImpl.this.mMatrix.postTranslate(-InputMethodManagerExtImpl.this.mZoomX, -InputMethodManagerExtImpl.this.mZoomY);
            InputMethodManagerExtImpl.this.mMatrix.postScale(InputMethodManagerExtImpl.this.mZoomScale, InputMethodManagerExtImpl.this.mZoomScale);
            InputMethodManagerExtImpl.this.mMatrix.postTranslate(InputMethodManagerExtImpl.this.mZoomX, InputMethodManagerExtImpl.this.mZoomY);
            OplusInputMethodUtil.logDebugIme(InputMethodManagerExtImpl.TAG, "zoom window matrix=" + InputMethodManagerExtImpl.this.mMatrix);
        }

        @Override // com.oplus.zoomwindow.IOplusZoomStateListener
        public void onZoomWindowHide(OplusZoomWindowInfo info) throws RemoteException {
            InputMethodManagerExtImpl.this.mZoomX = 0;
            InputMethodManagerExtImpl.this.mZoomY = 0;
            InputMethodManagerExtImpl.this.mZoomScale = 1.0f;
            InputMethodManagerExtImpl.this.mMatrix.reset();
        }
    };

    public InputMethodManagerExtImpl(Object base) {
        this.mInputMethodManager = (InputMethodManager) base;
        updateDebugToClass();
    }

    private void updateDebugToClass() {
        OplusInputMethodUtil.updateDebugToClass(InputMethodManager.class);
        OplusInputMethodUtil.updateDebugToClass(ImeFocusController.class);
        OplusInputMethodUtil.updateDebugImeToClass(InsetsController.class);
        OplusInputMethodUtil.updateDebugImeToClass(BaseInputConnection.class);
    }

    public void getZoomWindowMatrix(CursorAnchorInfo cursorAnchorInfo) {
        Matrix matrix = cursorAnchorInfo.getMatrix();
        if (this.mIsFlexibleTaskAndHasCaption) {
            matrix.postConcat(this.mMatrix);
            cursorAnchorInfo.setMatrix(matrix);
        }
        if (sScenario == 2 && !this.mFlexibleFrame.isEmpty()) {
            matrix.getValues(defaultValues);
            float[] defaultValues = {this.mFlexibleScale, 0.0f, (defaultValues[2] * this.mFlexibleScale) + this.mFlexibleFrame.left, 0.0f, this.mFlexibleScale, (defaultValues[5] * this.mFlexibleScale) + this.mFlexibleFrame.top};
            matrix.setValues(defaultValues);
            cursorAnchorInfo.setMatrix(matrix);
        }
    }

    public RectF convertArea(RectF area) {
        if (this.mIsFlexibleTaskAndHasCaption) {
            RectF zoomArea = new RectF();
            zoomArea.left = ((area.left - this.mZoomX) / this.mZoomScale) + this.mZoomX;
            zoomArea.top = ((area.top - this.mZoomY) / this.mZoomScale) + this.mZoomY;
            zoomArea.right = ((area.right - this.mZoomX) / this.mZoomScale) + this.mZoomX;
            zoomArea.bottom = ((area.bottom - this.mZoomY) / this.mZoomScale) + this.mZoomY;
            return zoomArea;
        }
        return area;
    }

    public PointF convertPoint(PointF point) {
        if (this.mIsFlexibleTaskAndHasCaption) {
            PointF zoomPoint = new PointF();
            zoomPoint.x = ((point.x - this.mZoomX) / this.mZoomScale) + this.mZoomX;
            zoomPoint.y = ((point.y - this.mZoomY) / this.mZoomScale) + this.mZoomY;
            return zoomPoint;
        }
        return point;
    }

    private void zoomWindowRegister() {
        if (this.mIsFlexibleTaskAndHasCaption) {
            if (!this.mIsRegist) {
                OplusInputMethodUtil.logDebugIme(TAG, "regist zoom window listener");
                OplusZoomWindowManager.getInstance().registerZoomStateListener(this.mListener);
                this.mIsRegist = true;
                return;
            }
            return;
        }
        if (this.mIsRegist) {
            OplusInputMethodUtil.logDebugIme(TAG, "unregist zoom window listener");
            OplusZoomWindowManager.getInstance().unregisterZoomStateListener(this.mListener);
            this.mIsRegist = false;
        }
    }

    public int adjustForceFlag(int flags) {
        if (flags == 2) {
            if (sPackageManager == null) {
                sPackageManager = new OplusPackageManager();
            }
            if (sPackageManager.inCptWhiteList(701, AppGlobals.getInitialPackage())) {
                OplusInputMethodUtil.logDebug(TAG, "adjustForceFlag: flags set to 0");
                return 0;
            }
        }
        return flags;
    }

    public boolean configDebug(String[] args) {
        if (OplusInputMethodUtil.dynamicallyConfigDebugByDumpArgs(args, "imm")) {
            updateDebugToClass();
            return true;
        }
        return false;
    }

    public void updateCursorAnchorInfoToSynergy(CursorAnchorInfo cursorAnchorInfo) {
        OplusInputMethodManagerInternal.getInstance().updateCursorAnchorInfoToSynergy(cursorAnchorInfo);
    }

    public void onInvalidateInput(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) {
        if (editorInfo != null && editorInfo.extras != null) {
            editorInfo.extras.remove(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES);
        }
        this.mInvalidateInputSeq = this.mStartInputSeq;
        OplusInputMethodUtil.logDebug(TAG, "onInvalidateInput: sessionId = " + sessionId + ", mInvaldiateInputSeq = " + this.mInvalidateInputSeq);
        OplusInputMethodManagerInternal.getInstance().invalidateInputToSynergy(editorInfo, inputConnection, sessionId);
    }

    public void updateCurrentRootView(ViewRootImpl rootView) {
        if (rootView != this.mCurRootView) {
            if (this.mCurRootView != null) {
                if (this.mCurRootView.getView() != null) {
                    this.mCurRootView.getView().removeCallbacks(this.mCheckFocusRunnable);
                }
                ViewRootImpl.removeConfigCallback(this);
            }
            this.mCurRootView = rootView;
            if (this.mCurRootView == null) {
                sScenario = -1;
                sWindowingMode = 0;
            } else {
                ViewRootImpl.addConfigCallback(this);
                sScenario = this.mCurRootView.mContext.getResources().getConfiguration().mOplusExtraConfiguration.getScenario();
                sWindowingMode = this.mCurRootView.mContext.getResources().getConfiguration().windowConfiguration.getWindowingMode();
                this.mIsFlexibleTaskAndHasCaption = this.mCurRootView.getWrapper().getExtImpl().isFlexibleTaskAndHasCaption();
                zoomWindowRegister();
                addOrRemoveFrameChangeCallback();
            }
            OplusInputMethodUtil.logDebug(TAG, "updateCurrentRootView mCurRootView = " + this.mCurRootView + " sScenario = " + sScenario + " sWindowingMode = " + sWindowingMode);
            this.mLastTouchTime = 0L;
        }
    }

    public void attachInfoToEditorInfo(EditorInfo editorInfo) {
        if (editorInfo != null) {
            int flags = 0;
            OplusInputMethodUtil.logDebug(TAG, "attachInfoToEditorInfo: mCurRootView = " + this.mCurRootView + " sScenario = " + sScenario + " sWindowingMode = " + sWindowingMode);
            if (sScenario == 2) {
                flags = 0 | 1;
                OplusInputMethodUtil.logDebug(TAG, "attachInfoToEditorInfo: pocket studio mode");
            } else if (this.mCurRootView != null && this.mIsFlexibleTaskAndHasCaption) {
                flags = 0 | 2;
                OplusInputMethodUtil.logDebug(TAG, "attachInfoToEditorInfo: zoom mode");
            }
            if (sScenario == 2 && this.mCurRootView != null && this.mCurRootView.mContext != null && isPhoneDisplay(this.mCurRootView.mContext) && isLandScreen(this.mCurRootView.mContext.getResources().getConfiguration().windowConfiguration.getRotation())) {
                flags |= 32;
                OplusInputMethodUtil.logDebug(TAG, "attachInfoToEditorInfo: in pocket studio and screen is landscape");
            }
            updateMatrixForPsActive();
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            editorInfo.extras.putInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES, flags);
            editorInfo.extras.putInt(OplusInputMethodUtil.KEY_INPUT_METHOD_WINDOW_MODE, sWindowingMode);
        }
    }

    private boolean isPhoneDisplay(Context context) {
        int displayWidth = context.getResources().getConfiguration().windowConfiguration.getMaxBounds().width();
        int displayHeight = context.getResources().getConfiguration().windowConfiguration.getMaxBounds().height();
        return ((float) displayWidth) > ((float) displayHeight) * 1.7f || ((float) displayWidth) * 1.7f < ((float) displayHeight);
    }

    private boolean isLandScreen(int rotation) {
        return rotation == 1 || rotation == 3;
    }

    private void addOrRemoveFrameChangeCallback() {
        if (sScenario == 2) {
            if (!this.mHasFrameCallback) {
                this.mCurRootView.getWrapper().getExtImpl().addTaskFrameChangeCallback(this);
                this.mHasFrameCallback = true;
                OplusInputMethodUtil.logDebugIme(TAG, "addTaskFrameChangeCallback");
                return;
            }
            return;
        }
        if (this.mHasFrameCallback) {
            this.mCurRootView.getWrapper().getExtImpl().removeTaskFrameChangeCallback(this);
            this.mHasFrameCallback = false;
            OplusInputMethodUtil.logDebugIme(TAG, "removeTaskFrameChangeCallback");
        }
    }

    private void updateMatrixForPsActive() {
        if (this.mBundle == null) {
            this.mBundle = new Bundle();
        }
        if (sScenario != 2) {
            this.mBundle.putInt(FlexibleWindowManager.KEY_LAUNCH_TASK_SCENARIO, 0);
            if (this.mCurRootView != null) {
                this.mCurRootView.getWrapper().getExtImpl().updateFlexibleTaskFrame(this.mBundle, false);
            }
            this.mFlexibleFrame.setEmpty();
            return;
        }
        Bundle bundle = null;
        Activity activity = getActivityFromView();
        if (activity == null) {
            return;
        }
        try {
            bundle = OplusActivityTaskManager.getInstance().getActivityConfigs(activity.getActivityToken(), activity.getBasePackageName());
        } catch (RemoteException e) {
            OplusInputMethodUtil.logException(TAG, "getActivityConfigs error", e);
        }
        if (bundle == null) {
            OplusInputMethodUtil.logDebug(TAG, "updateMatrixForPs: bundle is null");
            return;
        }
        int scenario = bundle.getInt(FlexibleWindowManager.KEY_LAUNCH_TASK_SCENARIO);
        Rect embeddedRect = (Rect) bundle.getParcelable(FlexibleWindowManager.KEY_TASK_FRAME);
        this.mFlexibleScale = bundle.getFloat(FlexibleWindowManager.KEY_LAUNCH_TASK_SCALE, 1.0f);
        if (scenario == 2 && embeddedRect != null && !embeddedRect.isEmpty()) {
            this.mFlexibleFrame.set(embeddedRect);
            OplusInputMethodUtil.logDebug(TAG, "updateMatrixForPsActive, embeddedRect=" + embeddedRect + " mFlexibleScale = " + this.mFlexibleScale);
        }
        this.mBundle.putInt(FlexibleWindowManager.KEY_LAUNCH_TASK_SCENARIO, scenario);
        this.mBundle.putParcelable(FlexibleWindowManager.KEY_TASK_FRAME, embeddedRect);
        this.mBundle.putFloat(FlexibleWindowManager.KEY_LAUNCH_TASK_SCALE, this.mFlexibleScale);
        if (this.mCurRootView != null) {
            this.mCurRootView.getWrapper().getExtImpl().updateFlexibleTaskFrame(this.mBundle, false);
        }
    }

    private Activity getActivityFromView() {
        if (this.mCurRootView == null) {
            return null;
        }
        DecorView view = this.mCurRootView.getView();
        if (!(view instanceof DecorView)) {
            return null;
        }
        DecorView decorView = view;
        PhoneWindow phoneWindow = decorView.getWrapper().getWindow();
        if (phoneWindow == null) {
            return null;
        }
        Activity activity = unWrapContextToActivity(phoneWindow.getContext());
        return activity;
    }

    private Activity unWrapContextToActivity(Context context) {
        Context wrappedContext = context;
        while (wrappedContext instanceof ContextWrapper) {
            if (wrappedContext instanceof Activity) {
                return (Activity) wrappedContext;
            }
            ContextWrapper wrapper = (ContextWrapper) wrappedContext;
            wrappedContext = wrapper.getBaseContext();
        }
        return null;
    }

    public void onConfigurationChanged(Configuration globalConfig) {
        if (this.mCurRootView != null && globalConfig != null) {
            int scenario = globalConfig.mOplusExtraConfiguration.getScenario();
            int windowingMode = globalConfig.windowConfiguration.getWindowingMode();
            if (scenario != sScenario || windowingMode != sWindowingMode) {
                sScenario = scenario;
                sWindowingMode = windowingMode;
                this.mIsFlexibleTaskAndHasCaption = this.mCurRootView.getWrapper().getExtImpl().isFlexibleTaskAndHasCaption();
                this.mForceNewFocusOnce = true;
                zoomWindowRegister();
                OplusInputMethodUtil.logDebug(TAG, "onConfigurationChanged mCurRootView = " + this.mCurRootView + " sScenario = " + sScenario + " sWindowingMode = " + sWindowingMode);
                if (this.mCurRootView.getView() != null) {
                    this.mCurRootView.getView().removeCallbacks(this.mCheckFocusRunnable);
                    this.mCurRootView.getView().post(this.mCheckFocusRunnable);
                }
            }
        }
    }

    public void onStartInput(int startInputSeq, String imeId) {
        this.mStartInputSeq = startInputSeq;
        this.mStartInputImeId = imeId;
        OplusInputMethodUtil.logDebug(TAG, "onStartInput: startInputSeq = " + startInputSeq + ", imeId = " + imeId);
        if (this.mCurRootView.getView() != null) {
            this.mCurRootView.getView().removeCallbacks(this.mRestartInputRunnable);
        }
    }

    public void onStartInputResult(int startInputSeq, int resultCode, String imeId) {
        this.mStartInputResultCode = resultCode;
        if (startInputSeq == this.mStartInputSeq) {
            if (startInputSeq >= 0 && startInputSeq == this.mInvalidateInputSeq && imeId != null && !imeId.equals(this.mStartInputImeId) && this.mCurRootView.getView() != null) {
                this.mCurRootView.getView().post(this.mRestartInputRunnable);
            }
            this.mStartInputSeq = -1;
            this.mStartInputImeId = null;
        }
        OplusInputMethodUtil.logDebug(TAG, "onStartInputResult: startInputSeq = " + startInputSeq + ", resultCode = " + resultCode + ", imeId = " + imeId);
    }

    public void onViewRootTouchEvent(ViewRootImpl rootView, MotionEvent event) {
        if (rootView != null && event != null) {
            int action = event.getAction();
            if ((action == 1 || action == 3) && this.mLastTouchDeviceId != event.getDeviceId()) {
                this.mLastTouchDeviceId = event.getDeviceId();
                OplusInputMethodManagerInternal.getInstance().updateTouchDeviceId(this.mInputMethodManager.getWrapper().getClient(), this.mLastTouchDeviceId);
            }
            if (rootView == this.mCurRootView) {
                if (action == 0 || action == 1) {
                    this.mLastTouchTime = System.currentTimeMillis();
                }
            }
        }
    }

    public void onCallShowBeforeCheckFocus(View view) {
        this.mForceNewFocusOnce = false;
        this.mStartInputFlagsByShow = 0;
        if (this.mStartInputResultCode == 15 && view != null && view.hasFocus() && view.hasWindowFocus()) {
            long touchElapsedTime = System.currentTimeMillis() - this.mLastTouchTime;
            OplusInputMethodUtil.logDebug(TAG, "onCallShowBeforeCheckFocus: touchElapsedTime = " + touchElapsedTime + " view = " + view.getClass().getName());
            if (touchElapsedTime < TIMEOUT_TOUCH_MILLIS) {
                this.mLastTouchTime = 0L;
                this.mForceNewFocusOnce = true;
                this.mStartInputFlagsByShow |= 256;
            }
        }
    }

    public int adjustStartInputFlags(View view, EditorInfo editorInfo, int flags) {
        int adjustFlags = flags;
        if (view != null && editorInfo != null && CLASS_FLUTTER_VIEW.equals(view.getClass().getName()) && editorInfo.inputType != 0) {
            adjustFlags |= 2;
            OplusInputMethodUtil.logDebug(TAG, "adjustStartInputFlags: IS_TEXT_EDITOR");
        }
        if (this.mStartInputFlagsByShow > 0) {
            adjustFlags |= this.mStartInputFlagsByShow;
            OplusInputMethodUtil.logDebug(TAG, "adjustStartInputFlags: mStartInputFlagsByShow = " + this.mStartInputFlagsByShow);
        }
        this.mStartInputFlagsByShow = 0;
        return adjustFlags;
    }

    public boolean needForceNewFocus() {
        boolean forceNewFocus = this.mForceNewFocusOnce;
        this.mForceNewFocusOnce = false;
        if (forceNewFocus) {
            OplusInputMethodUtil.logDebug(TAG, "needForceNewFocus forceNewFocus " + forceNewFocus);
        }
        return forceNewFocus;
    }

    public boolean ignoreFinishInput(int displayId) {
        View rootView = this.mCurRootView != null ? this.mCurRootView.getView() : null;
        return (rootView == null || displayId == 0 || !OplusInputMethodUtil.isMirageDisplay(rootView.getContext(), displayId)) ? false : true;
    }

    public Interpolator getAlphaInterpolator(boolean show) {
        if (!show && sScenario == 2 && this.mCurRootView != null) {
            Configuration configuration = this.mCurRootView.mContext.getResources().getConfiguration();
            if (configuration.orientation == 2) {
                return FAST_OUT_LINEAR_IN_INTERPOLATOR;
            }
            return new Interpolator() { // from class: android.view.inputmethod.InputMethodManagerExtImpl$$ExternalSyntheticLambda0
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    return InputMethodManagerExtImpl.lambda$getAlphaInterpolator$0(f);
                }
            };
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ float lambda$getAlphaInterpolator$0(float input) {
        return 1.0f;
    }

    public Interpolator getInsetsInterpolator(boolean show) {
        if (!show && sScenario == 2) {
            return FAST_OUT_LINEAR_IN_INTERPOLATOR;
        }
        return null;
    }

    public void onFlexibleTaskFrameChanged(Bundle data) {
        if (data == null) {
            return;
        }
        int scenario = data.getInt(FlexibleWindowManager.KEY_LAUNCH_TASK_SCENARIO);
        Rect embeddedFrame = (Rect) data.getParcelable(FlexibleWindowManager.KEY_TASK_FRAME);
        this.mFlexibleScale = data.getFloat(FlexibleWindowManager.KEY_LAUNCH_TASK_SCALE, 1.0f);
        if (scenario == 2 && embeddedFrame != null && !embeddedFrame.isEmpty()) {
            this.mFlexibleFrame.set(embeddedFrame);
            OplusInputMethodUtil.logDebug(TAG, " onFlexibleTaskFrameChanged: embeddedFrame=" + embeddedFrame + " mFlexibleScale = " + this.mFlexibleScale);
        } else {
            this.mFlexibleFrame.setEmpty();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class StaticExtImpl implements IInputMethodManagerExt.IStaticExt {
        private InputMethodManager mTempInputMethodManager;

        private StaticExtImpl() {
        }

        public static StaticExtImpl getInstance(Object obj) {
            return LazyHolder.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class LazyHolder {
            private static final StaticExtImpl INSTANCE = new StaticExtImpl();

            private LazyHolder() {
            }
        }

        public void logDebug(String tag, String msg) {
            OplusInputMethodUtil.logDebug(tag, msg);
        }

        public void logDebugIme(String tag, String msg) {
            OplusInputMethodUtil.logDebugIme(tag, msg);
        }

        public void logMethodCallers(String tag, String msg) {
            OplusInputMethodUtil.logMethodCallers(tag, msg);
        }

        public InputMethodManager getInstanceForDisplay(int displayId) {
            if (this.mTempInputMethodManager == null || this.mTempInputMethodManager.getDisplayId() != displayId) {
                this.mTempInputMethodManager = InputMethodManager.getInstanceForDisplay(displayId);
            }
            return this.mTempInputMethodManager;
        }
    }

    public void hookUpdateCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) {
        getZoomWindowMatrix(cursorAnchorInfo);
        getScreenMatrixForLab(cursorAnchorInfo);
    }

    public void getScreenMatrixForLab(CursorAnchorInfo cursorAnchorInfo) {
        if (sScenario != 3 || cursorAnchorInfo == null) {
            return;
        }
        OplusInputMethodUtil.logDebug(TAG, "getScreenMatrixForLab-->cursorAnchorInfo=" + cursorAnchorInfo);
        Matrix matrix = cursorAnchorInfo.getMatrix();
        float scale = getScaleForLab();
        float[] values = new float[9];
        matrix.getValues(values);
        if (values[0] > scale) {
            matrix.postScale(scale, scale);
        }
        cursorAnchorInfo.setMatrix(matrix);
    }

    private float getScaleForLab() {
        if (this.mCurRootView == null || this.mCurRootView.mContext.getResources().getConfiguration() == null) {
            return 1.0f;
        }
        Configuration config = this.mCurRootView.mContext.getResources().getConfiguration();
        int height = config.windowConfiguration.getBounds().height();
        int width = config.windowConfiguration.getBounds().width();
        DisplayInfo displayInfo = DisplayManagerGlobal.getInstance().getDisplayInfo(1);
        if (displayInfo == null || this.mCurRootView.mContext.getDisplay() == null) {
            return 1.0f;
        }
        float scale = Math.min((Math.min(displayInfo.logicalWidth, displayInfo.logicalHeight) * 1.0f) / Math.max(Math.min(height, width), 1.0f), 1.0f);
        OplusInputMethodUtil.logDebug(TAG, "getScaleForLab-->AppBounds=" + height + "x" + width + ", displayInfo=" + displayInfo.logicalHeight + "x" + displayInfo.logicalWidth + ", scale=" + scale);
        return scale;
    }
}
