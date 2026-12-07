package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddScriptLibraryVoiceActivity$initView$3 implements com.yunke.helper.utils.AudioRecorderHelper$OnRecordingListener {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity a;

    AddScriptLibraryVoiceActivity$initView$3(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(boolean p6)
    {
        com.yunke.util.LogUtils v0_5 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        String v2_0 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.audioWaveView.g();
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.Q(this.a);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.O(this.a, 0);
        com.yunke.util.LogUtils v0_4 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvBtn.setSelected(1);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.S(this.a, 0, 1, 0);
        com.yunke.util.LogUtils v0_9 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clRecording.setVisibility(8);
        com.yunke.util.LogUtils v0_12 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        if (v0_12 != null) {
            v2_0 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.clResult.setVisibility(0);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("--录音结束--是否自动结束-");
        v1_2.append(p6);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return;
    }
}
