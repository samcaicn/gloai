package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$fullScreenLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$fullScreenLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        int v2_1 = p2.getData();
        if (v2_1 != 0) {
            int v2_2 = v2_1.getStringExtra("text");
            if (v2_2 != 0) {
                if (v2_2.length() <= 0) {
                    v2_2 = 0;
                }
                if (v2_2 != 0) {
                    com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.O(this.a).A(v2_2);
                }
            }
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
