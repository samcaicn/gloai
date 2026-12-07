package com.yunke.helper.action;
public class ActionChattingUiInputText implements com.yunke.helper.action.Action {

    public ActionChattingUiInputText()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.w0.h(1500);
        boolean v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CHAT_LINEAR_LAYOUT);
        String v1_0 = com.yunke.helper.accessibility.n.G(v0_6, "android.widget.ListView");
        if (v1_0 == null) {
            v1_0 = com.yunke.helper.accessibility.n.G(v0_6, "androidx.recyclerview.widget.RecyclerView");
        }
        if ((v1_0 != null) && (v1_0.getChildCount() > 0)) {
            int v2_2 = (v1_0.getChildCount() - 1);
            while (v2_2 > -1) {
                boolean v4_1 = v1_0.getChild(v2_2);
                String v5_1 = com.yunke.helper.accessibility.n.N(v4_1, com.yunke.helper.util.WechatUI.ID_RESEND_PUSH);
                boolean v4_2 = com.yunke.helper.accessibility.n.N(v4_1, com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS);
                if ((v5_1 == null) && ((!v4_2) || (!com.yunke.helper.accessibility.n.g0(v4_2).contains("开启了朋友验证，你还不是他（她）朋友。请先发送朋友验证请求，对方验证通过后，才能聊天。发送朋友验证")))) {
                    v2_2--;
                } else {
                    com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                    if (!com.yunke.helper.task.TaskId.assertTaskId(31)) {
                        com.yunke.helper.task.data.o.P(1);
                        com.yunke.helper.task.data.h0.l();
                        return;
                    } else {
                        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_CHATTING_MORE);
                        if ("0".equals(com.yunke.helper.task.data.h0.G())) {
                            com.yunke.helper.task.data.h0.j();
                            com.yunke.helper.task.data.h0.l();
                        }
                        return;
                    }
                }
            }
        }
        if (com.yunke.helper.task.TaskId.assertTaskId(31)) {
            com.yunke.helper.task.data.h0.p0(0);
        }
        com.yunke.helper.task.data.h0.l();
        com.yunke.helper.util.h.b("返回");
        return;
    }

    private boolean c(String p10, android.view.accessibility.AccessibilityNodeInfo p11)
    {
        String v3_1;
        boolean v0_1 = new StringBuilder();
        v0_1.append("--------clickFunction---");
        if (p11 == null) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        v0_1.append(v3_1);
        com.yunke.util.j.c("wxz", v0_1.toString());
        boolean v0_3 = 0;
        while ((p11 != null) && (v0_3 < p11.getChildCount())) {
            int v4_1 = p11.getChild(v0_3);
            android.view.accessibility.AccessibilityNodeInfo v5_0 = com.yunke.helper.accessibility.n.S(v4_1, p10);
            if ((p10.equals("我的收藏")) && (v5_0 == null)) {
                v5_0 = com.yunke.helper.accessibility.n.S(v4_1, "收藏");
            }
            int v8_1;
            boolean v7_2 = new StringBuilder();
            v7_2.append("--------clickFunction---nodeInfosByText---");
            if (v5_0 == null) {
                v8_1 = 0;
            } else {
                v8_1 = 1;
            }
            v7_2.append(v8_1);
            com.yunke.util.j.c("wxz", v7_2.toString());
            if ((v5_0 == null) || (!v5_0.isVisibleToUser())) {
                v0_3++;
            } else {
                String v11_8;
                com.yunke.util.j.c("wxz", "--------DOWN------33333");
                if (!com.yunke.helper.task.TaskId.assertTaskId(48)) {
                    v11_8 = com.yunke.common.utils.b0.d();
                } else {
                    v11_8 = com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG.name();
                }
                if (com.yunke.helper.o0.f(v11_8)) {
                    if (!"文件".equals(p10)) {
                        com.yunke.helper.accessibility.n.N0(v4_1);
                    } else {
                        com.yunke.helper.accessibility.n.N0(v5_0.getParent());
                    }
                    com.yunke.helper.w0.h(800);
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                        boolean v0_10 = new android.graphics.Rect();
                        v5_0.getBoundsInScreen(v0_10);
                        com.yunke.helper.accessibility.n.S0(((float) v0_10.centerX()), ((float) (v0_10.centerY() - v0_10.height())));
                        com.yunke.helper.w0.h(500);
                    }
                    com.yunke.util.j.c("wxz", "--------DOWN------44444");
                    if (!"我的收藏".equals(p10)) {
                        if (!"文件".equals(p10)) {
                            if ("相册".equals(p10)) {
                                com.yunke.helper.w0.h(20);
                                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI");
                            }
                        } else {
                            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI");
                        }
                    } else {
                        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.fav.ui.FavSelectUI");
                    }
                }
                return 1;
            }
        }
        com.yunke.util.j.c("wxz", "--------clickFunction---nodeInfosByText---return false");
        return 0;
    }

    private void d()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND) == null) {
            com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.I("android.widget.EditText"), "");
            com.yunke.helper.w0.i();
        }
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
        com.yunke.helper.w0.g();
        String v0_2 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if ((v0_2 != null) && (v0_2.isFocused())) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
            com.yunke.helper.w0.i();
        }
        com.yunke.helper.w0.h(1500);
        return;
    }

    private String e()
    {
        String v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
        String v1_3 = com.yunke.helper.accessibility.n.g0(v0_3);
        if ((v0_3 == null) || (android.text.TextUtils.isEmpty(v1_3))) {
            return "";
        } else {
            String v0_2 = v1_3.replace("  ", "");
            if (java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v0_2)) {
                v0_2 = v0_2.replaceAll("(\\(\\d+\\))$", "");
            }
            return v0_2;
        }
    }

    private void f(String p3)
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PRESS_SPEAK) != null) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
        }
        long v0_9 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
        if (v0_9 != 0) {
            com.yunke.helper.accessibility.n.C1(v0_9, p3);
            com.yunke.helper.w0.h(1500);
        }
        long v0_3 = new StringBuilder();
        v0_3.append("输入文字中哦： ");
        v0_3.append(p3);
        com.yunke.util.j.c("wxz", v0_3.toString());
        String v3_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_INPUT_TEXT_SEND_KEYS);
        if ((v3_3 == null) || (!v3_3.isVisibleToUser())) {
            com.yunke.util.j.c("wxz", "不可点击等待： ");
            com.yunke.helper.w0.h(2000);
        }
        com.yunke.helper.util.h.d();
        return;
    }

    private int g()
    {
        com.yunke.helper.w0.h(2000);
        com.yunke.util.j.c("wxz", "---等待两秒去获取");
        int v0_16 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CHAT_LINEAR_LAYOUT);
        String v2_0 = com.yunke.helper.accessibility.n.G(v0_16, "android.widget.ListView");
        if (v2_0 == null) {
            v2_0 = com.yunke.helper.accessibility.n.G(v0_16, "androidx.recyclerview.widget.RecyclerView");
        }
        if ((v2_0 != null) && (v2_0.getChildCount() > 0)) {
            int v0_5 = v2_0.getChild((v2_0.getChildCount() - 1));
            if (v0_5 != 0) {
                String v2_3 = com.yunke.helper.accessibility.n.N(v0_5, com.yunke.helper.util.WechatUI.ID_RESEND_PUSH);
                int v0_7 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v0_5, com.yunke.helper.util.WechatUI.ID_SEND_KEYS_NEWS));
                if (android.text.TextUtils.isEmpty(v0_7)) {
                    if (v2_3 != null) {
                        com.yunke.util.j.c("wxz", "---当前只有重发按钮");
                        return 9;
                    }
                } else {
                    String v2_5 = new StringBuilder();
                    v2_5.append("---当前消息内容：");
                    v2_5.append(v0_7);
                    com.yunke.util.j.c("wxz", v2_5.toString());
                    if (!v0_7.contains("消息已发出，但被对方拒收了")) {
                        if (v0_7.contains("开启了朋友验证，你还不是他（她）朋友。请先发送朋友验证请求，对方验证通过后，才能聊天。发送朋友验证")) {
                            return 7;
                        }
                    } else {
                        return 8;
                    }
                }
            }
        }
        com.yunke.util.j.c("wxz", "---当前消息内容正常---");
        return 3;
    }

    private void h()
    {
        if ((!com.yunke.helper.task.TaskId.assertTaskId(5)) || ((!com.yunke.helper.task.data.o0.o()) || (com.yunke.helper.task.data.o0.h() == null))) {
            if (com.yunke.helper.task.TaskId.assertTaskId(158)) {
                com.yunke.helper.a0.n().p().Y(com.yunke.helper.task.TaskId.get().mTaskKey, this.e());
            }
            return;
        } else {
            com.yunke.helper.a0.n().p().I(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.o0.h(), this.e());
            return;
        }
    }

    private boolean i()
    {
        String v1_5;
        String v0_1 = new StringBuilder();
        v0_1.append("sendPhoto： ");
        if (com.yunke.helper.task.data.k.n != 1) {
            v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        v0_1.append(v1_5);
        v0_1.append("---");
        v0_1.append(com.yunke.helper.task.data.o0.q());
        com.yunke.util.j.c("wxz", v0_1.toString());
        if ((com.yunke.helper.task.data.k.n != 1) || (com.yunke.helper.task.data.o0.q())) {
            return 0;
        } else {
            com.yunke.util.j.c("wxz", "sendPhoto---1111");
            this.m("相册");
            return 1;
        }
    }

    private void j()
    {
        com.yunke.helper.w0.h(500);
        if (!com.yunke.helper.task.data.r.g()) {
            this.h();
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            String v1_1 = com.yunke.helper.task.data.r.c();
            if (v1_1 != null) {
                v1_1.toString();
                boolean v2_0 = v1_1.getType();
                v2_0.getClass();
                int v3 = -1;
                switch (v2_0.hashCode()) {
                    case 49:
                        if (v2_0.equals("1")) {
                            v3 = 0;
                        } else {
                        }
                    case 50:
                        if (v2_0.equals("2")) {
                            v3 = 1;
                        } else {
                        }
                        break;
                    case 51:
                        if (v2_0.equals("3")) {
                            v3 = 2;
                        } else {
                        }
                        break;
                    case 52:
                    default:
                        break;
                    case 53:
                        if (v2_0.equals("5")) {
                            v3 = 3;
                        } else {
                        }
                        break;
                }
                switch (v3) {
                    case 0:
                        this.k(com.yunke.helper.task.data.s.a(v1_1.getContent()));
                        com.yunke.helper.task.data.r.a(1);
                        this.j();
                        break;
                    case 1:
                    case 2:
                        this.m("相册");
                        return;
                    case 3:
                        this.m("文件");
                        return;
                    default:
                        return;
                }
            }
            return;
        }
    }

    private void k(String p2)
    {
        boolean v0_4;
        if (!com.yunke.helper.task.TaskId.assertTaskId(48)) {
            v0_4 = com.yunke.common.utils.b0.d();
        } else {
            v0_4 = com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG.name();
        }
        if ((com.yunke.helper.o0.f(v0_4)) && (!android.text.TextUtils.isEmpty(p2))) {
            this.f(p2);
        }
        com.yunke.helper.task.data.o0.N(1);
        return;
    }

    private void l(String p9)
    {
        boolean v1_0 = "";
        boolean v2_4 = com.yunke.common.utils.b0.h("key_note_send_friend_content", "");
        int v6_0 = 0;
        if (!android.text.TextUtils.isEmpty(v2_4)) {
            boolean v2_0 = v2_4.split("，");
            if (v2_0.length >= 2) {
                v6_0 = Integer.parseInt(v2_0[1]);
                v1_0 = v2_0[0];
            }
            if (v6_0 <= 0) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        }
        if (!android.text.TextUtils.isEmpty(p9.trim())) {
            this.f(p9);
        }
        String v9_2 = new StringBuilder();
        v9_2.append(v1_0);
        v9_2.append("，");
        v9_2.append((v6_0 - 1));
        com.yunke.common.utils.b0.s("key_note_send_friend_content", v9_2.toString());
        com.yunke.helper.task.data.a0.B(1);
        return;
    }

    private void m(String p2)
    {
        this.d();
        if (!this.n(p2)) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
            com.yunke.helper.w0.j();
            this.n(p2);
        }
        return;
    }

    private boolean n(String p4)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_2;
        android.view.accessibility.AccessibilityNodeInfo v0_1 = new StringBuilder();
        v0_1.append("---vtryToClickMyCollection---");
        v0_1.append(p4);
        com.yunke.util.j.c("wxz", v0_1.toString());
        com.yunke.helper.accessibility.n.I("android.widget.GridView");
        if (!"文件".equals(p4)) {
            v0_2 = com.yunke.helper.accessibility.n.I("android.widget.GridView");
        } else {
            v0_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        }
        if (this.c(p4, v0_2)) {
            return 1;
        } else {
            if (!"相册".equals(p4)) {
                com.yunke.helper.accessibility.n.A0(v0_2);
                com.yunke.helper.accessibility.n.A0(v0_2);
            } else {
                com.yunke.helper.accessibility.n.B0(v0_2);
                com.yunke.helper.accessibility.n.B0(v0_2);
            }
            com.yunke.util.j.c("wxz", "---vtryToClickMyCollection---scroll--scroll");
            com.yunke.helper.w0.h(1500);
            return this.c(p4, com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT));
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p12)
    {
        com.yunke.util.j.c("wxz", "--ActionChattingUiInputText--发送群聊消息——进入群聊界面——输入数据");
        com.yunke.helper.a0.n().p().k0(Float.valueOf(1045220557));
        if ((!com.yunke.helper.task.TaskId.assertTaskId(31)) || ((com.yunke.helper.task.data.h0.n()) || (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")))) {
            com.yunke.helper.w0.g();
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                if ((!com.yunke.helper.task.TaskId.assertTaskId(11)) || (com.yunke.helper.task.data.o.n() != 2)) {
                    if ((com.yunke.helper.task.TaskId.assertTaskId(24)) || (com.yunke.helper.task.TaskId.assertTaskId(25))) {
                        if (com.yunke.helper.task.data.h0.J()) {
                            if (!com.yunke.helper.task.data.h0.n()) {
                                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
                                com.yunke.helper.w0.i();
                                boolean v12_59 = com.yunke.helper.accessibility.n.T("你可能要发送的照片：");
                                if (v12_59) {
                                    com.yunke.helper.accessibility.n.N0(v12_59);
                                }
                                com.yunke.helper.task.data.h0.p0(1);
                                return;
                            }
                        } else {
                            com.yunke.helper.util.h.b("返回");
                            return;
                        }
                    }
                    int v4_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
                    if (v4_6 != 0) {
                        int v4_7 = com.yunke.helper.accessibility.n.g0(v4_6);
                        int v8_1 = new StringBuilder();
                        v8_1.append("--ActionChattingUiInputText--当前群组名称是--");
                        v8_1.append(v4_7);
                        com.yunke.util.j.c("wxz", v8_1.toString());
                    }
                    if ((!com.yunke.helper.task.TaskId.assertTaskId(6)) && (!com.yunke.helper.task.TaskId.assertTaskId(5))) {
                        if (!com.yunke.helper.task.TaskId.assertTaskId(158)) {
                            if (!com.yunke.helper.task.TaskId.assertTaskId(31)) {
                                String v0_8 = "相册";
                                if (!com.yunke.helper.task.TaskId.assertTaskId(117)) {
                                    if (!com.yunke.helper.task.TaskId.assertTaskId(156)) {
                                        boolean v12_7;
                                        com.yunke.helper.w0.g();
                                        if (!com.yunke.helper.task.TaskId.assertTaskId(11)) {
                                            if ((!com.yunke.helper.task.TaskId.assertTaskId(24)) && (!com.yunke.helper.task.TaskId.assertTaskId(30))) {
                                                if (!com.yunke.helper.task.TaskId.assertTaskId(28)) {
                                                    if ((!com.yunke.helper.task.TaskId.assertTaskId(48)) || ((com.yunke.helper.task.data.d0.c() != 1) && (com.yunke.helper.task.data.d0.c() != 4))) {
                                                        v12_7 = "";
                                                    } else {
                                                        v12_7 = com.yunke.helper.task.data.d0.b();
                                                    }
                                                } else {
                                                    v12_7 = com.yunke.helper.task.data.k.B();
                                                }
                                            } else {
                                                v12_7 = com.yunke.helper.task.data.h0.Z();
                                                if ((com.yunke.helper.task.TaskId.assertTaskId(30)) && (!com.yunke.helper.task.data.h0.n())) {
                                                    return;
                                                }
                                            }
                                        } else {
                                            v12_7 = com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.Z());
                                            com.yunke.helper.task.data.n.e();
                                        }
                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(24)) || (!com.yunke.helper.task.data.h0.V())) {
                                            this.k(v12_7);
                                            if (com.yunke.helper.task.TaskId.assertTaskId(24)) {
                                                com.yunke.helper.task.data.h0.y0(1);
                                            }
                                        }
                                        if (com.yunke.helper.task.TaskId.assertTaskId(30)) {
                                            com.yunke.helper.task.data.h0.w0(1);
                                        }
                                        if ((!com.yunke.helper.task.TaskId.assertTaskId(24)) && (!com.yunke.helper.task.TaskId.assertTaskId(25))) {
                                            if ((!com.yunke.helper.task.TaskId.assertTaskId(48)) || ((com.yunke.helper.task.data.d0.c() != 1) && (com.yunke.helper.task.data.d0.c() != 4))) {
                                                if (com.yunke.helper.task.TaskId.assertTaskId(28)) {
                                                    com.yunke.helper.task.data.k.g();
                                                }
                                                if (com.yunke.helper.task.TaskId.assertTaskId(11)) {
                                                    com.yunke.helper.w0.j();
                                                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                                                        this.b();
                                                        return;
                                                    }
                                                } else {
                                                    com.yunke.helper.util.h.b("返回");
                                                    return;
                                                }
                                            } else {
                                                com.yunke.helper.task.TaskId.stop(48);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
                                            return;
                                        }
                                    } else {
                                        if (!com.yunke.helper.task.data.g0.j()) {
                                            if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.g0.b())) && (!com.yunke.helper.task.data.g0.l())) {
                                                this.f(com.yunke.helper.task.data.g0.b());
                                                com.yunke.helper.task.data.g0.r(1);
                                            }
                                            com.yunke.helper.w0.h(500);
                                            if ((com.yunke.helper.task.data.g0.g() <= 0) || (com.yunke.helper.task.data.g0.k())) {
                                                com.yunke.helper.a0.n().p().d(com.yunke.helper.task.TaskId.get().mTaskKey, String.valueOf(this.g()), com.yunke.helper.task.data.g0.f(), com.yunke.helper.task.data.g0.h());
                                                com.yunke.helper.task.data.g0.n(1);
                                                com.yunke.helper.accessibility.n.L0();
                                                return;
                                            } else {
                                                this.m("相册");
                                                com.yunke.helper.task.data.g0.q(1);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.a0.n().p().d(com.yunke.helper.task.TaskId.get().mTaskKey, String.valueOf(this.g()), com.yunke.helper.task.data.g0.f(), com.yunke.helper.task.data.g0.h());
                                            com.yunke.helper.accessibility.n.L0();
                                            return;
                                        }
                                    }
                                } else {
                                    boolean v12_31 = com.yunke.helper.task.data.a0.c();
                                    String v1_9 = v12_31.getMsgType();
                                    if (!com.yunke.helper.task.data.a0.r()) {
                                        boolean v12_32;
                                        if (v1_9 != 1) {
                                            v12_32 = v12_31.getRemark();
                                        } else {
                                            v12_32 = v12_31.getContent();
                                        }
                                        this.l(v12_32);
                                        com.yunke.helper.w0.i();
                                    }
                                    if ((v1_9 <= 1) || ((com.yunke.helper.task.data.a0.o() <= 0) || (com.yunke.helper.task.data.a0.s()))) {
                                        com.yunke.helper.task.data.a0.f().getId();
                                        com.yunke.helper.task.data.a0.a(new com.yunke.common.net.request.TaskBatchNewsBody().setId(com.yunke.helper.task.data.a0.f().getId()).setStatus("2"));
                                        com.yunke.helper.accessibility.n.L0();
                                        return;
                                    } else {
                                        if (v1_9 == 5) {
                                            v0_8 = "文件";
                                        }
                                        this.m(v0_8);
                                        com.yunke.helper.task.data.a0.C(1);
                                        return;
                                    }
                                }
                            } else {
                                this.k(com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.Z()));
                                com.yunke.helper.task.data.h0.u0(1);
                                com.yunke.helper.w0.j();
                                if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                                    this.b();
                                    return;
                                }
                            }
                        } else {
                            this.j();
                            return;
                        }
                    } else {
                        boolean v12_44;
                        com.yunke.helper.task.data.o0.s();
                        boolean vtmp27 = com.yunke.helper.task.data.o0.q();
                        if (!com.yunke.helper.task.TaskId.assertTaskId(6)) {
                            v12_44 = com.yunke.helper.task.data.w.B();
                        } else {
                            v12_44 = com.yunke.helper.task.data.s.a(com.yunke.helper.task.data.h0.Z());
                        }
                        if (!com.yunke.helper.task.data.o0.n()) {
                            com.yunke.util.j.c("wxz", "先发送文字: ");
                            com.yunke.helper.w0.g();
                            if (!com.yunke.helper.task.data.o0.s()) {
                                this.k(v12_44);
                                com.yunke.helper.w0.g();
                            }
                            if (!this.i()) {
                                com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n | 4);
                                if (com.yunke.helper.task.TaskId.assertTaskId(6)) {
                                    com.yunke.helper.task.data.h0.l();
                                }
                                com.yunke.helper.w0.g();
                                com.yunke.util.j.c("wxz", "发送完了返回--111: ");
                                if (com.yunke.helper.DeamonService.d) {
                                    com.yunke.helper.w0.h(2000);
                                    com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.profile.ui.ContactInfoUI");
                                }
                                this.h();
                                com.yunke.helper.util.h.b("返回");
                                return;
                            } else {
                                return;
                            }
                        } else {
                            com.yunke.util.j.c("wxz", "先发送图片: ");
                            com.yunke.helper.w0.g();
                            if (!this.i()) {
                                if (!com.yunke.helper.task.data.o0.s()) {
                                    this.k(v12_44);
                                }
                                com.yunke.helper.task.data.k.n = (com.yunke.helper.task.data.k.n | 4);
                                if (com.yunke.helper.task.TaskId.assertTaskId(6)) {
                                    com.yunke.helper.task.data.h0.l();
                                }
                                com.yunke.helper.w0.g();
                                com.yunke.util.j.c("wxz", "发送完了返回: ");
                                this.h();
                                com.yunke.helper.util.h.b("返回");
                                return;
                            }
                        }
                    }
                } else {
                    com.yunke.helper.w0.g();
                    com.yunke.helper.accessibility.n.L0();
                    return;
                }
            } else {
                return;
            }
        } else {
            if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.ui.LauncherUI");
                return;
            }
        }
        return;
    }
}
