package com.yunke.helper.ui.newMain.aiHosting;
final class HostingAiReplyActivity$platformSettingLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity a;

    HostingAiReplyActivity$platformSettingLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p6)
    {
        String v6_1 = p6.getData();
        if (v6_1 != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v0_1 = com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.M(this.a);
            String v1_0 = v6_1.getStringExtra("platform");
            String v2 = "";
            if (v1_0 == null) {
                v1_0 = "";
            }
            String v3_1 = v6_1.getStringExtra("msgReplyConfigs");
            String v6_2 = v6_1.getStringExtra("occlusionStatus");
            if (v6_2 != null) {
                v2 = v6_2;
            }
            v0_1.v(v1_0, v3_1, v2);
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
