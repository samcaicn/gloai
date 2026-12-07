package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoByGroupFragment$setupViews$2$a implements p1.l {
    public final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment a;

    public LocalVideoByGroupFragment$setupViews$2$a(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel v0_2 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.O(this.a);
            int v1_1 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.M(this.a);
            if (v1_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
                v1_1 = 0;
            }
            v0_2.o(p3, Integer.parseInt(v1_1), com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.a).getItemCount());
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
