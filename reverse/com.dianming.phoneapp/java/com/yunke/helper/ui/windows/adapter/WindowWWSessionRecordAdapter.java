package com.yunke.helper.ui.windows.adapter;
public final class WindowWWSessionRecordAdapter extends com.chad.library.adapter.base.BaseProviderMultiAdapter {
    public static final int $stable = 0;
    public static final com.yunke.helper.ui.windows.adapter.WindowWWSessionRecordAdapter$Companion Companion = None;
    public static final int WINDOW_WW_SESSION_RECORD_CUSTOMER = 1;
    public static final int WINDOW_WW_SESSION_RECORD_SALE = 2;

    static WindowWWSessionRecordAdapter()
    {
        com.yunke.helper.ui.windows.adapter.WindowWWSessionRecordAdapter.Companion = new com.yunke.helper.ui.windows.adapter.WindowWWSessionRecordAdapter$Companion(0);
        return;
    }

    public WindowWWSessionRecordAdapter()
    {
        super(0, 1, 0);
        super.addItemProvider(new com.yunke.helper.ui.windows.adapter.provider.WindowWWSessionRecordCustomerProvider());
        super.addItemProvider(new com.yunke.helper.ui.windows.adapter.provider.WindowWWSessionRecordSaleProvider());
        return;
    }

    protected int getItemType(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        return ((com.yunke.common.net.entity.SessionRorodeEntity) p2.get(p3)).getType();
    }
}
