package com.yunke.aioutbound.view.skb;
public final class SkbListFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements com.yunke.lib_common.listener.OnItemClickListener {
    public int a;
    public final com.yunke.aioutbound.view.skb.SkbListAdapter b;
    public final com.yunke.aioutbound.view.skb.SkbContactAdapter c;

    public SkbListFragment()
    {
        this.b = new com.yunke.aioutbound.view.skb.SkbListAdapter(this, new hb4(this, 3), new ib4(this, 0), new ib4(this, 1));
        this.c = new com.yunke.aioutbound.view.skb.SkbContactAdapter(new cs2(this, 29), new hb4(this, 4), new ib4(this, 2), new ib4(this, 3));
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return this.b;
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        super.initData();
        com.scwang.smart.refresh.layout.SmartRefreshLayout v1_2 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v1_2 != null) {
            com.scwang.smart.refresh.layout.SmartRefreshLayout v1_3 = v1_2.refreshLayout;
            if (v1_3 != null) {
                v1_3.setEnableLoadMore(0);
            }
        }
        return;
    }

    public final void loadData()
    {
        com.yunke.aioutbound.view.skb.SkbListViewModel v0_1 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.loadData(this.getMContext());
        }
        return;
    }

    public final void n()
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_2 != null) {
            String v3_5;
            if (this.a != 0) {
                v3_5 = this.c;
            } else {
                v3_5 = this.b;
            }
            if (!v3_5.b()) {
                v3_5.c();
            }
            v0_2.bottomBar.setVisibility(0);
            v0_2.cbAllSelect.setVisibility(0);
            v0_2.cbAllSelect.setChecked(0);
            android.widget.TextView v0_1 = v0_2.tvSelectedCount;
            String v3_2 = v3_5.a().size();
            StringBuilder v1_4 = new StringBuilder("已选(");
            v1_4.append(v3_2);
            v1_4.append(")");
            v0_1.setText(v1_4.toString());
            return;
        } else {
            return;
        }
    }

    public final void o()
    {
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_1 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.CheckBox v2_2;
            if (this.a != 0) {
                v2_2 = this.c;
            } else {
                v2_2 = this.b;
            }
            v2_2.c();
            v0_1.bottomBar.setVisibility(8);
            v0_1.cbAllSelect.setVisibility(8);
            return;
        } else {
            return;
        }
    }

    public final void onItemClick(android.view.View p1, int p2, Object p3)
    {
        p1.getClass();
        ((com.yunke.module_api.bean.SkbCompanyBean) p3).getClass();
        if (!this.b.f) {
            android.content.Context v0_1 = this.getMContext();
            android.os.Bundle v1_4 = new android.os.Bundle();
            v1_4.putSerializable("skbCompanyBean", ((com.yunke.module_api.bean.SkbCompanyBean) p3));
            ee.z(v0_1, "/App/SkbCompanyDetailActivity", v1_4, v0_1);
            return;
        } else {
            return;
        }
    }

    public final void onResume()
    {
        super.onResume();
        this.setVisibleToUser(1);
        this.onLoadData2();
        return;
    }

    public final void p()
    {
        com.yunke.aioutbound.view.skb.SkbSelectCountPopup v0_1 = new com.yunke.aioutbound.view.skb.SkbSelectCountPopup(this.getMContext(), new hb4(this, 5));
        this.getMContext();
        pd3 v4_1 = new pd3;
        v4_1();
        int v1_0 = Boolean.TRUE;
        v4_1.a = v1_0;
        v4_1.b = 0;
        v4_1.h = 0;
        v4_1.c = Boolean.FALSE;
        v4_1.d = v1_0;
        v4_1.e = 1;
        v4_1.f = 1;
        v4_1.g = 0;
        v0_1.a = v4_1;
        v0_1.n();
        return;
    }

    public final void q(int p10)
    {
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_10;
        com.yunke.aioutbound.view.skb.SkbContactAdapter v1 = this.c;
        com.yunke.aioutbound.view.skb.SkbListAdapter v2 = this.b;
        if (this.a != 0) {
            v0_10 = v1;
        } else {
            v0_10 = v2;
        }
        if (v0_10.b()) {
            com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_1;
            if (this.a != 0) {
                v0_1 = v1;
            } else {
                v0_1 = v2;
            }
            v0_1.c();
        }
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_3 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_3 != null) {
            com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_4 = v0_3.bottomBar;
            if (v0_4 != null) {
                v0_4.setVisibility(8);
            }
        }
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_6 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_6 != null) {
            com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_7 = v0_6.cbAllSelect;
            if (v0_7 != null) {
                v0_7.setVisibility(8);
            }
        }
        this.a = p10;
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_9 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_9 != null) {
            v0_9.i = p10;
            v0_9.n = 0;
            v0_9.m = 0;
            if (p10 != null) {
                v0_9.k = 1;
            } else {
                v0_9.j = 1;
            }
            v0_9.b();
        }
        com.yunke.aioutbound.databinding.FragmentSkbListBinding v0_12 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_12 != null) {
            v0_12.ivFilter.setImageResource(ep3.ic_clue_shai);
            int v6_2 = v0_12.etSearch.getText();
            if (v6_2 != 0) {
                v6_2.clear();
            }
            int v6_4 = fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color);
            int v7_3 = android.graphics.Color.parseColor("#999999");
            if (p10 != null) {
                v0_12.tvTabContact.setTextColor(v6_4);
                v0_12.tvTabContact.setTypeface(0, 1);
                v0_12.indicatorContact.setVisibility(0);
                v0_12.tvTabClue.setTextColor(v7_3);
                v0_12.tvTabClue.setTypeface(0, 0);
                v0_12.indicatorClue.setVisibility(8);
                v0_12.searchBar.setVisibility(8);
                v0_12.tvNull.setText("暂无联系人数据");
            } else {
                v0_12.tvTabClue.setTextColor(v6_4);
                v0_12.tvTabClue.setTypeface(0, 1);
                v0_12.indicatorClue.setVisibility(0);
                v0_12.tvTabContact.setTextColor(v7_3);
                v0_12.tvTabContact.setTypeface(0, 0);
                v0_12.indicatorContact.setVisibility(8);
                v0_12.searchBar.setVisibility(0);
                v0_12.tvContactTotal.setVisibility(8);
                v0_12.tvNull.setText("暂无线索数据");
            }
            v0_12.tvNull.setVisibility(8);
            androidx.recyclerview.widget.RecyclerView v10_3 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
            if (v10_3 != null) {
                androidx.recyclerview.widget.RecyclerView v10_4 = v10_3.recyclerView;
                if (this.a != 0) {
                    v10_4.setAdapter(v1);
                    return;
                } else {
                    v10_4.setAdapter(v2);
                    return;
                }
            }
        }
        return;
    }

    public final void setListener()
    {
        super.setListener();
        android.widget.TextView v0_7 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_7 != null) {
            android.widget.TextView v0_9 = v0_7.tvTabClue;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new gb4(this, 0));
            }
        }
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTabContact;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new gb4(this, 1));
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.etSearch;
            if (v0_6 != null) {
                v0_6.addTextChangedListener(new a9(this, 18));
            }
        }
        gb4 v1_6;
        android.widget.TextView v0_8 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        gb4 v1_5 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        int v2_2 = 0;
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.ivFilter;
        }
        v0_8.setOnClickListener(v1_6, new ib4(this, 5));
        gb4 v1_8 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v1_8 != null) {
            v2_2 = v1_8.tvCreateTask;
        }
        v0_8.setOnClickListener(v2_2, new ib4(this, 6));
        android.widget.TextView v0_11 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_11 != null) {
            android.widget.TextView v0_12 = v0_11.cbAllSelect;
            if (v0_12 != null) {
                v0_12.setOnClickListener(new gb4(this, 2));
            }
        }
        android.widget.TextView v0_14 = ((com.yunke.aioutbound.databinding.FragmentSkbListBinding) this.viewBinding());
        if (v0_14 != null) {
            android.widget.TextView v0_15 = v0_14.tvSelectedCount;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new gb4(this, 3));
            }
        }
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new k04(11, new hb4(this, 7)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.d;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(11, new hb4(this, 8)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.b;
            if (v0_7 != null) {
                v0_7.observe(this, new k04(11, new hb4(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.c;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(11, new hb4(this, 10)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new k04(11, new hb4(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.f;
            if (v0_17 != null) {
                v0_17.observe(this, new k04(11, new hb4(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.aioutbound.view.skb.SkbListViewModel) this.viewModel());
        if (v0_19 != null) {
            androidx.lifecycle.MutableLiveData v0_20 = v0_19.g;
            if (v0_20 != null) {
                v0_20.observe(this, new k04(11, new hb4(this, 2)));
            }
        }
        return;
    }
}
