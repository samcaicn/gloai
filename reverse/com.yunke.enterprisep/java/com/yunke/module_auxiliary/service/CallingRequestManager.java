package com.yunke.module_auxiliary.service;
public class CallingRequestManager {
    private static android.os.Handler mMainHandler;

    public static CallingRequestManager()
    {
        try {
            com.yunke.module_auxiliary.service.CallingRequestManager.mMainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        } catch (Throwable) {
        }
        return;
    }

    public CallingRequestManager()
    {
        return;
    }

    public static synthetic void a(com.yunke.module_auxiliary.model.CallingViewModel p0, String p1, String p2, com.yunke.module_auxiliary.service.CallingRequestManager$CallingAnalysisNewListener p3)
    {
        com.yunke.module_auxiliary.service.CallingRequestManager.lambda$openAnalysisNew$1(p0, p1, p2, p3);
        return;
    }

    public static synthetic void b(com.yunke.module_auxiliary.service.CallingRequestManager$CallingAnalysisNewListener p0, String p1, com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p2)
    {
        com.yunke.module_auxiliary.service.CallingRequestManager.lambda$openAnalysisNew$0(p0, p1, p2);
        return;
    }

    private static synthetic void lambda$openAnalysisNew$0(com.yunke.module_auxiliary.service.CallingRequestManager$CallingAnalysisNewListener p0, String p1, com.yunke.module_auxiliary.http.bean.VoyahOpeningResponse p2)
    {
        p0.onFinish(p1, p2);
        return;
    }

    private static synthetic void lambda$openAnalysisNew$1(com.yunke.module_auxiliary.model.CallingViewModel p2, String p3, String p4, com.yunke.module_auxiliary.service.CallingRequestManager$CallingAnalysisNewListener p5)
    {
        com.yunke.module_auxiliary.service.CallingRequestManager.mMainHandler.post(new androidx.camera.core.processing.a(p5, 13, p4, p2.openAnalysisNew(p3, p4)));
        return;
    }

    public static void openAnalysisNew(com.yunke.module_auxiliary.model.CallingViewModel p7, java.util.concurrent.ExecutorService p8, String p9, String p10, com.yunke.module_auxiliary.service.CallingRequestManager$CallingAnalysisNewListener p11)
    {
        if ((p7 != null) && ((p8 != null) && ((p11 != null) && (com.yunke.module_auxiliary.service.CallingRequestManager.mMainHandler != null)))) {
            com.alibaba.dashscope.audio.asr.recognition.a v0_1 = new com.alibaba.dashscope.audio.asr.recognition.a;
            v0_1(5, p7, p10, p9, p11);
            p8.execute(v0_1);
        }
        return;
    }
}
