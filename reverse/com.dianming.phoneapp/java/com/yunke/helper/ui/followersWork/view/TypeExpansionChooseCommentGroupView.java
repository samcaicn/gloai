package com.yunke.helper.ui.followersWork.view;
public final class TypeExpansionChooseCommentGroupView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final int g = 8;
    private final java.util.List a;
    private com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding b;
    private int c;
    private boolean d;
    private final java.util.Map e;
    private boolean f;

    static TypeExpansionChooseCommentGroupView()
    {
        return;
    }

    public TypeExpansionChooseCommentGroupView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.a = kotlin.collections.CollectionsKt.listOf(new String[] {"固定话术", "AI生成", "AI生成相似话术"}));
        super.c = -1;
        super.e = new java.util.LinkedHashMap();
        super.initView();
        super.f = 1;
        return;
    }

    public synthetic TypeExpansionChooseCommentGroupView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView.h(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView.i(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView.g(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView.f(p0, p1);
        return;
    }

    private static final void f(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl01.getId());
        return;
    }

    private static final void g(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl02.getId());
        return;
    }

    private static final void h(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        int v1_1 = p0.b;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        p0.l(v1_1.cl03.getId());
        return;
    }

    private static final void i(com.yunke.helper.ui.followersWork.view.TypeExpansionChooseCommentGroupView p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        Integer v3_4 = p2.b;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.etCommentContent.setText("");
        if (p2.d) {
            Integer v3_2 = p2.c;
            if (v3_2 != -1) {
                p2.e.put(Integer.valueOf(v3_2), "");
            }
        }
        return;
    }

    private final void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.b = v0_1;
        com.yunke.helper.ui.followersWork.view.g v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvTitle.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.cl01.setOnClickListener(new com.yunke.helper.ui.followersWork.view.d(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.cl02.setOnClickListener(new com.yunke.helper.ui.followersWork.view.e(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.b;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.cl03.setOnClickListener(new com.yunke.helper.ui.followersWork.view.f(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = this.b;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        this.l(v0_10.cl01.getId());
        androidx.constraintlayout.widget.ConstraintLayout v0_13 = this.b;
        if (v0_13 != null) {
            v1_0 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clCommentClear.setOnClickListener(new com.yunke.helper.ui.followersWork.view.g(this));
        return;
    }

    private final int l(int p13)
    {
        android.widget.EditText v0_0 = this.c;
        java.util.Map v1_0 = this.b;
        com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding v2 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        java.util.Map v1_3 = v1_0.cl01;
        java.util.List v4_0 = this.b;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        java.util.List v4_1 = v4_0.cl02;
        java.util.List v5_0 = this.b;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        java.util.Map v1_2 = kotlin.collections.CollectionsKt.listOf(new androidx.constraintlayout.widget.ConstraintLayout[] {v1_3, v4_1, v5_0.cl03}));
        java.util.List v4_2 = this.b;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        java.util.List v4_3 = v4_2.tv01;
        java.util.List v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        java.util.List v5_3 = v5_2.tv02;
        int v6_0 = this.b;
        if (v6_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        java.util.List v4_5 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v4_3, v5_3, v6_0.tv03}));
        java.util.List v5_4 = this.b;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        java.util.List v5_5 = v5_4.iv01;
        int v6_2 = this.b;
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        int v6_3 = v6_2.iv02;
        int v7_0 = this.b;
        if (v7_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_0 = 0;
        }
        java.util.List v5_7 = kotlin.collections.CollectionsKt.listOf(new android.widget.ImageView[] {v5_5, v6_3, v7_0.iv03}));
        int v6_4 = v1_2.size();
        int v7_2 = 0;
        int v8 = 0;
        while(true) {
            int v9 = 8;
            int v10 = 1;
            if (v8 >= v6_4) {
                break;
            }
            if (((androidx.constraintlayout.widget.ConstraintLayout) v1_2.get(v8)).getId() != p13) {
                v10 = 0;
            } else {
                this.c = v8;
            }
            ((androidx.constraintlayout.widget.ConstraintLayout) v1_2.get(v8)).setSelected(v10);
            ((android.widget.TextView) v4_5.get(v8)).setSelected(v10);
            android.widget.ImageView v11_7 = v5_7.get(v8);
            if (v10 != 0) {
                v9 = 0;
            }
            ((android.widget.ImageView) v11_7).setVisibility(v9);
            v8++;
        }
        String v13_4 = this.b;
        if (v13_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v13_4 = 0;
        }
        if (this.c == 1) {
            v7_2 = 8;
        }
        v13_4.clEditBase.setVisibility(v7_2);
        if (this.d) {
            if ((v0_0 == -1) || (v0_0 == this.c)) {
                if (v0_0 == -1) {
                    this.n();
                }
            } else {
                String v13_8 = this.b;
                if (v13_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v13_8 = 0;
                }
                this.e.put(Integer.valueOf(v0_0), v13_8.etCommentContent.getText().toString());
                this.n();
                String v13_2 = ((String) this.e.get(Integer.valueOf(this.c)));
                if (v13_2 == null) {
                    v13_2 = "";
                }
                android.widget.EditText v0_2 = this.b;
                if (v0_2 != null) {
                    v2 = v0_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.etCommentContent.setText(v13_2);
            }
        }
        return this.c;
    }

    private final void n()
    {
        android.widget.EditText v1_2;
        String v0_0 = this.c;
        if (v0_0 != null) {
            v1_2 = 50;
        } else {
            v1_2 = 500;
        }
        String v0_1;
        if (v0_0 != null) {
            v0_1 = "上限输入50字";
        } else {
            v0_1 = "支持多条话术，换行分隔，上限输入500字";
        }
        android.widget.EditText v2_0 = this.b;
        com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding v3 = 0;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        v2_0.etCommentContent.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(v1_2)})));
        android.widget.EditText v1_3 = this.b;
        if (v1_3 != null) {
            v3 = v1_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.etCommentContent.setHint(v0_1);
        return;
    }

    private final void settingFirstView(String p5)
    {
        android.widget.TextView v5_0 = this.b;
        CharSequence v0_0 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        v5_0.tv01.setText(((CharSequence) this.a.get(0)));
        android.widget.TextView v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.tv02.setText(((CharSequence) this.a.get(1)));
        android.widget.TextView v5_3 = this.b;
        if (v5_3 != null) {
            v0_0 = v5_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.tv03.setText(((CharSequence) this.a.get(2)));
        return;
    }

    public final int getChooseId()
    {
        int v0_0 = this.c;
        if (v0_0 == 0) {
            return 0;
        } else {
            if (v0_0 == 1) {
                return 2;
            } else {
                return 1;
            }
        }
    }

    public final String getContent()
    {
        if (this.getChooseId() != 2) {
            String v0_4 = this.b;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            return v0_4.etCommentContent.getText().toString();
        } else {
            return "";
        }
    }

    public final java.util.List getContentList()
    {
        java.util.List v0_0 = this.getChooseId();
        java.util.ArrayList v1_1 = 0;
        if (v0_0 == null) {
            java.util.List v0_8 = this.b;
            if (v0_8 != null) {
                v1_1 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            java.util.ArrayList v1_0 = v1_1.etCommentContent.getText().toString();
            if (v1_0.length() != 0) {
                java.util.List v0_4 = kotlin.text.StringsKt.split$default(v1_0, new String[] {"\n"}), 0, 0, 6, 0);
                java.util.ArrayList v1_3 = new java.util.ArrayList();
                java.util.List v0_5 = v0_4.iterator();
                while (v0_5.hasNext()) {
                    Object v2_3 = v0_5.next();
                    if (!kotlin.text.StringsKt.isBlank(((String) v2_3))) {
                        v1_3.add(v2_3);
                    }
                }
                return v1_3;
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            if (v0_0 == 2) {
                return kotlin.collections.CollectionsKt.emptyList();
            } else {
                java.util.List v0_9 = this.b;
                if (v0_9 != null) {
                    v1_1 = v0_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                java.util.List v0_12 = v1_1.etCommentContent.getText().toString();
                if (v0_12.length() != 0) {
                    return kotlin.collections.CollectionsKt.listOf(v0_12);
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            }
        }
    }

    public final boolean j()
    {
        return this.f;
    }

    public final void k(boolean p2)
    {
        this.f = p2;
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = this.b;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        int v0_0;
        if (!this.f) {
            v0_0 = 8;
        } else {
            v0_0 = 0;
        }
        v2_1.cl02.setVisibility(v0_0);
        return;
    }

    public final void m(int p3, boolean p4)
    {
        if (p4 != 0) {
            this.settingFirstView("");
        }
        int v4_2 = 0;
        if (p3 == 0) {
            int v3_9 = this.b;
            if (v3_9 != 0) {
                v4_2 = v3_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.l(v4_2.cl01.getId());
            return;
        } else {
            if (p3 == 1) {
                int v3_3 = this.b;
                if (v3_3 != 0) {
                    v4_2 = v3_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                this.l(v4_2.cl03.getId());
                return;
            } else {
                if (p3 == 2) {
                    int v3_6 = this.b;
                    if (v3_6 != 0) {
                        v4_2 = v3_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.l(v4_2.cl02.getId());
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "str");
        this.d = 0;
        android.widget.EditText v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.etCommentContent.setText(p2);
        return;
    }

    public final void setContentList(java.util.List p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "list");
        com.yunke.helper.ui.databinding.ViewFollowersChooseCommentGrowBinding v1 = 0;
        if (!p13.isEmpty()) {
            android.widget.EditText v13_1 = kotlin.collections.CollectionsKt.joinToString$default(p13, "\n", 0, 0, 0, 0, 0, 62, 0);
            android.widget.EditText v0_1 = this.b;
            if (v0_1 != null) {
                v1 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.etCommentContent.setText(v13_1);
            return;
        } else {
            android.widget.EditText v13_2 = this.b;
            if (v13_2 != null) {
                v1 = v13_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.etCommentContent.setText("");
            return;
        }
    }

    public final void setShow(boolean p1)
    {
        this.f = p1;
        return;
    }

    public final void settingFirstBean(com.yunke.repository.model.TiktokTaskConfigModel p12)
    {
        boolean v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "model");
        Integer v0_1 = 1;
        this.d = 1;
        this.e.clear();
        java.util.Map v1_0 = new java.util.ArrayList();
        if (p12.getDirectMsgSwitch() != 1) {
            if (p12.getCommentSwitch() != 1) {
                v2_1 = v1_0;
                v0_1 = 0;
            } else {
                boolean v2_2 = p12.getCommentAiSwitch();
                if (!v2_2) {
                    v0_1 = 0;
                } else {
                    if (v2_2 == 1) {
                        v0_1 = 2;
                    } else {
                        if (v2_2 != 2) {
                        }
                    }
                }
                this.m(p12.getCommentAiSwitch(), 0);
                if ((p12.getCommentAiSwitch() == 2) || (p12.getComments().isEmpty())) {
                    v2_1 = v1_0;
                } else {
                    v1_0 = p12.getComments();
                }
            }
        } else {
            boolean v2_7 = p12.getDirectMsgAiSwitch();
            if (!v2_7) {
                v0_1 = 0;
            } else {
                if (v2_7 == 1) {
                    v0_1 = 2;
                } else {
                    if (v2_7 != 2) {
                    }
                }
            }
            this.m(p12.getDirectMsgAiSwitch(), 0);
            if ((p12.getDirectMsgAiSwitch() == 2) || (p12.getDirectMsgs().isEmpty())) {
            } else {
                v1_0 = p12.getDirectMsgs();
            }
        }
        String v12_2;
        this.n();
        if (!v2_1.isEmpty()) {
            v12_2 = kotlin.collections.CollectionsKt.joinToString$default(v2_1, "\n", 0, 0, 0, 0, 0, 62, 0);
        } else {
            v12_2 = "";
        }
        java.util.Map v1_3 = this.b;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.etCommentContent.setText(v12_2);
        this.e.put(Integer.valueOf(v0_1), v12_2);
        return;
    }
}
