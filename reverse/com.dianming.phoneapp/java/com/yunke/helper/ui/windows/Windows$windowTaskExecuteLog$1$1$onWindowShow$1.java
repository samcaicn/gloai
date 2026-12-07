package com.yunke.helper.ui.windows;
public final class Windows$windowTaskExecuteLog$1$1$onWindowShow$1 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.helper.ui.windows.adapter.TaskExecuteLogAdapter a;
    final synthetic com.google.android.material.progressindicator.LinearProgressIndicator b;
    final synthetic android.widget.TextView c;
    final synthetic androidx.recyclerview.widget.RecyclerView d;

    Windows$windowTaskExecuteLog$1$1$onWindowShow$1(com.yunke.helper.ui.windows.adapter.TaskExecuteLogAdapter p1, com.google.android.material.progressindicator.LinearProgressIndicator p2, android.widget.TextView p3, androidx.recyclerview.widget.RecyclerView p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        if (p4 != 0) {
            androidx.recyclerview.widget.RecyclerView v3_5 = ((com.yunke.repository.model.TaskExecuteLogModel) p4.getParcelableExtra("log"));
            int v4_13 = this.a.getData().size();
            int v0_1 = new StringBuilder();
            v0_1.append("WindowConsoleReceiver log=");
            v0_1.append(v3_5);
            v0_1.append("  size=");
            v0_1.append(v4_13);
            v0_1.append(" ");
            com.yunke.util.j.a("WindowConsoleReceiver", v0_1.toString());
            if (v3_5 != null) {
                if (v3_5.getType() != 6) {
                    if (v3_5.getType() != 5) {
                        this.a.addData(v3_5);
                        if (this.a.getData().size() > 0) {
                            this.d.scrollToPosition((this.a.getItemCount() - 1));
                        }
                    } else {
                        this.c.setText(v3_5.getMsg());
                        return;
                    }
                } else {
                    this.b.setProgress(v3_5.getNumber());
                    return;
                }
            }
        }
        return;
    }
}
