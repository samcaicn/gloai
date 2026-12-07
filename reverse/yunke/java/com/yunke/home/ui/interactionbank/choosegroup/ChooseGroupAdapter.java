package com.yunke.home.ui.interactionbank.choosegroup;
public final class ChooseGroupAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public int a;

    public ChooseGroupAdapter()
    {
        super(0, 1, 0);
        super.a = -1;
        return;
    }

    public static synthetic void m(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter.p(p0, p1, p2);
        return;
    }

    public static final void p(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v2_1 = p0.a;
        p0.a = p1;
        p0.notifyItemChanged(p1);
        if (v2_1 != -1) {
            p0.notifyItemChanged(v2_1);
        }
        return;
    }

    public final int n()
    {
        return this.a;
    }

    public void o(com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter$VH p2, int p3, com.yunke.home.model.vo.GroupVO p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        if (p4 != null) {
            int v0_2;
            p2.a().tvName.setText(p4.getName());
            o2.a v4_1 = p2.a();
            if (p3 != this.a) {
                v0_2 = 0;
            } else {
                v0_2 = 1;
            }
            v4_1.tvName.setSelected(v0_2);
            p2.a().tvName.setOnClickListener(new o2.a(this, p3));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter$VH) p1), p2, ((com.yunke.home.model.vo.GroupVO) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.q(p1, p2, p3);
    }

    public com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter$VH q(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter$VH v0_2 = new com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }
}
