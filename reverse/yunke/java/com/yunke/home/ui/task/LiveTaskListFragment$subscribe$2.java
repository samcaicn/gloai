package com.yunke.home.ui.task;
final class LiveTaskListFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.task.LiveTaskListFragment this$0;

    public LiveTaskListFragment$subscribe$2(com.yunke.home.ui.task.LiveTaskListFragment p1)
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
        if (this.this$0.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.RESUMED)) {
            if (!(p4 instanceof p.b)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.android.lib.base.data.a.a)) {
                    if (!(p4 instanceof p.a)) {
                        if ((p4 instanceof p.c)) {
                            this.this$0.dismissLoadingDialog();
                        }
                    } else {
                        this.this$0.dismissLoadingDialog();
                        String v0_9 = ((com.yunke.home.model.response.LiveTask) com.yunke.home.ui.task.LiveTaskListFragment.J(this.this$0).getItem(((Number) ((kotlin.Pair) ((p.a) p4).c()).getSecond()).intValue()));
                        if (v0_9 != null) {
                            android.content.Context v3_2 = this.this$0;
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_9.getId(), ((kotlin.Pair) ((p.a) p4).c()).getFirst())) {
                                com.yunke.home.ui.task.LiveTaskListFragment.J(v3_2).removeAt(((Number) ((kotlin.Pair) ((p.a) p4).c()).getSecond()).intValue());
                                android.content.Context v3_3 = v3_2.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
                                com.android.lib.base.utils.l.a.d(v3_3, "移除成功");
                                return;
                            }
                        }
                    }
                } else {
                    this.this$0.showLoadingDialog();
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                android.content.Context v3_6 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "requireContext(...)");
                com.android.lib.base.utils.l v4_11 = com.android.sdk.net.NetContext.Companion.get().createMessage(((p.b) p4).a());
                if (v4_11 == null) {
                    v4_11 = "";
                }
                com.android.lib.base.utils.l.a.d(v3_6, v4_11);
                return;
            }
        }
        return;
    }
}
