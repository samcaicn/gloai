package com.yunke.helper.ui.task;
public final class TaskDataUtils {
    public static final com.yunke.helper.ui.task.TaskDataUtils a;
    public static final int b;

    static TaskDataUtils()
    {
        com.yunke.helper.ui.task.TaskDataUtils.a = new com.yunke.helper.ui.task.TaskDataUtils();
        return;
    }

    private TaskDataUtils()
    {
        return;
    }

    public static synthetic String B(com.yunke.helper.ui.task.TaskDataUtils p1, String p2, String p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = "";
        }
        return p1.A(p2, p3, p4, p5);
    }

    private final void C(android.app.Activity p3, int p4, String p5, com.yunke.common.net.entity.TaskEntity p6)
    {
        com.yunke.common.net.d.with().x(new com.yunke.common.net.request.WeWorkAutoFriendBody().setPageSize(p4).setTaskKey(p5)).enqueue(new com.yunke.helper.ui.task.TaskDataUtils$getWeWorkAutoFriends$1(p3, p4, p6, p5));
        return;
    }

    private final void F(android.content.Context p4, com.yunke.common.net.entity.TaskEntity p5, String p6)
    {
        if (!android.text.TextUtils.isEmpty(p5.getExpandItem2())) {
            com.yunke.common.net.d.witchNewWxz().S0(new com.yunke.common.net.request.probe.ArticleDetailsBody().setArticleId(p5.getExpandItem2())).enqueue(new com.yunke.helper.ui.task.TaskDataUtils$saveArticle$1(p6, p5, p4));
            return;
        } else {
            com.yunke.helper.util.f.a("文章ID错误");
            return;
        }
    }

    public static synthetic void K(com.yunke.helper.ui.task.TaskDataUtils p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, boolean p2, java.util.ArrayList p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = new java.util.ArrayList();
        }
        p0.J(p1, p2, p3);
        return;
    }

    public static synthetic void T(com.yunke.helper.ui.task.TaskDataUtils p0, android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.R(p1, p2, p3);
        return;
    }

    public static synthetic void U(com.yunke.helper.ui.task.TaskDataUtils p1, android.app.Activity p2, com.yunke.common.net.entity.TaskEntity p3, boolean p4, boolean p5, int p6, Object p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.S(p2, p3, p4, p5);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.task.TaskDataUtils p11, android.app.Activity p12, java.util.List p13, com.yunke.common.net.entity.TaskEntity p14, boolean p15, int p16, boolean p17, boolean p18, Integer p19, int p20, Object p21)
    {
        boolean v8;
        if ((p20 & 32) == 0) {
            v8 = p17;
        } else {
            v8 = 1;
        }
        boolean v9;
        if ((p20 & 64) == 0) {
            v9 = p18;
        } else {
            v9 = 0;
        }
        Integer v10;
        if ((p20 & 128) == 0) {
            v10 = p19;
        } else {
            v10 = Integer.valueOf(-1);
        }
        p11.V(p12, p13, p14, p15, p16, v8, v9, v10);
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.task.TaskDataUtils p0, android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, java.util.List p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.X(p1, p2, p3, p4);
        return;
    }

    private final void Z(com.yunke.common.net.entity.TaskEntity p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        com.yunke.helper.ui.task.TaskDataUtils$startWechatMassTextingTask$1 v0_0 = p3.getTagSendType();
        if ((v0_0 == null) || ((v0_0.intValue() != 1) || (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getIsCondition(), "2")))) {
            com.yunke.helper.script.Script.a.A(new com.yunke.helper.ui.task.TaskDataUtils$startWechatMassTextingTask$2(p3, p4), "群发助手");
            return;
        } else {
            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$startWechatMassTextingTask$1(p3, 0), "微信群发-整标签");
            return;
        }
    }

    public static final synthetic void a(com.yunke.helper.ui.task.TaskDataUtils p0, android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3, boolean p4)
    {
        p0.n(p1, p2, p3, p4);
        return;
    }

    private final void b(android.content.Context p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        com.yunke.helper.task.TaskId.get().mTaskKey = p4.getTaskKey();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "1")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p4.getTaskType(), "4")) {
                this.F(p3, p4, "2");
            }
            return;
        } else {
            if (android.text.TextUtils.isEmpty(p4.getExpandItem2())) {
                com.yunke.helper.util.f.a("文章ID错误");
                return;
            } else {
                this.F(p3, p4, "1");
                return;
            }
        }
    }

    public static synthetic void b0(com.yunke.helper.ui.task.TaskDataUtils p0, com.yunke.common.net.entity.TaskEntity p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.a0(p1, p2);
        return;
    }

    private final void f(android.app.Activity p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        com.hjq.permissions.g0.a0(p3).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.task.TaskDataUtils$checkContactsPermissionTask$2(p3));
        return;
    }

    private final void g(android.app.Activity p4, com.yunke.common.net.entity.TaskEntity p5, boolean p6, boolean p7)
    {
        com.hjq.permissions.g0 v0_0;
        if (p4 != null) {
            v0_0 = p4;
        } else {
            v0_0 = com.yunke.common.utils.a.d();
        }
        if ((v0_0 == null) || (v0_0.isFinishing())) {
            com.hjq.permissions.g0 v0_1;
            if (p4 != null) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            com.yunke.helper.ui.task.TaskDataUtils$checkContactsPermissionTask$1 v1_1 = new StringBuilder();
            v1_1.append("startTask==activity");
            v1_1.append(v0_1);
            com.yunke.util.j.c("AutoTaskQueueService", v1_1.toString());
            this.n(p4, p5, p6, p7);
            return;
        } else {
            com.hjq.permissions.g0 v0_3;
            if (p4 != null) {
                v0_3 = p4;
            } else {
                v0_3 = com.yunke.common.utils.a.d();
            }
            com.hjq.permissions.g0.a0(v0_3).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.task.TaskDataUtils$checkContactsPermissionTask$1(p4, p5, p6, p7));
            return;
        }
    }

    static synthetic void h(com.yunke.helper.ui.task.TaskDataUtils p0, android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.g(p1, p2, p3, p4);
        return;
    }

    private final boolean i(String p4, String p5)
    {
        if ((!android.text.TextUtils.isEmpty(p4)) && (!android.text.TextUtils.isEmpty(p5))) {
            java.text.SimpleDateFormat v0_3 = new java.text.SimpleDateFormat("HH:mm:ss");
            java.util.Date v1_0 = 0;
            try {
                int v2_3 = v0_3.parse(v0_3.format(new java.util.Date()));
                try {
                    int v4_1 = v0_3.parse(p4);
                } catch (Exception) {
                    v4_1 = 0;
                    return com.yunke.common.utils.e.a(v2_3, v4_1, v1_0);
                }
                v1_0 = v0_3.parse(p5);
                return com.yunke.common.utils.e.a(v2_3, v4_1, v1_0);
            } catch (Exception) {
                v4_1 = 0;
                v2_3 = 0;
                return com.yunke.common.utils.e.a(v2_3, v4_1, v1_0);
            } catch (Exception) {
                return com.yunke.common.utils.e.a(v2_3, v4_1, v1_0);
            }
        } else {
            return 1;
        }
    }

    private final void j(android.app.Activity p14, com.yunke.common.net.entity.TaskEntity p15)
    {
        com.yunke.util.j.d("----defaultTask---");
        int v15_2 = p15.getSalesCustomerInfo();
        java.util.HashMap v0_2 = new java.util.HashMap();
        if (v15_2 != 0) {
            int v15_3 = v15_2.iterator();
            while (v15_3.hasNext()) {
                String v1_2 = ((com.yunke.common.net.entity.SyncLableEntity) v15_3.next());
                String v2_0 = v1_2.friendList;
                java.util.HashMap v3_1 = new java.util.HashMap();
                if (v2_0 != null) {
                    String v2_1 = v2_0.iterator();
                    while (v2_1.hasNext()) {
                        java.util.List v4_2 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) v2_1.next());
                        if ((!android.text.TextUtils.isEmpty(v4_2.getCustomerWechatAlias())) && (!android.text.TextUtils.isEmpty(v4_2.getTags()))) {
                            String v5_4 = v4_2.getCustomerWechatAlias();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "syncLableItemEntity.customerWechatAlias");
                            String v7 = v4_2.getTags();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "syncLableItemEntity.tags");
                            int v6_2 = new String[0];
                            java.util.List v4_7 = ((String[]) kotlin.text.StringsKt.split$default(v7, new String[] {","}), 0, 0, 6, 0).toArray(v6_2));
                            v3_1.put(v5_4, kotlin.collections.CollectionsKt.listOf(java.util.Arrays.copyOf(v4_7, v4_7.length)));
                        }
                    }
                }
                String v1_3 = v1_2.wxid;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "syncLableEntity.wxid");
                v0_2.put(v1_3, v3_1);
            }
        }
        if (v0_2.size() != 0) {
            com.yunke.helper.task.m4.o4(p14, v0_2);
            return;
        } else {
            com.yunke.util.j.d("----defaultTask---数据为空");
            com.yunke.material.f1.b("数据为空！");
            return;
        }
    }

    private final void n(android.app.Activity p10, com.yunke.common.net.entity.TaskEntity p11, boolean p12, boolean p13)
    {
        int v3_0 = this.y(p11);
        if ((p11.getReward() != null) && ((p11.getReward().getIsEnable() == 1) && (p11.getReward().getStatus() == 1))) {
            com.yunke.helper.task.data.p0.c(p11.getReward());
        }
        if (v3_0.size() <= 0) {
            com.yunke.util.j.c("wxz", "checkContactsPermissionTask--333333");
            com.yunke.helper.ui.task.TaskDataUtils.q(this, p10, p11, 0, p12, 0, p13, 16, 0);
            return;
        } else {
            com.yunke.service.DownloadResourcesService$Companion v1_12;
            com.yunke.service.DownloadResourcesService$Companion v1_8 = com.blankj.utilcode.util.k0.v(v3_0);
            int v5_3 = new StringBuilder();
            v5_3.append("----任务执行素材下载 ");
            v5_3.append(v1_8);
            com.yunke.util.j.c("wxz", v5_3.toString());
            if ((!p11.isMaterialSource()) && (!p11.isTaskMaterialSource())) {
                v1_12 = p11.getType();
            } else {
                v1_12 = p11.getMaterial().getType();
            }
            if ((android.text.TextUtils.isEmpty(p11.getSendType())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getSendType(), "2"))) {
                int v5_8 = v3_0;
                if ((!p11.getTaskType().equals("4")) && ((!p11.getTaskType().equals("2")) || (v1_12 == 9))) {
                    android.app.Activity v4_4;
                    com.yunke.util.j.c("wxz", "----任务执行素材下载222");
                    if (p10 != null) {
                        v4_4 = p10;
                    } else {
                        v4_4 = com.yunke.helper.UiApp.mContext;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "activity\n                        ?: UiApp.mContext");
                    com.yunke.service.DownloadResourcesService.e.e(v4_4, v5_8, new com.yunke.helper.ui.task.TaskDataUtils$downloadStartTask$2(p10, p11, p13));
                    return;
                } else {
                    com.yunke.helper.ui.task.TaskDataUtils$downloadStartTask$2 v6_0;
                    com.yunke.util.j.c("wxz", "----任务执行素材下载1111");
                    com.yunke.service.DownloadResourcesService$Companion v1_20 = com.yunke.common.net.PrivateDomainAddress.a.g();
                    if (p10 != null) {
                        v6_0 = p10;
                    } else {
                        v6_0 = com.yunke.helper.UiApp.mContext;
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "activity\n                        ?: UiApp.mContext");
                    com.yunke.service.DownloadResourcesService.e.f(v6_0, v1_20, v5_8, new com.yunke.helper.ui.task.TaskDataUtils$downloadStartTask$1(p10, p11, p13));
                    return;
                }
            } else {
                com.yunke.helper.ui.task.TaskDataUtils.q(this, p10, p11, v3_0, 0, 0, p13, 24, 0);
                return;
            }
        }
    }

    static synthetic void o(com.yunke.helper.ui.task.TaskDataUtils p0, android.app.Activity p1, com.yunke.common.net.entity.TaskEntity p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.n(p1, p2, p3, p4);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.task.TaskDataUtils p1, android.app.Activity p2, com.yunke.common.net.entity.TaskEntity p3, java.util.ArrayList p4, boolean p5, com.yunke.repository.db.table.AppInstanceModel p6, boolean p7, int p8, Object p9)
    {
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        p1.p(p2, p3, p4, p5, p6, p7);
        return;
    }

    private final com.yunke.common.net.entity.OperationCacheEntity r(String p4)
    {
        com.google.gson.Gson v0_6 = com.yunke.common.utils.b0.h("key_group_send_massage_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            com.google.gson.Gson v0_1 = new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.task.TaskDataUtils$getCancelEntity$map$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson<Map<Stri…}.type,\n                )");
            com.yunke.common.net.entity.OperationCacheEntity v4_2 = ((String) ((java.util.Map) v0_1).get(p4));
            if (!android.text.TextUtils.isEmpty(v4_2)) {
                return ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v4_2, com.yunke.common.net.entity.OperationCacheEntity));
            }
        }
        return 0;
    }

    private final String t(String p3)
    {
        String v0_0 = p3.hashCode();
        if (v0_0 == 50) {
            if (p3.equals("2")) {
                return com.yunke.helper.ui.task.DownSuffixTypesEnum.b.b();
            }
        } else {
            if (v0_0 == 51) {
                if (p3.equals("3")) {
                    return com.yunke.helper.ui.task.DownSuffixTypesEnum.c.b();
                }
            } else {
                if ((v0_0 == 53) && (p3.equals("5"))) {
                    return com.yunke.helper.ui.task.DownSuffixTypesEnum.d.b();
                }
            }
        }
        return "";
    }

    private final void u(android.app.Activity p4, int p5, String p6)
    {
        com.yunke.common.utils.f.b();
        com.yunke.common.net.d.with().c1(new com.yunke.common.net.request.AssociatedBody().setPageNum(1).setPageSize(p5).setTaskKey(p6)).enqueue(new com.yunke.helper.ui.task.TaskDataUtils$getFriendStart$1(p4, p5));
        return;
    }

    private final int v(java.util.List p5)
    {
        java.util.Iterator v5_1 = p5.iterator();
        int v0 = 0;
        while (v5_1.hasNext()) {
            boolean v2_1;
            int v1_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_1.next());
            boolean v2_0 = v1_4.getType();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "2")) {
                v2_1 = kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "3");
            } else {
                v2_1 = 1;
            }
            if (v2_1) {
                v0 += v1_4.getPics().size();
            }
        }
        return v0;
    }

    private final java.util.List x(com.yunke.common.net.entity.OperationCacheEntity p3)
    {
        String v0_1 = new java.util.ArrayList();
        if ((p3 == null) || ((p3.getmSendList() == null) || (p3.getmSendList().size() <= 0))) {
            return v0_1;
        } else {
            java.util.Objects.toString(p3.getmSendList());
            java.util.List v3_1 = p3.getmSendList();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.getmSendList()");
            return v3_1;
        }
    }

    public final String A(String p9, String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "isCondition");
        if (p9 != null) {
            int v12_4 = p9.hashCode();
            if (v12_4 == 1629) {
                if (p9.equals("30")) {
                    if ((p10) && (!android.text.TextUtils.isEmpty(p10))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "4")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "5")) {
                                return "微信成长";
                            } else {
                                return "小红书成长";
                            }
                        } else {
                            return "抖音成长";
                        }
                    } else {
                        return "成长";
                    }
                }
            } else {
                if (v12_4 == 1634) {
                    if (p9.equals("35")) {
                        return "(新)小红书运营";
                    }
                } else {
                    if (v12_4 == 1635) {
                        if (p9.equals("36")) {
                            return "打标签备注";
                        }
                    } else {
                        switch (v12_4) {
                            case 49:
                                if (p9.equals("1")) {
                                    return "发朋友圈";
                                }
                            case 50:
                                if (p9.equals("2")) {
                                    if (!android.text.TextUtils.equals(p10, "2")) {
                                        if (!android.text.TextUtils.equals(p10, "6")) {
                                            return "群发微信好友";
                                        } else {
                                            return "群发WhatsApp好友";
                                        }
                                    } else {
                                        return "群发客户";
                                    }
                                }
                            case 51:
                                if (p9.equals("3")) {
                                    return "加好友任务";
                                }
                            case 52:
                                if (p9.equals("4")) {
                                    return "群发微信群";
                                }
                            case 53:
                                if (p9.equals("5")) {
                                    return "群发客户群";
                                }
                            case 54:
                                if (p9.equals("6")) {
                                    return "标签同步";
                                }
                            case 55:
                                if (p9.equals("7")) {
                                    return "修改备注";
                                }
                            case 56:
                                if (p9.equals("8")) {
                                    return "打标签";
                                }
                            case 57:
                                if (p9.equals("9")) {
                                    return "拉人入群";
                                }
                            default:
                                switch (v12_4) {
                                    case 1567:
                                        if (p9.equals("10")) {
                                            return "关联好友";
                                        }
                                    case 1568:
                                        if (p9.equals("11")) {
                                            return "公司奖励客源";
                                        }
                                    case 1569:
                                        if (p9.equals("12")) {
                                            return "企微自动化群发";
                                        }
                                    case 1570:
                                        if (p9.equals("13")) {
                                            return "企微群发消息";
                                        }
                                    case 1571:
                                        if (p9.equals("14")) {
                                            return "企微客户朋友圈";
                                        }
                                    case 1572:
                                        if (p9.equals("15")) {
                                            if (android.text.TextUtils.isEmpty(p11)) {
                                                return "发视频号";
                                            } else {
                                                String v9_18 = p11.hashCode();
                                                if (v9_18 == 49) {
                                                    if (p11.equals("1")) {
                                                        return "小红书笔记";
                                                    }
                                                } else {
                                                    if (v9_18 == 50) {
                                                        if (p11.equals("2")) {
                                                            return "抖音任务";
                                                        }
                                                    } else {
                                                        if ((v9_18 == 52) && (p11.equals("4"))) {
                                                            return "抖音精选";
                                                        }
                                                    }
                                                }
                                                return "发视频号";
                                            }
                                        }
                                    case 1573:
                                        if (p9.equals("16")) {
                                            if (!android.text.TextUtils.equals(p10, "5")) {
                                                return "抖音运营";
                                            } else {
                                                return "小红书运营";
                                            }
                                        }
                                    case 1574:
                                        if (p9.equals("17")) {
                                            return "客户唤醒";
                                        }
                                    case 1575:
                                        if (p9.equals("18")) {
                                            return "打标签";
                                        }
                                    case 1576:
                                        if (p9.equals("19")) {
                                            return "检测死粉";
                                        }
                                    default:
                                        switch (v12_4) {
                                            case 1599:
                                                if (p9.equals("21")) {
                                                    return "智能清粉";
                                                }
                                            case 1600:
                                                if (p9.equals("22")) {
                                                    return "微信视频号互动";
                                                }
                                            case 1601:
                                                if (p9.equals("23")) {
                                                    return "抖音互动";
                                                }
                                            case 1602:
                                                if (p9.equals("24")) {
                                                    return "小红书互动";
                                                }
                                            case 1603:
                                                if (p9.equals("25")) {
                                                    return "群管理-新建群聊任务";
                                                }
                                            case 1604:
                                                if (p9.equals("26")) {
                                                    return "群管理-群设置任务";
                                                }
                                            case 1605:
                                                if (p9.equals("27")) {
                                                    return "群管理-群成员管理任务";
                                                }
                                            case 1606:
                                                if (p9.equals("28")) {
                                                    return "群管理-群信息变更任务";
                                                }
                                            case 1607:
                                                if (p9.equals("29")) {
                                                    String v9_37 = "社媒互动";
                                                    if ((p10) && (!android.text.TextUtils.isEmpty(p10))) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "4")) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "5")) {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "8")) {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "9")) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(p10, "10")) {
                                                                            v9_37 = "公众号社媒互动";
                                                                        }
                                                                    } else {
                                                                        return "大众点评社媒互动";
                                                                    }
                                                                } else {
                                                                    return "哔哩哔哩社媒互动";
                                                                }
                                                            } else {
                                                                return "小红书社媒互动";
                                                            }
                                                        } else {
                                                            return "抖音社媒互动";
                                                        }
                                                    }
                                                    return v9_37;
                                                }
                                            default:
                                                switch (v12_4) {
                                                    case 1660:
                                                        if (p9.equals("40")) {
                                                            return "群管理-微信新建群聊任务";
                                                        }
                                                    case 1661:
                                                        if (p9.equals("41")) {
                                                            return "群管理-微信群设置任务";
                                                        }
                                                    case 1662:
                                                        if (p9.equals("42")) {
                                                            return "群管理-微信群成员管理任务";
                                                        }
                                                    case 1663:
                                                        if (p9.equals("43")) {
                                                            return "群管理-微信群信息变更任务";
                                                        }
                                                    default:
                                                }
                                        }
                                }
                        }
                    }
                }
            }
        }
        return "未知类型";
    }

    public final boolean D(com.yunke.common.net.entity.TaskEntity p10)
    {
        if (p10 != 0) {
            String v3 = "22";
            String v5 = "24";
            if ((!kotlin.collections.CollectionsKt.mutableListOf(new String[] {"15", "35"})).contains(p10.getTaskType())) || (!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.s()))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final String E(String p3, String p4, String p5)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "15")) {
            if (p5 != 0) {
                if (p5.length() <= 0) {
                    p5 = 0;
                }
                if (p5 != 0) {
                    return p5;
                }
            }
            return "1";
        } else {
            if (p4 != null) {
                String v3_1 = p4.hashCode();
                if (v3_1 == 49) {
                    if (p4.equals("1")) {
                        return "5";
                    }
                } else {
                    if (v3_1 == 50) {
                        if (p4.equals("2")) {
                            return "4";
                        }
                    } else {
                        if ((v3_1 == 52) && (p4.equals("4"))) {
                            return "11";
                        }
                    }
                }
            }
            return "1";
        }
    }

    public final void G(android.content.Context p12, java.util.List p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "msgs");
        com.yunke.util.LogUtils v13_2 = p13.iterator();
        while (v13_2.hasNext()) {
            StringBuilder v3_9;
            String v0_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v13_2.next());
            StringBuilder v3_8 = p12.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS);
            if (v3_8 == null) {
                v3_9 = 0;
            } else {
                v3_9 = v3_8.getPath();
            }
            StringBuilder v3_12;
            com.yunke.util.LogUtils v2_2 = new java.io.File(v3_9, "money_material");
            StringBuilder v3_10 = v0_4.getType();
            if (v3_10 == null) {
                v3_12 = "";
            } else {
                String v4_5 = v3_10.hashCode();
                if (v4_5 == 50) {
                    if (v3_10.equals("2")) {
                        v3_12 = "image";
                    } else {
                    }
                } else {
                    if (v4_5 == 51) {
                        if (v3_10.equals("3")) {
                            v3_12 = "video";
                        } else {
                        }
                    } else {
                        if (v4_5 == 54) {
                            if (v3_10.equals("6")) {
                                v3_12 = "voice";
                            } else {
                            }
                        } else {
                        }
                    }
                }
            }
            if (!android.text.TextUtils.isEmpty(v3_12)) {
                String v4_11 = new java.io.File(v2_2.getPath(), v3_12);
                if (!v4_11.exists()) {
                    v4_11.mkdirs();
                }
                com.yunke.util.LogUtils v2_5 = v0_4.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "it.content");
                String v5_5 = v0_4.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "it.content");
                com.yunke.util.LogUtils v2_6 = v2_5.substring(kotlin.text.StringsKt.lastIndexOf$default(v5_5, "/", 0, 0, 6, 0));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "this as java.lang.String).substring(startIndex)");
                java.io.File v6_2 = new java.io.File(v4_11.getPath(), v2_6);
                if (v6_2.exists()) {
                    com.yunke.util.LogUtils.a.c("---当前文件已经存在，不去copy");
                } else {
                    com.yunke.util.LogUtils v2_9 = com.yunke.util.LogUtils.a;
                    v2_9.c("---当前文件不存在，复制到该目录下");
                    if (android.text.TextUtils.isEmpty(v0_4.getLocalFilePath())) {
                        v2_9.c("---源文件路径为空，跳过复制");
                    } else {
                        String v5_0 = new java.io.File(v0_4.getLocalFilePath());
                        if (!v5_0.exists()) {
                            String v0_1 = v0_4.getLocalFilePath();
                            StringBuilder v3_3 = new StringBuilder();
                            v3_3.append("---源文件不存在，跳过复制: ");
                            v3_3.append(v0_1);
                            v2_9.c(v3_3.toString());
                        } else {
                            try {
                                kotlin.io.FilesKt.copyTo$default(v5_0, v6_2, 0, 0, 4, 0);
                                String v0_5 = v5_0.getPath();
                                StringBuilder v3_4 = v6_2.getPath();
                                String v4_2 = new StringBuilder();
                                v4_2.append("---文件复制成功: ");
                                v4_2.append(v0_5);
                                v4_2.append(" -> ");
                                v4_2.append(v3_4);
                                v2_9.c(v4_2.toString());
                            } catch (String v0_8) {
                                String v0_9 = v0_8.getMessage();
                                StringBuilder v3_7 = new StringBuilder();
                                v3_7.append("---文件复制失败: ");
                                v3_7.append(v0_9);
                                com.yunke.util.LogUtils.a.c(v3_7.toString());
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final void H(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        java.util.HashMap v0_5 = new java.util.HashMap();
        String v1_3 = com.yunke.common.utils.b0.h("key_home_default_task", "");
        if (!android.text.TextUtils.isEmpty(v1_3)) {
            java.util.HashMap v0_3 = new com.google.gson.Gson().fromJson(v1_3, new com.yunke.helper.ui.task.TaskDataUtils$setDefaultStatus$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "Gson().fromJson<HashMap<…}.type,\n                )");
            v0_5 = ((java.util.HashMap) v0_3);
        }
        v0_5.put(p5, "1");
        com.yunke.common.utils.b0.s("key_home_default_task", com.yunke.util.GsonUtils.a.d(v0_5));
        return;
    }

    public final void I(android.content.Context p12, com.chad.library.adapter.base.viewholder.BaseViewHolder p13, com.yunke.helper.entity.TaskMultiEntity p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "item");
        if (!android.text.TextUtils.isEmpty(p14.getTaskEntity().getTaskStatus())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getTaskStatus(), "6")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getTaskStatus(), "3")) {
                    if (android.text.TextUtils.isEmpty(p14.getTaskEntity().getDoStatus())) {
                        p13.setText(2131365985, "未执行");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                        p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131100633));
                        p13.setVisible(2131365984, 1);
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getDoStatus(), "-1")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getDoStatus(), "1")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getDoStatus(), "3")) {
                                    p13.setText(2131365985, "未执行");
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                                    p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131100633));
                                    p13.setVisible(2131365984, 1);
                                    return;
                                } else {
                                    p13.setText(2131365985, "已完成");
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                                    p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099754));
                                    if ((p14.getTaskEntity() == null) || ((android.text.TextUtils.isEmpty(p14.getTaskEntity().getTaskType())) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getTaskType(), "3")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getTaskType(), "11"))))) {
                                        p13.setText(2131365984, "再来一次");
                                        p13.setVisible(2131365984, 1);
                                        return;
                                    } else {
                                        p13.setVisible(2131365984, 0);
                                        return;
                                    }
                                }
                            } else {
                                p13.setText(2131365985, "未执行");
                                kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                                p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131100633));
                                p13.setVisible(2131365984, 1);
                                return;
                            }
                        } else {
                            p13.setText(2131365985, "任务中断");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                            p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099753));
                            p13.setVisible(2131365984, 1);
                            return;
                        }
                    }
                } else {
                    p13.setVisible(2131365984, 0);
                    if (android.text.TextUtils.isEmpty(p14.getTaskEntity().getDoStatus())) {
                        p13.setText(2131365985, "已失效");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                        p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099752));
                        return;
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getDoStatus(), "3")) {
                            p13.setText(2131365985, "已失效");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                            p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099752));
                            return;
                        } else {
                            p13.setText(2131365985, "已完成");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                            p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099754));
                            return;
                        }
                    }
                }
            } else {
                p13.setVisible(2131365984, 0);
                if ((android.text.TextUtils.isEmpty(p14.getTaskEntity().getDoStatus())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getTaskEntity().getDoStatus(), "3"))) {
                    p13.setText(2131365985, "已停止");
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                    p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099752));
                    return;
                } else {
                    p13.setText(2131365985, "已完成");
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p12);
                    p13.setTextColor(2131365985, androidx.core.content.ContextCompat.getColor(p12, 2131099754));
                    return;
                }
            }
        }
        return;
    }

    public final void J(com.yunke.common.net.AutoMaticFriendVerificationModel p9, boolean p10, java.util.ArrayList p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "downloadedResources");
        com.yunke.helper.task.TaskId.get().mTaskKey = "auto_add_send_message";
        boolean v5 = com.yunke.helper.autoTask.NotifyFriendRequestSession.a.e();
        com.yunke.helper.script.CoroutineScriptExecutor v0_2 = new StringBuilder();
        v0_2.append("---fromNotification=");
        v0_2.append(v5);
        v0_2.append("---");
        com.yunke.util.j.c("自动打招呼", v0_2.toString());
        com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.task.TaskDataUtils$startAddGreetings$1(p9, p10, p11, v5, 0), "自动打招呼", com.yunke.helper.ui.task.TaskDataUtils$startAddGreetings$2.a);
        return;
    }

    public final void L(com.yunke.common.net.entity.TaskEntity p4, com.yunke.helper.script.entity.WechatSendFileEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$startArticleSendFriends$1(p4, p5, 0), "文章分享到好友");
        return;
    }

    public final void M(com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskEntity");
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$startArticleSendGroup$1(p4, 0), "文章分享到群组");
        return;
    }

    public final void N(android.app.Activity p13, com.yunke.common.net.entity.TaskEntity p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "taskData");
        if ((p14.getAddFriendInfo() == null) || (p14.getAddFriendInfo().size() <= 0)) {
            com.yunke.util.j.c("wxz", "自动执行异常，数据为空");
            return;
        } else {
            com.yunke.helper.task.TaskId.get().mTaskKey = p14.getTaskKey();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("1", p14.getTaskTypeQ())) {
                com.yunke.helper.script.Script v13_3 = new android.util.ArrayMap();
                if ((((com.yunke.common.net.entity.AddFriendItemEntity) p14.getAddFriendInfo().get(0)).getLabel() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.AddFriendItemEntity) p14.getAddFriendInfo().get(0)).getLabel()))) {
                    com.yunke.helper.ui.task.TaskDataUtils$startAutoAddFriendTask$1 v14_15 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(((com.yunke.common.net.entity.AddFriendItemEntity) p14.getAddFriendInfo().get(0)).getLabel(), new com.yunke.helper.ui.task.TaskDataUtils$startAutoAddFriendTask$list$1().getType())).iterator();
                    while (v14_15.hasNext()) {
                        java.util.List v0_18 = ((com.yunke.common.net.entity.WeWorkLabelEntity) v14_15.next());
                        if ((v0_18.getOne() != null) && ((!android.text.TextUtils.isEmpty(v0_18.getOne())) && ((v0_18.getTwo() != null) && (!android.text.TextUtils.isEmpty(v0_18.getTwo()))))) {
                            String v1_3 = v0_18.getOne();
                            String v5_0 = v0_18.getTwo();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "entity.two");
                            v13_3.put(v1_3, kotlin.text.StringsKt.split$default(v5_0, new String[] {","}), 0, 0, 6, 0));
                        }
                    }
                }
                com.yunke.helper.script.Script v13_4 = p14.getAddFriendInfo();
                com.yunke.helper.ui.task.TaskDataUtils$startAutoAddFriendTask$1 v14_16 = p14.coverPhone;
                java.util.List v0_15 = "";
                if (v14_16 == null) {
                    v14_16 = "";
                }
                com.yunke.helper.script.Script v13_5;
                c3.a.i(v13_4, v14_16);
                if (p13 != null) {
                    v13_5 = p13;
                } else {
                    v13_5 = com.yunke.helper.UiApp.mContext;
                }
                com.yunke.helper.util.g.T(v13_5);
                String v1_11 = p14.coverPhone;
                if (v1_11 != null) {
                    v0_15 = v1_11;
                }
                com.yunke.helper.script.Script.a.O(com.yunke.helper.ui.task.TaskDataUtils$startAutoAddFriendTask$1.a, "正在执行加客户任务", v0_15);
                return;
            } else {
                java.util.List v3 = p14.getAddFriendInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "taskData.addFriendInfo");
                com.yunke.helper.ui.task.TaskDataUtils.W(this, p13, v3, p14, 1, p14.getSearchType(), 0, 0, p14.getWechatIndex(), 96, 0);
                return;
            }
        }
    }

    public final void O(android.app.Activity p3, java.util.ArrayList p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "downloadResources");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onSuccess");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onError");
        if (p3 == null) {
            p3 = com.yunke.helper.UiApp.mContext;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "activity ?: UiApp.mContext");
        com.yunke.service.DownloadResourcesService.e.e(p3, p4, new com.yunke.helper.ui.task.TaskDataUtils$startDownloadResourcesService$1(p5, p6));
        return;
    }

    public final void P(android.app.Activity p3, java.util.ArrayList p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "downloadResources");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onSuccess");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onError");
        if (p3 == null) {
            p3 = com.yunke.helper.UiApp.mContext;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "activity ?: UiApp.mContext");
        com.yunke.service.DownloadResourcesService.e.e(p3, p4, new com.yunke.helper.ui.task.TaskDataUtils$startDownloadResourcesServiceWithResult$1(p5, p6));
        return;
    }

    public final void Q(android.content.Context p5, String p6, com.yunke.common.net.entity.ShenLanWxInfoEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        android.content.ComponentName v1_17 = new StringBuilder();
        v1_17.append("url: ");
        v1_17.append(p6);
        com.yunke.util.j.d(v1_17.toString());
        android.content.ComponentName v1_2 = com.yunke.util.GsonUtils.a.d(p7);
        String v2_1 = new StringBuilder();
        v2_1.append("entity: ");
        v2_1.append(v1_2);
        com.yunke.util.j.d(v2_1.toString());
        if ((!android.text.TextUtils.isEmpty(p6)) && ((p7.getWechat() != null) && ((!android.text.TextUtils.isEmpty(p7.getCode())) && ((!android.text.TextUtils.isEmpty(p7.getWechat().getCustomerWechatId())) || (!android.text.TextUtils.isEmpty(p7.getWechat().getCustomerWechat())))))) {
            android.content.ComponentName v1_15 = p7.getCode();
            String v2_3 = p7.getWechat().getCustomerWechatId();
            String v3_1 = "";
            if (v2_3 == null) {
                v2_3 = "";
            }
            android.content.Intent v7_2 = p7.getWechat().getCustomerWechat();
            if (v7_2 != null) {
                v3_1 = v7_2;
            }
            android.content.Intent v7_4 = new StringBuilder();
            v7_4.append(p6);
            v7_4.append("&wpc=");
            v7_4.append(v1_15);
            v7_4.append("&cwxid=");
            v7_4.append(v2_3);
            v7_4.append("&cwxname=");
            v7_4.append(v3_1);
            String v6_5 = v7_4.toString();
            android.content.Intent v7_6 = new StringBuilder();
            v7_6.append("shenLanUrl: ");
            v7_6.append(v6_5);
            com.yunke.util.j.d(v7_6.toString());
            android.content.Intent v7_9 = new android.content.Intent();
            v7_9.setFlags(268468224);
            v7_9.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunke.enterprisep.module_phone.shenlan.ShenLanH5Activity"));
            v7_9.putExtra("url", v6_5);
            p5.startActivity(v7_9);
            return;
        } else {
            com.yunke.util.j.d("参数错误，参数不满足");
            com.yunke.common.util.a.b(com.yunke.helper.UiApp.mContext, "参数错误");
            return;
        }
    }

    public final void R(android.app.Activity p2, com.yunke.common.net.entity.TaskEntity p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskData");
        this.S(p2, p3, p4, 0);
        return;
    }

    public final void S(android.app.Activity p3, com.yunke.common.net.entity.TaskEntity p4, boolean p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskData");
        com.yunke.util.j.c("AutoTaskQueueService", "startTask==");
        if (p3 == null) {
            p3 = com.yunke.common.utils.a.d();
        }
        this.g(p3, p4, p5, p6);
        return;
    }

    public final void V(android.app.Activity p13, java.util.List p14, com.yunke.common.net.entity.TaskEntity p15, boolean p16, int p17, boolean p18, boolean p19, Integer p20)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "addFriendInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "taskData");
        String v3_2 = p14.size();
        String v4_2 = new StringBuilder();
        v4_2.append("---批量加好友----5555---执行的数量--");
        v4_2.append(v3_2);
        com.yunke.util.LogUtils.a.c(v4_2.toString());
        String v3_1 = p15.getCoverPhone();
        String v4_0 = p15.getCondition();
        boolean v5_0 = com.yunke.helper.utils.k.c();
        int v6 = p15.getIntervalTime();
        if (p20 == null) {
            v0_2 = -1;
        } else {
            v0_2 = p20.intValue();
        }
        com.yunke.helper.task.m4.n2(p13, p14, v3_1, v4_0, v5_0, v6, 0, p17, p18, p19, v0_2);
        return;
    }

    public final void X(android.app.Activity p4, com.yunke.common.net.entity.TaskEntity p5, java.util.List p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "wakeupInfo");
        com.yunke.helper.ui.task.TaskDataUtils$startWakeUpTask$3 v0_4 = this.y(p5);
        com.yunke.helper.task.TaskId.get().mTaskKey = p5.getTaskKey();
        if (v0_4.isEmpty()) {
            if (!p7) {
                com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
            }
            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$startWakeUpTask$3(p5, p6, p7, 0), "唤醒发消息");
            return;
        } else {
            this.O(p4, v0_4, new com.yunke.helper.ui.task.TaskDataUtils$startWakeUpTask$1(p7, p5, p6), com.yunke.helper.ui.task.TaskDataUtils$startWakeUpTask$2.a);
            return;
        }
    }

    public final void a0(com.yunke.common.net.entity.TaskEntity p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskData");
        if (com.hjq.permissions.g0.j(com.yunke.helper.UiApp.mContext, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}))) {
            com.yunke.helper.ui.task.TaskDataUtils.o(this, com.yunke.common.utils.a.d(), p8, p9, 0, 8, 0);
            return;
        } else {
            com.yunke.util.j.c("wxz", "当前没有权限，去打开赋权一下");
            com.yunke.helper.task.TaskId v8_3 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.newMain.NewMainActivity);
            v8_3.putExtra("permission", 1);
            v8_3.addFlags(268435456);
            com.yunke.helper.UiApp.mContext.startActivity(v8_3);
            if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
                com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
            }
            return;
        }
    }

    public final void c(com.yunke.common.net.entity.TaskEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskEntity");
        StringBuilder v0_6 = com.yunke.common.utils.b0.h("key_auto_wework_send_friend", "");
        com.yunke.util.GsonUtils v3 = com.yunke.util.GsonUtils.a;
        String v4_5 = v3.d(v0_6);
        String v5_1 = new StringBuilder();
        v5_1.append("-----------spEntity ");
        v5_1.append(v4_5);
        v5_1.append(" 范围中");
        com.yunke.util.LogUtils.a.c(v5_1.toString());
        StringBuilder v2_0 = v3.d(v0_6);
        String v4_3 = new StringBuilder();
        v4_3.append("TaskDataUtil:  autoTaskSave 当前SP:  ");
        v4_3.append(v2_0);
        com.yunke.util.j.c("wxz", v4_3.toString());
        if (android.text.TextUtils.isEmpty(v0_6)) {
            StringBuilder v0_3 = new java.util.ArrayList();
            v0_3.add(p8);
            com.yunke.common.utils.b0.s("key_auto_wework_send_friend", v3.d(v0_3));
            String v8_2 = v3.d(v0_3);
            StringBuilder v0_5 = new StringBuilder();
            v0_5.append("TaskDataUtil:  autoTaskSave 新增:  ");
            v0_5.append(v8_2);
            com.yunke.util.j.c("wxz", v0_5.toString());
            return;
        } else {
            StringBuilder v0_8 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.task.TaskDataUtils$autoTaskSave$listEntity$1().getType()));
            if (!v0_8.contains(p8)) {
                v0_8.add(p8);
                String v8_4 = v3.d(v0_8);
                StringBuilder v2_8 = new StringBuilder();
                v2_8.append("TaskDataUtil:  autoTaskSave 添加:  ");
                v2_8.append(v8_4);
                com.yunke.util.j.c("wxz", v2_8.toString());
                com.yunke.common.utils.b0.s("key_auto_wework_send_friend", v3.d(v0_8));
            }
            return;
        }
    }

    public final void d(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        if (!android.text.TextUtils.isEmpty(p4)) {
            retrofit2.Call v0_7 = new StringBuilder();
            v0_7.append("TaskDataUtil:  -----添加的key");
            v0_7.append(p4);
            com.yunke.util.j.c("wxz", v0_7.toString());
            com.yunke.helper.ui.task.TaskDataUtils$autoTaskSetting$1 v1_1 = new StringBuilder();
            v1_1.append("-----添加的key");
            v1_1.append(p4);
            com.yunke.util.LogUtils.a.c(v1_1.toString());
            com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p4)).enqueue(new com.yunke.helper.ui.task.TaskDataUtils$autoTaskSetting$1(p4));
            return;
        } else {
            com.yunke.util.j.c("wxz", "TaskDataUtil:  TextUtils.isEmpty(taskKey)");
            return;
        }
    }

    public final boolean e(com.yunke.common.net.entity.TaskEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        if ((!android.text.TextUtils.isEmpty(p7.getTaskStatus())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskStatus(), "3")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskStatus(), "6")))) {
            if (!android.text.TextUtils.isEmpty(p7.getDoStatus())) {
                boolean v0_6 = p7.getDoStatus();
                if (v0_6) {
                    int v4 = v0_6.hashCode();
                    if (v4 == 49) {
                        v0_6.equals("1");
                    } else {
                        if (v4 == 51) {
                            if (v0_6.equals("3")) {
                                if ((!android.text.TextUtils.isEmpty(p7.getTaskType())) && (kotlin.jvm.internal.Intrinsics.areEqual(p7.getTaskType(), "3"))) {
                                    return 0;
                                } else {
                                    return 1;
                                }
                            }
                        } else {
                            if (v4 == 1444) {
                                v0_6.equals("-1");
                                return 1;
                            }
                        }
                    }
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    public final void k(android.content.Context p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "taskKey");
        String v0_6 = com.yunke.login.l0.C().getUserId();
        try {
            com.yunke.repository.db.AppDB$Companion v1 = com.yunke.repository.db.AppDB.Companion;
            long v2_1 = v1.get(p7).getTaskQueueDao();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "userId");
            long v2_2 = v2_1.deleteTaskKey(v0_6, p8);
            String v3_2 = new StringBuilder();
            v3_2.append("删除本次执行的任务---key");
            v3_2.append(p8);
            v3_2.append("--删除结果");
            v3_2.append(v2_2);
            com.yunke.util.j.d(v3_2.toString());
        } catch (String v7_1) {
            String v7_2 = v7_1.getMessage();
            StringBuilder v8_2 = new StringBuilder();
            v8_2.append("删除任务异常: ");
            v8_2.append(v7_2);
            com.yunke.util.j.d(v8_2.toString());
            return;
        }
        if (v2_2 != 0) {
            return;
        } else {
            com.yunke.util.j.d("首次删除失败，尝试重新删除");
            Thread.sleep(100);
            String v0_2 = v1.get(p7).getTaskQueueDao().deleteTaskKey(v0_6, p8);
            String v4_5 = new StringBuilder();
            v4_5.append("重试删除结果: ");
            v4_5.append(v0_2);
            com.yunke.util.j.d(v4_5.toString());
            if (v0_2 != null) {
                return;
            } else {
                Thread.sleep(100);
                String v7_6 = v1.get(p7).getTaskQueueDao().deleteTaskKey(p8);
                StringBuilder v8_4 = new StringBuilder();
                v8_4.append("重试删除结果2: ");
                v8_4.append(v7_6);
                com.yunke.util.j.d(v8_4.toString());
                return;
            }
        }
    }

    public final Object l(java.util.ArrayList p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.task.TaskDataUtils$downResources$2(p4, 0), p5);
    }

    public final Object m(java.util.ArrayList p4, kotlin.coroutines.Continuation p5)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.task.TaskDataUtils$downResourcesWithResult$2(p4, 0), p5);
    }

    public final void p(android.app.Activity p34, com.yunke.common.net.entity.TaskEntity p35, java.util.ArrayList p36, boolean p37, com.yunke.repository.db.table.AppInstanceModel p38, boolean p39)
    {
        android.app.Activity v1_0 = p34;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "taskData");
        com.yunke.helper.task.TaskId.get().mTaskKey = p35.getTaskKey();
        int v3_16 = com.yunke.util.GsonUtils.a;
        v3_16.d(p35);
        v3_16.d(p36);
        String v4_18 = p35.getShowTaskType();
        p35.getTaskType();
        String v6_25 = p35.getTaskType();
        if (v6_25 == null) {
        } else {
            String v7_18 = v6_25.hashCode();
            if (v7_18 == 1575) {
                if (v6_25.equals("18")) {
                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$31(p35, 0), "打标签");
                }
            } else {
                if (v7_18 == 1576) {
                    if (v6_25.equals("19")) {
                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$32(p35, p38, 0), "检测死粉");
                        return;
                    }
                } else {
                    if (v7_18 == 1599) {
                        if (v6_25.equals("21")) {
                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$33(p35, p38, 0), "智能清粉");
                            return;
                        }
                    } else {
                        if (v7_18 == 1634) {
                            if (v6_25.equals("35")) {
                                com.yunke.helper.script.CoroutineScriptExecutor.a.o(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$43(p35, p38, 0), "(新)小红书运营");
                                return;
                            }
                        } else {
                            if (v7_18 == 1635) {
                                if (v6_25.equals("36")) {
                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$44(p35, 0), "打标签备注");
                                    return;
                                }
                            } else {
                                String v20_0 = v7_18;
                                String v23_0 = "";
                                int v25_0 = v4_18;
                                switch (v20_0) {
                                    case 49:
                                        if (v6_25.equals("1")) {
                                            String v4_15;
                                            com.yunke.common.utils.b0.s("key_task_data_cache", v3_16.d(p35));
                                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.G1(p35);
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getIsCondition(), "5")) {
                                                v4_15 = p35.getCondition();
                                            } else {
                                                v4_15 = "";
                                            }
                                            String v6_9 = new java.util.ArrayList();
                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(p35.getIsCondition(), "5")) && (!android.text.TextUtils.isEmpty(p35.getCondition()))) {
                                                android.app.Activity v1_46 = p35.getCondition();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_46, "taskData.condition");
                                                v6_9.addAll(this.w(v1_46));
                                            }
                                            android.app.Activity v1_49;
                                            if (!p35.isPhraserySource()) {
                                                v1_49 = v25_0;
                                            } else {
                                                v1_49 = v25_0;
                                                if ((v1_49 == 1) && (android.text.TextUtils.isEmpty(com.yunke.helper.task.m4.R1(p35)))) {
                                                    kotlin.Unit v0_73 = new StringBuilder();
                                                    v0_73.append("---发圈话术库拦截: showType=");
                                                    v0_73.append(v1_49);
                                                    v0_73.append(" 整合文案为空(仅文件/语音类型),终止执行");
                                                    com.yunke.util.j.c("wxz", v0_73.toString());
                                                    com.yunke.helper.util.f.a("该话术类型不支持发朋友圈");
                                                    com.yunke.helper.task.TaskId.get().mTaskKey = 0;
                                                    return;
                                                }
                                            }
                                            if (p35.isPhraserySource()) {
                                                String v7_5;
                                                int v3_33 = com.yunke.helper.task.m4.R1(p35);
                                                String v5_4 = com.yunke.helper.task.m4.Q1(p35);
                                                if (p36 == null) {
                                                    v7_5 = 0;
                                                } else {
                                                    v7_5 = Integer.valueOf(p36.size());
                                                }
                                                int v8_6 = new StringBuilder();
                                                v8_6.append("---发圈话术库执行参数: showType=");
                                                v8_6.append(v1_49);
                                                v8_6.append(" 文案=");
                                                v8_6.append(v3_33);
                                                v8_6.append(" 选图数=");
                                                v8_6.append(v5_4);
                                                v8_6.append(" labels=");
                                                v8_6.append(v4_15);
                                                v8_6.append(" downloadResources=");
                                                v8_6.append(v7_5);
                                                v8_6.append("条");
                                                com.yunke.util.j.c("wxz", v8_6.toString());
                                            }
                                            if (v1_49 == 1) {
                                                kotlin.Unit v0_61;
                                                String v7_7 = v6_9;
                                                int v26_0 = 0;
                                                if (p34 != null) {
                                                    v0_61 = p34;
                                                } else {
                                                    v0_61 = com.yunke.helper.UiApp.mContext;
                                                }
                                                int v3_40;
                                                android.app.Activity v1_51 = com.yunke.helper.task.m4.R1(p35);
                                                if (p35.getIsAutoTran() != 1) {
                                                    v3_40 = 0;
                                                } else {
                                                    v3_40 = 1;
                                                }
                                                String v5_5 = p35.getSearchType();
                                                if (p38 == null) {
                                                    v26_0 = 1;
                                                }
                                                com.yunke.helper.task.m4.Y1(v0_61, v1_51, 1, v3_40, v4_15, v5_5, v7_7, v26_0, p35);
                                                return;
                                            } else {
                                                if (v1_49 == 2) {
                                                    int v3_43;
                                                    String v7_9 = v6_9;
                                                    android.app.Activity v1_52 = com.yunke.helper.task.m4.R1(p35);
                                                    int v2_45 = com.yunke.helper.task.m4.Q1(p35);
                                                    if (p35.getIsAutoTran() != 1) {
                                                        v3_43 = 0;
                                                    } else {
                                                        v3_43 = 1;
                                                    }
                                                    int v8_8;
                                                    String v5_6 = p35.getSearchType();
                                                    String v6_11 = p35.getComments();
                                                    if (p38 != null) {
                                                        v8_8 = 0;
                                                    } else {
                                                        v8_8 = 1;
                                                    }
                                                    if ((com.yunke.helper.task.m4.d2(p34, v1_52, v2_45, v3_43, v4_15, v5_6, v6_11, v7_9, v8_8, p35, p39)) && (p35.isDefault())) {
                                                        com.yunke.util.LogUtils.a.c("---设置默认状态啊啊啊啊--sns");
                                                        this.H("sns");
                                                        return;
                                                    }
                                                } else {
                                                    if (v1_49 == 3) {
                                                        int v3_45;
                                                        String v7_10 = v6_9;
                                                        android.app.Activity v1_54 = com.yunke.helper.task.m4.R1(p35);
                                                        if (p35.getIsAutoTran() != 1) {
                                                            v3_45 = 0;
                                                        } else {
                                                            v3_45 = 1;
                                                        }
                                                        int v9_6;
                                                        String v6_12 = p35.getSearchType();
                                                        int v9_5 = v7_10;
                                                        String v7_11 = p35.getComments();
                                                        if (p38 != null) {
                                                            v9_6 = 0;
                                                        } else {
                                                            v9_6 = 1;
                                                        }
                                                        com.yunke.helper.task.m4.g2(p34, v1_54, "", "", v3_45, v4_15, v6_12, v7_11, v9_5, v9_6, p35, p39);
                                                        return;
                                                    } else {
                                                        if (v1_49 == 4) {
                                                            kotlin.Unit v0_70;
                                                            String v7_12 = v6_9;
                                                            if (p34 != null) {
                                                                v0_70 = p34;
                                                            } else {
                                                                v0_70 = com.yunke.helper.UiApp.mContext;
                                                            }
                                                            if ((p36 != null) && (!p36.isEmpty())) {
                                                                int v3_48 = 0;
                                                                v23_0 = ((com.yunke.common.net.entity.DownloadModel) p36.get(0)).getFilePath();
                                                            } else {
                                                                v3_48 = 0;
                                                            }
                                                            String v6_14;
                                                            android.app.Activity v1_60 = v23_0;
                                                            int v2_48 = p35.getLinkUrl();
                                                            int v26_3 = v3_48;
                                                            int v3_49 = p35.getTitle();
                                                            String v5_8 = v4_15;
                                                            String v4_17 = p35.getRemark();
                                                            if (p35.getIsAutoTran() != 1) {
                                                                v6_14 = v26_3;
                                                            } else {
                                                                v6_14 = 1;
                                                            }
                                                            com.yunke.helper.task.m4.X1(v0_70, v1_60, v2_48, v3_49, v4_17, 1, v6_14, v5_8, p35.getSearchType(), v7_12, p35);
                                                            return;
                                                        } else {
                                                            if (v1_49 == 8) {
                                                                kotlin.Unit v0_71;
                                                                if (p34 != null) {
                                                                    v0_71 = p34;
                                                                } else {
                                                                    v0_71 = com.yunke.helper.UiApp.mContext;
                                                                }
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_71, "activity ?: UiApp.mContext");
                                                                this.b(v0_71, p35);
                                                                return;
                                                            } else {
                                                                if (v1_49 == 9) {
                                                                    int v3_53;
                                                                    int v2_50;
                                                                    p35.getContent();
                                                                    android.app.Activity v1_63 = com.yunke.helper.task.m4.R1(p35);
                                                                    int v3_52 = com.yunke.helper.task.m4.Q1(p35);
                                                                    if (p35.getIsAutoTran() != 1) {
                                                                        v2_50 = v3_52;
                                                                        v3_53 = 0;
                                                                    } else {
                                                                        v2_50 = v3_52;
                                                                        v3_53 = 1;
                                                                    }
                                                                    int v8_11;
                                                                    String v5_11 = p35.getSearchType();
                                                                    String v7_14 = v6_9;
                                                                    String v6_15 = p35.getComments();
                                                                    if (p38 != null) {
                                                                        v8_11 = 0;
                                                                    } else {
                                                                        v8_11 = 1;
                                                                    }
                                                                    com.yunke.helper.task.m4.d2(p34, v1_63, v2_50, v3_53, v4_15, v5_11, v6_15, v7_14, v8_11, p35, p39);
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    case 50:
                                        if (v6_25.equals("2")) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("3", p35.getIsCondition())) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getIsCondition(), "4")) {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getIsCondition(), "6")) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "6")) {
                                                            if ((!p35.isMaterialSource()) || (kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1"))) {
                                                                if ((!p35.isPhraserySource()) || (kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1"))) {
                                                                    if ((!p35.isTaskMaterialSource()) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1")) || ((!android.text.TextUtils.isEmpty(p35.getSendType())) && (kotlin.jvm.internal.Intrinsics.areEqual(p35.getSendType(), "2"))))) {
                                                                        if ((android.text.TextUtils.isEmpty(p35.getSendType())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getSendType(), "2"))) {
                                                                            kotlin.Unit v0_135 = p35.getType();
                                                                            if (v0_135 == 1) {
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1")) {
                                                                                    kotlin.Unit v0_138 = v3_16.d(p35);
                                                                                    android.app.Activity v1_168 = new StringBuilder();
                                                                                    v1_168.append("sendMsgWework wework data=");
                                                                                    v1_168.append(v0_138);
                                                                                    com.yunke.util.j.a("xxxxxxxx", v1_168.toString());
                                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$11(p35, p38, 0), "企微发送好友消息");
                                                                                    return;
                                                                                } else {
                                                                                    if ((android.text.TextUtils.isEmpty(p35.getSendType())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getSendType(), "2"))) {
                                                                                        this.Z(p35, p38);
                                                                                        return;
                                                                                    } else {
                                                                                        com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$9(p35, p38, 0), "群发消息", com.yunke.helper.ui.task.TaskDataUtils$executeTask$10.a);
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                if (v0_135 == 2) {
                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1")) {
                                                                                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$14(p35, p38, 0), "企微发送好友消息");
                                                                                        return;
                                                                                    } else {
                                                                                        if ((android.text.TextUtils.isEmpty(p35.getSendType())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getSendType(), "2"))) {
                                                                                            this.Z(p35, p38);
                                                                                            return;
                                                                                        } else {
                                                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$12(p35, p38, 0), "群发消息", com.yunke.helper.ui.task.TaskDataUtils$executeTask$13.a);
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (v0_135 == 3) {
                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1")) {
                                                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$17(p35, p38, 0), "企微发送好友消息");
                                                                                            return;
                                                                                        } else {
                                                                                            if ((android.text.TextUtils.isEmpty(p35.getSendType())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getSendType(), "2"))) {
                                                                                                this.Z(p35, p38);
                                                                                                return;
                                                                                            } else {
                                                                                                com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$15(p35, p38, 0), "群发消息", com.yunke.helper.ui.task.TaskDataUtils$executeTask$16.a);
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        if (v0_135 == 4) {
                                                                                            if (!android.text.TextUtils.equals(p35.getTaskTypeQ(), "1")) {
                                                                                                if (android.text.TextUtils.equals(p35.getTaskTypeQ(), "2")) {
                                                                                                    if (p34 != null) {
                                                                                                        com.yunke.common.util.a.b(p34, "暂不支持此类型");
                                                                                                    }
                                                                                                    return;
                                                                                                }
                                                                                            } else {
                                                                                                int v15_1;
                                                                                                kotlin.Unit v0_22 = p35.getUrlContent();
                                                                                                int v2_4 = p35.getLinkUrl();
                                                                                                int v3_8 = new StringBuilder();
                                                                                                v3_8.append(v0_22);
                                                                                                v3_8.append(v2_4);
                                                                                                kotlin.Unit v0_23 = v3_8.toString();
                                                                                                int v2_5 = p35.getTaskKey();
                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "taskData.taskKey");
                                                                                                int v2_6 = this.r(v2_5);
                                                                                                if (!android.text.TextUtils.isEmpty(p35.getCondition())) {
                                                                                                    v15_1 = "1";
                                                                                                } else {
                                                                                                    v15_1 = "0";
                                                                                                }
                                                                                                com.yunke.helper.task.m4.Q3(p34, v0_23, v15_1, p35.getCondition(), this.x(v2_6), 0, 0, p35.getSearchType(), 1, 1);
                                                                                                return;
                                                                                            }
                                                                                        } else {
                                                                                            if (v0_135 == 9) {
                                                                                                int v2_12;
                                                                                                p35.getContent();
                                                                                                kotlin.Unit v0_25 = p35.getTaskKey();
                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_25, "taskData.taskKey");
                                                                                                kotlin.Unit v0_26 = this.r(v0_25);
                                                                                                if (!android.text.TextUtils.isEmpty(p35.getCondition())) {
                                                                                                    v2_12 = "1";
                                                                                                } else {
                                                                                                    v2_12 = "0";
                                                                                                }
                                                                                                com.yunke.helper.task.m4.Q3(p34, "", v2_12, p35.getCondition(), this.x(v0_26), 0, 0, p35.getSearchType(), 1, p35.getPosters().size());
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$7(p35, p38, 0), "群发消息", com.yunke.helper.ui.task.TaskDataUtils$executeTask$8.a);
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        kotlin.Unit v0_30 = p35.getCondition();
                                                                        if (v0_30 != null) {
                                                                            v23_0 = v0_30;
                                                                        }
                                                                        int v3_15;
                                                                        if (!android.text.TextUtils.isEmpty(p35.getCondition())) {
                                                                            v3_15 = "1";
                                                                        } else {
                                                                            v3_15 = "0";
                                                                        }
                                                                        int v12_0;
                                                                        kotlin.Unit v0_34 = p35.getMaterial().getMsgs();
                                                                        int v11_1 = p35.getSearchType();
                                                                        if (p38 != null) {
                                                                            v12_0 = 0;
                                                                        } else {
                                                                            v12_0 = 1;
                                                                        }
                                                                        com.yunke.helper.task.m4.w4(p34, v23_0, 0, v3_15, 5, "", "", 1, "", 0, v0_34, v11_1, v12_0, p39);
                                                                        return;
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$6(p35, p38, 0), "企微发送好友消息");
                                                                    return;
                                                                }
                                                            } else {
                                                                kotlin.Unit v0_37 = p35.getShowTaskType();
                                                                if ((v0_37 == 1) || ((v0_37 == 2) || (v0_37 == 3))) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$5(p35, p38, 0), "企微发送好友消息");
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            kotlin.Unit v0_39 = p35.getConditionContents();
                                                            if ((v0_39 != null) && (!v0_39.isEmpty())) {
                                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$4(p35, 0), "发送好友消息");
                                                                return;
                                                            } else {
                                                                com.yunke.helper.util.f.a("暂不支持的类型");
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        kotlin.Unit v0_43 = p35.getConditionContents();
                                                        if ((v0_43 != null) && (!v0_43.isEmpty())) {
                                                            if (com.yunke.helper.util.g.I()) {
                                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$3(p35, 0), "发送好友消息");
                                                                return;
                                                            } else {
                                                                com.yunke.helper.util.f.a("未安装微信");
                                                                return;
                                                            }
                                                        } else {
                                                            com.yunke.helper.util.f.a("数据为空");
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    if (!android.text.TextUtils.isEmpty(p35.getCondition())) {
                                                        kotlin.Unit v0_53 = ((com.yunke.common.net.entity.TaskMassFriendsEntity) v3_16.a(p35.getCondition(), com.yunke.common.net.entity.TaskMassFriendsEntity));
                                                        if ((v0_53 != null) && ((!android.text.TextUtils.isEmpty(v0_53.getPhone())) || ((!android.text.TextUtils.isEmpty(v0_53.getWechat())) || (!android.text.TextUtils.isEmpty(v0_53.getNickName()))))) {
                                                            int v2_30;
                                                            int v2_28 = p35.getType();
                                                            if (v2_28 == 2) {
                                                                v2_30 = p35.getPics().size();
                                                            } else {
                                                                if (v2_28 == 3) {
                                                                    v2_30 = 1;
                                                                } else {
                                                                    v2_30 = -1;
                                                                }
                                                            }
                                                            String v4_8 = new StringBuilder();
                                                            v4_8.append("------count");
                                                            v4_8.append(v2_30);
                                                            com.yunke.util.LogUtils.a.c(v4_8.toString());
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p35.getTaskTypeQ(), "1")) {
                                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$2(p35, v0_53, p38, 0), "搜索好友发消息");
                                                                return;
                                                            } else {
                                                                int v3_24 = com.yunke.helper.UiApp.mContext;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_24, "mContext");
                                                                com.yunke.util.FunctionalFrequencyUtil.a.A(v3_24, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
                                                                com.yunke.util.j.a("老脚本执行执行状态", "群发任务");
                                                                if (v0_53.isPreferContactsSearch()) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$1(p35, v0_53, p38, 0), "搜索好友发消息");
                                                                    return;
                                                                } else {
                                                                    android.app.Activity v1_33 = v0_53.getUserAdditionalField1();
                                                                    if (v1_33 == null) {
                                                                        v1_33 = "";
                                                                    }
                                                                    int v3_27 = p35.getContent();
                                                                    String v4_13 = new StringBuilder();
                                                                    v4_13.append(v1_33);
                                                                    v4_13.append(v3_27);
                                                                    android.app.Activity v1_34 = v4_13.toString();
                                                                    int v3_28 = v0_53.getPhone();
                                                                    if (v3_28 == 0) {
                                                                        v3_28 = "";
                                                                    }
                                                                    String v4_14 = v0_53.getWechat();
                                                                    if (v4_14 == null) {
                                                                        v4_14 = "";
                                                                    }
                                                                    int v8_4;
                                                                    String v5_3 = v0_53.getMessage();
                                                                    String v6_7 = v0_53.getRemark();
                                                                    String v7_4 = v0_53.isAddFriend();
                                                                    if (p38 != null) {
                                                                        v8_4 = 0;
                                                                    } else {
                                                                        v8_4 = 1;
                                                                    }
                                                                    com.yunke.helper.task.m4.S3(p34, v1_34, v2_30, v3_28, v4_14, v5_3, v6_7, v7_4, v8_4, p39);
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.helper.util.f.a("任务异常，至少存在一个客户信息");
                                                            return;
                                                        }
                                                    } else {
                                                        com.yunke.helper.util.f.a("任务异常，请核对信息");
                                                        return;
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.util.f.a("执行失败，请联系管理员");
                                                return;
                                            }
                                        }
                                    case 51:
                                        if (v6_25.equals("3")) {
                                            int v9_11;
                                            String v4_64 = com.yunke.util.LogUtils.a;
                                            v4_64.c("---批量加好友----");
                                            String v6_41 = new kotlin.jvm.internal.Ref$ObjectRef();
                                            v6_41.element = p35.getAddFriendInfo();
                                            String v7_24 = new kotlin.jvm.internal.Ref$BooleanRef();
                                            if (p38 != null) {
                                                v9_11 = 0;
                                            } else {
                                                v9_11 = 1;
                                            }
                                            int v11_8;
                                            v7_24.element = v9_11;
                                            int v9_14 = ((java.util.List) v6_41.element).size();
                                            int v10_18 = com.yunke.util.TaskAutoManager.a.k();
                                            if (p38 != null) {
                                                v11_8 = 0;
                                            } else {
                                                v11_8 = 1;
                                            }
                                            int v12_5 = new StringBuilder();
                                            v12_5.append("AutoTaskQueueService---批量加好友----2222---addFriendInfo--");
                                            v12_5.append(v9_14);
                                            v12_5.append("---");
                                            v12_5.append(v10_18);
                                            v12_5.append("----");
                                            v12_5.append(v11_8);
                                            com.yunke.util.j.a("批量加好友", v12_5.toString());
                                            ((java.util.List) v6_41.element).size();
                                            int v9_20 = v6_41.element;
                                            if ((v9_20 != 0) && (((java.util.List) v9_20).size() > 0)) {
                                                int v10_20 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_20, "mContext");
                                                com.yunke.util.FunctionalFrequencyUtil.a.A(v10_20, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
                                                if (!android.text.TextUtils.equals(p35.getTaskTypeQ(), "1")) {
                                                    android.app.Activity v1_143 = v6_41;
                                                    if (!android.text.TextUtils.equals(p35.getTaskTypeQ(), "2")) {
                                                        if (android.text.TextUtils.equals(p35.getTaskTypeQ(), "6")) {
                                                            v4_64.c("---whatsApp加好友--");
                                                            if (com.yunke.helper.util.g.G("com.whatsapp")) {
                                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$21(p35, 0), "添加客户");
                                                                return;
                                                            } else {
                                                                com.yunke.util.j.d("---当前没有安装whatsApp--不去执行");
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        kotlin.Unit v0_96 = v3_16.d(p35);
                                                        int v2_148 = new StringBuilder();
                                                        v2_148.append("----批量加好友----企业微信---");
                                                        v2_148.append(v0_96);
                                                        com.yunke.util.j.d(v2_148.toString());
                                                        kotlin.Unit v0_99 = new android.util.ArrayMap();
                                                        if ((((com.yunke.common.net.entity.AddFriendItemEntity) ((java.util.List) v1_143.element).get(0)).getLabel() != null) && (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.AddFriendItemEntity) ((java.util.List) v1_143.element).get(0)).getLabel()))) {
                                                            int v2_164 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(((com.yunke.common.net.entity.AddFriendItemEntity) ((java.util.List) v1_143.element).get(0)).getLabel(), new com.yunke.helper.ui.task.TaskDataUtils$executeTask$list$1().getType())).iterator();
                                                            while (v2_164.hasNext()) {
                                                                int v3_125 = ((com.yunke.common.net.entity.WeWorkLabelEntity) v2_164.next());
                                                                if ((v3_125.getOne() != null) && ((!android.text.TextUtils.isEmpty(v3_125.getOne())) && ((v3_125.getTwo() != null) && (!android.text.TextUtils.isEmpty(v3_125.getTwo()))))) {
                                                                    String v4_76 = v3_125.getOne();
                                                                    int v10_22 = v3_125.getTwo();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_22, "entity.two");
                                                                    v0_99.put(v4_76, kotlin.text.StringsKt.split$default(v10_22, new String[] {",", ","}), 0, 0, 6, 0));
                                                                }
                                                            }
                                                        }
                                                        android.app.Activity v1_147 = p35.coverPhone;
                                                        if (v1_147 == null) {
                                                            v1_147 = "";
                                                        }
                                                        c3.a.i(((java.util.List) v1_143.element), v1_147);
                                                        if (p38 == null) {
                                                            kotlin.Unit v0_104;
                                                            if (p34 != null) {
                                                                v0_104 = p34;
                                                            } else {
                                                                v0_104 = com.yunke.helper.UiApp.mContext;
                                                            }
                                                            com.yunke.helper.util.g.T(v0_104);
                                                        }
                                                        int v2_165 = p35.coverPhone;
                                                        if (v2_165 == 0) {
                                                            v2_165 = "";
                                                        }
                                                        com.yunke.helper.script.Script.a.O(com.yunke.helper.ui.task.TaskDataUtils$executeTask$20.a, "正在执行加客户任务", v2_165);
                                                        return;
                                                    }
                                                } else {
                                                    if ((p34 == null) || ((!com.yunke.common.utils.b0.b("key_task_add_friend_interval_setting", 1)) || (p37))) {
                                                        String v4_77;
                                                        android.app.Activity v1_152 = v6_41;
                                                        String v6_42 = v7_24;
                                                        com.yunke.util.j.a("---批量加好友----2222", "43434343");
                                                        int v2_170 = ((java.util.List) v1_152.element).size();
                                                        int v3_130 = p35.getWechatIndex();
                                                        String v5_22 = new StringBuilder();
                                                        v5_22.append("---批量加好友----2222---addFriendInfo--");
                                                        v5_22.append(v2_170);
                                                        v5_22.append("---index---");
                                                        v5_22.append(v3_130);
                                                        v4_64.c(v5_22.toString());
                                                        if (p34 == null) {
                                                            v4_77 = 0;
                                                        } else {
                                                            v4_77 = com.yunke.common.utils.b0.e("key_task_add_friend_interval", 0);
                                                        }
                                                        p35.setIntervalTime(v4_77);
                                                        android.app.Activity v1_153 = v1_152.element;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_153, "addFriendInfo");
                                                        this.V(p34, ((java.util.List) v1_153), p35, p37, p35.getSearchType(), v6_42.element, p39, p35.getWechatIndex());
                                                        return;
                                                    } else {
                                                        v4_64.c("---批量加好友----1111");
                                                        int v3_133 = Boolean.FALSE;
                                                        new com.lxj.xpopup.XPopup$Builder(p34).M(v3_133).N(v3_133).H(0).r(new com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog(p34).a0(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$19(p35, p34, v6_41, p37, v7_24, p39))).P();
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    case 52:
                                        String v13_9 = 1;
                                        if (v6_25.equals("4")) {
                                            com.yunke.helper.task.data.n.u(0);
                                            if (p35.getType() != 8) {
                                                if (p35.getType() != 9) {
                                                    if (!p35.isPhraserySource()) {
                                                        if ((!p35.isMaterialSource()) && (!p35.isTaskMaterialSource())) {
                                                            int v2_117 = p35.getMaterials();
                                                            if ((v2_117 != 0) && (!v2_117.isEmpty())) {
                                                                String v6_28 = com.yunke.helper.task.data.z.a(p35.getMaterials());
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_28, "materialMap");
                                                                if (!v6_28.isEmpty()) {
                                                                    com.yunke.helper.task.data.n.u(v6_28.size());
                                                                }
                                                                new com.yunke.material.ui.a(p34, com.yunke.material.ui.a$a.b, p35.getTaskKey(), p35.getCondition(), v6_28, p35.getSearchType());
                                                                return;
                                                            } else {
                                                                int v12_2;
                                                                String v4_41;
                                                                android.app.Activity v1_123;
                                                                android.app.Activity v1_122 = p35.getType();
                                                                if (v1_122 == 2) {
                                                                    v4_41 = 3;
                                                                    v1_123 = "图片";
                                                                    v12_2 = v1_123;
                                                                } else {
                                                                    v4_41 = 3;
                                                                    if (v1_122 == 3) {
                                                                        v1_123 = "视频";
                                                                    } else {
                                                                        v12_2 = "";
                                                                    }
                                                                }
                                                                android.app.Activity v1_126;
                                                                android.app.Activity v1_124 = p35.getType();
                                                                if (v1_124 == 2) {
                                                                    v1_126 = p35.getPics().size();
                                                                } else {
                                                                    if (v1_124 == v4_41) {
                                                                        v1_126 = 1;
                                                                    } else {
                                                                        v1_126 = 0;
                                                                    }
                                                                }
                                                                int v2_127;
                                                                if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType() != p35.getType()) {
                                                                    v2_127 = p35.getRemark();
                                                                } else {
                                                                    v2_127 = p35.getUrlContent();
                                                                }
                                                                String v4_45;
                                                                String v4_42 = p35.getType();
                                                                String v6_31 = new StringBuilder();
                                                                v6_31.append("taskData.typ--");
                                                                v6_31.append(v4_42);
                                                                v6_31.append("--taskData.content--");
                                                                v6_31.append(v2_127);
                                                                com.yunke.util.LogUtils.a.c(v6_31.toString());
                                                                int v3_89 = p35.getCondition();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_89, "taskData.condition");
                                                                if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v3_89).toString())) {
                                                                    int v3_94 = p35.getCondition();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_94, "taskData.condition");
                                                                    v4_45 = kotlin.text.StringsKt.split$default(v3_94, new String[] {",", ","}), 0, 0, 6, 0);
                                                                } else {
                                                                    v4_45 = 0;
                                                                }
                                                                String v7_20;
                                                                if (!android.text.TextUtils.isEmpty(p35.getCondition())) {
                                                                    v7_20 = "";
                                                                } else {
                                                                    v7_20 = "0";
                                                                }
                                                                int v9_9;
                                                                if (p35.getType() == 1) {
                                                                    v9_9 = 0;
                                                                } else {
                                                                    v9_9 = 1;
                                                                }
                                                                int v18_0;
                                                                int v14_2 = p35.getSearchType();
                                                                if (p38 != null) {
                                                                    v18_0 = 0;
                                                                } else {
                                                                    v18_0 = 1;
                                                                }
                                                                com.yunke.helper.task.m4.X3(p34, 0, 0, v4_45, v2_127, "", v7_20, 0, v9_9, 0, 0, v12_2, v1_126, v14_2, 0, 0, 0, v18_0, p39);
                                                                return;
                                                            }
                                                        } else {
                                                            android.app.Activity v1_128 = p35.getMaterial();
                                                            if (v1_128 != null) {
                                                                android.app.Activity v1_129 = v1_128.getMsgs();
                                                                if ((v1_129 != null) && ((v1_129.isEmpty() ^ v13_9) == 1)) {
                                                                    android.app.Activity v1_134 = p35.getMaterial().getMsgs();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_134, "taskData.material.msgs");
                                                                    com.yunke.helper.task.data.n.u(this.v(v1_134));
                                                                }
                                                            }
                                                            android.app.Activity v1_138 = p35.getMaterial().getMsgs();
                                                            int v3_100 = p35.getCondition();
                                                            String v4_46 = p35.getSearchType();
                                                            if (p38 != null) {
                                                                v13_9 = 0;
                                                            }
                                                            com.yunke.helper.task.m4.x4(p34, v1_138, v3_100, v4_46, v13_9);
                                                            return;
                                                        }
                                                    } else {
                                                        int v2_131 = p35.getPhrasery();
                                                        if (v2_131 != 0) {
                                                            int v2_132 = v2_131.getMsgs();
                                                            if ((v2_132 != 0) && ((v2_132.isEmpty() ^ v13_9) == 1)) {
                                                                int v2_136 = p35.getPhrasery().getMsgs();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_136, "taskData.phrasery.msgs");
                                                                com.yunke.helper.task.data.n.u(this.v(v2_136));
                                                            }
                                                        }
                                                        int v2_139 = p35.getPhrasery().getMsgs();
                                                        int v3_103 = p35.getCondition();
                                                        String v4_47 = p35.getSearchType();
                                                        if (p38 != null) {
                                                            v13_9 = 0;
                                                        }
                                                        com.yunke.helper.task.m4.x4(p34, v2_139, v3_103, v4_47, v13_9);
                                                        return;
                                                    }
                                                } else {
                                                    int v2_141 = new java.util.ArrayList();
                                                    int v3_105 = p35.getPosters().iterator();
                                                    while (v3_105.hasNext()) {
                                                        String v4_61 = ((com.yunke.common.net.entity.TaskPostersEntity) v3_105.next());
                                                        if (v4_61.getId() != null) {
                                                            v2_141.add(v4_61.getId());
                                                        }
                                                    }
                                                    int v3_106 = p35.getPosters();
                                                    if ((v3_106 != 0) && ((v3_106.isEmpty() ^ v13_9) == 1)) {
                                                        com.yunke.helper.task.data.n.u(p35.getPosters().size());
                                                    }
                                                    int v3_112 = new java.util.ArrayList();
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.task.data.w.b, p35.getTaskKey())) {
                                                        String v4_51 = com.yunke.helper.task.data.w.c;
                                                        if ((v4_51 != null) && (!v4_51.isEmpty())) {
                                                            String v4_53 = com.yunke.helper.task.data.w.c;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_53, "lastTaskSendList");
                                                            v3_112.addAll(v4_53);
                                                        }
                                                    }
                                                    String v4_59;
                                                    String v4_54 = p35.getCondition();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_54, "taskData.condition");
                                                    if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(v4_54).toString())) {
                                                        String v4_58 = p35.getCondition();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_58, "taskData.condition");
                                                        v4_59 = kotlin.text.StringsKt.split$default(v4_58, new String[] {",", ","}), 0, 0, 6, 0);
                                                    } else {
                                                        v4_59 = 0;
                                                    }
                                                    int v18_1;
                                                    String v6_36 = p35.getPosters().size();
                                                    int v14_3 = p35.getSearchType();
                                                    if (p38 != null) {
                                                        v18_1 = 0;
                                                    } else {
                                                        v18_1 = 1;
                                                    }
                                                    com.yunke.helper.task.m4.X3(p34, 0, 0, v4_59, "", "", "0", 0, 1, 0, 0, "图片", v6_36, v14_3, 1, v2_141, v3_112, v18_1, p39);
                                                    return;
                                                }
                                            } else {
                                                if (p34 == null) {
                                                    v1_0 = com.yunke.helper.UiApp.mContext;
                                                }
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "activity ?: UiApp.mContext");
                                                this.b(v1_0, p35);
                                                return;
                                            }
                                        }
                                    case 53:
                                        if (v6_25.equals("5")) {
                                            android.app.Activity v1_61 = new com.yunke.helper.script.entity.WeworkSendGroupEntity();
                                            int v2_49 = p35.getTaskKey();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_49, "taskData.taskKey");
                                            v1_61.setTaskKey(v2_49);
                                            if (!p35.isPhraserySource()) {
                                                if (!p35.isMaterialSource()) {
                                                    int v2_72;
                                                    int v2_56 = p35.getType();
                                                    if ((v2_56 == 1) || ((v2_56 == 2) || (v2_56 == 3))) {
                                                        v2_72 = p35.getContent();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_72, "taskData.content");
                                                    } else {
                                                        if (v2_56 == 4) {
                                                            v2_72 = p35.getUrlContent();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_72, "taskData.urlContent");
                                                        } else {
                                                            v2_72 = p35.getContent();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_72, "taskData.content");
                                                        }
                                                    }
                                                    String v4_28;
                                                    v1_61.setMessage(v2_72);
                                                    v1_61.setMaterialType(p35.getType());
                                                    int v2_89 = p35.getType();
                                                    if (v2_89 == 2) {
                                                        v4_28 = p35.getPics().size();
                                                    } else {
                                                        if (v2_89 == 3) {
                                                            v4_28 = 1;
                                                        } else {
                                                            v4_28 = 0;
                                                        }
                                                    }
                                                    v1_61.setMaterialCount(v4_28);
                                                } else {
                                                    String v4_33;
                                                    String v4_31 = p35.getMaterial().getMsgs();
                                                    if ((v4_31 != null) && (!v4_31.isEmpty())) {
                                                        v4_33 = 0;
                                                    } else {
                                                        v4_33 = 1;
                                                    }
                                                    String v5_15 = new StringBuilder();
                                                    v5_15.append("---taskData.material.msgs--");
                                                    v5_15.append(v4_33);
                                                    com.yunke.util.LogUtils.a.c(v5_15.toString());
                                                    int v2_93 = p35.getMaterial().getMsgs();
                                                    if ((v2_93 != 0) && (!v2_93.isEmpty())) {
                                                        v1_61.setMsgs(p35.getMaterial().getMsgs());
                                                    } else {
                                                        int v2_98 = p35.getMaterial().getDesc();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_98, "taskData.material.desc");
                                                        v1_61.setMessage(v2_98);
                                                    }
                                                    v1_61.setMaterialType(6);
                                                }
                                            } else {
                                                v1_61.setMsgs(p35.getPhrasery().getMsgs());
                                                v1_61.setMaterialType(7);
                                            }
                                            int v2_103 = p35.getCondition();
                                            if ((v2_103 != 0) && (v2_103.length() != 0)) {
                                                int v10_10 = p35.getCondition();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_10, "taskData.condition");
                                                v1_61.setGroups(new java.util.ArrayList(kotlin.text.StringsKt.split$default(v10_10, new String[] {",", ","}), 0, 0, 6, 0)));
                                                v1_61.setSearchType(p35.getSearchType());
                                            }
                                            int v3_80 = v3_16.d(v1_61);
                                            String v4_38 = new StringBuilder();
                                            v4_38.append("---wwModel--");
                                            v4_38.append(v3_80);
                                            com.yunke.util.LogUtils.a.c(v4_38.toString());
                                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$22(v1_61, 0), "发送企微群组");
                                            return;
                                        }
                                    case 54:
                                        if (v6_25.equals("6")) {
                                            if (p34 != null) {
                                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$23$1(p35, 0), "标签同步");
                                            }
                                            return;
                                        }
                                    case 55:
                                        if (v6_25.equals("7")) {
                                            if (p34 != null) {
                                                java.util.Objects.toString(p35.getEditRemarks());
                                                com.yunke.helper.task.m4.Z3(p34, p35.getEditRemarks());
                                            }
                                            return;
                                        }
                                    case 56:
                                        if (v6_25.equals("8")) {
                                            if (p34 != null) {
                                                com.yunke.helper.task.m4.P3(p34, p35.getLabelTasks());
                                            }
                                            return;
                                        }
                                    case 57:
                                        if (v6_25.equals("9")) {
                                            if (p34 != null) {
                                                com.yunke.helper.task.m4.N4(p34, p35.getPullGroups());
                                            }
                                            return;
                                        }
                                    default:
                                        switch (v20_0) {
                                            case 1567:
                                                if (v6_25.equals("10")) {
                                                    if (p34 != null) {
                                                        int v3_58 = p35.getTaskKey();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_58, "taskData.taskKey");
                                                        com.yunke.helper.ui.task.TaskDataUtils.a.u(p34, 100, v3_58);
                                                    }
                                                    return;
                                                }
                                            case 1568:
                                                if (v6_25.equals("11")) {
                                                    if ((p35.getAssWxNews() == null) || (p35.getAssWxNews().size() <= 0)) {
                                                        com.yunke.helper.util.f.a("暂无数据！");
                                                        return;
                                                    } else {
                                                        com.yunke.helper.task.m4.O3(p34, p35.getAssWxNews());
                                                        return;
                                                    }
                                                }
                                            case 1569:
                                                if (v6_25.equals("12")) {
                                                    p35.getWorkStartTime();
                                                    p35.getWorkEndTime();
                                                    com.yunke.util.j.c("wxz", "TaskDataUtil： startstartstartstartstart");
                                                    com.yunke.helper.util.f.a("该功能暂未开放！");
                                                    return;
                                                }
                                            case 1570:
                                                if (v6_25.equals("13")) {
                                                    com.yunke.helper.task.m4.i5(p34);
                                                    return;
                                                }
                                            case 1571:
                                                if (v6_25.equals("14")) {
                                                    com.yunke.helper.task.m4.g5(p34);
                                                    return;
                                                }
                                            case 1572:
                                                if (v6_25.equals("15")) {
                                                    int v3_57;
                                                    com.yunke.helper.task.TaskId.get().mTaskKey = p35.getTaskKey();
                                                    int v2_53 = com.blankj.utilcode.util.k0.v(p35);
                                                    String v4_19 = com.yunke.helper.task.m4.R1(p35);
                                                    if (p35.getShowTaskType() != 2) {
                                                        v3_57 = 1;
                                                    } else {
                                                        v3_57 = com.yunke.helper.task.m4.Q1(p35);
                                                    }
                                                    String v6_17 = p35.getIsCondition();
                                                    if (v6_17 == null) {
                                                    } else {
                                                        switch (v6_17.hashCode()) {
                                                            case 49:
                                                                if (v6_17.equals("1")) {
                                                                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_SEND");
                                                                    com.yunke.helper.script.Script.a.M(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$28(v2_53, v3_57, v4_19, p38), "笔记发布");
                                                                    return;
                                                                }
                                                            case 50:
                                                                if (v6_17.equals("2")) {
                                                                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_SEND");
                                                                    com.yunke.helper.script.Script.a.A(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$29(v2_53, v3_57, v4_19, p38, p35), "发短视频");
                                                                    return;
                                                                }
                                                            case 51:
                                                                if (v6_17.equals("3")) {
                                                                    com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT");
                                                                    com.yunke.helper.script.Script.a.A(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$30(v2_53, v3_57, v4_19, p38, p35), "发送视频号");
                                                                    return;
                                                                }
                                                            case 52:
                                                                v6_17.equals("4");
                                                                return;
                                                            default:
                                                        }
                                                    }
                                                }
                                                break;
                                            default:
                                                switch (v20_0) {
                                                    case 1603:
                                                        if (v6_25.equals("25")) {
                                                            if (p35.getGroups() != null) {
                                                                android.app.Activity v1_97 = p35.getGroups();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_97, "taskData.groups");
                                                                if ((!v1_97.isEmpty()) && (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.GroupSettingEntity) p35.getGroups().get(0)).getCreateMode(), "3"))) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$34(p35, p38, 0), "新建群聊");
                                                                    return;
                                                                }
                                                            }
                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$35(p35, p38, 0), "新建群聊");
                                                            return;
                                                        }
                                                    case 1604:
                                                        if (v6_25.equals("26")) {
                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$36(p35, p38, 0), "群设置");
                                                            return;
                                                        }
                                                    case 1605:
                                                        if (v6_25.equals("27")) {
                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$37(p35, p38, 0), "群成员管理");
                                                            return;
                                                        }
                                                    case 1606:
                                                        if (v6_25.equals("28")) {
                                                            com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$38(p35, p38, 0), "群信息变更");
                                                            return;
                                                        }
                                                    default:
                                                        switch (v20_0) {
                                                            case 1660:
                                                                if (v6_25.equals("40")) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$39(p35, p38, 0), "微信新建群聊");
                                                                    return;
                                                                }
                                                            case 1661:
                                                                if (v6_25.equals("41")) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$40(p35, p38, 0), "微信群设置");
                                                                    return;
                                                                }
                                                            case 1662:
                                                                if (v6_25.equals("42")) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$41(p35, p38, 0), "微信群成员管理");
                                                                    return;
                                                                }
                                                            case 1663:
                                                                if (v6_25.equals("43")) {
                                                                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.task.TaskDataUtils$executeTask$42(p35, p38, 0), "微信群信息变更");
                                                                    return;
                                                                }
                                                            default:
                                                        }
                                                }
                                        }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final String s()
    {
        String v0_5 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_5 == null) {
            v0_5 = "";
        }
        if (v0_5.length() <= 0) {
            return "";
        } else {
            String v0_1 = new com.google.gson.Gson().fromJson(v0_5, new com.yunke.helper.ui.task.TaskDataUtils$getConfig$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, type)");
            String v0_4 = ((String) ((java.util.HashMap) v0_1).get("config"));
            if (v0_4 != null) {
                return v0_4;
            } else {
                return "";
            }
        }
    }

    public final java.util.List w(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "jsonString");
        java.util.List v3_2 = new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.ui.task.TaskDataUtils$getNickNames$1().getType());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "gson.fromJson(jsonString…t<WechatUser>>() {}.type)");
        return ((java.util.List) v3_2);
    }

    public final java.util.ArrayList y(com.yunke.common.net.entity.TaskEntity p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "taskData");
        String v3_160 = com.yunke.util.GsonUtils.a.d(p22);
        com.yunke.common.net.entity.DownloadModel v4_114 = new StringBuilder();
        v4_114.append("--getTaskResources--000--");
        v4_114.append(v3_160);
        com.yunke.util.LogUtils.a.c(v4_114.toString());
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (p22.getType() != 8) {
            if (p22.getType() != 9) {
                String v3_89 = p22.getTaskType();
                if (v3_89 != null) {
                    com.yunke.common.net.entity.DownloadModel v4_57 = v3_89.hashCode();
                    if (v4_57 == 1569) {
                        if (v3_89.equals("12")) {
                            com.yunke.util.j.c("wxz", "狼王自动执行任务来了： 获取下载内容");
                            String v3_117 = p22.getWorkStartTime();
                            com.yunke.common.net.entity.DownloadModel v4_67 = "";
                            if (v3_117 == null) {
                                v3_117 = "";
                            }
                            String v5_39 = p22.getWorkEndTime();
                            if (v5_39 != null) {
                                v4_67 = v5_39;
                            }
                            if (this.i(v3_117, v4_67)) {
                                if ((p22.getMaterials() == null) || (p22.getMaterials().size() <= 0)) {
                                    if (p22.getType() != 2) {
                                        if (p22.getType() == 3) {
                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getUrlContent(), "video"));
                                        }
                                    } else {
                                        if ((p22.getPics() != null) && (p22.getPics().size() > 0)) {
                                            java.util.Iterator v1_65 = p22.getPics().iterator();
                                            while (v1_65.hasNext()) {
                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_65.next()), "image"));
                                            }
                                        }
                                    }
                                } else {
                                    java.util.Iterator v1_1 = p22.getMaterials().iterator();
                                    while (v1_1.hasNext()) {
                                        String v3_41 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v1_1.next());
                                        if (v3_41.getType() != 2) {
                                            if (v3_41.getType() == 3) {
                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_41.getContent(), "video"));
                                            }
                                        } else {
                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_41.getContent(), "image"));
                                        }
                                    }
                                }
                                java.util.Iterator v1_2 = v2_1.size();
                                String v3_21 = new StringBuilder();
                                v3_21.append("downloadResuorces： ");
                                v3_21.append(v1_2);
                                com.yunke.util.j.c("wxz", v3_21.toString());
                            }
                        }
                    } else {
                        if (v4_57 == 1572) {
                            if (v3_89.equals("15")) {
                                if (!p22.isMaterialSource()) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p22.getIsCondition(), "1")) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(p22.getIsCondition(), "2")) {
                                            String v3_67 = com.blankj.utilcode.util.n0.w(p22.getCondition(), "cover");
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_67, "url");
                                            if (v3_67.length() > 0) {
                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_67, "image"));
                                            }
                                        }
                                        v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getUrlContent(), "video"));
                                        return v2_1;
                                    } else {
                                        if (p22.getType() != 2) {
                                            if (p22.getType() == 3) {
                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getUrlContent(), "video"));
                                                return v2_1;
                                            }
                                        } else {
                                            if ((p22.getPics() != null) && (p22.getPics().size() > 0)) {
                                                java.util.Iterator v1_25 = p22.getPics().iterator();
                                                while (v1_25.hasNext()) {
                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_25.next()), "image"));
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    String v3_82 = p22.getMaterial().getType();
                                    java.util.Iterator v1_28 = p22.getMaterial().getMsgs().iterator();
                                    while (v1_28.hasNext()) {
                                        com.yunke.common.net.entity.DownloadModel v4_50 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_28.next());
                                        if ((v4_50.getPics() != null) && (v4_50.getPics().size() > 0)) {
                                            String v7_13;
                                            if (v3_82 == 3) {
                                                v7_13 = "video";
                                            } else {
                                                if (v3_82 == 4) {
                                                    v7_13 = "thumbnails";
                                                } else {
                                                    v7_13 = "image";
                                                }
                                            }
                                            com.yunke.common.net.entity.DownloadModel v4_52 = v4_50.getPics().iterator();
                                            while (v4_52.hasNext()) {
                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v4_52.next()), v7_13));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (v4_57 == 1574) {
                                if ((v3_89.equals("17")) && (!p22.isAiMaterial())) {
                                    java.util.Iterator v1_31 = p22.getMaterial().getMsgs().iterator();
                                    while (v1_31.hasNext()) {
                                        String v3_88 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_31.next());
                                        com.yunke.common.net.entity.DownloadModel v4_55 = v3_88.getType();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_55, "child.type");
                                        com.yunke.common.net.entity.DownloadModel v4_56 = this.t(v4_55);
                                        if ((!android.text.TextUtils.isEmpty(v4_56)) && ((v3_88.getPics() != null) && (v3_88.getPics().size() > 0))) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_56, com.yunke.helper.ui.task.DownSuffixTypesEnum.d.b())) {
                                                String v3_91 = v3_88.getPics().iterator();
                                                while (v3_91.hasNext()) {
                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_91.next()), v4_56));
                                                }
                                            } else {
                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_88.getContent(), v4_56, v3_88.getDesc()));
                                            }
                                        }
                                    }
                                }
                            } else {
                                switch (v4_57) {
                                    case 49:
                                        if (v3_89.equals("1")) {
                                            if (!p22.isMaterialSource()) {
                                                if (!p22.isPhraserySource()) {
                                                    String v3_22 = p22.getType();
                                                    if (v3_22 == 2) {
                                                        if ((p22.getPics() != null) && (p22.getPics().size() > 0)) {
                                                            java.util.Iterator v1_7 = p22.getPics().iterator();
                                                            while (v1_7.hasNext()) {
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_7.next()), "image"));
                                                            }
                                                        }
                                                    } else {
                                                        if (v3_22 == 3) {
                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getVideoUrl(), "video"));
                                                            return v2_1;
                                                        } else {
                                                            if ((v3_22 == 4) && (!android.text.TextUtils.isEmpty(p22.getImagePath()))) {
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getImagePath(), "thumbnails"));
                                                                return v2_1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    java.util.Iterator v1_13 = p22.getPhrasery().getMsgs().iterator();
                                                    while (v1_13.hasNext()) {
                                                        String v5_4;
                                                        String v3_39 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_13.next());
                                                        com.yunke.common.net.entity.DownloadModel v4_14 = v3_39.getType();
                                                        String v5_3 = v3_39.getPics();
                                                        if (v5_3 == null) {
                                                            v5_4 = 0;
                                                        } else {
                                                            v5_4 = Integer.valueOf(v5_3.size());
                                                        }
                                                        com.yunke.common.net.entity.DownloadModel v6_1 = new StringBuilder();
                                                        v6_1.append("---发圈话术库下载扫描: msgType=");
                                                        v6_1.append(v4_14);
                                                        v6_1.append(" pics数=");
                                                        v6_1.append(v5_4);
                                                        com.yunke.util.j.c("wxz", v6_1.toString());
                                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_39.getType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_39.getType(), "3"))) {
                                                            com.yunke.common.net.entity.DownloadModel v4_21 = v3_39.getType();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_21, "child.type");
                                                            com.yunke.common.net.entity.DownloadModel v4_22 = this.t(v4_21);
                                                            if ((!android.text.TextUtils.isEmpty(v4_22)) && ((v3_39.getPics() != null) && (v3_39.getPics().size() > 0))) {
                                                                String v3_43 = v3_39.getPics().iterator();
                                                                while (v3_43.hasNext()) {
                                                                    String v5_13 = ((String) v3_43.next());
                                                                    com.yunke.common.net.entity.DownloadModel v6_3 = new StringBuilder();
                                                                    v6_3.append("---发圈话术库入队: type=");
                                                                    v6_3.append(v4_22);
                                                                    v6_3.append(" url=");
                                                                    v6_3.append(v5_13);
                                                                    com.yunke.util.j.c("wxz", v6_3.toString());
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(v5_13, v4_22));
                                                                }
                                                            }
                                                        }
                                                    }
                                                    java.util.Iterator v1_14 = v2_1.size();
                                                    String v3_37 = new StringBuilder();
                                                    v3_37.append("---发圈话术库下载队列出队总数=");
                                                    v3_37.append(v1_14);
                                                    com.yunke.util.j.c("wxz", v3_37.toString());
                                                    return v2_1;
                                                }
                                            } else {
                                                String v3_45 = p22.getMaterial().getType();
                                                java.util.Iterator v1_18 = p22.getMaterial().getMsgs().iterator();
                                                while (v1_18.hasNext()) {
                                                    com.yunke.common.net.entity.DownloadModel v4_27 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_18.next());
                                                    String v5_16 = this.t(String.valueOf(v3_45));
                                                    if ((v4_27.getPics() != null) && ((v4_27.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v5_16)))) {
                                                        com.yunke.common.net.entity.DownloadModel v4_29 = v4_27.getPics().iterator();
                                                        while (v4_29.hasNext()) {
                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v4_29.next()), v5_16));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    case 50:
                                        if (v3_89.equals("2")) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("3", p22.getIsCondition())) {
                                                if (!p22.isMaterialSource()) {
                                                    if (!p22.isTaskMaterialSource()) {
                                                        if (!p22.isPhraserySource()) {
                                                            String v3_189 = p22.getType();
                                                            if (v3_189 == 2) {
                                                                if ((!android.text.TextUtils.isEmpty(p22.getPicUrlContent())) && ((p22.getPics() != null) && (p22.getPics().size() > 0))) {
                                                                    java.util.Iterator v1_59 = p22.getPics().iterator();
                                                                    while (v1_59.hasNext()) {
                                                                        v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_59.next()), "image"));
                                                                    }
                                                                }
                                                            } else {
                                                                if (v3_189 == 3) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getVideoUrl(), "video"));
                                                                    return v2_1;
                                                                }
                                                            }
                                                        } else {
                                                            java.util.Iterator v1_63 = p22.getPhrasery().getMsgs().iterator();
                                                            while (v1_63.hasNext()) {
                                                                String v3_203 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_63.next());
                                                                com.yunke.common.net.entity.DownloadModel v4_112 = v3_203.getType();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_112, "typeStr");
                                                                com.yunke.common.net.entity.DownloadModel v4_113 = this.t(v4_112);
                                                                if ((v3_203.getPics() != null) && ((v3_203.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v4_113)))) {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_113, com.yunke.helper.ui.task.DownSuffixTypesEnum.d.b())) {
                                                                        String v3_205 = v3_203.getPics().iterator();
                                                                        while (v3_205.hasNext()) {
                                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_205.next()), v4_113));
                                                                        }
                                                                    } else {
                                                                        v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_203.getContent(), v4_113, v3_203.getDesc()));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        java.util.Iterator v1_68 = p22.getMaterial().getMsgs().iterator();
                                                        while (v1_68.hasNext()) {
                                                            String v3_210 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_68.next());
                                                            com.yunke.common.net.entity.DownloadModel v4_115 = v3_210.getType();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_115, "child.type");
                                                            com.yunke.common.net.entity.DownloadModel v4_116 = this.t(v4_115);
                                                            if ((v3_210.getPics() != null) && ((v3_210.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v4_116)))) {
                                                                String v3_213 = v3_210.getPics().iterator();
                                                                while (v3_213.hasNext()) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_213.next()), v4_116));
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    String v3_216 = p22.getMaterial().getType();
                                                    java.util.Iterator v1_71 = p22.getMaterial().getMsgs().iterator();
                                                    while (v1_71.hasNext()) {
                                                        com.yunke.common.net.entity.DownloadModel v4_121 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_71.next());
                                                        String v5_83 = this.t(String.valueOf(v3_216));
                                                        if ((v4_121.getPics() != null) && ((v4_121.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v5_83)))) {
                                                            com.yunke.common.net.entity.DownloadModel v4_123 = v4_121.getPics().iterator();
                                                            while (v4_123.hasNext()) {
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v4_123.next()), v5_83));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                java.util.Iterator v1_73 = p22.getBulkFriends();
                                                if ((v1_73 != null) && (v1_73.size() > 0)) {
                                                    if (((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getMsgType() != 5) {
                                                        if ((((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getUrls() != null) && (((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getUrls().size() > 0)) {
                                                            String v3_7 = ((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getUrls().iterator();
                                                            while (v3_7.hasNext()) {
                                                                String v7_3;
                                                                if (((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getMsgType() != 2) {
                                                                    v7_3 = "video";
                                                                } else {
                                                                    v7_3 = "image";
                                                                }
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_7.next()), v7_3));
                                                            }
                                                        }
                                                    } else {
                                                        if (!android.text.TextUtils.isEmpty(((CharSequence) ((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getUrls().get(0)))) {
                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) ((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getUrls().get(0)), "file", ((com.yunke.common.net.entity.BulkFriendsEntity) v1_73.get(0)).getLabel()));
                                                            return v2_1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    case 51:
                                        if ((v3_89.equals("3")) && (kotlin.jvm.internal.Intrinsics.areEqual(p22.getTaskTypeQ(), "6"))) {
                                            String v3_169 = p22.getAddFriendInfo();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_169, "taskData.addFriendInfo");
                                            if ((!v3_169.isEmpty()) && (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.AddFriendItemEntity) p22.getAddFriendInfo().get(0)).getMessageType(), "1"))) {
                                                java.util.Iterator v1_57 = ((com.yunke.common.net.entity.AddFriendItemEntity) p22.getAddFriendInfo().get(0));
                                                String v15_1 = v1_57.getMessage();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "addFriendItemEntity.message");
                                                String v3_181 = kotlin.text.StringsKt.split$default(v15_1, new String[] {","}), 0, 0, 6, 0).iterator();
                                                while (v3_181.hasNext()) {
                                                    String v7_32;
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_57.getMessageType(), "2")) {
                                                        v7_32 = "video";
                                                    } else {
                                                        v7_32 = "image";
                                                    }
                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_181.next()), v7_32));
                                                }
                                            }
                                        }
                                        break;
                                    case 52:
                                        if (v3_89.equals("4")) {
                                            if ((p22.getMaterials() == null) || (p22.getMaterials().size() <= 0)) {
                                                if (!p22.isPhraserySource()) {
                                                    if (!p22.isMaterialSource()) {
                                                        if (!p22.isTaskMaterialSource()) {
                                                            String v3_125 = p22.getType();
                                                            if (v3_125 == 2) {
                                                                if ((!android.text.TextUtils.isEmpty(p22.getPicUrlContent())) && ((p22.getPics() != null) && (p22.getPics().size() > 0))) {
                                                                    java.util.Iterator v1_42 = p22.getPics().iterator();
                                                                    while (v1_42.hasNext()) {
                                                                        v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_42.next()), "image"));
                                                                    }
                                                                }
                                                            } else {
                                                                if (v3_125 == 3) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getVideoUrl(), "video"));
                                                                    return v2_1;
                                                                }
                                                            }
                                                        } else {
                                                            java.util.Iterator v1_46 = p22.getMaterial().getMsgs().iterator();
                                                            while (v1_46.hasNext()) {
                                                                String v3_140 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_46.next());
                                                                com.yunke.common.net.entity.DownloadModel v4_75 = v3_140.getType();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_75, "child.type");
                                                                com.yunke.common.net.entity.DownloadModel v4_76 = this.t(v4_75);
                                                                if ((v3_140.getPics() != null) && ((v3_140.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v4_76)))) {
                                                                    String v3_143 = v3_140.getPics().iterator();
                                                                    while (v3_143.hasNext()) {
                                                                        v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_143.next()), v4_76));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        String v3_145 = p22.getMaterial().getMsgs();
                                                        java.util.Iterator v1_48 = p22.getMaterial().getType();
                                                        String v3_146 = v3_145.iterator();
                                                        while (v3_146.hasNext()) {
                                                            com.yunke.common.net.entity.DownloadModel v4_79 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_146.next());
                                                            String v5_48 = this.t(String.valueOf(v1_48));
                                                            if ((v4_79.getPics() != null) && ((v4_79.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v5_48)))) {
                                                                com.yunke.common.net.entity.DownloadModel v4_81 = v4_79.getPics().iterator();
                                                                while (v4_81.hasNext()) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v4_81.next()), v5_48));
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    java.util.Iterator v1_51 = p22.getPhrasery().getMsgs().iterator();
                                                    while (v1_51.hasNext()) {
                                                        String v3_151 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_51.next());
                                                        com.yunke.common.net.entity.DownloadModel v4_82 = v3_151.getType();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_82, "typeStr");
                                                        com.yunke.common.net.entity.DownloadModel v4_83 = this.t(v4_82);
                                                        if ((v3_151.getPics() != null) && ((v3_151.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v4_83)))) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_83, com.yunke.helper.ui.task.DownSuffixTypesEnum.d.b())) {
                                                                String v3_154 = v3_151.getPics().iterator();
                                                                while (v3_154.hasNext()) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_154.next()), v4_83));
                                                                }
                                                            } else {
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_151.getContent(), v4_83, v3_151.getDesc()));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                java.util.Iterator v1_53 = p22.getMaterials().iterator();
                                                while (v1_53.hasNext()) {
                                                    String v3_158 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v1_53.next());
                                                    if (v3_158.getType() != 2) {
                                                        if (v3_158.getType() != 3) {
                                                            if (v3_158.getType() != 4) {
                                                                if ((v3_158.getType() == 5) && (!android.text.TextUtils.isEmpty(v3_158.getContent()))) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_158.getContent(), "file", v3_158.getRemark()));
                                                                }
                                                            } else {
                                                                if (!android.text.TextUtils.isEmpty(v3_158.getImagePath())) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_158.getImagePath(), "thumbnails"));
                                                                }
                                                            }
                                                        } else {
                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_158.getContent(), "video"));
                                                        }
                                                    } else {
                                                        v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_158.getContent(), "image"));
                                                    }
                                                }
                                            }
                                        }
                                    case 53:
                                        if (v3_89.equals("5")) {
                                            if (!p22.isMaterialSource()) {
                                                if (!p22.isPhraserySource()) {
                                                    String v3_96 = p22.getType();
                                                    if (v3_96 == 2) {
                                                        if ((!android.text.TextUtils.isEmpty(p22.getPicUrlContent())) && ((p22.getPics() != null) && (p22.getPics().size() > 0))) {
                                                            java.util.Iterator v1_33 = p22.getPics().iterator();
                                                            while (v1_33.hasNext()) {
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_33.next()), "image"));
                                                            }
                                                        }
                                                    } else {
                                                        if (v3_96 == 3) {
                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getVideoUrl(), "video"));
                                                            return v2_1;
                                                        }
                                                    }
                                                } else {
                                                    java.util.Iterator v1_37 = p22.getPhrasery().getMsgs().iterator();
                                                    while (v1_37.hasNext()) {
                                                        String v3_109 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_37.next());
                                                        String v5_30 = v3_109.getType();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_30, "typeStr");
                                                        com.yunke.common.net.entity.DownloadModel v6_18 = this.t(v5_30);
                                                        if ((v3_109.getPics() != null) && ((v3_109.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v6_18)))) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_30, "5")) {
                                                                String v3_112 = v3_109.getPics().iterator();
                                                                while (v3_112.hasNext()) {
                                                                    v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_112.next()), v6_18));
                                                                }
                                                            } else {
                                                                v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v3_109.getPics().get(0)), v6_18, v3_109.getDesc()));
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                String v3_116 = p22.getMaterial().getType();
                                                java.util.Iterator v1_40 = p22.getMaterial().getMsgs().iterator();
                                                while (v1_40.hasNext()) {
                                                    com.yunke.common.net.entity.DownloadModel v4_66 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_40.next());
                                                    String v5_38 = this.t(String.valueOf(v3_116));
                                                    if ((v4_66.getPics() != null) && ((v4_66.getPics().size() > 0) && (!android.text.TextUtils.isEmpty(v5_38)))) {
                                                        com.yunke.common.net.entity.DownloadModel v4_69 = v4_66.getPics().iterator();
                                                        while (v4_69.hasNext()) {
                                                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v4_69.next()), v5_38));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    default:
                                }
                            }
                        }
                    }
                }
            } else {
                if ((p22.getPosters() != null) && (p22.getPosters().size() > 0)) {
                    java.util.Iterator v1_20 = p22.getPosters().iterator();
                    while (v1_20.hasNext()) {
                        String v3_52 = ((com.yunke.common.net.entity.TaskPostersEntity) v1_20.next());
                        if (v3_52.getAliossUrl() != null) {
                            v3_52.toString();
                            v2_1.add(new com.yunke.common.net.entity.DownloadModel(v3_52.getAliossUrl(), "image"));
                        }
                    }
                }
            }
        } else {
            if (!android.text.TextUtils.isEmpty(p22.getImagePath())) {
                v2_1.add(new com.yunke.common.net.entity.DownloadModel(p22.getImagePath(), "thumbnails"));
                return v2_1;
            }
        }
        return v2_1;
    }

    public final void z(android.content.Context p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskKey");
        com.yunke.util.j.d("当前任务结束了----执行队列---getTaskStart----");
        this.k(p6, p7);
        String v7_1 = com.yunke.login.l0.C().getUserId();
        com.yunke.helper.task.wework.WeWorkTaskDataHelper v0_3 = com.yunke.repository.db.AppDB.Companion.get(p6).getTaskQueueDao();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "userId");
        String v7_2 = v0_3.queryTaskAll(v7_1);
        if ((v7_2 != null) && (!v7_2.isEmpty())) {
            com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_toast");
            String v7_4 = ((com.yunke.repository.db.table.TaskQueueModel) kotlin.collections.CollectionsKt.first(v7_2));
            com.yunke.util.j.d(com.yunke.util.GsonUtils.a.d(v7_4));
            com.yunke.helper.task.wework.WeWorkTaskDataHelper v0_9 = v7_4.getTaskType();
            String v1_2 = v0_9.hashCode();
            if (v1_2 == 1570) {
                if (v0_9.equals("13")) {
                    com.yunke.helper.task.TaskId.get().mTaskKey = v7_4.getTaskKey();
                    if (!com.yunke.helper.task.m4.i5(com.blankj.utilcode.util.a.x(p6))) {
                        com.yunke.util.j.d("--执行失败---");
                        return;
                    } else {
                        com.yunke.util.j.d("--执行成功---");
                        return;
                    }
                }
            } else {
                if (v1_2 == 1571) {
                    if (v0_9.equals("14")) {
                        com.yunke.helper.task.TaskId.get().mTaskKey = v7_4.getTaskKey();
                        if (!com.yunke.helper.task.m4.g5(com.blankj.utilcode.util.a.x(p6))) {
                            com.yunke.util.j.d("--执行失败---");
                            return;
                        } else {
                            com.yunke.util.j.d("--执行成功---");
                            return;
                        }
                    }
                } else {
                    if ((v1_2 == 437715764) && (v0_9.equals("wxz_wechat_message"))) {
                        com.yunke.helper.task.wework.WeWorkTaskDataHelper.a.g(p6, v7_4.getUserId());
                        return;
                    }
                }
            }
            return;
        } else {
            com.yunke.util.j.d("当前没有任务了，不用关了");
            return;
        }
    }
}
