package android.animation;

import android.app.ActivityThread;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AnimationMonitorExtImpl implements IAnimationMonitorExt {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int INFORMATION_TYPE_FRAME_TIMES = 0;
    private static final String LOG_TAG = "AnimationMonitorExtImpl";
    private static final int WHATSAPP_MSG = 9999;
    private boolean mAnimatorDebug = false;
    private ArrayList<Long> mFrameTimeList = null;
    private boolean mWhatsAppAnim = false;
    private WhatsappHandler mWhatsappHandler;
    private ObjectAnimator whatsAppObjectAnimator;

    public AnimationMonitorExtImpl(Object base) {
    }

    public void setAnimatorDebug(boolean animatorDebug) {
        this.mAnimatorDebug = animatorDebug;
        if (this.mAnimatorDebug && this.mFrameTimeList == null) {
            this.mFrameTimeList = new ArrayList<>();
        }
        if (!this.mAnimatorDebug && this.mFrameTimeList != null) {
            this.mFrameTimeList = null;
        }
    }

    public void hookAnimator() {
    }

    public void hookAnimationStart() {
        if (DEBUG && Trace.isTagEnabled(8L)) {
            Trace.traceBegin(8L, "AnimatorStart " + Debug.getCallers(10));
            Trace.traceEnd(8L);
        }
        if (!this.mAnimatorDebug || this.mFrameTimeList == null) {
            return;
        }
        this.mFrameTimeList.clear();
    }

    public void hookAnimationEnd() {
    }

    public void hookAfterUpdateProperty(long frameTime) {
        if (!this.mAnimatorDebug || this.mFrameTimeList == null) {
            return;
        }
        this.mFrameTimeList.add(Long.valueOf(frameTime));
    }

    public String getAnimatorDebugInformation(int type) {
        if (this.mAnimatorDebug && type == 0 && this.mFrameTimeList != null) {
            return this.mFrameTimeList.toString();
        }
        return null;
    }

    public void hookObjectAnimationStart(ObjectAnimator animator) {
        if (isWhatsappCamera(animator)) {
            if (this.mWhatsappHandler == null) {
                this.mWhatsappHandler = new WhatsappHandler(Looper.getMainLooper());
            }
            this.whatsAppObjectAnimator = animator;
            this.mWhatsAppAnim = true;
            this.mWhatsappHandler.removeMessages(WHATSAPP_MSG);
            Log.v(LOG_TAG, "removeMessages for alpha ");
        }
    }

    private boolean isWhatsappCamera(ObjectAnimator animator) {
        String currentPackageName = ActivityThread.currentPackageName();
        if (("com.whatsapp".equals(currentPackageName) || "com.whatsapp.w4b".equals(currentPackageName)) && animator.getTarget() != null && animator.getTarget().toString() != null && animator.getTarget().toString().contains("camera_progress_wrapper")) {
            return true;
        }
        return false;
    }

    public void notifyEndAnimation(ValueAnimator animator) {
        if (this.mWhatsAppAnim && (animator instanceof ObjectAnimator)) {
            endAnimation((ObjectAnimator) animator);
        }
    }

    private void endAnimation(ObjectAnimator animator) {
        try {
            if (!isWhatsappCamera(animator) || animator.getValues() == null) {
                return;
            }
            this.mWhatsAppAnim = false;
            for (int i = 0; i < animator.getValues().length; i++) {
                if ("alpha".equals(animator.getValues()[i].mPropertyName)) {
                    List<Keyframe> keyframes = animator.getValues()[i].mKeyframes.getKeyframes();
                    int keyframeCount = keyframes == null ? 0 : keyframes.size();
                    if (keyframeCount == 2) {
                        String fromAlpha = keyframes.get(0).getValue() + "";
                        String toAlpha = keyframes.get(1).getValue() + "";
                        if (Float.parseFloat(fromAlpha) == 1.0f && Float.parseFloat(toAlpha) == 0.0f && (animator.getTarget() instanceof View)) {
                            if (((View) animator.getTarget()).getAlpha() == 0.0f) {
                                if (this.mWhatsappHandler == null) {
                                    this.mWhatsappHandler = new WhatsappHandler(Looper.getMainLooper());
                                }
                                Log.v(LOG_TAG, "endObjectAnimation sendEmptyMessageDelayed ");
                                this.mWhatsappHandler.sendEmptyMessageDelayed(WHATSAPP_MSG, 500L);
                                return;
                            }
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Exception e) {
            Log.w(LOG_TAG, "endObjectAnimation exception ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class WhatsappHandler extends Handler {
        public WhatsappHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case AnimationMonitorExtImpl.WHATSAPP_MSG /* 9999 */:
                    if (AnimationMonitorExtImpl.this.whatsAppObjectAnimator != null && AnimationMonitorExtImpl.this.whatsAppObjectAnimator.getTarget() != null && (AnimationMonitorExtImpl.this.whatsAppObjectAnimator.getTarget() instanceof View)) {
                        ((View) AnimationMonitorExtImpl.this.whatsAppObjectAnimator.getTarget()).setAlpha(1.0f);
                        Log.v(AnimationMonitorExtImpl.LOG_TAG, "handleMessage for whatsapp: " + AnimationMonitorExtImpl.this.whatsAppObjectAnimator.getPropertyName());
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
