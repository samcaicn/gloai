package com.yunke.versioncontrol.net;
public class ApiDns implements okhttp3.Dns {

    public ApiDns()
    {
        return;
    }

    public java.util.List lookup(String p7)
    {
        if (p7 == null) {
            throw new java.net.UnknownHostException("hostname == null");
        } else {
            java.net.UnknownHostException v0_4 = new java.util.ArrayList();
            NullPointerException v7_4 = java.net.InetAddress.getAllByName(p7);
            String v1_1 = v7_4.length;
            int v3 = 0;
            while (v3 < v1_1) {
                NullPointerException v4 = v7_4[v3];
                if (!(v4 instanceof java.net.Inet4Address)) {
                    v0_4.add(v4);
                } else {
                    v0_4.add(0, v4);
                }
                v3++;
            }
            return v0_4;
        }
    }
}
