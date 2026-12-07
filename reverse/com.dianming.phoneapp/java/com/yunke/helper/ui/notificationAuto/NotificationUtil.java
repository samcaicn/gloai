package com.yunke.helper.ui.notificationAuto;
public final class NotificationUtil {
    public static final int $stable;
    public static final com.yunke.helper.ui.notificationAuto.NotificationUtil INSTANCE;

    static NotificationUtil()
    {
        com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE = new com.yunke.helper.ui.notificationAuto.NotificationUtil();
        return;
    }

    private NotificationUtil()
    {
        return;
    }

    private final boolean getAccurateWords(String p8, String p9)
    {
        java.util.Iterator v9_2 = kotlin.text.StringsKt.split$default(p9, new String[] {","}), 0, 0, 6, 0);
        if ((v9_2 == null) || (!v9_2.isEmpty())) {
            java.util.Iterator v9_1 = v9_2.iterator();
            while (v9_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.trim(((String) v9_1.next())).toString(), p8)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean getFuzzWords(String p9, String p10)
    {
        if (p10.length() != 0) {
            java.util.Iterator v10_1 = kotlin.text.StringsKt.split$default(p10, new String[] {","}), 0, 0, 6, 0);
            boolean v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v10_1, 10));
            java.util.Iterator v10_2 = v10_1.iterator();
            while (v10_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v10_2.next())).toString());
            }
            if (!v0_2.isEmpty()) {
                java.util.Iterator v10_4 = v0_2.iterator();
                while (v10_4.hasNext()) {
                    if (kotlin.text.StringsKt.contains$default(p9, ((String) v10_4.next()), 0, 2, 0)) {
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

    private final java.util.ArrayList getMessageList(android.content.Context p8, java.util.ArrayList p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v9_1 = p9.iterator();
        while (v9_1.hasNext()) {
            String v1_0 = ((Integer) v9_1.next());
            boolean v2_0 = com.yunke.repository.db.AppDB.Companion;
            String v3_1 = v2_0.get(p8).getAutoReplyMessageDao();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "id");
            boolean v4_1 = v1_0.intValue();
            String v5_1 = com.yunke.login.m1.a().userId;
            String v6 = "";
            if (v5_1 == null) {
                v5_1 = "";
            }
            String v3_2 = v3_1.autoReplyGroupQueryMessages(v4_1, v5_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            String v3_3 = ((java.util.ArrayList) v3_2);
            if (!v3_3.isEmpty()) {
                v0_1.addAll(v3_3);
                boolean v2_2 = v2_0.get(p8).getAutoReplyGroupDao();
                String v3_5 = com.yunke.login.m1.a().userId;
                if (v3_5 == null) {
                    v3_5 = "";
                }
                String v1_2 = v2_2.autoReplyGetIdSuffix(v3_5, v1_0.intValue());
                if (!android.text.TextUtils.isEmpty(v1_2)) {
                    if (v1_2 != null) {
                        v6 = v1_2;
                    }
                    v0_1.add(v6);
                }
            }
        }
        return v0_1;
    }

    public static synthetic com.yunke.helper.ui.notificationAuto.entity.NotificationEntity getMessageTypeWithAppInfo$default(com.yunke.helper.ui.notificationAuto.NotificationUtil p0, android.service.notification.StatusBarNotification p1, com.yunke.helper.service.AppInstanceInfo p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.getMessageTypeWithAppInfo(p1, p2);
    }

    public final java.util.ArrayList getAutoMessageList(android.content.Context p10, java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "list");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        java.util.Iterator v11_1 = p11.iterator();
        while (v11_1.hasNext()) {
            String v1_1 = ((com.yunke.repository.db.table.AutoReplyReplyContentModel) v11_1.next());
            if (!android.text.TextUtils.isEmpty(v1_1.getMessage())) {
                v0_3.addAll(kotlin.text.StringsKt.split$default(v1_1.getMessage(), new String[] {","}), 0, 0, 6, 0));
                boolean v2_6 = com.yunke.repository.db.AppDB.Companion.get(p10).getAutoReplyGroupDao();
                int v3_1 = v1_1.getId();
                String v4_2 = com.yunke.login.m1.a().userId;
                if (v4_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "Store.getNotNullAPPUser().userId ?: \"\"");
                } else {
                    v4_2 = "";
                }
                v2_6.autoReplyGroupQueryGroupAddCount(v3_1, v4_2);
                if (!android.text.TextUtils.isEmpty(v1_1.getSuffix())) {
                    v0_3.add(v1_1.getSuffix());
                }
            }
        }
        return v0_3;
    }

    public final java.util.List getAutoReplyReply(android.content.Context p7, String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "words");
        if (!android.text.TextUtils.isEmpty(p8)) {
            String v1_2 = System.currentTimeMillis();
            long v3_1 = new StringBuilder();
            v3_1.append("--System.currentTimeMillis()--");
            v3_1.append(v1_2);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            com.yunke.repository.db.dao.AutoReplyKeysDao v0_3 = com.yunke.repository.db.AppDB.Companion.get(p7).getAutoReplyKeysDao();
            java.util.ArrayList v7_3 = com.yunke.login.m1.a().userId;
            if (v7_3 == null) {
                v7_3 = "";
            }
            java.util.ArrayList v7_4 = v0_3.autoReplyKeys(v7_3, p8, System.currentTimeMillis(), String.valueOf(p9));
            kotlin.jvm.internal.Intrinsics.checkNotNull(v7_4, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.repository.db.table.AutoReplyReplyContentModel>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.repository.db.table.AutoReplyReplyContentModel> }");
            return ((java.util.ArrayList) v7_4);
        } else {
            return 0;
        }
    }

    public final com.yunke.common.net.request.AutoReplyMatchingContentBody getDefBody(String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "word");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        com.yunke.common.net.request.AutoReplyMatchingContentBody v0_4 = new com.yunke.common.net.request.AutoReplyMatchingContentBody();
        v0_4.setNickName(p4);
        v0_4.setContent(p3);
        java.util.ArrayList v3_2 = new java.util.ArrayList();
        com.yunke.common.net.request.AutoReplyMsgsBody v4_2 = new com.yunke.common.net.request.AutoReplyMsgsBody();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p5);
        v1_1.append("default");
        v4_2.setReplyId(com.yunke.common.utils.r.a(v1_1.toString()));
        v4_2.setMatchMode(1);
        v3_2.add(v4_2);
        v0_4.setMsgs(v3_2);
        return v0_4;
    }

    public final java.util.ArrayList getDefaultList(android.content.Context p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "noteName");
        int v0_4 = com.yunke.util.LogUtils.a;
        v0_4.c("getDefaultList----getDefaultList");
        String v1_2 = com.yunke.login.m1.a().userId;
        String v2 = "";
        if (v1_2 == null) {
            v1_2 = "";
        }
        String v6_2;
        com.yunke.repository.db.AppDB$Companion v3_1 = new StringBuilder();
        v3_1.append("userId: ");
        v3_1.append(v1_2);
        v0_4.c(v3_1.toString());
        com.yunke.repository.db.AppDB$Companion v3_3 = com.yunke.repository.db.AppDB.Companion;
        com.yunke.repository.db.table.AutoReplyGroupModel v4_3 = v3_3.get(p12).getAutoReplyGroupDao().autoReplyGetDefaultModel("默认应答", v1_2, System.currentTimeMillis());
        v0_4.c(com.yunke.util.GsonUtils.a.d(v4_3));
        java.util.ArrayList v5_4 = new java.util.ArrayList();
        if (v4_3 == null) {
            v6_2 = 0;
        } else {
            String v6_1 = v4_3.getSendTime();
            if (v6_1 == null) {
            } else {
                v6_2 = v6_1.intValue();
            }
        }
        if (v6_2 <= null) {
            if (v4_3 != null) {
                String v13_17 = new java.util.ArrayList();
                v13_17.add(Integer.valueOf(v4_3.getId()));
                String v13_1 = this.getMessageList2(p12, v13_17);
                com.yunke.repository.db.dao.AutoReplyGroupDao v12_2 = v3_3.get(p12).getAutoReplyGroupDao();
                int v0_2 = v4_3.getId();
                String v1_1 = com.yunke.login.m1.a().userId;
                if (v1_1 != null) {
                    v2 = v1_1;
                }
                v12_2.autoReplyGroupQueryGroupAddCount(v0_2, v2);
                return v13_1;
            }
        } else {
            long v7_2 = v3_3.get(p12).getAutoSendFriendsDao().autoSendFriendsQueryFriend(v1_2, p13);
            if (v7_2 != 0) {
                long v7_4 = com.blankj.utilcode.util.p1.a0(new java.util.Date(), v7_2.getSendDate(), 60000);
                String v13_5 = new StringBuilder();
                v13_5.append("当前间隔时间: ");
                v13_5.append(v7_4);
                v0_4.c(v13_5.toString());
                String v13_8 = new StringBuilder();
                v13_8.append("间隔时间条件： ");
                v13_8.append(v6_2);
                v0_4.c(v13_8.toString());
                if (v7_4 >= ((long) v6_2)) {
                    v0_4.c("当前满足发送哦");
                }
            } else {
                v0_4.c("queryFriend == null");
                int v0_6 = new com.yunke.repository.db.table.AutoSendFriendsModel();
                v0_6.setFriendName(p13);
                v0_6.setSendDate(new java.util.Date());
                v0_6.setUserId(v1_2);
                v3_3.get(p12).getAutoSendFriendsDao().autoSendFriendsInsert(v0_6);
            }
        }
        return v5_4;
    }

    public final java.util.ArrayList getMessageList2(android.content.Context p7, java.util.ArrayList p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "idList");
        java.util.ArrayList v7_5 = com.yunke.repository.db.AppDB.Companion.get(p7);
        String v0_1 = com.yunke.login.m1.a().userId;
        if (v0_1 == null) {
            v0_1 = "";
        }
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        java.util.Iterator v8_1 = p8.iterator();
        while (v8_1.hasNext()) {
            boolean v3_3 = ((Number) v8_1.next()).intValue();
            java.util.List v4_1 = v7_5.getAutoReplyMessageDao().autoReplyGroupQueryMessages(v3_3, v0_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            java.util.List v4_2 = ((java.util.ArrayList) v4_1);
            boolean v3_4 = v7_5.getAutoReplyGroupDao().autoReplyGetIdSuffix(v0_1, v3_3);
            if (!v3_4) {
                v3_4 = "";
            }
            v4_2.add(v3_4);
            if (v4_2.isEmpty()) {
                v4_2 = 0;
            }
            if (v4_2 == null) {
                v4_2 = kotlin.collections.CollectionsKt.emptyList();
            }
            kotlin.collections.CollectionsKt.addAll(v2_1, v4_2);
        }
        return ((java.util.ArrayList) kotlin.collections.CollectionsKt.toCollection(v2_1, new java.util.ArrayList()));
    }

    public final com.yunke.helper.ui.notificationAuto.entity.NotificationEntity getMessageType(android.service.notification.StatusBarNotification p14)
    {
        String v3_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "sbn");
        com.yunke.util.LogUtils v1_1 = p14.getNotification().tickerText;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "sbn.notification.tickerText");
        StringBuilder v0_1 = kotlin.text.StringsKt.split$default(v1_1, new String[] {":"}), 0, 0, 6, 0);
        com.yunke.util.LogUtils v1_0 = com.yunke.util.LogUtils.a;
        com.yunke.helper.ui.notificationAuto.entity.NotificationEntity v2_1 = new StringBuilder();
        v2_1.append("sbn.user");
        v2_1.append(v0_1);
        v1_0.c(v2_1.toString());
        com.yunke.helper.ui.notificationAuto.entity.NotificationEntity v2_4 = new com.yunke.helper.ui.notificationAuto.entity.NotificationEntity();
        String v3_7 = p14.getNotification();
        String v4_1 = 0;
        if (v3_7 == null) {
            v3_8 = 0;
        } else {
            v3_8 = v3_7.extras;
        }
        v2_4.setSendTime(com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K()));
        String v14_32 = new androidx.core.app.NotificationCompat$CarExtender(p14.getNotification()).getUnreadConversation();
        Integer v6_0 = "";
        if (v14_32 == null) {
            String v14_34;
            com.yunke.util.j.d("---当前开关没开---");
            if (v3_8 == null) {
                v14_34 = 0;
            } else {
                v14_34 = v3_8.getString("android.title", "");
            }
            String v14_41;
            String v10_8 = new StringBuilder();
            v10_8.append("当前开关没开--");
            v10_8.append(v14_34);
            v1_0.c(v10_8.toString());
            String v14_39 = kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString();
            String v10_10 = new StringBuilder();
            v10_10.append("split1[0].trim()--");
            v10_10.append(v14_39);
            v1_0.c(v10_10.toString());
            if (v3_8 == null) {
                v14_41 = 0;
            } else {
                v14_41 = v3_8.getString("android.title", "");
            }
            v2_4.setTitle(kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString());
            if (!kotlin.text.StringsKt.equals$default(v14_41, kotlin.text.StringsKt.trim(((String) v0_1.get(int v8))).toString(), 0, 2, 0)) {
                v6_0 = v14_41;
            }
            String v14_2;
            v2_4.setGorupName(v6_0);
            if (!kotlin.text.StringsKt.equals$default(v14_41, kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString(), 0, 2, 0)) {
                v14_2 = Integer.valueOf(2);
            } else {
                v14_2 = Integer.valueOf(1);
            }
            v2_4.setType(v14_2);
            v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
        } else {
            String v10_1;
            String v10_0 = v14_32.getMessages();
            if (v10_0 == null) {
                v10_1 = 1;
            } else {
                v10_1 = v10_0.length;
            }
            String v14_8;
            v1_0.c(com.yunke.util.GsonUtils.a.d(v14_32.getMessages()));
            String v14_7 = v14_32.getMessages();
            if (v14_7 == null) {
                v14_8 = 0;
            } else {
                v14_8 = v14_7[(v10_1 - 1)];
            }
            if (!kotlin.text.StringsKt.equals$default(v14_8, kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString(), 0, 2, 0)) {
                v1_0.c("两根本不一样----");
                v2_4.setType(Integer.valueOf(2));
            } else {
                v1_0.c("两个相等----");
                v2_4.setType(Integer.valueOf(1));
            }
            String v14_14 = v2_4.getType();
            if ((v14_14 == null) || (v14_14.intValue() != 1)) {
                v2_4.setTitle(kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString());
                if (v3_8 != null) {
                    v4_1 = v3_8.getString("android.title", "");
                }
                v2_4.setGorupName(v4_1);
                v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
            } else {
                if (v3_8 != null) {
                    v4_1 = v3_8.getString("android.title", "");
                }
                v2_4.setTitle(v4_1);
                v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
            }
        }
        String v14_29 = com.yunke.util.GsonUtils.a.d(v2_4);
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("entity: ");
        v0_3.append(v14_29);
        v1_0.c(v0_3.toString());
        return v2_4;
    }

    public final com.yunke.helper.ui.notificationAuto.entity.NotificationEntity getMessageTypeWithAppInfo(android.service.notification.StatusBarNotification p13, com.yunke.helper.service.AppInstanceInfo p14)
    {
        int v3_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "sbn");
        com.yunke.util.LogUtils v1_1 = p13.getNotification().tickerText;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "sbn.notification.tickerText");
        String v0_1 = kotlin.text.StringsKt.split$default(v1_1, new String[] {":"}), 0, 0, 6, 0);
        com.yunke.util.LogUtils v1_0 = com.yunke.util.LogUtils.a;
        com.yunke.helper.ui.notificationAuto.entity.NotificationEntity v2_1 = new StringBuilder();
        v2_1.append("sbn.user");
        v2_1.append(v0_1);
        v1_0.c(v2_1.toString());
        com.yunke.helper.ui.notificationAuto.entity.NotificationEntity v2_4 = new com.yunke.helper.ui.notificationAuto.entity.NotificationEntity();
        int v3_2 = p13.getNotification();
        String v4_1 = 0;
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.extras;
        }
        v2_4.setSendTime(com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K()));
        if (p14 != null) {
            v2_4.setCloneUserId(p14.k());
            v2_4.setCloneApp((p14.l() ^ 1));
            v2_4.setInstanceIdentifier(p14.h());
            StringBuilder v14_16 = p14.k();
            Integer v6_6 = v2_4.isCloneApp();
            int v7_1 = new StringBuilder();
            v7_1.append("设置应用实例信息 - 用户ID: ");
            v7_1.append(v14_16);
            v7_1.append(", 是否分身: ");
            v7_1.append(v6_6);
            v1_0.c(v7_1.toString());
        }
        String v13_34 = new androidx.core.app.NotificationCompat$CarExtender(p13.getNotification()).getUnreadConversation();
        Integer v6_1 = "";
        if (v13_34 == null) {
            String v13_36;
            com.yunke.util.j.d("---当前开关没开---");
            if (v3_3 == 0) {
                v13_36 = 0;
            } else {
                v13_36 = v3_3.getString("android.title", "");
            }
            String v13_2;
            String v9_8 = new StringBuilder();
            v9_8.append("当前开关没开--");
            v9_8.append(v13_36);
            v1_0.c(v9_8.toString());
            String v13_41 = kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString();
            String v9_10 = new StringBuilder();
            v9_10.append("split1[0].trim()--");
            v9_10.append(v13_41);
            v1_0.c(v9_10.toString());
            if (v3_3 == 0) {
                v13_2 = 0;
            } else {
                v13_2 = v3_3.getString("android.title", "");
            }
            v2_4.setTitle(kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString());
            if (!kotlin.text.StringsKt.equals$default(v13_2, kotlin.text.StringsKt.trim(((String) v0_1.get(int v8_1))).toString(), 0, 2, 0)) {
                v6_1 = v13_2;
            }
            String v13_4;
            v2_4.setGorupName(v6_1);
            if (!kotlin.text.StringsKt.equals$default(v13_2, kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString(), 0, 2, 0)) {
                v13_4 = Integer.valueOf(2);
            } else {
                v13_4 = Integer.valueOf(1);
            }
            v2_4.setType(v13_4);
            v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
        } else {
            String v9_1;
            String v9_0 = v13_34.getMessages();
            if (v9_0 == null) {
                v9_1 = 1;
            } else {
                v9_1 = v9_0.length;
            }
            String v13_10;
            v1_0.c(com.yunke.util.GsonUtils.a.d(v13_34.getMessages()));
            String v13_9 = v13_34.getMessages();
            if (v13_9 == null) {
                v13_10 = 0;
            } else {
                v13_10 = v13_9[(v9_1 - 1)];
            }
            if (!kotlin.text.StringsKt.equals$default(v13_10, kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString(), 0, 2, 0)) {
                v1_0.c("两根本不一样----");
                v2_4.setType(Integer.valueOf(2));
            } else {
                v1_0.c("两个相等----");
                v2_4.setType(Integer.valueOf(1));
            }
            String v13_16 = v2_4.getType();
            if ((v13_16 == null) || (v13_16.intValue() != 1)) {
                v2_4.setTitle(kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString());
                if (v3_3 != 0) {
                    v4_1 = v3_3.getString("android.title", "");
                }
                v2_4.setGorupName(v4_1);
                v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
            } else {
                if (v3_3 != 0) {
                    v4_1 = v3_3.getString("android.title", "");
                }
                v2_4.setTitle(v4_1);
                v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
            }
        }
        String v13_31 = com.yunke.util.GsonUtils.a.d(v2_4);
        StringBuilder v14_15 = new StringBuilder();
        v14_15.append("entity (with app info): ");
        v14_15.append(v13_31);
        v1_0.c(v14_15.toString());
        return v2_4;
    }

    public final com.yunke.common.net.request.AutoReplyMatchingContentBody getPushBody(String p4, String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "word");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "list");
        com.yunke.common.net.request.AutoReplyMatchingContentBody v0_4 = new com.yunke.common.net.request.AutoReplyMatchingContentBody();
        v0_4.setNickName(p5);
        v0_4.setContent(p4);
        java.util.ArrayList v4_2 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p6.iterator();
        while (v5_1.hasNext()) {
            int v6_3 = ((com.yunke.repository.db.table.AutoReplyReplyContentModel) v5_1.next());
            com.yunke.common.net.request.AutoReplyMsgsBody v1_1 = new com.yunke.common.net.request.AutoReplyMsgsBody();
            v1_1.setReplyId(v6_3.getPid());
            v1_1.setKeyword(v6_3.getKey());
            v1_1.setMatchMode(v6_3.getMatchModel());
            v4_2.add(v1_1);
        }
        v0_4.setMsgs(v4_2);
        return v0_4;
    }

    public final com.yunke.helper.ui.notificationAuto.entity.TiktokNotificationEntity getTiktokMessageType(android.service.notification.StatusBarNotification p11)
    {
        StringBuilder v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "sbn");
        StringBuilder v0_4 = p11.getNotification();
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.extras;
        }
        int v3_0;
        if (v0_5 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v0_5.getString("android.title", "");
        }
        int v4_0;
        if (v0_5 == null) {
            v4_0 = 0;
        } else {
            v4_0 = v0_5.getString("android.text", "");
        }
        StringBuilder v0_2;
        if (v4_0 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = kotlin.text.StringsKt.split$default(v4_0, new String[] {":"}), 0, 0, 6, 0);
        }
        com.yunke.helper.ui.notificationAuto.entity.TiktokNotificationEntity v2_1 = new com.yunke.helper.ui.notificationAuto.entity.TiktokNotificationEntity();
        if ((v0_2 != null) && (v0_2.size() >= 2)) {
            String v1_2;
            com.yunke.util.LogUtils v5_2 = com.yunke.util.LogUtils.a;
            String v7_2 = new StringBuilder();
            v7_2.append("sbn.user");
            v7_2.append(v0_2);
            v5_2.c(v7_2.toString());
            if (!kotlin.text.StringsKt.contains$default(v4_0, "私信了你:", 0, 2, 0)) {
                v1_2 = -1;
            } else {
                v1_2 = 1;
            }
            v2_1.setSendTime(com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K()));
            if (new androidx.core.app.NotificationCompat$CarExtender(p11.getNotification()).getUnreadConversation() == null) {
                com.yunke.util.j.d("---当前开关没开---");
                v2_1.setTitle(v3_0);
                v2_1.setType(Integer.valueOf(v1_2));
                v2_1.setMessage(kotlin.text.StringsKt.trim(((String) v0_2.get(1))).toString());
            } else {
                v2_1.setType(Integer.valueOf(v1_2));
                v2_1.setTitle(v3_0);
                v2_1.setMessage(kotlin.text.StringsKt.trim(((String) v0_2.get(1))).toString());
            }
            String v11_16 = com.yunke.util.GsonUtils.a.d(v2_1);
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append("entity: ");
            v0_7.append(v11_16);
            v5_2.c(v0_7.toString());
        }
        return v2_1;
    }

    public final com.yunke.helper.ui.notificationAuto.entity.NotificationEntity getWindowMessageType(android.service.notification.StatusBarNotification p9)
    {
        String v9_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "sbn");
        com.yunke.util.LogUtils v1_1 = p9.getNotification().tickerText;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "sbn.notification.tickerText");
        StringBuilder v0_1 = kotlin.text.StringsKt.split$default(v1_1, new String[] {":"}), 0, 0, 6, 0);
        com.yunke.util.LogUtils v1_0 = com.yunke.util.LogUtils.a;
        com.yunke.helper.ui.notificationAuto.entity.NotificationEntity v2_1 = new StringBuilder();
        v2_1.append("sbn.user");
        v2_1.append(v0_1);
        v1_0.c(v2_1.toString());
        com.yunke.helper.ui.notificationAuto.entity.NotificationEntity v2_4 = new com.yunke.helper.ui.notificationAuto.entity.NotificationEntity();
        String v9_1 = p9.getNotification();
        if (v9_1 == null) {
            v9_2 = 0;
        } else {
            v9_2 = v9_1.extras;
        }
        String v9_3;
        v2_4.setSendTime(com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K()));
        String v4_3 = "";
        if (v9_2 == null) {
            v9_3 = 0;
        } else {
            v9_3 = v9_2.getString("android.title", "");
        }
        v2_4.setTitle(kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString());
        if (!kotlin.text.StringsKt.equals$default(v9_3, kotlin.text.StringsKt.trim(((String) v0_1.get(int v5_2))).toString(), 0, 2, 0)) {
            v4_3 = v9_3;
        }
        String v9_5;
        v2_4.setGorupName(v4_3);
        if (!kotlin.text.StringsKt.equals$default(v9_3, kotlin.text.StringsKt.trim(((String) v0_1.get(0))).toString(), 0, 2, 0)) {
            v9_5 = Integer.valueOf(2);
        } else {
            v9_5 = Integer.valueOf(1);
        }
        v2_4.setType(v9_5);
        v2_4.setMessage(kotlin.text.StringsKt.trim(((String) v0_1.get(1))).toString());
        String v9_11 = com.yunke.util.GsonUtils.a.d(v2_4);
        StringBuilder v0_6 = new StringBuilder();
        v0_6.append("entity: ");
        v0_6.append(v9_11);
        v1_0.c(v0_6.toString());
        return v2_4;
    }

    public final com.yunke.common.net.entity.AutoReplyCountEntity getWindowsReplyEntity()
    {
        int v0_4 = com.yunke.common.utils.b0.h("key_window_notification_reply", "");
        Class v2_3 = new StringBuilder();
        v2_3.append("---string--");
        v2_3.append(v0_4);
        com.yunke.util.LogUtils.a.c(v2_3.toString());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "string");
        if (v0_4.length() <= 0) {
            return 0;
        } else {
            return ((com.yunke.common.net.entity.AutoReplyCountEntity) com.yunke.util.GsonUtils.a.a(v0_4, com.yunke.common.net.entity.AutoReplyCountEntity));
        }
    }

    public final com.yunke.helper.ui.notificationAuto.entity.TiktokNotificationEntity getXHSMessageType(android.service.notification.StatusBarNotification p18)
    {
        com.yunke.util.LogUtils v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "sbn");
        com.yunke.util.LogUtils v0_2 = p18.getNotification();
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.extras;
        }
        androidx.core.app.NotificationCompat$CarExtender v5_0;
        if (v0_3 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v0_3.getString("android.title", "");
        }
        com.yunke.util.LogUtils v0_1;
        if (v0_3 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_3.getString("android.text", "");
        }
        com.yunke.helper.ui.notificationAuto.entity.TiktokNotificationEntity v3_1 = new com.yunke.helper.ui.notificationAuto.entity.TiktokNotificationEntity();
        if ((!android.text.TextUtils.isEmpty(v5_0)) && ((v5_0 != null) && ((!android.text.TextUtils.isEmpty(v0_1)) && (v0_1 != null)))) {
            StringBuilder v2_1;
            if (!kotlin.text.StringsKt.contains$default(v5_0, "私信你", 0, 2, 0)) {
                v2_1 = -1;
            } else {
                v2_1 = 1;
            }
            String v4_6 = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(v5_0, "私信你", "", 0, 4, 0), " ", "", 0, 4, 0);
            v3_1.setSendTime(com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K()));
            if (new androidx.core.app.NotificationCompat$CarExtender(p18.getNotification()).getUnreadConversation() == null) {
                com.yunke.util.j.d("---当前开关没开---");
                v3_1.setTitle(v4_6);
                v3_1.setType(Integer.valueOf(v2_1));
                v3_1.setMessage(v0_1);
            } else {
                v3_1.setType(Integer.valueOf(v2_1));
                v3_1.setTitle(v4_6);
                v3_1.setMessage(v0_1);
            }
            String v1_7 = com.yunke.util.GsonUtils.a.d(v3_1);
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("entity: ");
            v2_4.append(v1_7);
            com.yunke.util.LogUtils.a.c(v2_4.toString());
        }
        return v3_1;
    }

    public final boolean hasMatchingWords(String p3, com.yunke.repository.db.table.AutoReplySelectModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "words");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keyword");
        if (!android.text.TextUtils.isEmpty(p4.getMessage())) {
            if ((!this.getAccurateWords(p3, p4.getAccurateWords())) && (!this.getFuzzWords(p3, p4.getFuzzyWords()))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final int isSendTime(com.yunke.common.net.entity.AutoReplyCountEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        if ((p3.getCustomReply() == null) || (!com.yunke.common.utils.e.t(p3.getCustomReply().getStartTime(), p3.getCustomReply().getEndTime()))) {
            if ((p3.getDefaultReply() == null) || (!com.yunke.common.utils.e.t(p3.getDefaultReply().getStartTime(), p3.getDefaultReply().getEndTime()))) {
                return -1;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final void matchingVoiceKeywords(android.content.Context p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        if (!android.text.TextUtils.isEmpty(p9)) {
            com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil v0_7 = new StringBuilder();
            v0_7.append("---语音关键词匹配，消息：");
            v0_7.append(p8);
            v0_7.append("--备注名：");
            v0_7.append(p9);
            com.yunke.util.j.d(v0_7.toString());
            if (!android.text.TextUtils.isEmpty(p8)) {
                com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil v0_4 = com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil.a;
                if (p8 == 0) {
                    p8 = "";
                }
                int v8_1 = v0_4.e(p8);
                boolean v1_1 = com.yunke.util.LogUtils.a;
                StringBuilder v2_0 = com.yunke.util.GsonUtils.a;
                String v3_0 = v2_0.d(v8_1);
                String v4_1 = new StringBuilder();
                v4_1.append("voiceMsgs---");
                v4_1.append(v3_0);
                v1_1.c(v4_1.toString());
                if (v8_1 != 0) {
                    StringBuilder v2_1 = v2_0.d(v8_1);
                    String v3_3 = new StringBuilder();
                    v3_3.append("---语音关键词匹配，匹配到的下载内容--");
                    v3_3.append(v2_1);
                    com.yunke.util.j.d(v3_3.toString());
                }
                if ((v8_1 == 0) || (android.text.TextUtils.isEmpty(v8_1.getContent()))) {
                    v1_1.c("---当前异常，不满足---");
                    com.yunke.util.j.d("---语音关键词匹配，当前异常，不满足--");
                } else {
                    StringBuilder v2_6 = new StringBuilder();
                    v2_6.append("---当前执行状态---TaskId.get().voiceForwarding--");
                    v2_6.append(com.yunke.helper.task.TaskId.get().voiceForwarding);
                    com.yunke.util.j.d(v2_6.toString());
                    if (com.yunke.helper.task.TaskId.get().voiceForwarding) {
                        v0_4.a(p9, v8_1);
                        if (com.yunke.helper.task.TaskId.get().mCurrentId == -1) {
                            com.yunke.util.j.d("---Y有可能是卡住了，直接初始化一下---");
                            com.yunke.helper.task.TaskId.get().voiceForwarding = 0;
                            return;
                        }
                    } else {
                        v0_4.b(p7, p9, v8_1);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final kotlin.Triple matchingWindowsReplyKeyWords(com.yunke.common.net.entity.AutoReplyCountEntity p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "content");
        kotlin.Triple v9_7 = p9.getCustomReply();
        if (v9_7 != null) {
            String v1_12 = v9_7.getKeywords();
            if ((v1_12 != null) && (!v1_12.isEmpty())) {
                String v1_1 = v9_7.getKeywords();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "customReply.keywords");
                com.yunke.helper.ui.notificationAuto.NotificationUtil v3_1 = new java.util.ArrayList();
                String v1_2 = v1_1.iterator();
                while (v1_2.hasNext()) {
                    int v4_4 = v1_2.next();
                    if (((com.yunke.common.net.entity.KeywordsReplyEntity) v4_4).getMatchMode() == 2) {
                        v3_1.add(v4_4);
                    }
                }
                String v1_4 = new java.util.ArrayList();
                com.yunke.helper.ui.notificationAuto.NotificationUtil v3_2 = v3_1.iterator();
                while(true) {
                    java.util.List v7 = 0;
                    if (!v3_2.hasNext()) {
                        break;
                    }
                    int v4_3 = ((com.yunke.common.net.entity.KeywordsReplyEntity) v3_2.next()).getKeyword();
                    if (v4_3 != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "keyword");
                        v7 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.parseListString(v4_3);
                    }
                    if (v7 == null) {
                        v7 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    kotlin.collections.CollectionsKt.addAll(v1_4, v7);
                }
                String v1_5 = v1_4.iterator();
                while (v1_5.hasNext()) {
                    com.yunke.helper.ui.notificationAuto.NotificationUtil v3_9 = ((String) v1_5.next());
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_9, p10)) {
                        return new kotlin.Triple(Boolean.TRUE, v3_9, "");
                    }
                }
                kotlin.Triple v9_5 = v9_7.getKeywords();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "customReply.keywords");
                String v1_7 = new java.util.ArrayList();
                kotlin.Triple v9_6 = v9_5.iterator();
                while (v9_6.hasNext()) {
                    java.util.List v2_9 = v9_6.next();
                    if (((com.yunke.common.net.entity.KeywordsReplyEntity) v2_9).getMatchMode() == 1) {
                        v1_7.add(v2_9);
                    }
                }
                kotlin.Triple v9_9 = new java.util.ArrayList();
                String v1_8 = v1_7.iterator();
                while (v1_8.hasNext()) {
                    java.util.List v2_8;
                    java.util.List v2_7 = ((com.yunke.common.net.entity.KeywordsReplyEntity) v1_8.next()).getKeyword();
                    if (v2_7 == null) {
                        v2_8 = 0;
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "keyword");
                        v2_8 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.parseListString(v2_7);
                    }
                    if (v2_8 == null) {
                        v2_8 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    kotlin.collections.CollectionsKt.addAll(v9_9, v2_8);
                }
                kotlin.Triple v9_10 = v9_9.iterator();
                while (v9_10.hasNext()) {
                    String v1_11 = ((String) v9_10.next());
                    if (kotlin.text.StringsKt.contains$default(p10, v1_11, 0, 2, 0)) {
                        return new kotlin.Triple(Boolean.TRUE, "", v1_11);
                    }
                }
            }
        }
        return new kotlin.Triple(Boolean.FALSE, "", "");
    }

    public final java.util.List parseListString(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "raw");
        String v1 = kotlin.text.StringsKt.removeSuffix(kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.trim(p8).toString(), "["), "]");
        char[] v2 = new char[1];
        v2[0] = 44;
        return kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.text.StringsKt.splitToSequence$default(v1, v2, 0, 0, 6, 0), com.yunke.helper.ui.notificationAuto.NotificationUtil$parseListString$1.a), com.yunke.helper.ui.notificationAuto.NotificationUtil$parseListString$2.a));
    }

    public final void refreshNotificationReply(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        android.content.Intent v0_2 = new android.content.Intent(p4, com.yunke.helper.service.BackgroundService);
        v0_2.putExtra("type", "window_notification_reply");
        p4.startService(v0_2);
        return;
    }

    public final void setSendFriends(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "note");
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.repository.db.dao.AutoSendFriendsDao v3_1 = com.yunke.repository.db.AppDB.Companion.get(p3).getAutoSendFriendsDao();
            String v0_2 = com.yunke.login.m1.a().userId;
            if (v0_2 == null) {
                v0_2 = "";
            }
            v3_1.autoSendFriendsUpdateFriend(v0_2, new java.util.Date(), p4);
        }
        return;
    }

    public final void updateNotificationReply(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        android.content.Intent v0_2 = new android.content.Intent(p4, com.yunke.helper.service.BackgroundService);
        v0_2.putExtra("type", "wxz_update_auto_reply");
        p4.startService(v0_2);
        return;
    }
}
