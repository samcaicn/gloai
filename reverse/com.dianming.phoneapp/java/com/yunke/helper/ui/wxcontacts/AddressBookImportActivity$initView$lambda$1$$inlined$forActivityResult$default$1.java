package com.yunke.helper.ui.wxcontacts;
public final class AddressBookImportActivity$initView$lambda$1$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookImportActivity a;

    public AddressBookImportActivity$initView$lambda$1$$inlined$forActivityResult$default$1(com.yunke.helper.ui.wxcontacts.AddressBookImportActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p4)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookImportActivity v4_3;
        com.yunke.helper.ui.wxcontacts.AddressBookImportActivity v4_1 = p4.getData();
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        v0.c("-----forActivityResult----AddressBookImportActivity");
        if (v4_1 == null) {
            v4_3 = 0;
        } else {
            v4_3 = Integer.valueOf(v4_1.getIntExtra("resultCode", 0));
        }
        if ((v4_3 == null) || (v4_3.intValue() != -1)) {
            v0.c("当前没有开启权限");
            return;
        } else {
            com.yunke.helper.task.m4.q2(this.a);
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
