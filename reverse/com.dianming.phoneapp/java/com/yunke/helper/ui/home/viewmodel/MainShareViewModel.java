package com.yunke.helper.ui.home.viewmodel;
public final class MainShareViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final com.yunke.helper.ui.home.viewmodel.MainShareViewModel$Companion D;
    public static final int E;
    private int A;
    private int B;
    private final androidx.lifecycle.MutableLiveData C;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final java.util.List c;
    private final java.util.List d;
    private final java.util.List e;
    private final kotlin.Lazy f;
    private final kotlin.Lazy g;
    private final kotlin.Lazy h;
    private final kotlin.Lazy i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;
    private final kotlin.Lazy l;
    private final androidx.lifecycle.MutableLiveData m;
    private final androidx.lifecycle.MutableLiveData n;
    private final androidx.lifecycle.MutableLiveData o;
    private final androidx.lifecycle.MutableLiveData p;
    private final androidx.lifecycle.MutableLiveData q;
    private final androidx.lifecycle.MutableLiveData r;
    private final androidx.lifecycle.MutableLiveData s;
    private final androidx.lifecycle.MutableLiveData t;
    private final androidx.lifecycle.MutableLiveData u;
    private int v;
    private int w;
    private int x;
    private final androidx.lifecycle.MutableLiveData y;
    private int z;

    static MainShareViewModel()
    {
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel.D = new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$Companion(0);
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel.E = 8;
        return;
    }

    public MainShareViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"YkHappyDay", "XZMB_RPA"}));
        this.d = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"Z_yixin123", "Hu_yunke123"}));
        this.e = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"yunkewes", "tankesh9449"}));
        this.f = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$userIdentity$2.a);
        this.g = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$enterpriseIdentity$2.a);
        this.h = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$userType$2.a);
        this.i = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$companyCode$2.a);
        this.j = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$workPhone$2.a);
        this.k = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$notReadMsg$2.a);
        this.l = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainShareViewModel$vipInfoState$2.a);
        this.m = new androidx.lifecycle.MutableLiveData();
        this.n = new androidx.lifecycle.MutableLiveData();
        this.o = new androidx.lifecycle.MutableLiveData();
        this.p = new androidx.lifecycle.MutableLiveData();
        this.q = new androidx.lifecycle.MutableLiveData();
        this.r = new androidx.lifecycle.MutableLiveData();
        this.s = new androidx.lifecycle.MutableLiveData();
        this.t = new androidx.lifecycle.MutableLiveData();
        this.u = new androidx.lifecycle.MutableLiveData();
        this.v = 1;
        this.w = 10;
        this.c0();
        this.y = new androidx.lifecycle.MutableLiveData();
        this.z = 1;
        this.A = 10;
        this.C = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void H(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p0, boolean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.G(p1, p2);
        return;
    }

    private final String V()
    {
        String v0_2 = com.yunke.common.utils.b0.h("key_wechat_friend_key_yxz", "");
        com.yunke.util.j.a("yxzGetFriendKey1", v0_2);
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_3 = this.d;
            v0_2 = ((String) v0_3.get(kotlin.random.Random.Default.nextInt(v0_3.size())));
            com.yunke.common.utils.b0.s("key_wechat_friend_key_yxz", v0_2);
            com.yunke.util.j.a("yxzGetFriendKey2", v0_2);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendKye");
        return v0_2;
    }

    private final boolean Z(com.yunke.helper.enums.HomeIntelligentAssistantFunctionType p3, boolean p4, java.util.List p5)
    {
        if ((p4) && ((p5 != null) && (!p5.isEmpty()))) {
            java.util.Iterator v3_8 = com.yunke.helper.ui.home.viewmodel.MainShareViewModel$WhenMappings.a[p3.ordinal()];
            if (v3_8 == 2) {
                if ((p5 == null) || (!p5.isEmpty())) {
                    java.util.Iterator v3_2 = p5.iterator();
                    while (v3_2.hasNext()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v3_2.next()).getTaskType(), "102")) {
                            return 1;
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                if (v3_8 == 3) {
                    if ((p5 == null) || (!p5.isEmpty())) {
                        java.util.Iterator v3_4 = p5.iterator();
                        while (v3_4.hasNext()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v3_4.next()).getTaskType(), "103")) {
                                return 1;
                            }
                        }
                        return 0;
                    } else {
                        return 0;
                    }
                } else {
                    if (v3_8 == 5) {
                        if ((p5 == null) || (!p5.isEmpty())) {
                            java.util.Iterator v3_6 = p5.iterator();
                            while (v3_6.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.GetEnterpriseHostingListModel) v3_6.next()).getTaskType(), "101")) {
                                    return 1;
                                }
                            }
                            return 0;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    public static final synthetic java.util.List a(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p0, java.util.List p1)
    {
        return p0.k(p1);
    }

    private final boolean b(long p3)
    {
        if ((System.currentTimeMillis() - p3) <= 900000) {
            return 0;
        } else {
            return 1;
        }
    }

    private final java.util.List d0()
    {
        com.yunke.repository.model.TaskTypeDetail v9_3 = Integer.valueOf(2);
        com.yunke.repository.model.DailyWorkSummaryModel v1_11 = new com.yunke.repository.model.MsgChannelDetail("微信", 10, v9_3);
        new com.yunke.repository.model.MsgChannelDetail("抖音", 10, v9_3);
        new com.yunke.repository.model.MsgChannelDetail("快手", 10, v9_3);
        new com.yunke.repository.model.MsgChannelDetail("企业微信", 10, v9_3);
        new com.yunke.repository.model.MsgChannelDetail("小红书", 10, 0, 4, 0);
        com.yunke.repository.model.DailyWorkSummaryModel v16_4 = new com.yunke.repository.model.MsgChannelDetail("Whatsapp", 10, 0, 4, 0);
        new com.yunke.repository.model.MsgChannelDetail("tiktok", 10, 0, 4, 0);
        com.yunke.repository.model.TaskTypeDetail v6 = v16_4;
        com.yunke.repository.model.TaskTypeDetail v4_5 = kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.MsgChannelDetail[] {v1_11, new com.yunke.repository.model.MsgChannelDetail("微信视频号", 10, 0, 4, 0)}));
        String v15_5 = new com.yunke.repository.model.TaskTypeDetail("发朋友圈任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("微信群好友任务", 1);
        com.yunke.repository.model.TaskTypeDetail v3_6 = new com.yunke.repository.model.TaskTypeDetail("微信加好友任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("抖音发布任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("抖音拓客任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("小红书拓客任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("小红书发布任务", 1);
        String v17 = v3_6;
        java.util.List v0_2 = new com.yunke.repository.model.DailyWorkSummaryModel("2025-06-24 00:00:00", 10, 100, v4_5, 10, kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.TaskTypeDetail[] {v15_5, new com.yunke.repository.model.TaskTypeDetail("发视频号任务", 1)})));
        com.yunke.repository.model.DailyWorkSummaryModel v1_2 = new com.yunke.repository.model.MsgChannelDetail("微信", 10, v9_3);
        new com.yunke.repository.model.MsgChannelDetail("抖音", 10, v9_3);
        com.yunke.repository.model.TaskTypeDetail v4_1 = new com.yunke.repository.model.MsgChannelDetail("快手", 10, v9_3);
        new com.yunke.repository.model.MsgChannelDetail("企业微信", 10, v9_3);
        String v17_1 = new com.yunke.repository.model.MsgChannelDetail("小红书", 10, 0, 4, 0);
        new com.yunke.repository.model.MsgChannelDetail("Whatsapp", 10, 0, 4, 0);
        com.yunke.repository.model.MsgChannelDetail v36 = v4_1;
        com.yunke.repository.model.MsgChannelDetail v38 = v17_1;
        com.yunke.repository.model.MsgChannelDetail v40 = new com.yunke.repository.model.MsgChannelDetail("tiktok", 10, 0, 4, 0);
        java.util.List v20_5 = kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.MsgChannelDetail[] {v1_2, new com.yunke.repository.model.MsgChannelDetail("微信视频号", 10, 0, 4, 0)}));
        com.yunke.repository.model.DailyWorkSummaryModel v1_5 = new com.yunke.repository.model.TaskTypeDetail("发朋友圈任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("微信群好友任务", 1);
        com.yunke.repository.model.TaskTypeDetail v3_4 = new com.yunke.repository.model.TaskTypeDetail("微信加好友任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("抖音发布任务", 1);
        com.yunke.repository.model.TaskTypeDetail v5_3 = new com.yunke.repository.model.TaskTypeDetail("抖音拓客任务", 1);
        new com.yunke.repository.model.TaskTypeDetail("小红书拓客任务", 1);
        com.yunke.repository.model.TaskTypeDetail v23 = v3_4;
        com.yunke.repository.model.TaskTypeDetail v25 = v5_3;
        com.yunke.repository.model.TaskTypeDetail v27 = new com.yunke.repository.model.TaskTypeDetail("小红书发布任务", 1);
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.DailyWorkSummaryModel[] {v0_2, new com.yunke.repository.model.DailyWorkSummaryModel("2025-06-25 00:00:00", 10, 100, v20_5, 10, kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.TaskTypeDetail[] {v1_5, new com.yunke.repository.model.TaskTypeDetail("发视频号任务", 1)})))}));
    }

    private final String e()
    {
        String v0_2 = com.yunke.common.utils.b0.h("key_wechat_friend_key_gjx", "");
        com.yunke.util.j.a("gjxGetFriendKey1", v0_2);
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_3 = this.e;
            v0_2 = ((String) v0_3.get(kotlin.random.Random.Default.nextInt(v0_3.size())));
            com.yunke.common.utils.b0.s("key_wechat_friend_key_gjx", v0_2);
            com.yunke.util.j.a("gjxGetFriendKey2", v0_2);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendKye");
        return v0_2;
    }

    private final java.util.List k(java.util.List p7)
    {
        if ((p7 != null) && (!p7.isEmpty())) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            int v1 = p7.size();
            int v2 = 0;
            while (v2 < v1) {
                java.util.List v3_1 = ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p7.get(v2));
                if ((!kotlin.jvm.internal.Intrinsics.areEqual("task_qw_send_customer", v3_1.getType())) && (!kotlin.jvm.internal.Intrinsics.areEqual("task_qw_send_customer_group", v3_1.getType()))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual("profile_analysis", v3_1.getType())) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual("moments_interaction", v3_1.getType())) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("auto_greet", v3_1.getType())) {
                                v0_2.add(v3_1);
                            } else {
                                v0_2.addAll(this.z(v3_1));
                            }
                        } else {
                            v0_2.addAll(this.z(v3_1));
                        }
                    } else {
                        v0_2.addAll(this.z(v3_1));
                    }
                }
                v2++;
            }
            return v0_2;
        } else {
            return p7;
        }
    }

    public static synthetic void n(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p0, boolean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.m(p1, p2);
        return;
    }

    private final String s()
    {
        String v0_2 = com.yunke.common.utils.b0.h("key_wechat_friend_key2", "");
        com.yunke.util.j.a("getFriendKey1", v0_2);
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_3 = this.c;
            v0_2 = ((String) v0_3.get(kotlin.random.Random.Default.nextInt(v0_3.size())));
            com.yunke.common.utils.b0.s("key_wechat_friend_key2", v0_2);
            com.yunke.util.j.a("getFriendKey2", v0_2);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendKye");
        return v0_2;
    }

    public static synthetic void v(com.yunke.helper.ui.home.viewmodel.MainShareViewModel p0, boolean p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        p0.u(p1, p2);
        return;
    }

    private final java.util.List z(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p30)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!kotlin.jvm.internal.Intrinsics.areEqual("profile_analysis", p30.getType())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("moments_interaction", p30.getType())) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual("auto_greet", p30.getType())) && (!android.text.TextUtils.isEmpty(p30.getContent()))) {
                    int v1_32 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) new com.google.gson.Gson().fromJson(p30.getContent(), com.yunke.common.net.entity.FriendVerificationTemplateModel));
                    if (v1_32 != 0) {
                        int v5_9 = new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                        v5_9.setDuration(p30.getDuration());
                        v5_9.setType(p30.getType());
                        v5_9.setCreateTime(p30.getCreateTime());
                        v5_9.setAIWeChatFriendVerificationLocalityEntity(v1_32);
                        v5_9.setThirdUserId(p30.getThirdUserId());
                        v5_9.setThirdUserName(p30.getThirdUserName());
                        v0_1.add(v5_9);
                    }
                }
            } else {
                com.yunke.util.j.a("AI_MOMENT_INTERACTION_STR===", String.valueOf(com.yunke.util.GsonUtils.a.d(p30)));
                if (!android.text.TextUtils.isEmpty(p30.getContent())) {
                    int v1_50 = ((java.util.List) new com.google.gson.Gson().fromJson(p30.getContent(), new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getItemHistoryList$getJsonList$2().getType()));
                    if ((v1_50 != 0) && (!v1_50.isEmpty())) {
                        p30.getSnsList().addAll(v1_50);
                        if (!p30.getSnsList().isEmpty()) {
                            int v1_4 = p30.getSnsList().size();
                            int v5_3 = p30.getSnsList().size();
                            int v6_0 = 0;
                            while (v6_0 < v5_3) {
                                Class v8_2;
                                String v7_2 = ((com.yunke.common.net.entity.SnsInteractionHistoryEntity) p30.getSnsList().get(v6_0));
                                if ((v6_0 != (v1_4 - 1)) || (!p30.isMore())) {
                                    v8_2 = 0;
                                } else {
                                    v8_2 = 1;
                                }
                                long v10_5;
                                long v9_1 = new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                v9_1.setType(p30.getType());
                                v9_1.setFriendNumber(p30.getNum());
                                v9_1.setNum(p30.getNum());
                                v9_1.setCreateTime(p30.getCreateTime());
                                if (v6_0 != 0) {
                                    v10_5 = 0;
                                } else {
                                    v10_5 = 1;
                                }
                                v9_1.setShowFirst(v10_5);
                                v9_1.setShowEnd(v8_2);
                                v9_1.getSnsList().add(v7_2);
                                v9_1.setDuration(p30.getDuration());
                                v9_1.setThirdUserId(p30.getThirdUserId());
                                v9_1.setThirdUserName(p30.getThirdUserName());
                                v0_1.add(v9_1);
                                if (v8_2 != null) {
                                    break;
                                }
                                v6_0++;
                            }
                        }
                    } else {
                        String v7_6 = new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                        v7_6.setType(p30.getType());
                        v7_6.setFriendNumber(p30.getNum());
                        v7_6.setNum(p30.getNum());
                        v7_6.setCreateTime(p30.getCreateTime());
                        v7_6.setShowFirst(1);
                        v7_6.setShowEnd(0);
                        v7_6.setDuration(p30.getDuration());
                        v7_6.setThirdUserId(p30.getThirdUserId());
                        v7_6.setThirdUserName(p30.getThirdUserName());
                        v0_1.add(v7_6);
                        return v0_1;
                    }
                }
            }
        } else {
            if (!android.text.TextUtils.isEmpty(p30.getContent())) {
                int v1_21 = ((java.util.List) new com.google.gson.Gson().fromJson(p30.getContent(), new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getItemHistoryList$getJsonList$1().getType()));
                if ((v1_21 != 0) && (!v1_21.isEmpty())) {
                    p30.getCustomerList().addAll(v1_21);
                    if (!p30.getCustomerList().isEmpty()) {
                        int v1_26 = p30.getCustomerList().size();
                        int v4_6 = p30.getCustomerList().size();
                        int v5_7 = 0;
                        while (v5_7 < v4_6) {
                            String v7_9;
                            int v6_3 = ((com.yunke.common.net.entity.CustomerProfileInfoEntity) p30.getCustomerList().get(v5_7));
                            if ((v5_7 != (v1_26 - 1)) || (!p30.isMore())) {
                                v7_9 = 0;
                            } else {
                                v7_9 = 1;
                            }
                            long v9_7;
                            Class v8_5 = new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                            v8_5.setType(p30.getType());
                            v8_5.setTarget(p30.getTarget());
                            v8_5.setCreateTime(p30.getCreateTime());
                            if (v5_7 != 0) {
                                v9_7 = 0;
                            } else {
                                v9_7 = 1;
                            }
                            v8_5.setShowFirst(v9_7);
                            v8_5.setShowEnd(v7_9);
                            v8_5.getCustomerList().add(v6_3);
                            v8_5.setDuration(p30.getDuration());
                            v8_5.setThirdUserId(p30.getThirdUserId());
                            v8_5.setThirdUserName(p30.getThirdUserName());
                            v0_1.add(v8_5);
                            if (v7_9 != null) {
                                break;
                            }
                            v5_7++;
                        }
                    }
                } else {
                    int v6_7 = new com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                    v6_7.setType(p30.getType());
                    v6_7.setCreateTime(p30.getCreateTime());
                    v6_7.setNum(p30.getNum());
                    v6_7.setTarget(p30.getTarget());
                    v6_7.setShowFirst(1);
                    v6_7.setShowEnd(0);
                    v6_7.setDuration(p30.getDuration());
                    v6_7.setThirdUserId(p30.getThirdUserId());
                    v6_7.setThirdUserName(p30.getThirdUserName());
                    v0_1.add(v6_7);
                    return v0_1;
                }
            }
        }
        return v0_1;
    }

    public final int A()
    {
        return this.B;
    }

    public final int B()
    {
        return this.x;
    }

    public final androidx.lifecycle.MutableLiveData C()
    {
        return ((androidx.lifecycle.MutableLiveData) this.k.getValue());
    }

    public final int D()
    {
        return this.z;
    }

    public final int E()
    {
        return this.A;
    }

    public final androidx.lifecycle.MutableLiveData F()
    {
        return this.C;
    }

    public final void G(boolean p1, int p2)
    {
        if (p1 == null) {
            this.z = (this.z + 1);
        } else {
            this.z = 1;
        }
        this.C.setValue(this.d0());
        return;
    }

    public final androidx.lifecycle.MutableLiveData I()
    {
        return this.p;
    }

    public final java.util.ArrayList J()
    {
        String v3_1;
        String v4_0;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.AddFriendItemEntity v1_1 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_1.setMessage("");
        String v3_2 = com.yunke.util.PackageUtils.a;
        if (!v3_2.a()) {
            if (!v3_2.b()) {
                v3_1 = this.s();
                v4_0 = "微小助客服";
            } else {
                v3_1 = this.V();
                v4_0 = "云小助客服";
            }
        } else {
            v3_1 = this.e();
            v4_0 = "工具箱客服";
        }
        v1_1.setRemark(v4_0);
        com.yunke.common.utils.b0.s("key_wechat_id_config_file_name", "");
        v1_1.setFriendKey(v3_1);
        v0_1.add(v1_1);
        return v0_1;
    }

    public final androidx.lifecycle.MutableLiveData K()
    {
        return this.o;
    }

    public final void L()
    {
        com.yunke.common.net.d.with().Q(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getTaskStatusInfo$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData M()
    {
        return this.m;
    }

    public final androidx.lifecycle.MutableLiveData N()
    {
        return ((androidx.lifecycle.MutableLiveData) this.f.getValue());
    }

    public final androidx.lifecycle.MutableLiveData O()
    {
        return ((androidx.lifecycle.MutableLiveData) this.h.getValue());
    }

    public final androidx.lifecycle.MutableLiveData P()
    {
        return ((androidx.lifecycle.MutableLiveData) this.l.getValue());
    }

    public final androidx.lifecycle.MutableLiveData Q()
    {
        return this.s;
    }

    public final androidx.lifecycle.MutableLiveData R()
    {
        return ((androidx.lifecycle.MutableLiveData) this.j.getValue());
    }

    public final androidx.lifecycle.MutableLiveData S()
    {
        return this.r;
    }

    public final androidx.lifecycle.MutableLiveData T()
    {
        return this.q;
    }

    public final void U()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().getValue(), Boolean.FALSE)) {
            String v1_0 = "";
            androidx.lifecycle.MutableLiveData v0_1 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
            if (!android.text.TextUtils.isEmpty(v0_1)) {
                androidx.lifecycle.MutableLiveData v0_3 = ((java.util.HashMap) new com.google.gson.Gson().fromJson(v0_1, new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getWxzVipConfig$type$1().getType()));
                com.yunke.util.LogUtils v2_4 = com.yunke.util.LogUtils.a;
                v2_4.c("---sp--数据--");
                long v3_5 = ((String) v0_3.get("time"));
                if (v3_5 == 0) {
                    v3_5 = "0";
                }
                androidx.lifecycle.MutableLiveData v0_6 = ((String) v0_3.get("config"));
                if (v0_6 != null) {
                    v1_0 = v0_6;
                }
                if ((!android.text.TextUtils.isEmpty(v1_0)) && (!this.b(Long.parseLong(v3_5)))) {
                    v2_4.c("不超过15分钟, 并且有上次记录");
                    this.n.setValue(v1_0);
                    return;
                }
            }
            com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getWxzVipConfig$1(this));
            return;
        } else {
            return;
        }
    }

    public final void W()
    {
        com.yunke.common.net.d.witchNewWxz().R1().enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$gptClaimStatus$1());
        return;
    }

    public final boolean X()
    {
        String v1_2 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().getValue(), v1_2)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(this.p.getValue(), v1_2);
        } else {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.p.getValue(), v1_2)) || ((android.text.TextUtils.isEmpty(((CharSequence) this.n.getValue()))) || ((!kotlin.jvm.internal.Intrinsics.areEqual("senior", this.n.getValue())) && (!kotlin.jvm.internal.Intrinsics.areEqual("smartHosting", this.n.getValue()))))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final boolean Y()
    {
        String v1_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().getValue(), v1_1)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(this.p.getValue(), v1_1);
        } else {
            if (!android.text.TextUtils.isEmpty(((CharSequence) this.n.getValue()))) {
                com.yunke.util.LogUtils.a.c("---isNbAiVip22--}");
                return kotlin.jvm.internal.Intrinsics.areEqual("smartHosting", this.n.getValue());
            } else {
                com.yunke.util.LogUtils.a.c("---isNbAiVip11--}");
                return kotlin.jvm.internal.Intrinsics.areEqual("smartHosting", this.p());
            }
        }
    }

    public final void a0(boolean p2)
    {
        this.r.setValue(Boolean.valueOf(p2));
        return;
    }

    public final void b0()
    {
        return;
    }

    public final void c(String p5, String p6, int p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "version");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel$checkUpdateVersion$1 v0_1 = com.yunke.util.LogUtils.a;
        int v1_9 = new StringBuilder();
        v1_9.append("----- xxoo checkUpdateVersion imei=");
        v1_9.append(p5);
        v0_1.c(v1_9.toString());
        int v1_1 = new StringBuilder();
        v1_1.append("----- xxoo checkUpdateVersion version=");
        v1_1.append(p6);
        v1_1.append(" ");
        v0_1.c(v1_1.toString());
        int v1_4 = new StringBuilder();
        v1_4.append("----- xxoo checkUpdateVersion versionCode=");
        v1_4.append(p7);
        v1_4.append(" ");
        v0_1.c(v1_4.toString());
        int v1_8 = com.yunke.common.i.a().b();
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("----- xxoo checkUpdateVersion appPlatForm=");
        v2_3.append(v1_8);
        v0_1.c(v2_3.toString());
        com.yunke.common.net.d.E().f(new com.yunke.common.net.request.UpdateAppBody().imei(p5).version(p6).platform(com.yunke.common.i.a().b())).enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$checkUpdateVersion$1(this, p8, p6, p7));
        return;
    }

    public final void c0()
    {
        this.N().setValue(Boolean.valueOf(com.yunke.login.l0.A().x()));
        this.r().setValue(Boolean.valueOf(com.yunke.helper.j.c().h()));
        this.O().setValue(com.yunke.login.l0.C().type);
        Boolean v1_6 = this.O().getValue();
        String v2_1 = new StringBuilder();
        v2_1.append("当前登陆Type：");
        v2_1.append(v1_6);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        this.s.setValue(com.yunke.common.utils.b0.h("key_wechat_head_url", ""));
        this.o().setValue(com.yunke.login.l0.C().getCompanyCode());
        this.R().setValue(Boolean.valueOf(com.yunke.helper.utils.k.f()));
        return;
    }

    public final void d()
    {
        com.yunke.util.j.d("---forceStopWork---");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_11 = com.yunke.common.utils.b0.h("key_custody_time", "");
        int v2_2 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_11)) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_1 = com.yunke.util.GsonUtils.a.a(v0_11, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v2_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        Boolean v3_1 = Boolean.TRUE;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.g(), v3_1)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.h(), v3_1))) {
            return;
        } else {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v0_7 = Boolean.FALSE;
            v2_2.p(v0_7);
            v2_2.q(v0_7);
            com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v2_2));
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
            return;
        }
    }

    public final void e0(boolean p2)
    {
        if (p2 == null) {
            com.yunke.common.net.d.witchNewWxz().C0().enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$openOrClosed$2(this));
            return;
        } else {
            com.yunke.common.net.d.witchNewWxz().c().enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$openOrClosed$1(this));
            return;
        }
    }

    public final void f(int p4)
    {
        retrofit2.Call v0_1 = new java.util.LinkedHashMap();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getADModel$1 v1_4 = com.blankj.utilcode.util.h.n();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getAppPackageName()");
        v0_1.put("packageName", v1_4);
        v0_1.put("position", "home");
        if (p4 > 0) {
            v0_1.put("type", Integer.valueOf(p4));
        }
        com.yunke.common.net.d.witchNewWxz().g0(v0_1).enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getADModel$1(p4, this));
        return;
    }

    public final void f0(int p1)
    {
        this.B = p1;
        return;
    }

    public final java.util.List g()
    {
        return this.e;
    }

    public final void g0(int p1)
    {
        this.x = p1;
        return;
    }

    public final int getPageNum()
    {
        return this.v;
    }

    public final int getPageSize()
    {
        return this.w;
    }

    public final void getVipInfo()
    {
        try {
            com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getVipInfo$1(this));
            return;
        } catch (Exception v0_2) {
            v0_2.getMessage();
            return;
        }
    }

    public final java.util.List h()
    {
        return this.c;
    }

    public final void h0(int p1)
    {
        this.z = p1;
        return;
    }

    public final java.util.List i()
    {
        return this.d;
    }

    public final void i0(int p1)
    {
        this.A = p1;
        return;
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.y;
    }

    public final void j0(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "vip");
        com.yunke.common.utils.b0.s("key_corporate_vip", p4);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("设置map记录");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        return;
    }

    public final void k0(boolean p2)
    {
        this.q.setValue(Boolean.valueOf(p2));
        return;
    }

    public final androidx.lifecycle.MutableLiveData l()
    {
        return this.u;
    }

    public final void m(boolean p2, int p3)
    {
        if (p2 == null) {
            this.v = (this.v + 1);
        } else {
            this.v = 1;
        }
        com.yunke.common.net.d.witchNewWxz().H0(new com.yunke.common.net.request.probe.MessageBody().setPageNum(this.v).setPageSize(this.w)).enqueue(new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getBottomList$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData o()
    {
        return ((androidx.lifecycle.MutableLiveData) this.i.getValue());
    }

    public final String p()
    {
        String v1 = "";
        com.yunke.util.LogUtils v0_6 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_6 == null) {
            v0_6 = "";
        }
        if (v0_6.length() > 0) {
            com.yunke.util.LogUtils v0_1 = new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.home.viewmodel.MainShareViewModel$getConfig$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, type)");
            com.yunke.util.LogUtils v0_4 = ((String) ((java.util.HashMap) v0_1).get("config"));
            if (v0_4 != null) {
                v1 = v0_4;
            }
            String v2_5 = new StringBuilder();
            v2_5.append("--getConfig--");
            v2_5.append(v1);
            com.yunke.util.LogUtils.a.c(v2_5.toString());
        }
        return v1;
    }

    public final androidx.lifecycle.MutableLiveData q()
    {
        return this.n;
    }

    public final androidx.lifecycle.MutableLiveData r()
    {
        return ((androidx.lifecycle.MutableLiveData) this.g.getValue());
    }

    public final void setPageNum(int p1)
    {
        this.v = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.w = p1;
        return;
    }

    public final androidx.lifecycle.MutableLiveData t()
    {
        return this.t;
    }

    public final void u(boolean p13, java.util.List p14)
    {
        String v0_1;
        String v0_3 = com.yunke.common.utils.b0.h("KEY_SECRET_YH_SIGNAL", "");
        if ((android.text.TextUtils.isEmpty(v0_3)) || (!kotlin.jvm.internal.Intrinsics.areEqual("Tkq_s987%im-Woqosj&&&a&9087w", v0_3))) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        java.util.List v2_1 = new java.util.ArrayList();
        String v3_19 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.k0();
        com.yunke.util.j.a("functionList====11", String.valueOf(com.yunke.util.GsonUtils.a.d(v3_19)));
        if ((p14 == null) || (!p14.isEmpty())) {
            v2_1 = kotlin.collections.CollectionsKt.toMutableList(v3_19);
        } else {
            v2_1.addAll(p14);
        }
        if (com.yunke.helper.utils.j.b(180)) {
            String v3_31 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_19 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.c;
            v3_31.n(v14_19);
            v3_31.m(v14_19.b());
            v3_31.l(v14_19.c());
            v3_31.k(this.Z(v3_31.j(), p13, v2_1));
            v1_2.add(v3_31);
        }
        if (com.yunke.helper.utils.j.b(162)) {
            String v3_33 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_25 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.d;
            v3_33.n(v14_25);
            v3_33.m(v14_25.b());
            v3_33.l(v14_25.c());
            v3_33.k(this.Z(v3_33.j(), p13, v2_1));
            v1_2.add(v3_33);
        }
        if (com.yunke.helper.utils.j.b(166)) {
            String v3_35 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_31 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.e;
            v3_35.n(v14_31);
            v3_35.m(v14_31.b());
            v3_35.l(v14_31.c());
            v3_35.k(this.Z(v3_35.j(), p13, v2_1));
            v1_2.add(v3_35);
        }
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_4 = com.yunke.common.net.PrivateDomainAddress.a;
        if ((v14_4.q()) && (com.yunke.helper.utils.j.b(174))) {
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel v4_2 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            String v3_3 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.f;
            v4_2.n(v3_3);
            v4_2.m(v3_3.b());
            v4_2.l(v3_3.c());
            v4_2.k(this.Z(v4_2.j(), p13, v2_1));
            v1_2.add(v4_2);
        }
        if (com.yunke.helper.utils.j.b(186)) {
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel v4_4 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            String v3_9 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.k;
            v4_4.n(v3_9);
            v4_4.m(v3_9.b());
            v4_4.l(v3_9.c());
            v4_4.k(this.Z(v4_4.j(), p13, v2_1));
            v1_2.add(v4_4);
        }
        if (com.yunke.helper.utils.j.b(187)) {
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel v4_6 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            String v3_16 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.l;
            v4_6.n(v3_16);
            v4_6.m(v3_16.b());
            v4_6.l(v3_16.c());
            v4_6.k(this.Z(v4_6.j(), p13, v2_1));
            v1_2.add(v4_6);
        }
        if (com.yunke.helper.utils.j.b(188)) {
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel v4_9 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            String v3_23 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.m;
            v4_9.n(v3_23);
            v4_9.m(v3_23.b());
            v4_9.l(v3_23.c());
            v4_9.k(this.Z(v4_9.j(), p13, v2_1));
            v1_2.add(v4_9);
        }
        if (!v14_4.n()) {
            String v3_28 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_6 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.i;
            v3_28.n(v14_6);
            v3_28.m(v14_6.b());
            v3_28.l(v14_6.c());
            v3_28.k(this.Z(v3_28.j(), p13, v2_1));
            v1_2.add(v3_28);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel v4_15 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_10 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.h;
            v4_15.n(v14_10);
            v4_15.m(v14_10.b());
            v4_15.l(v14_10.c());
            v4_15.k(this.Z(v4_15.j(), p13, v2_1));
            v1_2.add(v4_15);
        }
        if (v0_1 != null) {
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel v5_11 = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel(0, 0, 0, 0, 15, 0);
            com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v14_14 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.j;
            v5_11.n(v14_14);
            v5_11.m(v14_14.b());
            v5_11.l(v14_14.c());
            v5_11.k(this.Z(v5_11.j(), p13, v2_1));
            v1_2.add(v5_11);
        }
        this.t.setValue(v1_2);
        return;
    }

    public final void w()
    {
        return;
    }

    public final androidx.lifecycle.MutableLiveData x()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData y()
    {
        return this.a;
    }
}
