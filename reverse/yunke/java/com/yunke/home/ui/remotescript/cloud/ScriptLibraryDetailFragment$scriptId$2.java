package com.yunke.home.ui.remotescript.cloud;
final class ScriptLibraryDetailFragment$scriptId$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment this$0;

    public ScriptLibraryDetailFragment$scriptId$2(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final Long invoke()
    {
        Long v3_2 = this.this$0.getArguments();
        long v0 = -1;
        if (v3_2 != null) {
            v0 = v3_2.getLong("script_id", -1);
        }
        return Long.valueOf(v0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
