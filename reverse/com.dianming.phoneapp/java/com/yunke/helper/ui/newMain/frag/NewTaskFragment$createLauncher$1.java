package com.yunke.helper.ui.newMain.frag;
final class NewTaskFragment$createLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.frag.NewTaskFragment a;

    NewTaskFragment$createLauncher$1(com.yunke.helper.ui.newMain.frag.NewTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel v3_1 = p3.getData();
        if ((v3_1 != null) && (v3_1.getBooleanExtra("success", 0) == 1)) {
            com.yunke.helper.ui.newMain.frag.NewTaskFragment.m(this.a).o();
            com.yunke.helper.ui.newMain.frag.NewTaskFragment.m(this.a).p();
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
