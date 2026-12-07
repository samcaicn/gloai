package com.yunke.home.ui.alai.document;
final class ALCreateDocumentFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentFragment this$0;

    public ALCreateDocumentFragment$subscribeData$1(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.a)) {
                if ((p5 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.alai.document.ALCreateDocumentFragment.H(this.this$0, 0);
                    ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.this$0.getVb()).slBtn.setEnabled(1);
                    android.content.Context v4_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "requireContext(...)");
                    String v5_3 = ((p.b) p5).a().getMessage();
                    if (v5_3 == null) {
                        v5_3 = "创建失败";
                    }
                    com.android.lib.base.utils.l.a.d(v4_2, v5_3);
                }
                return;
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.utils.l v0_9 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_9, "创建成功，稍后在文档列表查看");
                this.this$0.requireActivity().finish();
                return;
            }
        } else {
            this.this$0.showLoadingDialog("创建中...", 1);
            return;
        }
    }
}
