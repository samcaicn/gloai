package com.yunke.helper.action;
public class ActionChattingUiSendMaterialGroup implements com.yunke.helper.action.Action {

    public ActionChattingUiSendMaterialGroup()
    {
        return;
    }

    private boolean b(String p7, android.view.accessibility.AccessibilityNodeInfo p8)
    {
        int v1_0 = 0;
        while ((p8 != null) && (v1_0 < p8.getChildCount())) {
            boolean v2_2 = p8.getChild(v1_0);
            android.view.accessibility.AccessibilityNodeInfo v3_0 = com.yunke.helper.accessibility.n.S(v2_2, p7);
            if ((p7.equals("我的收藏")) && (v3_0 == null)) {
                v3_0 = com.yunke.helper.accessibility.n.S(v2_2, "收藏");
            }
            if ((v3_0 == null) || (!v3_0.isVisibleToUser())) {
                v1_0++;
            } else {
                com.yunke.util.j.c("wxz", "--------DOWN------33333");
                if (com.yunke.helper.o0.f(com.yunke.common.utils.b0.d())) {
                    com.yunke.helper.w0.h(800);
                    com.yunke.helper.accessibility.n.V0(v3_0.getParent());
                    com.yunke.helper.w0.h(800);
                    if (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.chatting.ChattingUI")) {
                        String v8_8 = new android.graphics.Rect();
                        v3_0.getBoundsInScreen(v8_8);
                        com.yunke.helper.accessibility.n.S0(((float) v8_8.centerX()), ((float) (v8_8.centerY() - v8_8.height())));
                        com.yunke.helper.w0.h(500);
                    }
                    if (!"我的收藏".equals(p7)) {
                        if (!"文件".equals(p7)) {
                            if ("相册".equals(p7)) {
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
        return 0;
    }

    private void c()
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
        return;
    }

    private void d(String p3)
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

    private void e(String p7)
    {
        android.content.Context v7_6 = com.yunke.helper.a0.n().p().e(p7, "material");
        if (!android.text.TextUtils.isEmpty(v7_6)) {
            long v0_1 = com.yunke.common.utils.m.s(v7_6);
            if (v0_1 > 0) {
                android.content.Intent v2_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
                if (v2_3 != null) {
                    if ("切换到按住说话".equals(com.yunke.helper.accessibility.n.f0(v2_3))) {
                        com.yunke.helper.accessibility.n.N0(v2_3);
                        com.yunke.helper.w0.j();
                    }
                    long v0_2 = (v0_1 + 2000);
                    com.yunke.helper.accessibility.n.a1(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PRESS_SPEAK), v0_2);
                    android.content.Intent v2_8 = new android.content.Intent();
                    v2_8.setComponent(new android.content.ComponentName(com.blankj.utilcode.util.h.n(), "com.yunke.helper.service.PlayAudioService"));
                    v2_8.putExtra("path", v7_6);
                    com.yunke.helper.a0.n().p().a().startService(v2_8);
                    com.yunke.helper.w0.h(v0_2);
                }
                return;
            } else {
                com.yunke.helper.task.TaskId.stop("语音时长太短");
                return;
            }
        } else {
            com.yunke.helper.task.TaskId.stop("找不到语音文件");
            return;
        }
    }

    private void f(com.yunke.helper.task.data.y p1)
    {
        com.yunke.helper.task.data.w.O(p1);
        this.c();
        this.o("文件");
        return;
    }

    private void g(com.yunke.helper.task.data.y p4)
    {
        String v4_1 = p4.e();
        if (v4_1 != null) {
            String v0_6 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE));
            if (!android.text.TextUtils.isEmpty(v0_6)) {
                String v0_0 = v0_6.replace("  ", "");
                if (java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v0_0)) {
                    v0_0 = v0_0.replaceAll("(\\(\\d+\\))$", "");
                }
                if (!android.text.TextUtils.equals("群聊", v0_0)) {
                    com.yunke.helper.task.data.e0.b(v0_0);
                    com.yunke.helper.task.data.e0.a(v4_1.c(), v4_1.d(), v4_1.b(), v4_1.e());
                    com.yunke.helper.task.m4.e2(com.yunke.helper.task.data.e0.b, com.yunke.helper.task.data.e0.d, com.yunke.helper.task.data.e0.e, com.yunke.helper.task.data.e0.c);
                } else {
                    com.yunke.helper.a0.n().p().f("不支持分享到未命名的群组");
                    return;
                }
            }
        }
        return;
    }

    private void h()
    {
        String v0_5 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE));
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            String v0_1 = v0_5.replace("  ", "");
            if (java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v0_1)) {
                v0_1 = v0_1.replaceAll("(\\(\\d+\\))$", "");
            }
            if (!android.text.TextUtils.equals("群聊", v0_1)) {
                com.yunke.helper.task.data.e0.b(v0_1);
                com.yunke.helper.task.data.e0.a(com.yunke.helper.task.data.w.t(), com.yunke.helper.task.data.w.x(), com.yunke.helper.task.data.w.s(), com.yunke.helper.task.data.w.y());
                com.yunke.helper.task.m4.e2(com.yunke.helper.task.data.e0.b, com.yunke.helper.task.data.e0.d, com.yunke.helper.task.data.e0.e, com.yunke.helper.task.data.e0.c);
            } else {
                com.yunke.helper.a0.n().p().f("不支持分享到未命名的群组");
                return;
            }
        }
        return;
    }

    private void i()
    {
        com.yunke.helper.w0.h(500);
        if (!com.yunke.helper.task.data.r.g()) {
            com.yunke.helper.w0.h(500);
            com.yunke.helper.task.data.h0.l();
            com.yunke.helper.accessibility.n.L0();
            return;
        } else {
            String v1_1 = com.yunke.helper.task.data.r.c();
            if (v1_1 != null) {
                v1_1.toString();
                boolean v2_0 = v1_1.getType();
                v2_0.getClass();
                int v3_0 = -1;
                switch (v2_0.hashCode()) {
                    case 49:
                        if (v2_0.equals("1")) {
                            v3_0 = 0;
                        } else {
                        }
                    case 50:
                        if (v2_0.equals("2")) {
                            v3_0 = 1;
                        } else {
                        }
                        break;
                    case 51:
                        if (v2_0.equals("3")) {
                            v3_0 = 2;
                        } else {
                        }
                        break;
                    case 52:
                    default:
                        break;
                    case 53:
                        if (v2_0.equals("5")) {
                            v3_0 = 3;
                        } else {
                        }
                        break;
                    case 54:
                        if (v2_0.equals("6")) {
                            v3_0 = 4;
                        } else {
                        }
                        break;
                }
                switch (v3_0) {
                    case 0:
                        this.l(com.yunke.helper.task.data.s.a(v1_1.getContent()));
                        com.yunke.helper.task.data.r.a(1);
                        this.i();
                        break;
                    case 1:
                    case 2:
                        this.n("相册");
                        return;
                    case 3:
                        this.n("文件");
                        return;
                    case 4:
                        this.e(v1_1.getContent());
                        com.yunke.helper.task.data.r.a(1);
                        this.i();
                        return;
                    default:
                        return;
                }
            }
            return;
        }
    }

    private void j(com.yunke.helper.task.data.y p2)
    {
        com.yunke.util.j.d("---sendPicVideo---");
        com.yunke.helper.task.data.w.O(p2);
        this.n("相册");
        return;
    }

    private void k(com.yunke.helper.task.data.y p5)
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PRESS_SPEAK) != null) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_SWITCH_KEYBOARD);
            com.yunke.helper.w0.g();
        }
        int v0_3 = 0;
        while ((p5.i() != null) && ((v0_3 < p5.i().size()) && (com.yunke.helper.o0.f(com.yunke.common.utils.b0.d())))) {
            String v1_9;
            if (!com.yunke.helper.task.TaskId.assertTaskId(85)) {
                v1_9 = com.yunke.helper.task.data.s.a(((String) p5.i().get(v0_3)));
            } else {
                v1_9 = ((String) p5.i().get(v0_3));
            }
            StringBuilder v2_1 = com.yunke.helper.accessibility.n.I("android.widget.EditText");
            if (v2_1 != null) {
                com.yunke.helper.accessibility.n.C1(v2_1, v1_9);
                com.yunke.helper.w0.h(1500);
            }
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append("send_text_______");
            v2_4.append(v1_9);
            com.yunke.util.j.d(v2_4.toString());
            com.yunke.helper.util.h.d();
            com.yunke.helper.w0.g();
            v0_3++;
        }
        return;
    }

    private void l(String p2)
    {
        if ((com.yunke.helper.o0.f(com.yunke.common.utils.b0.d())) && (!android.text.TextUtils.isEmpty(p2))) {
            this.d(p2);
        }
        return;
    }

    private void m(com.yunke.helper.task.data.y p1)
    {
        com.yunke.helper.task.data.w.O(p1);
        this.c();
        this.o("我的收藏");
        return;
    }

    private void n(String p2)
    {
        this.c();
        if ((com.yunke.helper.o0.f(com.yunke.common.utils.b0.d())) && (!this.o(p2))) {
            com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_FROM_FRIEND);
            com.yunke.helper.w0.j();
            this.o(p2);
        }
        return;
    }

    private boolean o(String p3)
    {
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT);
        if (this.b(p3, v0_3)) {
            return 1;
        } else {
            if (!"相册".equals(p3)) {
                com.yunke.helper.accessibility.n.A0(v0_3);
                com.yunke.helper.accessibility.n.A0(v0_3);
            } else {
                com.yunke.helper.accessibility.n.B0(v0_3);
                com.yunke.helper.accessibility.n.B0(v0_3);
            }
            com.yunke.helper.w0.h(1500);
            return this.b(p3, com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_DOWN_MORE_LINEAR_LAYOUT));
        }
    }

    public void a(android.view.accessibility.AccessibilityEvent p10)
    {
        com.yunke.util.j.d("----进入--ActionChattingUiSendMaterialGroup");
        com.yunke.helper.a0.n().p().k0(Float.valueOf(1045220557));
        if (!com.yunke.helper.task.TaskId.assertTaskId(157)) {
            if (((!com.yunke.helper.task.TaskId.assertTaskId(85)) || (com.yunke.helper.task.data.w.A())) && (((!com.yunke.helper.task.TaskId.assertTaskId(84)) || (com.yunke.helper.task.data.h0.J())) && ((!com.yunke.helper.task.TaskId.assertTaskId(97)) || (com.yunke.helper.task.data.w.A())))) {
                java.util.Map$Entry v2_12;
                java.util.Map$Entry v2_11 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE));
                if (android.text.TextUtils.isEmpty(v2_11)) {
                    v2_12 = 0;
                } else {
                    v2_12 = v2_11.replace("  ", "");
                    if (java.util.regex.Pattern.matches(".*?(\\(\\d+\\))$", v2_12)) {
                        v2_12 = v2_12.replaceAll("(\\(\\d+\\))$", "");
                    }
                }
                if (!com.yunke.helper.task.TaskId.assertTaskId(97)) {
                    com.yunke.util.j.d("------ActionChattingUiSendMaterialGroup---1111111");
                    java.util.Iterator v0_12 = com.yunke.helper.task.data.w.l();
                    if (v0_12 == null) {
                        com.yunke.helper.task.TaskId.stop();
                        return;
                    } else {
                        Boolean v3_16 = v0_12.d().entrySet().iterator();
                        do {
                            int v6 = 0;
                            if (v3_16.hasNext()) {
                                String v5_5 = ((java.util.Map$Entry) v3_16.next());
                            }
                            if (v6 == 0) {
                                com.yunke.util.j.d("--检查是否都发完了--");
                                java.util.Map$Entry v2_3 = v0_12.d().entrySet().iterator();
                                while (v2_3.hasNext()) {
                                    if (!((Boolean) ((java.util.Map$Entry) v2_3.next()).getValue()).booleanValue()) {
                                        return;
                                    }
                                }
                                java.util.Iterator v0_2 = v0_12.d().entrySet().iterator();
                                while (v0_2.hasNext()) {
                                    java.util.Map$Entry v2_6 = ((java.util.Map$Entry) v0_2.next());
                                    com.yunke.util.j.d("--重置这个素材块中的内容--");
                                    v2_6.setValue(Boolean.FALSE);
                                }
                                if (!com.yunke.helper.task.TaskId.assertTaskId(85)) {
                                    com.yunke.helper.task.data.h0.l();
                                } else {
                                    com.yunke.helper.task.data.w.f();
                                }
                                com.yunke.helper.task.data.n.e();
                                com.yunke.helper.w0.g();
                                com.yunke.util.j.d("--返回----");
                                com.yunke.helper.util.h.b("返回");
                                return;
                            } else {
                                com.yunke.util.j.d("return return return return return ");
                                return;
                            }
                        } while(((Boolean) v5_5.getValue()).booleanValue());
                        com.yunke.helper.task.data.w.O(0);
                        Boolean v3_18 = ((com.yunke.helper.task.data.y) v5_5.getKey());
                        com.yunke.helper.a0$i v4_6 = new StringBuilder();
                        v4_6.append("------ActionChattingUiSendMaterialGroup---entity.getType()");
                        v4_6.append(v3_18.j());
                        com.yunke.util.j.d(v4_6.toString());
                        v3_18.j();
                        com.yunke.helper.a0$i v4_0 = v3_18.j();
                        if (v4_0 == 1) {
                            this.k(v3_18);
                        } else {
                            if (v4_0 == 2) {
                                this.j(v3_18);
                            } else {
                                if (v4_0 == 3) {
                                    this.m(v3_18);
                                    v5_5.setValue(Boolean.TRUE);
                                    com.yunke.helper.a0.n().p().I(com.yunke.helper.task.TaskId.get().mTaskKey, v3_18.f(), v2_12);
                                } else {
                                    if (v4_0 == 4) {
                                        this.g(v3_18);
                                    } else {
                                        if (v4_0 == 5) {
                                            this.f(v3_18);
                                        }
                                    }
                                }
                            }
                            v6 = 1;
                        }
                    }
                } else {
                    this.h();
                    com.yunke.helper.task.data.w.f();
                    com.yunke.helper.task.data.w.c();
                    com.yunke.helper.w0.g();
                    com.yunke.helper.util.h.b("返回");
                    return;
                }
            } else {
                com.yunke.util.j.d("--当前没有要群发的群，返回--");
                com.yunke.helper.w0.g();
                com.yunke.helper.util.h.b("返回");
                return;
            }
        } else {
            this.i();
            return;
        }
    }
}
