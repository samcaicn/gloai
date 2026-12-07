package com.yunke.helper.ui.notificationAuto;
public final class AutoVoiceDataUtil {
    public static final com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil a;
    public static final int b;

    static AutoVoiceDataUtil()
    {
        com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil.a = new com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil();
        return;
    }

    private AutoVoiceDataUtil()
    {
        return;
    }

    private final com.yunke.helper.task.data.r0 d()
    {
        String v0_3 = com.yunke.common.utils.b0.h("key_voice_cancel_task", "");
        if ((v0_3 != null) && (v0_3.length() != 0)) {
            String v0_1 = new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil$getVoiceCancel$list$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(\n       …}.type,\n                )");
            String v0_2 = ((java.util.List) v0_1);
            if (!v0_2.isEmpty()) {
                com.yunke.helper.task.data.r0 v2_3 = ((com.yunke.helper.task.data.r0) kotlin.collections.CollectionsKt.removeLast(v0_2));
                com.yunke.util.GsonUtils v3_4 = new StringBuilder();
                v3_4.append("---获取最后一个数据，当前还剩下");
                v3_4.append(v0_2);
                v3_4.append("条数据");
                com.yunke.util.j.d(v3_4.toString());
                com.yunke.common.utils.b0.s("key_voice_cancel_task", com.yunke.util.GsonUtils.a.d(v0_2));
                return v2_3;
            }
        }
        return 0;
    }

    public final void a(String p7, com.yunke.common.net.entity.VoiceMsgs p8)
    {
        if ((p7 != null) && (p7.length() != 0)) {
            if (p8 != null) {
                com.yunke.util.GsonUtils v0_1 = com.yunke.util.GsonUtils.a;
                java.util.ArrayList v1_3 = v0_1.d(p8);
                java.util.Collection v2_8 = new StringBuilder();
                v2_8.append("---添加缓存---");
                v2_8.append(v1_3);
                com.yunke.util.j.d(v2_8.toString());
                java.util.ArrayList v1_2 = new java.util.ArrayList();
                java.util.Collection v2_1 = com.yunke.common.utils.b0.h("key_voice_cancel_task", "");
                if ((v2_1 != null) && (v2_1.length() != 0)) {
                    java.util.Collection v2_2 = new com.google.gson.Gson().fromJson(v2_1, new com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil$addVoiceCancel$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "Gson().fromJson(\n       …}.type,\n                )");
                    v1_2.addAll(((java.util.Collection) v2_2));
                }
                java.util.Collection v2_5 = new com.yunke.helper.task.data.r0();
                v2_5.d(p7);
                v2_5.c(p8);
                v1_2.add(v2_5);
                String v7_1 = v0_1.d(v1_2);
                StringBuilder v8_2 = new StringBuilder();
                v8_2.append("----所有的数据---");
                v8_2.append(v7_1);
                com.yunke.util.j.d(v8_2.toString());
                com.yunke.common.utils.b0.s("key_voice_cancel_task", v0_1.d(v1_2));
            } else {
                return;
            }
        }
        return;
    }

    public final void b(android.content.Context p5, String p6, com.yunke.common.net.entity.VoiceMsgs p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "voice");
        com.yunke.helper.task.TaskId.get().voiceForwarding = 1;
        com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil$downloadAndStartTask$1 v1_0 = com.yunke.util.GsonUtils.a.d(p7);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("---下载执行对象--name");
        v2_1.append(p6);
        v2_1.append("--");
        v2_1.append(v1_0);
        com.yunke.util.j.d(v2_1.toString());
        int v6_4 = new java.util.ArrayList();
        v6_4.add(new com.yunke.common.net.entity.DownloadModel(p7.getContent(), "voice"));
        if (v6_4.isEmpty()) {
            com.yunke.util.j.d("---没有获取到下载内容--结束");
            com.yunke.helper.task.TaskId.get().voiceForwarding = 0;
            return;
        } else {
            com.yunke.helper.task.TaskId v0_2;
            if (p5 != null) {
                v0_2 = p5;
            } else {
                v0_2 = com.yunke.helper.UiApp.mContext;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "context ?: UiApp.mContext");
            com.yunke.service.DownloadResourcesService.e.e(v0_2, v6_4, new com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil$downloadAndStartTask$1(p5));
            return;
        }
    }

    public final com.yunke.common.net.entity.VoiceMsgs c(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "message");
        com.yunke.util.j.d("---getReplyMessage---");
        StringBuilder v0_7 = com.yunke.common.utils.b0.h("key_voice_keyword", "");
        if (v0_7 != null) {
            StringBuilder v0_2 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v0_7, new com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil$getReplyMessage$keywordList$1().getType()));
            if ((v0_2 != null) && (!v0_2.isEmpty())) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "keywordList");
                com.yunke.common.net.entity.VoiceKeyWordListEntity v3_6 = new java.util.ArrayList();
                StringBuilder v0_4 = v0_2.iterator();
                while (v0_4.hasNext()) {
                    com.yunke.common.net.entity.VoiceMsgs v4_4 = v0_4.next();
                    java.util.Iterator v7_4 = ((com.yunke.common.net.entity.VoiceKeyWordListEntity) v4_4);
                    String v8_5 = v7_4.getMsgs();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "it.msgs");
                    if ((!v8_5.isEmpty()) && (((com.yunke.common.net.entity.VoiceMsgs) v7_4.getMsgs().get(0)).getType() == 1)) {
                        v3_6.add(v4_4);
                    }
                }
                StringBuilder v0_5 = v3_6.iterator();
                while (v0_5.hasNext()) {
                    com.yunke.common.net.entity.VoiceKeyWordListEntity v3_9 = ((com.yunke.common.net.entity.VoiceKeyWordListEntity) v0_5.next());
                    com.yunke.common.net.entity.VoiceMsgs v4_3 = ((com.yunke.common.net.entity.VoiceMsgs) v3_9.getMsgs().get(0));
                    java.util.Iterator v7_1 = v3_9.getKeywords();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "entity.keywords");
                    java.util.Iterator v7_2 = v7_1.iterator();
                    while (v7_2.hasNext()) {
                        boolean v9_2;
                        String v8_4 = ((String) v7_2.next());
                        boolean v9_0 = v3_9.getMatchMode();
                        if (v9_0 == 1) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "keyword");
                            v9_2 = kotlin.text.StringsKt.contains$default(p12, v8_4, 0, 2, 0);
                        } else {
                            if (v9_0 == 2) {
                                v9_2 = kotlin.jvm.internal.Intrinsics.areEqual(p12, v8_4);
                            } else {
                                v9_2 = 0;
                            }
                        }
                        if (v9_2) {
                            String v12_2;
                            if (v3_9.getMatchMode() != 1) {
                                v12_2 = "精准匹配";
                            } else {
                                v12_2 = "模糊匹配";
                            }
                            StringBuilder v0_9 = new StringBuilder();
                            v0_9.append("匹配到的关键词: ");
                            v0_9.append(v8_4);
                            v0_9.append("，匹配方式: ");
                            v0_9.append(v12_2);
                            com.yunke.util.j.d(v0_9.toString());
                            return v4_3;
                        }
                    }
                }
                com.yunke.util.j.d("当前托管中，未找到匹配的回复内容");
                return 0;
            } else {
                com.yunke.util.j.d("当前托管中，未找到匹配的回复内容");
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.common.net.entity.VoiceMsgs e(String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "message");
        String v0_8 = com.yunke.util.LogUtils.a;
        com.yunke.common.net.entity.VoiceKeyWordListEntity v1_5 = new StringBuilder();
        v1_5.append("---getVoiceUrl----");
        v1_5.append(p12);
        v0_8.c(v1_5.toString());
        com.yunke.common.net.entity.VoiceKeyWordListEntity v1_1 = com.yunke.common.utils.b0.h("key_voice_keyword", "");
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            com.yunke.common.net.entity.VoiceKeyWordListEntity v1_3 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(v1_1, new com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil$getVoiceUrl$keyWordListEntity$1().getType()));
            v0_8.c(com.yunke.util.GsonUtils.a.d(v1_3));
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "keyWordListEntity");
                String v0_11 = v1_3.iterator();
                while (v0_11.hasNext()) {
                    com.yunke.common.net.entity.VoiceKeyWordListEntity v1_8 = ((com.yunke.common.net.entity.VoiceKeyWordListEntity) v0_11.next());
                    String v4_4 = new StringBuilder();
                    v4_4.append("当前--entity--");
                    v4_4.append(v1_8);
                    com.yunke.util.LogUtils.a.c(v4_4.toString());
                    String v2_10 = v1_8.getKeywords();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "it.keywords");
                    String v2_11 = v2_10.iterator();
                    while (v2_11.hasNext()) {
                        String v4_9 = ((String) v2_11.next());
                        if ((v1_8.getMsgs() == null) || (v1_8.getMsgs().size() <= 0)) {
                            com.yunke.util.j.d("当前key的回复内容有问题-----");
                        } else {
                            com.yunke.common.net.entity.VoiceMsgs v5_6 = ((com.yunke.common.net.entity.VoiceMsgs) v1_8.getMsgs().get(0));
                            com.yunke.util.LogUtils v7 = com.yunke.util.LogUtils.a;
                            String v8_2 = com.yunke.util.GsonUtils.a.d(v5_6);
                            int v9_1 = new StringBuilder();
                            v9_1.append("----第一个回复内容--");
                            v9_1.append(v8_2);
                            v7.c(v9_1.toString());
                            if (v1_8.getMatchMode() != 1) {
                                if (v1_8.getMatchMode() == 2) {
                                    com.yunke.util.j.d("---当前的匹配方式--精准匹配");
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(p12, v4_9)) {
                                        String v12_2 = new StringBuilder();
                                        v12_2.append("---语音关键词匹配，精准匹配到的key--");
                                        v12_2.append(v4_9);
                                        com.yunke.util.j.d(v12_2.toString());
                                        return v5_6;
                                    }
                                }
                            } else {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "key");
                                if (kotlin.text.StringsKt.contains$default(p12, v4_9, 0, 2, 0)) {
                                    String v0_3 = new StringBuilder();
                                    v0_3.append("---语音关键词匹配，模糊匹配到的key--");
                                    v0_3.append(v4_9);
                                    com.yunke.util.j.d(v0_3.toString());
                                    String v0_6 = new StringBuilder();
                                    v0_6.append("---当前内容---");
                                    v0_6.append(p12);
                                    v0_6.append("---key--");
                                    v0_6.append(v1_8);
                                    v7.c(v0_6.toString());
                                    return v5_6;
                                }
                            }
                        }
                    }
                }
            }
        }
        com.yunke.util.LogUtils.a.c("---getVoiceUrl----当前没有内容--");
        return 0;
    }

    public final void f()
    {
        com.yunke.util.j.d("---startCancelVoice---");
        com.yunke.helper.task.TaskId v0_2 = this.d();
        if (v0_2 == null) {
            com.yunke.util.j.d("---当前已经全部执行完毕--");
            com.yunke.helper.task.TaskId.get().voiceForwarding = 0;
            return;
        } else {
            int v1_1 = com.yunke.util.GsonUtils.a.d(v0_2);
            int v2_1 = new StringBuilder();
            v2_1.append("---还有待执行任务--");
            v2_1.append(v1_1);
            com.yunke.util.j.d(v2_1.toString());
            int v1_3 = v0_2.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "voiceCancel.getmName()");
            com.yunke.helper.task.TaskId v0_1 = v0_2.a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "voiceCancel.msgs");
            this.b(0, v1_3, v0_1);
            return;
        }
    }
}
