package com.yunke.helper.ui;
final class VoiceGroupActivity$setContentId$1 implements androidx.lifecycle.LifecycleEventObserver {
    final synthetic com.yunke.helper.ui.VoiceGroupActivity a;

    VoiceGroupActivity$setContentId$1(com.yunke.helper.ui.VoiceGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void onStateChanged(androidx.lifecycle.LifecycleOwner p2, androidx.lifecycle.Lifecycle$Event p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "event");
        if (p3 == androidx.lifecycle.Lifecycle$Event.ON_RESUME) {
            com.yunke.helper.ui.VoiceGroupActivity.K(this.a).F();
        }
        return;
    }
}
