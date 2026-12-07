package com.yunke.aioutbound.view.script;
public final class ScriptListAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int d;
    public final com.yunke.aioutbound.databinding.ItemScriptListBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public ScriptListAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemScriptListBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.lib_common.listener.OnItemClickListener p4)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        int v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(p1.getContext(), 1084227584);
        p2.scriptRecyclerView.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
        p2.scriptRecyclerView.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_1));
        ee.x(v0_1, 0, v0_1, 0, p2.recordRecyclerView);
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        ((com.yunke.aioutbound.bean.ScriptListBean) p5).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = new com.yunke.aioutbound.view.script.ScriptTagAdapter(new com.yunke.aioutbound.view.script.e(this, ((com.yunke.aioutbound.bean.ScriptListBean) p5)), 0, ((com.yunke.aioutbound.bean.ScriptListBean) p5).getStatus());
        v0_5.setList(((com.yunke.aioutbound.bean.ScriptListBean) p5).getTagList());
        o04 v1_1 = this.a;
        v1_1.scriptRecyclerView.setAdapter(v0_5);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new com.yunke.aioutbound.view.script.ScriptRecordAdapter(this.c, p6);
        if (((com.yunke.aioutbound.bean.ScriptListBean) p5).getRecordList() != null) {
            v0_1.setList(((com.yunke.aioutbound.bean.ScriptListBean) p5).getRecordList());
        }
        v1_1.recordRecyclerView.setAdapter(v0_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v1_1.ibMore;
        if (v0_3 != null) {
            v0_3.setOnClickListener(new o04(this, p6, ((com.yunke.aioutbound.bean.ScriptListBean) p5), 0));
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = v1_1.rootView;
        if (v0_4 != null) {
            v0_4.setOnClickListener(new o04(this, p6, ((com.yunke.aioutbound.bean.ScriptListBean) p5), 1));
        }
        return;
    }
}
