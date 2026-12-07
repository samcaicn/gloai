package com.yunke.live.business.avsync;
public final class c {
    public static final com.yunke.live.business.avsync.c a;
    public static final java.util.ArrayList b;

    static c()
    {
        com.yunke.live.business.avsync.c.a = new com.yunke.live.business.avsync.c();
        com.yunke.live.business.avsync.c.b = new java.util.ArrayList(8);
        return;
    }

    private c()
    {
        return;
    }

    public static synthetic void a(int p0)
    {
        com.yunke.live.business.avsync.c.c(p0);
        return;
    }

    public static final void c(int p8)
    {
        do {
            double v2 = 0;
            if (Thread.currentThread().isInterrupted()) {
                return;
            } else {
                v2 += Math.sqrt((((v2 % 4621819117588971520) + ((double) p8)) + 4591870180066957722));
            }
        } while(v2 <= 4831355200913801216);
    }

    public final declared_synchronized void b(int p7)
    {
        String v1_0 = 0;
        Object[] v7_4 = kotlin.ranges.a.l(p7, 0, 8);
        if (v7_4 <= null) {
            Object[] v7_5 = com.yunke.live.business.avsync.c.b;
            if (!v7_5.isEmpty()) {
                timber.log.Timber$b v0_1 = v7_5.size();
                java.util.ArrayList v2_0 = 0;
                while (v2_0 < v0_1) {
                    String v3_0 = v7_5.get(v2_0);
                    v2_0++;
                    ((Thread) v3_0).interrupt();
                }
                com.yunke.live.business.avsync.c.b.clear();
                timber.log.Timber$b v0_3 = new Object[0];
                timber.log.Timber.a.v("AvSync").k("load inject stopped", v0_3);
                return;
            }
        } else {
            String v4_0;
            timber.log.Timber$b v0_4 = com.yunke.live.business.avsync.c.b;
            if ((v0_4 == null) || (!v0_4.isEmpty())) {
                java.util.ArrayList v2_2 = v0_4.size();
                String v3_2 = 0;
                v4_0 = 0;
                while (v3_2 < v2_2) {
                    boolean v5_0 = v0_4.get(v3_2);
                    v3_2++;
                    if (((Thread) v5_0).isAlive()) {
                        v4_0++;
                        if (v4_0 < null) {
                            kotlin.collections.o.r();
                        }
                    }
                }
            } else {
                v4_0 = 0;
            }
            if (v4_0 < v7_4) {
                timber.log.Timber$b v0_5 = com.yunke.live.business.avsync.c.b;
                java.util.ArrayList v2_3 = v0_5.size();
                String v3_3 = 0;
                while (v3_3 < v2_3) {
                    String v4_2 = v0_5.get(v3_3);
                    v3_3++;
                    ((Thread) v4_2).interrupt();
                }
                com.yunke.live.business.avsync.c.b.clear();
                while (v1_0 < v7_4) {
                    java.util.ArrayList v2_5 = new com.yunke.live.business.avsync.b(v1_0);
                    String v3_5 = new StringBuilder();
                    v3_5.append("avsync-load-");
                    v3_5.append(v1_0);
                    timber.log.Timber$b v0_11 = new Thread(v2_5, v3_5.toString());
                    v0_11.setPriority(5);
                    v0_11.setDaemon(1);
                    v0_11.start();
                    com.yunke.live.business.avsync.c.b.add(v0_11);
                    v1_0++;
                }
                timber.log.Timber.a.v("AvSync").k("load inject started, cores=%d", new Object[] {Integer.valueOf(v7_4)}));
                return;
            } else {
            }
        }
        return;
    }
}
