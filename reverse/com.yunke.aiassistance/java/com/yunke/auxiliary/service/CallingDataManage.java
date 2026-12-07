package com.yunke.auxiliary.service;
public class CallingDataManage {
    private static final String TAG = "CallingDataManage";
    private static final java.util.Map dataMap;

    static CallingDataManage()
    {
        com.yunke.auxiliary.service.CallingDataManage.dataMap = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    private CallingDataManage()
    {
        return;
    }

    public static void clearData()
    {
        com.yunke.auxiliary.service.CallingDataManage.dataMap.clear();
        return;
    }

    public static com.yunke.auxiliary.http.bean.AnalysisResultBean getData(String p4)
    {
        com.yunke.auxiliary.http.bean.AnalysisResultBean v0_2 = ((com.yunke.auxiliary.http.bean.AnalysisResultBean) com.yunke.auxiliary.service.CallingDataManage.dataMap.get(p4));
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.service.CallingDataManage.TAG, new StringBuilder("获取分析数据  key=").append(p4).append("     bean=").append(v0_2).toString());
        return v0_2;
    }

    public static void putData(String p3, com.yunke.auxiliary.http.bean.AnalysisResultBean p4)
    {
        com.yunke.auxiliary.util.LogUtil.w(com.yunke.auxiliary.service.CallingDataManage.TAG, new StringBuilder("保存分析数据  key=").append(p3).append("     bean=").append(p4).toString());
        com.yunke.auxiliary.service.CallingDataManage.dataMap.put(p3, p4);
        return;
    }
}
