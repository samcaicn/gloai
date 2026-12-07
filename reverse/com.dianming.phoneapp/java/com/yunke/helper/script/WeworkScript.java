package com.yunke.helper.script;
public final class WeworkScript {
    public static final com.yunke.helper.script.WeworkScript a;
    public static final int b;

    static WeworkScript()
    {
        com.yunke.helper.script.WeworkScript.a = new com.yunke.helper.script.WeworkScript();
        return;
    }

    private WeworkScript()
    {
        return;
    }

    private final com.yunke.repository.model.WeworkScriptModel a(String p51, int p52, java.util.List p53)
    {
        String v4_0 = p51;
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入标签列表");
        String v3_0 = 0;
        if (this.d(p51)) {
            com.yunke.rpa.uni.UiObject v2_4 = 1;
            int v6_0 = 1;
            com.yunke.rpa.uni.UiObject v5_0 = 0;
            String v7_0 = 0;
            while(true) {
                int v9_0 = "androidx.recyclerview.widget.RecyclerView";
                int v8_3 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView"), 0, v2_4, v3_0);
                if (v8_3 != 0) {
                    v8_3.refresh();
                }
                StringBuilder v14_1;
                int v12_3 = com.yunke.helper.script.Script.a.n();
                if (v8_3 == 0) {
                    v14_1 = 0;
                } else {
                    v14_1 = v2_4;
                }
                StringBuilder v15_10;
                int v16_0;
                if (v8_3 == 0) {
                    v15_10 = v3_0;
                    v16_0 = v15_10;
                } else {
                    StringBuilder v15_9 = v8_3.q();
                    if (v15_9 == null) {
                    } else {
                        v15_10 = Integer.valueOf(v15_9.size());
                        v16_0 = v3_0;
                    }
                }
                String v3_9 = new StringBuilder();
                v3_9.append("sendMsgWework labelRvNode!=null ");
                v3_9.append(v14_1);
                v3_9.append(" size=");
                v3_9.append(v15_10);
                int v10_16 = " ";
                v3_9.append(" ");
                com.yunke.util.j.a(v12_3, v3_9.toString());
                if (v8_3 != 0) {
                    String v3_11 = v8_3.q();
                    String v11_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_11, 10));
                    StringBuilder v14_11 = v3_11.iterator();
                    while (v14_11.hasNext()) {
                        StringBuilder v15_3;
                        StringBuilder v15_2 = ((com.yunke.rpa.uni.UiObject) v14_11.next());
                        if (v15_2 == null) {
                            v15_3 = v16_0;
                        } else {
                            v15_3 = v15_2.Q0();
                        }
                        v11_6.add(v15_3);
                    }
                    StringBuilder v14_12 = new String[0];
                    String v11_14 = kotlin.collections.ArraysKt.joinToString$default(v11_6.toArray(v14_12), 0, 0, 0, 0, 0, 0, 63, 0);
                    StringBuilder v14_13 = v3_11.size();
                    com.yunke.rpa.uni.UiObject v2_2 = 0;
                    StringBuilder v15_0 = -1;
                    while(true) {
                        int v13_17 = "个人标签";
                        if (v2_2 >= v14_13) {
                            break;
                        }
                        int v23_4;
                        com.yunke.rpa.uni.UiObject v2_50;
                        int v22_3 = ((com.yunke.rpa.uni.UiObject) v3_11.get(v2_2));
                        int v12_11 = com.yunke.helper.script.Script.a.n();
                        if (v22_3 == 0) {
                            v23_4 = v2_2;
                            v2_50 = v16_0;
                        } else {
                            v23_4 = v2_2;
                            v2_50 = v22_3.Q0();
                        }
                        com.yunke.rpa.uni.UiObject v5_19;
                        int v25_3;
                        if (v22_3 == 0) {
                            v25_3 = v5_0;
                            v5_19 = v16_0;
                        } else {
                            v25_3 = v5_0;
                            v5_19 = Boolean.valueOf(v22_3.y());
                        }
                        String v26_10 = v6_0;
                        int v6_28 = new StringBuilder();
                        int v27_3 = v7_0;
                        v6_28.append("sendMsgWework labeNode find 个人标签 title=");
                        v6_28.append(v2_50);
                        v6_28.append(" clickable=");
                        v6_28.append(v5_19);
                        com.yunke.util.j.a(v12_11, v6_28.toString());
                        if ((v22_3 != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v22_3.Q0(), "个人标签"))) {
                            v15_0 = v23_4;
                        }
                        v2_2 = (v23_4 + 1);
                        v5_0 = v25_3;
                        v6_0 = v26_10;
                        v7_0 = v27_3;
                    }
                    int v25_1 = v5_0;
                    String v26_7 = v6_0;
                    int v27_1 = v7_0;
                    com.yunke.rpa.uni.UiObject v2_48 = com.yunke.helper.script.Script.a;
                    com.yunke.rpa.uni.UiObject v5_18 = v2_48.n();
                    int v6_26 = new StringBuilder();
                    v6_26.append("sendMsgWework labeNode labels ");
                    v6_26.append(v11_14);
                    v6_26.append(" personalLabelIndex=");
                    v6_26.append(v15_0);
                    com.yunke.util.j.a(v5_18, v6_26.toString());
                    com.yunke.rpa.uni.UiObject v2_3 = v2_48.n();
                    com.yunke.rpa.uni.UiObject v5_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p53, 10));
                    int v6_4 = p53.iterator();
                    while (v6_4.hasNext()) {
                        String v7_41 = ((com.yunke.repository.model.WeworkScriptModel) v6_4.next());
                        String v11_15 = v7_41.getCurrentLabelType();
                        String v7_42 = v7_41.getCurrentLabel();
                        int v12_10 = new StringBuilder();
                        v12_10.append(v11_15);
                        v12_10.append(":");
                        v12_10.append(v7_42);
                        v5_2.add(v12_10.toString());
                    }
                    int v6_5 = new String[0];
                    com.yunke.rpa.uni.UiObject v5_3 = kotlin.collections.ArraysKt.joinToString$default(v5_2.toArray(v6_5), ",", 0, 0, 0, 0, 0, 62, 0);
                    int v6_7 = new StringBuilder();
                    v6_7.append("sendMsgWework labeNode labels2 ");
                    v6_7.append(v5_3);
                    com.yunke.util.j.a(v2_3, v6_7.toString());
                    com.yunke.rpa.uni.UiObject v2_5 = v3_11.size();
                    com.yunke.rpa.uni.UiObject v5_5 = 0;
                    String v11_1 = 0;
                    int v6_8 = v26_7;
                    while (v5_5 < v2_5) {
                        StringBuilder v14_0;
                        String v11_3 = ((com.yunke.rpa.uni.UiObject) v3_11.get(v5_5));
                        if (v11_3 == null) {
                            v14_0 = v16_0;
                        } else {
                            v14_0 = v11_3.Q0();
                        }
                        int v12_0;
                        String v21_0 = com.yunke.helper.script.Script.a;
                        String v7_3 = v21_0.n();
                        if (v11_3 == null) {
                            v12_0 = v16_0;
                        } else {
                            v12_0 = v11_3.Q0();
                        }
                        int v24_0;
                        com.yunke.rpa.uni.UiObject v2_6;
                        if (v25_1 == 0) {
                            v24_0 = v2_5;
                            v2_6 = v16_0;
                        } else {
                            v24_0 = v2_5;
                            v2_6 = v25_1.Q0();
                        }
                        String v35_1;
                        StringBuilder v33_1;
                        String v34_1;
                        String v32_1;
                        String v31_1;
                        String v26_2 = v6_8;
                        int v6_10 = new StringBuilder();
                        int v28_1 = v8_3;
                        v6_10.append("sendMsgWework label=");
                        v6_10.append(v4_0);
                        com.yunke.rpa.api.By v29_1 = v11_3;
                        v6_10.append(" searchType=");
                        v6_10.append(p52);
                        int v30_1 = v9_0;
                        v6_10.append(" itemLabelNode=");
                        v6_10.append(v12_0);
                        v6_10.append(" sendLabelNode=");
                        v6_10.append(v2_6);
                        v6_10.append(" labelPosition=");
                        v6_10.append(v5_5);
                        com.yunke.util.j.a(v7_3, v6_10.toString());
                        if (v14_0 == null) {
                            if (v15_0 <= -1) {
                                v6_8 = v26_2;
                            } else {
                                if (v5_5 < v15_0) {
                                    v6_8 = 1;
                                } else {
                                    v6_8 = 2;
                                }
                            }
                            com.yunke.rpa.uni.UiObject v2_16;
                            String v7_4 = v21_0.n();
                            if (v29_1 == null) {
                                v2_16 = v16_0;
                            } else {
                                v2_16 = v29_1.Q0();
                            }
                            int v13_0;
                            if (v25_1 == 0) {
                                v31_1 = v13_17;
                                v13_0 = v16_0;
                            } else {
                                v31_1 = v13_17;
                                v13_0 = v25_1.Q0();
                            }
                            v32_1 = v15_0;
                            StringBuilder v15_5 = new StringBuilder();
                            v15_5.append("sendMsgWework label=");
                            v15_5.append(v4_0);
                            v15_5.append(" searchType=");
                            v15_5.append(p52);
                            v15_5.append(" itemLabelNode=");
                            v15_5.append(v2_16);
                            v15_5.append(" sendLabelNode=");
                            v15_5.append(v13_0);
                            v15_5.append(" labelType=");
                            v15_5.append(v6_8);
                            com.yunke.util.j.a(v7_4, v15_5.toString());
                            if (p52 == 1) {
                                v33_1 = v10_16;
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_0, v4_0)) {
                                    com.yunke.rpa.uni.UiObject v5_6;
                                    v34_1 = v3_11;
                                    v35_1 = v5_5;
                                    String v3_1 = v21_0.n();
                                    if (v29_1 == null) {
                                        v5_6 = v16_0;
                                    } else {
                                        v5_6 = v29_1.Q0();
                                    }
                                    String v7_7;
                                    if (v25_1 == 0) {
                                        v7_7 = v16_0;
                                    } else {
                                        v7_7 = v25_1.Q0();
                                    }
                                    int v10_2 = new StringBuilder();
                                    v10_2.append("sendMsgWework label=");
                                    v10_2.append(v4_0);
                                    v10_2.append(" searchType=");
                                    v10_2.append(p52);
                                    v10_2.append(" itemLabelNode=");
                                    v10_2.append(v5_6);
                                    v10_2.append(" sendLabelNode=");
                                    v10_2.append(v7_7);
                                    v10_2.append(" labelType=");
                                    v10_2.append(v6_8);
                                    v10_2.append(" 1_55");
                                    com.yunke.util.j.a(v3_1, v10_2.toString());
                                } else {
                                    String v7_9 = p53.listIterator(p53.size());
                                    while (v7_9.hasPrevious()) {
                                        int v10_4 = v7_9.previous();
                                        int v13_4 = ((com.yunke.repository.model.WeworkScriptModel) v10_4);
                                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v13_4.getCurrentLabel(), v14_0)) && (v13_4.getCurrentLabelType() == v6_8)) {
                                        }
                                        StringBuilder v15_8;
                                        int v10_5 = ((com.yunke.repository.model.WeworkScriptModel) v10_4);
                                        String v7_10 = com.yunke.helper.script.Script.a;
                                        int v13_6 = v7_10.n();
                                        StringBuilder v14_2 = v29_1.Q0();
                                        if (v25_1 == 0) {
                                            v15_8 = v16_0;
                                        } else {
                                            v15_8 = v25_1.Q0();
                                        }
                                        v34_1 = v3_11;
                                        String v3_2 = com.blankj.utilcode.util.k0.v(v10_5);
                                        v35_1 = v5_5;
                                        com.yunke.rpa.uni.UiObject v5_8 = new StringBuilder();
                                        v5_8.append("sendMsgWework label=");
                                        v5_8.append(v4_0);
                                        v5_8.append(" searchType=");
                                        v5_8.append(p52);
                                        v5_8.append(" itemLabelNode=");
                                        v5_8.append(v14_2);
                                        v5_8.append(" sendLabelNode=");
                                        v5_8.append(v15_8);
                                        v5_8.append(" labelType=");
                                        v5_8.append(v6_8);
                                        v5_8.append(" 1_11 findItem=");
                                        v5_8.append(v3_2);
                                        com.yunke.util.j.a(v13_6, v5_8.toString());
                                        if (v10_5 != 0) {
                                            if (v10_5.getCurrentLabelState() <= 0) {
                                                String v7_11;
                                                String v3_5 = v7_10.n();
                                                com.yunke.rpa.uni.UiObject v5_9 = v29_1.Q0();
                                                if (v25_1 == 0) {
                                                    v7_11 = v16_0;
                                                } else {
                                                    v7_11 = v25_1.Q0();
                                                }
                                                int v10_7 = new StringBuilder();
                                                v10_7.append("sendMsgWework label=");
                                                v10_7.append(v4_0);
                                                v10_7.append(" searchType=");
                                                v10_7.append(p52);
                                                v10_7.append(" itemLabelNode=");
                                                v10_7.append(v5_9);
                                                v10_7.append(" sendLabelNode=");
                                                v10_7.append(v7_11);
                                                v10_7.append(" labelType=");
                                                v10_7.append(v6_8);
                                                v10_7.append(" 1_44");
                                                com.yunke.util.j.a(v3_5, v10_7.toString());
                                            } else {
                                                String v7_12;
                                                String v3_6 = v7_10.n();
                                                com.yunke.rpa.uni.UiObject v5_10 = v29_1.Q0();
                                                if (v25_1 == 0) {
                                                    v7_12 = v16_0;
                                                } else {
                                                    v7_12 = v25_1.Q0();
                                                }
                                                int v10_9 = new StringBuilder();
                                                v10_9.append("sendMsgWework label=");
                                                v10_9.append(v4_0);
                                                v10_9.append(" searchType=");
                                                v10_9.append(p52);
                                                v10_9.append(" itemLabelNode=");
                                                v10_9.append(v5_10);
                                                v10_9.append(" sendLabelNode=");
                                                v10_9.append(v7_12);
                                                v10_9.append(" labelType=");
                                                v10_9.append(v6_8);
                                                v10_9.append(" 1_33");
                                                com.yunke.util.j.a(v3_6, v10_9.toString());
                                                v5_5 = (v35_1 + 1);
                                                v2_5 = v24_0;
                                                v8_3 = v28_1;
                                                v9_0 = v30_1;
                                                v13_17 = v31_1;
                                                v15_0 = v32_1;
                                                v10_16 = v33_1;
                                                v3_11 = v34_1;
                                                v11_1 = v35_1;
                                            }
                                        } else {
                                            String v7_13;
                                            String v3_7 = v7_10.n();
                                            com.yunke.rpa.uni.UiObject v5_11 = v29_1.Q0();
                                            if (v25_1 == 0) {
                                                v7_13 = v16_0;
                                            } else {
                                                v7_13 = v25_1.Q0();
                                            }
                                            int v10_11 = new StringBuilder();
                                            v10_11.append("sendMsgWework label=");
                                            v10_11.append(v4_0);
                                            v10_11.append(" searchType=");
                                            v10_11.append(p52);
                                            v10_11.append(" itemLabelNode=");
                                            v10_11.append(v5_11);
                                            v10_11.append(" sendLabelNode=");
                                            v10_11.append(v7_13);
                                            v10_11.append(" labelType=");
                                            v10_11.append(v6_8);
                                            v10_11.append(" 1_22");
                                            com.yunke.util.j.a(v3_7, v10_11.toString());
                                        }
                                        int v40 = v6_8;
                                        v5_0 = v29_1;
                                        v11_1 = v35_1;
                                        int v22_0;
                                        int v13_16;
                                        int v10_20;
                                        if (v5_0 == null) {
                                            if (v11_1 < (v34_1.size() - 1)) {
                                                v10_20 = 1;
                                                v7_0 = v27_1;
                                                v22_0 = v40;
                                                v13_16 = 0;
                                            } else {
                                                int v9_2;
                                                com.yunke.rpa.uni.UiObject v2_39 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v34_1));
                                                String v3_14 = com.yunke.helper.script.Script.a.n();
                                                if (v2_39 == null) {
                                                    v9_2 = v16_0;
                                                } else {
                                                    v9_2 = v2_39.Q0();
                                                }
                                                int v6_13;
                                                if (v27_1 == 0) {
                                                    v6_13 = v16_0;
                                                } else {
                                                    v6_13 = v27_1.Q0();
                                                }
                                                String v7_30 = new StringBuilder();
                                                v7_30.append("checkLabel currentLastLabel=");
                                                v7_30.append(v9_2);
                                                v7_30.append(" pageLastNode=");
                                                v7_30.append(v6_13);
                                                com.yunke.util.j.a(v3_14, v7_30.toString());
                                                if (v27_1 != 0) {
                                                    int v9_3;
                                                    String v3_15 = v27_1.Q0();
                                                    if (v2_39 == null) {
                                                        v9_3 = v16_0;
                                                    } else {
                                                        v9_3 = v2_39.Q0();
                                                    }
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_15, v9_3)) {
                                                        if (p52 != 1) {
                                                            return new com.yunke.repository.model.WeworkScriptModel(0, 0, 0, p51, v40, 1, 1, 0, 0, 0, 0, 1927, 0);
                                                        } else {
                                                            return new com.yunke.repository.model.WeworkScriptModel(0, 0, 0, v4_0, v40, 1, 0, 0, 0, 0, 0, 1991, 0);
                                                        }
                                                    } else {
                                                        com.yunke.rpa.api.By v29_2 = com.yunke.rpa.api.By.a;
                                                        v29_2.H0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() - 100), (com.blankj.utilcode.util.g1.d() / 2), v28_1.l().top, 1000, 0, 1);
                                                        v29_2.P0(2000);
                                                    }
                                                } else {
                                                    com.yunke.rpa.api.By v29_3 = com.yunke.rpa.api.By.a;
                                                    v29_3.H0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() - 100), (com.blankj.utilcode.util.g1.d() / 2), v28_1.l().top, 1300, 0, 1);
                                                    v29_3.P0(2000);
                                                }
                                                v7_0 = v2_39;
                                                v22_0 = v40;
                                                v10_20 = 1;
                                                v13_16 = 1;
                                            }
                                        } else {
                                            com.yunke.rpa.uni.UiObject v2_42 = v5_0.Q0();
                                            String v3_31 = com.yunke.helper.script.Script.a;
                                            int v6_18 = v3_31.n();
                                            String v7_34 = new StringBuilder();
                                            v7_34.append("checkLabel sendLabel=");
                                            v7_34.append(v2_42);
                                            com.yunke.util.j.a(v6_18, v7_34.toString());
                                            int v6_19 = v5_0.s();
                                            String v7_36 = v3_31.n();
                                            int v8_10 = new StringBuilder();
                                            v8_10.append("checkLabel lastLabelNode click ");
                                            v8_10.append(v6_19);
                                            v8_10.append(v33_1);
                                            com.yunke.util.j.a(v7_36, v8_10.toString());
                                            if (v6_19 != 0) {
                                                int v10_25;
                                                int v6_20 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                String v7_37 = v6_20.a();
                                                int v8_13 = new StringBuilder();
                                                v8_13.append("准备发送「");
                                                v8_13.append(v2_42);
                                                v8_13.append("」标签中联系人");
                                                v7_37.f(v8_13.toString());
                                                Thread.sleep(1500);
                                                String v7_39 = com.yunke.rpa.api.By.a;
                                                int v8_17 = com.yunke.rpa.uni.BySelector.Q(v7_39.q(v30_1), 0, 1, v16_0);
                                                int v9_11 = v3_31.n();
                                                if (v8_17 == 0) {
                                                    v10_25 = 0;
                                                } else {
                                                    v10_25 = 1;
                                                }
                                                String v11_11 = new StringBuilder();
                                                v11_11.append("checkLabel labelCustomerRvNode!=null ");
                                                v11_11.append(v10_25);
                                                com.yunke.util.j.a(v9_11, v11_11.toString());
                                                if (v8_17 != 0) {
                                                    int v8_18 = v8_17.I(v7_39.q("android.view.ViewGroup").w0(1));
                                                    int v9_15 = v3_31.n();
                                                    int v10_28 = v8_18.size();
                                                    String v11_13 = new StringBuilder();
                                                    v11_13.append("checkLabel labelCustomerArrayVgNode size ");
                                                    v11_13.append(v10_28);
                                                    com.yunke.util.j.a(v9_15, v11_13.toString());
                                                    v10_20 = 1;
                                                    if (v8_18.size() != 1) {
                                                        v16_0 = 0;
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v5_14 = v6_20.a();
                                                        int v6_22 = new StringBuilder();
                                                        v6_22.append("标签「");
                                                        v6_22.append(v2_42);
                                                        v6_22.append("」标签没有联系人");
                                                        v5_14.f(v6_22.toString());
                                                        v7_39.f();
                                                        v7_39.P0(1000);
                                                        if (p52 != 1) {
                                                            p53.add(new com.yunke.repository.model.WeworkScriptModel(0, 0, 0, v2_42, v40, 0, 2, 0, 0, 0, 0, 1927, 0));
                                                        } else {
                                                            p53.add(new com.yunke.repository.model.WeworkScriptModel(0, 0, 0, v2_42, v40, 2, 0, 0, 0, 0, 0, 1991, 0));
                                                        }
                                                        com.yunke.rpa.uni.UiObject v2_45 = v3_31.n();
                                                        String v3_32 = com.blankj.utilcode.util.k0.v(p53);
                                                        com.yunke.rpa.uni.UiObject v5_17 = new StringBuilder();
                                                        v5_17.append("checkLabel sendRecordList");
                                                        v5_17.append(v3_32);
                                                        com.yunke.util.j.a(v2_45, v5_17.toString());
                                                        if (this.d(p51)) {
                                                            v16_0 = 0;
                                                            v5_0 = 0;
                                                            v7_0 = 0;
                                                            v10_20 = 1;
                                                            v13_16 = 1;
                                                            v22_0 = 1;
                                                        } else {
                                                            return 0;
                                                        }
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                com.yunke.repository.model.WeworkScriptModel v0_8 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                int v1_5 = new StringBuilder();
                                                v1_5.append("标签");
                                                v1_5.append(v2_42);
                                                v1_5.append("跳转失败");
                                                v0_8.g(v1_5.toString());
                                                return v16_0;
                                            }
                                        }
                                        if (v13_16 != 0) {
                                            v4_0 = p51;
                                            v2_4 = v10_20;
                                            v3_0 = v16_0;
                                            v6_0 = v22_0;
                                        } else {
                                            String v3_34;
                                            if (v5_0 == null) {
                                                v3_34 = v16_0;
                                            } else {
                                                v3_34 = v5_0.Q0();
                                            }
                                            return new com.yunke.repository.model.WeworkScriptModel(0, 0, 0, String.valueOf(v3_34), v22_0, 0, 0, 0, 0, 0, 0, 2023, 0);
                                        }
                                        return 0;
                                    }
                                    v10_4 = v16_0;
                                }
                            } else {
                                if (p52 == 2) {
                                    String v7_16 = p53.listIterator(p53.size());
                                    while (v7_16.hasPrevious()) {
                                        int v13_8 = v7_16.previous();
                                        StringBuilder v15_13 = ((com.yunke.repository.model.WeworkScriptModel) v13_8);
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v15_13.getCurrentLabel(), v14_0)) || (v15_13.getCurrentLabelType() != v6_8)) {
                                        }
                                        StringBuilder v15_14;
                                        int v13_9 = ((com.yunke.repository.model.WeworkScriptModel) v13_8);
                                        String v7_20 = com.yunke.helper.script.Script.a;
                                        StringBuilder v14_4 = v7_20.n();
                                        if (v29_1 == null) {
                                            v15_14 = v16_0;
                                        } else {
                                            v15_14 = v29_1.Q0();
                                        }
                                        String v7_21;
                                        String v21_2;
                                        if (v25_1 == 0) {
                                            v21_2 = v7_20;
                                            v7_21 = v16_0;
                                        } else {
                                            v21_2 = v7_20;
                                            v7_21 = v25_1.Q0();
                                        }
                                        String v26_5 = v13_9;
                                        int v13_10 = com.blankj.utilcode.util.k0.v(v26_5);
                                        v33_1 = v10_16;
                                        int v10_15 = new StringBuilder();
                                        v10_15.append("sendMsgWework label=");
                                        v10_15.append(v4_0);
                                        v10_15.append(" searchType=");
                                        v10_15.append(p52);
                                        v10_15.append(" itemLabelNode=");
                                        v10_15.append(v15_14);
                                        v10_15.append(" sendLabelNode=");
                                        v10_15.append(v7_21);
                                        v10_15.append(" labelType=");
                                        v10_15.append(v6_8);
                                        v10_15.append(" 2_11 findItem=");
                                        v10_15.append(v13_10);
                                        com.yunke.util.j.a(v14_4, v10_15.toString());
                                        if (v26_5 != null) {
                                            if (v26_5.getChildLabelState() <= 0) {
                                                int v10_17;
                                                String v7_25 = v21_2.n();
                                                if (v29_1 == null) {
                                                    v10_17 = v16_0;
                                                } else {
                                                    v10_17 = v29_1.Q0();
                                                }
                                                int v13_11;
                                                if (v25_1 == 0) {
                                                    v13_11 = v16_0;
                                                } else {
                                                    v13_11 = v25_1.Q0();
                                                }
                                                StringBuilder v14_6 = new StringBuilder();
                                                v14_6.append("sendMsgWework label=");
                                                v14_6.append(v4_0);
                                                v14_6.append(" searchType=");
                                                v14_6.append(p52);
                                                v14_6.append(" itemLabelNode=");
                                                v14_6.append(v10_17);
                                                v14_6.append(" sendLabelNode=");
                                                v14_6.append(v13_11);
                                                v14_6.append(" labelType=");
                                                v14_6.append(v6_8);
                                                v14_6.append(" 2_55");
                                                com.yunke.util.j.a(v7_25, v14_6.toString());
                                                v34_1 = v3_11;
                                                v11_1 = v5_5;
                                                v40 = v6_8;
                                                v5_0 = ((com.yunke.rpa.uni.UiObject) v3_11.get(v5_5));
                                            } else {
                                                int v10_18;
                                                String v7_26 = v21_2.n();
                                                if (v29_1 == null) {
                                                    v10_18 = v16_0;
                                                } else {
                                                    v10_18 = v29_1.Q0();
                                                }
                                                int v13_12;
                                                if (v25_1 == 0) {
                                                    v13_12 = v16_0;
                                                } else {
                                                    v13_12 = v25_1.Q0();
                                                }
                                                StringBuilder v14_8 = new StringBuilder();
                                                v14_8.append("sendMsgWework label=");
                                                v14_8.append(v4_0);
                                                v14_8.append(" searchType=");
                                                v14_8.append(p52);
                                                v14_8.append(" itemLabelNode=");
                                                v14_8.append(v10_18);
                                                v14_8.append(" sendLabelNode=");
                                                v14_8.append(v13_12);
                                                v14_8.append(" labelType=");
                                                v14_8.append(v6_8);
                                                v14_8.append(" 2_44");
                                                com.yunke.util.j.a(v7_26, v14_8.toString());
                                                v34_1 = v3_11;
                                                v35_1 = v5_5;
                                            }
                                        } else {
                                            int v13_13;
                                            String v7_28 = ((com.yunke.rpa.uni.UiObject) v3_11.get(v5_5));
                                            int v10_19 = v21_2.n();
                                            if (v29_1 == null) {
                                                v13_13 = v16_0;
                                            } else {
                                                v13_13 = v29_1.Q0();
                                            }
                                            StringBuilder v14_9;
                                            if (v7_28 == null) {
                                                v14_9 = v16_0;
                                            } else {
                                                v14_9 = v7_28.Q0();
                                            }
                                            StringBuilder v15_16 = new StringBuilder();
                                            v15_16.append("sendMsgWework label=");
                                            v15_16.append(v4_0);
                                            v15_16.append(" searchType=");
                                            v15_16.append(p52);
                                            v15_16.append(" itemLabelNode=");
                                            v15_16.append(v13_13);
                                            v15_16.append(" sendLabelNode=");
                                            v15_16.append(v14_9);
                                            v15_16.append(" labelType=");
                                            v15_16.append(v6_8);
                                            v15_16.append(" 2_33");
                                            com.yunke.util.j.a(v10_19, v15_16.toString());
                                            v34_1 = v3_11;
                                            v11_1 = v5_5;
                                            v40 = v6_8;
                                            v5_0 = v7_28;
                                        }
                                    }
                                    v13_8 = v16_0;
                                } else {
                                    v34_1 = v3_11;
                                    v35_1 = v5_5;
                                    v33_1 = v10_16;
                                }
                            }
                        } else {
                            com.yunke.rpa.uni.UiObject v2_9 = v14_0.hashCode();
                            if (v2_9 == null) {
                                if (v14_0.equals("")) {
                                    v34_1 = v3_11;
                                    v35_1 = v5_5;
                                    v33_1 = v10_16;
                                    v31_1 = v13_17;
                                    v32_1 = v15_0;
                                    v6_8 = v26_2;
                                }
                            } else {
                                if (v2_9 == 616343079) {
                                    if (v14_0.equals(v13_17)) {
                                        v34_1 = v3_11;
                                        v35_1 = v5_5;
                                        v33_1 = v10_16;
                                        v31_1 = v13_17;
                                        v32_1 = v15_0;
                                        v6_8 = 2;
                                    }
                                } else {
                                    if ((v2_9 != 622594384) || (!v14_0.equals("企业标签"))) {
                                    } else {
                                        v34_1 = v3_11;
                                        v35_1 = v5_5;
                                        v33_1 = v10_16;
                                        v31_1 = v13_17;
                                        v32_1 = v15_0;
                                        v6_8 = 1;
                                    }
                                }
                            }
                        }
                    }
                    v34_1 = v3_11;
                    v28_1 = v8_3;
                    v30_1 = v9_0;
                    v33_1 = v10_16;
                    v5_0 = v25_1;
                    v40 = v6_8;
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("搜索标签失败");
                    return v16_0;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean b()
    {
        int v1 = 0;
        int v2 = 0;
        do {
            if (v1 == 6) {
                com.yunke.rpa.api.By.a.P0(5000);
            }
            String v7_0;
            int v3_4 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v5_2 = com.yunke.rpa.uni.BySelector.Q(v3_4.q("TextView").n0("消息"), 0, 1, 0);
            com.yunke.rpa.uni.UiObject v10_2 = com.yunke.rpa.uni.BySelector.Q(v3_4.q("TextView").n0("工作台"), 0, 1, 0);
            com.yunke.rpa.uni.UiObject v4_2 = com.yunke.rpa.uni.BySelector.Q(v3_4.q("TextView").n0("通讯录"), 0, 1, 0);
            String v6_3 = com.yunke.helper.script.Script.a.n();
            if (v5_2 == null) {
                v7_0 = 0;
            } else {
                v7_0 = 1;
            }
            int v9_1;
            if (v10_2 == null) {
                v9_1 = 0;
            } else {
                v9_1 = 1;
            }
            int v11_2;
            if (v4_2 == null) {
                v11_2 = 0;
            } else {
                v11_2 = 1;
            }
            StringBuilder v12_1 = new StringBuilder();
            v12_1.append("msgNode!=null ");
            v12_1.append(v7_0);
            v12_1.append(" gztNode!=null ");
            v12_1.append(v9_1);
            v12_1.append(" txlNode!=null ");
            v12_1.append(v11_2);
            com.yunke.util.j.a(v6_3, v12_1.toString());
            if ((v5_2 == null) || ((v10_2 == null) || (v4_2 == null))) {
                v1++;
                v3_4.f();
                Thread.sleep(1500);
            } else {
                v2 = 1;
            }
        } while((v2 == 0) && (v1 < 10));
        return v2;
    }

    private final void c(boolean p3, String p4, java.util.List p5)
    {
        String v0_0 = 0;
        if ((p5 == null) || (!p5.isEmpty())) {
            StringBuilder v5_5 = p5.iterator();
            while (v5_5.hasNext()) {
                if (((com.yunke.repository.model.WeworkScriptModel) v5_5.next()).getNickname().length() > 0) {
                    v0_0++;
                    if (v0_0 < null) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        String v3_1;
        StringBuilder v5_2 = new com.yunke.common.net.request.TaskCompleteBody();
        v5_2.setUserId(com.yunke.common.i.d().getUserId());
        v5_2.setTaskKey(p4);
        v5_2.setNum(v0_0);
        if (p3 == null) {
            v3_1 = -1;
        } else {
            v3_1 = 3;
        }
        v5_2.setDoStatus(v3_1);
        String v3_4 = com.yunke.common.net.d.with().O0(v5_2).execute();
        String v4_2 = com.yunke.helper.script.Script.a.n();
        String v3_6 = com.blankj.utilcode.util.k0.v(v3_4.body());
        StringBuilder v5_4 = new StringBuilder();
        v5_4.append("sendMsgWework mTaskStat222===");
        v5_4.append(v3_6);
        com.yunke.util.j.a(v4_2, v5_4.toString());
        return;
    }

    private final boolean d(String p15)
    {
        StringBuilder v9_2;
        String v0_0 = com.yunke.rpa.api.By.a;
        Boolean v5_1 = 0;
        long v1_10 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("androidx.recyclerview.widget.RecyclerView"), 0, 1, 0);
        com.yunke.helper.script.Script v6 = com.yunke.helper.script.Script.a;
        com.yunke.helper.utils.WindowConsoleLogUtils$Companion v7_0 = v6.n();
        if (v1_10 == 0) {
            v9_2 = 0;
        } else {
            v9_2 = 1;
        }
        String v10_1;
        if (v1_10 == 0) {
            v10_1 = 0;
        } else {
            v10_1 = v1_10.l();
        }
        String v11_0 = com.blankj.utilcode.util.g1.d();
        String v12_1 = new StringBuilder();
        v12_1.append("sendMsgWework labelListRvNode!=null ");
        v12_1.append(v9_2);
        v12_1.append(" bounds=");
        v12_1.append(v10_1);
        v12_1.append(" width=");
        v12_1.append(v11_0);
        com.yunke.util.j.a(v7_0, v12_1.toString());
        if (v1_10 != 0) {
            String v10_3;
            com.yunke.helper.utils.WindowConsoleLogUtils$Companion v7_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
            v7_1.a().f("准备搜索标签");
            long v1_9 = com.yunke.rpa.uni.BySelector.G(v0_0.n(0, 0, com.blankj.utilcode.util.g1.d(), v1_10.l().top).m("TextView"), 0, 1, 0);
            StringBuilder v9_9 = v6.n();
            if (v1_9 == 0) {
                v10_3 = 0;
            } else {
                v10_3 = Integer.valueOf(v1_9.size());
            }
            String v11_2 = new StringBuilder();
            v11_2.append("sendMsgWework titleArrayNode size ");
            v11_2.append(v10_3);
            com.yunke.util.j.a(v9_9, v11_2.toString());
            if ((v1_9 == 0) || (v1_9.size() != 4)) {
                return 0;
            } else {
                String v3_0;
                StringBuilder v9_11 = v6.n();
                long v1_13 = ((com.yunke.rpa.uni.UiObject) v1_9.get(2)).s();
                String v10_9 = new StringBuilder();
                v10_9.append("sendMsgWework titleArrayNode search ");
                v10_9.append(v1_13);
                com.yunke.util.j.a(v9_11, v10_9.toString());
                Thread.sleep(1000);
                long v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("EditText").n0("搜索"), 0, 1, 0);
                StringBuilder v2_0 = v6.n();
                if (v1_1 == 0) {
                    v3_0 = 0;
                } else {
                    v3_0 = 1;
                }
                if (v1_1 != 0) {
                    v5_1 = Boolean.valueOf(v1_1.s());
                }
                StringBuilder v9_1 = new StringBuilder();
                v9_1.append("sendMsgWework searchNode!=null ");
                v9_1.append(v3_0);
                v9_1.append(" click=");
                v9_1.append(v5_1);
                com.yunke.util.j.a(v2_0, v9_1.toString());
                if (v1_1 != 0) {
                    v1_1.J0(p15);
                    long v1_2 = v7_1.a();
                    StringBuilder v2_2 = new StringBuilder();
                    v2_2.append("搜索标签");
                    v2_2.append(p15);
                    v1_2.f(v2_2.toString());
                    Thread.sleep(1500);
                    v0_0.f();
                    Thread.sleep(1500);
                    com.yunke.util.j.a(v6.n(), "sendMsgWework search labels ");
                    return 1;
                } else {
                    v7_1.a().g("搜索标签失败");
                    return 0;
                }
            }
        } else {
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("未找到标签");
            return 0;
        }
    }

    private final com.yunke.repository.model.WeworkScriptModel e(java.util.List p31)
    {
        com.yunke.repository.model.WeworkScriptModel v0_1 = new com.yunke.repository.model.WeworkScriptModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        while(true) {
            String v10_14;
            com.yunke.rpa.uni.UiObject v1_0 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v6_6 = 0;
            String v2_2 = com.yunke.rpa.uni.BySelector.Q(v1_0.q("androidx.recyclerview.widget.RecyclerView"), 0, 1, 0);
            StringBuilder v7_7 = com.yunke.helper.script.Script.a;
            String v8_1 = v7_7.n();
            String v9_5 = 0;
            if (v2_2 == null) {
                v10_14 = 0;
            } else {
                v10_14 = 1;
            }
            java.util.List v11_4 = new StringBuilder();
            v11_4.append("sendMsgWework labelCustomerRvNode!=null ");
            v11_4.append(v10_14);
            com.yunke.util.j.a(v8_1, v11_4.toString());
            if (v2_2 != null) {
                com.yunke.rpa.uni.UiObject v1_20 = v2_2.I(v1_0.q("RelativeLayout").r(1));
                StringBuilder v7_21 = v7_7.n();
                String v8_7 = v1_20.size();
                String v10_18 = new StringBuilder();
                v10_18.append("sendMsgWework labelCustomerArrayNode size ");
                v10_18.append(v8_7);
                com.yunke.util.j.a(v7_21, v10_18.toString());
                if (!v1_20.isEmpty()) {
                    StringBuilder v7_23 = v1_20.size();
                    String v8_8 = 0;
                    String v10_22 = 0;
                    while (v8_8 < v7_23) {
                        String v10_25 = ((com.yunke.rpa.uni.UiObject) v1_20.get(v8_8)).I(com.yunke.rpa.api.By.a.q("TextView"));
                        String v13_14 = com.yunke.helper.script.Script.a;
                        boolean v14_12 = v13_14.n();
                        String v15_7 = v10_25.size();
                        java.util.List v11_7 = new StringBuilder();
                        v11_7.append("sendMsgWework tvArray");
                        v11_7.append(v15_7);
                        com.yunke.util.j.a(v14_12, v11_7.toString());
                        if (v10_25.size() > 1) {
                            com.yunke.rpa.uni.UiObject v3_28 = ((com.yunke.rpa.uni.UiObject) v10_25.get(v9_5)).Q0();
                            String v4_0 = v13_14.n();
                            String v10_1 = new StringBuilder();
                            v10_1.append("sendMsgWework nickName =");
                            v10_1.append(v3_28);
                            com.yunke.util.j.a(v4_0, v10_1.toString());
                            String v4_2 = p31.listIterator(p31.size());
                            while (v4_2.hasPrevious()) {
                                String v10_4 = v4_2.previous();
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.WeworkScriptModel) v10_4).getNickname(), v3_28)) {
                                }
                                String v10_6 = ((com.yunke.repository.model.WeworkScriptModel) v10_4);
                                String v4_3 = com.yunke.helper.script.Script.a;
                                String v13_4 = v4_3.n();
                                boolean v14_0 = com.blankj.utilcode.util.k0.v(v10_6);
                                String v15_1 = new StringBuilder();
                                v15_1.append("sendMsgWework findHistoryItem =");
                                v15_1.append(v14_0);
                                com.yunke.util.j.a(v13_4, v15_1.toString());
                                String v9_3 = com.yunke.rpa.api.By.a;
                                v9_3.P0(1000);
                                if (v10_6 == null) {
                                    String v13_8;
                                    StringBuilder v7_0 = v4_3.n();
                                    String v10_9 = ((com.yunke.rpa.uni.UiObject) v1_20.get(v8_8)).s();
                                    String v15_3 = new StringBuilder();
                                    v15_3.append("sendMsgWework labelCustomerArrayNode parent click=");
                                    v15_3.append(v10_9);
                                    com.yunke.util.j.a(v7_0, v15_3.toString());
                                    StringBuilder v7_3 = com.yunke.rpa.uni.BySelector.Q(v9_3.q("TextView").n0("添加时间"), 0, 1, 0);
                                    String v10_12 = v4_3.n();
                                    if (v7_3 == null) {
                                        v13_8 = 0;
                                    } else {
                                        v13_8 = 1;
                                    }
                                    boolean v14_3;
                                    if (v7_3 == null) {
                                        v14_3 = 0;
                                    } else {
                                        boolean v14_1 = v7_3.u0();
                                        if (!v14_1) {
                                        } else {
                                            boolean v14_2 = v14_1.q();
                                            if (!v14_2) {
                                            } else {
                                                v14_3 = Integer.valueOf(v14_2.size());
                                            }
                                        }
                                    }
                                    com.yunke.rpa.uni.UiObject v6_3;
                                    String v15_5 = new StringBuilder();
                                    v15_5.append("sendMsgWework addTimeNode=");
                                    v15_5.append(v13_8);
                                    v15_5.append(" children size=");
                                    v15_5.append(v14_3);
                                    com.yunke.util.j.a(v10_12, v15_5.toString());
                                    if (v7_3 == null) {
                                        v6_3 = 0;
                                    } else {
                                        v6_3 = v7_3.u0();
                                    }
                                    com.yunke.rpa.uni.UiObject v6_7;
                                    String v10_13 = "";
                                    if (v6_3 == null) {
                                        v6_7 = "";
                                    } else {
                                        com.yunke.rpa.uni.UiObject v6_4 = v7_3.u0();
                                        if ((v6_4 == null) || (v6_4.p() != 2)) {
                                        } else {
                                            com.yunke.rpa.uni.UiObject v6_12;
                                            com.yunke.rpa.uni.UiObject v6_8 = v7_3.u0();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_8);
                                            com.yunke.rpa.uni.UiObject v6_11 = ((com.yunke.rpa.uni.UiObject) v6_8.q().get(1));
                                            if (v6_11 == null) {
                                                v6_12 = 0;
                                            } else {
                                                v6_12 = v6_11.Q0();
                                            }
                                            v6_7 = String.valueOf(v6_12);
                                        }
                                    }
                                    String v4_4;
                                    int v20_0 = v1_20;
                                    StringBuilder v7_6 = com.yunke.rpa.uni.BySelector.Q(v9_3.q("TextView").n0("标签"), 0, 1, 0);
                                    com.yunke.rpa.uni.UiObject v1_2 = v4_3.n();
                                    if (v7_6 == null) {
                                        v4_4 = 0;
                                    } else {
                                        v4_4 = 1;
                                    }
                                    com.yunke.rpa.uni.UiObject v1_3;
                                    boolean v14_7 = new StringBuilder();
                                    v14_7.append("sendMsgWework detailsLabelNode=");
                                    v14_7.append(v4_4);
                                    com.yunke.util.j.a(v1_2, v14_7.toString());
                                    if (v7_6 == null) {
                                        v1_3 = 0;
                                    } else {
                                        v1_3 = v7_6.u0();
                                    }
                                    if (v1_3 != null) {
                                        com.yunke.rpa.uni.UiObject v1_4 = v7_6.u0();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                                        com.yunke.rpa.uni.UiObject v1_5 = v1_4.I(v9_3.q("TextView"));
                                        String v4_8 = new java.util.ArrayList();
                                        if (!v1_5.isEmpty()) {
                                            StringBuilder v7_9 = v1_5.size();
                                            String v9_4 = 0;
                                            while (v9_4 < v7_9) {
                                                String v10_21 = ((com.yunke.rpa.uni.UiObject) v1_5.get(v9_4)).Q0();
                                                if ((v10_21.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_21, "标签"))) {
                                                    v4_8.add(v10_21);
                                                }
                                                v9_4++;
                                            }
                                        }
                                        com.yunke.rpa.uni.UiObject v1_7 = com.yunke.helper.script.Script.a.n();
                                        String v21_0 = v4_8;
                                        String v4_9 = kotlin.collections.CollectionsKt.joinToString$default(v21_0, ",", 0, 0, 0, 0, 0, 62, 0);
                                        StringBuilder v7_11 = new StringBuilder();
                                        v7_11.append("sendMsgWework detailsLabelabelArray=");
                                        v7_11.append(v4_9);
                                        com.yunke.util.j.a(v1_7, v7_11.toString());
                                        v10_13 = kotlin.collections.CollectionsKt.joinToString$default(v21_0, ",", 0, 0, 0, 0, 0, 62, 0);
                                    }
                                    v0_1.setNickname(v3_28);
                                    v0_1.setAddTime(v6_7);
                                    v0_1.setLabels(v10_13);
                                    com.yunke.rpa.uni.UiObject v1_9 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    String v4_12 = new StringBuilder();
                                    v4_12.append("准备发送联系人「");
                                    v4_12.append(v3_28);
                                    v4_12.append("」");
                                    v1_9.f(v4_12.toString());
                                    com.yunke.rpa.uni.UiObject v1_11 = com.yunke.rpa.api.By.a;
                                    com.yunke.rpa.uni.UiObject v3_5 = com.yunke.rpa.uni.BySelector.Q(v1_11.q("TextView").n0("发消息"), 0, 1, 0);
                                    if (v3_5 == null) {
                                        StringBuilder v7_14 = com.yunke.rpa.uni.BySelector.Q(v1_11.q("TextView").n0("设置备注和描述"), 0, 1, 0);
                                        if (v7_14 != null) {
                                            com.yunke.rpa.uni.UiObject v6_20;
                                            v1_11.H0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -300), (com.blankj.utilcode.util.g1.d() / 2), v7_14.l().top, 1300, 0, 1);
                                            v1_11.P0(1000);
                                            v3_5 = com.yunke.rpa.uni.BySelector.Q(v1_11.q("TextView").n0("发消息"), 0, 1, 0);
                                            com.yunke.rpa.uni.UiObject v1_14 = com.yunke.rpa.uni.BySelector.Q(v1_11.q("TextView").n0("查看历史消息"), 0, 1, 0);
                                            String v4_16 = com.yunke.helper.script.Script.a.n();
                                            if (v1_14 == null) {
                                                v6_20 = 0;
                                            } else {
                                                v6_20 = 1;
                                            }
                                            StringBuilder v7_16 = new StringBuilder();
                                            v7_16.append("sendMsgWework historyMsgNode=");
                                            v7_16.append(v6_20);
                                            com.yunke.util.j.a(v4_16, v7_16.toString());
                                            if (v1_14 != null) {
                                                v0_1.setContactState(1);
                                                v6_6 = v1_14;
                                                String v4_17;
                                                com.yunke.rpa.uni.UiObject v1_15 = com.yunke.helper.script.Script.a;
                                                com.yunke.rpa.uni.UiObject v3_11 = v1_15.n();
                                                if (v6_6 == null) {
                                                    v4_17 = 0;
                                                } else {
                                                    v4_17 = 1;
                                                }
                                                StringBuilder v7_17 = v20_0.size();
                                                String v9_10 = new StringBuilder();
                                                v9_10.append("sendMsgWework sendMsgTvNode!=null ");
                                                v9_10.append(v4_17);
                                                v9_10.append(" forIndex=");
                                                v9_10.append(v8_8);
                                                v9_10.append(" size=");
                                                v9_10.append(v7_17);
                                                com.yunke.util.j.a(v3_11, v9_10.toString());
                                                if (v8_8 < (v20_0.size() - 1)) {
                                                    if (v6_6 == null) {
                                                        com.yunke.util.j.a(v1_15.n(), "sendMsgWework sendMsgTvNode searchType=$2222");
                                                        return v0_1;
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v1_17 = v1_15.n();
                                                        String v2_5 = v6_6.s();
                                                        com.yunke.rpa.uni.UiObject v3_15 = new StringBuilder();
                                                        v3_15.append("sendMsgWework sendMsgTvNode click=");
                                                        v3_15.append(v2_5);
                                                        com.yunke.util.j.a(v1_17, v3_15.toString());
                                                        return v0_1;
                                                    }
                                                } else {
                                                    String v8_3;
                                                    com.yunke.rpa.uni.UiObject v3_16 = com.yunke.rpa.api.By.a;
                                                    String v4_25 = v2_2.N(v3_16.q("TextView").q0("^共(\\d+)个.+").w0(1));
                                                    StringBuilder v7_19 = v1_15.n();
                                                    if (v6_6 == null) {
                                                        v8_3 = 0;
                                                    } else {
                                                        v8_3 = 1;
                                                    }
                                                    String v9_11;
                                                    if (v4_25 == null) {
                                                        v9_11 = 0;
                                                    } else {
                                                        v9_11 = 1;
                                                    }
                                                    StringBuilder v12_3 = new StringBuilder();
                                                    v12_3.append("sendMsgWework sendMsgTvNode!=null ");
                                                    v12_3.append(v8_3);
                                                    v12_3.append("  countNode!=null ");
                                                    v12_3.append(v9_11);
                                                    v12_3.append(" ");
                                                    com.yunke.util.j.a(v7_19, v12_3.toString());
                                                    if (v4_25 == null) {
                                                        if (v6_6 == null) {
                                                            StringBuilder v17 = v3_16;
                                                            v17.H0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -200), (com.blankj.utilcode.util.g1.d() / 2), v2_2.l().top, 1300, 0, 1);
                                                            com.yunke.rpa.uni.UiObject v1_27 = v17;
                                                            v1_27.P0(1500);
                                                            v1_27.P0(2000);
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject v1_28 = v1_15.n();
                                                            String v2_14 = v6_6.s();
                                                            com.yunke.rpa.uni.UiObject v3_21 = new StringBuilder();
                                                            v3_21.append("sendMsgWework sendMsgTvNode  click=");
                                                            v3_21.append(v2_14);
                                                            com.yunke.util.j.a(v1_28, v3_21.toString());
                                                            return v0_1;
                                                        }
                                                    }
                                                }
                                                if (v6_6 == null) {
                                                    com.yunke.util.j.a(v1_15.n(), "sendMsgWework sendMsgTvNode  searchType=2");
                                                    v0_1.setCurrentLabelState(3);
                                                    return v0_1;
                                                } else {
                                                    com.yunke.rpa.uni.UiObject v1_23 = v1_15.n();
                                                    String v2_8 = v6_6.s();
                                                    com.yunke.rpa.uni.UiObject v3_18 = new StringBuilder();
                                                    v3_18.append("sendMsgWework sendMsgTvNode  click=");
                                                    v3_18.append(v2_8);
                                                    com.yunke.util.j.a(v1_23, v3_18.toString());
                                                    v0_1.setCurrentLabelState(1);
                                                    return v0_1;
                                                }
                                            }
                                        }
                                    }
                                    v6_6 = v3_5;
                                }
                            }
                            v10_4 = 0;
                        }
                        v10_22 = v8_8;
                        v9_5 = 0;
                        v8_8++;
                    }
                    v20_0 = v1_20;
                    v8_8 = v10_22;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
    }

    private final com.yunke.repository.model.WeworkScriptModel f(String p32, String p33, String p34, java.util.List p35)
    {
        String v12_0;
        String v4_5 = com.blankj.utilcode.util.n0.k(p32, "searchType");
        com.yunke.rpa.uni.UiObject v8_5 = 0;
        String v10_2 = 1;
        int v11_1 = 0;
        com.yunke.repository.model.WeworkScriptModel v5_2 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("TextView").n0("标签"), 0, 1, 0);
        if (v5_2 == null) {
            v12_0 = 0;
        } else {
            v12_0 = v5_2.u0();
        }
        if (v12_0 != null) {
            com.yunke.repository.model.WeworkScriptModel v5_4;
            String v12_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            long v14_21 = new StringBuilder();
            v14_21.append("进入");
            v14_21.append(p33);
            v14_21.append("列表");
            v12_2.f(v14_21.toString());
            com.yunke.rpa.uni.UiObject v1_16 = com.yunke.helper.script.Script.a;
            String v12_3 = v1_16.n();
            com.yunke.repository.model.WeworkScriptModel v5_3 = v5_2.u0();
            if (v5_3 == null) {
                v5_4 = 0;
            } else {
                v5_4 = Boolean.valueOf(v5_3.s());
            }
            StringBuilder v13_32 = new StringBuilder();
            v13_32.append("sendMsgWework labelNode click=");
            v13_32.append(v5_4);
            com.yunke.util.j.a(v12_3, v13_32.toString());
            Thread.sleep(2000);
            com.yunke.repository.model.WeworkScriptModel v5_8 = this.a(p34, v4_5, p35);
            long v14_33 = v1_16.n();
            boolean v15_10 = new StringBuilder();
            v15_10.append("sendMsgWework checkLabel weworkScriptModel=");
            v15_10.append(v5_8);
            com.yunke.util.j.a(v14_33, v15_10.toString());
            if (v5_8 != null) {
                if ((v5_8.getCurrentLabelState() != 1) || (v5_8.getChildLabelState() <= 0)) {
                    do {
                        boolean v15_13;
                        com.yunke.rpa.uni.UiObject v1_51 = com.yunke.rpa.api.By.a;
                        String v12_10 = com.yunke.rpa.uni.BySelector.Q(v1_51.q("androidx.recyclerview.widget.RecyclerView"), v8_5, v10_2, v11_1);
                        StringBuilder v13_38 = com.yunke.helper.script.Script.a;
                        long v14_37 = v13_38.n();
                        if (v12_10 == null) {
                            v15_13 = 0;
                        } else {
                            v15_13 = v10_2;
                        }
                        com.yunke.rpa.uni.UiObject v8_33 = new StringBuilder();
                        v8_33.append("sendMsgWework labelCustomerRvNode!=null ");
                        v8_33.append(v15_13);
                        com.yunke.util.j.a(v14_37, v8_33.toString());
                        if (v12_10 != null) {
                            com.yunke.rpa.uni.UiObject v1_3 = v12_10.I(v1_51.q("android.view.ViewGroup").w0(v10_2));
                            com.yunke.rpa.uni.UiObject v8_0 = v13_38.n();
                            com.yunke.rpa.uni.UiObject v9_0 = v1_3.size();
                            StringBuilder v13_1 = new StringBuilder();
                            v13_1.append("sendMsgWework labelCustomerArrayVgNode size ");
                            v13_1.append(v9_0);
                            com.yunke.util.j.a(v8_0, v13_1.toString());
                            if (!v1_3.isEmpty()) {
                                com.yunke.rpa.uni.UiObject v8_2 = v1_3.size();
                                com.yunke.rpa.uni.UiObject v9_2 = 0;
                                StringBuilder v13_2 = 0;
                                while (v9_2 < v8_2) {
                                    boolean v15_0 = com.yunke.rpa.api.By.a;
                                    StringBuilder v13_5 = ((com.yunke.rpa.uni.UiObject) v1_3.get(v9_2)).I(v15_0.q("TextView"));
                                    long v14_2 = com.yunke.helper.script.Script.a;
                                    int v18 = v11_1;
                                    int v11_0 = v14_2.n();
                                    String v10_0 = v13_5.size();
                                    long v19_0 = v8_2;
                                    com.yunke.rpa.uni.UiObject v8_4 = new StringBuilder();
                                    int v20_1 = v13_5;
                                    v8_4.append("sendMsgWework tvArray");
                                    v8_4.append(v10_0);
                                    com.yunke.util.j.a(v11_0, v8_4.toString());
                                    if (v20_1.size() != 1) {
                                        com.yunke.rpa.uni.UiObject v8_11;
                                        com.yunke.rpa.uni.UiObject v8_10 = ((com.yunke.rpa.uni.UiObject) v1_3.get(v9_2)).N(v15_0.q("TextView"));
                                        if (v8_10 == null) {
                                            v8_11 = "";
                                        } else {
                                            v8_11 = v8_10.Q0();
                                            if (v8_11 == null) {
                                            }
                                        }
                                        int v11_2 = v14_2.n();
                                        StringBuilder v13_8 = new StringBuilder();
                                        v13_8.append("sendMsgWework nickName ");
                                        v13_8.append(v8_11);
                                        com.yunke.util.j.a(v11_2, v13_8.toString());
                                        int v11_3 = p35.iterator();
                                        while (v11_3.hasNext()) {
                                            StringBuilder v13_11 = v11_3.next();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.WeworkScriptModel) v13_11).getNickname(), v8_11)) {
                                            }
                                            if (v13_11 == null) {
                                                long v14_11;
                                                int v11_4 = com.yunke.helper.script.Script.a;
                                                StringBuilder v13_12 = v11_4.n();
                                                if (((com.yunke.rpa.uni.UiObject) v1_3.get(v9_2)).u0() == null) {
                                                    v14_11 = 0;
                                                } else {
                                                    v14_11 = 1;
                                                }
                                                boolean v15_2 = new StringBuilder();
                                                v15_2.append("sendMsgWework labelCustomerArrayVg nickName=");
                                                v15_2.append(v8_11);
                                                v15_2.append(" parent=");
                                                v15_2.append(v14_11);
                                                com.yunke.util.j.a(v13_12, v15_2.toString());
                                                if (((com.yunke.rpa.uni.UiObject) v1_3.get(v9_2)).u0() != null) {
                                                    StringBuilder v13_16;
                                                    String v10_11 = v11_4.n();
                                                    StringBuilder v13_15 = ((com.yunke.rpa.uni.UiObject) v1_3.get(v9_2)).u0();
                                                    if (v13_15 == null) {
                                                        v13_16 = v18;
                                                    } else {
                                                        v13_16 = Boolean.valueOf(v13_15.s());
                                                    }
                                                    com.yunke.rpa.uni.UiObject v9_5;
                                                    long v14_13 = new StringBuilder();
                                                    v14_13.append("sendMsgWework labelCustomerArrayVg parent click=");
                                                    v14_13.append(v13_16);
                                                    com.yunke.util.j.a(v10_11, v14_13.toString());
                                                    String v10_12 = com.yunke.rpa.api.By.a;
                                                    int v20_0 = v1_3;
                                                    int v21_0 = v9_2;
                                                    StringBuilder v13_22 = com.yunke.rpa.uni.BySelector.Q(v10_12.q("TextView").n0("添加时间"), 0, 1, v18);
                                                    com.yunke.rpa.uni.UiObject v1_5 = v11_4.n();
                                                    if (v13_22 == null) {
                                                        v9_5 = 0;
                                                    } else {
                                                        v9_5 = 1;
                                                    }
                                                    long v14_18;
                                                    if (v13_22 == null) {
                                                        v14_18 = 0;
                                                    } else {
                                                        long v14_16 = v13_22.u0();
                                                        if (v14_16 == 0) {
                                                        } else {
                                                            long v14_17 = v14_16.q();
                                                            if (v14_17 == 0) {
                                                            } else {
                                                                v14_18 = Integer.valueOf(v14_17.size());
                                                            }
                                                        }
                                                    }
                                                    com.yunke.rpa.uni.UiObject v1_6;
                                                    boolean v15_5 = new StringBuilder();
                                                    com.yunke.rpa.api.By v22_0 = v11_4;
                                                    v15_5.append("sendMsgWework addTimeNode=");
                                                    v15_5.append(v9_5);
                                                    v15_5.append(" children size=");
                                                    v15_5.append(v14_18);
                                                    com.yunke.util.j.a(v1_5, v15_5.toString());
                                                    if (v13_22 == null) {
                                                        v1_6 = 0;
                                                    } else {
                                                        v1_6 = v13_22.u0();
                                                    }
                                                    com.yunke.rpa.uni.UiObject v1_9;
                                                    if (v1_6 == null) {
                                                        v1_9 = "";
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v1_7 = v13_22.u0();
                                                        if ((v1_7 == null) || (v1_7.p() != 2)) {
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject v1_14;
                                                            com.yunke.rpa.uni.UiObject v1_10 = v13_22.u0();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
                                                            com.yunke.rpa.uni.UiObject v1_13 = ((com.yunke.rpa.uni.UiObject) v1_10.q().get(1));
                                                            if (v1_13 == null) {
                                                                v1_14 = 0;
                                                            } else {
                                                                v1_14 = v1_13.Q0();
                                                            }
                                                            v1_9 = String.valueOf(v1_14);
                                                        }
                                                    }
                                                    StringBuilder v13_24;
                                                    com.yunke.rpa.uni.UiObject v9_12 = com.yunke.rpa.uni.BySelector.Q(v10_12.q("TextView").n0("标签"), 0, 1, 0);
                                                    int v11_7 = v22_0.n();
                                                    if (v9_12 == null) {
                                                        v13_24 = 0;
                                                    } else {
                                                        v13_24 = 1;
                                                    }
                                                    int v11_8;
                                                    long v14_24 = new StringBuilder();
                                                    v14_24.append("sendMsgWework detailsLabelNode=");
                                                    v14_24.append(v13_24);
                                                    com.yunke.util.j.a(v11_7, v14_24.toString());
                                                    if (v9_12 == null) {
                                                        v11_8 = 0;
                                                    } else {
                                                        v11_8 = v9_12.u0();
                                                    }
                                                    String v10_13;
                                                    if (v11_8 == 0) {
                                                        v10_13 = "";
                                                    } else {
                                                        com.yunke.rpa.uni.UiObject v9_13 = v9_12.u0();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v9_13);
                                                        com.yunke.rpa.uni.UiObject v9_14 = v9_13.I(v10_12.q("TextView"));
                                                        String v10_16 = new java.util.ArrayList();
                                                        if (!v9_14.isEmpty()) {
                                                            int v11_10 = v9_14.size();
                                                            StringBuilder v13_26 = 0;
                                                            while (v13_26 < v11_10) {
                                                                long v14_36 = ((com.yunke.rpa.uni.UiObject) v9_14.get(v13_26)).Q0();
                                                                if ((v14_36.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v14_36, "标签"))) {
                                                                    v10_16.add(v14_36);
                                                                }
                                                                v13_26++;
                                                            }
                                                        }
                                                        com.yunke.rpa.uni.UiObject v9_16 = com.yunke.helper.script.Script.a.n();
                                                        com.yunke.rpa.api.By v22_1 = v10_16;
                                                        String v10_17 = kotlin.collections.CollectionsKt.joinToString$default(v22_1, ",", 0, 0, 0, 0, 0, 62, 0);
                                                        int v11_12 = new StringBuilder();
                                                        v11_12.append("sendMsgWework detailsLabelabelArray=");
                                                        v11_12.append(v10_17);
                                                        com.yunke.util.j.a(v9_16, v11_12.toString());
                                                        v10_13 = kotlin.collections.CollectionsKt.joinToString$default(v22_1, ",", 0, 0, 0, 0, 0, 62, 0);
                                                    }
                                                    v5_8.setNickname(v8_11);
                                                    v5_8.setAddTime(v1_9);
                                                    v5_8.setLabels(v10_13);
                                                    com.yunke.rpa.uni.UiObject v1_18 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                    com.yunke.rpa.uni.UiObject v9_18 = new StringBuilder();
                                                    v9_18.append("准备发送联系人「");
                                                    v9_18.append(v8_11);
                                                    v9_18.append("」");
                                                    v1_18.f(v9_18.toString());
                                                    com.yunke.rpa.uni.UiObject v1_19 = com.yunke.rpa.api.By.a;
                                                    com.yunke.rpa.uni.UiObject v8_16 = com.yunke.rpa.uni.BySelector.Q(v1_19.q("TextView").n0("发消息"), 0, 1, 0);
                                                    if (v8_16 != null) {
                                                        com.yunke.rpa.uni.UiObject v9_3 = v8_16;
                                                    } else {
                                                        com.yunke.rpa.api.By v22_2 = v1_19;
                                                        com.yunke.rpa.uni.UiObject v1_22 = com.yunke.rpa.uni.BySelector.Q(v1_19.q("TextView").n0("设置备注和描述"), 0, 1, 0);
                                                        if (v1_22 == null) {
                                                        } else {
                                                            int v11_15;
                                                            v22_2.H0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -200), (com.blankj.utilcode.util.g1.d() / 2), v1_22.l().top, 1300, 0, 1);
                                                            com.yunke.rpa.uni.UiObject v1_25 = v22_2;
                                                            v1_25.P0(1000);
                                                            v8_16 = com.yunke.rpa.uni.BySelector.Q(v1_25.q("TextView").n0("发消息"), 0, 1, 0);
                                                            com.yunke.rpa.uni.UiObject v1_28 = com.yunke.rpa.uni.BySelector.Q(v1_25.q("TextView").n0("查看历史消息"), 0, 1, 0);
                                                            String v10_25 = com.yunke.helper.script.Script.a.n();
                                                            if (v1_28 == null) {
                                                                v11_15 = 0;
                                                            } else {
                                                                v11_15 = 1;
                                                            }
                                                            StringBuilder v13_30 = new StringBuilder();
                                                            v13_30.append("sendMsgWework historyMsgNode=");
                                                            v13_30.append(v11_15);
                                                            com.yunke.util.j.a(v10_25, v13_30.toString());
                                                            if (v1_28 == null) {
                                                            } else {
                                                                v5_8.setContactState(1);
                                                                v9_3 = v1_28;
                                                            }
                                                        }
                                                    }
                                                    v13_2 = v21_0;
                                                    String v10_26;
                                                    com.yunke.rpa.uni.UiObject v1_29 = com.yunke.helper.script.Script.a;
                                                    com.yunke.rpa.uni.UiObject v8_22 = v1_29.n();
                                                    if (v9_3 == null) {
                                                        v10_26 = 0;
                                                    } else {
                                                        v10_26 = 1;
                                                    }
                                                    com.yunke.rpa.uni.UiObject v1_30;
                                                    int v11_17 = v20_0.size();
                                                    long v14_28 = new StringBuilder();
                                                    v14_28.append("sendMsgWework sendMsgTvNode!=null ");
                                                    v14_28.append(v10_26);
                                                    v14_28.append(" forIndex=");
                                                    v14_28.append(v13_2);
                                                    v14_28.append(" size=");
                                                    v14_28.append(v11_17);
                                                    com.yunke.util.j.a(v8_22, v14_28.toString());
                                                    if (v13_2 < (v20_0.size() - 1)) {
                                                        String v16_0 = v1_29;
                                                        v1_30 = 1;
                                                        if (v9_3 == null) {
                                                            com.yunke.rpa.uni.UiObject v8_25 = v16_0.n();
                                                            com.yunke.rpa.uni.UiObject v9_24 = new StringBuilder();
                                                            v9_24.append("sendMsgWework sendMsgTvNode searchType=");
                                                            v9_24.append(v4_5);
                                                            com.yunke.util.j.a(v8_25, v9_24.toString());
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject v1_31 = v16_0.n();
                                                            String v2_1 = v9_3.s();
                                                            StringBuilder v3_2 = new StringBuilder();
                                                            v3_2.append("sendMsgWework sendMsgTvNode click=");
                                                            v3_2.append(v2_1);
                                                            com.yunke.util.j.a(v1_31, v3_2.toString());
                                                            return v5_8;
                                                        }
                                                    } else {
                                                        long v14_31;
                                                        com.yunke.rpa.uni.UiObject v8_27 = com.yunke.rpa.api.By.a;
                                                        int v11_19 = v12_10.N(v8_27.q("TextView").q0("^共(\\d+)个.+").w0(1));
                                                        StringBuilder v13_36 = v1_29.n();
                                                        if (v9_3 == null) {
                                                            v14_31 = 0;
                                                        } else {
                                                            v14_31 = 1;
                                                        }
                                                        String v10_30;
                                                        if (v11_19 == 0) {
                                                            v10_30 = 0;
                                                        } else {
                                                            v10_30 = 1;
                                                        }
                                                        String v16_1 = v1_29;
                                                        com.yunke.rpa.uni.UiObject v1_33 = new StringBuilder();
                                                        v1_33.append("sendMsgWework sendMsgTvNode!=null ");
                                                        v1_33.append(v14_31);
                                                        v1_33.append("  countNode!=null ");
                                                        v1_33.append(v10_30);
                                                        v1_33.append(" ");
                                                        com.yunke.util.j.a(v13_36, v1_33.toString());
                                                        if (v11_19 != 0) {
                                                            if (v9_3 == null) {
                                                                com.yunke.util.j.a(v16_1.n(), "sendMsgWework sendMsgTvNode  searchType=2");
                                                                if (v4_5 == 1) {
                                                                    v5_8.setCurrentLabelState(3);
                                                                } else {
                                                                    if (v4_5 == 2) {
                                                                        v5_8.setChildLabelState(3);
                                                                    }
                                                                }
                                                                com.yunke.rpa.uni.UiObject v1_39 = v16_1.n();
                                                                String v2_4 = com.blankj.utilcode.util.k0.v(v5_8);
                                                                StringBuilder v3_5 = new StringBuilder();
                                                                v3_5.append("sendMsgWework sendMsgTvNode  searchType=2 ");
                                                                v3_5.append(v2_4);
                                                                com.yunke.util.j.a(v1_39, v3_5.toString());
                                                                return v5_8;
                                                            } else {
                                                                String v2_6 = v16_1.n();
                                                                StringBuilder v3_6 = v9_3.s();
                                                                StringBuilder v6_1 = new StringBuilder();
                                                                v6_1.append("sendMsgWework sendMsgTvNode  click=");
                                                                v6_1.append(v3_6);
                                                                com.yunke.util.j.a(v2_6, v6_1.toString());
                                                                if (v4_5 == 1) {
                                                                    v5_8.setCurrentLabelState(1);
                                                                    return v5_8;
                                                                } else {
                                                                    if (v4_5 == 2) {
                                                                        v5_8.setChildLabelState(1);
                                                                        return v5_8;
                                                                    } else {
                                                                        return v5_8;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (v9_3 == null) {
                                                                long v19_2 = v8_27;
                                                                v19_2.H0((com.blankj.utilcode.util.g1.d() / 2), (com.blankj.utilcode.util.g1.c() + -200), (com.blankj.utilcode.util.g1.d() / 2), v12_10.l().top, 1300, 0, 1);
                                                                com.yunke.rpa.uni.UiObject v1_45 = v19_2;
                                                                v1_45.P0(1500);
                                                                v1_45.P0(2000);
                                                                v1_30 = 1;
                                                            } else {
                                                                String v2_7 = v16_1.n();
                                                                StringBuilder v3_7 = v9_3.s();
                                                                String v4_4 = new StringBuilder();
                                                                v4_4.append("sendMsgWework sendMsgTvNode  click=");
                                                                v4_4.append(v3_7);
                                                                com.yunke.util.j.a(v2_7, v4_4.toString());
                                                                return v5_8;
                                                            }
                                                        }
                                                    }
                                                    v10_2 = v1_30;
                                                    v8_5 = 0;
                                                    v11_1 = 0;
                                                } else {
                                                    return v18;
                                                }
                                            } else {
                                                String v10_34 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                int v11_21 = new StringBuilder();
                                                v11_21.append("联系人「");
                                                v11_21.append(v8_11);
                                                v11_21.append("」已发送");
                                                v10_34.f(v11_21.toString());
                                            }
                                        }
                                        v13_11 = v18;
                                    }
                                    v13_2 = v9_2;
                                    v11_1 = v18;
                                    v9_2++;
                                    v8_2 = v19_0;
                                }
                                v20_0 = v1_3;
                                v9_3 = 0;
                            } else {
                                return v11_1;
                            }
                        } else {
                            return v11_1;
                        }
                    } while(v4_5 != 2);
                }
                return v5_8;
            } else {
                com.yunke.rpa.uni.UiObject v1_47 = v1_16.n();
                String v2_9 = new StringBuilder();
                v2_9.append("sendMsgWework weworkScriptModel=");
                v2_9.append(v5_8);
                v2_9.append(" label校验失败");
                com.yunke.util.j.a(v1_47, v2_9.toString());
                return 0;
            }
        } else {
            String v2_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v3_11 = new StringBuilder();
            v3_11.append("未找到");
            v3_11.append(p33);
            v3_11.append("列表");
            v2_12.g(v3_11.toString());
            return 0;
        }
    }

    private final boolean g(String p19, int p20)
    {
        String v9_4;
        String v0_0 = com.yunke.rpa.api.By.a;
        String v1_11 = com.yunke.rpa.uni.BySelector.Q(v0_0.X(p19), 0, 1, 0);
        int v6_5 = com.yunke.helper.script.Script.a;
        int v7_0 = v6_5.n();
        if (v1_11 == null) {
            v9_4 = 0;
        } else {
            v9_4 = 1;
        }
        String v10_5;
        if (v1_11 == null) {
            v10_5 = 0;
        } else {
            v10_5 = v1_11.l();
        }
        StringBuilder v11_6 = new StringBuilder();
        v11_6.append("sendMsgWework weworkMsgActivity moreNode!=null ");
        v11_6.append(v9_4);
        v11_6.append("  bounds=");
        v11_6.append(v10_5);
        com.yunke.util.j.a(v7_0, v11_6.toString());
        if (v1_11 != null) {
            String v13_0;
            int v7_5 = v6_5.n();
            String v1_9 = v1_11.s();
            String v9_16 = new StringBuilder();
            v9_16.append("sendMsgWework weworkMsgActivity moreNode!=null click ");
            v9_16.append(v1_9);
            v9_16.append(" ");
            com.yunke.util.j.a(v7_5, v9_16.toString());
            Thread.sleep(1500);
            StringBuilder v11_11 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("GridView"), 0, 1, 0);
            StringBuilder v12_7 = v6_5.n();
            if (v11_11 == null) {
                v13_0 = 0;
            } else {
                v13_0 = 1;
            }
            String v14_11 = new StringBuilder();
            v14_11.append("sendMsgWework weworkMsgActivity gvNode!=null");
            v14_11.append(v13_0);
            v14_11.append(" ");
            com.yunke.util.j.a(v12_7, v14_11.toString());
            if (v11_11 != null) {
                String v14_12;
                StringBuilder v11_12 = v11_11.N(v0_0.R0("图片").m("TextView"));
                StringBuilder v12_11 = v6_5.n();
                if (v11_12 == null) {
                    v14_12 = 0;
                } else {
                    v14_12 = 1;
                }
                long v8_20;
                int v15_8 = new StringBuilder();
                v15_8.append("sendMsgWework weworkMsgActivity imgNode!=null  ");
                v15_8.append(v14_12);
                v15_8.append(" ");
                com.yunke.util.j.a(v12_11, v15_8.toString());
                if (v11_12 == null) {
                    v8_20 = 0;
                } else {
                    v8_20 = v11_12.u0();
                }
                if (v8_20 != 0) {
                    StringBuilder v11_0;
                    long v8_21 = v6_5.n();
                    StringBuilder v11_13 = v11_12.u0();
                    if (v11_13 == null) {
                        v11_0 = 0;
                    } else {
                        v11_0 = Boolean.valueOf(v11_13.s());
                    }
                    StringBuilder v12_1 = new StringBuilder();
                    v12_1.append("sendMsgWework weworkMsgActivity imgNode click  ");
                    v12_1.append(v11_0);
                    v12_1.append(" ");
                    com.yunke.util.j.a(v8_21, v12_1.toString());
                    Thread.sleep(2000);
                    long v8_0 = this.k();
                    String v14_1 = v6_5.n();
                    int v15_1 = new StringBuilder();
                    v15_1.append("sendMsgWework weworkImgVideoActivity ");
                    v15_1.append(v8_0);
                    v15_1.append(" ");
                    com.yunke.util.j.a(v14_1, v15_1.toString());
                    if (v8_0 == 0) {
                        String v10_1;
                        long v8_3 = v0_0.I("Button", "允许", 3);
                        String v9_3 = v6_5.n();
                        if (v8_3 == 0) {
                            v10_1 = 0;
                        } else {
                            v10_1 = 1;
                        }
                        String v14_3 = new StringBuilder();
                        v14_3.append("sendMsgWework weworkMsgActivity mediaAuthorizeNode!=null  ");
                        v14_3.append(v10_1);
                        v14_3.append(" ");
                        com.yunke.util.j.a(v9_3, v14_3.toString());
                        if (v8_3 != 0) {
                            String v9_5 = v6_5.n();
                            long v8_4 = v8_3.s();
                            String v10_4 = new StringBuilder();
                            v10_4.append("sendMsgWework weworkMsgActivity mediaAuthorizeNode click= ");
                            v10_4.append(v8_4);
                            v10_4.append(" ");
                            com.yunke.util.j.a(v9_5, v10_4.toString());
                            Thread.sleep(2000);
                        } else {
                            return 0;
                        }
                    }
                    int v6_0;
                    long v8_6 = this.k();
                    String v9_6 = v6_5.n();
                    String v10_7 = new StringBuilder();
                    v10_7.append("sendMsgWework weworkImgVideoActivity2 ");
                    v10_7.append(v8_6);
                    v10_7.append(" ");
                    com.yunke.util.j.a(v9_6, v10_7.toString());
                    String v0_2 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("GridView"), 0, 1, 0);
                    String v1_2 = v6_5.n();
                    if (v0_2 == null) {
                        v6_0 = 0;
                    } else {
                        v6_0 = 1;
                    }
                    int v7_2;
                    if (v0_2 == null) {
                        v7_2 = 0;
                    } else {
                        int v7_1 = v0_2.q();
                        if (v7_1 == 0) {
                        } else {
                            v7_2 = Integer.valueOf(v7_1.size());
                        }
                    }
                    long v8_8 = new StringBuilder();
                    v8_8.append("sendMsgWework weworkMsgActivity imgVideoGvNode!=null ");
                    v8_8.append(v6_0);
                    v8_8.append(" size=");
                    v8_8.append(v7_2);
                    com.yunke.util.j.a(v1_2, v8_8.toString());
                    if (v0_2 != null) {
                        String v1_4 = v0_2.q().size();
                        int v6_3 = 1;
                        while ((v6_3 < v1_4) && (v6_3 <= p20)) {
                            long v8_11 = ((com.yunke.rpa.uni.UiObject) v0_2.q().get(v6_3));
                            if (v8_11 != 0) {
                                String v10_10;
                                long v8_12 = v8_11.N(com.yunke.rpa.api.By.a.n(v8_11.l().left, v8_11.l().top, v8_11.l().right, (v8_11.l().top + (v8_11.l().height() / 2))).m("TextView"));
                                String v9_13 = com.yunke.helper.script.Script.a.n();
                                if (v8_12 == 0) {
                                    v10_10 = 0;
                                } else {
                                    v10_10 = 1;
                                }
                                StringBuilder v11_9;
                                if (v8_12 == 0) {
                                    v11_9 = 0;
                                } else {
                                    v11_9 = v8_12.l();
                                }
                                long v8_14;
                                if (v8_12 == 0) {
                                    v8_14 = 0;
                                } else {
                                    long v8_13 = v8_12.u0();
                                    if (v8_13 == 0) {
                                    } else {
                                        v8_14 = Boolean.valueOf(v8_13.s());
                                    }
                                }
                                StringBuilder v12_6 = new StringBuilder();
                                v12_6.append("sendMsgWework weworkMsgActivity imgVideoGvNode index");
                                v12_6.append(v6_3);
                                v12_6.append(" tvNode!=null ");
                                v12_6.append(v10_10);
                                v12_6.append("  bound=");
                                v12_6.append(v11_9);
                                v12_6.append(" click=");
                                v12_6.append(v8_14);
                                com.yunke.util.j.a(v9_13, v12_6.toString());
                                Thread.sleep(500);
                            }
                            v6_3++;
                        }
                        String v3_0;
                        String v0_6 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("TextView").o0("发送"), 0, 1, 0);
                        String v1_6 = com.yunke.helper.script.Script.a;
                        String v2_0 = v1_6.n();
                        if (v0_6 == null) {
                            v3_0 = 0;
                        } else {
                            v3_0 = 1;
                        }
                        StringBuilder v5_1 = new StringBuilder();
                        v5_1.append("sendMsgWework weworkMsgActivity sendTvNode!=null ");
                        v5_1.append(v3_0);
                        com.yunke.util.j.a(v2_0, v5_1.toString());
                        if (v0_6 != null) {
                            v0_6.q0();
                            com.yunke.util.j.a(v1_6.n(), "sendMsgWework weworkMsgActivity sendTvNode oldClicks");
                            Thread.sleep(1500);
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
        } else {
            return 0;
        }
    }

    private final boolean h(com.yunke.repository.model.WeworkScriptModel p21, String p22)
    {
        int v17;
        String v1_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        int v2_28 = p21.getNickname();
        String v3_7 = new StringBuilder();
        v3_7.append("进入联系人「");
        v3_7.append(v2_28);
        v3_7.append("」会话界面");
        v1_16.f(v3_7.toString());
        String v1_1 = com.yunke.helper.script.Script.a;
        int v2_2 = v1_1.n();
        String v3_1 = new StringBuilder();
        v3_1.append("sendMsgWework 进入联系人 ");
        v3_1.append(p21);
        com.yunke.util.j.a(v2_2, v3_1.toString());
        if (p21.getContactState() != 1) {
            String v8_6;
            int v2_10 = com.yunke.rpa.api.By.a;
            StringBuilder v5_18 = v2_10.q("android.widget.TextView").q0("^按住.*说话$").P(1000);
            String v6_10 = v1_1.n();
            if (v5_18 != null) {
                v8_6 = 0;
            } else {
                v8_6 = 1;
            }
            String[] v9_6 = new StringBuilder();
            v9_6.append("sendMsgWework Text 按住说话==null ");
            v9_6.append(v8_6);
            v9_6.append("  ");
            com.yunke.util.j.a(v6_10, v9_6.toString());
            if (v5_18 == null) {
                int v12_10;
                v5_18 = v2_10.q("EditText").P(500);
                int v11_13 = v1_1.n();
                if (v5_18 != null) {
                    v12_10 = 0;
                } else {
                    v12_10 = 1;
                }
                int v13_16 = new StringBuilder();
                v13_16.append("sendMsgWework msgNode =");
                v13_16.append(v12_10);
                v13_16.append("  ");
                com.yunke.util.j.a(v11_13, v13_16.toString());
            }
            if (v5_18 != null) {
                int v11_0;
                int v11_14 = v5_18.u0();
                if (v11_14 == 0) {
                    v11_0 = 0;
                } else {
                    v11_0 = v11_14.I(v2_10.q("ImageView").r(1));
                }
                int v15_5;
                String v14_13 = v1_1.n();
                if (v11_0 == 0) {
                    v15_5 = 0;
                } else {
                    v15_5 = Integer.valueOf(v11_0.size());
                }
                int v16_0;
                String[] v9_0 = new StringBuilder();
                v9_0.append("sendMsgWework weworkMsgActivity ivArrayNode size=");
                v9_0.append(v15_5);
                v9_0.append(" ---} ");
                com.yunke.util.j.a(v14_13, v9_0.toString());
                if ((v11_0 != 0) && (!v11_0.isEmpty())) {
                    v16_0 = 0;
                } else {
                    int v10_3 = v5_18.u0();
                    if (v10_3 == 0) {
                        v11_0 = 0;
                    } else {
                        int v10_4 = v10_3.u0();
                        if (v10_4 == 0) {
                        } else {
                            v11_0 = v10_4.I(v2_10.q("ImageView").r(1));
                        }
                    }
                    String v14_0;
                    int v10_6 = v1_1.n();
                    if (v11_0 == 0) {
                        v14_0 = 0;
                    } else {
                        v14_0 = Integer.valueOf(v11_0.size());
                    }
                    int v15_1;
                    int v15_0 = v5_18.u0();
                    if (v15_0 == 0) {
                        v15_1 = 0;
                    } else {
                        v15_1 = v15_0.u0();
                    }
                    int v13_1 = new StringBuilder();
                    v16_0 = 0;
                    v13_1.append("sendMsgWework weworkMsgActivity ivArrayNode2 size=");
                    v13_1.append(v14_0);
                    v13_1.append(" ----");
                    v13_1.append(v15_1);
                    v13_1.append(" ");
                    com.yunke.util.j.a(v10_6, v13_1.toString());
                }
                if ((v11_0 == 0) || (v11_0.isEmpty())) {
                    String v7_7;
                    String v7_4 = v5_18.u0();
                    if (v7_4 == null) {
                        v7_7 = 0;
                    } else {
                        String v7_5 = v7_4.u0();
                        if (v7_5 == null) {
                        } else {
                            String v7_6 = v7_5.u0();
                            if (v7_6 == null) {
                            } else {
                                v7_7 = v7_6.I(v2_10.q("ImageView").r(1));
                            }
                        }
                    }
                    int v11_3;
                    int v10_9 = v1_1.n();
                    if (v7_7 == null) {
                        v11_3 = 0;
                    } else {
                        v11_3 = Integer.valueOf(v7_7.size());
                    }
                    int v13_3 = new StringBuilder();
                    v13_3.append("sendMsgWework weworkMsgActivity ivArrayNode3 size=");
                    v13_3.append(v11_3);
                    v13_3.append(" --- ");
                    com.yunke.util.j.a(v10_9, v13_3.toString());
                    v11_0 = v7_7;
                }
                if (v11_0 != 0) {
                    StringBuilder v5_0 = v5_18.l();
                    int v13_4 = v16_0;
                    int v2_5 = com.yunke.rpa.uni.BySelector.G(v2_10.n(v13_4, v5_0.top, com.blankj.utilcode.util.g1.i(), v5_0.bottom).m("ImageView"), v13_4, 1, 0);
                    if (v2_5 != 0) {
                        String v1_2 = v1_1.n();
                        int v2_6 = v2_5.size();
                        StringBuilder v5_4 = new StringBuilder();
                        v5_4.append("sendMsgWework weworkMsgActivity ww size=");
                        v5_4.append(v2_6);
                        v5_4.append("  ");
                        com.yunke.util.j.a(v1_2, v5_4.toString());
                    }
                    if (v11_0.size() == 3) {
                        String v1_4 = v11_0.size();
                        StringBuilder v5_5 = 0;
                        while (v5_5 < v1_4) {
                            String v7_19 = com.yunke.helper.script.Script.a.n();
                            int v10_24 = ((com.yunke.rpa.uni.UiObject) v11_0.get(v5_5)).r();
                            int v13_14 = ((com.yunke.rpa.uni.UiObject) v11_0.get(v5_5)).R();
                            String v14_9 = new StringBuilder();
                            v14_9.append("sendMsgWework weworkMsgActivity class=");
                            v14_9.append(v10_24);
                            v14_9.append("  ");
                            v14_9.append(v13_14);
                            com.yunke.util.j.a(v7_19, v14_9.toString());
                            v5_5++;
                        }
                        String v1_8 = String.valueOf(((com.yunke.rpa.uni.UiObject) v11_0.get(0)).R());
                        ((com.yunke.rpa.uni.UiObject) v11_0.get(1)).R();
                        String v7_13 = String.valueOf(((com.yunke.rpa.uni.UiObject) v11_0.get(2)).R());
                        String v8_0 = com.yunke.rpa.api.By.a;
                        if (v8_0.q("EditText").P(500) == null) {
                            int v11_7;
                            String v1_10 = com.yunke.rpa.uni.BySelector.Q(v8_0.q("ImageView").V(v1_8), 0, 1, 0);
                            int v10_16 = com.yunke.helper.script.Script.a.n();
                            if (v1_10 == null) {
                                v11_7 = 0;
                            } else {
                                v11_7 = 1;
                            }
                            String v1_11;
                            if (v1_10 == null) {
                                v1_11 = 0;
                            } else {
                                v1_11 = Boolean.valueOf(v1_10.s());
                            }
                            int v12_2 = new StringBuilder();
                            v12_2.append("sendMsgWework weworkMsgActivity keyboardNode=");
                            v12_2.append(v11_7);
                            v12_2.append("  click=");
                            v12_2.append(v1_11);
                            com.yunke.util.j.a(v10_16, v12_2.toString());
                        }
                        int v12_4;
                        Thread.sleep(1500);
                        String v1_15 = com.blankj.utilcode.util.n0.k(p22, "type");
                        if (android.text.TextUtils.isEmpty(p22)) {
                            v12_4 = 0;
                        } else {
                            v12_4 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p22, com.yunke.common.net.entity.TaskEntity));
                            if ((v12_4 != 0) && (v12_4.isMaterialSource())) {
                                v1_15 = v12_4.getShowTaskType();
                            }
                        }
                        String v14_4;
                        if (v1_15 == 1) {
                            v14_4 = com.blankj.utilcode.util.n0.w(p22, "content").toString();
                        } else {
                            if (v1_15 == 2) {
                                v14_4 = com.blankj.utilcode.util.n0.w(p22, "remark").toString();
                            } else {
                                if (v1_15 == 3) {
                                    v14_4 = com.blankj.utilcode.util.n0.w(p22, "remark").toString();
                                } else {
                                    v14_4 = "";
                                }
                            }
                        }
                        int v2_11;
                        v17 = 1;
                        if (v14_4.length() <= 0) {
                            v2_11 = 2;
                        } else {
                            int v15_3;
                            String v6_1 = v8_0.q("EditText").P(500);
                            int v10_19 = com.yunke.helper.script.Script.a;
                            int v11_9 = v10_19.n();
                            if (v6_1 == null) {
                                v15_3 = 0;
                            } else {
                                v15_3 = 1;
                            }
                            int v2_13 = new StringBuilder();
                            v2_13.append("sendMsgWework weworkMsgActivity editNode=");
                            v2_13.append(v15_3);
                            v2_13.append(" ");
                            com.yunke.util.j.a(v11_9, v2_13.toString());
                            if (v6_1 != null) {
                                String v6_4;
                                int v2_15 = v10_19.n();
                                StringBuilder v5_11 = v6_1.J0(v14_4);
                                String v6_3 = new StringBuilder();
                                v6_3.append("sendMsgWework weworkMsgActivity editNode setText=");
                                v6_3.append(v5_11);
                                v6_3.append(" ");
                                com.yunke.util.j.a(v2_15, v6_3.toString());
                                v8_0.P0(2500);
                                int v2_19 = v8_0.q("Button").n0("发送").P(500);
                                StringBuilder v5_16 = v10_19.n();
                                if (v2_19 == 0) {
                                    v6_4 = 0;
                                } else {
                                    v6_4 = 1;
                                }
                                String v8_3 = new StringBuilder();
                                v8_3.append("sendMsgWework weworkMsgActivity sendNode=");
                                v8_3.append(v6_4);
                                v8_3.append(" ");
                                com.yunke.util.j.a(v5_16, v8_3.toString());
                                if (v2_19 != 0) {
                                    StringBuilder v5_17 = v10_19.n();
                                    int v2_20 = v2_19.s();
                                    String v6_7 = new StringBuilder();
                                    v6_7.append("sendMsgWework weworkMsgActivity sendNode click=");
                                    v6_7.append(v2_20);
                                    v6_7.append(" ");
                                    com.yunke.util.j.a(v5_17, v6_7.toString());
                                    Thread.sleep(1500);
                                    int v2_23 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    StringBuilder v5_19 = p21.getNickname();
                                    String v6_9 = new StringBuilder();
                                    v6_9.append("联系人「");
                                    v6_9.append(v5_19);
                                    v6_9.append("」发送文本消息完成");
                                    v2_23.f(v6_9.toString());
                                    v2_11 = 2;
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        }
                        if ((v1_15 == v2_11) || (v1_15 == 3)) {
                            int v2_26 = new java.util.ArrayList();
                            if ((v12_4 == 0) || (!v12_4.isMaterialSource())) {
                                String v8_5 = com.blankj.utilcode.util.n0.w(p22, "content");
                                if ((v8_5 != null) && (v8_5.length() != 0)) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "imgStr");
                                    if (!kotlin.text.StringsKt.contains$default(v8_5, ",", 0, 2, 0)) {
                                        v2_26.add(v8_5);
                                    } else {
                                        StringBuilder v5_24 = new String[0];
                                        kotlin.collections.CollectionsKt.addAll(v2_26, kotlin.text.StringsKt.split$default(v8_5, new String[] {","}), 0, 0, 6, 0).toArray(v5_24));
                                    }
                                }
                            } else {
                                Object[] v0_8 = v12_4.getMaterial().getMsgs().iterator();
                                while (v0_8.hasNext()) {
                                    StringBuilder v5_30 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_8.next()).getPics();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_30, "item.pics");
                                    v2_26.addAll(v5_30);
                                }
                            }
                            if (v2_26.size() > 0) {
                                String v1_17;
                                this.g(v7_13, v2_26.size());
                                Object[] v0_12 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                String v4_2 = p21.getNickname();
                                if (v1_15 != 2) {
                                    v1_17 = "视频";
                                } else {
                                    v1_17 = "图片";
                                }
                                StringBuilder v5_27 = new StringBuilder();
                                v5_27.append("联系人「");
                                v5_27.append(v4_2);
                                v5_27.append("」发送");
                                v5_27.append(v1_17);
                                v5_27.append("消息完成");
                                v0_12.f(v5_27.toString());
                            }
                        }
                        com.yunke.rpa.api.By.a.f();
                    } else {
                        return 0;
                    }
                } else {
                    return v16_0;
                }
            } else {
                return 0;
            }
        } else {
            Object[] v0_14 = com.yunke.rpa.api.By.a;
            v0_14.P0(2000);
            com.yunke.util.j.a(v1_1.n(), "sendMsgWework 进入联系人 返回");
            v0_14.f();
            v0_14.P0(1000);
            v17 = 1;
        }
        return v17;
    }

    public static synthetic boolean j(com.yunke.helper.script.WeworkScript p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = "";
        }
        return p0.i(p1);
    }

    private final boolean k()
    {
        String v5_0;
        com.yunke.rpa.uni.UiObject v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("图片和视频").k(1), 0, 1, 0);
        com.yunke.rpa.uni.UiObject v7_2 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("GridView"), 0, 1, 0);
        com.yunke.rpa.uni.UiObject v0_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").n0("发送"), 0, 1, 0);
        String v1_3 = com.yunke.helper.script.Script.a.n();
        if (v2_0 != null) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        int v6_1;
        if (v7_2 == null) {
            v6_1 = 0;
        } else {
            v6_1 = 1;
        }
        int v8;
        if (v0_3 == null) {
            v8 = 0;
        } else {
            v8 = 1;
        }
        StringBuilder v9_1 = new StringBuilder();
        v9_1.append("sendMsgWework weworkImgVideoActivity imgAndVideoNode=");
        v9_1.append(v5_0);
        v9_1.append(" gvNode=");
        v9_1.append(v6_1);
        v9_1.append(" sendNode=");
        v9_1.append(v8);
        com.yunke.util.j.a(v1_3, v9_1.toString());
        if ((v2_0 != null) || ((v7_2 == null) || (v0_3 == null))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean i(String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "taskConfig");
        String v2_2 = new java.util.ArrayList();
        String v3_1 = com.blankj.utilcode.util.n0.w(p23, "taskKey");
        String v4_0 = com.blankj.utilcode.util.n0.k(p23, "searchType");
        int v5_4 = com.yunke.helper.script.Script.a;
        int v6_0 = v5_4.n();
        String v7_1 = new StringBuilder();
        v7_1.append("sendMsgWeworkByLabel taskConfig=");
        v7_1.append(p23);
        com.yunke.util.j.a(v6_0, v7_1.toString());
        if (p23.length() != 0) {
            int v16_0;
            int v11_6;
            String v9_15 = com.blankj.utilcode.util.n0.w(p23, "condition");
            int v6_4 = new java.util.ArrayList();
            String v10_11 = v5_4.n();
            int v11_1 = new StringBuilder();
            v11_1.append("sendMsgWework wework labelConfig=");
            v11_1.append(v9_15);
            com.yunke.util.j.a(v10_11, v11_1.toString());
            if ((v9_15 != null) && ((v9_15.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_15, "null")))) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_15, "labelConfig");
                if (!kotlin.text.StringsKt.contains$default(v9_15, ",", 0, 2, 0)) {
                    v16_0 = v5_4;
                    int v5 = 1;
                    v6_4.add(v9_15);
                } else {
                    v16_0 = v5_4;
                    int v15 = 0;
                    int v11_5 = new String[0];
                    kotlin.collections.CollectionsKt.addAll(v6_4, kotlin.text.StringsKt.split$default(v9_15, new String[] {","}), 0, 0, 6, 0).toArray(v11_5));
                }
                v6_4.get(0);
                v11_6 = 2;
            } else {
                v16_0 = v5_4;
                v11_6 = 1;
            }
            String v10_24 = v16_0.n();
            StringBuilder v12_20 = com.blankj.utilcode.util.k0.v(v6_4);
            int v13_13 = new StringBuilder();
            v13_13.append("sendMsgWework wework labels=");
            v13_13.append(v12_20);
            com.yunke.util.j.a(v10_24, v13_13.toString());
            String v10_0 = "task_execute_state";
            StringBuilder v12_1 = com.blankj.utilcode.util.f1.k("task_execute_state").q(v3_1);
            int v13_0 = v16_0.n();
            int v14_1 = new StringBuilder();
            v14_1.append("sendMsgWeworkByLabel historyConfig=");
            v14_1.append(v12_1);
            com.yunke.util.j.a(v13_0, v14_1.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "historyConfig");
            if (v12_1.length() > 0) {
                int v5_8 = ((java.util.List) com.blankj.utilcode.util.k0.i(v12_1, com.blankj.utilcode.util.k0.n(com.yunke.repository.model.WeworkScriptModel)));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "historyList");
                if (!v5_8.isEmpty()) {
                    v2_2.addAll(v5_8);
                }
            }
            if (com.blankj.utilcode.util.h.R("com.tencent.wework")) {
                StringBuilder v12_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                v12_5.a().f("启动企业微信中...");
                int v13_2 = v16_0.n();
                com.blankj.utilcode.util.h.Z("com.tencent.wework");
                int v14_4 = new StringBuilder();
                v14_4.append("sendMsgWework wework=");
                v14_4.append(kotlin.Unit.INSTANCE);
                v14_4.append(" labelConfig=");
                v14_4.append(v9_15);
                v14_4.append(" currentLabel=");
                com.yunke.util.j.a(v13_2, v14_4.toString());
                if (this.b()) {
                    v12_5.a().f("进入首页...");
                    int v5_16 = 0;
                    String v9_1 = 0;
                    while(true) {
                        int v8_2;
                        Thread.sleep(2000);
                        StringBuilder v12_7 = com.yunke.rpa.api.By.a;
                        int v18 = v9_1;
                        int v19 = v5_16;
                        int v14_7 = com.yunke.rpa.uni.BySelector.Q(v12_7.q("TextView").n0("通讯录"), 0, 1, 0);
                        int v5_18 = com.yunke.helper.script.Script.a;
                        int v15_3 = v5_18.n();
                        if (v14_7 == 0) {
                            v8_2 = 0;
                        } else {
                            v8_2 = 1;
                        }
                        String v9_2;
                        if (v14_7 == 0) {
                            v9_2 = 0;
                        } else {
                            v9_2 = v14_7.u0();
                        }
                        String v9_3;
                        if (v9_2 == null) {
                            v9_3 = 0;
                        } else {
                            v9_3 = 1;
                        }
                        com.yunke.helper.script.Script v20 = v5_18;
                        int v5_20 = new StringBuilder();
                        Object[] v21 = v10_0;
                        v5_20.append("sendMsgWework contactsNode!=null ");
                        v5_20.append(v8_2);
                        v5_20.append("  parent=");
                        v5_20.append(v9_3);
                        com.yunke.util.j.a(v15_3, v5_20.toString());
                        if (v14_7 != 0) {
                            String v9_5;
                            v14_7.q0();
                            Thread.sleep(1000);
                            int v5_24 = com.yunke.rpa.uni.BySelector.Q(v12_7.q("androidx.recyclerview.widget.RecyclerView"), 0, 1, 0);
                            int v8_6 = v20.n();
                            if (v5_24 == 0) {
                                v9_5 = 0;
                            } else {
                                v9_5 = 1;
                            }
                            String v10_3 = new StringBuilder();
                            v10_3.append("sendMsgWework contactsRvNode!=null ");
                            v10_3.append(v9_5);
                            com.yunke.util.j.a(v8_6, v10_3.toString());
                            if (v5_24 == 0) {
                                break;
                            }
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("找到通讯录列表");
                            int v5_25 = v5_24.I(v12_7.q("android.view.ViewGroup").r(1));
                            int v8_12 = v20.n();
                            String v9_9 = v5_25.size();
                            String v10_5 = new StringBuilder();
                            v10_5.append("sendMsgWework vgArrayNode!=size ");
                            v10_5.append(v9_9);
                            com.yunke.util.j.a(v8_12, v10_5.toString());
                            if (v5_25.isEmpty()) {
                                v5_16 = v19;
                            } else {
                                int v5_27 = "我的客户";
                                int v8_16 = com.yunke.rpa.uni.BySelector.G(v12_7.R0("我的客户").m("TextView"), 0, 1, 0);
                                if ((v8_16 == 0) || (v8_16.isEmpty())) {
                                    v5_27 = "外部联系人";
                                    v8_16 = com.yunke.rpa.uni.BySelector.G(v12_7.R0("外部联系人").m("TextView"), 0, 1, 0);
                                    com.yunke.util.j.d("---findFriend---外部联系人");
                                }
                                if ((v8_16 != 0) && (!v8_16.isEmpty())) {
                                    String v10_7 = 1;
                                } else {
                                    v5_27 = "我的学员";
                                    v10_7 = 1;
                                    v8_16 = com.yunke.rpa.uni.BySelector.G(v12_7.R0("我的学员").m("TextView"), 0, 1, 0);
                                    com.yunke.util.j.d("---findFriend---我的学员");
                                }
                                if ((v8_16 != 0) && (v8_16.size() >= 2)) {
                                    int v8_24;
                                    int v5_28;
                                    ((com.yunke.rpa.uni.UiObject) v8_16.get(v10_7)).q0();
                                    com.yunke.util.j.d("---findFriend---点击了我的客户");
                                    Thread.sleep(1500);
                                    if (v11_6 != v10_7) {
                                        v8_24 = v18;
                                        v5_28 = this.f(p23, v5_27, ((String) v6_4.get(v8_24)), v2_2);
                                    } else {
                                        v5_28 = this.e(v2_2);
                                        v8_24 = v18;
                                    }
                                    int v14_12;
                                    int v15_9;
                                    String v10_10 = v20.n();
                                    String v9_16 = com.blankj.utilcode.util.k0.v(v5_28);
                                    int v15_8 = new StringBuilder();
                                    v15_8.append("sendMsgWework contacts ");
                                    v15_8.append(v9_16);
                                    v15_8.append("----sendType--");
                                    v15_8.append(v11_6);
                                    com.yunke.util.j.a(v10_10, v15_8.toString());
                                    if (v5_28 == 0) {
                                        v14_12 = v6_4;
                                        v5_16 = v19;
                                        v15_9 = 0;
                                    } else {
                                        String v9_19 = v5_28.getCurrentLabelState();
                                        if (v9_19 == null) {
                                            int v5_31;
                                            v14_12 = v6_4;
                                            if (v11_6 != 1) {
                                                if (v4_0 != 1) {
                                                    int v5_29;
                                                    int v6_5 = v5_28.getChildLabelState();
                                                    if (v6_5 == 0) {
                                                        boolean vtmp134 = v2_2.add(v5_28);
                                                        v5_29 = this.h(v5_28, p23);
                                                        v15_9 = v5_29;
                                                    } else {
                                                        if (v6_5 == 1) {
                                                            boolean vtmp141 = v2_2.add(v5_28);
                                                            v5_29 = this.h(v5_28, p23);
                                                        } else {
                                                            if (v6_5 == 2) {
                                                                v2_2.add(v5_28);
                                                                v15_9 = 1;
                                                            } else {
                                                                if (v6_5 == 3) {
                                                                    v2_2.add(v5_28);
                                                                    v12_7.f();
                                                                    v12_7.P0(1500);
                                                                    v12_7.f();
                                                                    v12_7.P0(1500);
                                                                    v12_7.f();
                                                                    v12_7.P0(1500);
                                                                    v5_29 = 1;
                                                                } else {
                                                                    v5_29 = 0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    v5_16 = v19;
                                                    if (v15_9 != 0) {
                                                        v9_1 = v8_24;
                                                        v6_4 = v14_12;
                                                        v10_0 = v21;
                                                    }
                                                    com.blankj.utilcode.util.f1 v1_5 = v20.n();
                                                    String v4_3 = com.blankj.utilcode.util.k0.v(v2_2);
                                                    int v6_10 = new StringBuilder();
                                                    v6_10.append("sendMsgWework mTaskState=");
                                                    v6_10.append(v5_16);
                                                    v6_10.append(" sendList ");
                                                    v6_10.append(v4_3);
                                                    com.yunke.util.j.a(v1_5, v6_10.toString());
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mTaskKey");
                                                    this.c(v5_16, v3_1, v2_2);
                                                    if (v5_16 != 0) {
                                                        com.blankj.utilcode.util.f1.k(v21).B(v3_1, "");
                                                        return v5_16;
                                                    } else {
                                                        com.blankj.utilcode.util.f1 v1_7 = v20.n();
                                                        String v4_5 = v2_2.size();
                                                        int v6_12 = new StringBuilder();
                                                        v6_12.append("sendMsgWework save sendList ");
                                                        v6_12.append(v4_5);
                                                        com.yunke.util.j.a(v1_7, v6_12.toString());
                                                        if (v2_2.size() > 0) {
                                                            com.blankj.utilcode.util.f1.k(v21).B(v3_1, com.blankj.utilcode.util.k0.v(v2_2));
                                                        }
                                                        return v5_16;
                                                    }
                                                } else {
                                                    v2_2.add(v5_28);
                                                    v5_31 = this.h(v5_28, p23);
                                                }
                                            } else {
                                                v2_2.add(v5_28);
                                                v5_31 = this.h(v5_28, p23);
                                            }
                                            v15_9 = v5_31;
                                        } else {
                                            String v10_13;
                                            if (v9_19 == 1) {
                                                v10_13 = 1;
                                                v15_9 = 0;
                                                if (v11_6 != 1) {
                                                    if (v4_0 == 1) {
                                                        int v5_33;
                                                        v14_12 = v6_4;
                                                        int v6_6 = (v8_24 + 1);
                                                        this.h(v5_28, p23);
                                                        if (v6_6 >= v14_12.size()) {
                                                            v5_33 = 0;
                                                        } else {
                                                            v5_33 = 1;
                                                        }
                                                        String v10_15;
                                                        int v8_25 = v20.n();
                                                        if (v6_6 >= v14_12.size()) {
                                                            v10_15 = 0;
                                                        } else {
                                                            v10_15 = 1;
                                                        }
                                                        StringBuilder v12_10 = new StringBuilder();
                                                        v12_10.append("sendMsgWework currentLabelState=1 searchType=1 labelIndex=");
                                                        v12_10.append(v6_6);
                                                        v12_10.append("  ");
                                                        v12_10.append(v10_15);
                                                        v12_10.append(" ");
                                                        com.yunke.util.j.a(v8_25, v12_10.toString());
                                                        v15_9 = v5_33;
                                                        v8_24 = v6_6;
                                                    } else {
                                                        String v9_23;
                                                        if (v4_0 == 2) {
                                                            int v8_27;
                                                            v12_7.f();
                                                            v14_12 = v6_4;
                                                            v12_7.P0(1500);
                                                            v12_7.f();
                                                            v12_7.P0(1500);
                                                            v12_7.f();
                                                            v12_7.P0(1500);
                                                            int v5_35 = (v8_24 + 1);
                                                            int v6_7 = v20.n();
                                                            if (v5_35 >= v14_12.size()) {
                                                                v8_27 = 0;
                                                            } else {
                                                                v8_27 = 1;
                                                            }
                                                            String v10_18 = new StringBuilder();
                                                            v10_18.append("sendMsgWework currentLabelState=1 searchType=2 labelIndex=");
                                                            v10_18.append(v5_35);
                                                            v10_18.append("  ");
                                                            v10_18.append(v8_27);
                                                            v10_18.append(" ");
                                                            com.yunke.util.j.a(v6_7, v10_18.toString());
                                                            if (v5_35 >= v14_12.size()) {
                                                                v9_23 = v5_35;
                                                                v19 = 1;
                                                            } else {
                                                                v8_24 = v5_35;
                                                                v5_16 = v19;
                                                                int v13 = 2;
                                                                v15_9 = 1;
                                                            }
                                                        } else {
                                                            v14_12 = v6_4;
                                                            v9_23 = v8_24;
                                                        }
                                                        v8_24 = v9_23;
                                                    }
                                                    v5_16 = v19;
                                                } else {
                                                    this.h(v5_28, p23);
                                                    v14_12 = v6_4;
                                                }
                                            } else {
                                                if (v9_19 == 3) {
                                                    if (v11_6 != 1) {
                                                        String v9_26;
                                                        v2_2.add(v5_28);
                                                        v12_7.f();
                                                        v12_7.P0(1500);
                                                        v12_7.f();
                                                        v12_7.P0(1500);
                                                        v12_7.f();
                                                        v12_7.P0(1500);
                                                        int v5_36 = v20.n();
                                                        if (v8_24 >= v6_4.size()) {
                                                            v9_26 = 0;
                                                        } else {
                                                            v9_26 = 1;
                                                        }
                                                        String v10_20 = new StringBuilder();
                                                        v10_20.append("sendMsgWework labelIndex=");
                                                        v10_20.append(v8_24);
                                                        v10_20.append(" ");
                                                        v10_20.append(v9_26);
                                                        v10_20.append(" sendState=");
                                                        v15_9 = 0;
                                                        v10_20.append(0);
                                                        com.yunke.util.j.a(v5_36, v10_20.toString());
                                                        v10_13 = 1;
                                                        if (v4_0 != 1) {
                                                        } else {
                                                            String v9_29 = (v8_24 + 1);
                                                            if (v9_29 >= v6_4.size()) {
                                                                v14_12 = v6_4;
                                                                v8_24 = v9_29;
                                                            } else {
                                                                v14_12 = v6_4;
                                                                v8_24 = v9_29;
                                                                v15_9 = 1;
                                                                v5_16 = v19;
                                                            }
                                                        }
                                                    } else {
                                                        v14_12 = v6_4;
                                                        v5_16 = 1;
                                                        v13 = 2;
                                                    }
                                                } else {
                                                    v2_2.add(v5_28);
                                                    v15_9 = 1;
                                                    v5_16 = v19;
                                                    v14_12 = v6_4;
                                                }
                                            }
                                            v5_16 = v10_13;
                                        }
                                    }
                                }
                            }
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("查找通讯录失败");
                        }
                    }
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("未找到通讯录列表");
                } else {
                    v12_5.a().g("未找到主界面...");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mTaskKey");
                    this.c(0, v3_1, v2_2);
                    return 0;
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("未安装企业微信");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mTaskKey");
                this.c(0, v3_1, v2_2);
                return 0;
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mTaskKey");
            this.c(0, v3_1, v2_2);
            return 0;
        }
    }
}
