package com.yunke.helper.ui.wxcontacts;
public final class AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic android.view.View a;
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity b;

    public AddressBookSynchronousFriendsActivity$onClick$$inlined$forActivityResult$default$1(android.view.View p1, com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity v5_3;
        com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity v5_1 = p5.getData();
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        v0.c("-----forActivityResult----AddressBookSynchronousFriendsActivity");
        int v1_0 = 0;
        if (v5_1 == null) {
            v5_3 = 0;
        } else {
            v5_3 = Integer.valueOf(v5_1.getIntExtra("resultCode", 0));
        }
        if ((v5_3 == null) || (v5_3.intValue() != -1)) {
            v0.c("当前没有开启权限");
            return;
        } else {
            com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity v5_6 = this.a.getId();
            String v2_2 = com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity.J(this.b);
            if (v2_2 != null) {
                v1_0 = v2_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binging");
            }
            if (v5_6 != v1_0.ivQuick.getId()) {
                v0.c(" startSyncsAll()");
                com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity.L(this.b);
                return;
            } else {
                v0.c("startQuickSyncs");
                com.yunke.helper.ui.wxcontacts.AddressBookSynchronousFriendsActivity.K(this.b);
                return;
            }
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
