package com.yunke.enterprise.service.common.device;
public final class DeviceBuild {
    private static final kotlin.Lazy BOARD$delegate;
    private static final kotlin.Lazy BRAND$delegate;
    private static final kotlin.Lazy DEVICE$delegate;
    private static final kotlin.Lazy HARDWARE$delegate;
    public static final com.yunke.enterprise.service.common.device.DeviceBuild INSTANCE;
    private static final kotlin.Lazy MANUFACTURER$delegate;
    private static final kotlin.Lazy MODEL$delegate;
    private static final kotlin.Lazy VERSION$delegate;
    private static final kotlin.Lazy VERSION_INCREMENTAL$delegate;
    private static final kotlin.Lazy VERSION_INT$delegate;

    public static synthetic String $r8$lambda$AA4GTA_tXQvEnInv5dLYXbN_i68()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_delegate$lambda$6();
    }

    public static synthetic String $r8$lambda$EBMNkE4AYnfwzCNHljSBiNKCwjY()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.DEVICE_delegate$lambda$4();
    }

    public static synthetic String $r8$lambda$Fkoo72kerWnpL_1hDd-V7AduMaU()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.BOARD_delegate$lambda$5();
    }

    public static synthetic String $r8$lambda$NQ3ez7nOsC_BQ_lQrBArpL6OOFA()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.HARDWARE_delegate$lambda$3();
    }

    public static synthetic String $r8$lambda$OhKhWUX7kx5bb7v0FOa5mfN7D2o()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.MODEL_delegate$lambda$0();
    }

    public static synthetic String $r8$lambda$St7qxdP4wWO4BK0rUk0dxCO8kXc()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INCREMENTAL_delegate$lambda$7();
    }

    public static synthetic String $r8$lambda$XuPdsnFmjqqt-kc7X_JFbzdIikI()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.BRAND_delegate$lambda$2();
    }

    public static synthetic String $r8$lambda$lC1p6ghFgQfPJrixRgqlZ3hk4yA()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.MANUFACTURER_delegate$lambda$1();
    }

    public static synthetic int $r8$lambda$rged68yyDf9-TOn0TelqomtlRDk()
    {
        return com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INT_delegate$lambda$8();
    }

    static DeviceBuild()
    {
        com.yunke.enterprise.service.common.device.DeviceBuild.INSTANCE = new com.yunke.enterprise.service.common.device.DeviceBuild();
        com.yunke.enterprise.service.common.device.DeviceBuild.MODEL$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda0());
        com.yunke.enterprise.service.common.device.DeviceBuild.MANUFACTURER$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda1());
        com.yunke.enterprise.service.common.device.DeviceBuild.BRAND$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda2());
        com.yunke.enterprise.service.common.device.DeviceBuild.HARDWARE$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda3());
        com.yunke.enterprise.service.common.device.DeviceBuild.DEVICE$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda4());
        com.yunke.enterprise.service.common.device.DeviceBuild.BOARD$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda5());
        com.yunke.enterprise.service.common.device.DeviceBuild.VERSION$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda6());
        com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INCREMENTAL$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda7());
        com.yunke.enterprise.service.common.device.DeviceBuild.VERSION_INT$delegate = kotlin.LazyKt.lazy(new com.yunke.enterprise.service.common.device.DeviceBuild$$ExternalSyntheticLambda8());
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
}
