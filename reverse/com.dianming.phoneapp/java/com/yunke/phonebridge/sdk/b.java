package com.yunke.phonebridge.sdk;
public final class b {
    private static final float a = 1036831949;
    private static final int b = 200;
    private static final float c = 1017370378;
    private static volatile float d = 0;
    private static volatile boolean e = False;
    private static int f;
    private static long g;
    private static long h;
    private static long i;

    static b()
    {
        return;
    }

    public b()
    {
        return;
    }

    private static short[] a(byte[] p2)
    {
        short[] v0_2 = new short[(p2.length / 2)];
        java.nio.ByteBuffer.wrap(p2).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(v0_2);
        return v0_2;
    }

    private static float b(short[] p6)
    {
        if (p6.length != 0) {
            double v1_0 = 0;
            double v3_0 = 0;
            while (v3_0 < p6.length) {
                v1_0 += (((double) p6[v3_0]) * ((double) p6[v3_0]));
                v3_0++;
            }
            return ((float) Math.sqrt((v1_0 / ((double) p6.length))));
        } else {
            return 0;
        }
    }

    private static float c(short[] p5)
    {
        if (p5.length != 0) {
            int v1 = 0;
            int v2 = 0;
            while (v1 < p5.length) {
                if (Math.abs(p5[v1]) > 200) {
                    v2++;
                }
                v1++;
            }
            return (((float) v2) / ((float) p5.length));
        } else {
            return 0;
        }
    }

    private static float d()
    {
        return 1070386381;
    }

    private static int e()
    {
        return 500;
    }

    public static String f()
    {
        String v2_1;
        String v0_0 = com.yunke.phonebridge.sdk.b.g;
        if (v0_0 <= 0) {
            v2_1 = 0;
        } else {
            v2_1 = ((((float) com.yunke.phonebridge.sdk.b.h) * 1120403456) / ((float) v0_0));
        }
        String v0_2 = new StringBuilder();
        v0_2.append("总帧数=");
        v0_2.append(com.yunke.phonebridge.sdk.b.g);
        v0_2.append(", 静音帧=");
        v0_2.append(com.yunke.phonebridge.sdk.b.h);
        v0_2.append(", 静音率=");
        v0_2.append(String.format("%.1f", new Object[] {Float.valueOf(v2_1)})));
        v0_2.append("%, 噪声基线=");
        v0_2.append(String.format("%.1f", new Object[] {Float.valueOf(com.yunke.phonebridge.sdk.b.d)})));
        return v0_2.toString();
    }

    public static boolean g(byte[] p4)
    {
        int v4_1 = com.yunke.phonebridge.sdk.b.j(p4);
        if ((v4_1 != 0) && (v4_1.length != 0)) {
            int v2 = 0;
            while (v2 < v4_1.length) {
                if (v4_1[v2] == 0) {
                    v2++;
                } else {
                    return 1;
                }
            }
        }
        return 0;
    }

    private static boolean h(float p4, float p5)
    {
        if ((p4 <= ((float) com.yunke.phonebridge.sdk.b.e())) || (p5 <= 1036831949)) {
            int v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        if ((!com.yunke.phonebridge.sdk.b.e) || ((com.yunke.phonebridge.sdk.b.d <= 0) || (p4 <= (com.yunke.phonebridge.sdk.b.d * com.yunke.phonebridge.sdk.b.d())))) {
            int v4_2 = 0;
        } else {
            v4_2 = 1;
        }
        if ((v5_1 == 0) && (v4_2 == 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    private static void i(float p4, boolean p5)
    {
        p4 = System.currentTimeMillis();
        if ((p4 - com.yunke.phonebridge.sdk.b.i) > 5000) {
            com.yunke.phonebridge.sdk.b.i = p4;
        }
        return;
    }

    public static byte[] j(byte[] p4)
    {
        if ((p4 != null) && (p4.length != 0)) {
            if ((p4.length % 2) == 0) {
                com.yunke.phonebridge.sdk.b.g = (com.yunke.phonebridge.sdk.b.g + 1);
                long v0_1 = com.yunke.phonebridge.sdk.b.a(p4);
                float v1 = com.yunke.phonebridge.sdk.b.b(v0_1);
                long v0_2 = com.yunke.phonebridge.sdk.b.c(v0_1);
                com.yunke.phonebridge.sdk.b.l(v1, v0_2);
                long v0_3 = com.yunke.phonebridge.sdk.b.h(v1, v0_2);
                com.yunke.phonebridge.sdk.b.i(v1, v0_3);
                if (v0_3 == 0) {
                    com.yunke.phonebridge.sdk.b.h = (com.yunke.phonebridge.sdk.b.h + 1);
                    p4 = new byte[p4.length];
                    return p4;
                }
            }
            return p4;
        }
        return p4;
    }

    public static void k()
    {
        com.yunke.phonebridge.sdk.b.d = 0;
        com.yunke.phonebridge.sdk.b.e = 0;
        com.yunke.phonebridge.sdk.b.f = 0;
        com.yunke.phonebridge.sdk.b.g = 0;
        com.yunke.phonebridge.sdk.b.h = 0;
        com.yunke.phonebridge.sdk.b.i = 0;
        return;
    }

    private static void l(float p2, float p3)
    {
        if ((p2 >= (((float) com.yunke.phonebridge.sdk.b.e()) * 1069547520)) || (p3 >= 1045220557)) {
            float v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        if (com.yunke.phonebridge.sdk.b.e) {
            if (v3_1 != 0) {
                com.yunke.phonebridge.sdk.b.d = ((com.yunke.phonebridge.sdk.b.d * 1065017672) + (p2 * 1017370378));
            }
            return;
        } else {
            float v3_5 = com.yunke.phonebridge.sdk.b.f;
            if (v3_5 >= 50) {
                com.yunke.phonebridge.sdk.b.e = 1;
                return;
            } else {
                if (v3_5 != 0) {
                    com.yunke.phonebridge.sdk.b.d = ((com.yunke.phonebridge.sdk.b.d * 1063675494) + (p2 * 1036831949));
                } else {
                    com.yunke.phonebridge.sdk.b.d = p2;
                }
                com.yunke.phonebridge.sdk.b.f = (com.yunke.phonebridge.sdk.b.f + 1);
                return;
            }
        }
    }
}
