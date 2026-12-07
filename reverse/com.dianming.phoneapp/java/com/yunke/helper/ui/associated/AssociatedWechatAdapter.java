package com.yunke.helper.ui.associated;
public final class AssociatedWechatAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 0;
    public static final int ASSOCIATED_ITEM = 1;
    public static final int ASSOCIATED_TITLE;
    public static final com.yunke.helper.ui.associated.AssociatedWechatAdapter$Companion Companion;

    static AssociatedWechatAdapter()
    {
        com.yunke.helper.ui.associated.AssociatedWechatAdapter.Companion = new com.yunke.helper.ui.associated.AssociatedWechatAdapter$Companion(0);
        return;
    }

    public AssociatedWechatAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.associated.provider.AssociatedTitleProvider());
        super.addItemProvider(new com.yunke.helper.ui.associated.provider.AssociatedProvider());
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return ((com.yunke.helper.entity.AssociatedMultiEntity) p2.get(p3)).getType();
    }
}
