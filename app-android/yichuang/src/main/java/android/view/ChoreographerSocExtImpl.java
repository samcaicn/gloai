package android.view;

import android.os.Handler;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ChoreographerSocExtImpl implements IChoreographerSocExt {
    Choreographer mChoreographer;
    FrameScenario mFrameScenario = new FrameScenario();

    public ChoreographerSocExtImpl(Object service) {
        this.mChoreographer = (Choreographer) service;
    }

    @Override // android.view.IChoreographerSocExt
    public void setFrameInterval(long mFrameIntervalNanos) {
    }

    @Override // android.view.IChoreographerSocExt
    public boolean hookScheduleFrameLocked(boolean USE_VSYNC, Handler handler, long mFrameIntervalNanos) {
        return USE_VSYNC;
    }

    @Override // android.view.IChoreographerSocExt
    public long getFrameDelay(long frameDelay, long lastFrameTimeNanos) {
        return frameDelay;
    }

    @Override // android.view.IChoreographerSocExt
    public void setMotionEventInfo(int motionEventType, int touchMoveNum) {
    }

    @Override // android.view.IChoreographerSocExt
    public void setIsDoFrameProcessing(boolean isDoFrameProcessing) {
    }

    @Override // android.view.IChoreographerSocExt
    public void setUITaskStatus(boolean isUITask) {
    }

    @Override // android.view.IChoreographerSocExt
    public void setVsyncTime(long timestampNanos) {
    }

    @Override // android.view.IChoreographerSocExt
    public void setIsVsyncScheduled(boolean isVsyncScheduled) {
    }

    @Override // android.view.IChoreographerSocExt
    public void setScheduleVsync(boolean isscheduleVsync) {
    }

    @Override // android.view.IChoreographerSocExt
    public void hookDoFramePerfHint(long j, boolean z) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(0).setBoostStatus(!z ? 1 : 0).setFrameId(j));
    }

    @Override // android.view.IChoreographerSocExt
    public void hookDoFramePerfHint(long j, boolean z, long j2, long j3) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(0).setBoostStatus(!z ? 1 : 0).setFrameId(j).setVsyncWakeupTime(j2).setVsyncDeadline(j3));
    }

    @Override // android.view.IChoreographerSocExt
    public void hookDoCallbackPerfHint(int i, boolean z) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(1).setBoostStatus(!z ? 1 : 0).setFrameStep(i));
    }

    @Override // android.view.IChoreographerSocExt
    public void checkAndSetFrameInterval(long frameIntervalNanos) {
    }

    @Override // android.view.IChoreographerSocExt
    public void hookRequestVsyncHint() {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(2).setBoostStatus(1));
    }
}
