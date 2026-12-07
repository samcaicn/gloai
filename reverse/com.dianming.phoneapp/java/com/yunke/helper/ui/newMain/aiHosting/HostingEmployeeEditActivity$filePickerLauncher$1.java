package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeEditActivity$filePickerLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity a;

    HostingEmployeeEditActivity$filePickerLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        android.net.Uri v2_1 = p2.getData();
        if (v2_1 != null) {
            android.net.Uri v2_2 = v2_1.getData();
            if (v2_2 != null) {
                com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeEditActivity.P(this.a, v2_2);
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
