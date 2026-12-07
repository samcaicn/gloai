package com.yunke.api.live;
public final class UplinkSpeedProber {
    public static final com.yunke.api.live.UplinkSpeedProber a;

    static UplinkSpeedProber()
    {
        com.yunke.api.live.UplinkSpeedProber.a = new com.yunke.api.live.UplinkSpeedProber();
        return;
    }

    private UplinkSpeedProber()
    {
        return;
    }

    public final Integer a(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        String v0_0 = System.nanoTime();
        Integer v5_1 = 0;
        try {
            String v6_3;
            String v6_13 = new java.net.URL(p6).openConnection();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_13, "null cannot be cast to non-null type java.net.HttpURLConnection");
            String v6_1 = ((java.net.HttpURLConnection) v6_13);
            try {
                v6_1.setRequestMethod("POST");
                v6_1.setDoOutput(1);
                v6_1.setConnectTimeout(8000);
                v6_1.setReadTimeout(8000);
                v6_1.setRequestProperty("Content-Type", "application/octet-stream");
                v6_1.setRequestProperty("Connection", "close");
                v6_1.setFixedLengthStreamingMode(262144);
                long v2_7 = new byte[262144];
                int v3_2 = v6_1.getOutputStream();
                try {
                    v3_2.write(v2_7);
                } catch (long v2_8) {
                    try {
                        throw v2_8;
                    } catch (Throwable v4) {
                        kotlin.io.b.a(v3_2, v2_8);
                        throw v4;
                    }
                }
                kotlin.io.b.a(v3_2, 0);
                long v2_9 = v6_1.getResponseCode();
                v6_1.disconnect();
                v6_3 = kotlin.Result.constructor-impl(Integer.valueOf(v2_9));
                if (kotlin.Result.isFailure-impl(v6_3)) {
                    v6_3 = 0;
                }
                String v6_6 = ((Integer) v6_3);
                if ((v6_6 != null) && ((v6_6.intValue() >= 200) && (v6_6.intValue() < 300))) {
                    long v2_18 = ((System.nanoTime() - v0_0) / ((long) 1000000));
                    if (v2_18 > 0) {
                        Integer v5_4 = ((int) (2097152000 / v2_18));
                        com.yunke.api.home.e.a.A(v5_4);
                        String v6_12 = new StringBuilder();
                        v6_12.append("uplink probe: ");
                        v6_12.append(v5_4);
                        v6_12.append("kbps in ");
                        v6_12.append(v2_18);
                        v6_12.append("ms");
                        android.util.Log.i("UplinkSpeedProber", v6_12.toString());
                        v5_1 = Integer.valueOf(v5_4);
                    } else {
                        return 0;
                    }
                }
                return v5_1;
            } catch (long v2_10) {
                v6_1.disconnect();
                throw v2_10;
            }
        } catch (String v6_4) {
            v6_3 = kotlin.Result.constructor-impl(kotlin.e.a(v6_4));
        }
    }

    public final void b()
    {
        String v9_1 = com.yunke.api.home.e.a.j();
        if (!kotlin.text.StringsKt__StringsKt.W(v9_1)) {
            c4.a.b(0, 0, 0, "uplink-probe", 0, new com.yunke.api.live.UplinkSpeedProber$probeAsync$1(v9_1), 23, 0);
            return;
        } else {
            return;
        }
    }
}
