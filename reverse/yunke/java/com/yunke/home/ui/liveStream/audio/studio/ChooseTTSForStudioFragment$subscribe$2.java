package com.yunke.home.ui.liveStream.audio.studio;
final class ChooseTTSForStudioFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment this$0;

    public ChooseTTSForStudioFragment$subscribe$2(com.yunke.home.ui.liveStream.audio.studio.ChooseTTSForStudioFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.b)) {
                if (!(p4 instanceof p.a)) {
                    if ((p4 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                        int v0_2 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_2, "保存成功");
                        com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    int v0_7 = new java.util.ArrayList(((java.util.List) ((kotlin.Pair) ((p.a) p4).c()).getSecond()));
                    int v4_9 = this.this$0.requireActivity();
                    android.content.Intent v1_2 = new android.content.Intent();
                    v1_2.putParcelableArrayListExtra("data", v0_7);
                    v4_9.setResult(-1, v1_2);
                    this.this$0.requireActivity().finish();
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
