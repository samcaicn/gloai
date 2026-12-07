package com.yunke.oppo.voip;
public class YunkeThreadManager {
    private static final String TAG = "YunkeThreadManager";
    private static com.yunke.oppo.voip.YunkeThreadManager$ThreadPool mThreadPool;

    static YunkeThreadManager()
    {
        return;
    }

    public YunkeThreadManager()
    {
        return;
    }

    public static com.yunke.oppo.voip.YunkeThreadManager$ThreadPool getThreadPool()
    {
        if (com.yunke.oppo.voip.YunkeThreadManager.mThreadPool == null) {
            try {
                if (com.yunke.oppo.voip.YunkeThreadManager.mThreadPool == null) {
                    int v2_2 = Runtime.getRuntime().availableProcessors();
                    int v5 = ((v2_2 * 2) + 1);
                    com.elvishew.xlog.XLog$Log.d(com.yunke.oppo.voip.YunkeThreadManager.TAG, new StringBuilder("cpu num:").append(v2_2).toString());
                    com.yunke.oppo.voip.YunkeThreadManager.mThreadPool = new com.yunke.oppo.voip.YunkeThreadManager$ThreadPool(v5, v5, 0, 0);
                }
            } catch (String v0_3) {
                throw v0_3;
            }
        }
        return com.yunke.oppo.voip.YunkeThreadManager.mThreadPool;
    }
}
