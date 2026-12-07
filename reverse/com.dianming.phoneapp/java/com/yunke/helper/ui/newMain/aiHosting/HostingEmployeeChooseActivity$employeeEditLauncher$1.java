package com.yunke.helper.ui.newMain.aiHosting;
final class HostingEmployeeChooseActivity$employeeEditLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity a;

    HostingEmployeeChooseActivity$employeeEditLauncher$1(com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        String v2_1 = p2.getData();
        if (v2_1 != null) {
            String v2_2 = v2_1.getStringExtra("robotName");
            if (v2_2 != null) {
                com.yunke.helper.ui.newMain.aiHosting.HostingEmployeeChooseActivity.L(this.a).C(v2_2);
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
