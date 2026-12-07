package com.yunke.enterprise.service.common.jitter_task;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic String b;
    public final synthetic Object c;

    public synthetic b(Object p1, String p2, int p3)
    {
        this.a = p3;
        this.c = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.jitter_task.JitterTask$1.a(((com.yunke.enterprise.service.common.jitter_task.JitterTask$1) this.c), this.b);
                return;
            default:
                com.yunke.enterprise.service.common.jitter_task.JitterTask$2.a(((com.yunke.enterprise.service.common.jitter_task.JitterTask$2) this.c), this.b);
                return;
        }
    }
}
