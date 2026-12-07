package com.yunke.helper.util;
 class b$b implements java.lang.Runnable {
    final synthetic com.yunke.helper.util.b a;

    b$b(com.yunke.helper.util.b p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        java.io.BufferedReader v0_9 = this.a.g.writeLock();
        try {
            while(true) {
                Exception v1_7 = com.yunke.helper.util.b.d(this.a).readLine();
                StringBuffer v2_1 = new StringBuilder();
                v2_1.append(v1_7);
                v2_1.append("\n");
                Exception v1_4 = v2_1.toString();
                v0_9.lock();
                com.yunke.helper.util.b.c(this.a).append(v1_4);
                v0_9.unlock();
            }
            com.yunke.helper.util.b.d(this.a).close();
            return;
        } catch (java.io.BufferedReader v0_2) {
            v0_2.toString();
            com.yunke.helper.util.b.d(this.a).close();
            return;
        } catch (java.io.BufferedReader v0_3) {
            try {
                com.yunke.helper.util.b.d(this.a).close();
            } catch (Exception v1_2) {
                v1_2.toString();
            }
            throw v0_3;
        } catch (java.io.BufferedReader v0_8) {
            v0_8.toString();
            return;
        }
        if (v1_7 != null) {
        }
        com.yunke.helper.util.b.d(this.a).close();
        return;
    }
}
