package com.yunke.helper.action;
public class ActionSelectSdcardDirAndFindFile2Send implements com.yunke.helper.action.Action {

    public ActionSelectSdcardDirAndFindFile2Send()
    {
        return;
    }

    private void b(String p12)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("filername： ");
        v0_1.append(p12);
        com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", v0_1.toString());
        long v0_9 = com.yunke.rpa.api.By.a;
        String v3_2 = v0_9.q("TextView").n0("手机文件").P(-1);
        if (v3_2 == null) {
            com.yunke.helper.w0.h(1500);
            com.yunke.rpa.uni.UiObject v8_2 = v0_9.q("androidx.appcompat.app.a").E();
            if ((v8_2 != null) && (!v8_2.isEmpty())) {
                v3_2 = ((com.yunke.rpa.uni.UiObject) v8_2.get((v8_2.size() - 1)));
            }
        }
        if (v3_2 != null) {
            v3_2.q0();
            com.yunke.helper.w0.h(1000);
            String v3_9 = v0_9.q("Button").n0("选取").P(-1);
            if (v3_9 != null) {
                v3_9.q0();
                com.yunke.helper.w0.h(1000);
                com.yunke.rpa.uni.UiObject v8_6 = v0_9.q("ImageButton").v("显示根目录").P(-1);
                if (v8_6 == null) {
                    com.yunke.helper.w0.h(1500);
                    v8_6 = v0_9.q("ImageButton").v("显示根目录").P(-1);
                }
                if (v8_6 != null) {
                    v8_6.q0();
                    com.yunke.helper.w0.h(1200);
                    if (!com.yunke.common.net.PrivateDomainAddress.a.b()) {
                        v0_9.q("TextView").n0("最近").P(-1).q0();
                        com.yunke.helper.w0.h(1200);
                        com.yunke.rpa.uni.UiObject v2_2 = v0_9.q("android.widget.CompoundButton").n0("文档").P(-1);
                        if (v2_2 == null) {
                            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "---文档--222");
                            v2_2 = v0_9.q("com.google.android.material.chip.Chip").n0("文档").P(-1);
                        }
                        if (v2_2 == null) {
                            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "---文档--333");
                            v2_2 = v0_9.R0("文档").P(-1);
                        }
                        if (v2_2 != null) {
                            v2_2.q0();
                            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "---文档--444");
                            com.yunke.helper.w0.h(3000);
                        }
                        this.g(p12);
                    } else {
                        this.f();
                        com.yunke.helper.w0.h(1200);
                        this.e("YunKeHelper", 0);
                        com.yunke.helper.w0.h(1200);
                        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
                            com.yunke.helper.w0.h(1200);
                            this.g(p12);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    private void c(String p8, String p9, int p10)
    {
        android.view.accessibility.AccessibilityNodeInfo v1_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        if (com.yunke.helper.util.g.o(com.yunke.helper.a0.n().p().a())) {
            v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_LIST);
        }
        if ((v1_1 == null) || (v1_1.getChildCount() == 0)) {
            com.yunke.helper.w0.h(1000);
            if (!com.yunke.helper.util.g.o(com.yunke.helper.a0.n().p().a())) {
                v1_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
            } else {
                v1_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_LIST);
            }
        }
        String v4_0;
        boolean v0_3 = new StringBuilder();
        v0_3.append("1:");
        int v2_3 = 0;
        if (v1_1 == null) {
            v4_0 = 0;
        } else {
            v4_0 = 1;
        }
        String v4_2;
        v0_3.append(v4_0);
        v0_3.append("2:");
        if (v1_1 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v1_1.getChildCount();
        }
        v0_3.append(v4_2);
        com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", v0_3.toString());
        while ((v1_1 != null) && (v2_3 < v1_1.getChildCount())) {
            com.yunke.helper.w0.h(100);
            boolean v0_10 = com.yunke.helper.accessibility.n.N(v1_1.getChild(v2_3), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_FILE_NAME_TEXT);
            String v5_2 = com.yunke.helper.accessibility.n.g0(v0_10);
            if ((!v0_10) || (!android.text.TextUtils.equals(v5_2, p8))) {
                if (v2_3 == (v1_1.getChildCount() - 1)) {
                    if (!v5_2.equals(p9)) {
                        p9 = v5_2;
                    } else {
                        p10++;
                    }
                }
                v2_3++;
            } else {
                com.yunke.helper.accessibility.n.V0(v0_10);
                com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "------ddddddd");
                return;
            }
        }
        if (p10 < 2) {
            com.yunke.helper.accessibility.n.z0(v1_1);
            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "------滑动11111");
            com.yunke.helper.w0.h(1300);
            this.c(p8, p9, p10);
            return;
        } else {
            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "------无法滑动");
            return;
        }
    }

    private void d(String p6)
    {
        com.yunke.helper.w0.h(2000);
        int v0_5 = com.yunke.rpa.api.By.a.q("android.widget.TextView").E();
        if ((v0_5 != 0) && (v0_5.size() > 0)) {
            int v1_2 = new StringBuilder();
            v1_2.append("uiObjects: ");
            v1_2.append(v0_5.size());
            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", v1_2.toString());
            int v0_2 = v0_5.iterator();
            while (v0_2.hasNext()) {
                int v1_7 = ((com.yunke.rpa.uni.UiObject) v0_2.next());
                if ((v1_7 != 0) && (!android.text.TextUtils.isEmpty(v1_7.Q0()))) {
                    boolean v3_3 = new StringBuilder();
                    v3_3.append("--textView--");
                    v3_3.append(v1_7.Q0());
                    com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", v3_3.toString());
                    if ((p6.equals(v1_7.Q0())) || (p6.startsWith(v1_7.Q0()))) {
                        v1_7.q0();
                        this.i(0, 1, p6);
                        return;
                    }
                }
            }
        }
        com.yunke.helper.task.TaskId.stop("文件异常");
        return;
    }

    private void e(String p10, int p11)
    {
        String v0_2 = com.yunke.helper.accessibility.n.I("androidx.recyclerview.widget.RecyclerView");
        if (v0_2 != null) {
            int v1_1 = 0;
            while (v1_1 < v0_2.getChildCount()) {
                int v2_0 = v0_2.getChild(v1_1);
                if (v2_0 != 0) {
                    int v2_1 = com.yunke.helper.accessibility.n.S(v2_0, p10);
                    if (v2_1 == 0) {
                        com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "---nnnnn----nnnn");
                    } else {
                        com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "找到了这个文件夹");
                        int v6_2 = new android.graphics.Rect();
                        v2_1.getBoundsInScreen(v6_2);
                        int v7_1 = new StringBuilder();
                        v7_1.append("outBounds.top--");
                        v7_1.append(v6_2.top);
                        v7_1.append("--outBounds.bottom---");
                        v7_1.append(v6_2.bottom);
                        v7_1.append("----outBounds.left--");
                        v7_1.append(v6_2.left);
                        com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", v7_1.toString());
                        int v6_6 = new StringBuilder();
                        v6_6.append("---当前位置---");
                        v6_6.append(v1_1);
                        v6_6.append("----总体数量--");
                        v6_6.append(v0_2.getChildCount());
                        com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", v6_6.toString());
                        if ((v0_2.getChildCount() < 20) || (v1_1 < (v0_2.getChildCount() - 2))) {
                            com.yunke.helper.accessibility.n.V0(v2_1);
                            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "找到了这个文件夹，直接退出");
                            return;
                        } else {
                            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "找到了这个文件夹，当前底部在屏幕之外，直接滑动重新找");
                            int v2_8 = com.yunke.common.utils.h.b(com.yunke.helper.a0.n().p().a());
                            com.yunke.helper.accessibility.n.y0((com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), (v2_8 / 2), (com.yunke.common.utils.h.c(com.yunke.helper.a0.n().p().a()) / 2), (v2_8 / 4));
                            p11++;
                            com.yunke.helper.w0.h(1300);
                            this.e(p10, p11);
                        }
                    }
                }
                v1_1++;
            }
            com.yunke.helper.w0.h(1000);
            if (p11 >= 10) {
                com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "当前无法滑动---结束任务");
            } else {
                int v11_1 = (p11 + 1);
                com.yunke.helper.accessibility.n.z0(v0_2);
                com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "--当前可以滑动----");
                com.yunke.helper.w0.h(1300);
                this.e(p10, v11_1);
                return;
            }
        }
        return;
    }

    private void f()
    {
        com.yunke.rpa.uni.UiObject v0_2 = com.yunke.rpa.api.By.a.q("android.widget.ListView").P(-1);
        if (v0_2 != null) {
            int v1_1 = 0;
            while (v1_1 < v0_2.p()) {
                com.yunke.rpa.uni.UiObject v2_1 = v0_2.o(v1_1);
                if ((v2_1 != null) && (v2_1.N(com.yunke.rpa.api.By.a.R0("下载内容").m("android.widget.TextView")) != null)) {
                    com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "找到了下载内容---");
                    int v3_4 = (v1_1 + 2);
                    if (v0_2.p() >= v3_4) {
                        com.yunke.rpa.uni.UiObject v2_5 = v0_2.o(v3_4);
                        if (v2_5 != null) {
                            v2_5.q0();
                            return;
                        }
                    }
                }
                v1_1++;
            }
        }
        return;
    }

    private void g(String p9)
    {
        com.yunke.util.j.d("--findRecyclerViewChild2----");
        com.yunke.rpa.uni.BySelector v0_3 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_1 = v0_3.q("androidx.recyclerview.widget.RecyclerView").P(-1);
        if ((v1_1 != null) && (v1_1.p() <= 0)) {
            v1_1 = v0_3.q("android.widget.GridView").P(-1);
        }
        if (v1_1 == null) {
            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "--findRecyclerViewChild2----33333");
            return;
        } else {
            int v2_1 = new StringBuilder();
            v2_1.append("--findRecyclerViewChild2----11111");
            v2_1.append(v1_1.p());
            com.yunke.util.j.d(v2_1.toString());
            int v3_2 = 0;
            while (v3_2 < v1_1.p()) {
                String v4_2 = v1_1.o(v3_2);
                if (v4_2 != null) {
                    com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "--findRecyclerViewChild2----11111---aaa");
                    boolean v5_3 = v4_2.N(com.yunke.rpa.api.By.a.q("TextView"));
                    if (v5_3) {
                        boolean v6_2 = new StringBuilder();
                        v6_2.append("--findRecyclerViewChild2----11111--");
                        v6_2.append(v5_3.Q0());
                        com.yunke.util.j.d(v6_2.toString());
                        if ((!p9.equals(v5_3.Q0())) && (!p9.startsWith(v5_3.Q0()))) {
                            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "--findRecyclerViewChild2----11111---ccc");
                        } else {
                            v4_2.q0();
                            this.i(0, 0, p9);
                            return;
                        }
                    }
                }
                v3_2++;
            }
            com.yunke.util.j.d("--findRecyclerViewChild2---文件异常--");
            com.yunke.helper.task.TaskId.stop("文件异常");
            return;
        }
    }

    private void h(String p6)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
        int v1 = 0;
        while ((v0_1 != null) && (v1 < v0_1.getChildCount())) {
            android.view.accessibility.AccessibilityNodeInfo v2_0 = com.yunke.helper.accessibility.n.N(v0_1.getChild(v1), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_FILE_NAME_TEXT);
            boolean v3_1 = com.yunke.helper.accessibility.n.g0(v2_0);
            if ((v2_0 != null) && (!android.text.TextUtils.isEmpty(v3_1))) {
                android.view.accessibility.AccessibilityNodeInfo v2_2 = com.yunke.helper.accessibility.n.N(v2_0.getParent(), com.yunke.helper.util.WechatUI.ID_SELECT_FILE_ITEM_CHECKBOX);
                if ((v3_1.equals(p6)) && (v2_2 != null)) {
                    if (v2_2.isChecked()) {
                        break;
                    }
                    com.yunke.helper.accessibility.n.N0(v2_2);
                    return;
                }
            }
            v1++;
        }
        return;
    }

    private void i(int p4, boolean p5, String p6)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("当前重试次数：");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        if (p4 >= 3) {
            com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "---111---222---333");
            if (!p5) {
                this.d(p6);
                return;
            } else {
                com.yunke.util.j.d("---sendFile---文件异常");
                com.yunke.helper.task.TaskId.stop("文件异常");
                return;
            }
        } else {
            com.yunke.helper.w0.h(1500);
            String v0_7 = com.yunke.rpa.api.By.a.q("Button").n0("发送").P(-1);
            if (v0_7 != null) {
                v0_7.q0();
                com.yunke.util.j.d("---sendFile---点击发送按钮");
                if (!com.yunke.helper.task.TaskId.assertTaskId(48)) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(157)) && (!com.yunke.helper.task.TaskId.assertTaskId(158))) {
                        if (com.yunke.helper.task.TaskId.assertTaskId(117)) {
                            com.yunke.helper.task.data.a0.C(1);
                        }
                        return;
                    } else {
                        com.yunke.helper.task.data.r.a(1);
                        return;
                    }
                } else {
                    com.yunke.helper.task.TaskId.stop();
                    return;
                }
            } else {
                this.i((p4 + 1), p5, p6);
                return;
            }
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p9)
    {
        com.yunke.util.j.c("wxz", "--jr--ActionSelectSdcardDirAndFindFile2Send");
        com.yunke.helper.w0.h(1000);
        String v6 = "";
        if (!com.yunke.helper.util.g.q(com.yunke.helper.a0.n().p().a())) {
            if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT) == null) {
                com.yunke.helper.w0.h(1000);
                com.yunke.util.j.c("wxz", "--ActionSelectSdcardDirAndFindFile2Send--11111");
            }
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_FILE_TOP_TEXT);
            com.yunke.helper.w0.i();
            String v9_29 = com.yunke.helper.accessibility.n.W(com.yunke.helper.util.WechatUI.ID_FILE_EXPLORER_SELECT_DIR_ITEM).iterator();
            while (v9_29.hasNext()) {
                String v0_10 = ((android.view.accessibility.AccessibilityNodeInfo) v9_29.next());
                if ("手机存储".equals(com.yunke.helper.accessibility.n.g0(v0_10))) {
                    com.yunke.helper.accessibility.n.N0(v0_10);
                    break;
                }
            }
            com.yunke.helper.w0.j();
            if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(85)) && (!com.yunke.helper.task.TaskId.assertTaskId(84))) {
                    String v9_33 = com.yunke.helper.task.data.d0.a();
                    if (v9_33 != null) {
                        String v1 = v9_33[1];
                    }
                    if ((v9_33 != null) && (v9_33.length >= 2)) {
                        this.c(v9_33[0], "", 0);
                        com.yunke.helper.w0.g();
                        this.h(v9_33[1]);
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        if (com.yunke.helper.task.TaskId.assertTaskId(48)) {
                            com.yunke.helper.task.TaskId.stop();
                            return;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.stop("文件路径未知，发送失败");
                        return;
                    }
                } else {
                    String v9_41 = com.yunke.helper.task.data.w.m();
                    if (v9_41 != null) {
                        String v9_42 = v9_41.d();
                        if (v9_42.size() > 0) {
                            this.c(((String[]) v9_42.get(0))[0], "", 0);
                            com.yunke.helper.w0.g();
                            String v9_43 = v9_42.iterator();
                            while (v9_43.hasNext()) {
                                this.h(((String[]) v9_43.next())[1]);
                                com.yunke.helper.w0.g();
                            }
                            com.yunke.helper.w0.g();
                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                        }
                        com.yunke.helper.task.data.w.O(0);
                    }
                }
                return;
            } else {
                String v9_4 = com.yunke.helper.task.data.a0.c();
                com.yunke.util.j.c("ActionSelectSdcardDirAndFindFile2Send", "------YunKeHelper");
                this.c("YunKeHelper", "", 0);
                com.yunke.helper.w0.g();
                this.h(v9_4.getLabel());
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.w0.g();
                com.yunke.helper.task.data.a0.C(1);
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_OK_BUTTON);
                return;
            }
        } else {
            if ((!com.yunke.helper.task.TaskId.assertTaskId(85)) && (!com.yunke.helper.task.TaskId.assertTaskId(84))) {
                String v9_16;
                if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(157)) && (!com.yunke.helper.task.TaskId.assertTaskId(158))) {
                        v9_16 = com.yunke.helper.task.data.d0.a()[1];
                    } else {
                        String v9_17 = com.yunke.helper.task.data.r.c();
                        if ((v9_17 == null) || (android.text.TextUtils.isEmpty(v9_17.getDesc()))) {
                            com.yunke.helper.task.data.r.a(1);
                            com.yunke.helper.accessibility.n.L0();
                        } else {
                            v6 = v9_17.getDesc();
                            String v9_19 = new StringBuilder();
                            v9_19.append("---当前文件--");
                            v9_19.append(v6);
                            com.yunke.util.j.d(v9_19.toString());
                        }
                        v9_16 = v6;
                    }
                } else {
                    v9_16 = com.yunke.helper.task.data.a0.c().getLabel();
                }
                this.b(v9_16);
                return;
            } else {
                com.yunke.helper.task.TaskId.stop("文件选择失败");
                return;
            }
        }
    }
}
