package com.yunke.helper.ui;
final class VoiceGroupActivity$recordLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.VoiceGroupActivity a;

    VoiceGroupActivity$recordLauncher$1(com.yunke.helper.ui.VoiceGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        if (p2.getResultCode() == -1) {
            com.yunke.helper.ui.VoiceGroupActivity.K(this.a).G();
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
