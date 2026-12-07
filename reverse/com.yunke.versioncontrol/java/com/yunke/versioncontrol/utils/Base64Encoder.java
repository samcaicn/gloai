package com.yunke.versioncontrol.utils;
public class Base64Encoder extends java.io.FilterOutputStream implements java.lang.AutoCloseable {
    private static final char[] chars;
    private int carryOver;
    private int charCount;

    static Base64Encoder()
    {
        char[] v0_1 = new char[64];
        v0_1 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        com.yunke.versioncontrol.utils.Base64Encoder.chars = v0_1;
        return;
    }

    public Base64Encoder(java.io.OutputStream p1)
    {
        super(p1);
        return;
    }

    public static String encode(String p1)
    {
        try {
            String v1_1 = p1.getBytes("UTF-8");
        } catch (java.io.UnsupportedEncodingException) {
            v1_1 = 0;
        }
        return com.yunke.versioncontrol.utils.Base64Encoder.encode(v1_1);
    }

    public static String encode(byte[] p5)
    {
        java.io.ByteArrayOutputStream v0_1 = new java.io.ByteArrayOutputStream(((int) (((double) p5.length) * 4608848750662144492)));
        com.yunke.versioncontrol.utils.Base64Encoder v1_5 = new com.yunke.versioncontrol.utils.Base64Encoder(v0_1);
        try {
            v1_5.write(p5);
            v1_5.close();
            return v0_1.toString("UTF-8");
        } catch (java.io.IOException) {
            return 0;
        }
    }

    public void close()
    {
        java.io.OutputStream v0_0 = this.charCount;
        if ((v0_0 % 3) != 1) {
            if ((v0_0 % 3) == 2) {
                this.out.write(com.yunke.versioncontrol.utils.Base64Encoder.chars[((this.carryOver << 2) & 63)]);
                this.out.write(61);
            }
        } else {
            this.out.write(com.yunke.versioncontrol.utils.Base64Encoder.chars[((this.carryOver << 4) & 63)]);
            this.out.write(61);
            this.out.write(61);
        }
        super.close();
        return;
    }

    public void write(int p5)
    {
        if (p5 < 0) {
            p5 += 256;
        }
        java.io.OutputStream v0_5 = this.charCount;
        if ((v0_5 % 3) != 0) {
            if ((v0_5 % 3) != 1) {
                if ((v0_5 % 3) == 2) {
                    char[] v3 = com.yunke.versioncontrol.utils.Base64Encoder.chars;
                    this.out.write(v3[(((this.carryOver << 2) + (p5 >> 6)) & 63)]);
                    this.out.write(v3[(p5 & 63)]);
                    this.carryOver = 0;
                }
            } else {
                java.io.OutputStream v0_10 = (((this.carryOver << 4) + (p5 >> 4)) & 63);
                this.carryOver = (p5 & 15);
                this.out.write(com.yunke.versioncontrol.utils.Base64Encoder.chars[v0_10]);
            }
        } else {
            java.io.OutputStream v0_12 = (p5 >> 2);
            this.carryOver = (p5 & 3);
            this.out.write(com.yunke.versioncontrol.utils.Base64Encoder.chars[v0_12]);
        }
        int v5_9 = (this.charCount + 1);
        this.charCount = v5_9;
        if ((v5_9 % 57) == 0) {
            this.out.write(10);
        }
        return;
    }

    public void write(byte[] p3, int p4, int p5)
    {
        int v0 = 0;
        while (v0 < p5) {
            this.write(p3[(p4 + v0)]);
            v0++;
        }
        return;
    }
}
