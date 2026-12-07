package com.yunke.home.ui.ttsbank.choose;
final class TTSChooseFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.ttsbank.choose.TTSChooseFragment this$0;

    public TTSChooseFragment$subscribe$2(com.yunke.home.ui.ttsbank.choose.TTSChooseFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p8)
    {
        if (!(p8 instanceof com.android.lib.base.data.a)) {
            if (!(p8 instanceof p.b)) {
                if (!(p8 instanceof p.a)) {
                    if ((p8 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                        android.content.Context v0_2 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_2, "保存成功");
                        com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    }
                    return;
                } else {
                    com.yunke.home.ui.ttsbank.choose.TTSChooseFragment.O(this.this$0).C0(((java.util.List) ((kotlin.Pair) ((p.a) p8).c()).getFirst()), ((java.util.List) ((kotlin.Pair) ((p.a) p8).c()).getSecond()));
                    this.this$0.dismissLoadingDialog();
                    android.content.Context v0_7 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_7, "保存成功");
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                return;
            }
        } else {
            this.this$0.showLoadingDialog("保存中...", 0);
            return;
        }
    }
}
