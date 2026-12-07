package com.yunke.versioncontrol.widget;
public class YunkeListView extends android.widget.ListView {

    public YunkeListView(android.content.Context p1)
    {
        super(p1);
        super.initView();
        return;
    }

    public YunkeListView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.initView();
        return;
    }

    public YunkeListView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.initView();
        return;
    }

    private void initView()
    {
        this.setDivider(0);
        this.setCacheColorHint(0);
        this.setSelector(new android.graphics.drawable.ColorDrawable());
        return;
    }
}
