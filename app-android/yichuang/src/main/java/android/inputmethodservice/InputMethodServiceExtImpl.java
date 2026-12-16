package android.inputmethodservice;

import android.R;
import android.common.OplusFeatureCache;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.graphics.Region;
import android.inputmethodservice.IInputMethodServiceExt;
import android.inputmethodservice.InputMethodService;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.OplusInputMethodManagerInternal;
import com.android.internal.inputmethod.IInputMethod;
import com.android.internal.inputmethod.IRemoteInputConnection;
import com.google.android.collect.Sets;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.font.IOplusFontManager;
import com.oplus.uifirst.IOplusUIFirstManager;
import com.oplus.util.OplusInputMethodUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputMethodServiceExtImpl implements IInputMethodServiceExt {
    private static final String ACTION_DISPLAY = "synergy.display";
    private static final long DELAY_DISABLE_UX_MILLIS = 500;
    private static final int KEYBOARD_PREVENT_TOUCH_DEFAULT = -1;
    private static final int KEYBOARD_PREVENT_TOUCH_ON = 1;
    private static final String KEY_DISPLAY_ID = "displayId";
    private static final String KEY_HIDE_NAVIGATIONBAR_ENABLE = "hide_navigationbar_enable";
    private static final String KEY_SYSTEM_FOLDING_MODE_KEYS = "oplus_system_folding_mode";
    private static final int SYSTEM_FOLDING_MODE_CLOSE = 0;
    private static final int SYSTEM_FOLDING_MODE_OPEN = 1;
    private static final String TAG = "InputMethodServiceExtImpl";
    private static final int VALUE_HARD_KEYBOARD_AVAILABLE = 1;
    private static final int VALUE_HARD_KEYBOARD_UNAVAILABLE = 0;
    private static final int VALUE_KEYBOARD_POSITION_RAISE = 1;
    private static final int VALUE_KEYBOARD_QUICK_SWITCH_OPEN = 1;
    private static final int VALUE_NAVIGATIONBAR_GESTURE = 2;
    private static final int VALUE_NAVIGATIONBAR_GESTURE_SIDE = 3;
    private static final int VALUE_SWIPE_SIDE_GESTURE_BAR_TYPE_HIDE = 1;
    private static final int VALUE_SWIPE_SIDE_GESTURE_BAR_TYPE_SUSPEND = 0;
    private int mContentHeight;
    private int mContentTopInsets;
    private Context mContext;
    private int mCorrectTopInsets;
    private boolean mDefaultDisplay;
    private int mFoldingMode;
    private int mFullNavHeight;
    private int mHalfNavHeight;
    private boolean mHardKeyboardAvailable;
    private boolean mHasShownOnce;
    private OplusInputMethodCompatUtils mInputMethodCompatUtils;
    private final InputMethodService mInputMethodService;
    private EditorInfo mInvaldiateEditorInfo;
    private IRemoteInputConnection mInvaldiateInputConnection;
    private int mInvaldiateSessionId;
    private boolean mIsExpRom;
    private int mKeyboardPosition;
    private int mKeyboardPreventTouch;
    private int mKeyboardQuickSwitch;
    private boolean mKeyboardRaise;
    private EditorInfo mLastEditorInfo;
    private List<Rect> mLastExclusionRects;
    private int mLastOrientation;
    private int mMaxFloatingHeight;
    private int mMinFloatingHeight;
    private boolean mNavBarGesture;
    private boolean mNavBarHidden;
    private int mNavHeight;
    private WeakReference<View> mNavigationBarFrame;
    private boolean mSupportFloating;
    private boolean mUxEnable;
    private static final String KEY_KEYBOARD_PREVENT_TOUCH = "keyboard_prevent_touch";
    private static final Uri URI_KEYBOARD_PREVENT_TOUCH = Settings.Secure.getUriFor(KEY_KEYBOARD_PREVENT_TOUCH);
    private static final Uri URI_SYSTEM_FOLDING_MODE_KEYS = Settings.Global.getUriFor("oplus_system_folding_mode");
    private static final String KEY_KEYBOARD_POSITION = "keyboard_position";
    private static final Uri URI_KEYBOARD_POSITION = Settings.Secure.getUriFor(KEY_KEYBOARD_POSITION);
    private static final String KEY_KEYBOARD_QUICK_SWITCH = "keyboard_quick_switch";
    private static final Uri URI_KEYBOARD_QUICK_SWITCH = Settings.Secure.getUriFor(KEY_KEYBOARD_QUICK_SWITCH);
    private static final Uri URI_HIDE_NAVIGATIONBAR_ENABLE = Settings.Secure.getUriFor("hide_navigationbar_enable");
    private static final String KEY_SWIPE_SIDE_GESTURE_BAR_TYPE = "gesture_side_hide_bar_prevention_enable";
    private static final Uri URI_SWIPE_SIDE_GESTURE_BAR_TYPE = Settings.Secure.getUriFor(KEY_SWIPE_SIDE_GESTURE_BAR_TYPE);
    private static final String KEY_HARD_KEYBOARD_AVAILABLE = "hard_keyboard_available";
    private static final Uri URI_HARD_KEYBOARD_AVAILABLE = Settings.Global.getUriFor(KEY_HARD_KEYBOARD_AVAILABLE);
    private static final Set<String> NEED_FULLSCREEN_MODE_PACKAGES = Sets.newArraySet(new String[]{"com.coloros.note"});
    private int[] mTempLocation = new int[2];
    private StringBuilder mTempString = new StringBuilder();
    private KeyboardMode mKeyboardMode = KeyboardMode.FLOATING;
    private OplusInputMethodServiceInternal mServiceInternal = OplusInputMethodServiceInternal.getInstance();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum KeyboardMode {
        NORMAL,
        FLOATING,
        FULLSCREEN;

        boolean isFloating() {
            return this == FLOATING;
        }
    }

    public InputMethodServiceExtImpl(Object base) {
        this.mInputMethodService = (InputMethodService) base;
        this.mServiceInternal.init(this.mInputMethodService, this);
        updateDebugToClass();
    }

    private void updateDebugToClass() {
        OplusInputMethodUtil.updateDebugToClass(InputMethodService.class);
    }

    public void setInputMethodUxEnabled(final boolean enabled, final String reason) {
        if (enabled || enabled != this.mUxEnable) {
            if (!enabled && this.mInputMethodService.mInputFrame != null) {
                this.mInputMethodService.mInputFrame.postDelayed(new Runnable() { // from class: android.inputmethodservice.InputMethodServiceExtImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InputMethodServiceExtImpl.this.lambda$setInputMethodUxEnabled$0(enabled, reason);
                    }
                }, DELAY_DISABLE_UX_MILLIS);
            } else {
                lambda$setInputMethodUxEnabled$0(enabled, reason);
            }
        }
    }

    public void onInsetsComputed(InputMethodService.Insets insets) {
        onConfigurationChanged(this.mContext.getResources().getConfiguration());
        this.mTempString.setLength(0);
        this.mTempString.append("onInsetsComputed insets: ").append(insets.contentTopInsets).append(" ").append(insets.visibleTopInsets).append(" ").append(insets.touchableInsets).append(" ").append(insets.touchableRegion);
        View decorView = this.mInputMethodService.getWindow().getWindow().getDecorView();
        decorView.getLocationOnScreen(this.mTempLocation);
        int decorBottom = this.mTempLocation[1] + decorView.getHeight();
        this.mTempString.append(", decorView: ").append(Arrays.toString(this.mTempLocation)).append(" ").append(decorView.getWidth()).append("-").append(decorView.getHeight());
        View contentView = decorView.findViewById(R.id.content);
        contentView.getLocationInWindow(this.mTempLocation);
        int contentBottom = this.mTempLocation[1] + contentView.getHeight();
        this.mTempString.append(", contentView: ").append(Arrays.toString(this.mTempLocation)).append(" ").append(contentView.getWidth()).append("-").append(contentView.getHeight());
        View inputFrame = this.mInputMethodService.mInputFrame;
        if (inputFrame.getVisibility() == 0) {
            inputFrame.getLocationInWindow(this.mTempLocation);
            this.mTempString.append(", inputFrame: ").append(Arrays.toString(this.mTempLocation)).append(" ").append(inputFrame.getWidth()).append("-").append(inputFrame.getHeight());
        }
        boolean isShowing = this.mInputMethodService.getWindow().isShowing();
        boolean isExtractShown = this.mInputMethodService.isExtractViewShown();
        this.mHasShownOnce |= isShowing;
        this.mContentHeight = contentBottom - insets.contentTopInsets;
        this.mTempString.append("\nonInsetsComputed isShowing = ").append(isShowing).append(", isExtractShown = ").append(isExtractShown).append(", mSupportFloating = ").append(this.mSupportFloating).append(", mContentHeight = ").append(this.mContentHeight).append("(").append(this.mMinFloatingHeight).append("-").append(this.mMaxFloatingHeight).append(")");
        KeyboardMode keyboardMode = KeyboardMode.NORMAL;
        if (!isShowing) {
            keyboardMode = this.mKeyboardMode;
        } else if (isExtractShown) {
            keyboardMode = KeyboardMode.FULLSCREEN;
        } else if (this.mSupportFloating && this.mDefaultDisplay && this.mContentHeight < this.mMaxFloatingHeight) {
            Region region = calculateTouchableRegion(insets, decorView, inputFrame);
            this.mTempString.append(", region = ").append(region);
            if (this.mContentHeight <= this.mMinFloatingHeight || region.isEmpty() || region.getBounds().width() < decorView.getWidth()) {
                keyboardMode = KeyboardMode.FLOATING;
            }
        }
        this.mTempString.append(", mKeyboardMode = ").append(this.mKeyboardMode).append("->").append(keyboardMode);
        boolean keyboardModeChanged = this.mKeyboardMode != keyboardMode;
        if (keyboardModeChanged) {
            this.mKeyboardMode = keyboardMode;
            updateNavHeight(isShowing);
        }
        View navigationBarBackground = decorView.findViewById(R.id.navigationBarBackground);
        if (navigationBarBackground != null) {
            navigationBarBackground.setAlpha(this.mKeyboardMode.isFloating() ? 0.0f : 1.0f);
        }
        int correctTopInsets = insets.contentTopInsets;
        boolean decorFitsSystemWindows = this.mInputMethodService.getWindow().getWindow().decorFitsSystemWindows();
        if (!this.mHasShownOnce) {
            correctTopInsets = decorBottom;
        } else if (this.mNavBarGesture) {
            if (isExtractShown) {
                correctTopInsets = decorView.getHeight();
            } else if (this.mKeyboardMode.isFloating()) {
                correctTopInsets = decorView.getHeight();
            } else if (decorFitsSystemWindows) {
                correctTopInsets = (decorView.getHeight() - this.mNavHeight) - this.mContentHeight;
            }
        }
        this.mTempString.append("\nonInsetsComputed").append(" mHasShownOnce = ").append(this.mHasShownOnce).append(", mNavBarGesture = ").append(this.mNavBarGesture).append(", decorFitsSystemWindows = ").append(decorFitsSystemWindows).append(", correctTopInsets = ").append(this.mCorrectTopInsets).append("->").append(correctTopInsets);
        if (keyboardModeChanged || this.mContentTopInsets != insets.contentTopInsets || this.mCorrectTopInsets != correctTopInsets) {
            OplusInputMethodUtil.logDebugIme(TAG, this.mTempString.toString());
        }
        this.mContentTopInsets = insets.contentTopInsets;
        this.mCorrectTopInsets = correctTopInsets;
        insets.contentTopInsets = correctTopInsets;
        if (insets.visibleTopInsets > 0) {
            insets.visibleTopInsets += correctTopInsets - this.mContentTopInsets;
        }
    }

    public void hookOnColorChange(Uri uri) {
        if (URI_KEYBOARD_POSITION.equals(uri)) {
            updateKeyboardPosition();
            updateKeyboardRaise();
            return;
        }
        if (URI_KEYBOARD_QUICK_SWITCH.equals(uri)) {
            updateQuickSwitch();
            return;
        }
        if (URI_KEYBOARD_PREVENT_TOUCH.equals(uri)) {
            updatePreventTouch();
            return;
        }
        if (URI_SYSTEM_FOLDING_MODE_KEYS.equals(uri)) {
            updateFoldingMode();
            updateKeyboardRaise();
            attachInfoToEditorInfo(this.mInputMethodService.mInputEditorInfo);
        } else if (URI_HIDE_NAVIGATIONBAR_ENABLE.equals(uri)) {
            updateNavBarGesture();
            updateKeyboardRaise();
        } else if (URI_SWIPE_SIDE_GESTURE_BAR_TYPE.equals(uri)) {
            updateNavBarGesture();
            updateNavHeight(true);
        } else if (URI_HARD_KEYBOARD_AVAILABLE.equals(uri)) {
            updateHardKeyboardAvailable(true);
        }
    }

    public void hookOnCreate(ContentObserver settingObserver, Context context) {
        this.mContext = context;
        ((IOplusFontManager) OplusFeatureCache.getOrCreate(IOplusFontManager.DEFAULT, new Object[0])).setIMEFlag(true);
        this.mIsExpRom = !OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.inputmethod.cn");
        this.mDefaultDisplay = context.getDisplayId() == 0;
        this.mLastOrientation = context.getResources().getConfiguration().orientation;
        this.mInputMethodCompatUtils = new OplusInputMethodCompatUtils(context);
        this.mHalfNavHeight = this.mInputMethodCompatUtils.getHalfNavHeight();
        this.mFullNavHeight = this.mInputMethodCompatUtils.getFullNavHeight();
        this.mSupportFloating = this.mInputMethodCompatUtils.supportFloating();
        this.mMinFloatingHeight = this.mInputMethodCompatUtils.getMinFloatingHeight();
        this.mMaxFloatingHeight = this.mInputMethodCompatUtils.getMaxFloatingHeight();
        Map<String, String> clonedValues = null;
        if (context.getUserId() != 0) {
            ArrayList<String> keys = new ArrayList<>();
            keys.add(KEY_KEYBOARD_POSITION);
            keys.add(KEY_KEYBOARD_QUICK_SWITCH);
            keys.add(KEY_KEYBOARD_PREVENT_TOUCH);
            keys.add("hide_navigationbar_enable");
            keys.add(KEY_SWIPE_SIDE_GESTURE_BAR_TYPE);
            clonedValues = OplusInputMethodManagerInternal.getInstance().getClonedSecureValues(keys, context.getUserId());
            OplusInputMethodUtil.logDebugIme(TAG, "getClonedSecureValues: " + clonedValues);
        }
        if (clonedValues == null) {
            registerContentObserver(URI_KEYBOARD_POSITION, settingObserver);
            updateKeyboardPosition();
            registerContentObserver(URI_KEYBOARD_QUICK_SWITCH, settingObserver);
            updateQuickSwitch();
            registerContentObserver(URI_KEYBOARD_PREVENT_TOUCH, settingObserver);
            updatePreventTouch();
            registerContentObserver(URI_HIDE_NAVIGATIONBAR_ENABLE, settingObserver);
            registerContentObserver(URI_SWIPE_SIDE_GESTURE_BAR_TYPE, settingObserver);
            updateNavBarGesture();
        } else {
            updateClonedValues(clonedValues);
        }
        registerContentObserver(URI_SYSTEM_FOLDING_MODE_KEYS, settingObserver);
        updateFoldingMode();
        registerContentObserver(URI_HARD_KEYBOARD_AVAILABLE, settingObserver);
        updateHardKeyboardAvailable(false);
        updateKeyboardRaise();
    }

    public void hookOnDestroy() {
        this.mServiceInternal.destroy();
    }

    public void configDebug(String[] args) {
        if (OplusInputMethodUtil.dynamicallyConfigDebugByDumpArgs(args, "ims")) {
            updateDebugToClass();
        }
    }

    public void updateExclusionRects(List<Rect> exclusionRects) {
        boolean shouldPreventTouch;
        if (exclusionRects != null && exclusionRects.size() > 0) {
            if (this.mKeyboardPreventTouch == -1) {
                shouldPreventTouch = this.mIsExpRom;
            } else {
                shouldPreventTouch = this.mKeyboardPreventTouch == 1;
            }
            if (this.mNavBarGesture) {
                View rootView = this.mInputMethodService.mInputFrame.getRootView();
                Rect rect = exclusionRects.get(0);
                exclusionRects.clear();
                if (shouldPreventTouch) {
                    exclusionRects.add(new Rect(0, rect.top, this.mInputMethodCompatUtils.getMaxSideGestureWidth(), rootView.getHeight() - this.mInputMethodCompatUtils.getBottomGestureHeight()));
                    exclusionRects.add(new Rect(rootView.getWidth() - this.mInputMethodCompatUtils.getMaxSideGestureWidth(), rect.top, rootView.getWidth(), rootView.getHeight() - this.mInputMethodCompatUtils.getBottomGestureHeight()));
                } else {
                    exclusionRects.add(new Rect(this.mInputMethodCompatUtils.getSideGestureWidth(), rect.top, this.mInputMethodCompatUtils.getMaxSideGestureWidth(), rootView.getHeight() - this.mInputMethodCompatUtils.getBottomGestureHeight()));
                    exclusionRects.add(new Rect(rootView.getWidth() - this.mInputMethodCompatUtils.getMaxSideGestureWidth(), rect.top, rootView.getWidth() - this.mInputMethodCompatUtils.getSideGestureWidth(), rootView.getHeight() - this.mInputMethodCompatUtils.getBottomGestureHeight()));
                }
            }
            if (!exclusionRects.equals(this.mLastExclusionRects)) {
                this.mLastExclusionRects = exclusionRects;
                OplusInputMethodUtil.logDebugIme(TAG, "updateExclusionRects " + this.mLastExclusionRects);
            }
        }
    }

    public boolean isFoldDisplayOpen() {
        return this.mFoldingMode == 1;
    }

    public boolean isShouldUseLandImeForPs(EditorInfo editorInfo) {
        if (editorInfo != null && editorInfo.extras != null) {
            int scenes = editorInfo.extras.getInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES);
            OplusInputMethodUtil.logDebug(TAG, "isShouldUseLandImeForPs scenes = " + scenes);
            if ((scenes & 32) != 0) {
                return true;
            }
            return (scenes & 2) != 0 && NEED_FULLSCREEN_MODE_PACKAGES.contains(editorInfo.packageName);
        }
        return false;
    }

    public void onEditorInfoUpdate(EditorInfo editorInfo) {
        if (editorInfo != null) {
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            if (this.mLastEditorInfo != null && this.mLastEditorInfo.extras != null && !editorInfo.extras.containsKey(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES)) {
                int lastScenes = this.mLastEditorInfo.extras.getInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES);
                editorInfo.extras.putInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES, lastScenes);
                OplusInputMethodUtil.logDebug(TAG, "onEditorInfoUpdate restore scenes = " + lastScenes);
            }
        }
        this.mLastEditorInfo = editorInfo;
        if (OplusInputMethodUtil.isDebug() && editorInfo != null) {
            if ((editorInfo.imeOptions & 33554432) != 0) {
                OplusInputMethodUtil.logDebug(TAG, "onEditorInfoUpdate attribute contains IME_FLAG_NO_FULLSCREEN");
            }
            if ((editorInfo.imeOptions & 268435456) != 0) {
                OplusInputMethodUtil.logDebug(TAG, "onEditorInfoUpdate attribute contains IME_FLAG_NO_EXTRACT_UI");
            }
            if ((editorInfo.internalImeOptions & 1) != 0) {
                OplusInputMethodUtil.logDebug(TAG, "onEditorInfoUpdate attribute contains IME_INTERNAL_FLAG_APP_WINDOW_PORTRAIT");
            }
            int scenes = editorInfo.extras.getInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES);
            OplusInputMethodUtil.logDebug(TAG, "onEditorInfoUpdate scenes = " + scenes);
        }
    }

    public void updateNavigationBarOnShown(View navigationBarFrame) {
        if (this.mNavBarGesture && navigationBarFrame != null) {
            OplusInputMethodUtil.logDebugIme(TAG, "updateNavigationBarOnShown mNavHeight:" + this.mNavHeight + " mHalfNavHeight:" + this.mHalfNavHeight);
            navigationBarFrame.setVisibility(this.mNavHeight > this.mHalfNavHeight ? 0 : 4);
            if (this.mNavigationBarFrame == null || this.mNavigationBarFrame.get() != navigationBarFrame) {
                this.mNavigationBarFrame = new WeakReference<>(navigationBarFrame);
            }
        }
    }

    public void updateNavTouchableRect(Rect rect) {
        if (this.mNavBarGesture && rect != null && this.mKeyboardMode.isFloating()) {
            rect.top = rect.bottom;
        }
    }

    public int updateNavButtonFlags(int navButtonFlags) {
        if (this.mKeyboardQuickSwitch != 1 && (navButtonFlags & 2) != 0) {
            OplusInputMethodUtil.logDebugIme(TAG, "updateNavButtonFlags: hide switcher, mKeyboardQuickSwitch = " + this.mKeyboardQuickSwitch);
            return navButtonFlags & (-3);
        }
        return navButtonFlags;
    }

    public void updateExtractViewStyle(View extractFrame) {
        try {
            OplusExtractViewHelper.updateExtractViewStyle(extractFrame);
        } catch (Exception e) {
            OplusInputMethodUtil.logException(TAG, "updateExtractViewStyle", e);
        }
    }

    public void appPrivateCommand(String action, Bundle data) {
        if (ACTION_DISPLAY.equals(action)) {
            int displayId = data.getInt(KEY_DISPLAY_ID);
            this.mInputMethodService.updateDisplay(displayId);
            OplusInputMethodUtil.logDebug(TAG, "updateDisplay " + displayId);
        }
    }

    public void onConfigurationChanged(Configuration newConfig) {
        if (newConfig.orientation != this.mLastOrientation) {
            this.mLastOrientation = newConfig.orientation;
            OplusInputMethodUtil.logDebug(TAG, "onConfigurationChanged: mLastOrientation = " + this.mLastOrientation);
            updateKeyboardRaise();
        }
    }

    public boolean shouldShowImeWithHardKeyboard() {
        return !this.mHardKeyboardAvailable;
    }

    public int getNavHeight() {
        return this.mNavHeight;
    }

    public void onInvalidateInput(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) {
        if (editorInfo != null && inputConnection != null) {
            this.mInvaldiateSessionId = sessionId;
            this.mInvaldiateEditorInfo = editorInfo;
            this.mInvaldiateInputConnection = inputConnection;
        }
    }

    public InputConnection onDispatchStartInput(InputConnection inputConnection, IInputMethod.StartInputParams params) {
        InputConnection result = inputConnection;
        if (this.mInvaldiateInputConnection != null && this.mInvaldiateEditorInfo != null && (inputConnection instanceof RemoteInputConnection) && params != null) {
            RemoteInputConnection ric = (RemoteInputConnection) inputConnection;
            if (ric.isSameConnection(this.mInvaldiateInputConnection)) {
                params.editorInfo = this.mInvaldiateEditorInfo;
                params.editorInfo.makeCompatible(this.mInputMethodService.getApplicationInfo().targetSdkVersion);
                OplusInputMethodUtil.logDebug(TAG, "onDispatchStartInput: replace sessionId = " + this.mInvaldiateSessionId);
                result = new RemoteInputConnection(ric, this.mInvaldiateSessionId);
            }
        }
        this.mInvaldiateEditorInfo = null;
        this.mInvaldiateInputConnection = null;
        return result;
    }

    private void attachInfoToEditorInfo(EditorInfo editorInfo) {
        int flags;
        if (editorInfo != null && editorInfo.extras != null) {
            int flags2 = editorInfo.extras.getInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES);
            if (this.mFoldingMode == 1) {
                flags = flags2 | 16;
            } else {
                flags = flags2 & (-17);
            }
            OplusInputMethodUtil.logDebug(TAG, "attachInfoToEditorInfo: folding mode = " + this.mFoldingMode);
            editorInfo.extras.putInt(OplusInputMethodUtil.KEY_INPUT_METHOD_SCENES, flags);
        }
    }

    private void registerContentObserver(Uri uri, ContentObserver contentObserver) {
        this.mContext.getContentResolver().registerContentObserver(uri, false, contentObserver);
    }

    private void updateClonedValues(Map<String, String> clonedValue) {
        if (clonedValue != null) {
            boolean z = true;
            this.mKeyboardPosition = getIntFromString(clonedValue.get(KEY_KEYBOARD_POSITION), 1);
            OplusInputMethodUtil.logDebug(TAG, "updateClonedValues: mKeyboardPosition = " + this.mKeyboardPosition);
            this.mKeyboardQuickSwitch = getIntFromString(clonedValue.get(KEY_KEYBOARD_QUICK_SWITCH), 1);
            OplusInputMethodUtil.logDebug(TAG, "updateClonedValues: mKeyboardQuickSwitch = " + this.mKeyboardQuickSwitch);
            this.mKeyboardPreventTouch = getIntFromString(clonedValue.get(KEY_KEYBOARD_PREVENT_TOUCH), -1);
            OplusInputMethodUtil.logDebug(TAG, "updateClonedValues: mKeyboardPreventTouch = " + this.mKeyboardPreventTouch);
            int navigationBarState = getIntFromString(clonedValue.get("hide_navigationbar_enable"), 0);
            int sideGestureHideState = getIntFromString(clonedValue.get(KEY_SWIPE_SIDE_GESTURE_BAR_TYPE), 0);
            this.mNavBarGesture = navigationBarState == 2 || navigationBarState == 3;
            if ((navigationBarState != 3 || sideGestureHideState != 1) && navigationBarState != 2) {
                z = false;
            }
            this.mNavBarHidden = z;
            OplusInputMethodUtil.logDebug(TAG, "updateClonedValues: mNavBarGesture = " + this.mNavBarGesture + ", mNavBarHidden = " + this.mNavBarHidden);
        }
    }

    private void updateKeyboardPosition() {
        this.mKeyboardPosition = Settings.Secure.getInt(this.mContext.getContentResolver(), KEY_KEYBOARD_POSITION, 1);
        OplusInputMethodUtil.logDebug(TAG, "updateKeyboardPosition: mKeyboardPosition = " + this.mKeyboardPosition);
    }

    private void updateQuickSwitch() {
        this.mKeyboardQuickSwitch = Settings.Secure.getInt(this.mContext.getContentResolver(), KEY_KEYBOARD_QUICK_SWITCH, 1);
        OplusInputMethodUtil.logDebug(TAG, "updateQuickSwitch: mKeyboardQuickSwitch = " + this.mKeyboardQuickSwitch);
    }

    private void updateFoldingMode() {
        this.mFoldingMode = Settings.Global.getInt(this.mInputMethodService.getContentResolver(), "oplus_system_folding_mode", 0);
        OplusInputMethodUtil.logDebug(TAG, "updateFoldingMode: mFoldingMode = " + this.mFoldingMode);
    }

    private void updatePreventTouch() {
        this.mKeyboardPreventTouch = Settings.Secure.getInt(this.mInputMethodService.getContentResolver(), KEY_KEYBOARD_PREVENT_TOUCH, -1);
        OplusInputMethodUtil.logDebug(TAG, "updatePreventTouch: mKeyboardPreventTouch = " + this.mKeyboardPreventTouch);
    }

    private void updateNavBarGesture() {
        int navigationBarState = Settings.Secure.getInt(this.mInputMethodService.getContentResolver(), "hide_navigationbar_enable", 0);
        int sideGestureHideState = Settings.Secure.getInt(this.mInputMethodService.getContentResolver(), KEY_SWIPE_SIDE_GESTURE_BAR_TYPE, 0);
        this.mNavBarGesture = navigationBarState == 2 || navigationBarState == 3;
        this.mNavBarHidden = (navigationBarState == 3 && sideGestureHideState == 1) || navigationBarState == 2;
        OplusInputMethodUtil.logDebug(TAG, "updateNavBarGesture: mNavBarGesture = " + this.mNavBarGesture + ", mNavBarHidden = " + this.mNavBarHidden);
    }

    private void updateKeyboardRaise() {
        if (this.mNavBarGesture) {
            boolean z = false;
            boolean isPositionRaise = this.mKeyboardPosition == 1;
            boolean isFoldDisplayOpen = isFoldDisplayOpen();
            boolean isPortrait = this.mLastOrientation == 1;
            boolean isRemapDisplayDisabled = OplusInputMethodUtil.isRemapDisplayDisabled();
            if (isPositionRaise && (isPortrait || (isFoldDisplayOpen && !isRemapDisplayDisabled))) {
                z = true;
            }
            this.mKeyboardRaise = z;
            OplusInputMethodUtil.logDebugIme(TAG, "updateKeyboardRaise: mKeyboardRaise = " + this.mKeyboardRaise + ", isPositionRaise = " + isPositionRaise + ", isPortrait = " + isPortrait + ", isRemapDisplayDisabled = " + isRemapDisplayDisabled + ", isFoldDisplayOpen = " + isFoldDisplayOpen);
            updateNavHeight(true);
        }
    }

    private void updateNavHeight(boolean requestFitSystemWindows) {
        View navigationBarFrame;
        if (this.mNavBarGesture) {
            int navHeight = this.mFullNavHeight;
            if (!this.mDefaultDisplay || (this.mNavBarHidden && this.mKeyboardMode.isFloating())) {
                navHeight = 0;
            } else if (this.mKeyboardMode.isFloating() || !this.mKeyboardRaise) {
                navHeight = this.mHalfNavHeight;
            }
            boolean heightChanged = navHeight != this.mNavHeight;
            this.mNavHeight = navHeight;
            if (heightChanged) {
                OplusInputMethodUtil.logDebug(TAG, "updateNavHeight: mDefaultDisplay = " + this.mDefaultDisplay + ", mKeyboardRaise = " + this.mKeyboardRaise + ", mNavBarHidden = " + this.mNavBarHidden + ", mKeyboardMode = " + this.mKeyboardMode + ", navHeight = " + navHeight);
                if (this.mNavigationBarFrame != null && (navigationBarFrame = this.mNavigationBarFrame.get()) != null) {
                    updateNavigationBarOnShown(navigationBarFrame);
                }
                if (requestFitSystemWindows) {
                    View decorView = this.mInputMethodService.getWindow().getWindow().getDecorView();
                    ViewRootImpl viewRoot = decorView == null ? null : decorView.getViewRootImpl();
                    if (viewRoot != null) {
                        viewRoot.getInsetsController().setImeCaptionBarInsetsHeight(navHeight);
                        OplusInputMethodUtil.logDebug(TAG, "requestFitSystemWindows");
                    }
                }
            }
        }
    }

    private void updateHardKeyboardAvailable(boolean resetState) {
        int value = Settings.Global.getInt(this.mInputMethodService.getContentResolver(), KEY_HARD_KEYBOARD_AVAILABLE, 0);
        this.mHardKeyboardAvailable = value == 1;
        OplusInputMethodUtil.slogDebug(TAG, "updateHardKeyboardAvailable: mHardKeyboardAvailable = " + this.mHardKeyboardAvailable + ", resetState = " + resetState);
        if (resetState) {
            this.mInputMethodService.getWrapper().resetStateForNewConfiguration();
        }
    }

    private Region calculateTouchableRegion(InputMethodService.Insets insets, View decorView, View inputFrame) {
        Region region = new Region();
        if (insets.touchableInsets == 3) {
            region.set(insets.touchableRegion);
        } else if (inputFrame.getVisibility() == 0) {
            inputFrame.getLocationInWindow(this.mTempLocation);
            Rect rect = new Rect(this.mTempLocation[0], this.mTempLocation[1], this.mTempLocation[0] + inputFrame.getWidth(), this.mTempLocation[1] + inputFrame.getHeight());
            if (insets.touchableInsets == 1) {
                rect.top = insets.contentTopInsets;
            } else if (insets.touchableInsets == 2) {
                rect.top = insets.visibleTopInsets;
            }
            region.set(rect);
        }
        region.op(decorView.getLeft(), decorView.getTop(), decorView.getRight(), decorView.getBottom(), Region.Op.INTERSECT);
        return region;
    }

    private int getIntFromString(String value, int defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: setInputMethodUxEnabledInner, reason: merged with bridge method [inline-methods] */
    public void lambda$setInputMethodUxEnabled$0(boolean enabled, String reason) {
        if (enabled || !this.mInputMethodService.mWindowVisible) {
            ((IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0])).setBinderThreadUxFlag(-1, 1);
            OplusInputMethodManagerInternal.getInstance().setInputMethodUxEnabled(this.mContext.getPackageName(), enabled, reason);
            ((IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0])).setBinderThreadUxFlag(-1, 0);
            this.mUxEnable = enabled;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class StaticExtImpl implements IInputMethodServiceExt.IStaticExt {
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

        public void setAsyncBinderUxEnabled(boolean z, String str) {
            OplusInputMethodUtil.logDebugIme(InputMethodServiceExtImpl.TAG, "setAsyncBinderUxEnabled: " + z + ", reason = " + str);
            ((IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0])).setBinderThreadUxFlag(-1, z ? 1 : 0);
        }
    }
}
