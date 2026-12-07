package com.yunke.home.ui.keyword;
final class KeywordFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.keyword.KeywordFragment this$0;

    public KeywordFragment$subscribe$2(com.yunke.home.ui.keyword.KeywordFragment p1)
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
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        com.yunke.home.ui.dialog.AddKeywordDialog v2_2 = com.yunke.home.ui.keyword.KeywordFragment.L(this.this$0);
                        if (v2_2 != null) {
                            v2_2.p();
                        }
                    }
                } else {
                    com.yunke.home.ui.keyword.KeywordAdapter v0_2 = com.yunke.home.ui.keyword.KeywordFragment.L(this.this$0);
                    if (v0_2 != null) {
                        v0_2.p();
                    }
                    com.yunke.home.ui.keyword.KeywordFragment.K(this.this$0).e(0, ((p.a) p3).c());
                    this.this$0.r();
                    return;
                }
            }
        } else {
            com.yunke.home.ui.dialog.AddKeywordDialog v2_5 = com.yunke.home.ui.keyword.KeywordFragment.L(this.this$0);
            if (v2_5 != null) {
                Object v3_5 = ((p.b) p3).a().getMessage();
                if (v3_5 == null) {
                    v3_5 = "添加失败";
                }
                v2_5.V(v3_5);
                return;
            }
        }
        return;
    }
}
