package com.yunke.aioutbound.view.setup;
public final class SetupWizardActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final java.util.List dots;
    private final kotlin.Lazy stepNames$delegate;

    public SetupWizardActivity()
    {
        this.dots = new java.util.ArrayList();
        this.stepNames$delegate = kotlin.LazyKt.lazy(new ef2(this, 19));
        return;
    }

    private final String[] getStepNames()
    {
        return ((String[]) this.stepNames$delegate.getValue());
    }

    private static final kotlin.Unit initData$lambda$1(com.yunke.aioutbound.view.setup.SetupWizardActivity p3, Integer p4)
    {
        androidx.viewpager2.widget.ViewPager2 v0_1 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) p3.viewBinding());
        if (v0_1 != null) {
            androidx.viewpager2.widget.ViewPager2 v0_2 = v0_1.viewPager;
            if (v0_2 != null) {
                p4.getClass();
                v0_2.setCurrentItem(p4.intValue(), 1);
            }
        }
        p4.getClass();
        p3.updateStep(p4.intValue());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$2(com.yunke.aioutbound.view.setup.SetupWizardActivity p4, Boolean p5)
    {
        Boolean v0_1;
        Boolean v0_4 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) p4.viewModel());
        int v1 = 0;
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            Boolean v0_7 = v0_4.a;
            if (v0_7 == null) {
            } else {
                Boolean v0_9 = ((Integer) v0_7.getValue());
                if (v0_9 == null) {
                } else {
                    v0_1 = v0_9.intValue();
                }
            }
        }
        if (v0_1 == 7) {
            Boolean v0_3 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) p4.viewBinding());
            if (v0_3 != null) {
                Boolean v0_5 = v0_3.btnSkip;
                if (v0_5 != null) {
                    int v3_2;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, Boolean.TRUE)) {
                        v3_2 = 0;
                    } else {
                        v3_2 = 8;
                    }
                    v0_5.setVisibility(v3_2);
                }
            }
            android.widget.TextView v4_2 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) p4.viewBinding());
            if (v4_2 != null) {
                android.widget.TextView v4_3 = v4_2.btnNext;
                if (v4_3 != null) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p5, Boolean.TRUE)) {
                        v1 = 8;
                    }
                    v4_3.setVisibility(v1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void l(com.yunke.aioutbound.view.setup.SetupWizardActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setup.SetupWizardActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic String[] m(com.yunke.aioutbound.view.setup.SetupWizardActivity p0)
    {
        return com.yunke.aioutbound.view.setup.SetupWizardActivity.stepNames_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.setup.SetupWizardActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.setup.SetupWizardActivity.initData$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.setup.SetupWizardActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.setup.SetupWizardActivity.initData$lambda$1(p0, p1);
    }

    public static synthetic void p(com.yunke.aioutbound.view.setup.SetupWizardActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.setup.SetupWizardActivity.setListener$lambda$1(p0, p1);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.setup.SetupWizardActivity p0, android.view.View p1)
    {
        if (((com.yunke.aioutbound.view.setup.SetupWizardViewModel) p0.viewModel()) != null) {
            com.yunke.aioutbound.view.setup.SetupWizardViewModel.m();
        }
        p0.finish();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.setup.SetupWizardActivity p1, android.view.View p2)
    {
        com.yunke.aioutbound.view.setup.SetupWizardViewModel v2_1;
        com.yunke.aioutbound.view.setup.SetupWizardViewModel v2_2 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) p1.viewModel());
        if (v2_2 == null) {
            v2_1 = 0;
        } else {
            com.yunke.aioutbound.view.setup.SetupWizardViewModel v2_5 = v2_2.a;
            if (v2_5 == null) {
            } else {
                com.yunke.aioutbound.view.setup.SetupWizardViewModel v2_7 = ((Integer) v2_5.getValue());
                if (v2_7 == null) {
                } else {
                    v2_1 = v2_7.intValue();
                }
            }
        }
        if (v2_1 != 8) {
            com.yunke.aioutbound.view.setup.SetupWizardViewModel v1_2 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) p1.viewModel());
            if (v1_2 != null) {
                v1_2.i();
            }
            return;
        } else {
            com.yunke.aioutbound.view.setup.SetupWizardViewModel v2_4 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) p1.viewModel());
            if (v2_4 != null) {
                v2_4.l();
            }
            p1.finish();
            return;
        }
    }

    private final void setupDots()
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.dotsContainer;
            if (v0_2 != null) {
                v0_2.removeAllViews();
                this.dots.clear();
                int v2 = 0;
                while (v2 < 9) {
                    java.util.List v4_3;
                    android.widget.ImageView v3_2 = new android.widget.ImageView(this);
                    android.widget.LinearLayout$LayoutParams v5_2 = new android.widget.LinearLayout$LayoutParams(v3_2.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_8), v3_2.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_8));
                    if (v2 != 0) {
                        v4_3 = v3_2.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_6);
                    } else {
                        v4_3 = 0;
                    }
                    v5_2.setMarginStart(v4_3);
                    v3_2.setLayoutParams(v5_2);
                    v3_2.setImageResource(co3.bg_setup_dot_inactive);
                    this.dots.add(v3_2);
                    v0_2.addView(v3_2);
                    v2++;
                }
            }
        }
        return;
    }

    private static final String[] stepNames_delegate$lambda$0(com.yunke.aioutbound.view.setup.SetupWizardActivity p10)
    {
        String v1 = p10.getString(com.yunke.lib_common.R$string.setup_step_name_1);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_2);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_3);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_4);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_5);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_6);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_7);
        p10.getString(com.yunke.lib_common.R$string.setup_step_name_8);
        return new String[] {v1, p10.getString(com.yunke.lib_common.R$string.setup_step_name_9)});
    }

    private final void updateStep(int p7)
    {
        int v0_6 = ((Iterable) this.dots).iterator();
        int v1 = 0;
        android.widget.TextView v2_6 = 0;
        while (v0_6.hasNext()) {
            int v3_3 = v0_6.next();
            int v4_3 = (v2_6 + 1);
            if (v2_6 < null) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            android.widget.TextView v2_10;
            if (v2_6 != p7) {
                v2_10 = co3.bg_setup_dot_inactive;
            } else {
                v2_10 = co3.bg_setup_dot_active;
            }
            ((android.widget.ImageView) v3_3).setImageResource(v2_10);
            v2_6 = v4_3;
        }
        int v0_4;
        if (p7 >= this.getStepNames().length) {
            v0_4 = "";
        } else {
            v0_4 = this.getStepNames()[p7];
        }
        android.widget.TextView v2_1 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v2_1 != null) {
            android.widget.TextView v2_2 = v2_1.tvStepInfo;
            if (v2_2 != null) {
                v2_2.setText(this.getString(com.yunke.lib_common.R$string.setup_step_format, new Object[] {Integer.valueOf((p7 + 1)), Integer.valueOf(9), v0_4})));
            }
        }
        int v0_10;
        if (p7 != 6) {
            v0_10 = 0;
        } else {
            v0_10 = 1;
        }
        android.widget.TextView v2_4 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v2_4 != null) {
            android.widget.TextView v2_5 = v2_4.btnSkip;
            if (v2_5 != null) {
                int v4_2;
                if (v0_10 == 0) {
                    v4_2 = 0;
                } else {
                    v4_2 = 8;
                }
                v2_5.setVisibility(v4_2);
            }
        }
        android.widget.TextView v2_8 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v2_8 != null) {
            android.widget.TextView v2_9 = v2_8.btnNext;
            if (v2_9 != null) {
                if (v0_10 != 0) {
                    v1 = 8;
                }
                v2_9.setVisibility(v1);
            }
        }
        if (p7 != 8) {
            android.widget.TextView v7_2 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
            if (v7_2 != null) {
                android.widget.TextView v7_3 = v7_2.btnNext;
                if (v7_3 != null) {
                    v7_3.setText(this.getString(com.yunke.lib_common.R$string.setup_next));
                }
            }
        } else {
            android.widget.TextView v7_5 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
            if (v7_5 != null) {
                android.widget.TextView v7_6 = v7_5.btnNext;
                if (v7_6 != null) {
                    v7_6.setText(this.getString(com.yunke.lib_common.R$string.setup_finish));
                }
            }
            String v6_3 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
            if (v6_3 != null) {
                String v6_4 = v6_3.btnSkip;
                if (v6_4 != null) {
                    v6_4.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public void initData()
    {
        androidx.lifecycle.MutableLiveData v0_1 = new t54(this);
        int v1_2 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v1_2 != 0) {
            int v1_3 = v1_2.viewPager;
            if (v1_3 != 0) {
                v1_3.setUserInputEnabled(0);
                v1_3.setAdapter(v0_1);
                v1_3.setOffscreenPageLimit(2);
            }
        }
        this.setupDots();
        this.updateStep(0);
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(8, new x54(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_7 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) this.viewModel());
        if (v0_7 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_7.f;
            if (v0_8 != null) {
                v0_8.observe(this, new k04(8, new x54(this, 1)));
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 0;
    }

    public void onBackPressed()
    {
        androidx.lifecycle.MutableLiveData v0_1;
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) this.viewModel());
        int v1_0 = 0;
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            androidx.lifecycle.MutableLiveData v0_6 = v0_4.a;
            if (v0_6 == null) {
            } else {
                androidx.lifecycle.MutableLiveData v0_8 = ((Integer) v0_6.getValue());
                if (v0_8 == null) {
                } else {
                    v0_1 = v0_8.intValue();
                }
            }
        }
        if (v0_1 <= null) {
            if (((com.yunke.aioutbound.view.setup.SetupWizardViewModel) this.viewModel()) != null) {
                com.yunke.aioutbound.view.setup.SetupWizardViewModel.m();
            }
            this.finish();
            return;
        } else {
            Integer v3_2 = ((com.yunke.aioutbound.view.setup.SetupWizardViewModel) this.viewModel());
            if (v3_2 != null) {
                androidx.lifecycle.MutableLiveData v0_5 = v3_2.a;
                int v2_1 = ((Integer) v0_5.getValue());
                if (v2_1 != 0) {
                    v1_0 = v2_1.intValue();
                }
                if (v1_0 != 7) {
                    if (v1_0 > 0) {
                        v0_5.setValue(Integer.valueOf((v1_0 - 1)));
                    }
                } else {
                    v3_2.k();
                    v0_5.setValue(Integer.valueOf(5));
                    return;
                }
            }
            return;
        }
    }

    public void onCreate(android.os.Bundle p3)
    {
        this.getWindow().getDecorView().setSystemUiVisibility(1280);
        super.onCreate(p3);
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_4 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.btnSkip;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new w54(this, 0));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivitySetupWizardBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.btnNext;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new w54(this, 1));
            }
        }
        return;
    }

    public void setStatusBarLightOrDark(boolean p1)
    {
        return;
    }

    public final void skipSetup()
    {
        if (((com.yunke.aioutbound.view.setup.SetupWizardViewModel) this.viewModel()) != null) {
            com.yunke.aioutbound.view.setup.SetupWizardViewModel.m();
        }
        this.finish();
        return;
    }
}
