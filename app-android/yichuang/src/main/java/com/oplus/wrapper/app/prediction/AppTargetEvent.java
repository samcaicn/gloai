package com.oplus.wrapper.app.prediction;

import android.app.prediction.AppTargetEvent;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppTargetEvent {
    private final android.app.prediction.AppTargetEvent mEvent;
    public static final int ACTION_LAUNCH = getActionLaunch();
    public static final int ACTION_DISMISS = getActionDismiss();
    public static final int ACTION_PIN = getActionPin();
    public static final int ACTION_UNPIN = getActionUnpin();
    public static final int ACTION_UNDISMISS = getActionUndismiss();

    private AppTargetEvent(android.app.prediction.AppTargetEvent event) {
        this.mEvent = event;
    }

    public android.app.prediction.AppTargetEvent getAppTargetEvent() {
        return this.mEvent;
    }

    public int getAction() {
        return this.mEvent.getAction();
    }

    public String getLaunchLocation() {
        return this.mEvent.getLaunchLocation();
    }

    private static int getActionLaunch() {
        return 1;
    }

    private static int getActionDismiss() {
        return 2;
    }

    private static int getActionPin() {
        return 3;
    }

    private static int getActionUnpin() {
        return 4;
    }

    private static int getActionUndismiss() {
        return 5;
    }

    public Parcelable getParcelable() {
        return this.mEvent;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Builder {
        private final AppTargetEvent.Builder mAppTargetEventBuilder;

        public Builder(AppTarget target, int actionType) {
            this.mAppTargetEventBuilder = new AppTargetEvent.Builder(target.getAppTarget(), actionType);
        }

        public AppTargetEvent build() {
            return new AppTargetEvent(this.mAppTargetEventBuilder.build());
        }

        public Builder setLaunchLocation(String location) {
            this.mAppTargetEventBuilder.setLaunchLocation(location);
            return this;
        }
    }
}
