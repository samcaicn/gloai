package com.yunke.rpa.business.scripts.wechatvideo;
public final class f {
    public static final com.yunke.rpa.business.scripts.wechatvideo.f a;

    static f()
    {
        com.yunke.rpa.business.scripts.wechatvideo.f.a = new com.yunke.rpa.business.scripts.wechatvideo.f();
        return;
    }

    public f()
    {
        return;
    }

    public static void b(String p11)
    {
        try {
            timber.log.Timber$a v0_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_1.setName(p11);
            Exception v11_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            Object[] v1_1 = com.yunke.api.live.model.LivePlatform.WX_VIDEO.getValue();
            String v2_1 = new StringBuilder();
            v2_1.append("home_platform_login_info");
            v2_1.append(v1_1);
            v11_4.putString(v2_1.toString(), com.yunke.base.utils.JsonUtils.a.d(v0_1));
            return;
        } catch (timber.log.Timber$a v0_3) {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.f(v0_3, "保存用户信息失败", v1_5);
            return;
        }
    }

    public static void c(java.util.ArrayList p7)
    {
        int v0_0 = p7.size();
        if (v0_0 > 0) {
            int v1_3 = new java.util.ArrayList();
            int v0_4 = (v0_0 - 1);
            while ((-1 < v0_4) && (v1_3.size() < 10)) {
                String v2_4 = ((com.yunke.rpa.model.UiObjectByAuto) p7.get(v0_4)).text();
                if (v2_4.length() != 0) {
                    v1_3.add(v2_4);
                }
                v0_4--;
            }
            kotlin.collections.v.Q(v1_3);
            java.util.ArrayList v7_2 = new java.util.ArrayList();
            int v0_1 = v1_3.size();
            String v3_1 = 0;
            while (v3_1 < v0_1) {
                kotlinx.coroutines.flow.q v4_5 = v1_3.get(v3_1);
                v3_1++;
                if (!com.yunke.rpa.business.scripts.wechatvideo.g.g.contains(((String) v4_5))) {
                    v7_2.add(v4_5);
                }
            }
            int v0_2 = v7_2.size();
            int v1_0 = 0;
            while (v1_0 < v0_2) {
                String v3_4 = v7_2.get(v1_0);
                v1_0++;
                String v3_5 = ((String) v3_4);
                kotlinx.coroutines.flow.q v4_4 = com.yunke.rpa.business.scripts.wechatvideo.g.g;
                if (v4_4.size() >= 50) {
                    v4_4.removeFirst();
                }
                v4_4.addLast(v3_5);
            }
            int v0_3 = v7_2.size();
            int v1_1 = 0;
            while (v1_1 < v0_3) {
                String v3_2 = v7_2.get(v1_1);
                v1_1++;
                String v3_3 = ((String) v3_2);
                kotlinx.coroutines.flow.q v4_1 = timber.log.Timber.a.v("WX");
                String v5_2 = new StringBuilder();
                v5_2.append("收到新评论：");
                v5_2.append(v3_3);
                Object[] v6_1 = new Object[0];
                v4_1.k(v5_2.toString(), v6_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_3, "content");
                com.yunke.rpa.business.scripts.wechatvideo.d.a.setValue(v3_3);
            }
        }
        return;
    }

    public static boolean d()
    {
        int v2_8;
        long v0_0 = com.yunke.rpa.util.ByAuto.a;
        int v2_22 = v0_0.b("android.widget.TextView").F("修改封面").s(6000);
        kotlin.l v7 = 0;
        if (v2_22 == 0) {
            v2_8 = 0;
        } else {
            int v2_5 = v2_22.toAuto();
            if (v2_5 == 0) {
            } else {
                String v10_0 = v2_5.text();
                timber.log.Timber$a v11_0 = v2_5.bounds();
                String v12_1 = new StringBuilder();
                v12_1.append("点击  text=");
                v12_1.append(v10_0);
                v12_1.append(" bounds=");
                v12_1.append(v11_0);
                timber.log.Timber$a v11_1 = new Object[0];
                timber.log.Timber.a.a(v12_1.toString(), v11_1);
                v2_5.clicks();
                v0_0.h(1500);
                v2_8 = kotlin.l.a;
            }
        }
        if (v2_8 != 0) {
            int v2_14;
            int v2_12 = v0_0.b("android.widget.TextView").F("从手机相册选择").s(3000);
            if (v2_12 == 0) {
                v2_14 = 0;
            } else {
                int v2_13 = v2_12.toAuto();
                if (v2_13 == 0) {
                } else {
                    String v12_2 = v2_13.text();
                    android.graphics.Rect v13 = v2_13.bounds();
                    StringBuilder v14_1 = new StringBuilder();
                    v14_1.append("点击  text=");
                    v14_1.append(v12_2);
                    v14_1.append(" bounds=");
                    v14_1.append(v13);
                    com.yunke.rpa.util.ByAuto v4_2 = new Object[0];
                    timber.log.Timber.a.a(v14_1.toString(), v4_2);
                    v0_0.c(v2_13.unwrap());
                    v0_0.h(1500);
                    v2_14 = kotlin.l.a;
                }
            }
            if (v2_14 != 0) {
                int v2_19 = v0_0.b("android.widget.TextView").G("访问照片、视频").s(2000);
                if ((v2_19 != 0) && (v2_19.toAuto() != null)) {
                    android.view.accessibility.AccessibilityNodeInfo v1_15 = v0_0.b("android.widget.TextView").G("允许").s(1500);
                    if (v1_15 != null) {
                        android.view.accessibility.AccessibilityNodeInfo v1_16 = v1_15.toAuto();
                        if (v1_16 != null) {
                            v0_0.c(v1_16.unwrap());
                            v0_0.h(1000);
                        }
                    }
                }
                long v0_2 = v0_0.b("androidx.recyclerview.widget.RecyclerView").s(100);
                if (v0_2 != 0) {
                    long v0_3 = v0_2.toAuto();
                    if (v0_3 != 0) {
                        android.view.accessibility.AccessibilityNodeInfo v1_3 = v0_3.childCount();
                        int v2_0 = 0;
                        while (v2_0 < v1_3) {
                            com.yunke.rpa.model.UiObjectByAuto v3_1 = v0_3.child(v2_0);
                            if (v3_1 == null) {
                                break;
                            }
                            com.yunke.rpa.model.UiObjectByAuto v3_2 = v3_1.toAuto();
                            if (v3_2 == null) {
                                break;
                            }
                            int v5_4;
                            com.yunke.rpa.util.ByAuto v4_1 = com.yunke.rpa.util.ByAuto.a;
                            int v5_3 = v3_2.findOne(v4_1.b("CheckBox"));
                            if (v5_3 == 0) {
                                v5_4 = 0;
                            } else {
                                v5_4 = v5_3.toAuto();
                            }
                            if (v5_4 == 0) {
                                v2_0++;
                            } else {
                                v4_1.c(v3_2.unwrap());
                                v4_1.h(5000);
                                break;
                            }
                        }
                        long v0_6 = com.yunke.rpa.util.ByAuto.a;
                        android.view.accessibility.AccessibilityNodeInfo v1_7 = v0_6.b("android.widget.Button").F("完成").s(8000);
                        if (v1_7 != null) {
                            android.view.accessibility.AccessibilityNodeInfo v1_8 = v1_7.toAuto();
                            if (v1_8 != null) {
                                if (!v1_8.click()) {
                                    v0_6.c(v1_8.unwrap());
                                }
                                v0_6.h(3000);
                                v7 = kotlin.l.a;
                            }
                        }
                        if (v7 != null) {
                            return 1;
                        } else {
                            android.view.accessibility.AccessibilityNodeInfo v1_10 = new Object[0];
                            timber.log.Timber.a.r("未找到 完成1", v1_10);
                            return 0;
                        }
                    }
                }
                return 0;
            } else {
                android.view.accessibility.AccessibilityNodeInfo v1_11 = new Object[0];
                timber.log.Timber.a.r("未找到 从手机相册选择", v1_11);
                return 0;
            }
        } else {
            android.view.accessibility.AccessibilityNodeInfo v1_12 = new Object[0];
            timber.log.Timber.a.r("未找到 修改封面", v1_12);
            return 0;
        }
    }

    public static boolean e(long p16, String p18, String p19, boolean p20, j4.l p21, j4.a p22, com.yunke.rpa.business.scripts.wechatvideo.a p23)
    {
        timber.log.Timber$a v8_11;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "checkPopupThread");
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("进入发现页面");
        com.yunke.rpa.business.scripts.wechatvideo.c v3_5 = timber.log.Timber.a;
        int v6_0 = new Object[0];
        v3_5.a("查找视频号", v6_0);
        int v6_1 = com.yunke.rpa.util.ByAuto.a;
        timber.log.Timber$a v8_9 = v6_1.b("TextView").y("com.tencent.mm:id/icon_tv").F("发现").s(10000);
        String v11_1 = 0;
        if (v8_9 == null) {
            v8_11 = 0;
        } else {
            timber.log.Timber$a v8_10 = v8_9.toAuto();
            if (v8_10 == null) {
            } else {
                long v12_4 = v8_10.text();
                Object[] v13_0 = v8_10.bounds();
                long v14_5 = new StringBuilder();
                v14_5.append("点击  text=");
                v14_5.append(v12_4);
                v14_5.append(" bounds=");
                v14_5.append(v13_0);
                Object[] v13_1 = new Object[0];
                v3_5.a(v14_5.toString(), v13_1);
                v8_10.clicks();
                v6_1.h(2000);
                v8_11 = kotlin.l.a;
            }
        }
        if (v8_11 != null) {
            timber.log.Timber$a v8_12;
            com.yunke.rpa.business.scripts.wechatvideo.c v3_17 = com.yunke.rpa.util.BySelector.o(v6_1.b("TextView").K("视频号"), 0, 1, 0);
            if (v3_17 == null) {
                v8_12 = 0;
            } else {
                v8_12 = new java.util.ArrayList(kotlin.collections.p.t(v3_17, 10));
                com.yunke.rpa.business.scripts.wechatvideo.c v3_18 = v3_17.iterator();
                while (v3_18.hasNext()) {
                    v8_12.add(((com.yunke.rpa.model.UiObject) v3_18.next()).toAuto());
                }
            }
            if ((v8_12 != null) && (!v8_12.isEmpty())) {
                com.yunke.rpa.business.scripts.wechatvideo.c v3_21 = com.yunke.rpa.util.ByAuto.a;
                v3_21.c(((com.yunke.rpa.model.UiObjectByAuto) kotlin.collections.CollectionsKt___CollectionsKt.c0(v8_12)).unwrap());
                v3_21.h(2000);
                p23.a = 1;
                if (!p23.isInterrupted()) {
                    p23.interrupt();
                }
                String v2_4;
                String v2_2 = v3_21.b("ImageView").i("个人中心").s(3000);
                if (v2_2 == null) {
                    v2_4 = 0;
                } else {
                    String v2_3 = v2_2.toAuto();
                    if (v2_3 == null) {
                    } else {
                        long v14_0 = new Object[0];
                        timber.log.Timber.a.a("点击 个人中心", v14_0);
                        v2_3.clicks();
                        v3_21.h(2500);
                        v2_4 = kotlin.l.a;
                    }
                }
                if (v2_4 != null) {
                    com.yunke.rpa.business.scripts.wechatvideo.f.h();
                    String v2_7 = v3_21.b("TextView").F("发起直播").s(3000);
                    if (v2_7 != null) {
                        String v2_8 = v2_7.toAuto();
                        if (v2_8 != null) {
                            String v11_0 = new Object[0];
                            timber.log.Timber.a.a("点击 发起直播", v11_0);
                            v2_8.clicks();
                            v3_21.h(4000);
                            v11_1 = kotlin.l.a;
                        }
                    }
                    if (v11_1 != null) {
                        String v2_11 = v3_21.b("TextView").F("直播").s(3000);
                        if (v2_11 != null) {
                            String v2_12 = v2_11.toAuto();
                            if (v2_12 != null) {
                                Object[] v5_0 = new Object[0];
                                timber.log.Timber.a.a("点击 直播", v5_0);
                                v2_12.clicks();
                                v3_21.h(3000);
                            }
                        }
                        boolean v1_1;
                        com.android.lib.base.utils.a.c("com.tencent.mm");
                        if (v3_21.b("TextView").I(kotlin.collections.o.m(new String[] {"简易版", "完整版"}))).s(2000) != null) {
                            v1_1 = com.yunke.rpa.business.scripts.wechatvideo.f.i(p19, p20, p21);
                        } else {
                            v1_1 = com.yunke.rpa.business.scripts.wechatvideo.f.f(p19, p20, p21);
                        }
                        if (v1_1) {
                            com.yunke.rpa.business.scripts.wechatvideo.c v3_9 = new com.yunke.rpa.business.scripts.wechatvideo.c(p16, p18);
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.tencent.mm", "packageName");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v3_9, "delegate");
                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = v3_9;
                            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = "com.tencent.mm";
                            Thread.sleep(2000);
                            com.yunke.rpa.business.scripts.wechatvideo.g.a = 1;
                            com.yunke.rpa.YKRpaService.Companion.getInstance().setLiving(1);
                            p22.invoke();
                        }
                        return v1_1;
                    } else {
                        String v2_14 = new Object[0];
                        timber.log.Timber.a.r("未找到 发起直播", v2_14);
                        if (p21 != null) {
                            p21.invoke("未找到 发起直播");
                        }
                        return 0;
                    }
                } else {
                    String v2_16 = new Object[0];
                    timber.log.Timber.a.r("未找到 个人中心", v2_16);
                    if (p21 != null) {
                        p21.invoke("未找到 个人中心");
                    }
                    return 0;
                }
            } else {
                String v2_17 = new Object[0];
                timber.log.Timber.a.r("发现页未找到视频号", v2_17);
                if (p21 != null) {
                    p21.invoke("发现页未找到视频号");
                }
                return 0;
            }
        } else {
            com.yunke.rpa.YKRpaService v0_8 = new Object[0];
            v3_5.r("未找到 发现按钮", v0_8);
            if (p21 != null) {
                p21.invoke("未找到 发现按钮");
            }
            return 0;
        }
    }

    public static boolean f(String p16, boolean p17, j4.l p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "title");
        com.yunke.rpa.util.ByAuto v2_1 = com.yunke.rpa.util.ByAuto.a;
        Object[] v3_0 = v2_1.j("申请获取位置权限").s(3000);
        if ((v3_0 != null) && (v3_0.toAuto() != null)) {
            Object[] v3_4 = v2_1.i("允许").s(1000);
            if (v3_4 != null) {
                Object[] v3_6 = v3_4.toAuto();
                if (v3_6 != null) {
                    v3_6.clicks();
                }
            }
            v2_1.h(2000);
        }
        if (p17) {
            ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备设置封面");
            if (!com.yunke.rpa.business.scripts.wechatvideo.f.d()) {
                if (p18 != null) {
                    p18.invoke("封面设置失败");
                }
                return 0;
            }
        }
        if (p16.length() != 0) {
            String v10_13 = com.yunke.rpa.windows.a1.a;
            ((com.yunke.rpa.windows.a1) v10_13.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备设置主题");
            ((com.yunke.rpa.windows.a1) v10_13.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备设置主题");
            String v10_18 = v2_1.e("修改封面按钮").s(1500);
            if (v10_18 != null) {
                String v10_19 = v10_18.toAuto();
                if (v10_19 != null) {
                    String v10_20 = v10_19.parent();
                    if (v10_20 != null) {
                        String v10_21 = v10_20.toAuto();
                        if (v10_21 != null) {
                            if (v10_21.childCount() >= 2) {
                                timber.log.Timber$a v4_8 = v10_21.child(1);
                                if (v4_8 != null) {
                                    timber.log.Timber$a v4_10 = v4_8.toAuto();
                                    if (v4_10 != null) {
                                        v4_10.clicks();
                                    }
                                }
                                v2_1.h(1500);
                                timber.log.Timber$a v4_13 = v2_1.b("android.widget.EditText").s(1000);
                                if (v4_13 == null) {
                                    if (com.yunke.api.live.CameraStateManager.a.f()) {
                                        com.yunke.rpa.model.UiObjectByAuto v0_9 = v2_1.b("android.widget.TextView").F("翻转镜头").s(2500);
                                        if (v0_9 != null) {
                                            com.yunke.rpa.model.UiObjectByAuto v0_10 = v0_9.toAuto();
                                            if (v0_10 != null) {
                                                String v10_0 = new Object[0];
                                                timber.log.Timber.a.a("点击 翻转", v10_0);
                                                v0_10.clicks();
                                                v2_1.h(1500);
                                            }
                                        }
                                    }
                                    com.yunke.rpa.model.UiObjectByAuto v0_15;
                                    com.yunke.rpa.business.scripts.wechatvideo.f.j();
                                    com.yunke.rpa.model.UiObjectByAuto v0_13 = v2_1.b("android.widget.TextView").F("开始直播").s(2000);
                                    if (v0_13 == null) {
                                        v0_15 = 0;
                                    } else {
                                        com.yunke.rpa.model.UiObjectByAuto v0_14 = v0_13.toAuto();
                                        if (v0_14 == null) {
                                        } else {
                                            ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
                                            com.yunke.rpa.windows.a1.a("准备开始直播");
                                            timber.log.Timber$a v12_0 = new Object[0];
                                            timber.log.Timber.a.a("点击 开始直播", v12_0);
                                            v0_14.clicks();
                                            v2_1.h(5000);
                                            v0_15 = kotlin.l.a;
                                        }
                                    }
                                    if (v0_15 != null) {
                                        com.yunke.rpa.model.UiObjectByAuto v0_18 = v2_1.i("同意并继续").s(3000);
                                        if (v0_18 != null) {
                                            com.yunke.rpa.model.UiObjectByAuto v0_19 = v0_18.toAuto();
                                            if (v0_19 != null) {
                                                String v13_1 = v0_19.text();
                                                Object[] v14_2 = v0_19.bounds();
                                                StringBuilder v15_1 = new StringBuilder();
                                                v15_1.append("点击  text=");
                                                v15_1.append(v13_1);
                                                v15_1.append(" bounds=");
                                                v15_1.append(v14_2);
                                                Object[] v14_3 = new Object[0];
                                                timber.log.Timber.a.a(v15_1.toString(), v14_3);
                                                v2_1.c(v0_19.unwrap());
                                            }
                                        }
                                        com.yunke.rpa.model.UiObjectByAuto v0_23 = v2_1.b("android.widget.TextView").I(kotlin.collections.o.m(new String[] {"开始", "开始直播"}))).s(1000);
                                        if (v0_23 != null) {
                                            com.yunke.rpa.model.UiObjectByAuto v0_24 = v0_23.toAuto();
                                            if (v0_24 != null) {
                                                String v5_3 = v0_24.text();
                                                android.graphics.Rect v8_1 = v0_24.bounds();
                                                StringBuilder v9_1 = new StringBuilder();
                                                v9_1.append("点击  text=");
                                                v9_1.append(v5_3);
                                                v9_1.append(" bounds=");
                                                v9_1.append(v8_1);
                                                Object[] v3_5 = new Object[0];
                                                timber.log.Timber.a.a(v9_1.toString(), v3_5);
                                                v0_24.clicks();
                                                v2_1.h(5000);
                                            }
                                        }
                                        return 1;
                                    } else {
                                        if (p18 != null) {
                                            p18.invoke("开始直播 未找到");
                                        }
                                        return 0;
                                    }
                                } else {
                                    timber.log.Timber$a v4_14 = v4_13.toAuto();
                                    if (v4_14 == null) {
                                    } else {
                                        v4_14.setText(p16);
                                        v2_1.h(1000);
                                        com.yunke.rpa.model.UiObjectByAuto v0_1 = v2_1.i("完成").s(2000);
                                        if (v0_1 == null) {
                                        } else {
                                            com.yunke.rpa.model.UiObjectByAuto v0_2 = v0_1.toAuto();
                                            if (v0_2 == null) {
                                            } else {
                                                v0_2.clicks();
                                                v2_1.h(2000);
                                            }
                                        }
                                    }
                                }
                            } else {
                                timber.log.Timber$a v4_0 = new Object[0];
                                timber.log.Timber.a.r("设置主题失败", v4_0);
                            }
                        }
                    }
                    timber.log.Timber$a v4_1 = new Object[0];
                    timber.log.Timber.a.r("设置主题失败", v4_1);
                }
            }
        }
    }

    public static void h()
    {
        String v0_0 = com.yunke.rpa.util.ByAuto.a;
        Object[] v2_11 = v0_0.b("android.widget.TextView").H("人关注").s(1000);
        if (v2_11 != null) {
            Object[] v2_0 = v2_11.toAuto();
            if (v2_0 != null) {
                Object[] v2_1 = v2_0.parent();
                if (v2_1 != null) {
                    Object[] v2_2 = v2_1.toAuto();
                    if (v2_2 != null) {
                        if (v2_2.childCount() <= 1) {
                            timber.log.Timber$a v1_1 = new Object[0];
                            timber.log.Timber.a.r("未获取到昵称", v1_1);
                            return;
                        } else {
                            Object[] v2_4;
                            Object[] v2_3 = v2_2.child(0);
                            if (v2_3 == null) {
                                v2_4 = 0;
                            } else {
                                v2_4 = v2_3.toAuto();
                            }
                            if (v2_4 == null) {
                                v1_1 = new Object[0];
                                timber.log.Timber.a.r("未获取到昵称", v1_1);
                                return;
                            } else {
                                String v0_2 = v2_4.findOne(v0_0.b("android.widget.TextView"));
                                if (v0_2 == null) {
                                    v1_1 = new Object[0];
                                    timber.log.Timber.a.r("未获取到昵称", v1_1);
                                    return;
                                } else {
                                    String v0_3 = v0_2.toAuto();
                                    if (v0_3 == null) {
                                        v1_1 = new Object[0];
                                        timber.log.Timber.a.r("未获取到昵称", v1_1);
                                        return;
                                    } else {
                                        String v0_5 = v0_3.text();
                                        com.yunke.rpa.business.scripts.wechatvideo.f.b(v0_5);
                                        Object[] v2_8 = new StringBuilder();
                                        v2_8.append("获取昵称：");
                                        v2_8.append(v0_5);
                                        Object[] v2_9 = new Object[0];
                                        timber.log.Timber.a.a(v2_8.toString(), v2_9);
                                    }
                                }
                            }
                        }
                    }
                }
                return;
            }
        }
        v1_1 = new Object[0];
        timber.log.Timber.a.r("未获取到昵称", v1_1);
        return;
    }

    public static boolean i(String p18, boolean p19, j4.l p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "title");
        String v2_2 = com.yunke.rpa.util.ByAuto.a;
        String v3_0 = v2_2.j("申请获取位置权限").s(3000);
        if ((v3_0 != null) && (v3_0.toAuto() != null)) {
            String v3_4 = v2_2.i("允许").s(1000);
            if (v3_4 != null) {
                String v3_5 = v3_4.toAuto();
                if (v3_5 != null) {
                    v3_5.clicks();
                }
            }
            v2_2.h(2000);
        }
        String v3_6 = com.yunke.rpa.windows.a1.a;
        ((com.yunke.rpa.windows.a1) v3_6.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("准备开播页");
        int v10_14 = v2_2.i("直播").s(3000);
        if (v10_14 != 0) {
            int v10_16 = v10_14.toAuto();
            if (v10_16 != 0) {
                v10_16.clicks();
                v2_2.h(3000);
            }
        }
        int v10_20 = v2_2.i("简易版").s(2000);
        if (v10_20 != 0) {
            int v10_21 = v10_20.toAuto();
            if (v10_21 != 0) {
                v10_21.clicks();
                v2_2.h(2000);
                int v10_24 = v2_2.i("完整版").s(2000);
                if (v10_24 != 0) {
                    int v10_25 = v10_24.toAuto();
                    if (v10_25 != 0) {
                        v10_25.clicks();
                        v2_2.h(2000);
                    }
                }
            }
        }
        Object[] v6_11;
        int v10_28 = v2_2.i("画面").s(3000);
        if (v10_28 == 0) {
            v6_11 = 0;
        } else {
            int v10_29 = v10_28.toAuto();
            if (v10_29 == 0) {
            } else {
                kotlin.l v11_2 = v10_29.text();
                Object[] v6_12 = v10_29.bounds();
                StringBuilder v7_19 = new StringBuilder();
                v7_19.append("点击  text=");
                v7_19.append(v11_2);
                v7_19.append(" bounds=");
                v7_19.append(v6_12);
                StringBuilder v7_20 = new Object[0];
                timber.log.Timber.a.a(v7_19.toString(), v7_20);
                v10_29.clicks();
                v2_2.h(2000);
                v6_11 = kotlin.l.a;
            }
        }
        if (v6_11 != null) {
            Object[] v6_0 = com.yunke.api.live.CameraStateManager.a;
            if (v6_0.f()) {
                long v4_0;
                ((com.yunke.rpa.windows.a1) v3_6.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备翻转摄像头");
                StringBuilder v7_4 = v2_2.e("翻转按钮").s(3000);
                if (v7_4 == null) {
                    v4_0 = 0;
                } else {
                    StringBuilder v7_5 = v7_4.toAuto();
                    if (v7_5 == null) {
                    } else {
                        long v4_1 = v7_5.desc();
                        Object[] v5_0 = v7_5.bounds();
                        int v10_1 = new StringBuilder();
                        v10_1.append("点击  text=");
                        v10_1.append(v4_1);
                        v10_1.append(" bounds=");
                        v10_1.append(v5_0);
                        Object[] v5_1 = new Object[0];
                        timber.log.Timber.a.a(v10_1.toString(), v5_1);
                        v7_5.clicks();
                        v2_2.h(3500);
                        v2_2.a();
                        v2_2.h(2000);
                        v4_0 = kotlin.l.a;
                    }
                }
                if (v4_0 == 0) {
                    String v2_5 = new Object[0];
                    timber.log.Timber.a.r("未找到 翻转", v2_5);
                    if (p20 != null) {
                        p20.invoke("未找到 翻转");
                    }
                    return 0;
                }
            }
            if (p18.length() != 0) {
                ((com.yunke.rpa.windows.a1) v3_6.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备设置标题");
                Object[] v5_4 = v2_2.k("填写").H("主题可吸引更多观众").s(6000);
                if (v5_4 != null) {
                    Object[] v5_5 = v5_4.toAuto();
                    if (v5_5 != null) {
                        long v4_13;
                        kotlin.l v11_0 = timber.log.Timber.a;
                        StringBuilder v9_2 = v5_5.text();
                        int v10_2 = v5_5.bounds();
                        Object[] v14_1 = new StringBuilder();
                        v14_1.append("点击  text=");
                        v14_1.append(v9_2);
                        v14_1.append(" bounds=");
                        v14_1.append(v10_2);
                        Object[] v14_2 = new Object[0];
                        v11_0.a(v14_1.toString(), v14_2);
                        v2_2.c(v5_5.unwrap());
                        v2_2.h(2000);
                        long v4_12 = v2_2.b("android.widget.EditText").K("填写").H("主题可吸引更多观众").s(6000);
                        if (v4_12 == 0) {
                            v4_13 = 0;
                        } else {
                            v4_13 = v4_12.toAuto();
                        }
                        if (v4_13 != 0) {
                            int v10_5;
                            String v0_5;
                            Object[] v5_9 = new Object[0];
                            v11_0.a("输入title", v5_9);
                            v4_13.setText(p18);
                            v2_2.h(1000);
                            String v0_3 = v2_2.i("完成").s(2000);
                            if (v0_3 == null) {
                                v10_5 = 0;
                                v0_5 = 0;
                            } else {
                                String v0_4 = v0_3.toAuto();
                                if (v0_4 == null) {
                                } else {
                                    long v4_16 = v0_4.text();
                                    Object[] v5_10 = v0_4.bounds();
                                    StringBuilder v7_9 = new StringBuilder();
                                    v7_9.append("点击  text=");
                                    v7_9.append(v4_16);
                                    v7_9.append(" bounds=");
                                    v7_9.append(v5_10);
                                    v10_5 = 0;
                                    Object[] v5_11 = new Object[0];
                                    v11_0.a(v7_9.toString(), v5_11);
                                    v2_2.c(v0_4.unwrap());
                                    v2_2.h(2000);
                                    v0_5 = kotlin.l.a;
                                }
                            }
                            if (v0_5 == null) {
                                String v0_7 = new Object[v10_5];
                                v11_0.r("未找到 完成按钮", v0_7);
                                if (p20 != null) {
                                    p20.invoke("未找到 完成按钮");
                                }
                                return v10_5;
                            }
                        }
                    }
                }
            }
            if (p19) {
                ((com.yunke.rpa.windows.a1) v3_6.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备设置封面");
                if (!com.yunke.rpa.business.scripts.wechatvideo.f.d()) {
                    if (p20 != null) {
                        p20.invoke("封面设置失败");
                    }
                    return 0;
                }
            }
            if (v6_0.f()) {
                String v0_18;
                ((com.yunke.rpa.windows.a1) v3_6.getValue()).getClass();
                com.yunke.rpa.windows.a1.a("准备翻转摄像头");
                String v0_16 = v2_2.e("翻转按钮").s(3000);
                if (v0_16 == null) {
                    v0_18 = 0;
                } else {
                    String v0_17 = v0_16.toAuto();
                    if (v0_17 == null) {
                    } else {
                        Object[] v5_12 = v0_17.desc();
                        Object[] v6_2 = v0_17.bounds();
                        StringBuilder v7_11 = new StringBuilder();
                        v7_11.append("点击  text=");
                        v7_11.append(v5_12);
                        v7_11.append(" bounds=");
                        v7_11.append(v6_2);
                        Object[] v6_3 = new Object[0];
                        timber.log.Timber.a.a(v7_11.toString(), v6_3);
                        v0_17.clicks();
                        v2_2.h(3500);
                        v2_2.a();
                        v2_2.h(2000);
                        v0_18 = kotlin.l.a;
                    }
                }
                if (v0_18 == null) {
                    String v2_4 = new Object[0];
                    timber.log.Timber.a.r("未找到 翻转", v2_4);
                    if (p20 != null) {
                        p20.invoke("未找到 翻转");
                    }
                    return 0;
                }
            }
            kotlin.l v11_1;
            int v10_9;
            com.yunke.rpa.business.scripts.wechatvideo.f.j();
            ((com.yunke.rpa.windows.a1) v3_6.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备开始直播");
            String v3_8 = v2_2.i("开始").s(3000);
            if (v3_8 == null) {
                v10_9 = 0;
                v11_1 = 0;
            } else {
                String v3_9 = v3_8.toAuto();
                if (v3_9 == null) {
                } else {
                    StringBuilder v7_12 = v3_9.text();
                    Object[] v8_2 = v3_9.bounds();
                    StringBuilder v9_7 = new StringBuilder();
                    v9_7.append("点击  text=");
                    v9_7.append(v7_12);
                    v9_7.append(" bounds=");
                    v9_7.append(v8_2);
                    v10_9 = 0;
                    Object[] v8_3 = new Object[0];
                    timber.log.Timber.a.a(v9_7.toString(), v8_3);
                    v3_9.clicks();
                    v2_2.h(5000);
                    v11_1 = kotlin.l.a;
                }
            }
            if (v11_1 != null) {
                String v3_12 = v2_2.i("同意并继续").s(3000);
                if (v3_12 != null) {
                    String v3_13 = v3_12.toAuto();
                    if (v3_13 != null) {
                        StringBuilder v7_14 = v3_13.text();
                        Object[] v8_4 = v3_13.bounds();
                        StringBuilder v9_9 = new StringBuilder();
                        v9_9.append("点击  text=");
                        v9_9.append(v7_14);
                        v9_9.append(" bounds=");
                        v9_9.append(v8_4);
                        Object[] v8_5 = new Object[0];
                        timber.log.Timber.a.a(v9_9.toString(), v8_5);
                        v2_2.c(v3_13.unwrap());
                    }
                }
                String v3_17 = v2_2.i("选择直播分类").s(3000);
                if ((v3_17 == null) || (v3_17.toAuto() == null)) {
                    String v0_24 = v2_2.i("开始").s(3000);
                    if (v0_24 != null) {
                        String v0_25 = v0_24.toAuto();
                        if (v0_25 != null) {
                            String v3_19 = v0_25.text();
                            Object[] v6_9 = v0_25.bounds();
                            StringBuilder v7_17 = new StringBuilder();
                            v7_17.append("点击  text=");
                            v7_17.append(v3_19);
                            v7_17.append(" bounds=");
                            v7_17.append(v6_9);
                            Object[] v6_10 = new Object[0];
                            timber.log.Timber.a.a(v7_17.toString(), v6_10);
                            v0_25.clicks();
                            v2_2.h(5000);
                        }
                    }
                    return 1;
                } else {
                    com.yunke.rpa.business.scripts.wechatvideo.g.a = 0;
                    if (p20 != null) {
                        p20.invoke("请您先选择类型在开播");
                    }
                    return 0;
                }
            } else {
                String v2_3 = new Object[v10_9];
                timber.log.Timber.a.r("未找到 开始按钮", v2_3);
                if (p20 != null) {
                    p20.invoke("未找到 开始按钮");
                }
                return v10_9;
            }
        } else {
            String v2_6 = new Object[0];
            timber.log.Timber.a.r("未找到 画面", v2_6);
            if (p20 != null) {
                p20.invoke("未找到 画面");
            }
            return 0;
        }
    }

    public static void j()
    {
        if (com.yunke.api.home.i.a.a()) {
            ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
            com.yunke.rpa.windows.a1.a("准备选择横屏");
            timber.log.Timber$a v0_1 = com.yunke.rpa.util.ByAuto.a;
            String v2_2 = v0_1.b("android.widget.TextView").K("更多").s(3000);
            if (v2_2 != null) {
                String v2_3 = v2_2.toAuto();
                if (v2_3 != null) {
                    v2_3.clicks();
                    v0_1.h(2000);
                }
            }
            timber.log.Timber$a v0_4;
            Object[] v1_3 = v0_1.b("android.widget.TextView").K("横屏").s(3000);
            if (v1_3 == null) {
                v0_4 = 0;
            } else {
                Object[] v1_4 = v1_3.toAuto();
                if (v1_4 == null) {
                } else {
                    String v4_0 = v1_4.text();
                    Object[] v7_0 = v1_4.bounds();
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append("点击  text=");
                    v8_1.append(v4_0);
                    v8_1.append(" bounds=");
                    v8_1.append(v7_0);
                    Object[] v7_1 = new Object[0];
                    timber.log.Timber.a.a(v8_1.toString(), v7_1);
                    v1_4.clicks();
                    v0_1.h(2000);
                    v0_4 = kotlin.l.a;
                }
            }
            if (v0_4 == null) {
                Object[] v1_5 = new Object[0];
                timber.log.Timber.a.r("未找到 横屏选项", v1_5);
            }
        }
        return;
    }

    public final Object a(kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessage$1 v0_2;
        if (!(p6 instanceof com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessage$1)) {
            v0_2 = new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessage$1(this, p6);
        } else {
            v0_2 = ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessage$1) p6);
            Object v1_2 = ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessage$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessage$1) p6).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v6_1);
                if ((!com.yunke.rpa.business.scripts.wechatvideo.g.c) && ((com.yunke.rpa.business.scripts.wechatvideo.g.a) && (!com.yunke.rpa.business.scripts.wechatvideo.g.b))) {
                    kotlin.l v4_0 = 0;
                    java.util.Iterator v6_7 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.ByAuto.a.f("com.tencent.mm:id/i8m"), 0, 1, 0);
                    if (v6_7 != null) {
                        java.util.ArrayList v2_4 = new java.util.ArrayList(kotlin.collections.p.t(v6_7, 10));
                        java.util.Iterator v6_8 = v6_7.iterator();
                        while (v6_8.hasNext()) {
                            v2_4.add(((com.yunke.rpa.model.UiObject) v6_8.next()).toAuto());
                        }
                        com.yunke.rpa.business.scripts.wechatvideo.f.c(v2_4);
                        v4_0 = kotlin.l.a;
                    }
                    if (v4_0 != null) {
                        kotlin.Result.constructor-impl(kotlin.l.a);
                    } else {
                        v0_2.label = 1;
                        if (this.g(v0_2) != v1_1) {
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return kotlin.l.a;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_3 = new IllegalStateException;
                    v5_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_3;
                } else {
                    kotlin.e.b(v6_1);
                }
            }
        } catch (Object v5_4) {
            kotlin.Result.constructor-impl(kotlin.e.a(v5_4));
        }
        return kotlin.l.a;
    }

    public final Object g(kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        String v0_14;
        if (!(p9 instanceof com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessageByRecyclerView$1)) {
            v0_14 = new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessageByRecyclerView$1(this, p9);
        } else {
            v0_14 = ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessageByRecyclerView$1) p9);
            String v1_2 = ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessageByRecyclerView$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoHelper$findMessageByRecyclerView$1) p9).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.flow.q v4_2 = v0_14;
        java.util.ArrayList v8_1 = v4_2.result;
        int v9_1 = kotlin.coroutines.intrinsics.a.e();
        String v0_11 = v4_2.label;
        if (v0_11 == null) {
            kotlin.e.b(v8_1);
            String v1_1 = com.yunke.rpa.util.ByAuto.a.b("androidx.recyclerview.widget.RecyclerView");
            v4_2.label = 1;
            v8_1 = com.yunke.rpa.util.BySelector.w(v1_1, 0, v4_2, 1, 0);
            if (v8_1 == v9_1) {
                return v9_1;
            }
        } else {
            if (v0_11 != 1) {
                java.util.ArrayList v8_4 = new IllegalStateException;
                v8_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_4;
            } else {
                kotlin.e.b(v8_1);
            }
        }
        java.util.ArrayList v8_5 = ((com.yunke.rpa.model.UiObject) v8_1);
        if (v8_5 != null) {
            int v9_4 = v8_5.getChildCount();
            if (v9_4 != 0) {
                String v1_4 = new java.util.ArrayList();
                int v9_2 = (v9_4 - 1);
                while ((-1 < v9_2) && (v1_4.size() < 10)) {
                    String v0_2 = v8_5.getChild(v9_2);
                    if (v0_2 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                        kotlinx.coroutines.flow.q v4_1 = 0;
                        String v0_4;
                        if (v0_2.getChildCount() <= 0) {
                            String v0_3 = v0_2.getText();
                            if (v0_3 != null) {
                                v0_4 = v0_3.toString();
                                v4_1 = v0_4;
                            }
                        } else {
                            String v0_5 = v0_2.getChild(0);
                            if (v0_5 != null) {
                                if (v0_5.getChildCount() <= 0) {
                                    String v0_6 = v0_5.getText();
                                    if (v0_6 != null) {
                                        v0_4 = v0_6.toString();
                                    }
                                } else {
                                    String v0_7 = v0_5.getChild(0);
                                    if (v0_7 != null) {
                                        String v0_8 = v0_7.getText();
                                        if (v0_8 != null) {
                                            v0_4 = v0_8.toString();
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                        if ((v4_1 != null) && (v4_1.length() != 0)) {
                            v1_4.add(v4_1);
                        }
                    }
                    v9_2--;
                }
                kotlin.collections.v.Q(v1_4);
                java.util.ArrayList v8_6 = new java.util.ArrayList;
                v8_6();
                int v9_5 = v1_4.size();
                String v0_1 = 0;
                while (v0_1 < v9_5) {
                    kotlinx.coroutines.flow.q v4_0 = v1_4.get(v0_1);
                    v0_1++;
                    if (!com.yunke.rpa.business.scripts.wechatvideo.g.g.contains(((String) v4_0))) {
                        v8_6.add(v4_0);
                    }
                }
                int v9_6 = v8_6.size();
                String v0_17 = 0;
                while (v0_17 < v9_6) {
                    String v1_7 = v8_6.get(v0_17);
                    v0_17++;
                    String v1_8 = ((String) v1_7);
                    kotlinx.coroutines.flow.q v4_8 = com.yunke.rpa.business.scripts.wechatvideo.g.g;
                    if (v4_8.size() >= 50) {
                        v4_8.removeFirst();
                    }
                    v4_8.addLast(v1_8);
                }
                int v9_7 = v8_6.size();
                String v0_18 = 0;
                while (v0_18 < v9_7) {
                    String v1_5 = v8_6.get(v0_18);
                    v0_18++;
                    String v1_6 = ((String) v1_5);
                    kotlinx.coroutines.flow.q v4_5 = timber.log.Timber.a.v("WX");
                    String v5_9 = new StringBuilder();
                    v5_9.append("收到新评论：");
                    v5_9.append(v1_6);
                    Object[] v6_3 = new Object[0];
                    v4_5.k(v5_9.toString(), v6_3);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v1_6, "content");
                    com.yunke.rpa.business.scripts.wechatvideo.d.a.setValue(v1_6);
                }
            } else {
                return kotlin.l.a;
            }
        }
        return kotlin.l.a;
    }
}
