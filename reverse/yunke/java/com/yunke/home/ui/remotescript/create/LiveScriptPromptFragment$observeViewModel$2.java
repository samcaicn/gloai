package com.yunke.home.ui.remotescript.create;
final class LiveScriptPromptFragment$observeViewModel$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment this$0;

    public LiveScriptPromptFragment$observeViewModel$2(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p3)
    {
        if ((p3 != 0) && (p3.length() != 0)) {
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.this$0.getVb()).tvPromptResult.setText(p3);
            com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.Q(this.this$0, 0, 1, 0);
        }
        return;
    }
}
