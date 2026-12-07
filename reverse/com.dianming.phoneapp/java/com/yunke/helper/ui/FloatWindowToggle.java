package com.yunke.helper.ui;
public class FloatWindowToggle extends android.widget.Switch implements android.widget.CompoundButton$OnCheckedChangeListener {
    private String a;

    public FloatWindowToggle(android.content.Context p3)
    {
        super(p3);
        super.setPadding(0, super.getResources().getDimensionPixelSize(2131165270), 0, super.getResources().getDimensionPixelSize(2131165270));
        return;
    }

    public com.yunke.helper.ui.FloatWindowToggle a(String p2)
    {
        this.a = p2;
        this.setChecked(com.yunke.common.utils.b0.b(p2, 1));
        this.setOnCheckedChangeListener(this);
        return this;
    }

    public com.yunke.helper.ui.FloatWindowToggle b(String p1)
    {
        this.setText(p1);
        return this;
    }

    public void onCheckedChanged(android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.common.utils.b0.p(this.a, p2);
        return;
    }
}
