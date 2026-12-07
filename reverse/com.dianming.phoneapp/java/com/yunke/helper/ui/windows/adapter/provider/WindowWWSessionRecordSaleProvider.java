package com.yunke.helper.ui.windows.adapter.provider;
public final class WindowWWSessionRecordSaleProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static WindowWWSessionRecordSaleProvider()
    {
        return;
    }

    public WindowWWSessionRecordSaleProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.SessionRorodeEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        if (android.text.TextUtils.isEmpty(p6.getDesc())) {
            p5.setVisible(2131365281, 0);
        } else {
            p5.setVisible(2131365281, 1);
            p5.setText(2131365281, p6.getDesc());
        }
        if (android.text.TextUtils.isEmpty(p6.getReadState())) {
            p5.setVisible(2131365741, 0);
        } else {
            p5.setVisible(2131365741, 1);
            p5.setText(2131365741, p6.getReadState());
        }
        p5.setText(2131365811, p6.getName());
        p5.setText(2131365868, p6.getContent());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.SessionRorodeEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559751;
    }
}
