package com.yunke.helper.ui.tree.adapter;
public final class TaskTreeHierarchicalAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function2 onSelectionChangeListener;

    static TaskTreeHierarchicalAdapter()
    {
        return;
    }

    public TaskTreeHierarchicalAdapter()
    {
        super(2131559726, 0, 2, 0);
        super.addChildClickViewIds(new int[] {2131362054, 2131363952, 2131363545}));
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.WxzTreeEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        p9.setText(2131365595, p10.getName());
        android.widget.ImageView v4_1 = ((android.widget.ImageView) p9.getView(2131363452));
        if (!p10.isDept()) {
            boolean v2_0 = this.getContext();
            int v0_4 = p10.getHeadUrl();
            if (v0_4 == 0) {
                v0_4 = "";
            }
            com.yunke.common.util.GlideUtils.a.w(v2_0, v0_4, v4_1, 1084227584, 1, 2131232627);
        } else {
            v4_1.setImageResource(2131231874);
        }
        if (!p10.isDept()) {
            p9.setText(2131366093, "用户");
            p9.setTextColorRes(2131366093, 2131099784);
            p9.setBackgroundResource(2131366093, 2131233132);
        } else {
            p9.setText(2131366093, "部门");
            p9.setTextColorRes(2131366093, 2131099843);
            p9.setBackgroundResource(2131366093, 2131232989);
        }
        int v0_15 = ((android.widget.CheckBox) p9.getView(2131362054));
        v0_15.setChecked(p10.isChecked());
        v0_15.setVisibility(0);
        int v0_19 = ((android.widget.ImageView) p9.getView(2131363545));
        if (!p10.isDept()) {
            v0_19.setVisibility(8);
        } else {
            v0_19.setVisibility(0);
            v0_19.setImageResource(2131231423);
        }
        if (!p10.isDept()) {
            p9.setBackgroundResource(2131363952, 2131232869);
            return;
        } else {
            p9.setBackgroundResource(2131363952, 2131232868);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.WxzTreeEntity) p2));
        return;
    }

    public final java.util.List getDepartments()
    {
        java.util.Iterator v0_0 = this.getData();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            Object v2_0 = v0_1.next();
            if (((com.yunke.common.net.entity.WxzTreeEntity) v2_0).isDept()) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }

    public final kotlin.jvm.functions.Function2 getOnSelectionChangeListener()
    {
        return this.onSelectionChangeListener;
    }

    public final java.util.List getSelectedUsers()
    {
        java.util.Iterator v0_0 = this.getData();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            Object v2_0 = v0_1.next();
            boolean v3_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v2_0);
            if ((!v3_1.isDept()) && (v3_1.isChecked())) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }

    public final java.util.List getUsers()
    {
        java.util.Iterator v0_0 = this.getData();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            Object v2_0 = v0_1.next();
            if (!((com.yunke.common.net.entity.WxzTreeEntity) v2_0).isDept()) {
                v1_1.add(v2_0);
            }
        }
        return v1_1;
    }

    public void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p1)
    {
        super.setOnItemChildClickListener(p1);
        return;
    }

    public final void setOnSelectionChangeListener(kotlin.jvm.functions.Function2 p1)
    {
        this.onSelectionChangeListener = p1;
        return;
    }

    public final void updateSelectionState(int p2, boolean p3)
    {
        if ((p2 >= 0) && (p2 < this.getData().size())) {
            ((com.yunke.common.net.entity.WxzTreeEntity) this.getData().get(p2)).setChecked(p3);
            this.notifyItemChanged(p2);
        }
        return;
    }
}
