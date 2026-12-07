package com.yunke.helper.task.data;
 class e$e extends com.yunke.net.a {

    e$e()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        if ((p6 != null) && (p6.getData() != null)) {
            android.content.Context v6_20 = ((com.yunke.entity.YunkeListEntity) p6.getData()).getDataDataList();
            if ((v6_20 == null) || (v6_20.size() <= 0)) {
                com.yunke.util.j.c("wxz", "没有未完成的任务!!!!!：  dataDataList.size() == 0 ");
                com.yunke.util.LogUtils.a.c("----------121212  dataDataList == null && dataDataList.size() == 0");
            } else {
                java.util.ArrayList v1_2 = new java.util.ArrayList();
                android.content.Context v6_3 = v6_20.iterator();
                while (v6_3.hasNext()) {
                    String v2_11 = ((com.yunke.common.net.entity.TaskEntity) v6_3.next());
                    if (("12".equals(v2_11.getTaskType())) && ((!"3".equals(v2_11.getDoStatus())) && ("1".equals(v2_11.getExecuteType())))) {
                        v1_2.add(v2_11);
                    }
                }
                android.content.Context v6_5 = new StringBuilder();
                v6_5.append("有未完成的任务：   ");
                v6_5.append(v1_2.size());
                com.yunke.util.j.c("wxz", v6_5.toString());
                String v2_4 = new StringBuilder();
                v2_4.append("----------121212  ");
                v2_4.append(v1_2.size());
                com.yunke.util.LogUtils.a.c(v2_4.toString());
                if (v1_2.size() > 0) {
                    android.content.Context v6_11 = new StringBuilder();
                    v6_11.append("有任务存到SP中：   ");
                    v6_11.append(new com.google.gson.Gson().toJson(v1_2));
                    com.yunke.util.j.c("wxz", v6_11.toString());
                    com.yunke.common.utils.b0.s("key_auto_wework_send_friend", new com.google.gson.Gson().toJson(v1_2));
                    com.yunke.helper.task.data.e.c(com.yunke.helper.a0.n().p().a());
                    return;
                }
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
