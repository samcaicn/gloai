package com.yunke.home.ui.liveStream.quicklive;
final class ChooseTimerDialog$onCreate$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog this$0;

    public ChooseTimerDialog$onCreate$2(com.yunke.home.ui.liveStream.quicklive.ChooseTimerDialog p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        this.this$0.getContext().startActivity(new android.content.Intent(this.this$0.getContext(), com.yunke.home.ui.task.LiveTaskActivity));
        return;
    }
}
