package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryUtil {
    public static final com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil a;
    public static final int b;

    static ScriptLibraryUtil()
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a = new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil();
        return;
    }

    private ScriptLibraryUtil()
    {
        return;
    }

    public static synthetic java.util.List h(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil p0, android.content.Context p1, String p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 100;
        }
        return p0.g(p1, p2, p3, p4);
    }

    public static synthetic void l(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil p0, android.app.Activity p1, com.yunke.common.net.entity.ScriptLibraryEntity p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.k(p1, p2, p3, p4);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil p0, java.util.List p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.n(p1, p2);
        return;
    }

    public final void a(android.content.Context p14, String p15, String p16, java.util.List p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "id");
        String v5_1 = p16;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "contents");
        com.yunke.repository.db.dao.ScriptLibraryDao v14_1 = com.yunke.repository.db.AppDB.Companion.get(p14);
        java.util.Date v8_1 = new java.util.Date();
        if (!p17.isEmpty()) {
            Object v2_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p17, 10));
            com.yunke.repository.db.dao.ScriptLibraryDao v0_1 = p17.iterator();
            while (v0_1.hasNext()) {
                v2_5.add(new com.yunke.repository.db.table.ScriptLibraryKeysModel(0, v5_1, p15, ((String) v0_1.next()), v8_1, v8_1, 1, 0));
                v5_1 = p16;
            }
            v14_1.getScriptLibraryDao().insertKeys(v2_5);
        }
        if (!p18.isEmpty()) {
            com.yunke.repository.db.dao.ScriptLibraryDao v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p18, 10));
            java.util.Iterator v1_1 = p18.iterator();
            while (v1_1.hasNext()) {
                v0_5.add(new com.yunke.repository.db.table.ScriptLibraryContentModel(0, p16, p15, ((String) v1_1.next()), v8_1, v8_1, 1, 0));
            }
            v14_1.getScriptLibraryDao().insertContents(v0_5);
        }
        return;
    }

    public final void b(android.content.Context p19, java.util.List p20, String p21)
    {
        String v2_0 = p21;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "entities");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "userId");
        if (!p20.isEmpty()) {
            com.yunke.repository.db.dao.ScriptLibraryDao v11 = com.yunke.repository.db.AppDB.Companion.get(p19).getScriptLibraryDao();
            java.util.Date v5_2 = new java.util.Date();
            java.util.ArrayList v12_1 = new java.util.ArrayList();
            java.util.ArrayList v13_1 = new java.util.ArrayList();
            java.util.ArrayList v14_1 = new java.util.ArrayList();
            java.util.Iterator v15 = p20.iterator();
            while (v15.hasNext()) {
                java.util.Date v4_0;
                com.yunke.common.net.entity.ScriptLibraryEntity v16_1 = ((com.yunke.common.net.entity.ScriptLibraryEntity) v15.next());
                if (android.text.TextUtils.isEmpty(v16_1.getId())) {
                    v4_0 = v5_2;
                } else {
                    int v1_10 = v16_1.getId();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "entity.id");
                    v4_0 = v5_2;
                    v12_1.add(new com.yunke.repository.db.table.ScriptLibraryGroupModel(v1_10, v2_0, "", v4_0, v4_0));
                    com.yunke.repository.db.table.ScriptLibraryContentModel v0_22 = v16_1.getKeywords();
                    if (v0_22 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_22, "keywords");
                        java.util.Iterator v17_0 = v0_22.iterator();
                        while (v17_0.hasNext()) {
                            com.yunke.repository.db.table.ScriptLibraryContentModel v0_4 = ((String) v17_0.next());
                            String v3_1 = v16_1.getId();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.id");
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "keyword");
                            java.util.Date v5_0 = v4_0;
                            v4_0 = v5_0;
                            v13_1.add(new com.yunke.repository.db.table.ScriptLibraryKeysModel(0, p21, v3_1, v0_4, v5_0, v5_0, 1, 0));
                        }
                    }
                    java.util.Iterator v17_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.f(v16_1.getMsgs()).iterator();
                    while (v17_1.hasNext()) {
                        java.util.Date v5_4 = v4_0;
                        java.util.Date v4_3 = ((String) v17_1.next());
                        String v3_0 = v16_1.getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "entity.id");
                        v4_0 = v5_4;
                        v14_1.add(new com.yunke.repository.db.table.ScriptLibraryContentModel(0, p21, v3_0, v4_3, v5_4, v5_4, 1, 0));
                    }
                    v2_0 = p21;
                }
                v5_2 = v4_0;
            }
            v11.batchUpdateScriptLibrary(v12_1, v13_1, v14_1, v2_0);
            com.yunke.repository.db.table.ScriptLibraryContentModel v0_13 = v12_1.size();
            int v1_7 = v13_1.size();
            String v2_5 = v14_1.size();
            String v3_3 = new StringBuilder();
            v3_3.append("---批量更新完成---组数=");
            v3_3.append(v0_13);
            v3_3.append(", 关键词数=");
            v3_3.append(v1_7);
            v3_3.append(", 内容数=");
            v3_3.append(v2_5);
            com.yunke.util.j.c("ScriptLibrary", v3_3.toString());
            return;
        }
        return;
    }

    public final void c(android.app.Activity p13, com.yunke.common.net.entity.ScriptLibraryEntity p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "entity");
        String v14_6 = p14.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_6, "entity.msgs");
        String v0_11 = new java.util.ArrayList();
        String v14_1 = v14_6.iterator();
        while (v14_1.hasNext()) {
            String v1_2 = v14_1.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) v1_2).getType(), "1")) {
                v0_11.add(v1_2);
            }
        }
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        String v14_2 = v0_11.iterator();
        while (v14_2.hasNext()) {
            String v0_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v14_2.next()).getContent();
            String v1_1 = 0;
            if (v0_6 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "content");
                String v0_8 = kotlin.text.StringsKt.trim(v0_6).toString();
                if ((v0_8 != null) && (v0_8.length() > 0)) {
                    v1_1 = v0_8;
                }
            }
            if (v1_1 != null) {
                v3_1.add(v1_1);
            }
        }
        String v14_3 = kotlin.collections.CollectionsKt.joinToString$default(v3_1, "\n", 0, 0, 0, 0, 0, 62, 0);
        if (v14_3.length() != 0) {
            com.blankj.utilcode.util.v.b(v14_3);
            com.yunke.common.util.a.b(p13, "已复制到剪切板");
            return;
        } else {
            com.yunke.common.util.a.b(p13, "当前话术没有可复制的文本内容");
            return;
        }
    }

    public final String d(java.util.ArrayList p7)
    {
        int v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "data");
        StringBuilder v0_1 = 1;
        if ((p7 == null) || (!p7.isEmpty())) {
            int v2_2 = p7.iterator();
            while (v2_2.hasNext()) {
                boolean v3_2 = ((com.yunke.common.net.entity.DownloadModel) v2_2.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getMediaType(), "image")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getMediaType(), "video"))) {
                    v2_0 = 1;
                }
            }
            v2_0 = 0;
        }
        if ((p7 == null) || (!p7.isEmpty())) {
            String v7_1 = p7.iterator();
            while (v7_1.hasNext()) {
                boolean v3_8 = ((com.yunke.common.net.entity.DownloadModel) v7_1.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_8.getMediaType(), "file")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_8.getMediaType(), "voice"))) {
                }
            }
            v0_1 = 0;
        }
        if ((v2_0 == 0) || (v0_1 == null)) {
            if (v0_1 == null) {
                String v7_2 = "相册：话术库";
            } else {
                v7_2 = "下载目录：话术库";
            }
        } else {
            v7_2 = "相册及下载目录：话术库";
        }
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("下载完成，已保存到");
        v0_3.append(v7_2);
        return v0_3.toString();
    }

    public final void e(android.app.Activity p6, com.yunke.common.net.entity.ScriptLibraryEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        com.yunke.service.MarketingMaterialDownloadService$Companion v7_5 = p7.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "entity.msgs");
        com.yunke.service.MarketingMaterialDownloadService$Companion v7_1 = v7_5.iterator();
        while (v7_1.hasNext()) {
            String v1_4 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_1.next());
            com.yunke.common.net.entity.DownloadModel v2_1 = v1_4.getContent();
            if ((v2_1 != null) && (!kotlin.text.StringsKt.isBlank(v2_1))) {
                com.yunke.common.net.entity.DownloadModel v2_3 = v1_4.getType();
                if (v2_3 != null) {
                    String v4_0 = "";
                    switch (v2_3.hashCode()) {
                        case 50:
                            if (v2_3.equals("2")) {
                                v0_3.add(new com.yunke.common.net.entity.DownloadModel(v1_4.getContent(), "image"));
                            }
                            break;
                        case 51:
                            if (v2_3.equals("3")) {
                                v0_3.add(new com.yunke.common.net.entity.DownloadModel(v1_4.getContent(), "video"));
                            }
                            break;
                        case 52:
                        default:
                            break;
                        case 53:
                            if (v2_3.equals("5")) {
                                String v3_4 = v1_4.getContent();
                                String v1_6 = v1_4.getDesc();
                                if (v1_6 != null) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "it.desc ?: \"\"");
                                    v4_0 = v1_6;
                                }
                                v0_3.add(new com.yunke.common.net.entity.DownloadModel(v3_4, "file", v4_0));
                            }
                            break;
                        case 54:
                            if (v2_3.equals("6")) {
                                v0_3.add(new com.yunke.common.net.entity.DownloadModel(v1_4.getContent(), "voice", ""));
                            }
                            break;
                    }
                }
            }
        }
        if (!v0_3.isEmpty()) {
            com.yunke.service.MarketingMaterialDownloadService.d.d(p6, "话术库", v0_3, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$downloadScriptLibrary$2(p6));
            return;
        } else {
            com.yunke.common.util.a.b(p6, "当前话术没有可下载的内容");
            return;
        }
    }

    public final java.util.List f(java.util.List p5)
    {
        if (p5 == null) {
            return kotlin.collections.CollectionsKt.emptyList();
        } else {
            java.util.Iterator v0_2 = new java.util.ArrayList();
            java.util.ArrayList v5_4 = p5.iterator();
            while (v5_4.hasNext()) {
                String v1_6 = v5_4.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) v1_6).getType(), "1")) {
                    v0_2.add(v1_6);
                }
            }
            java.util.ArrayList v5_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_2, 10));
            java.util.Iterator v0_0 = v0_2.iterator();
            while (v0_0.hasNext()) {
                v5_2.add(((com.yunke.common.net.entity.MaterialMsgsEntity) v0_0.next()).getContent());
            }
            return v5_2;
        }
    }

    public final java.util.List g(android.content.Context p10, String p11, String p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "words");
        java.util.Iterator v10_1 = com.yunke.repository.db.AppDB.Companion.get(p10).getScriptLibraryDao();
        String v0_2 = new java.util.LinkedHashMap();
        int v1_0 = 0;
        while(true) {
            java.util.List v2_0 = v10_1.getGroupDetailsByContentOrKey(p11, p12, p13, v1_0);
            java.util.Iterator v3 = v2_0.iterator();
            if (v3.hasNext()) {
                break;
            }
            v1_0 += p13;
            if (v2_0.size() != p13) {
                java.util.Iterator v10_2 = v0_2.values();
                java.util.ArrayList v11_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v10_2, 10));
                java.util.Iterator v10_3 = v10_2.iterator();
                while (v10_3.hasNext()) {
                    int v1_2;
                    java.util.Set v12_5 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult) v10_3.next());
                    String v0_5 = v12_5.g();
                    int v1_1 = v12_5.h();
                    java.util.List v2_2 = 0;
                    if (v1_1 == 0) {
                        v1_2 = 0;
                    } else {
                        v1_2 = kotlin.collections.CollectionsKt.toList(v1_1);
                    }
                    java.util.Set v12_6 = v12_5.f();
                    if (v12_6 != null) {
                        v2_2 = kotlin.collections.CollectionsKt.toList(v12_6);
                    }
                    v11_2.add(new com.yunke.repository.entity.ScriptLibraryResult(v0_5, v1_2, v2_2));
                }
                return v11_2;
            }
        }
        String v4_2 = ((com.yunke.repository.entity.ScriptLibraryRawResult) v3.next());
        java.util.Set v5_0 = v4_2.getGroupId();
        if (!v0_2.containsKey(v5_0)) {
            v0_2.put(v5_0, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult(v5_0, new java.util.LinkedHashSet(), new java.util.LinkedHashSet()));
        }
        String v6_3 = v4_2.getKey();
        if (v6_3 != null) {
            java.util.Set v7_3 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult) v0_2.get(v5_0));
            if (v7_3 != null) {
                java.util.Set v7_4 = v7_3.h();
                if (v7_4 != null) {
                    v7_4.add(v6_3);
                }
            }
        }
        String v4_3 = v4_2.getContent();
        if (v4_3 != null) {
            java.util.Set v5_2 = ((com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$ScriptLibraryIntermediateResult) v0_2.get(v5_0));
            if (v5_2 != null) {
                java.util.Set v5_3 = v5_2.f();
                if (v5_3 != null) {
                    v5_3.add(v4_3);
                    while (!v3.hasNext()) {
                    }
                }
            }
        }
    }

    public final boolean i(com.yunke.common.net.entity.ScriptLibraryEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        int v5_3 = p5.getMsgs();
        if ((v5_3 != 0) && (!v5_3.isEmpty())) {
            int v5_1 = v5_3.iterator();
            while (v5_1.hasNext()) {
                boolean v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_1.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "1")) {
                    boolean v1_3 = v1_2.getContent();
                    if ((v1_3) && (!kotlin.text.StringsKt.isBlank(v1_3))) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    public final boolean j(com.yunke.common.net.entity.ScriptLibraryEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        int v5_2 = p5.getMsgs();
        if ((v5_2 != 0) && (!v5_2.isEmpty())) {
            int v5_1 = v5_2.iterator();
            while (v5_1.hasNext()) {
                boolean v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_1.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "6"))))) {
                    boolean v1_3 = v1_2.getContent();
                    if ((v1_3) && (!kotlin.text.StringsKt.isBlank(v1_3))) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    public final void k(android.app.Activity p8, com.yunke.common.net.entity.ScriptLibraryEntity p9, String p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_HSK_FROM_WECHAT");
        String v0_1 = new java.util.ArrayList();
        com.yunke.service.DownloadResourcesService$Companion v1_0 = p9.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "entity.msgs");
        com.yunke.service.DownloadResourcesService$Companion v1_1 = v1_0.iterator();
        while (v1_1.hasNext()) {
            String v3_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_1.next());
            com.yunke.common.net.entity.DownloadModel v4_0 = v3_2.getType();
            if (v4_0 != null) {
                String v6_0 = "";
                switch (v4_0.hashCode()) {
                    case 50:
                        if (v4_0.equals("2")) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(v3_2.getContent(), "image"));
                        }
                        break;
                    case 51:
                        if (v4_0.equals("3")) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(v3_2.getContent(), "video"));
                        }
                        break;
                    case 52:
                    default:
                        break;
                    case 53:
                        if (v4_0.equals("5")) {
                            String v5_4 = v3_2.getContent();
                            String v3_4 = v3_2.getDesc();
                            if (v3_4 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "it.desc?:\"\"");
                                v6_0 = v3_4;
                            }
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(v5_4, "file", v6_0));
                        }
                        break;
                    case 54:
                        if (v4_0.equals("6")) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(v3_2.getContent(), "voice", ""));
                        }
                        break;
                }
            }
        }
        if (v0_1.size() <= 0) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10, "0")) {
                java.util.List v9_1 = p9.getMsgs();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "entity.msgs");
                com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a.n(v9_1, p11);
                p8.finish();
                return;
            } else {
                this.m(p8, p9);
                return;
            }
        } else {
            com.yunke.service.DownloadResourcesService.e.e(p8, v0_1, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$sendScriptLibrary$2(p10, p8, p9, p11));
            return;
        }
    }

    public final void m(android.app.Activity p4, com.yunke.common.net.entity.ScriptLibraryEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "materialPageListEntity");
        android.content.Intent v0_6 = com.yunke.helper.utils.FunctionConfigHelper.a.c(6);
        if (v0_6 == null) {
            android.content.Intent v0_2 = new android.content.Intent();
            v0_2.putExtra("type", 5);
            v0_2.putExtra("msgs", com.yunke.util.GsonUtils.a.d(p5.getMsgs()));
            v0_2.setClass(p4, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
            p4.startActivity(v0_2);
            return;
        } else {
            String v2_3 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.first(v0_6.getTabItem()));
            v2_3.setIntentType(5);
            v2_3.setTopText("对话消息到好友");
            v2_3.setMsgs(com.yunke.util.GsonUtils.a.d(p5.getMsgs()));
            Class v5_7 = new android.content.Intent();
            v5_7.putExtra("functionItem", v0_6);
            v5_7.setClass(p4, com.yunke.helper.ui.function.FunctionActivity);
            p4.startActivity(v5_7);
            return;
        }
    }

    public final void n(java.util.List p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msgs");
        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil$startTask$1(p4, p5, 0), "发送素材库");
        return;
    }

    public final void p(android.content.Context p9, String p10, String p11, java.util.List p12, java.util.List p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "keywords");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "contents");
        if (!android.text.TextUtils.isEmpty(p10)) {
            Exception v0_3 = new StringBuilder();
            v0_3.append("----更新的ID--");
            v0_3.append(p10);
            com.yunke.util.j.c("ScriptLibrary", v0_3.toString());
            Exception v0_7 = com.yunke.repository.db.AppDB.Companion.get(p9);
            if (v0_7.getScriptLibraryDao().getScriptLibraryGroup(p11, p10) == null) {
                com.yunke.util.j.c("ScriptLibrary", "---当前不存在，直接新建---");
                v0_7.getScriptLibraryDao().insertGroup(new com.yunke.repository.db.table.ScriptLibraryGroupModel(p10, p11, "", new java.util.Date(), new java.util.Date()));
            } else {
                com.yunke.util.j.c("ScriptLibrary", "---更新的先全部删除，在重新添加---");
                com.yunke.repository.db.table.ScriptLibraryGroupModel v2_8 = v0_7.getScriptLibraryDao().deleteContent(p11, p10);
                Exception v0_11 = v0_7.getScriptLibraryDao().deleteKeys(p11, p10);
                String v3_2 = new StringBuilder();
                v3_2.append("---deleteContent=");
                v3_2.append(v2_8);
                v3_2.append("----deleteKeys=");
                v3_2.append(v0_11);
                com.yunke.util.j.c("ScriptLibrary", v3_2.toString());
            }
            try {
                this.a(p9, p10, p11, p12, p13);
                return;
            } catch (Exception v0_14) {
                String v9_2 = v0_14.getMessage();
                StringBuilder v11_2 = new StringBuilder();
                v11_2.append("---插入数据错误---id=");
                v11_2.append(p10);
                v11_2.append(", 错误=");
                v11_2.append(v9_2);
                v11_2.append("---");
                com.yunke.util.j.c("ScriptLibrary", v11_2.toString());
                return;
            }
        } else {
            com.yunke.util.j.c("ScriptLibrary", "---updateSql---组ID为空，跳过更新");
            return;
        }
    }
}
