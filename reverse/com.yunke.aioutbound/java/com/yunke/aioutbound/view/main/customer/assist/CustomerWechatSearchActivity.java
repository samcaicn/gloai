package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerWechatSearchActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final ty0 Companion = None;
    public static final String EXTRA_ACCOUNT_ID = "wechatAccountId";
    public static final String EXTRA_CORP_ID = "wechatCorpId";
    public static final String EXTRA_REMAIN = "wechatRemain";
    public static final String EXTRA_SERVICE = "wechatService";
    public static final String EXTRA_WEB = "wechatWeb";
    private final kotlin.Lazy adapter$delegate;
    public String customerId;
    private final Runnable delayedSearch;
    public String mode;
    public String phone;

    static CustomerWechatSearchActivity()
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.Companion = new ty0();
        return;
    }

    public CustomerWechatSearchActivity()
    {
        this.adapter$delegate = kotlin.LazyKt.lazy(new qy0(this, 0));
        this.delayedSearch = new g4(this, 22);
        return;
    }

    public static final synthetic Runnable access$getDelayedSearch$p(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0)
    {
        return p0.delayedSearch;
    }

    private static final o05 adapter_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p4)
    {
        return new o05(p4.getQy(), new py0(p4, 0));
    }

    private static final kotlin.Unit adapter_delegate$lambda$0$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p4, n05 p5)
    {
        p5.getClass();
        androidx.lifecycle.MutableLiveData v4_4 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) p4.viewModel());
        if (v4_4 != null) {
            if (!p5.f) {
                p5.h = (p5.h ^ 1);
                androidx.lifecycle.MutableLiveData v0_1 = ((Iterable) v4_4.i);
                q05 v1_1 = new java.util.ArrayList();
                androidx.lifecycle.MutableLiveData v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    int v2_2 = v0_2.next();
                    if (((n05) v2_2).h) {
                        v1_1.add(v2_2);
                    }
                }
                if (v1_1.size() <= v4_4.h) {
                    v4_4.b.postValue(v1_1);
                } else {
                    v4_4.getToastLd().postValue(v4_4.f.a(v4_4.h));
                    p5.h = 0;
                }
            } else {
                v4_4.getToastLd().postValue(v4_4.f.g);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void delayedSearch$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p2)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) p2.viewModel());
        if (v0_1 != null) {
            v0_1.c(p2.keyword(), 0);
        }
        return;
    }

    private final Boolean flag(int p1)
    {
        if (p1 == 0) {
            return Boolean.FALSE;
        } else {
            if (p1 == 1) {
                return Boolean.TRUE;
            } else {
                return 0;
            }
        }
    }

    private final o05 getAdapter()
    {
        return ((o05) this.adapter$delegate.getValue());
    }

    private final boolean getQy()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.mode, "qywechat");
    }

    private final String keyword()
    {
        String v0_2;
        String v0_3 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) this.viewBinding());
        if (v0_3 == null) {
            v0_2 = 0;
        } else {
            String v0_4 = v0_3.etInput;
            if (v0_4 == null) {
            } else {
                String v0_5 = v0_4.getText();
                if (v0_5 == null) {
                } else {
                    v0_2 = v0_5.toString();
                }
            }
        }
        if (v0_2 == null) {
            v0_2 = "";
        }
        return v0_2;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, n05 p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.adapter_delegate$lambda$0$0(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic boolean o(com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding p0, com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p1, android.widget.TextView p2, int p3, android.view.KeyEvent p4)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setListener$lambda$3(p0, p1, p2, p3, p4);
    }

    public static synthetic void p(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.delayedSearch$lambda$0(p0);
        return;
    }

    public static synthetic o05 r(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.adapter_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0)
    {
        p0.finish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p9)
    {
        androidx.lifecycle.MutableLiveData v9_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) p9.viewModel());
        if (v9_2 != null) {
            String v0_1 = v9_2.e;
            if (v0_1 != null) {
                int v1_7 = ((Iterable) v9_2.i);
                java.util.ArrayList v2_1 = new java.util.ArrayList();
                int v1_0 = v1_7.iterator();
                while (v1_0.hasNext()) {
                    kotlinx.coroutines.CoroutineScope v3_3 = v1_0.next();
                    if (((n05) v3_3).h) {
                        v2_1.add(v3_3);
                    }
                }
                if (!v2_1.isEmpty()) {
                    if (v2_1.size() <= v9_2.h) {
                        if (!v9_2.m) {
                            v9_2.m = 1;
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new uy0(v9_2, v0_1, v2_1, 0), 2, 0);
                        }
                    } else {
                        v9_2.getToastLd().postValue("最多只能选择3个");
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final boolean setListener$lambda$3(com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding p1, com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p2, android.widget.TextView p3, int p4, android.view.KeyEvent p5)
    {
        if ((p4 != 4) && ((p4 != 3) && ((p5 == null) || (p5.getKeyCode() != 66)))) {
            int v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        if (v3_1 != 0) {
            p1.etInput.removeCallbacks(p2.delayedSearch);
            p2.closeKeyBord(p1.etInput);
            com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v1_3 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) p2.viewModel());
            if (v1_3 != null) {
                v1_3.c(p2.keyword(), 1);
            }
        }
        return v3_1;
    }

    private static final void setListener$lambda$4(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p1, com.scwang.smart.refresh.layout.api.RefreshLayout p2)
    {
        p2.getClass();
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v2_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) p1.viewModel());
        if (v2_2 != null) {
            v2_2.c(p1.keyword(), 0);
        }
        return;
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p6, com.scwang.smart.refresh.layout.api.RefreshLayout p7)
    {
        p7.getClass();
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v6_2 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) p6.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new vy0(v6_2, v6_2.l, 0), 2, 0);
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getAdapter();
        if (p1 == null) {
            p1 = kotlin.collections.CollectionsKt.emptyList();
        }
        v0_1.getClass();
        p1.getClass();
        v0_1.c = p1;
        v0_1.notifyDataSetChanged();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p4, java.util.List p5)
    {
        if (p5 == null) {
            p5 = kotlin.collections.CollectionsKt.emptyList();
        }
        p4.getAdapter().notifyDataSetChanged();
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) p4.viewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_0 = v0_3.tvQuding;
            if (v0_0 != null) {
                String v1_0 = p5.size();
                StringBuilder v2_1 = new StringBuilder("确定 (");
                v2_1.append(v1_0);
                v2_1.append(")");
                v0_0.setText(v2_1.toString());
            }
        }
        kotlin.Unit v4_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) p4.viewBinding());
        if (v4_2 != null) {
            kotlin.Unit v4_3 = v4_2.llLiner;
            if (v4_3 != null) {
                iy0.b(v4_3, p5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, Boolean p1)
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v1_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) p0.viewBinding());
        if (v1_1 != null) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v1_2 = v1_1.smartLayout;
            if (v1_2 != null) {
                v1_2.finishRefresh();
            }
        }
        kotlin.Unit v0_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) p0.viewBinding());
        if (v0_4 != null) {
            kotlin.Unit v0_1 = v0_4.smartLayout;
            if (v0_1 != null) {
                v0_1.finishLoadMore();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, Boolean p1)
    {
        p0.setResult(-1);
        p0.finish();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void t(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchActivity.setListener$lambda$1(p0);
    }

    public void initData()
    {
        com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.rvList.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
            oy0 v1_6 = v0_1.rvList;
            b05 v2_0 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
            int v3_2 = en0.b(this, co3.line_1dp_di);
            if (v3_2 != 0) {
                v2_0.setDrawable(v3_2);
            }
            String v4;
            v1_6.addItemDecoration(v2_0);
            v0_1.rvList.setAdapter(this.getAdapter());
            v0_1.smartLayout.setEnableRefresh(this.getQy());
            v0_1.smartLayout.setEnableLoadMore(this.getQy());
            com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v0_4 = this.getIntent().getStringExtra("wechatAccountId");
            if (v0_4 != null) {
                v4 = v0_4;
            } else {
                v4 = "";
            }
            com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel v0_6 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) this.viewModel());
            if (v0_6 != null) {
                String v8_0;
                String v6_0 = this.getQy();
                String v7_1 = new vs0(this);
                b05 v2_3 = this.customerId;
                if (v2_3 != null) {
                    v8_0 = v2_3;
                } else {
                    v8_0 = "";
                }
                oy0 v9_0;
                b05 v2_5 = this.phone;
                if (v2_5 != null) {
                    v9_0 = v2_5;
                } else {
                    v9_0 = "";
                }
                String v8_1;
                oy0 v9_1 = new oy0(v6_0, v7_1, v8_0, v9_0, this.flag(this.getIntent().getIntExtra("wechatService", -1)), this.flag(this.getIntent().getIntExtra("wechatWeb", -1)));
                boolean v10_2 = this.getQy();
                int v3_7 = this.getIntent().getStringExtra("wechatCorpId");
                if (v3_7 != 0) {
                    v8_1 = v3_7;
                } else {
                    v8_1 = "";
                }
                b05 v2_11 = new b05(32, v4, "", v4, "", v8_1);
                q05 v12_3 = this.getIntent().getIntExtra("wechatRemain", 0);
                if (v0_6.e == null) {
                    v0_6.e = v9_1;
                    v0_6.g = v2_11;
                    v0_6.h = v12_3;
                    q05 v12_1 = new q05;
                    v12_1(v10_2);
                    v0_6.f = v12_1;
                }
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onDestroy()
    {
        android.widget.EditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.etInput;
            if (v0_2 != null) {
                v0_2.removeCallbacks(this.delayedSearch);
            }
        }
        super.onDestroy();
        return;
    }

    public void setListener()
    {
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerWechatSearchBinding) this.viewBinding());
        if (v0_1 != null) {
            sy0 v1_5 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
            v1_5.setOnClickListener(v0_1.tvCancel, new qy0(this, 1));
            v1_5.setOnClickListener(v0_1.tvQuding, new qy0(this, 2));
            sy0 v1_0 = v0_1.etInput;
            v1_0.getClass();
            v1_0.addTextChangedListener(new d9(v0_1, this));
            v0_1.etInput.setOnEditorActionListener(new ry0(v0_1, this));
            v0_1.smartLayout.setOnRefreshListener(new sy0(this));
            v0_1.smartLayout.setOnLoadMoreListener(new sy0(this));
            return;
        } else {
            return;
        }
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_6.a;
            if (v0_11 != null) {
                v0_11.observe(this, new z(19, new py0(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(19, new py0(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(19, new py0(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(19, new py0(this, 4)));
            }
        }
        return;
    }
}
