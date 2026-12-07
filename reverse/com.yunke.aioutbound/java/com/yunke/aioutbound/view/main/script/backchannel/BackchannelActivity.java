package com.yunke.aioutbound.view.main.script.backchannel;
public final class BackchannelActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final fk Companion = None;
    private static final float DISABLED_ALPHA = 1053609165;
    public int callType;
    private final gk clipListener;
    private com.yunke.aioutbound.view.main.script.backchannel.BackchannelClipAdapter endAdapter;
    private com.yunke.aioutbound.view.main.script.backchannel.BackchannelClipAdapter midAdapter;

    static BackchannelActivity()
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity.Companion = new fk();
        return;
    }

    public BackchannelActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.clipListener = new gk(this);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel access$viewModel(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) p0.viewModel());
    }

    public static final synthetic void access$warnIfMuted(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0)
    {
        p0.warnIfMuted();
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic void m(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, rj1 p1)
    {
        return com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, rk p1)
    {
        return com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void render(rk p11)
    {
        com.yunke.aioutbound.databinding.ActivityBackchannelBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) this.viewBinding());
        if (v0_1 != null) {
            java.util.Collection v2_0;
            java.util.List v1_0 = p11.a;
            java.util.List v3_0 = 1;
            int v4 = 0;
            if (v1_0 != qk.b) {
                v2_0 = 0;
            } else {
                v2_0 = 1;
            }
            int v7_0;
            if (v2_0 == null) {
                v7_0 = 8;
            } else {
                v7_0 = 0;
            }
            java.util.Collection v2_3;
            v0_1.pbGenerating.setVisibility(v7_0);
            if (v2_0 == null) {
                v2_3 = 0;
            } else {
                v2_3 = 4;
            }
            String v5_4;
            v0_1.tvRegenerate.setVisibility(v2_3);
            java.util.Collection v2_4 = v0_1.tvSourceState;
            String v5_2 = v1_0.ordinal();
            if (v5_2 == null) {
                v5_4 = this.getString(com.yunke.lib_common.R$string.backchannel_source_ready, new Object[] {p11.b, Integer.valueOf((p11.c / 1000)), Integer.valueOf(p11.a())}));
            } else {
                if (v5_2 == 1) {
                    v5_4 = this.getString(com.yunke.lib_common.R$string.backchannel_source_generating);
                } else {
                    if (v5_2 == 2) {
                        v5_4 = this.getString(com.yunke.lib_common.R$string.backchannel_source_missing);
                    } else {
                        if (v5_2 != 3) {
                            wq1.q();
                            return;
                        } else {
                            v5_4 = p11.e;
                            if (v5_4 == null) {
                                v5_4 = "";
                            }
                        }
                    }
                }
            }
            v2_4.setText(v5_4);
            if (v1_0 == qk.d) {
                v3_0 = 0;
            }
            java.util.List v3_1;
            v0_1.tvRegenerate.setEnabled(v3_0);
            if (v3_0 == null) {
                v3_1 = 1053609165;
            } else {
                v3_1 = 1065353216;
            }
            java.util.List v1_1;
            v0_1.tvRegenerate.setAlpha(v3_1);
            if (v1_0 != qk.a) {
                v1_1 = com.yunke.lib_common.R$string.backchannel_generate;
            } else {
                v1_1 = com.yunke.lib_common.R$string.backchannel_regenerate;
            }
            java.util.Collection v2_10;
            v0_1.tvRegenerate.setText(this.getString(v1_1));
            int v11_4 = p11.d;
            if (v11_4 != 0) {
                v2_10 = 0;
            } else {
                v2_10 = 8;
            }
            v0_1.auditionGroup.setVisibility(v2_10);
            java.util.List v1_4 = this.midAdapter;
            java.util.Collection v2_1 = 0;
            if (v1_4 != null) {
                java.util.List v3_3;
                if (v11_4 == 0) {
                    v3_3 = 0;
                } else {
                    v3_3 = v11_4.c;
                }
                if (v3_3 == null) {
                    v3_3 = kotlin.collections.CollectionsKt.emptyList();
                }
                v1_4.setList(v3_3);
            }
            androidx.recyclerview.widget.RecyclerView v10_3 = this.endAdapter;
            if (v10_3 != null) {
                java.util.List v1_5;
                if (v11_4 == 0) {
                    v1_5 = 0;
                } else {
                    v1_5 = v11_4.d;
                }
                if (v1_5 == null) {
                    v1_5 = kotlin.collections.CollectionsKt.emptyList();
                }
                v10_3.setList(v1_5);
            }
            if (v11_4 != 0) {
                v2_1 = v11_4.d;
            }
            java.util.Collection v2_2 = ((java.util.Collection) v2_1);
            if ((v2_2 == null) || (v2_2.isEmpty())) {
                v4 = 8;
            }
            v0_1.tvEndGroup.setVisibility(v4);
            v0_1.endRv.setVisibility(v0_1.tvEndGroup.getVisibility());
            return;
        } else {
            return;
        }
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p4, android.view.View p5)
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v5_1 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) p4.viewModel());
        if (v5_1 != null) {
            Boolean v4_3;
            Boolean v4_6 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) p4.viewBinding());
            androidx.lifecycle.MutableLiveData v0 = 0;
            if (v4_6 == null) {
                v4_3 = 0;
            } else {
                Boolean v4_1 = v4_6.mSwitch;
                if ((v4_1 == null) || (v4_1.isChecked() != 1)) {
                } else {
                    v4_3 = 1;
                }
            }
            if ((v4_3 != null) && (!tm2.i(v5_1.d).getListenResponseEnabled())) {
                v0 = 1;
            }
            tm2.D0(v5_1.d, new r9(4, v4_3));
            v5_1.b.postValue(Boolean.valueOf(v4_3));
            if (v0 != null) {
                v5_1.c();
            }
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_2 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.c();
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.mSwitch;
            if (v0_4 != null) {
                p1.getClass();
                v0_4.setChecked(p1.booleanValue());
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p0, rk p1)
    {
        p1.getClass();
        p0.render(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.script.backchannel.BackchannelActivity p4, rj1 p5)
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelClipAdapter v0 = p4.midAdapter;
        int v1 = -1;
        if (v0 != null) {
            int v2;
            if (p5 == 0) {
                v2 = -1;
            } else {
                v2 = v0.f(p5);
            }
            int v3 = v0.b;
            v0.b = v2;
            if (v3 >= 0) {
                v0.notifyItemChanged(v3);
            }
            if (v2 >= 0) {
                v0.notifyItemChanged(v2);
            }
        }
        kotlin.Unit v4_1 = p4.endAdapter;
        if (v4_1 != null) {
            if (p5 != 0) {
                v1 = v4_1.f(p5);
            }
            int v5_1 = v4_1.b;
            v4_1.b = v1;
            if (v5_1 >= 0) {
                v4_1.notifyItemChanged(v5_1);
            }
            if (v1 >= 0) {
                v4_1.notifyItemChanged(v1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void warnIfMuted()
    {
        com.yunke.module_base.util.ToastUtils v0_4;
        com.yunke.module_base.util.ToastUtils v0_3 = this.getSystemService("audio");
        if (!(v0_3 instanceof android.media.AudioManager)) {
            v0_4 = 0;
        } else {
            v0_4 = ((android.media.AudioManager) v0_3);
        }
        if (v0_4 != null) {
            if (v0_4.getStreamVolume(3) == 0) {
                com.yunke.module_base.util.ToastUtils.INSTANCE.show(this.getContext(), this.getString(com.yunke.lib_common.R$string.backchannel_volume_silent));
            }
            return;
        } else {
            return;
        }
    }

    public void initData()
    {
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_15 = this.getToolBarView();
        if (v0_15 != null) {
            int v1_0 = this.getString(com.yunke.lib_common.R$string.backchannel);
            v1_0.getClass();
            v0_15.setTitleText(v1_0);
        }
        this.midAdapter = new com.yunke.aioutbound.view.main.script.backchannel.BackchannelClipAdapter(this.clipListener);
        this.endAdapter = new com.yunke.aioutbound.view.main.script.backchannel.BackchannelClipAdapter(this.clipListener);
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_6 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) this.viewBinding());
        if (v0_6 != null) {
            com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_7 = v0_6.midRv;
            if (v0_7 != null) {
                v0_7.setAdapter(this.midAdapter);
            }
        }
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_9 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) this.viewBinding());
        if (v0_9 != null) {
            com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_10 = v0_9.endRv;
            if (v0_10 != null) {
                v0_10.setAdapter(this.endAdapter);
            }
        }
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_12 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) this.viewModel());
        if (v0_12 != null) {
            v0_12.d = this.callType;
        }
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_14 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) this.viewModel());
        if (v0_14 != null) {
            v0_14.loadData(this.getContext());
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

    public void onResume()
    {
        super.onResume();
        com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel v0_2 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.b();
        }
        return;
    }

    public void onStop()
    {
        super.onStop();
        ik.b.incrementAndGet();
        ik.b();
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.mSwitch;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new dk(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityBackchannelBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvRegenerate;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new dk(this, 1));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.b;
            if (v0_8 != null) {
                v0_8.observe(this, new z(3, new ek(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new z(3, new ek(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.main.script.backchannel.BackchannelViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(3, new ek(this, 2)));
            }
        }
        return;
    }
}
