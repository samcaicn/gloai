package com.yunke.material.card;
public abstract class WindowMaterialAbstractCard extends androidx.recyclerview.widget.RecyclerView$ViewHolder implements android.view.View$OnClickListener {
    protected static android.view.LayoutInflater c;
    protected x2.b a;
    protected android.content.Context b;

    static WindowMaterialAbstractCard()
    {
        com.yunke.material.card.WindowMaterialAbstractCard.c = android.view.LayoutInflater.from(com.yunke.view.n.c().b());
        return;
    }

    public WindowMaterialAbstractCard(int p3, android.view.ViewGroup p4, android.content.Context p5)
    {
        super(com.yunke.material.card.WindowMaterialAbstractCard.c.inflate(p3, p4, 0));
        super.b = p5;
        super.itemView.setOnClickListener(super);
        return;
    }

    protected void a(x2.b p1)
    {
        this.a = p1;
        if (p1 != null) {
            this.b(p1);
            return;
        } else {
            return;
        }
    }

    protected abstract void b(x2.b p0);

    public x2.b c()
    {
        return this.a;
    }

    protected abstract void d(android.view.View p0, x2.b p1);

    public void onClick(android.view.View p2)
    {
        if (p2 == this.itemView) {
            x2.b v0_1 = this.a;
            if (v0_1 != null) {
                this.d(p2, v0_1);
            }
        }
        return;
    }
}
