package com.yunke.home.ui.pasterbank.add.local.new;
final class LocalPasterTabNewFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment this$0;

    public LocalPasterTabNewFragment$subscribe$2(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.b)) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) && ((p3 instanceof p.a))) {
                com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment.A(this.this$0).e();
            }
            return;
        } else {
            com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel v2_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
            boolean v3_3 = ((p.b) p3).a().getMessage();
            if (!v3_3) {
                v3_3 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v2_3, v3_3);
            return;
        }
    }
}
