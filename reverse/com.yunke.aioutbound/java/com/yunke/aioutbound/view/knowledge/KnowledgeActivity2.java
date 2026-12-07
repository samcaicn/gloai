package com.yunke.aioutbound.view.knowledge;
public final class KnowledgeActivity2 extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final k32 Companion = None;
    public static final String RESULT_KEY_TXT_PATH = "knowledge_txt_path";
    private final int maxNum;

    static KnowledgeActivity2()
    {
        com.yunke.aioutbound.view.knowledge.KnowledgeActivity2.Companion = new k32();
        return;
    }

    public KnowledgeActivity2()
    {
        this.maxNum = 10000;
        return;
    }

    public static final synthetic void access$setCountText(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0, int p1)
    {
        p0.setCountText(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityKnowledge2Binding access$viewBinding(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.knowledge.KnowledgeViewModel2 access$viewModel(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0)
    {
        return ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel2) p0.viewModel());
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity2.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0, String p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity2.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0, String p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity2.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.knowledge.KnowledgeActivity2.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void setCountText(int p7)
    {
        android.text.Editable v1_0 = 0;
        if (p7 <= this.maxNum) {
            int v2_3 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) this.viewBinding());
            if (v2_3 != 0) {
                v1_0 = v2_3.tvCount;
            }
            int v2_4 = this.maxNum;
            String v3_1 = new StringBuilder();
            v3_1.append(p7);
            v3_1.append("/");
            v3_1.append(v2_4);
            com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v1_0, v3_1.toString(), String.valueOf(p7), fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194), fn0.a(this.getContext(), com.yunke.lib_common.R$color.app_theme_color));
            return;
        } else {
            android.widget.EditText v7_4 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) this.viewBinding());
            if (v7_4 != null) {
                android.widget.EditText v7_5 = v7_4.etContent;
                if (v7_5 != null) {
                    String v0_3 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) this.viewBinding());
                    if (v0_3 != null) {
                        String v0_4 = v0_3.etContent;
                        if (v0_4 != null) {
                            v1_0 = v0_4.getText();
                        }
                    }
                    v7_5.setText(String.valueOf(v1_0).substring(0, this.maxNum));
                }
            }
            android.widget.EditText v7_7 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel2) this.viewModel());
            if (v7_7 != null) {
                android.widget.EditText v7_8 = v7_7.getToastLd();
                if (v7_8 != null) {
                    v7_8.postValue(this.getString(com.yunke.lib_common.R$string.input_text_max_10000));
                }
            }
            android.widget.EditText v7_10 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) this.viewBinding());
            if (v7_10 != null) {
                android.widget.EditText v7_11 = v7_10.etContent;
                if (v7_11 != null) {
                    v7_11.setSelection(this.maxNum);
                }
            }
            return;
        }
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p1)
    {
        kotlin.Unit v1_2 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) p1.viewBinding());
        if (v1_2 != null) {
            kotlin.Unit v1_3 = v1_2.etContent;
            if (v1_3 != null) {
                v1_3.setText("");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p0, Boolean p1)
    {
        if (p1.booleanValue()) {
            p0.onBackPressed();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.knowledge.KnowledgeActivity2 p2, String p3)
    {
        p2.setResult(-1, new android.content.Intent().putExtra("knowledge_txt_path", p3));
        p2.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        com.yunke.module_base.view.activity.view.AppToolBarView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            int v1_2 = this.getContext().getString(com.yunke.lib_common.R$string.save);
            v1_2.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v0_0, v1_2, 0, 0, 6, 0);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            String v6_1 = this.getString(com.yunke.lib_common.R$string.associated_knowledge_base);
            v6_1.getClass();
            v0_1.setTitleText(v6_1);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        android.widget.EditText v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 13));
        }
        a9 v2_1;
        a9 v2_0 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) this.viewBinding());
        if (v2_0 == null) {
            v2_1 = 0;
        } else {
            v2_1 = v2_0.tvClear;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v2_1, new f(this, 29));
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.ActivityKnowledge2Binding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.addTextChangedListener(new a9(this, 13));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel2) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_7.a;
            if (v0_8 != null) {
                v0_8.observe(this, new l32(0, new j32(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel2) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(0, new j32(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.knowledge.KnowledgeViewModel2) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_6 = v0_5.c;
            if (v0_6 != null) {
                v0_6.observe(this, new l32(0, new j32(this, 2)));
            }
        }
        return;
    }
}
