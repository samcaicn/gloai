package com.yunke.helper.ui.wxcontacts.frag;
final class FollowInformationFragment$bindLiveDate$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment a;

    FollowInformationFragment$bindLiveDate$2(com.yunke.helper.ui.wxcontacts.frag.FollowInformationFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        if (!p3.booleanValue()) {
            android.widget.Toast.makeText(this.a.requireActivity(), "修改失败", 0).show();
            return;
        } else {
            android.widget.Toast.makeText(this.a.requireActivity(), "修改成功", 0).show();
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
