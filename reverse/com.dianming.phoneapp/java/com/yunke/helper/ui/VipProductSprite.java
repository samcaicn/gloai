package com.yunke.helper.ui;
public class VipProductSprite extends android.widget.FrameLayout {
    private android.widget.RelativeLayout a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private com.yunke.common.net.entity.VipProductEntity f;
    private final int[] g;

    public VipProductSprite(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public VipProductSprite(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, 0);
        return;
    }

    public VipProductSprite(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        super(p2, p3, p4);
        super.g = new int[] {2131233088, 2131233089, 2131233090});
        super.a(p2);
        return;
    }

    private void a(android.content.Context p2)
    {
        android.view.LayoutInflater.from(p2).inflate(2131558955, this);
        this.a = ((android.widget.RelativeLayout) this.findViewById(2131364375));
        this.b = ((android.widget.TextView) this.findViewById(2131365595));
        this.c = ((android.widget.TextView) this.findViewById(2131365797));
        this.d = ((android.widget.TextView) this.findViewById(2131366123));
        this.e = ((android.widget.TextView) this.findViewById(2131366126));
        return;
    }

    public boolean b()
    {
        return this.a.isSelected();
    }

    public com.yunke.helper.ui.VipProductSprite c(com.yunke.common.net.entity.VipProductEntity p7)
    {
        android.widget.TextView v7_5;
        this.f = p7;
        this.b.setText(p7.getName());
        if ((this.f.getFee() % 100) != 0) {
            v7_5 = String.valueOf((((float) this.f.getFee()) / 1120403456));
        } else {
            v7_5 = String.valueOf((this.f.getFee() / 100));
        }
        this.e.setText(v7_5);
        this.d.setText(this.f.getRemark());
        this.c.setText(this.f.getBounsText());
        return this;
    }

    public com.yunke.helper.ui.VipProductSprite d(int p3)
    {
        this.c.setBackgroundResource(this.g[(p3 % 3)]);
        return this;
    }

    public com.yunke.common.net.entity.VipProductEntity getEntity()
    {
        return this.f;
    }

    public void setSpriteSelect(boolean p2)
    {
        this.a.setSelected(p2);
        return;
    }
}
