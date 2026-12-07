package com.yunke.aioutbound.view.main.customer;
public final class CustomerFragment extends com.yunke.module_base.view.fragment.BaseListFragment implements com.yunke.lib_common.listener.OnItemClickListener {
    public final kotlin.Lazy a;
    public final kotlin.Lazy b;
    public java.util.HashMap c;
    public c62 d;
    public boolean e;
    public long f;
    public final cs1 g;
    public final fs2 h;
    public am4 i;

    public CustomerFragment()
    {
        this.a = kotlin.LazyKt.lazy(new g70(18));
        this.b = kotlin.LazyKt.lazy(new ew0(this, 0));
        this.c = new java.util.HashMap();
        this.d = c62.a;
        this.g = new cs1(this, 12);
        this.h = new fs2(this, 11);
        return;
    }

    public static final void n(com.yunke.aioutbound.view.main.customer.CustomerFragment p3, int p4, com.yunke.module_api.bean.CustomerListBean p5)
    {
        if ((p4 >= null) && (p4 < p3.p().getList().size())) {
            int v5_8;
            int v1 = 1;
            ((com.yunke.module_api.bean.CustomerListBean) p3.p().getList().get(p4)).setCheck((p5.isCheck() ^ 1));
            p3.p().notifyItemChanged(p4);
            android.widget.CheckBox v4_3 = ((Iterable) p3.p().getList());
            if ((!(v4_3 instanceof java.util.Collection)) || (!((java.util.Collection) v4_3).isEmpty())) {
                android.widget.CheckBox v4_4 = v4_3.iterator();
                v5_8 = 0;
                while (v4_4.hasNext()) {
                    if (((com.yunke.module_api.bean.CustomerListBean) v4_4.next()).isCheck()) {
                        v5_8++;
                        if (v5_8 < 0) {
                            kotlin.collections.CollectionsKt.throwCountOverflow();
                        }
                    }
                    return;
                }
            } else {
                v5_8 = 0;
            }
            if (v5_8 != p3.p().getList().size()) {
                v1 = 0;
            }
            p3.e = v1;
            android.widget.CheckBox v4_9 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) p3.viewBinding());
            if (v4_9 != null) {
                android.widget.CheckBox v4_10 = v4_9.cbSelect;
                if (v4_10 != null) {
                    v4_10.setChecked(p3.e);
                }
            }
            p3.t(v5_8);
        }
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.customer.CustomerAdapter(this);
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        super.initData();
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_10 = v0_4.refreshLayout;
            if (v0_10 != null) {
                v0_10.setEnableLoadMore(0);
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_1 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_1 != null) {
            androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.recyclerView;
            if (v0_2 != null) {
                int v1_1 = new com.yunke.module_base.view.adapter.CeilingItemDecoration(this.getMContext());
                v1_1.setItemHeaderColor(com.yunke.lib_common.R$color.color_F8F8F9);
                v1_1.setTextColor(com.yunke.lib_common.R$color.app_title_color_64);
                v1_1.setItemHeaderHeight(1103101952);
                v1_1.setTextPaddingLeft(1084227584);
                v1_1.setFirstVisibleItemPosition(4);
                v0_2.addItemDecoration(v1_1);
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        ((com.yunke.aioutbound.view.main.customer.SideAdapter) v0_5.getValue()).setOnItemClickListener(this.g);
        int v1_5 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_5 != 0) {
            int v1_6 = v1_5.sideRv;
            if (v1_6 != 0) {
                v1_6.setAdapter(((com.yunke.aioutbound.view.main.customer.SideAdapter) v0_5.getValue()));
            }
        }
        int v3_0;
        androidx.recyclerview.widget.RecyclerView v0_9 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_9 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v0_9.tvTitle;
        }
        String v4 = this.getString(com.yunke.lib_common.R$string.customer);
        v4.getClass();
        String v5 = this.getString(com.yunke.lib_common.R$string.customer_short);
        v5.getClass();
        com.yunke.lib_common.util.StringUtil.INSTANCE.setTextStyle(v3_0, v4, v5, fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color), fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_title_color));
        androidx.recyclerview.widget.RecyclerView v0_17 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_17 != null) {
            androidx.recyclerview.widget.RecyclerView v0_18 = v0_17.searchView;
            if (v0_18 != null) {
                androidx.recyclerview.widget.RecyclerView v0_19 = v0_18.rootView;
                if (v0_19 != null) {
                    v0_19.setBackground(this.getMContext().getDrawable(co3.shape_search_bg_withe));
                }
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_21 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_21 != null) {
            androidx.recyclerview.widget.RecyclerView v0_22 = v0_21.editRv;
            if (v0_22 != null) {
                v0_22.setAdapter(this.p());
            }
        }
        androidx.recyclerview.widget.RecyclerView v8_3 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v8_3 != null) {
            androidx.recyclerview.widget.RecyclerView v8_1 = v8_3.editRv;
            if (v8_1 != null) {
                v8_1.setAnimation(0);
            }
        }
        return;
    }

    public final void loadData()
    {
        com.yunke.aioutbound.view.main.customer.CustomerViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_1 != null) {
            android.content.Context v2_2 = this.getMContext();
            v2_2.getClass();
            v0_1.setContext(v2_2);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getDefault(), 0, new xx0(v0_1, 0), 2, 0);
            v0_1.p.clear();
            v0_1.f();
        }
        com.yunke.aioutbound.view.main.customer.CustomerViewModel v0_3 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_3 != null) {
            android.content.Context v2_1 = this.getMContext();
            v2_1.getClass();
            v0_3.setContext(v2_1);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new px0(v0_3, v2_1, 0), 2, 0);
        }
        com.yunke.aioutbound.view.main.customer.CustomerViewModel v0_5 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.e(this.getMContext(), 0);
        }
        return;
    }

    public final boolean o()
    {
        android.widget.TextView v0_0 = this.i;
        if ((v0_0 == null) || (v0_0.isShowing() != 1)) {
            return 0;
        } else {
            android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v0_1 != null) {
                android.widget.TextView v0_2 = v0_1.tvSort;
                if (v0_2 != null) {
                    v0_2.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                }
            }
            am4 v4_1 = this.i;
            if (v4_1 != null) {
                v4_1.dismiss();
            }
            return 1;
        }
    }

    public final void onItemClick(android.view.View p2, int p3, Object p4)
    {
        p2.getClass();
        ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getClass();
        if (!this.o()) {
            android.os.Bundle v2_17 = p2.getId();
            String v0 = 0;
            if (v2_17 != jo3.ibCall) {
                if (v2_17 != jo3.ibAddWx) {
                    if (v2_17 != jo3.ibWhatsApp) {
                        if (v2_17 == jo3.rootView) {
                            android.os.Bundle v2_8 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                            if (v2_8 != null) {
                                android.os.Bundle v2_9 = v2_8.getCellPhone();
                                if ((v2_9 != null) && (v2_9.length() > 0)) {
                                    android.content.Context v1_5 = this.getMContext();
                                    android.os.Bundle v2_19 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                                    if (v2_19 != null) {
                                        v0 = v2_19.getCellPhone();
                                    }
                                    v1_5.getClass();
                                    a75.n(v1_5, v0);
                                    return;
                                }
                            }
                            android.os.Bundle v2_12;
                            android.os.Bundle v2_11 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomerTop();
                            if (v2_11 == null) {
                                v2_12 = 0;
                            } else {
                                v2_12 = v2_11.getContent();
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_12, this.getString(com.yunke.lib_common.R$string.enterprise_high_seas_customers))) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_12, this.getString(com.yunke.lib_common.R$string.communication_stage))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_12, this.getString(com.yunke.lib_common.R$string.outbound_clue))) {
                                        android.content.Context v1_2 = this.getMContext();
                                        android.os.Bundle v2_15 = new android.os.Bundle();
                                        String v3_14 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomerTop();
                                        if (v3_14 != null) {
                                            v0 = v3_14.getContent();
                                        }
                                        v2_15.putString("title", v0);
                                        ee.z(v1_2, "/App/CustomerListActivity", v2_15, v1_2);
                                    } else {
                                        ee.z(this.getMContext(), "/App/ClueFollowActivity", 0, this.getMContext());
                                        return;
                                    }
                                }
                            } else {
                                ee.z(this.getMContext(), "/App/SeaActivity", 0, this.getMContext());
                                return;
                            }
                        }
                    } else {
                        android.os.Bundle v2_21;
                        android.os.Bundle v2_20 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                        if (v2_20 == null) {
                            v2_21 = "";
                        } else {
                            v2_21 = v2_20.getCellPhone();
                            if (v2_21 == null) {
                            }
                        }
                        android.os.Bundle v2_22 = kotlin.text.StringsKt.P(v2_21, " ", "");
                        if (v2_22.length() > 0) {
                            r05.a(this.getMContext(), v2_22);
                            return;
                        }
                    }
                } else {
                    if (((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer() != null) {
                        android.os.Bundle v2_2 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                        v2_2.getClass();
                        this.s(v2_2);
                        return;
                    }
                }
            } else {
                android.os.Bundle v2_4;
                android.os.Bundle v2_3 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                if (v2_3 == null) {
                    v2_4 = 0;
                } else {
                    v2_4 = v2_3.getCellPhone();
                }
                if ((v2_4 != null) && (v2_4.length() != 0)) {
                    android.os.Bundle v2_7 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
                    if (v2_7 != null) {
                        String v3_3;
                        android.content.Context v1_1 = this.requireContext();
                        v1_1.getClass();
                        String v3_1 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                        if (v3_1 == null) {
                            v3_3 = 0;
                        } else {
                            v3_3 = v3_1.getCellPhone();
                        }
                        v3_3.getClass();
                        com.yunke.module_api.bean.CustomerListBean v4_2 = ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).getCustomer();
                        if (v4_2 != null) {
                            v0 = v4_2.getCustomerName();
                        }
                        v2_7.h(v1_1, v3_3, v0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final com.yunke.aioutbound.view.main.customer.CustomerEditAdapter p()
    {
        return ((com.yunke.aioutbound.view.main.customer.CustomerEditAdapter) this.b.getValue());
    }

    public final void q(int p9)
    {
        if (p9 == 3) {
            ee.z(this.getMContext(), "/App/ClueEntryActivity", 0, this.getMContext());
            return;
        } else {
            if (p9 == 4) {
                ee.z(this.getMContext(), "/App/SkbEntryActivity", 0, this.getMContext());
                return;
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getMContext(), "未知线索渠道", 0, 4, 0);
                return;
            }
        }
    }

    public final void r(c62 p9)
    {
        this.d = p9;
        com.yunke.lib_common.animation.AnimationUtil v9_33 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        int v1_3 = 0;
        if (v9_33 == null) {
            com.yunke.lib_common.animation.AnimationUtil v9_25 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v9_25 != null) {
                com.yunke.lib_common.animation.AnimationUtil v9_28 = v9_25.bottomLayout;
                if ((v9_28 != null) && (v9_28.getVisibility() == 0)) {
                    com.yunke.lib_common.animation.AnimationUtil v9_31 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                    if (v9_31 != null) {
                        com.yunke.lib_common.animation.AnimationUtil v9_32 = v9_31.tvBatch;
                        if (v9_32 != null) {
                            v9_32.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                        }
                    }
                    com.yunke.lib_common.animation.AnimationUtil v9_35 = new com.yunke.lib_common.animation.AnimationUtil();
                    int v2_6 = this.getMContext();
                    int v3_5 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                    if (v3_5 != 0) {
                        v1_3 = v3_5.bottomLayout;
                    }
                    v9_35.startAnimation(v2_6, v1_3, com.yunke.module_base.R$anim.view_out_from_down, new fw0(this));
                }
            }
        } else {
            com.yunke.lib_common.animation.AnimationUtil v9_41 = v9_33.bottomLayout;
            if ((v9_41 == null) || ((v9_41.getVisibility() != 8) || (this.d != c62.c))) {
            } else {
                com.yunke.lib_common.animation.AnimationUtil v9_37 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
                if (v9_37 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_37), kotlinx.coroutines.Dispatchers.getIO(), 0, new ux0(v9_37, 1, 0), 2, 0);
                }
                this.u(1);
                com.yunke.lib_common.animation.AnimationUtil v9_39 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v9_39 != null) {
                    com.yunke.lib_common.animation.AnimationUtil v9_40 = v9_39.tvBatch;
                    if (v9_40 != null) {
                        v9_40.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color));
                    }
                }
                com.yunke.lib_common.animation.AnimationUtil v9_43 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v9_43 != null) {
                    com.yunke.lib_common.animation.AnimationUtil v9_44 = v9_43.tvAll;
                    if (v9_44 != null) {
                        v9_44.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                    }
                }
                com.yunke.lib_common.animation.AnimationUtil v9_46 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v9_46 != null) {
                    com.yunke.lib_common.animation.AnimationUtil v9_47 = v9_46.tvSort;
                    if (v9_47 != null) {
                        v9_47.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                    }
                }
                com.yunke.lib_common.animation.AnimationUtil v9_3 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v9_3 != null) {
                    com.yunke.lib_common.animation.AnimationUtil v9_4 = v9_3.bottomLayout;
                    if (v9_4 != null) {
                        v9_4.setVisibility(0);
                    }
                }
                int v3_2;
                com.yunke.lib_common.animation.AnimationUtil v9_6 = new com.yunke.lib_common.animation.AnimationUtil();
                int v2_2 = this.getMContext();
                int v3_1 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v3_1 == 0) {
                    v3_2 = 0;
                } else {
                    v3_2 = v3_1.bottomLayout;
                }
                v9_6.startAnimation(v2_2, v3_2, com.yunke.module_base.R$anim.view_in_from_down, 0);
            }
        }
        com.yunke.lib_common.animation.AnimationUtil v9_8 = this.d.ordinal();
        if (v9_8 == 1) {
            this.u(1);
            com.yunke.lib_common.animation.AnimationUtil v9_10 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v9_10 != null) {
                com.yunke.lib_common.animation.AnimationUtil v9_12 = v9_10.tvSort;
                if (v9_12 != null) {
                    v9_12.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color));
                }
            }
            com.yunke.lib_common.animation.AnimationUtil v9_14 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v9_14 != null) {
                com.yunke.lib_common.animation.AnimationUtil v9_15 = v9_14.tvAll;
                if (v9_15 != null) {
                    v9_15.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                }
            }
            com.yunke.lib_common.animation.AnimationUtil v9_17 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v9_17 != null) {
                com.yunke.lib_common.animation.AnimationUtil v9_18 = v9_17.tvBatch;
                if (v9_18 != null) {
                    v9_18.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                }
            }
        } else {
            if (v9_8 != 2) {
                com.yunke.lib_common.animation.AnimationUtil v9_20 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v9_20 != null) {
                    com.yunke.lib_common.animation.AnimationUtil v9_21 = v9_20.tvAll;
                    if (v9_21 != null) {
                        v9_21.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.app_theme_color));
                    }
                }
                com.yunke.lib_common.animation.AnimationUtil v9_24 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
                if (v9_24 != null) {
                    com.yunke.lib_common.animation.AnimationUtil v9_26 = v9_24.tvBatch;
                    if (v9_26 != null) {
                        v9_26.setTextColor(fn0.a(this.getMContext(), com.yunke.lib_common.R$color.color_748194));
                        return;
                    }
                }
            }
        }
        return;
    }

    public final void s(com.yunke.module_api.bean.CustomerListBean p4)
    {
        android.content.Context v3_1 = this.getMContext();
        String v0 = p4.getCustomerName();
        String v1 = "";
        if (v0 == null) {
            v0 = "";
        }
        com.yunke.module_api.bean.HangupTaskConfigBean v4_4 = p4.getCellPhone();
        if (v4_4 != null) {
            v1 = v4_4;
        }
        v3_1.getClass();
        com.yunke.module_api.bean.HangupTaskConfigBean v4_3 = tm2.o(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
        if (v4_3 != null) {
            p35.a(v3_1, v0, v1, v4_3);
        }
        return;
    }

    public final void setListener()
    {
        dw0 v1_21;
        super.setListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        dw0 v1_10 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        androidx.constraintlayout.widget.ConstraintLayout v2_0 = 0;
        if (v1_10 == null) {
            v1_21 = 0;
        } else {
            v1_21 = v1_10.ibAdd;
        }
        dw0 v1_2;
        v0_0.setOnTouchListener(v1_21, new ew0(this, 1));
        dw0 v1_1 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvAll;
        }
        dw0 v1_5;
        v0_0.setOnClickListener(v1_2, new ew0(this, 2));
        dw0 v1_4 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_4 == null) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.tvSort;
        }
        dw0 v1_9;
        v0_0.setOnClickListener(v1_5, new ew0(this, 3));
        dw0 v1_8 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.tvBatch;
        }
        dw0 v1_13;
        v0_0.setOnClickListener(v1_9, new ew0(this, 4));
        dw0 v1_12 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_12 == null) {
            v1_13 = 0;
        } else {
            v1_13 = v1_12.cbSelect;
        }
        dw0 v1_16;
        v0_0.setOnTouchListener(v1_13, new ew0(this, 5));
        dw0 v1_15 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_15 == null) {
            v1_16 = 0;
        } else {
            v1_16 = v1_15.btAddTask;
        }
        v0_0.setOnTouchListener(v1_16, new ew0(this, 6));
        dw0 v1_18 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_18 != null) {
            dw0 v1_19 = v1_18.searchView;
            if (v1_19 != null) {
                dw0 v1_20 = v1_19.etSearch;
                if (v1_20 != null) {
                    v1_20.addTextChangedListener(new a9(this, 6));
                }
            }
        }
        dw0 v1_23 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v1_23 != null) {
            dw0 v1_24 = v1_23.clueExpandCard;
            if (v1_24 != null) {
                v2_0 = v1_24.getRoot();
            }
        }
        v0_0.setOnClickListener(v2_0, new ew0(this, 7));
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_check_account").observe(this, new z(16, new dw0(this, 1)));
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_14 = v0_6.f;
            if (v0_14 != null) {
                v0_14.observe(this, new z(16, new dw0(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.g;
            if (v0_2 != null) {
                v0_2.observe(this, new z(16, new dw0(this, 3)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.i;
            if (v0_7 != null) {
                v0_7.observe(this, new z(16, new dw0(this, 4)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.h;
            if (v0_10 != null) {
                v0_10.observe(this, new z(16, new dw0(this, 5)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_12 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_12 != null) {
            androidx.lifecycle.MutableLiveData v0_13 = v0_12.j;
            if (v0_13 != null) {
                v0_13.observe(this, new z(16, new dw0(this, 6)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_15 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_15.with("event_broadcast_delete_customer").observe(this, new z(16, new dw0(this, 7)));
        v0_15.with("event_broadcast_add_customer").observe(this, new z(16, new dw0(this, 8)));
        androidx.lifecycle.MutableLiveData v0_18 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_18 != null) {
            androidx.lifecycle.MutableLiveData v0_19 = v0_18.l;
            if (v0_19 != null) {
                v0_19.observe(this, new z(16, new dw0(this, 9)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_21 = ((com.yunke.aioutbound.view.main.customer.CustomerViewModel) this.viewModel());
        if (v0_21 != null) {
            androidx.lifecycle.MutableLiveData v0_22 = v0_21.m;
            if (v0_22 != null) {
                v0_22.observe(this, new z(16, new dw0(this, 10)));
            }
        }
        return;
    }

    public final void t(int p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvCount;
            if (v0_2 != null) {
                android.content.Context v2 = this.getMContext();
                android.text.SpannableString v5_1 = this.getString(com.yunke.lib_common.R$string.select_count, new Object[] {String.valueOf(p6)}));
                v5_1.getClass();
                v0_2.setText(com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextStyle(v2, v5_1, String.valueOf(p6)));
            }
        }
        return;
    }

    public final void u(boolean p3)
    {
        if (p3 == null) {
            androidx.recyclerview.widget.RecyclerView v3_17 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v3_17 != null) {
                androidx.recyclerview.widget.RecyclerView v3_18 = v3_17.recyclerView;
                if (v3_18 != null) {
                    v3_18.setVisibility(0);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v3_2 != null) {
                androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.sideRv;
                if (v3_3 != null) {
                    v3_3.setVisibility(0);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_5 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v3_5 != null) {
                androidx.recyclerview.widget.RecyclerView v3_6 = v3_5.editRv;
                if (v3_6 != null) {
                    v3_6.setVisibility(8);
                }
            }
            android.widget.ImageView v2_2 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v2_2 != null) {
                android.widget.ImageView v2_3 = v2_2.ibAdd;
                if (v2_3 != null) {
                    v2_3.setVisibility(0);
                }
            }
        } else {
            androidx.recyclerview.widget.RecyclerView v3_8 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v3_8 != null) {
                androidx.recyclerview.widget.RecyclerView v3_9 = v3_8.recyclerView;
                if (v3_9 != null) {
                    v3_9.setVisibility(8);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_12 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v3_12 != null) {
                androidx.recyclerview.widget.RecyclerView v3_13 = v3_12.sideRv;
                if (v3_13 != null) {
                    v3_13.setVisibility(8);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_15 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v3_15 != null) {
                androidx.recyclerview.widget.RecyclerView v3_16 = v3_15.editRv;
                if (v3_16 != null) {
                    v3_16.setVisibility(0);
                }
            }
            android.widget.ImageView v2_5 = ((com.yunke.aioutbound.databinding.FragmentCustomerBinding) this.viewBinding());
            if (v2_5 != null) {
                android.widget.ImageView v2_6 = v2_5.ibAdd;
                if (v2_6 != null) {
                    v2_6.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }
}
