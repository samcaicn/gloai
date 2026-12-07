package com.yunke.module_auxiliary.service;
public class CallingDataManage {
    private static final String TAG = "CallingDataManage";
    private static final java.util.Map dataMap;

    public static CallingDataManage()
    {
        com.yunke.module_auxiliary.service.CallingDataManage.dataMap = new java.util.HashMap();
        return;
    }

    private CallingDataManage()
    {
        return;
    }

    public static void clearData()
    {
        com.yunke.module_auxiliary.service.CallingDataManage.dataMap.clear();
        return;
    }

    public static com.yunke.module_auxiliary.http.bean.AnalysisResultBean getData(String p4)
    {
        com.yunke.module_auxiliary.http.bean.AnalysisResultBean v0_2 = ((com.yunke.module_auxiliary.http.bean.AnalysisResultBean) com.yunke.module_auxiliary.service.CallingDataManage.dataMap.get(p4));
        StringBuilder v2_1 = new StringBuilder("获取分析数据  key=");
        v2_1.append(p4);
        v2_1.append("     bean=");
        v2_1.append(v0_2);
        com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.service.CallingDataManage.TAG, v2_1.toString());
        if (v0_2 == null) {
            v0_2 = new com.yunke.module_auxiliary.http.bean.AnalysisResultBean("", "", "");
        }
        return v0_2;
    }

    public static void putData(String p3, com.yunke.module_auxiliary.http.bean.AnalysisResultBean p4)
    {
        String v1_1 = new StringBuilder("保存分析数据  key=");
        v1_1.append(p3);
        v1_1.append("     bean=");
        v1_1.append(p4);
        com.yunke.module_auxiliary.util.LogUtil.w(com.yunke.module_auxiliary.service.CallingDataManage.TAG, v1_1.toString());
        com.yunke.module_auxiliary.service.CallingDataManage.dataMap.put(p3, p4);
        return;
    }
}
