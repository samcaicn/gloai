package com.yunke.helper.ui.newMain.material;
final class MaterialLibraryActivity$editLauncher$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.newMain.material.MaterialLibraryActivity a;

    MaterialLibraryActivity$editLauncher$1(com.yunke.helper.ui.newMain.material.MaterialLibraryActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p2)
    {
        if (p2.getResultCode() == -1) {
            com.yunke.helper.ui.newMain.material.MaterialLibraryActivity.K(this.a).I();
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
