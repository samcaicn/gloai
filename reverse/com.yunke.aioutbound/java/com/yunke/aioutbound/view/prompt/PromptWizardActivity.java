package com.yunke.aioutbound.view.prompt;
public final class PromptWizardActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public int callType;
    private final String closingRemarks;
    private int currentStep;
    private long dbId;
    private int maxToken;
    private final java.util.ArrayList stepList;
    private final int totalStep;

    public PromptWizardActivity()
    {
        this.totalStep = 7;
        this.closingRemarks = "#结束语\n当客户不符合以上所有情况并且出现以下情况时，只能固定回复${结束语变量} 。不需要回复其他内容。\n1、当对方明确表示结束对话时（例如：对方说再见、拜拜等）；\n2、当对方表示让你留言或表示主人无法接听时；\n3、你需要判断对方是否是语音信箱、语音助手、机器人、智能语音助手接听电话时，如果是时；\n4、当对方表示电话会被录音时；&;\n";
        String v3 = "# 品牌与话术风格";
        String v5 = "# 对话策略";
        this.stepList = kotlin.collections.CollectionsKt.arrayListOf(new String[] {"# 角色定义", "# 结束语与特殊场景"}));
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final synthetic long access$getDbId$p(com.yunke.aioutbound.view.prompt.PromptWizardActivity p2)
    {
        return p2.dbId;
    }

    public static final synthetic void access$onSave(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        p0.onSave();
        return;
    }

    public static final synthetic String access$refreshPreview(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        return p0.refreshPreview();
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityPromptWizardBinding access$viewBinding(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.prompt.PromptWizardViewModel access$viewModel(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        return ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) p0.viewModel());
    }

    private final String buildPromptFromInputs()
    {
        StringBuilder v1_8 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v1_8 != null) {
            String v3_1;
            String v3_41 = v1_8.etRole.getText();
            if (v3_41 == null) {
                v3_1 = 0;
            } else {
                String v3_0 = v3_41.toString();
                if (v3_0 == null) {
                } else {
                    v3_1 = kotlin.text.StringsKt.trim(v3_0).toString();
                }
            }
            if (v3_1 == null) {
                v3_1 = "";
            }
            String v5_3;
            String v5_1 = v1_8.etBizIntro.getText();
            if (v5_1 == null) {
                v5_3 = 0;
            } else {
                String v5_2 = v5_1.toString();
                if (v5_2 == null) {
                } else {
                    v5_3 = kotlin.text.StringsKt.trim(v5_2).toString();
                }
            }
            if (v5_3 == null) {
                v5_3 = "";
            }
            String v6_3;
            String v6_1 = v1_8.etAudience.getText();
            if (v6_1 == null) {
                v6_3 = 0;
            } else {
                String v6_2 = v6_1.toString();
                if (v6_2 == null) {
                } else {
                    v6_3 = kotlin.text.StringsKt.trim(v6_2).toString();
                }
            }
            if (v6_3 == null) {
                v6_3 = "";
            }
            String v7_3;
            String v7_1 = v1_8.etGoal.getText();
            if (v7_1 == null) {
                v7_3 = 0;
            } else {
                String v7_2 = v7_1.toString();
                if (v7_2 == null) {
                } else {
                    v7_3 = kotlin.text.StringsKt.trim(v7_2).toString();
                }
            }
            if (v7_3 == null) {
                v7_3 = "";
            }
            String v8_3;
            String v8_1 = v1_8.etBrand.getText();
            if (v8_1 == null) {
                v8_3 = 0;
            } else {
                String v8_2 = v8_1.toString();
                if (v8_2 == null) {
                } else {
                    v8_3 = kotlin.text.StringsKt.trim(v8_2).toString();
                }
            }
            if (v8_3 == null) {
                v8_3 = "";
            }
            String v9_3;
            String v9_1 = v1_8.etTone.getText();
            if (v9_1 == null) {
                v9_3 = 0;
            } else {
                String v9_2 = v9_1.toString();
                if (v9_2 == null) {
                } else {
                    v9_3 = kotlin.text.StringsKt.trim(v9_2).toString();
                }
            }
            if (v9_3 == null) {
                v9_3 = "";
            }
            String v10_0;
            String v10_2 = v1_8.etPoliteness.getText();
            if (v10_2 == null) {
                v10_0 = 0;
            } else {
                String v10_3 = v10_2.toString();
                if (v10_3 == null) {
                } else {
                    v10_0 = kotlin.text.StringsKt.trim(v10_3).toString();
                }
            }
            if (v10_0 == null) {
                v10_0 = "";
            }
            String v11_3;
            String v11_1 = v1_8.etForbidden.getText();
            if (v11_1 == null) {
                v11_3 = 0;
            } else {
                String v11_2 = v11_1.toString();
                if (v11_2 == null) {
                } else {
                    v11_3 = kotlin.text.StringsKt.trim(v11_2).toString();
                }
            }
            if (v11_3 == null) {
                v11_3 = "";
            }
            String v12_3;
            String v12_1 = v1_8.etCompliance.getText();
            if (v12_1 == null) {
                v12_3 = 0;
            } else {
                String v12_2 = v12_1.toString();
                if (v12_2 == null) {
                } else {
                    v12_3 = kotlin.text.StringsKt.trim(v12_2).toString();
                }
            }
            if (v12_3 == null) {
                v12_3 = "";
            }
            String v13_3;
            String v13_1 = v1_8.etDiscoveryQuestions.getText();
            if (v13_1 == null) {
                v13_3 = 0;
            } else {
                String v13_2 = v13_1.toString();
                if (v13_2 == null) {
                } else {
                    v13_3 = kotlin.text.StringsKt.trim(v13_2).toString();
                }
            }
            if (v13_3 == null) {
                v13_3 = "";
            }
            String v14_3;
            String v14_1 = v1_8.etIntentRules.getText();
            if (v14_1 == null) {
                v14_3 = 0;
            } else {
                String v14_2 = v14_1.toString();
                if (v14_2 == null) {
                } else {
                    v14_3 = kotlin.text.StringsKt.trim(v14_2).toString();
                }
            }
            if (v14_3 == null) {
                v14_3 = "";
            }
            String v15_3;
            String v15_1 = v1_8.etObjection.getText();
            if (v15_1 == null) {
                v15_3 = 0;
            } else {
                String v15_2 = v15_1.toString();
                if (v15_2 == null) {
                } else {
                    v15_3 = kotlin.text.StringsKt.trim(v15_2).toString();
                }
            }
            if (v15_3 == null) {
                v15_3 = "";
            }
            String v4_3;
            String v4_1 = v1_8.etCta.getText();
            if (v4_1 == null) {
                v4_3 = 0;
            } else {
                String v4_2 = v4_1.toString();
                if (v4_2 == null) {
                } else {
                    v4_3 = kotlin.text.StringsKt.trim(v4_2).toString();
                }
            }
            String v17_0;
            if (v4_3 != null) {
                v17_0 = "";
            } else {
                v4_3 = "";
                v17_0 = "";
            }
            String v2_3;
            String v2_1 = v1_8.etFields.getText();
            if (v2_1 == null) {
                v2_3 = 0;
            } else {
                String v2_2 = v2_1.toString();
                if (v2_2 == null) {
                } else {
                    v2_3 = kotlin.text.StringsKt.trim(v2_2).toString();
                }
            }
            if (v2_3 == null) {
                v2_3 = v17_0;
            }
            String v16;
            StringBuilder v1_2 = v1_8.etEndingVar.getText();
            if (v1_2 == null) {
                v16 = 0;
            } else {
                StringBuilder v1_3 = v1_2.toString();
                if (v1_3 == null) {
                } else {
                    v16 = kotlin.text.StringsKt.trim(v1_3).toString();
                }
            }
            if (v16 == null) {
                v16 = v17_0;
            }
            String v18_1;
            String v17_1 = v2_3;
            StringBuilder v1_7 = new StringBuilder("#业务背景\n");
            if (v3_1.length() <= 0) {
                v18_1 = v4_3;
            } else {
                v18_1 = v4_3;
                ec4.u(v1_7, "角色定义：", v3_1, "\n");
            }
            if (v5_3.length() > 0) {
                ec4.u(v1_7, "业务简介：", v5_3, "\n");
            }
            if (v6_3.length() > 0) {
                ec4.u(v1_7, "受众人群：", v6_3, "\n");
            }
            v1_7.append("\n#目标\n");
            if (v7_3.length() > 0) {
                v1_7.append(v7_3);
                v1_7.append("\n");
            }
            v1_7.append("\n#话术风格\n");
            if (v8_3.length() > 0) {
                ec4.u(v1_7, "品牌/公司：", v8_3, "\n");
            }
            if (v9_3.length() > 0) {
                ec4.u(v1_7, "口吻：", v9_3, "\n");
            }
            if (v10_0.length() > 0) {
                ec4.u(v1_7, "语速/礼貌：", v10_0, "\n");
            }
            v1_7.append("\n#合规与禁用\n");
            if (v11_3.length() > 0) {
                v1_7.append("禁用/敏感：");
                v1_7.append(this.formatAsList(v11_3));
                v1_7.append("\n");
            }
            if (v12_3.length() > 0) {
                ec4.u(v1_7, "合规声明：", v12_3, "\n");
            }
            v1_7.append("\n#对话策略\n");
            if (v13_3.length() > 0) {
                v1_7.append("探需问题：\n");
                v1_7.append(this.formatAsBullets(v13_3));
                v1_7.append("\n");
            }
            if (v14_3.length() > 0) {
                v1_7.append("意向判断：\n");
                v1_7.append(this.formatAsBullets(v14_3));
                v1_7.append("\n");
            }
            if (v15_3.length() > 0) {
                v1_7.append("常见拒绝处理：\n");
                v1_7.append(this.formatAsBullets(v15_3));
                v1_7.append("\n");
            }
            v1_7.append("\n#信息收集\n");
            if (v18_1.length() > 0) {
                ec4.u(v1_7, "行动号召：", v18_1, "\n");
            }
            if (v17_1.length() > 0) {
                v1_7.append("需收集字段：\n");
                v1_7.append(this.formatAsBullets(v17_1));
                v1_7.append("\n");
            }
            v1_7.append("\n");
            String v0_1 = this.closingRemarks;
            if (v16.length() > 0) {
                v0_1 = kotlin.text.StringsKt.P(v0_1, "${结束语变量}", v16);
            }
            v1_7.append(v0_1);
            return kotlin.text.StringsKt.trim(v1_7.toString()).toString();
        } else {
            return "";
        }
    }

    private final String formatAsBullets(String p7)
    {
        String v6_0 = new kotlin.text.Regex;
        v6_0("[\\r\\n；;]+");
        int v0_1 = 0;
        String v6_6 = ((Iterable) v6_0.split(p7, 0));
        StringBuilder v7_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_6));
        String v6_1 = v6_6.iterator();
        while (v6_1.hasNext()) {
            v7_1.add(kotlin.text.StringsKt.trim(((String) v6_1.next())).toString());
        }
        String v6_2 = new java.util.ArrayList;
        v6_2();
        int v1_1 = v7_1.size();
        int v2_0 = 0;
        while (v2_0 < v1_1) {
            String v3_2 = v7_1.get(v2_0);
            v2_0++;
            if (((String) v3_2).length() > 0) {
                v6_2.add(v3_2);
            }
        }
        if (!v6_2.isEmpty()) {
            StringBuilder v7_4 = new StringBuilder();
            int v1_2 = v6_2.size();
            int v2_1 = 0;
            while (v2_1 < v1_2) {
                String v3_0 = v6_2.get(v2_1);
                v2_1++;
                int v4_0 = (v0_1 + 1);
                if (v0_1 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                String v3_1 = ((String) v3_0);
                int v0_3 = new StringBuilder();
                v0_3.append(v4_0);
                v0_3.append("、");
                v7_4.append(v0_3.toString());
                v7_4.append(v3_1);
                v7_4.append("\n");
                v0_1 = v4_0;
            }
            return v7_4.toString();
        } else {
            return "";
        }
    }

    private final String formatAsList(String p2)
    {
        String vtmp1 = s12.j("[\\r\\n]+", p2, "，");
        char[] v2_2 = new char[2];
        v2_2 = {-244, 32};
        return kotlin.text.StringsKt.trim(vtmp1, v2_2);
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private final void onNext()
    {
        java.util.concurrent.ExecutorService v0_0 = this.currentStep;
        if (v0_0 >= (this.totalStep - 1)) {
            java.util.concurrent.ExecutorService v0_5 = ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) this.viewModel());
            if (v0_5 != null) {
                int v2_1;
                String v5_2 = this.refreshPreview();
                v5_2.getClass();
                com.yunke.aioutbound.view.prompt.PromptWizardViewModel$polish$1 v1_1 = v0_5.getShowLoading();
                int v2_0 = v0_5.getContext();
                if (v2_0 == 0) {
                    v2_1 = 0;
                } else {
                    v2_1 = v2_0.getString(com.yunke.lib_common.R$string.ai_polishing);
                }
                v1_1.postValue(v2_1);
                com.yunke.aioutbound.view.prompt.PromptWizardViewModel$polish$1 v1_4 = new com.yunke.aioutbound.view.prompt.PromptWizardViewModel$polish$1(v0_5);
                if (!kotlin.text.StringsKt.isBlank(v5_2)) {
                    m.c.submit(new j(0, v5_2, v1_4));
                } else {
                    m.b(v1_4, 0, 0, 0, "empty_prompt");
                    return;
                }
            }
            return;
        } else {
            this.currentStep = (v0_0 + 1);
            this.updateStepUi();
            return;
        }
    }

    private final void onSave()
    {
        String v0_4;
        String v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_2 == null) {
            v0_4 = 0;
        } else {
            String v0_3 = v0_2.etContent;
            if (v0_3 == null) {
            } else {
                v0_4 = v0_3.getText();
            }
        }
        String v0_1 = String.valueOf(v0_4);
        com.yunke.module_base.view.dialog.MessageDialog v1_1 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v1_1 != null) {
            com.yunke.module_base.view.dialog.MessageDialog v1_2 = v1_1.etContent;
            if (v1_2 != null) {
                v1_2.setVisibility(8);
            }
        }
        new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow().setContent(this.getString(com.yunke.lib_common.R$string.save_or_test)).setConfirm(this.getString(com.yunke.lib_common.R$string.save)).setCancel(this.getString(com.yunke.lib_common.R$string.test_dialogue)).setOnClickListener(new mg3(this, v0_1));
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void polishSuccess(String p9)
    {
        android.content.Context v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_2 != null) {
            android.content.Context v0_7 = v0_2.etContent;
            if (v0_7 != null) {
                v0_7.setVisibility(0);
            }
        }
        int v2_1 = this.getToolBarView();
        if (v2_1 != 0) {
            String v3 = this.getString(com.yunke.lib_common.R$string.save);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_1, v3, 0, 0, 6, 0);
        }
        android.content.Context v0_4 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_4 != null) {
            android.content.Context v0_5 = v0_4.etContent;
            if (v0_5 != null) {
                v0_5.setText(kotlin.text.StringsKt.trimIndent(p9).toString());
            }
        }
        int v8_3;
        String v9_4 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v0_6 = this.getContext();
        int v8_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v8_2 == 0) {
            v8_3 = 0;
        } else {
            v8_3 = v8_2.tvPreview;
        }
        v9_4.startAnimation(v0_6, v8_3, com.yunke.module_base.R$anim.view_in_from_down, 0);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, Long p1)
    {
        return com.yunke.aioutbound.view.prompt.PromptWizardActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final String refreshPreview()
    {
        String v0 = this.buildPromptFromInputs();
        String v1_3 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v1_3 != null) {
            String v1_4 = v1_3.tvPreview;
            if (v1_4 != null) {
                v1_4.setText(v0);
            }
        }
        String v1_1 = ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) this.viewModel());
        if (v1_1 != null) {
            String v9_1 = this.maxToken;
            v0.getClass();
            StringBuilder v2_0 = com.yunke.aioutbound.view.prompt.PromptWizardViewModel.b(v0);
            v1_1.b.postValue(Integer.valueOf(v2_0));
            int v3_1 = (v9_1 + -200);
            String v6 = 0;
            if ((v2_0 < v3_1) || (v1_1.e)) {
                if ((v2_0 < v3_1) && (v1_1.e)) {
                    v1_1.e = 0;
                }
            } else {
                int v7_2;
                int v3_3 = v1_1.getToastLd();
                int v7_1 = v1_1.getContext();
                if (v7_1 == 0) {
                    v7_2 = 0;
                } else {
                    v7_2 = v7_1.getString(com.yunke.lib_common.R$string.prompt_near_model_limit);
                }
                v3_3.postValue(v7_2);
                v1_1.e = 1;
            }
            if ((v2_0 <= v9_1) || (v1_1.f)) {
                if ((v2_0 <= v9_1) && (v1_1.f)) {
                    v1_1.f = 0;
                }
            } else {
                String v9_3 = v1_1.getToastLd();
                StringBuilder v2_1 = v1_1.getContext();
                if (v2_1 != null) {
                    v6 = v2_1.getString(com.yunke.lib_common.R$string.prompt_over_model_limit);
                }
                v9_3.postValue(v6);
                v1_1.f = 1;
            }
            String v9_4 = v1_1.getTAG();
            v9_4.getClass();
            String v1_5 = v0.length();
            StringBuilder v2_3 = new StringBuilder("prompt.len=");
            v2_3.append(v1_5);
            com.yunke.lib_common.util.LogUtil.i(v9_4, v2_3.toString());
        }
        return v0;
    }

    private final void setCountText(int p7)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvCount;
        }
        String v2_1 = this.maxToken;
        String v3_2 = new StringBuilder();
        v3_2.append(p7);
        v3_2.append("/");
        v3_2.append(v2_1);
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v1_2, v3_2.toString(), String.valueOf(p7), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptWizardActivity p1)
    {
        int v0_0 = p1.currentStep;
        if (v0_0 > 0) {
            p1.currentStep = (v0_0 - 1);
            p1.updateStepUi();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0)
    {
        p0.onNext();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.onBackPressed();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, Integer p1)
    {
        p1.getClass();
        p0.setCountText(p1.intValue());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, String p1)
    {
        p1.getClass();
        p0.polishSuccess(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.prompt.PromptWizardActivity p4, Long p5)
    {
        p5.getClass();
        p4.dbId = p5.longValue();
        android.content.Context v5_1 = p4.getContext();
        android.os.Bundle v0_2 = new android.os.Bundle();
        v0_2.putLong("id", p4.dbId);
        v0_2.putInt("type", p4.callType);
        ee.z(v5_1, "/App/PromptChatActivity", v0_2, v5_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.prompt.PromptWizardActivity p0, boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private final void updateStepUi()
    {
        android.widget.LinearLayout v0_4 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.LinearLayout v0_8 = v0_4.tvStepName;
            if (v0_8 != null) {
                v0_8.setText(String.valueOf(this.stepList.get(this.currentStep)));
            }
        }
        android.widget.LinearLayout v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.LinearLayout v0_3 = v0_2.tvStep;
            if (v0_3 != null) {
                int v2_1 = (this.currentStep + 1);
                int v3_0 = this.totalStep;
                int v4_1 = new StringBuilder();
                v4_1.append(v2_1);
                v4_1.append("/");
                v4_1.append(v3_0);
                v0_3.setText(v4_1.toString());
            }
        }
        android.widget.LinearLayout v0_6 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_6 != null) {
            android.widget.LinearLayout v0_7 = v0_6.tvNext;
            if (v0_7 != null) {
                int v2_6;
                if (this.currentStep != (this.totalStep - 1)) {
                    v2_6 = this.getString(com.yunke.lib_common.R$string.setup_next);
                } else {
                    v2_6 = this.getString(com.yunke.lib_common.R$string.special_permission_guide_finish);
                }
                v0_7.setText(v2_6);
            }
        }
        android.widget.LinearLayout v0_10 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_10 != null) {
            int v3_4;
            int v4_2 = 8;
            if (this.currentStep != 0) {
                v3_4 = 8;
            } else {
                v3_4 = 0;
            }
            int v1_3;
            v0_10.step0.setVisibility(v3_4);
            if (this.currentStep != 1) {
                v1_3 = 8;
            } else {
                v1_3 = 0;
            }
            int v2_12;
            v0_10.step1.setVisibility(v1_3);
            if (this.currentStep != 2) {
                v2_12 = 8;
            } else {
                v2_12 = 0;
            }
            int v2_14;
            v0_10.step2.setVisibility(v2_12);
            if (this.currentStep != 3) {
                v2_14 = 8;
            } else {
                v2_14 = 0;
            }
            int v2_16;
            v0_10.step3.setVisibility(v2_14);
            if (this.currentStep != 4) {
                v2_16 = 8;
            } else {
                v2_16 = 0;
            }
            int v2_18;
            v0_10.step4.setVisibility(v2_16);
            if (this.currentStep != 5) {
                v2_18 = 8;
            } else {
                v2_18 = 0;
            }
            v0_10.step5.setVisibility(v2_18);
            if (this.currentStep == 6) {
                v4_2 = 0;
            }
            v0_10.step6.setVisibility(v4_2);
        }
        return;
    }

    public void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            String v1_4 = this.getString(com.yunke.lib_common.R$string.prompt);
            v1_4.getClass();
            v0_0.setTitleText(v1_4);
        }
        int v0_6 = this.getToolBarView();
        if (v0_6 != 0) {
            v0_6.setMenuLayoutVisibility(8);
        }
        int v0_5;
        this.updateStepUi();
        if (!tm2.c0(this.callType)) {
            if (!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOuFamily(tm2.F(this.callType))) {
                v0_5 = 1000000;
            } else {
                v0_5 = 50000;
            }
        } else {
            v0_5 = 12000;
        }
        this.maxToken = v0_5;
        this.refreshPreview();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onBackPressed()
    {
        android.widget.EditText v0_4 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.EditText v0_5 = v0_4.etContent;
            if ((v0_5 != null) && (v0_5.getVisibility() == 0)) {
                android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
                if (v0_2 != null) {
                    android.widget.EditText v0_3 = v0_2.etContent;
                    if (v0_3 != null) {
                        v0_3.setVisibility(8);
                    }
                }
                com.yunke.module_base.view.activity.view.AppToolBarView v2 = this.getToolBarView();
                if (v2 != null) {
                    com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2, "", 0, 0, 6, 0);
                }
                return;
            }
        }
        this.finish();
        this.exitFromRight();
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public void setListener()
    {
        a9 v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 17));
        }
        android.widget.EditText v1_1;
        a9 v0_3 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        android.widget.EditText v1_0 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        android.widget.TextView v2_0 = 0;
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.tvPrev;
        }
        v0_3.setOnTouchListener(v1_1, new kg3(this, 0));
        android.widget.EditText v1_3 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v1_3 != null) {
            v2_0 = v1_3.tvNext;
        }
        v0_3.setOnTouchListener(v2_0, new kg3(this, 1));
        a9 v0_2 = new a9(this, 15);
        android.widget.EditText v5_2 = ((com.yunke.aioutbound.databinding.ActivityPromptWizardBinding) this.viewBinding());
        if (v5_2 != null) {
            v5_2.etRole.addTextChangedListener(v0_2);
            v5_2.etBizIntro.addTextChangedListener(v0_2);
            v5_2.etAudience.addTextChangedListener(v0_2);
            v5_2.etGoal.addTextChangedListener(v0_2);
            v5_2.etBrand.addTextChangedListener(v0_2);
            v5_2.etTone.addTextChangedListener(v0_2);
            v5_2.etPoliteness.addTextChangedListener(v0_2);
            v5_2.etForbidden.addTextChangedListener(v0_2);
            v5_2.etCompliance.addTextChangedListener(v0_2);
            v5_2.etDiscoveryQuestions.addTextChangedListener(v0_2);
            v5_2.etIntentRules.addTextChangedListener(v0_2);
            v5_2.etObjection.addTextChangedListener(v0_2);
            v5_2.etCta.addTextChangedListener(v0_2);
            v5_2.etFields.addTextChangedListener(v0_2);
            v5_2.etEndingVar.addTextChangedListener(v0_2);
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_6.a;
            if (v0_13 != null) {
                v0_13.observe(this, new l32(21, new lg3(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(21, new lg3(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(21, new lg3(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.prompt.PromptWizardViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(21, new lg3(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_save_prompt").observe(this, new l32(21, new lg3(this, 4)));
        return;
    }
}
