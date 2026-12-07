package com.yunke.home.ui.digitalperson;
final class BaseDigitalPersonListFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment this$0;

    public BaseDigitalPersonListFragment$subscribe$1(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p7)
    {
        com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.N(this.this$0, 0);
        if (!(p7 instanceof com.android.lib.base.data.a)) {
            if (!(p7 instanceof p.b)) {
                if ((p7 instanceof p.d)) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
                    if (!(((p.d) p7) instanceof p.c)) {
                        if ((((p.d) p7) instanceof p.a)) {
                            java.util.List v7_3 = ((java.util.List) ((p.a) p7).c());
                            this.this$0.W(v7_3);
                            com.android.lib.base.ui.c.d(this.this$0, v7_3, new com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$1$2(kotlin.jvm.internal.Intrinsics.areEqual(this.this$0.U().w().getValue(), Boolean.TRUE)), 0);
                            this.this$0.X(v7_3);
                        }
                    } else {
                        com.android.lib.base.ui.c.d(this.this$0, 0, com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment$subscribe$1$1.INSTANCE, 0);
                        this.this$0.X(kotlin.collections.o.j());
                        return;
                    }
                }
                return;
            } else {
                boolean v0_20;
                com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.O(this.this$0, kotlin.text.StringsKt__StringsKt.K(j.a.a.b().a(((p.b) p7).a()).toString(), "未绑定", 0, 2, 0));
                if (!com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment.L(this.this$0)) {
                    v0_20 = "点击重试";
                } else {
                    v0_20 = "去绑定";
                }
                this.this$0.getStateLayoutConfig().c(3, v0_20).c(5, v0_20).c(8, v0_20);
                com.android.lib.base.ui.c.a(this.this$0, ((p.b) p7).a());
                return;
            }
        } else {
            com.android.lib.base.ui.c.e(this.this$0);
            return;
        }
    }
}
