package com.yunke.aioutbound.view.clue;
public final class JingFollowFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements al1 {
    public final com.yunke.aioutbound.view.clue.ClueFollowContactAdapter a;

    public JingFollowFragment()
    {
        this.a = new com.yunke.aioutbound.view.clue.ClueFollowContactAdapter(new cs1(this, 23), new iz1(this, 0), new hz1(this, 1));
        return;
    }

    public final void a()
    {
        com.yunke.aioutbound.view.clue.ClueFilterDialog v0_1 = new com.yunke.aioutbound.view.clue.ClueFilterDialog(this.getMContext(), 1);
        v0_1.b = new iz1(this, 1);
        v0_1.e();
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return this.a;
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        super.initData();
        hz1 v0_6 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v0_6 != null) {
            hz1 v0_7 = v0_6.refreshLayout;
            if (v0_7 != null) {
                v0_7.setEnableLoadMore(0);
            }
        }
        hz1 v0_1 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        com.yunke.aioutbound.view.clue.ClueFollowContactAdapter v2 = this.a;
        if (v0_1 != null) {
            hz1 v0_2 = v0_1.recyclerView;
            if (v0_2 != null) {
                v0_2.setAdapter(v2);
            }
        }
        v2.e = new hz1(this, 0);
        return;
    }

    public final void loadData()
    {
        com.yunke.aioutbound.view.clue.ClueListViewModel v1_2 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v1_2 != null) {
            v1_2.h = 1;
            v1_2.j = 1;
            v1_2.b();
        }
        return;
    }

    public final void n()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v0_2 != 0) {
            String v1_4 = this.a;
            if (!v1_4.f) {
                v1_4.c();
            }
            int v4_2;
            v0_2.bottomBar.setVisibility(0);
            v0_2.cbAllSelect.setChecked(0);
            int v0_1 = v0_2.tvSelectedCount;
            String v1_1 = v1_4.g.size();
            StringBuilder v2_2 = new StringBuilder("已选(");
            v2_2.append(v1_1);
            v2_2.append(")");
            v0_1.setText(v2_2.toString());
            int v4_1 = this.getActivity();
            if (!(v4_1 instanceof com.yunke.aioutbound.view.clue.ClueFollowActivity)) {
                v4_2 = 0;
            } else {
                v4_2 = ((com.yunke.aioutbound.view.clue.ClueFollowActivity) v4_1);
            }
            if (v4_2 != 0) {
                v4_2.onSelectionBarChanged(1);
            }
        }
        return;
    }

    public final void o()
    {
        int v0_3 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v0_3 != 0) {
            int v1_0 = this.a;
            if (v1_0.f) {
                v1_0.c();
            }
            int v3_2;
            v0_3.bottomBar.setVisibility(8);
            int v3_1 = this.getActivity();
            if (!(v3_1 instanceof com.yunke.aioutbound.view.clue.ClueFollowActivity)) {
                v3_2 = 0;
            } else {
                v3_2 = ((com.yunke.aioutbound.view.clue.ClueFollowActivity) v3_1);
            }
            if (v3_2 != 0) {
                v3_2.onSelectionBarChanged(0);
            }
        }
        return;
    }

    public final void onPause()
    {
        int v0_1;
        super.onPause();
        int v0_0 = this.getActivity();
        if (!(v0_0 instanceof com.yunke.aioutbound.view.clue.ClueFollowActivity)) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.aioutbound.view.clue.ClueFollowActivity) v0_0);
        }
        if (v0_1 != 0) {
            v0_1.clearActiveChannelFragment(this);
        }
        return;
    }

    public final void onResume()
    {
        super.onResume();
        int v0 = 1;
        this.setVisibleToUser(1);
        this.onLoadData2();
        int v1_4 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v1_4 == 0) {
            v0 = 0;
        } else {
            int v1_5 = v1_4.bottomBar;
            if ((v1_5 == 0) || (v1_5.getVisibility() != 0)) {
            }
        }
        int v1_2;
        int v1_1 = this.getActivity();
        if (!(v1_1 instanceof com.yunke.aioutbound.view.clue.ClueFollowActivity)) {
            v1_2 = 0;
        } else {
            v1_2 = ((com.yunke.aioutbound.view.clue.ClueFollowActivity) v1_1);
        }
        if (v1_2 != 0) {
            v1_2.setActiveChannelFragment(this);
            v1_2.onSelectionBarChanged(v0);
        }
        return;
    }

    public final void setListener()
    {
        hz1 v1_6;
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        hz1 v1_5 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.cbAllSelect;
        }
        v0.setOnClickListener(v1_6, new hz1(this, 2));
        hz1 v1_1 = ((com.yunke.aioutbound.databinding.FragmentClueFollowBinding) this.viewBinding());
        if (v1_1 != null) {
            v2 = v1_1.tvCreateTask;
        }
        v0.setOnClickListener(v2, new hz1(this, 3));
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.b;
            if (v0_5 != null) {
                v0_5.observe(this, new z(28, new iz1(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.clue.ClueListViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.f;
            if (v0_2 != null) {
                v0_2.observe(this, new z(28, new iz1(this, 3)));
            }
        }
        return;
    }
}
