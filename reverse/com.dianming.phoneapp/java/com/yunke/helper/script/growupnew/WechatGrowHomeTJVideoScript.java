package com.yunke.helper.script.growupnew;
public final class WechatGrowHomeTJVideoScript {
    public static final com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript a = None;
    private static java.util.List b = None;
    private static int c = 0;
    private static int d = 0;
    private static final int e = 500;
    private static String f;
    private static int g;
    public static final int h;

    static WechatGrowHomeTJVideoScript()
    {
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.a = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript();
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b = new java.util.ArrayList();
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.f = "";
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.h = 8;
        return;
    }

    private WechatGrowHomeTJVideoScript()
    {
        return;
    }

    private final boolean d()
    {
        return 0;
    }

    private final void h()
    {
        try {
            String v0_6 = com.yunke.common.utils.b0.h("key_wechat_grow_home_tj_video_list", "");
        } catch (String v0_3) {
            String v1_3 = com.yunke.helper.script.Script.a.n();
            String v0_4 = v0_3.getMessage();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("加载视频列表失败: ");
            v2_3.append(v0_4);
            com.yunke.util.j.a(v1_3, v2_3.toString());
            return;
        }
        if (android.text.TextUtils.isEmpty(v0_6)) {
            return;
        } else {
            String v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$loadVideoListFromSP$type$1().getType()));
            if (v0_2 == null) {
                return;
            } else {
                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.clear();
                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.addAll(v0_2);
                String v0_8 = com.yunke.helper.script.Script.a.n();
                String v1_7 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.size();
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("从SP加载视频列表，数量: ");
                v2_5.append(v1_7);
                com.yunke.util.j.a(v0_8, v2_5.toString());
                return;
            }
        }
    }

    private final void j()
    {
        if (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.size() > 500) {
            String v0_14 = (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.size() / 2);
            int v2_0 = 0;
            while (v2_0 < v0_14) {
                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.remove(0);
                v2_0++;
            }
            String v1_1 = com.yunke.helper.script.Script.a.n();
            int v2_2 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.size();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("视频列表超过500个，移除前");
            v3_1.append(v0_14);
            v3_1.append("个，剩余: ");
            v3_1.append(v2_2);
            com.yunke.util.j.a(v1_1, v3_1.toString());
        }
        com.yunke.common.utils.b0.s("key_wechat_grow_home_tj_video_list", new com.google.gson.Gson().toJson(com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b));
        String v0_8 = com.yunke.helper.script.Script.a.n();
        String v1_6 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.size();
        int v2_4 = new StringBuilder();
        v2_4.append("保存视频列表到SP，数量: ");
        v2_4.append(v1_6);
        com.yunke.util.j.a(v0_8, v2_4.toString());
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$a)) {
            v0_3 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$a(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$a) p9);
            long v1_6 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$a) p9).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$a) p9).c = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$a v4 = v0_3;
        Object v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = v4.c;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Object v9_5 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("关闭").w0(1);
            v4.c = 1;
            v9_1 = v9_5.l0(3000, v4);
            if (v9_1 != v0_1) {
                long v1_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v1_5 != 0) {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_5, 0, 0, v4, 3, 0) != v0_1) {
                        v4.c = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object b(String p25, kotlin.coroutines.Continuation p26)
    {
        String v2_0;
        String v1_1;
        if (!(p26 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$b)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$b(this, p26);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$b) p26);
            String v2_53 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$b) p26).m;
            if ((v2_53 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$b) p26).m = (v2_53 - -2147483648);
                v2_0 = this;
            }
        }
        int v13_2;
        int v12_0;
        String v4_64;
        int v13_3;
        int v12_1;
        int v12_3;
        int v12_4;
        int v9_41;
        Object v0_80;
        int v12_5;
        String v4_69;
        int v13_9;
        int v12_7;
        int v13_10;
        int v12_8;
        int v9_44;
        int v13_11;
        int v12_10;
        String v4_1;
        StringBuilder v15_1;
        int v12_11;
        String v4_76;
        int v12_12;
        String v4_3;
        String v2_28;
        String v4_4;
        int v11_0;
        Object v6_39;
        int v11_1;
        int v9_50;
        String v2_31;
        int v11_3;
        String v4_7;
        Object v6_42;
        int v11_4;
        String v4_8;
        int v11_5;
        String v4_10;
        int v9_56;
        String v4_11;
        int v11_7;
        Object v6_46;
        String v4_12;
        int v11_9;
        String v4_13;
        int v11_10;
        String v4_14;
        int v11_11;
        Object v0_99;
        String v4_17;
        Object v6_52;
        int v11_14;
        Object v0_108;
        int v13_36;
        String v2_50;
        String v4_26;
        String v4_27;
        String v2_52;
        String v4_28;
        int v9_0;
        int v16_2;
        int v9_1;
        int v12_38;
        int v9_3;
        int v9_4;
        int v9_6;
        int v9_7;
        int v12_44;
        Object v6_0;
        int v9_9;
        Object v6_1;
        int v9_10;
        Object v6_2;
        Object v6_3;
        int v9_12;
        int v14_1;
        int v9_14;
        int v11_39;
        Object v6_9;
        Object v6_10;
        Object v6_12;
        int v14_9;
        int v11_45;
        Object v6_13;
        int v14_11;
        Object v6_15;
        Object v6_16;
        int v11_51;
        String v4_56;
        String v4_59;
        int v13_0;
        Object v0_59;
        String v4_62;
        int v13_1;
        Object v0_2 = v1_1.k;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v5_9 = "到时间了";
        switch (v1_1.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_99 = p25;
                v6_16 = v2_0;
                String v4_80 = com.yunke.helper.script.Script.a;
                if (!v4_80.h()) {
                    v1_1.a = v6_16;
                    v1_1.b = v0_99;
                    v1_1.m = 1;
                    String v4_82 = v6_16.e(v1_1);
                    if (v4_82 != v3_0) {
                        v4_76 = v0_99;
                        v0_2 = v4_82;
                        if (!((Boolean) v0_2).booleanValue()) {
                            v1_1.a = v6_16;
                            v1_1.b = v4_76;
                            v1_1.m = 2;
                            v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.K(v1_1);
                            if (v0_2 != v3_0) {
                                if (!((Boolean) v0_2).booleanValue()) {
                                    v1_1.a = v6_16;
                                    v1_1.b = v4_76;
                                    v1_1.m = 3;
                                    v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.E(v1_1);
                                    if (v0_2 != v3_0) {
                                        Object v0_115 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_2);
                                        v1_1.a = v6_16;
                                        v1_1.b = v4_76;
                                        v1_1.c = v0_115;
                                        v1_1.m = 4;
                                        int v9_65 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.D(v1_1);
                                        if (v9_65 != v3_0) {
                                            v11_51 = v6_16;
                                            v6_52 = v0_115;
                                            v0_2 = v9_65;
                                            v9_56 = v4_76;
                                            v4_69 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v0_2);
                                            Object v0_118 = com.yunke.rpa.api.By.a.S0("轻触进入直播间").w0(1);
                                            v1_1.a = v11_51;
                                            v1_1.b = v9_56;
                                            v1_1.c = v6_52;
                                            v1_1.d = v4_69;
                                            v1_1.m = 5;
                                            v0_2 = v0_118.l0(3000, v1_1);
                                            if (v0_2 != v3_0) {
                                                int v13_39;
                                                Object v0_119 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                int v12_53 = com.yunke.helper.script.Script.a.n();
                                                if (v0_119 == null) {
                                                    v13_39 = 0;
                                                } else {
                                                    v13_39 = v0_119.Q0();
                                                }
                                                int v14_25 = new StringBuilder();
                                                v14_25.append("advNode！=null  liveNode !=null  liveNode text=");
                                                v14_25.append(v13_39);
                                                com.yunke.util.j.a(v12_53, v14_25.toString());
                                                if (v0_119 == null) {
                                                    int v12_54 = com.yunke.helper.util.WechatUI.ID_VIDEO_TITLE;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_54, "ID_VIDEO_TITLE");
                                                    Object v0_123 = com.yunke.rpa.api.By.a.X(v12_54).m("TextView").w0(1);
                                                    v1_1.a = v11_51;
                                                    v1_1.b = v9_56;
                                                    v1_1.c = v6_52;
                                                    v1_1.d = v4_69;
                                                    v1_1.m = 8;
                                                    v0_2 = v0_123.l0(1500, v1_1);
                                                    if (v0_2 != v3_0) {
                                                        int v13_41;
                                                        v9_44 = v4_69;
                                                        v4_28 = v9_56;
                                                        v11_45 = v6_52;
                                                        v6_16 = v11_51;
                                                        Object v0_124 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                        int v12_60 = com.yunke.helper.script.Script.a.n();
                                                        if (v0_124 == null) {
                                                            v13_41 = 0;
                                                        } else {
                                                            v13_41 = 1;
                                                        }
                                                        int v14_26;
                                                        if (v0_124 == null) {
                                                            v14_26 = 0;
                                                        } else {
                                                            v14_26 = v0_124.Q0();
                                                        }
                                                        StringBuilder v15_23 = new StringBuilder();
                                                        v15_23.append("titleNode ");
                                                        v15_23.append(v13_41);
                                                        v15_23.append("  text=");
                                                        v15_23.append(v14_26);
                                                        com.yunke.util.j.a(v12_60, v15_23.toString());
                                                        if (v0_124 != null) {
                                                            String v2_57 = v0_124.Q0();
                                                            v9_44.setTitle(v2_57);
                                                            v1_1.a = v6_16;
                                                            v1_1.b = v4_28;
                                                            v1_1.c = v11_45;
                                                            v1_1.d = v9_44;
                                                            v1_1.e = v0_124;
                                                            v1_1.f = v2_57;
                                                            v1_1.m = 10;
                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                v12_44 = v4_28;
                                                                v13_36 = v6_16;
                                                                v6_42 = v0_124;
                                                                v4_64 = v2_57;
                                                                String v2_59 = new StringBuilder();
                                                                v2_59.append("进入");
                                                                v2_59.append(v4_64);
                                                                v2_59.append("视频");
                                                                String v2_60 = v2_59.toString();
                                                                v1_1.a = v13_36;
                                                                v1_1.b = v12_44;
                                                                v1_1.c = v11_45;
                                                                v1_1.d = v9_44;
                                                                v1_1.e = v6_42;
                                                                v1_1.f = v4_64;
                                                                v1_1.m = 11;
                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a(v2_60, v1_1) != v3_0) {
                                                                    v1_1.a = v13_36;
                                                                    v1_1.b = v12_44;
                                                                    v1_1.c = v11_45;
                                                                    v1_1.d = v9_44;
                                                                    v1_1.e = v6_42;
                                                                    v1_1.f = v4_64;
                                                                    v1_1.m = 12;
                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                        Object v0_129 = v11_45;
                                                                        v11_39 = v12_44;
                                                                        int v12_64 = v13_36;
                                                                        if (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.contains(v4_64)) {
                                                                            v15_1 = v5_9;
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_64, com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.f)) {
                                                                                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.g = 0;
                                                                            } else {
                                                                                Object v0_133 = com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.g;
                                                                                if (v0_133 <= 10) {
                                                                                    com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.g = (v0_133 + 1);
                                                                                } else {
                                                                                    return "到底了";
                                                                                }
                                                                            }
                                                                            Object v5_11 = com.yunke.helper.script.Script.a.n();
                                                                            Object v0_136 = new StringBuilder();
                                                                            v0_136.append(com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.f);
                                                                            v0_136.append("---");
                                                                            v0_136.append(com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.g);
                                                                            com.yunke.util.j.a(v5_11, v0_136.toString());
                                                                            v1_1.a = v12_64;
                                                                            v1_1.b = v11_39;
                                                                            v1_1.c = v4_64;
                                                                            v0_108 = 0;
                                                                            v1_1.d = 0;
                                                                            v1_1.e = 0;
                                                                            v1_1.f = 0;
                                                                            v1_1.m = 13;
                                                                            if (v12_64.k(v1_1) != v3_0) {
                                                                                v6_46 = v11_39;
                                                                                v9_50 = v12_64;
                                                                                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.f = v4_64;
                                                                                v1_1.a = v9_50;
                                                                                v1_1.b = v6_46;
                                                                                v1_1.c = v0_108;
                                                                                v1_1.h = 1;
                                                                                v1_1.m = 14;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("视频浏览过，准备匹配下一条视频", v1_1) != v3_0) {
                                                                                    v4_62 = 1;
                                                                                    v16_2 = v4_62;
                                                                                    v4_28 = v6_46;
                                                                                    v6_16 = v9_50;
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.b.add(v4_64);
                                                                            v12_38 = v12_64.j();
                                                                            v1_1.a = v12_38;
                                                                            v1_1.b = v11_39;
                                                                            v1_1.c = v0_129;
                                                                            v1_1.d = v9_44;
                                                                            v1_1.e = v6_42;
                                                                            v1_1.f = 0;
                                                                            v1_1.m = 15;
                                                                            String v2_67 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.P(v1_1);
                                                                            if (v2_67 != v3_0) {
                                                                                v2_52 = v0_129;
                                                                                v0_2 = v2_67;
                                                                                v4_59 = (((Number) v0_2).intValue() * 1000);
                                                                                int v13_44 = ((long) v4_59);
                                                                                v1_1.a = v12_38;
                                                                                v1_1.b = v11_39;
                                                                                v1_1.c = v2_52;
                                                                                v1_1.d = v9_44;
                                                                                v1_1.e = v6_42;
                                                                                v1_1.h = v4_59;
                                                                                v1_1.m = 16;
                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v13_44, v1_1) != v3_0) {
                                                                                    Object v0_144 = com.yunke.helper.script.Script.a.n();
                                                                                    int v13_46 = new StringBuilder();
                                                                                    v13_46.append("查看时间");
                                                                                    v13_46.append(v4_59);
                                                                                    com.yunke.util.j.a(v0_144, v13_46.toString());
                                                                                    com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c = (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c + 1);
                                                                                    v1_1.a = v12_38;
                                                                                    v1_1.b = v11_39;
                                                                                    v1_1.c = v2_52;
                                                                                    v1_1.d = v9_44;
                                                                                    v1_1.e = v6_42;
                                                                                    v1_1.m = 17;
                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                                        v4_56 = v6_42;
                                                                                        v6_39 = v9_44;
                                                                                        v9_41 = v2_52;
                                                                                        String v2_68 = com.yunke.helper.util.WechatUI.ID_VIDEO_TITLE;
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_68, "ID_VIDEO_TITLE");
                                                                                        Object v0_151 = com.yunke.rpa.api.By.a.X(v2_68).w0(1);
                                                                                        v1_1.a = v12_38;
                                                                                        v1_1.b = v11_39;
                                                                                        v1_1.c = v9_41;
                                                                                        v1_1.d = v6_39;
                                                                                        v1_1.e = v4_56;
                                                                                        v1_1.m = 18;
                                                                                        v0_2 = v0_151.l0(1000, v1_1);
                                                                                        if (v0_2 != v3_0) {
                                                                                            String v2_71 = v4_56;
                                                                                            v4_28 = v11_39;
                                                                                            int v11_58 = v9_41;
                                                                                            int v9_70 = v6_39;
                                                                                            v6_16 = v12_38;
                                                                                            Object v0_152 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                                            if (v0_152 != null) {
                                                                                                int v13_49 = com.yunke.helper.util.WechatUI.ID_VIDEO_LIKE;
                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_49, "ID_VIDEO_LIKE");
                                                                                                com.yunke.rpa.uni.BySelector v17_8 = com.yunke.rpa.api.By.a.X(v13_49).w0(1);
                                                                                                v1_1.a = v6_16;
                                                                                                v1_1.b = v4_28;
                                                                                                v1_1.c = v11_58;
                                                                                                v1_1.d = v9_70;
                                                                                                v1_1.e = v2_71;
                                                                                                v1_1.f = v0_152;
                                                                                                v1_1.m = 20;
                                                                                                String v20_5 = v1_1;
                                                                                                String v1_7 = com.yunke.rpa.uni.BySelector.m0(v17_8, 0, v20_5, 1, 0);
                                                                                                if (v1_7 != v3_0) {
                                                                                                    v13_2 = v4_28;
                                                                                                    v14_1 = v6_16;
                                                                                                    v12_1 = v11_58;
                                                                                                    v6_1 = v0_152;
                                                                                                    v0_2 = v1_7;
                                                                                                    v11_1 = v9_70;
                                                                                                    v1_1 = v20_5;
                                                                                                    v9_0 = v2_71;
                                                                                                    v4_1 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                                                    if (v4_1 == null) {
                                                                                                        String v2_4 = com.yunke.helper.util.WechatUI.ID_VIDEO_SC;
                                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "ID_VIDEO_SC");
                                                                                                        com.yunke.rpa.uni.BySelector v17_1 = com.yunke.rpa.api.By.a.X(v2_4).w0(1);
                                                                                                        v1_1.a = v14_1;
                                                                                                        v1_1.b = v13_2;
                                                                                                        v1_1.c = v12_1;
                                                                                                        v1_1.d = v11_1;
                                                                                                        v1_1.e = v9_0;
                                                                                                        v1_1.f = v6_1;
                                                                                                        v1_1.g = 0;
                                                                                                        v1_1.m = 24;
                                                                                                        String v20_1 = v1_1;
                                                                                                        v0_2 = com.yunke.rpa.uni.BySelector.m0(v17_1, 0, v20_1, 1, 0);
                                                                                                        if (v0_2 != v3_0) {
                                                                                                            v1_1 = v20_1;
                                                                                                            v4_7 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                                                            if (v4_7 == null) {
                                                                                                                com.yunke.rpa.uni.BySelector v17_3 = v6_1;
                                                                                                                v4_10 = v9_0;
                                                                                                                if (!v14_1.d()) {
                                                                                                                    v1_1.a = v14_1;
                                                                                                                    v1_1.b = v13_2;
                                                                                                                    v1_1.c = v12_1;
                                                                                                                    v1_1.d = v11_1;
                                                                                                                    v1_1.e = v4_10;
                                                                                                                    v1_1.f = 0;
                                                                                                                    v1_1.g = 0;
                                                                                                                    v1_1.m = 28;
                                                                                                                    String v20_3 = v1_1;
                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v17_3, 0, 0, v20_3, 3, 0) != v3_0) {
                                                                                                                        v6_3 = v11_1;
                                                                                                                        v9_6 = v12_1;
                                                                                                                        v11_5 = v13_2;
                                                                                                                        v12_5 = v14_1;
                                                                                                                        v1_1 = v20_3;
                                                                                                                        v1_1.a = v12_5;
                                                                                                                        v1_1.b = v11_5;
                                                                                                                        v1_1.c = v9_6;
                                                                                                                        v1_1.d = v6_3;
                                                                                                                        v1_1.e = v4_10;
                                                                                                                        v1_1.m = 29;
                                                                                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(4000, v1_1) != v3_0) {
                                                                                                                            v1_1.a = v12_5;
                                                                                                                            v1_1.b = v11_5;
                                                                                                                            v1_1.c = v9_6;
                                                                                                                            v1_1.d = v6_3;
                                                                                                                            v1_1.e = v4_10;
                                                                                                                            v1_1.m = 30;
                                                                                                                            v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.F(v1_1);
                                                                                                                            if (v0_2 != v3_0) {
                                                                                                                                String v2_12 = v4_10;
                                                                                                                                v4_11 = v6_3;
                                                                                                                                Object v0_35 = ((String) v0_2);
                                                                                                                                if ((android.text.TextUtils.isEmpty(v0_35)) || (v0_35 == null)) {
                                                                                                                                    v15_1 = v5_9;
                                                                                                                                    v1_1.a = v12_5;
                                                                                                                                    v1_1.b = v11_5;
                                                                                                                                    v1_1.c = v9_6;
                                                                                                                                    v1_1.d = v4_11;
                                                                                                                                    v1_1.e = 0;
                                                                                                                                    v1_1.m = 48;
                                                                                                                                    if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.L(v11_5, v1_1) != v3_0) {
                                                                                                                                        v1_1.a = v12_5;
                                                                                                                                        v1_1.b = v11_5;
                                                                                                                                        v1_1.c = v9_6;
                                                                                                                                        v1_1.d = v4_11;
                                                                                                                                        v1_1.m = 49;
                                                                                                                                        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.L(v11_5, v1_1) != v3_0) {
                                                                                                                                            v1_1.a = v12_5;
                                                                                                                                            v1_1.b = v11_5;
                                                                                                                                            v1_1.c = v9_6;
                                                                                                                                            v1_1.d = v4_11;
                                                                                                                                            v1_1.m = 50;
                                                                                                                                            if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.M(v1_1) != v3_0) {
                                                                                                                                                v0_80 = v9_6;
                                                                                                                                                v9_14 = v12_5;
                                                                                                                                                if (!v9_14.d()) {
                                                                                                                                                    String v2_47 = new java.util.ArrayList();
                                                                                                                                                    v2_47.add(v4_11);
                                                                                                                                                    v0_80.setLogs(v2_47);
                                                                                                                                                    v1_1.a = v9_14;
                                                                                                                                                    v1_1.b = v11_5;
                                                                                                                                                    v1_1.c = 0;
                                                                                                                                                    v1_1.d = 0;
                                                                                                                                                    v1_1.m = 51;
                                                                                                                                                    if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.R(v0_80, v1_1) != v3_0) {
                                                                                                                                                        v4_26 = v11_5;
                                                                                                                                                        v1_1.a = v9_14;
                                                                                                                                                        v1_1.b = v4_26;
                                                                                                                                                        v1_1.m = 52;
                                                                                                                                                        if (v9_14.k(v1_1) != v3_0) {
                                                                                                                                                            v1_1.a = v9_14;
                                                                                                                                                            v1_1.b = v4_26;
                                                                                                                                                            v1_1.h = 1;
                                                                                                                                                            v1_1.m = 53;
                                                                                                                                                            v0_2 = v9_14.e(v1_1);
                                                                                                                                                            if (v0_2 != v3_0) {
                                                                                                                                                                v2_50 = v4_26;
                                                                                                                                                                v4_27 = 1;
                                                                                                                                                                if (!((Boolean) v0_2).booleanValue()) {
                                                                                                                                                                    v16_2 = v4_27;
                                                                                                                                                                    v6_16 = v9_14;
                                                                                                                                                                    int v12 = 1;
                                                                                                                                                                    v4_28 = v2_50;
                                                                                                                                                                } else {
                                                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到数量了");
                                                                                                                                                                    return "";
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                return v3_0;
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            return v3_0;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        return v3_0;
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    return v15_1;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                return v3_0;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            return v3_0;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return v3_0;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    v4_11.setThirdUserNickname(v0_35);
                                                                                                                                    Object v6_6 = com.yunke.helper.script.Script.a.n();
                                                                                                                                    int v13_6 = new StringBuilder();
                                                                                                                                    v13_6.append("getName=");
                                                                                                                                    v13_6.append(v0_35);
                                                                                                                                    com.yunke.util.j.a(v6_6, v13_6.toString());
                                                                                                                                    v1_1.a = v12_5;
                                                                                                                                    v1_1.b = v11_5;
                                                                                                                                    v1_1.c = v9_6;
                                                                                                                                    v1_1.d = v4_11;
                                                                                                                                    v1_1.e = v2_12;
                                                                                                                                    v1_1.f = v0_35;
                                                                                                                                    v1_1.m = 31;
                                                                                                                                    Object v6_8 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.n(v1_1);
                                                                                                                                    if (v6_8 != v3_0) {
                                                                                                                                        v13_9 = v12_5;
                                                                                                                                        v12_7 = v11_5;
                                                                                                                                        v11_7 = v9_6;
                                                                                                                                        v9_7 = v4_11;
                                                                                                                                        v4_12 = v0_35;
                                                                                                                                        v0_2 = v6_8;
                                                                                                                                        v6_9 = v2_12;
                                                                                                                                        if (!((Boolean) v0_2).booleanValue()) {
                                                                                                                                            v1_1.a = v13_9;
                                                                                                                                            v1_1.b = v12_7;
                                                                                                                                            v1_1.c = v11_7;
                                                                                                                                            v1_1.d = v9_7;
                                                                                                                                            v1_1.e = v6_9;
                                                                                                                                            v1_1.f = v4_12;
                                                                                                                                            v1_1.m = 35;
                                                                                                                                            v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.s(v1_1);
                                                                                                                                            if (v0_2 != v3_0) {
                                                                                                                                                Object v0_48 = ((Boolean) v0_2).booleanValue();
                                                                                                                                                v1_1.a = v13_9;
                                                                                                                                                v1_1.b = v12_7;
                                                                                                                                                v1_1.c = v11_7;
                                                                                                                                                v1_1.d = v9_7;
                                                                                                                                                v1_1.e = v6_9;
                                                                                                                                                v1_1.f = v4_12;
                                                                                                                                                v1_1.i = v0_48;
                                                                                                                                                v1_1.m = 36;
                                                                                                                                                String v2_27 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.Q(v1_1);
                                                                                                                                                if (v2_27 != v3_0) {
                                                                                                                                                    v6_12 = v0_48;
                                                                                                                                                    v0_2 = v2_27;
                                                                                                                                                    v2_28 = v4_12;
                                                                                                                                                    v4_11 = v9_7;
                                                                                                                                                    v9_6 = v11_7;
                                                                                                                                                    v11_5 = v12_7;
                                                                                                                                                    v12_11 = v6_9;
                                                                                                                                                    Object v0_50 = ((Boolean) v0_2).booleanValue();
                                                                                                                                                    if ((v6_12 == null) && (v0_50 == null)) {
                                                                                                                                                        v1_1.a = v13_9;
                                                                                                                                                        v1_1.b = v11_5;
                                                                                                                                                        v1_1.c = v9_6;
                                                                                                                                                        v1_1.d = v4_11;
                                                                                                                                                        v1_1.e = 0;
                                                                                                                                                        v1_1.f = 0;
                                                                                                                                                        v1_1.m = 47;
                                                                                                                                                        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.L(v11_5, v1_1) != v3_0) {
                                                                                                                                                            v12_5 = v13_9;
                                                                                                                                                            v15_1 = v5_9;
                                                                                                                                                        } else {
                                                                                                                                                            return v3_0;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        int v14_14 = com.yunke.rpa.api.By.a.R0(v2_28).w0(1);
                                                                                                                                                        v1_1.a = v13_9;
                                                                                                                                                        v1_1.b = v11_5;
                                                                                                                                                        v1_1.c = v9_6;
                                                                                                                                                        v1_1.d = v4_11;
                                                                                                                                                        v1_1.e = v12_11;
                                                                                                                                                        v1_1.f = v2_28;
                                                                                                                                                        v1_1.i = v6_12;
                                                                                                                                                        v1_1.j = v0_50;
                                                                                                                                                        v1_1.m = 37;
                                                                                                                                                        com.yunke.rpa.uni.BySelector v17_4 = v4_11;
                                                                                                                                                        v15_1 = v5_9;
                                                                                                                                                        int v14_15 = v14_14.l0(1000, v1_1);
                                                                                                                                                        if (v14_15 != v3_0) {
                                                                                                                                                            v9_9 = v2_28;
                                                                                                                                                            v2_31 = v13_9;
                                                                                                                                                            v13_11 = v9_6;
                                                                                                                                                            v4_17 = v0_50;
                                                                                                                                                            v0_2 = v14_15;
                                                                                                                                                            v14_11 = v11_5;
                                                                                                                                                            v11_11 = v12_11;
                                                                                                                                                            v12_12 = v17_4;
                                                                                                                                                            com.yunke.rpa.uni.BySelector v17_6 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                                                                                                                                            if (v17_6 != null) {
                                                                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到名称");
                                                                                                                                                                v1_1.a = v2_31;
                                                                                                                                                                v1_1.b = v14_11;
                                                                                                                                                                v1_1.c = v13_11;
                                                                                                                                                                v1_1.d = v12_12;
                                                                                                                                                                v1_1.e = v11_11;
                                                                                                                                                                v1_1.f = v9_9;
                                                                                                                                                                v1_1.i = v6_12;
                                                                                                                                                                v1_1.j = v4_17;
                                                                                                                                                                v1_1.m = 39;
                                                                                                                                                                String v20_4 = v1_1;
                                                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v17_6, 0, 0, v20_4, 3, 0) != v3_0) {
                                                                                                                                                                    v1_1 = v20_4;
                                                                                                                                                                    v1_1.a = v2_31;
                                                                                                                                                                    v1_1.b = v14_11;
                                                                                                                                                                    v1_1.c = v13_11;
                                                                                                                                                                    v1_1.d = v12_12;
                                                                                                                                                                    v1_1.e = v11_11;
                                                                                                                                                                    v1_1.f = v9_9;
                                                                                                                                                                    v1_1.i = v6_12;
                                                                                                                                                                    v1_1.j = v4_17;
                                                                                                                                                                    v1_1.m = 40;
                                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v1_1) != v3_0) {
                                                                                                                                                                        v0_59 = v11_11;
                                                                                                                                                                        v11_10 = v12_12;
                                                                                                                                                                        v12_10 = v13_11;
                                                                                                                                                                        v4_13 = v4_17;
                                                                                                                                                                        v13_0 = v2_31;
                                                                                                                                                                        if (v6_12 == null) {
                                                                                                                                                                            if (v4_13 == null) {
                                                                                                                                                                                v1_1.a = v13_0;
                                                                                                                                                                                v1_1.b = v14_11;
                                                                                                                                                                                v1_1.c = v12_10;
                                                                                                                                                                                v1_1.d = v11_10;
                                                                                                                                                                                v1_1.e = 0;
                                                                                                                                                                                v1_1.f = 0;
                                                                                                                                                                                v1_1.m = 45;
                                                                                                                                                                                if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.I(v9_9, v1_1) != v3_0) {
                                                                                                                                                                                    v4_11 = v11_10;
                                                                                                                                                                                    v9_6 = v12_10;
                                                                                                                                                                                    v12_5 = v13_0;
                                                                                                                                                                                    v11_5 = v14_11;
                                                                                                                                                                                    v1_1.a = v12_5;
                                                                                                                                                                                    v1_1.b = v11_5;
                                                                                                                                                                                    v1_1.c = v9_6;
                                                                                                                                                                                    v1_1.d = v4_11;
                                                                                                                                                                                    v1_1.m = 46;
                                                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                                                                                                                                    } else {
                                                                                                                                                                                        return v3_0;
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    return v3_0;
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                v1_1.a = v13_0;
                                                                                                                                                                                v1_1.b = v14_11;
                                                                                                                                                                                v1_1.c = v12_10;
                                                                                                                                                                                v1_1.d = v11_10;
                                                                                                                                                                                v1_1.e = v9_9;
                                                                                                                                                                                v1_1.f = 0;
                                                                                                                                                                                v1_1.m = 42;
                                                                                                                                                                                v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.x(0, v1_1);
                                                                                                                                                                                if (v0_2 != v3_0) {
                                                                                                                                                                                    v4_4 = v9_9;
                                                                                                                                                                                    v9_3 = v11_10;
                                                                                                                                                                                    v11_3 = v12_10;
                                                                                                                                                                                    v12_3 = v14_11;
                                                                                                                                                                                    Object v0_62 = ((String) v0_2);
                                                                                                                                                                                    String v2_36 = com.yunke.helper.script.Script.a.n();
                                                                                                                                                                                    Object v5_5 = new StringBuilder();
                                                                                                                                                                                    v5_5.append("私信发送内容");
                                                                                                                                                                                    v5_5.append(v0_62);
                                                                                                                                                                                    com.yunke.util.j.a(v2_36, v5_5.toString());
                                                                                                                                                                                    if (android.text.TextUtils.isEmpty(v0_62)) {
                                                                                                                                                                                        v14_11 = v12_3;
                                                                                                                                                                                        v12_10 = v11_3;
                                                                                                                                                                                        v11_10 = v9_3;
                                                                                                                                                                                        v9_9 = v4_4;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        v1_1.a = v13_0;
                                                                                                                                                                                        v1_1.b = v12_3;
                                                                                                                                                                                        v1_1.c = v11_3;
                                                                                                                                                                                        v1_1.d = v9_3;
                                                                                                                                                                                        v1_1.e = v4_4;
                                                                                                                                                                                        v1_1.m = 43;
                                                                                                                                                                                        v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.o(v0_62, v9_3, v1_1);
                                                                                                                                                                                        if (v0_2 != v3_0) {
                                                                                                                                                                                            if (((Boolean) v0_2).booleanValue()) {
                                                                                                                                                                                            } else {
                                                                                                                                                                                                v1_1.a = v13_0;
                                                                                                                                                                                                v1_1.b = v12_3;
                                                                                                                                                                                                v1_1.c = v11_3;
                                                                                                                                                                                                v1_1.d = v9_3;
                                                                                                                                                                                                v1_1.e = v4_4;
                                                                                                                                                                                                v1_1.m = 44;
                                                                                                                                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    return v3_0;
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            return v3_0;
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    return v3_0;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            v1_1.a = v13_0;
                                                                                                                                                                            v1_1.b = v14_11;
                                                                                                                                                                            v1_1.c = v12_10;
                                                                                                                                                                            v1_1.d = v11_10;
                                                                                                                                                                            v1_1.e = v9_9;
                                                                                                                                                                            v1_1.f = 0;
                                                                                                                                                                            v1_1.i = v4_13;
                                                                                                                                                                            v1_1.m = 41;
                                                                                                                                                                            if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.w(v11_10, v0_59, v1_1) != v3_0) {
                                                                                                                                                                                v6_13 = v13_0;
                                                                                                                                                                                v13_0 = v6_13;
                                                                                                                                                                            } else {
                                                                                                                                                                                return v3_0;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        return v3_0;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    return v3_0;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                com.yunke.rpa.api.By.a.f();
                                                                                                                                                                v1_1.a = v2_31;
                                                                                                                                                                v1_1.b = v14_11;
                                                                                                                                                                v1_1.c = v13_11;
                                                                                                                                                                v1_1.d = v12_12;
                                                                                                                                                                v1_1.e = 0;
                                                                                                                                                                v1_1.f = 0;
                                                                                                                                                                v1_1.m = 38;
                                                                                                                                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                                                                                                                    v11_14 = v2_31;
                                                                                                                                                                    v4_11 = v12_12;
                                                                                                                                                                    v6_15 = v13_11;
                                                                                                                                                                    v9_12 = v14_11;
                                                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没找到名称");
                                                                                                                                                                    v12_5 = v11_14;
                                                                                                                                                                    v11_5 = v9_12;
                                                                                                                                                                    v9_6 = v6_15;
                                                                                                                                                                } else {
                                                                                                                                                                    return v3_0;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            return v3_0;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    return v3_0;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                return v3_0;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            v1_1.a = v13_9;
                                                                                                                                            v1_1.b = v12_7;
                                                                                                                                            v1_1.c = v11_7;
                                                                                                                                            v1_1.d = v9_7;
                                                                                                                                            v1_1.e = v6_9;
                                                                                                                                            v1_1.f = v4_12;
                                                                                                                                            v1_1.m = 32;
                                                                                                                                            v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.x(1, v1_1);
                                                                                                                                            if (v0_2 != v3_0) {
                                                                                                                                                Object v0_41 = ((String) v0_2);
                                                                                                                                                String v2_18 = com.yunke.helper.script.Script.a.n();
                                                                                                                                                int v14_5 = new StringBuilder();
                                                                                                                                                v14_5.append("评论发送内容");
                                                                                                                                                v14_5.append(v0_41);
                                                                                                                                                com.yunke.util.j.a(v2_18, v14_5.toString());
                                                                                                                                                if (android.text.TextUtils.isEmpty(v0_41)) {
                                                                                                                                                } else {
                                                                                                                                                    v1_1.a = v13_9;
                                                                                                                                                    v1_1.b = v12_7;
                                                                                                                                                    v1_1.c = v11_7;
                                                                                                                                                    v1_1.d = v9_7;
                                                                                                                                                    v1_1.e = v6_9;
                                                                                                                                                    v1_1.f = v4_12;
                                                                                                                                                    v1_1.g = v0_41;
                                                                                                                                                    v1_1.m = 33;
                                                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("准备去发评论", v1_1) != v3_0) {
                                                                                                                                                        v14_9 = v13_9;
                                                                                                                                                        v13_10 = v12_7;
                                                                                                                                                        v12_8 = v11_7;
                                                                                                                                                        v11_9 = v9_7;
                                                                                                                                                        v9_10 = v6_9;
                                                                                                                                                        v6_10 = v4_12;
                                                                                                                                                        v4_14 = v0_41;
                                                                                                                                                        v1_1.a = v14_9;
                                                                                                                                                        v1_1.b = v13_10;
                                                                                                                                                        v1_1.c = v12_8;
                                                                                                                                                        v1_1.d = v11_9;
                                                                                                                                                        v1_1.e = v9_10;
                                                                                                                                                        v1_1.f = v6_10;
                                                                                                                                                        v1_1.g = 0;
                                                                                                                                                        v1_1.m = 34;
                                                                                                                                                        v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.V(v11_9, v4_14, v1_1);
                                                                                                                                                        if (v0_2 != v3_0) {
                                                                                                                                                            v4_12 = v6_10;
                                                                                                                                                            v6_9 = v9_10;
                                                                                                                                                            v9_7 = v11_9;
                                                                                                                                                            v11_7 = v12_8;
                                                                                                                                                            v12_7 = v13_10;
                                                                                                                                                            v13_9 = v14_9;
                                                                                                                                                            if (((Boolean) v0_2).booleanValue()) {
                                                                                                                                                            } else {
                                                                                                                                                                com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            return v3_0;
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        return v3_0;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                return v3_0;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return v3_0;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return v3_0;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return v3_0;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return v3_0;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v5_9;
                                                                                                                }
                                                                                                            } else {
                                                                                                                v1_1.a = v14_1;
                                                                                                                v1_1.b = v13_2;
                                                                                                                v1_1.c = v12_1;
                                                                                                                v1_1.d = v11_1;
                                                                                                                v1_1.e = v9_0;
                                                                                                                v1_1.f = v6_1;
                                                                                                                v1_1.g = v4_7;
                                                                                                                v1_1.m = 25;
                                                                                                                v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.m(v1_1);
                                                                                                                if (v0_2 != v3_0) {
                                                                                                                    com.yunke.rpa.uni.BySelector v17_2 = v4_7;
                                                                                                                    if (!((Boolean) v0_2).booleanValue()) {
                                                                                                                    } else {
                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "收藏了");
                                                                                                                        v1_1.a = v14_1;
                                                                                                                        v1_1.b = v13_2;
                                                                                                                        v1_1.c = v12_1;
                                                                                                                        v1_1.d = v11_1;
                                                                                                                        v1_1.e = v9_0;
                                                                                                                        v1_1.f = v6_1;
                                                                                                                        v1_1.g = 0;
                                                                                                                        v1_1.m = 26;
                                                                                                                        String v20_2 = v1_1;
                                                                                                                        if (com.yunke.rpa.uni.UiObject.B(v17_2, 0, 0, v20_2, 3, 0) != v3_0) {
                                                                                                                            v4_8 = v6_1;
                                                                                                                            v6_2 = v9_0;
                                                                                                                            v9_4 = v11_1;
                                                                                                                            v11_4 = v12_1;
                                                                                                                            v12_4 = v13_2;
                                                                                                                            v13_3 = v14_1;
                                                                                                                            v1_1 = v20_2;
                                                                                                                            v9_4.setCollect(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                                                                            v1_1.a = v13_3;
                                                                                                                            v1_1.b = v12_4;
                                                                                                                            v1_1.c = v11_4;
                                                                                                                            v1_1.d = v9_4;
                                                                                                                            v1_1.e = v6_2;
                                                                                                                            v1_1.f = v4_8;
                                                                                                                            v1_1.m = 27;
                                                                                                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                                                                                v14_1 = v13_3;
                                                                                                                                v13_2 = v12_4;
                                                                                                                                v12_1 = v11_4;
                                                                                                                                v11_1 = v9_4;
                                                                                                                                v9_0 = v6_2;
                                                                                                                                v6_1 = v4_8;
                                                                                                                            } else {
                                                                                                                                return v3_0;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return v3_0;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v3_0;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v3_0;
                                                                                                        }
                                                                                                    } else {
                                                                                                        v1_1.a = v14_1;
                                                                                                        v1_1.b = v13_2;
                                                                                                        v1_1.c = v12_1;
                                                                                                        v1_1.d = v11_1;
                                                                                                        v1_1.e = v9_0;
                                                                                                        v1_1.f = v6_1;
                                                                                                        v1_1.g = v4_1;
                                                                                                        v1_1.m = 21;
                                                                                                        v0_2 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.N(v1_1);
                                                                                                        if (v0_2 != v3_0) {
                                                                                                            com.yunke.rpa.uni.BySelector v17_0 = v4_1;
                                                                                                            if (!((Boolean) v0_2).booleanValue()) {
                                                                                                            } else {
                                                                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点赞了");
                                                                                                                v1_1.a = v14_1;
                                                                                                                v1_1.b = v13_2;
                                                                                                                v1_1.c = v12_1;
                                                                                                                v1_1.d = v11_1;
                                                                                                                v1_1.e = v9_0;
                                                                                                                v1_1.f = v6_1;
                                                                                                                v1_1.g = 0;
                                                                                                                v1_1.m = 22;
                                                                                                                String v20_0 = v1_1;
                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v17_0, 0, 0, v20_0, 3, 0) != v3_0) {
                                                                                                                    v4_3 = v6_1;
                                                                                                                    v6_0 = v9_0;
                                                                                                                    v9_1 = v11_1;
                                                                                                                    v11_0 = v12_1;
                                                                                                                    v12_0 = v13_2;
                                                                                                                    v13_1 = v14_1;
                                                                                                                    v1_1 = v20_0;
                                                                                                                    v9_1.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                                                                                    v1_1.a = v13_1;
                                                                                                                    v1_1.b = v12_0;
                                                                                                                    v1_1.c = v11_0;
                                                                                                                    v1_1.d = v9_1;
                                                                                                                    v1_1.e = v6_0;
                                                                                                                    v1_1.f = v4_3;
                                                                                                                    v1_1.m = 23;
                                                                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                                                                                                                        v14_1 = v13_1;
                                                                                                                        v13_2 = v12_0;
                                                                                                                        v12_1 = v11_0;
                                                                                                                        v11_1 = v9_1;
                                                                                                                        v9_0 = v6_0;
                                                                                                                        v6_1 = v4_3;
                                                                                                                    } else {
                                                                                                                        return v3_0;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v3_0;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v3_0;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    return v3_0;
                                                                                                }
                                                                                            } else {
                                                                                                v1_1.a = v6_16;
                                                                                                v1_1.b = v4_28;
                                                                                                v1_1.c = 0;
                                                                                                v1_1.d = 0;
                                                                                                v1_1.e = 0;
                                                                                                v1_1.m = 19;
                                                                                                if (v6_16.k(v1_1) != v3_0) {
                                                                                                    v15_1 = v5_9;
                                                                                                    String v2 = 10;
                                                                                                    int v13 = 1000;
                                                                                                    v16_2 = 1;
                                                                                                } else {
                                                                                                    return v3_0;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    } else {
                                                                                        return v3_0;
                                                                                    }
                                                                                } else {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                return v3_0;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        } else {
                                                            v1_1.a = v6_16;
                                                            v1_1.b = v4_28;
                                                            v1_1.c = 0;
                                                            v1_1.d = 0;
                                                            v1_1.m = 9;
                                                            if (v6_16.k(v1_1) != v3_0) {
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                } else {
                                                    v1_1.a = v11_51;
                                                    v1_1.b = v9_56;
                                                    v1_1.c = 0;
                                                    v1_1.d = 0;
                                                    v1_1.m = 6;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.a("出现直播间准备匹配下一条视频", v1_1) != v3_0) {
                                                        v4_28 = v9_56;
                                                        v6_16 = v11_51;
                                                        v1_1.a = v6_16;
                                                        v1_1.b = v4_28;
                                                        v1_1.m = 7;
                                                        if (v6_16.k(v1_1) != v3_0) {
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有点数了");
                                    return "";
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到数量了");
                            return "";
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    com.yunke.util.j.a(v4_80.n(), "任务被中断，停止执行");
                    return "任务被中断";
                }
            case 1:
                v4_76 = ((String) v1_1.b);
                v6_16 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                v4_76 = ((String) v1_1.b);
                v6_16 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v4_76 = ((String) v1_1.b);
                v6_16 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 4:
                String v4_74 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                Object v6_57 = ((String) v1_1.b);
                int v9_59 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v11_51 = v9_59;
                v9_56 = v6_57;
                v6_52 = v4_74;
                break;
            case 5:
                v4_69 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v6_52 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v9_56 = ((String) v1_1.b);
                v11_51 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 6:
                v4_28 = ((String) v1_1.b);
                v6_16 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 7:
            case 9:
            case 19:
                v4_28 = ((String) v1_1.b);
                v6_16 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                v4_69 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v6_52 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v9_56 = ((String) v1_1.b);
                v11_51 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 10:
                v4_64 = ((String) v1_1.f);
                v6_42 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_44 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_45 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_44 = ((String) v1_1.b);
                v13_36 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 11:
                v4_64 = ((String) v1_1.f);
                v6_42 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_44 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_45 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_44 = ((String) v1_1.b);
                v13_36 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 12:
                v4_64 = ((String) v1_1.f);
                v6_42 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_44 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_45 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_44 = ((String) v1_1.b);
                v13_36 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 13:
                v4_64 = ((String) v1_1.c);
                v6_46 = ((String) v1_1.b);
                v9_50 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                v0_108 = 0;
                v13 = 1000;
                break;
            case 14:
                v4_62 = v1_1.h;
                v6_46 = ((String) v1_1.b);
                v9_50 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                v2 = 10;
                v13 = 1000;
                break;
            case 15:
                String v4_61 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                Object v6_44 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                int v9_47 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_39 = ((String) v1_1.b);
                v12_38 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v2_52 = v9_47;
                v9_44 = v6_44;
                v6_42 = v4_61;
                break;
            case 16:
                v4_59 = v1_1.h;
                v6_42 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_44 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                int v11_42 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                int v12_41 = ((String) v1_1.b);
                int v13_34 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v2_52 = v11_42;
                v11_39 = v12_41;
                v12_38 = v13_34;
                break;
            case 17:
                v4_56 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v6_39 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_41 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_39 = ((String) v1_1.b);
                v12_38 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 18:
                v4_56 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v6_39 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_41 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_39 = ((String) v1_1.b);
                v12_38 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 20:
                String v4_54 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                Object v6_37 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                int v9_39 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                int v11_37 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                int v12_36 = ((String) v1_1.b);
                int v13_32 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_1 = v13_32;
                v13_2 = v12_36;
                v12_1 = v11_37;
                v11_1 = v9_39;
                v9_0 = v6_37;
                v6_1 = v4_54;
                break;
            case 21:
                v4_1 = ((com.yunke.rpa.uni.UiObject) v1_1.g);
                v6_1 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v11_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v12_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v13_2 = ((String) v1_1.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 22:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v6_0 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_0 = ((String) v1_1.b);
                v13_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 23:
                v4_3 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v6_0 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_0 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_0 = ((String) v1_1.b);
                v13_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 24:
                String v4_48 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                Object v6_32 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                int v9_33 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                int v11_32 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                int v12_31 = ((String) v1_1.b);
                int v13_27 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_1 = v13_27;
                v13_2 = v12_31;
                v12_1 = v11_32;
                v11_1 = v9_33;
                v9_0 = v6_32;
                v6_1 = v4_48;
                break;
            case 25:
                v4_7 = ((com.yunke.rpa.uni.UiObject) v1_1.g);
                v6_1 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v9_0 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v11_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v12_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v13_2 = ((String) v1_1.b);
                v14_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 26:
                v4_8 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v6_2 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_4 = ((String) v1_1.b);
                v13_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 27:
                v4_8 = ((com.yunke.rpa.uni.UiObject) v1_1.f);
                v6_2 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_4 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_4 = ((String) v1_1.b);
                v13_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 28:
                v4_10 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v6_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_5 = ((String) v1_1.b);
                v12_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 29:
                v4_10 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v6_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_5 = ((String) v1_1.b);
                v12_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 30:
                v4_10 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v6_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_5 = ((String) v1_1.b);
                v12_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 31:
                v4_12 = ((String) v1_1.f);
                v6_9 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_7 = ((String) v1_1.b);
                v13_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 32:
                v4_12 = ((String) v1_1.f);
                v6_9 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_7 = ((String) v1_1.b);
                v13_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 33:
                v4_14 = ((String) v1_1.g);
                v6_10 = ((String) v1_1.f);
                v9_10 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v11_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v12_8 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v13_10 = ((String) v1_1.b);
                v14_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 34:
                v4_12 = ((String) v1_1.f);
                v6_9 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_7 = ((String) v1_1.b);
                v13_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 35:
                v4_12 = ((String) v1_1.f);
                v6_9 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v9_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_7 = ((String) v1_1.b);
                v13_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 36:
                String v4_34 = v1_1.i;
                Object v6_19 = ((String) v1_1.f);
                int v9_18 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                int v11_19 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                int v12_18 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                int v13_17 = ((String) v1_1.b);
                int v14_20 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_11 = v9_18;
                v9_6 = v12_18;
                v2_28 = v6_19;
                v6_12 = v4_34;
                v4_11 = v11_19;
                v11_5 = v13_17;
                v13_9 = v14_20;
                break;
            case 37:
                v4_17 = v1_1.j;
                v6_12 = v1_1.i;
                v9_9 = ((String) v1_1.f);
                v11_11 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v13_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v14_11 = ((String) v1_1.b);
                StringBuilder v15_16 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v2_31 = v15_16;
                v15_1 = "到时间了";
                break;
            case 38:
                v4_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v6_15 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v9_12 = ((String) v1_1.b);
                v11_14 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                break;
            case 39:
                v4_17 = v1_1.j;
                v6_12 = v1_1.i;
                v9_9 = ((String) v1_1.f);
                v11_11 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v13_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v14_11 = ((String) v1_1.b);
                StringBuilder v15_14 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v2_31 = v15_14;
                v15_1 = "到时间了";
                break;
            case 40:
                v4_13 = v1_1.j;
                v6_12 = v1_1.i;
                v9_9 = ((String) v1_1.f);
                int v11_13 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                int v12_14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                StringBuilder v15_12 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v14_11 = ((String) v1_1.b);
                v13_0 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_59 = v11_13;
                v11_10 = v12_14;
                v12_10 = v15_12;
                v15_1 = "到时间了";
                break;
            case 41:
                v4_13 = v1_1.i;
                v9_9 = ((String) v1_1.e);
                v11_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v12_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                StringBuilder v15_8 = ((String) v1_1.b);
                v6_13 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v14_11 = v15_8;
                v15_1 = "到时间了";
                break;
            case 42:
                v4_4 = ((String) v1_1.e);
                v9_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_3 = ((String) v1_1.b);
                StringBuilder v15_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = v15_5;
                v15_1 = "到时间了";
                break;
            case 43:
                v4_4 = ((String) v1_1.e);
                v9_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_3 = ((String) v1_1.b);
                StringBuilder v15_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = v15_3;
                v15_1 = "到时间了";
                break;
            case 44:
                v4_4 = ((String) v1_1.e);
                v9_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v11_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v12_3 = ((String) v1_1.b);
                StringBuilder v15_0 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_0 = v15_0;
                v15_1 = "到时间了";
                break;
            case 45:
                v4_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_5 = ((String) v1_1.b);
                v12_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                break;
            case 46:
            case 47:
            case 48:
                v4_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_5 = ((String) v1_1.b);
                v12_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 49:
                v4_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                v9_6 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                v11_5 = ((String) v1_1.b);
                v12_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                break;
            case 50:
                v4_11 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v1_1.d);
                int v9_48 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v1_1.c);
                StringBuilder v15_20 = ((String) v1_1.b);
                int v11_47 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_80 = v9_48;
                v9_14 = v11_47;
                v11_5 = v15_20;
                v15_1 = "到时间了";
                break;
            case 51:
                v4_26 = ((String) v1_1.b);
                v9_14 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                break;
            case 52:
                v4_26 = ((String) v1_1.b);
                v9_14 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_1 = "到时间了";
                break;
            case 53:
                v4_27 = v1_1.h;
                StringBuilder v15_18 = ((String) v1_1.b);
                v9_14 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v2_50 = v15_18;
                v15_1 = "到时间了";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v16_2 != 0) {
            v0_99 = v4_28;
            v5_9 = v15_1;
        } else {
            return "";
        }
    }

    public final Object c(kotlin.coroutines.Continuation p13)
    {
        String v0_5;
        if (!(p13 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$c)) {
            v0_5 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$c(this, p13);
        } else {
            v0_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$c) p13);
            Object v1_2 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$c) p13).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$c) p13).g = (v1_2 - -2147483648);
            }
        }
        int v2_2;
        Object v8_1;
        int v2_7;
        int v2_3;
        Object v8_2;
        int v2_17;
        int v2_8;
        Object v8_0;
        Object v13_19;
        int v9_3;
        Object v13_1 = v0_5.e;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_5.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                v13_19 = this;
                int v2_20 = com.yunke.helper.script.Script.a;
                if (!v2_20.h()) {
                    v0_5.a = v13_19;
                    v0_5.g = 1;
                    int v2_21 = v13_19.e(v0_5);
                    if (v2_21 != v1_1) {
                        v2_17 = v13_19;
                        v13_1 = v2_21;
                        if (!((Boolean) v13_1).booleanValue()) {
                            v0_5.a = v2_17;
                            v0_5.g = 2;
                            v13_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.K(v0_5);
                            if (v13_1 != v1_1) {
                                if (!((Boolean) v13_1).booleanValue()) {
                                    v0_5.a = v2_17;
                                    v0_5.g = 3;
                                    v13_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.E(v0_5);
                                    if (v13_1 != v1_1) {
                                        v8_0 = v2_17;
                                        Object v13_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v13_1);
                                        v0_5.a = v8_0;
                                        v0_5.b = v13_2;
                                        v0_5.g = 4;
                                        int v2_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.D(v0_5);
                                        if (v2_1 != v1_1) {
                                            v2_2 = v13_2;
                                            v13_1 = v2_1;
                                            Object v13_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v13_1);
                                            v0_5.a = v8_0;
                                            v0_5.b = v2_2;
                                            v0_5.c = v13_3;
                                            v0_5.g = 5;
                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v0_5) != v1_1) {
                                                v9_3 = v8_0;
                                                v8_1 = v2_2;
                                                v2_3 = v13_3;
                                                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c = (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c + 1);
                                                v0_5.a = v9_3;
                                                v0_5.b = v8_1;
                                                v0_5.c = v2_3;
                                                v0_5.g = 6;
                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v0_5) != v1_1) {
                                                    v0_5.a = v9_3;
                                                    v0_5.b = v8_1;
                                                    v0_5.c = v2_3;
                                                    v0_5.g = 7;
                                                    if (v9_3.i(v2_3, v0_5) != v1_1) {
                                                        Object v13_11 = new java.util.ArrayList();
                                                        v13_11.add(v2_3);
                                                        v8_1.setLogs(v13_11);
                                                        v0_5.a = v9_3;
                                                        v0_5.b = 0;
                                                        v0_5.c = 0;
                                                        v0_5.g = 8;
                                                        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.R(v8_1, v0_5) != v1_1) {
                                                            v2_7 = v9_3;
                                                            v0_5.a = v2_7;
                                                            v0_5.g = 9;
                                                            if (v2_7.k(v0_5) != v1_1) {
                                                                v8_2 = v2_7;
                                                                v0_5.a = v8_2;
                                                                v0_5.d = 1;
                                                                v0_5.g = 10;
                                                                v13_1 = v8_2.e(v0_5);
                                                                if (v13_1 != v1_1) {
                                                                    v2_8 = 1;
                                                                    if (!((Boolean) v13_1).booleanValue()) {
                                                                        if (v2_8 != 0) {
                                                                            v13_19 = v8_2;
                                                                        } else {
                                                                            return "";
                                                                        }
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到数量了");
                                                                        return "";
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有点数了");
                                    return "";
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "到数量了");
                            return "";
                        }
                    } else {
                    }
                } else {
                    com.yunke.util.j.a(v2_20.n(), "任务被中断，停止执行");
                    return "任务被中断";
                }
            case 1:
                v2_17 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                v2_17 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                v2_17 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v2_2 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_5.b);
                v8_0 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                v2_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v0_5.c);
                v8_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_5.b);
                v9_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                v2_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v0_5.c);
                v8_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_5.b);
                v9_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                v2_3 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v0_5.c);
                v8_1 = ((com.yunke.repository.model.TiktokGrowUpTaskLogModel) v0_5.b);
                v9_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 8:
                v2_7 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 9:
                v2_7 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 10:
                v2_8 = v0_5.d;
                v8_2 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object e(kotlin.coroutines.Continuation p2)
    {
        if (com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d > com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public final Object f(com.yunke.rpa.uni.UiObject p5, kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$d)) {
            v0_2 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$d(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$d) p6);
            String v1_2 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$d) p6).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$d) p6).d = (v1_2 - -2147483648);
            }
        }
        Boolean v5_1;
        String v6_1 = v0_2.b;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v5_1 = p5.z0();
            if (v5_1 != null) {
                v0_2.a = v5_1;
                v0_2.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v5_1 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_5 = com.yunke.helper.script.Script.a.n();
        String v0_4 = new StringBuilder();
        v0_4.append("index==0----滚动-");
        v0_4.append(v5_1);
        com.yunke.util.j.a(v6_5, v0_4.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_1);
    }

    public final Object g(kotlin.coroutines.Continuation p2)
    {
        kotlin.Unit v2_0 = com.yunke.helper.script.util.WechatScriptUtil.a;
        v2_0.r();
        v2_0.r();
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点赞一次");
        return kotlin.Unit.INSTANCE;
    }

    public final Object i(com.yunke.repository.model.TiktokGrowUpTaskLogItemModel p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$e)) {
            v0_3 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$e(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$e) p15);
            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_22 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$e) p15).i;
            if ((v1_22 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$e) p15).i = (v1_22 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$e v4 = v0_3;
        long v2_11;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v3_4;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_14;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_15;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v3_0;
        int v5_9;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_20;
        long v14_1;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_7;
        int v6_5;
        long v14_2;
        String v9_2;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_30;
        long v14_3;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_14;
        long v2_10;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v3_3;
        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_7 = v4.g;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_7);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入了直播间");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入了直播间...");
                p14.setContentType("2");
                v4.a = this;
                v4.b = p14;
                v4.i = 1;
                v15_7 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.u(v4);
                if (v15_7 != v0_1) {
                    v3_0 = this;
                    com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_9 = ((Number) v15_7).intValue();
                    v4.a = v3_0;
                    v4.b = p14;
                    v4.c = v15_9;
                    v4.i = 2;
                    com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_6 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.O(v4);
                    if (v1_6 != v0_1) {
                        v1_7 = p14;
                        v14_1 = v15_9;
                        v15_7 = v1_6;
                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_13 = ((((Number) v15_7).intValue() * 1000) / 2);
                        int v5_0 = ((long) v15_13);
                        v4.a = v3_0;
                        v4.b = v1_7;
                        v4.c = v14_1;
                        v4.d = v15_13;
                        v4.i = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v5_0, v4) != v0_1) {
                            v15_14 = v14_1;
                            v14_2 = v15_13;
                            v9_2 = v1_7;
                            long v10_0 = v3_0;
                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_10 = com.yunke.helper.script.Script.a.n();
                            long v2_3 = new StringBuilder();
                            v2_3.append("直播间停留时间");
                            v2_3.append(v14_2);
                            com.yunke.util.j.a(v1_10, v2_3.toString());
                            long v2_6 = com.yunke.helper.util.WechatUI.ID_VIDEO_LIVE_NAME;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "ID_VIDEO_LIVE_NAME");
                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_12 = com.yunke.rpa.api.By.a.X(v2_6);
                            v4.a = v10_0;
                            v4.b = v9_2;
                            v4.c = v15_14;
                            v4.d = v14_2;
                            v4.i = 4;
                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_13 = com.yunke.rpa.uni.BySelector.m0(v1_12, 0, v4, 1, 0);
                            if (v1_13 != v0_1) {
                                v1_14 = v15_14;
                                v15_7 = v1_13;
                                v2_10 = v9_2;
                                v3_3 = v10_0;
                                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_15 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                if (v15_15 != null) {
                                    v2_10.setThirdUserNickname(v15_15.Q0());
                                    com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_18 = com.yunke.helper.script.Script.a.n();
                                    int v5_2 = v2_10.getThirdUserNickname();
                                    int v6_2 = new StringBuilder();
                                    v6_2.append("直播间主播名称");
                                    v6_2.append(v5_2);
                                    com.yunke.util.j.a(v15_18, v6_2.toString());
                                }
                                v4.a = v3_3;
                                v4.b = v2_10;
                                v4.c = v1_14;
                                v4.d = v14_2;
                                v4.i = 5;
                                v15_7 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.t(v4);
                                if (v15_7 != v0_1) {
                                    if (!((Boolean) v15_7).booleanValue()) {
                                        v15_30 = 0;
                                        if (v1_14 <= null) {
                                            long v14_6 = (v14_2 - v15_30);
                                            if (v14_6 <= 1000) {
                                                v14_6 = 1500;
                                            }
                                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_18 = ((long) v14_6);
                                            v4.a = 0;
                                            v4.b = 0;
                                            v4.i = 12;
                                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v1_18, v4) != v0_1) {
                                                return "";
                                            } else {
                                            }
                                        } else {
                                            v5_9 = v2_10;
                                            v6_5 = v3_3;
                                            v2_11 = v14_2;
                                            v14_3 = 0;
                                            v3_4 = v1_14;
                                            if (v14_3 >= v3_4) {
                                                v5_9.setLiveLikeCount(kotlin.coroutines.jvm.internal.Boxing.boxInt(v3_4));
                                                v5_9.setLike(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                v14_2 = v2_11;
                                            } else {
                                                v4.a = v6_5;
                                                v4.b = v5_9;
                                                v4.c = v3_4;
                                                v4.d = v2_11;
                                                v4.e = v15_30;
                                                v4.f = v14_3;
                                                v4.i = 9;
                                                if (v6_5.g(v4) != v0_1) {
                                                    v1_20 = v15_30;
                                                    v4.a = v6_5;
                                                    v4.b = v5_9;
                                                    v4.c = v3_4;
                                                    v4.d = v2_11;
                                                    v4.e = v1_20;
                                                    v4.f = v14_3;
                                                    v4.i = 10;
                                                    v15_7 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.v(v4);
                                                    if (v15_7 != v0_1) {
                                                        com.yunke.helper.script.growupnew.TiktokBaseUtilScript v15_35 = (((Number) v15_7).intValue() * 1000);
                                                        v1_15 = (v1_20 + v15_35);
                                                        long v10_2 = ((long) v15_35);
                                                        v4.a = v6_5;
                                                        v4.b = v5_9;
                                                        v4.c = v3_4;
                                                        v4.d = v2_11;
                                                        v4.e = v1_15;
                                                        v4.f = v14_3;
                                                        v4.i = 11;
                                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(v10_2, v4) != v0_1) {
                                                            v15_30 = v1_15;
                                                            v14_3++;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        }
                                    } else {
                                        v4.a = v3_3;
                                        v4.b = v2_10;
                                        v4.c = v1_14;
                                        v4.d = v14_2;
                                        v4.i = 6;
                                        v15_7 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("关注", v4);
                                        if (v15_7 != v0_1) {
                                            String v9_4 = v1_14;
                                            long v10_1 = v2_10;
                                            com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v11 = v3_3;
                                            com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_17 = ((com.yunke.rpa.uni.UiObject) v15_7);
                                            if (v1_17 == null) {
                                                v1_14 = v9_4;
                                                v2_10 = v10_1;
                                                v3_3 = v11;
                                            } else {
                                                v4.a = v11;
                                                v4.b = v10_1;
                                                v4.c = v9_4;
                                                v4.d = v14_2;
                                                v4.i = 7;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_17, 0, 0, v4, 3, 0) != v0_1) {
                                                    v1_14 = v9_4;
                                                    v2_10 = v10_1;
                                                    v3_3 = v11;
                                                    v4.a = v3_3;
                                                    v4.b = v2_10;
                                                    v4.c = v1_14;
                                                    v4.d = v14_2;
                                                    v4.i = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "关注成功");
                                                        v2_10.setFollow(kotlin.coroutines.jvm.internal.Boxing.boxInt(1));
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p14 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_2 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                v3_0 = v1_2;
                break;
            case 2:
                v14_1 = v4.c;
                v1_7 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_0 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 3:
                v14_2 = v4.d;
                com.yunke.helper.script.growupnew.TiktokBaseUtilScript v1_23 = v4.c;
                long v2_20 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_0 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                v15_14 = v1_23;
                v9_2 = v2_20;
                break;
            case 4:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 5:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 6:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 7:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 8:
                v14_2 = v4.d;
                v1_14 = v4.c;
                v2_10 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 9:
                v14_3 = v4.f;
                v1_20 = v4.e;
                v2_11 = v4.d;
                v3_4 = v4.c;
                v5_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v6_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 10:
                v14_3 = v4.f;
                v1_20 = v4.e;
                v2_11 = v4.d;
                v3_4 = v4.c;
                v5_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v6_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 11:
                v14_3 = v4.f;
                v1_15 = v4.e;
                v2_11 = v4.d;
                v3_4 = v4.c;
                v5_9 = ((com.yunke.repository.model.TiktokGrowUpTaskLogItemModel) v4.b);
                v6_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v15_7);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object k(kotlin.coroutines.Continuation p4)
    {
        com.blankj.utilcode.util.g1.c();
        kotlin.Unit v4_3 = com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 3, 0);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("checkVideo scroll=");
        v1_1.append(v4_3);
        com.yunke.util.j.a(v0_2, v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public final Object l(String p18, kotlin.coroutines.Continuation p19)
    {
        com.yunke.rpa.uni.UiObject v2_1;
        if (!(p19 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$f)) {
            v2_1 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$f(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$f) p19);
            com.yunke.rpa.uni.UiObject v3_28 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$f) p19).e;
            if ((v3_28 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$f) p19).e = (v3_28 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$f v6 = v2_1;
        com.yunke.rpa.uni.UiObject v3_24;
        com.yunke.rpa.uni.UiObject v3_29;
        com.yunke.rpa.uni.UiObject v2_4;
        int v4_17;
        int v1_32;
        int v1_5;
        com.yunke.rpa.uni.UiObject v3_3;
        int v1_15;
        com.yunke.rpa.uni.UiObject v3_4;
        int v1_16;
        int v4_24;
        com.yunke.rpa.uni.UiObject v3_14;
        int v1_4 = v6.c;
        com.yunke.rpa.uni.UiObject v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                int v1_30 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v6.a = this;
                v3_29 = p18;
                v6.b = p18;
                v6.e = 1;
                v1_4 = v1_30.l0(1000, v6);
                if (v1_4 != v2_2) {
                    v4_24 = this;
                    int v1_31 = ((com.yunke.rpa.uni.UiObject) v1_4);
                    if (v1_31 == 0) {
                        v3_24 = v4_24;
                        v1_32 = 0;
                        if (v1_32 != 0) {
                            int v1_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("搜索").w0(1);
                            v6.a = v3_24;
                            v6.b = 0;
                            v6.e = 4;
                            v1_4 = v1_3.l0(1000, v6);
                            if (v1_4 != v2_2) {
                                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v15 = v3_24;
                                com.yunke.rpa.uni.UiObject v3_1 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                if (v3_1 == null) {
                                    v1_5 = 0;
                                    v3_3 = v15;
                                    if (v1_5 != 0) {
                                        int v1_13 = com.yunke.rpa.api.By.a.q("android.view.View").o0("全部,按钮").w0(1);
                                        v6.a = v3_3;
                                        v6.e = 7;
                                        v1_4 = v1_13.l0(1000, v6);
                                        if (v1_4 != v2_2) {
                                            int v1_14 = ((com.yunke.rpa.uni.UiObject) v1_4);
                                            if (v1_14 != 0) {
                                                v6.a = v3_3;
                                                v6.b = v1_14;
                                                v6.e = 8;
                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1500, v6) != v2_2) {
                                                    v3_4 = v1_14;
                                                    v1_15 = v3_3;
                                                    com.yunke.rpa.uni.UiObject v3_11 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, v3_4.l().bottom, com.blankj.utilcode.util.g1.d(), com.blankj.utilcode.util.g1.c()).m("android.view.View").w0(1), 0, 1, 0);
                                                    if ((v3_11 != null) && (!v3_11.isEmpty())) {
                                                        com.yunke.rpa.uni.UiObject v3_12 = v3_11.iterator();
                                                        while (v3_12.hasNext()) {
                                                            int v4_13 = v3_12.next();
                                                            int v5_5 = ((com.yunke.rpa.uni.UiObject) v4_13).Q0();
                                                            if ((v5_5 != 0) && ((v5_5.length() != 0) && (!kotlin.text.StringsKt.contains$default(v5_5, "直播中", 0, 2, 0)))) {
                                                            }
                                                            v3_14 = ((com.yunke.rpa.uni.UiObject) v4_13);
                                                            if (v3_14 == null) {
                                                                v1_16 = 0;
                                                            } else {
                                                                v6.a = v1_15;
                                                                v6.b = v3_14;
                                                                v6.e = 9;
                                                                if (com.yunke.rpa.uni.UiObject.B(v3_14, 0, 0, v6, 3, 0) != v2_2) {
                                                                    v4_17 = v1_15;
                                                                    v6.a = v4_17;
                                                                    v6.b = v3_14;
                                                                    v6.e = 10;
                                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                                                        v2_4 = v3_14;
                                                                        int v1_20 = com.yunke.helper.script.Script.a.n();
                                                                        com.yunke.rpa.uni.UiObject v2_5 = v2_4.Q0();
                                                                        com.yunke.rpa.uni.UiObject v3_16 = new StringBuilder();
                                                                        v3_16.append("点击了文本为: ");
                                                                        v3_16.append(v2_5);
                                                                        v3_16.append(" 的视图");
                                                                        com.yunke.util.j.a(v1_20, v3_16.toString());
                                                                        v1_16 = kotlin.Unit.INSTANCE;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        }
                                                        v4_13 = 0;
                                                    } else {
                                                        return "没找到视频";
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return "没找到全部按钮";
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return "没找到搜索";
                                    }
                                } else {
                                    v6.a = v15;
                                    v6.e = 5;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_1, 0, 0, v6, 3, 0) != v2_2) {
                                        v3_3 = v15;
                                        v6.a = v3_3;
                                        v6.e = 6;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(5000, v6) != v2_2) {
                                            v1_5 = kotlin.Unit.INSTANCE;
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return "没找到输入框";
                        }
                    } else {
                        v6.a = v4_24;
                        v6.b = 0;
                        v6.e = 2;
                        if (v1_31.N0(v3_29, v6) != v2_2) {
                            v3_24 = v4_24;
                            v6.a = v3_24;
                            v6.e = 3;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                v1_32 = kotlin.Unit.INSTANCE;
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_29 = ((String) v6.b);
                v4_24 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 2:
                v3_24 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_24 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_24 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 5:
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 6:
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 7:
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v3_4 = ((com.yunke.rpa.uni.UiObject) v6.b);
                int v4_22 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v1_15 = v4_22;
                break;
            case 9:
                v3_14 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_17 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 10:
                v2_4 = ((com.yunke.rpa.uni.UiObject) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v1_16 != 0) {
            return 0;
        } else {
            return "没找到有文本的视图";
        }
    }

    public final Object m(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$g)) {
            v0_3 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$g(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$g) p12);
            com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$g) p12).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$g) p12).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_8;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v10;
        int v12_4;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$g v4 = v0_3;
        int v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v4.a = this;
            v4.d = 1;
            v12_1 = com.yunke.helper.script.growupnew.WeChatBaseUtilScript.a.a(v4);
            if (v12_1 != v0_1) {
                v10 = this;
                int v12_3 = ((com.yunke.rpa.uni.UiObject) v12_1);
                if (v12_3 != 0) {
                    if (v12_3.getChildCount() > 0) {
                        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_7 = v12_3.o(0);
                        if (v1_7 == null) {
                            v12_4 = 0;
                            v1_8 = v10;
                            if (v12_4 != 0) {
                                v4.a = v1_8;
                                v4.d = 3;
                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v4) != v0_1) {
                                    v4.a = 0;
                                    v4.d = 4;
                                    int v12_11 = v1_8.c(v4);
                                    if (v12_11 != v0_1) {
                                        return v12_11;
                                    }
                                }
                            } else {
                                return "没内容";
                            }
                        } else {
                            v4.a = v10;
                            v4.d = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                                v1_8 = v10;
                                v12_4 = kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        return "列表数量为0";
                    }
                } else {
                    return "没找到列表";
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v10 = v1_3;
            } else {
                if (v1_1 == 2) {
                    v1_8 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        v1_8 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                            return v12_1;
                        }
                    }
                }
            }
        }
        return v0_1;
    }

    public final Object n(com.yunke.repository.db.table.AppInstanceModel p12, int p13, kotlin.coroutines.Continuation p14)
    {
        Object v0_3;
        if (!(p14 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$h)) {
            v0_3 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$h(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$h) p14);
            long v1_4 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$h) p14).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$h) p14).e = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$h v4 = v0_3;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v12_10;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v12_1;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v13_11;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v12_12;
        int v14_6 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                String v2_1;
                kotlin.ResultKt.throwOnFailure(v14_6);
                this.h();
                if (p12 == null) {
                    v2_1 = 0;
                } else {
                    v2_1 = p12.getIndex();
                }
                v4.a = this;
                v4.b = p13;
                v4.e = 1;
                v14_6 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v2_1, 0, v4, 2, 0);
                if (v14_6 != v0_1) {
                    v12_12 = this;
                    if (((Boolean) v14_6).booleanValue()) {
                        v4.a = v12_12;
                        v4.b = p13;
                        v4.e = 2;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.m(v4) != v0_1) {
                            v13_11 = v12_12;
                            v12_10 = p13;
                            v4.a = v13_11;
                            v4.b = v12_10;
                            v4.e = 3;
                            v14_6 = v13_11.r(v4);
                            if (v14_6 != v0_1) {
                                int v14_12 = ((String) v14_6);
                                if (v14_12 == 0) {
                                    com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(kotlin.ranges.RangesKt.coerceAtLeast((v12_10 - 2), 1), (v12_10 + 2)), kotlin.random.Random.Default);
                                    com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c = 0;
                                    v4.a = v13_11;
                                    v4.e = 4;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v4) != v0_1) {
                                        v12_1 = v13_11;
                                        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v13_2 = com.yunke.helper.script.Script.a.n();
                                        long v1_2 = new StringBuilder();
                                        v1_2.append("查看数量");
                                        v1_2.append(com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d);
                                        com.yunke.util.j.a(v13_2, v1_2.toString());
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                        v4.a = v12_1;
                                        v4.e = 5;
                                        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.l(v4) != v0_1) {
                                            v4.a = 0;
                                            v4.e = 6;
                                            com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v12_2 = v12_1.b(0, v4);
                                            if (v12_2 != v0_1) {
                                                return v12_2;
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return v14_12;
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return "未找到主界面";
                    }
                } else {
                }
            case 1:
                p13 = v4.b;
                v12_12 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 2:
                v12_10 = v4.b;
                v13_11 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 3:
                v12_10 = v4.b;
                v13_11 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 4:
                v12_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 5:
                v12_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v14_6);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v14_6);
                return v14_6;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object o(String p12, com.yunke.repository.db.table.AppInstanceModel p13, int p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$i)) {
            v0_3 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$i(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$i) p15);
            long v1_8 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$i) p15).f;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$i) p15).f = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$i v4 = v0_3;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v13_9;
        Object v12_6;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v14_13;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v13_1;
        Object v12_17;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v13_12;
        int v15_1 = v4.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.f) {
            case 0:
                String v2_2;
                kotlin.ResultKt.throwOnFailure(v15_1);
                this.h();
                if (p13 == null) {
                    v2_2 = 0;
                } else {
                    v2_2 = p13.getIndex();
                }
                v4.a = this;
                v4.b = p12;
                v4.c = p14;
                v4.f = 1;
                v15_1 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v2_2, 0, v4, 2, 0);
                if (v15_1 != v0_1) {
                    v13_12 = this;
                    if (((Boolean) v15_1).booleanValue()) {
                        v4.a = v13_12;
                        v4.b = p12;
                        v4.c = p14;
                        v4.f = 2;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.m(v4) != v0_1) {
                            v13_9 = p12;
                            v12_17 = p14;
                            v14_13 = v13_12;
                            v4.a = v14_13;
                            v4.b = v13_9;
                            v4.c = v12_17;
                            v4.f = 3;
                            v15_1 = v14_13.r(v4);
                            if (v15_1 != v0_1) {
                                int v15_2 = ((String) v15_1);
                                if (v15_2 == 0) {
                                    com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(kotlin.ranges.RangesKt.coerceAtLeast((v12_17 - 2), 1), (v12_17 + 2)), kotlin.random.Random.Default);
                                    com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c = 0;
                                    v4.a = v14_13;
                                    v4.b = v13_9;
                                    v4.f = 4;
                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v4) != v0_1) {
                                        v12_6 = v13_9;
                                        v13_1 = v14_13;
                                        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v14_2 = com.yunke.helper.script.Script.a.n();
                                        long v1_5 = new StringBuilder();
                                        v1_5.append("查看数量");
                                        v1_5.append(com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d);
                                        com.yunke.util.j.a(v14_2, v1_5.toString());
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                        v4.a = v13_1;
                                        v4.b = v12_6;
                                        v4.f = 5;
                                        if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.l(v4) != v0_1) {
                                            v4.a = v13_1;
                                            v4.b = v12_6;
                                            v4.f = 6;
                                            v15_1 = v13_1.q(v12_6, v4);
                                            if (v15_1 != v0_1) {
                                                int v15_10 = ((String) v15_1);
                                                if (v15_10 == 0) {
                                                    v4.a = v13_1;
                                                    v4.b = v12_6;
                                                    v4.f = 7;
                                                    if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v4) != v0_1) {
                                                        v4.a = 0;
                                                        v4.b = 0;
                                                        v4.f = 8;
                                                        Object v12_7 = v13_1.b(v12_6, v4);
                                                        if (v12_7 != v0_1) {
                                                            return v12_7;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    return v15_10;
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return v15_2;
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return "未找到主界面";
                    }
                } else {
                }
            case 1:
                p14 = v4.c;
                p12 = ((String) v4.b);
                v13_12 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                v12_17 = v4.c;
                v13_9 = ((String) v4.b);
                v14_13 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                v12_17 = v4.c;
                v13_9 = ((String) v4.b);
                v14_13 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                v12_6 = ((String) v4.b);
                v13_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                v12_6 = ((String) v4.b);
                v13_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                v12_6 = ((String) v4.b);
                v13_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 7:
                v12_6 = ((String) v4.b);
                v13_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_1);
                return v15_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object p(com.yunke.repository.db.table.AppInstanceModel p41, int p42, kotlin.coroutines.Continuation p43)
    {
        String v2_1;
        if (!(p43 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$j)) {
            v2_1 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$j(this, p43);
        } else {
            v2_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$j) p43);
            void v3_11 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$j) p43).e;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$j) p43).e = (v3_11 - -2147483648);
            }
        }
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$j v6 = v2_1;
        void v3_9;
        String v1_30;
        void v3_7;
        void v4_5;
        void v3_3;
        String v1_1 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                void v4_10;
                kotlin.ResultKt.throwOnFailure(v1_1);
                void v0_1 = this.h();
                if (p41 == null) {
                    v4_10 = 0;
                } else {
                    v4_10 = p41.getIndex();
                }
                v6.a = v0_1;
                v1_30 = p42;
                v6.b = p42;
                v6.e = 1;
                v3_9 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_10, 0, v6, 2, 0);
                if (v3_9 != v2_2) {
                    v4_5 = v0_1;
                    if (((Boolean) v3_9).booleanValue()) {
                        v6.a = v4_5;
                        v6.b = v1_30;
                        v6.e = 2;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.m(v6) != v2_2) {
                            v3_7 = v1_30;
                            v6.a = v4_5;
                            v6.b = v3_7;
                            v6.e = 3;
                            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                v6.a = v4_5;
                                v6.b = v3_7;
                                v6.e = 4;
                                v1_1 = com.yunke.helper.script.growupnew.WeChatBaseUtilScript.a.b(v6);
                                if (v1_1 != v2_2) {
                                    if (((Boolean) v1_1).booleanValue()) {
                                        v6.a = v4_5;
                                        v6.b = v3_7;
                                        v6.e = 5;
                                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v6) != v2_2) {
                                            String v1_6 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "直播", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 2088958, 0);
                                            if ((v1_6 != null) && (v1_6.length() != 0)) {
                                                return "没找到直播";
                                            } else {
                                                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d = kotlin.ranges.RangesKt.random(new kotlin.ranges.IntRange(kotlin.ranges.RangesKt.coerceAtLeast((v3_7 - 2), 1), (v3_7 + 2)), kotlin.random.Random.Default);
                                                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.c = 0;
                                                v6.a = v4_5;
                                                v6.e = 6;
                                                if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(2000, v6) != v2_2) {
                                                    v3_3 = v4_5;
                                                    String v1_16 = com.yunke.helper.script.Script.a.n();
                                                    kotlin.ranges.IntRange v5_4 = new StringBuilder();
                                                    v5_4.append("查看数量");
                                                    v5_4.append(com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript.d);
                                                    com.yunke.util.j.a(v1_16, v5_4.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                    v6.a = v3_3;
                                                    v6.e = 7;
                                                    if (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a.l(v6) != v2_2) {
                                                        v6.a = 0;
                                                        v6.e = 8;
                                                        String v1_23 = v3_3.m(v6);
                                                        if (v1_23 != v2_2) {
                                                            return v1_23;
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        return "没有点击发现页";
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return "未找到主界面";
                    }
                } else {
                }
            case 1:
                void v3_8 = v6.b;
                v4_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v3_9 = v1_1;
                v1_30 = v3_8;
                break;
            case 2:
                v3_7 = v6.b;
                v4_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                v3_7 = v6.b;
                v4_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_7 = v6.b;
                v4_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_7 = v6.b;
                v4_5 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v1_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object q(String p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$k)) {
            v0_3 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$k(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$k) p15);
            com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_4 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$k) p15).e;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$k) p15).e = (v1_4 - -2147483648);
            }
        }
        Object v15_7;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_9;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v12;
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$k v4 = v0_3;
        Object v15_2 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_1 = v4.e;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v15_2);
            Object v15_6 = com.yunke.rpa.api.By.a.q("android.widget.ImageView").v("搜索").w0(1);
            v4.a = this;
            v4.b = p14;
            v4.e = 1;
            v15_2 = v15_6.l0(1000, v4);
            if (v15_2 != v0_1) {
                v12 = this;
                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_8 = ((com.yunke.rpa.uni.UiObject) v15_2);
                if (v1_8 == null) {
                    v15_7 = 0;
                    if (v15_7 != null) {
                        v4.a = 0;
                        v4.b = 0;
                        v4.e = 4;
                        v15_2 = v12.l(p14, v4);
                        if (v15_2 == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "没找到搜索";
                    }
                } else {
                    v4.a = v12;
                    v4.b = p14;
                    v4.e = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_8, 0, 0, v4, 3, 0) != v0_1) {
                        v1_9 = v12;
                        v4.a = v1_9;
                        v4.b = p14;
                        v4.e = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v4) != v0_1) {
                            v15_7 = kotlin.Unit.INSTANCE;
                            v12 = v1_9;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p14 = ((String) v4.b);
                com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v1_6 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_2);
                v12 = v1_6;
            } else {
                if (v1_1 == 2) {
                    p14 = ((String) v4.b);
                    v1_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v15_2);
                } else {
                    if (v1_1 == 3) {
                        p14 = ((String) v4.b);
                        v1_9 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v15_2);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v15_2);
                        }
                    }
                }
            }
        }
        if (((String) v15_2) == null) {
            return 0;
        } else {
            return "搜索失败";
        }
    }

    public final Object r(kotlin.coroutines.Continuation p30)
    {
        String v1_1;
        if (!(p30 instanceof com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$l)) {
            v1_1 = new com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$l(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$l) p30);
            com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript v2_2 = ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$l) p30).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.growupnew.WechatGrowHomeTJVideoScript$l) p30).c = (v2_2 - -2147483648);
            }
        }
        String v0_1 = v1_1.a;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.aiimg.ByAi v4_0 = v1_1.c;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v1_1.c = 1;
            if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) != v3_0) {
                v1_1.c = 2;
                v0_1 = com.yunke.helper.script.growupnew.WeChatBaseUtilScript.a.b(v1_1);
                if (v0_1 != v3_0) {
                    if (((Boolean) v0_1).booleanValue()) {
                        v1_1.c = 3;
                        if (com.yunke.helper.script.growupnew.TiktokBaseUtilScript.a.d(1000, v1_1) == v3_0) {
                            return v3_0;
                        }
                    } else {
                        return "没有点击发现页";
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_1);
                } else {
                    if (v4_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v0_1);
                    }
                }
            }
        }
        String v0_12 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "视频号", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 2088958, 0);
        if ((v0_12 != null) && (v0_12.length() != 0)) {
            return "没找到视频号";
        } else {
            return 0;
        }
    }
}
