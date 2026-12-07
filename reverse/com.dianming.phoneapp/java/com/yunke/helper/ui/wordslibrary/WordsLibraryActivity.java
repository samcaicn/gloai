package com.yunke.helper.ui.wordslibrary;
public final class WordsLibraryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding a;

    static WordsLibraryActivity()
    {
        return;
    }

    public WordsLibraryActivity()
    {
        return;
    }

    protected void initView()
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWordsLibraryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@WordsLibraryActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
