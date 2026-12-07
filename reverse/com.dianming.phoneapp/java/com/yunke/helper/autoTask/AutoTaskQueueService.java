package com.yunke.helper.autoTask;
public final class AutoTaskQueueService extends android.app.IntentService {
    public static final com.yunke.helper.autoTask.AutoTaskQueueService$Companion m;
    public static final int n;
    private static boolean o;
    private static boolean p;
    private static boolean q;
    private static final java.util.List r;
    private boolean a;
    private boolean b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private final kotlin.Lazy e;
    private final kotlin.Lazy f;
    private final kotlin.Lazy g;
    private final kotlin.Lazy h;
    private final kotlin.Lazy i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;
    private final kotlin.Lazy l;

    static AutoTaskQueueService()
    {
        com.yunke.helper.autoTask.AutoTaskQueueService.m = new com.yunke.helper.autoTask.AutoTaskQueueService$Companion(0);
        com.yunke.helper.autoTask.AutoTaskQueueService.n = 8;
        String v3 = "17";
        String v5 = "23";
        String v7 = "25";
        String v9 = "27";
        String v11 = "29";
        String v13 = "40";
        com.yunke.helper.autoTask.AutoTaskQueueService.r = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"15", "43"}));
        return;
    }

    public AutoTaskQueueService()
    {
        super(com.yunke.helper.autoTask.AutoTaskQueueService.getName());
        super.c = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$t1(super));
        super.d = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$v0(super));
        super.e = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$c(super));
        super.f = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$q1(super));
        super.g = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$r1(super));
        super.h = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$b(super));
        super.i = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$a(super));
        super.j = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$d(super));
        super.k = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$s1(super));
        super.l = kotlin.LazyKt.lazy(new com.yunke.helper.autoTask.AutoTaskQueueService$u1(super));
        return;
    }

    public static final synthetic void A(boolean p0)
    {
        com.yunke.helper.autoTask.AutoTaskQueueService.p = p0;
        return;
    }

    private final int A0(String p3)
    {
        try {
            int v3_8 = new android.media.ExifInterface(p3).getAttributeInt("Orientation", 1);
        } catch (int v3_9) {
            int v3_1 = v3_9.getMessage();
            int v0_3 = new StringBuilder();
            v0_3.append("读取图片角度异常: ");
            v0_3.append(v3_1);
            com.yunke.util.j.c("AutoTaskQueueService", v0_3.toString());
            return 0;
        }
        if (v3_8 == 3) {
            return 180;
        } else {
            if (v3_8 == 6) {
                return 90;
            } else {
                if (v3_8 == 8) {
                    return 270;
                } else {
                    return 0;
                }
            }
        }
    }

    public static final synthetic void B(com.yunke.helper.autoTask.AutoTaskQueueService p0, boolean p1)
    {
        p0.a = p1;
        return;
    }

    private final void B0(boolean p3, String p4, java.util.List p5, String p6, boolean p7)
    {
        if (p3 == null) {
            String v3_3 = p5.indexOf(p6);
            if (v3_3 != -1) {
                String v3_4 = (v3_3 + 1);
                if (v3_4 < p5.size()) {
                    this.M0(p4, ((String) p5.get(v3_4)), p5, p7);
                    return;
                }
            }
            com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--去执行微信任务吧---");
            this.p0(p4, p7);
            return;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--去执行微信任务吧---");
            this.p0(p4, p7);
            return;
        }
    }

    public static final synthetic void C(boolean p0)
    {
        com.yunke.helper.autoTask.AutoTaskQueueService.q = p0;
        return;
    }

    public static final synthetic void D(boolean p0)
    {
        com.yunke.helper.autoTask.AutoTaskQueueService.o = p0;
        return;
    }

    public static final synthetic void E(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2)
    {
        p0.I0(p1, p2);
        return;
    }

    private final android.graphics.Bitmap E0(android.graphics.Bitmap p8, int p9)
    {
        android.graphics.Matrix v5_1 = new android.graphics.Matrix();
        v5_1.postRotate(((float) p9));
        android.graphics.Bitmap v8_1 = android.graphics.Bitmap.createBitmap(p8, 0, 0, p8.getWidth(), p8.getHeight(), v5_1, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "createBitmap(\n          …t, matrix, true\n        )");
        return v8_1;
    }

    public static final synthetic boolean F(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3)
    {
        return p0.J0(p1, p2, p3);
    }

    private final void F0(com.yunke.repository.db.table.PendingTasksModel p9, String p10)
    {
        com.yunke.helper.autoTask.AutoTaskQueueService$x0 v0_0 = p9.getTaskKey();
        switch (v0_0.hashCode()) {
            case -1712161315:
                if (v0_0.equals("auto_send_tiktok_video_comment")) {
                    this.i0().b(p10, new com.yunke.helper.autoTask.AutoTaskQueueService$x0(this, p10, p9));
                    return;
                } else {
                }
            case -1418025759:
                if (v0_0.equals("ai_sns")) {
                    this.V(p10, p9.getTaskKey());
                    return;
                } else {
                }
            case -1138914833:
                if (v0_0.equals("auto_get_tiktok_video_comment")) {
                    this.i0().b(p10, new com.yunke.helper.autoTask.AutoTaskQueueService$x0(this, p10, p9));
                    return;
                } else {
                }
            case -857951624:
                if (v0_0.equals("auto_send_xhs_video_comment")) {
                    this.i0().h(p10, new com.yunke.helper.autoTask.AutoTaskQueueService$y0(this, p10, p9));
                    return;
                } else {
                }
            case -322872058:
                if (v0_0.equals("auto_add_xhs_individual_works")) {
                    this.r0(p10, p9.getTaskKey());
                    return;
                } else {
                }
            case 6658825:
                if (v0_0.equals("auto_send_wechat_video_comment")) {
                    this.i0().e(p10, new com.yunke.helper.autoTask.AutoTaskQueueService$w0(this, p10, p9));
                    return;
                } else {
                }
            case 579905307:
                if (v0_0.equals("auto_get_wechat_video_comment")) {
                    this.i0().e(p10, new com.yunke.helper.autoTask.AutoTaskQueueService$w0(this, p10, p9));
                    return;
                } else {
                }
            case 656387194:
                if (v0_0.equals("ai_sns_analysis")) {
                    this.V(p10, p9.getTaskKey());
                    return;
                } else {
                }
            case 678684094:
                if (v0_0.equals("auto_add_send_message")) {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.h(p10, p9.getTaskKey());
                    this.I0(p10, p9.getTaskKey());
                    return;
                } else {
                }
            case 689204632:
                if (v0_0.equals("auto_add_dy_individual_works")) {
                    this.r0(p10, p9.getTaskKey());
                    return;
                } else {
                }
            case 1345417126:
                if (v0_0.equals("auto_get_xhs_video_comment")) {
                    this.i0().h(p10, new com.yunke.helper.autoTask.AutoTaskQueueService$y0(this, p10, p9));
                    return;
                } else {
                }
            default:
        }
        com.yunke.helper.autoTask.AutoTaskQueueService.S0(this, p10, 0, 0, 0, 14, 0);
        return;
    }

    public static final synthetic void G(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.repository.db.table.NotificationMessageModel p2)
    {
        p0.L0(p1, p2);
        return;
    }

    private final void G0(String p7)
    {
        String v2_7 = com.yunke.common.utils.b0.h("key_error_url_all", "");
        String v3_2 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v2_7)) {
            String v2_1 = ((java.util.List) new com.google.gson.Gson().fromJson(v2_7, new com.yunke.helper.autoTask.AutoTaskQueueService$saveErrorImagePathToSP$historyList$1().getType()));
            if (v2_1 != null) {
                v3_2.addAll(v2_1);
            }
        }
        if (v3_2.contains(p7)) {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("路径已存在，跳过保存: ");
            v0_2.append(p7);
            com.yunke.util.j.a("AutoTaskQueueService", v0_2.toString());
            return;
        } else {
            v3_2.add(p7);
            com.yunke.common.utils.b0.s("key_error_url_all", com.yunke.util.GsonUtils.a.d(v3_2));
            StringBuilder v0_3 = v3_2.size();
            String v2_9 = new StringBuilder();
            v2_9.append("错误截图路径已保存: ");
            v2_9.append(p7);
            v2_9.append("，当前总数: ");
            v2_9.append(v0_3);
            com.yunke.util.j.a("AutoTaskQueueService", v2_9.toString());
            return;
        }
    }

    public static final synthetic boolean H(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2, java.util.List p3, boolean p4)
    {
        return p0.M0(p1, p2, p3, p4);
    }

    private final void H0(boolean p8)
    {
        if (p8 != null) {
            long v3_4 = com.yunke.common.utils.b0.f("key_last_screenshot_time", 0);
            int v5_1 = System.currentTimeMillis();
            if (v3_4 > 0) {
                StringBuilder v1_0 = (v5_1 - v3_4);
                if (v1_0 < 600000) {
                    String v8_5 = ((int) ((600000 - v1_0) / ((long) 60000)));
                    StringBuilder v1_5 = new StringBuilder();
                    v1_5.append("截图频率限制：距离上次截图不足30分钟，剩余 ");
                    v1_5.append(v8_5);
                    v1_5.append(" 分钟，跳过本次截图");
                    com.yunke.util.j.a("AutoTaskQueueService", v1_5.toString());
                    return;
                }
            }
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.helper.autoTask.AutoTaskQueueService$z0(v5_1, this, 0), 2, 0);
            return;
        } else {
            com.yunke.util.j.a("AutoTaskQueueService", "无需保存截图，跳过");
            return;
        }
    }

    public static final synthetic void I(com.yunke.helper.autoTask.AutoTaskQueueService p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.O0(p1);
        return;
    }

    private final void I0(String p7, String p8)
    {
        this.T().a(p7, new com.yunke.helper.autoTask.AutoTaskQueueService$a1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$b1(this, p8), new com.yunke.helper.autoTask.AutoTaskQueueService$c1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$d1(this));
        return;
    }

    public static final synthetic void J(com.yunke.helper.autoTask.AutoTaskQueueService p0, com.yunke.repository.db.table.AggregateChatModel p1, String p2, boolean p3)
    {
        p0.P0(p1, p2, p3);
        return;
    }

    private final boolean J0(String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.AppInstanceModel p12)
    {
        return this.U().a(p10, p11, p12, new com.yunke.helper.autoTask.AutoTaskQueueService$e1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$f1(this), com.yunke.helper.autoTask.AutoTaskQueueService$g1.a, new com.yunke.helper.autoTask.AutoTaskQueueService$h1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$i1(this));
    }

    private final int K(android.graphics.BitmapFactory$Options p2, int p3, int p4)
    {
        float v0_0 = p2.outHeight;
        int v2_1 = p2.outWidth;
        if ((v0_0 <= p4) && (v2_1 <= p3)) {
            return 1;
        } else {
            int v4_1 = Math.round((((float) v0_0) / ((float) p4)));
            int v2_4 = Math.round((((float) v2_1) / ((float) p3)));
            if (v4_1 >= v2_4) {
                return v2_4;
            } else {
                return v4_1;
            }
        }
    }

    static synthetic boolean K0(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.J0(p1, p2, p3);
    }

    private final void L(java.util.List p3, java.util.List p4, int p5, int p6)
    {
        if (p6 >= p5) {
            String v5_3 = new java.util.ArrayList();
            String v3_11 = p3.iterator();
            while (v3_11.hasNext()) {
                Object v6_1 = v3_11.next();
                if (!p4.contains(((String) v6_1))) {
                    v5_3.add(v6_1);
                }
            }
            if (!v5_3.isEmpty()) {
                com.yunke.common.utils.b0.s("key_error_url_all", com.yunke.util.GsonUtils.a.d(v5_3));
                String v3_4 = v5_3.size();
                StringBuilder v4_3 = new StringBuilder();
                v4_3.append("部分文件上传完成，剩余 ");
                v4_3.append(v3_4);
                v4_3.append(" 个文件");
                com.yunke.util.j.a("AutoTaskQueueService", v4_3.toString());
                return;
            } else {
                com.yunke.common.utils.b0.s("key_error_url_all", "");
                com.yunke.util.j.a("AutoTaskQueueService", "所有文件上传完成，清空记录");
                return;
            }
        }
        return;
    }

    private final void L0(String p9, com.yunke.repository.db.table.NotificationMessageModel p10)
    {
        com.yunke.util.j.c("AutoTaskQueueService", "--执行通过的打招呼脚本---");
        com.yunke.util.TaskAutoManager.a.u(1);
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
        com.yunke.helper.autoTask.AutoTaskScriptUtil.b(com.yunke.helper.autoTask.AutoTaskScriptUtil.a, p9, p10, 0, 0, 12, 0);
        return;
    }

    private final String M(String p11, long p12)
    {
        try {
            StringBuilder v0_3 = new java.io.File(p11);
        } catch (StringBuilder v0_1) {
            String v2_0 = p11;
            String v12_1 = v0_1;
            String v11_2 = v12_1.getMessage();
            String v12_6 = new StringBuilder();
            v12_6.append("压缩图片异常: ");
            v12_6.append(v11_2);
            com.yunke.util.j.c("AutoTaskQueueService", v12_6.toString());
            return v2_0;
        }
        if (v0_3.exists()) {
            v2_0 = p11;
            String v11_4 = kotlin.text.StringsKt.replace$default(p11, ".png", "_compressed.jpg", 0, 4, 0);
            String v3_1 = new android.graphics.BitmapFactory$Options();
            v3_1.inJustDecodeBounds = 1;
            android.graphics.BitmapFactory.decodeFile(p11, v3_1);
            v3_1.inSampleSize = this.K(v3_1, 1080, 1920);
            v3_1.inJustDecodeBounds = 0;
            String v3_2 = android.graphics.BitmapFactory.decodeFile(p11, v3_1);
            if (v3_2 != null) {
                java.io.ByteArrayOutputStream v4_4 = this.A0(p11);
                if (v4_4 != null) {
                    v3_2 = this.E0(v3_2, v4_4);
                }
                java.io.ByteArrayOutputStream v4_6 = new java.io.ByteArrayOutputStream();
                int v6_0 = 100;
                v3_2.compress(android.graphics.Bitmap$CompressFormat.JPEG, 100, v4_6);
                while ((v6_0 > 10) && (((long) (v4_6.toByteArray().length / 1024)) > p12)) {
                    v4_6.reset();
                    v6_0 -= 5;
                    v3_2.compress(android.graphics.Bitmap$CompressFormat.JPEG, v6_0, v4_6);
                }
                String v12_8 = new java.io.File(v11_4);
                if (v12_8.exists()) {
                    v12_8.delete();
                }
                boolean v13_4 = new java.io.FileOutputStream(v12_8);
                v13_4.write(v4_6.toByteArray());
                v13_4.flush();
                v13_4.close();
                v4_6.close();
                if (!v3_2.isRecycled()) {
                    v3_2.recycle();
                }
                String v3_5 = (v0_3.length() / ((long) 1024));
                String v12_10 = (v12_8.length() / ((long) 1024));
                StringBuilder v0_5 = new StringBuilder();
                v0_5.append("图片压缩完成: 原始=");
                v0_5.append(v3_5);
                v0_5.append("KB, 压缩后=");
                v0_5.append(v12_10);
                v0_5.append("KB, 质量=");
                v0_5.append(v6_0);
                com.yunke.util.j.a("AutoTaskQueueService", v0_5.toString());
                return v11_4;
            } else {
                String v11_6 = new StringBuilder();
                v11_6.append("无法解码图片: ");
                v11_6.append(p11);
                com.yunke.util.j.c("AutoTaskQueueService", v11_6.toString());
                return p11;
            }
        } else {
            try {
                String v12_3 = new StringBuilder();
                v12_3.append("原始文件不存在: ");
                v12_3.append(p11);
                com.yunke.util.j.c("AutoTaskQueueService", v12_3.toString());
                return p11;
            } catch (StringBuilder v0_2) {
                v12_1 = v0_2;
                v2_0 = p11;
                v11_2 = v12_1.getMessage();
                v12_6 = new StringBuilder();
                v12_6.append("压缩图片异常: ");
                v12_6.append(v11_2);
                com.yunke.util.j.c("AutoTaskQueueService", v12_6.toString());
                return v2_0;
            }
        }
    }

    private final boolean M0(String p8, String p9, java.util.List p10, boolean p11)
    {
        return this.c0().b(p8, p9, p10, p11, new com.yunke.helper.autoTask.AutoTaskQueueService$j1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$k1(this));
    }

    private final void N(String p8, String p9, String p10, Boolean p11)
    {
        String v11_1 = new StringBuilder();
        v11_1.append("--删除任务---");
        v11_1.append(p10);
        com.yunke.util.j.c("AutoTaskQueueService", v11_1.toString());
        com.yunke.util.TaskAutoManager.a.c(this, p8, p9, p10, 1);
        this.S(p8);
        return;
    }

    private final void N0(com.yunke.repository.db.table.AggregateChatModel p1, String p2, boolean p3)
    {
        this.Q(p1, p2, p3);
        return;
    }

    static synthetic void O(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2, String p3, Boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Boolean.FALSE;
        }
        p0.N(p1, p2, p3, p4);
        return;
    }

    private final void O0(com.yunke.common.net.entity.TaskEntity p3)
    {
        com.yunke.util.j.c("AutoTaskQueueService", "startQuickAddFriend--执行快速加好友---");
        com.yunke.util.TaskAutoManager.a.u(1);
        this.D0();
        com.yunke.helper.autoTask.AiRestUtil.a.f(p3);
        return;
    }

    private final void P(String p7, String p8, boolean p9)
    {
        this.f0().a(p7, p8, p9, new com.yunke.helper.autoTask.AutoTaskQueueService$e(this), new com.yunke.helper.autoTask.AutoTaskQueueService$f(this, p7));
        return;
    }

    private final void P0(com.yunke.repository.db.table.AggregateChatModel p5, String p6, boolean p7)
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil v0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if (!v0.J0()) {
            this.D0();
            com.yunke.helper.autoTask.AiTaskStartActivity.d.a();
            com.yunke.helper.autoTask.AiSendMsgUtil v1_5 = com.yunke.util.GsonUtils.a.d(p5);
            String v2_1 = new StringBuilder();
            v2_1.append("----startSendTask---model");
            v2_1.append(v1_5);
            com.yunke.util.j.c("AutoTaskQueueService", v2_1.toString());
            if (!com.yunke.helper.autoTask.AiSendMsgUtil.a.b(p5, p6, p7, this)) {
                int v5_3;
                int v5_2 = v0.p0();
                if (v5_2 == 0) {
                    v5_3 = 0;
                } else {
                    this.x0(v5_2, p6, p7);
                    v5_3 = kotlin.Unit.INSTANCE;
                }
                if (v5_3 == 0) {
                    this.p0(p6, p7);
                }
            }
        }
        return;
    }

    private final void Q(com.yunke.repository.db.table.AggregateChatModel p7, String p8, boolean p9)
    {
        this.f0().b(p7, p8, p9, new com.yunke.helper.autoTask.AutoTaskQueueService$g(this), new com.yunke.helper.autoTask.AutoTaskQueueService$h(this));
        return;
    }

    private final void R(String p2, String p3, boolean p4)
    {
        com.yunke.helper.autoTask.AiAutoDBUtil.a.l(p2, p3, p4, this);
        if (p4) {
            this.S(p2);
        }
        return;
    }

    private final void R0(String p11, boolean p12, boolean p13, com.yunke.common.net.entity.TaskEntity p14)
    {
        this.j0().b(p11, p12, p13, p14, this, new com.yunke.helper.autoTask.AutoTaskQueueService$l1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$m1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$n1(this), new com.yunke.helper.autoTask.AutoTaskQueueService$o1(this));
        return;
    }

    private final void S(String p15)
    {
        if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.J0()) {
            java.util.List v8 = 0;
            if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(1) > 0) {
                if (!com.yunke.helper.task.TaskId.get().isDBTLive) {
                    int v11;
                    com.yunke.helper.autoTask.AiAutoDBUtil v10 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
                    com.yunke.helper.autoTask.AiRestUtil v0_3 = com.yunke.helper.autoTask.AiAutoDBUtil.x(v10, 0, 1, 0);
                    if (v0_3 != null) {
                        v11 = 0;
                    } else {
                        v11 = 1;
                    }
                    if (v0_3 == null) {
                        v0_3 = kotlin.collections.CollectionsKt.listOf("36");
                    }
                    String v5_0 = v0_3;
                    com.yunke.helper.autoTask.AiRestUtil v0_6 = new StringBuilder();
                    v0_6.append("executeNextDynamicTask: 查询下一个动态任务listType==");
                    v0_6.append(v5_0);
                    com.yunke.util.j.a("AutoTaskQueueService", v0_6.toString());
                    if (v5_0 != null) {
                        com.yunke.helper.autoTask.AiRestUtil v0_13;
                        com.yunke.helper.autoTask.AiRestUtil v0_12 = com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdAllOrdered$default(com.yunke.repository.db.AppDB.Companion.get(this).getPendingTasksDao(), p15, Integer.valueOf(1), 0, com.yunke.common.util.DateUtils.a.f(), v5_0, 4, 0);
                        if (v0_12 == null) {
                            v0_13 = 0;
                        } else {
                            v0_13 = ((com.yunke.repository.db.table.PendingTasksModel) kotlin.collections.CollectionsKt.firstOrNull(v0_12));
                        }
                        if (v0_13 != null) {
                            String v2_3 = v0_13.getTaskKey();
                            String v3_1 = v0_13.getTaskType();
                            StringBuilder v4_2 = new StringBuilder();
                            v4_2.append("executeNextDynamicTask: 下一个任务 taskKey=");
                            v4_2.append(v2_3);
                            v4_2.append(" taskType=");
                            v4_2.append(v3_1);
                            com.yunke.util.j.a("AutoTaskQueueService", v4_2.toString());
                            this.F0(v0_13, p15);
                            return;
                        } else {
                            com.yunke.util.j.a("AutoTaskQueueService", "executeNextDynamicTask: 没有更多动态任务，执行结束");
                            com.yunke.helper.rpa.PeerRpaMutex.a.f();
                            com.yunke.helper.autoTask.AiRestUtil.a.b(this.a);
                            if (v11 != 0) {
                                v8 = kotlin.collections.CollectionsKt.listOf("36");
                            }
                            v10.A(p15, this, v8);
                            return;
                        }
                    } else {
                        com.yunke.util.j.a("AutoTaskQueueService", "executeNextDynamicTask: 没有更多动态任务，执行结束");
                        com.yunke.helper.rpa.PeerRpaMutex.a.f();
                        com.yunke.helper.autoTask.AiRestUtil.a.b(this.a);
                        return;
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "executeNextDynamicTask: 导播台在执行任务");
                    com.yunke.util.TaskAutoManager.a.v(0);
                    return;
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "executeNextDynamicTask: 当前不在时间范围或者配置有问题，不去执行托管服务---");
                this.C0(0);
                return;
            }
        } else {
            return;
        }
    }

    static synthetic void S0(com.yunke.helper.autoTask.AutoTaskQueueService p1, String p2, boolean p3, boolean p4, com.yunke.common.net.entity.TaskEntity p5, int p6, Object p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        p1.R0(p2, p3, p4, p5);
        return;
    }

    private final com.yunke.helper.autoTask.AddAndSendMessageTaskManager T()
    {
        return ((com.yunke.helper.autoTask.AddAndSendMessageTaskManager) this.i.getValue());
    }

    private final com.yunke.helper.autoTask.AddFriendsTaskManager U()
    {
        return ((com.yunke.helper.autoTask.AddFriendsTaskManager) this.h.getValue());
    }

    private final void U0(com.yunke.common.net.entity.TaskEntity p4, com.yunke.repository.db.table.AppInstanceModel p5)
    {
        com.yunke.helper.task.TaskId.get().mTaskKey = p4.getTaskKey();
        com.yunke.util.TaskAutoManager.a.u(1);
        com.yunke.helper.script.CoroutineScriptExecutor.a.o(new com.yunke.helper.autoTask.AutoTaskQueueService$p1(p4, p5, 0), "(新)小红书运营");
        return;
    }

    private final void V0(String p7, boolean p8)
    {
        boolean v8_1;
        com.yunke.util.j.a("AutoTaskQueueService", "syncLocalTasksToDB: 开始同步本地任务");
        com.yunke.helper.autoTask.AiTaskAutoUtil v0_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        int v3_0 = 0;
        if ((!v0_1.W0()) || (p8)) {
            v8_1 = 0;
        } else {
            v8_1 = 1;
        }
        boolean v8_4;
        v0_1.o2(p7, "auto_add_send_message", v8_1, "101");
        if ((!v0_1.Z0()) || (!v0_1.R0())) {
            v8_4 = 0;
        } else {
            v8_4 = 1;
        }
        boolean v8_7;
        v0_1.o2(p7, "auto_get_wechat_video_comment", v8_4, "22");
        if ((!v0_1.X0()) || (!v0_1.Q0())) {
            v8_7 = 0;
        } else {
            v8_7 = 1;
        }
        v0_1.o2(p7, "auto_get_tiktok_video_comment", v8_7, "23");
        if ((v0_1.a1()) && (v0_1.S0())) {
            v3_0 = 1;
        }
        v0_1.o2(p7, "auto_get_xhs_video_comment", v3_0, "24");
        v0_1.o2(p7, "ai_sns_analysis", v0_1.V0(), "102");
        v0_1.o2(p7, "ai_sns", v0_1.b1(), "103");
        v0_1.o2(p7, "auto_add_dy_individual_works", v0_1.c1(), "104");
        com.yunke.util.j.a("AutoTaskQueueService", "syncLocalTasksToDB: 本地任务同步完成");
        return;
    }

    public static synthetic void W(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.V(p1, p2);
        return;
    }

    private final com.yunke.helper.autoTask.AiTaskManager X()
    {
        return ((com.yunke.helper.autoTask.AiTaskManager) this.e.getValue());
    }

    private final com.yunke.helper.autoTask.CustomerExpansionTaskManager Y()
    {
        return ((com.yunke.helper.autoTask.CustomerExpansionTaskManager) this.j.getValue());
    }

    private final void Z(com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, String p9, com.yunke.repository.db.table.AppInstanceModel p10)
    {
        com.yunke.helper.autoTask.AiNetUtil.a.a(p7, p8, p9, p10, new com.yunke.helper.autoTask.AutoTaskQueueService$getExecuteId$1(this));
        return;
    }

    public static final synthetic void a(com.yunke.helper.autoTask.AutoTaskQueueService p0, java.util.List p1, java.util.List p2, int p3, int p4)
    {
        p0.L(p1, p2, p3, p4);
        return;
    }

    static synthetic void a0(com.yunke.helper.autoTask.AutoTaskQueueService p0, com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.Z(p1, p2, p3, p4);
        return;
    }

    public static final synthetic String b(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, long p2)
    {
        return p0.M(p1, p2);
    }

    private final String b0()
    {
        if (!com.yunke.helper.autoTask.AutoTaskQueueService.o) {
            return "5";
        } else {
            return "4";
        }
    }

    public static final synthetic void c(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2, String p3, Boolean p4)
    {
        p0.N(p1, p2, p3, p4);
        return;
    }

    private final com.yunke.helper.autoTask.PrivateMessageManager c0()
    {
        return ((com.yunke.helper.autoTask.PrivateMessageManager) this.d.getValue());
    }

    public static final synthetic void d(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2, boolean p3)
    {
        p0.P(p1, p2, p3);
        return;
    }

    private final void d0(String p18, com.yunke.repository.db.table.PendingTasksModel p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        this.g0().b(p18, p19, p20, new com.yunke.helper.autoTask.AutoTaskQueueService$m(this), new com.yunke.helper.autoTask.AutoTaskQueueService$n(this), new com.yunke.helper.autoTask.AutoTaskQueueService$o(this), new com.yunke.helper.autoTask.AutoTaskQueueService$p(this), new com.yunke.helper.autoTask.AutoTaskQueueService$q(this), new com.yunke.helper.autoTask.AutoTaskQueueService$r(this), new com.yunke.helper.autoTask.AutoTaskQueueService$s(this), new com.yunke.helper.autoTask.AutoTaskQueueService$t(this), new com.yunke.helper.autoTask.AutoTaskQueueService$u(this), new com.yunke.helper.autoTask.AutoTaskQueueService$j(this), new com.yunke.helper.autoTask.AutoTaskQueueService$k(this), new com.yunke.helper.autoTask.AutoTaskQueueService$l(this));
        return;
    }

    public static final synthetic void e(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, String p2, boolean p3)
    {
        p0.R(p1, p2, p3);
        return;
    }

    static synthetic void e0(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.repository.db.table.PendingTasksModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.d0(p1, p2, p3);
        return;
    }

    public static final synthetic void f(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1)
    {
        p0.S(p1);
        return;
    }

    private final com.yunke.helper.autoTask.TaskDataManager f0()
    {
        return ((com.yunke.helper.autoTask.TaskDataManager) this.f.getValue());
    }

    public static final synthetic void g(com.yunke.helper.autoTask.AutoTaskQueueService p0, com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        p0.Z(p1, p2, p3, p4);
        return;
    }

    private final com.yunke.helper.autoTask.TaskInfoManager g0()
    {
        return ((com.yunke.helper.autoTask.TaskInfoManager) this.g.getValue());
    }

    public static final synthetic String h(com.yunke.helper.autoTask.AutoTaskQueueService p0)
    {
        return p0.b0();
    }

    private final com.yunke.helper.autoTask.TaskOtherManager h0()
    {
        return ((com.yunke.helper.autoTask.TaskOtherManager) this.k.getValue());
    }

    public static final synthetic java.util.List i()
    {
        return com.yunke.helper.autoTask.AutoTaskQueueService.r;
    }

    private final com.yunke.helper.autoTask.VideoCommentTaskManager i0()
    {
        return ((com.yunke.helper.autoTask.VideoCommentTaskManager) this.c.getValue());
    }

    public static final synthetic com.yunke.helper.autoTask.VideoCommentTaskManager j(com.yunke.helper.autoTask.AutoTaskQueueService p0)
    {
        return p0.i0();
    }

    private final com.yunke.helper.autoTask.WeChatTasksManager j0()
    {
        return ((com.yunke.helper.autoTask.WeChatTasksManager) this.l.getValue());
    }

    public static final synthetic void k(com.yunke.helper.autoTask.AutoTaskQueueService p0, retrofit2.Call p1, Throwable p2, String p3, com.yunke.repository.db.table.PendingTasksModel p4)
    {
        p0.k0(p1, p2, p3, p4);
        return;
    }

    private final void k0(retrofit2.Call p2, Throwable p3, String p4, com.yunke.repository.db.table.PendingTasksModel p5)
    {
        com.yunke.helper.autoTask.AiAutoDBUtil.a.C(p2, p3, p4, p5);
        this.S(p4);
        return;
    }

    public static final synthetic void l(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.PendingTasksModel p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        p0.l0(p1, p2, p3, p4);
        return;
    }

    private final void l0(String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.PendingTasksModel p12, com.yunke.repository.db.table.AppInstanceModel p13)
    {
        this.Y().a(p10, p11, p12, p13, new com.yunke.helper.autoTask.AutoTaskQueueService$v(this), new com.yunke.helper.autoTask.AutoTaskQueueService$w(this), new com.yunke.helper.autoTask.AutoTaskQueueService$x(this, p10), new com.yunke.helper.autoTask.AutoTaskQueueService$y(this));
        return;
    }

    public static final synthetic void m(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        p0.n0(p1, p2);
        return;
    }

    static synthetic void m0(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.PendingTasksModel p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.l0(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void n(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.PendingTasksModel p3)
    {
        p0.o0(p1, p2, p3);
        return;
    }

    private final void n0(String p10, com.yunke.common.net.entity.TaskEntity p11)
    {
        this.j0().d(p10, p11, this, new com.yunke.helper.autoTask.AutoTaskQueueService$z(this), com.yunke.helper.autoTask.AutoTaskQueueService$a0.a, new com.yunke.helper.autoTask.AutoTaskQueueService$b0(this, p11), new com.yunke.helper.autoTask.AutoTaskQueueService$c0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$d0(this));
        return;
    }

    public static final synthetic void o(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, boolean p2)
    {
        p0.p0(p1, p2);
        return;
    }

    private final void o0(String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.PendingTasksModel p12)
    {
        this.Y().c(p10, p11, p12, new com.yunke.helper.autoTask.AutoTaskQueueService$e0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$f0(this), com.yunke.helper.autoTask.AutoTaskQueueService$g0.a, new com.yunke.helper.autoTask.AutoTaskQueueService$h0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$i0(this));
        return;
    }

    public static final synthetic void p(com.yunke.helper.autoTask.AutoTaskQueueService p0)
    {
        p0.q0();
        return;
    }

    private final void p0(String p1, boolean p2)
    {
        this.b = p2;
        this.V0(p1, p2);
        this.S(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.PendingTasksModel p3)
    {
        p0.t0(p1, p2, p3);
        return;
    }

    private final void q0()
    {
        com.yunke.helper.autoTask.AiRestUtil.a.a(this.a);
        return;
    }

    public static final synthetic void r(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.PendingTasksModel p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        p0.u0(p1, p2, p3, p4);
        return;
    }

    private final void r0(String p4, String p5)
    {
        this.h0().a(this.a, new com.yunke.helper.autoTask.AutoTaskQueueService$j0(this, p4, p5), com.yunke.helper.autoTask.AutoTaskQueueService$k0.a, new com.yunke.helper.autoTask.AutoTaskQueueService$l0(this));
        return;
    }

    public static final synthetic boolean s()
    {
        return com.yunke.helper.autoTask.AutoTaskQueueService.p;
    }

    private final void s0(String p10, android.content.Intent p11, boolean p12)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("handleTaskType，");
        v0_1.append(p10);
        com.yunke.util.j.c("AutoTaskQueueService", v0_1.toString());
        this.a = 0;
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.helper.autoTask.AutoTaskQueueService$m0(p10, this, p11, p12, 0), 2, 0);
        return;
    }

    public static final synthetic boolean t(com.yunke.helper.autoTask.AutoTaskQueueService p0)
    {
        return p0.a;
    }

    private final void t0(String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.PendingTasksModel p12)
    {
        this.Y().d(p10, p11, p12, new com.yunke.helper.autoTask.AutoTaskQueueService$n0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$o0(this), com.yunke.helper.autoTask.AutoTaskQueueService$p0.a, new com.yunke.helper.autoTask.AutoTaskQueueService$q0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$r0(this));
        return;
    }

    public static final synthetic boolean u()
    {
        return com.yunke.helper.autoTask.AutoTaskQueueService.q;
    }

    private final void u0(String p9, com.yunke.common.net.entity.TaskEntity p10, com.yunke.repository.db.table.PendingTasksModel p11, com.yunke.repository.db.table.AppInstanceModel p12)
    {
        String v4_0 = p10.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "task.taskKey");
        com.yunke.repository.db.table.AppInstanceModel v9_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this, p9, 2, v4_0, 0, 16, 0);
        com.yunke.util.TaskAutoManager v0_3 = ((Number) v9_1.getFirst()).intValue();
        if (v0_3 == null) {
            this.U0(p10, p12);
            return;
        } else {
            if (v0_3 == 1) {
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this, p9, p11.getTaskKey(), "SERVICE_小红书组合任务多开账号已执行完", 0, 16, 0);
                this.S(p9);
                return;
            } else {
                if (v0_3 == 2) {
                    this.U0(p10, ((com.yunke.repository.db.table.AppInstanceModel) v9_1.getSecond()));
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public static final synthetic boolean v()
    {
        return com.yunke.helper.autoTask.AutoTaskQueueService.o;
    }

    static synthetic void v0(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1, com.yunke.common.net.entity.TaskEntity p2, com.yunke.repository.db.table.PendingTasksModel p3, com.yunke.repository.db.table.AppInstanceModel p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.u0(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void w(com.yunke.helper.autoTask.AutoTaskQueueService p0, java.util.List p1, String p2, boolean p3)
    {
        p0.x0(p1, p2, p3);
        return;
    }

    private final boolean w0()
    {
        int v2 = 0;
        int v0_2 = com.yunke.helper.autoTask.AiAutoDBUtil.x(com.yunke.helper.autoTask.AiAutoDBUtil.a, 0, 1, 0);
        if ((v0_2 == 0) || (v0_2.isEmpty())) {
            v2 = 1;
        }
        return (v2 ^ 1);
    }

    public static final synthetic void x(com.yunke.helper.autoTask.AutoTaskQueueService p0, com.yunke.repository.db.table.AggregateChatModel p1, String p2, boolean p3)
    {
        p0.y0(p1, p2, p3);
        return;
    }

    private final void x0(java.util.List p9, String p10, boolean p11)
    {
        this.c0().d(p9, p10, p11, com.yunke.helper.autoTask.AutoTaskQueueService.q, new com.yunke.helper.autoTask.AutoTaskQueueService$s0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$t0(this), new com.yunke.helper.autoTask.AutoTaskQueueService$u0(this));
        return;
    }

    public static final synthetic void y(com.yunke.helper.autoTask.AutoTaskQueueService p0, boolean p1, String p2, java.util.List p3, String p4, boolean p5)
    {
        p0.B0(p1, p2, p3, p4, p5);
        return;
    }

    private final void y0(com.yunke.repository.db.table.AggregateChatModel p3, String p4, boolean p5)
    {
        if (!com.yunke.helper.utils.PlatformMessageTypeUtil.a.d(p3.getPushType())) {
            java.util.List v3_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
            if (v3_2 != null) {
                this.x0(v3_2, p4, p5);
            }
            return;
        } else {
            this.N0(p3, p4, p5);
            return;
        }
    }

    public static final synthetic void z(com.yunke.helper.autoTask.AutoTaskQueueService p0, String p1)
    {
        p0.G0(p1);
        return;
    }

    private final void z0()
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.helper.autoTask.AutoTaskQueueService$postImgAsync$1(this, 0), 2, 0);
        return;
    }

    public final void C0(android.content.Intent p2)
    {
        if (p2 != null) {
            String v2_2 = p2.getStringExtra("type");
            if ((v2_2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "cancel"))) {
                String v2_4 = com.yunke.util.TaskAutoManager.a;
                if (v2_4.k()) {
                    v2_4.u(0);
                    com.yunke.util.j.c("AutoTaskQueueService", "主动中断，初始化状态");
                }
            }
        }
        return;
    }

    public final void D0()
    {
        com.yunke.util.j.c("AutoTaskQueueService", "--restTask，初始化脚本，准备执行---");
        com.yunke.helper.autoTask.AiRestUtil.a.e();
        return;
    }

    public final void Q0(String p3, com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskEntity");
        com.yunke.helper.autoTask.AiNetUtil.a.d(p3, p4, new com.yunke.helper.autoTask.AutoTaskQueueService$startWakeUpTask$1(this));
        return;
    }

    public final void T0(String p10, com.yunke.repository.db.table.PendingTasksModel p11)
    {
        kotlin.Triple v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskModel");
        if (com.yunke.helper.autoTask.AutoTaskQueueService.r.contains(p11.getTaskType())) {
            v1_0 = p10;
        } else {
            com.yunke.repository.db.table.AppInstanceModel v10_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this, p10, 0, p11.getTaskKey(), 0, 16, 0);
            v1_0 = p10;
            kotlin.Triple v2_3 = ((Number) v10_1.getFirst()).intValue();
            if (v2_3 == null) {
                com.yunke.helper.autoTask.AutoTaskQueueService.e0(this, p10, p11, 0, 4, 0);
                return;
            } else {
                if (v2_3 == 1) {
                    com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, this, p10, p11.getTaskKey(), "SERVICE_查看当前任务是否满足多开账户", 0, 16, 0);
                    this.S(p10);
                    return;
                } else {
                    if (v2_3 == 2) {
                        this.d0(p10, p11, ((com.yunke.repository.db.table.AppInstanceModel) v10_1.getSecond()));
                        return;
                    }
                }
            }
        }
        com.yunke.helper.autoTask.AutoTaskQueueService.e0(this, v1_0, p11, 0, 4, 0);
        return;
    }

    public final void V(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        com.yunke.util.j.c("AutoTaskQueueService", "---getAiQuota--");
        if (!com.yunke.util.TaskAutoManager.a.n("key_auto_task_queue_ai")) {
            this.X().d(p4, new com.yunke.helper.autoTask.AutoTaskQueueService$i(p5, this, p4));
            return;
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "--时间到达上限60分钟了，执行下一个动态任务--");
            com.yunke.common.util.a.b(this, "AI功能到达上限");
            if (p5 != null) {
                com.yunke.repository.db.AppDB.Companion.get(this).getPendingTasksDao().pendingTasksDeleteTask(p4, p5);
            }
            this.S(p4);
            return;
        }
    }

    public final void W0(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        com.yunke.helper.autoTask.AiNetUtil v0_4 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.autoTask.AutoTaskQueueService$updateTaskStatus$1 v1_4 = new StringBuilder();
        v1_4.append("AutoTaskQueueService---key:");
        v1_4.append(p5);
        com.yunke.util.j.c(v0_4, v1_4.toString());
        com.yunke.helper.autoTask.AiNetUtil.a.e(p4, p5, new com.yunke.helper.autoTask.AutoTaskQueueService$updateTaskStatus$1(this));
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        com.yunke.util.j.a("AutoTaskQueueService", "Service销毁，清理管理器资源");
        return;
    }

    protected void onHandleIntent(android.content.Intent p9)
    {
        if (com.yunke.util.TaskGlobalTimesManager.p(com.yunke.util.TaskGlobalTimesManager.a, "key_start_time", 10, 0, 4, 0)) {
            com.yunke.util.j.c("AutoTaskQueueService", "时间正常，正常进入");
            int v1_8 = com.yunke.util.TaskAutoManager.a;
            int v2_0 = v1_8.l();
            String v3_4 = new StringBuilder();
            v3_4.append("--isRunning--");
            v3_4.append(v2_0);
            com.yunke.util.j.c("AutoTaskQueueService", v3_4.toString());
            if (!v1_8.l()) {
                android.app.Application v0_28 = com.yunke.helper.autoTask.AiOpenUtil.a;
                v0_28.c();
                int v2_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mContext");
                v0_28.b(v2_2);
                if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                    if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(1) > 0) {
                        if (!com.yunke.helper.task.TaskId.get().isDBTLive) {
                            try {
                                if (!v1_8.l()) {
                                    v1_8.v(1);
                                    try {
                                        android.app.Application v0_42;
                                        if (!com.hjq.permissions.g0.j(this, new String[] {"android.permission.READ_PHONE_STATE"}))) {
                                            v0_42 = 0;
                                        } else {
                                            com.yunke.util.j.a("AutoTaskQueueService", "电话状态--有权限");
                                            v0_42 = com.yunke.common.utils.y.f().t();
                                        }
                                    } catch (Exception) {
                                        com.yunke.util.TaskAutoManager.a.v(0);
                                        return;
                                    }
                                    if (com.yunke.helper.utils.PermissionCheckUtil.a.a(this, this.a)) {
                                        if (v0_42 == null) {
                                            com.yunke.util.j.a("AutoTaskQueueService", "电话状态===false");
                                            android.app.Application v0_47 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                                            v0_47.q1(this);
                                            v0_47.g0();
                                            com.yunke.util.TaskAutoManager v4_8 = v0_47.p0();
                                            v0_47.t(this, v4_8);
                                            String v5_0 = 0;
                                            if (com.yunke.helper.autoTask.AiGetAppSettingUtil.A(com.yunke.helper.autoTask.AiGetAppSettingUtil.a, 0, 1, 0)) {
                                                android.app.Application v0_51 = this.w0();
                                                if (v4_8 == null) {
                                                    if (v0_51 != null) {
                                                        com.yunke.util.j.a("AutoTaskQueueService", "托管勾选了需RPA执行的功能，跳过快速收发退出判断，继续执行任务队列");
                                                    }
                                                } else {
                                                    if (!v4_8.isEmpty()) {
                                                        if (v0_51 != null) {
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
                                                            if ((v4_8 == null) || (!v4_8.isEmpty())) {
                                                                android.app.Application v0_2 = v4_8.iterator();
                                                                while (v0_2.hasNext()) {
                                                                    int v1_4 = ((String) v0_2.next());
                                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_4, "qw")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_4, "wechat"))) {
                                                                        if (p9 != null) {
                                                                            v5_0 = p9.getStringExtra("type");
                                                                        }
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_0, "startTask")) {
                                                                            android.app.Application v0_11 = com.yunke.helper.rpa.PeerRpaMutex.a.d(this);
                                                                            if (!(v0_11 instanceof com.yunke.helper.rpa.PeerRpaMutex$State$Busy)) {
                                                                                kotlin.jvm.internal.Intrinsics.areEqual(v0_11, com.yunke.helper.rpa.PeerRpaMutex$State$Free.a);
                                                                            } else {
                                                                                com.yunke.util.TaskAutoManager.a.v(0);
                                                                                int v1_16 = com.yunke.helper.UiApp.mContext;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "mContext");
                                                                                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v1_16, 0);
                                                                                android.app.Application v0_15 = ((com.yunke.helper.rpa.PeerRpaMutex$State$Busy) v0_11).d();
                                                                                int v1_18 = new StringBuilder();
                                                                                v1_18.append("对方App(com.android.tback)忙(");
                                                                                v1_18.append(v0_15);
                                                                                v1_18.append(")，本轮托管让路---");
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v1_18.toString());
                                                                                return;
                                                                            }
                                                                        }
                                                                        android.app.Application v0_12;
                                                                        if (p9 == null) {
                                                                            v0_12 = 0;
                                                                        } else {
                                                                            v0_12 = p9.getBooleanExtra("isFromMqtt", 0);
                                                                        }
                                                                        int v1_14;
                                                                        if (p9 == null) {
                                                                            v1_14 = 0;
                                                                        } else {
                                                                            v1_14 = p9.getBooleanExtra("saveImg", 0);
                                                                        }
                                                                        if (p9 != null) {
                                                                            String v3_6 = p9.getStringExtra("type");
                                                                            if (v3_6 != null) {
                                                                                String v5_2 = new StringBuilder();
                                                                                v5_2.append("isFromMqtt---");
                                                                                v5_2.append(v0_12);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v5_2.toString());
                                                                                com.yunke.util.TaskAutoManager.a.w(0);
                                                                                this.s0(v3_6, p9, v0_12);
                                                                            }
                                                                        }
                                                                        this.H0(v1_14);
                                                                        this.z0();
                                                                        return;
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                            android.app.Application v0_4 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a;
                                                            if (v0_4.w()) {
                                                                com.yunke.util.j.a("AutoTaskQueueService", "微信/企微平台都已开启快速收发，退出服务");
                                                                com.yunke.util.TaskAutoManager.a.v(0);
                                                                com.yunke.helper.autoTask.AiRestUtil.a.c(0);
                                                                if ((v0_4.x()) && (!v0_4.z(0))) {
                                                                    com.yunke.helper.ui.windows.Windows.a.K();
                                                                }
                                                                com.yunke.helper.ui.windows.Windows v9_7 = com.yunke.helper.autoTask.AITaskTimeUtil.a;
                                                                android.app.Application v0_5 = com.yunke.helper.UiApp.mContext;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "mContext");
                                                                v9_7.h(v0_5, v9_7.a());
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                v1_8.v(0);
                                                com.yunke.helper.autoTask.AiRestUtil.a.c(0);
                                                com.yunke.helper.ui.windows.Windows v9_12 = com.yunke.helper.autoTask.AITaskTimeUtil.a;
                                                android.app.Application v0_18 = com.yunke.helper.UiApp.mContext;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "mContext");
                                                v9_12.h(v0_18, v9_12.a());
                                                return;
                                            }
                                        } else {
                                            com.yunke.util.j.a("AutoTaskQueueService", "电话进行中，忽略");
                                            v1_8.v(0);
                                            return;
                                        }
                                    } else {
                                        v1_8.v(0);
                                        return;
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "服务已经在运行中，跳过本次执行");
                                    return;
                                }
                            } catch (android.app.Application v0_38) {
                                throw v0_38;
                            }
                        } else {
                            com.yunke.util.j.c("AutoTaskQueueService", "导播台在执行任务");
                            v1_8.v(0);
                            return;
                        }
                    } else {
                        com.yunke.util.j.c("AutoTaskQueueService", "当前不在时间范围或者配置有问题，不去执行托管服务---");
                        this.C0(p9);
                        return;
                    }
                } else {
                    android.app.Application v0_24 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_24, "mContext");
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(v0_24, 0);
                    com.yunke.util.j.c("AutoTaskQueueService", "当前有脚本在执行，跳过本次执行---");
                    return;
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "服务已经在运行中，跳过本次执行");
                return;
            }
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "时间戳未超过,不重新进入");
            this.C0(p9);
            return;
        }
    }
}
