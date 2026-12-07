package com.yunke.common.utils;
public class w {

    public w()
    {
        return;
    }

    public static String a(android.content.Context p2)
    {
        String v2_10 = ((android.net.ConnectivityManager) p2.getSystemService("connectivity")).getActiveNetworkInfo();
        if (v2_10 != null) {
            if (v2_10.getType() != 1) {
                if (v2_10.getType() == 0) {
                    String v2_1 = v2_10.getSubtype();
                    if ((v2_1 != 4) && ((v2_1 != 1) && (v2_1 != 2))) {
                        if ((v2_1 != 3) && ((v2_1 != 8) && ((v2_1 != 6) && ((v2_1 != 5) && (v2_1 != 12))))) {
                            if (v2_1 == 13) {
                                return "4G";
                            }
                        } else {
                            return "3G";
                        }
                    } else {
                        return "2G";
                    }
                }
                return "";
            } else {
                return "wifi";
            }
        } else {
            return "null";
        }
    }

    public static boolean b()
    {
        int v0_7 = ((android.net.ConnectivityManager) com.yunke.common.i.c().a().getSystemService("connectivity"));
        if (v0_7 != 0) {
            int v0_1 = v0_7.getActiveNetworkInfo();
            if ((v0_1 != 0) && ((v0_1.isConnected()) && (v0_1.getState() == android.net.NetworkInfo$State.CONNECTED))) {
                return 1;
            }
        }
        return 0;
    }
}
