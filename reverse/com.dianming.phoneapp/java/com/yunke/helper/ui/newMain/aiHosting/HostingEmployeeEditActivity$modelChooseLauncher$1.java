package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$modelChooseLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$modelChooseLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p6)
    {
        String v6_1 = p6.getData();
        if (v6_1 != null) {
            com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel v0_1 = com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(this.a);
            String v1_0 = v6_1.getStringExtra("id");
            String v2 = "";
            if (v1_0 == null) {
                v1_0 = "";
            }
            String v3_1 = v6_1.getStringExtra("name");
            if (v3_1 == null) {
                v3_1 = "";
            }
            String v6_2 = v6_1.getStringExtra("icon");
            if (v6_2 != null) {
                v2 = v6_2;
            }
            v0_1.C(v1_0, v3_1, v2);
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
