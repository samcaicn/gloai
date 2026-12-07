package com.yunke.helper.ui;
 class CollectionMassSendFriendSettingActivity$6 implements com.google.android.material.appbar.AppBarLayout$OnOffsetChangedListener {
    final synthetic android.app.Activity a;
    final synthetic com.yunke.helper.ui.CollectionMassSendFriendSettingActivity b;

    CollectionMassSendFriendSettingActivity$6(com.yunke.helper.ui.CollectionMassSendFriendSettingActivity p1, android.app.Activity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onOffsetChanged(com.google.android.material.appbar.AppBarLayout p4, int p5)
    {
        android.app.Activity v0_1 = this.b.getWindow();
        v0_1.addFlags(-2147483648);
        v0_1.clearFlags(67108864);
        if (Math.abs(p5) != p4.getTotalScrollRange()) {
            v0_1.setStatusBarColor(this.b.getResources().getColor(2131099981, 0));
            v0_1.getDecorView().setSystemUiVisibility(256);
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setBackground(androidx.core.content.ContextCompat.getColor(this.a, 2131099981));
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setRightColor(androidx.core.content.ContextCompat.getColor(this.a, 2131100721));
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setTitleColor(androidx.core.content.ContextCompat.getColor(this.a, 2131100721));
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setLeftIvResId(2131231967);
            return;
        } else {
            v0_1.setStatusBarColor(this.b.getResources().getColor(2131100721, 0));
            v0_1.getDecorView().setSystemUiVisibility(8192);
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setRightColor(androidx.core.content.ContextCompat.getColor(this.a, 2131100671));
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setBackground(androidx.core.content.ContextCompat.getColor(this.a, 2131100721));
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setTitleColor(androidx.core.content.ContextCompat.getColor(this.a, 2131100671));
            com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.U(this.b).setLeftIvResId(2131232109);
            return;
        }
    }
}
