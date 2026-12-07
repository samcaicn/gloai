package com.yunke.helper.ui.voice.record;
public final class VoiceRecordActivity$startRecordWithPermission$1 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.voice.record.VoiceRecordActivity a;

    VoiceRecordActivity$startRecordWithPermission$1(com.yunke.helper.ui.voice.record.VoiceRecordActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "permissions");
        super.a(p19, p20);
        com.yunke.helper.ui.voice.record.VoiceRecordActivity v5 = this.a;
        new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v5, "请求麦克风权限", "开启麦克风权限,才能录制语音,如果不开启将无法使用相关功能", 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.voice.record.VoiceRecordActivity$startRecordWithPermission$1$onDenied$1(p20, v5, p19), 1016, 0)).P();
        return;
    }

    public void b(java.util.List p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "permissions");
        com.yunke.helper.ui.voice.record.VoiceRecordActivity.T(this.a);
        return;
    }
}
