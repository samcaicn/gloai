package com.yunke.helper.ui;
 class FloatWindowUtil$2 extends com.yunke.net.a {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.FloatWindowUtil b;

    FloatWindowUtil$2(com.yunke.helper.ui.FloatWindowUtil p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p3)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("获取微信号返回结果: onError");
        v0_1.append(p3.getMessage());
        com.yunke.util.j.d(v0_1.toString());
        this.b.t0(this.a);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        com.yunke.helper.a0 v1_9;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("获取微信号返回结果: ");
        if (p4 == null) {
            v1_9 = "body====null";
        } else {
            v1_9 = com.yunke.util.GsonUtils.a.d(p4);
        }
        v0_1.append(v1_9);
        com.yunke.util.j.d(v0_1.toString());
        if ((p4 != null) && ((p4.getData() != null) && (p4.getData().size() > 0))) {
            String v4_7 = ((com.yunke.common.net.entity.WxidEntity) p4.getData().get((p4.getData().size() - 1)));
            StringBuilder v0_11 = new com.yunke.common.net.entity.CurrentDateWxidEntity();
            v0_11.setCurrentDate(Long.valueOf(new java.util.Date().getTime()));
            v0_11.setWxAlias(v4_7.getWxAlias());
            v0_11.setWxId(v4_7.getWxId());
            if ((v4_7.getWxAlias() == null) || (android.text.TextUtils.isEmpty(v4_7.getWxAlias()))) {
                if ((v4_7.getWxId() == null) || (android.text.TextUtils.isEmpty(v4_7.getWxId()))) {
                    com.yunke.util.j.d("fetchWxIdAndSet当前出了问题，怎么会没有微信号呢");
                } else {
                    com.yunke.helper.a0 v1_17 = new StringBuilder();
                    v1_17.append("getWxId");
                    v1_17.append(v4_7.getWxId());
                    com.yunke.util.j.d(v1_17.toString());
                    com.yunke.helper.a0.n().O(v4_7.getWxId());
                }
            } else {
                com.yunke.helper.a0 v1_21 = new StringBuilder();
                v1_21.append("设置了getWxAlias");
                v1_21.append(v4_7.getWxAlias());
                com.yunke.util.j.d(v1_21.toString());
                com.yunke.helper.a0.n().O(v4_7.getWxAlias());
            }
            String v4_12 = com.yunke.util.GsonUtils.a.d(v0_11);
            com.yunke.common.utils.b0.s("key_wxid", v4_12);
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("存储起来的微信号: ");
            v0_3.append(v4_12);
            com.yunke.util.j.d(v0_3.toString());
        }
        this.b.t0(this.a);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.util.j.d("获取微信号返回结果: 网络异常");
        this.b.t0(this.a);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
