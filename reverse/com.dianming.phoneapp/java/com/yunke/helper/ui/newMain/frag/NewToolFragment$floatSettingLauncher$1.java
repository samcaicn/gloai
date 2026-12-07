package com.yunke.helper.ui.newMain.frag;
final class NewToolFragment$floatSettingLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.frag.NewToolFragment a;

    NewToolFragment$floatSettingLauncher$1(com.yunke.helper.ui.newMain.frag.NewToolFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        com.yunke.helper.ui.newMain.viewModel.WorkBenchViewModel v3_1 = p3.getData();
        if ((v3_1 != null) && (v3_1.getBooleanExtra("refresh", 0) == 1)) {
            com.yunke.helper.ui.newMain.frag.NewToolFragment.m(this.a).h();
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
