package com.yunke.rpa.windows;
public final class a0 implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.live.databinding.FloatWindowBinding a;

    public a0(com.yunke.live.databinding.FloatWindowBinding p1)
    {
        this.a = p1;
        return;
    }

    public final kotlin.l a(int p6)
    {
        if (this.a.tvMsg.getLineCount() > 100) {
            this.a.tvMsg.setText("");
        }
        int v1_0 = 1;
        if (p6 == 1) {
            android.widget.TextView v2_1 = this.a.tvMsg;
            String v3_1 = com.yunke.rpa.windows.t0.n.format(new java.util.Date());
            StringBuilder v4_3 = new StringBuilder();
            v4_3.append(v3_1);
            v4_3.append("：视频:空闲\n");
            v2_1.append(v4_3.toString());
        } else {
            if (p6 == 2) {
                android.widget.TextView v2_4 = this.a.tvMsg;
                String v3_5 = com.yunke.rpa.windows.t0.n.format(new java.util.Date());
                StringBuilder v4_7 = new StringBuilder();
                v4_7.append(v3_5);
                v4_7.append("：视频:缓冲中...\n");
                v2_4.append(v4_7.toString());
            } else {
                if (p6 == 3) {
                    android.widget.TextView v2_6 = this.a.tvMsg;
                    String v3_9 = com.yunke.rpa.windows.t0.n.format(new java.util.Date());
                    StringBuilder v4_11 = new StringBuilder();
                    v4_11.append(v3_9);
                    v4_11.append("：视频:播放中\n");
                    v2_6.append(v4_11.toString());
                } else {
                    if (p6 == 4) {
                        android.widget.TextView v2_9 = this.a.tvMsg;
                        String v3_13 = com.yunke.rpa.windows.t0.n.format(new java.util.Date());
                        StringBuilder v4_15 = new StringBuilder();
                        v4_15.append(v3_13);
                        v4_15.append("：视频:播放结束\n");
                        v2_9.append(v4_15.toString());
                    }
                }
            }
        }
        this.a.scrollView.fullScroll(130);
        if (p6 != 3) {
            v1_0 = 0;
        }
        this.a.ivPlayState.setSelected(v1_0);
        return kotlin.l.a;
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.a(((Number) p1).intValue());
    }
}
