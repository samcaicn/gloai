package com.yunke.helper.script.sendMsg;
public final class WechatSendGrowAllMsg {
    public static final com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg a;
    private static java.util.List b;
    private static java.util.List c;
    private static final java.util.Map d;
    public static final int e;

    static WechatSendGrowAllMsg()
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.a = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg();
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.d = new java.util.LinkedHashMap();
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.e = 8;
        return;
    }

    private WechatSendGrowAllMsg()
    {
        return;
    }

    static synthetic Object A(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, long p1, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.z(p1, p3);
    }

    private final Object B(com.yunke.repository.model.WechatSendMsgAllModel p7, kotlin.coroutines.Continuation p8)
    {
        String v0_10;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$c)) {
            v0_10 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$c(this, p8);
        } else {
            v0_10 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$c) p8);
            String v1_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$c) p8).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$c) p8).c = (v1_6 - -2147483648);
            }
        }
        String v8_4 = v0_10.a;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_6 = v0_10.c;
        if (v2_6 == null) {
            kotlin.ResultKt.throwOnFailure(v8_4);
            if (!p7.getSendModel().isEmpty()) {
                Boolean v7_2 = this.y(p7);
                if (!v7_2.isEmpty()) {
                    String v8_9 = com.yunke.helper.script.Script.a.n();
                    String v2_7 = v7_2.size();
                    String v4_2 = new StringBuilder();
                    v4_2.append("开始下载资源，总数: ");
                    v4_2.append(v2_7);
                    com.yunke.util.j.a(v8_9, v4_2.toString());
                    v0_10.c = 1;
                    v8_4 = com.yunke.helper.ui.task.TaskDataUtils.a.m(v7_2, v0_10);
                    if (v8_4 == v1_4) {
                        return v1_4;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有需要下载的资源");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "素材列表为空，直接返回成功");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v2_6 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_4);
            }
        }
        String v8_14 = ((kotlin.Pair) v8_4);
        Boolean v7_13 = ((Boolean) v8_14.component1()).booleanValue();
        String v8_16 = ((java.util.ArrayList) v8_14.component2());
        String v0_13 = com.yunke.helper.script.Script.a.n();
        String v1_7 = v8_16.size();
        String v2_11 = new StringBuilder();
        v2_11.append("下载完成，成功: ");
        v2_11.append(v7_13);
        v2_11.append(", 下载资源数: ");
        v2_11.append(v1_7);
        com.yunke.util.j.a(v0_13, v2_11.toString());
        if ((v7_13 != null) && (!v8_16.isEmpty())) {
            com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.d.clear();
            String v8_1 = v8_16.iterator();
            while (v8_1.hasNext()) {
                String v0_6 = ((com.yunke.common.net.entity.DownloadModel) v8_1.next());
                String v1_3 = v0_6.getUrl();
                String v0_7 = v0_6.getCopyFilePath();
                if ((!android.text.TextUtils.isEmpty(v1_3)) && (!android.text.TextUtils.isEmpty(v0_7))) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "url");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "localPath");
                    com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.d.put(v1_3, v0_7);
                    String v2_5 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v3_3 = new StringBuilder();
                    v3_3.append("保存映射: URL=");
                    v3_3.append(v1_3);
                    v3_3.append(" -> 本地路径=");
                    v3_3.append(v0_7);
                    com.yunke.util.j.a(v2_5, v3_3.toString());
                }
            }
            String v8_3 = com.yunke.helper.script.Script.a.n();
            String v0_3 = com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.d.size();
            String v1_2 = new StringBuilder();
            v1_2.append("URL映射保存完成，总数: ");
            v1_2.append(v0_3);
            com.yunke.util.j.a(v8_3, v1_2.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_13);
    }

    private final Object C(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$d)) {
            v0_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$d(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$d) p7);
            int v1_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$d) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$d) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        boolean v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            Object v0_8;
            java.util.Iterator v7_9 = v7_8.iterator();
            if (v7_9.hasNext()) {
                v0_8 = v7_9.next();
                if (v7_9.hasNext()) {
                    int v2_6 = ((com.yunke.rpa.uni.UiObject) v0_8).l().bottom;
                    do {
                        boolean v3_2 = v7_9.next();
                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v3_2).l().bottom;
                        if (v2_6 < v4_4) {
                            v0_8 = v3_2;
                            v2_6 = v4_4;
                        }
                    } while(v7_9.hasNext());
                }
            } else {
                v0_8 = 0;
            }
            Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_8);
            if (v0_9 != null) {
                return v0_9;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object D(kotlin.coroutines.Continuation p5)
    {
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        java.util.List v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8058);
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8060);
        }
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8061);
        }
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8062);
        }
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8063);
        }
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8064);
        }
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8065);
        }
        if ((v0_0 == null) || (v0_0.isEmpty())) {
            v0_0 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FIREND_DETAIL_LABEL_TEXT_8066);
        }
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            int v1_7 = v0_0.size();
            int v2 = 0;
            while (v2 < v1_7) {
                boolean v3_1 = ((android.view.accessibility.AccessibilityNodeInfo) v0_0.get(v2));
                if (v3_1) {
                    boolean v3_2 = v3_1.getText();
                    if (v3_2) {
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_1.add(v3_2.toString()));
                    }
                }
                v2++;
            }
        }
        return v5_1;
    }

    private final String E(String p5)
    {
        if ((kotlin.text.StringsKt.startsWith$default(p5, "http://", 0, 2, 0)) || (kotlin.text.StringsKt.startsWith$default(p5, "https://", 0, 2, 0))) {
            String v0_3 = ((String) com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.d.get(p5));
            if (v0_3 != null) {
                return v0_3;
            }
        }
        return p5;
    }

    private final java.util.List F(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            String v0_12 = com.yunke.common.utils.b0.h("key_group_send_massage_cache", "");
            if (!android.text.TextUtils.isEmpty(v0_12)) {
                new java.util.HashMap();
                String v0_2 = new com.google.gson.Gson().fromJson(v0_12, new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$getSendPersonCache$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "Gson().fromJson(string, …g?, String?>?>() {}.type)");
                String v0_5 = ((String) ((java.util.Map) v0_2).get(p6));
                if (!android.text.TextUtils.isEmpty(v0_5)) {
                    String v0_9 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.entity.OperationCacheEntity)).getmSendList();
                    if ((v0_9 != null) && (!v0_9.isEmpty())) {
                        String v1_12 = com.yunke.helper.script.Script.a.n();
                        String v2_5 = v0_9.size();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("getSendPersonCache: 从缓存中读取到");
                        v3_1.append(v2_5);
                        v3_1.append("个已发送人员，taskKey=");
                        v3_1.append(p6);
                        com.yunke.util.j.a(v1_12, v3_1.toString());
                        return v0_9;
                    }
                }
                String v0_11 = com.yunke.helper.script.Script.a.n();
                String v1_10 = new StringBuilder();
                v1_10.append("getSendPersonCache: taskKey=");
                v1_10.append(p6);
                v1_10.append("在缓存中不存在或列表为空");
                com.yunke.util.j.a(v0_11, v1_10.toString());
                return kotlin.collections.CollectionsKt.emptyList();
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getSendPersonCache: 缓存为空，返回空列表");
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getSendPersonCache: taskKey为空，返回空列表");
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final boolean G(String p4)
    {
        if (!com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c.isEmpty()) {
            java.util.Iterator v0_3 = com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c;
            if ((v0_3 == null) || (!v0_3.isEmpty())) {
                java.util.Iterator v0_1 = v0_3.iterator();
                while (v0_1.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_1.next()), p4)) {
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

    private final Object H(int p5, kotlin.coroutines.Continuation p6)
    {
        int v0 = 1;
        if ((!com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b.isEmpty()) || (p5 != null)) {
            if (com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b.size() < p5) {
                v0 = 0;
            }
            String v6_2 = com.yunke.helper.script.Script.a.n();
            int v1_1 = com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b.size();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("开始位置");
            v2_1.append(v0);
            v2_1.append("---");
            v2_1.append(p5);
            v2_1.append("---");
            v2_1.append(v1_1);
            com.yunke.util.j.a(v6_2, v2_1.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    static synthetic Object I(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, int p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.H(p1, p2);
    }

    private final Object J(boolean p33, kotlin.coroutines.Continuation p34)
    {
        String v2_1;
        if (!(p34 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$e)) {
            v2_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$e(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$e) p34);
            Object v3_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$e) p34).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$e) p34).d = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v4_7;
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v4_3;
        Boolean v1_17 = v2_1.b;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_17);
                if (!p33) {
                    if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                        v2_1.a = this;
                        v2_1.d = 9;
                        v1_17 = this.N(v2_1);
                        if (v1_17 != v3_1) {
                            v4_7 = this;
                            if (!((Boolean) v1_17).booleanValue()) {
                                Boolean v1_61 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2094938, 0);
                                if ((v1_61 != null) && (v1_61.length() != 0)) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top主页面");
                                v2_1.a = v4_7;
                                v2_1.d = 10;
                                if (v4_7.T(v2_1) != v3_1) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top滑动1");
                                    v2_1.a = v4_7;
                                    v2_1.d = 11;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                        v2_1.a = v4_7;
                                        v2_1.d = 12;
                                        if (v4_7.T(v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top滑动2");
                                            v2_1.a = v4_7;
                                            v2_1.d = 13;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                v2_1.a = 0;
                                                v2_1.d = 14;
                                                if (v4_7.T(v2_1) != v3_1) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top滑动3");
                                                    v2_1.d = 15;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "主页面");
                        v2_1.a = this;
                        v2_1.d = 3;
                        if (this.T(v2_1) != v3_1) {
                            v4_3 = this;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动1");
                            v2_1.a = v4_3;
                            v2_1.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                v2_1.a = v4_3;
                                v2_1.d = 5;
                                if (v4_3.T(v2_1) != v3_1) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动2");
                                    v2_1.a = v4_3;
                                    v2_1.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                        v2_1.a = 0;
                                        v2_1.d = 7;
                                        if (v4_3.T(v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动3");
                                            v2_1.d = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    v2_1.d = 1;
                    if (this.T(v2_1) != v3_1) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动");
                        v2_1.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                        } else {
                            return v3_1;
                        }
                    } else {
                        return v3_1;
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 3:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 4:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 5:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 6:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_17);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 9:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 10:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 11:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 12:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 13:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_17);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    static synthetic Object K(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.J(p1, p2);
    }

    private final Object L(String p3, kotlin.coroutines.Continuation p4)
    {
        int v0 = 0;
        if (!com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b.isEmpty()) {
            java.util.Iterator v4_3 = com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b;
            if ((v4_3 == null) || (!v4_3.isEmpty())) {
                java.util.Iterator v4_1 = v4_3.iterator();
                while (v4_1.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v4_1.next()), p3)) {
                        v0 = 1;
                        break;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object M(com.yunke.repository.model.WechatSendMsgAllModel p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v0_3;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$f)) {
            v0_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$f(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$f) p8);
            java.util.List v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$f) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$f) p8).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v0_2;
        boolean v8_1 = v0_3.c;
        java.util.List v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.e;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (p7.getLabelType() != 0) {
                v0_3.a = this;
                v0_3.b = p7;
                v0_3.e = 1;
                v8_1 = this.D(v0_3);
                if (v8_1 != v1_1) {
                    v0_2 = this;
                } else {
                    return v1_1;
                }
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((com.yunke.repository.model.WechatSendMsgAllModel) v0_3.b);
                v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        boolean v8_4 = ((java.util.List) v8_1);
        if (!v8_4.isEmpty()) {
            java.util.List v1_5 = v0_2.O(p7.getLabel());
            if (!v1_5.isEmpty()) {
                boolean v8_5 = v0_2.t(v8_4, v1_5, p7.getLabelMatchType());
                Boolean v7_5 = p7.getLabelType();
                if (v7_5 == 1) {
                    if (!v8_5) {
                        v3_0 = 0;
                    }
                } else {
                    if ((v7_5 == 2) && (v8_5)) {
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
            } else {
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (p7.getLabelType() != 2) {
                v3_0 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_0);
        }
    }

    private final Object N(kotlin.coroutines.Continuation p7)
    {
        Boolean v7_3 = d3.c.h(com.yunke.helper.UiApp.mContext);
        if ((v7_3 != null) && (kotlin.text.StringsKt.contains$default(v7_3, "com.tencent.mm", 0, 2, 0))) {
            Boolean v7_2 = d3.c.d(com.yunke.helper.UiApp.mContext);
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v4_1 = new StringBuilder();
            v4_1.append("getTopComp==");
            v4_1.append(v7_2);
            com.yunke.util.j.a(v1_1, v4_1.toString());
            if (v7_2 != null) {
                Boolean v7_4 = v7_2.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "topComp.className");
                if (kotlin.text.StringsKt.contains$default(v7_4, "com.tencent.mm.ui.LauncherUI", 0, 2, 0)) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final java.util.List O(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8);
            java.util.ArrayList v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
            java.util.Iterator v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
            java.util.ArrayList v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
            }
            java.util.ArrayList v8_4 = new java.util.ArrayList();
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                Object v1_5 = v0_3.next();
                if (!android.text.TextUtils.isEmpty(((String) v1_5))) {
                    v8_4.add(v1_5);
                }
            }
            return v8_4;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private final Object P(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object Q(String p2, kotlin.coroutines.Continuation p3)
    {
        java.util.List v3_0 = com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b;
        if ((v3_0 == null) || (!v3_0.isEmpty())) {
            java.util.List v3_2 = v3_0.iterator();
            while (v3_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v3_2.next()), p2)) {
                }
            }
            com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b.add(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object R(String p2, kotlin.coroutines.Continuation p3)
    {
        java.util.List v3_0 = com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c;
        if ((v3_0 == null) || (!v3_0.isEmpty())) {
            java.util.List v3_2 = v3_0.iterator();
            while (v3_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v3_2.next()), p2)) {
                }
            }
            com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c.add(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void S(String p6)
    {
        if ((!android.text.TextUtils.isEmpty(p6)) && (!com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c.isEmpty())) {
            int v1_0 = com.yunke.common.utils.b0.h("key_all_new_grow_send_massage_cache", "");
            StringBuilder v2_1 = new java.util.HashMap();
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                int v1_2 = new com.google.gson.Gson().fromJson(v1_0, new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$saveSendPersonCache$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "Gson().fromJson(string, …g?, String?>?>() {}.type)");
                v2_1 = ((java.util.Map) v1_2);
            }
            int v1_6;
            int v1_4 = ((String) v2_1.get(p6));
            if (android.text.TextUtils.isEmpty(v1_4)) {
                v1_6 = new com.yunke.common.net.entity.OperationCacheEntity();
            } else {
                v1_6 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v1_4, com.yunke.common.net.entity.OperationCacheEntity));
            }
            String v3_7 = v1_6.getmSendList();
            if (v3_7 == null) {
                v3_7 = new java.util.ArrayList();
            }
            String v3_11 = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(v3_7, com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c)));
            v1_6.setmSendList(v3_11);
            v2_1.put(p6, new com.google.gson.Gson().toJson(v1_6));
            com.yunke.common.utils.b0.s("key_all_new_grow_send_massage_cache", new com.google.gson.Gson().toJson(v2_1));
            String v0_5 = com.yunke.helper.script.Script.a.n();
            int v1_17 = v3_11.size();
            StringBuilder v2_8 = new StringBuilder();
            v2_8.append("saveSendPersonCache: 已保存taskKey=");
            v2_8.append(p6);
            v2_8.append("，发送人数=");
            v2_8.append(v1_17);
            com.yunke.util.j.a(v0_5, v2_8.toString());
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "saveSendPersonCache: taskKey为空或发送列表为空，跳过保存");
            return;
        }
    }

    private final Object T(kotlin.coroutines.Continuation p10)
    {
        int v4 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
        com.yunke.rpa.api.By.a.G0(((int) (((double) (com.blankj.utilcode.util.g1.d() / 10)) * 4620974692658839552)), v4, 100, v4, 1500);
        return kotlin.Unit.INSTANCE;
    }

    private final Object U(com.yunke.repository.model.WechatSendMsgAllModel p30, int p31, String p32, kotlin.coroutines.Continuation p33)
    {
        int v1_3;
        com.yunke.helper.utils.WindowConsoleLogUtils v2_0;
        if (!(p33 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$g)) {
            v2_0 = this;
            v1_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$g(this, p33);
        } else {
            v1_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$g) p33);
            com.yunke.helper.utils.WindowConsoleLogUtils v2_39 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$g) p33).p;
            if ((v2_39 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$g) p33).p = (v2_39 - -2147483648);
                v2_0 = this;
            }
        }
        Object v5_0;
        com.yunke.helper.utils.WindowConsoleLogUtils v2_1;
        int v10_15;
        int v11_0;
        Object v5_2;
        String v8_1;
        int v11_1;
        Object v5_3;
        String v8_2;
        Object v5_4;
        int v14_19;
        Object v5_5;
        Object v5_6;
        int v11_5;
        Object v5_7;
        int v11_7;
        Object v5_9;
        int v11_8;
        Object v5_11;
        int v11_10;
        int v13_0;
        int v11_11;
        Object v5_13;
        int v13_3;
        int v13_4;
        int v14_31;
        int v13_5;
        int v13_6;
        int v6_3;
        int v11_18;
        int v13_8;
        int v6_4;
        int v11_19;
        int v6_6;
        int v6_9;
        String v15_0;
        String v15_1;
        String v15_2;
        int v6_13;
        String v15_3;
        int v13_18;
        int v11_28;
        String v26_0;
        String v15_5;
        int v13_20;
        String v26_1;
        com.yunke.helper.utils.WindowConsoleLogUtils v2_35;
        int v6_18;
        int v9_0;
        int v11_34;
        int v9_2;
        int v6_21;
        int v9_3;
        int v9_4;
        int v9_5;
        String v15_13;
        int v13_29;
        int v9_7;
        int v16_0;
        int v10_11;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_3;
        int v7_1;
        int v9_17;
        int v7_2;
        int v1_1;
        int v7_3;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_8;
        int v7_4;
        int v12_0;
        int v12_1;
        int v7_5;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_9;
        int v4_1;
        int v4_3;
        int v12_4;
        int v10_0;
        int v14_0;
        int v12_6;
        int v14_1;
        int v10_1;
        int v12_7;
        int v12_8;
        int v4_7;
        int v4_8;
        int v10_4;
        com.yunke.helper.utils.WindowConsoleLogUtils v2_64;
        int v7_13;
        int v10_5;
        int v14_5;
        int v4_0;
        int v10_6;
        int v4_10;
        int v4_11;
        int v10_7;
        int v10_8;
        int v14_8;
        int v7_17;
        int v14_9;
        int v10_10;
        int v14_11;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_7 = v1_3.n;
        Object v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v8_21 = "";
        switch (v1_3.p) {
            case 0:
                v16_0 = 1;
                kotlin.ResultKt.throwOnFailure(v0_7);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_36 = p30.getSendModel();
                if ((v0_36 != null) && (!v0_36.isEmpty())) {
                    v4_7 = p32;
                    v12_6 = p30.getSendModel();
                    v5_0 = v1_3;
                    v15_5 = v2_0;
                    v11_0 = 1;
                    v6_9 = 0;
                    v7_4 = 0;
                    v9_7 = 0;
                    v10_7 = 0;
                    v0_3 = p30;
                    v1_1 = p31;
                    while (v10_7 < v12_6.size()) {
                        String v31_4;
                        int v30_5;
                        int v13_36 = ((com.yunke.repository.model.ContentModel) v12_6.get(v10_7));
                        int v14_32 = v13_36.getType();
                        v26_0 = v8_21;
                        switch (v14_32.hashCode()) {
                            case 49:
                                int v30_2 = v13_36;
                                if (v14_32.equals("1")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                    String v18_3 = v30_2.getContent();
                                    v5_0.a = v15_5;
                                    v5_0.b = v0_3;
                                    v5_0.c = v4_7;
                                    v5_0.d = v12_6;
                                    v5_0.e = 0;
                                    v5_0.f = v1_1;
                                    v5_0.g = v10_7;
                                    v5_0.h = v9_7;
                                    v5_0.i = v7_4;
                                    v5_0.j = v6_9;
                                    v5_0.p = v16_0;
                                    com.yunke.helper.utils.WindowConsoleLogUtils v2_34 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v18_3, 0, 0, 0, 0, v5_0, 30, 0);
                                    if (v2_34 != v3_2) {
                                        v12_8 = v0_3;
                                        v0_7 = v2_34;
                                        v2_35 = v7_4;
                                        v7_5 = v10_7;
                                        v10_8 = v12_6;
                                        v11_0 = ((Boolean) v0_7).booleanValue();
                                        v16_0 = 1;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_32 = (v7_5 + 1);
                                        if ((v9_7 != 0) || (v11_0 == 0)) {
                                            v10_7 = v0_32;
                                            v0_3 = v12_8;
                                            v12_6 = v10_8;
                                            v7_4 = v2_35;
                                            v8_21 = v26_0;
                                        } else {
                                            v10_7 = v0_32;
                                            v0_3 = v12_8;
                                            v12_6 = v10_8;
                                            v7_4 = v2_35;
                                            v9_7 = 1;
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                }
                            case 50:
                                if (v14_32.equals("2")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                    int v13_11 = v16_0;
                                    while(true) {
                                        int v14_35 = (v10_7 + v13_11);
                                        com.yunke.helper.script.wechat.WechatShareScript$ShareType v17_9 = v11_0;
                                        if ((v14_35 >= v12_6.size()) || (v13_11 >= 5)) {
                                            break;
                                        }
                                        int v11_46 = ((com.yunke.repository.model.ContentModel) v12_6.get(v14_35));
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v11_46.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v11_46.getType(), "3"))) {
                                            break;
                                        }
                                        v13_11++;
                                        v11_0 = v17_9;
                                    }
                                    com.yunke.helper.utils.WindowConsoleLogUtils v2_68 = com.yunke.helper.script.Script.a;
                                    int v11_49 = v2_68.n();
                                    int v14_39 = new StringBuilder();
                                    int v30_8 = v2_68;
                                    v14_39.append("准备发送图片/视频，起始索引: ");
                                    v14_39.append(v7_4);
                                    v14_39.append(", 数量: ");
                                    v14_39.append(v13_11);
                                    com.yunke.util.j.c(v11_49, v14_39.toString());
                                    if (v6_9 == 0) {
                                        v5_0.a = v15_5;
                                        v5_0.b = v0_3;
                                        v5_0.c = v4_7;
                                        v5_0.d = v12_6;
                                        v5_0.e = 0;
                                        v5_0.f = v1_1;
                                        v5_0.g = v10_7;
                                        v5_0.h = v9_7;
                                        v5_0.i = v7_4;
                                        int v11_51 = v17_9;
                                        v5_0.j = v11_51;
                                        v5_0.k = v6_9;
                                        v5_0.l = v13_11;
                                        v5_0.p = 8;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v5_0) != v3_2) {
                                            v11_19 = v1_1;
                                            v1_3 = v5_0;
                                            v5_7 = v6_9;
                                            v6_13 = v11_51;
                                            v14_19 = v0_3;
                                            v13_20 = v4_7;
                                            v4_1 = v13_11;
                                            v1_3.a = v15_5;
                                            v1_3.b = v14_19;
                                            v1_3.c = v13_20;
                                            v1_3.d = v12_6;
                                            v1_3.f = v11_19;
                                            v1_3.g = v10_7;
                                            v1_3.h = v9_7;
                                            v1_3.i = v7_4;
                                            v1_3.j = v6_13;
                                            v1_3.k = v5_7;
                                            v1_3.l = v4_1;
                                            v1_3.p = 9;
                                            int v20_6 = v1_3;
                                            v0_7 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v20_6, 2, 0);
                                            if (v0_7 != v3_2) {
                                                v1_3 = v20_6;
                                                int v6_33 = v7_4;
                                                int v7_24 = v9_7;
                                                v9_2 = v10_7;
                                                v10_10 = v11_19;
                                                v11_18 = v12_6;
                                                v12_1 = v13_20;
                                                v13_18 = v14_19;
                                                v14_1 = v15_5;
                                                if (!((Boolean) v0_7).booleanValue()) {
                                                    v15_0 = v7_24;
                                                    v5_0 = v1_3;
                                                    v1_1 = v10_10;
                                                    v10_0 = v11_18;
                                                    v11_0 = v6_13;
                                                    v2_1 = v6_33;
                                                    v8_1 = v5_7;
                                                    v0_3 = v13_18;
                                                    int v9_6 = (v9_2 + v4_1);
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v2_28 = (v2_1 + v4_1);
                                                    int v4_6 = com.yunke.helper.script.Script.a.n();
                                                    int v13_10 = new StringBuilder();
                                                    v13_10.append("图片/视频发送完成，下次起始索引: ");
                                                    v13_10.append(v2_28);
                                                    com.yunke.util.j.c(v4_6, v13_10.toString());
                                                    if ((v15_0 != null) || (v11_0 == 0)) {
                                                        v7_4 = v2_28;
                                                        v6_9 = v8_1;
                                                        v4_7 = v12_1;
                                                        v8_21 = v26_0;
                                                        v12_6 = v10_0;
                                                        v10_7 = v9_6;
                                                        v9_7 = v15_0;
                                                        v15_5 = v14_1;
                                                    } else {
                                                        v7_4 = v2_28;
                                                        v6_9 = v8_1;
                                                        v4_7 = v12_1;
                                                        v15_5 = v14_1;
                                                        v8_21 = v26_0;
                                                        v12_6 = v10_0;
                                                        v10_7 = v9_6;
                                                        v9_7 = v16_0;
                                                    }
                                                } else {
                                                    v1_3.a = v14_1;
                                                    v1_3.b = v13_18;
                                                    v1_3.c = v12_1;
                                                    v1_3.d = v11_18;
                                                    v1_3.f = v10_10;
                                                    v1_3.g = v9_2;
                                                    v1_3.h = v7_24;
                                                    v1_3.i = v6_33;
                                                    v1_3.j = v5_7;
                                                    v1_3.k = v4_1;
                                                    v1_3.p = 10;
                                                    v8_2 = v6_33;
                                                    v15_1 = v7_24;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_2) {
                                                        v1_3.a = v14_1;
                                                        v1_3.b = v13_18;
                                                        v1_3.c = v12_1;
                                                        v1_3.d = v11_18;
                                                        v1_3.f = v10_10;
                                                        v1_3.g = v9_2;
                                                        v1_3.h = v15_1;
                                                        v1_3.i = v8_2;
                                                        v1_3.j = v5_7;
                                                        v1_3.k = v4_1;
                                                        v1_3.p = 11;
                                                        int v22_0 = v1_3;
                                                        int v19_0 = v4_1;
                                                        String v18_0 = v8_2;
                                                        v0_7 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v18_0, v19_0, 0, 0, v22_0, 12, 0);
                                                        if (v0_7 != v3_2) {
                                                            v10_1 = v9_2;
                                                            v9_0 = v15_1;
                                                            v15_2 = v14_1;
                                                            v14_0 = v13_18;
                                                            v13_0 = v12_1;
                                                            v12_0 = v11_18;
                                                            v11_1 = v10_10;
                                                            v2_1 = v18_0;
                                                            v4_1 = v19_0;
                                                            v1_3 = v22_0;
                                                            if (v0_7 != null) {
                                                                v0_8 = 0;
                                                            } else {
                                                                v0_8 = v16_0;
                                                            }
                                                            v1_3.a = v15_2;
                                                            v1_3.b = v14_0;
                                                            v1_3.c = v13_0;
                                                            v1_3.d = v12_0;
                                                            v1_3.f = v11_1;
                                                            v1_3.g = v10_1;
                                                            v1_3.h = v9_0;
                                                            v1_3.i = v2_1;
                                                            v1_3.j = v0_8;
                                                            v1_3.k = v5_7;
                                                            v1_3.l = v4_1;
                                                            v1_3.p = 12;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_3) != v3_2) {
                                                                v8_1 = v5_7;
                                                                v5_0 = v1_3;
                                                                v1_1 = v11_1;
                                                                v11_0 = v0_8;
                                                                v0_3 = v14_0;
                                                                v14_1 = v15_2;
                                                                v15_0 = v9_0;
                                                                v9_2 = v10_1;
                                                                v10_0 = v12_0;
                                                                v12_1 = v13_0;
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    } else {
                                                        return v3_2;
                                                    }
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        String v8_6;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v2_3 = ((com.yunke.repository.model.ContentModel) v12_6.get(v10_7));
                                        v11_5 = v15_5.E(v2_3.getContent());
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getType(), "3")) {
                                            v8_6 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
                                        } else {
                                            v8_6 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.e;
                                        }
                                        int v14_3 = v30_8.n();
                                        com.yunke.helper.utils.WindowConsoleLogUtils v2_4 = v2_3.getType();
                                        Object v27_0 = v3_2;
                                        Object v3_1 = new StringBuilder();
                                        com.yunke.helper.script.wechat.WechatShareScript$ShareType v17_1 = v8_6;
                                        v3_1.append("快速发送模式，文件路径: ");
                                        v3_1.append(v11_5);
                                        v3_1.append(", 类型: ");
                                        v3_1.append(v2_4);
                                        com.yunke.util.j.a(v14_3, v3_1.toString());
                                        if (android.text.TextUtils.isEmpty(v11_5)) {
                                            v3_2 = v27_0;
                                            com.yunke.util.j.c(v30_8.n(), "文件路径为空，将使用常规方式发送");
                                        } else {
                                            if (!new java.io.File(v11_5).exists()) {
                                                v3_2 = v27_0;
                                                com.yunke.helper.utils.WindowConsoleLogUtils v2_11 = v30_8.n();
                                                String v8_11 = new StringBuilder();
                                                v8_11.append("本地文件不存在，将使用常规方式发送: ");
                                                v8_11.append(v11_5);
                                                com.yunke.util.j.c(v2_11, v8_11.toString());
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("文件不存在，降级为常规发送");
                                            } else {
                                                v5_0.a = v15_5;
                                                v5_0.b = v0_3;
                                                v5_0.c = v4_7;
                                                v5_0.d = v12_6;
                                                v5_0.e = v11_5;
                                                v5_0.f = v1_1;
                                                v5_0.g = v10_7;
                                                v5_0.h = v9_7;
                                                v5_0.i = v7_4;
                                                v5_0.j = v6_9;
                                                v5_0.k = v13_11;
                                                v5_0.p = 2;
                                                com.yunke.helper.utils.WindowConsoleLogUtils v2_15 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.fastSendImageOrVideo(v11_5, v17_1, v5_0);
                                                v3_2 = v27_0;
                                                if (v2_15 != v3_2) {
                                                    v10_4 = v1_1;
                                                    v1_3 = v5_0;
                                                    v5_2 = v6_9;
                                                    v6_3 = v7_4;
                                                    v7_1 = v9_7;
                                                    v9_2 = v10_7;
                                                    v13_5 = v4_7;
                                                    v4_1 = v13_11;
                                                    v14_8 = v0_3;
                                                    v0_7 = v2_15;
                                                    int v30_1;
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v0_11 = ((Boolean) v0_7).booleanValue();
                                                    if (v0_11 == null) {
                                                        v30_1 = v0_11;
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "快速发送失败，将使用常规方式发送");
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送失败，降级为常规发送");
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils v2_20 = com.yunke.helper.script.Script.a.n();
                                                        String v8_16 = new StringBuilder();
                                                        v30_1 = v0_11;
                                                        v8_16.append("快速发送图片/视频成功: ");
                                                        v8_16.append(v11_5);
                                                        com.yunke.util.j.a(v2_20, v8_16.toString());
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送图片/视频成功");
                                                    }
                                                    v0_9 = v30_1;
                                                    v11_7 = v12_6;
                                                    v12_1 = v13_5;
                                                    v13_3 = v14_8;
                                                    v14_1 = v15_5;
                                                    if (v0_9 != null) {
                                                        v5_0 = v1_3;
                                                        v8_1 = v5_2;
                                                        v2_1 = v6_3;
                                                        v15_0 = v7_1;
                                                        v1_1 = v10_4;
                                                        v10_0 = v11_7;
                                                        v0_3 = v13_3;
                                                        v11_0 = v16_0;
                                                    } else {
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始常规发送图片/视频");
                                                        v1_3.a = v14_1;
                                                        v1_3.b = v13_3;
                                                        v1_3.c = v12_1;
                                                        v1_3.d = v11_7;
                                                        v1_3.e = 0;
                                                        v1_3.f = v10_4;
                                                        v1_3.g = v9_2;
                                                        v1_3.h = v7_1;
                                                        v1_3.i = v6_3;
                                                        v1_3.j = v5_2;
                                                        v1_3.k = v4_1;
                                                        v1_3.p = 3;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_2) {
                                                            v5_4 = v5_2;
                                                            v1_3.a = v14_1;
                                                            v1_3.b = v13_3;
                                                            v1_3.c = v12_1;
                                                            v1_3.d = v11_7;
                                                            v1_3.f = v10_4;
                                                            v1_3.g = v9_2;
                                                            v1_3.h = v7_1;
                                                            v1_3.i = v6_3;
                                                            v1_3.j = v5_4;
                                                            v1_3.k = v4_1;
                                                            v1_3.p = 4;
                                                            int v20_1 = v1_3;
                                                            v0_7 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v20_1, 2, 0);
                                                            if (v0_7 != v3_2) {
                                                                v1_3 = v20_1;
                                                                if (!((Boolean) v0_7).booleanValue()) {
                                                                    v8_1 = v5_4;
                                                                    v2_1 = v6_3;
                                                                    v15_0 = v7_1;
                                                                    v0_3 = v13_3;
                                                                    v5_0 = v1_3;
                                                                    v1_1 = v10_4;
                                                                    v10_0 = v11_7;
                                                                    v11_0 = 0;
                                                                } else {
                                                                    v1_3.a = v14_1;
                                                                    v1_3.b = v13_3;
                                                                    v1_3.c = v12_1;
                                                                    v1_3.d = v11_7;
                                                                    v1_3.f = v10_4;
                                                                    v1_3.g = v9_2;
                                                                    v1_3.h = v7_1;
                                                                    v1_3.i = v6_3;
                                                                    v1_3.j = v5_4;
                                                                    v1_3.k = v4_1;
                                                                    v1_3.p = 5;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_2) {
                                                                        v9_4 = v9_2;
                                                                        v1_3.a = v14_1;
                                                                        v1_3.b = v13_3;
                                                                        v1_3.c = v12_1;
                                                                        v1_3.d = v11_7;
                                                                        v1_3.f = v10_4;
                                                                        v1_3.g = v9_4;
                                                                        v1_3.h = v7_1;
                                                                        v1_3.i = v6_3;
                                                                        v1_3.j = v5_4;
                                                                        v1_3.k = v4_1;
                                                                        v1_3.p = 6;
                                                                        int v22_2 = v1_3;
                                                                        int v19_2 = v4_1;
                                                                        String v18_2 = v6_3;
                                                                        v0_7 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v18_2, v19_2, 0, 0, v22_2, 12, 0);
                                                                        if (v0_7 != v3_2) {
                                                                            v15_3 = v14_1;
                                                                            v4_3 = v19_2;
                                                                            v1_3 = v22_2;
                                                                            v14_9 = v13_3;
                                                                            v13_6 = v12_1;
                                                                            v12_7 = v11_7;
                                                                            v11_11 = v10_4;
                                                                            v10_6 = v9_4;
                                                                            v9_5 = v7_1;
                                                                            v7_3 = v18_2;
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils v0_30;
                                                                            if (v0_7 != null) {
                                                                                v0_30 = 0;
                                                                            } else {
                                                                                v0_30 = v16_0;
                                                                            }
                                                                            v1_3.a = v15_3;
                                                                            v1_3.b = v14_9;
                                                                            v1_3.c = v13_6;
                                                                            v1_3.d = v12_7;
                                                                            v1_3.f = v11_11;
                                                                            v1_3.g = v10_6;
                                                                            v1_3.h = v9_5;
                                                                            v1_3.i = v7_3;
                                                                            v1_3.j = v0_30;
                                                                            v1_3.k = v5_4;
                                                                            v1_3.l = v4_3;
                                                                            v1_3.p = 7;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v1_3) != v3_2) {
                                                                                v4_1 = v4_3;
                                                                                v5_5 = v5_4;
                                                                                v6_6 = v0_30;
                                                                                v8_1 = v5_5;
                                                                                v2_1 = v7_3;
                                                                                v0_3 = v14_9;
                                                                                v14_1 = v15_3;
                                                                                v5_0 = v1_3;
                                                                                v15_0 = v9_5;
                                                                                v9_2 = v10_6;
                                                                                v1_1 = v11_11;
                                                                                v10_0 = v12_7;
                                                                                v12_1 = v13_6;
                                                                                v11_0 = v6_6;
                                                                            } else {
                                                                                return v3_2;
                                                                            }
                                                                        } else {
                                                                            return v3_2;
                                                                        }
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        v10_4 = v1_1;
                                        v1_3 = v5_0;
                                        v5_2 = v6_9;
                                        v6_3 = v7_4;
                                        v7_1 = v9_7;
                                        v9_2 = v10_7;
                                        v11_7 = v12_6;
                                        v12_1 = v4_7;
                                        v4_1 = v13_11;
                                        v13_3 = v0_3;
                                        v0_9 = 0;
                                    }
                                } else {
                                }
                            case 51:
                                if (v14_32.equals("3")) {
                                } else {
                                }
                                break;
                            case 52:
                                v30_5 = v6_9;
                                v31_4 = v7_4;
                                if (v14_32.equals("4")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                    v5_0.a = v15_5;
                                    v5_0.b = v0_3;
                                    v5_0.c = v4_7;
                                    v5_0.d = v12_6;
                                    v5_0.e = v13_36;
                                    v5_0.f = v1_1;
                                    v5_0.g = v10_7;
                                    v5_0.h = v9_7;
                                    int v7_23 = v31_4;
                                    v5_0.i = v7_23;
                                    v5_0.j = v11_0;
                                    int v6_32 = v30_5;
                                    v5_0.k = v6_32;
                                    v5_0.p = 13;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v5_0) != v3_2) {
                                        v14_11 = v0_3;
                                        v13_8 = v4_7;
                                        v4_8 = v6_32;
                                        v6_4 = v7_23;
                                        v7_2 = v9_7;
                                        v9_3 = v10_7;
                                        v10_5 = v1_1;
                                        v1_3 = v5_0;
                                        v5_6 = v11_0;
                                        v11_10 = v13_36;
                                        v1_3.a = v15_5;
                                        v1_3.b = v14_11;
                                        v1_3.c = v13_8;
                                        v1_3.d = v12_6;
                                        v1_3.e = v11_10;
                                        v1_3.f = v10_5;
                                        v1_3.g = v9_3;
                                        v1_3.h = v7_2;
                                        v1_3.i = v6_4;
                                        v1_3.j = v5_6;
                                        v1_3.k = v4_8;
                                        v1_3.p = 14;
                                        int v20_4 = v1_3;
                                        v0_7 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v20_4, 2, 0);
                                        if (v0_7 != v3_2) {
                                            v1_3 = v20_4;
                                            if (!((Boolean) v0_7).booleanValue()) {
                                                v5_0 = v1_3;
                                                v11_0 = v5_6;
                                                v2_64 = v7_2;
                                                v1_1 = v10_5;
                                                v4_7 = v13_8;
                                                v7_4 = v6_4;
                                                v6_9 = v4_8;
                                                v0_3 = v14_11;
                                                v10_7 = (v9_3 + 1);
                                                v9_7 = v2_64;
                                            } else {
                                                v1_3.a = v15_5;
                                                v1_3.b = v14_11;
                                                v1_3.c = v13_8;
                                                v1_3.d = v12_6;
                                                v1_3.e = v11_10;
                                                v1_3.f = v10_5;
                                                v1_3.g = v9_3;
                                                v1_3.h = v7_2;
                                                v1_3.i = v6_4;
                                                v1_3.j = v5_6;
                                                v1_3.k = v4_8;
                                                v1_3.p = 15;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_2) {
                                                    v4_0 = v4_8;
                                                    v5_3 = v5_6;
                                                    String v18_5;
                                                    int v20_5 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v15_5.E(v11_10.getContent()));
                                                    if (!android.text.TextUtils.isEmpty(v11_10.getDesc())) {
                                                        v18_5 = v11_10.getDesc();
                                                    } else {
                                                        v18_5 = v20_5;
                                                    }
                                                    if (android.text.TextUtils.isEmpty(v18_5)) {
                                                        if ((v7_2 != 0) || (v5_3 == null)) {
                                                            v11_0 = v5_3;
                                                            v2_64 = v7_2;
                                                            v0_3 = v14_11;
                                                            v5_0 = v1_3;
                                                            v7_4 = v6_4;
                                                            v1_1 = v10_5;
                                                            v6_9 = v4_0;
                                                        } else {
                                                            v11_0 = v5_3;
                                                            v7_4 = v6_4;
                                                            v0_3 = v14_11;
                                                            v2_64 = v16_0;
                                                            v5_0 = v1_3;
                                                            v6_9 = v4_0;
                                                            v1_1 = v10_5;
                                                        }
                                                        v4_7 = v13_8;
                                                    } else {
                                                        v1_3.a = v15_5;
                                                        v1_3.b = v14_11;
                                                        v1_3.c = v13_8;
                                                        v1_3.d = v12_6;
                                                        v1_3.e = 0;
                                                        v1_3.f = v10_5;
                                                        v1_3.g = v9_3;
                                                        v1_3.h = v7_2;
                                                        v1_3.i = v6_4;
                                                        v1_3.j = v4_0;
                                                        v1_3.p = 16;
                                                        int v23_3 = v1_3;
                                                        v0_7 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v18_5, 0, v20_5, 0, 0, v23_3, 26, 0);
                                                        if (v0_7 != v3_2) {
                                                            v11_8 = v12_6;
                                                            v12_4 = v13_8;
                                                            v13_4 = v14_11;
                                                            v14_5 = v15_5;
                                                            v1_3 = v23_3;
                                                            Object v5_15 = ((Boolean) v0_7).booleanValue();
                                                            v1_3.a = v14_5;
                                                            v1_3.b = v13_4;
                                                            v1_3.c = v12_4;
                                                            v1_3.d = v11_8;
                                                            v1_3.f = v10_5;
                                                            v1_3.g = v9_3;
                                                            v1_3.h = v7_2;
                                                            v1_3.i = v6_4;
                                                            v1_3.m = v5_15;
                                                            v1_3.j = v4_0;
                                                            v1_3.p = 17;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_3) != v3_2) {
                                                                v5_3 = v5_15;
                                                                v15_5 = v14_5;
                                                                v14_11 = v13_4;
                                                                v13_8 = v12_4;
                                                                v12_6 = v11_8;
                                                            } else {
                                                                return v3_2;
                                                            }
                                                        } else {
                                                            return v3_2;
                                                        }
                                                    }
                                                } else {
                                                    return v3_2;
                                                }
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    v6_9 = v30_5;
                                    v7_4 = v31_4;
                                }
                            case 53:
                                v30_5 = v6_9;
                                v31_4 = v7_4;
                                if (v14_32.equals("5")) {
                                } else {
                                }
                                break;
                            case 54:
                                if (v14_32.equals("6")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音内容...");
                                    v5_0.a = v15_5;
                                    v5_0.b = v0_3;
                                    v5_0.c = v4_7;
                                    v5_0.d = v12_6;
                                    v5_0.e = v13_36;
                                    v5_0.f = v1_1;
                                    v5_0.g = v10_7;
                                    v5_0.h = v9_7;
                                    v5_0.i = v7_4;
                                    v5_0.j = v11_0;
                                    v5_0.k = v6_9;
                                    v5_0.p = 18;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5_0) != v3_2) {
                                        v13_29 = v11_0;
                                        v11_34 = v13_36;
                                        v14_31 = v0_3;
                                        v7_17 = v4_7;
                                        v6_21 = v10_7;
                                        v4_11 = v6_9;
                                        v10_15 = v1_1;
                                        v1_3 = v5_0;
                                        v5_13 = v9_7;
                                        v9_17 = v15_5;
                                        v15_13 = v7_4;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_43 = com.yunke.helper.script.Script.a;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v2_47 = v0_43.n();
                                        String v8_28 = v11_34.getContent();
                                        int v30_4 = v0_43;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_45 = new StringBuilder();
                                        String v31_2 = v11_34;
                                        v0_45.append("发送语音内容");
                                        v0_45.append(v8_28);
                                        com.yunke.util.j.c(v2_47, v0_45.toString());
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_47 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v2_48 = v31_2.getContent();
                                        if (v2_48 == null) {
                                            v2_48 = v26_0;
                                        }
                                        com.yunke.helper.utils.WindowConsoleLogUtils v2_50 = com.yunke.helper.script.wechat.WechatSendMoneyScript.h(v0_47, v9_17.E(v2_48), 0, 2, 0);
                                        if (v2_50 == null) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "语音内容获取失败");
                                            v4_7 = v7_17;
                                            v11_0 = v13_29;
                                            v0_3 = v14_31;
                                            v7_4 = v15_13;
                                            v15_5 = v9_17;
                                            v9_7 = v5_13;
                                            v5_0 = v1_3;
                                            v1_1 = v10_15;
                                            v10_7 = (v6_21 + 1);
                                            v6_9 = v4_11;
                                        } else {
                                            String v31_3 = v2_50;
                                            Object v27_1 = v3_2;
                                            com.yunke.helper.utils.WindowConsoleLogUtils v2_51 = com.yunke.common.utils.m.s(v31_3);
                                            String v8_30 = v30_4.n();
                                            int v11_38 = new StringBuilder();
                                            int v32_1 = v0_47;
                                            v11_38.append("---当前语音时长--");
                                            v11_38.append(v2_51);
                                            com.yunke.util.j.c(v8_30, v11_38.toString());
                                            if (v2_51 <= 0) {
                                                v3_2 = v27_1;
                                                com.yunke.util.j.c(v30_4.n(), "语音时长太短");
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                                v0_7 = kotlin.Unit.INSTANCE;
                                                if (v0_7 != null) {
                                                } else {
                                                }
                                            } else {
                                                v1_3.a = v9_17;
                                                v1_3.b = v14_31;
                                                v1_3.c = v7_17;
                                                v1_3.d = v12_6;
                                                v1_3.e = 0;
                                                v1_3.f = v10_15;
                                                v1_3.g = v6_21;
                                                v1_3.h = v5_13;
                                                v1_3.i = v15_13;
                                                v1_3.j = v13_29;
                                                v1_3.k = v4_11;
                                                v1_3.p = 19;
                                                v0_7 = v32_1.q(v31_3, v2_51, v1_3);
                                                v3_2 = v27_1;
                                                if (v0_7 != v3_2) {
                                                    v11_28 = v10_15;
                                                    v10_15 = v11_28;
                                                } else {
                                                    return v3_2;
                                                }
                                            }
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                }
                            default:
                        }
                        v10_7++;
                        v8_21 = v26_0;
                    }
                    v26_1 = v8_21;
                    com.yunke.helper.utils.WindowConsoleLogUtils v2_37 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_6, 10));
                    int v6_23 = v12_6.iterator();
                    while (v6_23.hasNext()) {
                        int v7_20 = ((com.yunke.repository.model.ContentModel) v6_23.next());
                        String v8_25 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                        v8_25.setType(v7_20.getType());
                        v8_25.setContent(v7_20.getContent());
                        v8_25.setDesc(v7_20.getDesc());
                        v8_25.setSort(v7_20.getSort());
                        v2_37.add(v8_25);
                    }
                    v5_0.a = v0_3;
                    v5_0.b = v4_7;
                    v5_0.c = v2_37;
                    v5_0.d = 0;
                    v5_0.e = 0;
                    v5_0.f = v1_1;
                    v5_0.p = 20;
                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getNonXcxContentList(v2_37, v5_0) != v3_2) {
                        v7_13 = v0_3;
                        v6_18 = v4_7;
                        v4_10 = v1_1;
                        v1_3 = v5_0;
                        v5_11 = v2_37;
                        v1_3.a = v7_13;
                        v1_3.b = v6_18;
                        v1_3.c = 0;
                        v1_3.f = v4_10;
                        v1_3.p = 21;
                        v0_7 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getXcxSendList(v5_11, v1_3);
                        if (v0_7 != v3_2) {
                            v5_9 = v6_18;
                            v10_11 = v7_13;
                            int v14_28 = v1_3;
                            int v12_26 = v4_10;
                            int v6_27 = ((java.util.List) v0_7);
                            if (v6_27.isEmpty()) {
                                return v26_1;
                            } else {
                                v14_28.a = 0;
                                v14_28.b = 0;
                                v14_28.p = 22;
                                if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.saveXcxSendTask$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, v5_9, v6_27, 0, 0, 0, v10_11, 0, v12_26, "SOURCE_CODE_SEND_GROW_ALL_FRIENDS", v14_28, 92, 0) != v3_2) {
                                    return v26_1;
                                } else {
                                    return v3_2;
                                }
                            }
                        } else {
                            return v3_2;
                        }
                    } else {
                        return v3_2;
                    }
                } else {
                    return "没有内容";
                }
            case 1:
                int v4_12 = v1_3.j;
                Object v5_12 = v1_3.i;
                int v6_19 = v1_3.h;
                v7_5 = v1_3.g;
                int v9_10 = v1_3.f;
                v10_8 = ((java.util.List) v1_3.d);
                int v11_27 = ((String) v1_3.c);
                v12_8 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                int v13_31 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v2_35 = v5_12;
                v26_0 = "";
                v15_5 = v13_31;
                v5_0 = v1_3;
                v1_1 = v9_10;
                v9_7 = v6_19;
                v6_9 = v4_12;
                v4_7 = v11_27;
                break;
            case 2:
                v16_0 = 1;
                v4_1 = v1_3.k;
                v5_2 = v1_3.j;
                v6_3 = v1_3.i;
                v7_1 = v1_3.h;
                v9_2 = v1_3.g;
                v10_4 = v1_3.f;
                v11_5 = ((String) v1_3.e);
                v12_6 = ((java.util.List) v1_3.d);
                v13_5 = ((String) v1_3.c);
                v14_8 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 3:
                v16_0 = 1;
                v4_1 = v1_3.k;
                v5_4 = v1_3.j;
                v6_3 = v1_3.i;
                v7_1 = v1_3.h;
                v9_2 = v1_3.g;
                v10_4 = v1_3.f;
                v11_7 = ((java.util.List) v1_3.d);
                v12_1 = ((String) v1_3.c);
                v13_3 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v14_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 4:
                v16_0 = 1;
                v4_1 = v1_3.k;
                v5_4 = v1_3.j;
                v6_3 = v1_3.i;
                v7_1 = v1_3.h;
                v9_2 = v1_3.g;
                v10_4 = v1_3.f;
                v11_7 = ((java.util.List) v1_3.d);
                v12_1 = ((String) v1_3.c);
                v13_3 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v14_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 5:
                v16_0 = 1;
                v4_1 = v1_3.k;
                v5_4 = v1_3.j;
                v6_3 = v1_3.i;
                v7_1 = v1_3.h;
                v9_4 = v1_3.g;
                v10_4 = v1_3.f;
                v11_7 = ((java.util.List) v1_3.d);
                v12_1 = ((String) v1_3.c);
                v13_3 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v14_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 6:
                v16_0 = 1;
                v4_3 = v1_3.k;
                v5_4 = v1_3.j;
                int v6_16 = v1_3.i;
                int v7_11 = v1_3.h;
                int v9_9 = v1_3.g;
                int v10_12 = v1_3.f;
                int v11_21 = ((java.util.List) v1_3.d);
                int v12_19 = ((String) v1_3.c);
                int v13_24 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                int v14_23 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                v15_3 = v14_23;
                v14_9 = v13_24;
                v13_6 = v12_19;
                v12_7 = v11_21;
                v11_11 = v10_12;
                v10_6 = v9_9;
                v9_5 = v7_11;
                v7_3 = v6_16;
                break;
            case 7:
                v16_0 = 1;
                v4_1 = v1_3.l;
                v5_5 = v1_3.k;
                v6_6 = v1_3.j;
                v7_3 = v1_3.i;
                v9_5 = v1_3.h;
                v10_6 = v1_3.g;
                v11_11 = v1_3.f;
                v12_7 = ((java.util.List) v1_3.d);
                v13_6 = ((String) v1_3.c);
                v14_9 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 8:
                v16_0 = 1;
                v4_1 = v1_3.l;
                v5_7 = v1_3.k;
                v6_13 = v1_3.j;
                v7_4 = v1_3.i;
                v9_7 = v1_3.h;
                v10_7 = v1_3.g;
                v11_19 = v1_3.f;
                v12_6 = ((java.util.List) v1_3.d);
                v13_20 = ((String) v1_3.c);
                v14_19 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 9:
                v16_0 = 1;
                v4_1 = v1_3.l;
                v5_7 = v1_3.k;
                v6_13 = v1_3.j;
                v7_4 = v1_3.i;
                v9_7 = v1_3.h;
                v10_7 = v1_3.g;
                v11_19 = v1_3.f;
                v12_6 = ((java.util.List) v1_3.d);
                v13_20 = ((String) v1_3.c);
                v14_19 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 10:
                v16_0 = 1;
                v4_1 = v1_3.k;
                v5_7 = v1_3.j;
                int v6_12 = v1_3.i;
                int v7_10 = v1_3.h;
                v9_2 = v1_3.g;
                v10_10 = v1_3.f;
                v11_18 = ((java.util.List) v1_3.d);
                v12_1 = ((String) v1_3.c);
                v13_18 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v14_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v15_1 = v7_10;
                v26_0 = "";
                v8_2 = v6_12;
                break;
            case 11:
                v16_0 = 1;
                v4_1 = v1_3.k;
                v5_7 = v1_3.j;
                int v6_11 = v1_3.i;
                int v7_9 = v1_3.h;
                int v9_8 = v1_3.g;
                int v10_9 = v1_3.f;
                int v11_16 = ((java.util.List) v1_3.d);
                int v12_13 = ((String) v1_3.c);
                int v13_16 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                int v14_16 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v2_1 = v6_11;
                v26_0 = "";
                v15_2 = v14_16;
                v14_0 = v13_16;
                v13_0 = v12_13;
                v12_0 = v11_16;
                v11_1 = v10_9;
                v10_1 = v9_8;
                v9_0 = v7_9;
                break;
            case 12:
                v16_0 = 1;
                v4_1 = v1_3.l;
                v5_7 = v1_3.k;
                int v6_10 = v1_3.j;
                int v7_8 = v1_3.i;
                v9_0 = v1_3.h;
                v10_1 = v1_3.g;
                v11_1 = v1_3.f;
                v12_0 = ((java.util.List) v1_3.d);
                v13_0 = ((String) v1_3.c);
                v14_0 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v0_8 = v6_10;
                v2_1 = v7_8;
                v26_0 = "";
                break;
            case 13:
                v16_0 = 1;
                v4_8 = v1_3.k;
                v5_6 = v1_3.j;
                v6_4 = v1_3.i;
                v7_2 = v1_3.h;
                v9_3 = v1_3.g;
                v10_5 = v1_3.f;
                v11_10 = ((com.yunke.repository.model.ContentModel) v1_3.e);
                v12_6 = ((java.util.List) v1_3.d);
                v13_8 = ((String) v1_3.c);
                v14_11 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 14:
                v16_0 = 1;
                v4_8 = v1_3.k;
                v5_6 = v1_3.j;
                v6_4 = v1_3.i;
                v7_2 = v1_3.h;
                v9_3 = v1_3.g;
                v10_5 = v1_3.f;
                v11_10 = ((com.yunke.repository.model.ContentModel) v1_3.e);
                v12_6 = ((java.util.List) v1_3.d);
                v13_8 = ((String) v1_3.c);
                v14_11 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 15:
                v16_0 = 1;
                v4_0 = v1_3.k;
                v5_3 = v1_3.j;
                v6_4 = v1_3.i;
                v7_2 = v1_3.h;
                v9_3 = v1_3.g;
                v10_5 = v1_3.f;
                v11_10 = ((com.yunke.repository.model.ContentModel) v1_3.e);
                v12_6 = ((java.util.List) v1_3.d);
                v13_8 = ((String) v1_3.c);
                v14_11 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v15_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 16:
                v16_0 = 1;
                v4_0 = v1_3.j;
                Object v5_1 = v1_3.i;
                int v6_1 = v1_3.h;
                int v7_0 = v1_3.g;
                int v9_1 = v1_3.f;
                int v10_3 = ((java.util.List) v1_3.d);
                int v11_4 = ((String) v1_3.c);
                int v12_3 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                int v13_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                v14_5 = v13_2;
                v13_4 = v12_3;
                v12_4 = v11_4;
                v11_8 = v10_3;
                v10_5 = v9_1;
                v9_3 = v7_0;
                v7_2 = v6_1;
                v6_4 = v5_1;
                break;
            case 17:
                v16_0 = 1;
                v4_0 = v1_3.j;
                v5_3 = v1_3.m;
                v6_4 = v1_3.i;
                v7_2 = v1_3.h;
                v9_3 = v1_3.g;
                v10_5 = v1_3.f;
                v11_8 = ((java.util.List) v1_3.d);
                v12_4 = ((String) v1_3.c);
                v13_4 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v14_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 18:
                v16_0 = 1;
                v4_11 = v1_3.k;
                Object v5_14 = v1_3.j;
                int v6_30 = v1_3.i;
                int v7_22 = v1_3.h;
                int v9_18 = v1_3.g;
                v10_15 = v1_3.f;
                v11_34 = ((com.yunke.repository.model.ContentModel) v1_3.e);
                v12_6 = ((java.util.List) v1_3.d);
                int v13_38 = ((String) v1_3.c);
                v14_31 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                String v15_16 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v13_29 = v5_14;
                v5_13 = v7_22;
                v7_17 = v13_38;
                v15_13 = v6_30;
                v6_21 = v9_18;
                v9_17 = v15_16;
                v26_0 = "";
                break;
            case 19:
                v4_11 = v1_3.k;
                v13_29 = v1_3.j;
                v16_0 = 1;
                v15_13 = v1_3.i;
                v5_13 = v1_3.h;
                v6_21 = v1_3.g;
                v11_28 = v1_3.f;
                v12_6 = ((java.util.List) v1_3.d);
                v7_17 = ((String) v1_3.c);
                v14_31 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.b);
                v9_17 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_0 = "";
                break;
            case 20:
                v4_10 = v1_3.f;
                v5_11 = ((java.util.List) v1_3.c);
                v6_18 = ((String) v1_3.b);
                v7_13 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_1 = "";
                break;
            case 21:
                v4_10 = v1_3.f;
                v5_9 = ((String) v1_3.b);
                int v6_15 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_3.a);
                kotlin.ResultKt.throwOnFailure(v0_7);
                v10_11 = v6_15;
                v26_1 = "";
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v0_7);
                v26_1 = "";
                return v26_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }

    static synthetic Object V(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, com.yunke.repository.model.WechatSendMsgAllModel p1, int p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.U(p1, p2, p3, p4);
    }

    private final Object W(int p26, com.yunke.repository.model.WechatSendMsgAllModel p27, kotlin.coroutines.Continuation p28)
    {
        int v2_0;
        int v1_1;
        if (!(p28 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$h)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$h(this, p28);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$h) p28);
            int v2_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$h) p28).m;
            if ((v2_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$h) p28).m = (v2_12 - -2147483648);
                v2_0 = this;
            }
        }
        String v14_10;
        int v11_16;
        int v16;
        boolean v4_0;
        int v1_4;
        int v13_8;
        boolean v4_1;
        String v15_1;
        String v9_0;
        int v13_9;
        int v11_1;
        com.yunke.rpa.uni.UiObject v7_0;
        String v9_2;
        int v10_1;
        com.yunke.rpa.uni.UiObject v7_1;
        int v11_3;
        com.yunke.rpa.uni.UiObject v7_2;
        String v0_3;
        int v10_3;
        int v12_17;
        int v2_10;
        String v0_4;
        int v12_18;
        String v14_1;
        int v12_1;
        String v8_0;
        String v9_8;
        String v14_3;
        int v12_3;
        String v9_9;
        int v10_8;
        String v8_2;
        String v0_9;
        String v9_10;
        int v10_9;
        int v13_1;
        int v6_5;
        String v9_11;
        int v11_12;
        String v8_5;
        int v13_3;
        int v10_13;
        String v8_6;
        int v6_8;
        int v1_2;
        String v8_7;
        String v0_1 = v1_1.k;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v6_0 = "";
        switch (v1_1.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_1 = p27.getFromIndex();
                v7_2 = v1_1;
                v8_5 = v2_0;
                v0_3 = p26;
                v1_2 = p27;
                v7_2.a = v8_5;
                v7_2.b = v1_2;
                v7_2.c = 0;
                v7_2.d = 0;
                v7_2.e = 0;
                v7_2.f = 0;
                v7_2.g = v0_3;
                v7_2.h = v4_1;
                v7_2.m = 1;
                String v9_7 = v8_5.x(v0_3, v7_2);
                if (v9_7 != v3_0) {
                    v7_1 = v0_3;
                    v0_1 = v9_7;
                    v9_2 = v8_5;
                    v8_2 = v1_2;
                    v1_1 = v7_2;
                    v0_4 = ((String) v0_1);
                    if (android.text.TextUtils.isEmpty(v0_4)) {
                        if (android.text.TextUtils.isEmpty(v0_4)) {
                            v1_1.a = v9_2;
                            v1_1.b = v8_2;
                            v1_1.g = v7_1;
                            v1_1.h = v4_1;
                            v1_1.m = 3;
                            v0_1 = v9_2.C(v1_1);
                            if (v0_1 != v3_0) {
                                String v0_8 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                if (v0_8 != null) {
                                    int v10_6 = v0_8.p();
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送消息");
                                    int v11_8 = com.yunke.helper.script.Script.a.n();
                                    int v12_7 = new StringBuilder();
                                    v12_7.append("列表");
                                    v12_7.append(v10_6);
                                    v12_7.append("---");
                                    com.yunke.util.j.a(v11_8, v12_7.toString());
                                    v8_6 = v7_1;
                                    v7_0 = v10_6;
                                    v10_9 = v9_2;
                                    v9_9 = v8_2;
                                    v13_1 = v0_8;
                                    v0_9 = v4_1;
                                    v4_0 = 0;
                                    if (v4_0 >= v7_0) {
                                        v16 = v6_0;
                                    } else {
                                        int v11_10 = v13_1.o(v4_0);
                                        if (v11_10 != 0) {
                                            if (v11_10.isVisibleToUser()) {
                                                int v12_10 = com.yunke.rpa.api.By.a;
                                                String v15_3 = v12_10.q("android.widget.TextView");
                                                int v2_2 = com.yunke.helper.util.WechatUI.ID_CHOOSE_GROUP_ITEM_GROUP_NAME;
                                                v16 = v6_0;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ID_CHOOSE_GROUP_ITEM_GROUP_NAME");
                                                int v2_4 = v11_10.N(v15_3.V(v2_2));
                                                if (v2_4 == 0) {
                                                    v2_4 = v11_10.N(v12_10.q("android.widget.TextView").w0(1));
                                                }
                                                int v6_3;
                                                if (v2_4 == 0) {
                                                    v6_3 = 0;
                                                } else {
                                                    v6_3 = v2_4.getText();
                                                }
                                                int v12_12 = com.yunke.helper.script.Script.a.n();
                                                String v14_7 = new StringBuilder();
                                                v14_7.append("列表点击");
                                                v14_7.append(v4_0);
                                                v14_7.append("---");
                                                v14_7.append(v6_3);
                                                com.yunke.util.j.a(v12_12, v14_7.toString());
                                                if ((v2_4 != 0) && (!android.text.TextUtils.isEmpty(v6_3))) {
                                                    if (android.text.TextUtils.isEmpty(v6_3)) {
                                                        v11_3 = v6_3;
                                                        v14_3 = v10_9;
                                                        v12_3 = v13_1;
                                                        v13_3 = v9_9;
                                                        v9_0 = v8_6;
                                                        v8_0 = v0_9;
                                                        v10_3 = com.yunke.helper.script.Script.a.n();
                                                        String v0_39 = String.valueOf(v11_3);
                                                        v1_1.a = v14_3;
                                                        v1_1.b = v13_3;
                                                        v1_1.c = v12_3;
                                                        v1_1.d = v11_3;
                                                        v1_1.e = v10_3;
                                                        v1_1.f = 0;
                                                        v1_1.g = v9_0;
                                                        v1_1.h = v8_0;
                                                        v1_1.i = v7_0;
                                                        v1_1.j = v4_0;
                                                        v1_1.m = 5;
                                                        v0_1 = v14_3.L(v0_39, v1_1);
                                                        if (v0_1 != v3_0) {
                                                            int v6_11 = v14_3.G(String.valueOf(v11_3));
                                                            int v11_19 = new StringBuilder();
                                                            v11_19.append("列表---");
                                                            v11_19.append(v0_1);
                                                            v11_19.append("---");
                                                            v11_19.append(v6_11);
                                                            com.yunke.util.j.a(v10_3, v11_19.toString());
                                                            if (v4_0 != (v7_0 - 1)) {
                                                                v0_9 = v8_0;
                                                                v8_6 = v9_0;
                                                                v9_9 = v13_3;
                                                                v10_9 = v14_3;
                                                                v6_8 = 1;
                                                                v13_1 = v12_3;
                                                                v4_0 += v6_8;
                                                                v6_0 = v16;
                                                            } else {
                                                                if (v12_3.C0()) {
                                                                    v7_2 = v1_1;
                                                                    v4_1 = v8_0;
                                                                    v0_3 = v9_0;
                                                                    v1_2 = v13_3;
                                                                    v8_5 = v14_3;
                                                                } else {
                                                                    return v16;
                                                                }
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        int v12_15 = String.valueOf(v6_3);
                                                        v1_1.a = v10_9;
                                                        v1_1.b = v9_9;
                                                        v1_1.c = v13_1;
                                                        v1_1.d = v11_10;
                                                        v1_1.e = v2_4;
                                                        v1_1.f = v6_3;
                                                        v1_1.g = v8_6;
                                                        v1_1.h = v0_9;
                                                        v1_1.i = v7_0;
                                                        v1_1.j = v4_0;
                                                        v1_1.m = 4;
                                                        int v12_16 = v10_9.L(v12_15, v1_1);
                                                        if (v12_16 != v3_0) {
                                                            v14_1 = v9_9;
                                                            v15_1 = v10_9;
                                                            v10_1 = v6_3;
                                                            v9_0 = v8_6;
                                                            v8_0 = v0_9;
                                                            v0_1 = v12_16;
                                                            v12_1 = v11_10;
                                                            v11_1 = v2_4;
                                                            if ((!((Boolean) v0_1).booleanValue()) && (!v15_1.G(String.valueOf(v10_1)))) {
                                                                String v0_14 = String.valueOf(v10_1);
                                                                v1_1.a = v15_1;
                                                                v1_1.b = v14_1;
                                                                v1_1.c = v13_1;
                                                                v1_1.d = v12_1;
                                                                v1_1.e = v11_1;
                                                                v1_1.f = v10_1;
                                                                v1_1.g = v9_0;
                                                                v1_1.h = v8_0;
                                                                v1_1.i = v7_0;
                                                                v1_1.j = v4_0;
                                                                v1_1.m = 6;
                                                                if (v15_1.Q(v0_14, v1_1) != v3_0) {
                                                                    String v0_16 = v13_1;
                                                                    int v13_7 = v11_1;
                                                                    v1_1.a = v15_1;
                                                                    v1_1.b = v14_1;
                                                                    v1_1.c = v0_16;
                                                                    v1_1.d = v12_1;
                                                                    v1_1.e = v13_7;
                                                                    v1_1.f = v10_1;
                                                                    v1_1.g = v9_0;
                                                                    v1_1.h = v8_0;
                                                                    v1_1.i = v7_0;
                                                                    v1_1.j = v4_0;
                                                                    v1_1.m = 7;
                                                                    int v2_9 = v15_1.H(v8_0, v1_1);
                                                                    if (v2_9 != v3_0) {
                                                                        v8_7 = v0_16;
                                                                        v0_1 = v2_9;
                                                                        v2_10 = v9_0;
                                                                        v9_10 = v1_1;
                                                                        v1_4 = v8_0;
                                                                        v6_5 = v13_7;
                                                                        v13_8 = v14_1;
                                                                        v14_10 = v12_1;
                                                                        v12_17 = v10_1;
                                                                        if (((Boolean) v0_1).booleanValue()) {
                                                                            if ((!v14_10.isClickable()) || (!v14_10.isEnabled())) {
                                                                                v9_10.a = v15_1;
                                                                                v9_10.b = v13_8;
                                                                                v9_10.c = v14_10;
                                                                                v9_10.d = v12_17;
                                                                                v9_10.e = 0;
                                                                                v9_10.f = 0;
                                                                                v9_10.g = v2_10;
                                                                                v9_10.h = v1_4;
                                                                                v9_10.m = 8;
                                                                                if (com.yunke.rpa.uni.UiObject.B(v6_5, 0, 0, v9_10, 3, 0) == v3_0) {
                                                                                    return v3_0;
                                                                                }
                                                                            } else {
                                                                                v14_10.s();
                                                                            }
                                                                            v4_1 = v1_4;
                                                                            v1_1 = v9_10;
                                                                            v10_13 = v12_17;
                                                                            v12_18 = v13_8;
                                                                            v11_16 = v14_10;
                                                                            v13_9 = v15_1;
                                                                            v9_11 = v2_10;
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表点击成功---");
                                                                            v1_1.a = v13_9;
                                                                            v1_1.b = v12_18;
                                                                            v1_1.c = v11_16;
                                                                            v1_1.d = v10_13;
                                                                            v1_1.e = 0;
                                                                            v1_1.f = 0;
                                                                            v1_1.g = v9_11;
                                                                            v1_1.h = v4_1;
                                                                            v1_1.m = 9;
                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                                int v20_0 = v11_16;
                                                                                String v18_0 = String.valueOf(v10_13);
                                                                                v1_1.a = v13_9;
                                                                                v1_1.b = v12_18;
                                                                                v1_1.c = 0;
                                                                                v1_1.d = 0;
                                                                                v1_1.g = v9_11;
                                                                                v1_1.h = v4_1;
                                                                                v1_1.m = 10;
                                                                                int v22_0 = v1_1;
                                                                                com.yunke.rpa.uni.UiObject v21_0 = v9_11;
                                                                                String v19_0 = v12_18;
                                                                                String v17_0 = v13_9;
                                                                                if (v17_0.c0(v18_0, v19_0, v20_0, v21_0, v22_0) != v3_0) {
                                                                                    v11_12 = v17_0;
                                                                                    v10_8 = v19_0;
                                                                                    v9_8 = v21_0;
                                                                                    v1_1 = v22_0;
                                                                                    v1_1.a = v11_12;
                                                                                    v1_1.b = v10_8;
                                                                                    v1_1.g = v9_8;
                                                                                    v1_1.h = v4_1;
                                                                                    v1_1.m = 11;
                                                                                    if (v11_12.z(1000, v1_1) != v3_0) {
                                                                                        com.yunke.rpa.uni.UiObject v21_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_8);
                                                                                        v1_1.a = v11_12;
                                                                                        v1_1.b = v10_8;
                                                                                        v1_1.g = v9_8;
                                                                                        v1_1.h = v4_1;
                                                                                        v1_1.m = 12;
                                                                                        int v23 = v1_1;
                                                                                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(0, 9, 9, v21_1, "SOURCE_CODE_SEND_GROW_ALL_FRIENDS", v23) != v3_0) {
                                                                                            v1_1 = v23;
                                                                                            v7_2 = v1_1;
                                                                                            v0_3 = v9_8;
                                                                                            v1_2 = v10_8;
                                                                                            v8_5 = v11_12;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v4_0 != (v7_0 - 1)) {
                                                                                v0_9 = v1_4;
                                                                                v1_1 = v9_10;
                                                                                v9_9 = v13_8;
                                                                                v10_9 = v15_1;
                                                                                v6_8 = 1;
                                                                                v13_1 = v8_7;
                                                                                v8_6 = v2_10;
                                                                            } else {
                                                                                if (v8_7.C0()) {
                                                                                    v4_1 = v1_4;
                                                                                    v0_3 = v2_10;
                                                                                    v7_2 = v9_10;
                                                                                    v1_2 = v13_8;
                                                                                    v8_5 = v15_1;
                                                                                } else {
                                                                                    return v16;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v11_3 = v10_1;
                                                                v12_3 = v13_1;
                                                                v13_3 = v14_1;
                                                                v14_3 = v15_1;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (v4_0 == (v7_0 - 1)) {
                                                        if (v13_1.C0()) {
                                                            v4_1 = v0_9;
                                                            v7_2 = v1_1;
                                                            v0_3 = v8_6;
                                                            v1_2 = v9_9;
                                                            v8_5 = v10_9;
                                                        } else {
                                                            return v16;
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (v4_0 != (v7_0 - 1)) {
                                                    v16 = v6_0;
                                                } else {
                                                    if (v13_1.C0()) {
                                                    } else {
                                                        return v6_0;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v4_0 != (v7_0 - 1)) {
                                            } else {
                                                if (v13_1.C0()) {
                                                } else {
                                                    return v6_0;
                                                }
                                            }
                                        }
                                        v6_8 = 1;
                                    }
                                } else {
                                    return "没找到列表";
                                }
                            } else {
                                return v3_0;
                            }
                        } else {
                            return "没找到群组列表";
                        }
                    } else {
                        v1_1.a = v9_2;
                        v1_1.b = v8_2;
                        v1_1.g = v7_1;
                        v1_1.h = v4_1;
                        v1_1.m = 2;
                        v0_1 = v9_2.x(v7_1, v1_1);
                        if (v0_1 != v3_0) {
                            v0_4 = ((String) v0_1);
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_1 = v1_1.h;
                v7_1 = v1_1.g;
                v8_2 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v9_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_1 = v1_1.h;
                v7_1 = v1_1.g;
                v8_2 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v9_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_1 = v1_1.h;
                v7_1 = v1_1.g;
                v8_2 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v9_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_0 = v1_1.j;
                v7_0 = v1_1.i;
                v8_0 = v1_1.h;
                v9_0 = v1_1.g;
                v10_1 = ((CharSequence) v1_1.f);
                v11_1 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_1 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 5:
                v4_0 = v1_1.j;
                v7_0 = v1_1.i;
                v8_0 = v1_1.h;
                v9_0 = v1_1.g;
                v10_3 = ((String) v1_1.e);
                v11_3 = ((CharSequence) v1_1.d);
                v12_3 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_3 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v14_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 6:
                v4_0 = v1_1.j;
                v7_0 = v1_1.i;
                v8_0 = v1_1.h;
                v9_0 = v1_1.g;
                v10_1 = ((CharSequence) v1_1.f);
                v11_1 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_1 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 7:
                v4_0 = v1_1.j;
                String v9_12 = v1_1.i;
                int v10_16 = v1_1.h;
                int v11_23 = v1_1.g;
                v12_17 = ((CharSequence) v1_1.f);
                int v13_13 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v14_10 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                String v15_7 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                com.yunke.rpa.uni.UiObject v7_5 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                String v8_10 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15_1 = v8_10;
                v8_7 = v15_7;
                v16 = "";
                v2_10 = v11_23;
                v6_5 = v13_13;
                v13_8 = v7_5;
                v7_0 = v9_12;
                v9_10 = v1_1;
                v1_4 = v10_16;
                break;
            case 8:
                v4_1 = v1_1.h;
                v9_11 = v1_1.g;
                v10_13 = ((CharSequence) v1_1.d);
                v11_16 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_18 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v13_9 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 9:
                v4_1 = v1_1.h;
                v9_11 = v1_1.g;
                v10_13 = ((CharSequence) v1_1.d);
                v11_16 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_18 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v13_9 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 10:
                v4_1 = v1_1.h;
                v9_8 = v1_1.g;
                v10_8 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v11_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 11:
                v4_1 = v1_1.h;
                v9_8 = v1_1.g;
                v10_8 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v11_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            case 12:
                v4_1 = v1_1.h;
                v9_8 = v1_1.g;
                v10_8 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                v11_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = "";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v6_0 = v16;
    }

    static synthetic Object X(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, int p1, com.yunke.repository.model.WechatSendMsgAllModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.W(p1, p2, p3);
    }

    public static synthetic Object Z(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.Y(p1, p2, p3);
    }

    public static final synthetic Object a(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.w(p1, p2);
    }

    private final Object a0(String p8, com.yunke.repository.db.table.AppInstanceModel p9, com.yunke.repository.model.WechatSendMsgAllModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$j v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$j)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$j(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$j) p11);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$j) p11).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$j) p11).h = (v1_2 - -2147483648);
            }
        }
        int v10_3;
        int v2_3;
        String v9_7;
        int v8_12;
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$k v11_1 = v0_2.f;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_1);
                v0_2.a = this;
                v0_2.b = p8;
                v0_2.c = p9;
                v0_2.d = p10;
                v0_2.h = 1;
                if (this.P(v0_2) != v1_1) {
                    v2_3 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p8);
                    if (!android.text.TextUtils.isEmpty(p8)) {
                        if (p9 == null) {
                            v8_12 = 0;
                        } else {
                            v8_12 = p9.getIndex();
                        }
                        String v9_12 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$k v11_14 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$k(v8_12, 0);
                        v0_2.a = v2_3;
                        v0_2.b = p10;
                        v0_2.c = 0;
                        v0_2.d = 0;
                        v0_2.e = v8_12;
                        v0_2.h = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v9_12, v11_14, v0_2) != v1_1) {
                            v9_7 = p10;
                            v10_3 = v2_3;
                            v0_2.a = v10_3;
                            v0_2.b = v9_7;
                            v0_2.e = v8_12;
                            v0_2.h = 3;
                            v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v0_2);
                            if (v11_1 != v1_1) {
                                if (((Boolean) v11_1).booleanValue()) {
                                    v0_2.a = v10_3;
                                    v0_2.b = v9_7;
                                    v0_2.e = v8_12;
                                    v0_2.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                                        v0_2.a = v10_3;
                                        v0_2.b = v9_7;
                                        v0_2.e = v8_12;
                                        v0_2.h = 6;
                                        if (v10_3.J(1, v0_2) != v1_1) {
                                            v0_2.a = 0;
                                            v0_2.b = 0;
                                            v0_2.h = 7;
                                            v11_1 = v10_3.W(v8_12, v9_7, v0_2);
                                            if (v11_1 != v1_1) {
                                                com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$k v11_9 = ((String) v11_1);
                                                int v8_2 = com.yunke.helper.script.Script.a.n();
                                                String v9_2 = new StringBuilder();
                                                v9_2.append("失败原因---");
                                                v9_2.append(v11_9);
                                                com.yunke.util.j.a(v8_2, v9_2.toString());
                                                return v11_9;
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                    com.yunke.rpa.api.By.a.U();
                                    v0_2.a = 0;
                                    v0_2.b = 0;
                                    v0_2.h = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        return "没有需要发送的内容";
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p10 = ((com.yunke.repository.model.WechatSendMsgAllModel) v0_2.d);
                p9 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p8 = ((String) v0_2.b);
                v2_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 2:
                v8_12 = v0_2.e;
                v9_7 = ((com.yunke.repository.model.WechatSendMsgAllModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 3:
                v8_12 = v0_2.e;
                v9_7 = ((com.yunke.repository.model.WechatSendMsgAllModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 5:
                v8_12 = v0_2.e;
                v9_7 = ((com.yunke.repository.model.WechatSendMsgAllModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 6:
                v8_12 = v0_2.e;
                v9_7 = ((com.yunke.repository.model.WechatSendMsgAllModel) v0_2.b);
                v10_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_1);
                v11_9 = ((String) v11_1);
                v8_2 = com.yunke.helper.script.Script.a.n();
                v9_2 = new StringBuilder();
                v9_2.append("失败原因---");
                v9_2.append(v11_9);
                com.yunke.util.j.a(v8_2, v9_2.toString());
                return v11_9;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没有登录";
    }

    public static final synthetic Object b(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.x(p1, p2);
    }

    static synthetic Object b0(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.WechatSendMsgAllModel p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.a0(p1, p2, p3, p4);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.z(p1, p3);
    }

    private final Object c0(String p14, com.yunke.repository.model.WechatSendMsgAllModel p15, com.yunke.rpa.uni.UiObject p16, int p17, kotlin.coroutines.Continuation p18)
    {
        void v1_1;
        if (!(p18 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$l)) {
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$l(this, p18);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$l) p18);
            boolean v2_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$l) p18).h;
            if ((v2_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$l) p18).h = (v2_4 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v11_1;
        int v10_0;
        String v0_7;
        void v1_2;
        IllegalStateException v3_3;
        boolean v6_1;
        boolean v14_1;
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v7_1;
        IllegalStateException v3_0;
        long v8_2;
        IllegalStateException v3_9;
        boolean v2_1;
        boolean v14_7;
        String v0_2 = v1_1.f;
        boolean v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        IllegalStateException v3_2 = v1_1.h;
        if (v3_2 == null) {
            kotlin.ResultKt.throwOnFailure(v0_2);
            v1_1.a = this;
            v1_1.b = p14;
            v1_1.c = p15;
            v3_3 = p16;
            v1_1.d = p16;
            v10_0 = p17;
            v1_1.e = p17;
            v1_1.h = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v2_3) {
                v11_1 = this;
                v0_7 = p15;
                v1_1.a = v11_1;
                v1_1.b = p14;
                v1_1.c = v0_7;
                v1_1.d = 0;
                v1_1.e = v10_0;
                v1_1.h = 2;
                if (v11_1.w(v3_3, v1_1) != v2_3) {
                    v8_2 = p14;
                    v14_7 = v0_7;
                    v1_1.a = v11_1;
                    v1_1.b = v8_2;
                    v1_1.c = v14_7;
                    v1_1.h = 3;
                    v0_2 = v11_1.U(v14_7, v10_0, v8_2, v1_1);
                    if (v0_2 != v2_3) {
                        v3_9 = v8_2;
                        v7_1 = v11_1;
                        String v0_9 = ((String) v0_2);
                        if (!android.text.TextUtils.isEmpty(v0_9)) {
                            return v0_9;
                        } else {
                            long v8_0 = v14_7.getTime();
                            v1_1.a = v7_1;
                            v1_1.b = v3_9;
                            v1_1.c = v14_7;
                            v1_1.d = v0_9;
                            v1_1.h = 4;
                            if (v7_1.z(v8_0, v1_1) != v2_3) {
                                v6_1 = v3_9;
                                v3_0 = v14_7;
                                v14_1 = v0_9;
                                v1_1.a = v7_1;
                                v1_1.b = v3_0;
                                v1_1.c = v14_1;
                                v1_1.d = 0;
                                v1_1.h = 5;
                                if (v7_1.R(v6_1, v1_1) != v2_3) {
                                    v2_1 = v3_0;
                                    v1_2 = v7_1;
                                } else {
                                    return v2_3;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v3_2 == 1) {
                boolean v14_6 = v1_1.e;
                v3_3 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v9_3 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.c);
                int v10_2 = ((String) v1_1.b);
                v11_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v10_0 = v14_6;
                p14 = v10_2;
                v0_7 = v9_3;
            } else {
                if (v3_2 == 2) {
                    boolean v14_8 = v1_1.e;
                    IllegalStateException v3_8 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.c);
                    v8_2 = ((String) v1_1.b);
                    com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v9_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_2);
                    v10_0 = v14_8;
                    v14_7 = v3_8;
                    v11_1 = v9_5;
                } else {
                    if (v3_2 == 3) {
                        v14_7 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.c);
                        v3_9 = ((String) v1_1.b);
                        v7_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_2);
                    } else {
                        if (v3_2 == 4) {
                            v14_1 = ((String) v1_1.d);
                            v3_0 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.c);
                            v6_1 = ((String) v1_1.b);
                            v7_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_2);
                        } else {
                            if (v3_2 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v14_1 = ((String) v1_1.c);
                                v2_1 = ((com.yunke.repository.model.WechatSendMsgAllModel) v1_1.b);
                                v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v1_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_2);
                            }
                        }
                    }
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(v2_1.getTaskKey())) {
            v1_2.S(v2_1.getTaskKey());
        }
        return v14_1;
    }

    public static final synthetic Object d(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, com.yunke.repository.model.WechatSendMsgAllModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B(p1, p2);
    }

    static synthetic Object d0(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p6, String p7, com.yunke.repository.model.WechatSendMsgAllModel p8, com.yunke.rpa.uni.UiObject p9, int p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.c0(p7, p8, p9, p10, p11);
    }

    public static final synthetic Object e(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.C(p1);
    }

    public static final synthetic Object f(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.D(p1);
    }

    public static final synthetic Object g(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.H(p1, p2);
    }

    public static final synthetic Object h(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.J(p1, p2);
    }

    public static final synthetic Object i(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.L(p1, p2);
    }

    public static final synthetic Object j(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, com.yunke.repository.model.WechatSendMsgAllModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.M(p1, p2);
    }

    public static final synthetic Object k(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.N(p1);
    }

    public static final synthetic Object l(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P(p1);
    }

    public static final synthetic Object m(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.Q(p1, p2);
    }

    public static final synthetic Object n(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.R(p1, p2);
    }

    public static final synthetic Object o(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.T(p1);
    }

    public static final synthetic Object p(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, com.yunke.repository.model.WechatSendMsgAllModel p1, int p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.U(p1, p2, p3, p4);
    }

    public static final synthetic Object q(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, int p1, com.yunke.repository.model.WechatSendMsgAllModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.W(p1, p2, p3);
    }

    public static final synthetic Object r(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.WechatSendMsgAllModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.a0(p1, p2, p3, p4);
    }

    public static final synthetic Object s(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, String p1, com.yunke.repository.model.WechatSendMsgAllModel p2, com.yunke.rpa.uni.UiObject p3, int p4, kotlin.coroutines.Continuation p5)
    {
        return p0.c0(p1, p2, p3, p4, p5);
    }

    private final boolean t(java.util.List p8, java.util.List p9, int p10)
    {
        if ((!p8.isEmpty()) && (!p9.isEmpty())) {
            if (p10 != 1) {
                if (!p8.isEmpty()) {
                    java.util.Iterator v8_1 = p8.iterator();
                    while (v8_1.hasNext()) {
                        String v10_4 = ((String) v8_1.next());
                        if (!p9.isEmpty()) {
                            java.util.Iterator v2_1 = p9.iterator();
                            while (v2_1.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v10_4, ((String) v2_1.next()))) {
                                    return 1;
                                }
                            }
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                if (!p8.isEmpty()) {
                    java.util.Iterator v8_2 = p8.iterator();
                    while (v8_2.hasNext()) {
                        String v10_8 = ((String) v8_2.next());
                        if (!p9.isEmpty()) {
                            java.util.Iterator v2_3 = p9.iterator();
                            while (v2_3.hasNext()) {
                                boolean v3_6 = ((String) v2_3.next());
                                if ((kotlin.text.StringsKt.contains$default(v10_8, v3_6, 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v3_6, v10_8, 0, 2, 0))) {
                                    return 1;
                                }
                            }
                        }
                    }
                    return 0;
                } else {
                    return 0;
                }
            }
        }
        return 0;
    }

    static synthetic boolean u(com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg p0, java.util.List p1, java.util.List p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.t(p1, p2, p3);
    }

    private final void v(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            StringBuilder v1_9 = com.yunke.common.utils.b0.h("key_all_new_grow_send_massage_cache", "");
            if (!android.text.TextUtils.isEmpty(v1_9)) {
                new java.util.HashMap();
                StringBuilder v1_0 = new com.google.gson.Gson().fromJson(v1_9, new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$clearSendPersonCache$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "Gson().fromJson(string, …g?, String?>?>() {}.type)");
                StringBuilder v1_2 = ((java.util.Map) v1_0);
                if (!v1_2.containsKey(p5)) {
                    String v0_2 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_4 = new StringBuilder();
                    v1_4.append("clearSendPersonCache: taskKey=");
                    v1_4.append(p5);
                    v1_4.append("不存在于缓存中");
                    com.yunke.util.j.a(v0_2, v1_4.toString());
                    return;
                } else {
                    v1_2.remove(p5);
                    com.yunke.common.utils.b0.s("key_all_new_grow_send_massage_cache", new com.google.gson.Gson().toJson(v1_2));
                    String v0_4 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_8 = new StringBuilder();
                    v1_8.append("clearSendPersonCache: 已清理taskKey=");
                    v1_8.append(p5);
                    v1_8.append("的缓存数据");
                    com.yunke.util.j.a(v0_4, v1_8.toString());
                    return;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clearSendPersonCache: 缓存为空，无需清理");
                return;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clearSendPersonCache: taskKey为空，跳过清理");
            return;
        }
    }

    private final Object w(com.yunke.rpa.uni.UiObject p18, kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$a)) {
            v2_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$a(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$a) p19);
            kotlin.Unit v3_15 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$a) p19).e;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$a) p19).e = (v3_15 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$a v6 = v2_1;
        long v4_7;
        kotlin.Unit v3_5;
        kotlin.Unit v3_11;
        Object v1_8 = v6.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_8);
                kotlin.Unit v3_16 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                v6.a = this;
                v6.b = p18;
                v6.e = 1;
                kotlin.Unit v3_17 = com.yunke.rpa.uni.BySelector.m0(v3_16, 0, v6, 1, 0);
                if (v3_17 != v2_2) {
                    v3_11 = p18;
                    v1_8 = v3_17;
                    v4_7 = this;
                    if (((com.yunke.rpa.uni.UiObject) v1_8) != null) {
                        Object v1_7 = v3_11;
                        kotlin.Unit v3_3 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                        v6.a = v4_7;
                        v6.b = v1_7;
                        v6.e = 5;
                        kotlin.Unit v3_4 = com.yunke.rpa.uni.BySelector.m0(v3_3, 0, v6, 1, 0);
                        if (v3_4 != v2_2) {
                            v3_5 = v1_7;
                            v1_8 = v3_4;
                            if (((com.yunke.rpa.uni.UiObject) v1_8) != null) {
                            } else {
                                v6.a = v3_5;
                                v6.b = 0;
                                v6.e = 6;
                                if (com.yunke.rpa.uni.UiObject.B(v3_5, 0, 0, v6, 3, 0) != v2_2) {
                                    Object v1_12 = v3_5.l();
                                    long v4_3 = v1_12.left;
                                    long v4_4 = (v4_3 + ((v1_12.right - v4_3) / 3));
                                    int v5_4 = v1_12.top;
                                    int v5_5 = (v5_4 + ((v1_12.bottom - v5_4) / 3));
                                    v6.a = 0;
                                    v6.e = 7;
                                    if (com.yunke.rpa.api.By.a.P(v4_4, v5_5, v6) != v2_2) {
                                        v6.e = 8;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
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
                        v6.a = v4_7;
                        v6.b = v3_11;
                        v6.e = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6, 3, 0) != v2_2) {
                            Object v1_28 = v3_11.l();
                            int v7_4 = v1_28.left;
                            int v7_5 = (v7_4 + ((v1_28.right - v7_4) / 2));
                            int v8_8 = v1_28.top;
                            int v8_0 = (v8_8 + ((v1_28.bottom - v8_8) / 2));
                            v6.a = v4_7;
                            v6.b = v3_11;
                            v6.e = 3;
                            if (com.yunke.rpa.api.By.a.P(v7_5, v8_0, v6) != v2_2) {
                                v6.a = v4_7;
                                v6.b = v3_11;
                                v6.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                } else {
                                    return v2_2;
                                }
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
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 2:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 3:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 4:
                v3_11 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 5:
                v3_5 = ((com.yunke.rpa.uni.UiObject) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 6:
                v3_5 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object x(int p44, kotlin.coroutines.Continuation p45)
    {
        StringBuilder v1_1;
        if (!(p45 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$b)) {
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$b(this, p45);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$b) p45);
            com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg v2_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$b) p45).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$b) p45).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$b v6 = v1_1;
        String v0_14;
        String v0_29;
        int v10;
        String v0_11 = v6.a;
        StringBuilder v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v12 = 0;
        switch (v6.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_11);
                v6.c = 1;
                v10 = 1000;
                v0_11 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, p44, 0, v6, 2, 0);
                if (v0_11 != v1_4) {
                    if (((Boolean) v0_11).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                        String v3_34 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.n0(1));
                        if (v3_34 == null) {
                            String v0_72 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                            v6.c = 3;
                            v0_11 = v0_72.l0(v10, v6);
                            if (v0_11 != v1_4) {
                                String v3_39 = ((com.yunke.rpa.uni.UiObject) v0_11);
                                if (v3_39 == null) {
                                    String v0_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "通讯录", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097114, 0);
                                    if (android.text.TextUtils.isEmpty(v0_1)) {
                                        v6.c = 6;
                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(v10, v6) != v1_4) {
                                            String v0_13 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多功能").w0(1);
                                            v6.c = 7;
                                            v0_11 = v0_13.l0(2000, v6);
                                            if (v0_11 != v1_4) {
                                                String v3_8 = ((com.yunke.rpa.uni.UiObject) v0_11);
                                                if (v3_8 == null) {
                                                    v0_14 = 0;
                                                    if (v0_14 != null) {
                                                        v6.c = 9;
                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1500, v6) != v1_4) {
                                                            String v0_28 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发起群聊").w0(1);
                                                            v6.c = 10;
                                                            v0_11 = v0_28.l0(2000, v6);
                                                            if (v0_11 != v1_4) {
                                                                String v3_17 = ((com.yunke.rpa.uni.UiObject) v0_11);
                                                                if (v3_17 == null) {
                                                                    v0_29 = 0;
                                                                    if (v0_29 != null) {
                                                                        v6.c = 12;
                                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1500, v6) != v1_4) {
                                                                            String v0_43 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("选择一个已有的群").w0(1);
                                                                            v6.c = 13;
                                                                            v0_11 = v0_43.l0(2000, v6);
                                                                            if (v0_11 != v1_4) {
                                                                                String v3_25 = ((com.yunke.rpa.uni.UiObject) v0_11);
                                                                                if (v3_25 == null) {
                                                                                    if (v12 != null) {
                                                                                        v6.c = 15;
                                                                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1500, v6) != v1_4) {
                                                                                            return "";
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        return "没找到选择一个已有的群按钮";
                                                                                    }
                                                                                } else {
                                                                                    if ((!v3_25.isClickable()) || (!v3_25.isEnabled())) {
                                                                                        v6.c = 14;
                                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_25, 0, 0, v6, 3, 0) != v1_4) {
                                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击选择一个已有的群按钮2");
                                                                                            v12 = kotlin.Unit.INSTANCE;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        v3_25.s();
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击选择一个已有的群按钮1");
                                                                                    }
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        return "没找到发起群聊按钮";
                                                                    }
                                                                } else {
                                                                    if ((!v3_17.isClickable()) || (!v3_17.isEnabled())) {
                                                                        v6.c = 11;
                                                                        if (com.yunke.rpa.uni.UiObject.B(v3_17, 0, 0, v6, 3, 0) != v1_4) {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击发起群聊按钮2");
                                                                            v0_29 = kotlin.Unit.INSTANCE;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                        v3_17.s();
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击发起群聊按钮1");
                                                                    }
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return "没找到更多功能按钮";
                                                    }
                                                } else {
                                                    if ((!v3_8.isClickable()) || (!v3_8.isEnabled())) {
                                                        v6.c = 8;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 3, 0) != v1_4) {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击更多功能按钮2");
                                                            v0_14 = kotlin.Unit.INSTANCE;
                                                        } else {
                                                        }
                                                    } else {
                                                        v3_8.s();
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "点击更多功能按钮1");
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        StringBuilder v1_3 = new StringBuilder();
                                        v1_3.append("没找到通讯录");
                                        v1_3.append(v0_1);
                                        return v1_3.toString();
                                    }
                                } else {
                                    v6.c = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_39, 0, 0, v6, 3, 0) != v1_4) {
                                        v6.c = 5;
                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(v10, v6) != v1_4) {
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            v6.c = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v3_34, 0, 0, v6, 3, 0) != v1_4) {
                            } else {
                            }
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return "没有找到主页面";
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_11);
                v10 = 1000;
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_11);
                v10 = 1000;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_11);
                v10 = 1000;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_11);
                v10 = 1000;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_11);
                v10 = 1000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_11);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_4;
    }

    private final java.util.ArrayList y(com.yunke.repository.model.WechatSendMsgAllModel p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!p9.getSendModel().isEmpty()) {
            String v9_1 = p9.getSendModel().iterator();
            while (v9_1.hasNext()) {
                String v1_13 = ((com.yunke.repository.model.ContentModel) v9_1.next());
                if ((!kotlin.text.StringsKt.startsWith$default(v1_13.getContent(), "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v1_13.getContent(), "https://", 0, 2, 0))) {
                    String v2_17 = com.yunke.helper.script.Script.a.n();
                    String v1_15 = v1_13.getContent();
                    String v3_6 = new StringBuilder();
                    v3_6.append("跳过本地资源: ");
                    v3_6.append(v1_15);
                    com.yunke.util.j.a(v2_17, v3_6.toString());
                } else {
                    String v2_18 = v1_13.getType();
                    String v5_1 = "file";
                    switch (v2_18.hashCode()) {
                        case 50:
                            if (v2_18.equals("2")) {
                                v5_1 = "image";
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getType(), "4")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getType(), "5"))) {
                                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), v5_1, "", "money_material"));
                                    String v2_3 = com.yunke.helper.script.Script.a.n();
                                    String v1_0 = v1_13.getContent();
                                    String v4_1 = new StringBuilder();
                                    v4_1.append("添加媒体下载: URL=");
                                    v4_1.append(v1_0);
                                    v4_1.append(", 类型=");
                                    v4_1.append(v5_1);
                                    com.yunke.util.j.a(v2_3, v4_1.toString());
                                } else {
                                    String v2_6;
                                    if (!android.text.TextUtils.isEmpty(v1_13.getDesc())) {
                                        v2_6 = v1_13.getDesc();
                                    } else {
                                        v2_6 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v1_13.getContent());
                                    }
                                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), v5_1, v2_6, "money_material"));
                                    String v4_3 = com.yunke.helper.script.Script.a.n();
                                    String v1_3 = v1_13.getContent();
                                    StringBuilder v6_6 = new StringBuilder();
                                    v6_6.append("添加文件下载: URL=");
                                    v6_6.append(v1_3);
                                    v6_6.append(", 类型=");
                                    v6_6.append(v5_1);
                                    v6_6.append(", 文件名=");
                                    v6_6.append(v2_6);
                                    com.yunke.util.j.a(v4_3, v6_6.toString());
                                }
                            } else {
                            }
                            break;
                        case 51:
                            if (v2_18.equals("3")) {
                                v5_1 = "video";
                            } else {
                            }
                            break;
                        case 52:
                            if (v2_18.equals("4")) {
                            } else {
                            }
                            break;
                        case 53:
                            if (v2_18.equals("5")) {
                            } else {
                            }
                            break;
                        case 54:
                            if (v2_18.equals("6")) {
                                v5_1 = "voice";
                            } else {
                            }
                            break;
                        default:
                    }
                    String v2_9 = com.yunke.helper.script.Script.a.n();
                    String v1_6 = v1_13.getType();
                    String v3_1 = new StringBuilder();
                    v3_1.append("跳过不支持的类型: ");
                    v3_1.append(v1_6);
                    com.yunke.util.j.a(v2_9, v3_1.toString());
                }
            }
            String v9_3 = com.yunke.helper.script.Script.a.n();
            String v1_9 = v0_1.size();
            String v2_11 = new StringBuilder();
            v2_11.append("创建下载模型完成，总数: ");
            v2_11.append(v1_9);
            com.yunke.util.j.a(v9_3, v2_11.toString());
            return v0_1;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "内容列表为空，返回空的下载列表");
            return v0_1;
        }
    }

    private final Object z(long p3, kotlin.coroutines.Continuation p5)
    {
        if (p3 != 0) {
            kotlin.Unit v3_2 = kotlinx.coroutines.DelayKt.delay(p3, p5);
            if (v3_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v3_2;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object Y(String p13, com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$i)) {
            v0_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$i(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$i) p15);
            String v1_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$i) p15).g;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$i) p15).g = (v1_7 - -2147483648);
            }
        }
        Integer v5_4;
        String v1_1;
        String v1_10;
        String v13_2;
        String v13_7;
        com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg$i v7 = v0_3;
        String v15_3 = v7.e;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_3 = v7.g;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(v15_3);
            com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c.clear();
            com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.b.clear();
            if (!android.text.TextUtils.isEmpty(p13)) {
                String v15_11 = ((com.yunke.repository.model.WechatSendMsgAllModel) new com.google.gson.Gson().fromJson(p13, com.yunke.repository.model.WechatSendMsgAllModel));
                if (v15_11 != null) {
                    String v1_6 = v15_11.getSendModel();
                    if ((v1_6 != null) && (!v1_6.isEmpty())) {
                        v7.a = this;
                        v7.b = p13;
                        v7.c = p14;
                        v7.d = v15_11;
                        v7.g = 1;
                        if (this.B(v15_11, v7) != v0_1) {
                            v5_4 = this;
                            v1_10 = p13;
                            v13_2 = v15_11;
                            if (!android.text.TextUtils.isEmpty(v13_2.getTaskKey())) {
                                String v15_15 = v5_4.F(v13_2.getTaskKey());
                                if (!v15_15.isEmpty()) {
                                    com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg.c.addAll(v15_15);
                                    String v8_4 = com.yunke.helper.script.Script.a.n();
                                    String v9_0 = v13_2.getTaskKey();
                                    String v15_16 = v15_15.size();
                                    StringBuilder v10_1 = new StringBuilder();
                                    v10_1.append("从缓存中加载已发送人员，taskKey=");
                                    v10_1.append(v9_0);
                                    v10_1.append("，人数=");
                                    v10_1.append(v15_16);
                                    com.yunke.util.j.a(v8_4, v10_1.toString());
                                }
                            }
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_2, "model");
                            v7.a = v5_4;
                            v7.b = p14;
                            v7.c = v13_2;
                            v7.d = 0;
                            v7.g = 2;
                            v15_3 = v5_4.a0(v1_10, p14, v13_2, v7);
                            if (v15_3 != v0_1) {
                                v1_1 = v5_4;
                                String v15_4 = ((String) v15_3);
                                if ((android.text.TextUtils.isEmpty(v15_4)) && (!android.text.TextUtils.isEmpty(v13_2.getTaskKey()))) {
                                    v1_1 = v1_1.v(v13_2.getTaskKey());
                                    int v4_5 = com.yunke.helper.script.Script.a.n();
                                    String v13_3 = v13_2.getTaskKey();
                                    Integer v5_1 = new StringBuilder();
                                    v5_1.append("任务执行成功，已清理taskKey=");
                                    v5_1.append(v13_3);
                                    v5_1.append("的缓存数据");
                                    com.yunke.util.j.a(v4_5, v5_1.toString());
                                }
                                v7.a = p14;
                                v7.b = v15_4;
                                v7.c = 0;
                                v7.g = 3;
                                if (v1_1.z(1500, v7) != v0_1) {
                                    v13_7 = v15_4;
                                    Object v14_3;
                                    if (p14 == null) {
                                        v14_3 = 0;
                                    } else {
                                        v14_3 = p14.getIndex();
                                    }
                                    Integer v5_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v14_3);
                                    v7.a = v13_7;
                                    v7.b = 0;
                                    v7.g = 4;
                                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(1, 9, 9, v5_2, "SOURCE_CODE_SEND_GROW_ALL_FRIENDS", v7) != v0_1) {
                                        return v13_7;
                                    }
                                }
                            }
                        }
                    } else {
                        return "发送内容为空";
                    }
                } else {
                    return "没有配置内容1";
                }
            } else {
                return "没有配置内容";
            }
        } else {
            if (v1_3 == 1) {
                v13_2 = ((com.yunke.repository.model.WechatSendMsgAllModel) v7.d);
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v7.c);
                v1_10 = ((String) v7.b);
                v5_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v7.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
            } else {
                if (v1_3 == 2) {
                    v13_2 = ((com.yunke.repository.model.WechatSendMsgAllModel) v7.c);
                    p14 = ((com.yunke.repository.db.table.AppInstanceModel) v7.b);
                    v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowAllMsg) v7.a);
                    kotlin.ResultKt.throwOnFailure(v15_3);
                } else {
                    if (v1_3 == 3) {
                        v13_7 = ((String) v7.b);
                        p14 = ((com.yunke.repository.db.table.AppInstanceModel) v7.a);
                        kotlin.ResultKt.throwOnFailure(v15_3);
                    } else {
                        if (v1_3 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            String v13_12 = ((String) v7.a);
                            kotlin.ResultKt.throwOnFailure(v15_3);
                            return v13_12;
                        }
                    }
                }
            }
        }
        return v0_1;
    }
}
