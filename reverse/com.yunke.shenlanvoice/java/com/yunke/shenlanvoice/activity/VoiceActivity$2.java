package com.yunke.shenlanvoice.activity;
 class VoiceActivity$2 implements com.hjq.permissions.OnPermissionCallback {
    final synthetic com.yunke.shenlanvoice.activity.VoiceActivity this$0;

    VoiceActivity$2(com.yunke.shenlanvoice.activity.VoiceActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onDenied(java.util.List p1, boolean p2)
    {
        com.hjq.permissions.XXPermissions.startPermissionActivity(this.this$0, p1);
        return;
    }

    public void onGranted(java.util.List p1, boolean p2)
    {
        if (p2) {
            com.yunke.shenlanvoice.activity.VoiceActivity.access$200(this.this$0);
        }
        return;
    }
}
