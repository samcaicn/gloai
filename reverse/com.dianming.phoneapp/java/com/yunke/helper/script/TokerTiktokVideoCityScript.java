package com.yunke.helper.script;
public final class TokerTiktokVideoCityScript {
    private static long A;
    private static int B;
    private static String C;
    private static boolean D;
    public static final int E;
    public static final com.yunke.helper.script.TokerTiktokVideoCityScript a;
    private static int b;
    private static int c;
    private static final kotlin.Lazy d;
    private static final java.util.List e;
    private static com.yunke.repository.model.TiktokTaskConfigModel f;
    private static boolean g;
    private static java.util.List h;
    private static long i;
    private static java.util.List j;
    private static java.util.List k;
    private static int l;
    private static java.util.List m;
    private static String n;
    private static boolean o;
    private static boolean p;
    private static String q;
    private static final java.util.List r;
    private static final java.util.List s;
    private static String t;
    private static int u;
    private static String v;
    private static final kotlin.Lazy w;
    private static float x;
    private static String y;
    private static boolean z;

    static TokerTiktokVideoCityScript()
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.a = new com.yunke.helper.script.TokerTiktokVideoCityScript();
        com.yunke.helper.script.TokerTiktokVideoCityScript.d = kotlin.LazyKt.lazy(com.yunke.helper.script.TokerTiktokVideoCityScript$i.a);
        com.yunke.helper.script.TokerTiktokVideoCityScript.e = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.g = 1;
        com.yunke.helper.script.TokerTiktokVideoCityScript.h = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.j = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.k = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.m = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.n = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.q = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.r = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.s = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokVideoCityScript.t = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.v = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.w = kotlin.LazyKt.lazy(com.yunke.helper.script.TokerTiktokVideoCityScript$e.a);
        com.yunke.helper.script.TokerTiktokVideoCityScript.y = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.C = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.E = 8;
        return;
    }

    private TokerTiktokVideoCityScript()
    {
        return;
    }

    private final boolean A(int p7)
    {
        int v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        com.yunke.repository.model.TiktokTaskConfigModel v2 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_3 = 0;
        }
        String v1_0 = v1_3.getTodayFollowMax();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("最多拓客数量");
        v4_1.append(v1_0);
        v4_1.append("---当前数量");
        v4_1.append(p7);
        com.yunke.util.j.a(v0_1, v4_1.toString());
        com.yunke.helper.script.TokerTiktokVideoCityScript.l = p7;
        int v0_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v0_2 != 0) {
            v2 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
        }
        if (p7 < v2.getTodayFollowMax()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final int B()
    {
        int v1_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        int v2_0 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getExecuteFrequencyMin();
        com.yunke.repository.model.TiktokTaskConfigModel v4 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
        }
        return kotlin.random.Random.Default.nextInt(v1_1, (v2_0.getExecuteFrequencyMax() + 1));
    }

    private final String D(String p9, String p10, boolean p11)
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.helper.script.Script.a;
        long v1_12 = v0_0.n();
        long v2_5 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        com.yunke.repository.model.TiktokTaskConfigModel v3 = 0;
        if (v2_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_5 = 0;
        }
        long v2_0 = v2_5.getDirectMsgSwitch();
        String v5_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v5_0 = 0;
        }
        String v5_2 = v5_0.getCommentSwitch();
        int v6_2 = new StringBuilder();
        v6_2.append("getReplyContent directMsgSwitch=");
        v6_2.append(v2_0);
        v6_2.append("  commentSwitch=");
        v6_2.append(v5_2);
        v6_2.append(" ");
        com.yunke.util.j.a(v1_12, v6_2.toString());
        long v1_13 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v1_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_13 = 0;
        }
        if (v1_13.getDirectMsgAiSwitch() == 1) {
            long v1_17 = com.yunke.helper.script.TokerTiktokVideoCityScript.s;
            if (v1_17.size() > 0) {
                String v5_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.r;
                if (v5_4.size() == 0) {
                    v5_4.addAll(v1_17);
                }
            }
        } else {
            long v1_15 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v1_15 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_15 = 0;
            }
            if (v1_15.getCommentAiSwitch() == 1) {
            }
        }
        long v1_18 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v1_18 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_18 = 0;
        }
        String v9_1;
        if (v1_18.getDirectMsgSwitch() != 1) {
            long v1_25 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v1_25 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_25 = 0;
            }
            if (v1_25.getCommentSwitch() == 1) {
                long v1_27 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v1_27 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_27 = 0;
                }
                if (v1_27.getCommentAiSwitch() == 0) {
                    long v1_29 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v1_29 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v1_29 = 0;
                    }
                    if (v1_29.getComments().size() > 0) {
                        String v9_5 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                        if (v9_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                            v9_5 = 0;
                        }
                        String v9_6 = v9_5.getComments();
                        String v11_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                        if (v11_4 != null) {
                            v3 = v11_4;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        }
                        v9_1 = ((String) v9_6.get(kotlin.random.Random.Default.nextInt(0, v3.getComments().size())));
                        String v10_15 = com.yunke.helper.script.Script.a.n();
                        String v11_11 = new StringBuilder();
                        v11_11.append("getReplyContent text=");
                        v11_11.append(v9_1);
                        com.yunke.util.j.a(v10_15, v11_11.toString());
                        return v9_1;
                    }
                }
            }
            long v1_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v1_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_0 = 0;
            }
            if (v1_0.getDirectMsgAiSwitch() == 1) {
                long v1_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.r;
                if (v1_4.size() > 0) {
                    v9_1 = ((String) v1_4.get(0));
                    v1_4.remove(0);
                    v10_15 = com.yunke.helper.script.Script.a.n();
                    v11_11 = new StringBuilder();
                    v11_11.append("getReplyContent text=");
                    v11_11.append(v9_1);
                    com.yunke.util.j.a(v10_15, v11_11.toString());
                    return v9_1;
                }
            } else {
                long v1_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v1_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_2 = 0;
                }
                if (v1_2.getCommentAiSwitch() == 1) {
                }
            }
            long v1_5 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v1_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_5 = 0;
            }
            if (v1_5.getDirectMsgSwitch() != 1) {
                long v1_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v1_7 != 0) {
                    v3 = v1_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                if (v3.getCommentSwitch() != 1) {
                    v9_1 = "";
                    v10_15 = com.yunke.helper.script.Script.a.n();
                    v11_11 = new StringBuilder();
                    v11_11.append("getReplyContent text=");
                    v11_11.append(v9_1);
                    com.yunke.util.j.a(v10_15, v11_11.toString());
                    return v9_1;
                }
            }
            if (p11 != null) {
                this.y(p10, p9);
                com.yunke.rpa.api.By.a.P0(5000);
            }
            if (!com.yunke.helper.script.TokerTiktokVideoCityScript.D) {
                v9_1 = "";
            } else {
                v9_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.C;
            }
            if ((android.text.TextUtils.isEmpty(v9_1)) && (p11 == null)) {
                String v10_2 = System.currentTimeMillis();
                com.yunke.util.j.a(v0_0.n(), "getReplyContent 开始等待异步请求结果，最多等待30秒");
                while ((System.currentTimeMillis() - v10_2) < 30000) {
                    if (!this.l()) {
                        if (!com.yunke.helper.script.TokerTiktokVideoCityScript.D) {
                            com.yunke.rpa.api.By.a.P0(500);
                        } else {
                            v9_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.C;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待获取到内容成功");
                            break;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待过程中被中断");
                        break;
                    }
                }
                if (android.text.TextUtils.isEmpty(v9_1)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getReplyContent 等待30秒后仍未获取到内容");
                }
            }
        } else {
            long v1_20 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v1_20 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v1_20 = 0;
            }
            if (v1_20.getDirectMsgAiSwitch() != 0) {
            } else {
                long v1_22 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v1_22 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v1_22 = 0;
                }
                if (v1_22.getDirectMsgs().size() <= 0) {
                } else {
                    String v9_8 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v9_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v9_8 = 0;
                    }
                    String v9_9 = v9_8.getDirectMsgs();
                    String v11_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v11_7 != null) {
                        v3 = v11_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    }
                    v9_1 = ((String) v9_9.get(kotlin.random.Random.Default.nextInt(0, v3.getDirectMsgs().size())));
                }
            }
        }
        v10_15 = com.yunke.helper.script.Script.a.n();
        v11_11 = new StringBuilder();
        v11_11.append("getReplyContent text=");
        v11_11.append(v9_1);
        com.yunke.util.j.a(v10_15, v11_11.toString());
        return v9_1;
    }

    private final java.util.List E()
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.h;
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_0, 10));
        java.util.Iterator v0_1 = v0_0.iterator();
        while (v0_1.hasNext()) {
            String v2_1 = ((String) v0_1.next());
            com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v3_1 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v3_1.setKey(v2_1);
            v1_1.add(v3_1);
        }
        return v1_1;
    }

    private final String F()
    {
        String v9_4;
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        String v2_0 = 1;
        long v1_2 = com.yunke.rpa.uni.BySelector.Q(v0.q("LinearLayout").r(1).w("分享").w0(v2_0), 0, v2_0, 0);
        int v6_0 = com.yunke.helper.script.Script.a;
        void v7_0 = v6_0.n();
        if (v1_2 == 0) {
            v9_4 = 0;
        } else {
            v9_4 = 1;
        }
        String v10_0;
        if (v1_2 == 0) {
            v10_0 = 0;
        } else {
            v10_0 = v1_2.F();
        }
        long v1_9;
        if (v1_2 == 0) {
            v1_9 = 0;
        } else {
            v1_9 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_2, 0, 0, 2, 0));
        }
        String v14_0;
        int v12_5 = new StringBuilder();
        v12_5.append("shareNode ");
        v12_5.append(v9_4);
        v12_5.append("  desc=");
        v12_5.append(v10_0);
        v12_5.append(" click=");
        v12_5.append(v1_9);
        com.yunke.util.j.a(v7_0, v12_5.toString());
        v0.P0(1000);
        void v7_2 = this.a0("准备获取视频链接");
        v0.P0(1000);
        int v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").n0("复制链接").w0(v2_0), 0, v2_0, 0);
        String v13_2 = v6_0.n();
        if (v12_0 == 0) {
            v14_0 = 0;
        } else {
            v14_0 = 1;
        }
        int v15_0;
        if (v12_0 == 0) {
            v15_0 = 0;
        } else {
            v15_0 = v12_0.Q0();
        }
        String v9_9 = new StringBuilder();
        v9_9.append("copyLinkNode ");
        v9_9.append(v14_0);
        v9_9.append("  text=");
        v9_9.append(v15_0);
        com.yunke.util.j.a(v13_2, v9_9.toString());
        if (v12_0 == 0) {
            int v15_1;
            v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").n0("分享至").w0(v2_0), 0, v2_0, 0);
            String v13_4 = v6_0.n();
            if (v12_0 == 0) {
                v15_1 = 0;
            } else {
                v15_1 = 1;
            }
            StringBuilder v8_0;
            if (v12_0 == 0) {
                v8_0 = 0;
            } else {
                v8_0 = v12_0.Q0();
            }
            int v11_1 = new StringBuilder();
            v11_1.append("copyLinkNode1 ");
            v11_1.append(v15_1);
            v11_1.append("  text=");
            v11_1.append(v8_0);
            com.yunke.util.j.a(v13_4, v11_1.toString());
        }
        if (v12_0 == 0) {
            long v4_0;
            v12_0 = com.yunke.rpa.uni.BySelector.Q(v0.q("TextView").r0("分享到").w0(v2_0), 0, v2_0, 0);
            String v3_1 = v6_0.n();
            if (v12_0 == 0) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            StringBuilder v8_5;
            if (v12_0 == 0) {
                v8_5 = 0;
            } else {
                v8_5 = v12_0.Q0();
            }
            int v11_4 = new StringBuilder();
            v11_4.append("copyLinkNode1 ");
            v11_4.append(v4_0);
            v11_4.append("  text=");
            v11_4.append(v8_5);
            com.yunke.util.j.a(v3_1, v11_4.toString());
        }
        long v4_2 = "";
        if (!v7_2.l()) {
            StringBuilder v8_6;
            String v3_3 = v6_0.n();
            if (v12_0 == 0) {
                v8_6 = 0;
            } else {
                v8_6 = 1;
            }
            String v9_1;
            if (v12_0 == 0) {
                v9_1 = 0;
            } else {
                String v9_0 = v12_0.u0();
                if (v9_0 == null) {
                } else {
                    v9_1 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v9_0, 0, 0, 2, 0));
                }
            }
            int v11_7 = new StringBuilder();
            v11_7.append("copyLinkNode ");
            v11_7.append(v8_6);
            v11_7.append("  click=");
            v11_7.append(v9_1);
            com.yunke.util.j.a(v3_3, v11_7.toString());
            v0.P0(2500);
            long v1_5 = v0.q("TextView").o0("https").P(2000);
            String v3_5 = v6_0.n();
            if (v1_5 == 0) {
                v2_0 = 0;
            }
            int v6_1;
            if (v1_5 == 0) {
                v6_1 = 0;
            } else {
                v6_1 = v1_5.Q0();
            }
            StringBuilder v8_13 = new StringBuilder();
            v8_13.append("videoShareLinkNode!=null ");
            v8_13.append(v2_0);
            v8_13.append("  ");
            v8_13.append(v6_1);
            com.yunke.util.j.a(v3_5, v8_13.toString());
            if (v1_5 == 0) {
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                v0.P0(1000);
                return "";
            } else {
                long v1_7 = v1_5.Q0();
                if (v1_7 != 0) {
                    v4_2 = v1_7;
                }
                v0.P0(1500);
                com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
                return v4_2;
            }
        } else {
            return "";
        }
    }

    private final void G()
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.m.clear();
        String v0_3 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_3 = 0;
        }
        if (v0_3.getFilterExecutedSwitch() != 0) {
            String v0_2 = com.yunke.common.utils.b0.h("KEY_TIKTOK_LOOK_PERSON_CITY_HISTORY", "");
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                String v0_5 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_2, new com.yunke.helper.script.TokerTiktokVideoCityScript$getShowLookPersonList$historyList$1().getType()));
                if ((v0_5 != null) && (!v0_5.isEmpty())) {
                    if (v0_5.size() >= 1000) {
                        String v2_6 = (v0_5.size() / 2);
                        String v0_7 = v0_5.subList(v2_6, v0_5.size());
                        com.yunke.helper.script.TokerTiktokVideoCityScript.m.addAll(v0_7);
                        com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_CITY_HISTORY", com.blankj.utilcode.util.k0.v(v0_7));
                        String v1_2 = com.yunke.helper.script.Script.a.n();
                        String v0_8 = v0_7.size();
                        StringBuilder v3_8 = new StringBuilder();
                        v3_8.append("人员信息超过1000条，删除前");
                        v3_8.append(v2_6);
                        v3_8.append("条，保留");
                        v3_8.append(v0_8);
                        v3_8.append("条");
                        com.yunke.util.j.a(v1_2, v3_8.toString());
                    } else {
                        com.yunke.helper.script.TokerTiktokVideoCityScript.m.addAll(v0_5);
                        String v0_12 = com.yunke.helper.script.Script.a.n();
                        String v1_5 = com.yunke.helper.script.TokerTiktokVideoCityScript.m.size();
                        String v2_9 = new StringBuilder();
                        v2_9.append("取出保存的人员信息");
                        v2_9.append(v1_5);
                        com.yunke.util.j.a(v0_12, v2_9.toString());
                        return;
                    }
                }
                return;
            }
        }
        return;
    }

    private final void H()
    {
        String v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.e;
        v0_0.clear();
        String v1_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_4 = 0;
        }
        if (v1_4.getFilterExecutedSwitch() != 0) {
            StringBuilder v2_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
            String v1_3 = com.yunke.repository.db.AppDB.Companion.get(v2_0).getTiktokSendPrivateHistoryDao().getAllLookHistory();
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                StringBuilder v2_3 = new java.util.ArrayList();
                String v1_5 = v1_3.iterator();
                while (v1_5.hasNext()) {
                    v2_3.add(((com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel) v1_5.next()).getKey());
                }
                v0_0.addAll(v2_3);
                String v0_2 = com.yunke.helper.script.Script.a.n();
                String v1_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.e.size();
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("取出保存发送过私信的人");
                v2_5.append(v1_7);
                com.yunke.util.j.a(v0_2, v2_5.toString());
            }
        }
        return;
    }

    private final void I()
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.k.clear();
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v0_1 = com.yunke.repository.db.AppDB.Companion;
        android.app.Application v1_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
        android.app.Application v1_0 = v0_1.get(v1_2).getAppAvatarDao().queryAvatarPathByTiktokId();
        if ((v1_0 != null) && (!v1_0.isEmpty())) {
            if (v1_0.size() >= 500) {
                android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                v0_1.get(v1_1).getAppAvatarDao().delAll();
            } else {
                com.yunke.helper.script.TokerTiktokVideoCityScript.k.addAll(v1_0);
                return;
            }
        }
        return;
    }

    private final void J()
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.h.clear();
        com.yunke.helper.script.TokerTiktokVideoCityScript.j.clear();
        String v0_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_7 = 0;
        }
        if (v0_7.getFilterExecutedSwitch() != 0) {
            String v0_2 = com.yunke.repository.db.AppDB.Companion;
            String v1_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
            String v1_3 = v0_2.get(v1_0).getTiktokLocalityLookHistoryDao().getAllLookHistory();
            if ((v1_3 != null) && (!v1_3.isEmpty())) {
                if (v1_3.size() >= 500) {
                    String v1_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "mContext");
                    v0_2.get(v1_4).getTiktokLocalityLookHistoryDao().delAll();
                } else {
                    StringBuilder v2_2 = new java.util.ArrayList();
                    String v1_5 = v1_3.iterator();
                    while (v1_5.hasNext()) {
                        v2_2.add(((com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel) v1_5.next()).getKey());
                    }
                    com.yunke.helper.script.TokerTiktokVideoCityScript.h.addAll(v2_2);
                    String v0_9 = com.yunke.helper.script.Script.a.n();
                    String v1_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.h.size();
                    StringBuilder v2_4 = new StringBuilder();
                    v2_4.append("取出保存的视频信息");
                    v2_4.append(v1_7);
                    com.yunke.util.j.a(v0_9, v2_4.toString());
                    return;
                }
            }
        }
        return;
    }

    private final com.yunke.repository.db.table.TokerTiktokAvatarModel K(String p5)
    {
        Object v1 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && (!com.yunke.helper.script.TokerTiktokVideoCityScript.k.isEmpty())) {
            java.util.Iterator v0_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.k.iterator();
            while (v0_1.hasNext()) {
                Object v2_1 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v2_1).getTiktokId(), p5)) {
                    v1 = v2_1;
                    break;
                }
            }
            v1 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1);
        }
        return v1;
    }

    private final boolean L()
    {
        okhttp3.MediaType$Companion v12_1;
        com.yunke.rpa.api.By v1_1 = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        java.util.Date v2_0 = com.yunke.rpa.api.By.a;
        String v3_10 = com.yunke.rpa.uni.BySelector.Q(v2_0.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme"), 0, 1, 0);
        String v9_8 = com.yunke.helper.script.Script.a;
        String v10_4 = v9_8.n();
        String v11_5 = 0;
        if (v3_10 == null) {
            v12_1 = 0;
        } else {
            v12_1 = 1;
        }
        String v3_12;
        if (v3_10 == null) {
            v3_12 = 0;
        } else {
            String v3_11 = v3_10.u0();
            if (v3_11 == null) {
            } else {
                v3_12 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v3_11, 0, 0, 2, 0));
            }
        }
        int v6_15;
        okhttp3.MultipartBody$Part$Companion v14_10 = new StringBuilder();
        v14_10.append("mineNode!=null ");
        v14_10.append(v12_1);
        v14_10.append(" click=");
        v14_10.append(v3_12);
        com.yunke.util.j.a(v10_4, v14_10.toString());
        v2_0.P0(2500);
        void v0_1 = this.N();
        String v10_22 = v2_0.q("ImageView").w("用户头像").P(3000);
        java.util.Date v5_17 = v9_8.n();
        if (v10_22 == null) {
            v6_15 = 0;
        } else {
            v6_15 = 1;
        }
        String v13_34;
        if (v10_22 == null) {
            v13_34 = 0;
        } else {
            v13_34 = v10_22.l();
        }
        String v7_14 = new StringBuilder();
        v7_14.append("userAvatarNode!=null ");
        v7_14.append(v6_15);
        v7_14.append(" bounds=");
        v7_14.append(v13_34);
        com.yunke.util.j.a(v5_17, v7_14.toString());
        if (v10_22 == null) {
            java.util.Date v5_0;
            v10_22 = v2_0.q("ImageView").v("添加头像").P(3000);
            String v3_23 = v9_8.n();
            if (v10_22 == null) {
                v5_0 = 0;
            } else {
                v5_0 = 1;
            }
            String v7_0;
            if (v10_22 == null) {
                v7_0 = 0;
            } else {
                v7_0 = v10_22.l();
            }
            String v13_1 = new StringBuilder();
            v13_1.append("userAvatarNode!=null ");
            v13_1.append(v5_0);
            v13_1.append(" bounds=");
            v13_1.append(v7_0);
            v13_1.append(" 添加头像");
            com.yunke.util.j.a(v3_23, v13_1.toString());
        }
        if (v10_22 != null) {
            String v7_4;
            String v3_4 = com.yunke.rpa.uni.BySelector.G(v2_0.n(v10_22.l().right, v10_22.l().top, com.blankj.utilcode.util.g1.d(), v10_22.l().bottom).m("TextView"), 0, 1, 0);
            int v6_2 = v9_8.n();
            if (v3_4 == null) {
                v7_4 = 0;
            } else {
                v7_4 = 1;
            }
            StringBuilder v8_1;
            if (v3_4 == null) {
                v8_1 = 0;
            } else {
                v8_1 = Integer.valueOf(v3_4.size());
            }
            String v9_2 = new StringBuilder();
            v9_2.append("tvArray!=null ");
            v9_2.append(v7_4);
            v9_2.append(" size=");
            v9_2.append(v8_1);
            com.yunke.util.j.a(v6_2, v9_2.toString());
            if ((v3_4 != null) && (!v3_4.isEmpty())) {
                java.util.Date v2_5;
                java.util.Date v2_4 = v2_0.q("TextView").r0("抖音号：").w0(1).P(2000);
                String v9_3 = "";
                if (v2_4 == null) {
                    v2_5 = "";
                } else {
                    java.util.Date v2_6 = v2_4.Q0();
                    if ((v2_6.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v2_6, "抖音号", 0, 2, 0))) {
                        v2_5 = "";
                    } else {
                        java.util.Date v2_7 = v2_6.substring(4);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "this as java.lang.String).substring(startIndex)");
                        v2_5 = kotlin.text.StringsKt.trim(v2_7).toString();
                    }
                }
                String v13_5 = v3_4.size();
                String v15_1 = "";
                okhttp3.MultipartBody$Part$Companion v14_1 = 0;
                while (v14_1 < v13_5) {
                    if (!v0_1.l()) {
                        String v11_23 = com.yunke.helper.script.Script.a.n();
                        long v23_1 = v9_3;
                        String v9_59 = ((com.yunke.rpa.uni.UiObject) v3_4.get(v14_1)).Q0();
                        com.yunke.rpa.uni.UiObject v21_5 = v10_22;
                        String v10_32 = new StringBuilder();
                        com.yunke.repository.db.table.TokerTiktokAvatarModel v24_3 = v13_5;
                        v10_32.append("tvArray[");
                        v10_32.append(v14_1);
                        v10_32.append("] ");
                        v10_32.append(v9_59);
                        v10_32.append(" ");
                        com.yunke.util.j.a(v11_23, v10_32.toString());
                        if (v14_1 == null) {
                            v15_1 = ((com.yunke.rpa.uni.UiObject) v3_4.get(v14_1)).Q0();
                        } else {
                            if ((v14_1 == 1) && (android.text.TextUtils.isEmpty(v2_5))) {
                                v2_5 = ((com.yunke.rpa.uni.UiObject) v3_4.get(v14_1)).Q0();
                                if ((v2_5.length() > 0) && (kotlin.text.StringsKt.startsWith$default(v2_5, "抖音号", 0, 2, 0))) {
                                    java.util.Date v2_56 = v2_5.substring(4);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_56, "this as java.lang.String).substring(startIndex)");
                                    v2_5 = kotlin.text.StringsKt.trim(v2_56).toString();
                                }
                            }
                        }
                        v14_1++;
                        v10_22 = v21_5;
                        v9_3 = v23_1;
                        v13_5 = v24_3;
                        v11_5 = 0;
                    } else {
                        return v11_5;
                    }
                }
                String v9_7;
                long v23_0 = v9_3;
                com.yunke.rpa.uni.UiObject v21_0 = v10_22;
                v1_1.setNickName(v15_1);
                v1_1.setThirdUserId(v2_5);
                String v3_8 = v0_1.K(v2_5);
                int v6_8 = com.yunke.rpa.api.By.a;
                StringBuilder v8_6 = com.yunke.rpa.uni.BySelector.Q(v6_8.q("TextView").n0("获赞"), 0, 1, 0);
                okhttp3.MultipartBody$Part$Companion v14_4 = com.yunke.rpa.uni.BySelector.Q(v6_8.q("TextView").n0("朋友"), 0, 1, 0);
                java.util.Date v20_0 = v8_6;
                com.yunke.repository.db.table.TokerTiktokAvatarModel v24_0 = com.yunke.rpa.uni.BySelector.Q(v6_8.q("TextView").n0("关注"), 0, 1, 0);
                StringBuilder v8_12 = com.yunke.rpa.uni.BySelector.Q(v6_8.q("TextView").n0("粉丝"), 0, 1, 0);
                if (v20_0 == null) {
                    v9_7 = 0;
                } else {
                    String v9_6 = v20_0.u0();
                    if (v9_6 == null) {
                    } else {
                        v9_7 = v9_6.I(v6_8.q("TextView"));
                    }
                }
                String v10_3;
                if (v14_4 == null) {
                    v10_3 = 0;
                } else {
                    String v10_2 = v14_4.u0();
                    if (v10_2 == null) {
                    } else {
                        v10_3 = v10_2.I(v6_8.q("TextView"));
                    }
                }
                String v11_4;
                if (v24_0 == null) {
                    v11_4 = 0;
                } else {
                    String v11_3 = v24_0.u0();
                    if (v11_3 == null) {
                    } else {
                        v11_4 = v11_3.I(v6_8.q("TextView"));
                    }
                }
                StringBuilder v8_14;
                if (v8_12 == null) {
                    v8_14 = 0;
                } else {
                    StringBuilder v8_13 = v8_12.u0();
                    if (v8_13 == null) {
                    } else {
                        v8_14 = v8_13.I(v6_8.q("TextView"));
                    }
                }
                String v13_9;
                okhttp3.MultipartBody$Part$Companion v14_5;
                if (v9_7 == null) {
                    v13_9 = 0;
                    v14_5 = 2;
                } else {
                    v14_5 = 2;
                    if (v9_7.size() != 2) {
                        v13_9 = 0;
                    } else {
                        v13_9 = 0;
                        v1_1.setLike(String.valueOf(((com.yunke.rpa.uni.UiObject) v9_7.get(0)).getText()));
                    }
                }
                if ((v10_3 != null) && (v10_3.size() == v14_5)) {
                    v1_1.setFriends(String.valueOf(((com.yunke.rpa.uni.UiObject) v10_3.get(v13_9)).getText()));
                }
                if ((v11_4 != null) && (v11_4.size() == v14_5)) {
                    v1_1.setFollowing(String.valueOf(((com.yunke.rpa.uni.UiObject) v11_4.get(v13_9)).getText()));
                }
                if ((v8_14 != null) && (v8_14.size() == v14_5)) {
                    v1_1.setFollower(String.valueOf(((com.yunke.rpa.uni.UiObject) v8_14.get(v13_9)).getText()));
                }
                int v6_9;
                StringBuilder v8_20 = com.yunke.helper.script.Script.a.n();
                String v9_24 = v1_1.getLike();
                String v10_5 = v1_1.getFriends();
                String v11_6 = v1_1.getFollowing();
                String v13_11 = v1_1.getFollower();
                okhttp3.MultipartBody$Part$Companion v14_7 = new StringBuilder();
                v14_7.append("个人信息标签  ");
                v14_7.append(v9_24);
                v14_7.append("---");
                v14_7.append(v10_5);
                v14_7.append("--- ");
                v14_7.append(v11_6);
                v14_7.append("---");
                v14_7.append(v13_11);
                com.yunke.util.j.a(v8_20, v14_7.toString());
                StringBuilder v8_24 = v6_8.q("LinearLayout").V("com.ss.android.ugc.aweme:id/qno").P(3000);
                if (v8_24 == null) {
                    v6_9 = 0;
                } else {
                    v6_9 = v8_24.I(v6_8.q("TextView"));
                }
                if ((v6_9 != 0) && (v6_9.size() > 0)) {
                    StringBuilder v8_26 = v6_9.size();
                    String v11_7 = v23_0;
                    String v10_10 = 0;
                    while (v10_10 < v8_26) {
                        String v19_1;
                        int v18_1;
                        java.util.Date v20_2;
                        String v13_38 = String.valueOf(((com.yunke.rpa.uni.UiObject) v6_9.get(v10_10)).getText());
                        if (v10_10 != null) {
                            v18_1 = v6_9;
                            v19_1 = v8_26;
                            v20_2 = v10_10;
                            if (!kotlin.text.StringsKt.contains$default(v13_38, "添加", 0, 2, 0)) {
                                if (!android.text.TextUtils.isEmpty(v11_7)) {
                                    int v6_23 = new StringBuilder();
                                    v6_23.append(v11_7);
                                    v6_23.append(",");
                                    v6_23.append(v13_38);
                                    v11_7 = v6_23.toString();
                                } else {
                                    v11_7 = v13_38;
                                }
                            }
                        } else {
                            v18_1 = v6_9;
                            v19_1 = v8_26;
                            v20_2 = v10_10;
                            if (kotlin.text.StringsKt.contains$default(v13_38, "添加", 0, 2, 0)) {
                                v13_38 = v23_0;
                            }
                            v1_1.setSign(v13_38);
                        }
                        v10_10 = (v20_2 + 1);
                        v6_9 = v18_1;
                        v8_26 = v19_1;
                    }
                    String v11_8;
                    v1_1.setLabels(v11_7);
                    int v6_12 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v8_27 = v1_1.getLabels();
                    String v10_11 = v1_1.getSign();
                    if (v3_8 == null) {
                        v11_8 = 0;
                    } else {
                        v11_8 = 1;
                    }
                    String v13_14 = new StringBuilder();
                    v13_14.append("个人信息标签  ");
                    v13_14.append(v8_27);
                    v13_14.append("---");
                    v13_14.append(v10_11);
                    v13_14.append("---");
                    v13_14.append(v11_8);
                    com.yunke.util.j.a(v6_12, v13_14.toString());
                }
                if (!v0_1.l()) {
                    String v19_0;
                    java.util.Date v20_1;
                    if (v3_8 != null) {
                        v20_1 = "TextView";
                        v19_0 = " click=";
                        if (v3_8.getUrl().length() != 0) {
                            v1_1.setAvatar(v3_8.getUrl());
                        } else {
                            java.util.Date v2_14 = new java.io.File(v3_8.getImgPath());
                            java.util.Date v2_18 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v2_14.getName(), okhttp3.RequestBody.Companion.create(v2_14, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                            java.util.Date v5_12 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v8_33 = com.blankj.utilcode.util.k0.v(v2_18.body());
                            String v9_29 = new StringBuilder();
                            v9_29.append("uploadAvatar ");
                            v9_29.append(v8_33);
                            v9_29.append(" ");
                            com.yunke.util.j.a(v5_12, v9_29.toString());
                            if (v2_18.body() != null) {
                                String v7_11;
                                java.util.Date v2_20 = ((com.yunke.entity.YunkeDataEntity) v2_18.body());
                                if (v2_20 == null) {
                                    v7_11 = 0;
                                } else {
                                    java.util.Date v2_22 = ((com.yunke.common.net.entity.FileEntity) v2_20.getData());
                                    if (v2_22 == null) {
                                    } else {
                                        v7_11 = v2_22.getFilePath();
                                    }
                                }
                                String v9_30;
                                if (v7_11 != null) {
                                    v9_30 = v7_11;
                                } else {
                                    v9_30 = v23_0;
                                }
                                if (v9_30.length() > 0) {
                                    v1_1.setAvatar(v9_30);
                                    java.util.Date v5_14 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_14, "mContext");
                                    java.util.Date v2_26 = com.yunke.repository.db.AppDB.Companion.get(v5_14).getAppAvatarDao();
                                    v3_8.setUrl(v9_30);
                                    v3_8.setUploadTime(new java.util.Date());
                                    v2_26.updateAvatar(v3_8);
                                    v3_8.setUrl(v9_30);
                                    v3_8.setUploadTime(new java.util.Date());
                                    v0_1 = v0_1.r0(v3_8);
                                }
                            }
                        }
                    } else {
                        String v3_15 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                        v3_15.setTiktokId(v2_5);
                        v3_15.setCreateTime(new java.util.Date());
                        void v0_2 = v0_1.k0(0);
                        Thread.sleep(1000);
                        try {
                            String v9_33;
                            StringBuilder v8_42;
                            if (!com.yunke.helper.utils.k.f()) {
                                StringBuilder v8_41 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).h(com.yunke.helper.utils.k.f(), com.yunke.helper.UiApp.mContext);
                                v9_33 = v8_41;
                                v8_42 = com.yunke.rpa.capture.k.w(v8_41);
                            } else {
                                v8_42 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).g(com.yunke.helper.UiApp.mContext);
                                v9_33 = 0;
                            }
                        } catch (Exception) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取头像图片报错");
                            v9_33 = v8_42;
                            v8_42 = 0;
                        }
                        String v10_16 = com.yunke.rpa.api.By.a;
                        v10_16.P0(1500);
                        if (v8_42 == null) {
                            StringBuilder v8_47 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_47, "getInstance(UiApp.mConte…iceImgUrl(UiApp.mContext)");
                            com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v8_47);
                            v10_16.P0(1500);
                            v8_42 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v8_47);
                        }
                        String v9_37;
                        String v10_19 = com.yunke.helper.script.Script.a;
                        String v11_15 = v10_19.n();
                        if (v9_33 == null) {
                            v9_37 = 0;
                        } else {
                            v9_37 = 1;
                        }
                        String v13_20 = new StringBuilder();
                        v13_20.append("image!=null ");
                        v13_20.append(v9_37);
                        v13_20.append(" ");
                        com.yunke.util.j.a(v11_15, v13_20.toString());
                        v0_1 = v0_2.k0(1);
                        if ((v8_42 != null) && (v3_15.getTiktokId().length() > 0)) {
                            StringBuilder v8_49;
                            String v9_42 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                            String v13_22 = new StringBuilder();
                            v13_22.append(v9_42);
                            v13_22.append(java.io.File.separator);
                            v13_22.append("tiktok");
                            String v9_44 = v13_22.toString();
                            String v11_19 = v10_19.n();
                            String v13_23 = com.blankj.utilcode.util.h0.l(v9_44);
                            okhttp3.MultipartBody$Part$Companion v14_15 = new StringBuilder();
                            v14_15.append("ScreenCaptureManager xxxx=");
                            v14_15.append(v13_23);
                            v14_15.append(" rootBitmap!=null ");
                            v14_15.append(1);
                            com.yunke.util.j.a(v11_19, v14_15.toString());
                            String v13_28 = new StringBuilder();
                            v13_28.append(v2_5);
                            v13_28.append(".webp");
                            String v11_21 = new java.io.File(v9_44, v13_28.toString());
                            java.util.Date v2_34 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v8_42, v21_0.l().left, v21_0.l().top, v21_0.l().width(), v21_0.l().height()));
                            if (android.os.Build$VERSION.SDK_INT < 30) {
                                v8_49 = android.graphics.Bitmap$CompressFormat.WEBP;
                            } else {
                                v8_49 = com.yunke.helper.script.i.a();
                            }
                            java.util.Date v2_35 = com.blankj.utilcode.util.l0.u0(v2_34, v11_21, v8_49);
                            StringBuilder v8_50 = v10_19.n();
                            String v9_49 = new StringBuilder();
                            v9_49.append("ScreenCaptureManager saveAvatar ");
                            v9_49.append(v2_35);
                            com.yunke.util.j.a(v8_50, v9_49.toString());
                            if (v2_35 != null) {
                                java.util.Date v5_29;
                                java.util.Date v2_36 = v11_21.getAbsolutePath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_36, "avatarFile.absolutePath");
                                v3_15.setImgPath(v2_36);
                                java.util.Date v2_37 = com.yunke.repository.db.AppDB.Companion;
                                StringBuilder v8_52 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_52, "mContext");
                                v2_37.get(v8_52).getAppAvatarDao().insertAvatar(v3_15);
                                v0_1 = v0_1.g(v3_15);
                                int v18_0 = v10_19;
                                v19_0 = " click=";
                                v20_1 = "TextView";
                                java.util.Date v5_24 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v11_21.getName(), okhttp3.RequestBody.Companion.create(v11_21, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                StringBuilder v8_58 = v18_0.n();
                                String v9_55 = com.blankj.utilcode.util.k0.v(v5_24.body());
                                String v10_26 = new StringBuilder();
                                v10_26.append("uploadAvatar ");
                                v10_26.append(v9_55);
                                v10_26.append(" ");
                                com.yunke.util.j.a(v8_58, v10_26.toString());
                                java.util.Date v5_26 = ((com.yunke.entity.YunkeDataEntity) v5_24.body());
                                if (v5_26 == null) {
                                    v5_29 = 0;
                                } else {
                                    java.util.Date v5_28 = ((com.yunke.common.net.entity.FileEntity) v5_26.getData());
                                    if (v5_28 == null) {
                                    } else {
                                        v5_29 = v5_28.getFilePath();
                                    }
                                }
                                String v9_57;
                                if (v5_29 != null) {
                                    v9_57 = v5_29;
                                } else {
                                    v9_57 = v23_0;
                                }
                                java.util.Date v5_30 = v18_0.n();
                                StringBuilder v8_60 = new StringBuilder();
                                v8_60.append("uploadAvatar fileUrl ");
                                v8_60.append(v9_57);
                                v8_60.append(" ");
                                com.yunke.util.j.a(v5_30, v8_60.toString());
                                if (v9_57.length() <= 0) {
                                    java.util.Date v2_42 = v0_1.M();
                                    if (v2_42 != null) {
                                        v2_42.setExecuteUser(v1_1);
                                    }
                                    int v6_18;
                                    com.yunke.rpa.api.By v1_2 = com.yunke.rpa.api.By.a;
                                    java.util.Date v2_47 = com.yunke.rpa.uni.BySelector.Q(v1_2.R0("首页").d0("com.ss.android.ugc.aweme").m(v20_1), 0, 1, 0);
                                    String v3_20 = com.yunke.helper.script.Script.a.n();
                                    if (v2_47 == null) {
                                        v6_18 = 0;
                                    } else {
                                        v6_18 = 1;
                                    }
                                    StringBuilder v8_62;
                                    if (v2_47 == null) {
                                        v8_62 = 0;
                                    } else {
                                        java.util.Date v2_48 = v2_47.u0();
                                        if (v2_48 == null) {
                                        } else {
                                            v8_62 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v2_48, 0, 0, 2, 0));
                                        }
                                    }
                                    java.util.Date v2_51 = new StringBuilder();
                                    v2_51.append("homeNode!=null ");
                                    v2_51.append(v6_18);
                                    v2_51.append(v19_0);
                                    v2_51.append(v8_62);
                                    v2_51.append(" 返回首页");
                                    com.yunke.util.j.a(v3_20, v2_51.toString());
                                    v1_2.P0(2500);
                                    return 1;
                                } else {
                                    v1_1.setAvatar(v9_57);
                                    java.util.Date v5_32 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_32, "mContext");
                                    java.util.Date v2_39 = v2_37.get(v5_32).getAppAvatarDao();
                                    v3_15.setUrl(v9_57);
                                    v3_15.setUploadTime(new java.util.Date());
                                    v2_39.updateAvatar(v3_15);
                                    v3_15.setUrl(v9_57);
                                    v3_15.setUploadTime(new java.util.Date());
                                    v0_1 = v0_1.r0(v3_15);
                                }
                            }
                        }
                        v20_1 = "TextView";
                        v19_0 = " click=";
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

    private final com.yunke.repository.model.TokerLogModel M()
    {
        return ((com.yunke.repository.model.TokerLogModel) com.yunke.helper.script.TokerTiktokVideoCityScript.d.getValue());
    }

    private final void N()
    {
        com.yunke.rpa.api.By v1_0 = 0;
        while (!this.l()) {
            v1_0++;
            this.h0();
            com.yunke.rpa.api.By.a.P0(700);
            if (v1_0 >= 5) {
                break;
            }
        }
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        if ((v1_1.q("android.widget.SeekBar").w0(1).P(2000) != null) && (v1_1.R0("更换背景").w0(1).P(1500) != null)) {
            com.yunke.rpa.uni.UiObject v2_13 = v1_1.z("关闭").w0(1).P(1500);
            if (v2_13 != null) {
                if ((!v2_13.isEnabled()) || (!v2_13.isClickable())) {
                    com.yunke.rpa.uni.UiObject.s0(v2_13, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v2_13, 0, 0, 2, 0);
                }
                v1_1.P0(1500);
            }
        }
        return;
    }

    private final boolean O(int p1)
    {
        return 1;
    }

    private final boolean P()
    {
        int v0_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.j.size();
        String v1_3 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v1_3 = 0;
        }
        int v0_1;
        if (v0_2 < v1_3.getFollowMax()) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if (v0_1 == 0) {
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.j.size();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("未超过设定评论数");
            v3_1.append(v2_1);
            com.yunke.util.j.a(v1_1, v3_1.toString());
            return v0_1;
        } else {
            this.a0("超过设定评论碰撞数");
            return v0_1;
        }
    }

    private final boolean Q()
    {
        return 0;
    }

    private final boolean R()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_3 = v0_0.q("android.widget.Button").z("侧边栏").P(500);
        com.yunke.rpa.uni.UiObject v4_3 = v0_0.q("android.widget.ImageView").v("拍摄，按钮").P(500);
        int v0_3 = v0_0.q("android.widget.TextView").n0("首页").P(500);
        if ((v1_3 == null) || ((v4_3 == null) || (v0_3 == 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean S()
    {
        if (com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1), 0, 1, 0) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean T()
    {
        if (((System.currentTimeMillis() - com.yunke.helper.script.TokerTiktokVideoCityScript.i) - ((long) 20000)) <= ((long) (this.B() * 60000))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean U()
    {
        if (!this.S()) {
            int v2_0 = 0;
            while (v2_0 <= 10) {
                if (!this.S()) {
                    com.yunke.util.LogUtils.a.c("---开始返回视频列表页---");
                    com.yunke.rpa.api.By v3_2 = com.yunke.rpa.api.By.a;
                    com.yunke.rpa.api.By.h(v3_2, 0, 0, 2, 0);
                    v3_2.P0(2000);
                    v2_0++;
                } else {
                    com.yunke.util.LogUtils.a.c("----当前已经到达视频列表页-----");
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean V()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.O(v0_0.getLikeFrequency());
    }

    private final boolean W()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.O(v0_0.getMessageFrequency());
    }

    private final void X()
    {
        return;
    }

    private final void Y(com.yunke.repository.model.TokerExecuteVideoModel p18, com.yunke.repository.model.TokerContactsModel p19)
    {
        int v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        int v0_9;
        if (v0_0.getFollowMax() >= com.yunke.helper.script.TokerTiktokVideoCityScript.j.size()) {
            v0_9 = com.yunke.helper.script.TokerTiktokVideoCityScript.j.size();
        } else {
            int v0_10 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v0_10 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_10 = 0;
            }
            v0_9 = v0_10.getFollowMax();
        }
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.script.TokerTiktokVideoCityScript.n)) {
            com.yunke.repository.model.TiktokTaskConfigModel v3_6 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v3_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v3_6 = 0;
            }
            if (v3_6.getTodayMatch() > 0) {
                com.yunke.repository.model.TiktokTaskConfigModel v3_8 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v3_8 != null) {
                    v1_0 = v3_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                }
                v0_9 += v1_0.getTodayMatch();
            }
        }
        int v1_5 = new com.yunke.repository.model.TokerLogModel(0, 0, 0, 0, 15, 0);
        v1_5.setExecuteId(this.M().getExecuteId());
        v1_5.setExecuteUser(this.M().getExecuteUser());
        v1_5.setTodayMatch(v0_9);
        com.yunke.repository.model.TiktokTaskConfigModel v3_11 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v3_11.setUrl(p18.getUrl());
        v3_11.setAuthor(p18.getAuthor());
        v3_11.setTitle(p18.getTitle());
        v3_11.setShopType(p18.getShopType());
        v3_11.setShopName(p18.getShopName());
        v3_11.setShopPosition(p18.getShopPosition());
        v3_11.setShopDistance(p18.getShopDistance());
        v3_11.setShopDiscountActivities(p18.getShopDiscountActivities());
        v3_11.setLookCommentNumber(v0_9);
        v3_11.getCustomers().add(p19);
        v1_5.getVideos().add(v3_11);
        int v0_4 = com.yunke.common.net.d.witchNewWxz().q(v1_5).execute();
        String v2_1 = com.yunke.helper.script.Script.a.n();
        int v1_1 = com.blankj.utilcode.util.k0.v(v1_5);
        int v0_6 = com.yunke.util.GsonUtils.a.d(v0_4.body());
        com.yunke.repository.model.TiktokTaskConfigModel v3_3 = new StringBuilder();
        v3_3.append("提交单个记录task result ");
        v3_3.append(v1_1);
        v3_3.append("----");
        v3_3.append(v0_6);
        com.yunke.util.j.a(v2_1, v3_3.toString());
        return;
    }

    private final void Z(String p4, boolean p5)
    {
        android.app.Application v5_1;
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("---getResult--result:");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        if (!this.l()) {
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

    public static final synthetic void a(com.yunke.helper.script.TokerTiktokVideoCityScript p0, String p1)
    {
        p0.h(p1);
        return;
    }

    private final void a0(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.TokerTiktokVideoCityScript.A) > 1000) {
            com.yunke.helper.script.TokerTiktokVideoCityScript.A = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    public static final synthetic void b(com.yunke.helper.script.TokerTiktokVideoCityScript p0, String p1, int p2)
    {
        p0.w(p1, p2);
        return;
    }

    private final void b0()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_3 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_3);
        v2_1.append("任务");
        v0_1.j(v2_1.toString());
        return;
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.helper.script.TokerTiktokVideoCityScript.r;
    }

    private final boolean c0()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.O(v0_0.getReplyFrequency());
    }

    public static final synthetic java.util.List d()
    {
        return com.yunke.helper.script.TokerTiktokVideoCityScript.s;
    }

    private final void d0(String p5)
    {
        if (!com.yunke.helper.script.TokerTiktokVideoCityScript.j.contains(p5)) {
            com.yunke.helper.script.TokerTiktokVideoCityScript.j.add(p5);
            com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v0_1 = 0;
            }
            int v5_2 = ((((float) com.yunke.helper.script.TokerTiktokVideoCityScript.j.size()) / ((float) v0_1.getFollowMax())) * ((float) 100));
            com.yunke.helper.utils.WindowConsoleLogUtils v0_9 = com.yunke.helper.script.Script.a.n();
            String v1_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.j.size();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("查看过的评论添加");
            v2_1.append(v1_1);
            v2_1.append("---");
            v2_1.append(v5_2);
            com.yunke.util.j.a(v0_9, v2_1.toString());
            if (com.yunke.helper.script.TokerTiktokVideoCityScript.x != v5_2) {
                com.yunke.helper.script.TokerTiktokVideoCityScript.x = v5_2;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().i("", ((int) v5_2));
            } else {
                return;
            }
        }
        return;
    }

    public static final synthetic void e(String p0)
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.C = p0;
        return;
    }

    private final void e0(boolean p4)
    {
        if (com.yunke.helper.script.TokerTiktokVideoCityScript.m.size() > 0) {
            com.yunke.common.utils.b0.s("KEY_TIKTOK_LOOK_PERSON_CITY_HISTORY", com.blankj.utilcode.util.k0.v(com.yunke.helper.script.TokerTiktokVideoCityScript.m));
            String v4_1 = com.yunke.helper.script.Script.a.n();
            String v0_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.m.size();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("保存的人员信息");
            v1_1.append(v0_1);
            com.yunke.util.j.a(v4_1, v1_1.toString());
        }
        return;
    }

    public static final synthetic void f(boolean p0)
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.D = p0;
        return;
    }

    private final void f0(boolean p8)
    {
        if ((p8 != null) && (com.yunke.helper.script.TokerTiktokVideoCityScript.h.size() > 0)) {
            java.util.List v8_5 = com.yunke.helper.script.Script.a.n();
            int v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.h.size();
            kotlinx.coroutines.CoroutineScope v1_1 = new StringBuilder();
            v1_1.append("保存的视频信息");
            v1_1.append(v0_0);
            com.yunke.util.j.a(v8_5, v1_1.toString());
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.TokerTiktokVideoCityScript$h(this.E(), 0), 3, 0);
        }
        return;
    }

    private final void g(com.yunke.repository.db.table.TokerTiktokAvatarModel p1)
    {
        this.r0(p1);
        return;
    }

    private final void g0()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.api.By.M0(v0_0, 0, 0, 2, 0);
        v0_0.P0(1500);
        com.yunke.helper.script.TokerTiktokVideoCityScript.b = (com.yunke.helper.script.TokerTiktokVideoCityScript.b + 1);
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("checkVideo  videoMatcheCount=");
        v2_1.append(com.yunke.helper.script.TokerTiktokVideoCityScript.b);
        com.yunke.util.j.a(v0_2, v2_1.toString());
        return;
    }

    private final void h(String p2)
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.p = 1;
        if (p2 != null) {
            com.yunke.helper.script.TokerTiktokVideoCityScript.q = p2;
        }
        com.yunke.helper.script.Script.a.P(3);
        com.yunke.helper.task.data.z0.k(com.yunke.helper.script.TokerTiktokVideoCityScript.q);
        return;
    }

    private final void h0()
    {
        if (!this.l()) {
            int v6 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
            com.yunke.rpa.api.By.I0(com.yunke.rpa.api.By.a, (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) v6) * 4596373779694328218)), (com.blankj.utilcode.util.g1.d() / 2), v6, 1500, 0, 0, 64, 0);
            return;
        } else {
            return;
        }
    }

    private final boolean i(com.yunke.repository.model.TokerExecuteVideoModel p82)
    {
        void v0 = this;
        com.yunke.repository.model.TokerContactsModel v4_34 = "  timeState=";
        boolean v5_13 = "commentFrameArrayNode visibleToUser=";
        int v6_11 = "textList==";
        String v7_56 = "android.widget.TextView";
        String v8_26 = "androidx.compose.ui.platform.ComposeView";
        String v9_22 = "androidx.viewpager.widget.ViewPager";
        String v16_9 = ",";
        int v17_5 = "匹配下一个联系人";
        int v18_9 = " total=";
        com.yunke.helper.script.TokerTiktokVideoCityScript.c = 0;
        boolean v13_61 = this.M().getVideos().indexOf(p82);
        int v21_5 = "customerDataList followMax= ";
        String v14_35 = new java.util.ArrayList();
        com.yunke.helper.script.Script v23 = com.yunke.helper.script.Script.a;
        int v24_3 = "暂时没有更多了";
        int v15_21 = v23.n();
        String v25_1 = "去评论";
        com.yunke.rpa.uni.UiObject v2_63 = new StringBuilder();
        StringBuilder v26 = "android.widget.Button";
        v2_63.append("videos positon=");
        v2_63.append(v13_61);
        java.util.ListIterator v3_63 = " ";
        v2_63.append(" ");
        com.yunke.util.j.a(v15_21, v2_63.toString());
        com.yunke.rpa.uni.UiObject v2_73 = com.yunke.rpa.api.By.a;
        java.util.ArrayList v27_1 = "展开";
        int v28_3 = "已折叠部分评论";
        int v15_30 = v2_73.q("android.widget.HorizontalScrollView").P(2000);
        if (v15_30 != 0) {
            boolean v11_69 = v23.n();
            com.yunke.rpa.uni.UiObject v31 = v15_30;
            int v15_31 = v31.p();
            int v32_1 = "checkComment scrollForward=";
            java.util.ArrayList v12_46 = new StringBuilder();
            int v33_2 = v13_61;
            v12_46.append("进入评论获取横向标签");
            v12_46.append(v15_31);
            com.yunke.util.j.a(v11_69, v12_46.toString());
            if (v31.p() >= 2) {
                boolean v11_77 = v2_73.q("android.widget.ImageView").w("放大评论区").P(2000);
                if (v11_77) {
                    boolean v13_78 = v11_77.l().bottom;
                    long v29_0 = v11_77;
                    com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.uni.BySelector.G(v2_73.n(0, v11_77.l().top, v11_77.l().left, ((v13_78 - v11_77.l().top) + v13_78)).m("TextView"), 0, 1, 0);
                    boolean v11_5 = v23.n();
                    int v15_4 = v29_0.l().top;
                    boolean v13_10 = v29_0.l().bottom;
                    long v29_2 = "TextView";
                    java.util.ArrayList v12_2 = new StringBuilder();
                    int v30_3 = v14_35;
                    v12_2.append("进入评论");
                    v12_2.append(v15_4);
                    v12_2.append("--");
                    v12_2.append(v13_10);
                    com.yunke.util.j.a(v11_5, v12_2.toString());
                    if ((v2_4 != null) && (!v2_4.isEmpty())) {
                        if (v2_4.size() > 2) {
                            p82.setShopType(((com.yunke.rpa.uni.UiObject) v2_4.get(0)).Q0());
                            p82.setShopName(((com.yunke.rpa.uni.UiObject) v2_4.get(1)).Q0());
                        }
                        int v15_10;
                        String v14_12 = "";
                        if (v2_4.size() != 4) {
                            if (v2_4.size() != 5) {
                                v15_10 = "";
                            } else {
                                p82.setShopDiscountActivities(((com.yunke.rpa.uni.UiObject) v2_4.get(2)).Q0());
                                v15_10 = ((com.yunke.rpa.uni.UiObject) v2_4.get(3)).Q0();
                            }
                        } else {
                            v15_10 = ((com.yunke.rpa.uni.UiObject) v2_4.get(2)).Q0();
                        }
                        if ((!android.text.TextUtils.isEmpty(p82.getShopType())) || (!kotlin.jvm.internal.Intrinsics.areEqual(p82.getShopType(), "预约"))) {
                            boolean v11_44 = 0;
                            if ((!android.text.TextUtils.isEmpty(v15_10)) && (!kotlin.text.StringsKt.contains$default(v15_10, "附近", 0, 2, 0))) {
                                p82.setShopPosition(v15_10);
                            }
                            String v10_27 = v2_4.size();
                            java.util.ArrayList v12_32 = 0;
                            while (v12_32 < v10_27) {
                                if (!this.l()) {
                                    boolean v11_49 = com.yunke.helper.script.Script.a.n();
                                    boolean v13_52 = ((com.yunke.rpa.uni.UiObject) v2_4.get(v12_32)).Q0();
                                    int v15_16 = new StringBuilder();
                                    v15_16.append("进入评论[");
                                    v15_16.append(v12_32);
                                    v15_16.append("] ");
                                    v15_16.append(v13_52);
                                    v15_16.append(" ");
                                    com.yunke.util.j.a(v11_49, v15_16.toString());
                                    v12_32++;
                                    v11_44 = 0;
                                } else {
                                    return v11_44;
                                }
                            }
                            String v1_43 = 0;
                            while (!v0.l()) {
                                if (!v0.P()) {
                                    if (!v0.T()) {
                                        int v15_17;
                                        com.yunke.rpa.uni.UiObject v2_48 = com.yunke.rpa.api.By.a;
                                        String v10_33 = v2_48.q("androidx.recyclerview.widget.RecyclerView").P(1000);
                                        boolean v13_54 = com.yunke.helper.script.Script.a.n();
                                        if (v10_33 == null) {
                                            v15_17 = 0;
                                        } else {
                                            v15_17 = 1;
                                        }
                                        boolean v11_53 = new StringBuilder();
                                        v11_53.append("commentRvNode!=null ");
                                        v11_53.append(v15_17);
                                        v11_53.append(v3_63);
                                        com.yunke.util.j.a(v13_54, v11_53.toString());
                                        if (v10_33 == null) {
                                            com.yunke.rpa.uni.UiObject v2_52;
                                            com.yunke.rpa.uni.UiObject v2_51 = com.yunke.rpa.uni.BySelector.G(v2_48.q(v9_22).w0(1), 0, 1, 0);
                                            if (v2_51 == null) {
                                                v2_52 = 0;
                                            } else {
                                                String v10_35;
                                                com.yunke.rpa.uni.UiObject v2_53 = v2_51.iterator();
                                                if (v2_53.hasNext()) {
                                                    v10_35 = v2_53.next();
                                                    if (v2_53.hasNext()) {
                                                        boolean v11_60 = ((com.yunke.rpa.uni.UiObject) v10_35).l().top;
                                                        do {
                                                            java.util.ArrayList v12_35 = v2_53.next();
                                                            boolean v13_60 = ((com.yunke.rpa.uni.UiObject) v12_35).l().top;
                                                            if (v11_60 < v13_60) {
                                                                v10_35 = v12_35;
                                                                v11_60 = v13_60;
                                                            }
                                                        } while(v2_53.hasNext());
                                                    }
                                                } else {
                                                    v10_35 = 0;
                                                }
                                                v2_52 = ((com.yunke.rpa.uni.UiObject) v10_35);
                                            }
                                            boolean v11_61;
                                            String v10_37 = com.yunke.helper.script.Script.a.n();
                                            if (v2_52 == null) {
                                                v11_61 = 0;
                                            } else {
                                                v11_61 = 1;
                                            }
                                            java.util.ArrayList v12_38 = new StringBuilder();
                                            v12_38.append("ViewPager=commentRvNode!=null ");
                                            v12_38.append(v11_61);
                                            v12_38.append(v3_63);
                                            com.yunke.util.j.a(v10_37, v12_38.toString());
                                            v10_33 = v2_52;
                                        }
                                        if (v10_33 != null) {
                                            com.yunke.rpa.uni.UiObject v2_59;
                                            com.yunke.rpa.uni.UiObject v2_55 = com.yunke.rpa.api.By.a;
                                            boolean v11_66 = v10_33.N(v2_55.q(v8_26).j(v10_33.l()).w0(1));
                                            if (!v11_66) {
                                                v2_59 = 0;
                                            } else {
                                                com.yunke.rpa.uni.UiObject v2_58 = v11_66.I(v2_55.O0(1).w0(1));
                                                if (v2_58 == null) {
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v2_60 = v2_58.iterator();
                                                    while (v2_60.hasNext()) {
                                                        java.util.ArrayList v12_41 = v2_60.next();
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v12_41).r(), v9_22)) {
                                                        }
                                                        v2_59 = ((com.yunke.rpa.uni.UiObject) v12_41);
                                                    }
                                                    v12_41 = 0;
                                                }
                                            }
                                            java.util.ArrayList v12_43;
                                            if (v2_59 == null) {
                                                v12_43 = kotlin.collections.CollectionsKt.emptyList();
                                            } else {
                                                java.util.ArrayList v12_42 = v2_59.q();
                                                if (v12_42 == null) {
                                                } else {
                                                    v12_43 = kotlin.collections.CollectionsKt.filterNotNull(v12_42);
                                                    if (v12_43 == null) {
                                                    }
                                                }
                                            }
                                            boolean v11_67;
                                            boolean v13_67 = com.yunke.helper.script.Script.a;
                                            int v15_20 = v13_67.n();
                                            if (!v11_66) {
                                                v11_67 = 0;
                                            } else {
                                                v11_67 = 1;
                                            }
                                            String v9_24;
                                            String v35_0;
                                            String v34 = v1_43;
                                            String v1_50 = v12_43.size();
                                            if (v2_59 == null) {
                                                v35_0 = v9_22;
                                                v9_24 = 0;
                                            } else {
                                                v35_0 = v9_22;
                                                v9_24 = v2_59.r();
                                            }
                                            boolean v13_72;
                                            String v36_8 = v13_67;
                                            boolean v13_69 = new StringBuilder();
                                            String v37 = v14_12;
                                            v13_69.append("commentFrameArrayScrollable composeContainer=");
                                            v13_69.append(v11_67);
                                            v13_69.append(" size=");
                                            v13_69.append(v1_50);
                                            v13_69.append(" className=");
                                            v13_69.append(v9_24);
                                            com.yunke.util.j.a(v15_20, v13_69.toString());
                                            String v1_53 = com.yunke.rpa.api.By.a;
                                            String v9_29 = v10_33.I(v1_53.q("FrameLayout").j(v10_33.l()).w0(1));
                                            boolean v13_71 = v36_8.n();
                                            String v14_37 = v9_29.size();
                                            int v15_24 = new StringBuilder();
                                            String v38_12 = v2_59;
                                            v15_24.append("commentFrameArrayNode ");
                                            v15_24.append(v14_37);
                                            v15_24.append(v3_63);
                                            com.yunke.util.j.a(v13_71, v15_24.toString());
                                            String v1_30 = v10_33.I(v1_53.q(v8_26).j(v10_33.l()).w0(1));
                                            com.yunke.rpa.uni.UiObject v2_67 = v36_8.n();
                                            if (v1_30 == null) {
                                                v13_72 = 0;
                                            } else {
                                                v13_72 = Integer.valueOf(v1_30.size());
                                            }
                                            String v14_11;
                                            String v1_15;
                                            int v22_2;
                                            boolean v11_14;
                                            Object v60_0;
                                            java.util.ListIterator v3_38;
                                            java.util.ArrayList v12_21;
                                            int v6_0;
                                            String v10_10;
                                            com.yunke.rpa.uni.UiObject v2_27;
                                            String v9_6;
                                            StringBuilder v49;
                                            boolean v5_19;
                                            boolean v13_1;
                                            String v25_0;
                                            java.util.ArrayList v27_0;
                                            String v14_39 = new StringBuilder();
                                            v14_39.append("commentFrameArrayNodeNew找到内容");
                                            v14_39.append(v13_72);
                                            com.yunke.util.j.a(v2_67, v14_39.toString());
                                            boolean v13_2 = "checkComment forIndex=";
                                            String v14_33 = "tiktokContactsModel ";
                                            com.yunke.rpa.uni.UiObject v2_12 = "checkComment time=";
                                            String v40 = v8_26;
                                            String v41_1 = v12_43;
                                            int v42 = v9_29;
                                            String v43 = v3_63;
                                            java.util.ListIterator v3_66 = "checkComment11 scrollForward=";
                                            java.util.List v45_1 = v10_33;
                                            if (!v12_43.isEmpty()) {
                                                v60_0 = v6_11;
                                                v49 = v7_56;
                                                String v10_0 = "tiktokContactsModel ";
                                                String v80 = v17_5;
                                                String v79 = v18_9;
                                                String v78 = v21_5;
                                                String v77 = v24_3;
                                                String v72_1 = v25_1;
                                                String v14_3 = v29_2;
                                                v6_0 = v30_3;
                                                boolean v11_2 = v33_2;
                                                String v1_2 = " size=";
                                                String v7_0 = "checkComment11 scrollForward=";
                                                int v17_3 = v4_34;
                                                v25_0 = v5_13;
                                                boolean v5_6 = v28_3;
                                                com.yunke.repository.model.TokerContactsModel v4_5 = v32_1;
                                                int v28_1 = "checkComment time=";
                                                v27_0 = v16_9;
                                                String v71_1 = v27_1;
                                                com.yunke.util.j.a(v36_8.n(), "commentFrameArrayScrollable进入");
                                                com.yunke.rpa.uni.UiObject v2_72 = com.yunke.helper.script.TokerTiktokVideoCityScript.c;
                                                com.yunke.helper.script.TokerTiktokVideoCityScript.c = (v41_1.size() + v2_72);
                                                java.util.ListIterator v3_2 = v41_1.size();
                                                String v16_1 = v2_72;
                                                com.yunke.rpa.uni.UiObject v2_0 = 0;
                                                int v18_0 = 0;
                                                while (v2_0 < v3_2) {
                                                    if (!v0.l()) {
                                                        com.yunke.rpa.api.By v47_0;
                                                        int v32_0;
                                                        String v50_0;
                                                        boolean v11_1;
                                                        int v17_2;
                                                        StringBuilder v48_0;
                                                        long v29_1;
                                                        String v16_0;
                                                        boolean v46_0;
                                                        int v33_0;
                                                        int v21_7 = v3_2;
                                                        java.util.ListIterator v3_1 = (v16_1 + 1);
                                                        String v70_1 = v5_6;
                                                        boolean v5_23 = ((com.yunke.rpa.uni.UiObject) v41_1.get(v2_0));
                                                        if (v5_23.R0()) {
                                                            v32_0 = v4_5;
                                                            v29_1 = v14_3;
                                                            v16_0 = v2_0;
                                                            com.yunke.rpa.uni.UiObject v2_76 = v5_23.I(com.yunke.rpa.api.By.a.q(v49).w0(1));
                                                            com.yunke.repository.model.TokerContactsModel v4_39 = com.yunke.helper.script.Script.a.n();
                                                            int v18_12 = v5_23;
                                                            boolean v5_24 = v2_76.size();
                                                            String v14_42 = new StringBuilder();
                                                            v46_0 = v1_2;
                                                            String v1_57 = v60_0;
                                                            v14_42.append(v1_57);
                                                            v14_42.append(v5_24);
                                                            com.yunke.util.j.a(v4_39, v14_42.toString());
                                                            if ((!v2_76.isEmpty()) && (v2_76.size() > 2)) {
                                                                String v1_59;
                                                                com.yunke.repository.model.TokerContactsModel v4_42 = new kotlin.jvm.functions.Function1[2];
                                                                v4_42[0] = com.yunke.helper.script.TokerTiktokVideoCityScript$a.a;
                                                                v4_42[1] = com.yunke.helper.script.TokerTiktokVideoCityScript$b.a;
                                                                com.yunke.repository.model.TokerContactsModel v4_44 = kotlin.collections.CollectionsKt.sortedWith(v2_76, kotlin.comparisons.ComparisonsKt.compareBy(v4_42));
                                                                boolean v5_29 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v4_44));
                                                                v60_0 = v1_57;
                                                                int v24_4 = v0.p(v2_76);
                                                                if (v4_44.size() <= 2) {
                                                                    v1_59 = 0;
                                                                } else {
                                                                    v1_59 = ((com.yunke.rpa.uni.UiObject) v4_44.get(1));
                                                                }
                                                                com.yunke.rpa.uni.UiObject v2_79;
                                                                if (!v5_29) {
                                                                    v2_79 = v37;
                                                                } else {
                                                                    v2_79 = v5_29.Q0();
                                                                    if (v2_79 == null) {
                                                                    }
                                                                }
                                                                String v1_61;
                                                                if (v1_59 == null) {
                                                                    v1_61 = v37;
                                                                } else {
                                                                    v1_61 = v1_59.Q0();
                                                                    if (v1_61 == null) {
                                                                    }
                                                                }
                                                                com.yunke.repository.model.TokerContactsModel v4_1;
                                                                if (v24_4 == 0) {
                                                                    v4_1 = v37;
                                                                } else {
                                                                    v4_1 = v24_4.Q0();
                                                                    if (v4_1 == null) {
                                                                    }
                                                                }
                                                                boolean v5_31 = kotlin.collections.CollectionsKt.listOf(new String[] {v2_79, v1_61, v4_1}));
                                                                String v14_46 = new java.util.ArrayList();
                                                                boolean v5_3 = v5_31.iterator();
                                                                while (v5_3.hasNext()) {
                                                                    int v24_1 = v5_3;
                                                                    boolean v5_2 = v24_1.next();
                                                                    if (((String) v5_2).length() > 0) {
                                                                        v14_46.add(v5_2);
                                                                    }
                                                                    v5_3 = v24_1;
                                                                }
                                                                boolean v5_32 = kotlin.collections.CollectionsKt.joinToString$default(v14_46, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                v0 = v0.d0(v5_32);
                                                                int v24_6 = com.yunke.helper.script.Script.a;
                                                                String v14_48 = v24_6.n();
                                                                v47_0 = v13_2;
                                                                boolean v13_75 = v18_12.R0();
                                                                v33_0 = v11_2;
                                                                v48_0 = v7_0;
                                                                String v7_60 = new StringBuilder();
                                                                v50_0 = v10_0;
                                                                v7_60.append("commentFrameArrayScrollable visibleToUser=");
                                                                v7_60.append(v13_75);
                                                                v7_60.append(" desc=");
                                                                v7_60.append(v5_32);
                                                                v7_60.append("--number");
                                                                v7_60.append(v3_1);
                                                                v7_60.append("----commentMatcheCount");
                                                                v7_60.append(com.yunke.helper.script.TokerTiktokVideoCityScript.c);
                                                                com.yunke.util.j.a(v14_48, v7_60.toString());
                                                                boolean v5_34 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                if (!v5_34) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                    v5_34 = 0;
                                                                }
                                                                boolean v5_36 = v0.m(v5_34.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v4_1));
                                                                String v7_63 = v24_6.n();
                                                                String v10_42 = new StringBuilder();
                                                                v11_1 = v28_1;
                                                                v10_42.append(v11_1);
                                                                v10_42.append(v4_1);
                                                                v13_1 = v17_3;
                                                                v10_42.append(v13_1);
                                                                v10_42.append(v5_36);
                                                                com.yunke.util.j.a(v7_63, v10_42.toString());
                                                                if (!v5_36) {
                                                                    v17_2 = v3_1;
                                                                } else {
                                                                    boolean v5_37 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                    if (!v5_37) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v5_37 = 0;
                                                                    }
                                                                    boolean v5_38 = v5_37.getKeywords();
                                                                    String v7_65 = new java.util.ArrayList();
                                                                    boolean v5_1 = v5_38.iterator();
                                                                    while (v5_1.hasNext()) {
                                                                        int v17_1;
                                                                        int v24_0;
                                                                        int v28_0;
                                                                        String v10_49 = v5_1.next();
                                                                        String v14_53 = ((String) v10_49);
                                                                        if (v14_53.length() <= 0) {
                                                                            v17_1 = v3_1;
                                                                            v24_0 = v4_1;
                                                                            v28_0 = v5_1;
                                                                        } else {
                                                                            v17_1 = v3_1;
                                                                            v24_0 = v4_1;
                                                                            v28_0 = v5_1;
                                                                            if (kotlin.text.StringsKt.contains$default(v1_61, v14_53, 0, 2, 0)) {
                                                                                v7_65.add(v10_49);
                                                                            }
                                                                        }
                                                                        v3_1 = v17_1;
                                                                        v4_1 = v24_0;
                                                                        v5_1 = v28_0;
                                                                    }
                                                                    v17_2 = v3_1;
                                                                    int v24_7 = v4_1;
                                                                    if (!v7_65.isEmpty()) {
                                                                        java.util.ListIterator v3_72 = kotlin.collections.CollectionsKt.joinToString$default(v7_65, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_61, com.yunke.helper.script.TokerTiktokVideoCityScript.y)) {
                                                                            com.yunke.helper.script.TokerTiktokVideoCityScript.y = v1_61;
                                                                            com.yunke.repository.model.TokerContactsModel v4_48 = new StringBuilder();
                                                                            v4_48.append("匹配到筛选词 ");
                                                                            v4_48.append(v3_72);
                                                                            v0 = v0.a0(v4_48.toString());
                                                                        }
                                                                        java.util.ListIterator v3_75 = v6_0.listIterator(v6_0.size());
                                                                        while (v3_75.hasPrevious()) {
                                                                            com.yunke.repository.model.TokerContactsModel v4_50 = v3_75.previous();
                                                                            boolean v5_40 = ((com.yunke.repository.model.TokerContactsModel) v4_50);
                                                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_40.getNickName(), v2_79)) && (kotlin.jvm.internal.Intrinsics.areEqual(v5_40.getComment(), v1_61))) {
                                                                            }
                                                                            if (((com.yunke.repository.model.TokerContactsModel) v4_50) == null) {
                                                                                java.util.ListIterator v55_5 = v1_61;
                                                                                com.yunke.rpa.uni.UiObject v54_5 = v2_79;
                                                                                com.yunke.rpa.uni.UiObject v2_74 = v16_0;
                                                                                int v52_6 = v18_12;
                                                                                String v56_3 = v24_7;
                                                                                com.yunke.repository.model.TokerContactsModel v4_53;
                                                                                int v15_32;
                                                                                if (v52_6 == 0) {
                                                                                    v11_14 = v33_0;
                                                                                    com.yunke.repository.model.TokerContactsModel v4_52 = v38_12;
                                                                                    String v1_62 = com.yunke.helper.script.Script.a;
                                                                                    java.util.ListIterator v3_76 = v1_62.n();
                                                                                    boolean v5_43 = v41_1.size();
                                                                                    String v7_69 = new StringBuilder();
                                                                                    v7_69.append(v47_0);
                                                                                    v7_69.append(v2_74);
                                                                                    v7_69.append(v46_0);
                                                                                    v7_69.append(v5_43);
                                                                                    com.yunke.util.j.a(v3_76, v7_69.toString());
                                                                                    if (v2_74 != (v41_1.size() - 1)) {
                                                                                        v4_53 = v32_0;
                                                                                        v15_32 = v34;
                                                                                    } else {
                                                                                        com.yunke.rpa.uni.UiObject v2_80;
                                                                                        String v1_63 = v1_62.n();
                                                                                        if (v4_52 == null) {
                                                                                            v2_80 = 0;
                                                                                        } else {
                                                                                            v2_80 = com.yunke.rpa.uni.UiObject.E0(v4_52, 0, 0, 2, 0);
                                                                                        }
                                                                                        java.util.ListIterator v3_81 = new StringBuilder();
                                                                                        v4_53 = v32_0;
                                                                                        v3_81.append(v4_53);
                                                                                        v3_81.append(v2_80);
                                                                                        com.yunke.util.j.a(v1_63, v3_81.toString());
                                                                                        v15_32 = 1;
                                                                                    }
                                                                                } else {
                                                                                    String v1_64 = com.yunke.helper.script.TokerTiktokVideoScript.a.m(v52_6, p82.getTitle(), v54_5, v55_5, v56_3);
                                                                                    if (!v0.l()) {
                                                                                        com.yunke.repository.model.TokerContactsModel v4_54;
                                                                                        com.yunke.rpa.uni.UiObject v2_83 = com.yunke.helper.script.Script.a;
                                                                                        java.util.ListIterator v3_82 = v2_83.n();
                                                                                        if (v1_64 != null) {
                                                                                            v4_54 = 0;
                                                                                        } else {
                                                                                            v4_54 = 1;
                                                                                        }
                                                                                        boolean v5_46 = new StringBuilder();
                                                                                        v5_46.append(v50_0);
                                                                                        v5_46.append(v4_54);
                                                                                        com.yunke.util.j.a(v3_82, v5_46.toString());
                                                                                        if (v1_64 != null) {
                                                                                            com.yunke.repository.model.TokerContactsModel v4_56 = v38_12;
                                                                                            String v7_70 = v48_0;
                                                                                            if (v1_64.getCustomerType() != 0) {
                                                                                                v11_14 = v33_0;
                                                                                            } else {
                                                                                                v11_14 = v33_0;
                                                                                                ((com.yunke.repository.model.TokerExecuteVideoModel) v0.M().getVideos().get(v11_14)).getCustomers().add(v1_64);
                                                                                                v0 = v0.Y(((com.yunke.repository.model.TokerExecuteVideoModel) v0.M().getVideos().get(v11_14)), v1_64);
                                                                                            }
                                                                                            com.yunke.rpa.uni.UiObject v2_84;
                                                                                            v6_0.add(v1_64);
                                                                                            String v1_65 = v2_83.n();
                                                                                            if (v4_56 == null) {
                                                                                                v2_84 = 0;
                                                                                            } else {
                                                                                                v2_84 = com.yunke.rpa.uni.UiObject.E0(v4_56, 0, 0, 2, 0);
                                                                                            }
                                                                                            java.util.ListIterator v3_95 = new StringBuilder();
                                                                                            v3_95.append(v7_70);
                                                                                            v3_95.append(v2_84);
                                                                                            com.yunke.util.j.a(v1_65, v3_95.toString());
                                                                                        } else {
                                                                                            if (com.yunke.helper.script.TokerTiktokVideoCityScript.z) {
                                                                                                com.yunke.rpa.uni.UiObject v2_86;
                                                                                                String v1_67 = v2_83.n();
                                                                                                if (v38_12 == null) {
                                                                                                    v2_86 = 0;
                                                                                                } else {
                                                                                                    v2_86 = com.yunke.rpa.uni.UiObject.E0(v38_12, 0, 0, 2, 0);
                                                                                                }
                                                                                                java.util.ListIterator v3_98 = new StringBuilder();
                                                                                                v3_98.append(v48_0);
                                                                                                v3_98.append(v2_86);
                                                                                                com.yunke.util.j.a(v1_67, v3_98.toString());
                                                                                                v11_14 = v33_0;
                                                                                            } else {
                                                                                                return 0;
                                                                                            }
                                                                                        }
                                                                                        v4_53 = v32_0;
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                }
                                                                                String v1_68 = com.yunke.rpa.api.By.a;
                                                                                v14_11 = v29_1;
                                                                                boolean v5_47 = v70_1;
                                                                                com.yunke.rpa.uni.UiObject v2_90 = com.yunke.rpa.uni.BySelector.Q(v1_68.q(v14_11).n0(v5_47), 0, 1, 0);
                                                                                v12_21 = v71_1;
                                                                                String v10_48 = com.yunke.rpa.uni.BySelector.Q(v1_68.q(v14_11).n0(v12_21), 0, 1, 0);
                                                                                if ((v10_48 == null) || (v2_90 == null)) {
                                                                                    v2_27 = v26;
                                                                                    v10_10 = v72_1;
                                                                                    v32_1 = v4_53;
                                                                                    v28_3 = v5_47;
                                                                                    String v7_75 = com.yunke.rpa.uni.BySelector.Q(v1_68.q(v2_27).n0(v10_10), 0, 1, 0);
                                                                                    String v8_29 = v77;
                                                                                    if ((com.yunke.rpa.uni.BySelector.Q(v1_68.q(v14_11).n0(v8_29), 0, 1, 0) == null) && (v7_75 == null)) {
                                                                                        com.yunke.repository.model.TokerContactsModel v4_59;
                                                                                        String v1_72 = v0.k();
                                                                                        if (!v6_0.isEmpty()) {
                                                                                            java.util.ListIterator v3_101 = v6_0.iterator();
                                                                                            v4_59 = 0;
                                                                                            while (v3_101.hasNext()) {
                                                                                                if (((com.yunke.repository.model.TokerContactsModel) v3_101.next()).getCustomerType() == 0) {
                                                                                                    v4_59++;
                                                                                                    if (v4_59 < null) {
                                                                                                        kotlin.collections.CollectionsKt.throwCountOverflow();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            v4_59 = 0;
                                                                                        }
                                                                                        java.util.ListIterator v3_103 = com.yunke.helper.script.Script.a.n();
                                                                                        boolean v5_52 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                                        if (!v5_52) {
                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                            v5_52 = 0;
                                                                                        }
                                                                                        boolean v5_53 = v5_52.getFollowMax();
                                                                                        String v7_77 = new StringBuilder();
                                                                                        v9_6 = v78;
                                                                                        v7_77.append(v9_6);
                                                                                        v7_77.append(v5_53);
                                                                                        v5_19 = v79;
                                                                                        v7_77.append(v5_19);
                                                                                        v7_77.append(v1_72);
                                                                                        String v16_14 = v1_72;
                                                                                        v1_15 = v43;
                                                                                        v7_77.append(v1_15);
                                                                                        com.yunke.util.j.a(v3_103, v7_77.toString());
                                                                                        if (!v0.A((v16_14 + v4_59))) {
                                                                                            v3_38 = v80;
                                                                                            String v7 = 2;
                                                                                            v22_2 = 0;
                                                                                            v0 = v0.a0(v3_38);
                                                                                            v24_3 = v8_29;
                                                                                            com.yunke.rpa.api.By.a.P0(1500);
                                                                                            v34 = v15_32;
                                                                                            if (v34 != null) {
                                                                                                v26 = v2_27;
                                                                                                v17_5 = v3_38;
                                                                                                v18_9 = v5_19;
                                                                                                v30_3 = v6_0;
                                                                                                v21_5 = v9_6;
                                                                                                v33_2 = v11_14;
                                                                                                v4_34 = v13_1;
                                                                                                v29_2 = v14_11;
                                                                                                v5_13 = v25_0;
                                                                                                v16_9 = v27_0;
                                                                                                v9_22 = v35_0;
                                                                                                v14_12 = v37;
                                                                                                v8_26 = v40;
                                                                                                v7_56 = v49;
                                                                                                v6_11 = v60_0;
                                                                                                v3_63 = v1_15;
                                                                                                v25_1 = v10_10;
                                                                                                v27_1 = v12_21;
                                                                                                v1_43 = v34;
                                                                                            } else {
                                                                                                return v22_2;
                                                                                            }
                                                                                            int v21_2 = String v1_3;
                                                                                            v1_3++;
                                                                                            v42 = String v14_6;
                                                                                            String v10_1 = int v18_2;
                                                                                            com.yunke.repository.model.TokerContactsModel v4_6 = int v24_2;
                                                                                            v5_13 = v25_0;
                                                                                            v2_12 = int v28_2;
                                                                                            boolean v11_3 = int v33_1;
                                                                                            java.util.ListIterator v3_3 = java.util.List v45_0;
                                                                                            String v14_4 = boolean v46_1;
                                                                                            v13_2 = com.yunke.rpa.api.By v47_1;
                                                                                            String v7_1 = StringBuilder v48_1;
                                                                                            int v22_1 = 0;
                                                                                            int v18_1 = String v16_8;
                                                                                            v16_9 = v27_0;
                                                                                            while (v1_3 < v4_6) {
                                                                                                if (!v0.l()) {
                                                                                                    boolean v13_4;
                                                                                                    v24_2 = v4_6;
                                                                                                    com.yunke.repository.model.TokerContactsModel v4_7 = (v18_1 + 1);
                                                                                                    v46_1 = v14_4;
                                                                                                    v14_6 = v42;
                                                                                                    int v18_5 = ((com.yunke.rpa.uni.UiObject) v14_6.get(v1_3)).F();
                                                                                                    v47_1 = v13_2;
                                                                                                    if (v18_5 != 0) {
                                                                                                        v13_4 = v18_5;
                                                                                                    } else {
                                                                                                        v13_4 = v37;
                                                                                                    }
                                                                                                    boolean v11_7;
                                                                                                    boolean v13_5;
                                                                                                    String v7_4;
                                                                                                    v0 = v0.d0(v13_4);
                                                                                                    v33_1 = v11_3;
                                                                                                    boolean v11_4 = com.yunke.helper.script.Script.a.n();
                                                                                                    v48_1 = v7_1;
                                                                                                    String v7_2 = ((com.yunke.rpa.uni.UiObject) v14_6.get(v1_3)).R0();
                                                                                                    v45_0 = v3_3;
                                                                                                    v18_2 = v10_1;
                                                                                                    String v10_3 = new StringBuilder();
                                                                                                    v10_3.append(v5_13);
                                                                                                    v10_3.append(v7_2);
                                                                                                    v10_3.append(" desc=");
                                                                                                    v10_3.append(v13_4);
                                                                                                    v10_3.append("--number");
                                                                                                    v10_3.append(v4_7);
                                                                                                    v10_3.append("----commentMatcheCount");
                                                                                                    v10_3.append(com.yunke.helper.script.TokerTiktokVideoCityScript.c);
                                                                                                    com.yunke.util.j.a(v11_4, v10_3.toString());
                                                                                                    String v10_4 = v16_9;
                                                                                                    if ((v13_4.length() <= 0) || (!kotlin.text.StringsKt.contains$default(v13_4, v10_4, 0, 2, 0))) {
                                                                                                        v7_4 = v37;
                                                                                                        v11_7 = v7_4;
                                                                                                        v13_5 = v11_7;
                                                                                                    } else {
                                                                                                        String v50_1 = v13_4;
                                                                                                        java.util.ListIterator v3_8 = kotlin.text.StringsKt.split$default(v50_1, new String[] {v10_4}), 0, 0, 6, 0);
                                                                                                        String v7_6 = new java.util.ArrayList();
                                                                                                        java.util.ListIterator v3_9 = v3_8.iterator();
                                                                                                        while (v3_9.hasNext()) {
                                                                                                            boolean v11_27 = v3_9.next();
                                                                                                            if (((String) v11_27).length() > 0) {
                                                                                                                v7_6.add(v11_27);
                                                                                                            }
                                                                                                        }
                                                                                                        String v16_4;
                                                                                                        java.util.ListIterator v3_10 = v7_6.size();
                                                                                                        if (v3_10 == 4) {
                                                                                                            v13_5 = v7_6.get(0);
                                                                                                            v16_4 = ((String) v7_6.get(2));
                                                                                                        } else {
                                                                                                            if (v3_10 == 5) {
                                                                                                                String v16_5 = v7_6.get(0);
                                                                                                                String v19_1 = ((String) v7_6.get(2));
                                                                                                                v7_6.get(3);
                                                                                                                v13_5 = v16_5;
                                                                                                                v16_4 = v19_1;
                                                                                                            } else {
                                                                                                                if (v3_10 == 6) {
                                                                                                                    v13_5 = v7_6.get(0);
                                                                                                                    v16_4 = ((String) v7_6.get(3));
                                                                                                                    v7_6.get(4);
                                                                                                                } else {
                                                                                                                    v13_5 = v37;
                                                                                                                    v16_4 = v13_5;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        int v61_0 = kotlin.text.StringsKt.replace$default(v50_1, ",回复 按钮,", "", 0, 4, 0);
                                                                                                        if (android.text.TextUtils.isEmpty(v61_0)) {
                                                                                                            v11_7 = v16_4;
                                                                                                            v7_4 = v37;
                                                                                                        } else {
                                                                                                            String v7_13 = new StringBuilder();
                                                                                                            v7_13.append(v13_5);
                                                                                                            v7_13.append(v10_4);
                                                                                                            v7_4 = kotlin.text.StringsKt.replace$default(v61_0, v7_13.toString(), "", 0, 4, 0);
                                                                                                            v11_7 = v16_4;
                                                                                                        }
                                                                                                    }
                                                                                                    String v16_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                                                    if (v16_7 == null) {
                                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                                        v16_7 = 0;
                                                                                                    }
                                                                                                    v16_8 = v4_7;
                                                                                                    com.yunke.repository.model.TokerContactsModel v4_8 = com.yunke.common.util.DateUtils.a;
                                                                                                    v25_0 = v5_13;
                                                                                                    java.util.ListIterator v3_15 = v0.m(v16_7.getCommentDay(), v4_8.b(v11_7));
                                                                                                    boolean v5_9 = com.yunke.helper.script.Script.a.n();
                                                                                                    com.yunke.repository.model.TokerContactsModel v4_9 = v4_8.b(v11_7);
                                                                                                    v27_0 = v10_4;
                                                                                                    String v10_6 = new StringBuilder();
                                                                                                    v10_6.append(v2_12);
                                                                                                    v10_6.append(v11_7);
                                                                                                    v10_6.append("  ");
                                                                                                    v10_6.append(v4_9);
                                                                                                    v10_6.append(" timeState=");
                                                                                                    v10_6.append(v3_15);
                                                                                                    com.yunke.util.j.a(v5_9, v10_6.toString());
                                                                                                    if (v3_15 == null) {
                                                                                                        v28_2 = v2_12;
                                                                                                    } else {
                                                                                                        java.util.ListIterator v3_16 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                                                        if (v3_16 == null) {
                                                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                                            v3_16 = 0;
                                                                                                        }
                                                                                                        java.util.ListIterator v3_17 = v3_16.getKeywords();
                                                                                                        com.yunke.repository.model.TokerContactsModel v4_13 = new java.util.ArrayList();
                                                                                                        java.util.ListIterator v3_18 = v3_17.iterator();
                                                                                                        while (v3_18.hasNext()) {
                                                                                                            boolean v5_20 = v3_18.next();
                                                                                                            String v10_12 = ((String) v5_20);
                                                                                                            int v28_4 = v2_12;
                                                                                                            int v21_4 = v3_18;
                                                                                                            if ((v10_12.length() > 0) && (kotlin.text.StringsKt.contains$default(v7_4, v10_12, 0, 2, 0))) {
                                                                                                                v4_13.add(v5_20);
                                                                                                            }
                                                                                                            v3_18 = v21_4;
                                                                                                            v2_12 = v28_4;
                                                                                                        }
                                                                                                        v28_2 = v2_12;
                                                                                                        if (!v4_13.isEmpty()) {
                                                                                                            com.yunke.rpa.uni.UiObject v2_7 = kotlin.collections.CollectionsKt.joinToString$default(v4_13, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_4, com.yunke.helper.script.TokerTiktokVideoCityScript.y)) {
                                                                                                                com.yunke.helper.script.TokerTiktokVideoCityScript.y = v7_4;
                                                                                                                java.util.ListIterator v3_22 = new StringBuilder();
                                                                                                                v3_22.append("匹配到筛选词 ");
                                                                                                                v3_22.append(v2_7);
                                                                                                                v0 = v0.a0(v3_22.toString());
                                                                                                            }
                                                                                                            com.yunke.rpa.uni.UiObject v2_10 = v6_0.listIterator(v6_0.size());
                                                                                                            while (v2_10.hasPrevious()) {
                                                                                                                java.util.ListIterator v3_24 = v2_10.previous();
                                                                                                                com.yunke.repository.model.TokerContactsModel v4_15 = ((com.yunke.repository.model.TokerContactsModel) v3_24);
                                                                                                                if ((kotlin.jvm.internal.Intrinsics.areEqual(v4_15.getNickName(), v13_5)) && (kotlin.jvm.internal.Intrinsics.areEqual(v4_15.getComment(), v7_4))) {
                                                                                                                }
                                                                                                                if (((com.yunke.repository.model.TokerContactsModel) v3_24) == null) {
                                                                                                                    com.yunke.rpa.uni.UiObject v2_3 = ((com.yunke.rpa.uni.UiObject) v14_6.get(v1_3));
                                                                                                                    com.yunke.repository.model.TokerContactsModel v4_21;
                                                                                                                    if (v2_3 == null) {
                                                                                                                        v11_14 = v33_1;
                                                                                                                        java.util.ListIterator v3_26 = v45_0;
                                                                                                                        com.yunke.rpa.uni.UiObject v2_14 = com.yunke.helper.script.Script.a;
                                                                                                                        com.yunke.repository.model.TokerContactsModel v4_18 = v2_14.n();
                                                                                                                        boolean v5_14 = v14_6.size();
                                                                                                                        String v7_15 = new StringBuilder();
                                                                                                                        v7_15.append(v47_1);
                                                                                                                        v7_15.append(v1_3);
                                                                                                                        v7_15.append(v46_1);
                                                                                                                        v7_15.append(v5_14);
                                                                                                                        com.yunke.util.j.a(v4_18, v7_15.toString());
                                                                                                                        if (v1_3 != (v14_6.size() - 1)) {
                                                                                                                            v4_21 = v32_1;
                                                                                                                        } else {
                                                                                                                            String v1_4 = v2_14.n();
                                                                                                                            com.yunke.rpa.uni.UiObject v2_15 = com.yunke.rpa.uni.UiObject.E0(v3_26, 0, 0, 2, 0);
                                                                                                                            java.util.ListIterator v3_29 = new StringBuilder();
                                                                                                                            v4_21 = v32_1;
                                                                                                                            v3_29.append(v4_21);
                                                                                                                            v3_29.append(v2_15);
                                                                                                                            com.yunke.util.j.a(v1_4, v3_29.toString());
                                                                                                                            v34 = 1;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        String v1_6 = v0.j(v2_3, p82.getTitle());
                                                                                                                        if (!v0.l()) {
                                                                                                                            com.yunke.repository.model.TokerContactsModel v4_22;
                                                                                                                            com.yunke.rpa.uni.UiObject v2_18 = com.yunke.helper.script.Script.a;
                                                                                                                            java.util.ListIterator v3_30 = v2_18.n();
                                                                                                                            if (v1_6 != null) {
                                                                                                                                v4_22 = 0;
                                                                                                                            } else {
                                                                                                                                v4_22 = 1;
                                                                                                                            }
                                                                                                                            boolean v5_17 = new StringBuilder();
                                                                                                                            v5_17.append(v18_2);
                                                                                                                            v5_17.append(v4_22);
                                                                                                                            com.yunke.util.j.a(v3_30, v5_17.toString());
                                                                                                                            if (v1_6 != null) {
                                                                                                                                java.util.ListIterator v3_31 = v45_0;
                                                                                                                                String v7_16 = v48_1;
                                                                                                                                if (v1_6.getCustomerType() != 0) {
                                                                                                                                    v11_14 = v33_1;
                                                                                                                                } else {
                                                                                                                                    v11_14 = v33_1;
                                                                                                                                    ((com.yunke.repository.model.TokerExecuteVideoModel) v0.M().getVideos().get(v11_14)).getCustomers().add(v1_6);
                                                                                                                                    v0 = v0.Y(((com.yunke.repository.model.TokerExecuteVideoModel) v0.M().getVideos().get(v11_14)), v1_6);
                                                                                                                                }
                                                                                                                                v6_0.add(v1_6);
                                                                                                                                String v1_7 = v2_18.n();
                                                                                                                                com.yunke.rpa.uni.UiObject v2_19 = com.yunke.rpa.uni.UiObject.E0(v3_31, 0, 0, 2, 0);
                                                                                                                                java.util.ListIterator v3_33 = new StringBuilder();
                                                                                                                                v3_33.append(v7_16);
                                                                                                                                v3_33.append(v2_19);
                                                                                                                                com.yunke.util.j.a(v1_7, v3_33.toString());
                                                                                                                            } else {
                                                                                                                                if (com.yunke.helper.script.TokerTiktokVideoCityScript.z) {
                                                                                                                                    String v1_9 = v2_18.n();
                                                                                                                                    com.yunke.rpa.uni.UiObject v2_21 = com.yunke.rpa.uni.UiObject.E0(v45_0, 0, 0, 2, 0);
                                                                                                                                    java.util.ListIterator v3_36 = new StringBuilder();
                                                                                                                                    v3_36.append(v48_1);
                                                                                                                                    v3_36.append(v2_21);
                                                                                                                                    com.yunke.util.j.a(v1_9, v3_36.toString());
                                                                                                                                    v11_14 = v33_1;
                                                                                                                                } else {
                                                                                                                                    return 0;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v4_21 = v32_1;
                                                                                                                        } else {
                                                                                                                            return 0;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    String v1_10 = com.yunke.rpa.api.By.a;
                                                                                                                    java.util.ListIterator v3_37 = v26;
                                                                                                                    boolean v5_18 = String v72_0;
                                                                                                                    com.yunke.rpa.uni.UiObject v2_25 = com.yunke.rpa.uni.BySelector.Q(v1_10.q(v3_37).n0(v5_18), 0, 1, 0);
                                                                                                                    v14_11 = v29_2;
                                                                                                                    String v10_9 = String v70_0;
                                                                                                                    String v9_2 = com.yunke.rpa.uni.BySelector.Q(v1_10.q(v14_11).n0(v10_9), 0, 1, 0);
                                                                                                                    String v16_10 = v2_25;
                                                                                                                    com.yunke.rpa.uni.UiObject v2_26 = String v71_0;
                                                                                                                    java.util.ArrayList v12_12 = com.yunke.rpa.uni.BySelector.Q(v1_10.q(v14_11).n0(v2_26), 0, 1, 0);
                                                                                                                    if ((v12_12 == null) || (v9_2 == null)) {
                                                                                                                        String v7_19 = String v73;
                                                                                                                        if ((com.yunke.rpa.uni.BySelector.Q(v1_10.q(v14_11).n0(v7_19), 0, 1, 0) == null) && (v16_10 == null)) {
                                                                                                                            String v9_3;
                                                                                                                            String v1_14 = v0.k();
                                                                                                                            if (!v6_0.isEmpty()) {
                                                                                                                                String v8_3 = v6_0.iterator();
                                                                                                                                v9_3 = 0;
                                                                                                                                while (v8_3.hasNext()) {
                                                                                                                                    if (((com.yunke.repository.model.TokerContactsModel) v8_3.next()).getCustomerType() == 0) {
                                                                                                                                        v9_3++;
                                                                                                                                        if (v9_3 < null) {
                                                                                                                                            kotlin.collections.CollectionsKt.throwCountOverflow();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v9_3 = 0;
                                                                                                                            }
                                                                                                                            String v8_5 = com.yunke.helper.script.Script.a.n();
                                                                                                                            java.util.ArrayList v12_17 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                                                                            if (v12_17 == null) {
                                                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                                                                v12_17 = 0;
                                                                                                                            }
                                                                                                                            java.util.ArrayList v12_18 = v12_17.getFollowMax();
                                                                                                                            boolean v13_18 = new StringBuilder();
                                                                                                                            int v15_8 = String v74;
                                                                                                                            v13_18.append(v15_8);
                                                                                                                            v13_18.append(v12_18);
                                                                                                                            java.util.ArrayList v12_19 = int v75;
                                                                                                                            v13_18.append(v12_19);
                                                                                                                            v13_18.append(v1_14);
                                                                                                                            String v16_11 = v1_14;
                                                                                                                            v1_15 = v43;
                                                                                                                            v13_18.append(v1_15);
                                                                                                                            com.yunke.util.j.a(v8_5, v13_18.toString());
                                                                                                                            if (!v0.A((v16_11 + v9_3))) {
                                                                                                                                String v8_8 = String v76;
                                                                                                                                v0 = v0.a0(v8_8);
                                                                                                                                v22_2 = 0;
                                                                                                                                v28_3 = v10_9;
                                                                                                                                com.yunke.rpa.api.By.a.P0(1000);
                                                                                                                                v32_1 = v4_21;
                                                                                                                                v10_10 = v5_18;
                                                                                                                                v24_3 = v7_19;
                                                                                                                                v5_19 = v12_19;
                                                                                                                                v9_6 = v15_8;
                                                                                                                                v13_1 = int v17_4;
                                                                                                                                v12_21 = v2_26;
                                                                                                                                v2_27 = v3_37;
                                                                                                                                v3_38 = v8_8;
                                                                                                                            } else {
                                                                                                                                String v1_16 = com.yunke.rpa.api.By.a;
                                                                                                                                com.yunke.rpa.api.By.h(v1_16, 0, 0, 2, 0);
                                                                                                                                v1_16.P0(800);
                                                                                                                                return 0;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            return 0;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        com.yunke.rpa.uni.UiObject.s0(v12_12, 0, 0, 2, 0);
                                                                                                                        v1_10.P0(800);
                                                                                                                        return 1;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            v3_24 = 0;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    return v22_1;
                                                                                                }
                                                                                            }
                                                                                            v45_0 = v3_3;
                                                                                            v25_0 = v5_13;
                                                                                            v48_1 = v7_1;
                                                                                            v18_2 = v10_1;
                                                                                            v33_1 = v11_3;
                                                                                            v47_1 = v13_2;
                                                                                            v46_1 = v14_4;
                                                                                            v27_0 = v16_9;
                                                                                            v14_6 = v42;
                                                                                            v1_3 = v21_2;
                                                                                            v2_3 = 0;
                                                                                        } else {
                                                                                            String v1_73 = com.yunke.rpa.api.By.a;
                                                                                            com.yunke.rpa.api.By.h(v1_73, 0, 0, 2, 0);
                                                                                            v1_73.P0(1000);
                                                                                            return 0;
                                                                                        }
                                                                                    } else {
                                                                                        return 0;
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.rpa.uni.UiObject.s0(v10_48, 0, 0, 2, 0);
                                                                                    v1_68.P0(1000);
                                                                                    return 1;
                                                                                }
                                                                            }
                                                                        }
                                                                        v4_50 = 0;
                                                                    }
                                                                }
                                                            } else {
                                                                v60_0 = v1_57;
                                                                v48_0 = v7_0;
                                                                v50_0 = v10_0;
                                                                v33_0 = v11_2;
                                                                v47_0 = v13_2;
                                                                v13_1 = v17_3;
                                                                v11_1 = v28_1;
                                                                v17_2 = v3_1;
                                                            }
                                                        } else {
                                                            boolean v5_5 = com.yunke.helper.script.Script.a.n();
                                                            v29_1 = v14_3;
                                                            String v14_2 = new StringBuilder();
                                                            v32_0 = v4_5;
                                                            v14_2.append("commentFrameArrayScrollable[");
                                                            v14_2.append(v2_0);
                                                            v14_2.append("] 不可见，跳过");
                                                            com.yunke.util.j.a(v5_5, v14_2.toString());
                                                            v46_0 = v1_2;
                                                            v16_0 = v2_0;
                                                        }
                                                        v2_0 = (v16_0 + 1);
                                                        v28_1 = v11_1;
                                                        v18_0 = v16_0;
                                                        v16_1 = v17_2;
                                                        v3_2 = v21_7;
                                                        v14_3 = v29_1;
                                                        v4_5 = v32_0;
                                                        v11_2 = v33_0;
                                                        v1_2 = v46_0;
                                                        v7_0 = v48_0;
                                                        v10_0 = v50_0;
                                                        v5_6 = v70_1;
                                                        v17_3 = v13_1;
                                                        v13_2 = v47_0;
                                                    } else {
                                                        return 0;
                                                    }
                                                }
                                                v46_0 = v1_2;
                                                v32_0 = v4_5;
                                                v70_1 = v5_6;
                                                v48_0 = v7_0;
                                                v50_0 = v10_0;
                                                v33_0 = v11_2;
                                                v47_0 = v13_2;
                                                v29_1 = v14_3;
                                                v13_1 = v17_3;
                                                v2_74 = v18_0;
                                                v54_5 = v37;
                                                v55_5 = v54_5;
                                                v56_3 = v55_5;
                                                v52_6 = 0;
                                            } else {
                                                if (!v42.isEmpty()) {
                                                    v60_0 = v6_11;
                                                    v49 = v7_56;
                                                    v10_1 = "tiktokContactsModel ";
                                                    v76 = v17_5;
                                                    v75 = v18_9;
                                                    v74 = v21_5;
                                                    v73 = v24_3;
                                                    v72_0 = v25_1;
                                                    v71_0 = v27_1;
                                                    v70_0 = v28_3;
                                                    v6_0 = v30_3;
                                                    v11_3 = v33_2;
                                                    v14_4 = " size=";
                                                    v22_1 = 0;
                                                    v7_1 = "checkComment11 scrollForward=";
                                                    v17_4 = v4_34;
                                                    v3_3 = v45_1;
                                                    v18_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.c;
                                                    com.yunke.helper.script.TokerTiktokVideoCityScript.c = (v18_1 + v42.size());
                                                    v4_6 = v42.size();
                                                    v1_3 = 0;
                                                    v21_2 = 0;
                                                } else {
                                                    if ((v1_30 != null) && (!v1_30.isEmpty())) {
                                                        com.yunke.util.j.a(v36_8.n(), "commentFrameArrayNodeNew进入");
                                                        String v10_15 = com.yunke.helper.script.TokerTiktokVideoCityScript.c;
                                                        com.yunke.helper.script.TokerTiktokVideoCityScript.c = (v1_30.size() + v10_15);
                                                        boolean v11_31 = v1_30.size();
                                                        String v36_0 = v10_15;
                                                        String v10_16 = 0;
                                                        String v38_2 = 0;
                                                        while (v10_16 < v11_31) {
                                                            if (!v0.l()) {
                                                                String v7_39;
                                                                int v52_4;
                                                                String v39_0 = v11_31;
                                                                boolean v11_32 = (v36_0 + 1);
                                                                com.yunke.rpa.api.By v47_2 = v13_2;
                                                                StringBuilder v48_2 = v3_66;
                                                                v49 = v7_56;
                                                                java.util.ListIterator v3_43 = ((com.yunke.rpa.uni.UiObject) v1_30.get(v10_16)).I(com.yunke.rpa.api.By.a.q(v7_56).w0(1));
                                                                String v7_23 = com.yunke.helper.script.Script.a.n();
                                                                boolean v13_31 = v3_43.size();
                                                                String v50_3 = v14_33;
                                                                String v14_14 = new StringBuilder();
                                                                v14_14.append(v6_11);
                                                                v14_14.append(v13_31);
                                                                com.yunke.util.j.a(v7_23, v14_14.toString());
                                                                if ((!v3_43.isEmpty()) && (v3_43.size() > 2)) {
                                                                    java.util.ListIterator v3_46;
                                                                    String v7_26 = new kotlin.jvm.functions.Function1[2];
                                                                    v7_26[0] = com.yunke.helper.script.TokerTiktokVideoCityScript$c.a;
                                                                    v7_26[1] = com.yunke.helper.script.TokerTiktokVideoCityScript$d.a;
                                                                    String v7_28 = kotlin.collections.CollectionsKt.sortedWith(v3_43, kotlin.comparisons.ComparisonsKt.compareBy(v7_26));
                                                                    String v36_2 = v0.p(v3_43);
                                                                    String v38_4 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v7_28));
                                                                    if (v7_28.size() <= 2) {
                                                                        v3_46 = 0;
                                                                    } else {
                                                                        v3_46 = ((com.yunke.rpa.uni.UiObject) v7_28.get(1));
                                                                    }
                                                                    String v7_29;
                                                                    if (v38_4 == null) {
                                                                        v7_29 = v37;
                                                                    } else {
                                                                        v7_29 = v38_4.Q0();
                                                                        if (v7_29 == null) {
                                                                        }
                                                                    }
                                                                    java.util.ListIterator v3_48;
                                                                    if (v3_46 == null) {
                                                                        v3_48 = v37;
                                                                    } else {
                                                                        v3_48 = v3_46.Q0();
                                                                        if (v3_48 == null) {
                                                                        }
                                                                    }
                                                                    boolean v13_35;
                                                                    if (v36_2 == null) {
                                                                        v13_35 = v37;
                                                                    } else {
                                                                        v13_35 = v36_2.Q0();
                                                                        if (!v13_35) {
                                                                        }
                                                                    }
                                                                    String v36_3 = kotlin.collections.CollectionsKt.listOf(new String[] {v7_29, v3_48, v13_35}));
                                                                    String v14_23 = new java.util.ArrayList();
                                                                    String v36_4 = v36_3.iterator();
                                                                    while (v36_4.hasNext()) {
                                                                        Object v60_1 = v6_11;
                                                                        int v6_12 = v36_4.next();
                                                                        if (((String) v6_12).length() > 0) {
                                                                            v14_23.add(v6_12);
                                                                        }
                                                                        v6_11 = v60_1;
                                                                    }
                                                                    v60_0 = v6_11;
                                                                    int v6_1 = kotlin.collections.CollectionsKt.joinToString$default(v14_23, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                    v0 = v0.d0(v6_1);
                                                                    String v36_5 = com.yunke.helper.script.Script.a;
                                                                    String v14_25 = v36_5.n();
                                                                    String v51_4 = v1_30;
                                                                    String v1_17 = ((com.yunke.rpa.uni.UiObject) v1_30.get(v10_16)).R0();
                                                                    String v41_0 = v10_16;
                                                                    String v38_8 = v7_29;
                                                                    String v7_31 = new StringBuilder();
                                                                    v7_31.append(v5_13);
                                                                    v7_31.append(v1_17);
                                                                    v7_31.append(" desc=");
                                                                    v7_31.append(v6_1);
                                                                    v7_31.append("--number");
                                                                    v7_31.append(v11_32);
                                                                    v7_31.append("----commentMatcheCount");
                                                                    v7_31.append(com.yunke.helper.script.TokerTiktokVideoCityScript.c);
                                                                    com.yunke.util.j.a(v14_25, v7_31.toString());
                                                                    String v1_19 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                    if (v1_19 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                        v1_19 = 0;
                                                                    }
                                                                    String v1_21 = v0.m(v1_19.getCommentDay(), com.yunke.common.util.DateUtils.a.b(v13_35));
                                                                    int v6_4 = v36_5.n();
                                                                    String v7_33 = new StringBuilder();
                                                                    v7_33.append("checkComment time=");
                                                                    v7_33.append(v13_35);
                                                                    v7_33.append(v4_34);
                                                                    v7_33.append(v1_21);
                                                                    com.yunke.util.j.a(v6_4, v7_33.toString());
                                                                    if (v1_21 == null) {
                                                                        v52_4 = v11_32;
                                                                        v6_0 = v30_3;
                                                                    } else {
                                                                        String v1_22 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                        if (v1_22 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                            v1_22 = 0;
                                                                        }
                                                                        String v1_23 = v1_22.getKeywords();
                                                                        int v6_6 = new java.util.ArrayList();
                                                                        String v1_24 = v1_23.iterator();
                                                                        while (v1_24.hasNext()) {
                                                                            String v7_58 = v1_24.next();
                                                                            String v10_29 = ((String) v7_58);
                                                                            String v36_6 = v1_24;
                                                                            int v52_5 = v11_32;
                                                                            if ((v10_29.length() > 0) && (kotlin.text.StringsKt.contains$default(v3_48, v10_29, 0, 2, 0))) {
                                                                                v6_6.add(v7_58);
                                                                            }
                                                                            v1_24 = v36_6;
                                                                            v11_32 = v52_5;
                                                                        }
                                                                        v52_4 = v11_32;
                                                                        if (v6_6.isEmpty()) {
                                                                        } else {
                                                                            String v1_26 = kotlin.collections.CollectionsKt.joinToString$default(v6_6, ",", 0, 0, 0, 0, 0, 62, 0);
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_48, com.yunke.helper.script.TokerTiktokVideoCityScript.y)) {
                                                                                com.yunke.helper.script.TokerTiktokVideoCityScript.y = v3_48;
                                                                                int v6_10 = new StringBuilder();
                                                                                v6_10.append("匹配到筛选词 ");
                                                                                v6_10.append(v1_26);
                                                                                v0 = v0.a0(v6_10.toString());
                                                                            }
                                                                            v6_0 = v30_3;
                                                                            String v1_29 = v6_0.listIterator(v30_3.size());
                                                                            while (v1_29.hasPrevious()) {
                                                                                String v7_37 = v1_29.previous();
                                                                                String v10_20 = ((com.yunke.repository.model.TokerContactsModel) v7_37);
                                                                                String v14_26 = v38_8;
                                                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_20.getNickName(), v14_26)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v10_20.getComment(), v3_48))) {
                                                                                    v38_8 = v14_26;
                                                                                }
                                                                                if (((com.yunke.repository.model.TokerContactsModel) v7_37) == null) {
                                                                                    String v7_40 = v41_0;
                                                                                    v1_30 = v51_4;
                                                                                    com.yunke.rpa.uni.UiObject v54_3 = ((com.yunke.rpa.uni.UiObject) v1_30.get(v7_40));
                                                                                    java.util.ListIterator v57_1 = v3_48;
                                                                                    String v10_17 = v7_40;
                                                                                    boolean v58_1 = v13_35;
                                                                                    String v56_1 = v14_26;
                                                                                    String v7_42;
                                                                                    if (v54_3 == null) {
                                                                                        v11_14 = v33_2;
                                                                                        java.util.ListIterator v3_49 = v45_1;
                                                                                        com.yunke.rpa.uni.UiObject v2_33 = com.yunke.helper.script.Script.a;
                                                                                        String v7_41 = v2_33.n();
                                                                                        String v8_9 = v42.size();
                                                                                        String v9_10 = new StringBuilder();
                                                                                        v9_10.append(v47_2);
                                                                                        v9_10.append(v10_17);
                                                                                        v9_10.append(" size=");
                                                                                        v9_10.append(v8_9);
                                                                                        com.yunke.util.j.a(v7_41, v9_10.toString());
                                                                                        if (v10_17 != (v1_30.size() - 1)) {
                                                                                            v7_42 = v32_1;
                                                                                        } else {
                                                                                            String v1_33 = v2_33.n();
                                                                                            com.yunke.rpa.uni.UiObject v2_34 = com.yunke.rpa.uni.UiObject.E0(v3_49, 0, 0, 2, 0);
                                                                                            java.util.ListIterator v3_51 = new StringBuilder();
                                                                                            v7_42 = v32_1;
                                                                                            v3_51.append(v7_42);
                                                                                            v3_51.append(v2_34);
                                                                                            com.yunke.util.j.a(v1_33, v3_51.toString());
                                                                                            v34 = 1;
                                                                                        }
                                                                                    } else {
                                                                                        String v1_34 = com.yunke.helper.script.TokerTiktokVideoScript.a.m(v54_3, p82.getTitle(), v56_1, v57_1, v58_1);
                                                                                        if (!v0.l()) {
                                                                                            String v7_43;
                                                                                            com.yunke.rpa.uni.UiObject v2_37 = com.yunke.helper.script.Script.a;
                                                                                            java.util.ListIterator v3_52 = v2_37.n();
                                                                                            if (v1_34 != null) {
                                                                                                v7_43 = 0;
                                                                                            } else {
                                                                                                v7_43 = 1;
                                                                                            }
                                                                                            String v8_12 = new StringBuilder();
                                                                                            v8_12.append(v50_3);
                                                                                            v8_12.append(v7_43);
                                                                                            com.yunke.util.j.a(v3_52, v8_12.toString());
                                                                                            if (v1_34 != null) {
                                                                                                java.util.ListIterator v3_53 = v45_1;
                                                                                                String v7_45 = v48_2;
                                                                                                if (v1_34.getCustomerType() != 0) {
                                                                                                    v11_14 = v33_2;
                                                                                                } else {
                                                                                                    v11_14 = v33_2;
                                                                                                    ((com.yunke.repository.model.TokerExecuteVideoModel) v0.M().getVideos().get(v11_14)).getCustomers().add(v1_34);
                                                                                                    v0 = v0.Y(((com.yunke.repository.model.TokerExecuteVideoModel) v0.M().getVideos().get(v11_14)), v1_34);
                                                                                                }
                                                                                                v6_0.add(v1_34);
                                                                                                String v1_35 = v2_37.n();
                                                                                                com.yunke.rpa.uni.UiObject v2_38 = com.yunke.rpa.uni.UiObject.E0(v3_53, 0, 0, 2, 0);
                                                                                                java.util.ListIterator v3_55 = new StringBuilder();
                                                                                                v3_55.append(v7_45);
                                                                                                v3_55.append(v2_38);
                                                                                                com.yunke.util.j.a(v1_35, v3_55.toString());
                                                                                            } else {
                                                                                                if (com.yunke.helper.script.TokerTiktokVideoCityScript.z) {
                                                                                                    String v1_37 = v2_37.n();
                                                                                                    com.yunke.rpa.uni.UiObject v2_40 = com.yunke.rpa.uni.UiObject.E0(v45_1, 0, 0, 2, 0);
                                                                                                    java.util.ListIterator v3_58 = new StringBuilder();
                                                                                                    v3_58.append(v48_2);
                                                                                                    v3_58.append(v2_40);
                                                                                                    com.yunke.util.j.a(v1_37, v3_58.toString());
                                                                                                    v11_14 = v33_2;
                                                                                                } else {
                                                                                                    return 0;
                                                                                                }
                                                                                            }
                                                                                            v7_42 = v32_1;
                                                                                        } else {
                                                                                            return 0;
                                                                                        }
                                                                                    }
                                                                                    String v1_38 = com.yunke.rpa.api.By.a;
                                                                                    com.yunke.rpa.uni.UiObject v2_42 = v29_2;
                                                                                    String v8_23 = v28_3;
                                                                                    java.util.ListIterator v3_61 = com.yunke.rpa.uni.BySelector.Q(v1_38.q(v2_42).n0(v8_23), 0, 1, 0);
                                                                                    String v14_30 = v27_1;
                                                                                    java.util.ArrayList v12_30 = com.yunke.rpa.uni.BySelector.Q(v1_38.q(v2_42).n0(v14_30), 0, 1, 0);
                                                                                    if ((v12_30 == null) || (v3_61 == null)) {
                                                                                        java.util.ListIterator v3_62 = v26;
                                                                                        v10_10 = v25_1;
                                                                                        v32_1 = v7_42;
                                                                                        v28_3 = v8_23;
                                                                                        String v9_14 = com.yunke.rpa.uni.BySelector.Q(v1_38.q(v3_62).n0(v10_10), 0, 1, 0);
                                                                                        java.util.ArrayList v12_31 = v24_3;
                                                                                        if ((com.yunke.rpa.uni.BySelector.Q(v1_38.q(v2_42).n0(v12_31), 0, 1, 0) == null) && (v9_14 == null)) {
                                                                                            String v8_24;
                                                                                            String v1_42 = v0.k();
                                                                                            if (!v6_0.isEmpty()) {
                                                                                                String v7_49 = v6_0.iterator();
                                                                                                v8_24 = 0;
                                                                                                while (v7_49.hasNext()) {
                                                                                                    if (((com.yunke.repository.model.TokerContactsModel) v7_49.next()).getCustomerType() == 0) {
                                                                                                        v8_24++;
                                                                                                        if (v8_24 < null) {
                                                                                                            kotlin.collections.CollectionsKt.throwCountOverflow();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                v8_24 = 0;
                                                                                            }
                                                                                            String v7_51 = com.yunke.helper.script.Script.a.n();
                                                                                            String v9_19 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                                            if (v9_19 == null) {
                                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                                                                v9_19 = 0;
                                                                                            }
                                                                                            String v9_20 = v9_19.getFollowMax();
                                                                                            boolean v13_45 = new StringBuilder();
                                                                                            int v15_14 = v21_5;
                                                                                            v13_45.append(v15_14);
                                                                                            v13_45.append(v9_20);
                                                                                            String v9_21 = v18_9;
                                                                                            v13_45.append(v9_21);
                                                                                            v13_45.append(v1_42);
                                                                                            int v18_10 = v1_42;
                                                                                            v1_15 = v43;
                                                                                            v13_45.append(v1_15);
                                                                                            com.yunke.util.j.a(v7_51, v13_45.toString());
                                                                                            if (!v0.A((v18_10 + v8_24))) {
                                                                                                v0 = v0.a0(v17_5);
                                                                                                v22_2 = 0;
                                                                                                com.yunke.rpa.api.By.a.P0(1500);
                                                                                                v13_1 = v4_34;
                                                                                                v25_0 = v5_13;
                                                                                                v5_19 = v9_21;
                                                                                                v24_3 = v12_31;
                                                                                                v12_21 = v14_30;
                                                                                                v9_6 = v15_14;
                                                                                                v27_0 = v16_9;
                                                                                                v14_11 = v2_42;
                                                                                                v2_27 = v3_62;
                                                                                                v3_38 = v17_5;
                                                                                            } else {
                                                                                                String v1_44 = com.yunke.rpa.api.By.a;
                                                                                                com.yunke.rpa.api.By.h(v1_44, 0, 0, 2, 0);
                                                                                                v1_44.P0(1000);
                                                                                                return 0;
                                                                                            }
                                                                                        } else {
                                                                                            int v22_7 = 0;
                                                                                            return v22_7;
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.rpa.uni.UiObject.s0(v12_30, 0, 0, 2, 0);
                                                                                        v1_38.P0(1000);
                                                                                        return 1;
                                                                                    }
                                                                                }
                                                                            }
                                                                            v14_26 = v38_8;
                                                                            v7_37 = 0;
                                                                        }
                                                                    }
                                                                    v7_39 = v41_0;
                                                                    v1_30 = v51_4;
                                                                } else {
                                                                    v60_0 = v6_11;
                                                                    v7_39 = v10_16;
                                                                    v52_4 = v11_32;
                                                                    v6_0 = v30_3;
                                                                }
                                                                v10_16 = (v7_39 + 1);
                                                                v30_3 = v6_0;
                                                                v38_2 = v7_39;
                                                                v11_31 = v39_0;
                                                                v13_2 = v47_2;
                                                                v3_66 = v48_2;
                                                                v7_56 = v49;
                                                                v14_33 = v50_3;
                                                                v36_0 = v52_4;
                                                                v6_11 = v60_0;
                                                            } else {
                                                                return 0;
                                                            }
                                                        }
                                                        v48_2 = v3_66;
                                                        v60_0 = v6_11;
                                                        v49 = v7_56;
                                                        v47_2 = v13_2;
                                                        v50_3 = v14_33;
                                                        v6_0 = v30_3;
                                                        v56_1 = v37;
                                                        v57_1 = v56_1;
                                                        v58_1 = v57_1;
                                                        v10_17 = v38_2;
                                                        v54_3 = 0;
                                                    } else {
                                                        v22_7 = 0;
                                                    }
                                                    return v22_7;
                                                }
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        v0.a0("时间够了，进入下一个视频");
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            }
                            return 0;
                        } else {
                            this.a0("不是同城视频");
                            return 0;
                        }
                    } else {
                        this.a0("不是同城视频");
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            this.a0("不是同城视频");
            return 0;
        }
    }

    private final boolean i0(com.yunke.rpa.uni.UiObject p20, com.yunke.repository.model.TokerContactsModel p21, String p22)
    {
        com.yunke.repository.model.TokerContactsModel v2_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_2 = 0;
        }
        if (v2_2.getCommentSwitch() == 1) {
            com.yunke.rpa.api.By v5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.Q0(v5, 0, 1, 0);
            void v0_1 = this.a0("准备给联系人回复评论");
            if (!v0_1.l()) {
                int v10_12;
                com.yunke.repository.model.TokerContactsModel v2_3 = com.yunke.helper.ui.windows.Windows.a;
                v2_3.d0(0);
                v5.P0(1000);
                int v8_4 = (p20.l().right - 5);
                int v9_8 = (p20.l().top + ((p20.l().bottom - p20.l().top) / 2));
                com.yunke.helper.script.Script v16 = com.yunke.helper.script.Script.a;
                int v10_8 = v16.n();
                long v11_7 = p20.l();
                String v6_11 = new StringBuilder();
                v6_11.append("comment node!=null ");
                v6_11.append(v11_7);
                v6_11.append("---");
                v6_11.append(v8_4);
                v6_11.append("---");
                v6_11.append(v9_8);
                com.yunke.util.j.a(v10_8, v6_11.toString());
                com.yunke.rpa.api.By.t0(v5, v8_4, v9_8, 0, 0, 8, 0);
                v5.P0(2000);
                int v8_6 = v16.n();
                int v9_10 = p20.l();
                int v10_11 = new StringBuilder();
                v10_11.append("comment node!=null ");
                v10_11.append(v9_10);
                com.yunke.util.j.a(v8_6, v10_11.toString());
                int v8_11 = com.yunke.rpa.uni.BySelector.Q(v5.q("android.widget.EditText").r0("回复").w0(1), 0, 1, 0);
                int v9_13 = v16.n();
                if (v8_11 == 0) {
                    v10_12 = 0;
                } else {
                    v10_12 = 1;
                }
                long v11_11 = new StringBuilder();
                v11_11.append("commentEditNode =");
                v11_11.append(v10_12);
                v11_11.append(" ");
                com.yunke.util.j.a(v9_13, v11_11.toString());
                if (v8_11 != 0) {
                    int v7_0;
                    int v10_2 = com.yunke.rpa.uni.UiObject.u(v8_11, 0, 0, 2, 0);
                    v5.P0(1000);
                    int v13_0 = v16.n();
                    int v14_1 = new StringBuilder();
                    v14_1.append("commentEditNode click=");
                    v14_1.append(v10_2);
                    com.yunke.util.j.a(v13_0, v14_1.toString());
                    v8_11.K0(p22, 0);
                    v5.P0(1000);
                    String v3_5 = v5.q("TextView").n0("发送").P(2000);
                    String v6_0 = v16.n();
                    if (v3_5 == null) {
                        v7_0 = 0;
                    } else {
                        v7_0 = 1;
                    }
                    int v8_1;
                    if (v3_5 == null) {
                        v8_1 = 0;
                    } else {
                        v8_1 = v3_5.r();
                    }
                    int v9_1;
                    if (v3_5 == null) {
                        v9_1 = 0;
                    } else {
                        v9_1 = v3_5.Q0();
                    }
                    int v10_3;
                    if (v3_5 == null) {
                        v10_3 = 0;
                    } else {
                        v10_3 = v3_5.F();
                    }
                    int v13_1;
                    if (v3_5 == null) {
                        v13_1 = 0;
                    } else {
                        v13_1 = v3_5.l();
                    }
                    int v14_2;
                    if (v3_5 == null) {
                        v14_2 = 0;
                    } else {
                        v14_2 = Boolean.valueOf(v3_5.y());
                    }
                    long v11_2 = new StringBuilder();
                    v11_2.append("commentSendNode =");
                    v11_2.append(v7_0);
                    v11_2.append("  class=");
                    v11_2.append(v8_1);
                    v11_2.append(" text=");
                    v11_2.append(v9_1);
                    v11_2.append(" desc=");
                    v11_2.append(v10_3);
                    v11_2.append(" bounds=");
                    v11_2.append(v13_1);
                    v11_2.append(" clickable=");
                    v11_2.append(v14_2);
                    com.yunke.util.j.a(v6_0, v11_2.toString());
                    if (v3_5 != null) {
                        if (!v0_1.l()) {
                            if ((!v3_5.isClickable()) || (!v3_5.isEnabled())) {
                                String v6_4 = v3_5.u0();
                                if ((v6_4 == null) || ((!v6_4.isClickable()) || (!v6_4.isEnabled()))) {
                                    v5.P0(1000);
                                    com.yunke.rpa.uni.UiObject.s0(v3_5, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v16.n(), "commentSendNode oldClicks=");
                                } else {
                                    com.yunke.rpa.uni.UiObject.u(v6_4, 0, 0, 2, 0);
                                    com.yunke.util.j.a(v16.n(), "commentBase click=");
                                }
                            } else {
                                com.yunke.rpa.uni.UiObject.u(v3_5, 0, 0, 2, 0);
                                com.yunke.util.j.a(v16.n(), "commentSendNode click=");
                            }
                            v2_3.d0(1);
                            com.yunke.repository.model.TokerContactsModel v2_5 = new StringBuilder();
                            v2_5.append("回复评论成功，内容：\"");
                            v2_5.append(p22);
                            v2_5.append("\" ");
                            v0_1.a0(v2_5.toString());
                            p21.setReply(p22);
                            String v1_1 = com.blankj.utilcode.util.p1.M();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                            p21.setReplyTime(v1_1);
                            v5.P0(1000);
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        v2_3.d0(1);
                        return 0;
                    }
                } else {
                    v2_3.d0(1);
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    private final com.yunke.repository.model.TokerContactsModel j(com.yunke.rpa.uni.UiObject p36, String p37)
    {
        String v3_4 = new com.yunke.repository.model.TokerContactsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        com.yunke.helper.script.TokerTiktokVideoCityScript.z = 0;
        android.app.Application v5_14 = p36.F();
        if (v5_14 == null) {
            v5_14 = "";
        }
        com.yunke.helper.script.TokerTiktokVideoScript.a.h0(v5_14, v3_4);
        if (!this.l()) {
            String v7_37 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v7_37 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v7_37 = 0;
            }
            String v7_41 = v7_37.getKeywords();
            java.io.File v10_9 = new java.util.ArrayList();
            String v7_44 = v7_41.iterator();
            while (v7_44.hasNext()) {
                String v11_16 = v7_44.next();
                okhttp3.MultipartBody$Part$Companion v13_14 = ((String) v11_16);
                if ((v13_14.length() > 0) && (kotlin.text.StringsKt.contains$default(v3_4.getComment(), v13_14, 0, 2, 0))) {
                    v10_9.add(v11_16);
                }
            }
            v3_4.setKeywords(kotlin.collections.CollectionsKt.joinToString$default(v10_9, ",", 0, 0, 0, 0, 0, 62, 0));
            void v0_1 = this.a0("匹配到联系人");
            java.io.File v10_25 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v10_25 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v10_25 = 0;
            }
            if ((v10_25.getSkipAuthorSwitch() != 1) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.script.TokerTiktokVideoCityScript.v, v3_4.getNickName()))) {
                java.io.File v10_32 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v10_32 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v10_32 = 0;
                }
                if ((v10_32.getFilterExecutedSwitch() != 1) || (!com.yunke.helper.script.TokerTiktokVideoCityScript.m.contains(v3_4.getNickName()))) {
                    if (!v0_1.l()) {
                        String v12_14 = com.yunke.rpa.api.By.a;
                        java.io.File v10_1 = p36.N(v12_14.B("的头像"));
                        if (v10_1 == null) {
                            v10_1 = p36.N(v12_14.B("用户头像"));
                        }
                        String v15_1;
                        String v18_1 = com.yunke.helper.script.Script.a;
                        String v14_1 = v18_1.n();
                        if (v10_1 == null) {
                            v15_1 = 0;
                        } else {
                            v15_1 = 1;
                        }
                        java.util.Date v4_7;
                        if (v10_1 == null) {
                            v4_7 = 0;
                        } else {
                            v4_7 = v10_1.r();
                        }
                        String v7_14;
                        if (v10_1 == null) {
                            v7_14 = 0;
                        } else {
                            v7_14 = Boolean.valueOf(v10_1.R0());
                        }
                        java.util.Date v4_13;
                        okhttp3.MultipartBody$Part$Companion v13_12;
                        int v8_3 = new StringBuilder();
                        v8_3.append("个人信息内容获取commentFrameArrayNode avaterNode=");
                        v8_3.append(v15_1);
                        v8_3.append(" class=");
                        v8_3.append(v4_7);
                        v8_3.append(" visibleToUser=");
                        v8_3.append(v7_14);
                        com.yunke.util.j.a(v14_1, v8_3.toString());
                        if (v10_1 == null) {
                            v4_13 = "用户头像";
                            v13_12 = 0;
                        } else {
                            v13_12 = v10_1.unwrap();
                            v4_13 = "用户头像";
                        }
                        com.yunke.rpa.api.By.x(v12_14, v13_12, 0, 0, 4, 0);
                        v12_14.P0(1500);
                        String v11_20 = v12_14.q("ImageView").v("更多").r(1).P(3000);
                        if (v11_20 == null) {
                            v11_20 = v12_14.q("android.view.ViewGroup").v("更多").r(1).P(2000);
                        }
                        String v14_12;
                        okhttp3.MultipartBody$Part$Companion v13_17 = v18_1.n();
                        if (v11_20 == null) {
                            v14_12 = 0;
                        } else {
                            v14_12 = 1;
                        }
                        String v15_10;
                        if (v11_20 == null) {
                            v15_10 = 0;
                        } else {
                            v15_10 = v11_20.F();
                        }
                        String v6_0;
                        if (v11_20 == null) {
                            v6_0 = 0;
                        } else {
                            v6_0 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v11_20, 0, 0, 2, 0));
                        }
                        String v7_27 = new StringBuilder();
                        v7_27.append("个人信息内容获取moreNode !=");
                        v7_27.append(v14_12);
                        v7_27.append(" desc=");
                        v7_27.append(v15_10);
                        v7_27.append("  click=");
                        v7_27.append(v6_0);
                        com.yunke.util.j.a(v13_17, v7_27.toString());
                        v12_14.P0(1000);
                        String v11_28 = v12_14.q("TextView").r0("抖音号").P(3000);
                        if (v11_28 != null) {
                            String v11_30 = v11_28.Q0().substring(4);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_30, "this as java.lang.String).substring(startIndex)");
                            v3_4.setThirdUserId(v11_30);
                            com.yunke.rpa.api.By.h(v12_14, 0, 0, 2, 0);
                            v12_14.P0(1000);
                            if (!com.yunke.helper.script.TokerProtectListManager.a.j(1, v3_4.getThirdUserId())) {
                                if (!v0_1.l()) {
                                    okhttp3.MultipartBody$Part$Companion v13_23;
                                    android.app.Application v5_16 = com.yunke.rpa.uni.BySelector.Q(v12_14.q("TextView").n0("获赞"), 0, 1, 0);
                                    String v11_34 = v18_1.n();
                                    if (v5_16 == null) {
                                        v13_23 = 0;
                                    } else {
                                        v13_23 = 1;
                                    }
                                    String v18_3;
                                    if (v5_16 == null) {
                                        v18_3 = 0;
                                    } else {
                                        v18_3 = v5_16.u0();
                                    }
                                    String v14_17;
                                    if (v18_3 == null) {
                                        v14_17 = 0;
                                    } else {
                                        v14_17 = 1;
                                    }
                                    String v15_14;
                                    if (v5_16 == null) {
                                        v15_14 = 0;
                                    } else {
                                        String v15_12 = v5_16.u0();
                                        if (v15_12 == null) {
                                        } else {
                                            String v15_13 = v15_12.q();
                                            if (v15_13 == null) {
                                            } else {
                                                v15_14 = Integer.valueOf(v15_13.size());
                                            }
                                        }
                                    }
                                    android.app.Application v5_19;
                                    String v6_6 = new StringBuilder();
                                    v6_6.append("个人信息内容获取likeDescNode =");
                                    v6_6.append(v13_23);
                                    v6_6.append(" likeDescNode parent=");
                                    v6_6.append(v14_17);
                                    v6_6.append("  children size=");
                                    v6_6.append(v15_14);
                                    com.yunke.util.j.a(v11_34, v6_6.toString());
                                    if (v5_16 == null) {
                                        v5_19 = 0;
                                    } else {
                                        android.app.Application v5_17 = v5_16.u0();
                                        if (v5_17 == null) {
                                        } else {
                                            android.app.Application v5_18 = v5_17.u0();
                                            if (v5_18 == null) {
                                            } else {
                                                v5_19 = v5_18.I(v12_14.q("TextView"));
                                            }
                                        }
                                    }
                                    if ((v5_19 == null) || (v5_19.size() != 6)) {
                                        android.app.Application v5_20 = com.yunke.helper.accessibility.n.p();
                                        String v6_11 = com.yunke.helper.accessibility.n.c0("获赞", v5_20);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "findNumberBesideLabel(\"获赞\", numberNodes)");
                                        v3_4.setLike(v6_11);
                                        String v6_13 = com.yunke.helper.accessibility.n.c0("粉丝", v5_20);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "findNumberBesideLabel(\"粉丝\", numberNodes)");
                                        v3_4.setFollower(v6_13);
                                        android.app.Application v5_21 = com.yunke.helper.accessibility.n.c0("关注", v5_20);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_21, "findNumberBesideLabel(\"关注\", numberNodes)");
                                        v3_4.setFollowing(v5_21);
                                    } else {
                                        String v6_16 = v5_19.size();
                                        String v7_21 = 0;
                                        while (v7_21 < v6_16) {
                                            String v11_15 = ((com.yunke.rpa.uni.UiObject) v5_19.get(v7_21)).Q0();
                                            if (v7_21 == null) {
                                                if (android.text.TextUtils.isEmpty(v11_15)) {
                                                    v11_15 = "0";
                                                }
                                                v3_4.setLike(v11_15);
                                            } else {
                                                if (v7_21 == 2) {
                                                    if (android.text.TextUtils.isEmpty(v11_15)) {
                                                        v11_15 = "0";
                                                    }
                                                    v3_4.setFollowing(v11_15);
                                                } else {
                                                    if (v7_21 == 4) {
                                                        if (android.text.TextUtils.isEmpty(v11_15)) {
                                                            v11_15 = "0";
                                                        }
                                                        v3_4.setFollower(v11_15);
                                                    }
                                                }
                                            }
                                            v7_21++;
                                        }
                                    }
                                    android.app.Application v5_22 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                    if (v5_22 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                        v5_22 = 0;
                                    }
                                    okhttp3.MultipartBody$Part$Companion v13_24;
                                    if (v5_22.getFollowerMinSwitch() != 1) {
                                        v13_24 = 0;
                                    } else {
                                        v13_24 = 0;
                                        if (!kotlin.text.StringsKt.contains$default(v3_4.getFollower(), "万+", 0, 2, 0)) {
                                            if (!kotlin.text.StringsKt.contains$default(v3_4.getFollower(), "万", 0, 2, 0)) {
                                                android.app.Application v5_29 = Integer.parseInt(v3_4.getFollower());
                                                String v6_19 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (v6_19 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v6_19 = 0;
                                                }
                                                if (v5_29 >= v6_19.getFollowerMin()) {
                                                }
                                            } else {
                                                android.app.Application v5_30 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (v5_30 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v5_30 = 0;
                                                }
                                                if (v5_30.getFollowerMin() > 10000) {
                                                    android.app.Application v5_34 = (Double.parseDouble(kotlin.text.StringsKt.replace$default(v3_4.getFollower(), "万", "", 0, 4, 0)) * ((double) 10000));
                                                    String v7_39 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                    if (v7_39 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                        v7_39 = 0;
                                                    }
                                                    if (v5_34 >= ((double) v7_39.getFollowerMin())) {
                                                    }
                                                }
                                            }
                                            java.util.Date v1_47 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (v1_47 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v1_47 = 0;
                                            }
                                            java.util.Date v1_48 = v1_47.getFollowerMin();
                                            String v2_28 = new StringBuilder();
                                            v2_28.append("粉丝数小于");
                                            v2_28.append(v1_48);
                                            v2_28.append("，查询下一个");
                                            v0_1.a0(v2_28.toString());
                                            java.util.Date v1_51 = com.yunke.rpa.api.By.a;
                                            com.yunke.rpa.api.By.h(v1_51, 0, 0, 2, 0);
                                            v1_51.P0(800);
                                            com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                            return 0;
                                        }
                                    }
                                    android.app.Application v5_37 = com.yunke.rpa.api.By.a;
                                    String v6_24 = v5_37.q("TextView").w("男男").P(1000);
                                    if (v6_24 != null) {
                                        String v14 = 1;
                                    } else {
                                        v6_24 = com.yunke.rpa.uni.BySelector.Q(v5_37.q("TextView").n0("男"), 0, 1, v13_24);
                                    }
                                    String v11_41 = v5_37.q("TextView").w("女女").P(1000);
                                    if (v11_41 == null) {
                                        v11_41 = com.yunke.rpa.uni.BySelector.Q(v5_37.q("TextView").n0("女"), 0, 1, 0);
                                    }
                                    String v15_19;
                                    String v14_21;
                                    String v18_4;
                                    okhttp3.MultipartBody$Part$Companion v13_29;
                                    java.util.Date v1_56 = v5_37.q("TextView").z("男").x("岁").P(1000);
                                    if (v1_56 != null) {
                                        v18_4 = "mTaskConfig";
                                        v15_19 = "ImageView";
                                        v13_29 = 0;
                                        v14_21 = 1;
                                    } else {
                                        v18_4 = "mTaskConfig";
                                        v15_19 = "ImageView";
                                        v13_29 = 0;
                                        v14_21 = 1;
                                        v1_56 = com.yunke.rpa.uni.BySelector.Q(v5_37.q("TextView").r0("男").p0("岁"), 0, 1, 0);
                                    }
                                    double v25 = v11_41;
                                    String v9_12 = com.yunke.rpa.uni.BySelector.Q(v5_37.q("TextView").z("女").x("岁"), 0, v14_21, v13_29);
                                    if (v9_12 == null) {
                                        v9_12 = com.yunke.rpa.uni.BySelector.Q(v5_37.q("TextView").r0("女").p0("岁"), 0, v14_21, v13_29);
                                    }
                                    if ((v25 == 0) && (v9_12 == null)) {
                                        if ((v6_24 == null) && (v1_56 == null)) {
                                            java.io.File v10_11 = "";
                                        } else {
                                            v10_11 = "男";
                                        }
                                    } else {
                                        v10_11 = "女";
                                    }
                                    if (!android.text.TextUtils.isEmpty(v10_11)) {
                                        v3_4.setLabels(v10_11);
                                    }
                                    java.io.File v10_12 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                    if (v10_12 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                        v10_12 = 0;
                                    }
                                    if (v10_12.getSex() != 0) {
                                        java.io.File v10_14 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                        if (v10_14 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                            v10_14 = 0;
                                        }
                                        if ((v10_14.getSex() != 1) || ((v25 == 0) && (v9_12 == null))) {
                                            String v11_47 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (v11_47 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                                v11_47 = 0;
                                            }
                                            if ((v11_47.getSex() != 2) || ((v6_24 == null) && (v1_56 == null))) {
                                                if ((v6_24 == null) && ((v1_56 == null) && ((v25 == 0) && (v9_12 == null)))) {
                                                    v0_1.a0("性别不符合条件，查询下一个");
                                                    com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                                    v5_37.P0(800);
                                                    com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                    return 0;
                                                }
                                            } else {
                                                v0_1.a0("性别为{男}不符合条件，查询下一个");
                                                com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                                v5_37.P0(800);
                                                com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                return 0;
                                            }
                                        } else {
                                            v0_1.a0("性别为{女}不符合条件，查询下一个");
                                            com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                            v5_37.P0(800);
                                            com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                            return 0;
                                        }
                                    }
                                    if ((v1_56 == null) && (v9_12 == null)) {
                                        String v6_27 = -1;
                                    } else {
                                        if (v1_56 == null) {
                                            if (v9_12 == null) {
                                            } else {
                                                String v6_29 = String.valueOf(v9_12.F());
                                                String v7_45 = v9_12.Q0();
                                                if (android.text.TextUtils.isEmpty(v6_29)) {
                                                    v6_29 = v7_45;
                                                }
                                                v6_27 = com.yunke.helper.script.TokerTiktokVideoScript.a.C(v6_29, "女");
                                            }
                                        } else {
                                            String v6_31 = String.valueOf(v1_56.F());
                                            java.io.File v10_18 = v1_56.Q0();
                                            if (android.text.TextUtils.isEmpty(v6_31)) {
                                                v6_31 = v10_18;
                                            }
                                            v6_27 = com.yunke.helper.script.TokerTiktokVideoScript.a.C(v6_31, "男");
                                        }
                                    }
                                    if (v6_27 > null) {
                                        String v7_47 = v3_4.getLabels();
                                        java.io.File v10_21 = new StringBuilder();
                                        v10_21.append(v7_47);
                                        v10_21.append(",");
                                        v10_21.append(v6_27);
                                        v10_21.append("岁");
                                        v3_4.setLabels(v10_21.toString());
                                    }
                                    String v2_32 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                    if (v2_32 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                        v2_32 = 0;
                                    }
                                    if ((v2_32.getAgeGroupSwitch() == 1) && ((v1_56 != null) || (v9_12 != null))) {
                                        if (v6_27 > null) {
                                            java.util.Date v1_60 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (v1_60 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                                v1_60 = 0;
                                            }
                                            if (v1_60.getAgeGroupMin() < v6_27) {
                                                java.util.Date v1_62 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (v1_62 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                                    v1_62 = 0;
                                                }
                                                if (v1_62.getAgeGroupMax() > v6_27) {
                                                    if (v6_27 >= null) {
                                                        String v9_16;
                                                        java.util.Date v1_67 = v5_37.q("TextView").r0("IP：").P(1000);
                                                        if (v1_67 == null) {
                                                            v9_16 = "";
                                                        } else {
                                                            v9_16 = String.valueOf(v1_67.getText());
                                                        }
                                                        if (!android.text.TextUtils.isEmpty(v9_16)) {
                                                            java.util.Date v1_71 = v3_4.getLabels();
                                                            String v2_36 = new StringBuilder();
                                                            v2_36.append(v1_71);
                                                            v2_36.append(",");
                                                            v2_36.append(v9_16);
                                                            v3_4.setLabels(v2_36.toString());
                                                        }
                                                        java.util.Date v1_74 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                        if (v1_74 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                                            v1_74 = 0;
                                                        }
                                                        okhttp3.MultipartBody$Part$Companion v13_34;
                                                        if (v1_74.getLocations().isEmpty()) {
                                                            v13_34 = 0;
                                                        } else {
                                                            if (!android.text.TextUtils.isEmpty(v9_16)) {
                                                                String v6_32 = kotlin.text.StringsKt.replace$default(v9_16, "IP：", "", 0, 4, 0);
                                                                if (!android.text.TextUtils.isEmpty(v6_32)) {
                                                                    java.util.Date v1_79 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                                    if (v1_79 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(v18_4);
                                                                        v1_79 = 0;
                                                                    }
                                                                    java.util.Date v1_80 = v1_79.getLocations();
                                                                    android.app.Application v5_40 = new java.util.ArrayList();
                                                                    java.util.Date v1_81 = v1_80.iterator();
                                                                    while (v1_81.hasNext()) {
                                                                        String v7_16 = v1_81.next();
                                                                        if (kotlin.text.StringsKt.contains$default(v6_32, ((String) v7_16), 0, 2, 0)) {
                                                                            v5_40.add(v7_16);
                                                                        }
                                                                        v0_1.a0("年龄不符合，查询下一个");
                                                                        com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                                                        v5_37.P0(800);
                                                                        com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                                        return 0;
                                                                    }
                                                                    v13_34 = 0;
                                                                    if (v5_40.isEmpty()) {
                                                                        v0_1.a0("地址不符合，查询下一个");
                                                                        java.util.Date v1_24 = com.yunke.rpa.api.By.a;
                                                                        com.yunke.rpa.api.By.h(v1_24, 0, 0, 2, 0);
                                                                        v1_24.P0(800);
                                                                        com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    v0_1.a0("地址不符合，查询下一个");
                                                                    com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                                                    v5_37.P0(1000);
                                                                    com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                                    return 0;
                                                                }
                                                            } else {
                                                                v0_1.a0("地址不符合，查询下一个");
                                                                com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                                                v5_37.P0(800);
                                                                com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                                return 0;
                                                            }
                                                        }
                                                        if (!v0_1.l()) {
                                                            java.util.Date v1_84 = com.yunke.rpa.api.By.a;
                                                            String v2_41 = com.yunke.rpa.uni.BySelector.Q(v1_84.R0("私密账号").m("TextView"), 0, 1, v13_34);
                                                            com.yunke.rpa.uni.UiObject vtmp216 = com.yunke.rpa.uni.BySelector.Q(v1_84.R0("账号已经注销").m("TextView"), 0, 1, v13_34);
                                                            if (v2_41 == null) {
                                                                if (vtmp216 == null) {
                                                                    String v6_34;
                                                                    String v2_44 = com.yunke.rpa.uni.BySelector.Q(v1_84.q(v15_19).z(v4_13), 0, 1, v13_34);
                                                                    java.util.Date v4_16 = com.yunke.helper.script.Script.a;
                                                                    android.app.Application v5_45 = v4_16.n();
                                                                    if (v2_44 == null) {
                                                                        v6_34 = 0;
                                                                    } else {
                                                                        v6_34 = 1;
                                                                    }
                                                                    String v23;
                                                                    String v18_0;
                                                                    String v14_2;
                                                                    String v7_54 = new StringBuilder();
                                                                    v7_54.append("userAvatarNode!=null ");
                                                                    v7_54.append(v6_34);
                                                                    com.yunke.util.j.a(v5_45, v7_54.toString());
                                                                    android.app.Application v5_47 = v0_1.D(v3_4.getComment(), p37, 1);
                                                                    try {
                                                                        if (v2_44 == null) {
                                                                            v18_0 = v2_44;
                                                                            v23 = v5_47;
                                                                            v14_2 = 1;
                                                                        } else {
                                                                            try {
                                                                                String v7_56 = v0_1.K(v3_4.getThirdUserId());
                                                                                v1_84.P0(1000);
                                                                            } catch (Exception) {
                                                                                v18_0 = v2_44;
                                                                                v23 = v5_47;
                                                                                v14_2 = 1;
                                                                                v0_1 = v0_1.k0(v14_2);
                                                                            } catch (Exception) {
                                                                            }
                                                                            if (v7_56 != null) {
                                                                                v18_0 = v2_44;
                                                                                v23 = v5_47;
                                                                                if (v7_56.getUrl().length() != 0) {
                                                                                    v3_4.setAvatar(v7_56.getUrl());
                                                                                } else {
                                                                                    String v2_48 = new java.io.File(v7_56.getImgPath());
                                                                                    String v2_52 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v2_48.getName(), okhttp3.RequestBody.Companion.create(v2_48, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                                                                    if (v2_52.body() == null) {
                                                                                    } else {
                                                                                        int v8_14;
                                                                                        String v2_54 = ((com.yunke.entity.YunkeDataEntity) v2_52.body());
                                                                                        if (v2_54 == null) {
                                                                                            v8_14 = 0;
                                                                                        } else {
                                                                                            String v2_56 = ((com.yunke.common.net.entity.FileEntity) v2_54.getData());
                                                                                            if (v2_56 == null) {
                                                                                            } else {
                                                                                                v8_14 = v2_56.getFilePath();
                                                                                            }
                                                                                        }
                                                                                        if (v8_14 == 0) {
                                                                                            v8_14 = "";
                                                                                        }
                                                                                        if (v8_14.length() <= 0) {
                                                                                        } else {
                                                                                            v3_4.setAvatar(v8_14);
                                                                                            java.util.Date v4_22 = com.yunke.helper.UiApp.mContext;
                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_22, "mContext");
                                                                                            java.util.Date v1_88 = com.yunke.repository.db.AppDB.Companion.get(v4_22).getAppAvatarDao();
                                                                                            v7_56.setUrl(v8_14);
                                                                                            v7_56.setUploadTime(new java.util.Date());
                                                                                            v1_88.updateAvatar(v7_56);
                                                                                            v7_56.setUrl(v8_14);
                                                                                            v7_56.setUploadTime(new java.util.Date());
                                                                                            v0_1 = v0_1.r0(v7_56);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                com.yunke.util.j.a(v4_16.n(), "个人信息获取的实体为空");
                                                                                int v8_16 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                                                                                v8_16.setTiktokId(v3_4.getThirdUserId());
                                                                                v8_16.setCreateTime(new java.util.Date());
                                                                                v0_1 = v0_1.k0(0);
                                                                                Thread.sleep(1000);
                                                                                java.util.Date v4_31;
                                                                                String v7_63;
                                                                                if (!com.yunke.helper.utils.k.f()) {
                                                                                    java.util.Date v4_30 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).h(com.yunke.helper.utils.k.f(), com.yunke.helper.UiApp.mContext);
                                                                                    v7_63 = v4_30;
                                                                                    v4_31 = com.yunke.rpa.capture.k.w(v4_30);
                                                                                } else {
                                                                                    v4_31 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).g(com.yunke.helper.UiApp.mContext);
                                                                                    v7_63 = 0;
                                                                                }
                                                                                String v9_23 = com.yunke.rpa.api.By.a;
                                                                                v9_23.P0(1500);
                                                                                if (v4_31 == null) {
                                                                                    java.util.Date v4_36 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).l(com.yunke.helper.UiApp.mContext);
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_36, "getInstance(\n           …iceImgUrl(UiApp.mContext)");
                                                                                    com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).n(v4_36);
                                                                                    v9_23.P0(1500);
                                                                                    v4_31 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).i(com.yunke.helper.UiApp.mContext, v4_36);
                                                                                }
                                                                                v14_2 = 1;
                                                                                v0_1 = v0_1.k0(1);
                                                                                String v7_67;
                                                                                String v9_26 = com.yunke.helper.script.Script.a;
                                                                                java.io.File v10_46 = v9_26.n();
                                                                                if (v7_63 == null) {
                                                                                    v7_67 = 0;
                                                                                } else {
                                                                                    v7_67 = 1;
                                                                                }
                                                                                String v11_57 = new StringBuilder();
                                                                                v11_57.append("image!=null ");
                                                                                v11_57.append(v7_67);
                                                                                v11_57.append(" ");
                                                                                com.yunke.util.j.a(v10_46, v11_57.toString());
                                                                                if ((v4_31 == null) || (v8_16.getTiktokId().length() <= 0)) {
                                                                                } else {
                                                                                    String v7_1;
                                                                                    String v7_73 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                                                                                    String v11_59 = new StringBuilder();
                                                                                    v11_59.append(v7_73);
                                                                                    v11_59.append(java.io.File.separator);
                                                                                    v11_59.append("tiktok");
                                                                                    String v7_75 = v11_59.toString();
                                                                                    String v11_60 = v3_4.getThirdUserId();
                                                                                    String v12_17 = new StringBuilder();
                                                                                    v12_17.append(v11_60);
                                                                                    v12_17.append(".webp");
                                                                                    java.io.File v10_52 = new java.io.File(v7_75, v12_17.toString());
                                                                                    java.util.Date v4_1 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v4_31, v2_44.l().left, v2_44.l().top, v2_44.l().width(), v2_44.l().height()));
                                                                                    if (android.os.Build$VERSION.SDK_INT < 30) {
                                                                                        v7_1 = android.graphics.Bitmap$CompressFormat.WEBP;
                                                                                    } else {
                                                                                        v7_1 = com.yunke.helper.script.i.a();
                                                                                    }
                                                                                    java.util.Date v4_2 = com.blankj.utilcode.util.l0.u0(v4_1, v10_52, v7_1);
                                                                                    String v7_2 = v9_26.n();
                                                                                    String v11_2 = new StringBuilder();
                                                                                    v11_2.append("ScreenCaptureManager saveAvatar ");
                                                                                    v11_2.append(v4_2);
                                                                                    com.yunke.util.j.a(v7_2, v11_2.toString());
                                                                                    if (v4_2 == null) {
                                                                                    } else {
                                                                                        java.util.Date v4_3 = v10_52.getAbsolutePath();
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "avatarFile.absolutePath");
                                                                                        v8_16.setImgPath(v4_3);
                                                                                        java.util.Date v4_4 = com.yunke.repository.db.AppDB.Companion;
                                                                                        String v7_4 = com.yunke.helper.UiApp.mContext;
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "mContext");
                                                                                        v4_4.get(v7_4).getAppAvatarDao().insertAvatar(v8_16);
                                                                                        v0_1 = v0_1.g(v8_16);
                                                                                        v18_0 = v2_44;
                                                                                        v23 = v5_47;
                                                                                        String v2_9;
                                                                                        com.yunke.helper.script.Script v16_0 = v9_26;
                                                                                        String v2_6 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v10_52.getName(), okhttp3.RequestBody.Companion.create(v10_52, okhttp3.MediaType.Companion.parse("*/*")))).execute().body());
                                                                                        if (v2_6 == null) {
                                                                                            v2_9 = 0;
                                                                                        } else {
                                                                                            String v2_8 = ((com.yunke.common.net.entity.FileEntity) v2_6.getData());
                                                                                            if (v2_8 == null) {
                                                                                            } else {
                                                                                                v2_9 = v2_8.getFilePath();
                                                                                            }
                                                                                        }
                                                                                        if (v2_9 == null) {
                                                                                            v2_9 = "";
                                                                                        }
                                                                                        android.app.Application v5_2 = v16_0.n();
                                                                                        String v7_11 = new StringBuilder();
                                                                                        v7_11.append("uploadAvatar fileUrl ");
                                                                                        v7_11.append(v2_9);
                                                                                        v7_11.append(" ");
                                                                                        com.yunke.util.j.a(v5_2, v7_11.toString());
                                                                                        if (v2_9.length() <= 0) {
                                                                                        } else {
                                                                                            v3_4.setAvatar(v2_9);
                                                                                            android.app.Application v5_4 = com.yunke.helper.UiApp.mContext;
                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "mContext");
                                                                                            java.util.Date v1_2 = v4_4.get(v5_4).getAppAvatarDao();
                                                                                            v8_16.setUrl(v2_9);
                                                                                            v8_16.setUploadTime(new java.util.Date());
                                                                                            v1_2.updateAvatar(v8_16);
                                                                                            v8_16.setUrl(v2_9);
                                                                                            v8_16.setUploadTime(new java.util.Date());
                                                                                            v0_1 = v0_1.r0(v8_16);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (Exception) {
                                                                    }
                                                                    if (!v0_1.l()) {
                                                                        String v11_7;
                                                                        java.util.Date v1_7 = com.yunke.helper.script.Script.a.n();
                                                                        if (v18_0 == null) {
                                                                            v11_7 = 0;
                                                                        } else {
                                                                            v11_7 = v14_2;
                                                                        }
                                                                        String v2_11 = new StringBuilder();
                                                                        v2_11.append("个人信息");
                                                                        v2_11.append(v11_7);
                                                                        com.yunke.util.j.a(v1_7, v2_11.toString());
                                                                        if (v0_1.u()) {
                                                                            v0_1.v(v3_4);
                                                                        }
                                                                        if (!v0_1.l()) {
                                                                            String v7_13;
                                                                            android.app.Application v5_5;
                                                                            if (!android.text.TextUtils.isEmpty(v23)) {
                                                                                v7_13 = 0;
                                                                                v5_5 = v23;
                                                                            } else {
                                                                                v7_13 = 0;
                                                                                v5_5 = v0_1.D(v3_4.getComment(), p37, 0);
                                                                            }
                                                                            if ((v0_1.W()) && ((!android.text.TextUtils.isEmpty(v5_5)) && (!v0_1.o(v5_5, v3_4)))) {
                                                                                java.util.Date v1_15 = com.yunke.rpa.api.By.a;
                                                                                v1_15.P0(1000);
                                                                                com.yunke.rpa.api.By.h(v1_15, v7_13, v7_13, 2, 0);
                                                                                v1_15.P0(1000);
                                                                            }
                                                                            if (!v0_1.l()) {
                                                                                if ((v0_1.c0()) && (!android.text.TextUtils.isEmpty(v5_5))) {
                                                                                    v0_1.i0(p36, v3_4, v5_5);
                                                                                }
                                                                                if ((!v0_1.l()) && (!com.yunke.helper.script.TokerTiktokVideoCityScript.m.contains(v3_4.getNickName()))) {
                                                                                    com.yunke.helper.script.TokerTiktokVideoCityScript.m.add(v3_4.getNickName());
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    return v3_4;
                                                                } else {
                                                                    v3_4.setCustomerType(2);
                                                                    com.yunke.rpa.api.By.h(v1_84, 0, 0, 2, v13_34);
                                                                    v1_84.P0(800);
                                                                    return v3_4;
                                                                }
                                                            } else {
                                                                v3_4.setCustomerType(1);
                                                                com.yunke.rpa.api.By.h(v1_84, 0, 0, 2, v13_34);
                                                                v1_84.P0(800);
                                                                return v3_4;
                                                            }
                                                        } else {
                                                            return v13_34;
                                                        }
                                                    } else {
                                                        v0_1.a0("年龄不符合，查询下一个");
                                                        com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                                        v5_37.P0(800);
                                                        com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                                        return 0;
                                                    }
                                                }
                                            }
                                            v0_1.a0("年龄不符合，查询下一个");
                                            com.yunke.rpa.api.By.h(v5_37, 0, 0, 2, 0);
                                            v5_37.P0(800);
                                            com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                            return 0;
                                        }
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                                java.util.Date v1_34 = v18_1.n();
                                String v2_17 = v3_4.getThirdUserId();
                                String v3_1 = v3_4.getNickName();
                                java.util.Date v4_11 = new StringBuilder();
                                v4_11.append("白名单命中，跳过 id=");
                                v4_11.append(v2_17);
                                v4_11.append(" name=");
                                v4_11.append(v3_1);
                                com.yunke.util.j.a(v1_34, v4_11.toString());
                                com.yunke.rpa.api.By.h(v12_14, 0, 0, 2, 0);
                                v12_14.P0(800);
                                return 0;
                            }
                        } else {
                            com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                            com.yunke.util.j.a(v18_1.n(), "个人信息内容获取失败");
                            if (v12_14.q("android.widget.ImageView").v("放大评论区").w0(1).P(1000) == null) {
                                if (v12_14.z(v5_14).w0(1).P(1000) == null) {
                                    com.yunke.rpa.api.By.h(v12_14, 0, 0, 2, 0);
                                    v12_14.P0(800);
                                    return 0;
                                } else {
                                    com.yunke.util.j.a(v18_1.n(), "没有进入到个人信息页22");
                                    return 0;
                                }
                            } else {
                                com.yunke.util.j.a(v18_1.n(), "没有进入到个人信息页");
                                return 0;
                            }
                        }
                    } else {
                        return 0;
                    }
                } else {
                    v0_1.a0("过滤当前用户");
                    com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                    return 0;
                }
            } else {
                v0_1.a0("跳过视频作者");
                com.yunke.helper.script.TokerTiktokVideoCityScript.z = 1;
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final int k()
    {
        int v1 = 0;
        if (this.M() != null) {
            java.util.Iterator v0_7 = this.M();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            if (v0_7.getVideos().size() > 0) {
                java.util.Iterator v0_2 = this.M();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                java.util.Iterator v0_3 = v0_2.getVideos();
                java.util.ArrayList v2_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
                java.util.Iterator v0_4 = v0_3.iterator();
                while (v0_4.hasNext()) {
                    v1 += ((com.yunke.repository.model.TokerExecuteVideoModel) v0_4.next()).getCustomers().size();
                    v2_1.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        java.util.Iterator v0_6 = com.yunke.helper.script.Script.a.n();
        java.util.ArrayList v2_3 = new StringBuilder();
        v2_3.append("checkCount count=");
        v2_3.append(v1);
        com.yunke.util.j.a(v0_6, v2_3.toString());
        return v1;
    }

    private final void k0(boolean p5)
    {
        try {
            com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
            v0.h0(p5);
            com.yunke.rpa.api.By.a.P0(800);
            v0.d0(p5);
        } catch (Exception) {
        }
        return;
    }

    private final boolean l()
    {
        if (!com.yunke.helper.script.TokerTiktokVideoCityScript.p) {
            int v2_0;
            String v0_5 = com.yunke.helper.script.Script.a;
            if ((!v0_5.h()) && (v0_5.o())) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            if (v2_0 != 0) {
                String v3_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.B;
                if (v3_0 == null) {
                    com.yunke.helper.script.TokerTiktokVideoCityScript.B = (v3_0 + 1);
                    com.yunke.util.j.a(v0_5.n(), "任务主动中断");
                    if (com.yunke.helper.script.TokerTiktokVideoCityScript.n.length() > 0) {
                        this.Z(com.yunke.helper.script.TokerTiktokVideoCityScript.n, 1);
                    }
                }
            }
            return v2_0;
        } else {
            return 1;
        }
    }

    private final boolean m(int p7, String p8)
    {
        com.yunke.rpa.api.By.a.P0(1000);
        long v0_2 = com.blankj.utilcode.util.p1.Y(com.blankj.utilcode.util.p1.M(), p8, 86400000);
        int v3 = 1;
        if (p7 != -1) {
            if (p7 <= 5) {
                if (((p7 == null) && (v0_2 < 8)) || (((p7 == 1) && (v0_2 < 16)) || (((p7 == 2) && (v0_2 < 31)) || ((p7 == 3) && (v0_2 < 91))))) {
                    long v2_9 = com.yunke.helper.script.Script.a.n();
                    long v4_6 = new StringBuilder();
                    v4_6.append("时间判断=");
                    v4_6.append(p8);
                    v4_6.append("  diff=");
                    v4_6.append(v0_2);
                    v4_6.append("--type=");
                    v4_6.append(p7);
                    v4_6.append("--checkTime=");
                    v4_6.append(v3);
                    com.yunke.util.j.a(v2_9, v4_6.toString());
                    return v3;
                }
            } else {
                if (v0_2 < ((long) p7)) {
                    v2_9 = com.yunke.helper.script.Script.a.n();
                    v4_6 = new StringBuilder();
                    v4_6.append("时间判断=");
                    v4_6.append(p8);
                    v4_6.append("  diff=");
                    v4_6.append(v0_2);
                    v4_6.append("--type=");
                    v4_6.append(p7);
                    v4_6.append("--checkTime=");
                    v4_6.append(v3);
                    com.yunke.util.j.a(v2_9, v4_6.toString());
                    return v3;
                }
            }
            v3 = 0;
        }
        v2_9 = com.yunke.helper.script.Script.a.n();
        v4_6 = new StringBuilder();
        v4_6.append("时间判断=");
        v4_6.append(p8);
        v4_6.append("  diff=");
        v4_6.append(v0_2);
        v4_6.append("--type=");
        v4_6.append(p7);
        v4_6.append("--checkTime=");
        v4_6.append(v3);
        com.yunke.util.j.a(v2_9, v4_6.toString());
        return v3;
    }

    public static synthetic boolean m0(com.yunke.helper.script.TokerTiktokVideoCityScript p6, com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, Boolean p9, boolean p10, com.yunke.repository.db.table.AppInstanceModel p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = "";
        }
        if ((p12 & 4) != 0) {
            p9 = Boolean.FALSE;
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        return p6.l0(p7, p8, p9, p10, p11);
    }

    private final boolean n()
    {
        void v0_0 = this;
        while (!v0_0.l()) {
            if (!v0_0.R()) {
                String v11_10;
                com.yunke.helper.script.TokerTiktokVideoCityScript.i = System.currentTimeMillis();
                String v1_0 = com.yunke.rpa.api.By.a;
                v1_0.P0(1300);
                int v6_1 = new com.yunke.repository.model.TokerExecuteVideoModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                String v4_24 = com.yunke.rpa.uni.BySelector.Q(v1_0.S0("直播间").w0(1), 0, 1, 0);
                String v9_6 = com.yunke.helper.script.Script.a;
                int v10_5 = v9_6.n();
                if (v4_24 == null) {
                    v11_10 = 0;
                } else {
                    v11_10 = v4_24.Q0();
                }
                com.yunke.rpa.uni.UiObject v12_9 = new StringBuilder();
                v12_9.append("advNode！=null  liveNode !=null  liveNode text=");
                v12_9.append(v11_10);
                com.yunke.util.j.a(v10_5, v12_9.toString());
                if (v4_24 == null) {
                    if (!v0_0.l()) {
                        if (!com.yunke.helper.script.TokerTiktokVideoCityScript.g) {
                            v0_0.U();
                        }
                        com.yunke.rpa.uni.UiObject v12_11;
                        com.yunke.helper.script.TokerTiktokVideoCityScript.g = 0;
                        String v4_48 = v1_0.X("com.ss.android.ugc.aweme:id/title").m("TextView").r0("@").w0(1).P(1500);
                        String v9_18 = v9_6.n();
                        if (v4_48 == null) {
                            v12_11 = 0;
                        } else {
                            v12_11 = 1;
                        }
                        String v13_3;
                        if (v4_48 == null) {
                            v13_3 = 0;
                        } else {
                            v13_3 = v4_48.Q0();
                        }
                        int v14_5 = new StringBuilder();
                        v14_5.append("titleNode ");
                        v14_5.append(v12_11);
                        v14_5.append("  text=");
                        v14_5.append(v13_3);
                        com.yunke.util.j.a(v9_18, v14_5.toString());
                        if (v4_48 != null) {
                            String v9_0 = v4_48.Q0();
                            if (kotlin.text.StringsKt.contains$default(v9_0, "@", 0, 2, 0)) {
                                v9_0 = v9_0.substring(1);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_0, "this as java.lang.String).substring(startIndex)");
                                String v1_3 = com.yunke.rpa.uni.BySelector.G(v1_0.n(v4_48.l().left, (com.blankj.utilcode.util.g1.c() / 2), v4_48.l().right, v4_48.l().top).m("TextView"), 0, 1, 0);
                                if ((v1_3 != null) && (!v1_3.isEmpty())) {
                                    String v4_5 = v1_3.size();
                                    long v7_2 = 0;
                                    int v8_0 = 0;
                                    while (v7_2 < v4_5) {
                                        String v11_5 = ((com.yunke.rpa.uni.UiObject) v1_3.get(v7_2)).Q0();
                                        if ((!android.text.TextUtils.isEmpty(v11_5)) && ((kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "购物")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "小游戏")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "游戏")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "咨询")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "应用")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "预约")) || (kotlin.jvm.internal.Intrinsics.areEqual(v11_5, "玩乐"))))))))) {
                                            v8_0 = 1;
                                        }
                                        if ((android.text.TextUtils.isEmpty(v11_5)) || (!kotlin.text.StringsKt.contains$default(v11_5, "km", 0, 2, 0))) {
                                            v7_2++;
                                        } else {
                                            v6_1.setShopDistance(v11_5);
                                            break;
                                        }
                                    }
                                    if (v8_0 != 0) {
                                        v0_0 = v0_0.a0("不是同城视频").g0();
                                    }
                                }
                            }
                            String v1_5 = com.yunke.rpa.api.By.a;
                            com.yunke.rpa.api.By.Q0(v1_5, 0, 1, 0);
                            String v4_7 = new StringBuilder();
                            v4_7.append("进入");
                            v4_7.append(v9_0);
                            v4_7.append("的视频");
                            void v0_2 = v0_0.a0(v4_7.toString());
                            com.yunke.rpa.api.By.Q0(v1_5, 0, 1, 0);
                            v6_1.setAuthor(v9_0);
                            if (!com.yunke.helper.script.TokerProtectListManager.a.i(1, v9_0)) {
                                int v8_2;
                                String v4_15 = com.yunke.rpa.uni.BySelector.Q(v1_5.X("com.ss.android.ugc.aweme:id/desc").m("TextView").w0(1), 0, 1, 0);
                                if (v4_15 == null) {
                                    v8_2 = "";
                                } else {
                                    v8_2 = v4_15.Q0();
                                    if (v8_2 == 0) {
                                    }
                                }
                                String v4_16;
                                int v18_1;
                                String v11_8 = com.yunke.helper.script.Script.a;
                                int v15_20 = v11_8.n();
                                if (v4_15 == null) {
                                    v4_16 = 0;
                                    v18_1 = 1;
                                } else {
                                    v4_16 = 1;
                                    v18_1 = 1;
                                }
                                int v2_3;
                                long v3_1 = new StringBuilder();
                                v3_1.append("descNode ");
                                v3_1.append(v4_16);
                                v3_1.append("  text=");
                                v3_1.append(v8_2);
                                com.yunke.util.j.a(v15_20, v3_1.toString());
                                if (v8_2.length() != 0) {
                                    v2_3 = 0;
                                } else {
                                    v2_3 = v18_1;
                                }
                                int v2_4;
                                if (v2_3 == 0) {
                                    v2_4 = v8_2;
                                } else {
                                    v2_4 = "暂无标题内容";
                                }
                                v6_1.setTitle(v2_4);
                                long v3_3 = new StringBuilder();
                                v3_3.append(v9_0);
                                v3_3.append(v2_4);
                                int v2_5 = v3_3.toString();
                                com.yunke.helper.script.TokerTiktokVideoCityScript.v = v9_0;
                                if (!kotlin.text.StringsKt.contains$default(v8_2, "广告", 0, 2, 0)) {
                                    if (com.yunke.helper.script.TokerTiktokVideoCityScript.h.contains(v2_5)) {
                                        String v22_0 = v11_8;
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5, com.yunke.helper.script.TokerTiktokVideoCityScript.t)) {
                                            com.yunke.helper.script.TokerTiktokVideoCityScript.u = 0;
                                        } else {
                                            String v1_9 = com.yunke.helper.script.TokerTiktokVideoCityScript.u;
                                            if (v1_9 <= 10) {
                                                com.yunke.helper.script.TokerTiktokVideoCityScript.u = (v1_9 + 1);
                                            } else {
                                                com.yunke.helper.script.TokerTiktokVideoCityScript.o = 1;
                                                return 1;
                                            }
                                        }
                                        String v1_11 = v22_0.n();
                                        com.yunke.rpa.uni.UiObject v5_1 = new StringBuilder();
                                        v5_1.append(com.yunke.helper.script.TokerTiktokVideoCityScript.t);
                                        v5_1.append("---");
                                        v5_1.append(com.yunke.helper.script.TokerTiktokVideoCityScript.u);
                                        com.yunke.util.j.a(v1_11, v5_1.toString());
                                        void v0_3 = v0_2.g0();
                                        com.yunke.helper.script.TokerTiktokVideoCityScript.t = v2_5;
                                        v0_0 = v0_3.a0("视频浏览过，准备匹配下一条视频");
                                    } else {
                                        String v4_20;
                                        com.yunke.helper.script.TokerTiktokVideoCityScript.h.add(v2_5);
                                        long v3_14 = v18_1;
                                        int v2_10 = com.yunke.rpa.uni.BySelector.Q(v1_5.q("TextView").z("发布时间：").w0(v3_14), 0, v3_14, 0);
                                        long v3_15 = v11_8.n();
                                        if (v2_10 == 0) {
                                            v4_20 = 0;
                                        } else {
                                            v4_20 = 1;
                                        }
                                        int v8_4;
                                        if (v2_10 == 0) {
                                            v8_4 = 0;
                                        } else {
                                            v8_4 = v2_10.F();
                                        }
                                        String v9_2;
                                        if (v2_10 == 0) {
                                            v9_2 = 0;
                                        } else {
                                            v9_2 = v2_10.Q0();
                                        }
                                        int v2_11;
                                        int v10_2 = new StringBuilder();
                                        v10_2.append("releaseTime ");
                                        v10_2.append(v4_20);
                                        v10_2.append("  desc=");
                                        v10_2.append(v8_4);
                                        v10_2.append(" text=");
                                        v10_2.append(v9_2);
                                        com.yunke.util.j.a(v3_15, v10_2.toString());
                                        if (v2_10 == 0) {
                                            v2_11 = "";
                                        } else {
                                            v2_11 = v2_10.Q0();
                                            if (v2_11 == 0) {
                                            }
                                        }
                                        long v3_18;
                                        if (!kotlin.text.StringsKt.contains$default(v2_11, " · ", 0, 2, 0)) {
                                            v3_18 = "";
                                        } else {
                                            String v9_3 = v2_11.substring(3);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "this as java.lang.String).substring(startIndex)");
                                            v3_18 = com.yunke.common.util.DateUtils.a.b(v9_3);
                                            String v9_4 = v11_8.n();
                                            int v2_12 = v2_11.substring(3);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "this as java.lang.String).substring(startIndex)");
                                            int v8_10 = new StringBuilder();
                                            v8_10.append("videoReleaseTimeStr ");
                                            v8_10.append(v2_12);
                                            v8_10.append(" videoReleaseTime=");
                                            v8_10.append(v3_18);
                                            com.yunke.util.j.a(v9_4, v8_10.toString());
                                        }
                                        if (!v0_2.l()) {
                                            int v2_17;
                                            if (v3_18.length() != 0) {
                                                v2_17 = 0;
                                            } else {
                                                v2_17 = 1;
                                            }
                                            if (v2_17 != 0) {
                                                int v2_18 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (v2_18 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v2_18 = 0;
                                                }
                                                if (v2_18.getPublicationDay() != -1) {
                                                    v0_0 = v0_2.g0();
                                                }
                                            }
                                            int v2_20 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (v2_20 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v2_20 = 0;
                                            }
                                            int v2_22 = v0_2.m(v2_20.getPublicationDay(), v3_18);
                                            if (v2_22 == 0) {
                                                v0_0 = v0_2.a0("视频时间不匹配 准备匹配下一条视频").g0();
                                            } else {
                                                int v10_6;
                                                int v10_4 = 1;
                                                String v9_11 = com.yunke.rpa.uni.BySelector.Q(v1_5.q("LinearLayout").r(1).w("点赞").w0(v10_4), 0, v10_4, 0);
                                                com.yunke.rpa.uni.UiObject v12_7 = com.yunke.rpa.uni.BySelector.Q(v1_5.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
                                                long v3_25 = com.yunke.rpa.uni.BySelector.Q(v1_5.q("LinearLayout").r(1).w("收藏").w0(v10_4), 0, v10_4, 0);
                                                com.yunke.rpa.uni.UiObject v5_5 = v11_8.n();
                                                if (v9_11 == null) {
                                                    v10_6 = 0;
                                                } else {
                                                    v10_6 = 1;
                                                }
                                                String v9_12;
                                                if (v9_11 == null) {
                                                    v9_12 = 0;
                                                } else {
                                                    v9_12 = v9_11.F();
                                                }
                                                int v14_3;
                                                if (v12_7 == null) {
                                                    v14_3 = 0;
                                                } else {
                                                    v14_3 = 1;
                                                }
                                                int v15_22;
                                                if (v12_7 == null) {
                                                    v15_22 = 0;
                                                } else {
                                                    v15_22 = v12_7.F();
                                                }
                                                long v3_26;
                                                String v20_0 = v3_25;
                                                if (v3_25 == 0) {
                                                    v3_26 = 0;
                                                } else {
                                                    v3_26 = 1;
                                                }
                                                String v20_1;
                                                long v7_8;
                                                if (v20_0 == null) {
                                                    v20_1 = "";
                                                    v7_8 = 0;
                                                } else {
                                                    v20_1 = "";
                                                    v7_8 = v20_0.F();
                                                }
                                                long v3_28;
                                                int v8_13 = new StringBuilder();
                                                String v22_1 = v11_8;
                                                v8_13.append("videoLiveNode ");
                                                v8_13.append(v10_6);
                                                v8_13.append("  desc=");
                                                v8_13.append(v9_12);
                                                v8_13.append(" videoCommentNode=");
                                                v8_13.append(v14_3);
                                                v8_13.append(" desc=");
                                                v8_13.append(v15_22);
                                                v8_13.append("  videoCollectionNode=");
                                                v8_13.append(v3_26);
                                                v8_13.append(" desc=");
                                                v8_13.append(v7_8);
                                                com.yunke.util.j.a(v5_5, v8_13.toString());
                                                if (v12_7 == null) {
                                                    v3_28 = v20_1;
                                                } else {
                                                    v3_28 = v12_7.F();
                                                    if (v3_28 == 0) {
                                                    }
                                                }
                                                String v4_28;
                                                if (v3_28.length() <= 0) {
                                                    v4_28 = 0;
                                                } else {
                                                    v4_28 = 1;
                                                }
                                                if ((v4_28 == null) || ((v3_28.length() <= 2) || (!kotlin.text.StringsKt.endsWith$default(v3_28, "，按钮", 0, 2, 0)))) {
                                                    long v7_10 = v20_1;
                                                } else {
                                                    int v23 = v3_28;
                                                    long v3_30 = v23.substring(2, kotlin.text.StringsKt.indexOf$default(v23, "，按钮", 0, 0, 6, 0));
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_30, "this as java.lang.String…ing(startIndex, endIndex)");
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_30, "写评论")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_30, "评论"))) {
                                                    } else {
                                                        v7_10 = v3_30;
                                                    }
                                                }
                                                long v3_32;
                                                if (v7_10.length() <= 0) {
                                                    v3_32 = 0;
                                                } else {
                                                    v3_32 = 1;
                                                }
                                                if (v3_32 == 0) {
                                                    v0_0 = v0_2.a0("视频时没有评论 准备匹配下一条视频").g0();
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v5_7;
                                                    long v3_33 = v22_1.n();
                                                    if (v12_7 == null) {
                                                        v5_7 = 0;
                                                    } else {
                                                        v5_7 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v12_7, 0, 0, 2, 0));
                                                    }
                                                    String v4_39 = new StringBuilder();
                                                    v4_39.append("videoCommentNode commentCount=");
                                                    v4_39.append(v7_10);
                                                    v4_39.append("click= ");
                                                    v4_39.append(v5_7);
                                                    v4_39.append(" ");
                                                    com.yunke.util.j.a(v3_33, v4_39.toString());
                                                    v1_5.P0(1000);
                                                    void v0_6 = v0_2.a0("准备筛选评论");
                                                    v0_6.M().getVideos().add(v6_1);
                                                    com.yunke.rpa.uni.UiObject v5_13 = v0_6.i(v6_1);
                                                    if (!v0_6.l()) {
                                                        int v6_3 = v0_6.k();
                                                        long v7_12 = v22_1.n();
                                                        int v8_17 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                        if (v8_17 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                            v8_17 = 0;
                                                        }
                                                        int v8_18 = v8_17.getFollowMax();
                                                        String v9_16 = new StringBuilder();
                                                        v9_16.append("checkVideo commentEnd=");
                                                        v9_16.append(v5_13);
                                                        v9_16.append(" timeState=");
                                                        v9_16.append(v2_22);
                                                        v9_16.append(" followMax= ");
                                                        v9_16.append(v8_18);
                                                        v9_16.append(" total=");
                                                        v9_16.append(v6_3);
                                                        com.yunke.util.j.a(v7_12, v9_16.toString());
                                                        if (!v0_6.A(v6_3)) {
                                                            if (!v0_6.P()) {
                                                                if (v5_13 == null) {
                                                                    com.yunke.rpa.uni.UiObject v5_16 = com.yunke.rpa.uni.BySelector.Q(v1_5.q("android.widget.ImageView").v("关闭"), 0, 1, 0);
                                                                    int v2_31 = com.yunke.rpa.uni.BySelector.Q(v1_5.q("android.widget.ImageView").v("放大评论区"), 0, 1, 0);
                                                                    if ((v5_16 != null) && (v2_31 != 0)) {
                                                                        com.yunke.rpa.uni.UiObject.s0(v5_16, 0, 0, 2, 0);
                                                                        v1_5.P0(1000);
                                                                    }
                                                                    v0_0 = v0_6.g0();
                                                                } else {
                                                                    v0_0 = v0_6.g0();
                                                                }
                                                            } else {
                                                                return 1;
                                                            }
                                                        } else {
                                                            return 1;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                }
                                            }
                                        } else {
                                            return 0;
                                        }
                                    }
                                } else {
                                    v0_0 = v0_2.a0("出现广告准备匹配下一条视频").g0();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5, com.yunke.helper.script.TokerTiktokVideoCityScript.t)) {
                                        com.yunke.helper.script.TokerTiktokVideoCityScript.u = 0;
                                    } else {
                                        String v1_19 = com.yunke.helper.script.TokerTiktokVideoCityScript.u;
                                        if (v1_19 <= 5) {
                                            com.yunke.helper.script.TokerTiktokVideoCityScript.u = (v1_19 + 1);
                                        } else {
                                            com.yunke.helper.script.TokerTiktokVideoCityScript.o = v18_1;
                                            return v18_1;
                                        }
                                    }
                                    com.yunke.helper.script.TokerTiktokVideoCityScript.t = v2_5;
                                }
                            } else {
                                String v1_22 = com.yunke.helper.script.Script.a.n();
                                int v2_34 = new StringBuilder();
                                v2_34.append("发布人白名单命中，跳过视频 name=");
                                v2_34.append(v9_0);
                                com.yunke.util.j.a(v1_22, v2_34.toString());
                                v0_0 = v0_2.a0("发布人白名单忽略").g0();
                            }
                        } else {
                            v0_0 = v0_0.g0();
                            com.yunke.helper.script.followers.TiktokSearchVideoFollowersScript.a.k();
                        }
                    } else {
                        return 0;
                    }
                } else {
                    v0_0 = v0_0.a0("出现直播间准备匹配下一条视频").g0();
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    private final boolean o(String p20, com.yunke.repository.model.TokerContactsModel p21)
    {
        String v3_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v3_4 = 0;
        }
        if (v3_4.getDirectMsgSwitch() == 1) {
            String v3_1 = p21.getThirdUserId();
            String v10_7 = p21.getNickName();
            String v11_11 = new StringBuilder();
            v11_11.append(v3_1);
            v11_11.append(v10_7);
            String v3_3 = v11_11.toString();
            String v10_8 = com.yunke.helper.script.TokerTiktokVideoCityScript.e;
            if (v10_8.contains(v3_3)) {
                String v1_4 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.h(v1_4, 0, 0, 2, 0);
                v1_4.P0(800);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送过私信，返回");
                return 1;
            } else {
                v10_8.add(v3_3);
                boolean v12_8 = new com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel(0, 0, 0, 0, 15, 0);
                v12_8.setKey(v3_3);
                v12_8.setName(p21.getNickName());
                v12_8.setUid(p21.getThirdUserId());
                String v10_9 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_9, "mContext");
                com.yunke.repository.db.AppDB.Companion.get(v10_9).getTiktokSendPrivateHistoryDao().insertHistory(v12_8);
                if (!this.l()) {
                    String v3_12 = com.yunke.rpa.api.By.a;
                    v3_12.P0(500);
                    void v0_1 = this.a0("准备给联系人发送私信");
                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.w()) {
                        if (!v0_1.l()) {
                            v3_12.P0(1000);
                            String v11_0 = v3_12.q("EditText").w0(1).r(1).P(2000);
                            if (v11_0 == null) {
                                v11_0 = v3_12.q("EditText").r0("输入你的问题").r(1).P(2000);
                            }
                            int v15_0;
                            String v10_0 = com.yunke.helper.script.Script.a;
                            long v14_0 = v10_0.n();
                            if (v11_0 == null) {
                                v15_0 = 0;
                            } else {
                                v15_0 = 1;
                            }
                            boolean v12_1 = new StringBuilder();
                            v12_1.append("checkContacts eitNode =");
                            v12_1.append(v15_0);
                            v12_1.append(" ");
                            com.yunke.util.j.a(v14_0, v12_1.toString());
                            if (v11_0 != null) {
                                com.yunke.rpa.uni.UiObject.s0(v11_0, 0, 0, 2, 0);
                                v3_12.P0(800);
                                v11_0.K0(p20, 0);
                                v3_12.P0(800);
                                com.yunke.rpa.api.By.h(v3_12, 0, 0, 2, 0);
                                v3_12.P0(800);
                                String v11_5 = v3_12.q("ImageView").v("发送").r(1).P(2000);
                                if (v11_5 != null) {
                                    if (!v0_1.l()) {
                                        if ((!v11_5.isClickable()) || (!v11_5.isEnabled())) {
                                            com.yunke.rpa.uni.UiObject.s0(v11_5, 0, 0, 2, 0);
                                            com.yunke.util.j.a(v10_0.n(), "sendNode oldClicks=");
                                        } else {
                                            com.yunke.rpa.uni.UiObject.u(v11_5, 0, 0, 2, 0);
                                            com.yunke.util.j.a(v10_0.n(), "sendNode click=");
                                        }
                                        String v10_4 = new StringBuilder();
                                        v10_4.append("发送私信成功，内容：\"");
                                        v10_4.append(p20);
                                        v10_4.append("\"");
                                        v0_1.a0(v10_4.toString());
                                        p21.setDirectMsg(p20);
                                        String v1_1 = com.blankj.utilcode.util.p1.M();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNowString()");
                                        p21.setDirectMsgTime(v1_1);
                                        com.yunke.rpa.api.By.h(v3_12, 0, 0, 2, 0);
                                        v3_12.P0(800);
                                        com.yunke.rpa.api.By.h(v3_12, 0, 0, 2, 0);
                                        v3_12.P0(800);
                                        return 1;
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(v3_12, 0, 0, 2, 0);
                                    String v1_2 = v10_0.n();
                                    String v2_1 = new StringBuilder();
                                    v2_1.append("privateLetterSendNode =");
                                    v2_1.append(0);
                                    v2_1.append(" ");
                                    com.yunke.util.j.a(v1_2, v2_1.toString());
                                    return 0;
                                }
                            } else {
                                com.yunke.rpa.api.By.h(v3_12, 0, 0, 2, 0);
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
        } else {
            String v1_3 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.h(v1_3, 0, 0, 2, 0);
            v1_3.P0(800);
            return 1;
        }
    }

    public static synthetic boolean o0(com.yunke.helper.script.TokerTiktokVideoCityScript p0, com.yunke.repository.model.TiktokTaskConfigModel p1, String p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = "";
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.n0(p1, p2, p3);
    }

    private final com.yunke.rpa.uni.UiObject p(java.util.List p5)
    {
        Object v0_1 = new java.util.ArrayList();
        Object v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            int v1_5 = v5_1.next();
            boolean v2_3 = ((com.yunke.rpa.uni.UiObject) v1_5);
            int v3_4 = v2_3.Q0();
            if ((v3_4 != 0) && ((v3_4.length() != 0) && (com.yunke.helper.script.TokerTiktokVideoCityScript.a.z().matches(v2_3.Q0())))) {
                v0_1.add(v1_5);
            }
        }
        Object v5_2;
        Object v5_4 = v0_1.iterator();
        if (v5_4.hasNext()) {
            Object v0_3 = v5_4.next();
            if (v5_4.hasNext()) {
                int v1_4 = ((com.yunke.rpa.uni.UiObject) v0_3).l().top;
                do {
                    boolean v2_0 = v5_4.next();
                    int v3_3 = ((com.yunke.rpa.uni.UiObject) v2_0).l().top;
                    if (v1_4 > v3_3) {
                        v0_3 = v2_0;
                        v1_4 = v3_3;
                    }
                } while(v5_4.hasNext());
            }
            v5_2 = v0_3;
        } else {
            v5_2 = 0;
        }
        return ((com.yunke.rpa.uni.UiObject) v5_2);
    }

    private final boolean q(com.yunke.repository.db.table.AppInstanceModel p18)
    {
        if (!this.l()) {
            String v3_3 = com.yunke.rpa.api.By.a;
            v3_3.P0(2000);
            void v0_3 = this.a0("正在进入搜索频道，请稍等...");
            com.yunke.helper.script.util.TikTokStartUtil.d(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
            if (p18 != null) {
                v3_3.P0(1000);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", p18.getIndex());
            } else {
                v3_3.P0(1000);
                com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("抖音", 0);
            }
            v3_3.P0(2000);
            if (!v0_3.l()) {
                int v5_2;
                boolean v1_14 = v3_3.q("EditText").r(1).P(5000);
                com.yunke.helper.script.Script v12 = com.yunke.helper.script.Script.a;
                String v4_7 = v12.n();
                if (!v1_14) {
                    v5_2 = 0;
                } else {
                    v5_2 = 1;
                }
                boolean v13_1 = new StringBuilder();
                v13_1.append("checkTiktokHome   searchEditNode!=null ");
                v13_1.append(v5_2);
                v13_1.append(" ");
                com.yunke.util.j.a(v4_7, v13_1.toString());
                if (v1_14) {
                    String v4_8 = v12.n();
                    boolean v13_4 = com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0);
                    String v14_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v14_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v14_1 = 0;
                    }
                    String v14_2 = v14_1.getPosition();
                    int v16 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v16 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v16 = 0;
                    }
                    int v6_10;
                    int v6_6 = v16.getIndustry();
                    int v7_4 = new StringBuilder();
                    v7_4.append(v14_2);
                    v7_4.append(v6_6);
                    boolean v1_15 = v1_14.K0(v7_4.toString(), 0);
                    int v6_9 = new StringBuilder();
                    v6_9.append("checkTiktokHome   searchClickState click ");
                    v6_9.append(v13_4);
                    v6_9.append(" text=");
                    v6_9.append(v1_15);
                    v6_9.append(" ");
                    com.yunke.util.j.a(v4_8, v6_9.toString());
                    boolean v1_18 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v1_18) {
                        v6_10 = v1_18;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v6_10 = 0;
                    }
                    int v7_1;
                    boolean v1_19 = v6_10.getIndustry();
                    String v4_0 = new StringBuilder();
                    v4_0.append("开始查找“");
                    v4_0.append(v1_19);
                    v4_0.append("”相关视频，请稍等...");
                    void v0_1 = v0_3.a0(v4_0.toString());
                    v3_3.P0(1000);
                    boolean v1_6 = v3_3.q("TextView").n0("搜索").P(3000);
                    String v4_2 = v12.n();
                    if (!v1_6) {
                        v7_1 = 0;
                    } else {
                        v7_1 = 1;
                    }
                    int v6_4 = new StringBuilder();
                    v6_4.append("checkTiktokHome   searchTvNode!=null ");
                    v6_4.append(v7_1);
                    v6_4.append(" ");
                    com.yunke.util.j.a(v4_2, v6_4.toString());
                    if (v1_6) {
                        if (!v0_1.l()) {
                            com.yunke.rpa.api.By.x(v3_3, v1_6.unwrap(), 0, 0, 4, 0);
                            void v0_2 = v0_1.a0("准备查找相关视频");
                            v3_3.P0(5000);
                            boolean v1_8 = v0_2.t(v1_6);
                            v3_3.P0(1500);
                            String v2_1 = v12.n();
                            String v3_1 = new StringBuilder();
                            v3_1.append("checkTiktokHome   11111");
                            v3_1.append(v1_8);
                            com.yunke.util.j.a(v2_1, v3_1.toString());
                            return v1_8;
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
    }

    static synthetic boolean r(com.yunke.helper.script.TokerTiktokVideoCityScript p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.q(p1);
    }

    private final void r0(com.yunke.repository.db.table.TokerTiktokAvatarModel p5)
    {
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5.getTiktokId()))) {
            java.util.List v0_5 = com.yunke.helper.script.TokerTiktokVideoCityScript.k.iterator();
            while (v0_5.hasNext()) {
                com.yunke.repository.db.table.TokerTiktokAvatarModel v1_1 = v0_5.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_1).getTiktokId(), p5.getTiktokId())) {
                }
                com.yunke.repository.db.table.TokerTiktokAvatarModel v1_2 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_1);
                if (v1_2 != null) {
                    com.yunke.helper.script.TokerTiktokVideoCityScript.k.remove(v1_2);
                }
                com.yunke.helper.script.TokerTiktokVideoCityScript.k.add(p5);
            }
            v1_1 = 0;
        }
        return;
    }

    private final boolean s()
    {
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        String v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.R0("首页").d0("com.ss.android.ugc.aweme"), 0, 1, 0);
        if (v1_1 != null) {
            com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
        }
        v0_0.P0(2500);
        String v1_4 = v0_0.q("android.widget.HorizontalScrollView").P(2000);
        if (v1_4 != null) {
            String v1_6 = v1_4.N(v0_0.q("TextView").w("团购，按钮"));
            if (v1_6 != null) {
                if ((!v1_6.isClickable()) || (!v1_6.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v1_6, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v1_6, 0, 0, 2, 0);
                }
                com.yunke.rpa.uni.UiObject v0_3 = v0_0.q("TextView").n0("搜索").P(2000);
                if (v0_3 != null) {
                    com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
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
    }

    private final boolean t(com.yunke.rpa.uni.UiObject p17)
    {
        StringBuilder v9_2;
        String v0_0 = com.yunke.rpa.api.By.a;
        String v2_3 = v0_0.q("HorizontalScrollView").P(3000);
        com.yunke.helper.script.Script v5 = com.yunke.helper.script.Script.a;
        int v6_1 = v5.n();
        if (v2_3 == null) {
            v9_2 = 0;
        } else {
            v9_2 = 1;
        }
        long v10_1 = new StringBuilder();
        v10_1.append("findVideo hsNode!=null ");
        v10_1.append(v9_2);
        v10_1.append(" ");
        com.yunke.util.j.a(v6_1, v10_1.toString());
        if (v2_3 != null) {
            com.yunke.rpa.uni.UiObject.s0(p17, 0, 0, 2, 0);
            String v1_12 = v0_0.q("HorizontalScrollView").P(2000);
            if (v1_12 != null) {
                if (!this.l()) {
                    String v1_13 = v1_12.N(v0_0.R0("视频"));
                    if (v1_13 != null) {
                        String v1_15;
                        String v12_7 = v5.n();
                        String v1_14 = v1_13.u0();
                        if (v1_14 == null) {
                            v1_15 = 0;
                        } else {
                            v1_15 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v1_14, 0, 0, 2, 0));
                        }
                        Integer v13_4 = new StringBuilder();
                        v13_4.append("findVideo videoNode!=null ");
                        v13_4.append(1);
                        v13_4.append(" ");
                        v13_4.append(v1_15);
                        com.yunke.util.j.a(v12_7, v13_4.toString());
                        v0_0.P0(5000);
                        if (!this.l()) {
                            String v4_10;
                            String v1_21 = v0_0.q("androidx.viewpager.widget.ViewPager").P(3000);
                            int v3_7 = v5.n();
                            if (v1_21 == null) {
                                v4_10 = 0;
                            } else {
                                v4_10 = 1;
                            }
                            StringBuilder v9_8 = new StringBuilder();
                            v9_8.append("findVideo vpNode ");
                            v9_8.append(v4_10);
                            com.yunke.util.j.a(v3_7, v9_8.toString());
                            if (v1_21 != null) {
                                String v1_22 = v1_21.I(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                int v3_11 = v5.n();
                                String v4_12 = v1_22.size();
                                StringBuilder v9_1 = new StringBuilder();
                                v9_1.append("findVideo rvArray ");
                                v9_1.append(v4_12);
                                com.yunke.util.j.a(v3_11, v9_1.toString());
                                if (!this.l()) {
                                    String v1_2;
                                    int v3_1 = v1_22.size();
                                    if (v3_1 == 1) {
                                        v1_2 = ((com.yunke.rpa.uni.UiObject) v1_22.get(0));
                                    } else {
                                        if (v3_1 == 2) {
                                            v1_2 = ((com.yunke.rpa.uni.UiObject) v1_22.get(1));
                                        } else {
                                            if (v3_1 == 3) {
                                                v1_2 = ((com.yunke.rpa.uni.UiObject) v1_22.get(2));
                                            } else {
                                                v1_2 = 0;
                                            }
                                        }
                                    }
                                    String v4_2;
                                    int v3_2 = v5.n();
                                    if (v1_2 == null) {
                                        v4_2 = 0;
                                    } else {
                                        v4_2 = 1;
                                    }
                                    StringBuilder v9_3;
                                    if (v1_2 == null) {
                                        v9_3 = 0;
                                    } else {
                                        v9_3 = v1_2.l();
                                    }
                                    String v12_1;
                                    if (v1_2 == null) {
                                        v12_1 = 0;
                                    } else {
                                        v12_1 = Boolean.valueOf(v1_2.F0());
                                    }
                                    Integer v13_1;
                                    if (v1_2 == null) {
                                        v13_1 = 0;
                                    } else {
                                        Integer v13_0 = v1_2.q();
                                        if (v13_0 == null) {
                                        } else {
                                            v13_1 = Integer.valueOf(v13_0.size());
                                        }
                                    }
                                    StringBuilder v14_1 = new StringBuilder();
                                    v14_1.append("findVideo videoRvNode ");
                                    v14_1.append(v4_2);
                                    v14_1.append(" bounds=");
                                    v14_1.append(v9_3);
                                    v14_1.append(" scrollable=");
                                    v14_1.append(v12_1);
                                    v14_1.append(" size=");
                                    v14_1.append(v13_1);
                                    com.yunke.util.j.a(v3_2, v14_1.toString());
                                    if (v1_2 != null) {
                                        int v3_3 = v5.n();
                                        String v4_8 = v1_2.q().size();
                                        StringBuilder v9_5 = new StringBuilder();
                                        v9_5.append("videoRvNode==");
                                        v9_5.append(v4_8);
                                        com.yunke.util.j.a(v3_3, v9_5.toString());
                                        if (v1_2.q().size() <= 0) {
                                            return 0;
                                        } else {
                                            v0_0.P0(2000);
                                            String v0_3 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v1_2.q()));
                                            if (v0_3 != null) {
                                                com.yunke.rpa.uni.UiObject.s0(v0_3, 0, 0, 2, 0);
                                            }
                                            String v0_4 = v5.n();
                                            String v1_6 = new StringBuilder();
                                            v1_6.append("findVideo videoRvNode click=");
                                            v1_6.append(1);
                                            com.yunke.util.j.a(v0_4, v1_6.toString());
                                            return 1;
                                        }
                                    } else {
                                        com.yunke.util.j.a(v5.n(), "videoRvNode为null");
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                com.yunke.util.j.a(v5.n(), "第一个视频没找到，直接退出");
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
            com.yunke.util.j.a(v5.n(), "checkTiktokHome   222222 ");
            return 0;
        }
    }

    private final boolean u()
    {
        boolean v0_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (!v0_0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_0 = 0;
        }
        return this.O(v0_0.getFollowFrequency());
    }

    private final boolean v(com.yunke.repository.model.TokerContactsModel p15)
    {
        int v1 = 1;
        if (!this.l()) {
            com.yunke.rpa.uni.UiObject v5_4;
            String v2_5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v5_2 = com.yunke.rpa.uni.BySelector.G(v2_5.q("TextView").n0("关注").w0(v1), 0, v1, 0);
            if (v5_2 == null) {
                v5_4 = 0;
            } else {
                com.yunke.rpa.uni.UiObject v7_0 = new kotlin.jvm.functions.Function1[2];
                v7_0[0] = com.yunke.helper.script.TokerTiktokVideoCityScript$f.a;
                v7_0[1] = com.yunke.helper.script.TokerTiktokVideoCityScript$g.a;
                com.yunke.rpa.uni.UiObject v5_3 = kotlin.collections.CollectionsKt.sortedWith(v5_2, kotlin.comparisons.ComparisonsKt.compareBy(v7_0));
                if (v5_3 == null) {
                } else {
                    v5_4 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.lastOrNull(v5_3));
                }
            }
            String v10_0;
            com.yunke.rpa.uni.UiObject v7_5 = v2_5.q("TextView").n0("回关").r(1).P(1000);
            com.yunke.helper.script.Script v8_4 = com.yunke.helper.script.Script.a;
            String v9 = v8_4.n();
            if (v5_4 == null) {
                v10_0 = 0;
            } else {
                v10_0 = 1;
            }
            int v11;
            if (v7_5 == null) {
                v11 = 0;
            } else {
                v11 = 1;
            }
            StringBuilder v12_1 = new StringBuilder();
            v12_1.append("个人信息页，关注按钮followNode =");
            v12_1.append(v10_0);
            v12_1.append(" follow1Node =");
            v12_1.append(v11);
            com.yunke.util.j.a(v9, v12_1.toString());
            if (v5_4 == null) {
                if (v7_5 == null) {
                    if (com.yunke.rpa.uni.BySelector.Q(v2_5.q("TextView").n0("已关注").r(v1), 0, 1, 0) != null) {
                        this.a0("已关注联系人");
                    } else {
                        com.yunke.util.j.a(v8_4.n(), "个人信息，关注按钮没有识别");
                        return 0;
                    }
                } else {
                    if ((!v7_5.isClickable()) || (!v7_5.isEnabled())) {
                        com.yunke.rpa.uni.UiObject.s0(v7_5, 0, 0, 2, 0);
                    } else {
                        com.yunke.rpa.uni.UiObject.u(v7_5, 0, 0, 2, 0);
                    }
                    this.a0("已回关联系人");
                }
            } else {
                if ((!v5_4.isClickable()) || (!v5_4.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v5_4, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v5_4, 0, 0, 2, 0);
                }
                this.a0("关注联系人");
            }
            String v0_2 = v8_4.n();
            String v2_1 = new StringBuilder();
            v2_1.append("followNode click=");
            v2_1.append(1);
            com.yunke.util.j.a(v0_2, v2_1.toString());
            p15.setFollow(1);
            String v0_3 = com.blankj.utilcode.util.p1.M();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getNowString()");
            p15.setFollowTime(v0_3);
            return 1;
        } else {
            return 0;
        }
    }

    private final void w(String p6, int p7)
    {
        kotlin.jvm.internal.Ref$IntRef v0_2 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.TokerTiktokVideoCityScript$getAi$1 v1_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.r;
        int v2_7 = v1_0.size();
        int v3_2 = new StringBuilder();
        v3_2.append("getAiReply count");
        v3_2.append(p7);
        v3_2.append(" aiTextList=");
        v3_2.append(v2_7);
        v3_2.append(" ");
        com.yunke.util.j.a(v0_2, v3_2.toString());
        kotlin.jvm.internal.Ref$IntRef v0_3 = new kotlin.jvm.internal.Ref$IntRef();
        v0_3.element = p7;
        if (p7 > 1) {
            Thread.sleep(5000);
        }
        if ((v0_3.element <= 25) && ((!this.l()) && ((p7 < 40) && (v1_0.size() == 0)))) {
            com.yunke.common.net.d.witchNewWxz().q0(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("executeId", p6))).enqueue(new com.yunke.helper.script.TokerTiktokVideoCityScript$getAi$1(v0_3, p6));
        }
        return;
    }

    static synthetic void x(com.yunke.helper.script.TokerTiktokVideoCityScript p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.w(p1, p2);
        return;
    }

    private final void y(String p17, String p18)
    {
        com.yunke.helper.script.TokerTiktokVideoCityScript.C = "";
        com.yunke.helper.script.TokerTiktokVideoCityScript.D = 0;
        retrofit2.Call v0_3 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.script.TokerTiktokVideoCityScript$getCommentStr$2 v1_0 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        v1_0.setAnalysisType("7");
        String v2_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v2_1 = 0;
        }
        v1_0.setExecuteId(v2_1.getId());
        v1_0.setContent(p18);
        v1_0.setTitle(p17);
        v0_3.b(v1_0).enqueue(new com.yunke.helper.script.TokerTiktokVideoCityScript$getCommentStr$2());
        return;
    }

    private final kotlin.text.Regex z()
    {
        return ((kotlin.text.Regex) com.yunke.helper.script.TokerTiktokVideoCityScript.w.getValue());
    }

    public final String C()
    {
        return com.yunke.helper.script.TokerTiktokVideoCityScript.y;
    }

    public final void j0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.TokerTiktokVideoCityScript.y = p2;
        return;
    }

    public final boolean l0(com.yunke.repository.model.TiktokTaskConfigModel p18, String p19, Boolean p20, boolean p21, com.yunke.repository.db.table.AppInstanceModel p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskConfig");
        void v17_1 = this.b0();
        com.yunke.helper.script.TokerTiktokVideoCityScript.p = 0;
        com.yunke.helper.script.TokerTiktokVideoCityScript.o = 0;
        com.yunke.helper.script.TokerTiktokVideoCityScript.B = 0;
        v17_1.M().getVideos().clear();
        com.yunke.helper.script.TokerTiktokVideoCityScript.r.clear();
        com.yunke.helper.script.TokerTiktokVideoCityScript.s.clear();
        com.yunke.repository.model.TiktokTaskConfigModel v7 = 0;
        v17_1.M().setExecuteUser(0);
        if (p19 != null) {
            if (!p21) {
                p18.setFollowMax((p18.getFollowMax() - p18.getTodayMatch()));
            }
            com.yunke.helper.script.TokerTiktokVideoCityScript.n = p19;
        }
        String v1_3 = com.yunke.helper.script.TokerTiktokVideoCityScript.o0(v17_1, p18, p19, 0, 4, 0);
        void v0_12 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v0_12.setType("168");
        v0_12.setCount(1);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v4_2 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v4_2.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDyPlatform());
        v4_2.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!com.yunke.helper.script.TokerTiktokVideoCityScript.a.l()) {
            if ((v1_3 == null) || (com.yunke.helper.script.TokerTiktokVideoCityScript.p)) {
                int v5_6 = 3;
            } else {
                v5_6 = 1;
            }
            v4_2.setStatus(v5_6);
        } else {
            v4_2.setStatus(2);
        }
        int v5_9 = new com.yunke.common.net.entity.AppTaskHistoryInfoContentModel();
        v5_9.setType(1);
        java.util.List v8_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v8_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v8_2 = 0;
        }
        String v3_5;
        if (v8_2.getDirectMsgSwitch() != 1) {
            java.util.List v8_9 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v8_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v8_9 = 0;
            }
            if (v8_9.getCommentSwitch() == 1) {
                String v3_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v3_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v3_0 = 0;
                }
                if (v3_0.getCommentAiSwitch() == 0) {
                    String v3_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v3_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        v3_2 = 0;
                    }
                    if (!v3_2.getComments().isEmpty()) {
                        String v3_6 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                        if (v3_6 != null) {
                            v7 = v3_6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                        }
                        v3_5 = kotlin.collections.CollectionsKt.joinToString$default(v7.getComments(), 0, 0, 0, 0, 0, 0, 63, 0);
                        v5_9.setContent(v3_5);
                        v4_2.setContents(kotlin.collections.CollectionsKt.listOf(v5_9));
                        v0_12.setInfo(v4_2);
                        com.yunke.helper.task.TaskId.putStatsCountModel(v0_12);
                        if (!v17_1.l()) {
                            return v1_3;
                        } else {
                            if ((p19 != null) && (p19.length() != 0)) {
                                v17_1.Z(p19, 0);
                            }
                            if (com.yunke.helper.script.TokerTiktokVideoCityScript.p) {
                                Object[] v2_0 = new Object[0];
                                com.blankj.utilcode.util.ToastUtils.S("没有点数了", v2_0);
                            }
                            return 0;
                        }
                    }
                }
            }
            v3_5 = "AI生成内容";
        } else {
            java.util.List v8_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
            if (v8_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                v8_4 = 0;
            }
            if (v8_4.getDirectMsgAiSwitch() != 0) {
            } else {
                java.util.List v8_6 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                if (v8_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    v8_6 = 0;
                }
                if (v8_6.getDirectMsgs().isEmpty()) {
                } else {
                    String v3_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                    if (v3_7 != null) {
                        v7 = v3_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                    }
                    v3_5 = kotlin.collections.CollectionsKt.joinToString$default(v7.getDirectMsgs(), 0, 0, 0, 0, 0, 0, 63, 0);
                }
            }
        }
    }

    public final boolean n0(com.yunke.repository.model.TiktokTaskConfigModel p11, String p12, com.yunke.repository.db.table.AppInstanceModel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "taskConfig");
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_TIKTOK_CITY_EXTENSION_GUEST");
        com.yunke.helper.script.TokerTiktokVideoCityScript.f = p11;
        String v11_4 = this.M();
        int v0_3 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        String v2_0 = 0;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v0_3 = 0;
        }
        v11_4.setExecuteId(v0_3.getId());
        String v11_1 = com.yunke.helper.script.Script.a;
        int v0_10 = v11_1.n();
        int v3_0 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
            v3_0 = 0;
        }
        int v3_1 = com.blankj.utilcode.util.k0.v(v3_0);
        int v4_10 = new StringBuilder();
        v4_10.append("开始任务taskConfig=");
        v4_10.append(v3_1);
        com.yunke.util.j.a(v0_10, v4_10.toString());
        int v0_20 = v11_1.n();
        StringBuilder v5_17 = com.blankj.utilcode.util.k0.v(this.M());
        String v6_1 = new StringBuilder();
        v6_1.append("   videoMatcheCount= ");
        v6_1.append(com.yunke.helper.script.TokerTiktokVideoCityScript.b);
        v6_1.append(" commentMatcheCount= ");
        v6_1.append(com.yunke.helper.script.TokerTiktokVideoCityScript.c);
        v6_1.append(" tokerModel=");
        v6_1.append(v5_17);
        com.yunke.util.j.a(v0_20, v6_1.toString());
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.l()) {
                this.J();
                this.G();
                this.H();
                this.I();
                com.yunke.helper.script.TokerProtectListManager.a.h(1);
                int v0_25 = com.yunke.helper.utils.AppUtils.a;
                StringBuilder v5_18 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_18, "mContext");
                StringBuilder v5_19 = v0_25.i(v5_18);
                boolean v8_3 = new StringBuilder();
                v8_3.append("appVersion:");
                v8_3.append(v5_19);
                com.yunke.util.LogUtils.a.c(v8_3.toString());
                String v7_4 = new StringBuilder();
                v7_4.append("已装版本：抖音V");
                v7_4.append(v5_19);
                this.a0(v7_4.toString());
                this.a0("通过检查");
                if (!p13) {
                    v0_25.v();
                    this.a0("启动抖音中，请稍等...");
                }
                this.a0("启动抖音中，请稍等...");
                if (!this.l()) {
                    int v0_2 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v0_2.h();
                    if (!this.l()) {
                        if (v0_2.p()) {
                            if (!this.l()) {
                                this.a0("进入首页...");
                                com.yunke.rpa.api.By.a.P0(5000);
                                if (!this.l()) {
                                    if (!this.L()) {
                                        if (v0_2.p()) {
                                            if (!this.L()) {
                                                return 0;
                                            }
                                        } else {
                                            this.a0("未找到主界面...");
                                            return 0;
                                        }
                                    }
                                    StringBuilder v5_9 = this.q(p13);
                                    if (!this.l()) {
                                        if (v5_9 == null) {
                                            if (v0_2.p()) {
                                                v5_9 = this.q(p13);
                                            } else {
                                                this.a0("未找到主界面...");
                                                return 0;
                                            }
                                        }
                                        boolean v13_1;
                                        com.yunke.helper.script.TokerTiktokVideoCityScript.g = 1;
                                        if (v5_9 == null) {
                                            v13_1 = 0;
                                        } else {
                                            boolean v13_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (!v13_2) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v13_2 = 0;
                                            }
                                            if (v13_2.getCommentAiSwitch() == 1) {
                                                boolean v13_6 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (!v13_6) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v13_6 = 0;
                                                }
                                                com.yunke.helper.script.TokerTiktokVideoCityScript.x(this, v13_6.getId(), 0, 2, 0);
                                            } else {
                                                boolean v13_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (!v13_4) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v13_4 = 0;
                                                }
                                                if (v13_4.getDirectMsgAiSwitch() == 1) {
                                                }
                                            }
                                            v13_1 = this.n();
                                        }
                                        int v0_7 = v11_1.n();
                                        int v4_1 = new StringBuilder();
                                        v4_1.append("taskState=");
                                        v4_1.append(v13_1);
                                        com.yunke.util.j.a(v0_7, v4_1.toString());
                                        this.X();
                                        this.f0(v13_1);
                                        this.e0(v13_1);
                                        if (v13_1) {
                                            int v0_9 = new android.content.Intent();
                                            v0_9.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.ui.tiktok.TokerRecordCityActivity");
                                            StringBuilder v5_12 = com.yunke.helper.UiApp.mContext;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_12, "mContext");
                                            com.yunke.util.ActivityUtil.a.a(v5_12, v0_9);
                                        }
                                        if (!this.l()) {
                                            if ((p12 != null) && (p12.length() != 0)) {
                                                this.Z(p12, v13_1);
                                            }
                                            String v12_1 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (v12_1 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                v12_1 = 0;
                                            }
                                            String v12_4;
                                            if (v12_1.getFollowMax() >= com.yunke.helper.script.TokerTiktokVideoCityScript.j.size()) {
                                                v12_4 = com.yunke.helper.script.TokerTiktokVideoCityScript.j.size();
                                            } else {
                                                String v12_5 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                                if (v12_5 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                                    v12_5 = 0;
                                                }
                                                v12_4 = v12_5.getFollowMax();
                                            }
                                            int v4_7 = com.yunke.helper.script.TokerTiktokVideoCityScript.f;
                                            if (v4_7 != 0) {
                                                v2_0 = v4_7;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mTaskConfig");
                                            }
                                            int v0_17;
                                            if (com.yunke.helper.script.TokerTiktokVideoCityScript.l < v2_0.getTodayFollowMax()) {
                                                v0_17 = "";
                                            } else {
                                                v0_17 = "今日关注人数已达上限\n";
                                            }
                                            String v1_2;
                                            if (!com.yunke.helper.script.TokerTiktokVideoCityScript.o) {
                                                v1_2 = "";
                                            } else {
                                                v1_2 = "搜索视频已浏览完\n";
                                            }
                                            StringBuilder v5_14 = new StringBuilder();
                                            v5_14.append(v0_17);
                                            v5_14.append(v1_2);
                                            v5_14.append("本次执行");
                                            v5_14.append(v12_4);
                                            v5_14.append("次，关注");
                                            v5_14.append(com.yunke.helper.script.TokerTiktokVideoCityScript.l);
                                            v5_14.append("人");
                                            com.yunke.helper.task.data.z0.j(v11_1.n(), v5_14.toString(), 0, "", -1);
                                            return v13_1;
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
                            this.a0("未找到主界面...");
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
            this.a0("未安装抖音...");
            return 0;
        }
    }

    public final boolean p0(String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "tiktokId");
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            com.yunke.helper.utils.AppUtils.a.n("com.ss.android.ugc.aweme");
            String v2_0 = com.yunke.helper.script.util.TiktokScriptUtil.a;
            v2_0.h();
            if (v2_0.p()) {
                if (!this.l()) {
                    StringBuilder v8_14;
                    void v0_2 = this.a0("进入首页...");
                    com.yunke.rpa.uni.UiObject v5_0 = com.yunke.rpa.api.By.a;
                    v5_0.P0(1000);
                    com.yunke.helper.script.util.TikTokStartUtil.b(com.yunke.helper.script.util.TikTokStartUtil.a, 0, 1, 0);
                    void v0_3 = v0_2.a0("进入搜索...");
                    int v6_29 = v5_0.q("EditText").r(1).P(4000);
                    com.yunke.helper.script.Script v14 = com.yunke.helper.script.Script.a;
                    long v7_25 = v14.n();
                    if (v6_29 == 0) {
                        v8_14 = 0;
                    } else {
                        v8_14 = 1;
                    }
                    String v9_21 = new StringBuilder();
                    v9_21.append("checkTiktokHome   searchEditNode!=null ");
                    v9_21.append(v8_14);
                    v9_21.append(" ");
                    com.yunke.util.j.a(v7_25, v9_21.toString());
                    if (v6_29 != 0) {
                        if (!v0_3.l()) {
                            long v7_33 = v14.n();
                            String v9_23 = com.yunke.rpa.uni.UiObject.u(v6_29, 0, 0, 2, 0);
                            com.yunke.rpa.uni.UiObject v1_18 = v6_29.K0(p19, 0);
                            int v6_43 = new StringBuilder();
                            v6_43.append("checkTiktokHome   searchClickState click ");
                            v6_43.append(v9_23);
                            v6_43.append(" text=");
                            v6_43.append(v1_18);
                            v6_43.append(" ");
                            com.yunke.util.j.a(v7_33, v6_43.toString());
                            v5_0.P0(1000);
                            int v6_47 = v5_0.q("TextView").v("搜索").w0(1).P(3000);
                            if (v6_47 == 0) {
                                v6_47 = v5_0.q("TextView").n0("搜索").w0(1).P(1000);
                            }
                            String v9_0;
                            long v7_35 = v14.n();
                            if (v6_47 == 0) {
                                v9_0 = 0;
                            } else {
                                v9_0 = 1;
                            }
                            Integer v10_1 = new StringBuilder();
                            v10_1.append("checkTiktokHome   searchTvNode!=null ");
                            v10_1.append(v9_0);
                            v10_1.append(" ");
                            com.yunke.util.j.a(v7_35, v10_1.toString());
                            if (v6_47 != 0) {
                                if (!v0_3.l()) {
                                    com.yunke.rpa.uni.UiObject.s0(v6_47, 0, 0, 2, 0);
                                    v5_0.P0(1000);
                                    int v6_0 = (v6_47.l().left + ((v6_47.l().right - v6_47.l().left) / 2));
                                    long v7_4 = (v6_47.l().top + ((v6_47.l().bottom - v6_47.l().top) / 2));
                                    String v3_0 = v6_47;
                                    com.yunke.rpa.api.By.t0(v5_0, v6_0, v7_4, 0, 0, 8, 0);
                                    StringBuilder v8_1 = v14.n();
                                    String v9_11 = new StringBuilder();
                                    v9_11.append("x=");
                                    v9_11.append(v6_0);
                                    v9_11.append("---y=");
                                    v9_11.append(v7_4);
                                    com.yunke.util.j.a(v8_1, v9_11.toString());
                                    if (!v0_3.l()) {
                                        StringBuilder v11_4;
                                        void v0_1 = v0_3.a0("进入搜索列表...");
                                        long v7_6 = v5_0.q("HorizontalScrollView").P(2000);
                                        Integer v10_10 = v14.n();
                                        if (v7_6 == 0) {
                                            v11_4 = 0;
                                        } else {
                                            v11_4 = 1;
                                        }
                                        String v13_1 = new StringBuilder();
                                        v13_1.append("findVideo hsNode!=null ");
                                        v13_1.append(v11_4);
                                        v13_1.append(" ");
                                        com.yunke.util.j.a(v10_10, v13_1.toString());
                                        if (v7_6 != 0) {
                                            com.yunke.rpa.uni.UiObject.s0(v3_0, 0, 0, 2, 0);
                                            String v3_2 = v5_0.q("HorizontalScrollView").P(2000);
                                            if (v3_2 != null) {
                                                if (!v0_1.l()) {
                                                    long v7_7;
                                                    v5_0.P0(2000);
                                                    String v3_3 = v3_2.N(v5_0.R0("用户"));
                                                    int v6_9 = v14.n();
                                                    if (v3_3 == null) {
                                                        v7_7 = 0;
                                                    } else {
                                                        v7_7 = 1;
                                                    }
                                                    String v3_5;
                                                    if (v3_3 == null) {
                                                        v3_5 = 0;
                                                    } else {
                                                        String v3_4 = v3_3.u0();
                                                        if (v3_4 == null) {
                                                        } else {
                                                            v3_5 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v3_4, 0, 0, 2, 0));
                                                        }
                                                    }
                                                    long v7_8;
                                                    StringBuilder v8_7 = new StringBuilder();
                                                    v8_7.append("findVideo videoNode!=null ");
                                                    v8_7.append(v7_7);
                                                    v8_7.append(" ");
                                                    v8_7.append(v3_5);
                                                    com.yunke.util.j.a(v6_9, v8_7.toString());
                                                    v5_0.P0(5000);
                                                    String v3_10 = v5_0.q("androidx.viewpager.widget.ViewPager").P(2000);
                                                    int v6_13 = v14.n();
                                                    if (v3_10 == null) {
                                                        v7_8 = 0;
                                                    } else {
                                                        v7_8 = 1;
                                                    }
                                                    StringBuilder v8_8;
                                                    if (v3_10 == null) {
                                                        v8_8 = 0;
                                                    } else {
                                                        v8_8 = Boolean.valueOf(v3_10.refresh());
                                                    }
                                                    String v9_14 = new StringBuilder();
                                                    v9_14.append("findVideo vpNode ");
                                                    v9_14.append(v7_8);
                                                    v9_14.append(" refresh=");
                                                    v9_14.append(v8_8);
                                                    com.yunke.util.j.a(v6_13, v9_14.toString());
                                                    if (v3_10 != null) {
                                                        if (!v0_1.l()) {
                                                            String v3_11 = v3_10.I(v5_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                                                            com.yunke.rpa.uni.UiObject v5_3 = v14.n();
                                                            int v6_17 = v3_11.size();
                                                            long v7_12 = new StringBuilder();
                                                            v7_12.append("findVideo rvArray ");
                                                            v7_12.append(v6_17);
                                                            com.yunke.util.j.a(v5_3, v7_12.toString());
                                                            com.yunke.rpa.uni.UiObject v5_4 = v3_11.iterator();
                                                            while (v5_4.hasNext()) {
                                                                int v6_39 = ((com.yunke.rpa.uni.UiObject) v5_4.next());
                                                                long v7_31 = com.yunke.helper.script.Script.a.n();
                                                                int v6_40 = v6_39.l();
                                                                StringBuilder v8_16 = new StringBuilder();
                                                                v8_16.append("findVideo rvArray bounds=");
                                                                v8_16.append(v6_40);
                                                                com.yunke.util.j.a(v7_31, v8_16.toString());
                                                            }
                                                            String v3_13;
                                                            com.yunke.rpa.uni.UiObject v5_5 = v3_11.size();
                                                            if (v5_5 == 1) {
                                                                v3_13 = ((com.yunke.rpa.uni.UiObject) v3_11.get(0));
                                                            } else {
                                                                if (v5_5 == 2) {
                                                                    v3_13 = ((com.yunke.rpa.uni.UiObject) v3_11.get(1));
                                                                } else {
                                                                    if (v5_5 == 3) {
                                                                        v3_13 = ((com.yunke.rpa.uni.UiObject) v3_11.get(2));
                                                                    } else {
                                                                        v3_13 = 0;
                                                                    }
                                                                }
                                                            }
                                                            long v7_14;
                                                            com.yunke.rpa.uni.UiObject v5_6 = com.yunke.helper.script.Script.a;
                                                            int v6_23 = v5_6.n();
                                                            if (v3_13 == null) {
                                                                v7_14 = 0;
                                                            } else {
                                                                v7_14 = 1;
                                                            }
                                                            StringBuilder v8_11;
                                                            if (v3_13 == null) {
                                                                v8_11 = 0;
                                                            } else {
                                                                v8_11 = v3_13.l();
                                                            }
                                                            String v9_15;
                                                            if (v3_13 == null) {
                                                                v9_15 = 0;
                                                            } else {
                                                                v9_15 = Boolean.valueOf(v3_13.F0());
                                                            }
                                                            Integer v10_13;
                                                            if (v3_13 == null) {
                                                                v10_13 = 0;
                                                            } else {
                                                                Integer v10_12 = v3_13.q();
                                                                if (v10_12 == null) {
                                                                } else {
                                                                    v10_13 = Integer.valueOf(v10_12.size());
                                                                }
                                                            }
                                                            StringBuilder v11_6 = new StringBuilder();
                                                            v11_6.append("findVideo videoRvNode ");
                                                            v11_6.append(v7_14);
                                                            v11_6.append(" bounds=");
                                                            v11_6.append(v8_11);
                                                            v11_6.append(" scrollable=");
                                                            v11_6.append(v9_15);
                                                            v11_6.append(" size=");
                                                            v11_6.append(v10_13);
                                                            com.yunke.util.j.a(v6_23, v11_6.toString());
                                                            if (v3_13 != null) {
                                                                if (!v0_1.l()) {
                                                                    int v6_27 = v5_6.n();
                                                                    long v7_21 = v3_13.q().size();
                                                                    StringBuilder v8_13 = new StringBuilder();
                                                                    v8_13.append("videoRvNode==");
                                                                    v8_13.append(v7_21);
                                                                    com.yunke.util.j.a(v6_27, v8_13.toString());
                                                                    if (v3_13.q().size() > 0) {
                                                                        int v6_35;
                                                                        int v6_33 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v3_13.q()));
                                                                        if ((v6_33 == 0) || (com.yunke.rpa.uni.UiObject.u(v6_33, 0, 0, 2, 0) != 1)) {
                                                                            v6_35 = 0;
                                                                        } else {
                                                                            v6_35 = 1;
                                                                        }
                                                                        if (v6_35 == 0) {
                                                                            com.yunke.rpa.api.By.a.P0(2000);
                                                                            String v3_18 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v3_13.q()));
                                                                            if (v3_18 != null) {
                                                                                com.yunke.rpa.uni.UiObject.s0(v3_18, 0, 0, 2, 0);
                                                                            }
                                                                            v6_35 = 1;
                                                                        }
                                                                        String v3_19 = v5_6.n();
                                                                        com.yunke.rpa.uni.UiObject v5_8 = new StringBuilder();
                                                                        v5_8.append("findVideo videoRvNode click=");
                                                                        v5_8.append(v6_35);
                                                                        com.yunke.util.j.a(v3_19, v5_8.toString());
                                                                    }
                                                                    if (!v0_1.l()) {
                                                                        v0_1.a0("进入个人主页...");
                                                                        String v3_22 = com.yunke.rpa.api.By.a;
                                                                        int v6_37 = 1;
                                                                        com.yunke.rpa.uni.UiObject v1_4 = v3_22.q("TextView").v("私信").r(1).P(1000);
                                                                        if (v1_4 == null) {
                                                                            com.yunke.rpa.uni.UiObject v1_9 = com.yunke.rpa.uni.BySelector.Q(v3_22.q("ImageView").v("更多").r(v6_37), 0, v6_37, 0);
                                                                            if (v1_9 != null) {
                                                                                com.yunke.rpa.uni.UiObject.s0(v1_9, 0, 0, 2, 0);
                                                                                v3_22.P0(1500);
                                                                                if (com.yunke.rpa.uni.BySelector.Q(v3_22.q("android.widget.TextView").r0("抖音号"), 0, 1, 0) != null) {
                                                                                    v1_4 = v3_22.q("android.widget.TextView").n0("发私信").P(1000);
                                                                                } else {
                                                                                    return 0;
                                                                                }
                                                                            } else {
                                                                                return 0;
                                                                            }
                                                                        }
                                                                        if (v1_4 != null) {
                                                                            com.yunke.rpa.uni.UiObject.s0(v1_4, 0, 0, 2, 0);
                                                                        }
                                                                        com.yunke.helper.task.data.z0.l("跳转完成");
                                                                        return 1;
                                                                    } else {
                                                                        return 0;
                                                                    }
                                                                } else {
                                                                    return 0;
                                                                }
                                                            } else {
                                                                com.yunke.util.j.a(v5_6.n(), "videoRvNode为null");
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v14.n(), "第一个用户没找到，直接退出");
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            com.yunke.util.j.a(v14.n(), "checkTiktokHome   222222 ");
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
                this.a0("未找到主界面...");
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean q0(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "videoLink");
        com.blankj.utilcode.util.v.b(p7);
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            com.yunke.helper.utils.AppUtils.a.n("com.ss.android.ugc.aweme");
            String v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(5000);
            String v1_0 = com.yunke.helper.script.Script.a;
            String v3_1 = v1_0.n();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("specifyVideoComment videoLink=");
            v4_1.append(p7);
            com.yunke.util.j.a(v3_1, v4_1.toString());
            if (!this.l()) {
                String v0_3 = 1;
                Boolean v5_1 = 0;
                String v7_6 = com.yunke.rpa.uni.BySelector.Q(v0_1.R0("打开看看").r(1), 0, 1, 0);
                String v1_1 = v1_0.n();
                if (v7_6 == null) {
                    v0_3 = 0;
                }
                if (v7_6 != null) {
                    v5_1 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v7_6, 0, 0, 2, 0));
                }
                String v7_9 = new StringBuilder();
                v7_9.append("specifyVideoComment openVideoNode!=null ");
                v7_9.append(v0_3);
                v7_9.append("  click=");
                v7_9.append(v5_1);
                com.yunke.util.j.a(v1_1, v7_9.toString());
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
