package com.yunke.versioncontrol.utils;
public class Base64Decoder extends java.io.FilterInputStream {
    private static final char[] chars;
    private static final int[] ints;
    private int carryOver;
    private int charCount;

    static Base64Decoder()
    {
        int v1_0 = new char[64];
        v1_0 = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        com.yunke.versioncontrol.utils.Base64Decoder.chars = v1_0;
        int v1_3 = new int[128];
        com.yunke.versioncontrol.utils.Base64Decoder.ints = v1_3;
        int v1_1 = 0;
        while (v1_1 < 64) {
            com.yunke.versioncontrol.utils.Base64Decoder.ints[com.yunke.versioncontrol.utils.Base64Decoder.chars[v1_1]] = v1_1;
            v1_1++;
        }
        return;
    }

    public Base64Decoder(java.io.InputStream p1)
    {
        super(p1);
        return;
    }

    public static String byteArrayToHexString(byte[] p5)
    {
        java.util.Locale v0_1 = new StringBuilder((p5.length * 2));
        int v1_2 = p5.length;
        int v2 = 0;
        while (v2 < v1_2) {
            String v3_1 = (p5[v2] & 255);
            if (v3_1 < 16) {
                v0_1.append(48);
            }
            v0_1.append(Integer.toHexString(v3_1));
            v2++;
        }
        return v0_1.toString().toUpperCase(java.util.Locale.US);
    }

    public static String decode(String p1)
    {
        return new String(com.yunke.versioncontrol.utils.Base64Decoder.decodeToBytes(p1));
    }

    public static byte[] decodeToBytes(String p7)
    {
        try {
            byte[] v7_6 = p7.getBytes("UTF-8");
        } catch (java.io.UnsupportedEncodingException) {
            v7_6 = 0;
        }
        com.yunke.versioncontrol.utils.Base64Decoder v1_2 = new com.yunke.versioncontrol.utils.Base64Decoder(new java.io.ByteArrayInputStream(v7_6));
        java.io.ByteArrayOutputStream v2_0 = new java.io.ByteArrayOutputStream(((int) (((double) v7_6.length) * 4604210043045952881)));
        try {
            byte[] v7_4 = new byte[4096];
        } catch (java.io.IOException) {
            return 0;
        }
        while(true) {
            int v3_2 = v1_2.read(v7_4);
            if (v3_2 == -1) {
                break;
            }
            v2_0.write(v7_4, 0, v3_2);
        }
        v2_0.close();
        return v2_0.toByteArray();
    }

    public int read()
    {
        do {
            int v0_2 = this.in.read();
            if (v0_2 != -1) {
            } else {
                return -1;
            }
        } while(Character.isWhitespace(((char) v0_2)));
        int v2_5 = this.charCount;
        this.charCount = (v2_5 + 1);
        if (v0_2 != 61) {
            int v0_1 = com.yunke.versioncontrol.utils.Base64Decoder.ints[v0_2];
            int v2_0 = (v2_5 % 4);
            if (v2_0 != 0) {
                if (v2_0 != 1) {
                    if (v2_0 != 2) {
                        if (v2_0 != 3) {
                            return -1;
                        } else {
                            return (((this.carryOver << 6) + v0_1) & 255);
                        }
                    } else {
                        int v1_7 = (((this.carryOver << 4) + (v0_1 >> 2)) & 255);
                        this.carryOver = (v0_1 & 3);
                        return v1_7;
                    }
                } else {
                    int v1_11 = (((this.carryOver << 2) + (v0_1 >> 4)) & 255);
                    this.carryOver = (v0_1 & 15);
                    return v1_11;
                }
            } else {
                this.carryOver = (v0_1 & 63);
                return this.read();
            }
        } else {
            return -1;
        }
    }

    public int read(byte[] p4, int p5, int p6)
    {
        if (p4.length < ((p6 + p5) - 1)) {
            byte v1_5 = new StringBuilder("The input buffer is too small: ");
            v1_5.append(p6);
            v1_5.append(" bytes requested starting at offset ");
            v1_5.append(p5);
            v1_5.append(" while the buffer  is only ");
            throw new java.io.IOException(org.bouncycastle.asn1.cmc.a.g(v1_5, p4.length, " bytes long."));
        } else {
            int v0_2 = 0;
            while (v0_2 < p6) {
                byte v1_2 = this.read();
                if ((v1_2 != -1) || (v0_2 != 0)) {
                    if (v1_2 == -1) {
                        break;
                    }
                    p4[(p5 + v0_2)] = ((byte) v1_2);
                    v0_2++;
                } else {
                    return -1;
                }
            }
            return v0_2;
        }
    }
}
