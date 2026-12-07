package com.yunke.helper.service;
public final class WeChatFriendsSyncService extends android.app.IntentService {
    public static final int d = 8;
    private int a;
    private int b;
    private int c;

    static WeChatFriendsSyncService()
    {
        return;
    }

    public WeChatFriendsSyncService()
    {
        super("javaClass");
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.WeChatFriendsSyncService p0)
    {
        p0.d();
        return;
    }

    public static final synthetic void b(com.yunke.helper.service.WeChatFriendsSyncService p0)
    {
        p0.e();
        return;
    }

    private final void c()
    {
        com.yunke.util.LogUtils v0_4 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendOperationDao();
        String v1_6 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getNotNullAPPUser().userId");
        com.yunke.util.LogUtils v0_1 = v0_4.wechatFriendOperationQuerySyncCommunicationTime(v1_6);
        if ((v0_1 == null) || (v0_1.isEmpty())) {
            com.yunke.util.LogUtils.a.c("-------xxoo= 同步沟通记录完成");
            return;
        } else {
            String v1_3 = (this.c + 1);
            this.c = v1_3;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("-------xxoo= 同步沟通记录");
            v3_1.append(v1_3);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            this.f(v0_1);
            return;
        }
    }

    private final void d()
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
            com.yunke.util.LogUtils v0_6 = com.yunke.login.m1.a().userId;
            if ((v0_6 != null) && (!android.text.TextUtils.isEmpty(v0_6))) {
                com.yunke.util.LogUtils v0_1 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendInformationDao().wechatFriendInformationQueryNotSnyc(v0_6);
                if ((v0_1 == null) || (v0_1.isEmpty())) {
                    com.yunke.util.LogUtils.a.c("-------xxoo= 同步完成");
                    this.e();
                } else {
                    this.a = (this.a + 1);
                    String v1_8 = com.yunke.util.GsonUtils.a.d(v0_1);
                    String v3_0 = this.a;
                    StringBuilder v4_1 = new StringBuilder();
                    v4_1.append("-------xxoo= 同步");
                    v4_1.append(v3_0);
                    v4_1.append(" 数据");
                    v4_1.append(v1_8);
                    com.yunke.util.LogUtils.a.c(v4_1.toString());
                    this.h(v0_1);
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.d("当前私有部署，不去同步用户");
            return;
        }
    }

    private final void e()
    {
        String v2_0;
        long v0_7 = com.yunke.repository.db.AppDB.Companion.get(this).getWechatFriendInformationDao();
        com.yunke.util.LogUtils v1_2 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getNotNullAPPUser().userId");
        long v0_1 = v0_7.wechatFriendInformationQueryNotSync(v1_2);
        com.yunke.util.LogUtils v1_0 = com.yunke.util.LogUtils.a;
        if (v0_1 == 0) {
            v2_0 = 0;
        } else {
            v2_0 = Integer.valueOf(v0_1.size());
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("-------xxoo= 为上传的头像-----");
        v3_1.append(v2_0);
        v3_1.append("------");
        v1_0.c(v3_1.toString());
        if ((v0_1 == 0) || (v0_1.isEmpty())) {
            v1_0.c("-------xxoo= 同步头像完成");
            com.yunke.common.utils.b0.r("key_wechat_contacts_push_local_data", new java.util.Date().getTime());
            this.c();
            return;
        } else {
            String v2_7 = (this.b + 1);
            this.b = v2_7;
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("-------xxoo= 同步头像");
            v3_3.append(v2_7);
            v1_0.c(v3_3.toString());
            this.i(v0_1);
            return;
        }
    }

    private final void f(java.util.List p3)
    {
        com.yunke.common.net.d.witchNewWxz().A1(this.g(p3)).enqueue(new com.yunke.helper.service.WeChatFriendsSyncService$syncCommunicationTime$1(this, p3));
        return;
    }

    private final java.util.List g(java.util.List p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v1_0 = ((com.yunke.repository.db.table.WechatFriendOperationRecordModel) v5_1.next());
            com.yunke.repository.body.SyncFriendCommunicationTimeBody v2_1 = new com.yunke.repository.body.SyncFriendCommunicationTimeBody();
            v2_1.setUserWxId(v1_0.getUserWxId());
            v2_1.setFriendWxId(v1_0.getFriendWxId());
            v2_1.setCommunicationTime(com.yunke.common.utils.e.d(v1_0.getCommunicationTime()));
            v0_1.add(v2_1);
        }
        return v0_1;
    }

    private final void h(java.util.List p2)
    {
        com.yunke.common.net.d.witchNewWxz().y1(p2).enqueue(new com.yunke.helper.service.WeChatFriendsSyncService$syncWeChatFriends$1(this));
        return;
    }

    private final void i(java.util.List p7)
    {
        com.yunke.helper.service.WeChatFriendsSyncService$uploadAvatars$1 v0_5 = new okhttp3.MultipartBody$Builder(0, 1, 0);
        retrofit2.Call v7_3 = p7.iterator();
        while (v7_3.hasNext()) {
            String v2_2 = new java.io.File(((String) v7_3.next()));
            if (!v2_2.exists()) {
                v0_5.addFormDataPart("", "");
                com.yunke.util.LogUtils.a.c("-------xxoo= 同步头像  !!!file.exists()");
            } else {
                v0_5.addFormDataPart("headerImgs", v2_2.getName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), v2_2));
            }
        }
        com.yunke.common.net.d.witchNewWxz().i2(v0_5.build().parts()).enqueue(new com.yunke.helper.service.WeChatFriendsSyncService$uploadAvatars$1(this));
        return;
    }

    protected void onHandleIntent(android.content.Intent p2)
    {
        if (p2 != null) {
            com.yunke.util.LogUtils.a.c("-----启动同步service ---");
            this.d();
        }
        return;
    }
}
