package com.yunke.helper.ui.windows.adapter.provider;
public final class WindowWWSessionRecordCustomerProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static WindowWWSessionRecordCustomerProvider()
    {
        return;
    }

    public WindowWWSessionRecordCustomerProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.common.net.entity.SessionRorodeEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        if (android.text.TextUtils.isEmpty(p4.getDesc())) {
            p3.setVisible(2131365281, 0);
        } else {
            p3.setVisible(2131365281, 1);
            p3.setText(2131365281, p4.getDesc());
        }
        p3.setText(2131365265, p4.getName());
        p3.setText(2131365867, p4.getContent());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.SessionRorodeEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559750;
    }
}
