package com.yunke.helper.ui.wxWindows.adapter;
public final class AwtPhoneAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AwtPhoneAdapter()
    {
        return;
    }

    public AwtPhoneAdapter()
    {
        super(2131559562, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.common.net.entity.AwtPhoneListEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        if (!p8.isEdit()) {
            android.widget.TextView v0_2;
            p7.setText(2131365688, p8.getCellPhone());
            int v1_0 = 0;
            if (p8.getRefType() != 2) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            android.widget.TextView v0_5;
            p7.setGone(2131363770, v0_2);
            if (p8.getRefType() != 2) {
                v0_5 = 0;
            } else {
                v0_5 = 1;
            }
            p7.setGone(2131365302, v0_5);
            if (p8.getRefType() == 2) {
                v1_0 = 1;
            }
            p7.setGone(2131363534, v1_0);
            android.widget.TextView v0_10 = ((android.widget.TextView) p7.getView(2131365944));
            int v1_1 = p8.getRefType();
            if (v1_1 == 0) {
                v0_10.setText("关联成功");
                p7.setImageResource(2131363770, 2131231960);
                v0_10.setTextColor(android.graphics.Color.parseColor("#0ACC8B"));
            } else {
                if ((v1_1 == 2) || (v1_1 == 3)) {
                    int v8_4;
                    if (p8.getRefType() != 3) {
                        v8_4 = "关联中";
                    } else {
                        v8_4 = "关联失败";
                    }
                    v0_10.setText(v8_4);
                    v0_10.setTextColor(android.graphics.Color.parseColor("#FF4747"));
                    p7.setImageResource(2131363770, 2131231959);
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AwtPhoneListEntity) p2));
        return;
    }
}
