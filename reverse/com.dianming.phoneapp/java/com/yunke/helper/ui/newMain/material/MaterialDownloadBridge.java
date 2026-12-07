package com.yunke.helper.ui.newMain.material;
public final class MaterialDownloadBridge {
    public static final com.yunke.helper.ui.newMain.material.MaterialDownloadBridge a = None;
    private static final android.os.Handler b = None;
    private static final java.util.concurrent.atomic.AtomicBoolean c = None;
    private static final java.util.concurrent.atomic.AtomicLong d = None;
    private static final long e = 600000;
    private static final String f = "MaterialDownloadBridge";
    public static final int g;

    static MaterialDownloadBridge()
    {
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a = new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge();
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.b = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.d = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.g = 8;
        return;
    }

    private MaterialDownloadBridge()
    {
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge p0, android.content.Context p1, java.util.ArrayList p2)
    {
        p0.i(p1, p2);
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean b()
    {
        return com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c;
    }

    public static final synthetic android.os.Handler c()
    {
        return com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.b;
    }

    public static final synthetic String d(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge p0, java.util.List p1, boolean p2)
    {
        return p0.o(p1, p2);
    }

    public static final synthetic void e(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge p0, android.content.Context p1, java.util.List p2)
    {
        p0.s(p1, p2);
        return;
    }

    private final java.util.List f(java.util.List p9, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.MaterialMsgsEntity v9_8 = p9.iterator();
        while (v9_8.hasNext()) {
            com.yunke.common.net.entity.MaterialMsgsEntity v1_13 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v9_8.next());
            int v6_2 = com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$WhenMappings.a[v1_13.p().ordinal()];
            if (v6_2 == 1) {
                if (!kotlin.text.StringsKt.isBlank(v1_13.m())) {
                    v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("2", v1_13.m(), ""));
                }
            } else {
                if (v6_2 == 2) {
                    if (!kotlin.text.StringsKt.isBlank(v1_13.m())) {
                        v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("3", v1_13.m(), ""));
                    }
                } else {
                    if (v6_2 == 3) {
                        if (!kotlin.text.StringsKt.isBlank(v1_13.m())) {
                            v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("5", v1_13.m(), v1_13.k()));
                        }
                    } else {
                        if (v6_2 == 4) {
                            if (!kotlin.text.StringsKt.isBlank(v1_13.m())) {
                                v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("6", v1_13.m(), v1_13.j()));
                            }
                        } else {
                            if ((v6_2 == 5) && (!kotlin.text.StringsKt.isBlank(v1_13.o()))) {
                                v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("1", v1_13.o(), ""));
                            }
                        }
                    }
                }
            }
        }
        if ((v0_1.isEmpty()) && (p10 != null)) {
            if (!kotlin.text.StringsKt.isBlank(p10.l())) {
                v0_1.add(this.m("1", p10.l(), ""));
            }
            com.yunke.common.net.entity.MaterialMsgsEntity v9_7 = p10.j().iterator();
            while (v9_7.hasNext()) {
                com.yunke.common.net.entity.MaterialMsgsEntity v1_8 = ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) v9_7.next());
                if (!kotlin.text.StringsKt.isBlank(v1_8.d())) {
                    v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("2", v1_8.d(), ""));
                }
            }
            com.yunke.common.net.entity.MaterialMsgsEntity v9_9 = p10.n();
            if ((v9_9 != null) && (!kotlin.text.StringsKt.isBlank(v9_9.d()))) {
                v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.m("3", v9_9.d(), ""));
            }
        }
        return v0_1;
    }

    private final java.util.ArrayList g(java.util.List p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            com.yunke.common.net.entity.DownloadModel v1_0 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_1.next());
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v2_0 = v1_0.getType();
            if (v2_0 != null) {
                com.yunke.common.net.entity.DownloadModel v4 = "";
                switch (v2_0.hashCode()) {
                    case 50:
                        if (v2_0.equals("2")) {
                            com.yunke.common.net.entity.DownloadModel v1_9 = v1_0.getContent();
                            if (v1_9 == null) {
                                v1_9 = "";
                            }
                            v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v1_9, "image", ""));
                        }
                        break;
                    case 51:
                        if (v2_0.equals("3")) {
                            com.yunke.common.net.entity.DownloadModel v1_7 = v1_0.getContent();
                            if (v1_7 == null) {
                                v1_7 = "";
                            }
                            v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v1_7, "video", ""));
                        }
                        break;
                    case 52:
                    default:
                        break;
                    case 53:
                        if (v2_0.equals("5")) {
                            String v3_4 = v1_0.getContent();
                            if (v3_4 == null) {
                                v3_4 = "";
                            }
                            com.yunke.common.net.entity.DownloadModel v1_3 = v1_0.getDesc();
                            if (v1_3 != null) {
                                v4 = v1_3;
                            }
                            v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v3_4, "file", v4));
                        }
                        break;
                    case 54:
                        if (v2_0.equals("6")) {
                            com.yunke.common.net.entity.DownloadModel v1_1 = v1_0.getContent();
                            if (v1_1 == null) {
                                v1_1 = "";
                            }
                            v0_1.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v1_1, "voice", ""));
                        }
                        break;
                }
            }
        }
        return v0_1;
    }

    private final String h(java.util.List p14)
    {
        int v0_1 = new java.util.ArrayList();
        String v14_3 = p14.iterator();
        while (v14_3.hasNext()) {
            int v1_1 = v14_3.next();
            if (((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v1_1).p() == com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c) {
                v0_1.add(v1_1);
            }
        }
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        String v14_1 = v0_1.iterator();
        while (v14_1.hasNext()) {
            int v0_7 = kotlin.text.StringsKt.trim(((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v14_1.next()).o()).toString();
            if (v0_7.length() <= 0) {
                v0_7 = 0;
            }
            if (v0_7 != 0) {
                v4_1.add(v0_7);
            }
        }
        return kotlin.collections.CollectionsKt.joinToString$default(v4_1, "\n", 0, 0, 0, 0, 0, 62, 0);
    }

    private final void i(android.content.Context p11, java.util.ArrayList p12)
    {
        String v0_1 = new java.util.ArrayList();
        java.io.File v12_3 = p12.iterator();
        while (v12_3.hasNext()) {
            String v1_9 = v12_3.next();
            if (((com.yunke.common.net.entity.DownloadModel) v1_9).getMediaType().equals("voice")) {
                v0_1.add(v1_9);
            }
        }
        if (!v0_1.isEmpty()) {
            java.io.File v12_2 = new java.io.File(new java.io.File(p11.getExternalFilesDir(android.os.Environment.DIRECTORY_DOWNLOADS), "material"), "voice");
            if (!v12_2.exists()) {
                v12_2.mkdirs();
            }
            java.util.Iterator v11_3 = v0_1.iterator();
            while (v11_3.hasNext()) {
                String v1_3 = ((com.yunke.common.net.entity.DownloadModel) v11_3.next());
                StringBuilder v2_2 = new java.io.File(v1_3.getFilePath());
                if (v2_2.exists()) {
                    String v0_6 = v1_3.getUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "model.url");
                    int v4_0 = v1_3.getUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "model.url");
                    String v0_7 = v0_6.substring((kotlin.text.StringsKt.lastIndexOf$default(v4_0, "/", 0, 0, 6, 0) + 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "this as java.lang.String).substring(startIndex)");
                    if (!kotlin.text.StringsKt.isBlank(v0_7)) {
                        try {
                            kotlin.io.FilesKt.copyTo$default(v2_2, new java.io.File(v12_2, v0_7), 1, 0, 4, 0);
                        } catch (String v0_8) {
                            String v1_5 = v1_3.getUrl();
                            String v0_9 = v0_8.getMessage();
                            StringBuilder v2_5 = new StringBuilder();
                            v2_5.append("转发语音取件落盘失败：");
                            v2_5.append(v1_5);
                            v2_5.append("，");
                            v2_5.append(v0_9);
                            com.yunke.util.j.c("MaterialDownloadBridge", v2_5.toString());
                        }
                    } else {
                        String v0_11 = v1_3.getUrl();
                        String v1_8 = new StringBuilder();
                        v1_8.append("转发语音 URL 尾段为空，跳过落盘：");
                        v1_8.append(v0_11);
                        com.yunke.util.j.c("MaterialDownloadBridge", v1_8.toString());
                    }
                }
            }
        }
        return;
    }

    public static synthetic void k(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge p0, android.app.Activity p1, java.util.List p2, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p3, kotlin.jvm.functions.Function1 p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.j(p1, p2, p3, p4);
        return;
    }

    private final com.yunke.common.net.entity.MaterialMsgsEntity m(String p2, String p3, String p4)
    {
        com.yunke.common.net.entity.MaterialMsgsEntity v0_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_1.setType(p2);
        v0_1.setContent(p3);
        v0_1.setDesc(p4);
        return v0_1;
    }

    private final com.yunke.common.net.entity.DownloadModel n(String p3, String p4, String p5)
    {
        return new com.yunke.common.net.entity.DownloadModel(p3, p4, p5, "phrasery");
    }

    private final String o(java.util.List p7, boolean p8)
    {
        int v2_0;
        StringBuilder v0_0 = 1;
        if ((p7 == null) || (!p7.isEmpty())) {
            int v2_2 = p7.iterator();
            while (v2_2.hasNext()) {
                boolean v3_1 = ((com.yunke.common.net.entity.DownloadModel) v2_2.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getMediaType(), "image")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getMediaType(), "video"))) {
                    v2_0 = 1;
                }
            }
            v2_0 = 0;
        }
        if ((p7 == null) || (!p7.isEmpty())) {
            String v7_1 = p7.iterator();
            while (v7_1.hasNext()) {
                boolean v3_7 = ((com.yunke.common.net.entity.DownloadModel) v7_1.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_7.getMediaType(), "file")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_7.getMediaType(), "voice"))) {
                }
            }
            v0_0 = 0;
        }
        if ((v2_0 == 0) || (v0_0 == null)) {
            if (v0_0 == null) {
                String v7_2 = "相册";
            } else {
                v7_2 = "YunKeHelper";
            }
        } else {
            v7_2 = "相册及YunKeHelper";
        }
        String v8_1;
        if (p8 == null) {
            v8_1 = "";
        } else {
            v8_1 = "，文案已复制到剪切板";
        }
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("下载完成，已保存到");
        v0_2.append(v7_2);
        v0_2.append(v8_1);
        return v0_2.toString();
    }

    public static synthetic void q(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge p0, android.content.Context p1, java.util.List p2, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p3, kotlin.jvm.functions.Function1 p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.p(p1, p2, p3, p4);
        return;
    }

    private final void s(android.content.Context p4, java.util.List p5)
    {
        android.content.Intent v5_2;
        int v0_1 = new com.yunke.common.net.entity.ScriptLibraryEntity();
        v0_1.setMsgs(p5);
        android.content.Intent v5_5 = com.yunke.util.GsonUtils.a.d(v0_1.getMsgs());
        int v0_2 = com.yunke.helper.utils.FunctionConfigHelper.a.c(6);
        if (v0_2 == 0) {
            int v0_4 = new android.content.Intent();
            v0_4.putExtra("type", 5);
            v0_4.putExtra("msgs", v5_5);
            v0_4.setClass(p4, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
            v5_2 = v0_4;
        } else {
            String v2_3 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.first(v0_2.getTabItem()));
            v2_3.setIntentType(5);
            v2_3.setTopText("对话消息到好友");
            v2_3.setMsgs(v5_5);
            v5_2 = new android.content.Intent();
            v5_2.putExtra("functionItem", v0_2);
            v5_2.setClass(p4, com.yunke.helper.ui.function.FunctionActivity);
        }
        if (!(p4 instanceof android.app.Activity)) {
            v5_2.addFlags(268435456);
        }
        p4.startActivity(v5_2);
        return;
    }

    private final void t(android.content.Context p3, java.util.ArrayList p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6)
    {
        if (this.u()) {
            if (!com.yunke.service.DownloadResourcesService.e.d(p3, p4, new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$startWithGate$started$1(p5, p6))) {
                com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c.set(0);
            }
            return;
        } else {
            com.yunke.common.util.a.b(p3, "正在处理，请稍候");
            return;
        }
    }

    private final boolean u()
    {
        long v0_0 = com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.c;
        if (!v0_0.compareAndSet(0, 1)) {
            java.util.concurrent.atomic.AtomicLong v5 = com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.d;
            if ((System.currentTimeMillis() - v5.get()) > 600000) {
                v0_0.set(0);
                if (v0_0.compareAndSet(0, 1)) {
                    v5.set(System.currentTimeMillis());
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.d.set(System.currentTimeMillis());
            return 1;
        }
    }

    public final void j(android.app.Activity p9, java.util.List p10, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p11, kotlin.jvm.functions.Function1 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "messages");
        java.util.ArrayList v0_3 = new java.util.ArrayList();
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v1_5 = p10.iterator();
        while (v1_5.hasNext()) {
            com.yunke.common.net.entity.DownloadModel v2_12 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v1_5.next());
            if (!kotlin.text.StringsKt.isBlank(v2_12.m())) {
                com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v6_7 = com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$WhenMappings.a[v2_12.p().ordinal()];
                if (v6_7 == 1) {
                    v0_3.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v2_12.m(), "image", ""));
                } else {
                    if (v6_7 == 2) {
                        v0_3.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v2_12.m(), "video", ""));
                    } else {
                        if (v6_7 == 3) {
                            v0_3.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v2_12.m(), "file", v2_12.k()));
                        } else {
                            if (v6_7 == 4) {
                                com.yunke.common.net.entity.DownloadModel v2_5 = com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v2_12.m(), "voice", "");
                                v2_5.setInsertAlbum(1);
                                v0_3.add(v2_5);
                            }
                        }
                    }
                }
            }
        }
        if (p11 != null) {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v1_1 = p11.j().iterator();
            while (v1_1.hasNext()) {
                com.yunke.common.net.entity.DownloadModel v2_8 = ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) v1_1.next());
                if (!kotlin.text.StringsKt.isBlank(v2_8.d())) {
                    v0_3.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v2_8.d(), "image", ""));
                }
            }
            com.yunke.common.net.entity.DownloadModel v11_1 = p11.n();
            if ((v11_1 != null) && (!kotlin.text.StringsKt.isBlank(v11_1.d()))) {
                v0_3.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(v11_1.d(), "video", ""));
            }
        }
        String v10_1 = this.h(p10);
        if (!v0_3.isEmpty()) {
            this.t(p9, v0_3, new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$download$3(p9, v10_1, v0_3, p12), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$download$4(p9, p12));
            return;
        } else {
            if (v10_1.length() <= 0) {
                com.yunke.common.util.a.b(p9, "暂无可下载的内容");
                if (p12 != null) {
                    p12.invoke(Boolean.FALSE);
                }
            } else {
                com.blankj.utilcode.util.v.b(v10_1);
                com.yunke.common.util.a.b(p9, "已复制到剪切板");
                if (p12 != null) {
                    p12.invoke(Boolean.TRUE);
                    return;
                }
            }
            return;
        }
    }

    public final void l(android.content.Context p3, java.util.List p4, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "messages");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$forwardToFriends$2 v4_4 = this.f(p4, p5);
        if (!v4_4.isEmpty()) {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$forwardToFriends$1 v5_1 = this.g(v4_4);
            if (!v5_1.isEmpty()) {
                if (v5_1.size() > 1) {
                    v5_1 = kotlin.collections.CollectionsKt.asReversedMutable(v5_1);
                }
                this.t(p3, new java.util.ArrayList(v5_1), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$forwardToFriends$1(p3, v4_4), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$forwardToFriends$2(p3));
                return;
            } else {
                this.s(p3, v4_4);
                return;
            }
        } else {
            com.yunke.common.util.a.b(p3, "暂无可转发的内容");
            return;
        }
    }

    public final void p(android.content.Context p3, java.util.List p4, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p5, kotlin.jvm.functions.Function1 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "messages");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$2 v4_4 = this.f(p4, p5);
        if (!v4_4.isEmpty()) {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$1 v5_1 = this.g(v4_4);
            if (!v5_1.isEmpty()) {
                if (v5_1.size() > 1) {
                    v5_1 = kotlin.collections.CollectionsKt.asReversedMutable(v5_1);
                }
                this.t(p3, new java.util.ArrayList(v5_1), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$1(p3, v4_4, p6), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToChat$2(p3, p6));
                return;
            } else {
                com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.o(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a, v4_4, 0, 2, 0);
                if (p6 != null) {
                    p6.invoke(Boolean.TRUE);
                }
            }
        } else {
            com.yunke.common.util.a.b(p3, "暂无可分享的内容");
            if (p6 != null) {
                p6.invoke(Boolean.FALSE);
                return;
            }
        }
        return;
    }

    public final void r(android.content.Context p12, java.util.List p13, com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p14)
    {
        String v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "messages");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$3 v0_6 = 0;
        if (p14 == null) {
            v1_0 = this.h(p13);
        } else {
            v1_0 = p14.l();
            if (v1_0 == null) {
            } else {
                if (kotlin.text.StringsKt.isBlank(v1_0)) {
                    v1_0 = 0;
                }
                if (v1_0 == null) {
                }
            }
        }
        String v3 = v1_0;
        String v1_2;
        if (p14 == null) {
            v1_2 = 0;
        } else {
            String v1_1 = p14.n();
            if (v1_1 == null) {
            } else {
                v1_2 = v1_1.d();
            }
        }
        String v1_4 = kotlin.sequences.SequencesKt.sequenceOf(new String[] {v1_2}));
        com.yunke.common.net.entity.DownloadModel v2_12 = new java.util.ArrayList();
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v4_5 = p13.iterator();
        while (v4_5.hasNext()) {
            String v5_2 = v4_5.next();
            if (((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v5_2).p() == com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e) {
                v2_12.add(v5_2);
            }
        }
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v4_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_12, 10));
        com.yunke.common.net.entity.DownloadModel v2_13 = v2_12.iterator();
        while (v2_13.hasNext()) {
            v4_7.add(((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v2_13.next()).m());
        }
        String v1_6 = kotlin.sequences.SequencesKt.plus(v1_4, v4_7).iterator();
        while (v1_6.hasNext()) {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v4_11;
            com.yunke.common.net.entity.DownloadModel v2_15 = v1_6.next();
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge v4_9 = ((String) v2_15);
            if ((v4_9 != null) && (!kotlin.text.StringsKt.isBlank(v4_9))) {
                v4_11 = 0;
            } else {
                v4_11 = 1;
            }
            if (v4_11 == null) {
                v0_6 = v2_15;
                break;
            }
        }
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$3 v0_7 = ((String) v0_6);
        if (v0_7 == null) {
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$3 v0_8 = kotlin.collections.CollectionsKt.createListBuilder();
            if (p14 != null) {
                java.util.ArrayList v14_7 = p14.j();
                if (v14_7 != null) {
                    java.util.ArrayList v14_8 = v14_7.iterator();
                    while (v14_8.hasNext()) {
                        com.yunke.common.net.entity.DownloadModel v2_9 = ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) v14_8.next());
                        if (!kotlin.text.StringsKt.isBlank(v2_9.d())) {
                            v0_8.add(v2_9.d());
                        }
                    }
                }
            }
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$4 v13_9 = p13.iterator();
            while (v13_9.hasNext()) {
                java.util.ArrayList v14_3 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v13_9.next());
                if ((v14_3.p() == com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d) && (!kotlin.text.StringsKt.isBlank(v14_3.m()))) {
                    v0_8.add(v14_3.m());
                }
            }
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$4 v13_10 = kotlin.collections.CollectionsKt.build(v0_8);
            if (!v13_10.isEmpty()) {
                java.util.ArrayList v14_11 = kotlin.collections.CollectionsKt.asReversed(v13_10);
                com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$3 v0_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v14_11, 10));
                java.util.ArrayList v14_12 = v14_11.iterator();
                while (v14_12.hasNext()) {
                    v0_10.add(com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.n(((String) v14_12.next()), "image", ""));
                }
                this.t(p12, new java.util.ArrayList(v0_10), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$3(v3, v13_10), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$4(p12));
                return;
            } else {
                if (!kotlin.text.StringsKt.isBlank(v3)) {
                    com.yunke.helper.task.m4.Y1(0, v3, 1, 0, "", 1, 0, 1, 0);
                    return;
                } else {
                    com.yunke.common.util.a.b(p12, "暂无可分享的内容");
                    return;
                }
            }
        } else {
            this.t(p12, kotlin.collections.CollectionsKt.arrayListOf(new com.yunke.common.net.entity.DownloadModel[] {this.n(v0_7, "video", "")})), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$1(v3), new com.yunke.helper.ui.newMain.material.MaterialDownloadBridge$shareToMoments$2(p12));
            return;
        }
    }
}
