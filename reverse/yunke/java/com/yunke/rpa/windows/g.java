package com.yunke.rpa.windows;
public final class g extends android.content.BroadcastReceiver {
    public final synthetic android.widget.TextView a;
    public final synthetic com.yunke.rpa.windows.v b;
    public final synthetic androidx.recyclerview.widget.RecyclerView c;

    public g(android.widget.TextView p1, com.yunke.rpa.windows.v p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if (p3 != null) {
            androidx.recyclerview.widget.RecyclerView v2_7 = ((com.yunke.rpa.windows.TaskExecuteLogModel) p3.getParcelableExtra("log"));
            if ((v2_7 != null) && (v2_7.getType() != 6)) {
                if (v2_7.getType() != 5) {
                    this.b.add(v2_7);
                    if (!this.b.getItems().isEmpty()) {
                        this.c.scrollToPosition((this.b.getItemCount() - 1));
                    }
                } else {
                    this.a.setText(v2_7.getMsg());
                    return;
                }
            }
        }
        return;
    }
}
