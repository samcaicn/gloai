package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiMultipleAccountsAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable = 0;
    public static final int ACCOUNT_INFORMATION_ITEM = 2;
    public static final com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter$Companion Companion = None;
    public static final int TITLE_ITEM = 1;

    static AiMultipleAccountsAdapter()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter.Companion = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiMultipleAccountsAdapter$Companion(0);
        return;
    }

    public AiMultipleAccountsAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.provider.AiMultipleAccountsTitleProvider());
        super.addItemProvider(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.provider.AiMultipleAccountsAccountProvider());
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if (((com.yunke.repository.db.table.AppInstanceModel) p2.get(p3)).getIndex() >= 0) {
            return 2;
        } else {
            return 1;
        }
    }
}
