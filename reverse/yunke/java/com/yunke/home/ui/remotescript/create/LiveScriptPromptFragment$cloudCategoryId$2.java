package com.yunke.home.ui.remotescript.create;
final class LiveScriptPromptFragment$cloudCategoryId$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment this$0;

    public LiveScriptPromptFragment$cloudCategoryId$2(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        Integer v3_3 = this.this$0.getArguments();
        if (v3_3 != null) {
            Integer v3_2 = Integer.valueOf(v3_3.getInt("category_id", -1));
            if (v3_2.intValue() > 0) {
                return v3_2;
            }
        }
        return 0;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
