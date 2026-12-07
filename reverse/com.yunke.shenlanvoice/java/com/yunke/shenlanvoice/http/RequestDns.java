package com.yunke.shenlanvoice.http;
public class RequestDns implements okhttp3.Dns {
    private long timeout;

    public RequestDns(long p3)
    {
        this.timeout = 5;
        this.timeout = p3;
        return;
    }

    static synthetic java.util.List lambda$lookup$0(String p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.net.InetAddress[] v6_1 = java.net.InetAddress.getAllByName(p6);
        int v1 = v6_1.length;
        int v3 = 0;
        while (v3 < v1) {
            java.net.InetAddress v4 = v6_1[v3];
            if (!(v4 instanceof java.net.Inet4Address)) {
                v0_1.add(v4);
            } else {
                v0_1.add(0, v4);
            }
            v3++;
        }
        return v0_1;
    }

    public java.util.List lookup(String p5)
    {
        if (p5 == null) {
            throw new java.net.UnknownHostException("hostname == null");
        } else {
            try {
                Exception v0_5 = new java.util.concurrent.FutureTask(new com.yunke.shenlanvoice.http.RequestDns$$ExternalSyntheticLambda0(p5));
                new Thread(v0_5).start();
                return ((java.util.List) v0_5.get(this.timeout, java.util.concurrent.TimeUnit.SECONDS));
            } catch (Exception v0_2) {
                java.net.UnknownHostException v1_3 = new java.net.UnknownHostException(new StringBuilder().append("Unable to resolve host ").append(p5).toString());
                v1_3.initCause(v0_2);
                throw v1_3;
            }
        }
    }
}
