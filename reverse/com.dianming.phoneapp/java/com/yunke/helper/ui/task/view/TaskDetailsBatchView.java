package com.yunke.helper.ui.task.view;
public class TaskDetailsBatchView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.ImageView c;

    public TaskDetailsBatchView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560474, this);
        this.b = ((android.widget.TextView) this.findViewById(2131365088));
        this.a = ((android.widget.TextView) this.findViewById(2131365084));
        this.c = ((android.widget.ImageView) this.findViewById(2131363351));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p6)
    {
        if (p6 != null) {
            if (!"7".equals(p6.getTaskType())) {
                if (!"8".equals(p6.getTaskType())) {
                    if ("9".equals(p6.getTaskType())) {
                        this.c.setImageResource(2131231367);
                        android.widget.TextView v0_5 = this.a;
                        StringBuilder v3_3 = new StringBuilder();
                        v3_3.append("涉及到");
                        v3_3.append(p6.getTaskQuan());
                        v3_3.append("个好友数据");
                        v0_5.setText(v3_3.toString());
                    }
                } else {
                    this.c.setImageResource(2131231367);
                    android.widget.TextView v0_7 = this.a;
                    StringBuilder v3_5 = new StringBuilder();
                    v3_5.append("涉及到");
                    v3_5.append(p6.getTaskQuan());
                    v3_5.append("个好友数据");
                    v0_7.setText(v3_5.toString());
                }
            } else {
                this.c.setImageResource(2131231368);
                android.widget.TextView v0_10 = this.a;
                StringBuilder v3_8 = new StringBuilder();
                v3_8.append("涉及到");
                v3_8.append(p6.getTaskQuan());
                v3_8.append("个好友数据");
                v0_10.setText(v3_8.toString());
            }
            this.b.setText(String.format("%s / %s", new Object[] {Integer.valueOf(p6.getDoneQuan()), Integer.valueOf(p6.getTaskQuan())})));
            return;
        } else {
            return;
        }
    }
}
