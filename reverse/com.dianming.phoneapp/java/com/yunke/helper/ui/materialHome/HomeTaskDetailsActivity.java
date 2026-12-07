package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int k = 8;
    private String a;
    private com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding b;
    private com.yunke.helper.ui.materialHome.adapter.HomeTaskDetailsAdapter c;
    private final kotlin.Lazy d;
    private com.yunke.repository.model.TiktokTaskConfigModel e;
    private com.lxj.xpopup.core.BasePopupView f;
    private boolean g;
    private kotlinx.coroutines.Job h;
    private long i;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener j;

    static HomeTaskDetailsActivity()
    {
        return;
    }

    public HomeTaskDetailsActivity()
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity v0_1 = ;
v0_1.d = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel), new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.e = new com.yunke.repository.model.TiktokTaskConfigModel(0, 0, 0, 0, 0, 0, 0, 0, "1", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -257, 262143, 0);
        v0_1.j = new com.yunke.helper.ui.materialHome.t(v0_1);
        return;
    }

    private final void A0()
    {
        com.hjq.bar.TitleBar v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initTitle$1(this));
        return;
    }

    private static final void B0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "v");
        com.yunke.helper.ui.materialHome.adapter.HomeTaskDetailsAdapter v1 = 0;
        if (p5.getId() != 2131362484) {
            if (p5.getId() == 2131362592) {
                com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel v4_2 = p3.w0();
                String v3_1 = p3.c;
                if (v3_1 != null) {
                    v1 = v3_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                String v3_6 = ((com.yunke.helper.entity.TaskMultiEntity) v1.getData().get(p6)).getTaskEntity().getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "mAdapter.data[position].taskEntity.taskKey");
                v4_2.v(v3_6);
            }
            return;
        } else {
            com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel v4_4 = new android.content.Intent();
            String v5_3 = p3.c;
            if (v5_3 != null) {
                v1 = v5_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_4.putExtra("url", ((com.yunke.helper.entity.TaskMultiEntity) v1.getData().get(p6)).getTaskEntity().getUrlContent());
            v4_4.setClass(p3, com.yunke.material.PlayVideoActivity);
            p3.startActivity(v4_4);
            return;
        }
    }

    private final void C0(com.yunke.common.net.entity.TaskEntity p6)
    {
        int v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231898);
        int v0_6 = this.b;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.ivTask.setImageResource(2131231897);
        int v0_11 = this.b;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.linearProgress.setVisibility(0);
        int v0_13 = this.b;
        if (v0_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.slAdd.setVisibility(0);
        int v0_15 = this.b;
        if (v0_15 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        String v3_7;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getTaskTypeQ(), "2")) {
            v3_7 = "批量添加好友";
        } else {
            v3_7 = "批量添加客户";
        }
        v0_15.tvAddText.setText(v3_7);
        int v0_17 = this.b;
        if (v0_17 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.linearProgress.setTrackColor(android.graphics.Color.parseColor("#B3FFFFFF"));
        int v0_19 = this.b;
        if (v0_19 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.linearProgress.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(this, 2131100652)}));
        int v0_22 = this.b;
        if (v0_22 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.linearProgress.setProgress(((int) this.v0(p6)));
        int v0_24 = this.b;
        if (v0_24 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.rv.setVisibility(8);
        int v0_26 = this.b;
        if (v0_26 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.tvTaskConditionL.setText("执行数量");
        int v0_28 = this.b;
        if (v0_28 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvCondition.setText(String.valueOf(p6.getDoneQuan()));
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getTaskStatus(), "3")) || (kotlin.jvm.internal.Intrinsics.areEqual(p6.getDoStatus(), "3"))) {
            com.yunke.util.LogUtils.a.c("---222---");
            com.lihang.ShadowLayout v6_4 = this.b;
            if (v6_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_4 = 0;
            }
            v6_4.slBtn.setVisibility(4);
        }
        com.lihang.ShadowLayout v6_6 = this.b;
        if (v6_6 != null) {
            v1_0 = v6_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slBtn.r(90, this.getResources().getColor(2131099813), this.getResources().getColor(2131099822));
        return;
    }

    private final void D0(com.yunke.common.net.entity.TaskEntity p5)
    {
        com.lihang.ShadowLayout v5_0 = this.b;
        int v0_0 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.ivBackground.setImageResource(2131231907);
        com.lihang.ShadowLayout v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.ivTask.setImageResource(2131231908);
        com.lihang.ShadowLayout v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.tvTaskConditionL.setText("执行范围");
        com.lihang.ShadowLayout v5_5 = this.b;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        com.lihang.ShadowLayout v5_7 = this.b;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.tvCondition.setText("");
        com.lihang.ShadowLayout v5_9 = this.b;
        if (v5_9 != null) {
            v0_0 = v5_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.slBtn.r(90, this.getResources().getColor(2131099781), this.getResources().getColor(2131099786));
        return;
    }

    private final void E0(com.yunke.common.net.entity.TaskEntity p5)
    {
        com.lihang.ShadowLayout v5_0 = this.b;
        int v0_0 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.ivBackground.setImageResource(2131231906);
        com.lihang.ShadowLayout v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.ivTask.setImageResource(2131231878);
        com.lihang.ShadowLayout v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.tvTaskConditionL.setText("执行范围");
        com.lihang.ShadowLayout v5_5 = this.b;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        com.lihang.ShadowLayout v5_7 = this.b;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.tvCondition.setText("");
        com.lihang.ShadowLayout v5_9 = this.b;
        if (v5_9 != null) {
            v0_0 = v5_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.slBtn.r(90, this.getResources().getColor(2131099779), this.getResources().getColor(2131099782));
        return;
    }

    private final void F0(com.yunke.common.net.entity.TaskEntity p5)
    {
        com.lihang.ShadowLayout v5_0 = this.b;
        int v0_0 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.ivBackground.setImageResource(2131231917);
        com.lihang.ShadowLayout v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.ivTask.setImageResource(2131231882);
        com.lihang.ShadowLayout v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.tvTaskConditionL.setText("执行范围");
        com.lihang.ShadowLayout v5_5 = this.b;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        com.lihang.ShadowLayout v5_7 = this.b;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.tvCondition.setText("");
        com.lihang.ShadowLayout v5_9 = this.b;
        if (v5_9 != null) {
            v0_0 = v5_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.slBtn.r(90, this.getResources().getColor(2131099779), this.getResources().getColor(2131099782));
        return;
    }

    private final void G0(com.yunke.common.net.entity.TaskEntity p9)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p9.getIsCondition(), "4")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "2")))) {
            StringBuilder v0_7 = 0;
        } else {
            v0_7 = 1;
        }
        String v2_2 = this.b;
        boolean v3 = 0;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v2_2.ivBackground.setImageResource(2131231901);
        String v2_4 = this.b;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_4 = 0;
        }
        v2_4.ivTask.setImageResource(2131231902);
        String v2_6 = this.b;
        if (v2_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_6 = 0;
        }
        v2_6.tvTaskConditionL.setText("执行范围");
        String v2_8 = "";
        if (v0_7 == null) {
            android.widget.TextView v5_3 = p9.getCondition();
            if (v5_3 != null) {
                v2_8 = v5_3;
            }
        }
        android.widget.TextView v5_4 = this.b;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        int v7_1;
        android.widget.TextView v5_5 = v5_4.tvCondition;
        String v6_0 = this.getResources();
        if (!android.text.TextUtils.isEmpty(v2_8)) {
            v7_1 = 2131099735;
        } else {
            v7_1 = 2131099727;
        }
        v5_5.setTextColor(v6_0.getColor(v7_1));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskTypeQ(), "6")) {
            android.widget.TextView v5_8 = this.b;
            if (v5_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_8 = 0;
            }
            android.widget.TextView v5_9 = v5_8.tvCondition;
            if (v0_7 == null) {
                if (android.text.TextUtils.isEmpty(v2_8)) {
                    com.lihang.ShadowLayout v9_9;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getTaskType(), "2")) {
                        v9_9 = "群组";
                    } else {
                        v9_9 = "好友";
                    }
                    StringBuilder v0_12 = new StringBuilder();
                    v0_12.append("全部");
                    v0_12.append(v9_9);
                    v2_8 = v0_12.toString();
                }
            } else {
                v2_8 = "指定好友";
            }
            v5_9.setText(v2_8);
        } else {
            StringBuilder v0_13 = this.b;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.tvCondition.setText("WhatsApp好友");
            com.lihang.ShadowLayout v9_1 = p9.getConditionContents();
            if ((v9_1 == null) || (v9_1.isEmpty())) {
                com.lihang.ShadowLayout v9_3 = this.b;
                if (v9_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v9_3 = 0;
                }
                v9_3.slBtn.setVisibility(4);
            }
        }
        com.lihang.ShadowLayout v9_5 = this.b;
        if (v9_5 != null) {
            v3 = v9_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.slBtn.r(90, this.getResources().getColor(2131099779), this.getResources().getColor(2131099782));
        return;
    }

    private final void H0(com.yunke.common.net.entity.TaskEntity p7)
    {
        int v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231909);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivTask.setImageResource(2131231910);
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.lihang.ShadowLayout v7_2;
        v0_3.tvTaskConditionL.setText("可见范围");
        int v0_5 = p7.getIsCondition();
        if (v0_5 == 0) {
            v7_2 = "全部好友";
        } else {
            android.content.res.Resources v4_0 = v0_5.hashCode();
            if (v4_0 == 49) {
                v0_5.equals("1");
            } else {
                if (v4_0 == 50) {
                    if (v0_5.equals("2")) {
                        v7_2 = p7.getCondition();
                        if (v7_2 == null) {
                            v7_2 = "";
                        }
                    }
                } else {
                    if ((v4_0 == 53) && (v0_5.equals("5"))) {
                        v7_2 = "指定好友";
                    }
                }
            }
        }
        int v0_7 = this.b;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v3_4;
        int v0_8 = v0_7.tvCondition;
        android.content.res.Resources v4_2 = this.getResources();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2, "全部好友")) {
            v3_4 = 2131099735;
        } else {
            v3_4 = 2131099727;
        }
        v0_8.setTextColor(v4_2.getColor(v3_4));
        int v0_10 = this.b;
        if (v0_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvCondition.setText(v7_2);
        com.lihang.ShadowLayout v7_6 = this.b;
        if (v7_6 != null) {
            v1_0 = v7_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slBtn.r(90, this.getResources().getColor(2131099767), this.getResources().getColor(2131099770));
        return;
    }

    private final void I0(com.yunke.common.net.entity.TaskEntity p10)
    {
        if (p10.getWaterArmyConfig() != null) {
            int v1_5;
            int v3_4;
            String v0_18;
            int v2;
            android.widget.TextView v10_18;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getWaterArmyConfig().getPlatform(), "tiktok")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getWaterArmyConfig().getPlatform(), "bilibili")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getWaterArmyConfig().getPlatform(), "dazhong")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getWaterArmyConfig().getPlatform(), "gongzhonghao")) {
                            v10_18 = 2131231848;
                            v0_18 = 2131231916;
                            v1_5 = 2131099814;
                            v2 = 2131099815;
                            v3_4 = "小红书社媒互动";
                        } else {
                            v10_18 = 2131231842;
                            v0_18 = 2131231903;
                            v1_5 = 2131099776;
                            v2 = 2131099768;
                            v3_4 = "公众号社媒互动";
                        }
                    } else {
                        v10_18 = 2131231840;
                        v0_18 = 2131231900;
                        v1_5 = 2131099824;
                        v2 = 2131099821;
                        v3_4 = "大众点评社媒互动";
                    }
                } else {
                    v10_18 = 2131231838;
                    v0_18 = 2131231899;
                    v1_5 = 2131099819;
                    v2 = 2131099808;
                    v3_4 = "哔哩哔哩社媒互动";
                }
            } else {
                v10_18 = 2131231844;
                v0_18 = 2131231912;
                v1_5 = 2131099780;
                v2 = 2131099782;
                v3_4 = "抖音社媒互动";
            }
            int v4_0 = this.b;
            com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v6 = 0;
            if (v4_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            v4_0.tvAddText.setTextColor(this.getResources().getColor(2131100721));
            int v4_2 = this.b;
            if (v4_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            v4_2.slAdd.setVisibility(0);
            int v4_4 = this.b;
            if (v4_4 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_4 = 0;
            }
            v4_4.tvAddText.setText(v3_4);
            int v3_5 = this.b;
            if (v3_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_5 = 0;
            }
            v3_5.tvAddText.setCompoundDrawables(0, 0, 0, 0);
            int v3_7 = this.b;
            if (v3_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_7 = 0;
            }
            v3_7.rv.setVisibility(8);
            int v3_0 = this.b;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            v3_0.ivBackground.setImageResource(v0_18);
            String v0_1 = this.b;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.ivTask.setImageResource(v10_18);
            android.widget.TextView v10_1 = this.b;
            if (v10_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_1 = 0;
            }
            v10_1.slBtn.r(90, this.getResources().getColor(v1_5), this.getResources().getColor(v2));
            android.widget.TextView v10_3 = this.b;
            if (v10_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_3 = 0;
            }
            v10_3.slAdd.r(90, this.getResources().getColor(v1_5), this.getResources().getColor(v2));
            android.widget.TextView v10_5 = this.b;
            if (v10_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_5 = 0;
            }
            v10_5.tvTaskConditionL.setText("执行范围");
            android.widget.TextView v10_7 = this.b;
            if (v10_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_7 = 0;
            }
            v10_7.tvCondition.setTextColor(this.getResources().getColor(2131099727));
            android.widget.TextView v10_9 = this.b;
            if (v10_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_9 = 0;
            }
            v10_9.tvCondition.setText("");
            android.widget.TextView v10_11 = this.b;
            if (v10_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_11 = 0;
            }
            v10_11.tvTaskConditionL.setVisibility(8);
            android.widget.TextView v10_13 = this.b;
            if (v10_13 != null) {
                v6 = v10_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v6.tvCondition.setVisibility(8);
            return;
        } else {
            return;
        }
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity.B0(p0, p1, p2, p3);
        return;
    }

    private final void J0(com.yunke.common.net.entity.TaskEntity p5)
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvPushTime.setText(p5.getStartTime());
        android.widget.TextView v0_1 = this.b;
        if (v0_1 != null) {
            v1 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvEndTime.setText(p5.getEndTime());
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, int p1)
    {
        p0.q0(p1);
        return;
    }

    private final void K0(com.yunke.common.net.entity.TaskEntity p4)
    {
        int v0_0 = com.yunke.helper.ui.materialHome.TaskTypeUtil.a;
        androidx.constraintlayout.widget.ConstraintLayout v4_5 = v0_0.a(kotlin.collections.CollectionsKt.listOf(p4), 0);
        String v2 = 0;
        if (((com.yunke.helper.entity.TaskMultiEntity) v4_5.get(0)).getType() != v0_0.e()) {
            int v0_2 = this.c;
            if (v0_2 != 0) {
                v2 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setNewInstance(v4_5);
            return;
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v4_2 = this.b;
            if (v4_2 != null) {
                v2 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.clContent.setVisibility(8);
            return;
        }
    }

    public static final synthetic boolean L(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.g;
    }

    private final void L0(com.yunke.common.net.entity.TaskEntity p13)
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.scrollView.setVisibility(8);
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clTkTask.setVisibility(0);
        android.widget.TextView v0_3 = this.w0();
        String v3_1 = p13.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "it.taskKey");
        v0_3.C(v3_1, 1);
        String v6 = p13.getTaskType();
        String v7 = p13.getTaskTypeQ();
        String v8 = p13.getIsCondition();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "it.isCondition");
        android.widget.TextView v0_5 = com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, v6, v7, v8, 0, 8, 0);
        String v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        v3_2.tvTkType.setText(v0_5);
        android.widget.TextView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvTkPushTime.setText(p13.getStartTime());
        android.widget.TextView v0_8 = this.b;
        if (v0_8 != null) {
            v1 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvTkEndTime.setText(p13.getEndTime());
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding M(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.b;
    }

    private final void M0(com.yunke.common.net.entity.TaskEntity p8)
    {
        android.widget.TextView v0_0 = this.b;
        int v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231911);
        android.widget.TextView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        int v3_2;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskType(), "16")) {
            v3_2 = 2131231859;
        } else {
            v3_2 = 2131231895;
        }
        v0_5.ivTask.setImageResource(v3_2);
        android.widget.TextView v0_25 = this.b;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.tvTkScopeL.setText("拓客行业");
        android.widget.TextView v0_27 = this.b;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        int v3_6;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskType(), "16")) {
            v3_6 = "执行数量";
        } else {
            v3_6 = "执行范围";
        }
        v0_27.tvTaskConditionL.setText(v3_6);
        android.widget.TextView v0_29 = this.b;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        StringBuilder v5_4;
        android.widget.TextView v0_30 = v0_29.tvCondition;
        int v3_7 = this.getResources();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskType(), "16")) {
            v5_4 = 2131099727;
        } else {
            v5_4 = 2131099735;
        }
        v0_30.setTextColor(v3_7.getColor(v5_4));
        android.widget.TextView v0_32 = this.b;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        int v3_12;
        android.widget.TextView v0_33 = v0_32.tvCondition;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskType(), "16")) {
            v3_12 = "1";
        } else {
            v3_12 = p8.getExpandItem1();
            if (v3_12 == 0) {
                v3_12 = "";
            }
        }
        v0_33.setText(v3_12);
        android.widget.TextView v0_34 = this.b;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.tvStatusType.setVisibility(0);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p8.getDoStatus(), "3")) || (!kotlin.jvm.internal.Intrinsics.areEqual(p8.getExecuteRemark(), "账号无推广权限"))) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p8.getDoStatus(), "-1")) {
                android.widget.TextView v0_1 = p8.getExecuteRemark();
                if ((v0_1 != null) && (v0_1.length() != 0)) {
                    android.widget.TextView v0_3 = this.b;
                    if (v0_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_3 = 0;
                    }
                    android.widget.TextView v0_4 = v0_3.tvExecuteRemark;
                    String v4_0 = p8.getExecuteRemark();
                    StringBuilder v5_1 = new StringBuilder();
                    v5_1.append("失败原因：");
                    v5_1.append(v4_0);
                    v0_4.setText(v5_1.toString());
                    android.widget.TextView v0_6 = this.b;
                    if (v0_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v0_6 = 0;
                    }
                    v0_6.tvExecuteRemark.setVisibility(0);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p8.getTaskType(), "15")) {
                        android.widget.TextView v0_17 = this.b;
                        if (v0_17 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_17 = 0;
                        }
                        v0_17.tvPromotionTypeL.setVisibility(0);
                        android.widget.TextView v0_19 = this.b;
                        if (v0_19 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_19 = 0;
                        }
                        v0_19.tvPromotionType.setVisibility(0);
                        android.widget.TextView v0_21 = this.b;
                        if (v0_21 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v0_21 = 0;
                        }
                        String v8_2;
                        android.widget.TextView v0_22 = v0_21.tvPromotionType;
                        String v8_1 = p8.getTiktokVideoPromotionConfig();
                        if (v8_1 == null) {
                            v8_2 = 0;
                        } else {
                            v8_2 = v8_1.getPromotionType();
                        }
                        v0_22.setText(this.u0(v8_2));
                    }
                    String v8_4 = this.b;
                    if (v8_4 != null) {
                        v2_0 = v8_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2_0.slBtn.r(90, this.getResources().getColor(2131099779), this.getResources().getColor(2131099782));
                    return;
                }
            }
            android.widget.TextView v0_8 = this.b;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            v0_8.tvExecuteRemark.setVisibility(8);
        } else {
            android.widget.TextView v0_11 = this.b;
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_11 = 0;
            }
            v0_11.tvExecuteRemark.setText("账号无推广权限，任务已完成");
            android.widget.TextView v0_13 = this.b;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.tvExecuteRemark.setVisibility(0);
        }
    }

    public static final synthetic com.yunke.repository.model.TiktokTaskConfigModel N(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.e;
    }

    private final void N0(com.yunke.common.net.entity.TaskEntity p7)
    {
        String v4_1;
        int v1_1 = p7.getTaskType();
        String v2_1 = p7.getTaskTypeQ();
        int v3_2 = p7.getIsCondition();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "it.isCondition");
        String v4_0 = p7.getWaterArmyConfig();
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v5 = 0;
        if (v4_0 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v4_0.getPlatform();
        }
        int v0_1 = com.yunke.helper.ui.task.TaskDataUtils.a.A(v1_1, v2_1, v3_2, v4_1);
        int v1_0 = this.b;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.tvTaskName;
        int v3_0 = p7.getTaskName();
        String v4_2 = "";
        if (v3_0 == 0) {
            v3_0 = "";
        }
        v1_2.setText(v3_0);
        int v1_3 = this.b;
        if (v1_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.tvType.setText(v0_1);
        int v0_2 = this.b;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        int v0_3 = v0_2.tvButtonTaskName;
        int v1_5 = p7.getTaskName();
        if (v1_5 != 0) {
            v4_2 = v1_5;
        }
        v0_3.setText(v4_2);
        int v0_4 = this.b;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        if ((p7.getTui() == null) || ((p7.getTui().getAiGenerateStatus() != 2) || (!android.text.TextUtils.isEmpty(p7.getTui().getRemark())))) {
            int v1_12 = 8;
        } else {
            v1_12 = 0;
        }
        v0_4.tvHistory.setVisibility(v1_12);
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.w0().s().getValue(), p7.getCreateUserId())) {
            com.hjq.bar.TitleBar v7_3 = this.b;
            if (v7_3 != null) {
                v5 = v7_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5.titleBar.I(2131231873);
        }
        return;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView O(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.f;
    }

    private final void O0(com.yunke.common.net.entity.TaskEntity p12)
    {
        String v0_8;
        android.content.res.Resources v4_3;
        int v7;
        android.widget.TextView v12_15;
        int v6;
        int v5_1;
        int v1_2 = 2131100721;
        int v2_0 = "视频评论互动";
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v3 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p12.getTaskType(), "24")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p12.getTaskType(), "23")) {
                v0_8 = 2131231856;
                v4_3 = 2131231913;
                v5_1 = 2131099823;
                v1_2 = 2131099825;
                v2_0 = "视频号评论互动";
                v6 = 2131099825;
                v12_15 = 0;
                v7 = 2131099823;
            } else {
                v12_15 = Integer.valueOf(2131099780);
                v0_8 = 2131231855;
                v4_3 = 2131231911;
                v5_1 = 2131099779;
                v6 = 2131099782;
                v7 = 2131099806;
            }
        } else {
            v12_15 = Integer.valueOf(2131099817);
            v0_8 = 2131231857;
            v4_3 = 2131231915;
            v5_1 = 2131099813;
            v6 = 2131099822;
            v7 = 2131099826;
        }
        android.content.res.Resources v8_0 = this.b;
        if (v8_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_0 = 0;
        }
        v8_0.slAdd.setVisibility(0);
        android.content.res.Resources v8_2 = this.b;
        if (v8_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_2 = 0;
        }
        v8_2.tvAddText.setText(v2_0);
        int v2_1 = this.b;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.tvAddText.setCompoundDrawables(0, 0, 0, 0);
        if (v12_15 != null) {
            android.widget.TextView v12_18 = v12_15.intValue();
            int v2_3 = this.b;
            if (v2_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v2_3.tvAddText.setTextColor(this.getResources().getColor(v12_18));
        }
        android.widget.TextView v12_20 = this.b;
        if (v12_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_20 = 0;
        }
        v12_20.rv.setVisibility(8);
        android.widget.TextView v12_22 = this.b;
        if (v12_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_22 = 0;
        }
        v12_22.ivBackground.setImageResource(v4_3);
        android.widget.TextView v12_24 = this.b;
        if (v12_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_24 = 0;
        }
        v12_24.ivTask.setImageResource(v0_8);
        android.widget.TextView v12_26 = this.b;
        if (v12_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_26 = 0;
        }
        v12_26.slBtn.r(90, this.getResources().getColor(v5_1), this.getResources().getColor(v6));
        android.widget.TextView v12_2 = this.b;
        if (v12_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_2 = 0;
        }
        v12_2.slAdd.r(90, this.getResources().getColor(v7), this.getResources().getColor(v1_2));
        android.widget.TextView v12_4 = this.b;
        if (v12_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_4 = 0;
        }
        v12_4.tvTaskConditionL.setText("执行范围");
        android.widget.TextView v12_6 = this.b;
        if (v12_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_6 = 0;
        }
        v12_6.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        android.widget.TextView v12_9 = this.b;
        if (v12_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_9 = 0;
        }
        v12_9.tvCondition.setText("");
        android.widget.TextView v12_11 = this.b;
        if (v12_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_11 = 0;
        }
        v12_11.tvTaskConditionL.setVisibility(8);
        android.widget.TextView v12_13 = this.b;
        if (v12_13 != null) {
            v3 = v12_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.tvCondition.setVisibility(8);
        return;
    }

    public static final synthetic String P(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.a;
    }

    private final void P0()
    {
        com.lihang.ShadowLayout v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231913);
        com.lihang.ShadowLayout v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivTask.setImageResource(2131231860);
        com.lihang.ShadowLayout v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTaskConditionL.setText("执行数量");
        com.lihang.ShadowLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        com.lihang.ShadowLayout v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvCondition.setText("1");
        com.lihang.ShadowLayout v0_9 = this.b;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slBtn.r(90, this.getResources().getColor(2131099823), this.getResources().getColor(2131099825));
        return;
    }

    public static final synthetic kotlinx.coroutines.Job Q(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.h;
    }

    private final void Q0(com.yunke.common.net.entity.TaskEntity p8)
    {
        int v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231904);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivTask.setImageResource(2131231905);
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.lihang.ShadowLayout v8_2;
        v0_3.tvTaskConditionL.setText("执行范围");
        int v0_6 = com.blankj.utilcode.util.n0.w(p8.getCondition(), "value");
        if (v0_6 == 0) {
            v8_2 = new android.text.SpannableString("");
        } else {
            com.lihang.ShadowLayout v8_4 = com.blankj.utilcode.util.n0.w(p8.getCondition(), "unit");
            int v3_4 = "个小时";
            if (v8_4 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "getString(it.condition, \"unit\")");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_4, "1")) {
                    v3_4 = "天";
                }
            }
            int v4_3 = new StringBuilder();
            v4_3.append("超过 ");
            v4_3.append(v0_6);
            v4_3.append(" ");
            v4_3.append(v3_4);
            v4_3.append("未回复客户");
            v8_2 = new android.text.SpannableString(v4_3.toString());
            v8_2.setSpan(new android.text.style.ForegroundColorSpan(this.getResources().getColor(2131099735)), 3, (v0_6.length() + 3), 33);
        }
        int v0_11 = this.b;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        int v0_13 = this.b;
        if (v0_13 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvCondition.setText(v8_2);
        com.lihang.ShadowLayout v8_7 = this.b;
        if (v8_7 != null) {
            v1_0 = v8_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slBtn.r(90, this.getResources().getColor(2131099772), this.getResources().getColor(2131099774));
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel R(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        return p0.w0();
    }

    private final void R0(com.yunke.common.net.entity.TaskEntity p6)
    {
        int v0_0 = this.x0(p6);
        android.widget.TextView v6_1 = this.y0(p6);
        int v1_5 = this.b;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v2 = 0;
        if (v1_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.ivBackground.setImageResource(((Number) v0_0.getFirst()).intValue());
        int v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.ivTask.setImageResource(((Number) v0_0.getSecond()).intValue());
        int v0_4 = this.b;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        int v0_6 = this.b;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvCondition.setText("");
        int v0_8 = this.b;
        if (v0_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.slBtn.r(90, ((Number) v6_1.getFirst()).intValue(), ((Number) v6_1.getSecond()).intValue());
        android.widget.TextView v6_5 = this.b;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        v6_5.tvTaskConditionL.setVisibility(8);
        android.widget.TextView v6_7 = this.b;
        if (v6_7 != null) {
            v2 = v6_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvCondition.setVisibility(8);
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.C0(p1);
        return;
    }

    private final void S0(com.yunke.common.net.entity.TaskEntity p13)
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.scrollView.setVisibility(8);
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clTkTask.setVisibility(0);
        android.widget.TextView v0_3 = this.w0();
        String v3_1 = p13.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "it.taskKey");
        v0_3.C(v3_1, 4);
        String v6 = p13.getTaskType();
        String v7 = p13.getTaskTypeQ();
        String v8 = p13.getIsCondition();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8, "it.isCondition");
        android.widget.TextView v0_5 = com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, v6, v7, v8, 0, 8, 0);
        String v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        v3_2.tvTkType.setText(v0_5);
        android.widget.TextView v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.tvTkPushTime.setText(p13.getStartTime());
        android.widget.TextView v0_8 = this.b;
        if (v0_8 != null) {
            v1 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvTkEndTime.setText(p13.getEndTime());
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    private final void T0(com.yunke.common.net.entity.TaskEntity p6)
    {
        int v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231915);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivTask.setImageResource(2131231896);
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTaskConditionL.setText("执行范围");
        int v0_5 = this.b;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvCondition.setTextColor(this.getResources().getColor(2131099735));
        int v0_7 = this.b;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v0_8 = v0_7.tvCondition;
        com.lihang.ShadowLayout v6_1 = p6.getExpandItem1();
        if (v6_1 == null) {
            v6_1 = "";
        }
        v0_8.setText(v6_1);
        com.lihang.ShadowLayout v6_2 = this.b;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        v6_2.tvTkScopeL.setText("拓客行业");
        com.lihang.ShadowLayout v6_4 = this.b;
        if (v6_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_4 = 0;
        }
        v6_4.tvStatusType.setVisibility(0);
        com.lihang.ShadowLayout v6_6 = this.b;
        if (v6_6 != null) {
            v1_0 = v6_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slBtn.r(90, this.getResources().getColor(2131099813), this.getResources().getColor(2131099822));
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.repository.model.TiktokTaskConfigModel p1)
    {
        p0.e = p1;
        return;
    }

    private final void U0()
    {
        com.lihang.ShadowLayout v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBackground.setImageResource(2131231915);
        com.lihang.ShadowLayout v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivTask.setImageResource(2131231896);
        com.lihang.ShadowLayout v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTaskConditionL.setText("执行数量");
        com.lihang.ShadowLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        com.lihang.ShadowLayout v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvCondition.setText("1");
        com.lihang.ShadowLayout v0_9 = this.b;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slBtn.r(90, this.getResources().getColor(2131099813), this.getResources().getColor(2131099822));
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.D0(p1);
        return;
    }

    private final void V0(com.yunke.common.net.entity.TaskEntity p10)
    {
        if (p10.getFarmConfig() != null) {
            int v2_1;
            int v3_0;
            android.widget.TextView v10_15;
            int v1_7;
            String v0_4 = com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, p10.getTaskType(), p10.getTaskTypeQ(), 0, 0, 12, 0);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getTaskTypeQ(), "4")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p10.getTaskTypeQ(), "1")) {
                    v10_15 = 2131231848;
                    v1_7 = 2131231494;
                    v2_1 = 2131099814;
                    v3_0 = 2131099815;
                } else {
                    v10_15 = 2131232556;
                    v1_7 = 2131231914;
                    v2_1 = 2131099767;
                    v3_0 = 2131099770;
                }
            } else {
                v10_15 = 2131232518;
                v1_7 = 2131231911;
                v2_1 = 2131099780;
                v3_0 = 2131099782;
            }
            int v4_1 = this.b;
            com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v6_0 = 0;
            if (v4_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            v4_1.tvAddText.setTextColor(this.getResources().getColor(2131100721));
            int v4_3 = this.b;
            if (v4_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v4_3.slAdd.setVisibility(0);
            int v4_5 = this.b;
            if (v4_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v4_5.tvAddText.setText(v0_4);
            String v0_8 = this.b;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            v0_8.tvAddText.setCompoundDrawables(0, 0, 0, 0);
            String v0_10 = this.b;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v0_10.rv.setVisibility(8);
            String v0_12 = this.b;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.ivBackground.setImageResource(v1_7);
            String v0_14 = this.b;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.ivTask.setImageResource(v10_15);
            android.widget.TextView v10_16 = this.b;
            if (v10_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_16 = 0;
            }
            v10_16.slBtn.r(90, this.getResources().getColor(v2_1), this.getResources().getColor(v3_0));
            android.widget.TextView v10_1 = this.b;
            if (v10_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_1 = 0;
            }
            v10_1.slAdd.r(90, this.getResources().getColor(v2_1), this.getResources().getColor(v3_0));
            android.widget.TextView v10_3 = this.b;
            if (v10_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_3 = 0;
            }
            v10_3.tvTaskConditionL.setText("执行范围");
            android.widget.TextView v10_5 = this.b;
            if (v10_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_5 = 0;
            }
            v10_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
            android.widget.TextView v10_7 = this.b;
            if (v10_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_7 = 0;
            }
            v10_7.tvCondition.setText("");
            android.widget.TextView v10_9 = this.b;
            if (v10_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_9 = 0;
            }
            v10_9.tvTaskConditionL.setVisibility(8);
            android.widget.TextView v10_11 = this.b;
            if (v10_11 != null) {
                v6_0 = v10_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v6_0.tvCondition.setVisibility(8);
            return;
        } else {
            return;
        }
    }

    public static final synthetic void W(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.E0(p1);
        return;
    }

    private final void W0(com.yunke.common.net.entity.TaskEntity p5)
    {
        com.lihang.ShadowLayout v5_0 = this.b;
        int v0_0 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.ivBackground.setImageResource(2131231918);
        com.lihang.ShadowLayout v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.ivTask.setImageResource(2131231883);
        com.lihang.ShadowLayout v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.tvTaskConditionL.setText("执行范围");
        com.lihang.ShadowLayout v5_5 = this.b;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.tvCondition.setTextColor(this.getResources().getColor(2131099727));
        com.lihang.ShadowLayout v5_7 = this.b;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.tvCondition.setText("");
        com.lihang.ShadowLayout v5_9 = this.b;
        if (v5_9 != null) {
            v0_0 = v5_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.slBtn.r(90, this.getResources().getColor(2131099823), this.getResources().getColor(2131099825));
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.F0(p1);
        return;
    }

    public static final synthetic void Y(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.G0(p1);
        return;
    }

    public static final synthetic void Z(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.H0(p1);
        return;
    }

    public static final synthetic void a0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.I0(p1);
        return;
    }

    public static final synthetic void b0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.J0(p1);
        return;
    }

    public static final synthetic void c0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.K0(p1);
        return;
    }

    public static final synthetic void d0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.L0(p1);
        return;
    }

    public static final synthetic void e0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.M0(p1);
        return;
    }

    public static final synthetic void f0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, kotlinx.coroutines.Job p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void g0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.N0(p1);
        return;
    }

    public static final synthetic void h0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.O0(p1);
        return;
    }

    public static final synthetic void i0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        p0.P0();
        return;
    }

    private final void initLiveData()
    {
        this.w0().o().observeStatus(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$1(this));
        this.w0().o().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$2(this)));
        this.w0().e().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$3(this)));
        this.w0().q().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$4(this)));
        this.w0().m().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$5(this)));
        this.w0().g().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$6.a));
        this.w0().r().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$7(this)));
        this.w0().i().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$8(this)));
        this.w0().h().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$9(this)));
        this.w0().u().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$10(this)));
        this.w0().w().observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$11(this)));
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.helper.ui.materialHome.adapter.HomeTaskDetailsAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.b;
        com.yunke.helper.ui.materialHome.adapter.HomeTaskDetailsAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.c;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.addChildClickViewIds(new int[] {2131365283, 2131362484, 2131362592}));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.j);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rv;
        com.yunke.helper.ui.materialHome.adapter.HomeTaskDetailsAdapter v1_0 = this.c;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    public static final synthetic void j0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.Q0(p1);
        return;
    }

    public static final synthetic void k0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.R0(p1);
        return;
    }

    public static final synthetic void l0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.S0(p1);
        return;
    }

    public static final synthetic void m0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.T0(p1);
        return;
    }

    public static final synthetic void n0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0)
    {
        p0.U0();
        return;
    }

    public static final synthetic void o0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.V0(p1);
        return;
    }

    public static final synthetic void p0(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p0, com.yunke.common.net.entity.TaskEntity p1)
    {
        p0.W0(p1);
        return;
    }

    private final void q0(int p5)
    {
        com.google.android.material.progressindicator.LinearProgressIndicator v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.linearProgress.setVisibility(0);
        com.google.android.material.progressindicator.LinearProgressIndicator v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.linearProgress.setTrackColor(android.graphics.Color.parseColor("#B3FFFFFF"));
        com.google.android.material.progressindicator.LinearProgressIndicator v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.google.android.material.progressindicator.LinearProgressIndicator v0_9;
        v0_3.linearProgress.setIndicatorColor(new int[] {androidx.core.content.ContextCompat.getColor(this, 2131100652)}));
        com.google.android.material.progressindicator.LinearProgressIndicator v0_8 = ((com.yunke.common.net.entity.TaskEntity) this.w0().o().getValue());
        if (v0_8 == null) {
            v0_9 = 0;
        } else {
            v0_9 = v0_8.getDoStatus();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_9, "3")) {
            com.google.android.material.progressindicator.LinearProgressIndicator v0_11 = this.b;
            if (v0_11 != null) {
                v2 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.linearProgress.setProgress(p5);
            return;
        } else {
            com.google.android.material.progressindicator.LinearProgressIndicator v5_1 = this.b;
            if (v5_1 != null) {
                v2 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.linearProgress.setProgress(100);
            return;
        }
    }

    private final String u0(String p2)
    {
        if (p2 != null) {
            switch (p2.hashCode()) {
                case 49:
                    if (p2.equals("1")) {
                        return "门店推广";
                    }
                case 50:
                    if (p2.equals("2")) {
                        return "商品推广";
                    }
                case 51:
                    if (p2.equals("3")) {
                        return "团购";
                    }
                default:
            }
        }
        return "不添加推广";
    }

    private final double v0(com.yunke.common.net.entity.TaskEntity p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getDoStatus(), "3")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getTaskType(), "3")) {
                return 0;
            } else {
                return this.r0(p3.getTaskQuan(), p3.getDoneQuan());
            }
        } else {
            return 4636737291354636288;
        }
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel w0()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel) this.d.getValue());
    }

    public final void X0(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.EnterpriseVipDialog(p3, p4)).P();
        return;
    }

    public final void Y0(android.app.Activity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        com.yunke.helper.dialog.PermissionDialog v1_2 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(p3).M(v1_2).N(v1_2).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p3)).P();
        return;
    }

    public final void Z0()
    {
        this.a1(this.w0().A("0"), this);
        return;
    }

    public final void a1(com.yunke.common.net.entity.TaskEntity p4, android.app.Activity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "activity");
        if ((!p5.isFinishing()) && (!p5.isDestroyed())) {
            com.hjq.permissions.g0.a0(p5).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"})).s(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$startTask$1(p4, this, p5));
        }
        return;
    }

    protected void initView()
    {
        com.jeremyliao.liveeventbus.core.Observable v0_0 = this.b;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clEmpty.setVisibility(8);
        com.jeremyliao.liveeventbus.core.Observable v0_2 = this.getIntent().getStringExtra("task_key");
        if (!android.text.TextUtils.isEmpty(v0_2)) {
            this.a = String.valueOf(v0_2);
        }
        com.jeremyliao.liveeventbus.core.Observable v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
            v0_4 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_4)) {
            this.g = 0;
            com.jeremyliao.liveeventbus.core.Observable v0_7 = this.h;
            if (v0_7 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_7, 0, 1, 0);
            }
            this.A0();
            this.initRv();
            this.initLiveData();
            com.jeremyliao.liveeventbus.core.Observable v0_8 = this.b;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            v0_8.slBtn.setOnClickListener(this);
            com.jeremyliao.liveeventbus.core.Observable v0_10 = this.b;
            if (v0_10 != null) {
                v2 = v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.tvHistory.setOnClickListener(this);
            com.jeremyliao.liveeventbus.LiveEventBus.get("task_details_ai_result").observe(this, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initView$1(this));
            return;
        } else {
            this.finish();
            return;
        }
    }

    public void onClick(android.view.View p12)
    {
        boolean v12_1;
        java.util.ArrayList v3_2 = ((com.yunke.common.net.entity.TaskEntity) this.w0().o().getValue());
        String v0_1 = 0;
        if (!p12) {
            v12_1 = 0;
        } else {
            v12_1 = Integer.valueOf(p12.getId());
        }
        String v1_0 = this.b;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.slBtn.getId();
        if ((!v12_1) || (v12_1.intValue() != v1_2)) {
            String v1_18 = this.b;
            if (v1_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_18 = 0;
            }
            String v1_20 = v1_18.tvHistory.getId();
            if ((v12_1) && (v12_1.intValue() == v1_20)) {
                boolean v12_84 = new android.content.Intent();
                if (v3_2 != null) {
                    v0_1 = v3_2.getTaskKey();
                }
                v12_84.putExtra("taskKey", v0_1);
                v12_84.setClass(this, com.yunke.helper.ui.materialHome.XhsTaskHistoryActivity);
                this.startActivity(v12_84);
            }
        } else {
            String v1_10 = System.currentTimeMillis();
            if ((v1_10 - this.i) >= 1500) {
                if (!com.yunke.helper.ui.task.TaskDataUtils.a.D(v3_2)) {
                    com.yunke.util.j.a("任务启动", "防止重复点击");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
                        this.i = v1_10;
                        String v1_22 = this.a;
                        if (v1_22 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                            v1_22 = 0;
                        }
                        boolean v12_87;
                        int v4_24 = new StringBuilder();
                        v4_24.append("task_key: ");
                        v4_24.append(v1_22);
                        com.yunke.util.LogUtils.a.c(v4_24.toString());
                        if (v3_2 == null) {
                            v12_87 = 0;
                        } else {
                            v12_87 = v3_2.getTaskType();
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_87, "22")) {
                            boolean v12_89;
                            if (v3_2 == null) {
                                v12_89 = 0;
                            } else {
                                v12_89 = v3_2.getTaskType();
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_89, "23")) {
                                boolean v12_91;
                                if (v3_2 == null) {
                                    v12_91 = 0;
                                } else {
                                    v12_91 = v3_2.getTaskType();
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_91, "24")) {
                                    boolean v12_93;
                                    if (v3_2 == null) {
                                        v12_93 = 0;
                                    } else {
                                        v12_93 = v3_2.getTaskType();
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_93, "29")) {
                                        boolean v12_95;
                                        if (v3_2 == null) {
                                            v12_95 = 0;
                                        } else {
                                            v12_95 = v3_2.getTaskType();
                                        }
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_95, "30")) {
                                            boolean v12_2;
                                            if (v3_2 == null) {
                                                v12_2 = 0;
                                            } else {
                                                v12_2 = v3_2.getTaskType();
                                            }
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_2, "16")) {
                                                boolean v12_4;
                                                if (v3_2 == null) {
                                                    v12_4 = 0;
                                                } else {
                                                    v12_4 = v3_2.getTaskType();
                                                }
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_4, "17")) {
                                                    boolean v12_6;
                                                    if (v3_2 == null) {
                                                        v12_6 = 0;
                                                    } else {
                                                        v12_6 = v3_2.getTaskType();
                                                    }
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v12_6, "15")) {
                                                        boolean v12_9;
                                                        if (v3_2 == null) {
                                                            v12_9 = 0;
                                                        } else {
                                                            v12_9 = v3_2.getIsCondition();
                                                        }
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v12_9, "1")) {
                                                            if (v3_2 == null) {
                                                                if (v3_2 == null) {
                                                                    boolean v12_15;
                                                                    if (v3_2 == null) {
                                                                        v12_15 = 0;
                                                                    } else {
                                                                        v12_15 = v3_2.getTaskType();
                                                                    }
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v12_15, "2")) {
                                                                        boolean v12_17;
                                                                        if (v3_2 == null) {
                                                                            v12_17 = 0;
                                                                        } else {
                                                                            v12_17 = v3_2.getTaskTypeQ();
                                                                        }
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v12_17, "6")) {
                                                                            boolean v12_19;
                                                                            if (v3_2 == null) {
                                                                                v12_19 = 0;
                                                                            } else {
                                                                                v12_19 = v3_2.getConditionContents();
                                                                            }
                                                                            if ((!v12_19) || (v12_19.isEmpty())) {
                                                                                com.yunke.common.util.a.b(this, "好友数量为空");
                                                                                return;
                                                                            }
                                                                        }
                                                                    }
                                                                    boolean v12_21;
                                                                    if (v3_2 == null) {
                                                                        v12_21 = 0;
                                                                    } else {
                                                                        v12_21 = v3_2.getTaskType();
                                                                    }
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v12_21, "18")) {
                                                                        boolean v12_23 = v3_2.getConditionContents();
                                                                        if ((!v12_23) || (v12_23.isEmpty())) {
                                                                            com.yunke.common.util.a.b(this, "好友数量为空");
                                                                            return;
                                                                        }
                                                                    }
                                                                    boolean v12_49 = this.a;
                                                                    if (!v12_49) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                                                                        v12_49 = 0;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_49, "default_add_task")) {
                                                                        boolean v12_51 = this.a;
                                                                        if (v12_51) {
                                                                            v0_1 = v12_51;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "default_task")) {
                                                                            if (v3_2 != null) {
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getTaskType(), "11")) {
                                                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getTaskType(), "3")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getTaskTypeQ(), "1")) || (!com.yunke.common.utils.b0.b("key_task_add_friend_interval_setting", 1)))) {
                                                                                        this.a1(v3_2, this);
                                                                                        return;
                                                                                    } else {
                                                                                        String v1_12 = Boolean.FALSE;
                                                                                        new com.lxj.xpopup.XPopup$Builder(this).M(v1_12).N(v1_12).H(0).r(new com.yunke.helper.dialog.TaskAddFriendIntervalTimeDialog(this).a0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$onClick$2$2(this, v3_2))).P();
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    boolean v12_71 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v12_71);
                                                                                    if (v12_71.j()) {
                                                                                        com.yunke.helper.ui.task.TaskDataUtils.T(com.yunke.helper.ui.task.TaskDataUtils.a, this, v3_2, 0, 4, 0);
                                                                                        this.finish();
                                                                                        return;
                                                                                    } else {
                                                                                        boolean v12_75 = new android.content.Intent(this, com.yunke.rpa.capture.ScreenCaptureRequestActivity);
                                                                                        String v1_17 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                                                        if (v1_17 != null) {
                                                                                            v1_17.c(v12_75, 0, new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$onClick$lambda$2$$inlined$forActivityResult$default$1(this, v3_2));
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.Z0();
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        if (com.yunke.helper.task.m4.l2(this, this.w0().n(), "", "", com.yunke.helper.utils.k.c(), -1, 1, 1, 1)) {
                                                                            this.w0().B("add", "1");
                                                                            return;
                                                                        }
                                                                    }
                                                                    return;
                                                                } else {
                                                                    boolean v12_13 = v3_2.getTui();
                                                                    if ((!v12_13) || (v12_13.getAiGenerateStatus() != 3)) {
                                                                    }
                                                                }
                                                            } else {
                                                                boolean v12_11 = v3_2.getTui();
                                                                if ((!v12_11) || (v12_11.getAiGenerateStatus() != 0)) {
                                                                }
                                                            }
                                                            boolean v12_25 = this.w0();
                                                            if (v3_2 != null) {
                                                                v0_1 = v3_2.getTaskKey();
                                                            }
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                                                            v12_25.v(v0_1);
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    boolean v12_29 = ((java.util.Collection) this.w0().u().getValue());
                                                    if ((v12_29) && (!v12_29.isEmpty())) {
                                                        boolean v12_33 = this.w0().u().getValue();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v12_33);
                                                        boolean v12_34 = ((Iterable) v12_33);
                                                        if ((!(v12_34 instanceof java.util.Collection)) || (!((java.util.Collection) v12_34).isEmpty())) {
                                                            boolean v12_35 = v12_34.iterator();
                                                            while (v12_35.hasNext()) {
                                                                if (((com.yunke.common.net.entity.WakeupInfoEntity) v12_35.next()).getNum() > 0) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    boolean v12_36 = this.w0();
                                                    String v1_4 = com.yunke.login.l0.C().userId;
                                                    String v2_1 = "";
                                                    if (v1_4 == null) {
                                                        v1_4 = "";
                                                    }
                                                    if (v3_2 != null) {
                                                        v0_1 = v3_2.getTaskKey();
                                                    }
                                                    if (v0_1 != null) {
                                                        v2_1 = v0_1;
                                                    }
                                                    v12_36.D(v1_4, v2_1);
                                                    com.yunke.common.util.a.b(this, "暂无唤醒数据");
                                                    return;
                                                }
                                            } else {
                                                boolean v12_38;
                                                if (v3_2 == null) {
                                                    v12_38 = 0;
                                                } else {
                                                    v12_38 = v3_2.getTaskTypeQ();
                                                }
                                                if ((v12_38) && ((v12_38.length() != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v12_38, "5")))) {
                                                    this.e.setType("4");
                                                }
                                                this.e.setSource(2);
                                                boolean v12_42 = this.e;
                                                String v1_9 = this.a;
                                                if (v1_9 != null) {
                                                    v0_1 = v1_9;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                                                }
                                                v12_42.setTaskId(v0_1);
                                                this.w0().j(this.e);
                                                return;
                                            }
                                        } else {
                                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.g2(this, 0, v3_2);
                                        }
                                    } else {
                                        com.yunke.helper.autoTask.AiTaskAutoUtil.a.Y1(this, 0, v3_2);
                                    }
                                } else {
                                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.e2(this, 0, v3_2);
                                }
                            } else {
                                com.yunke.helper.autoTask.AiTaskAutoUtil.a.Z1(this, 0, v3_2);
                            }
                        } else {
                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.b2(this, 0, v3_2);
                        }
                    }
                } else {
                    this.X0(this, 13);
                    return;
                }
            }
        }
        return;
    }

    protected void onPause()
    {
        super.onPause();
        com.lxj.xpopup.core.BasePopupView v0_0 = this.h;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        com.lxj.xpopup.core.BasePopupView v0_1 = this.f;
        if (v0_1 != null) {
            v0_1.t();
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
            v0_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                v0_1 = 0;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual("default_task", v0_1)) {
                androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                    v0_3 = 0;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual("default_add_task", v0_3)) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.w0();
                    String v3_2 = this.a;
                    if (v3_2 != null) {
                        v2 = v3_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                    }
                    v0_5.y(v2);
                    if (com.yunke.helper.utils.k.d(this)) {
                        if (com.hjq.permissions.g0.j(this, new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) {
                            com.yunke.util.j.a("当前工作手机-----", "白名单保活了");
                        } else {
                            com.yunke.util.WorkPhonePermissionsUtil.a.a(this);
                            return;
                        }
                    }
                    return;
                }
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.a;
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                v0_6 = 0;
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.t0(v0_6);
            String v4_0 = this.b;
            if (v4_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_0 = 0;
            }
            String v4_1 = v4_0.tvTaskName;
            String v6_0 = this.a;
            if (v6_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                v6_0 = 0;
            }
            String v6_2;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("default_add_task", v6_0)) {
                v6_2 = "朋友圈任务";
            } else {
                v6_2 = "加好友任务";
            }
            v4_1.setText(v6_2);
            String v4_2 = this.a;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                v4_2 = 0;
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual("default_add_task", v4_2)) {
                this.K0(v0_7);
            } else {
                this.C0(v0_7);
            }
            androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.b;
            if (v0_8 != null) {
                v2 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.clTaskInfo.setVisibility(8);
        }
    }

    public final double r0(int p3, int p4)
    {
        if (p3 != 0) {
            return ((((double) p4) / ((double) p3)) * ((double) 100));
        } else {
            return 0;
        }
    }

    protected void refresh()
    {
        return;
    }

    public final void s0(String p2, android.app.Activity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "task_key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        if (!android.text.TextUtils.isEmpty(p2)) {
            com.yunke.common.net.d.D().c(p2).enqueue(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$deleteTask$1(p3));
        }
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityHomeTaskDetailsBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…HomeTaskDetailsActivity))");
        this.b = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final com.yunke.common.net.entity.TaskEntity t0(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        String v0_6 = this.w0().f();
        String v1_0 = "0";
        if (!kotlin.jvm.internal.Intrinsics.areEqual("default_task", p4)) {
            com.yunke.common.net.entity.TaskEntity v4_1 = this.w0();
            String v0_2 = ((String) v0_6.get("add"));
            if (v0_2 != null) {
                v1_0 = v0_2;
            }
            return v4_1.z(v1_0);
        } else {
            com.yunke.common.net.entity.TaskEntity v4_3 = this.w0();
            String v0_4 = ((String) v0_6.get("sns"));
            if (v0_4 != null) {
                v1_0 = v0_4;
            }
            return v4_3.A(v1_0);
        }
    }

    public final kotlin.Pair x0(com.yunke.common.net.entity.TaskEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        kotlin.Pair v3_6 = p3.getTaskType();
        if (v3_6 != null) {
            Integer v0_13 = v3_6.hashCode();
            switch (v0_13) {
                case 1603:
                    if (v3_6.equals("25")) {
                    }
                    break;
                case 1604:
                    if (v3_6.equals("26")) {
                        return new kotlin.Pair(Integer.valueOf(2131232486), Integer.valueOf(2131232486));
                    }
                case 1605:
                    if (v3_6.equals("27")) {
                        return new kotlin.Pair(Integer.valueOf(2131232485), Integer.valueOf(2131232485));
                    }
                default:
                    switch (v0_13) {
                        case 1660:
                            if (v3_6.equals("40")) {
                            }
                            break;
                        case 1661:
                            if (v3_6.equals("41")) {
                                return new kotlin.Pair(Integer.valueOf(2131232486), Integer.valueOf(2131232486));
                            }
                        case 1662:
                            if (v3_6.equals("42")) {
                                return new kotlin.Pair(Integer.valueOf(2131232485), Integer.valueOf(2131232485));
                            }
                        default:
                    }
            }
            return new kotlin.Pair(Integer.valueOf(2131232488), Integer.valueOf(2131232488));
        }
        return new kotlin.Pair(Integer.valueOf(2131232487), Integer.valueOf(2131232487));
    }

    public final kotlin.Pair y0(com.yunke.common.net.entity.TaskEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        kotlin.Pair v4_6 = p4.getTaskType();
        if (v4_6 != null) {
            Integer v0_11 = v4_6.hashCode();
            switch (v0_11) {
                case 1603:
                    if (v4_6.equals("25")) {
                    }
                    break;
                case 1604:
                    if (v4_6.equals("26")) {
                        return new kotlin.Pair(Integer.valueOf(this.getResources().getColor(2131099782)), Integer.valueOf(this.getResources().getColor(2131099782)));
                    }
                case 1605:
                    if (v4_6.equals("27")) {
                        return new kotlin.Pair(Integer.valueOf(this.getResources().getColor(2131099823)), Integer.valueOf(this.getResources().getColor(2131099823)));
                    }
                default:
                    switch (v0_11) {
                        case 1660:
                            if (v4_6.equals("40")) {
                            }
                            break;
                        case 1661:
                            if (v4_6.equals("41")) {
                                return new kotlin.Pair(Integer.valueOf(this.getResources().getColor(2131099782)), Integer.valueOf(this.getResources().getColor(2131099782)));
                            }
                        case 1662:
                            if (v4_6.equals("42")) {
                                return new kotlin.Pair(Integer.valueOf(this.getResources().getColor(2131099823)), Integer.valueOf(this.getResources().getColor(2131099823)));
                            }
                        default:
                    }
            }
            return new kotlin.Pair(Integer.valueOf(this.getResources().getColor(2131099735)), Integer.valueOf(this.getResources().getColor(2131099735)));
        }
        return new kotlin.Pair(Integer.valueOf(this.getResources().getColor(2131100652)), Integer.valueOf(this.getResources().getColor(2131100652)));
    }

    public final void z0()
    {
        String v2_1 = Boolean.FALSE;
        this.f = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v2_1).Z(1).S(v2_1).r(new com.yunke.helper.dialog.loading.ShareLoadingDialog(this, "正在生成"));
        return;
    }
}
