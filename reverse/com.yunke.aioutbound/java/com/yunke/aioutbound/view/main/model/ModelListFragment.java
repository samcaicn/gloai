package com.yunke.aioutbound.view.main.model;
public final class ModelListFragment extends com.yunke.module_base.view.fragment.BaseListFragment {
    public final kotlin.Lazy a;

    public ModelListFragment()
    {
        this.a = kotlin.LazyKt.lazy(new ef2(this, 2));
        return;
    }

    public final com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.model.ModelListAdapter(new cn2(this));
    }

    public final androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentModelListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public final com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentModelListBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public final void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.main.model.ModelListViewModel v0_2 = this.getRefreshLayout();
        if (v0_2 != null) {
            v0_2.setEnableLoadMore(0);
        }
        com.yunke.aioutbound.view.main.model.ModelListViewModel v0_0 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getMContext(), 1084227584);
        android.content.Context v2_0 = this.getRecyclerView();
        if (v2_0 != null) {
            ee.x(v0_0, 0, v0_0, 0, v2_0);
        }
        com.yunke.aioutbound.view.main.model.ModelListViewModel v0_1 = this.getRecyclerView();
        if (v0_1 != null) {
            v0_1.setItemAnimator(0);
        }
        com.yunke.aioutbound.view.main.model.ModelListViewModel v0_4 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) this.viewModel());
        if (v0_4 != null) {
            android.content.Context v2_1 = this.getMContext();
            int v9_1 = this.n();
            v2_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new mn2(v0_4, v2_1, v9_1, 0), 2, 0);
        }
        return;
    }

    public final void loadData()
    {
        return;
    }

    public final int n()
    {
        return ((Number) this.a.getValue()).intValue();
    }

    public final void o(com.yunke.module_api.bean.TimbreBean p28)
    {
        if ((p28 != null) && (p28.getCallType() == this.n())) {
            com.yunke.aioutbound.view.main.model.ModelListViewModel v1_2 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) this.viewModel());
            if (v1_2 != null) {
                String v2_1 = tm2.E(v1_2.b);
                if (com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOuFamily(tm2.F(v1_2.b))) {
                    String v3_3 = p28.getVoiceId();
                    if (v3_3 != null) {
                        if (v3_3.length() <= 0) {
                            v3_3 = 0;
                        }
                        if (v3_3 != null) {
                            g55.k(v1_2.b, v3_3, p28.getName());
                        }
                    }
                }
                kotlinx.coroutines.CoroutineDispatcher v7_1 = v1_2.k();
                String v3_1 = "";
                if (v7_1 != null) {
                    com.yunke.module_api.bean.ModelConfigBean v5_4;
                    com.yunke.module_api.bean.ModelConfigBean v5_3 = v7_1.getVoiceConfig();
                    if (v5_3 == null) {
                        v5_4 = 0;
                    } else {
                        v5_4 = v5_3.getByWorkModel(v7_1.getWorkModel());
                    }
                    int v9_3;
                    if (v5_4 != null) {
                        v9_3 = v5_4;
                    } else {
                        int v10_2;
                        int v9_4 = v7_1.getWorkModel();
                        com.yunke.module_api.bean.ModelConfigBean v5_5 = p28.getVoiceId();
                        if (v5_5 != null) {
                            v10_2 = v5_5;
                        } else {
                            v10_2 = "";
                        }
                        int v11_2;
                        com.yunke.module_api.bean.ModelConfigBean v5_6 = p28.getName();
                        if (v5_6 != null) {
                            v11_2 = v5_6;
                        } else {
                            v11_2 = "";
                        }
                        v9_3 = new com.yunke.module_api.bean.VoiceConfigBean(v9_4, v10_2, v11_2, 0, 0, 0, 0, 0, 128, 0);
                    }
                    int v11_3;
                    com.yunke.module_api.bean.ModelConfigBean v5_7 = p28.getVoiceId();
                    if (v5_7 != null) {
                        v11_3 = v5_7;
                    } else {
                        v11_3 = "";
                    }
                    int v12_3;
                    com.yunke.module_api.bean.ModelConfigBean v5_8 = p28.getName();
                    if (v5_8 != null) {
                        v12_3 = v5_8;
                    } else {
                        v12_3 = "";
                    }
                    String v6_0;
                    com.yunke.module_api.bean.ModelConfigBean v5_9 = com.yunke.module_api.bean.VoiceConfigBean.copy$default(v9_3, 0, v11_3, v12_3, 0, 0, 0, 0, 0, 249, 0);
                    int v8_4 = v7_1.getVoiceConfig();
                    if (v8_4 == 0) {
                        v6_0 = com.yunke.module_api.bean.VoiceConfigTypeBean.Companion.empty();
                    } else {
                        v6_0 = com.yunke.module_api.bean.VoiceConfigTypeBean.copy$default(v8_4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                        if (v6_0 == null) {
                        }
                    }
                    com.yunke.module_api.bean.VoiceConfigTypeBean v13_1 = v6_0;
                    v13_1.setByWorkModel(v7_1.getWorkModel(), v5_9);
                    com.yunke.module_api.bean.ModelConfigBean v5_0 = com.yunke.module_api.bean.ModelConfigBean.copy$default(v7_1, 0, 0, 0, 0, 0, v13_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131039, 0);
                    v1_2.c = v5_0;
                    if (v5_0 != null) {
                        tm2.E0(v5_0);
                    }
                }
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v1_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new sn2(p28, v1_2, 0), 2, 0);
                int v4_0 = v1_2.b;
                android.content.Context v0_1 = p28.getVoiceId();
                if (v0_1 != null) {
                    v3_1 = v0_1;
                }
                sk.a(v4_0, v1_2.getContext(), v2_1, v3_1);
                v1_2.t();
            }
        }
        return;
    }

    public final void onResume()
    {
        java.util.List v0_0;
        super.onResume();
        java.util.List v0_2 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) this.viewModel());
        if (v0_2 == null) {
            v0_0 = 0;
        } else {
            java.util.List v0_3 = v0_2.a;
            if (v0_3 == null) {
            } else {
                v0_0 = ((java.util.List) v0_3.getValue());
            }
        }
        if (v0_0 != null) {
            com.yunke.aioutbound.view.main.model.ModelListViewModel v1_2 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) this.viewModel());
            if (v1_2 != null) {
                v1_2.t();
            }
        }
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_3 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) this.viewModel());
        if (v0_3 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_4 = v0_3.a;
            if (v0_4 != null) {
                v0_4.observe(this, new l32(8, new zm2(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        zm2 v2_8 = v0_1.with("event_refresh_model_list");
        l32 v3_6 = this.getViewLifecycleOwner();
        v3_6.getClass();
        v2_8.observe(v3_6, new l32(8, new zm2(this, 6)));
        v0_1.with("event_check_account").observe(this, new l32(8, new zm2(this, 7)));
        zm2 v2_12 = v0_1.with("event_update_local_voice");
        l32 v3_9 = this.getViewLifecycleOwner();
        v3_9.getClass();
        v2_12.observe(v3_9, new l32(8, new zm2(this, 8)));
        zm2 v2_14 = v0_1.with("event_update_doubao_voice");
        l32 v3_10 = this.getViewLifecycleOwner();
        v3_10.getClass();
        v2_14.observe(v3_10, new l32(8, new zm2(this, 9)));
        zm2 v2_16 = v0_1.with("event_update_xiaoou_voice");
        l32 v3_11 = this.getViewLifecycleOwner();
        v3_11.getClass();
        v2_16.observe(v3_11, new l32(8, new zm2(this, 10)));
        zm2 v2_18 = v0_1.with("event_update_xiaomi_voice");
        l32 v3_12 = this.getViewLifecycleOwner();
        v3_12.getClass();
        v2_18.observe(v3_12, new l32(8, new zm2(this, 11)));
        zm2 v2_21 = v0_1.with("event_update_xiaotian_voice");
        l32 v3_13 = this.getViewLifecycleOwner();
        v3_13.getClass();
        v2_21.observe(v3_13, new l32(8, new zm2(this, 0)));
        zm2 v2_23 = v0_1.with("event_update_speech_style");
        l32 v3_15 = this.getViewLifecycleOwner();
        v3_15.getClass();
        v2_23.observe(v3_15, new l32(8, new zm2(this, 1)));
        zm2 v2_2 = v0_1.with("event_update_hangup_task_config");
        l32 v3_1 = this.getViewLifecycleOwner();
        v3_1.getClass();
        v2_2.observe(v3_1, new l32(8, new zm2(this, 2)));
        zm2 v2_4 = v0_1.with("event_sip_mode_changed");
        l32 v3_3 = this.getViewLifecycleOwner();
        v3_3.getClass();
        v2_4.observe(v3_3, new l32(8, new zm2(this, 4)));
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = v0_1.with("event_backchannel_source_updated");
        zm2 v2_6 = this.getViewLifecycleOwner();
        v2_6.getClass();
        l32 v6_1 = new l32;
        v6_1(8, new zm2(this, 5));
        v0_0.observe(v2_6, v6_1);
        return;
    }
}
