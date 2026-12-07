package com.yunke.material;
public class MultiSelectSprite extends android.widget.FrameLayout {
    private boolean a;
    private String b;
    private android.widget.TextView c;
    private android.widget.RelativeLayout d;

    public MultiSelectSprite(String p1, android.content.Context p2, boolean p3)
    {
        super(p2);
        super.b = p1;
        super.a = p3;
        super.b();
        super.c();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(com.yunke.helper.material.R$layout.item_publish_multi, this);
        this.c = ((android.widget.TextView) this.findViewById(com.yunke.helper.material.R$id.tv_name));
        this.d = ((android.widget.RelativeLayout) this.findViewById(com.yunke.helper.material.R$id.rl_container));
        this.setLayoutParams(new android.widget.GridLayout$LayoutParams(android.widget.GridLayout.spec(-2147483648), android.widget.GridLayout.spec(-2147483648, 1065353216)));
        return;
    }

    private void c()
    {
        this.c.setTextColor(this.getResources().getColorStateList(com.yunke.helper.material.R$color.color_lable, 0));
        this.c.setBackgroundResource(com.yunke.helper.material.R$drawable.selector_bg_multi);
        this.c.setText(this.b);
        this.c.setSelected(this.a);
        return;
    }

    public void a()
    {
        this.setSelected((this.a ^ 1));
        return;
    }

    public String getData()
    {
        return this.b;
    }

    public boolean isSelected()
    {
        return this.a;
    }

    public void setSelected(boolean p2)
    {
        if ((this.a ^ p2) != 0) {
            this.a = p2;
            this.c.setSelected(p2);
        }
        return;
    }
}
