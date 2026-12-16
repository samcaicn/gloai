package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RemoteAnimationDefinition {
    android.view.RemoteAnimationDefinition mRemoteAnimationDefinition;

    public RemoteAnimationDefinition(android.view.RemoteAnimationDefinition remoteAnimationDefinition) {
        this.mRemoteAnimationDefinition = remoteAnimationDefinition;
    }

    public RemoteAnimationDefinition() {
        this.mRemoteAnimationDefinition = new android.view.RemoteAnimationDefinition();
    }

    public void addRemoteAnimation(int transition, int activityTypeFilter, RemoteAnimationAdapter adapter) {
        this.mRemoteAnimationDefinition.addRemoteAnimation(transition, activityTypeFilter, adapter.getRemoteAnimationAdapter());
    }

    public android.view.RemoteAnimationDefinition getRemoteAnimationDefinition() {
        return this.mRemoteAnimationDefinition;
    }
}
