package com.yunke.home.ui.digitalperson;
public final class DigitalPersonAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final com.yunke.home.ui.digitalperson.DigitalPersonItemMode b;
    public final j4.p c;
    public final j4.p d;

    public DigitalPersonAdapter(com.yunke.home.ui.digitalperson.DigitalPersonItemMode p3, j4.p p4, j4.p p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onItemClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "playClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.digitalperson.DigitalPersonAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.digitalperson.DigitalPersonAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.ui.digitalperson.DigitalPersonAdapter p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        Integer v2_2 = p2.getBindingAdapterPosition();
        com.yunke.home.model.response.HBScriptInfo v4_3 = ((com.yunke.home.model.response.HBScriptInfo) p3.getItem(v2_2));
        if ((v4_3 != null) && (v4_3.getExternal_room_info().getPush_status() == 3)) {
            p3.d.invoke(v4_3, Integer.valueOf(v2_2));
        }
        return;
    }

    public static final void z(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.digitalperson.DigitalPersonAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if (v0_2 >= null) {
            com.yunke.home.model.response.HBScriptInfo v2_3 = ((com.yunke.home.model.response.HBScriptInfo) p1.getItem(v0_2));
            if (v2_3 != null) {
                p1.c.invoke(v2_3, Integer.valueOf(v0_2));
            }
        }
        return;
    }

    public com.yunke.home.databinding.ItemDigitalPersonBinding A(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemDigitalPersonBinding v0_3 = com.yunke.home.databinding.ItemDigitalPersonBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.w(p1, ((com.yunke.home.model.response.HBScriptInfo) p2), p3);
        return;
    }

    public void s(com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        ((com.yunke.home.databinding.ItemDigitalPersonBinding) p3.a()).getRoot().setOnClickListener(new com.yunke.home.ui.digitalperson.c(p3, this));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.A(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p9, com.yunke.home.model.response.HBScriptInfo p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        com.yunke.home.databinding.ItemDigitalPersonBinding v11_3 = ((com.yunke.home.databinding.ItemDigitalPersonBinding) p9.a());
        v11_3.tvScriptTitle.setText(p10.getScript_title());
        StringBuilder v0_1 = p10.getExternal_room_info();
        String v1_0 = p10.getCarousel();
        int v2_1 = com.yunke.home.model.response.DigitalPersonListPolicy.INSTANCE.isCarouselBusy(v1_0);
        if (this.b != com.yunke.home.ui.digitalperson.DigitalPersonItemMode.CHOOSE) {
            int v3_1 = v11_3.ivChoose;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "ivChoose");
            x.c.e(v3_1);
        } else {
            int v3_2 = v11_3.ivChoose;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "ivChoose");
            x.c.r(v3_2);
            v11_3.ivChoose.setSelected(p10.isSelected());
            v11_3.ivChoose.setEnabled(com.yunke.home.model.response.StreamPushStatus.INSTANCE.canSelect(v0_1.getRoom_id(), v0_1.getPush_status()));
        }
        com.yunke.home.model.response.StreamPushStatus v4_4 = com.yunke.home.model.response.StreamPushStatus.INSTANCE;
        v11_3.tvLiveStatus.setText(v4_4.getCardStatus(v0_1.getPush_status(), v0_1.getRoom_id(), v2_1));
        int v3_6 = v11_3.tvLiveStatus;
        android.content.Context v5_4 = v3_6.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "getContext(...)");
        v3_6.setBackgroundTintList(android.content.res.ColorStateList.valueOf(v4_4.getCardColor(v5_4, v0_1.getPush_status(), v0_1.getRoom_id(), v2_1)));
        if (v0_1.getPush_status() != 3) {
            androidx.appcompat.widget.AppCompatTextView v9_9 = v11_3.ivPlay;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "ivPlay");
            x.c.e(v9_9);
        } else {
            StringBuilder v0_6 = v11_3.ivPlay;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "ivPlay");
            x.c.r(v0_6);
            v11_3.ivPlay.setOnClickListener(new com.yunke.home.ui.digitalperson.b(p9, this));
        }
        com.yunke.home.model.response.HBCarouselState v8_3;
        androidx.appcompat.widget.AppCompatTextView v9_10 = v11_3.tvCreateTime;
        StringBuilder v0_10 = com.yunke.home.ui.digitalperson.DigitalPersonAdapter$a.a[this.b.ordinal()];
        if (v0_10 == 1) {
            com.yunke.home.model.response.HBCarouselState v8_7 = this.y(p10.getMtime());
            String v10_15 = new StringBuilder();
            v10_15.append("更新时间: ");
            v10_15.append(v8_7);
            v8_3 = v10_15.toString();
        } else {
            if (v0_10 != 2) {
                com.yunke.home.model.response.HBCarouselState v8_1 = new kotlin.NoWhenBranchMatchedException;
                v8_1();
                throw v8_1;
            } else {
                com.yunke.home.model.response.HBCarouselState v8_2 = this.y(p10.getCtime());
                String v10_3 = new StringBuilder();
                v10_3.append("创建: ");
                v10_3.append(v8_2);
                v8_3 = v10_3.toString();
            }
        }
        v9_10.setText(v8_3);
        com.yunke.home.model.response.HBCarouselState v8_4 = 0;
        if (v1_0 != null) {
            androidx.appcompat.widget.AppCompatTextView v9_3;
            androidx.appcompat.widget.AppCompatTextView v9_1 = v1_0.getConfig_enable();
            if ((v9_1 == null) || (v9_1.intValue() != 1)) {
                v9_3 = 0;
            } else {
                v9_3 = v1_0;
            }
            if (v9_3 != null) {
                v8_4 = v9_3.getState();
            }
        }
        if (v1_0 == null) {
            String v10_11 = v11_3.tvCarousel;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "tvCarousel");
            x.c.e(v10_11);
        } else {
            String v10_4 = v1_0.getConfig_enable();
            if ((v10_4 == null) || (v10_4.intValue() != 1)) {
            } else {
                String v10_8;
                String v10_6 = v11_3.tvCarousel;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "tvCarousel");
                x.c.r(v10_6);
                androidx.appcompat.widget.AppCompatTextView v9_5 = v11_3.tvCarousel;
                String v10_7 = v1_0.getConfig_rounds();
                if (v10_7 == null) {
                    v10_8 = 0;
                } else {
                    v10_8 = v10_7.intValue();
                }
                StringBuilder v0_3 = new StringBuilder();
                v0_3.append("智能轮播直播间 - ");
                v0_3.append(v10_8);
                v0_3.append("轮");
                v9_5.setText(v0_3.toString());
            }
        }
        com.yunke.home.model.response.HBCarouselState v8_5 = com.yunke.home.model.response.CarouselGenStatus.INSTANCE.cardText(v8_4);
        if (v8_5 == null) {
            com.yunke.home.model.response.HBCarouselState v8_6 = v11_3.tvCarouselProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "tvCarouselProgress");
            x.c.e(v8_6);
            return;
        } else {
            String v10_12 = v11_3.tvCarouselProgress;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_12, "tvCarouselProgress");
            x.c.r(v10_12);
            v11_3.tvCarouselProgress.setText(v8_5);
            return;
        }
    }

    public final String y(String p2)
    {
        try {
            if (p2.length() <= 16) {
                return p2;
            } else {
                String v1_2 = p2.substring(0, 16);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "substring(...)");
                return v1_2;
            }
        } catch (Exception) {
            return p2;
        }
    }
}
