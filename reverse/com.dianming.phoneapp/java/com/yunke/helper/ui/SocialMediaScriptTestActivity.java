package com.yunke.helper.ui;
public final class SocialMediaScriptTestActivity extends com.yunke.view.YunkeBaseActivity {
    private static final com.yunke.helper.ui.SocialMediaScriptTestActivity$Companion b = None;
    public static final int c = 0;
    public static final int d = 0;
    public static final int e = 1;
    public static final int f = 2;
    private com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding a;

    static SocialMediaScriptTestActivity()
    {
        com.yunke.helper.ui.SocialMediaScriptTestActivity.b = new com.yunke.helper.ui.SocialMediaScriptTestActivity$Companion(0);
        com.yunke.helper.ui.SocialMediaScriptTestActivity.c = 8;
        return;
    }

    public SocialMediaScriptTestActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.SocialMediaScriptTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.SocialMediaScriptTestActivity.M(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.SocialMediaScriptTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.SocialMediaScriptTestActivity.N(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.SocialMediaScriptTestActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.SocialMediaScriptTestActivity.O(p0, p1);
        return;
    }

    private static final void M(com.yunke.helper.ui.SocialMediaScriptTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.P(0);
        return;
    }

    private static final void N(com.yunke.helper.ui.SocialMediaScriptTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.P(1);
        return;
    }

    private static final void O(com.yunke.helper.ui.SocialMediaScriptTestActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.P(2);
        return;
    }

    private final void P(int p17)
    {
        com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1 v5_0;
        int v2_0 = "";
        if (p17 == 0) {
            v5_0 = "赣湘院子·竹林院子餐厅•山野赣菜田园湘菜";
        } else {
            if (p17 == 1) {
                v5_0 = "Hunt档案";
            } else {
                if (p17 == 2) {
                    v5_0 = "怦然心动d";
                } else {
                    v5_0 = "";
                }
            }
        }
        int v6_0 = this.a;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        v6_0.etSubjectContent.setText(v5_0);
        com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1 v5_1 = this.a;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1 v5_7;
        com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1 v5_5 = v5_1.etSubjectContent.getText();
        if (v5_5 == null) {
            v5_7 = 0;
        } else {
            com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1 v5_6 = v5_5.toString();
            if (v5_6 == null) {
            } else {
                v5_7 = kotlin.text.StringsKt.trim(v5_6).toString();
            }
        }
        if (!android.text.TextUtils.isEmpty(v5_7)) {
            int v6_4 = this.a;
            if (v6_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_4 = 0;
            }
            int v6_8;
            int v6_6 = v6_4.etPostIndex.getText();
            if (v6_6 == 0) {
                v6_8 = 0;
            } else {
                int v6_7 = v6_6.toString();
                if (v6_7 == 0) {
                } else {
                    v6_8 = kotlin.text.StringsKt.trim(v6_7).toString();
                }
            }
            int v6_11;
            if (v6_8 == 0) {
                v6_11 = 1;
            } else {
                int v6_10 = kotlin.text.StringsKt.toIntOrNull(v6_8);
                if (v6_10 == 0) {
                } else {
                    v6_11 = v6_10.intValue();
                }
            }
            if (v6_11 >= 1) {
                boolean v10_0 = this.a;
                if (!v10_0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_0 = 0;
                }
                boolean v10_2 = v10_0.cbIsLike.isChecked();
                boolean v11_0 = this.a;
                if (!v11_0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v11_0 = 0;
                }
                boolean v11_2 = v11_0.cbIsComment.isChecked();
                boolean v12_0 = this.a;
                if (!v12_0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v12_0 = 0;
                }
                boolean v12_2 = v12_0.cbIsCollect.isChecked();
                String v13_1 = this.a;
                if (v13_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v13_1 = 0;
                }
                String v13_0;
                String v13_3 = v13_1.etCommentContent.getText();
                if (v13_3 == null) {
                    v13_0 = "";
                } else {
                    String v13_4 = v13_3.toString();
                    if (v13_4 == null) {
                    } else {
                        v13_0 = kotlin.text.StringsKt.trim(v13_4).toString();
                        if (v13_0 == null) {
                        }
                    }
                }
                com.yunke.common.net.entity.WaterArmyConfigEntity v14_0 = this.a;
                if (v14_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v14_0 = 0;
                }
                com.yunke.common.net.entity.WaterArmyConfigEntity v14_2 = v14_0.etFilterContent.getText();
                if (v14_2 != null) {
                    com.yunke.common.net.entity.WaterArmyConfigEntity v14_3 = v14_2.toString();
                    if (v14_3 != null) {
                        com.yunke.common.net.entity.WaterArmyConfigEntity v14_5 = kotlin.text.StringsKt.trim(v14_3).toString();
                        if (v14_5 != null) {
                            v2_0 = v14_5;
                        }
                    }
                }
                com.yunke.common.net.entity.WaterArmyConfigEntity v14_6 = this.a;
                if (v14_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v14_6 = 0;
                }
                int v7_3;
                int v7_1 = v14_6.etExecuteCount.getText();
                if (v7_1 == 0) {
                    v7_3 = 0;
                } else {
                    int v7_2 = v7_1.toString();
                    if (v7_2 == 0) {
                    } else {
                        v7_3 = kotlin.text.StringsKt.trim(v7_2).toString();
                    }
                }
                int v7_7;
                if (v7_3 == 0) {
                    v7_7 = 0;
                } else {
                    int v7_6 = kotlin.text.StringsKt.toIntOrNull(v7_3);
                    if (v7_6 == 0) {
                    } else {
                        v7_7 = v7_6.intValue();
                    }
                }
                if ((v11_2 != 1) || (!android.text.TextUtils.isEmpty(v13_0))) {
                    com.yunke.common.net.entity.WaterArmyConfigEntity v14_8;
                    if (p17 == 0) {
                        v14_8 = "ui_test_dzdp_social_media";
                    } else {
                        if (p17 == 1) {
                            v14_8 = "ui_test_bilibili_social_media";
                        } else {
                            if (p17 == 2) {
                                v14_8 = "ui_test_gzh_social_media";
                            } else {
                                v14_8 = "ui_test_social_media";
                            }
                        }
                    }
                    String v15;
                    if (p17 == 0) {
                        v15 = "大众点评社媒互动测试";
                    } else {
                        if (p17 == 1) {
                            v15 = "B站社媒互动测试";
                        } else {
                            if (p17 == 2) {
                                v15 = "公众号社媒互动测试";
                            } else {
                                v15 = "社媒互动测试";
                            }
                        }
                    }
                    String v3_0;
                    if (p17 == 0) {
                        v3_0 = "大众点评社媒互动";
                    } else {
                        if (p17 == 1) {
                            v3_0 = "B站社媒互动";
                        } else {
                            if (p17 == 2) {
                                v3_0 = "公众号社媒互动";
                            } else {
                                v3_0 = "社媒互动";
                            }
                        }
                    }
                    com.yunke.common.net.entity.TaskEntity v8_1 = new com.yunke.common.net.entity.TaskEntity();
                    v8_1.setTaskKey(v14_8);
                    v8_1.setTaskName(v15);
                    com.yunke.common.net.entity.WaterArmyConfigEntity v14_10 = new com.yunke.common.net.entity.WaterArmyConfigEntity();
                    v14_10.setSubjectType(1);
                    v14_10.setSubjectContent(v5_7);
                    v14_10.setPostIndex(Integer.valueOf(v6_11));
                    v14_10.setIsLike(Integer.valueOf(v10_2));
                    v14_10.setIsComment(Integer.valueOf(v11_2));
                    v14_10.setIsCollect(Integer.valueOf(v12_2));
                    v14_10.setCommentContent(v13_0);
                    v14_10.setFilterContent(v2_0);
                    v14_10.setExecuteCount(Integer.valueOf(v7_7));
                    v8_1.setWaterArmyConfig(v14_10);
                    com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.SocialMediaScriptTestActivity$runScript$1(p17, com.yunke.util.GsonUtils.a.d(v8_1), 0), v3_0);
                    android.widget.Toast v1_2 = new StringBuilder();
                    v1_2.append("脚本已启动：");
                    v1_2.append(v3_0);
                    android.widget.Toast.makeText(this, v1_2.toString(), 0).show();
                    return;
                } else {
                    android.widget.Toast.makeText(this, "勾选评论时请填写评论内容", 0).show();
                    return;
                }
            } else {
                android.widget.Toast.makeText(this, "第几条帖子/作品需大于0", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(this, "请输入搜索目标（商户名/账号名/公众号名）", 0).show();
            return;
        }
    }

    protected void initView()
    {
        this.setTitle("社媒脚本测试");
        android.widget.Button v0_3 = this.a;
        com.yunke.helper.ui.k6 v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.btnRunDzdp.setOnClickListener(new com.yunke.helper.ui.i6(this));
        android.widget.Button v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.btnRunBilibili.setOnClickListener(new com.yunke.helper.ui.j6(this));
        android.widget.Button v0_4 = this.a;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btnRunGzh.setOnClickListener(new com.yunke.helper.ui.k6(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivitySocialMediaScriptTestBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
