package com.yunke.aioutbound.view.clue;
public final class ClueListFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements com.yunke.lib_common.listener.OnItemClickListener {
    public int a;
    public final com.yunke.aioutbound.view.clue.ClueListAdapter b;
    public final com.yunke.aioutbound.view.clue.ClueContactAdapter c;

    public ClueListFragment()
    {
        this.b = new com.yunke.aioutbound.view.clue.ClueListAdapter(this, new uh0(this, 9), new th0(this, 5), new th0(this, 0));
        this.c = new com.yunke.aioutbound.view.clue.ClueContactAdapter(new cs2(this, 6), new uh0(this, 0), new th0(this, 1), new th0(this, 2));
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return this.b;
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        super.initData();
        com.scwang.smart.refresh.layout.SmartRefreshLayout v1_2 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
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
        com.yunke.aioutbound.view.clue.ClueListViewModel v0_1 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.loadData(this.getMContext());
        }
        return;
    }

    public final void n()
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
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
        com.yunke.aioutbound.databinding.FragmentClueListBinding v0_1 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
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
        ((com.yunke.module_api.bean.JingCompanyBean) p3).getClass();
        if (!this.b.f) {
            android.content.Context v0_1 = this.getMContext();
            android.os.Bundle v1_4 = new android.os.Bundle();
            v1_4.putString("id", ((com.yunke.module_api.bean.JingCompanyBean) p3).getId());
            ee.z(v0_1, "/App/ClueDetailActivity", v1_4, v0_1);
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
        com.yunke.aioutbound.view.skb.SkbSelectCountPopup v0_1 = new com.yunke.aioutbound.view.skb.SkbSelectCountPopup(this.getMContext(), new uh0(this, 8));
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
        this.a = p10;
        com.yunke.aioutbound.databinding.FragmentClueListBinding v0_6 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_6 != null) {
            v0_6.h = p10;
            if (p10 != null) {
                v0_6.j = 1;
            } else {
                v0_6.i = 1;
            }
            v0_6.b();
        }
        com.yunke.aioutbound.databinding.FragmentClueListBinding v0_1;
        com.yunke.aioutbound.view.clue.ClueContactAdapter v2 = this.c;
        com.yunke.aioutbound.view.clue.ClueListAdapter v3 = this.b;
        if (this.a != 0) {
            v0_1 = v2;
        } else {
            v0_1 = v3;
        }
        if (v0_1.b()) {
            this.o();
        }
        com.yunke.aioutbound.databinding.FragmentClueListBinding v0_5 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_5 != null) {
            int v4_1 = fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color);
            int v5_2 = android.graphics.Color.parseColor("#999999");
            if (p10 != null) {
                v0_5.tvTabContact.setTextColor(v4_1);
                v0_5.tvTabContact.setTypeface(0, 1);
                v0_5.indicatorContact.setVisibility(0);
                v0_5.tvTabClue.setTextColor(v5_2);
                v0_5.tvTabClue.setTypeface(0, 0);
                v0_5.indicatorClue.setVisibility(8);
                v0_5.searchBar.setVisibility(8);
                v0_5.tvNull.setText("暂无联系人数据");
            } else {
                v0_5.tvTabClue.setTextColor(v4_1);
                v0_5.tvTabClue.setTypeface(0, 1);
                v0_5.indicatorClue.setVisibility(0);
                v0_5.tvTabContact.setTextColor(v5_2);
                v0_5.tvTabContact.setTypeface(0, 0);
                v0_5.indicatorContact.setVisibility(8);
                v0_5.searchBar.setVisibility(0);
                v0_5.tvNull.setText("暂无线索数据");
            }
            v0_5.tvNull.setVisibility(8);
            androidx.recyclerview.widget.RecyclerView v10_19 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
            if (v10_19 != null) {
                androidx.recyclerview.widget.RecyclerView v10_20 = v10_19.recyclerView;
                if (this.a != 0) {
                    v10_20.setAdapter(v2);
                    return;
                } else {
                    v10_20.setAdapter(v3);
                    return;
                }
            }
        }
        return;
    }

    public final void setListener()
    {
        super.setListener();
        android.widget.TextView v0_7 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_7 != null) {
            android.widget.TextView v0_9 = v0_7.tvTabClue;
            if (v0_9 != null) {
                v0_9.setOnClickListener(new vh0(this, 0));
            }
        }
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTabContact;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new vh0(this, 1));
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.etSearch;
            if (v0_6 != null) {
                v0_6.addTextChangedListener(new a9(this, 2));
            }
        }
        vh0 v2_5;
        android.widget.TextView v0_8 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        vh0 v2_4 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        android.widget.TextView v3 = 0;
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = v2_4.ivSort;
        }
        vh0 v2_8;
        v0_8.setOnClickListener(v2_5, new g70(15));
        vh0 v2_7 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v2_7 == null) {
            v2_8 = 0;
        } else {
            v2_8 = v2_7.ivFilter;
        }
        v0_8.setOnClickListener(v2_8, new th0(this, 3));
        vh0 v2_10 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v2_10 != null) {
            v3 = v2_10.tvCreateTask;
        }
        v0_8.setOnClickListener(v3, new th0(this, 4));
        android.widget.TextView v0_11 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_11 != null) {
            android.widget.TextView v0_12 = v0_11.cbAllSelect;
            if (v0_12 != null) {
                v0_12.setOnClickListener(new vh0(this, 2));
            }
        }
        android.widget.TextView v0_14 = ((com.yunke.aioutbound.databinding.FragmentClueListBinding) this.viewBinding());
        if (v0_14 != null) {
            android.widget.TextView v0_15 = v0_14.tvSelectedCount;
            if (v0_15 != null) {
                v0_15.setOnClickListener(new vh0(this, 3));
            }
        }
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new z(10, new uh0(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.e;
            if (v0_2 != null) {
                v0_2.observe(this, new z(10, new uh0(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.b;
            if (v0_7 != null) {
                v0_7.observe(this, new z(10, new uh0(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.f;
            if (v0_10 != null) {
                v0_10.observe(this, new z(10, new uh0(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.c;
            if (v0_13 != null) {
                v0_13.observe(this, new z(10, new uh0(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_16 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_16 != null) {
            androidx.lifecycle.MutableLiveData v0_17 = v0_16.g;
            if (v0_17 != null) {
                v0_17.observe(this, new z(10, new uh0(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_19 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_19 != null) {
            androidx.lifecycle.MutableLiveData v0_20 = v0_19.d;
            if (v0_20 != null) {
                v0_20.observe(this, new z(10, new t70(5)));
            }
        }
        return;
    }
}
