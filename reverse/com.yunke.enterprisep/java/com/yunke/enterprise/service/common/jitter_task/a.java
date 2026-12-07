package com.yunke.enterprise.service.common.jitter_task;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic String b;
    public final synthetic Object c;

    public synthetic a(int p1, String p2, Object p3)
    {
        this.a = p1;
        this.c = p3;
        this.b = p2;
        return;
    }

    public final void run()
    {
        String v1 = this.b;
        com.yunke.enterprise.service.common.jitter_task.JitterTask$2 v2_0 = this.c;
        switch (this.a) {
            case 0:
                com.yunke.enterprise.service.common.jitter_task.JitterTask$1.a(((com.yunke.enterprise.service.common.jitter_task.JitterTask$1) v2_0), v1);
                return;
            default:
                com.yunke.enterprise.service.common.jitter_task.JitterTask$2.a(((com.yunke.enterprise.service.common.jitter_task.JitterTask$2) v2_0), v1);
                return;
        }
    }
}
