package com.yunke.helper.ui.task;
public class TaskMoreDetailsActivity extends com.yunke.view.YunkeBaseActivity {
    private com.yunke.view.TitlebarUI a;
    private androidx.recyclerview.widget.RecyclerView b;
    private com.yunke.helper.ui.task.adapter.TaskMoreDetailsAdapter c;
    private String d;
    private java.util.Map e;
    private java.util.List f;
    com.chad.library.adapter.base.listener.OnItemChildClickListener g;

    public TaskMoreDetailsActivity()
    {
        this.e = new java.util.HashMap();
        this.f = new java.util.ArrayList();
        this.g = new com.yunke.helper.ui.task.TaskMoreDetailsActivity$2(this);
        return;
    }

    public static synthetic int J(androidx.recyclerview.widget.GridLayoutManager p0, int p1, int p2)
    {
        p0 = 2;
        if (p1 != 2) {
            p0 = 6;
        }
        return p0;
    }

    static bridge synthetic com.yunke.helper.ui.task.adapter.TaskMoreDetailsAdapter K(com.yunke.helper.ui.task.TaskMoreDetailsActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic java.util.Map L(com.yunke.helper.ui.task.TaskMoreDetailsActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic java.util.List M(com.yunke.helper.ui.task.TaskMoreDetailsActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic void N(com.yunke.helper.ui.task.TaskMoreDetailsActivity p0, java.util.List p1)
    {
        p0.P(p1);
        return;
    }

    private void O(String p1)
    {
        return;
    }

    private void P(java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            this.c.remove(((com.yunke.helper.entity.TaskMoreDetailsMultiEntity) v3_1.next()));
        }
        return;
    }

    private void Q()
    {
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.b = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131364438));
        return;
    }

    private void R()
    {
        com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(this.d)).enqueue(new com.yunke.helper.ui.task.TaskMoreDetailsActivity$1(this));
        return;
    }

    private void S()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.task.adapter.TaskMoreDetailsAdapter();
        this.c = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131365664, 2131363594, 2131363820, 2131362468}));
        this.c.setOnItemChildClickListener(this.g);
        this.c.setAnimationEnable(1);
        this.c.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        this.b.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 6));
        this.c.setGridSpanSizeLookup(new com.yunke.helper.ui.task.j());
        this.b.addItemDecoration(new com.yunke.view.GridItemDividerDecoration(this));
        this.b.setAdapter(this.c);
        return;
    }

    private void T()
    {
        this.a.a(this, "素材列表");
        return;
    }

    protected void initView()
    {
        this.d = this.getIntent().getStringExtra("task_key");
        this.Q();
        this.T();
        this.S();
        this.R();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558674;
    }
}
