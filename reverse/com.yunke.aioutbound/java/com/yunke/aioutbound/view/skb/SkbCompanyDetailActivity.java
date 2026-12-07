package com.yunke.aioutbound.view.skb;
public final class SkbCompanyDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private com.yunke.module_api.bean.SkbCompanyBean companyBean;
    private final com.yunke.aioutbound.view.skb.SkbContactAdapter contactAdapter;

    public SkbCompanyDetailActivity()
    {
        this.contactAdapter = new com.yunke.aioutbound.view.skb.SkbContactAdapter(new mq3(this, 4), 0, 0, 0, 14, 0);
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p0)
    {
        return p0.getContext();
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic void m(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v0_2 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.loadMoreData();
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p4, java.util.List p5)
    {
        p5.getClass();
        if (((java.util.Collection) p5).isEmpty()) {
            androidx.recyclerview.widget.RecyclerView v5_1 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) p4.viewModel());
            if ((v5_1 != null) && (v5_1.isRefresh() == 1)) {
                p4.contactAdapter.setList(Boolean.TRUE, kotlin.collections.CollectionsKt.emptyList());
                androidx.recyclerview.widget.RecyclerView v5_5 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) p4.viewBinding());
                if (v5_5 != null) {
                    androidx.recyclerview.widget.RecyclerView v5_6 = v5_5.rvContactList;
                    if (v5_6 != null) {
                        v5_6.setVisibility(8);
                    }
                }
                android.widget.TextView v4_2 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) p4.viewBinding());
                if (v4_2 != null) {
                    android.widget.TextView v4_3 = v4_2.tvNull;
                    if (v4_3 != null) {
                        v4_3.setVisibility(0);
                    }
                }
            }
        } else {
            java.util.List v3_3;
            Boolean v0_4 = p4.contactAdapter;
            java.util.List v3_2 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) p4.viewModel());
            if (v3_2 == null) {
                v3_3 = 0;
            } else {
                v3_3 = Boolean.valueOf(v3_2.isRefresh());
            }
            v0_4.setList(v3_3, p5);
            androidx.recyclerview.widget.RecyclerView v5_8 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) p4.viewBinding());
            if (v5_8 != null) {
                androidx.recyclerview.widget.RecyclerView v5_9 = v5_8.rvContactList;
                if (v5_9 != null) {
                    v5_9.setVisibility(0);
                }
            }
            android.widget.TextView v4_5 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) p4.viewBinding());
            if (v4_5 != null) {
                android.widget.TextView v4_6 = v4_5.tvNull;
                if (v4_6 != null) {
                    v4_6.setVisibility(8);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.skb.SkbCompanyDetailActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.tvLoadMore;
            if (v0_4 != null) {
                int v1_1;
                if (!p1.booleanValue()) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v0_4.setVisibility(v1_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText("企业详情");
        }
        com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v0_5 = this.getToolBarView();
        if (v0_5 != null) {
            v0_5.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v0_1 = this.companyBean;
        if (v0_1 != null) {
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_6 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            com.yunke.aioutbound.view.skb.SkbContactAdapter v2_0 = "—";
            if (v1_6 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_7 = v1_6.tvName;
                if (v1_7 != null) {
                    String v3_1 = v0_1.getName();
                    if (v3_1.length() == 0) {
                        v3_1 = "—";
                    }
                    v1_7.setText(v3_1);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_9 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_9 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_11 = v1_9.tvClueCount;
                if (v1_11 != null) {
                    String v3_2 = v0_1.getClueCount();
                    int v4_3 = new StringBuilder();
                    v4_3.append(v3_2);
                    v4_3.append("条");
                    v1_11.setText(v4_3.toString());
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_13 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_13 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_14 = v1_13.tvLegalPerson;
                if (v1_14 != null) {
                    String v3_5 = v0_1.getLegalPerson();
                    if (v3_5.length() == 0) {
                        v3_5 = "—";
                    }
                    v1_14.setText(v3_5);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_16 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_16 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_17 = v1_16.tvProfession;
                if (v1_17 != null) {
                    String v3_6 = v0_1.getProfession();
                    if (v3_6.length() == 0) {
                        v3_6 = "—";
                    }
                    v1_17.setText(v3_6);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_19 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_19 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_20 = v1_19.tvRegCapital;
                if (v1_20 != null) {
                    String v3_7 = v0_1.getRegisteredCapital();
                    if (v3_7.length() == 0) {
                        v3_7 = "—";
                    }
                    v1_20.setText(v3_7);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_23 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_23 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_24 = v1_23.tvRegAddress;
                if (v1_24 != null) {
                    String v3_8 = v0_1.getRegAddress();
                    if (v3_8.length() == 0) {
                        v3_8 = "—";
                    }
                    v1_24.setText(v3_8);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_26 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_26 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_27 = v1_26.tvCreationTime;
                if (v1_27 != null) {
                    String v3_0 = v0_1.getCreationTime();
                    if (v3_0.length() != 0) {
                        v2_0 = v3_0;
                    }
                    v1_27.setText(v2_0);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_1 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
            if (v1_1 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_2 = v1_1.rvContactList;
                if (v1_2 != null) {
                    v1_2.setAdapter(this.contactAdapter);
                }
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v1_4 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) this.viewModel());
            if (v1_4 != null) {
                com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v0_2 = v0_1.getId();
                v0_2.getClass();
                v1_4.c = v0_2;
            }
            com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel v0_4 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) this.viewModel());
            if (v0_4 != null) {
                v0_4.loadData(this.getContext());
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v0_2;
        int v0_1 = this.getIntent().getSerializableExtra("skbCompanyBean");
        if (!(v0_1 instanceof com.yunke.module_api.bean.SkbCompanyBean)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.module_api.bean.SkbCompanyBean) v0_1);
        }
        this.companyBean = v0_2;
        super.onCreate(p3);
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivitySkbCompanyDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvLoadMore;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new t01(this, 17));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(9, new sa4(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.skb.SkbCompanyDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(9, new sa4(this, 1)));
            }
        }
        return;
    }
}
