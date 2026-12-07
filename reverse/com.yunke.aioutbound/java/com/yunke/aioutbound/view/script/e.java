package com.yunke.aioutbound.view.script;
public final class e implements com.yunke.lib_common.listener.OnItemClickListener {
    public final synthetic com.yunke.aioutbound.view.script.ScriptListAdapter$ViewHolder a;
    public final synthetic com.yunke.aioutbound.bean.ScriptListBean b;

    public e(com.yunke.aioutbound.view.script.ScriptListAdapter$ViewHolder p1, com.yunke.aioutbound.bean.ScriptListBean p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onItemClick(android.view.View p1, int p2, Object p3)
    {
        p1.getClass();
        ((com.yunke.module_db.bean.ScriptTagDbBean) p3).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = this.a;
        com.yunke.lib_common.listener.OnItemClickListener v3_2 = v1_1.b;
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_1.a.rootView;
        v1_3.getClass();
        v3_2.onItemClick(v1_3, p2, this.b);
        return;
    }
}
