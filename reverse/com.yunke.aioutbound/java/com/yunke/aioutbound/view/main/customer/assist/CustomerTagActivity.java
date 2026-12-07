package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerTagActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final gh4 adapter;
    public String customerId;

    public CustomerTagActivity()
    {
        this.adapter = new gh4(new ex0(this, 0), new ex0(this, 1), new fx0(this, 0));
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding access$viewBinding(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) p0.viewModel());
    }

    private static final kotlin.Unit adapter$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p3, hh4 p4, android.view.View p5)
    {
        p4.getClass();
        p5.getClass();
        boolean v0_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) p3.viewModel());
        if (v0_2) {
            boolean v0_3 = v0_2.d;
            String v1 = p4.a;
            if (v0_3.remove(v1) == null) {
                v0_3.put(v1, p4.b);
            }
            p4.c = v0_3.containsKey(v1);
        }
        p5.setSelected(p4.c);
        p3.showSaveState();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit adapter$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0, eh4 p1, hh4 p2)
    {
        p1.getClass();
        p2.getClass();
        p0.editTag(p1, p2);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit adapter$lambda$2(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p1, eh4 p2)
    {
        p2.getClass();
        p1.editTag(p2, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final void editTag(eh4 p6, hh4 p7)
    {
        int v2;
        if (p7 == null) {
            v2 = 0;
        } else {
            v2 = p7.b;
        }
        com.yunke.aioutbound.view.main.customer.assist.TagEditPopup v0_1 = new com.yunke.aioutbound.view.main.customer.assist.TagEditPopup(this, v2, new dx0(p7, this, p6, 0));
        pd3 v5_1 = new pd3;
        v5_1();
        Boolean v6_1 = Boolean.TRUE;
        v5_1.b = 0;
        v5_1.d = v6_1;
        v5_1.e = 1;
        v5_1.f = 1;
        v5_1.g = 0;
        v5_1.a = v6_1;
        v5_1.c = Boolean.FALSE;
        v5_1.h = 1;
        v0_1.a = v5_1;
        v0_1.n();
        return;
    }

    private static final kotlin.Unit editTag$lambda$0(hh4 p9, com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p10, eh4 p11, String p12)
    {
        p12.getClass();
        if (p9 != null) {
            kotlinx.coroutines.CoroutineDispatcher v2_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) p10.viewModel());
            if (v2_2 != null) {
                p11.getClass();
                if (!v2_2.i) {
                    v2_2.i = 1;
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new kx0(v2_2, p11, p9, p12, 0), 2, 0);
                }
            }
        } else {
            kotlin.Unit v9_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) p10.viewModel());
            if (v9_2 != null) {
                p11.getClass();
                if (!v9_2.i) {
                    v9_2.i = 1;
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new hx0(v9_2, p11, p12, 0), 2, 0);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit m(hh4 p0, com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p1, eh4 p2, String p3)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.editTag$lambda$0(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0, eh4 p1, hh4 p2)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.adapter$lambda$1(p0, p1, p2);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0, eh4 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.adapter$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0, hh4 p1, android.view.View p2)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.adapter$lambda$0(p0, p1, p2);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void r(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.setLiveDataListener$lambda$1$0(p0);
        return;
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity.setListener$lambda$0(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p1)
    {
        kotlin.Unit v1_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) p1.viewBinding());
        if (v1_4 != null) {
            kotlin.Unit v1_5 = v1_4.llQingkongyiyou;
            if (v1_5 != null) {
                v1_5.setSelected((v1_5.isSelected() ^ 1));
                return kotlin.Unit.INSTANCE;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p5, java.util.List p6)
    {
        int v0_3;
        int v1 = 0;
        if (p5.adapter.d.size() != 0) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        gh4 v3 = p5.adapter;
        if (p6 == null) {
            p6 = kotlin.collections.CollectionsKt.emptyList();
        }
        boolean v4_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) p5.viewModel());
        if ((v4_1) && (v4_1.c == 1)) {
            v1 = 1;
        }
        v3.getClass();
        p6.getClass();
        v3.d = p6;
        v3.e = v1;
        v3.notifyDataSetChanged();
        if (v0_3 != 0) {
            androidx.recyclerview.widget.RecyclerView v6_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) p5.viewBinding());
            if (v6_2 != null) {
                androidx.recyclerview.widget.RecyclerView v6_3 = v6_2.recyclerView;
                if (v6_3 != null) {
                    v6_3.scheduleLayoutAnimation();
                }
            }
        }
        p5.showSaveState();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p3, Boolean p4)
    {
        p3.setResult(-1);
        android.widget.RelativeLayout v4_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) p3.viewBinding());
        if (v4_2 != null) {
            android.widget.RelativeLayout v4_3 = v4_2.getRoot();
            if (v4_3 != null) {
                v4_3.postDelayed(new g4(p3, 21), 500);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void setLiveDataListener$lambda$1$0(com.yunke.aioutbound.view.main.customer.assist.CustomerTagActivity p1)
    {
        if (!p1.isFinishing()) {
            p1.finish();
        }
        return;
    }

    private final void showSaveState()
    {
        android.view.View v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            android.view.View v0_1 = v0_0.findViewById(com.yunke.module_base.R$id.tvMenu);
            if (v0_1 != null) {
                int v2_4;
                int v2_6 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) this.viewModel());
                if ((v2_6 == 0) || ((v2_6.d.isEmpty() ^ 1) != 1)) {
                    v2_4 = 1056964608;
                } else {
                    v2_4 = 1065353216;
                }
                v0_1.setAlpha(v2_4);
            }
        }
        return;
    }

    public void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setTitleText("打标签");
        }
        kotlinx.coroutines.CoroutineDispatcher v2_3 = this.getToolBarView();
        if (v2_3 != null) {
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_3, "保存", 0, 0, 6, 0);
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.recyclerView;
            if (v0_3 != 0) {
                v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            }
        }
        int v0_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) this.viewBinding());
        if (v0_5 != 0) {
            int v0_6 = v0_5.recyclerView;
            if (v0_6 != 0) {
                v0_6.setAdapter(this.adapter);
            }
        }
        int v0_8 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) this.viewModel());
        if (v0_8 != 0) {
            java.util.Iterator v1_5 = this.getIntent().getStringArrayListExtra("assistTagIds");
            if (v1_5 == null) {
                v1_5 = kotlin.collections.CollectionsKt.emptyList();
            }
            kotlinx.coroutines.CoroutineDispatcher v2_2 = this.getIntent().getStringArrayListExtra("assistTagNames");
            if (v2_2 == null) {
                v2_2 = kotlin.collections.CollectionsKt.emptyList();
            }
            v1_5.getClass();
            v2_2.getClass();
            int v0_9 = v0_8.d;
            if (v0_9.isEmpty()) {
                java.util.Iterator v1_7 = ((Iterable) v1_5).iterator();
                String v3_3 = 0;
                while (v1_7.hasNext()) {
                    String v4_2 = v1_7.next();
                    int v5_1 = (v3_3 + 1);
                    if (v3_3 < null) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    String v4_3 = ((String) v4_2);
                    if (!kotlin.text.StringsKt.isBlank(v4_3)) {
                        String v3_5 = ((String) kotlin.collections.CollectionsKt.getOrNull(v2_2, v3_3));
                        if (v3_5 == null) {
                            v3_5 = "";
                        }
                        v0_9.put(v4_3, v3_5);
                    }
                    v3_3 = v5_1;
                }
            }
        }
        this.showSaveState();
        com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel v8_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) this.viewModel());
        if ((v8_2 != null) && (!v8_2.i)) {
            v8_2.i = 1;
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new ix0(v8_2, 0), 2, 0);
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
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 10));
        }
        gx0 v1_1;
        gx0 v1_0 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) this.viewBinding());
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.llQingkongyiyou;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_1, new f(this, 21));
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerTagEditBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.recyclerView;
            if (v0_3 != null) {
                v0_3.addOnScrollListener(new gx0(this));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(17, new fx0(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(17, new fx0(this, 2)));
            }
        }
        return;
    }
}
