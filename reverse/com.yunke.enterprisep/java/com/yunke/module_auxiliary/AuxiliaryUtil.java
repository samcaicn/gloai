package com.yunke.module_auxiliary;
public final class AuxiliaryUtil {
    private static final String TAG = "AuxiliaryUtil";
    private static android.content.Context context = None;
    private static boolean isOpenAI = False;
    private static boolean isOpenAuxiliary = False;

    private AuxiliaryUtil()
    {
        return;
    }

    public static android.content.Context getContext()
    {
        IllegalStateException v0_0 = com.yunke.module_auxiliary.AuxiliaryUtil.context;
        if (v0_0 == null) {
            throw new IllegalStateException("AuxiliaryUtil 未初始化，请先调用 init(Context) 方法");
        } else {
            return v0_0;
        }
    }

    private static String getLogPath()
    {
        String v0_3 = g.s(android.os.Environment.getExternalStorageDirectory().getAbsolutePath());
        String v1 = java.io.File.separator;
        androidx.constraintlayout.core.motion.utils.a.z(v0_3, v1, ".yunke_log", v1, "auxiliary");
        v0_3.append(v1);
        return v0_3.toString();
    }

    public static void init(android.content.Context p1)
    {
        if (p1 == null) {
            com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.AuxiliaryUtil.TAG, "init: context 不能为空");
        } else {
            com.yunke.module_auxiliary.AuxiliaryUtil.context = p1.getApplicationContext();
            com.yunke.module_auxiliary.AuxiliaryUtil.initLog();
        }
        return;
    }

    private static void initLog()
    {
        com.elvishew.xlog.LogConfiguration v0_4 = new com.elvishew.xlog.LogConfiguration$Builder().logLevel(-2147483648).tag("auxiliary").build();
        com.elvishew.xlog.printer.AndroidPrinter v1_1 = new com.elvishew.xlog.printer.AndroidPrinter(1);
        com.elvishew.xlog.printer.file.FilePrinter v3_0 = com.yunke.module_auxiliary.AuxiliaryUtil.getLogPath();
        com.elvishew.xlog.printer.Printer[] v4_1 = new StringBuilder("getLogPath=");
        v4_1.append(v3_0);
        com.yunke.module_auxiliary.util.LogUtil.i("getLogPath", v4_1.toString());
        com.elvishew.xlog.printer.Printer[] v4_12 = new com.elvishew.xlog.printer.Printer[2];
        v4_12[0] = new com.elvishew.xlog.printer.file.FilePrinter$Builder(v3_0).fileNameGenerator(new com.yunke.module_auxiliary.AuxiliaryUtil$1()).backupStrategy(new com.yunke.module_auxiliary.util.YunkeBackupStrategy(209715200)).cleanStrategy(new com.elvishew.xlog.printer.file.clean.FileLastModifiedCleanStrategy(864000000)).logFlattener(new com.elvishew.xlog.flattener.ClassicFlattener()).build();
        v4_12[1] = v1_1;
        com.elvishew.xlog.XLog.init(v0_4, v4_12);
        return;
    }

    public static boolean isOpenAI()
    {
        return com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI;
    }

    public static boolean isOpenAuxiliary()
    {
        return com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAuxiliary;
    }

    public static void setOpenAI(boolean p3)
    {
        com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAI = p3;
        StringBuilder v1_1 = new StringBuilder("开启AI实时辅助   isOpenAI=");
        v1_1.append(p3);
        com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.AuxiliaryUtil.TAG, v1_1.toString());
        return;
    }

    public static void setOpenAuxiliary(boolean p0)
    {
        com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAuxiliary = p0;
        return;
    }

    private static void startCallingService()
    {
        Exception v0_0 = com.yunke.module_auxiliary.AuxiliaryUtil.getContext();
        try {
            String v1_2 = new android.content.Intent();
            v1_2.setAction("action_init");
            v1_2.setClass(v0_0, com.yunke.module_auxiliary.service.CallingService);
            v0_0.startForegroundService(v1_2);
        } catch (Exception v0_1) {
            String v2_1 = new StringBuilder("启动通话服务失败: ");
            v2_1.append(v0_1.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.AuxiliaryUtil.TAG, v2_1.toString());
            v0_1.printStackTrace();
        }
        return;
    }
}
