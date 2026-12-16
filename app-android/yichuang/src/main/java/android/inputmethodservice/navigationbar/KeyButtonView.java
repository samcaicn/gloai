package android.inputmethodservice.navigationbar;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.params.TonemapCurve;
import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.navigationbar.KeyButtonRipple;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ImageView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class KeyButtonView extends ImageView implements ButtonInterface {
    public static final float QUICKSTEP_TOUCH_SLOP_RATIO = 3.0f;
    private static final String TAG = KeyButtonView.class.getSimpleName();
    private AudioManager mAudioManager;
    private int mCode;
    private float mDarkIntensity;
    private long mDownTime;
    private boolean mGestureAborted;
    private boolean mHasOvalBg;
    private View.OnClickListener mOnClickListener;
    private final Paint mOvalBgPaint;
    private final boolean mPlaySounds;
    private final KeyButtonRipple mRipple;
    private int mTouchDownX;
    private int mTouchDownY;
    private boolean mTracking;

    public KeyButtonView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mOvalBgPaint = new Paint(3);
        this.mHasOvalBg = false;
        switch (getId()) {
            case R.id.maximize_window:
                this.mCode = 4;
                break;
            default:
                this.mCode = 0;
                break;
        }
        this.mPlaySounds = true;
        setClickable(true);
        this.mAudioManager = (AudioManager) context.getSystemService(AudioManager.class);
        this.mRipple = new KeyButtonRipple(context, this, R.dimen.notification_media_image_margin_end);
        setBackground(this.mRipple);
        setWillNotDraw(false);
        forceHasOverlappingRendering(false);
    }

    @Override // android.view.View
    public boolean isClickable() {
        return this.mCode != 0 || super.isClickable();
    }

    public void setCode(int code) {
        this.mCode = code;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.mOnClickListener = onClickListener;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        if (this.mCode != 0) {
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, null));
            if (isLongClickable()) {
                info.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, null));
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility != 0) {
            jumpDrawablesToCurrentState();
        }
    }

    public boolean performAccessibilityActionInternal(int action, Bundle arguments) {
        if (action == 16 && this.mCode != 0) {
            sendEvent(0, 0, SystemClock.uptimeMillis());
            sendEvent(1, this.mTracking ? 512 : 0);
            this.mTracking = false;
            sendAccessibilityEvent(1);
            playSoundEffect(0);
            return true;
        }
        if (action == 32 && this.mCode != 0) {
            sendEvent(0, 128);
            sendEvent(1, this.mTracking ? 512 : 0);
            this.mTracking = false;
            sendAccessibilityEvent(2);
            return true;
        }
        return super.performAccessibilityActionInternal(action, arguments);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        int action = ev.getAction();
        if (action == 0) {
            this.mGestureAborted = false;
        }
        if (this.mGestureAborted) {
            setPressed(false);
            return false;
        }
        switch (action) {
            case 0:
                this.mDownTime = SystemClock.uptimeMillis();
                setPressed(true);
                this.mTouchDownX = (int) ev.getRawX();
                this.mTouchDownY = (int) ev.getRawY();
                if (this.mCode != 0) {
                    sendEvent(0, 0, this.mDownTime);
                } else {
                    performHapticFeedback(1);
                }
                playSoundEffect(0);
                break;
            case 1:
                boolean doIt = isPressed();
                setPressed(false);
                boolean doHapticFeedback = SystemClock.uptimeMillis() - this.mDownTime > 150;
                if (doHapticFeedback) {
                    performHapticFeedback(8);
                }
                if (this.mCode != 0) {
                    if (doIt) {
                        sendEvent(1, this.mTracking ? 512 : 0);
                        this.mTracking = false;
                        sendAccessibilityEvent(1);
                        break;
                    } else {
                        sendEvent(1, 32);
                        break;
                    }
                } else if (doIt && this.mOnClickListener != null) {
                    this.mOnClickListener.onClick(this);
                    sendAccessibilityEvent(1);
                    break;
                }
                break;
            case 2:
                int x = (int) ev.getRawX();
                int y = (int) ev.getRawY();
                float slop = getQuickStepTouchSlopPx(getContext());
                if (Math.abs(x - this.mTouchDownX) > slop || Math.abs(y - this.mTouchDownY) > slop) {
                    setPressed(false);
                    break;
                }
                break;
            case 3:
                setPressed(false);
                if (this.mCode != 0) {
                    sendEvent(1, 32);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.inputmethodservice.navigationbar.ButtonInterface
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable == null) {
            return;
        }
        KeyButtonDrawable keyButtonDrawable = (KeyButtonDrawable) drawable;
        keyButtonDrawable.setDarkIntensity(this.mDarkIntensity);
        this.mHasOvalBg = keyButtonDrawable.hasOvalBg();
        if (this.mHasOvalBg) {
            this.mOvalBgPaint.setColor(keyButtonDrawable.getDrawableBackgroundColor());
        }
        this.mRipple.setType(keyButtonDrawable.hasOvalBg() ? KeyButtonRipple.Type.OVAL : KeyButtonRipple.Type.ROUNDED_RECT);
    }

    @Override // android.view.View
    public void playSoundEffect(int soundConstant) {
        if (this.mPlaySounds) {
            this.mAudioManager.playSoundEffect(soundConstant);
        }
    }

    private void sendEvent(int action, int flags) {
        sendEvent(action, flags, SystemClock.uptimeMillis());
    }

    private void sendEvent(int action, int flags, long when) {
        boolean handled;
        InputConnection ic;
        if (this.mContext instanceof InputMethodService) {
            int repeatCount = (flags & 128) != 0 ? 1 : 0;
            KeyEvent ev = new KeyEvent(this.mDownTime, when, action, this.mCode, repeatCount, 0, -1, 0, flags | 2 | 64, 257);
            int displayId = -1;
            if (getDisplay() != null) {
                displayId = getDisplay().getDisplayId();
            }
            if (displayId != -1) {
                ev.setDisplayId(displayId);
            }
            InputMethodService ims = (InputMethodService) this.mContext;
            switch (action) {
                case 0:
                    boolean handled2 = ims.onKeyDown(ev.getKeyCode(), ev);
                    this.mTracking = handled2 && ev.getRepeatCount() == 0 && (ev.getFlags() & 1073741824) != 0;
                    handled = handled2;
                    break;
                case 1:
                    handled = ims.onKeyUp(ev.getKeyCode(), ev);
                    break;
                default:
                    handled = false;
                    break;
            }
            if (!handled && (ic = ims.getCurrentInputConnection()) != null) {
                ic.sendKeyEvent(ev);
            }
        }
    }

    @Override // android.inputmethodservice.navigationbar.ButtonInterface
    public void setDarkIntensity(float darkIntensity) {
        this.mDarkIntensity = darkIntensity;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            ((KeyButtonDrawable) drawable).setDarkIntensity(darkIntensity);
            invalidate();
        }
        this.mRipple.setDarkIntensity(darkIntensity);
    }

    @Override // android.inputmethodservice.navigationbar.ButtonInterface
    public void setDelayTouchFeedback(boolean shouldDelay) {
        this.mRipple.setDelayTouchFeedback(shouldDelay);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        if (this.mHasOvalBg) {
            int d = Math.min(getWidth(), getHeight());
            canvas.drawOval(TonemapCurve.LEVEL_BLACK, TonemapCurve.LEVEL_BLACK, d, d, this.mOvalBgPaint);
        }
        super.draw(canvas);
    }

    private static float getQuickStepTouchSlopPx(Context context) {
        return ViewConfiguration.get(context).getScaledTouchSlop() * 3.0f;
    }
}
