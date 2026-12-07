package com.yunke.helper.condition;
public class ConditionLabelDetails implements com.yunke.helper.condition.Condition {

    public ConditionLabelDetails()
    {
        return;
    }

    public boolean c()
    {
        if ((com.yunke.helper.accessibility.n.J("android.widget.Button", "添加") == null) || (com.yunke.helper.accessibility.n.J("android.widget.Button", "移出") == null)) {
            return 0;
        } else {
            return 1;
        }
    }
}
