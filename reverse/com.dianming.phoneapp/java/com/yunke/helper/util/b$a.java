package com.yunke.helper.util;
 class b$a implements java.lang.Runnable {
    final synthetic int a;
    final synthetic com.yunke.helper.util.b b;

    b$a(com.yunke.helper.util.b p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void run()
    {
        Thread.sleep(((long) this.a));
        try {
            com.yunke.helper.util.b.b(this.b).exitValue();
        } catch (IllegalThreadStateException) {
            com.yunke.helper.util.b.b(this.b).destroy();
        }
        return;
    }
}
