package com.yunke.util;
public class MemTools {

    public MemTools()
    {
        return;
    }

    public static byte[] getBytes(int p0, int p1)
    {
        while (p0 >= p1) {
            try {
                int v0_2 = new byte[p0];
                return v0_2;
            } catch (Exception) {
                p0 = (v0_2 / 2);
            }
        }
        return 0;
    }
}
