package com.yunke.shenlanvoice.Utils;
public class LLAllToos {

    public LLAllToos()
    {
        return;
    }

    public static String getRunTime(int p6)
    {
        int v3;
        StringBuffer v0_1 = new StringBuffer();
        int v1 = 0;
        if (p6 <= 60) {
            v3 = 0;
        } else {
            v3 = (p6 / 60);
            p6 %= 60;
        }
        if (v3 > 60) {
            v1 = (v3 / 60);
            v3 %= 60;
        }
        if (v1 > 0) {
            if (v1 < 10) {
                v0_1.append("0");
            }
            v0_1.append(v1);
            v0_1.append(":");
        }
        if (v3 < 10) {
            v0_1.append("0");
        }
        v0_1.append(v3);
        v0_1.append(":");
        if (p6 < 10) {
            v0_1.append("0");
        }
        v0_1.append(p6);
        return v0_1.toString();
    }
}
