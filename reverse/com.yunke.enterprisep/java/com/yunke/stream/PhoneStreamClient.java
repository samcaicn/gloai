package com.yunke.stream;
public class PhoneStreamClient {
    private static final String[] HOST_PACKAGES = None;
    private static final String SERVICE_CLASS = "com.yunke.enterprisep.service.stream.PhoneStreamService";
    private static final String TAG = "PhoneStreamClient";
    private static volatile com.yunke.stream.PhoneStreamClient instance;
    private android.content.Context appContext;
    private final android.content.ServiceConnection connection;
    private com.yunke.stream.IPhoneStreamService service;

    public static PhoneStreamClient()
    {
        com.yunke.stream.PhoneStreamClient.HOST_PACKAGES = new String[] {"com.yunke.enterprisep.service", "com.yunke.enterprisep.miui", "com.yunke.enterprisep.companymode"});
        return;
    }

    private PhoneStreamClient()
    {
        this.connection = new com.yunke.stream.PhoneStreamClient$1(this);
        return;
    }

    public static bridge synthetic void a(com.yunke.stream.PhoneStreamClient p0, com.yunke.stream.IPhoneStreamService p1)
    {
        p0.service = p1;
        return;
    }

    public static bridge synthetic void b(com.yunke.stream.PhoneStreamClient p0)
    {
        p0.bind();
        return;
    }

    private void bind()
    {
        android.content.Context v0_0 = this.resolveHostPackage();
        if (v0_0 != null) {
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.setClassName(v0_0, "com.yunke.enterprisep.service.stream.PhoneStreamService");
            this.appContext.bindService(v1_1, this.connection, 1);
            return;
        } else {
            return;
        }
    }

    public static com.yunke.stream.PhoneStreamClient get()
    {
        return com.yunke.stream.PhoneStreamClient.instance;
    }

    public static declared_synchronized void init(android.content.Context p2)
    {
        try {
            if (com.yunke.stream.PhoneStreamClient.instance == null) {
                com.yunke.stream.PhoneStreamClient.instance = new com.yunke.stream.PhoneStreamClient();
                com.yunke.stream.PhoneStreamClient.instance.appContext = p2.getApplicationContext();
                com.yunke.stream.PhoneStreamClient.instance.bind();
            }
        } catch (void v2_2) {
            throw v2_2;
        }
        return;
    }

    private String resolveHostPackage()
    {
        android.content.pm.PackageManager vtmp1 = this.appContext.getPackageManager();
        String v1_2 = com.yunke.stream.PhoneStreamClient.HOST_PACKAGES;
        int v2 = v1_2.length;
        int v4 = 0;
        while (v4 < v2) {
            String v5 = v1_2[v4];
            try {
                vtmp1.getPackageInfo(v5, 0);
                String v6_1 = new StringBuilder();
                v6_1.append("PhoneStreamClient host package found: ");
                v6_1.append(v5);
                com.elvishew.xlog.XLog.d(v6_1.toString());
                return v5;
            } catch (android.content.pm.PackageManager$NameNotFoundException) {
                v4++;
            }
        }
        int v0_1 = new StringBuilder("PhoneStreamClient host app not installed, tried: ");
        v0_1.append(java.util.Arrays.toString(com.yunke.stream.PhoneStreamClient.HOST_PACKAGES));
        com.elvishew.xlog.XLog.e(v0_1.toString());
        return 0;
    }

    public void onAudioData(byte[] p2, int p3, int p4)
    {
        this.onAudioData(p2, p3, p4, "mixed");
        return;
    }

    public void onAudioData(byte[] p2, int p3, int p4, String p5)
    {
        com.yunke.stream.IPhoneStreamService v0 = this.service;
        if (v0 != null) {
            try {
                v0.onAudioDataWithDirection(p2, p3, p4, p5);
            } catch (String v2_3) {
                StringBuilder v3_2 = new StringBuilder("PhoneStreamClient onAudioData error: ");
                v3_2.append(v2_3.getMessage());
                com.elvishew.xlog.XLog.e(v3_2.toString());
            }
            return;
        } else {
            com.elvishew.xlog.XLog.w("PhoneStreamClient onAudioData: service not connected");
            return;
        }
    }

    public void onCallEnd(String p3, String p4)
    {
        String v0_3 = new StringBuilder("PhoneStreamClient onCallEnd phoneNumber=");
        v0_3.append(p3);
        v0_3.append(" reason=");
        v0_3.append(p4);
        com.elvishew.xlog.XLog.d(v0_3.toString());
        String v0_1 = this.service;
        if (v0_1 != null) {
            try {
                v0_1.onCallEnd(p3, p4);
            } catch (String v3_1) {
                StringBuilder v4_2 = new StringBuilder("PhoneStreamClient onCallEnd error: ");
                v4_2.append(v3_1.getMessage());
                com.elvishew.xlog.XLog.e(v4_2.toString());
            }
            return;
        } else {
            com.elvishew.xlog.XLog.w("PhoneStreamClient onCallEnd: service not connected");
            return;
        }
    }

    public void onCallStart(String p2, String p3)
    {
        this.onCallStart(p2, p3, 0);
        return;
    }

    public void onCallStart(String p4, String p5, String p6)
    {
        com.yunke.stream.IPhoneStreamService v0_1 = androidx.constraintlayout.core.motion.utils.a.u("PhoneStreamClient onCallStart phoneNumber=", p4, " audioType=", p5, " callId=");
        v0_1.append(p6);
        com.elvishew.xlog.XLog.d(v0_1.toString());
        com.yunke.stream.IPhoneStreamService v0_3 = this.service;
        if (v0_3 != null) {
            try {
                v0_3.onCallStart(p4, p5, p6);
            } catch (String v4_1) {
                StringBuilder v5_2 = new StringBuilder("PhoneStreamClient onCallStart error: ");
                v5_2.append(v4_1.getMessage());
                com.elvishew.xlog.XLog.e(v5_2.toString());
            }
            return;
        } else {
            com.elvishew.xlog.XLog.w("PhoneStreamClient onCallStart: service not connected");
            return;
        }
    }
}
