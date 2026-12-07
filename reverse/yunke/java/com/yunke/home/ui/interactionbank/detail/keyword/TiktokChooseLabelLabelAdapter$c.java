package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelLabelAdapter$c implements com.chad.library.adapter4.BaseMultiItemAdapter$c {
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter a;

    public TiktokChooseLabelLabelAdapter$c(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void h(com.yunke.home.databinding.ItemTiktokMaterialLabelMyChannelBinding p0, android.view.View p1, boolean p2)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$c.k(p0, p1, p2);
        return;
    }

    public static synthetic boolean i(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p0, com.yunke.home.ui.interactionbank.detail.keyword.f p1, com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyChannelHeaderVH p2, android.view.View p3, android.view.MotionEvent p4)
    {
        return com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$c.l(p0, p1, p2, p3, p4);
    }

    public static final void k(com.yunke.home.databinding.ItemTiktokMaterialLabelMyChannelBinding p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$binding");
        if (p2 == null) {
            String v1_4 = p0.edit.getText();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getText(...)");
            if (v1_4.length() == 0) {
                p0.edit.setHint("添加");
            }
            return;
        } else {
            p0.edit.setHint("");
            return;
        }
    }

    public static final boolean l(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p2, com.yunke.home.ui.interactionbank.detail.keyword.f p3, com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyChannelHeaderVH p4, android.view.View p5, android.view.MotionEvent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$holder");
        long v5_6 = p6.getAction();
        if (v5_6 == 0) {
            com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.v(p2, System.currentTimeMillis());
        } else {
            if (v5_6 != 1) {
                if (v5_6 == 2) {
                    if ((!com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(p2)) || ((System.currentTimeMillis() - com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.u(p2)) <= com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.t(p2))) {
                        return 0;
                    } else {
                        if (p3 != 0) {
                            int v3_1 = p3.a();
                            if ((v3_1 != 0) && (v3_1.isSort() == 0)) {
                                return 0;
                            }
                        }
                        com.yunke.home.ui.interactionbank.detail.keyword.d v2_1 = com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.s(p2);
                        if (v2_1 == null) {
                            return 0;
                        } else {
                            v2_1.b(p4);
                            return 0;
                        }
                    }
                } else {
                    if (v5_6 != 3) {
                        return 0;
                    }
                }
            }
            com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.v(p2, 0);
        }
        return 0;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder a(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.m(p1, p2, p3);
    }

    public bridge synthetic void g(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.j(((com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyChannelHeaderVH) p1), p2, ((com.yunke.home.ui.interactionbank.detail.keyword.f) p3));
        return;
    }

    public void j(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyChannelHeaderVH p7, int p8, com.yunke.home.ui.interactionbank.detail.keyword.f p9)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        android.util.Log.e("www", "--绑定 item 数据---");
        androidx.constraintlayout.widget.ConstraintLayout v8_2 = p7.a();
        com.yunke.home.ui.interactionbank.detail.keyword.s v0_7 = v8_2.edit;
        boolean v1_0 = 0;
        if (p9 == null) {
            v2_1 = 0;
        } else {
            int v2_0 = p9.a();
            if (v2_0 == 0) {
            } else {
                v2_1 = v2_0.getName();
            }
        }
        int v2_3;
        int v4 = 8;
        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "添加View¥¥##")) {
            v2_3 = 0;
        } else {
            v2_3 = 8;
        }
        int v2_5;
        v0_7.setVisibility(v2_3);
        com.yunke.home.ui.interactionbank.detail.keyword.s v0_0 = v8_2.item;
        if (p9 == null) {
            v2_5 = 0;
        } else {
            int v2_4 = p9.a();
            if (v2_4 == 0) {
            } else {
                v2_5 = v2_4.getName();
            }
        }
        int v2_7;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5, "添加View¥¥##")) {
            v2_7 = 0;
        } else {
            v2_7 = 8;
        }
        v0_0.setVisibility(v2_7);
        com.yunke.home.ui.interactionbank.detail.keyword.s v0_2 = v8_2.tvContent;
        if (p9 != null) {
            int v2_8 = p9.a();
            if (v2_8 != 0) {
                v1_0 = v2_8.getName();
            }
        }
        int v2_9;
        v0_2.setText(v1_0);
        com.yunke.home.ui.interactionbank.detail.keyword.s v0_3 = v8_2.tvContent;
        if (p9 == null) {
            v2_9 = 0;
        } else {
            boolean v1_1 = p9.a();
            if (!v1_1) {
            } else {
                v2_9 = 1;
                if (v1_1.isSort() != 1) {
                }
            }
        }
        boolean v1_11;
        v0_3.setSelected(v2_9);
        v8_2.edit.setOnFocusChangeListener(new com.yunke.home.ui.interactionbank.detail.keyword.r(v8_2));
        v8_2.edit.addTextChangedListener(new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$c$a(v8_2));
        com.yunke.home.ui.interactionbank.detail.keyword.s v0_6 = v8_2.ivRemove;
        if (p9 == null) {
            if (com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(this.a)) {
                v1_11 = 0;
            } else {
                v1_11 = 8;
            }
        } else {
            boolean v1_7 = p9.a();
            if ((!v1_7) || (v1_7.isSort() != 0)) {
            }
        }
        v0_6.setVisibility(v1_11);
        if (!com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(this.a)) {
            v4 = 0;
        }
        v8_2.ivDel.setVisibility(v4);
        v8_2.item.setOnTouchListener(new com.yunke.home.ui.interactionbank.detail.keyword.s(this.a, p9, p7));
        return;
    }

    public com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyChannelHeaderVH m(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemTiktokMaterialLabelMyChannelBinding v0_3 = com.yunke.home.databinding.ItemTiktokMaterialLabelMyChannelBinding.inflate(android.view.LayoutInflater.from(p1), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyChannelHeaderVH(v0_3);
    }
}
