package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelLabelAdapter extends com.chad.library.adapter4.BaseMultiItemAdapter {
    public static final com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$Companion Companion;
    public boolean c;
    public long d;
    public final long e;
    public com.yunke.home.ui.interactionbank.detail.keyword.d f;

    static TiktokChooseLabelLabelAdapter()
    {
        com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.Companion = new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$Companion(0);
        return;
    }

    public TiktokChooseLabelLabelAdapter(boolean p5)
    {
        this(0, 1, 0);
        this.c = p5;
        this.e = 100;
        this.m(1, new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$a(this)).m(2, new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$b()).m(3, new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$c(this)).m(4, new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$d(this)).o(new com.yunke.home.ui.interactionbank.detail.keyword.q());
        return;
    }

    public static synthetic int p(int p0, java.util.List p1)
    {
        return com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.q(p0, p1);
    }

    public static final int q(int p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        return ((com.yunke.home.ui.interactionbank.detail.keyword.f) p2.get(p1)).b();
    }

    public static final synthetic boolean r(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.d s(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p0)
    {
        return p0.f;
    }

    public static final synthetic long t(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p2)
    {
        return p2.e;
    }

    public static final synthetic long u(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p2)
    {
        return p2.d;
    }

    public static final synthetic void v(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p0, long p1)
    {
        p0.d = p1;
        return;
    }

    public final void setOnChannelDragListener(com.yunke.home.ui.interactionbank.detail.keyword.d p1)
    {
        this.f = p1;
        return;
    }

    public final boolean w(int p2)
    {
        int v1_6 = ((com.yunke.home.ui.interactionbank.detail.keyword.f) this.getItems().get(p2)).a();
        int v2_1 = 0;
        if ((v1_6 != 0) && (v1_6.isSort() == 0)) {
            v2_1 = 1;
        }
        return (v2_1 ^ 1);
    }

    public final void x(boolean p1)
    {
        this.c = p1;
        this.notifyDataSetChanged();
        return;
    }
}
