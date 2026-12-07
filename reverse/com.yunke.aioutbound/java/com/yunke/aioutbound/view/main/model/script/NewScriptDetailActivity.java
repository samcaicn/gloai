package com.yunke.aioutbound.view.main.model.script;
public final class NewScriptDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public boolean hideCopy;
    public long id;
    private com.yunke.module_api.bean.ScriptListApiBean scriptBean;

    public NewScriptDetailActivity()
    {
        return;
    }

    public static final synthetic com.yunke.module_api.bean.ScriptListApiBean access$getScriptBean$p(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0)
    {
        return p0.scriptBean;
    }

    public static final synthetic void access$onCopyAndModify(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0, com.yunke.module_api.bean.ScriptListApiBean p1)
    {
        p0.onCopyAndModify(p1);
        return;
    }

    private final void bindKnowledgeStatus(android.widget.TextView p1, boolean p2)
    {
        if (p2 == 0) {
            p1.setText(this.getString(com.yunke.lib_common.R$string.not_enabled));
            p1.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_909DB1));
            return;
        } else {
            p1.setText(this.getString(com.yunke.lib_common.R$string.enabled));
            p1.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        }
    }

    private final void bindScript(com.yunke.module_api.bean.ScriptListApiBean p6)
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityNewScriptDetailBinding) this.viewBinding());
        if (v0_2 != null) {
            String v3_2;
            this.scriptBean = p6;
            android.widget.TextView v1_3 = v0_2.tvName;
            int v2_1 = "";
            if (p6 == 0) {
                v3_2 = "";
            } else {
                v3_2 = p6.getName();
                if (v3_2 == null) {
                }
            }
            String v3_5;
            v1_3.setText(v3_2);
            android.widget.TextView v1_0 = v0_2.tvCallType;
            if (p6 == 0) {
                v3_5 = com.yunke.lib_common.R$string.in_script;
            } else {
                String v3_3 = p6.getScriptType();
                int v4_2 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
                if ((v3_3 == null) || (v3_3.intValue() != v4_2)) {
                } else {
                    v3_5 = com.yunke.lib_common.R$string.out_script;
                }
            }
            String v3_8;
            v1_0.setText(this.getString(v3_5));
            android.widget.TextView v1_1 = v0_2.tvGeneralGreeting;
            if ((p6 == 0) || (p6.getGreetingType() != 2)) {
                if (p6 == 0) {
                    v3_8 = "";
                } else {
                    v3_8 = p6.getGeneralGreeting();
                    if (v3_8 == null) {
                    }
                }
            } else {
                v3_8 = p6.getGreetingAudioName();
                if (v3_8 == null) {
                }
            }
            v1_1.setText(v3_8);
            if (p6 == 0) {
                v0_2.tvPersonalGreeting.setText(this.getString(com.yunke.lib_common.R$string.personal_greeting_empty_tip));
                v0_2.tvPersonalGreeting.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_9EAABA));
            } else {
                android.widget.TextView v1_2 = p6.getPersonalizedGreetingSwitch();
                String v3_10 = com.yunke.module_api.bean.SwitchApiEnum.OPEN.getType();
                if ((v1_2 == null) || (v1_2.intValue() != v3_10)) {
                } else {
                    v0_2.tvPersonalGreeting.setText(p6.getPersonalizedGreeting());
                    v0_2.tvPersonalGreeting.setTextColor(fn0.a(this.getContext(), un3.color_33));
                }
            }
            String v3_18;
            android.widget.TextView v1_9 = v0_2.tvTitle;
            if (p6 == 0) {
                v3_18 = "";
            } else {
                v3_18 = p6.getName();
                if (v3_18 == null) {
                }
            }
            v1_9.setText(v3_18);
            android.widget.TextView v1_10 = v0_2.tvPrompt;
            if (p6 != 0) {
                String v3_19 = p6.getPrompt();
                if (v3_19 != null) {
                    v2_1 = v3_19;
                }
            }
            String v3_0;
            v1_10.setText(this.formatPromptWithBullets(v2_1));
            android.widget.TextView v1_11 = v0_2.tvPersonalKbStatus;
            v1_11.getClass();
            int v2_0 = 0;
            if (p6 == 0) {
                v3_0 = 0;
            } else {
                String v3_20 = p6.getEnablePersonalKb();
                if (v3_20 == null) {
                } else {
                    v3_0 = v3_20.intValue();
                }
            }
            String v3_1;
            if (v3_0 != 1) {
                v3_1 = 0;
            } else {
                v3_1 = 1;
            }
            int v6_2;
            this.bindKnowledgeStatus(v1_11, v3_1);
            android.widget.TextView v0_1 = v0_2.tvCompanyKbStatus;
            v0_1.getClass();
            if (p6 == 0) {
                v6_2 = 0;
            } else {
                int v6_1 = p6.getEnableCompanyKb();
                if (v6_1 == 0) {
                } else {
                    v6_2 = v6_1.intValue();
                }
            }
            if (v6_2 == 1) {
                v2_0 = 1;
            }
            this.bindKnowledgeStatus(v0_1, v2_0);
            return;
        } else {
            return;
        }
    }

    private final CharSequence formatPromptWithBullets(String p12)
    {
        if (p12.length() != 0) {
            int v1_2 = fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color);
            int v2_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1088421888);
            Exception v11_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
            int v6_0 = 0;
            java.util.Iterator v3_4 = kotlin.text.StringsKt.S(kotlin.text.StringsKt.P(p12, "\r\n", "\n"), new String[] {"\n\n"}), 0, 6);
            android.text.SpannableStringBuilder v4_3 = new android.text.SpannableStringBuilder();
            java.util.Iterator v3_6 = ((Iterable) v3_4).iterator();
            while (v3_6.hasNext()) {
                String v5_2 = v3_6.next();
                int v7 = (v6_0 + 1);
                if (v6_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                String v5_3 = ((String) v5_2);
                if (v6_0 > 0) {
                    v4_3.append("\n\n");
                }
                if (v5_3.length() != 0) {
                    int v6_2 = v4_3.length();
                    v4_3.append(" ");
                    v4_3.setSpan(new at2(v2_1, v11_2, v1_2), v6_2, (v6_2 + 1), 33);
                    v4_3.append(v5_3);
                } else {
                }
                v6_0 = v7;
            }
            return v4_3;
        } else {
            return "";
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0, com.yunke.module_api.bean.ScriptListApiBean p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity.setListener$lambda$0(p0);
    }

    private final void onCopyAndModify(com.yunke.module_api.bean.ScriptListApiBean p3)
    {
        android.content.Context v2_1 = this.getContext();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putSerializable("script_bean", p3);
        ee.z(v2_1, "/App/NewAiScriptActivity", v0_1, v2_1);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p1)
    {
        com.yunke.module_api.bean.ScriptListApiBean v0 = p1.scriptBean;
        if (v0 != null) {
            p1.onCopyAndModify(v0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0, com.yunke.module_api.bean.ScriptListApiBean p1)
    {
        p0.bindScript(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.model.script.NewScriptDetailActivity p0, boolean p1)
    {
        p0.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        com.yunke.module_base.vm.BaseViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            int v1_8 = this.getString(com.yunke.lib_common.R$string.script_detail);
            v1_8.getClass();
            v0_0.setTitleText(v1_8);
        }
        com.yunke.module_base.vm.BaseViewModel v0_1 = ((com.yunke.aioutbound.databinding.ActivityNewScriptDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            com.yunke.module_base.vm.BaseViewModel v0_2 = v0_1.editLayout;
            if (v0_2 != null) {
                int v1_2;
                if (this.hideCopy) {
                    int v1_1 = this.getToolBarView();
                    if (v1_1 != 0) {
                        v1_1.setMenuLayoutVisibility(8);
                    }
                    v1_2 = 8;
                } else {
                    int v2_1 = this.getToolBarView();
                    if (v2_1 != 0) {
                        String v3_0 = this.getString(com.yunke.lib_common.R$string.copy_and_update);
                        v3_0.getClass();
                        com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_1, v3_0, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
                    }
                    v1_2 = 0;
                }
                v0_2.setVisibility(v1_2);
            }
        }
        int v1_7 = ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailViewModel) this.viewModel());
        if (v1_7 != 0) {
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_7, new bt2(this.id, 0), new bv0(v1_7, 26), 0, 1, 0, 1, 0, 84, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setListener()
    {
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 15));
        }
        int v1_1;
        int v1_0 = ((com.yunke.aioutbound.databinding.ActivityNewScriptDetailBinding) this.viewBinding());
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.editLayout;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_1, new ef2(this, 5));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_3 = ((com.yunke.aioutbound.view.main.model.script.NewScriptDetailViewModel) this.viewModel());
        if (v0_3 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_4 = v0_3.a;
            if (v0_4 != null) {
                v0_4.observe(this, new l32(12, new zs2(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_script_list").observe(this, new l32(12, new zs2(this, 1)));
        return;
    }
}
