package com.yunke.helper.script;
public final class TokerTiktokGetMineWorksDetailsNewScript {
    public static final com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript a;
    private static String b;
    private static boolean c;
    private static com.yunke.repository.model.TokerExecuteUserModel d;
    private static java.util.List e;
    private static String f;
    private static int g;
    private static long h;
    public static final int i;

    static TokerTiktokGetMineWorksDetailsNewScript()
    {
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.a = new com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript();
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.b = "";
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.e = new java.util.ArrayList();
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.f = "";
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.i = 8;
        return;
    }

    private TokerTiktokGetMineWorksDetailsNewScript()
    {
        return;
    }

    private final void a(com.yunke.repository.model.TokerWorksDetailModel p6)
    {
        java.util.List v0_0 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.e;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_6 = v0_0.iterator();
            while (v0_6.hasNext()) {
                String v2_0 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.a;
                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0.w(((com.yunke.repository.model.TokerWorksDetailModel) v0_6.next()).getName(), 10), v2_0.w(p6.getName(), 10))) {
                    return;
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(p6.getPublishDate())) {
            p6.setWorkId(this.b(p6.getName()));
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.e.add(p6);
        }
        return;
    }

    private final String b(String p3)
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

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.g;
            if (v2_1 == null) {
                com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.g = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
                if (com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.b.length() > 0) {
                    this.l(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.b, 1);
                }
            }
        }
        return v1;
    }

    private final boolean d()
    {
        if (!this.c()) {
            int v0_1 = com.yunke.rpa.api.By.a;
            v0_1.P0(800);
            String v2_2 = v0_1.q("android.widget.TextView").n0("作品").v("作品").P(2000);
            if (v2_2 != null) {
                v2_2.q0();
                v0_1.P0(1000);
                String v2_6 = v0_1.q("android.widget.LinearLayout").w("双列视图,切换按钮").P(2000);
                if (v2_6 != null) {
                    String v2_7 = v2_6.F();
                    if (v2_7 != null) {
                        if (!kotlin.text.StringsKt.contains$default(v2_7, "关闭", 0, 2, 0)) {
                            v0_1.f();
                            v0_1.P0(500);
                        } else {
                            int v0_3 = v0_1.q("android.widget.Switch").P(2000);
                            if (v0_3 != 0) {
                                v0_3.q0();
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

    private final com.yunke.repository.db.table.TokerTiktokAvatarModel f(String p5)
    {
        Object v1_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "mContext");
        java.util.Iterator v0_4 = com.yunke.repository.db.AppDB.Companion.get(v1_0).getAppAvatarDao().queryAvatarPathByTiktokId();
        Object v2_0 = 0;
        if ((!android.text.TextUtils.isEmpty(p5)) && ((v0_4 != null) && (!v0_4.isEmpty()))) {
            java.util.Iterator v0_1 = v0_4.iterator();
            while (v0_1.hasNext()) {
                Object v1_4 = v0_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1_4).getTiktokId(), p5)) {
                    v2_0 = v1_4;
                    break;
                }
            }
            v2_0 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v2_0);
        }
        return v2_0;
    }

    private final boolean g()
    {
        okhttp3.MediaType$Companion v10_16;
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        String v1_5 = com.yunke.rpa.api.By.a;
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_13 = com.yunke.rpa.uni.BySelector.Q(v1_5.R0("我").v("我，按钮").d0("com.ss.android.ugc.aweme"), 0, 1, 0);
        String v7_4 = com.yunke.helper.script.Script.a;
        String v8_1 = v7_4.n();
        boolean v9_7 = 0;
        if (v2_13 == null) {
            v10_16 = 0;
        } else {
            v10_16 = 1;
        }
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_28;
        if (v2_13 == null) {
            v2_28 = 0;
        } else {
            com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_24 = v2_13.u0();
            if (v2_24 == null) {
            } else {
                v2_28 = Boolean.valueOf(com.yunke.rpa.uni.UiObject.u(v2_24, 0, 0, 2, 0));
            }
        }
        String v14_20;
        int v12_3 = new StringBuilder();
        v12_3.append("mineNode!=null ");
        v12_3.append(v10_16);
        v12_3.append(" click=");
        v12_3.append(v2_28);
        com.yunke.util.j.a(v8_1, v12_3.toString());
        v1_5.P0(2500);
        this.i();
        String v8_23 = v1_5.q("ImageView").w("用户头像").P(3000);
        okhttp3.MediaType$Companion v10_25 = v7_4.n();
        if (v8_23 == null) {
            v14_20 = 0;
        } else {
            v14_20 = 1;
        }
        okhttp3.RequestBody$Companion v15_5;
        if (v8_23 == null) {
            v15_5 = 0;
        } else {
            v15_5 = v8_23.l();
        }
        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_0;
        java.util.Date v3_31 = new StringBuilder();
        v3_31.append("userAvatarNode!=null ");
        v3_31.append(v14_20);
        v3_31.append(" bounds=");
        v3_31.append(v15_5);
        com.yunke.util.j.a(v10_25, v3_31.toString());
        if (v8_23 != null) {
            v2_0 = 1;
        } else {
            java.util.Date v3_0;
            v8_23 = v1_5.q("ImageView").v("添加头像").P(3000);
            com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_57 = v7_4.n();
            if (v8_23 == null) {
                v3_0 = 0;
            } else {
                v3_0 = 1;
            }
            okhttp3.MediaType$Companion v10_0;
            if (v8_23 == null) {
                v10_0 = 0;
            } else {
                v10_0 = v8_23.l();
            }
            okhttp3.RequestBody$Companion v15_1 = new StringBuilder();
            v15_1.append("userAvatarNode!=null ");
            v15_1.append(v3_0);
            v15_1.append(" bounds=");
            v15_1.append(v10_0);
            v15_1.append(" 添加头像");
            com.yunke.util.j.a(v2_57, v15_1.toString());
            v2_0 = 0;
        }
        if (v8_23 != null) {
            String v7_0;
            String v1_4 = com.yunke.rpa.uni.BySelector.G(v1_5.n(v8_23.l().right, v8_23.l().top, com.blankj.utilcode.util.g1.d(), v8_23.l().bottom).m("TextView"), 0, 1, 0);
            com.yunke.repository.db.AppDB$Companion v4_2 = v7_4.n();
            if (v1_4 == null) {
                v7_0 = 0;
            } else {
                v7_0 = 1;
            }
            okhttp3.MediaType$Companion v10_3;
            if (v1_4 == null) {
                v10_3 = 0;
            } else {
                v10_3 = Integer.valueOf(v1_4.size());
            }
            String v14_3 = new StringBuilder();
            v14_3.append("tvArray!=null ");
            v14_3.append(v7_0);
            v14_3.append(" size=");
            v14_3.append(v10_3);
            com.yunke.util.j.a(v4_2, v14_3.toString());
            if ((v1_4 != null) && (!v1_4.isEmpty())) {
                com.yunke.repository.db.AppDB$Companion v4_4 = v1_4.size();
                String v14_4 = "";
                okhttp3.RequestBody$Companion v15_3 = "";
                okhttp3.MediaType$Companion v10_5 = 0;
                while (v10_5 < v4_4) {
                    if (!this.c()) {
                        okhttp3.MultipartBody$Part$Companion v13_22 = com.yunke.helper.script.Script.a.n();
                        com.yunke.repository.model.TokerExecuteUserModel v6_37 = ((com.yunke.rpa.uni.UiObject) v1_4.get(v10_5)).Q0();
                        boolean v9_19 = new StringBuilder();
                        v9_19.append("tvArray[");
                        v9_19.append(v10_5);
                        v9_19.append("] ");
                        v9_19.append(v6_37);
                        v9_19.append(" ");
                        com.yunke.util.j.a(v13_22, v9_19.toString());
                        if (v10_5 == null) {
                            v14_4 = ((com.yunke.rpa.uni.UiObject) v1_4.get(v10_5)).Q0();
                        } else {
                            if (v10_5 == 1) {
                                com.yunke.repository.model.TokerExecuteUserModel v6_43 = ((com.yunke.rpa.uni.UiObject) v1_4.get(v10_5)).Q0();
                                if ((v6_43.length() <= 0) || (!kotlin.text.StringsKt.startsWith$default(v6_43, "抖音号", 0, 2, 0))) {
                                    v15_3 = "";
                                } else {
                                    com.yunke.repository.model.TokerExecuteUserModel v6_44 = v6_43.substring(4);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_44, "this as java.lang.String).substring(startIndex)");
                                    v15_3 = kotlin.text.StringsKt.trim(v6_44).toString();
                                }
                            }
                        }
                        v10_5++;
                        v9_7 = 0;
                    } else {
                        return v9_7;
                    }
                }
                String v1_6 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v1_6 = 0;
                }
                v1_6.setNickName(v14_4);
                String v1_7 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                if (v1_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v1_7 = 0;
                }
                String v11_2;
                v1_7.setThirdUserId(v15_3);
                String v1_8 = com.yunke.rpa.api.By.a;
                com.yunke.repository.model.TokerExecuteUserModel v6_2 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("获赞"), 0, 1, 0);
                okhttp3.MultipartBody$Part$Companion v13_2 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("朋友"), 0, 1, 0);
                String v16_0 = v2_0;
                int v17_0 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("关注"), 0, 1, 0);
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_9 = com.yunke.rpa.uni.BySelector.Q(v1_8.q("TextView").n0("粉丝"), 0, 1, 0);
                if (v6_2 == null) {
                    v11_2 = 0;
                } else {
                    com.yunke.repository.model.TokerExecuteUserModel v6_3 = v6_2.u0();
                    if (v6_3 == null) {
                    } else {
                        v11_2 = v6_3.I(v1_8.q("TextView"));
                    }
                }
                com.yunke.repository.model.TokerExecuteUserModel v6_5;
                if (v13_2 == null) {
                    v6_5 = 0;
                } else {
                    com.yunke.repository.model.TokerExecuteUserModel v6_4 = v13_2.u0();
                    if (v6_4 == null) {
                    } else {
                        v6_5 = v6_4.I(v1_8.q("TextView"));
                    }
                }
                boolean v9_6;
                if (v17_0 == 0) {
                    v9_6 = 0;
                } else {
                    boolean v9_5 = v17_0.u0();
                    if (!v9_5) {
                    } else {
                        v9_6 = v9_5.I(v1_8.q("TextView"));
                    }
                }
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_12;
                if (v2_9 == null) {
                    v2_12 = 0;
                } else {
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_11 = v2_9.u0();
                    if (v2_11 == null) {
                    } else {
                        v2_12 = v2_11.I(v1_8.q("TextView"));
                    }
                }
                if ((v11_2 != null) && (v11_2.size() == 2)) {
                    okhttp3.MediaType$Companion v10_11 = String.valueOf(((com.yunke.rpa.uni.UiObject) v11_2.get(0)).getText());
                    String v11_5 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                    if (v11_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_5 = 0;
                    }
                    v11_5.setLike(v10_11);
                }
                if ((v6_5 != null) && (v6_5.size() == 2)) {
                    com.yunke.repository.model.TokerExecuteUserModel v6_9 = String.valueOf(((com.yunke.rpa.uni.UiObject) v6_5.get(0)).getText());
                    String v11_6 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                    if (v11_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_6 = 0;
                    }
                    v11_6.setFriends(v6_9);
                }
                if ((v9_6) && (v9_6.size() == 2)) {
                    com.yunke.repository.model.TokerExecuteUserModel v6_14 = String.valueOf(((com.yunke.rpa.uni.UiObject) v9_6.get(0)).getText());
                    String v11_7 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                    if (v11_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_7 = 0;
                    }
                    v11_7.setFollowing(v6_14);
                }
                if ((v2_12 != null) && (v2_12.size() == 2)) {
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_17 = String.valueOf(((com.yunke.rpa.uni.UiObject) v2_12.get(0)).getText());
                    String v11_8 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                    if (v11_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_8 = 0;
                    }
                    v11_8.setFollower(v2_17);
                }
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_19 = com.yunke.helper.script.Script.a.n();
                String v11_9 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                if (v11_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_9 = 0;
                }
                com.yunke.repository.model.TokerExecuteUserModel v6_16 = v11_9.getLike();
                String v11_10 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                if (v11_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_10 = 0;
                }
                boolean v9_8 = v11_10.getFriends();
                String v11_11 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                if (v11_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_11 = 0;
                }
                okhttp3.MediaType$Companion v10_17 = v11_11.getFollowing();
                String v11_12 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                if (v11_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                    v11_12 = 0;
                }
                String v11_15;
                String v11_13 = v11_12.getFollower();
                okhttp3.MultipartBody$Part$Companion v13_8 = new StringBuilder();
                v13_8.append("个人信息标签  ");
                v13_8.append(v6_16);
                v13_8.append("---");
                v13_8.append(v9_8);
                v13_8.append("--- ");
                v13_8.append(v10_17);
                v13_8.append("---");
                v13_8.append(v11_13);
                com.yunke.util.j.a(v2_19, v13_8.toString());
                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_23 = v1_8.q("LinearLayout").V("com.ss.android.ugc.aweme:id/qno").P(3000);
                if (v2_23 == null) {
                    v11_15 = 0;
                } else {
                    v11_15 = v2_23.I(v1_8.q("TextView"));
                }
                if ((v11_15 == null) || (v11_15.size() <= 0)) {
                    okhttp3.MediaType$Companion v10_18 = 0;
                } else {
                    String v1_11 = v11_15.size();
                    java.util.Date v3_9 = "";
                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_25 = 0;
                    while (v2_25 < v1_11) {
                        com.yunke.repository.model.TokerExecuteUserModel v6_35 = String.valueOf(((com.yunke.rpa.uni.UiObject) v11_15.get(v2_25)).getText());
                        if (v2_25 != null) {
                            if (!kotlin.text.StringsKt.contains$default(v6_35, "添加", 0, 2, 0)) {
                                if (!android.text.TextUtils.isEmpty(v3_9)) {
                                    boolean v9_16 = new StringBuilder();
                                    v9_16.append(v3_9);
                                    v9_16.append(",");
                                    v9_16.append(v6_35);
                                    v3_9 = v9_16.toString();
                                } else {
                                    v3_9 = v6_35;
                                }
                            }
                        } else {
                            okhttp3.MultipartBody$Part$Companion v13_19;
                            okhttp3.MediaType$Companion v10_27 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                            if (v10_27 != null) {
                                v13_19 = v10_27;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                v13_19 = 0;
                            }
                            if (kotlin.text.StringsKt.contains$default(v6_35, "添加", 0, 2, 0)) {
                                v6_35 = "";
                            }
                            v13_19.setSign(v6_35);
                        }
                        v2_25++;
                    }
                    v10_18 = 0;
                    String v11_16 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                    if (v11_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                        v11_16 = 0;
                    }
                    v11_16.setLabels(v3_9);
                }
                if (!this.c()) {
                    int v17_1;
                    String v1_13 = this.f(v15_3);
                    if ((v1_13 != null) || (v16_0 == null)) {
                        if (v1_13 == null) {
                            v17_1 = 1;
                        } else {
                            if (v1_13.getUrl().length() != 0) {
                                com.yunke.repository.model.TokerExecuteUserModel v6_21;
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_29 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                                if (v2_29 != null) {
                                    v6_21 = v2_29;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                    v6_21 = 0;
                                }
                                v6_21.setAvatar(v1_13.getUrl());
                            } else {
                                com.yunke.repository.db.AppDB$Companion v4_9 = new java.io.File(v1_13.getImgPath());
                                java.util.Date v3_15 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v4_9.getName(), okhttp3.RequestBody.Companion.create(v4_9, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                com.yunke.repository.db.AppDB$Companion v4_11 = com.yunke.helper.script.Script.a.n();
                                String v5_3 = com.blankj.utilcode.util.k0.v(v3_15.body());
                                com.yunke.repository.model.TokerExecuteUserModel v6_25 = new StringBuilder();
                                v6_25.append("uploadAvatar ");
                                v6_25.append(v5_3);
                                v6_25.append(" ");
                                com.yunke.util.j.a(v4_11, v6_25.toString());
                                if (v3_15.body() == null) {
                                } else {
                                    String v11_18;
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_34 = ((com.yunke.entity.YunkeDataEntity) v3_15.body());
                                    if (v2_34 == null) {
                                        v11_18 = 0;
                                    } else {
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_36 = ((com.yunke.common.net.entity.FileEntity) v2_34.getData());
                                        if (v2_36 == null) {
                                        } else {
                                            v11_18 = v2_36.getFilePath();
                                        }
                                    }
                                    String v7_9;
                                    if (v11_18 != null) {
                                        v7_9 = v11_18;
                                    } else {
                                        v7_9 = "";
                                    }
                                    if (v7_9.length() <= 0) {
                                    } else {
                                        com.yunke.repository.model.TokerExecuteUserModel v6_26;
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_38 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                                        if (v2_38 != null) {
                                            v6_26 = v2_38;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                            v6_26 = 0;
                                        }
                                        v6_26.setAvatar(v7_9);
                                        java.util.Date v3_17 = com.yunke.helper.UiApp.mContext;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "mContext");
                                        com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_41 = com.yunke.repository.db.AppDB.Companion.get(v3_17).getAppAvatarDao();
                                        v1_13.setUrl(v7_9);
                                        v1_13.setUploadTime(new java.util.Date());
                                        v2_41.updateAvatar(v1_13);
                                    }
                                }
                            }
                        }
                    } else {
                        String v1_15 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(0, 0, 0, 0, 0, 31, 0);
                        v1_15.setTiktokId(v15_3);
                        v1_15.setCreateTime(new java.util.Date());
                        void v0_1 = this.r(0);
                        Thread.sleep(1000);
                        try {
                            String v11_24;
                            okhttp3.MultipartBody$Part$Companion v13_13;
                            if (!com.yunke.helper.utils.k.f()) {
                                v11_24 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).h(com.yunke.helper.utils.k.f(), com.yunke.helper.UiApp.mContext);
                                v13_13 = com.yunke.rpa.capture.k.w(v11_24);
                            } else {
                                v13_13 = com.yunke.rpa.capture.k.p(com.yunke.helper.UiApp.mContext).g(com.yunke.helper.UiApp.mContext);
                                v11_24 = v10_18;
                            }
                        } catch (Exception) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取头像图片报错");
                            v13_13 = v10_18;
                        }
                        String v14_14;
                        String v16_2 = v11_24;
                        com.yunke.rpa.api.By.a.P0(1500);
                        okhttp3.MediaType$Companion v10_22 = com.yunke.helper.script.Script.a;
                        String v11_28 = v10_22.n();
                        if (v16_2 == null) {
                            v14_14 = 0;
                        } else {
                            v14_14 = 1;
                        }
                        com.yunke.repository.db.AppDB$Companion v4_13 = new StringBuilder();
                        v4_13.append("image!=null ");
                        v4_13.append(v14_14);
                        v4_13.append(" ");
                        com.yunke.util.j.a(v11_28, v4_13.toString());
                        void v0_2 = v0_1.r(1);
                        if ((v13_13 == null) || (v1_15.getTiktokId().length() <= 0)) {
                            v0_2.r(1);
                            v17_1 = 1;
                        } else {
                            String v8_15;
                            com.yunke.repository.db.AppDB$Companion v4_20 = com.yunke.helper.UiApp.mContext.getExternalFilesDir("avatar");
                            String v11_30 = new StringBuilder();
                            v11_30.append(v4_20);
                            v11_30.append(java.io.File.separator);
                            v11_30.append("tiktok");
                            com.yunke.repository.db.AppDB$Companion v4_23 = v11_30.toString();
                            String v7_13 = v10_22.n();
                            String v11_31 = com.blankj.utilcode.util.h0.l(v4_23);
                            String v14_16 = new StringBuilder();
                            com.yunke.helper.script.Script v19_0 = v8_23;
                            v14_16.append("ScreenCaptureManager xxxx=");
                            v14_16.append(v11_31);
                            v14_16.append(" rootBitmap!=null ");
                            v14_16.append(1);
                            com.yunke.util.j.a(v7_13, v14_16.toString());
                            String v8_10 = new StringBuilder();
                            v8_10.append(v15_3);
                            v8_10.append(".webp");
                            String v7_15 = new java.io.File(v4_23, v8_10.toString());
                            com.yunke.repository.db.AppDB$Companion v4_27 = com.blankj.utilcode.util.l0.Y0(com.blankj.utilcode.util.l0.u(v13_13, v19_0.l().left, v19_0.l().top, v19_0.l().width(), v19_0.l().height()));
                            if (android.os.Build$VERSION.SDK_INT < 30) {
                                v8_15 = android.graphics.Bitmap$CompressFormat.WEBP;
                            } else {
                                v8_15 = com.yunke.helper.script.i.a();
                            }
                            com.yunke.repository.db.AppDB$Companion v4_28 = com.blankj.utilcode.util.l0.u0(v4_27, v7_15, v8_15);
                            String v8_17 = v10_22.n();
                            String v11_37 = new StringBuilder();
                            v11_37.append("ScreenCaptureManager saveAvatar ");
                            v11_37.append(v4_28);
                            com.yunke.util.j.a(v8_17, v11_37.toString());
                            if (v4_28 == null) {
                            } else {
                                String v11_41;
                                com.yunke.repository.db.AppDB$Companion v4_29 = v7_15.getAbsolutePath();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_29, "avatarFile.absolutePath");
                                v1_15.setImgPath(v4_29);
                                com.yunke.repository.db.AppDB$Companion v4_30 = com.yunke.repository.db.AppDB.Companion;
                                String v8_19 = com.yunke.helper.UiApp.mContext;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_19, "mContext");
                                v4_30.get(v8_19).getAppAvatarDao().insertAvatar(v1_15);
                                com.yunke.helper.script.Script v19_1 = v10_22;
                                java.util.Date v3_24 = ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.Companion.createFormData("file", v7_15.getName(), okhttp3.RequestBody.Companion.create(v7_15, okhttp3.MediaType.Companion.parse("*/*")))).execute();
                                String v5_5 = v19_1.n();
                                com.yunke.repository.model.TokerExecuteUserModel v6_30 = com.blankj.utilcode.util.k0.v(v3_24.body());
                                String v7_17 = new StringBuilder();
                                v7_17.append("uploadAvatar ");
                                v7_17.append(v6_30);
                                v7_17.append(" ");
                                com.yunke.util.j.a(v5_5, v7_17.toString());
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_46 = ((com.yunke.entity.YunkeDataEntity) v3_24.body());
                                if (v2_46 == null) {
                                    v11_41 = 0;
                                } else {
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_48 = ((com.yunke.common.net.entity.FileEntity) v2_46.getData());
                                    if (v2_48 == null) {
                                    } else {
                                        v11_41 = v2_48.getFilePath();
                                    }
                                }
                                String v7_18;
                                if (v11_41 != null) {
                                    v7_18 = v11_41;
                                } else {
                                    v7_18 = "";
                                }
                                com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_49 = v19_1.n();
                                java.util.Date v3_26 = new StringBuilder();
                                v3_26.append("uploadAvatar fileUrl ");
                                v3_26.append(v7_18);
                                v3_26.append(" ");
                                com.yunke.util.j.a(v2_49, v3_26.toString());
                                if (v7_18.length() <= 0) {
                                } else {
                                    com.yunke.repository.model.TokerExecuteUserModel v6_31;
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_51 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
                                    if (v2_51 != null) {
                                        v6_31 = v2_51;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
                                        v6_31 = 0;
                                    }
                                    v6_31.setAvatar(v7_18);
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_52 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_52, "mContext");
                                    com.yunke.repository.db.dao.TokerTiktokAvatarDao v2_54 = v4_30.get(v2_52).getAppAvatarDao();
                                    v1_15.setUrl(v7_18);
                                    v1_15.setUploadTime(new java.util.Date());
                                    v2_54.updateAvatar(v1_15);
                                }
                            }
                        }
                    }
                    return v17_1;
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

    private final boolean h()
    {
        this.m("进入我的页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入我的页");
        boolean v0_2 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(1000);
        if (v0_2) {
            int v2 = 0;
            while (v2 < 4) {
                com.yunke.helper.accessibility.n.u1(v0_2);
                com.yunke.rpa.api.By.a.P0(800);
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "横向滚动");
                v2++;
            }
            if ((this.d()) || (this.d())) {
                return this.j();
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean j()
    {
        void v0 = this;
        do {
            String v1_0 = com.yunke.rpa.api.By.a;
            v1_0.P0(5000);
            String v1_17 = v1_0.q("TextView").F(2000);
            if (v1_17 != null) {
                int v5_3 = v1_17.size();
                int v6_3 = 0;
                while (v6_3 < v5_3) {
                    int v7_2 = com.yunke.helper.script.Script.a.n();
                    int v8_16 = ((com.yunke.rpa.uni.UiObject) v1_17.get(v6_3)).Q0();
                    String v9_3 = ((com.yunke.rpa.uni.UiObject) v1_17.get(v6_3)).F();
                    String v10_8 = new StringBuilder();
                    v10_8.append(v8_16);
                    v10_8.append("---");
                    v10_8.append(v9_3);
                    com.yunke.util.j.a(v7_2, v10_8.toString());
                    v6_3++;
                }
            }
            String v1_3 = com.yunke.rpa.api.By.a;
            int v6_5 = v1_3.X("com.ss.android.ugc.aweme:id/11u").P(2000);
            if (v6_5 == 0) {
                int v5_6 = v1_3.X("com.ss.android.ugc.aweme:id/11u").P(2000);
                if (v5_6 != 0) {
                    int v6_7 = com.yunke.helper.script.Script.a.n();
                    String v10_9 = v5_6.Q0();
                    String v11_15 = v5_6.F();
                    boolean v12_12 = new StringBuilder();
                    v12_12.append("播放数");
                    v12_12.append(v5_6);
                    v12_12.append(v10_9);
                    v12_12.append("---");
                    v12_12.append(v11_15);
                    com.yunke.util.j.a(v6_7, v12_12.toString());
                }
            } else {
                int v5_8 = com.yunke.helper.script.Script.a.n();
                String v10_10 = v6_5.Q0();
                String v11_16 = v6_5.F();
                boolean v12_14 = new StringBuilder();
                v12_14.append("播放数");
                v12_14.append(v6_5);
                v12_14.append(v10_10);
                v12_14.append("---");
                v12_14.append(v11_16);
                com.yunke.util.j.a(v5_8, v12_14.toString());
            }
            v0 = v0.m("获取作品信息");
            if (!v0.c()) {
                int v8_18;
                v1_3.P0(2000);
                String v1_16 = v1_3.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(5000);
                int v5_10 = com.yunke.helper.script.Script.a;
                int v6_8 = v5_10.n();
                if (v1_16 == null) {
                    v8_18 = 0;
                } else {
                    v8_18 = Integer.valueOf(v1_16.size());
                }
                String v10_12 = new StringBuilder();
                v10_12.append("findVideo rvArray ");
                v10_12.append(v8_18);
                com.yunke.util.j.a(v6_8, v10_12.toString());
                if (!v0.c()) {
                    int v6_0;
                    int v5_0 = v5_10.n();
                    if (v1_16 != null) {
                        v6_0 = 0;
                    } else {
                        v6_0 = 1;
                    }
                    String v1_2;
                    com.yunke.util.j.a(v5_0, String.valueOf(v6_0));
                    if ((v1_16 != null) && (!v1_16.isEmpty())) {
                        v1_2 = ((com.yunke.rpa.uni.UiObject) v1_16.get(0));
                    } else {
                        v1_2 = 0;
                    }
                    if (v1_2 != null) {
                        int v5_2 = v1_2.p();
                        int v6_2 = 0;
                        while (v6_2 < v5_2) {
                            if (!v0.c()) {
                                int v8_1 = com.yunke.helper.script.Script.a;
                                String v10_0 = v8_1.n();
                                String v11_1 = new StringBuilder();
                                v11_1.append("index==");
                                v11_1.append(v6_2);
                                com.yunke.util.j.a(v10_0, v11_1.toString());
                                String v10_1 = v1_2.o(v6_2);
                                if (v10_1 != null) {
                                    if (v10_1.isVisibleToUser()) {
                                        String v11_6 = v10_1.I(com.yunke.rpa.api.By.a.q("TextView"));
                                        if (!v11_6.isEmpty()) {
                                            int v8_3 = new java.util.ArrayList();
                                            String v11_7 = v11_6.iterator();
                                            while (v11_7.hasNext()) {
                                                boolean v12_10 = ((com.yunke.rpa.uni.UiObject) v11_7.next()).Q0();
                                                if (v12_10.length() <= 0) {
                                                    v12_10 = 0;
                                                }
                                                if (v12_10) {
                                                    v8_3.add(v12_10);
                                                }
                                            }
                                            if ((v8_3.size() >= 3) && (!v8_3.isEmpty())) {
                                                String v11_10 = v8_3.iterator();
                                                while (v11_10.hasNext()) {
                                                    if (kotlin.text.StringsKt.contains$default(((String) v11_10.next()), "播放数", 0, 2, 0)) {
                                                        com.yunke.repository.model.TokerWorksDetailModel v15_1 = new com.yunke.repository.model.TokerWorksDetailModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
                                                        v15_1.setName(((String) v8_3.get(0)));
                                                        v15_1.setPublishDate(((String) v8_3.get(1)));
                                                        v15_1.setBrowseStr(((String) v8_3.get(2)));
                                                        if ((!v10_1.isClickable()) || (!v10_1.isEnabled())) {
                                                            v10_1.q0();
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "click2");
                                                        } else {
                                                            v10_1.s();
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "click1");
                                                        }
                                                        v0.x(v15_1);
                                                        if (!v0.c()) {
                                                            v0 = v0.a(v15_1);
                                                            if (v6_2 != (v5_2 - 1)) {
                                                                break;
                                                            }
                                                            if (!v0.p(v1_2)) {
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "closed3");
                                                                return 1;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v6_2 == (v5_2 - 1)) {
                                                if (v0.p(v1_2)) {
                                                    break;
                                                }
                                                com.yunke.util.j.a(v8_1.n(), "closed3");
                                                return 1;
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    if (v6_2 == (v5_2 - 1)) {
                                        if (v0.p(v1_2)) {
                                            break;
                                        }
                                        com.yunke.util.j.a(v8_1.n(), "closed1");
                                        return 1;
                                    }
                                }
                                v6_2++;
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
            } else {
                return 0;
            }
        } while(v6_2 != (v5_2 - 1));
    }

    private final void k()
    {
        String v2_0 = 0;
        String v0_3 = new com.yunke.repository.model.TokerWorksDetailsModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        v0_3.setWorks(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.e);
        v0_3.setSource(1);
        String v1_2 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_2 = 0;
        }
        v0_3.setThirdUserId(v1_2.getThirdUserId());
        String v1_4 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_4 = 0;
        }
        v0_3.setNickName(v1_4.getNickName());
        String v1_7 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_7 = 0;
        }
        v0_3.setAvatar(v1_7.getAvatar());
        String v1_9 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_9 = 0;
        }
        v0_3.setLike(v1_9.getLike());
        String v1_11 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_11 = 0;
        }
        v0_3.setFollowing(v1_11.getFollowing());
        String v1_13 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_13 = 0;
        }
        v0_3.setFollower(v1_13.getFollower());
        String v1_15 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_15 = 0;
        }
        v0_3.setFriends(v1_15.getFriends());
        String v1_17 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("userModel");
            v1_17 = 0;
        }
        v0_3.setSign(v1_17.getSign());
        String v1_19 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.d;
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

    private final void l(String p4, boolean p5)
    {
        android.app.Application v5_1;
        android.content.Intent v0_1 = new StringBuilder();
        v0_1.append("---getResult--result:");
        v0_1.append(p5);
        com.yunke.util.j.d(v0_1.toString());
        if (!this.c()) {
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

    private final void m(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.h) > 1000) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.h = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final String n(String p7)
    {
        String v7_2 = kotlin.text.StringsKt.lastIndexOf$default(p7, " ", 0, 0, 6, 0);
        if (v7_2 == -1) {
            return p7;
        } else {
            String v7_1 = p7.substring(0, v7_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "this as java.lang.String…ing(startIndex, endIndex)");
            return v7_1;
        }
    }

    private final String o(String p7, java.util.List p8)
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

    private final boolean p(com.yunke.rpa.uni.UiObject p4)
    {
        if (!com.yunke.rpa.uni.UiObject.E0(p4, 0, 0, 2, 0)) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "列表不能滚动");
            return 0;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滚动列表");
            return 1;
        }
    }

    private final void q()
    {
        if (!this.c()) {
            com.yunke.rpa.api.By.K0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向上滚动");
            return;
        } else {
            return;
        }
    }

    private final void r(boolean p5)
    {
        com.yunke.helper.ui.windows.Windows v0 = com.yunke.helper.ui.windows.Windows.a;
        v0.h0(p5);
        com.yunke.rpa.api.By.a.P0(800);
        v0.d0(p5);
        return;
    }

    public static synthetic boolean t(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript p0, String p1, Boolean p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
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
        return p0.s(p1, p2, p3);
    }

    private final boolean u(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        if (p6 != null) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.b = p6;
        }
        if (com.blankj.utilcode.util.h.R("com.ss.android.ugc.aweme")) {
            if (!this.c()) {
                if (!p7) {
                    com.yunke.helper.utils.AppUtils.a.u();
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动抖音中...");
                }
                int v0_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
                boolean v7_5 = com.yunke.helper.utils.AppUtils.a.i(v0_1);
                String v2_2 = new StringBuilder();
                v2_2.append("appVersion:");
                v2_2.append(v7_5);
                com.yunke.util.LogUtils.a.c(v2_2.toString());
                int v0_5 = new StringBuilder();
                v0_5.append("已装版本：抖音V");
                v0_5.append(v7_5);
                this.m(v0_5.toString());
                this.m("通过检查");
                this.m("启动抖音中，请稍等...");
                if (!this.c()) {
                    boolean v7_10 = com.yunke.helper.script.util.TiktokScriptUtil.a;
                    v7_10.h();
                    if (!this.c()) {
                        if (v7_10.p()) {
                            if (!this.c()) {
                                this.m("进入首页...");
                                com.yunke.rpa.api.By.a.P0(5000);
                                if (!this.c()) {
                                    if (!this.g()) {
                                        if (v7_10.p()) {
                                            if (!this.g()) {
                                                return 0;
                                            }
                                        } else {
                                            this.m("未找到主界面...");
                                            return 0;
                                        }
                                    }
                                    boolean v7_13 = this.h();
                                    int v0_16 = com.yunke.helper.script.Script.a.n();
                                    String v2_7 = new StringBuilder();
                                    v2_7.append("taskState=");
                                    v2_7.append(v7_13);
                                    com.yunke.util.j.a(v0_16, v2_7.toString());
                                    this.k();
                                    if (!this.c()) {
                                        if ((p6 != null) && (p6.length() != 0)) {
                                            this.l(p6, v7_13);
                                        }
                                        return v7_13;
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
                            this.m("未找到主界面...");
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
            this.m("未安装抖音...");
            return 0;
        }
    }

    static synthetic boolean v(com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.u(p1, p2);
    }

    private final String w(String p2, int p3)
    {
        if (p2.length() > p3) {
            p2 = p2.substring(0, p3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return p2;
    }

    private final com.yunke.repository.model.TokerWorksDetailModel x(com.yunke.repository.model.TokerWorksDetailModel p21)
    {
        if (!this.c()) {
            String v1_2 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v1_2.n(), "获取作品信息");
            this.m("获取作品信息");
            com.yunke.rpa.api.By v3_0 = com.yunke.rpa.api.By.a;
            v3_0.P0(1000);
            StringBuilder v7_11 = com.yunke.rpa.uni.BySelector.Q(v3_0.q("LinearLayout").r(1).w("点赞").w0(String v8_2), 0, 1, 0);
            String v12 = "0";
            if (v7_11 != null) {
                StringBuilder v7_13;
                String v15 = "赞";
                String v17 = "按钮";
                String v13_3 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                StringBuilder v7_12 = v7_11.F();
                if (v7_12 == null) {
                    v7_13 = "0";
                } else {
                    v7_13 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.a.o(v7_12, v13_3);
                    if (v7_13 == null) {
                    }
                }
                String v13_5;
                if (!android.text.TextUtils.isEmpty(v7_13)) {
                    v13_5 = v7_13;
                } else {
                    v13_5 = "0";
                }
                p21.setLikeStr(v13_5);
                String v13_6 = v1_2.n();
                StringBuilder v14_4 = new StringBuilder();
                v14_4.append("likeNumber===");
                v14_4.append(v7_13);
                com.yunke.util.j.a(v13_6, v14_4.toString());
            }
            StringBuilder v7_19 = com.yunke.rpa.uni.BySelector.Q(v3_0.q("LinearLayout").r(1).w("评论").w0(1), 0, 1, 0);
            if (v7_19 != null) {
                StringBuilder v7_21;
                String v13_9 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "评论", "按钮"}));
                StringBuilder v7_20 = v7_19.F();
                if (v7_20 == null) {
                    v7_21 = "0";
                } else {
                    v7_21 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.a.o(v7_20, v13_9);
                    if (v7_21 == null) {
                    }
                }
                String v13_11;
                if (!android.text.TextUtils.isEmpty(v7_21)) {
                    v13_11 = v7_21;
                } else {
                    v13_11 = "0";
                }
                p21.setCommentStr(v13_11);
                String v13_12 = v1_2.n();
                StringBuilder v14_1 = new StringBuilder();
                v14_1.append("commentNumber===");
                v14_1.append(v7_21);
                com.yunke.util.j.a(v13_12, v14_1.toString());
            }
            String v6_4 = com.yunke.rpa.uni.BySelector.Q(v3_0.q("LinearLayout").r(1).w("收藏").w0(1), 0, 1, 0);
            if (v6_4 != null) {
                String v6_6;
                v15 = "按钮";
                StringBuilder v7_3 = kotlin.collections.CollectionsKt.listOf(new String[] {"，", "已"}));
                String v6_5 = v6_4.F();
                if (v6_5 == null) {
                    v6_6 = "0";
                } else {
                    v6_6 = com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.a.o(v6_5, v7_3);
                    if (v6_6 == null) {
                    }
                }
                if (!android.text.TextUtils.isEmpty(v6_6)) {
                    v12 = v6_6;
                }
                p21.setCollectionStr(v12);
                String v1_0 = v1_2.n();
                StringBuilder v7_6 = new StringBuilder();
                v7_6.append("followerNumber===");
                v7_6.append(v6_6);
                com.yunke.util.j.a(v1_0, v7_6.toString());
            }
            v3_0.f();
            v3_0.P0(1000);
            return p21;
        } else {
            return p21;
        }
    }

    public final String e(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        String v8_4 = kotlin.text.StringsKt.lastIndexOf$default(p8, " ", 0, 0, 6, 0);
        if (v8_4 == -1) {
            return "";
        } else {
            String v8_3 = p8.substring((v8_4 + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "this as java.lang.String).substring(startIndex)");
            return v8_3;
        }
    }

    public final void i()
    {
        com.yunke.rpa.api.By v0_0 = 0;
        while (!this.c()) {
            v0_0++;
            this.q();
            com.yunke.rpa.api.By.a.P0(1500);
            if (v0_0 >= 5) {
                break;
            }
        }
        com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
        if ((v0_1.q("android.widget.SeekBar").w0(1).P(2000) != null) && (v0_1.R0("更换背景").w0(1).P(1500) != null)) {
            com.yunke.rpa.uni.UiObject v1_13 = v0_1.z("关闭").w0(1).P(1500);
            if (v1_13 != null) {
                if ((!v1_13.isEnabled()) || (!v1_13.isClickable())) {
                    v1_13.q0();
                } else {
                    v1_13.s();
                }
                v0_1.P0(1500);
            }
        }
        return;
    }

    public final boolean s(String p2, Boolean p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.e.clear();
        if (p3) {
            com.yunke.helper.script.TokerTiktokGetMineWorksDetailsNewScript.c = p3.booleanValue();
        }
        int v2_1 = this.u(p2, p4);
        if (this.c()) {
            v2_1 = 0;
        }
        return v2_1;
    }
}
