package com.yunke.aioutbound.view.script;
public final class ScriptListAdapter$CloseViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemScriptListBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final com.yunke.lib_common.listener.OnItemClickListener d;

    public ScriptListAdapter$CloseViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemScriptListBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.lib_common.listener.OnItemClickListener p4)
    {
        p2.getClass();
        p3.getClass();
        p4.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        int v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(p1.getContext(), 1084227584);
        p2.scriptRecyclerView.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
        p2.scriptRecyclerView.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_1));
        ee.x(v0_1, 0, v0_1, 0, p2.recordRecyclerView);
        return;
    }

    public final void bindData(Object p5, int p6)
    {
        ((com.yunke.aioutbound.bean.ScriptListBean) p5).getClass();
        android.widget.ImageButton v0_5 = new com.yunke.aioutbound.view.script.ScriptTagAdapter(0, 0, ((com.yunke.aioutbound.bean.ScriptListBean) p5).getStatus());
        v0_5.setList(((com.yunke.aioutbound.bean.ScriptListBean) p5).getTagList());
        n v1_0 = this.b;
        v1_0.scriptRecyclerView.setAdapter(v0_5);
        v1_0.tvScript.setTextColor(fn0.a(this.a.getContext(), un3.color_98AAC4));
        v1_0.recordRecyclerView.setVisibility(8);
        v1_0.tvAiReply.setVisibility(8);
        android.widget.ImageButton v0_4 = v1_0.ibMore;
        if (v0_4 != null) {
            v0_4.setOnClickListener(new n(this, p6, ((com.yunke.aioutbound.bean.ScriptListBean) p5), 29));
        }
        return;
    }
}
