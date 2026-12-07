package com.yunke.aioutbound.view.main.model;
public final class ModelListAdapter$ListViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int e;
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemModelListBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final com.yunke.aioutbound.view.main.model.ModelListAdapter d;

    public ModelListAdapter$ListViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemModelListBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.main.model.ModelListAdapter p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        p2.recyclerView.setItemAnimator(0);
        return;
    }

    public final void bindData(Object p19, int p20)
    {
        android.widget.TextView v5_0;
        ((ym2) p19).getClass();
        xm2 v3_21 = this.a;
        android.widget.TextView v4_2 = v3_21.getContext();
        android.widget.TextView v5_5 = ((ym2) p19).a();
        Object[] v6_0 = 0;
        if (v5_5 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v5_5.f();
        }
        if (v5_0 == null) {
            v5_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        int v9_1;
        com.yunke.aioutbound.databinding.ItemModelListBinding v7 = this.b;
        int v8_13 = v7.tvTitle;
        int v9_0 = ((ym2) p19).a();
        if (v9_0 == 0) {
            v9_1 = 0;
        } else {
            v9_1 = v9_0.h();
        }
        androidx.constraintlayout.widget.ConstraintLayout v10_4;
        v8_13.setText(v9_1);
        v4_2.getClass();
        int v9_2 = v7.tvTitle;
        androidx.constraintlayout.widget.ConstraintLayout v10_3 = ((ym2) p19).a();
        if (v10_3 == null) {
            v10_4 = 0;
        } else {
            v10_4 = v10_3.c();
        }
        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v4_2, v9_2, v10_4);
        int v8_16 = ((ym2) p19).a();
        if (v8_16 == 0) {
            v7.tvCount.setText(v4_2.getString(com.yunke.lib_common.R$string.model_section_item_count, new Object[] {Integer.valueOf(v5_0.size())})));
            v7.tvCount.setTextColor(fn0.a(v3_21.getContext(), com.yunke.lib_common.R$color.color_95A6C1));
            xm2 v3_25 = new xm2(((ym2) p19), this, p20, 2);
            Object[] v6_15 = v7.tvTitle;
            v6_15.getClass();
            int v8_22 = v7.tvCount;
            v8_22.getClass();
            String v13_4 = v7.ibNext;
            v13_4.getClass();
            int v14_1 = new android.view.View[3];
            v14_1[0] = v6_15;
            v14_1[1] = v8_22;
            v14_1[2] = v13_4;
            Object[] v6_18 = ((Iterable) kotlin.collections.CollectionsKt.listOf(v14_1)).iterator();
            while (v6_18.hasNext()) {
                com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(((android.view.View) v6_18.next()), v3_25);
            }
        } else {
            int v8_17 = v8_16.i();
            if ((v8_17 == 0) || (v8_17.length() <= 0)) {
            } else {
                int v8_26 = v7.tvCount;
                String v13_5 = ((ym2) p19).a();
                if (v13_5 != null) {
                    v6_0 = v13_5.i();
                }
                v8_26.setText(v6_0);
                v7.tvCount.setTextColor(fn0.a(v3_21.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                xm2 v3_2 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
                v3_2.setOnTouchListener(v7.tvCount, new xm2(this, p20, ((ym2) p19), 0));
                v3_2.setOnTouchListener(v7.ibNext, new xm2(this, p20, ((ym2) p19), 1));
            }
        }
        Object[] v6_5;
        if (!((ym2) p19).c()) {
            v6_5 = 0;
        } else {
            v6_5 = -1028390912;
        }
        Object[] v6_7;
        v7.ibNext.setRotation(v6_5);
        if (!((ym2) p19).c()) {
            xm2 v3_8 = ((Iterable) kotlin.collections.CollectionsKt.take(((Iterable) v5_0), 2));
            v6_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_8));
            xm2 v3_9 = v3_8.iterator();
            while (v3_9.hasNext()) {
                v6_7.add(u34.a(((u34) v3_9.next())));
            }
        } else {
            v6_7 = v5_0;
        }
        Object[] v6_10;
        v7.recyclerView.setNestedScrollingEnabled(0);
        xm2 v3_11 = v7.recyclerView;
        int v8_11 = new com.yunke.aioutbound.view.setting.adapter.SettingAdapter(new com.yunke.aioutbound.view.main.model.a(this));
        v8_11.setList(v6_7);
        v3_11.setAdapter(v8_11);
        if (((java.util.Collection) v6_7).isEmpty()) {
            v6_10 = 8;
        } else {
            v6_10 = 0;
        }
        xm2 v3_15;
        v7.recyclerView.setVisibility(v6_10);
        if ((((ym2) p19).c()) || (v5_0.size() <= 2)) {
            v3_15 = "";
        } else {
            v3_15 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.drop(((Iterable) v5_0), 2)), "、", 0, 0, new q81(25), 30);
        }
        androidx.constraintlayout.widget.ConstraintLayout v10_2 = v7.moreLayout;
        if (v3_15.length() <= 0) {
            v10_2.setVisibility(8);
        } else {
            v10_2.setVisibility(0);
            v7.tvMore.setText(v4_2.getString(com.yunke.lib_common.R$string.more_settings_with_summary, new Object[] {""})));
            v7.tvMoreContent.setText(v3_15);
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v7.moreLayout, new xm2(((ym2) p19), this, p20, 3));
        return;
    }
}
