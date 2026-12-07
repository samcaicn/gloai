package com.yunke.helper.ui.newMain.aiHosting;
final class HostingAiReplyActivity$employeeLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity a;

    HostingAiReplyActivity$employeeLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p6)
    {
        String v6_1 = p6.getData();
        if (v6_1 != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v0_1 = com.yunke.helper.ui.newMain.aiHosting.HostingAiReplyActivity.M(this.a);
            String v1_0 = v6_1.getStringExtra("robotId");
            String v2 = "";
            if (v1_0 == null) {
                v1_0 = "";
            }
            String v3_1 = v6_1.getStringExtra("robotName");
            if (v3_1 == null) {
                v3_1 = "";
            }
            String v4_1 = v6_1.getStringExtra("robotType");
            if (v4_1 != null) {
                v2 = v4_1;
            }
            v0_1.t(v1_0, v3_1, v2, v6_1.getStringExtra("robotDescription"));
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
