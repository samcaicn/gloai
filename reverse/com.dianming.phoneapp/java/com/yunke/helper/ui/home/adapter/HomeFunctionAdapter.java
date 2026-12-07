package com.yunke.helper.ui.home.adapter;
public final class HomeFunctionAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.home.adapter.HomeFunctionAdapter$Companion Companion = None;
    public static final int FUNCTION_ITEM = 2;
    public static final int TITLE_ITEM = 1;

    static HomeFunctionAdapter()
    {
        com.yunke.helper.ui.home.adapter.HomeFunctionAdapter.Companion = new com.yunke.helper.ui.home.adapter.HomeFunctionAdapter$Companion(0);
        return;
    }

    public HomeFunctionAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.HomeFunctionTitleProvider());
        super.addItemProvider(new com.yunke.helper.ui.home.adapter.provider.HomeFunctionItemProvider());
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if (((com.yunke.helper.ui.ActivityIntentEntity) p2.get(p3)).f() != 1) {
            return 2;
        } else {
            return 1;
        }
    }
}
