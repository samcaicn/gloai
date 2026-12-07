package com.yunke.guitask.window;
public final class TaskExecuteWindow$show$easyWindow$1$1$a extends android.content.BroadcastReceiver {
    public final synthetic android.widget.TextView a;
    public final synthetic android.widget.TextView b;
    public final synthetic com.yunke.guitask.window.TaskExecuteLogAdapter c;
    public final synthetic androidx.recyclerview.widget.RecyclerView d;

    public TaskExecuteWindow$show$easyWindow$1$1$a(android.widget.TextView p1, android.widget.TextView p2, com.yunke.guitask.window.TaskExecuteLogAdapter p3, androidx.recyclerview.widget.RecyclerView p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if (p3 != null) {
            androidx.recyclerview.widget.RecyclerView v2_8;
            androidx.recyclerview.widget.RecyclerView v2_5 = p3.getSerializableExtra("log");
            if (!(v2_5 instanceof com.yunke.guitask.window.TaskExecuteLogModel)) {
                v2_8 = 0;
            } else {
                v2_8 = ((com.yunke.guitask.window.TaskExecuteLogModel) v2_5);
            }
            if (v2_8 != null) {
                com.yunke.guitask.window.TaskExecuteLogAdapter v3_1 = v2_8.getType();
                if (v3_1 == 5) {
                    this.a.setText(v2_8.getMsg());
                    return;
                } else {
                    if (v3_1 == 6) {
                        this.b.setText(v2_8.getMsg());
                        return;
                    } else {
                        this.c.add(v2_8);
                        if (!this.c.getItems().isEmpty()) {
                            this.d.scrollToPosition((this.c.getItemCount() - 1));
                        }
                    }
                }
            }
        }
        return;
    }
}
