package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptChattingResultWindowActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$Companion h;
    public static final int i;
    private static String j;
    private static com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity k;
    private com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding a;
    private final java.util.List b;
    private com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptLabelAdapter c;
    private com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter d;
    private final kotlin.Lazy e;
    private String f;
    private com.chad.library.adapter.base.listener.OnItemClickListener g;

    static GptChattingResultWindowActivity()
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.h = new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$Companion(0);
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.i = 8;
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.j = "";
        return;
    }

    public GptChattingResultWindowActivity()
    {
        this.b = kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.common.net.entity.gpt.GptQuestionEntity[] {new com.yunke.common.net.entity.gpt.GptQuestionEntity("帮我生成跟进建议", 1), new com.yunke.common.net.entity.gpt.GptQuestionEntity("帮我生成3条沟通话术", 1)}));
        this.e = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel), new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$special$$inlined$viewModels$default$3(0, this));
        this.f = "";
        this.g = new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$onItemChildClickListener$1(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.Z(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.X(p0, p1, p2, p3);
        return;
    }

    public static final synthetic String L()
    {
        return com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.j;
    }

    public static final synthetic String M(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity N()
    {
        return com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.k;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptLabelAdapter O(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter P(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.List Q(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel R(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0)
    {
        return p0.V();
    }

    public static final synthetic void S(String p0)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.j = p0;
        return;
    }

    private final com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel V()
    {
        return ((com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel) this.e.getValue());
    }

    private final void W()
    {
        this.c = new com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptLabelAdapter();
        com.yunke.helper.ui.wxWindows.chatGpt.k v0_5 = this.a;
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptLabelAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvQuestion.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 0, 0));
        com.yunke.helper.ui.wxWindows.chatGpt.k v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.helper.ui.wxWindows.chatGpt.k v0_3 = v0_2.rvQuestion;
        java.util.List v1_0 = this.c;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.yunke.helper.ui.wxWindows.chatGpt.k v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
            v0_4 = 0;
        }
        v0_4.setNewInstance(this.b);
        com.yunke.helper.ui.wxWindows.chatGpt.k v0_6 = this.c;
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
        }
        v2.setOnItemClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.k(this));
        return;
    }

    private static final void X(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p19, com.chad.library.adapter.base.BaseQuickAdapter p20, android.view.View p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "view");
        com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v1_1 = p19.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        if (v1_1.tvInhibit.getVisibility() != 0) {
            com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v1_4 = p19.c;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
                v1_4 = 0;
            }
            int v4_6;
            String v7 = ((com.yunke.common.net.entity.gpt.GptQuestionEntity) v1_4.getData().get(p22)).e();
            com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v1_11 = new com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody();
            v1_11.setDialogueId(p19.f);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7, "帮我生成跟进建议")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v7, "帮我生成3条沟通话术")) {
                    v4_6 = "19";
                } else {
                    v4_6 = "17";
                }
            } else {
                v4_6 = "16";
            }
            v1_11.setAnalysisType(v4_6);
            int v4_7 = p19.d;
            if (v4_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                v4_7 = 0;
            }
            v4_7.addData(new com.yunke.common.net.entity.gpt.GptChattingResultEntity(0, 20, v7, 0, 0, 0, 0, 0, 0, 0, 1017, 0));
            int v3_1 = p19.a;
            if (v3_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel v2_3 = v3_1.rv;
            int v3_2 = p19.d;
            if (v3_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                v3_2 = 0;
            }
            v2_3.smoothScrollToPosition((v3_2.getData().size() - 1));
            p19.V().a(v1_11);
            com.blankj.utilcode.util.KeyboardUtils.j(p19);
            p19.T(1);
            return;
        } else {
            return;
        }
    }

    private static final void Z(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.common.util.a.b(p0, "正在分析中，请稍后提问…");
        return;
    }

    public final void T(boolean p8)
    {
        int v0_0 = this.a;
        String v2 = 0;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v4_0;
        if (p8 == null) {
            v4_0 = 0;
        } else {
            v4_0 = 4;
        }
        v0_0.edit.setVisibility(v4_0);
        int v0_1 = this.a;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v4_1;
        if (p8 == null) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v0_1.tvInhibit.setVisibility(v4_1);
        int v0_3 = this.c;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
            v0_3 = 0;
        }
        int v0_5 = v0_3.getData().iterator();
        while (v0_5.hasNext()) {
            ((com.yunke.common.net.entity.gpt.GptQuestionEntity) v0_5.next()).h((p8 ^ 1));
        }
        int v0_6 = this.c;
        if (v0_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
            v0_6 = 0;
        }
        v0_6.notifyDataSetChanged();
        if (p8 == null) {
            androidx.recyclerview.widget.LinearLayoutManager v8_1 = this.a;
            if (v8_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_1 = 0;
            }
            androidx.recyclerview.widget.LinearLayoutManager v8_3 = v8_1.rv.getLayoutManager();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_3, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            androidx.recyclerview.widget.LinearLayoutManager v8_4 = ((androidx.recyclerview.widget.LinearLayoutManager) v8_3);
            int v0_8 = this.d;
            if (v0_8 != 0) {
                v2 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
            }
            v8_4.scrollToPositionWithOffset((v2.getData().size() - 1), 0);
        }
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener U()
    {
        return this.g;
    }

    public final void Y()
    {
        this.d = new com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter();
        com.chad.library.adapter.base.listener.OnItemClickListener v0_5 = this.a;
        com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWindowChattingAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        com.chad.library.adapter.base.listener.OnItemClickListener v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_3 = v0_2.rv;
        int v1_0 = this.d;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemClickListener v0_4 = this.d;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
        }
        v2.setOnItemClickListener(this.g);
        return;
    }

    public final void a0(int p6, String p7)
    {
        String v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "content");
        if (p6 != 1) {
            v2_2 = "send";
        } else {
            v2_2 = "copy";
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---点击了");
        v3_1.append(v2_2);
        v3_1.append("----");
        v3_1.append(p7);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        if (p6 == 1) {
            com.yunke.common.util.a.b(this, "已复制到粘贴板");
            com.blankj.utilcode.util.v.b(p7);
        }
        return;
    }

    public final void initLiveData()
    {
        com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel.c(this.V(), this.f, 1, 0, 4, 0);
        this.V().d().observe(this, new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$initLiveData$1(this)));
        this.V().e().observe(this, new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$initLiveData$2(this)));
        this.V().f().observe(this, new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$initLiveData$3(this)));
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.TextView v0_2;
        v0_0.titleBar.D(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity$initView$1(this));
        android.widget.TextView v0_1 = this.getIntent();
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.getStringExtra("id");
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        this.f = v0_2;
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.h.d(v0_2);
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.k = this;
        this.W();
        this.Y();
        this.initLiveData();
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivHistory.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvSend.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvInhibit.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.l(this));
        return;
    }

    public void onClick(android.view.View p20)
    {
        android.content.Intent v2_13;
        String v1_0 = 0;
        if (p20 == null) {
            v2_13 = 0;
        } else {
            v2_13 = Integer.valueOf(p20.getId());
        }
        String v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        String v3_9 = v3_3.tvSend.getId();
        if ((v2_13 == null) || (v2_13.intValue() != v3_9)) {
            String v3_0 = this.a;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_0 = 0;
            }
            String v3_2 = v3_0.ivHistory.getId();
            if ((v2_13 != null) && (v2_13.intValue() == v3_2)) {
                android.content.Intent v2_1 = this.d;
                if (v2_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v2_1 = 0;
                }
                if (v2_1.getData().size() != 0) {
                    android.content.Intent v2_4 = this.a;
                    if (v2_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_4 = 0;
                    }
                    if (v2_4.tvInhibit.getVisibility() != 0) {
                        android.content.Intent v2_8 = new android.content.Intent(this, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity);
                        String v3_5 = this.d;
                        if (v3_5 != null) {
                            v1_0 = v3_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                        }
                        v2_8.putExtra("wxid", ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) v1_0.getData().get(0)).getThirdFriendId());
                        this.startActivity(v2_8);
                    } else {
                        com.yunke.common.util.a.b(this, "正在分析中，请稍后提问…");
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "暂无数据");
                    return;
                }
            }
            return;
        } else {
            android.content.Intent v2_9 = this.a;
            if (v2_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_9 = 0;
            }
            if (v2_9.edit.getText().toString().length() != 0) {
                android.content.Intent v2_15 = this.a;
                if (v2_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_15 = 0;
                }
                String v9 = v2_15.edit.getText().toString();
                android.content.Intent v2_19 = new com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody();
                v2_19.setDialogueId(this.f);
                v2_19.setAnalysisType("20");
                v2_19.setContent(v9);
                String v3_12 = this.d;
                if (v3_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v3_12 = 0;
                }
                v3_12.addData(new com.yunke.common.net.entity.gpt.GptChattingResultEntity(0, 20, v9, 0, 0, 0, 0, 0, 0, 0, 1017, 0));
                String v3_13 = this.a;
                if (v3_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_13 = 0;
                }
                String v3_14 = v3_13.rv;
                int v6_3 = this.d;
                if (v6_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                    v6_3 = 0;
                }
                v3_14.smoothScrollToPosition((v6_3.getData().size() - 1));
                String v3_15 = this.a;
                if (v3_15 != null) {
                    v1_0 = v3_15;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v1_0.edit.setText("");
                this.V().a(v2_19);
                com.blankj.utilcode.util.KeyboardUtils.j(this);
                this.T(1);
                return;
            } else {
                return;
            }
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityGptChattingResultWindowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ingResultWindowActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }
}
