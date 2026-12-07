package com.yunke.helper.ui.materialHome.newTask;
public final class NewGroupTaskActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.ActivityAddTaskBinding a;
    private com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter b;
    private final kotlin.Lazy c;
    private final int d;
    private final int e;
    private int f;
    private com.lxj.xpopup.core.BasePopupView g;
    private String h;
    private java.util.ArrayList i;
    private java.util.ArrayList j;

    static NewGroupTaskActivity()
    {
        return;
    }

    public NewGroupTaskActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel), new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = 1;
        this.e = 2;
        this.h = "";
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0, String p1, String p2, String p3)
    {
        p0.W(p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddTaskBinding K(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter L(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.ArrayList M(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.i;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView N(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.g;
    }

    public static final synthetic int O(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.d;
    }

    public static final synthetic int P(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel Q(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0)
    {
        return p0.Y();
    }

    public static final synthetic void R(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0, android.content.Intent p1)
    {
        p0.Z(p1);
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0, String p1)
    {
        p0.b0(p1);
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0, java.util.ArrayList p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p0, int p1, int p2)
    {
        p0.swapItem(p1, p2);
        return;
    }

    private final void W(String p5, String p6, String p7)
    {
        com.yunke.common.net.entity.MaterialMsgsEntity v0_0 = this.a;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.rv.setVisibility(0);
        com.yunke.common.net.entity.MaterialMsgsEntity v0_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_1.setType(p5);
        v0_1.setContent(p6);
        v0_1.setFileName(p7);
        android.widget.TextView v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_1 = 0;
        }
        v5_1.addData(v0_1);
        android.widget.TextView v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_2 = 0;
        }
        v5_2.notifyDataSetChanged();
        if (this.f <= 0) {
            android.widget.TextView v5_4 = this.a;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            android.widget.TextView v5_5 = v5_4.tvAddCount;
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v7_1 = this.b;
            if (v7_1 != null) {
                v2 = v7_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v5_5.setText(String.valueOf((3 - v2.getData().size())));
        }
        return;
    }

    private final void X()
    {
        int v2_2;
        java.util.List v0_8 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
        com.yunke.common.net.request.TaskAddSnsNewsBody v1_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "0")) {
            v2_2 = 4;
        } else {
            v2_2 = 2;
        }
        v1_1.setTaskType(v2_2);
        int v2_4 = new StringBuilder();
        v2_4.append("任务");
        v2_4.append(v0_8);
        v1_1.setTaskName(v2_4.toString());
        v1_1.setAddScene("APP");
        v1_1.setMaterialSource("5");
        java.util.List v0_1 = 0;
        v1_1.setType(0);
        int v2_5 = this.a;
        if (v2_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_5 = 0;
        }
        v1_1.setStartTime(v2_5.timeRangeChooseView.getStartTime());
        int v2_8 = this.a;
        if (v2_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_8 = 0;
        }
        v1_1.setEndTime(v2_8.timeRangeChooseView.getEndTime());
        int v2_11 = "1";
        v1_1.setTaskTypeQ("1");
        String v4_7 = this.j;
        if ((v4_7 != null) && (!v4_7.isEmpty())) {
            v2_11 = "2";
        }
        v1_1.setIsCondition(v2_11);
        int v2_12 = this.j;
        if ((v2_12 != 0) && (!v2_12.isEmpty())) {
            int v2_15;
            v1_1.setSearchType(2);
            String v6_0 = this.j;
            if (v6_0 == null) {
                v2_15 = 0;
            } else {
                v2_15 = kotlin.collections.CollectionsKt.joinToString$default(v6_0, ",", 0, 0, 0, 0, 0, 62, 0);
            }
            v1_1.setCondition(v2_15);
        }
        v1_1.setIsBombScreen("2");
        v1_1.setContent(0);
        if (this.Y().e()) {
            int v2_18 = this.Y();
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v3_11 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_11);
            v1_1.setDoMansElement(v2_18.a(v3_11));
            int v2_21 = com.yunke.util.LogUtils.a;
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v3_12 = com.yunke.util.GsonUtils.a;
            String v4_10 = v3_12.d(this.i);
            String v5_5 = new StringBuilder();
            v5_5.append("--mPeopleList--");
            v5_5.append(v4_10);
            v2_21.c(v5_5.toString());
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v3_1 = v3_12.d(v1_1.getDoMansElement());
            String v4_3 = new StringBuilder();
            v4_3.append("--snsNewsBody.doMansElement--");
            v4_3.append(v3_1);
            v2_21.c(v4_3.toString());
        }
        int v2_1 = new com.yunke.common.net.request.AddMaterialBody();
        v2_1.setName("");
        v2_1.setType(1);
        if (!this.a0()) {
            com.yunke.util.LogUtils.a.c("当前有图片，去上传图片");
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v3_7 = this.b;
            if (v3_7 != null) {
                v0_1 = v3_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2_1.setMsgs(v0_1.getData());
            v1_1.setMaterial(v2_1);
            this.f0(v1_1);
            return;
        } else {
            com.yunke.util.LogUtils.a.c("当前纯文本");
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v3_9 = this.b;
            if (v3_9 != null) {
                v0_1 = v3_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2_1.setMsgs(v0_1.getData());
            v1_1.setMaterial(v2_1);
            this.Y().f(v1_1);
            return;
        }
    }

    private final com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel Y()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.NewGroupTaskViewModel) this.c.getValue());
    }

    private final void Z(android.content.Intent p13)
    {
        android.widget.TextView v13_1 = p13.getStringExtra("label");
        String v0_1 = 0;
        if ((v13_1 != null) && (v13_1.length() != 0)) {
            android.widget.TextView v2_0 = this.a;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            v2_0.slPeople.setVisibility(0);
            android.widget.TextView v13_2 = new com.google.gson.Gson().fromJson(v13_1, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$handleIndividualType$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNull(v13_2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            String v3_4 = ((java.util.ArrayList) v13_2);
            this.j = v3_4;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
            android.widget.TextView v13_3 = kotlin.collections.CollectionsKt.joinToString$default(v3_4, ",", 0, 0, 0, 0, 0, 62, 0);
            android.widget.TextView v2_6 = this.a;
            if (v2_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_6 = 0;
            }
            android.widget.TextView v2_7 = v2_6.tvPeopleText;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "binding.tvPeopleText");
            this.c0(v13_3, v2_7);
            android.widget.TextView v13_4 = this.a;
            if (v13_4 != null) {
                v0_1 = v13_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.tvPeople.setText("请选择");
            return;
        } else {
            android.widget.TextView v13_6 = this.j;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v13_6);
            v13_6.clear();
            android.widget.TextView v13_7 = this.a;
            if (v13_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v13_7 = 0;
            }
            v13_7.slPeople.setVisibility(8);
            android.widget.TextView v13_9 = this.a;
            if (v13_9 != null) {
                v0_1 = v13_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v0_5;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "0")) {
                v0_5 = "全部群组";
            } else {
                v0_5 = "全部好友";
            }
            v0_1.tvPeople.setText(v0_5);
            return;
        }
    }

    private final void b0(String p5)
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$selectPicOrVideo$1(this, p5));
        return;
    }

    private final void initLiveData()
    {
        this.Y().d().observe(this, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$initLiveData$1(this)));
        this.Y().b().observe(this, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$initLiveData$2(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$initRv$1(this));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.a;
        String v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_4 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_4.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_4);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = v0_5.rv;
        String v1_2 = this.b;
        if (v1_2 != null) {
            v2 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_7.setAdapter(v2);
        return;
    }

    private final void swapItem(int p6, int p7)
    {
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_0 = this.b;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_0.getItem(p6));
        int v7_1 = (p7 + p6);
        if (v7_1 >= 0) {
            int v3_0 = this.b;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            if (v7_1 < v3_0.getData().size()) {
                int v3_3 = this.b;
                if (v3_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_3 = 0;
                }
                int v3_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_3.getItem(v7_1));
                int v4 = this.b;
                if (v4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4 = 0;
                }
                v4.setData(p6, v3_5);
                int v3_6 = this.b;
                if (v3_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_6 = 0;
                }
                v3_6.setData(v7_1, v0_3);
                com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_1 = this.b;
                if (v0_1 != null) {
                    v1 = v0_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1.notifyItemMoved(p6, v7_1);
            }
        }
        return;
    }

    public final boolean a0()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        int v0_5 = v0_0.getData().iterator();
        while (v0_5.hasNext()) {
            boolean v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_5.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "3"))) {
                return 0;
            }
        }
        return 1;
    }

    public final void c0(String p11, android.widget.TextView p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "view");
        android.text.SpannableString v0_3 = new android.text.SpannableString(p11);
        int v1_2 = android.graphics.Color.parseColor("#333333");
        int v2_0 = android.graphics.Color.parseColor("#1D7BFF");
        android.text.style.ForegroundColorSpan v3_1 = new java.util.ArrayList();
        int v11_1 = kotlin.text.StringsKt.indexOf$default(p11, 44, 0, 0, 6, 0);
        while (v11_1 >= 0) {
            v3_1.add(Integer.valueOf(v11_1));
            v11_1 = kotlin.text.StringsKt.indexOf$default(p11, 44, (v11_1 + 1), 0, 4, 0);
        }
        int v11_2 = v3_1.iterator();
        while (v11_2.hasNext()) {
            int v5_4 = ((Number) v11_2.next()).intValue();
            v0_3.setSpan(new android.text.style.ForegroundColorSpan(v1_2), v5_4, (v5_4 + 1), 33);
        }
        int v11_4;
        if (v3_1.isEmpty()) {
            v11_4 = -1;
        } else {
            v11_4 = ((Number) kotlin.collections.CollectionsKt.last(v3_1)).intValue();
        }
        int v1_0 = p11.length();
        if (v11_4 != (v1_0 - 1)) {
            v0_3.setSpan(new android.text.style.ForegroundColorSpan(v2_0), (v11_4 + 1), v1_0, 33);
        }
        p12.setText(v0_3);
        return;
    }

    public final void d0()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_1.putExtra("showUser", 1);
        String v1_5 = this.i;
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.i));
        }
        String v1_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_3 != null) {
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    public final void e0(String p4)
    {
        com.demon.core.DeMonActivityResult v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        android.content.Intent v1_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity);
        v1_1.putExtra("type", p4);
        com.demon.core.DeMonActivityResult v4_4 = this.j;
        if ((v4_4 != null) && (!v4_4.isEmpty())) {
            v4_2 = com.yunke.util.GsonUtils.a.d(this.j);
        } else {
            v4_2 = "";
        }
        v1_1.putExtra("labels", v4_2);
        com.demon.core.DeMonActivityResult v4_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v4_3 != null) {
            v4_3.c(v1_1, 0, new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$startPeopleActivity$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    public final void f0(com.yunke.common.net.request.TaskAddSnsNewsBody p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "addMaterialBody");
        retrofit2.Call v0_5 = new okhttp3.MultipartBody$Builder(0, 1, 0);
        com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$upDateFile$1 v1_0 = p8.getMaterial().getMsgs().iterator();
        while (v1_0.hasNext()) {
            String v2_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_0.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "3"))) {
                okhttp3.RequestBody v3_5 = new java.io.File(v2_2.getContent());
                if (v3_5.exists()) {
                    v0_5.addFormDataPart("files", v3_5.getName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), v3_5));
                }
            }
        }
        com.yunke.common.net.d.witchNewWxz().e0(v0_5.build().parts()).enqueue(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$upDateFile$1(p8, this));
        return;
    }

    protected void initView()
    {
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3 = 8;
        v0_0.slVip.setVisibility(8);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvVipAdd.setVisibility(8);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clNotVipAdd.setVisibility(0);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.clAdd.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_10 = this.a;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvPeople.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_12 = this.a;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.slVip.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.tvPersonnel.setOnClickListener(this);
        this.initRv();
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$initView$1(this));
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.slPeople.setVisibility(8);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.slPersonnel.setVisibility(8);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_23 = this.a;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.Y().c().getValue(), "0")) {
            v3 = 0;
        }
        v0_23.clPersonnel.setVisibility(v3);
        this.i = new java.util.ArrayList();
        this.j = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_29 = this.a;
        if (v0_29 != null) {
            v1_0 = v0_29;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.timeRangeChooseView.i("选择发送时间", "选择结束时间");
        this.initLiveData();
        return;
    }

    protected void onActivityResult(int p4, int p5, android.content.Intent p6)
    {
        super.onActivityResult(p4, p5, p6);
        if (((p4 == this.d) || (p4 == this.e)) && (p5 == -1)) {
            String v4_6 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p6);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6, "null cannot be cast to non-null type java.util.ArrayList<com.luck.picture.lib.entity.LocalMedia?>{ kotlin.collections.TypeAliasesKt.ArrayList<com.luck.picture.lib.entity.LocalMedia?> }");
            String v4_1 = ((java.util.ArrayList) v4_6);
            if (v4_1.size() > 0) {
                String v0_1;
                String v4_3 = ((com.luck.picture.lib.entity.LocalMedia) v4_1.get(0));
                if (v4_3 == null) {
                    v0_1 = 0;
                } else {
                    v0_1 = v4_3.getMimeType();
                }
                String v5_4;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                if (!kotlin.text.StringsKt.startsWith$default(v0_1, "video", 0, 2, 0)) {
                    v5_4 = "2";
                } else {
                    v5_4 = "3";
                }
                String v6_2 = v4_3.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "fileLocalMedia.realPath");
                String v4_4 = v4_3.getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "fileLocalMedia.fileName");
                this.W(v5_4, v6_2, v4_4);
            }
        }
        return;
    }

    public void onClick(android.view.View p6)
    {
        String v6_24;
        com.yunke.helper.dialog.loading.PushLoadingDialog v0_0 = 0;
        if (p6 == null) {
            v6_24 = 0;
        } else {
            v6_24 = Integer.valueOf(p6.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_8 = v1_0.clAdd.getId();
        if ((v6_24 == null) || (v6_24.intValue() != v1_8)) {
            String v1_22 = this.a;
            if (v1_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_22 = 0;
            }
            String v1_24 = v1_22.tvPeople.getId();
            if ((v6_24 == null) || (v6_24.intValue() != v1_24)) {
                String v1_4 = this.a;
                if (v1_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_4 = 0;
                }
                String v1_6 = v1_4.slVip.getId();
                if ((v6_24 == null) || (v6_24.intValue() != v1_6)) {
                    String v1_9 = this.a;
                    if (v1_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_9 = 0;
                    }
                    String v1_11 = v1_9.tvPersonnel.getId();
                    if ((v6_24 == null) || (v6_24.intValue() != v1_11)) {
                        String v1_12 = this.a;
                        if (v1_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_12 = 0;
                        }
                        String v1_14 = v1_12.tvBtn.getId();
                        if ((v6_24 != null) && (v6_24.intValue() == v1_14)) {
                            String v6_10 = this.b;
                            if (v6_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v6_10 = 0;
                            }
                            if (v6_10.getData().size() > 0) {
                                String v6_13 = this.a;
                                if (v6_13 != null) {
                                    v0_0 = v6_13;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                if (!android.text.TextUtils.isEmpty(v0_0.tvPeople.getText())) {
                                    if (this.Y().e()) {
                                        String v6_19 = this.i;
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_19);
                                        if (v6_19.isEmpty()) {
                                            com.yunke.common.util.a.b(this, "执行人员不能为空");
                                            return;
                                        }
                                    }
                                    String v1_15 = Boolean.FALSE;
                                    String v6_29 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v1_15).Z(1).S(v1_15).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                                    this.g = v6_29;
                                    if (v6_29 != null) {
                                        v6_29.P();
                                    }
                                    this.X();
                                } else {
                                    com.yunke.common.util.a.b(this, "选择客户或客户群");
                                    return;
                                }
                            } else {
                                com.yunke.helper.util.f.a("请选择素材内容!");
                                return;
                            }
                        }
                        return;
                    } else {
                        this.d0();
                        return;
                    }
                } else {
                    String v6_8 = new android.content.Intent();
                    v6_8.putExtra("type", "2");
                    v6_8.setClass(this, com.yunke.helper.ui.web.PayVipWebView);
                    this.startActivity(v6_8);
                    return;
                }
            } else {
                if (android.text.TextUtils.isEmpty(this.h)) {
                    com.yunke.helper.dialog.loading.PushLoadingDialog v0_1 = Boolean.FALSE;
                    new com.lxj.xpopup.XPopup$Builder(this).M(v0_1).N(v0_1).r(new com.yunke.helper.dialog.TaskSelectTypeDialog(this).b0(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$onClick$2(this))).P();
                    return;
                } else {
                    this.e0(this.h);
                    return;
                }
            }
        } else {
            if (this.f > 0) {
                String v6_32 = this.b;
                if (v6_32 != null) {
                    v0_0 = v6_32;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                if (v0_0.getData().size() >= 10) {
                    com.yunke.common.util.a.b(this, "建议不超过十条消息，否则可能会导致封号!");
                }
            } else {
                String v6_37 = this.b;
                if (v6_37 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v6_37 = 0;
                }
                if (v6_37.getData().size() >= 3) {
                    String v6_46 = this.a;
                    if (v6_46 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_46 = 0;
                    }
                    String v6_48 = v6_46.clAdd.getLayoutParams();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_48, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    String v6_49 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v6_48);
                    v6_49.setMargins(0, 0, 0, 0);
                    androidx.constraintlayout.widget.ConstraintLayout v3_1 = this.a;
                    if (v3_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_1 = 0;
                    }
                    v3_1.clAdd.setLayoutParams(v6_49);
                    String v6_50 = this.a;
                    if (v6_50 != null) {
                        v0_0 = v6_50;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v0_0.slVip.setVisibility(0);
                    return;
                }
            }
            com.yunke.helper.dialog.loading.PushLoadingDialog v0_11 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this).M(v0_11).N(v0_11).r(new com.yunke.helper.dialog.AddTaskTypeDialog(this).V(new com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity$onClick$1(this))).P();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0_0 = this.g;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.H()) {
                com.lxj.xpopup.core.BasePopupView v0_2 = this.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                v0_2.t();
            }
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.Y().getVipInfo();
        return;
    }

    public final void putVipType(com.yunke.common.net.entity.VipInfoEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "vipInfoEntity");
        androidx.constraintlayout.widget.ConstraintLayout v3 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getIsVip(), "1")) {
            this.f = -1;
            androidx.constraintlayout.widget.ConstraintLayout v6_2 = this.a;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            v6_2.tvVipAdd.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v6_4 = this.a;
            if (v6_4 != null) {
                v3 = v6_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.clNotVipAdd.setVisibility(0);
            return;
        } else {
            if (!android.text.TextUtils.isEmpty(p6.getVipType())) {
                androidx.constraintlayout.widget.ConstraintLayout v6_6 = p6.getMemberType();
                if ((v6_6 == null) || (v6_6.getType() != 2)) {
                    return;
                }
            }
            this.f = 1;
            androidx.constraintlayout.widget.ConstraintLayout v6_9 = this.a;
            if (v6_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_9 = 0;
            }
            v6_9.slVip.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v6_11 = this.a;
            if (v6_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_11 = 0;
            }
            v6_11.tvVipAdd.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v6_13 = this.a;
            if (v6_13 != null) {
                v3 = v6_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.clNotVipAdd.setVisibility(4);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddTaskBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@NewGroupTaskActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
