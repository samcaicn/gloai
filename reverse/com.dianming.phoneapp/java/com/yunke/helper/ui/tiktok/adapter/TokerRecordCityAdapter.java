package com.yunke.helper.ui.tiktok.adapter;
public final class TokerRecordCityAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static TokerRecordCityAdapter()
    {
        return;
    }

    public TokerRecordCityAdapter()
    {
        super(2131559735, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.repository.model.TokerRecordModel p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        String v1_5 = 0;
        if (p7.getCustomer() != null) {
            int v2_7;
            String v0_3 = com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545)));
            int v2_6 = p7.getCustomer();
            if (v2_6 == 0) {
                v2_7 = 0;
            } else {
                v2_7 = v2_6.getAvatar();
            }
            String v0_6;
            v0_3.O(com.yunke.material.tools.photo.a.a(v2_7)).p1(((android.widget.ImageView) p6.getView(2131363452)));
            String v0_5 = p7.getCustomer();
            if (v0_5 == null) {
                v0_6 = 0;
            } else {
                v0_6 = v0_5.getNickName();
            }
            p6.setText(2131365717, v0_6);
        }
        if (!p7.getTimelines().isEmpty()) {
            String v0_11 = p7.getTimelines().iterator();
            while (v0_11.hasNext()) {
                int v2_14 = v0_11.next();
                if (((com.yunke.repository.model.TokerRecordTimelinesModel) v2_14).getType() == 4) {
                }
                int v2_15 = ((com.yunke.repository.model.TokerRecordTimelinesModel) v2_14);
                if (v2_15 != 0) {
                    p6.setText(2131365750, String.valueOf(com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(v2_15.getCreateTime()), new java.text.SimpleDateFormat("HH:mm"))));
                    String v0_16 = p7.getVideo();
                    if (v0_16 != null) {
                        v1_5 = v0_16.getCreateTime();
                    }
                    String v0_19 = com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(v1_5), new java.text.SimpleDateFormat("MM/dd"));
                    String v1_8 = p6.getBindingAdapterPosition();
                    if (v1_8 <= null) {
                        p6.setGone(2131365751, 0);
                    } else {
                        String v1_2 = ((com.yunke.repository.model.TokerRecordModel) this.getItem((v1_8 - 1)));
                        String v7_1 = p7.getVideo();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v7_1);
                        String v7_2 = v7_1.getCreateTime();
                        String v1_3 = v1_2.getVideo();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                        p6.setGone(2131365751, com.yunke.helper.utils.DateTimeFormatterUtil.a.a(v7_2, v1_3.getCreateTime()));
                    }
                    p6.setText(2131365751, String.valueOf(v0_19));
                }
            }
            v2_14 = 0;
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.TokerRecordModel) p2));
        return;
    }
}
