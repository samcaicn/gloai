package com.yunke.helper.service;
public final class WeChatFriendsOperationsService extends android.app.IntentService {
    public static final int e = 8;
    private com.yunke.repository.db.AppDB a;
    private com.yunke.repository.db.dao.WechatFriendInformationDao b;
    private com.yunke.repository.db.dao.AddressBookFriendDao c;
    private com.yunke.repository.db.dao.WechatFriendOperationRecordDao d;

    static WeChatFriendsOperationsService()
    {
        return;
    }

    public WeChatFriendsOperationsService()
    {
        super("javaClass");
        return;
    }

    public static synthetic void a(com.yunke.helper.service.WeChatFriendsOperationsService p0, com.yunke.repository.db.table.WechatFriendInformationModel p1)
    {
        com.yunke.helper.service.WeChatFriendsOperationsService.n(p0, p1);
        return;
    }

    public static final synthetic void b(com.yunke.helper.service.WeChatFriendsOperationsService p0, com.yunke.repository.db.table.WechatFriendOperationRecordModel p1)
    {
        p0.f(p1);
        return;
    }

    public static final synthetic void c(com.yunke.helper.service.WeChatFriendsOperationsService p0, String p1, String p2, Integer p3)
    {
        p0.g(p1, p2, p3);
        return;
    }

    private final void d(String p7)
    {
        com.yunke.util.GsonUtils v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            v0_0 = 0;
        }
        com.yunke.util.GsonUtils v0_7 = v0_0.getWechatFriendInformationDao();
        String v1_3 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getNotNullAPPUser().userId");
        com.yunke.util.GsonUtils v0_1 = v0_7.wechatFriendInformationQueryAddFriends(p7, v1_3);
        if ((v0_1 != null) && (v0_1 <= 1)) {
            return;
        } else {
            com.yunke.util.GsonUtils v0_4 = com.yunke.common.utils.b0.h("key_wechat_contacts_new_friends", "");
            java.util.List v2_2 = new java.util.ArrayList();
            if (!android.text.TextUtils.isEmpty(v0_4)) {
                com.yunke.util.GsonUtils v0_5 = new com.google.gson.Gson().fromJson(v0_4, new com.yunke.helper.service.WeChatFriendsOperationsService$checkNewFriend$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "Gson().fromJson(firends,…yList<String>>() {}.type)");
                v2_2 = ((java.util.List) v0_5);
                v2_2.add(p7);
            } else {
                v2_2.add(p7);
            }
            com.yunke.util.GsonUtils v0_6 = com.yunke.util.GsonUtils.a;
            String v3_4 = v0_6.d(v2_2);
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("------新增好友= ");
            v4_1.append(v3_4);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            com.yunke.common.utils.b0.s("key_wechat_contacts_new_friends", v0_6.d(v2_2));
            return;
        }
    }

    private final void e(com.yunke.repository.db.table.WechatFriendInformationModel p20)
    {
        String v2_2 = this.b;
        com.yunke.util.LogUtils v3_0 = 0;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatFriendInformationDao");
            v2_2 = 0;
        }
        String v2_0 = v2_2.wechatFriendInformationCheck(p20.getUserId(), p20.getUserWxId(), p20.getFriendWxId());
        if ((v2_0 == null) || (android.text.TextUtils.isEmpty(v2_0))) {
            p20.setCreateTime(new java.util.Date());
            if (android.text.TextUtils.isEmpty(p20.getLabelNames())) {
                p20.setLabelNames("未分组");
            }
            String v2_7 = this.b;
            if (v2_7 != null) {
                v3_0 = v2_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatFriendInformationDao");
            }
            v3_0.wechatFriendInformationInsert(p20);
        } else {
            if (android.text.TextUtils.isEmpty(p20.getLabelNames())) {
                p20.setLabelNames("未分组");
            }
            String v5_1;
            String v2_10 = this.b;
            if (v2_10 != null) {
                v5_1 = v2_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatFriendInformationDao");
                v5_1 = 0;
            }
            String v2_11 = v5_1.wechatFriendInformationUpdateInfo(p20.getFriendPhone(), p20.getFriendNickName(), p20.getFriendRemark(), p20.getFriendSex(), p20.getFriendArea(), p20.getFriendDesc(), p20.getLabelNames(), new java.util.Date(), p20.getUserId(), p20.getUserWxId(), p20.getFriendWxId(), p20.getChannel(), p20.getFriendPhoneRemark());
            StringBuilder v4_2 = new StringBuilder();
            v4_2.append("-----wechatFriendInformationUpdateInfo  服务");
            v4_2.append(v2_11);
            com.yunke.util.LogUtils.a.c(v4_2.toString());
        }
        this.m(p20);
        return;
    }

    private final void f(com.yunke.repository.db.table.WechatFriendOperationRecordModel p2)
    {
        com.yunke.repository.db.dao.WechatFriendOperationRecordDao v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            v0_0 = 0;
        }
        v0_0.getWechatFriendOperationDao().wechatFriendOperationInsert(p2);
        return;
    }

    private final void g(String p2, String p3, Integer p4)
    {
        com.yunke.repository.db.table.WechatFriendOperationRecordModel v0_1 = new com.yunke.repository.db.table.WechatFriendOperationRecordModel();
        v0_1.setUserWxId(p2);
        v0_1.setFriendWxId(p3);
        v0_1.setCompanyWechat(p4);
        int v2_1 = this.d;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatFriendOperationDao");
            v2_1 = 0;
        }
        v2_1.wechatFriendOperationInsert(v0_1);
        return;
    }

    private final void h(com.yunke.repository.db.table.AddressBookFriendModel p7)
    {
        com.yunke.repository.db.dao.AddressBookFriendDao v0_0 = this.c;
        com.yunke.repository.db.dao.AddressBookFriendDao v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addressBookInformationDao");
            v0_0 = 0;
        }
        String v3 = p7.getFriendPhoneRemark();
        String v4 = "";
        if (v3 == null) {
            v3 = "";
        }
        String v5 = p7.getFriendNickName();
        if (v5 != null) {
            v4 = v5;
        }
        if (v0_0.addressBookInfoQuery(v3, v4) == null) {
            com.yunke.repository.db.dao.AddressBookFriendDao v0_2 = this.c;
            if (v0_2 != null) {
                v1_0 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("addressBookInformationDao");
            }
            v1_0.addressBookFriendInsert(p7);
            return;
        } else {
            String v7_1 = com.yunke.util.GsonUtils.a.d(p7);
            com.yunke.repository.db.dao.AddressBookFriendDao v1_3 = new StringBuilder();
            v1_3.append("------通讯录存在当前数据，不做更改= ");
            v1_3.append(v7_1);
            com.yunke.util.LogUtils.a.c(v1_3.toString());
            return;
        }
    }

    private final void i(String p10)
    {
        Integer v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            v0_0 = 0;
        }
        Integer v0_8 = v0_0.getWechatFriendInformationDao();
        int v3_0 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getNotNullAPPUser().userId");
        java.util.Iterator v10_1 = v0_8.wechatFriendInformationQueryNote(p10, v3_0);
        if ((v10_1 != null) && (!v10_1.isEmpty())) {
            if (v10_1.size() <= 1) {
                com.yunke.util.LogUtils.a.c("----数据库查到单个哦");
            } else {
                com.yunke.util.LogUtils.a.c("----数据库查到多个哦");
            }
            java.util.Iterator v10_2 = v10_1.iterator();
            while (v10_2.hasNext()) {
                Integer v0_7 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v10_2.next());
                com.yunke.repository.db.table.WechatFriendOperationRecordModel v5_0 = v0_7.getUserWxId();
                String v6_1 = new StringBuilder();
                v6_1.append("----model userWxid   ");
                v6_1.append(v5_0);
                com.yunke.util.LogUtils.a.c(v6_1.toString());
                v0_7.setCommunicationStatus(Integer.valueOf(1));
                java.util.Date v4_6 = new java.util.Date();
                com.yunke.repository.db.table.WechatFriendOperationRecordModel v5_2 = this.a;
                if (v5_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
                    v5_2 = 0;
                }
                v5_2.getWechatFriendInformationDao().wechatFriendInformationUpdateCommunicationTime(v4_6, v0_7.getUserId(), v0_7.getUserWxId(), v0_7.getFriendWxId());
                com.yunke.repository.db.table.WechatFriendOperationRecordModel v5_5 = new com.yunke.repository.db.table.WechatFriendOperationRecordModel();
                v5_5.setUserId(v0_7.getUserId());
                v5_5.setUserWxId(v0_7.getUserWxId());
                v5_5.setFriendWxId(v0_7.getFriendWxId());
                v5_5.setType(Integer.valueOf(1));
                v5_5.setCommunicationTime(v4_6);
                this.j(v5_5);
            }
        }
        return;
    }

    private final void j(com.yunke.repository.db.table.WechatFriendOperationRecordModel p4)
    {
        retrofit2.Call v0_1 = new java.util.ArrayList();
        com.yunke.helper.service.WeChatFriendsOperationsService$updateFriendCommunicationTime$2 v1_4 = new com.yunke.repository.body.SyncFriendCommunicationTimeBody();
        v1_4.setUserWxId(p4.getUserWxId());
        v1_4.setFriendWxId(p4.getFriendWxId());
        v1_4.setCommunicationTime(com.yunke.common.utils.e.d(p4.getCommunicationTime()));
        v0_1.add(v1_4);
        com.yunke.common.net.d.witchNewWxz().A1(v0_1).enqueue(new com.yunke.helper.service.WeChatFriendsOperationsService$updateFriendCommunicationTime$2(this, p4));
        return;
    }

    private final void k(Integer p3, String p4, String p5, Integer p6)
    {
        com.yunke.helper.service.WeChatFriendsOperationsService$updateFriendCompanyWechat$2 v0_0 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.repository.body.AddressBookFriendInfoBody v1_1 = new com.yunke.repository.body.AddressBookFriendInfoBody();
        v1_1.setUserWxId(p4);
        v1_1.setFriendWxId(p5);
        v1_1.setCompanyWechat(p3);
        v1_1.setStar(p6);
        v0_0.f2(v1_1).enqueue(new com.yunke.helper.service.WeChatFriendsOperationsService$updateFriendCompanyWechat$2(this, p4, p5, p3));
        return;
    }

    static synthetic void l(com.yunke.helper.service.WeChatFriendsOperationsService p0, Integer p1, String p2, String p3, Integer p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Integer.valueOf(0);
        }
        p0.k(p1, p2, p3, p4);
        return;
    }

    private final void m(com.yunke.repository.db.table.WechatFriendInformationModel p3)
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            v0_0 = 0;
        }
        v0_0.runInTransaction(new com.yunke.helper.service.i(this, p3));
        return;
    }

    private static final void n(com.yunke.helper.service.WeChatFriendsOperationsService p10, com.yunke.repository.db.table.WechatFriendInformationModel p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$item");
        com.yunke.repository.db.table.WechatFriendLabelModel v0_10 = p10.a;
        com.yunke.repository.db.table.WechatFriendLabelModel v2_3 = 0;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            v0_10 = 0;
        }
        v0_10.getWechatFriendLabelDao().wechatFriendLabelDeleteFriends(p11.getUserId(), p11.getUserWxId(), p11.getFriendWxId());
        if ((p11.getLabelNames() == null) || (android.text.TextUtils.isEmpty(p11.getLabelNames()))) {
            com.yunke.repository.db.table.WechatFriendLabelModel v0_9 = new com.yunke.repository.db.table.WechatFriendLabelModel();
            v0_9.setUserId(p11.getUserId());
            v0_9.setUserWxId(p11.getUserWxId());
            v0_9.setFriendWxId(p11.getFriendWxId());
            v0_9.setLabelName("未分组");
            com.yunke.repository.db.dao.WechatFriendLabelDao v10_1 = p10.a;
            if (v10_1 != null) {
                v2_3 = v10_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            }
            v2_3.getWechatFriendLabelDao().wechatFriendLabelInsert(v0_9);
            return;
        } else {
            android.app.Application v3_11 = p11.getLabelNames();
            if (v3_11 != null) {
                if (!kotlin.text.StringsKt.contains$default(v3_11, "，", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(v3_11, ",", 0, 2, 0)) {
                        com.yunke.repository.db.table.WechatFriendLabelModel v0_14 = new com.yunke.repository.db.table.WechatFriendLabelModel();
                        v0_14.setUserId(p11.getUserId());
                        v0_14.setUserWxId(p11.getUserWxId());
                        v0_14.setFriendWxId(p11.getFriendWxId());
                        v0_14.setLabelName(v3_11);
                        com.yunke.repository.db.dao.WechatFriendLabelDao v10_3 = p10.getApplication();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "application");
                        com.yunke.repository.db.AppDB.Companion.get(v10_3).getWechatFriendLabelDao().wechatFriendLabelInsert(v0_14);
                    } else {
                        com.yunke.repository.db.table.WechatFriendLabelModel v0_16 = kotlin.text.StringsKt.split$default(v3_11, new String[] {","}), 0, 0, 6, 0).iterator();
                        while (v0_16.hasNext()) {
                            com.yunke.repository.db.dao.WechatFriendLabelDao v1_16 = ((String) v0_16.next());
                            com.yunke.repository.db.table.WechatFriendLabelModel v2_0 = new com.yunke.repository.db.table.WechatFriendLabelModel();
                            v2_0.setUserId(p11.getUserId());
                            v2_0.setUserWxId(p11.getUserWxId());
                            v2_0.setFriendWxId(p11.getFriendWxId());
                            v2_0.setLabelName(v1_16);
                            android.app.Application v3_3 = p10.getApplication();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "application");
                            com.yunke.repository.db.AppDB.Companion.get(v3_3).getWechatFriendLabelDao().wechatFriendLabelInsert(v2_0);
                        }
                    }
                } else {
                    com.yunke.repository.db.table.WechatFriendLabelModel v0_3 = kotlin.text.StringsKt.split$default(v3_11, new String[] {"，"}), 0, 0, 6, 0).iterator();
                    while (v0_3.hasNext()) {
                        com.yunke.repository.db.dao.WechatFriendLabelDao v1_5 = ((String) v0_3.next());
                        com.yunke.repository.db.table.WechatFriendLabelModel v2_2 = new com.yunke.repository.db.table.WechatFriendLabelModel();
                        v2_2.setUserId(p11.getUserId());
                        v2_2.setUserWxId(p11.getUserWxId());
                        v2_2.setFriendWxId(p11.getFriendWxId());
                        v2_2.setLabelName(v1_5);
                        android.app.Application v3_8 = p10.getApplication();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "application");
                        com.yunke.repository.db.AppDB.Companion.get(v3_8).getWechatFriendLabelDao().wechatFriendLabelInsert(v2_2);
                    }
                }
            }
            return;
        }
    }

    private final void o(com.yunke.repository.db.table.WechatFriendInformationModel p10)
    {
        Integer v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatFriendInformationDao");
            v0_0 = 0;
        }
        Integer v0_1 = v0_0.wechatFriendInformationCheck(p10.getUserId(), p10.getUserWxId(), p10.getFriendWxId());
        if ((v0_1 != null) && (!android.text.TextUtils.isEmpty(v0_1))) {
            com.yunke.repository.db.dao.WechatFriendInformationDao v3_0;
            Integer v0_3 = this.b;
            if (v0_3 != null) {
                v3_0 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("wechatFriendInformationDao");
                v3_0 = 0;
            }
            v3_0.wechatFriendInformationUpdateWeWorkState(p10.getCompanyWechat(), new java.util.Date(), p10.getUserId(), p10.getUserWxId(), p10.getFriendWxId());
            this.k(p10.getCompanyWechat(), p10.getUserWxId(), p10.getFriendWxId(), p10.getStar());
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p6)
    {
        if (p6 != null) {
            String v0_8 = com.yunke.repository.db.AppDB.Companion.get(this);
            this.a = v0_8;
            boolean v1_3 = 0;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
                v0_8 = 0;
            }
            this.b = v0_8.getWechatFriendInformationDao();
            String v0_4 = this.a;
            if (v0_4 != null) {
                v1_3 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("appDB");
            }
            this.c = v1_3.getAddressBookFriendDao();
            String v0_7 = p6.getIntExtra("type", 0);
            if (v0_7 == null) {
                com.yunke.util.LogUtils v6_3 = p6.getSerializableExtra("data");
                kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3, "null cannot be cast to non-null type com.yunke.repository.db.table.WechatFriendInformationModel");
                com.yunke.util.LogUtils v6_4 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v6_3);
                boolean v1_6 = com.yunke.util.GsonUtils.a.d(v6_4);
                String v2_4 = new StringBuilder();
                v2_4.append("-------抓取的数据 ");
                v2_4.append(v1_6);
                com.yunke.util.LogUtils.a.c(v2_4.toString());
                this.e(v6_4);
            } else {
                if (v0_7 == 1) {
                    String v0_11 = p6.getStringExtra("title");
                    if ((v0_11 != null) && (!android.text.TextUtils.isEmpty(v0_11))) {
                        if (!p6.getBooleanExtra("newfriend", 0)) {
                            com.yunke.util.LogUtils.a.c("-----新的好友校验No");
                            return;
                        } else {
                            com.yunke.util.LogUtils v6_7 = com.yunke.util.LogUtils.a;
                            v6_7.c("-----新的好友校验");
                            if ((com.yunke.helper.task.TaskId.assertTaskId(78)) || (com.yunke.helper.task.TaskId.assertTaskId(128))) {
                                v6_7.c("-----快速同步 或全量同步  正在运行");
                                return;
                            } else {
                                this.d(v0_11);
                                return;
                            }
                        }
                    }
                } else {
                    if (v0_7 == 2) {
                        com.yunke.util.LogUtils v6_8 = p6.getSerializableExtra("data");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_8, "null cannot be cast to non-null type com.yunke.repository.db.table.WechatFriendInformationModel");
                        com.yunke.util.LogUtils v6_9 = ((com.yunke.repository.db.table.WechatFriendInformationModel) v6_8);
                        boolean v1_15 = com.yunke.util.GsonUtils.a.d(v6_9);
                        String v2_9 = new StringBuilder();
                        v2_9.append("-----企业微信状态  服务");
                        v2_9.append(v1_15);
                        com.yunke.util.LogUtils.a.c(v2_9.toString());
                        this.o(v6_9);
                        return;
                    } else {
                        if (v0_7 == 4) {
                            com.yunke.util.LogUtils v6_1 = p6.getSerializableExtra("address");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1, "null cannot be cast to non-null type com.yunke.repository.db.table.AddressBookFriendModel");
                            com.yunke.util.LogUtils v6_2 = ((com.yunke.repository.db.table.AddressBookFriendModel) v6_1);
                            boolean v1_1 = com.yunke.util.GsonUtils.a.d(v6_2);
                            String v2_1 = new StringBuilder();
                            v2_1.append("-----导入通讯录  --");
                            v2_1.append(v1_1);
                            com.yunke.util.LogUtils.a.c(v2_1.toString());
                            this.h(v6_2);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }
}
