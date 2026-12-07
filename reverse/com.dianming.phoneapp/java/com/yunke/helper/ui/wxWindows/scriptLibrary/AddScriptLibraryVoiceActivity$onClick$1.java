package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddScriptLibraryVoiceActivity$onClick$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity a;

    AddScriptLibraryVoiceActivity$onClick$1(com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p20, boolean p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "permissions");
        super.a(p20, p21);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$onClick$1$onDenied$1 v4_5 = new StringBuilder();
        v4_5.append("--------权限 onDenied  permissions=");
        v4_5.append(p20);
        v4_5.append("  never=");
        v4_5.append(p21);
        com.yunke.util.LogUtils.a.c(v4_5.toString());
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity v6 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v6, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity$onClick$1$onDenied$1(p21, v6, p20), 1016, 0)).P();
        return;
    }

    public void b(java.util.List p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "permissions");
        com.yunke.util.LogUtils v0_1 = com.yunke.util.LogUtils.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("--------权限 onGranted  permissions=");
        v1_1.append(p4);
        v1_1.append("  all=");
        v1_1.append(p5);
        v0_1.c(v1_1.toString());
        String v4_3 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.J(this.a);
        int v5_1 = 0;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        v4_3.audioWaveView.f();
        String v4_7 = com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.M(this.a);
        if (v4_7 != null) {
            v5_1 = v4_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("recorder");
        }
        v5_1.f();
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.P(this.a);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.O(this.a, 1);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddScriptLibraryVoiceActivity.N(this.a);
        v0_1.c("--开始录音--");
        return;
    }
}
