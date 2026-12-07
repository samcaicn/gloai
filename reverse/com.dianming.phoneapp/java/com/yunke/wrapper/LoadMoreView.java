package com.yunke.wrapper;
public class LoadMoreView extends android.widget.FrameLayout {
    private android.widget.TextView a;
    private android.widget.LinearLayout b;
    private android.view.ViewGroup c;
    private android.widget.TextView d;
    private boolean e;

    public LoadMoreView(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public LoadMoreView(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public LoadMoreView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.e = 1;
        super.b();
        return;
    }

    private void b()
    {
        android.view.ViewGroup v0_12 = ((android.view.ViewGroup) android.view.LayoutInflater.from(this.getContext()).inflate(com.yunke.enterprise.R$layout.item_load_more, 0));
        this.c = v0_12;
        this.a = ((android.widget.TextView) v0_12.findViewById(com.yunke.enterprise.R$id.tv_no_data));
        this.d = ((android.widget.TextView) this.c.findViewById(com.yunke.enterprise.R$id.tv_no_net));
        this.b = ((android.widget.LinearLayout) this.c.findViewById(com.yunke.enterprise.R$id.ll_loading));
        this.addView(this.c);
        return;
    }

    public void a()
    {
        this.c.setVisibility(8);
        return;
    }

    public void c()
    {
        this.f();
        this.d.setVisibility(4);
        this.a.setVisibility(4);
        this.b.setVisibility(0);
        return;
    }

    public void d()
    {
        this.f();
        this.a.setVisibility(4);
        this.b.setVisibility(4);
        this.d.setVisibility(0);
        return;
    }

    public void e()
    {
        this.f();
        this.d.setVisibility(4);
        this.b.setVisibility(4);
        this.a.setVisibility(0);
        return;
    }

    public void f()
    {
        int v1_1;
        if (!this.e) {
            v1_1 = 8;
        } else {
            v1_1 = 0;
        }
        this.c.setVisibility(v1_1);
        return;
    }

    public void setNeeded(boolean p1)
    {
        this.e = p1;
        return;
    }
}
