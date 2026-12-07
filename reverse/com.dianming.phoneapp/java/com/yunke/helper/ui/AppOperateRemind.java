package com.yunke.helper.ui;
public class AppOperateRemind extends androidx.appcompat.widget.AppCompatTextView {

    public AppOperateRemind(android.content.Context p2)
    {
        this(p2, 0);
        return;
    }

    public AppOperateRemind(android.content.Context p2, android.util.AttributeSet p3)
    {
        this(p2, p3, -1);
        return;
    }

    public AppOperateRemind(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        super(p1, p2, p3);
        super.setText(String.format("%s操作提示", new Object[] {com.blankj.utilcode.util.h.l()})));
        return;
    }
}
