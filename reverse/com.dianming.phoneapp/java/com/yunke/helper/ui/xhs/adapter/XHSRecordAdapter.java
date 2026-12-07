package com.yunke.helper.ui.xhs.adapter;
public final class XHSRecordAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static XHSRecordAdapter()
    {
        return;
    }

    public XHSRecordAdapter()
    {
        super(2131559753, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.repository.model.TokerRecordModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        com.yunke.helper.utils.DateTimeFormatterUtil v1_1 = 0;
        if (p6.getCustomer() != null) {
            int v2_7;
            String v0_8 = com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545)));
            int v2_6 = p6.getCustomer();
            if (v2_6 == 0) {
                v2_7 = 0;
            } else {
                v2_7 = v2_6.getAvatar();
            }
            String v0_11;
            v0_8.O(com.yunke.material.tools.photo.a.a(v2_7)).p1(((android.widget.ImageView) p5.getView(2131363452)));
            String v0_10 = p6.getCustomer();
            if (v0_10 == null) {
                v0_11 = 0;
            } else {
                v0_11 = v0_10.getNickName();
            }
            p5.setText(2131365717, v0_11);
        }
        if (p6.getVideo() != null) {
            String v0_15;
            String v0_14 = p6.getVideo();
            if (v0_14 == null) {
                v0_15 = 0;
            } else {
                v0_15 = v0_14.getTitle();
            }
            String v0_18;
            int v2_14 = new StringBuilder();
            v2_14.append("　　　　　  ");
            v2_14.append(v0_15);
            p5.setText(2131366121, v2_14.toString());
            String v0_17 = p6.getVideo();
            if (v0_17 == null) {
                v0_18 = 0;
            } else {
                v0_18 = v0_17.getCreateTime();
            }
            String v0_20 = com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(v0_18), new java.text.SimpleDateFormat("MM/dd"));
            int v2_18 = p6.getVideo();
            if (v2_18 != 0) {
                v1_1 = v2_18.getCreateTime();
            }
            com.yunke.helper.utils.DateTimeFormatterUtil v1_3 = com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(v1_1), new java.text.SimpleDateFormat("HH:mm"));
            p5.setText(2131365751, String.valueOf(v0_20));
            p5.setText(2131365750, String.valueOf(v1_3));
            String v0_24 = p5.getBindingAdapterPosition();
            if (v0_24 <= null) {
                p5.setGone(2131365751, 0);
            } else {
                String v0_3 = ((com.yunke.repository.model.TokerRecordModel) this.getItem((v0_24 - 1)));
                int v6_2 = p6.getVideo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                int v6_3 = v6_2.getCreateTime();
                String v0_5 = v0_3.getVideo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                p5.setGone(2131365751, com.yunke.helper.utils.DateTimeFormatterUtil.a.a(v6_3, v0_5.getCreateTime()));
                return;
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
