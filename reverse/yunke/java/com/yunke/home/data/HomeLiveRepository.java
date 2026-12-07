package com.yunke.home.data;
public final class HomeLiveRepository {
    public final kotlin.c a;
    public final kotlin.c b;
    public final kotlin.c c;

    public HomeLiveRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.HomeLiveRepository$liveApi$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.data.HomeLiveRepository$liveInfoDao$2.INSTANCE);
        this.c = kotlin.d.a(com.yunke.home.data.HomeLiveRepository$taskContentDao$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.api.rpa.model.InteractionNewRule a(com.yunke.home.data.HomeLiveRepository p0, com.yunke.api.live.model.CurrentTaskResponse p1)
    {
        return p0.i(p1);
    }

    public static final synthetic com.yunke.api.rpa.model.ShopCarRule b(com.yunke.home.data.HomeLiveRepository p0, com.yunke.api.live.model.CurrentTaskResponse p1)
    {
        return p0.k(p1);
    }

    public static final synthetic void c(com.yunke.home.data.HomeLiveRepository p0, com.yunke.api.live.model.LiveInfo p1, String p2)
    {
        p0.l(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.data.i d(com.yunke.home.data.HomeLiveRepository p0)
    {
        return p0.n();
    }

    public static final synthetic com.yunke.home.model.db.livetask.LiveInfoDao e(com.yunke.home.data.HomeLiveRepository p0)
    {
        return p0.o();
    }

    public static final synthetic com.yunke.home.model.db.livetask.TaskContentDao f(com.yunke.home.data.HomeLiveRepository p0)
    {
        return p0.r();
    }

    public static final synthetic void g(com.yunke.home.data.HomeLiveRepository p0)
    {
        p0.s();
        return;
    }

    public static final synthetic com.yunke.api.live.model.RoomType h(com.yunke.home.data.HomeLiveRepository p0, com.yunke.api.live.model.CurrentTaskResponse p1)
    {
        return p0.t(p1);
    }

    public final com.yunke.api.rpa.model.InteractionNewRule i(com.yunke.api.live.model.CurrentTaskResponse p15)
    {
        com.yunke.api.rpa.model.InteractionNewRule v0_1 = new com.yunke.api.rpa.model.InteractionNewRule(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        String v1_1 = p15.getReplyRules();
        if ((v1_1 != null) && (!v1_1.isEmpty())) {
            java.util.Iterator v15_1 = p15.getReplyRules();
            if (v15_1 != null) {
                java.util.Iterator v15_2 = v15_1.iterator();
                while (v15_2.hasNext()) {
                    String v1_6 = ((com.yunke.api.live.model.InteractionNewResponse) v15_2.next());
                    if (v1_6.getStatus() == 1) {
                        java.util.ArrayList v2_9 = v1_6.getRuleKey();
                        switch (v2_9.hashCode()) {
                            case -224019169:
                                if ((v2_9.equals("incre_follow")) && (v0_1.getFollowRule() == null)) {
                                    v0_1.setFollowRule(new com.yunke.api.rpa.model.CommonInteractionRule(v1_6.getTriggerCoolDownTime(), v1_6.getTriggerNum(), v1_6.getTriggerNum(), v1_6.getReplyType(), this.j(v1_6)));
                                }
                                break;
                            case 95351033:
                                if ((v2_9.equals("danmu")) && (v0_1.getDanmuRule() == null)) {
                                    java.util.ArrayList v2_5 = new java.util.ArrayList();
                                    int v3_4 = v1_6.getInteractions();
                                    if (v3_4 != 0) {
                                        int v3_5 = v3_4.iterator();
                                        while (v3_5.hasNext()) {
                                            java.util.List v4_4 = ((com.yunke.api.live.model.InteractionAction) v3_5.next());
                                            com.yunke.api.live.model.InteractionActionDetail v5_3 = v4_4.getValue();
                                            if ((v5_3 != null) && (v5_3.length() > 0)) {
                                                java.util.List v6_2;
                                                java.util.List v6_1 = v4_4.getValue();
                                                if (v6_1 == null) {
                                                    v6_2 = kotlin.collections.o.j();
                                                } else {
                                                    v6_2 = kotlin.text.StringsKt__StringsKt.z0(v6_1, new String[] {","}), 0, 0, 6, 0);
                                                    if (v6_2 == null) {
                                                    }
                                                }
                                                int v8_4;
                                                int v8_3 = v4_4.getTextDetails();
                                                java.util.List v9_2 = 0;
                                                if (v8_3 == 0) {
                                                    v8_4 = 0;
                                                } else {
                                                    v8_4 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v8_3);
                                                }
                                                java.util.List v4_5 = v4_4.getVoiceDetails();
                                                if (v4_5 != null) {
                                                    v9_2 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v4_5);
                                                }
                                                v2_5.add(new com.yunke.api.live.model.InteractionActionDetail(v6_2, new com.yunke.api.rpa.model.ReplyDetail(v8_4, v9_2)));
                                            }
                                        }
                                    }
                                    v0_1.setDanmuRule(new com.yunke.api.rpa.model.KeywordRule(v1_6.getTriggerCoolDownTime(), v1_6.getTriggerMatch(), v1_6.getReplyType(), v2_5));
                                }
                                break;
                            case 1058659366:
                                if ((v2_9.equals("incre_before_close")) && (v0_1.getBeforeCloseRule() == null)) {
                                    v0_1.setBeforeCloseRule(new com.yunke.api.rpa.model.CommonInteractionRule(v1_6.getTriggerCoolDownTime(), v1_6.getTriggerNum(), v1_6.getTriggerNum(), v1_6.getReplyType(), this.j(v1_6)));
                                }
                                break;
                            case 1407759493:
                                if ((v2_9.equals("incre_like")) && (v0_1.getLikeRule() == null)) {
                                    v0_1.setLikeRule(new com.yunke.api.rpa.model.CommonInteractionRule(v1_6.getTriggerCoolDownTime(), v1_6.getTriggerNum(), v1_6.getTriggerNum(), v1_6.getReplyType(), this.j(v1_6)));
                                }
                                break;
                            case 1408037049:
                                if ((v2_9.equals("incre_user")) && (v0_1.getEnterRule() == null)) {
                                    v0_1.setEnterRule(new com.yunke.api.rpa.model.CommonInteractionRule(v1_6.getTriggerCoolDownTime(), v1_6.getTriggerNum(), v1_6.getTriggerNum(), v1_6.getReplyType(), this.j(v1_6)));
                                }
                                break;
                            case 1467100034:
                                if ((v2_9.equals("incre_duration")) && (v0_1.getDurationRule() == null)) {
                                    v0_1.setDurationRule(new com.yunke.api.rpa.model.CommonInteractionRule(10, v1_6.getTriggerCoolDownTime(), v1_6.getTriggerNum(), v1_6.getReplyType(), this.j(v1_6)));
                                }
                                break;
                            default:
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final com.yunke.api.rpa.model.ReplyDetail j(com.yunke.api.live.model.InteractionNewResponse p4)
    {
        this = new com.yunke.api.rpa.model.ReplyDetail;
        this(new java.util.ArrayList(), new java.util.ArrayList());
        java.util.Iterator v4_2 = p4.getInteractions();
        if (v4_2 != null) {
            java.util.Iterator v4_1 = v4_2.iterator();
            while (v4_1.hasNext()) {
                java.util.List v0_3 = ((com.yunke.api.live.model.InteractionAction) v4_1.next());
                java.util.List v1_0 = v0_3.getTextDetails();
                java.util.List v0_5 = v0_3.getVoiceDetails();
                if ((v1_0 != null) && (!v1_0.isEmpty())) {
                    if (this.getTextList() == null) {
                        this.setTextList(new java.util.ArrayList());
                    }
                    java.util.List v2_4 = this.getTextList();
                    if (v2_4 != null) {
                        v2_4.addAll(v1_0);
                    }
                }
                if ((v0_5 != null) && (!v0_5.isEmpty())) {
                    if (this.getVoiceList() == null) {
                        this.setVoiceList(new java.util.ArrayList());
                    }
                    java.util.List v1_7 = this.getVoiceList();
                    if (v1_7 != null) {
                        v1_7.addAll(v0_5);
                    }
                }
            }
        }
        return this;
    }

    public final com.yunke.api.rpa.model.ShopCarRule k(com.yunke.api.live.model.CurrentTaskResponse p14)
    {
        java.util.ArrayList v13_0 = p14.getProductMaterials();
        int v0_0 = 0;
        if ((v13_0 == null) || (v13_0.isEmpty())) {
            java.util.ArrayList v13_25 = p14.getProductKeywords();
            if ((v13_25 == null) || (v13_25.isEmpty())) {
                java.util.ArrayList v13_3 = p14.getProductTimes();
                if ((v13_3 == null) || (v13_3.isEmpty())) {
                    return 0;
                }
            }
        }
        java.util.ArrayList v13_16;
        com.yunke.api.rpa.model.ShopCarRule v1_1 = new com.yunke.api.rpa.model.ShopCarRule(0, 0, 0, 0, 0, 0, 63, 0);
        java.util.ArrayList v13_15 = p14.getTaskDialog();
        if (v13_15 == null) {
            v13_16 = 0;
        } else {
            v13_16 = v13_15.getMaterialType();
        }
        java.util.ArrayList v13_18;
        if (v13_16 == null) {
            v13_18 = com.yunke.api.rpa.model.MaterialType.BACK;
        } else {
            com.yunke.api.rpa.model.ShopCarByKeyword v2_9 = v13_16.hashCode();
            if (v2_9 == -1557728477) {
                if (v13_16.equals("back_video")) {
                    v13_18 = com.yunke.api.rpa.model.MaterialType.BACK;
                }
            } else {
                if (v2_9 == -1453305115) {
                    if (v13_16.equals("front_video")) {
                        v13_18 = com.yunke.api.rpa.model.MaterialType.FRONT;
                    }
                } else {
                    if ((v2_9 == 93166550) && (v13_16.equals("audio"))) {
                        v13_18 = com.yunke.api.rpa.model.MaterialType.AUDIO;
                    }
                }
            }
        }
        v1_1.setByMaterialType(v13_18);
        java.util.ArrayList v13_22 = p14.getTaskDialog();
        if (v13_22 != null) {
            v0_0 = Integer.valueOf(v13_22.getType());
        }
        java.util.ArrayList v13_24 = 0;
        if ((v0_0 == 0) || (v0_0.intValue() != 1)) {
            if ((v0_0 == 0) || (v0_0.intValue() != 2)) {
                if ((v0_0 != 0) && (v0_0.intValue() == 3)) {
                    v13_24 = 2;
                }
            } else {
                v13_24 = 1;
            }
        }
        v1_1.setType(v13_24);
        java.util.ArrayList v13_26 = p14.getProductMaterials();
        if ((v13_26 != null) && (!v13_26.isEmpty())) {
            java.util.ArrayList v13_28 = p14.getTaskDialog();
            if ((v13_28 != null) && (v13_28.getMaterialFlag() == 1)) {
                java.util.ArrayList v13_1 = new java.util.ArrayList;
                v13_1();
                java.util.ArrayList v4_0 = p14.getProductMaterials();
                if (v4_0 != null) {
                    java.util.ArrayList v4_1 = v4_0.iterator();
                    while (v4_1.hasNext()) {
                        long v5_2 = ((com.yunke.api.live.model.ProductMaterials) v4_1.next());
                        if (v5_2.getProduct().length() != 0) {
                            Object v6_2 = kotlin.text.StringsKt__StringsKt.z0(v5_2.getProduct(), new String[] {","}), 0, 0, 6, 0);
                            boolean v7_2 = new java.util.ArrayList(kotlin.collections.p.t(v6_2, 10));
                            Object v6_3 = v6_2.iterator();
                            while (v6_3.hasNext()) {
                                v7_2.add(Integer.valueOf(Integer.parseInt(((String) v6_3.next()))));
                            }
                            v13_1.add(new com.yunke.api.rpa.model.ShopCarByMaterial(v5_2.getMaterialId(), v7_2));
                        }
                    }
                }
                v1_1.setByMaterials(v13_1);
            }
        }
        java.util.ArrayList v13_4 = p14.getProductTimes();
        if ((v13_4 != null) && (!v13_4.isEmpty())) {
            java.util.ArrayList v13_6 = p14.getTaskDialog();
            if ((v13_6 != null) && (v13_6.getTimeFlag() == 1)) {
                java.util.ArrayList v13_8 = new java.util.ArrayList;
                v13_8();
                java.util.ArrayList v4_2 = p14.getProductTimes();
                if (v4_2 != null) {
                    java.util.ArrayList v4_3 = v4_2.iterator();
                    while (v4_3.hasNext()) {
                        long v5_6 = ((com.yunke.api.live.model.ProductTime) v4_3.next());
                        if ((v5_6.getStartTime() != 0) || (v5_6.getEndTime() != 0)) {
                            Object v6_8 = kotlin.text.StringsKt__StringsKt.z0(v5_6.getProduct(), new String[] {","}), 0, 0, 6, 0);
                            int v12_3 = new java.util.ArrayList(kotlin.collections.p.t(v6_8, 10));
                            Object v6_9 = v6_8.iterator();
                            while (v6_9.hasNext()) {
                                v12_3.add(Integer.valueOf(Integer.parseInt(((String) v6_9.next()))));
                            }
                            v13_8.add(new com.yunke.api.rpa.model.ShopCarByTime((((long) v5_6.getStartTime()) * 1000), (1000 * ((long) v5_6.getEndTime())), v12_3));
                        }
                    }
                }
                v1_1.setByTime(v13_8);
            }
        }
        java.util.ArrayList v13_10 = p14.getProductKeywords();
        if ((v13_10 != null) && (!v13_10.isEmpty())) {
            java.util.ArrayList v13_12 = p14.getTaskDialog();
            if ((v13_12 != null) && (v13_12.getKeywordFlag() == 1)) {
                java.util.ArrayList v13_14 = new java.util.ArrayList;
                v13_14();
                java.util.Iterator v14_1 = p14.getProductKeywords();
                if (v14_1 != null) {
                    java.util.Iterator v14_2 = v14_1.iterator();
                    while (v14_2.hasNext()) {
                        com.yunke.api.rpa.model.ShopCarByKeyword v2_3 = ((com.yunke.api.live.model.ProductKeyword) v14_2.next());
                        if (v2_3.getProduct().length() != 0) {
                            java.util.ArrayList v4_7 = kotlin.text.StringsKt__StringsKt.z0(v2_3.getProduct(), new String[] {","}), 0, 0, 6, 0);
                            long v5_12 = new java.util.ArrayList(kotlin.collections.p.t(v4_7, 10));
                            java.util.ArrayList v4_8 = v4_7.iterator();
                            while (v4_8.hasNext()) {
                                v5_12.add(Integer.valueOf(Integer.parseInt(((String) v4_8.next()))));
                            }
                            com.yunke.api.rpa.model.ShopCarByKeyword v2_4 = kotlin.text.StringsKt__StringsKt.z0(v2_3.getKeyword(), new String[] {","}), 0, 0, 6, 0);
                            java.util.ArrayList v4_10 = new java.util.ArrayList();
                            com.yunke.api.rpa.model.ShopCarByKeyword v2_5 = v2_4.iterator();
                            while (v2_5.hasNext()) {
                                Object v6_16 = v2_5.next();
                                if (!kotlin.text.StringsKt__StringsKt.W(((String) v6_16))) {
                                    v4_10.add(v6_16);
                                }
                            }
                            if (!v4_10.isEmpty()) {
                                v13_14.add(new com.yunke.api.rpa.model.ShopCarByKeyword(v4_10, v5_12));
                            }
                        }
                    }
                }
                v1_1.setByKeywords(v13_14);
            }
        }
        return v1_1;
    }

    public final void l(com.yunke.api.live.model.LiveInfo p2, String p3)
    {
        try {
            boolean v3_10 = com.google.gson.JsonParser.parseString(p3).getAsJsonObject();
        } catch (java.util.List v1_3) {
            boolean v3_11 = new Object[0];
            timber.log.Timber.a.t(v1_3, "修复本地任务组件解析失败", v3_11);
            return;
        }
        if (v3_10.has("components")) {
            java.util.List v1_1;
            java.util.List v1_4 = v3_10.get("components");
            if (!v1_4.isJsonArray()) {
                if ((!v1_4.isJsonPrimitive()) || (!v1_4.getAsJsonPrimitive().isString())) {
                    v1_1 = 0;
                } else {
                    v1_1 = v1_4.getAsString();
                }
            } else {
                v1_1 = v1_4.toString();
            }
            if (v1_1 != null) {
                if (v1_1.length() != 0) {
                    java.util.List v1_2 = com.yunke.base.utils.ComponentParser.a.d(v1_1);
                    if (!v1_2.isEmpty()) {
                        p2.setComponents(v1_2);
                    }
                } else {
                }
            }
        }
        return;
    }

    public final Object m(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$getCurrentTaskFromRemote$2(this, 0), p4);
    }

    public final com.yunke.home.data.i n()
    {
        return ((com.yunke.home.data.i) this.a.getValue());
    }

    public final com.yunke.home.model.db.livetask.LiveInfoDao o()
    {
        return ((com.yunke.home.model.db.livetask.LiveInfoDao) this.b.getValue());
    }

    public final Object p(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfo$2(this, 0), p4);
    }

    public final Object q(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$getPreStartTaskInfoList$2(this, 0), p4);
    }

    public final com.yunke.home.model.db.livetask.TaskContentDao r()
    {
        return ((com.yunke.home.model.db.livetask.TaskContentDao) this.c.getValue());
    }

    public final void s()
    {
        this.r().removeTodayPreStartTask();
        return;
    }

    public final com.yunke.api.live.model.RoomType t(com.yunke.api.live.model.CurrentTaskResponse p5)
    {
        com.yunke.api.live.model.RoomType v4_1;
        com.yunke.api.live.model.RoomType v4_0 = p5.getRoom();
        Object v5_1 = 0;
        if (v4_0 == null) {
            v4_1 = 0;
        } else {
            com.yunke.api.live.model.RoomType v4_3 = v4_0.getRoomConfigMap();
            if (v4_3 == null) {
            } else {
                com.yunke.api.live.model.RoomType v4_4 = v4_3.getRoomType();
                if (v4_4 == null) {
                } else {
                    v4_1 = kotlin.text.s.l(v4_4);
                }
            }
        }
        java.util.Iterator v0_1 = com.yunke.home.data.HomeLiveRepository$a.a.iterator();
        while (v0_1.hasNext()) {
            Object v1_1 = v0_1.next();
            int v2_2 = ((com.yunke.api.live.model.RoomType) v1_1).getValue();
            if ((v4_1 != null) && (v2_2 == v4_1.intValue())) {
                v5_1 = v1_1;
                break;
            }
        }
        Object v5_2 = ((com.yunke.api.live.model.RoomType) v5_1);
        if (v5_2 != null) {
            return v5_2;
        } else {
            return com.yunke.api.live.model.RoomType.NORMAL;
        }
    }

    public final Object u(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$saveDestroyTask$4(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object v(com.yunke.api.live.model.LiveInfo p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$saveStartLive$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object w(long p4, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$saveStopLive$4(this, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object x(long p4, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HomeLiveRepository$setErrorTask$2(this, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object y(com.yunke.home.model.response.EndLive p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.HomeLiveRepository$uploadEndLive$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.HomeLiveRepository$uploadEndLive$1)) {
            v0_2 = new com.yunke.home.data.HomeLiveRepository$uploadEndLive$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.HomeLiveRepository$uploadEndLive$1) p7);
            Object v1_2 = ((com.yunke.home.data.HomeLiveRepository$uploadEndLive$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.HomeLiveRepository$uploadEndLive$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeLiveRepository$uploadEndLive$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                int v4_1 = new Object[0];
                timber.log.Timber.a.a("uploadEndLive", v4_1);
                kotlinx.coroutines.h0 v7_3 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.HomeLiveRepository$uploadEndLive$2 v2_3 = new com.yunke.home.data.HomeLiveRepository$uploadEndLive$2(this, p6, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v7_3, v2_3, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }

    public final Object z(String p6, int p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.HomeLiveRepository$uploadEndTask$1 v0_2;
        if (!(p8 instanceof com.yunke.home.data.HomeLiveRepository$uploadEndTask$1)) {
            v0_2 = new com.yunke.home.data.HomeLiveRepository$uploadEndTask$1(this, p8);
        } else {
            v0_2 = ((com.yunke.home.data.HomeLiveRepository$uploadEndTask$1) p8);
            Object v1_2 = ((com.yunke.home.data.HomeLiveRepository$uploadEndTask$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.HomeLiveRepository$uploadEndTask$1) p8).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.h0 v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeLiveRepository$uploadEndTask$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v8_1);
                kotlinx.coroutines.h0 v8_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.HomeLiveRepository$uploadEndTask$2 v2_2 = new com.yunke.home.data.HomeLiveRepository$uploadEndTask$2(this, p6, p7, 0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v8_2, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    kotlin.l v5_2 = new IllegalStateException;
                    v5_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_2;
                } else {
                    kotlin.e.b(v8_1);
                }
            }
        } catch (kotlin.l v5_3) {
            timber.log.Timber.a.s(v5_3);
        }
        return kotlin.l.a;
    }
}
