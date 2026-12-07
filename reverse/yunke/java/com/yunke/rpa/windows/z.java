package com.yunke.rpa.windows;
public final class z implements kotlinx.coroutines.flow.d {
    public final synthetic com.yunke.live.databinding.FloatWindowBinding a;

    public z(com.yunke.live.databinding.FloatWindowBinding p1)
    {
        this.a = p1;
        return;
    }

    public final Object emit(Object p2, kotlin.coroutines.c p3)
    {
        if (((String) p2) != null) {
            if (this.a.tvMsg.getLineCount() > 100) {
                this.a.tvMsg.setText("");
            }
            this.a.tvMsg.append(((String) p2));
            this.a.tvMsg.append("\n");
            this.a.scrollView.fullScroll(130);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
