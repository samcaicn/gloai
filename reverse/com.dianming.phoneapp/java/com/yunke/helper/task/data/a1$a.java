package com.yunke.helper.task.data;
 class a1$a extends com.yunke.net.a {
    final synthetic int a;

    a1$a(int p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        super.onError(p3);
        com.yunke.helper.task.data.a1.d(0);
        String v0_3 = new StringBuilder();
        v0_3.append("企业微信群发onError：  task： ");
        v0_3.append(com.yunke.helper.task.data.a1.c().getTaskKey());
        v0_3.append("  ");
        v0_3.append(p3.getData());
        com.yunke.util.j.c("wxz", v0_3.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p5)
    {
        if ((p5 != null) && (p5.getData() != null)) {
            String v0_0;
            java.util.Iterator v5_2 = p5.getData();
            if (v5_2.size() >= this.a) {
                v0_0 = 0;
            } else {
                v0_0 = 1;
            }
            com.yunke.helper.task.data.a1.d(v0_0);
            String v0_2 = new StringBuilder();
            v0_2.append("获取了data.size() ");
            v0_2.append(v5_2.size());
            com.yunke.util.j.c("wxz", v0_2.toString());
            java.util.Iterator v5_1 = v5_2.iterator();
            while (v5_1.hasNext()) {
                String v0_7 = ((com.yunke.common.net.entity.WeWorkAutoFriendEntity) v5_1.next());
                if (com.yunke.helper.task.data.a1.a().contains(v0_7.getQwFriendId())) {
                    v0_7.getFriendPhone();
                } else {
                    com.yunke.helper.task.data.a1.b().addLast(v0_7);
                    com.yunke.helper.task.data.a1.a().add(v0_7.getQwFriendId());
                    StringBuilder v2_5 = new StringBuilder();
                    v2_5.append("mQueue.addLast(datum)：  ");
                    v2_5.append(v0_7.getFriendPhone());
                    v2_5.append("------");
                    v2_5.append(v0_7.getQwFriendId());
                    com.yunke.util.j.c("wxz", v2_5.toString());
                }
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        super.onFailure(p2, p3);
        com.yunke.helper.task.data.a1.d(0);
        String v2_4 = new StringBuilder();
        v2_4.append("企业微信群发网络异常：  task： ");
        v2_4.append(com.yunke.helper.task.data.a1.c().getTaskKey());
        v2_4.append("  ");
        v2_4.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v2_4.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
