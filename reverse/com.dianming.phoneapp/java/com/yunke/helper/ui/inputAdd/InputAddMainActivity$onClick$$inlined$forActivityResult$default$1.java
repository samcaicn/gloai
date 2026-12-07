package com.yunke.helper.ui.inputAdd;
public final class InputAddMainActivity$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.inputAdd.InputAddMainActivity a;

    public InputAddMainActivity$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.inputAdd.InputAddMainActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p4)
    {
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v4_4;
        com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel v4_1 = p4.getData();
        if (v4_1 == null) {
            v4_4 = 0;
        } else {
            v4_4 = v4_1.getStringExtra("numbers");
        }
        if (!android.text.TextUtils.isEmpty(v4_4)) {
            com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel.j(com.yunke.helper.ui.inputAdd.InputAddMainActivity.L(this.a), 0, 1, 0);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
