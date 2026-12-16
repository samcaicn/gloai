package com.oplus.wrapper.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import com.oplus.wrapper.view.RemoteAnimationAdapter;
import com.oplus.wrapper.window.RemoteTransition;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ActivityOptions {
    private final android.app.ActivityOptions mActivityOptions;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnAnimationFinishedListener {
        void onAnimationFinished(long j);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnAnimationStartedListener {
        void onAnimationStarted(long j);
    }

    public ActivityOptions(android.app.ActivityOptions activityOptions) {
        this.mActivityOptions = activityOptions;
    }

    public RemoteAnimationAdapter getRemoteAnimationAdapter() {
        return new RemoteAnimationAdapter(this.mActivityOptions.getRemoteAnimationAdapter());
    }

    public static android.app.ActivityOptions makeRemoteAnimation(RemoteAnimationAdapter remoteAnimationAdapter) {
        return android.app.ActivityOptions.makeRemoteAnimation(remoteAnimationAdapter.getRemoteAnimationAdapter());
    }

    public static android.app.ActivityOptions makeRemoteAnimation(RemoteAnimationAdapter remoteAnimationAdapter, RemoteTransition remoteTransition) {
        return android.app.ActivityOptions.makeRemoteAnimation(remoteAnimationAdapter.getRemoteAnimationAdapter(), remoteTransition.getRemoteTransition());
    }

    public static android.app.ActivityOptions makeRemoteTransition(RemoteTransition remoteTransition) {
        return android.app.ActivityOptions.makeRemoteTransition(remoteTransition.getRemoteTransition());
    }

    public void setLaunchWindowingMode(int windowingMode) {
        this.mActivityOptions.setLaunchWindowingMode(windowingMode);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    static class OnAnimationStartedListenerImpl implements ActivityOptions.OnAnimationStartedListener {
        private final OnAnimationStartedListener mOnAnimationStartedListener;

        public OnAnimationStartedListenerImpl(OnAnimationStartedListener listener) {
            this.mOnAnimationStartedListener = listener;
        }

        public void onAnimationStarted(long l) {
            this.mOnAnimationStartedListener.onAnimationStarted(l);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    static class OnAnimationFinishedListenerImpl implements ActivityOptions.OnAnimationFinishedListener {
        private final OnAnimationFinishedListener mOnAnimationFinishedListener;

        public OnAnimationFinishedListenerImpl(OnAnimationFinishedListener listener) {
            this.mOnAnimationFinishedListener = listener;
        }

        public void onAnimationFinished(long l) {
            this.mOnAnimationFinishedListener.onAnimationFinished(l);
        }
    }

    public static android.app.ActivityOptions makeCustomTaskAnimation(Context context, int enterResId, int exitResId, Handler handler, OnAnimationStartedListener startedListener, OnAnimationFinishedListener finishedListener) {
        return android.app.ActivityOptions.makeCustomTaskAnimation(context, enterResId, exitResId, handler, new OnAnimationStartedListenerImpl(startedListener), new OnAnimationFinishedListenerImpl(finishedListener));
    }

    public void setRemoveWithTaskOrganizer(boolean remove) {
        this.mActivityOptions.setRemoveWithTaskOrganizer(remove);
    }

    public ActivityOptions setTransientLaunch() {
        this.mActivityOptions.setTransientLaunch();
        return this;
    }

    public android.app.ActivityOptions getActivityOptions() {
        return this.mActivityOptions;
    }

    public void setFreezeRecentTasksReordering() {
        this.mActivityOptions.setFreezeRecentTasksReordering();
    }

    public void setSourceInfo(int type, long uptimeMillis) {
        this.mActivityOptions.setSourceInfo(type, uptimeMillis);
    }

    public SourceInfo getSourceInfo() {
        return new SourceInfo(this.mActivityOptions.getSourceInfo());
    }

    public void setLaunchCookie(IBinder launchCookie) {
        this.mActivityOptions.setLaunchCookie(launchCookie);
    }

    public void setPendingIntentLaunchFlags(int flags) {
        this.mActivityOptions.setPendingIntentLaunchFlags(flags);
    }

    public void setAvoidMoveToFront() {
        this.mActivityOptions.setAvoidMoveToFront();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SourceInfo {
        public static final int TYPE_LAUNCHER = getTypeLauncher();
        public static final int TYPE_RECENTS_ANIMATION = getTypeRecentsAnimation();
        private final ActivityOptions.SourceInfo mTarget;

        public SourceInfo(ActivityOptions.SourceInfo sourceInfo) {
            this.mTarget = sourceInfo;
        }

        private static int getTypeLauncher() {
            return 1;
        }

        private static int getTypeRecentsAnimation() {
            return 4;
        }
    }
}
