package com.yunke.helper.ui.inputAdd;
public final class InputNumberActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityInputNumberBinding a;
    private final kotlin.text.Regex b;
    private final kotlin.text.Regex c;
    private final kotlin.text.Regex d;
    private final kotlin.text.Regex e;
    private final kotlin.text.Regex f;

    static InputNumberActivity()
    {
        return;
    }

    public InputNumberActivity()
    {
        this.b = new kotlin.text.Regex("[\！-\～]");
        this.c = new kotlin.text.Regex("\\r\\n?|\\n");
        this.d = new kotlin.text.Regex("[\\t\ \​]");
        this.e = new kotlin.text.Regex("[\\x00-\\x09\\x0B-\\x1F\\x7F]");
        this.f = new kotlin.text.Regex("\\s{2,}");
        return;
    }

    public static synthetic void J(java.util.ArrayList p0, com.yunke.helper.ui.inputAdd.InputNumberActivity p1)
    {
        com.yunke.helper.ui.inputAdd.InputNumberActivity.Q(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.inputAdd.InputNumberActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.inputAdd.InputNumberActivity.R(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.inputAdd.InputNumberActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.inputAdd.InputNumberActivity.S(p0, p1);
        return;
    }

    public static final synthetic kotlin.text.Regex M(com.yunke.helper.ui.inputAdd.InputNumberActivity p0)
    {
        return p0.e;
    }

    public static final synthetic kotlin.text.Regex N(com.yunke.helper.ui.inputAdd.InputNumberActivity p0)
    {
        return p0.f;
    }

    public static final synthetic kotlin.text.Regex O(com.yunke.helper.ui.inputAdd.InputNumberActivity p0)
    {
        return p0.d;
    }

    private static final void Q(java.util.ArrayList p5, com.yunke.helper.ui.inputAdd.InputNumberActivity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        com.yunke.repository.db.AppDB$Companion v0_3 = new java.util.ArrayList();
        v0_3.addAll(p5);
        java.util.ArrayList v5_1 = com.yunke.repository.db.AppDB.Companion.get(p6).getInputAddDao();
        int v1_1 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNotNullAPPUser().userId");
        java.util.ArrayList v5_2 = v5_1.inputAddPersonQueryFriendAll(v1_1);
        if (v5_2 != null) {
            java.util.ArrayList v5_6 = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.filter(kotlin.collections.CollectionsKt.asSequence(v5_2), new com.yunke.helper.ui.inputAdd.InputNumberActivity$addData$1$1$delList$1(kotlin.collections.CollectionsKt.toSet(v0_3))), com.yunke.helper.ui.inputAdd.InputNumberActivity$addData$1$1$delList$2.a));
            if (!v5_6.isEmpty()) {
                v0_3.removeAll(v5_6);
                java.util.ArrayList v5_7 = com.yunke.util.GsonUtils.a.d(v5_6);
                com.yunke.repository.db.table.InputAddPersonModel v3_5 = new StringBuilder();
                v3_5.append(v5_7);
                v3_5.append("已经存在");
                com.yunke.util.j.a("手输号码内容", v3_5.toString());
            }
        }
        if (!v0_3.isEmpty()) {
            java.util.ArrayList v5_12 = com.yunke.util.GsonUtils.a.d(v0_3);
            com.yunke.repository.db.table.InputAddPersonModel v3_7 = new StringBuilder();
            v3_7.append("保存到数据库的内容1：");
            v3_7.append(v5_12);
            com.yunke.util.j.a("手输号码内容", v3_7.toString());
            java.util.ArrayList v5_15 = new java.util.ArrayList();
            com.yunke.repository.db.AppDB$Companion v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                int v1_5 = ((String) v0_4.next());
                if (!android.text.TextUtils.isEmpty(v1_5)) {
                    com.yunke.repository.db.table.InputAddPersonModel v3_10 = new com.yunke.repository.db.table.InputAddPersonModel();
                    java.util.Date v4_4 = com.yunke.login.m1.a().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "getNotNullAPPUser().userId");
                    v3_10.setUserId(v4_4);
                    v3_10.setCreateTime(new java.util.Date());
                    v3_10.setFriendKey(v1_5);
                    v3_10.setState(0);
                    v5_15.add(v3_10);
                }
            }
            com.yunke.repository.db.AppDB.Companion.get(p6).getInputAddDao().inputAddPersonInsertAll(v5_15);
            com.yunke.common.utils.f.a();
            return;
        } else {
            com.yunke.common.utils.f.a();
            com.yunke.common.util.a.b(p6, "导入的手机号已存在");
            return;
        }
    }

    private static final void R(com.yunke.helper.ui.inputAdd.InputNumberActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.widget.EditText v0_1 = p0.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.etNumber.setText("");
        return;
    }

    private static final void S(com.yunke.helper.ui.inputAdd.InputNumberActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.Pair[] v4_3 = p3.a;
        if (v4_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_3 = 0;
        }
        kotlin.Pair[] v4_1 = v4_3.etNumber.getText().toString();
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            kotlin.Pair[] v4_2 = p3.T(v4_1);
            String v0_2 = com.yunke.util.GsonUtils.a.d(v4_2);
            String v1_1 = new StringBuilder();
            v1_1.append("解析之后的内容1：");
            v1_1.append(v0_2);
            com.yunke.util.j.a("手输号码内容", v1_1.toString());
            if ((v4_2 == null) || (v4_2.isEmpty())) {
                com.yunke.helper.util.f.a("请输入内容");
                return;
            } else {
                String v0_6 = new java.util.ArrayList();
                v0_6.addAll(v4_2);
                p3.P(v0_6);
                com.yunke.common.util.a.b(p3, "解析中");
                Thread.sleep(1000);
                com.demon.corektx.ActivityResultApiKt.finishResult(p3, new kotlin.Pair[] {kotlin.TuplesKt.to("numbers", "111")}));
                return;
            }
        } else {
            return;
        }
    }

    private final String U(String p13)
    {
        if (p13.length() != 0) {
            return kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(p13, "\r\n", "\n", 0, 4, 0), "\r", "\n", 0, 4, 0);
        } else {
            return "";
        }
    }

    public final void P(java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        if (!p4.isEmpty()) {
            com.yunke.repository.db.AppDB v0_6 = com.yunke.util.GsonUtils.a.d(p4);
            com.yunke.helper.ui.inputAdd.e v1_4 = new StringBuilder();
            v1_4.append("需要保存的内容1：");
            v1_4.append(v0_6);
            com.yunke.util.j.a("手输号码内容", v1_4.toString());
            com.yunke.common.utils.f.b();
            com.yunke.repository.db.AppDB.Companion.get(this).runInTransaction(new com.yunke.helper.ui.inputAdd.e(p4, this));
            return;
        } else {
            return;
        }
    }

    public final java.util.List T(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "input");
        String v1_2 = java.text.Normalizer.normalize(p8, java.text.Normalizer$Form.NFC);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "normalize(input, Normalizer.Form.NFC)");
        return kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.distinct(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.filter(kotlin.text.StringsKt.lineSequence(this.c.replace(this.b.replace(kotlin.text.StringsKt.replace$default(v1_2, "﻿", "", 0, 4, 0), com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$1.a), "\n")), com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$2.a), new com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$3(this)), com.yunke.helper.ui.inputAdd.InputNumberActivity$processInput$4.a)));
    }

    protected void initView()
    {
        android.widget.Button v0_0 = this.a;
        com.yunke.helper.ui.inputAdd.d v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "手输号码");
        android.widget.Button v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvClear.setOnClickListener(new com.yunke.helper.ui.inputAdd.c(this));
        android.widget.Button v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.btn.setOnClickListener(new com.yunke.helper.ui.inputAdd.d(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityInputNumberBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…his@InputNumberActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
