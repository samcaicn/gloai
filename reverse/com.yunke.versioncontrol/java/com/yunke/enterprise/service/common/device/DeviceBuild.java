package com.yunke.enterprise.service.common.device;
public final class DeviceBuild {
    private static final K1.d BOARD$delegate;
    private static final K1.d BRAND$delegate;
    private static final K1.d DEVICE$delegate;
    private static final K1.d HARDWARE$delegate;
    public static final com.yunke.enterprise.service.common.device.DeviceBuild INSTANCE;
    private static final K1.d MANUFACTURER$delegate;
    private static final K1.d MODEL$delegate;
    private static final K1.d VERSION$delegate;
    private static final K1.d VERSION_INCREMENTAL$delegate;
    private static final K1.d VERSION_INT$delegate;

    static DeviceBuild()
    {
        com.yunke.enterprise.service.common.device.DeviceBuild.INSTANCE = new com.yunke.enterprise.service.common.device.DeviceBuild();
        com.yunke.enterprise.service.common.device.DeviceBuild.MODEL$delegate = new K1.j(new D1.a(0));
        com.yunke.enterprise.service.common.device.DeviceBuild.MANUFACTURER$delegate = new K1.j(new D1.a(1));
        com.yunke.enterprise.service.common.device.DeviceBuild.BRAND$delegate = new K1.j(new D1.a(2));
        com.yunke.enterprise.service.common.device.DeviceBuild.HARDWARE$delegate = new K1.j(new D1.a(3));
        com.yunke.enterprise.service.common.device.DeviceBuild.DEVICE$delegate = new K1.j(new D1.a(4));
        com.yunke.enterprise.service.common.device.DeviceBuild.BOARD$delegate = new K1.j(new D1.a(5));
        com.yunke.enterprise.service.common.device.DeviceBuild.VERSION$delegate = new K1.j(new D1.a(6));
        com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INCREMENTAL$delegate = new K1.j(new D1.a(7));
        com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INT$delegate = new K1.j(new D1.a(8));
        return;
    }

    private DeviceBuild()
    {
        return;
    }

    private static final String BOARD_delegate$lambda$5()
    {
        String v0 = android.os.Build.BOARD;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final String BRAND_delegate$lambda$2()
    {
        String v0 = android.os.Build.BRAND;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final String DEVICE_delegate$lambda$4()
    {
        String v0 = android.os.Build.DEVICE;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final String HARDWARE_delegate$lambda$3()
    {
        String v0 = android.os.Build.HARDWARE;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final String MANUFACTURER_delegate$lambda$1()
    {
        String v0 = android.os.Build.MANUFACTURER;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final String MODEL_delegate$lambda$0()
    {
        String v0 = android.os.Build.MODEL;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final String VERSION_INCREMENTAL_delegate$lambda$7()
    {
        String v0 = android.os.Build$VERSION.INCREMENTAL;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    private static final int VERSION_INT_delegate$lambda$8()
    {
        return android.os.Build$VERSION.SDK_INT;
    }

    private static final String VERSION_delegate$lambda$6()
    {
        String v0 = android.os.Build$VERSION.RELEASE;
        if (v0 == null) {
            v0 = "unknown";
        }
        return v0;
    }

    public static synthetic String a()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_delegate$lambda$6();
    }

    public static synthetic String b()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.DEVICE_delegate$lambda$4();
    }

    public static synthetic String c()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.BOARD_delegate$lambda$5();
    }

    public static synthetic String d()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.HARDWARE_delegate$lambda$3();
    }

    public static synthetic String e()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.MODEL_delegate$lambda$0();
    }

    public static synthetic String f()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INCREMENTAL_delegate$lambda$7();
    }

    public static synthetic String g()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.BRAND_delegate$lambda$2();
    }

    public static final String getBOARD()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.BOARD$delegate.getValue());
    }

    public static synthetic void getBOARD$annotations()
    {
        return;
    }

    public static final String getBRAND()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.BRAND$delegate.getValue());
    }

    public static synthetic void getBRAND$annotations()
    {
        return;
    }

    public static final String getDEVICE()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.DEVICE$delegate.getValue());
    }

    public static synthetic void getDEVICE$annotations()
    {
        return;
    }

    public static final String getHARDWARE()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.HARDWARE$delegate.getValue());
    }

    public static synthetic void getHARDWARE$annotations()
    {
        return;
    }

    public static final String getMANUFACTURER()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.MANUFACTURER$delegate.getValue());
    }

    public static synthetic void getMANUFACTURER$annotations()
    {
        return;
    }

    public static final String getMODEL()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.MODEL$delegate.getValue());
    }

    public static synthetic void getMODEL$annotations()
    {
        return;
    }

    public static final String getVERSION()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.VERSION$delegate.getValue());
    }

    public static synthetic void getVERSION$annotations()
    {
        return;
    }

    public static final String getVERSION_INCREMENTAL()
    {
        return ((String) com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INCREMENTAL$delegate.getValue());
    }

    public static synthetic void getVERSION_INCREMENTAL$annotations()
    {
        return;
    }

    public static final int getVERSION_INT()
    {
        return ((Number) com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INT$delegate.getValue()).intValue();
    }

    public static synthetic void getVERSION_INT$annotations()
    {
        return;
    }

    public static synthetic String h()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.MANUFACTURER_delegate$lambda$1();
    }

    public static synthetic int i()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INT_delegate$lambda$8();
    }
}
