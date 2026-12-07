package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressSyncViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;
    private int e;
    private long f;

    static AddressSyncViewModel()
    {
        return;
    }

    public AddressSyncViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        super.e = 1;
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel p0)
    {
        p0.c();
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel p0, com.yunke.repository.db.table.WechatFriendInformationModel p1)
    {
        p0.h(p1);
        return;
    }

    private final void c()
    {
        if (this.d >= this.c) {
            com.yunke.util.LogUtils.a.c("----拉去数据完成");
            String v0_8 = this.d;
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("---AddressSyncViewModel---拉去数据完成:progress==");
            v1_4.append(v0_8);
            com.yunke.util.j.c("wxz", v1_4.toString());
            return;
        } else {
            com.yunke.util.j.c("wxz", "---AddressSyncViewModel---拉去数据:");
            com.yunke.util.LogUtils.a.c("----拉去数据");
            this.e = (this.e + 1);
            this.g(this.f);
            return;
        }
    }

    private final void g(long p5)
    {
        retrofit2.Call v5_1;
        com.yunke.common.net.r v0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.body.GetWeChatFriendsBody v1_1 = new com.yunke.repository.body.GetWeChatFriendsBody();
        v1_1.setPageNum(Integer.valueOf(this.e));
        v1_1.setPageSize(Integer.valueOf(100));
        if (p5 <= 0) {
            v5_1 = 0;
        } else {
            v5_1 = Long.valueOf(p5);
        }
        v1_1.setStartTime(v5_1);
        v0.D0(v1_1).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel$getWeChatFriends$2(this));
        return;
    }

    private final void h(com.yunke.repository.db.table.WechatFriendInformationModel p10)
    {
        this.l(p10);
        com.yunke.repository.db.table.WechatFriendLabelModel v0_0 = com.yunke.util.LogUtils.a;
        com.yunke.repository.db.dao.WechatFriendLabelDao v1_9 = this.d;
        com.yunke.repository.db.table.WechatFriendLabelModel v2_10 = new StringBuilder();
        v2_10.append("----拉去数据 进度条 vm= ");
        v2_10.append(v1_9);
        v0_0.c(v2_10.toString());
        com.yunke.repository.db.dao.WechatFriendLabelDao v1_2 = com.yunke.repository.db.AppDB.Companion;
        v1_2.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelDeleteFriends(p10.getUserId(), p10.getUserWxId(), p10.getFriendWxId());
        if ((p10.getLabelNames() != null) && (!android.text.TextUtils.isEmpty(p10.getLabelNames()))) {
            android.app.Application v3_6 = p10.getLabelNames();
            if (v3_6 != null) {
                if (!kotlin.text.StringsKt.contains$default(v3_6, "，", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(v3_6, ",", 0, 2, 0)) {
                        v0_0.c("------同步下来的labelNames=失败");
                        com.yunke.repository.db.table.WechatFriendLabelModel v0_4 = new com.yunke.repository.db.table.WechatFriendLabelModel();
                        v0_4.setUserId(p10.getUserId());
                        v0_4.setUserWxId(p10.getUserWxId());
                        v0_4.setFriendWxId(p10.getFriendWxId());
                        v0_4.setLabelName(v3_6);
                        v1_2.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelInsert(v0_4);
                    } else {
                        v0_0.c("------同步下来的labelNames=分割成功");
                        com.yunke.repository.db.table.WechatFriendLabelModel v0_6 = kotlin.text.StringsKt.split$default(v3_6, new String[] {","}), 0, 0, 6, 0).iterator();
                        while (v0_6.hasNext()) {
                            com.yunke.repository.db.dao.WechatFriendLabelDao v1_13 = ((String) v0_6.next());
                            com.yunke.repository.db.table.WechatFriendLabelModel v2_16 = new com.yunke.repository.db.table.WechatFriendLabelModel();
                            v2_16.setUserId(p10.getUserId());
                            v2_16.setUserWxId(p10.getUserWxId());
                            v2_16.setFriendWxId(p10.getFriendWxId());
                            v2_16.setLabelName(v1_13);
                            com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelInsert(v2_16);
                        }
                    }
                } else {
                    com.yunke.repository.db.table.WechatFriendLabelModel v0_2 = kotlin.text.StringsKt.split$default(v3_6, new String[] {"，"}), 0, 0, 6, 0).iterator();
                    while (v0_2.hasNext()) {
                        com.yunke.repository.db.dao.WechatFriendLabelDao v1_5 = ((String) v0_2.next());
                        com.yunke.repository.db.table.WechatFriendLabelModel v2_1 = new com.yunke.repository.db.table.WechatFriendLabelModel();
                        v2_1.setUserId(p10.getUserId());
                        v2_1.setUserWxId(p10.getUserWxId());
                        v2_1.setFriendWxId(p10.getFriendWxId());
                        v2_1.setLabelName(v1_5);
                        com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelInsert(v2_1);
                    }
                }
            }
        }
        return;
    }

    private final void l(com.yunke.repository.db.table.WechatFriendInformationModel p17)
    {
        com.yunke.repository.db.dao.WechatFriendInformationDao v1_0 = com.yunke.repository.db.AppDB.Companion;
        if (v1_0.get(this.getApplication()).getWechatFriendInformationDao().wechatFriendInfoQueryByFriendWxId(p17.getUserId(), p17.getUserWxId(), p17.getFriendWxId()) == null) {
            p17.setSyncTime(new java.util.Date());
            v1_0.get(this.getApplication()).getWechatFriendInformationDao().wechatFriendInformationInsert(p17);
            return;
        } else {
            v1_0.get(this.getApplication()).getWechatFriendInformationDao().wechatFriendSysInformationUpdateInfo(p17.getFriendPhone(), p17.getFriendNickName(), p17.getFriendRemark(), p17.getFriendSex(), p17.getFriendArea(), p17.getFriendDesc(), p17.getLabelNames(), new java.util.Date(), p17.getUserId(), p17.getUserWxId(), p17.getFriendWxId(), p17.getChannel(), p17.getFriendPhoneRemark());
            return;
        }
    }

    public final int d()
    {
        return this.c;
    }

    public final int e()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.b;
    }

    public final void i(int p1)
    {
        this.c = p1;
        return;
    }

    public final void j(int p1)
    {
        this.d = p1;
        return;
    }

    public final void k(long p3)
    {
        this.f = p3;
        String v0_1 = new StringBuilder();
        v0_1.append("---AddressSyncViewModel---syncStartTime:");
        v0_1.append(p3);
        com.yunke.util.j.c("wxz", v0_1.toString());
        this.g(p3);
        return;
    }
}
