package com.yunke.aioutbound.view.main.model;
public final class ModelFragment extends com.yunke.module_base.view.fragment.ViewModelFragment {
    public final kotlin.Lazy a;
    public final kotlin.Lazy b;
    public final kotlin.Lazy c;
    public final kotlin.Lazy d;
    public final kotlin.Lazy e;
    public boolean f;
    public final vm2 g;
    public final fj2 h;

    public ModelFragment()
    {
        this.a = kotlin.LazyKt.lazy(new yo1(9));
        this.b = kotlin.LazyKt.lazy(new um2(this, 4));
        this.c = kotlin.LazyKt.lazy(new um2(this, 5));
        this.d = kotlin.LazyKt.lazy(new um2(this, 1));
        this.e = kotlin.LazyKt.lazy(new um2(this, 2));
        this.g = new vm2(this, 0);
        this.h = new fj2(this);
        return;
    }

    public static android.widget.TextView k(android.view.ViewGroup p4)
    {
        int v0 = p4.getChildCount();
        int v1 = 0;
        while (v1 < v0) {
            android.widget.TextView v2_3 = p4.getChildAt(v1);
            if (!(v2_3 instanceof android.widget.TextView)) {
                if ((v2_3 instanceof android.view.ViewGroup)) {
                    android.widget.TextView v2_1 = com.yunke.aioutbound.view.main.model.ModelFragment.k(((android.view.ViewGroup) v2_3));
                    if (v2_1 != null) {
                        return v2_1;
                    }
                }
                v1++;
            } else {
                return ((android.widget.TextView) v2_3);
            }
        }
        return 0;
    }

    public final void initData()
    {
        com.yunke.aioutbound.databinding.FragmentModelBinding v0_1 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        if (v0_1 != null) {
            v0_1.viewPager2.setAdapter(new ah0(this));
            v0_1.viewPager2.setUserInputEnabled(1);
            new com.google.android.material.tabs.TabLayoutMediator(v0_1.tabLayout, v0_1.viewPager2, new de(this, 16)).attach();
            v0_1.tabLayout.addOnTabSelectedListener(new wm2(this, v0_1));
            v0_1.tabLayout.post(new fb0(14, this, v0_1));
            return;
        } else {
            return;
        }
    }

    public final void l()
    {
        android.widget.Switch v1_1 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        if (v1_1 != null) {
            r94.a.c();
            boolean v2_10 = r94.b;
            String v3_7 = r94.f;
            String v4_4 = r94.g;
            v2_10.getClass();
            v3_7.getClass();
            v4_4.getClass();
            la4 v5_8 = v2_10.a;
            if (v5_8 == null) {
                this.f = 0;
            }
            if ((v5_8 == null) || (this.f)) {
                la4 v5_14 = 0;
            } else {
                v5_14 = 1;
            }
            int v10_0;
            android.widget.LinearLayout vtmp5 = v1_1.sipBridgePanel.getRoot();
            if (v5_14 == null) {
                v10_0 = 8;
            } else {
                v10_0 = 0;
            }
            int v10_1;
            vtmp5.setVisibility(v10_0);
            if (v5_14 == null) {
                v10_1 = 0;
            } else {
                v10_1 = 8;
            }
            int v10_2;
            v1_1.tabLayout.setVisibility(v10_1);
            if (v5_14 == null) {
                v10_2 = 0;
            } else {
                v10_2 = 8;
            }
            int v10_4;
            v1_1.viewPager2.setVisibility(v10_2);
            if (!v2_10.a) {
                v10_4 = 8;
            } else {
                v10_4 = 0;
            }
            int v10_6;
            v1_1.tvBridgeToggle.setVisibility(v10_4);
            if (!this.f) {
                v10_6 = com.yunke.lib_common.R$string.sip_bridge_view_readonly;
            } else {
                v10_6 = com.yunke.lib_common.R$string.sip_bridge_back_to_status;
            }
            v1_1.tvBridgeToggle.setText(v10_6);
            if (v5_14 != null) {
                la4 v5_2;
                android.widget.Switch v1_3 = v1_1.sipBridgePanel;
                v1_3.getClass();
                la4 v5_28 = v3_7.ordinal();
                if (v5_28 == null) {
                    v5_2 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_reg_offline), Integer.valueOf(com.yunke.lib_common.R$color.color_748194));
                } else {
                    if (v5_28 == 1) {
                        v5_2 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_reg_connecting), Integer.valueOf(com.yunke.lib_common.R$color.color_FF8A00));
                    } else {
                        if (v5_28 == 2) {
                            v5_2 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_reg_online), Integer.valueOf(com.yunke.lib_common.R$color.color_21BA72));
                        } else {
                            if (v5_28 == 3) {
                                v5_2 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_reg_failed), Integer.valueOf(com.yunke.lib_common.R$color.color_FF3042));
                            } else {
                                if (v5_28 != 4) {
                                    wq1.q();
                                    return;
                                } else {
                                    v5_2 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.lib_common.R$string.sip_bridge_reg_invalid), Integer.valueOf(com.yunke.lib_common.R$color.color_FF3042));
                                }
                            }
                        }
                    }
                }
                Integer v11_4 = ((Number) v5_2.component1()).intValue();
                la4 v5_5 = ((Number) v5_2.component2()).intValue();
                v1_3.tvBridgeRegistration.setText(v11_4);
                v1_3.tvBridgeRegistration.setTextColor(fn0.a(this.requireContext(), v5_5));
                la4 v5_7 = v2_10.c;
                v1_3.tvBridgeAccount.setText(v5_7.a);
                Integer v11_7 = v1_3.tvBridgeServer;
                String v12_3 = v5_7.c;
                String v13 = v5_7.d;
                java.util.Locale v15 = java.util.Locale.ROOT;
                String v14_1 = v5_7.e.toUpperCase(v15);
                v14_1.getClass();
                String v7_1 = new StringBuilder();
                v7_1.append(v12_3);
                v7_1.append(":");
                v7_1.append(v13);
                v7_1.append(" · ");
                v7_1.append(v14_1);
                v11_7.setText(v7_1.toString());
                String v7_3 = v1_3.tvBridgeDomain;
                la4 v5_9 = v5_7.f;
                if (kotlin.text.StringsKt.isBlank(v5_9)) {
                    v5_9 = this.getString(com.yunke.lib_common.R$string.sip_bridge_domain_same_as_server);
                    v5_9.getClass();
                }
                v7_3.setText(v5_9);
                boolean v2_0 = v2_10.d;
                la4 v5_11 = v1_3.tvBridgeAgent;
                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "inbox")) {
                    v2_0 = this.getString(com.yunke.lib_common.R$string.sip_bridge_agent_default, new Object[] {v2_0}));
                }
                v5_11.setText(v2_0);
                boolean v2_2 = v3_7.ordinal();
                String v3_0 = v1_3.tvBridgeHint;
                if (v2_2 == 3) {
                    la4 v5_16;
                    v3_0.setVisibility(0);
                    boolean v2_3 = v1_3.tvBridgeHint;
                    String v3_1 = this.requireContext();
                    v3_1.getClass();
                    la4 v5_12 = v4_4.toLowerCase(v15);
                    v5_12.getClass();
                    if (!kotlin.text.StringsKt.isBlank(v5_12)) {
                        if ((!kotlin.text.StringsKt.q(v5_12, "io error")) && ((!kotlin.text.StringsKt.q(v5_12, "ioerror")) && ((!kotlin.text.StringsKt.q(v5_12, "connection refused")) && ((!kotlin.text.StringsKt.q(v5_12, "connection reset")) && ((!kotlin.text.StringsKt.q(v5_12, "broken pipe")) && (!kotlin.text.StringsKt.q(v5_12, "transport"))))))) {
                            if ((!kotlin.text.StringsKt.q(v5_12, "forbidden")) && (!kotlin.text.StringsKt.q(v5_12, "403"))) {
                                if ((!kotlin.text.StringsKt.q(v5_12, "unauthorized")) && ((!kotlin.text.StringsKt.q(v5_12, "authentication")) && ((!kotlin.text.StringsKt.q(v5_12, "401")) && (!kotlin.text.StringsKt.q(v5_12, "407"))))) {
                                    if ((!kotlin.text.StringsKt.q(v5_12, "not found")) && (!kotlin.text.StringsKt.q(v5_12, "404"))) {
                                        if ((!kotlin.text.StringsKt.q(v5_12, "timeout")) && ((!kotlin.text.StringsKt.q(v5_12, "timed out")) && (!kotlin.text.StringsKt.q(v5_12, "408")))) {
                                            if ((!kotlin.text.StringsKt.q(v5_12, "resolv")) && ((!kotlin.text.StringsKt.q(v5_12, "dns")) && (!kotlin.text.StringsKt.q(v5_12, "unknown host")))) {
                                                if ((!kotlin.text.StringsKt.q(v5_12, "unavailable")) && ((!kotlin.text.StringsKt.q(v5_12, "bad gateway")) && ((!kotlin.text.StringsKt.q(v5_12, "internal server")) && ((!kotlin.text.StringsKt.q(v5_12, "500")) && ((!kotlin.text.StringsKt.q(v5_12, "502")) && (!kotlin.text.StringsKt.q(v5_12, "503"))))))) {
                                                    v5_16 = la4.h;
                                                } else {
                                                    v5_16 = la4.g;
                                                }
                                            } else {
                                                v5_16 = la4.f;
                                            }
                                        } else {
                                            v5_16 = la4.e;
                                        }
                                    } else {
                                        v5_16 = la4.d;
                                    }
                                } else {
                                    v5_16 = la4.c;
                                }
                            } else {
                                v5_16 = la4.b;
                            }
                        } else {
                            v5_16 = la4.a;
                        }
                    } else {
                        v5_16 = la4.h;
                    }
                    la4 v5_19;
                    switch (v5_16.ordinal()) {
                        case 0:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_io_error);
                        case 1:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_forbidden);
                            break;
                        case 2:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_unauthorized);
                            break;
                        case 3:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_not_found);
                            break;
                        case 4:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_timeout);
                            break;
                        case 5:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_dns);
                            break;
                        case 6:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_server_error);
                            break;
                        case 7:
                            v5_19 = v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_reg_failed_hint);
                            break;
                        default:
                            wq1.q();
                            return;
                    }
                    v5_19.getClass();
                    String v4_1 = kotlin.text.StringsKt.trim(v4_4).toString();
                    if (v4_1 == null) {
                        v4_1 = "";
                    }
                    if (v4_1.length() != 0) {
                        v5_19 = ec4.c(v5_19, "\n", v3_1.getString(com.yunke.lib_common.R$string.sip_bridge_diag_raw, new Object[] {v4_1})));
                    }
                    v2_3.setText(v5_19);
                } else {
                    if (v2_2 == 4) {
                        v3_0.setVisibility(0);
                        if (kotlin.text.StringsKt.isBlank(v4_4)) {
                            v4_4 = "unknown";
                        }
                        v1_3.tvBridgeHint.setText(this.getString(com.yunke.lib_common.R$string.sip_bridge_diag_invalid_config, new Object[] {v4_4})));
                    } else {
                        v3_0.setVisibility(8);
                    }
                }
                android.widget.Switch v1_2 = v1_3.switchFromCaller;
                boolean v2_5 = this.requireContext();
                v2_5.getClass();
                v1_2.setChecked(v2_5.getApplicationContext().getSharedPreferences("sip_bridge_prefs", 0).getBoolean("from_as_caller_number", 1));
                this.m();
                return;
            }
        }
        return;
    }

    public final void loadData()
    {
        return;
    }

    public final void m()
    {
        Throwable v2_3 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        if (v2_3 != null) {
            Throwable v2_4 = v2_3.sipBridgePanel;
            if (v2_4 != null) {
                Throwable v2_5 = v2_4.tvBridgeSession;
                try {
                    int v0_1;
                    int v0_0 = p94.b.ordinal();
                } catch (Throwable v2_2) {
                    throw v2_2;
                }
                if (v0_0 == 0) {
                    v0_1 = com.yunke.lib_common.R$string.sip_bridge_session_idle;
                } else {
                    if (v0_0 == 1) {
                        v0_1 = com.yunke.lib_common.R$string.sip_bridge_session_dialing;
                    } else {
                        if (v0_0 == 2) {
                            v0_1 = com.yunke.lib_common.R$string.sip_bridge_session_pushing;
                        } else {
                            if (v0_0 != 3) {
                                wq1.q();
                                return;
                            } else {
                                v0_1 = com.yunke.lib_common.R$string.sip_bridge_session_active;
                            }
                        }
                    }
                }
                v2_5.setText(v0_1);
                return;
            }
        }
        return;
    }

    public final void n(com.google.android.material.tabs.TabLayout p3, int p4, boolean p5)
    {
        if (p4 >= null) {
            int v3_5;
            int v3_3 = p3.getChildAt(0);
            android.view.ViewGroup v1_1 = 0;
            if (!(v3_3 instanceof android.view.ViewGroup)) {
                v3_5 = 0;
            } else {
                v3_5 = ((android.view.ViewGroup) v3_3);
            }
            if (v3_5 != 0) {
                int v3_1 = v3_5.getChildAt(p4);
                if ((v3_1 instanceof android.view.ViewGroup)) {
                    v1_1 = ((android.view.ViewGroup) v3_1);
                }
                if (v1_1 != null) {
                    int v3_2 = com.yunke.aioutbound.view.main.model.ModelFragment.k(v1_1);
                    if (v3_2 != 0) {
                        int v0_2;
                        if (!p5) {
                            v0_2 = 1065353216;
                        } else {
                            v0_2 = ((Number) this.e.getValue()).floatValue();
                        }
                        v3_2.setScaleX(v0_2);
                        v3_2.setScaleY(v0_2);
                    }
                    if (p5) {
                        int v3_4 = 2;
                        if (p4 != null) {
                            Integer v4_3 = tm2.t(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType());
                            if (v4_3 != null) {
                                Integer v4_4 = v4_3.getOwnerType();
                                if (v4_4 != null) {
                                    v3_4 = v4_4.intValue();
                                }
                            }
                            this.o(v3_4);
                        } else {
                            Integer v4_7 = tm2.t(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType());
                            if (v4_7 != null) {
                                Integer v4_8 = v4_7.getOwnerType();
                                if (v4_8 != null) {
                                    v3_4 = v4_8.intValue();
                                }
                            }
                            this.o(v3_4);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public final void o(int p3)
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_4 = v0_2.tvRemark;
            if (v0_4 != 0) {
                v0_4.setVisibility(0);
            }
        }
        int v0_5 = com.yunke.module_api.bean.OwnerTypeEnum.ENTERPRISE;
        if (p3 != v0_5.getType()) {
            int v0_1 = com.yunke.module_api.bean.OwnerTypeEnum.DEPARTMENT;
            if (p3 != v0_1.getType()) {
                String v3_2 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
                if (v3_2 != null) {
                    String v3_3 = v3_2.tvRemark;
                    if (v3_3 != null) {
                        v3_3.setVisibility(8);
                    }
                }
                android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
                if (v2_2 != null) {
                    android.widget.TextView v2_3 = v2_2.tvRemark;
                    if (v2_3 != null) {
                        v2_3.setText("");
                    }
                }
            } else {
                String v3_6 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
                if (v3_6 != null) {
                    String v3_7 = v3_6.tvRemark;
                    if (v3_7 != null) {
                        v3_7.setText(v0_1.getText(this.getMContext()));
                        return;
                    }
                }
            }
        } else {
            String v3_9 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
            if (v3_9 != null) {
                String v3_10 = v3_9.tvRemark;
                if (v3_10 != null) {
                    v3_10.setText(v0_5.getText(this.getMContext()));
                    return;
                }
            }
        }
        return;
    }

    public final void onDestroyView()
    {
        q3 v0_0 = this.g;
        v0_0.getClass();
        r94.h.remove(v0_0);
        q3 v0_1 = this.h;
        ((android.os.Handler) v0_1.b).removeCallbacks(((q3) v0_1.c));
        super.onDestroyView();
        return;
    }

    public final void onPause()
    {
        super.onPause();
        q3 v1_1 = this.h;
        ((android.os.Handler) v1_1.b).removeCallbacks(((q3) v1_1.c));
        return;
    }

    public final void onResume()
    {
        super.onResume();
        this.l();
        q3 v3_3 = this.h;
        v3_3.getClass();
        r94.a.c();
        if (r94.b.a) {
            ((android.os.Handler) v3_3.b).removeCallbacks(((q3) v3_3.c));
            ((android.os.Handler) v3_3.b).postDelayed(((q3) v3_3.c), 2000);
            return;
        } else {
            return;
        }
    }

    public final void setListener()
    {
        xj v1_8;
        android.widget.Switch v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        xj v1_6 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        int v2_0 = 0;
        if (v1_6 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_6.ibSetting;
        }
        v0_0.setOnTouchListener(v1_8, new um2(this, 0));
        xj v1_1 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        if (v1_1 != null) {
            v2_0 = v1_1.tvBridgeToggle;
        }
        v0_0.setOnTouchListener(v2_0, new um2(this, 3));
        android.widget.Switch v0_2 = ((com.yunke.aioutbound.databinding.FragmentModelBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.Switch v0_3 = v0_2.sipBridgePanel;
            if (v0_3 != null) {
                android.widget.Switch v0_4 = v0_3.switchFromCaller;
                if (v0_4 != null) {
                    v0_4.setOnCheckedChangeListener(new xj(this, 6));
                }
            }
        }
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = this.g;
        v0_1.getClass();
        r94.h.addIfAbsent(v0_1);
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_2.with("event_owner_type").observe(this, new l32(7, new q81(24)));
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = v0_2.with("event_refresh_model_list");
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        v1_1.getClass();
        l32 v5_1 = new l32;
        v5_1(7, new vm2(this, 1));
        v0_0.observe(v1_1, v5_1);
        return;
    }
}
