package com.yunke.helper.ui.tiktok.adapter;
public final class TokerRecordAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static TokerRecordAdapter()
    {
        return;
    }

    public TokerRecordAdapter()
    {
        super(2131559734, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.repository.model.TokerRecordModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        int v1_0 = 0;
        if (p7.getCustomer() != null) {
            com.yunke.helper.utils.DateTimeFormatterUtil v2_8;
            String v0_8 = com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545)));
            com.yunke.helper.utils.DateTimeFormatterUtil v2_7 = p7.getCustomer();
            if (v2_7 == null) {
                v2_8 = 0;
            } else {
                v2_8 = v2_7.getAvatar();
            }
            String v0_11;
            v0_8.O(com.yunke.material.tools.photo.a.a(v2_8)).p1(((android.widget.ImageView) p6.getView(2131363452)));
            String v0_10 = p7.getCustomer();
            if (v0_10 == null) {
                v0_11 = 0;
            } else {
                v0_11 = v0_10.getNickName();
            }
            p6.setText(2131365717, v0_11);
        }
        if (!p7.getTimelines().isEmpty()) {
            String v0_16 = p7.getTimelines().iterator();
            while (v0_16.hasNext()) {
                com.yunke.helper.utils.DateTimeFormatterUtil v2_15 = v0_16.next();
                if (((com.yunke.repository.model.TokerRecordTimelinesModel) v2_15).getType() == 4) {
                    v1_0 = v2_15;
                    break;
                }
            }
            int v1_1 = ((com.yunke.repository.model.TokerRecordTimelinesModel) v1_0);
            if (v1_1 != 0) {
                p6.setText(2131365750, String.valueOf(com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(v1_1.getCreateTime()), new java.text.SimpleDateFormat("HH:mm"))));
                p6.setText(2131365751, String.valueOf(com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(v1_1.getCreateTime()), new java.text.SimpleDateFormat("MM/dd"))));
                String v0_26 = p6.getBindingAdapterPosition();
                if (v0_26 <= null) {
                    p6.setGone(2131365751, 0);
                } else {
                    String v0_3 = ((com.yunke.repository.model.TokerRecordModel) this.getItem((v0_26 - 1)));
                    int v7_1 = p7.getVideo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
                    int v7_2 = v7_1.getCreateTime();
                    String v0_5 = v0_3.getVideo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                    p6.setGone(2131365751, com.yunke.helper.utils.DateTimeFormatterUtil.a.a(v7_2, v0_5.getCreateTime()));
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.TokerRecordModel) p2));
        return;
    }
}
