package com.yunke.helper.ui.wxWindows.adapter;
public final class WechatHomeWindowAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static WechatHomeWindowAdapter()
    {
        return;
    }

    public WechatHomeWindowAdapter()
    {
        super(2131559739, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.common.net.entity.WindowFunctionAllEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        try {
            p6.setText(2131365595, p7.getName());
            int v0_2 = ((com.yunke.common.widget.CircleImageView) p6.getView(2131362181));
            int v2 = 2131231426;
        } catch (Exception) {
            return;
        }
        if (!android.text.TextUtils.isEmpty(p7.getIcon())) {
            com.yunke.common.h.a().j(this.getContext(), p7.getIcon(), v0_2, 2131231426);
        } else {
            if (p7.getDrawableId() != 0) {
                v2 = p7.getDrawableId();
            }
            v0_2.setImageResource(v2);
        }
        int v7_3;
        if (p7.getNewIcon() == null) {
            v7_3 = 1;
        } else {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p7.getNewIcon(), Boolean.TRUE)) {
                v7_3 = 0;
            } else {
            }
        }
        p6.setGone(2131363651, v7_3);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.WindowFunctionAllEntity) p2));
        return;
    }
}
