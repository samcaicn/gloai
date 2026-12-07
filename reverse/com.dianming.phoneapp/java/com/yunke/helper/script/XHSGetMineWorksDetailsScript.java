package com.yunke.helper.script;
public final class XHSGetMineWorksDetailsScript {
    public static final com.yunke.helper.script.XHSGetMineWorksDetailsScript a;
    private static String b;
    private static boolean c;
    private static com.yunke.repository.model.XHSExecuteUserModel d;
    private static java.util.List e;
    private static java.util.List f;
    private static int g;
    private static long h;
    public static final int i;

    static XHSGetMineWorksDetailsScript()
    {
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.a = new com.yunke.helper.script.XHSGetMineWorksDetailsScript();
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.b = "";
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.e = new java.util.ArrayList();
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.f = new java.util.ArrayList();
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.i = 8;
        return;
    }

    private XHSGetMineWorksDetailsScript()
    {
        return;
    }

    private final void A()
    {
        String v2_0 = 0;
        String v0_3 = new com.yunke.repository.model.TokerWorksDetailsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v0_3.setWorks(com.yunke.helper.script.XHSGetMineWorksDetailsScript.e);
        v0_3.setSource(2);
        String v1_2 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_2 = 0;
        }
        v0_3.setThirdUserId(v1_2.getThirdUserId());
        String v1_4 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_4 = 0;
        }
        v0_3.setNickName(v1_4.getNickName());
        String v1_7 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_7 = 0;
        }
        v0_3.setAvatar(v1_7.getAvatar());
        String v1_9 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_9 = 0;
        }
        v0_3.setLike(v1_9.getLike());
        String v1_11 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_11 = 0;
        }
        v0_3.setFollowing(v1_11.getFollowing());
        String v1_13 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_13 = 0;
        }
        v0_3.setFollower(v1_13.getFollower());
        String v1_15 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_15 = 0;
        }
        v0_3.setFriends(v1_15.getFriends());
        String v1_17 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_17 = 0;
        }
        v0_3.setSign(v1_17.getSign());
        String v1_19 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        if (v1_19 != null) {
            v2_0 = v1_19;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
        }
        v0_3.setLabels(v2_0.getLabels());
        String v1_23 = com.yunke.common.net.d.witchNewWxz().s(v0_3).execute();
        String v2_2 = com.yunke.helper.script.Script.a.n();
        String v0_4 = com.blankj.utilcode.util.k0.v(v0_3);
        String v1_25 = com.yunke.util.GsonUtils.a.d(v1_23.body());
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("提交单个记录task result ");
        v3_0.append(v0_4);
        v3_0.append("----");
        v3_0.append(v1_25);
        com.yunke.util.j.a(v2_2, v3_0.toString());
        return;
    }

    private final void B(String p4, boolean p5)
    {
        android.app.Application v5_1;
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("---getResult--result:");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        if (!this.e()) {
            v5_1 = 3;
        } else {
            v5_1 = -1;
        }
        android.app.Application v4_3 = com.yunke.util.GsonUtils.a.d(new com.yunke.common.net.request.TaskCompleteBody().userId(com.yunke.common.i.d().getUserId()).taskKey(p4).doStatus(v5_1));
        android.content.Intent v0_4 = new android.content.Intent();
        v0_4.putExtra("type", 2);
        v0_4.putExtra("body", v4_3);
        v0_4.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_4);
        return;
    }

    private final void C(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.XHSGetMineWorksDetailsScript.h) > 1000) {
            com.yunke.helper.script.XHSGetMineWorksDetailsScript.h = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String D(String p3)
    {
        return new kotlin.text.Regex("[一-龥]+").replace(p3, "");
    }

    private final String E(String p7, java.util.List p8)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            java.util.Iterator v8_1 = p8.iterator();
            String v0_1 = p7;
            while (v8_1.hasNext()) {
                v0_1 = kotlin.text.StringsKt.replace$default(v0_1, ((String) v8_1.next()), "", 0, 4, 0);
            }
            return v0_1;
        } else {
            return "";
        }
    }

    private final void F()
    {
        String v0_1 = com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -300), (com.blankj.utilcode.util.g1.d() / 2), ((com.blankj.utilcode.util.g1.c() / 2) + -300), 1300, 0, 0, 64, 0);
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("checkVideo scroll=");
        v2_1.append(v0_1);
        com.yunke.util.j.a(v1_2, v2_1.toString());
        return;
    }

    private final boolean G(com.yunke.rpa.uni.UiObject p4)
    {
        if (!com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表不能滚动");
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return 1;
        }
    }

    private final void H()
    {
        if (!this.e()) {
            int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) v6) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), v6, 1300, 0, 0, 64, 0);
            return;
        } else {
            return;
        }
    }

    private final Object I(kotlin.coroutines.Continuation p14)
    {
        if (!this.e()) {
            int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) v6) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), v6, 1300, 0, 0, 64, 0);
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void J(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean L(com.yunke.helper.script.XHSGetMineWorksDetailsScript p0, String p1, Boolean p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "";
        }
        if ((p4 & 2) != 0) {
            p2 = Boolean.FALSE;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.K(p1, p2, p3);
    }

    private final boolean M(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        if (p6) {
            com.yunke.helper.script.XHSGetMineWorksDetailsScript.b = p6;
        }
        if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
            if (!this.e()) {
                String v1_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
                boolean v6_2 = com.yunke.helper.utils.AppUtils.a.l(v1_0);
                String v3_1 = new StringBuilder();
                v3_1.append("appVersion:");
                v3_1.append(v6_2);
                com.yunke.util.LogUtils.a.c(v3_1.toString());
                String v1_3 = new StringBuilder();
                v1_3.append("已装版本：小红书V");
                v1_3.append(v6_2);
                this.C(v1_3.toString());
                this.C("通过检查");
                if (!p7) {
                    boolean v7_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "mContext");
                    com.yunke.helper.script.util.XhsScriptUtil.a.i(v7_1);
                    com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                    this.u();
                }
                this.C("正在启动小红书，请勿操作");
                if (!this.e()) {
                    boolean v6_11 = com.yunke.helper.script.util.WeworkScriptUtil.a;
                    v6_11.l();
                    if (!this.e()) {
                        if (this.y()) {
                            if (!this.e()) {
                                v6_11.s();
                                if (!this.e()) {
                                    if (this.j()) {
                                        boolean v6_14 = this.q();
                                        boolean v7_7 = com.yunke.helper.script.Script.a.n();
                                        String v1_5 = new StringBuilder();
                                        v1_5.append("taskState=");
                                        v1_5.append(v6_14);
                                        com.yunke.util.j.a(v7_7, v1_5.toString());
                                        this.A();
                                        if (!this.e()) {
                                            return v6_14;
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            this.C("未安装小红书...");
            return 0;
        }
    }

    static synthetic boolean N(com.yunke.helper.script.XHSGetMineWorksDetailsScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.M(p1, p2);
    }

    private final boolean O(android.graphics.Bitmap p4, com.yunke.rpa.uni.UiObject p5, java.io.File p6)
    {
        try {
            android.graphics.Bitmap$CompressFormat v5_4;
            boolean v4_2 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(p4, p5.l().left, p5.l().top, p5.l().width(), p5.l().height()));
        } catch (Exception) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "截屏报错");
            return 0;
        }
        if (android.os.Build$VERSION.SDK_INT < 30) {
            v5_4 = android.graphics.Bitmap$CompressFormat.WEBP;
        } else {
            v5_4 = com.yunke.helper.script.i.a();
        }
        return com.blankj.utilcode.util.l0.u0(v4_2, p6, v5_4);
    }

    private final String P(String p2)
    {
        return kotlin.text.StringsKt.take(p2, 10);
    }

    public static final synthetic Object a(com.yunke.helper.script.XHSGetMineWorksDetailsScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    private final void b(com.yunke.repository.model.TokerWorksDetailModel p3, boolean p4)
    {
        if (p4 == null) {
            java.util.List v4_1 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.e;
            if ((v4_1 == null) || (!v4_1.isEmpty())) {
                java.util.List v4_10 = v4_1.iterator();
                while (v4_10.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TokerWorksDetailModel) v4_10.next()).getName(), p3.getName())) {
                        return;
                    }
                }
            }
            p3.setWorkId(this.d(p3.getName()));
            com.yunke.helper.script.XHSGetMineWorksDetailsScript.e.add(p3);
            return;
        } else {
            java.util.List v4_5 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.e;
            if ((v4_5 == null) || (!v4_5.isEmpty())) {
                java.util.List v4_6 = v4_5.iterator();
                while (v4_6.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TokerWorksDetailModel) v4_6.next()).getPublishDate(), p3.getPublishDate())) {
                        return;
                    }
                }
            }
            p3.setWorkId(this.d(p3.getPublishDate()));
            com.yunke.helper.script.XHSGetMineWorksDetailsScript.e.add(p3);
            return;
        }
    }

    private final String d(String p3)
    {
        String v0_4 = java.security.MessageDigest.getInstance("MD5");
        String v3_3 = p3.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "this as java.lang.String).getBytes(charset)");
        String v3_2 = new java.math.BigInteger(1, v0_4.digest(v3_3)).toString(16);
        while (v3_2.length() < 32) {
            String v0_7 = new StringBuilder();
            v0_7.append("0");
            v0_7.append(v3_2);
            v3_2 = v0_7.toString();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "md5");
        return v3_2;
    }

    private final boolean e()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.g;
            if (v2_1 == null) {
                com.yunke.helper.script.XHSGetMineWorksDetailsScript.g = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                if (com.yunke.helper.script.XHSGetMineWorksDetailsScript.b.length() > 0) {
                    this.B(com.yunke.helper.script.XHSGetMineWorksDetailsScript.b, 1);
                }
            }
        }
        return v1;
    }

    private final String f()
    {
        String v0_6 = com.yunke.helper.UiApp.mContext.getSystemService("clipboard");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type android.content.ClipboardManager");
        String v0_9 = ((android.content.ClipboardManager) v0_6);
        if (v0_9.hasPrimaryClip()) {
            String v1_1 = v0_9.getPrimaryClipDescription();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if (v1_1.hasMimeType("text/plain")) {
                String v0_4 = v0_9.getPrimaryClip();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                String v0_8 = v0_4.getItemAt(0).getText().toString();
                String v1_6 = com.yunke.helper.script.Script.a.n();
                String v2_2 = new StringBuilder();
                v2_2.append("剪贴板内容：");
                v2_2.append(v0_8);
                com.yunke.util.j.a(v1_6, v2_2.toString());
                return v0_8;
            }
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "剪贴板中没有文本数据");
        return "";
    }

    private final java.util.List g(String p7, String p8)
    {
        return kotlin.text.StringsKt.split$default(p7, new String[] {p8}), 0, 0, 2, 0);
    }

    private final String h(String p5)
    {
        String v0_0 = 0;
        StringBuilder v1_0 = 0;
        while (v0_0 < p5.length()) {
            if (p5.charAt(v0_0) == 45) {
                v1_0++;
            }
            v0_0++;
        }
        if (v1_0 != 2) {
            String v0_3 = this.i();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_3);
            v1_1.append("-");
            v1_1.append(p5);
            return v1_1.toString();
        } else {
            return p5;
        }
    }

    private final int i()
    {
        return java.util.Calendar.getInstance().get(1);
    }

    private final boolean j()
    {
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.d = new com.yunke.repository.model.XHSExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        boolean v0_2 = this.k();
        if (!v0_2) {
            v0_2 = this.k();
        }
        com.yunke.rpa.api.By.a.P0(1500);
        return v0_2;
    }

    private final boolean k()
    {
        if (!this.e()) {
            com.yunke.repository.db.dao.XHSAvatarDao v1_34 = com.yunke.rpa.api.By.a;
            String v3_2 = v1_34.q("android.widget.TextView").n0("我").P(1000);
            if (v3_2 != null) {
                okhttp3.MultipartBody$Part$Companion v6_0 = v3_2.u0();
                if ((v6_0 == null) || ((!v6_0.isClickable()) || (!v6_0.isEnabled()))) {
                    com.yunke.rpa.uni.UiObject.s0(v3_2, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v6_0, 0, 0, 2, 0);
                }
                okhttp3.MediaType v13_7;
                v1_34.P0(2500);
                this.v();
                okhttp3.MultipartBody$Part$Companion v6_5 = v1_34.D("头像,").w0(1).P(3000);
                String v11_1 = com.yunke.helper.script.Script.a;
                String v12_2 = v11_1.n();
                if (v6_5 == null) {
                    v13_7 = 0;
                } else {
                    v13_7 = 1;
                }
                String v14_4;
                if (v6_5 == null) {
                    v14_4 = 0;
                } else {
                    v14_4 = v6_5.l();
                }
                okhttp3.MediaType$Companion v15_8 = new StringBuilder();
                v15_8.append("userAvatarNode!=null ");
                v15_8.append(v13_7);
                v15_8.append(" bounds=");
                v15_8.append(v14_4);
                com.yunke.util.j.a(v12_2, v15_8.toString());
                if (v6_5 == null) {
                    String v5_19;
                    this.v();
                    v6_5 = v1_34.D("头像,").w0(1).P(3000);
                    String v3_27 = v11_1.n();
                    if (v6_5 == null) {
                        v5_19 = 0;
                    } else {
                        v5_19 = 1;
                    }
                    okhttp3.MediaType v9_30;
                    if (v6_5 == null) {
                        v9_30 = 0;
                    } else {
                        v9_30 = v6_5.l();
                    }
                    String v10_17 = new StringBuilder();
                    v10_17.append("2222---userAvatarNode!=null ");
                    v10_17.append(v5_19);
                    v10_17.append(" bounds=");
                    v10_17.append(v9_30);
                    v10_17.append(" homeToTop重试");
                    com.yunke.util.j.a(v3_27, v10_17.toString());
                    if (v6_5 == null) {
                        return 0;
                    }
                }
                String v5_1;
                com.yunke.repository.db.dao.XHSAvatarDao v1_2 = com.yunke.rpa.uni.BySelector.G(v1_34.n(v6_5.l().right, v6_5.l().top, com.blankj.utilcode.util.g1.d(), v6_5.l().bottom).m("TextView"), 0, 1, 0);
                String v4_0 = v11_1.n();
                if (v1_2 == null) {
                    v5_1 = 0;
                } else {
                    v5_1 = 1;
                }
                okhttp3.MediaType v9_3 = new StringBuilder();
                v9_3.append("tvArray!=null ");
                v9_3.append(v5_1);
                com.yunke.util.j.a(v4_0, v9_3.toString());
                if ((v1_2 != null) && (!v1_2.isEmpty())) {
                    String v4_3 = v1_2.size();
                    okhttp3.MediaType v9_4 = 0;
                    String v10_1 = "";
                    while (v9_4 < v4_3) {
                        if (!this.e()) {
                            String v12_5 = com.yunke.helper.script.Script.a.n();
                            okhttp3.MediaType v13_10 = ((com.yunke.rpa.uni.UiObject) v1_2.get(v9_4)).Q0();
                            String v14_6 = new StringBuilder();
                            v14_6.append("tvArray[");
                            v14_6.append(v9_4);
                            v14_6.append("] ");
                            v14_6.append(v13_10);
                            v14_6.append(" ");
                            com.yunke.util.j.a(v12_5, v14_6.toString());
                            if (v9_4 == null) {
                                v10_1 = ((com.yunke.rpa.uni.UiObject) v1_2.get(v9_4)).Q0();
                            }
                            v9_4++;
                        } else {
                            return 0;
                        }
                    }
                    String v4_9;
                    com.yunke.repository.db.dao.XHSAvatarDao v1_3 = com.yunke.rpa.api.By.a;
                    String v4_6 = v1_3.q("TextView").r0("小红书号：").P(2000);
                    if (v4_6 == null) {
                        v4_9 = 0;
                    } else {
                        String v4_7 = v4_6.Q0();
                        if (v4_7 == null) {
                        } else {
                            String v4_8 = v4_7.substring(5);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "this as java.lang.String).substring(startIndex)");
                            if (v4_8 == null) {
                            } else {
                                v4_9 = kotlin.text.StringsKt.trim(v4_8).toString();
                            }
                        }
                    }
                    String v3_6;
                    String v4_11 = String.valueOf(v4_9);
                    String v3_5 = v1_3.q("TextView").r0("IP属地：").P(2000);
                    if (v3_5 == null) {
                        v3_6 = 0;
                    } else {
                        v3_6 = v3_5.Q0();
                    }
                    if ((v3_6 == null) || (android.text.TextUtils.isEmpty(v3_6))) {
                        v3_6 = "";
                    }
                    okhttp3.MediaType v9_10 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v9_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v9_10 = 0;
                    }
                    v9_10.setSign(v3_6);
                    String v3_7 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v3_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v3_7 = 0;
                    }
                    v3_7.setNickName(v10_1);
                    String v3_8 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v3_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v3_8 = 0;
                    }
                    String v3_13;
                    v3_8.setThirdUserId(v4_11);
                    okhttp3.MediaType v9_13 = com.yunke.rpa.uni.BySelector.Q(v1_3.q("android.widget.Button").x("关注"), 0, 1, 0);
                    String v10_5 = com.yunke.rpa.uni.BySelector.Q(v1_3.q("android.widget.Button").x("粉丝"), 0, 1, 0);
                    String v3_12 = com.yunke.rpa.uni.BySelector.Q(v1_3.q("android.widget.Button").x("获赞与收藏"), 0, 1, 0);
                    if (v3_12 == null) {
                        v3_13 = 0;
                    } else {
                        Object v18_0 = v3_12.F();
                        if (v18_0 == null) {
                        } else {
                            v3_13 = kotlin.text.StringsKt.replace$default(v18_0, "获赞与收藏", "", 0, 4, 0);
                        }
                    }
                    String v10_6;
                    String v3_14 = String.valueOf(v3_13);
                    if (v10_5 == null) {
                        v10_6 = 0;
                    } else {
                        Object v18_1 = v10_5.F();
                        if (v18_1 == null) {
                        } else {
                            v10_6 = kotlin.text.StringsKt.replace$default(v18_1, "粉丝", "", 0, 4, 0);
                        }
                    }
                    okhttp3.MediaType v9_15;
                    String v10_7 = String.valueOf(v10_6);
                    if (v9_13 == null) {
                        v9_15 = 0;
                    } else {
                        Object v18_2 = v9_13.F();
                        if (v18_2 == null) {
                        } else {
                            v9_15 = kotlin.text.StringsKt.replace$default(v18_2, "关注", "", 0, 4, 0);
                        }
                    }
                    okhttp3.MediaType v9_17 = String.valueOf(v9_15);
                    okhttp3.MediaType v13_1 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v13_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v13_1 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(v3_14)) {
                        v3_14 = "0";
                    }
                    v13_1.setLike(v3_14);
                    String v3_15 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v3_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v3_15 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(v10_7)) {
                        v10_7 = "0";
                    }
                    v3_15.setFollower(v10_7);
                    String v3_16 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v3_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v3_16 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(v9_17)) {
                        v9_17 = "0";
                    }
                    v3_16.setFollowing(v9_17);
                    String v3_17 = com.yunke.helper.script.Script.a;
                    okhttp3.MediaType v9_18 = v3_17.n();
                    String v10_9 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v10_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v10_9 = 0;
                    }
                    String v10_10 = v10_9.getLike();
                    okhttp3.MediaType v13_3 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v13_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v13_3 = 0;
                    }
                    okhttp3.MediaType v13_4 = v13_3.getFollower();
                    String v14_1 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                    if (v14_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v14_1 = 0;
                    }
                    String v14_2 = v14_1.getFollowing();
                    okhttp3.MediaType$Companion v15_4 = new StringBuilder();
                    v15_4.append(v10_10);
                    v15_4.append("----");
                    v15_4.append(v13_4);
                    v15_4.append("----");
                    v15_4.append(v14_2);
                    com.yunke.util.j.a(v9_18, v15_4.toString());
                    if (!this.e()) {
                        okhttp3.MediaType v9_20 = this.t(v4_11);
                        if (v9_20 != null) {
                            if (v9_20.getUrl().length() != 0) {
                                com.yunke.repository.model.XHSExecuteUserModel v8_1;
                                com.yunke.repository.db.dao.XHSAvatarDao v1_7 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                                if (v1_7 != null) {
                                    v8_1 = v1_7;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                    v8_1 = 0;
                                }
                                v8_1.setAvatar(v9_20.getUrl());
                            } else {
                                com.yunke.repository.db.dao.XHSAvatarDao v1_10 = new java.io.File(v9_20.getImgPath());
                                com.yunke.repository.db.dao.XHSAvatarDao v1_14 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v1_10.getName(), okhttp3.RequestBody.Companion.create(v1_10, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                java.util.Date v2_5 = v3_17.n();
                                String v3_20 = com.blankj.utilcode.util.k0.v(v1_14.body());
                                String v4_15 = new StringBuilder();
                                v4_15.append("uploadAvatar ");
                                v4_15.append(v3_20);
                                v4_15.append(" ");
                                com.yunke.util.j.a(v2_5, v4_15.toString());
                                if (v1_14.body() != null) {
                                    com.yunke.repository.db.dao.XHSAvatarDao v1_19;
                                    com.yunke.repository.db.dao.XHSAvatarDao v1_16 = ((com.yunke.entity.YunkeDataEntity) v1_14.body());
                                    if (v1_16 == null) {
                                        v1_19 = 0;
                                    } else {
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_18 = ((com.yunke.common.net.entity.FileEntity) v1_16.getData());
                                        if (v1_18 == null) {
                                        } else {
                                            v1_19 = v1_18.getFilePath();
                                        }
                                    }
                                    String v5_6;
                                    if (v1_19 != null) {
                                        v5_6 = v1_19;
                                    } else {
                                        v5_6 = "";
                                    }
                                    if (v5_6.length() > 0) {
                                        com.yunke.repository.model.XHSExecuteUserModel v8_3;
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_21 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                                        if (v1_21 != null) {
                                            v8_3 = v1_21;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                            v8_3 = 0;
                                        }
                                        v8_3.setAvatar(v5_6);
                                        java.util.Date v2_7 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "mContext");
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_24 = com.yunke.repository.db.AppDB.Companion.get(v2_7).getXhsAvatarDao();
                                        v9_20.setUrl(v5_6);
                                        v9_20.setUploadTime(new java.util.Date());
                                        v1_24.updateAvatar(v9_20);
                                    }
                                }
                            }
                        } else {
                            String v3_23 = new com.yunke.repository.db.table.XHSAvatarModel(0, 0, 0, 0, 0, 31, 0);
                            v3_23.setTiktokId(v4_11);
                            v3_23.setCreateTime(new java.util.Date());
                            void v0_1 = this.J(0);
                            Thread.sleep(1000);
                            try {
                                String v7_9;
                                Object v18_5 = 0;
                            } catch (Exception) {
                                v18_5 = 0;
                                v7_9 = 0;
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取头像图片报错");
                                com.yunke.repository.model.XHSExecuteUserModel v8_9;
                                com.yunke.rpa.api.By.a.P0(1500);
                                void v0_2 = v0_1.J(1);
                                com.yunke.repository.db.dao.XHSAvatarDao v1_31 = com.yunke.helper.script.Script.a;
                                java.util.Date v2_13 = v1_31.n();
                                if (v7_9 == null) {
                                    v8_9 = v18_5;
                                } else {
                                    v8_9 = 1;
                                }
                                okhttp3.MediaType v9_25 = new StringBuilder();
                                String v19_4 = v1_31;
                                v9_25.append("image!=null ");
                                v9_25.append(v8_9);
                                v9_25.append(" ");
                                com.yunke.util.j.a(v2_13, v9_25.toString());
                                if ((v7_9 != null) && (v3_23.getTiktokId().length() > 0)) {
                                    com.yunke.repository.db.dao.XHSAvatarDao v1_38 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                    com.yunke.repository.model.XHSExecuteUserModel v8_11 = new StringBuilder();
                                    v8_11.append(v1_38);
                                    v8_11.append(java.io.File.separator);
                                    v8_11.append("tiktok");
                                    com.yunke.repository.db.dao.XHSAvatarDao v1_40 = v8_11.toString();
                                    java.util.Date v2_16 = v19_4.n();
                                    com.yunke.repository.model.XHSExecuteUserModel v8_12 = com.blankj.utilcode.util.h0.l(v1_40);
                                    okhttp3.MediaType v9_27 = new StringBuilder();
                                    v9_27.append("ScreenCaptureManager xxxx=");
                                    v9_27.append(v8_12);
                                    v9_27.append(" rootBitmap!=null ");
                                    v9_27.append(1);
                                    com.yunke.util.j.a(v2_16, v9_27.toString());
                                    String v5_12 = new StringBuilder();
                                    v5_12.append(v4_11);
                                    v5_12.append(".webp");
                                    java.util.Date v2_18 = new java.io.File(v1_40, v5_12.toString());
                                    if (v0_2.O(v7_9, v6_5, v2_18)) {
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_52;
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_42 = v2_18.getAbsolutePath();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_42, "avatarFile.absolutePath");
                                        v3_23.setImgPath(v1_42);
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_47 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v2_18.getName(), okhttp3.RequestBody.Companion.create(v2_18, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                        java.util.Date v2_21 = v19_4.n();
                                        String v4_24 = com.blankj.utilcode.util.k0.v(v1_47.body());
                                        String v5_16 = new StringBuilder();
                                        v5_16.append("uploadAvatar ");
                                        v5_16.append(v4_24);
                                        v5_16.append(" ");
                                        com.yunke.util.j.a(v2_21, v5_16.toString());
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_49 = ((com.yunke.entity.YunkeDataEntity) v1_47.body());
                                        if (v1_49 == null) {
                                            v1_52 = 0;
                                        } else {
                                            com.yunke.repository.db.dao.XHSAvatarDao v1_51 = ((com.yunke.common.net.entity.FileEntity) v1_49.getData());
                                            if (v1_51 == null) {
                                            } else {
                                                v1_52 = v1_51.getFilePath();
                                            }
                                        }
                                        String v5_17;
                                        if (v1_52 != null) {
                                            v5_17 = v1_52;
                                        } else {
                                            v5_17 = "";
                                        }
                                        com.yunke.repository.db.dao.XHSAvatarDao v1_53 = v19_4.n();
                                        java.util.Date v2_23 = new StringBuilder();
                                        v2_23.append("uploadAvatar fileUrl ");
                                        v2_23.append(v5_17);
                                        v2_23.append(" ");
                                        com.yunke.util.j.a(v1_53, v2_23.toString());
                                        if (v5_17.length() > 0) {
                                            com.yunke.repository.model.XHSExecuteUserModel v8_14;
                                            com.yunke.repository.db.dao.XHSAvatarDao v1_55 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
                                            if (v1_55 != null) {
                                                v8_14 = v1_55;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                                v8_14 = 0;
                                            }
                                            v8_14.setAvatar(v5_17);
                                            java.util.Date v2_25 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_25, "mContext");
                                            com.yunke.repository.db.dao.XHSAvatarDao v1_58 = com.yunke.repository.db.AppDB.Companion.get(v2_25).getXhsAvatarDao();
                                            v3_23.setUrl(v5_17);
                                            v3_23.setUploadTime(new java.util.Date());
                                            v1_58.updateAvatar(v3_23);
                                        }
                                    }
                                }
                            } catch (Exception) {
                            } catch (Exception) {
                            }
                            java.util.Date v2_11 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                            com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v2_11);
                            v1_3.P0(1500);
                            v7_9 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v2_11);
                            if (v7_9 != null) {
                            } else {
                                v1_3.P0(3500);
                                v7_9 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v2_11);
                            }
                        }
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String l()
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.rpa.api.By.a;
        String v1_16 = v0_0.R0("分享").P(2000);
        if (v1_16 != null) {
            if ((!v1_16.isClickable()) || (!v1_16.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_16, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_16, 0, 0, 2, 0);
            }
            v0_0.P0(1000);
            com.yunke.rpa.api.By v0_2 = v0_0.q("androidx.recyclerview.widget.RecyclerView").F(2000);
            if (v0_2 != null) {
                com.yunke.rpa.api.By v0_4 = ((com.yunke.rpa.uni.UiObject) v0_2.get((v0_2.size() - 1)));
                String v1_6 = 0;
                while (v1_6 < 3) {
                    com.yunke.helper.accessibility.n.v1(v0_4, Boolean.FALSE);
                    com.yunke.rpa.api.By.a.P0(800);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                    v1_6++;
                }
                com.yunke.helper.accessibility.n.p1(v0_4, Boolean.FALSE);
                com.yunke.rpa.api.By v0_5 = com.yunke.rpa.api.By.a;
                v0_5.P0(800);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                this.C("准备获取链接");
                String v1_15 = v0_5.q("android.widget.Button").v("复制链接").w0(1).P(2000);
                if (v1_15 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v1_15, 0, 0, 2, 0);
                    v0_5.P0(3000);
                    String v1_19 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.f();
                    v0_5.P0(1000);
                    return v1_19;
                }
            }
        }
        return "";
    }

    private final String m(String p11)
    {
        if ((!kotlin.text.StringsKt.contains$default(p11, "刚刚", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(p11, " ", 0, 2, 0))) {
            String v11_1 = kotlin.text.StringsKt.split$default(p11, new String[] {" "}), 0, 0, 6, 0);
            if (v11_1.size() == 2) {
                Object v1_1 = v11_1.get(0);
                String v11_4 = this.D(((String) v11_1.get(1)));
                StringBuilder v2_3 = new StringBuilder();
                v2_3.append(v1_1);
                v2_3.append(" ");
                v2_3.append(v11_4);
                return v2_3.toString();
            }
        }
        return "";
    }

    private final String n()
    {
        com.yunke.helper.script.XHSGetMineWorksDetailsScript v1_0 = 0;
        while(true) {
            int v2_0 = com.yunke.rpa.api.By.a;
            long v3_0 = v2_0.q("android.view.ViewGroup").w("赞和收藏").P(3000);
            if (v3_0 != 0) {
                break;
            }
            if (v1_0 <= 6) {
                com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.F();
                v2_0.P0(1000);
                v1_0++;
            } else {
                return "";
            }
        }
        com.yunke.helper.script.XHSGetMineWorksDetailsScript v1_2 = com.yunke.helper.script.Script.a.n();
        String v5_1 = v3_0.l().bottom;
        int v6_1 = v3_0.l().top;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("有赞和收藏---");
        v7_1.append(v5_1);
        v7_1.append("---");
        v7_1.append(v6_1);
        com.yunke.util.j.a(v1_2, v7_1.toString());
        String v0_1 = com.yunke.rpa.uni.BySelector.G(v2_0.n(0, 0, com.blankj.utilcode.util.g1.d(), v3_0.l().top).m("android.view.View"), 0, 1, 0);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            return com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.m(String.valueOf(((com.yunke.rpa.uni.UiObject) v0_1.get((v0_1.size() - 1))).F()));
        } else {
            return "";
        }
    }

    private final String o()
    {
        String v1_0 = 0;
        while (v1_0 < 2) {
            if (v1_0 > null) {
                com.yunke.rpa.api.By.a.P0(1000);
            }
            String v2_0 = com.yunke.rpa.api.By.a;
            boolean v3_2 = v2_0.q("androidx.recyclerview.widget.RecyclerView").F(2000);
            if ((v3_2) && (!v3_2.isEmpty())) {
                boolean v3_4 = ((com.yunke.rpa.uni.UiObject) v3_2.get((v3_2.size() - 1)));
                if (v3_4.p() > 0) {
                    String v2_2;
                    boolean v3_5 = v3_4.o(0);
                    if (!v3_5) {
                        v2_2 = 0;
                    } else {
                        v2_2 = v3_5.I(v2_0.q("android.view.View"));
                    }
                    if ((v2_2 != null) && (!v2_2.isEmpty())) {
                        String v2_6 = ((com.yunke.rpa.uni.UiObject) v2_2.get((v2_2.size() - 1))).F();
                        if (!android.text.TextUtils.isEmpty(v2_6)) {
                            return com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.m(String.valueOf(v2_6));
                        }
                    }
                }
            }
            v1_0++;
        }
        return "";
    }

    private final boolean p()
    {
        void v0 = this;
        while (!v0.e()) {
            String v1_12 = com.yunke.rpa.api.By.a;
            v1_12.P0(1000);
            int v5_2 = v1_12.q("androidx.viewpager.widget.ViewPager").w0(1).F(1000);
            if (v5_2 != 0) {
                String v1_11 = ((com.yunke.rpa.uni.UiObject) v5_2.get((v5_2.size() - 1))).I(v1_12.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                int v7_7 = com.yunke.helper.script.Script.a.n();
                int v5_3 = v5_2.size();
                com.yunke.helper.script.Script v8_1 = v1_11.size();
                boolean v9_8 = new StringBuilder();
                v9_8.append("size====");
                v9_8.append(v5_3);
                v9_8.append("----");
                v9_8.append(v8_1);
                com.yunke.util.j.a(v7_7, v9_8.toString());
                if (!v1_11.isEmpty()) {
                    String v1_14 = ((com.yunke.rpa.uni.UiObject) v1_11.get(0));
                    int v5_7 = v1_14.p();
                    int v7_1 = 0;
                    while (v7_1 < v5_7) {
                        if (!v0.e()) {
                            com.yunke.helper.script.Script v8_3 = com.yunke.helper.script.Script.a;
                            boolean v9_9 = v8_3.n();
                            com.yunke.rpa.api.By v10_2 = new StringBuilder();
                            v10_2.append("index==");
                            v10_2.append(v7_1);
                            com.yunke.util.j.a(v9_9, v10_2.toString());
                            boolean v9_10 = v1_14.o(v7_1);
                            if (v9_10) {
                                if (v9_10.isVisibleToUser()) {
                                    com.yunke.rpa.api.By v10_5 = com.yunke.rpa.api.By.a;
                                    boolean v11_7 = v9_10.I(v10_5.q("android.widget.FrameLayout"));
                                    if ((v11_7) && (!v11_7.isEmpty())) {
                                        boolean v11_10 = ((com.yunke.rpa.uni.UiObject) v11_7.get(0)).F();
                                        if (v11_10) {
                                            com.yunke.repository.model.TokerWorksDetailModel v12_0 = new com.yunke.repository.model.TokerWorksDetailModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
                                            if (!kotlin.text.StringsKt.contains$default(v11_10, "视频,", 0, 2, 0)) {
                                                if (kotlin.text.StringsKt.contains$default(v11_10, "笔记,", 0, 2, 0)) {
                                                    void v13_5 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.z(v11_10, v12_0);
                                                    if ((!v9_10.isClickable()) || (!v9_10.isEnabled())) {
                                                        com.yunke.rpa.uni.UiObject.s0(v9_10, 0, 0, 2, 0);
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject.u(v9_10, 0, 0, 2, 0);
                                                    }
                                                    if (v13_5.r(v12_0)) {
                                                        v13_5.b(v12_0, 0);
                                                    }
                                                }
                                            } else {
                                                void v13_7 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.z(v11_10, v12_0);
                                                if ((!v9_10.isClickable()) || (!v9_10.isEnabled())) {
                                                    com.yunke.rpa.uni.UiObject.s0(v9_10, 0, 0, 2, 0);
                                                } else {
                                                    com.yunke.rpa.uni.UiObject.u(v9_10, 0, 0, 2, 0);
                                                }
                                                if (v13_7.s(v12_0)) {
                                                    v13_7.b(v12_0, 1);
                                                }
                                            }
                                        }
                                        v10_5.P0(1000);
                                        v0 = v0.C("查看下一个笔记内容");
                                        if (v7_1 == (v5_7 - 1)) {
                                            if (v0.G(v1_14)) {
                                                break;
                                            }
                                            com.yunke.util.j.a(v8_3.n(), "closed4");
                                            return 1;
                                        }
                                    } else {
                                        if (v7_1 == (v5_7 - 1)) {
                                            if (v0.G(v1_14)) {
                                                break;
                                            }
                                            com.yunke.util.j.a(v8_3.n(), "closed3");
                                            return 1;
                                        }
                                    }
                                } else {
                                    if (v7_1 == (v5_7 - 1)) {
                                        if (v0.G(v1_14)) {
                                            break;
                                        }
                                        com.yunke.util.j.a(v8_3.n(), "closed2");
                                        return 1;
                                    }
                                }
                            } else {
                                if (v7_1 == (v5_7 - 1)) {
                                    if (v0.G(v1_14)) {
                                        break;
                                    }
                                    com.yunke.util.j.a(v8_3.n(), "closed1");
                                    return 1;
                                }
                            }
                            v7_1++;
                        } else {
                            return 0;
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 0;
    }

    private final boolean q()
    {
        if (!this.e()) {
            this.C("进入我的页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入我的页");
            boolean v0_4 = com.yunke.rpa.api.By.a.q("androidx.viewpager.widget.ViewPager").w0(1).F(1000);
            if (v0_4) {
                boolean v0_6 = ((com.yunke.rpa.uni.UiObject) v0_4.get((v0_4.size() - 1)));
                com.yunke.rpa.uni.BySelector v3_3 = 0;
                while (v3_3 < 4) {
                    com.yunke.helper.accessibility.n.v1(v0_6, Boolean.FALSE);
                    com.yunke.rpa.api.By.a.P0(800);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                    v3_3++;
                }
                if (!v0_6.I(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1)).isEmpty()) {
                    return this.p();
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean r(com.yunke.repository.model.TokerWorksDetailModel p19)
    {
        void v2_1 = this.C("进入笔记内容");
        String v1_3 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v1_3.n(), "进入图文详情");
        StringBuilder v3_4 = com.yunke.rpa.api.By.a;
        v3_4.P0(2000);
        String v7_2 = v3_4.q("android.widget.Button").w("评论").P(2000);
        if (v7_2 != null) {
            String v12_0 = v7_2.F();
            if (v12_0 != null) {
                String v12_1 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(v12_0, "评论", "", 0, 4, 0)).toString();
                if ((v12_1.length() != 1) || (!kotlin.text.StringsKt.contains$default(v12_1, "0", 0, 2, 0))) {
                    p19.setCommentStr(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(v12_1, "评论", "", 0, 4, 0)).toString());
                } else {
                    p19.setCommentStr("0");
                }
            }
            String v7_12 = v3_4.q("android.widget.Button").w("收藏").P(2000);
            if (v7_12 != null) {
                String v12_3 = v7_12.F();
                if (v12_3 != null) {
                    p19.setCollectionStr(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(v12_3, "收藏", "", 0, 4, 0)).toString(), "已", "", 0, 4, 0));
                }
            }
            String v4_7 = v3_4.q("android.widget.Button").w("点赞").P(2000);
            if (v4_7 != null) {
                String v12_5 = v4_7.F();
                if (v12_5 != null) {
                    p19.setLikeStr(kotlin.text.StringsKt.trim(kotlin.text.StringsKt.replace$default(v12_5, "点赞", "", 0, 4, 0)).toString());
                }
            }
            p19.setPublishDate(v2_1.n());
            com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
            String v1_1 = v1_3.n();
            String v0_1 = com.yunke.util.GsonUtils.a.d(p19);
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("离开图文详情");
            v3_2.append(v0_1);
            com.yunke.util.j.a(v1_1, v3_2.toString());
            return 1;
        } else {
            com.yunke.rpa.api.By.h(v3_4, 0, 0, 2, 0);
            com.yunke.util.j.a(v1_3.n(), "没有找到评论按钮");
            return 1;
        }
    }

    private final boolean s(com.yunke.repository.model.TokerWorksDetailModel p24)
    {
        void v0_1 = this.C("进入笔记内容");
        String v2_27 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v2_27.n(), "进入视频详情");
        String v3_23 = com.yunke.rpa.api.By.a;
        v3_23.P0(400);
        boolean v4_1 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
        int v6_1 = 0;
        if (!v4_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v4_1 = 0;
        }
        boolean v4_10 = v3_23.R0(v4_1.getNickName()).P(5000);
        int v12_2 = 0;
        if (!v4_10) {
            v3_23.P0(1000);
            boolean v4_12 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.d;
            if (!v4_12) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                v4_12 = 0;
            }
            v4_10 = v3_23.R0(v4_12.getNickName()).P(2000);
            if (!v4_10) {
                com.yunke.rpa.api.By.h(v3_23, 0, 0, 2, 0);
                com.yunke.util.j.a(v2_27.n(), "没有找到名称");
                return 0;
            }
        }
        int v5_12 = v3_23.q("com.xingin.redview.seekbar.VideoSeekBar").P(2000);
        if (v5_12 != 0) {
            long v14_4;
            String v3_22 = com.yunke.rpa.uni.BySelector.G(v3_23.n(v4_10.l().right, 0, com.blankj.utilcode.util.g1.d(), v5_12.l().top).m("android.widget.TextView"), 0, 1, 0);
            String v2_28 = v2_27.n();
            if (v3_22 == null) {
                v14_4 = 0;
            } else {
                v14_4 = Integer.valueOf(v3_22.size());
            }
            int v15_10 = new StringBuilder();
            v15_10.append("tvRightArray----");
            v15_10.append(v14_4);
            com.yunke.util.j.a(v2_28, v15_10.toString());
            String v2_30 = new java.util.ArrayList();
            int v7_2 = (com.blankj.utilcode.util.g1.d() - (com.blankj.utilcode.util.g1.d() / 7));
            if ((v3_22 != null) && (!v3_22.isEmpty())) {
                java.util.List v8_5 = v3_22.size();
                long v14_0 = 0;
                while (v14_0 < v8_5) {
                    int v7_0 = ((com.yunke.rpa.uni.UiObject) v3_22.get(v14_0)).Q0();
                    if ((!android.text.TextUtils.isEmpty(v7_0)) && (!kotlin.text.StringsKt.contains$default(v7_0, "全屏观看", v12_2, 2, v6_1))) {
                        v2_30.add(v7_0);
                    }
                    int v15_6 = ((com.yunke.rpa.uni.UiObject) v3_22.get(v14_0)).l().left;
                    int v6_0 = com.yunke.helper.script.Script.a.n();
                    int v12_1 = new StringBuilder();
                    v12_1.append("tvRightArray--");
                    v12_1.append(v14_0);
                    v12_1.append("--");
                    v12_1.append(v7_0);
                    com.yunke.util.j.a(v6_0, v12_1.toString());
                    v14_0++;
                    v7_2 = v15_6;
                    v6_1 = 0;
                    v12_2 = 0;
                }
            }
            String v3_0 = v2_30.size();
            if ((3 > v3_0) || (v3_0 >= 6)) {
                String v2_0 = com.yunke.rpa.api.By.a;
                int v6_6 = v2_0.q("android.widget.Button").w("评论").P(2000);
                long v9_3 = "0";
                if (v6_6 != 0) {
                    int v6_8;
                    java.util.List v8_1 = kotlin.collections.CollectionsKt.listOf("评论");
                    int v6_7 = v6_6.F();
                    if (v6_7 == 0) {
                        v6_8 = "0";
                    } else {
                        v6_8 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.E(v6_7, v8_1);
                        if (v6_8 == 0) {
                        }
                    }
                    p24.setCommentStr(v6_8);
                }
                String v2_3 = v2_0.q("android.widget.Button").w("收藏").P(2000);
                if (v2_3 != null) {
                    String v3_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"收藏", "已"}));
                    String v2_4 = v2_3.F();
                    if (v2_4 != null) {
                        String v2_5 = com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.E(v2_4, v3_4);
                        if (v2_5 != null) {
                            v9_3 = v2_5;
                        }
                    }
                    p24.setCollectionStr(v9_3);
                }
            } else {
                p24.setCommentStr(kotlin.text.StringsKt.trim(((String) v2_30.get(1))).toString());
                p24.setCollectionStr(kotlin.text.StringsKt.trim(((String) v2_30.get(2))).toString());
            }
            if (android.text.TextUtils.isEmpty(p24.getName())) {
                int v5_2;
                String v2_13 = com.yunke.rpa.api.By.a;
                String v3_13 = com.yunke.rpa.uni.BySelector.G(v2_13.n(0, v4_10.l().bottom, v7_2, v5_12.l().top).m("android.view.View"), 0, 1, 0);
                boolean v4_8 = com.yunke.helper.script.Script.a.n();
                if (v3_13 == null) {
                    v5_2 = 0;
                } else {
                    v5_2 = Integer.valueOf(v3_13.size());
                }
                com.yunke.util.j.a(v4_8, String.valueOf(v5_2));
                if ((v3_13 != null) && (!v3_13.isEmpty())) {
                    String v2_18 = ((com.yunke.rpa.uni.UiObject) v3_13.get((v3_13.size() - 1))).toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_18, "tvArray[tvArray.size - 1].toString()");
                    p24.setPublishDate(v0_1.m(v2_18));
                } else {
                    com.yunke.rpa.api.By.h(v2_13, 0, 0, 2, 0);
                    return 0;
                }
            } else {
                String v2_20 = com.yunke.rpa.api.By.a;
                String v3_18 = v2_20.S0(v0_1.P(p24.getName())).P(2000);
                if (v3_18 != null) {
                    String v17 = v2_20;
                    com.yunke.rpa.api.By.x(v17, v3_18.unwrap(), 0, 0, 4, 0);
                    boolean v4_11 = v17;
                    v4_11.P0(1000);
                    p24.setPublishDate(com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.o());
                    com.yunke.rpa.api.By.h(v4_11, 0, 0, 2, 0);
                    v4_11.P0(1000);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), String.valueOf(p24.getPublishDate()));
                }
            }
            com.yunke.rpa.api.By v1_3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.h(v1_3, 0, 0, 2, 0);
            v1_3.P0(1500);
            return 1;
        } else {
            com.yunke.rpa.api.By.h(v3_23, 0, 0, 2, 0);
            com.yunke.util.j.a(v2_27.n(), "没有找到进度");
            return 0;
        }
    }

    private final com.yunke.repository.db.table.XHSAvatarModel t(String p5)
    {
        Object v1_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
        java.util.Iterator v0_4 = com.yunke.repository.db.AppDB.Companion.get(v1_0).getXhsAvatarDao().queryAvatarPathByTiktokId();
        Object v2_0 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && (v0_4 != null)) {
            java.util.Iterator v0_1 = v0_4.iterator();
            while (v0_1.hasNext()) {
                Object v1_3 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.XHSAvatarModel) v1_3).getTiktokId(), p5)) {
                    v2_0 = v1_3;
                    break;
                }
            }
            v2_0 = ((com.yunke.repository.db.table.XHSAvatarModel) v2_0);
        }
        return v2_0;
    }

    private final void u()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    private final void z(String p12, com.yunke.repository.model.TokerWorksDetailModel p13)
    {
        if (!android.text.TextUtils.isEmpty(p12)) {
            String v12_4 = this.g(p12, ",");
            String v0_11 = com.yunke.helper.script.Script.a.n();
            String v1_0 = com.yunke.util.GsonUtils.a.d(v12_4);
            String v2_1 = new StringBuilder();
            v2_1.append("list===");
            v2_1.append(v1_0);
            com.yunke.util.j.a(v0_11, v2_1.toString());
            if ((v12_4.size() <= 5) && (v12_4.size() >= 4)) {
                p13.setName(((String) v12_4.get(1)));
                String v12_2 = ((String) v12_4.get((v12_4.size() - 1)));
                if (kotlin.text.StringsKt.contains$default(v12_2, "，", 0, 2, 0)) {
                    String v12_3 = this.g(v12_2, "，");
                    p13.setBrowseStr(kotlin.text.StringsKt.replace$default(((String) v12_3.get((v12_3.size() - 1))), "阅读", "", 0, 4, 0));
                    if (v12_3.size() == 2) {
                        p13.setLikeStr(kotlin.text.StringsKt.replace$default(((String) v12_3.get(0)), "赞", "", 0, 4, 0));
                    }
                }
            }
        }
        return;
    }

    public final boolean K(String p2, Boolean p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        com.yunke.helper.script.XHSGetMineWorksDetailsScript.e.clear();
        if (p3) {
            com.yunke.helper.script.XHSGetMineWorksDetailsScript.c = p3.booleanValue();
        }
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_MINE_WORKS");
        int v2_1 = this.M(p2, p4);
        if (this.e()) {
            v2_1 = 0;
        }
        return v2_1;
    }

    public final void c()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("尝试返回 ... ");
        String v1_3 = com.yunke.rpa.api.By.a;
        if (!com.yunke.rpa.api.By.h(v1_3, 0, 0, 2, 0)) {
            v0_0.c("尝试返回 ... 2222");
            com.yunke.rpa.uni.UiObject v0_3 = v1_3.q("android.widget.Button").v("返回").P(20);
            if (v0_3 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
            }
        } else {
            v0_0.c("尝试返回 ... 1111");
            com.yunke.rpa.uni.UiObject v0_6 = v1_3.q("android.widget.Button").n0("取消").P(20);
            if (v0_6 != null) {
                com.yunke.rpa.uni.UiObject.s0(v0_6, 0, 0, 2, 0);
                return;
            }
        }
        return;
    }

    public final void v()
    {
        int v0 = 0;
        while (!this.e()) {
            v0++;
            this.H();
            com.yunke.rpa.api.By.a.P0(700);
            if (v0 >= 5) {
                break;
            }
        }
        return;
    }

    public final Object w(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.XHSGetMineWorksDetailsScript$a)) {
            v0_3 = new com.yunke.helper.script.XHSGetMineWorksDetailsScript$a(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.XHSGetMineWorksDetailsScript$a) p9);
            Object v1_2 = ((com.yunke.helper.script.XHSGetMineWorksDetailsScript$a) p9).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.XHSGetMineWorksDetailsScript$a) p9).e = (v1_2 - -2147483648);
            }
        }
        int v5_1;
        kotlin.Unit v9_2;
        kotlin.Unit v2_2;
        kotlin.Unit v2_1;
        kotlin.Unit v9_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v2_0 = v0_3.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            v9_2 = 0;
            v2_1 = this;
            if (!v2_1.e()) {
                kotlin.Unit v9_5 = (v9_2 + 1);
                v0_3.a = v2_1;
                v0_3.b = v9_5;
                v0_3.e = 1;
                if (v2_1.I(v0_3) != v1_1) {
                    v5_1 = v2_1;
                    v2_2 = v9_5;
                    v0_3.a = v5_1;
                    v0_3.b = v2_2;
                    v0_3.e = 2;
                    if (kotlinx.coroutines.DelayKt.delay(700, v0_3) == v1_1) {
                        return v1_1;
                    } else {
                        v9_2 = v2_2;
                        v2_1 = v5_1;
                        if (v9_2 < 5) {
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_2 = v0_3.b;
                v5_1 = ((com.yunke.helper.script.XHSGetMineWorksDetailsScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_2 = v0_3.b;
                    v5_1 = ((com.yunke.helper.script.XHSGetMineWorksDetailsScript) v0_3.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void x()
    {
        String v0_4 = this.h("08-15");
        java.io.PrintStream v1_2 = this.h("2023-08-15");
        String v2_3 = new StringBuilder();
        v2_3.append("Formatted date 1: ");
        v2_3.append(v0_4);
        System.out.println(v2_3.toString());
        String v0_3 = new StringBuilder();
        v0_3.append("Formatted date 2: ");
        v0_3.append(v1_2);
        System.out.println(v0_3.toString());
        return;
    }

    public final boolean y()
    {
        if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
            this.C("正在返回小红书首页，请勿操作");
            int v3 = 0;
            while (v3 <= 15) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    if (!com.yunke.helper.script.util.XhsScriptUtil.a.e()) {
                        com.yunke.util.LogUtils.a.c("---开始返回首页---");
                        this.c();
                        com.yunke.rpa.api.By.a.P0(2000);
                        v3++;
                    } else {
                        com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
            return 0;
        } else {
            com.yunke.util.LogUtils.a.c("----当前已经到达首页-----");
            return 1;
        }
    }
}
