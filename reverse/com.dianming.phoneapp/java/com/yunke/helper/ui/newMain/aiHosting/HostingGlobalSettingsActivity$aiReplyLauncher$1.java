package com.yunke.helper.ui.newMain.aiHosting;
final class HostingGlobalSettingsActivity$aiReplyLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity a;

    HostingGlobalSettingsActivity$aiReplyLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        String v5_1 = p5.getData();
        if (v5_1 != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingGlobalSettingsViewModel v0_1 = com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity.N(this.a);
            String v1_0 = v5_1.getStringExtra("robotId");
            String v2 = "";
            if (v1_0 == null) {
                v1_0 = "";
            }
            String v5_2 = v5_1.getStringExtra("robotName");
            if (v5_2 != null) {
                v2 = v5_2;
            }
            v0_1.u(v1_0, v2);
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
