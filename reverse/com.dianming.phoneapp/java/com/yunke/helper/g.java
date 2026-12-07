package com.yunke.helper;
public class g {

    public g()
    {
        return;
    }

    public String a(android.content.Context p5, String p6)
    {
        StringBuilder v0_1 = new StringBuilder();
        java.io.BufferedReader v1 = 0;
        try {
            java.io.BufferedReader v2_0 = new java.io.BufferedReader(new java.io.InputStreamReader(p5.getAssets().open(p6)));
            try {
                while(true) {
                    Throwable v5_2 = v2_0.readLine();
                    v0_1.append(v5_2);
                }
                v2_0.close();
                return v0_1.toString();
            } catch (java.io.IOException) {
                v1 = v2_0;
                if (v1 == null) {
                    return v0_1.toString();
                } else {
                    v1.close();
                    return v0_1.toString();
                }
            } catch (Throwable v5_1) {
                v1 = v2_0;
                try {
                    if (v1 != null) {
                        v1.close();
                    }
                } catch (java.io.IOException) {
                }
                throw v5_1;
            }
            if (v5_2 != null) {
            }
        } catch (java.io.IOException) {
        } catch (Throwable v5_1) {
        } catch (java.io.IOException) {
            return v0_1.toString();
        }
    }
}
