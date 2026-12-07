package com.yunke.helper.ui.home.frag;
final class TaskMsgFragment$bindLiveData$3 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.home.frag.TaskMsgFragment a;

    TaskMsgFragment$bindLiveData$3(com.yunke.helper.ui.home.frag.TaskMsgFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        if (p2.booleanValue()) {
            com.yunke.helper.ui.home.frag.TaskMsgFragment.q(this.a).b(1);
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((Boolean) p1));
        return;
    }
}
