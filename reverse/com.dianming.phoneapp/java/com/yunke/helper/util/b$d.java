package com.yunke.helper.util;
 class b$d implements java.lang.Runnable {
    final synthetic Thread a;
    final synthetic Thread b;
    final synthetic com.yunke.helper.util.b c;

    b$d(com.yunke.helper.util.b p1, Thread p2, Thread p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void run()
    {
        try {
            this.a.join();
            this.b.join();
            com.yunke.helper.util.b.b(this.c).waitFor();
            com.yunke.helper.util.b.e(this.c, 0);
            return;
        } catch (Exception) {
            com.yunke.helper.util.b.e(this.c, 0);
            return;
        } catch (Throwable v1_1) {
            com.yunke.helper.util.b.e(this.c, 0);
            throw v1_1;
        }
    }
}
