package com.yunke.guitask.databinding;
public final class ItemTaskExecuteLogBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTaskExecuteLog;

    private ItemTaskExecuteLogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvTaskExecuteLog = p2;
        return;
    }

    public static com.yunke.guitask.databinding.ItemTaskExecuteLogBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.guitask.R$id.tv_task_execute_log;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.guitask.databinding.ItemTaskExecuteLogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.guitask.databinding.ItemTaskExecuteLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.guitask.databinding.ItemTaskExecuteLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.guitask.databinding.ItemTaskExecuteLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.guitask.databinding.ItemTaskExecuteLogBinding v2_1 = p2.inflate(com.yunke.guitask.R$layout.item_task_execute_log, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.guitask.databinding.ItemTaskExecuteLogBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
