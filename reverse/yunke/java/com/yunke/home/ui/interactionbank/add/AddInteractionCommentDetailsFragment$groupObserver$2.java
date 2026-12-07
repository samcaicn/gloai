package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsFragment$groupObserver$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment this$0;

    public AddInteractionCommentDetailsFragment$groupObserver$2(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p0, com.android.lib.base.data.Resource p1)
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment$groupObserver$2.invoke$lambda$0(p0, p1);
        return;
    }

    private static final void invoke$lambda$0(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p2, com.android.lib.base.data.Resource p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "resource");
        if (!(p3 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment v2_1 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.L(p2);
                        if (v2_1 != null) {
                            v2_1.setData(kotlin.collections.o.j());
                        }
                    }
                } else {
                    com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment v2_2 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.L(p2);
                    if (v2_2 != null) {
                        v2_2.setData(((java.util.List) ((p.a) p3).c()));
                        return;
                    }
                }
            } else {
                com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment v2_3 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.L(p2);
                if (v2_3 != null) {
                    v2_3.setData(kotlin.collections.o.j());
                    return;
                }
            }
            return;
        } else {
            com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment v2_4 = p2.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "requireContext(...)");
            java.util.List v3_9 = ((p.b) p3).a().getMessage();
            if (v3_9 == null) {
                v3_9 = "没有分组";
            }
            com.android.lib.base.utils.l.a.b(v2_4, v3_9);
            return;
        }
    }

    public final androidx.lifecycle.Observer invoke()
    {
        return new com.yunke.home.ui.interactionbank.add.h(this.this$0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
