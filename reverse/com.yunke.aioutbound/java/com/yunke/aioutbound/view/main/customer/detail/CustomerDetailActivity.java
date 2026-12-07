package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private static final String BLACKLIST_URI = "content://com.android.dialer.blackname/blackname";
    public static final xt0 Companion = None;
    private static final int REQUEST_ASSIST = 4201;
    private static final int REQUEST_EDIT = 4202;
    private final kotlin.Lazy adapter$delegate;
    private boolean checkingAudio;
    private String loadedWebUrl;
    private boolean pageLoaded;
    private yt0 personPick;
    private final kotlin.Lazy phoneConfig$delegate;
    public String phoneNumber;
    private final java.util.Set playableAudio;
    private int tab;
    private boolean waitingDelete;
    private boolean waitingGroups;

    static CustomerDetailActivity()
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.Companion = new xt0();
        return;
    }

    public CustomerDetailActivity()
    {
        this.personPick = yt0.a;
        this.adapter$delegate = kotlin.LazyKt.lazy(new g70(17));
        this.playableAudio = new java.util.LinkedHashSet();
        this.phoneConfig$delegate = kotlin.LazyKt.lazy(new st0(this, 0));
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$7(p0);
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$9(p0);
    }

    public static synthetic boolean C(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, android.view.View p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$14(p0, p1);
    }

    public static synthetic kotlin.Unit D(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, java.util.Calendar p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.pickBooking$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, com.yunke.module_api.bean.PersonnelBean p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, tu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$9(p0, p1);
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$11(p0);
    }

    public static synthetic org.json.JSONObject H(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.phoneConfig_delegate$lambda$0(p0);
    }

    public static synthetic kotlin.Unit I(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, su0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.confirmDeleteContact$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit J(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$18(p0);
    }

    public static synthetic kotlin.Unit K(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$16(p0);
    }

    public static synthetic boolean L(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, android.view.View p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$13(p0, p1);
    }

    public static synthetic kotlin.Unit M(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.editRemark$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit N(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, com.yunke.module_api.bean.DeleteRuleSea p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.pickDeleteSea$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit O(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, yu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$11(p0, p1);
    }

    public static synthetic kotlin.Unit P(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, pu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$13(p0, p1);
    }

    public static synthetic kotlin.Unit Q(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$3(p0);
    }

    public static synthetic kotlin.Unit R(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$6(p0);
    }

    public static synthetic kotlin.Unit S(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$6(p0);
    }

    public static synthetic kotlin.Unit T(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit U(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$8(p0);
    }

    public static synthetic kotlin.Unit V(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.filterTimeline$lambda$0(p0, p1);
    }

    public static synthetic void W(kotlin.jvm.internal.Ref$BooleanRef p0, com.google.android.material.appbar.AppBarLayout p1, android.view.View p2)
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.bindCollapseTitle$lambda$1(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit X(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, vu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$14(p0, p1);
    }

    public static synthetic kotlin.Unit Y(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, xu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit Z(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, ot0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit a0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$12(p0);
    }

    public static final synthetic int access$audioResponseCode(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, String p1)
    {
        return p0.audioResponseCode(p1);
    }

    public static final synthetic void access$confirmDeleteContact(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, su0 p1)
    {
        p0.confirmDeleteContact(p1);
        return;
    }

    public static final synthetic java.util.Set access$getPlayableAudio$p(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return p0.playableAudio;
    }

    public static final synthetic int access$getTab$p(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return p0.tab;
    }

    public static final synthetic void access$setCheckingAudio$p(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, boolean p1)
    {
        p0.checkingAudio = p1;
        return;
    }

    public static final synthetic void access$showAudioPlayer(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, wu0 p1)
    {
        p0.showAudioPlayer(p1);
        return;
    }

    public static final synthetic void access$showMore(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.showMore();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
    }

    private static final com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter adapter_delegate$lambda$0()
    {
        return new com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter();
    }

    private final void addEnterpriseWechat()
    {
        String v0_1;
        String v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        String v1_1 = 0;
        if (v0_2 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_2.T();
        }
        String v2_1 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        int v3_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if ((v3_1 == 0) || (v3_1.J() != 1)) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "该客户没有保存号码！", 0, 4, 0);
            return;
        } else {
            int v3_5 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
            if (v3_5 != 0) {
                v1_1 = v3_5.C();
            }
            if (v1_1 != null) {
                v2_1 = v1_1;
            }
            String v1_3 = new android.content.Intent("com.wxz.friends");
            v1_3.putStringArrayListExtra("stringList", kotlin.collections.CollectionsKt.arrayListOf(new String[] {v0_1})));
            v1_3.putExtra("taskId", 123);
            v1_3.putExtra("coverPhone", 2);
            v1_3.putExtra("encryption", 0);
            v1_3.putExtra("remark", v2_1);
            try {
                this.startActivity(v1_3);
                String v0_10 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (String v0_11) {
                v0_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
            }
            if (kotlin.Result.exceptionOrNull-impl(v0_10) != null) {
                String v0_15 = this.getPackageManager().getLaunchIntentForPackage("com.tencent.wework");
                if (v0_15 != null) {
                    this.startActivity(v0_15);
                } else {
                    androidx.lifecycle.MutableLiveData v7_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
                    if (v7_2 != null) {
                        androidx.lifecycle.MutableLiveData v7_3 = v7_2.getToastLd();
                        if (v7_3 != null) {
                            v7_3.postValue("未安装企微或微小助");
                        }
                    }
                }
            }
            return;
        }
    }

    private final int audioResponseCode(String p3)
    {
        try {
            int v3_2 = new java.net.URL(p3).openConnection();
            v3_2.getClass();
            int v3_1 = ((java.net.HttpURLConnection) v3_2);
            Throwable v2_2 = 5000;
            try {
                v3_1.setConnectTimeout(5000);
                v3_1.setReadTimeout(5000);
                Throwable v2_1 = v3_1.getResponseCode();
                v3_1.disconnect();
                return v2_1;
            } catch (Exception) {
                v2_2 = v3_1;
                if (v2_2 != null) {
                    v2_2.disconnect();
                }
                return -1;
            } catch (Throwable v2_0) {
                if (v3_1 != 0) {
                    v3_1.disconnect();
                }
                throw v2_0;
            }
        } catch (Exception) {
        } catch (int v3_3) {
            v3_1 = 5000;
            v2_0 = v3_3;
        }
        v3_1.setConnectTimeout(5000);
        v3_1.setReadTimeout(5000);
        v2_1 = v3_1.getResponseCode();
        v3_1.disconnect();
        return v2_1;
    }

    public static synthetic kotlin.Unit b0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$2(p0);
    }

    private final void bindChip(android.widget.TextView p1, String p2)
    {
        if (p1 != null) {
            int v0_1;
            if (!kotlin.text.StringsKt.isBlank(p2)) {
                v0_1 = 0;
            } else {
                v0_1 = 8;
            }
            p1.setVisibility(v0_1);
        }
        if (p1 != null) {
            p1.setText(p2);
        }
        return;
    }

    private final void bindCollapseTitle()
    {
        com.google.android.material.appbar.AppBarLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            com.google.android.material.appbar.AppBarLayout v0_2 = v0_1.appBar;
            if (v0_2 != null) {
                kotlin.jvm.internal.Ref$BooleanRef v1_1 = new kotlin.jvm.internal.Ref$BooleanRef();
                v0_2.addOnOffsetChangedListener(new ut0(v1_1, this));
                android.view.View v4_1 = this.getToolBarView();
                if (v4_1 != null) {
                    android.view.View v4_2 = v4_1.findViewById(com.yunke.module_base.R$id.tvTitle);
                    if (v4_2 != null) {
                        v4_2.setOnClickListener(new m9(14, v1_1, v0_2));
                    }
                }
            }
        }
        return;
    }

    private static final void bindCollapseTitle$lambda$0(kotlin.jvm.internal.Ref$BooleanRef p1, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p2, com.google.android.material.appbar.AppBarLayout p3, int p4)
    {
        if ((p3.getTotalScrollRange() <= 0) || ((- p4) < p3.getTotalScrollRange())) {
            int v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        if (v3_2 != p1.element) {
            p1.element = v3_2;
            com.yunke.module_base.view.activity.view.AppToolBarView v1_1 = p2.getToolBarView();
            if (v1_1 != null) {
                String v2_1;
                if (v3_2 == 0) {
                    v2_1 = "客户详情";
                } else {
                    v2_1 = "回到顶部";
                }
                v1_1.setTitleText(v2_1);
            }
        }
        return;
    }

    private static final void bindCollapseTitle$lambda$1(kotlin.jvm.internal.Ref$BooleanRef p0, com.google.android.material.appbar.AppBarLayout p1, android.view.View p2)
    {
        if (p0.element) {
            p1.setExpanded(1, 1);
        }
        return;
    }

    private final void bindHeaderEntries(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p8)
    {
        int v8_5;
        org.json.JSONObject v0 = this.getPhoneConfig();
        int v1_0 = this.hideFollowButtons();
        int v8_3 = p8.h;
        if (v8_3 == 0) {
            v8_5 = 0;
        } else {
            v8_5 = v8_3.getId();
        }
        int v8_2;
        int v2 = 1;
        int v3 = 0;
        if ((v8_5 != 0) && (v8_5.length() != 0)) {
            v8_2 = 0;
        } else {
            v8_2 = 1;
        }
        android.widget.LinearLayout v4_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v4_1 != null) {
            android.widget.LinearLayout v4_2 = v4_1.layoutProgress;
            if (v4_2 != null) {
                if ((v8_2 != 0) || (v1_0 != 0)) {
                    android.widget.LinearLayout v6_0 = 8;
                } else {
                    v6_0 = 0;
                }
                v4_2.setVisibility(v6_0);
            }
        }
        android.widget.LinearLayout v4_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v4_4 != null) {
            android.widget.LinearLayout v4_5 = v4_4.llCollect;
            if (v4_5 != null) {
                if ((v8_2 != 0) || (v1_0 != 0)) {
                    int v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v4_5.setVisibility(v1_1);
            }
        }
        if ((v0 != null) && (v0.optInt("can_bind_lables_switch", -1) != 0)) {
            android.widget.LinearLayout v4_8 = 0;
        } else {
            v4_8 = 1;
        }
        android.widget.LinearLayout v6_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v6_2 != null) {
            android.widget.LinearLayout v6_3 = v6_2.layoutTagRow;
            if (v6_3 != null) {
                if ((v8_2 != 0) || (v4_8 == null)) {
                    int v8_4 = 8;
                } else {
                    v8_4 = 0;
                }
                v6_3.setVisibility(v8_4);
            }
        }
        if ((v0 != null) && (v0.optInt("SHOW_CUSTOMERDETAIL_ADD_WX", -1) != 1)) {
            int v8_8 = 0;
        } else {
            v8_8 = 1;
        }
        android.widget.LinearLayout v4_10 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v4_10 != null) {
            android.widget.LinearLayout v4_11 = v4_10.llWx;
            if (v4_11 != null) {
                int v8_9;
                if (v8_8 == 0) {
                    v8_9 = 8;
                } else {
                    v8_9 = 0;
                }
                v4_11.setVisibility(v8_9);
            }
        }
        if ((v0 != null) && (v0.optInt("SHOW_CUSTOMERDETAIL_ADD_QYWX", -1) != 1)) {
            v2 = 0;
        }
        android.widget.LinearLayout v7_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v7_2 != null) {
            android.widget.LinearLayout v7_3 = v7_2.llQywx;
            if (v7_3 != null) {
                if (v2 == 0) {
                    v3 = 8;
                }
                v7_3.setVisibility(v3);
            }
        }
        return;
    }

    private final void bindPage()
    {
        java.util.List v1_18 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v1_18 != null) {
            this.pageLoaded = 1;
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_43 = this.bindTabs(v1_18);
            Integer v3_0 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            if (v3_0 != null) {
                Integer v3_18 = v3_0.tvName;
                if (v3_18 != null) {
                    v3_18.setText(v1_18.C());
                }
            }
            Integer v3_26 = v1_18.J();
            int v4_39 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            String v5_12 = "";
            if (v4_39 != 0) {
                int v4_40 = v4_39.tvPhone;
                if (v4_40 != 0) {
                    String v6_23;
                    String v6_14 = v1_18.T();
                    if ((!kotlin.text.StringsKt.isBlank(v6_14)) && (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L(v6_14))) {
                        v6_23 = tm2.L(v6_14);
                    } else {
                        v6_23 = "";
                    }
                    v4_40.setText(v6_23);
                }
            }
            int v4_51 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            boolean v7_9 = 0;
            if (v4_51 != 0) {
                int v4_52 = v4_51.tvPhone;
                if (v4_52 != 0) {
                    int v8_55;
                    if (v3_26 == null) {
                        v8_55 = 8;
                    } else {
                        v8_55 = 0;
                    }
                    v4_52.setVisibility(v8_55);
                }
            }
            int v4_54 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            if (v4_54 != 0) {
                int v4_55 = v4_54.llCall;
                if (v4_55 != 0) {
                    int v8_56;
                    if (v3_26 == null) {
                        v8_56 = 8;
                    } else {
                        v8_56 = 0;
                    }
                    v4_55.setVisibility(v8_56);
                }
            }
            int v4_57 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            if (v4_57 != 0) {
                int v4_58 = v4_57.llSms;
                if (v4_58 != 0) {
                    Integer v3_67;
                    if (v3_26 == null) {
                        v3_67 = 8;
                    } else {
                        v3_67 = 0;
                    }
                    v4_58.setVisibility(v3_67);
                }
            }
            Integer v3_75;
            Integer v3_74 = v1_18.h;
            if (v3_74 == null) {
                v3_75 = 0;
            } else {
                v3_75 = v3_74.getLastConnectTime();
            }
            Integer v3_79;
            Integer v3_78 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v3_75);
            if (v3_78 != null) {
                v3_79 = "最后一次跟进时间：".concat(v3_78);
            } else {
                v3_79 = "";
            }
            int v8_59 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            if (v8_59 != 0) {
                int v8_60 = v8_59.tvFollowTime;
                if (v8_60 != 0) {
                    v8_60.setText(v3_79);
                }
            }
            int v8_62 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            if (v8_62 != 0) {
                int v8_63 = v8_62.tvFollowTime;
                if (v8_63 != 0) {
                    Integer v3_103;
                    if (!kotlin.text.StringsKt.isBlank(v3_79)) {
                        v3_103 = 0;
                    } else {
                        v3_103 = 8;
                    }
                    v8_63.setVisibility(v3_103);
                }
            }
            Integer v3_11;
            Integer v3_7 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_43.viewBinding());
            if (v3_7 == null) {
                v3_11 = 0;
            } else {
                v3_11 = v3_7.tvPosition;
            }
            int v8_1;
            int v8_0 = v1_18.h;
            if (v8_0 == 0) {
                v8_1 = 0;
            } else {
                v8_1 = v8_0.getPosition();
            }
            int v8_2 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v8_1);
            if (v8_2 == 0) {
                v8_2 = "";
            }
            Integer v3_19;
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_1 = v0_43.bindChip(v3_11, v8_2);
            Integer v3_16 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_1.viewBinding());
            if (v3_16 == null) {
                v3_19 = 0;
            } else {
                v3_19 = v3_16.tvCompany;
            }
            int v8_12;
            int v8_7 = v1_18.h;
            if (v8_7 == 0) {
                v8_12 = 0;
            } else {
                v8_12 = v8_7.getCompany();
            }
            int v8_15 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v8_12);
            if (v8_15 == 0) {
                v8_15 = "";
            }
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_4 = v0_1.bindChip(v3_19, v8_15);
            Integer v3_21 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_4.viewBinding());
            if (v3_21 != null) {
                Integer v3_22 = v3_21.layoutTags;
                if (v3_22 != null) {
                    int v8_18;
                    int v8_17 = v1_18.h;
                    if (v8_17 == 0) {
                        v8_18 = 0;
                    } else {
                        v8_18 = v8_17.getPosition();
                    }
                    int v8_24 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v8_18);
                    if (v8_24 == 0) {
                        v8_24 = "";
                    }
                    int v8_48;
                    if (!kotlin.text.StringsKt.isBlank(v8_24)) {
                        v8_48 = 0;
                    } else {
                        int v8_40;
                        int v8_34 = v1_18.h;
                        if (v8_34 == 0) {
                            v8_40 = 0;
                        } else {
                            v8_40 = v8_34.getCompany();
                        }
                        int v8_46 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v8_40);
                        if (v8_46 == 0) {
                            v8_46 = "";
                        }
                        if (!kotlin.text.StringsKt.isBlank(v8_46)) {
                        } else {
                            v8_48 = 8;
                        }
                    }
                    v3_22.setVisibility(v8_48);
                }
            }
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_10 = v0_4.bindHeaderEntries(v1_18);
            Integer v3_24 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_10.viewBinding());
            if (v3_24 != null) {
                Integer v3_25 = v3_24.tvProgress;
                if (v3_25 != null) {
                    int v8_49 = v1_18.z;
                    if (v8_49 == 0) {
                        int v8_50 = v1_18.h;
                        if (v8_50 == 0) {
                            v8_49 = 0;
                        } else {
                            v8_49 = v8_50.getProgress();
                        }
                    }
                    int v8_52;
                    if (v8_49 == 0) {
                        v8_52 = "";
                    } else {
                        int v9_32 = v1_18.p;
                        if (v9_32.isEmpty()) {
                            v9_32 = kotlin.collections.MapsKt.toMap(((Iterable) rw0.b));
                        }
                        v8_52 = ((String) v9_32.get(v8_49));
                        if (v8_52 == 0) {
                        }
                    }
                    if (v8_52.length() == 0) {
                        v8_52 = "选择";
                    }
                    v3_25.setText(v8_52);
                }
            }
            Integer v3_28 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_10.viewBinding());
            if (v3_28 != null) {
                Integer v3_29 = v3_28.ivProgressAi;
                if (v3_29 != null) {
                    int v9_36 = v1_18.A;
                    if (v9_36 == 0) {
                        int v9_37 = v1_18.h;
                        if (v9_37 == 0) {
                            v9_36 = 0;
                        } else {
                            v9_36 = v9_37.getProgressType();
                        }
                    }
                    if ((v9_36 == 0) || (v9_36.intValue() != 2)) {
                        int v9_39 = 8;
                    } else {
                        v9_39 = 0;
                    }
                    v3_29.setVisibility(v9_39);
                }
            }
            Integer v3_31 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_10.viewBinding());
            if (v3_31 != null) {
                Integer v3_32 = v3_31.ibCollect;
                if (v3_32 != null) {
                    int v9_41;
                    if (!v1_18.i) {
                        v9_41 = ep3.shoucangweidianji;
                    } else {
                        v9_41 = ep3.yijingshoucang;
                    }
                    v3_32.setImageResource(v9_41);
                }
            }
            Integer v3_17;
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_14 = v0_10.bindTags(v1_18.m);
            Integer v3_34 = v0_14.tab;
            if ((v3_34 != 2) && ((v3_34 != 4) && (v3_34 != 5))) {
                v3_17 = 0;
            } else {
                v3_17 = 1;
            }
            int v10_33 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_14.viewBinding());
            if (v10_33 != 0) {
                int v10_34 = v10_33.recyclerView;
                if (v10_34 != 0) {
                    String v11_4;
                    if (v3_17 == null) {
                        v11_4 = 0;
                    } else {
                        v11_4 = 8;
                    }
                    v10_34.setVisibility(v11_4);
                }
            }
            int v10_36 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) v0_14.viewBinding());
            if (v10_36 != 0) {
                int v10_37 = v10_36.wvAi;
                if (v10_37 != 0) {
                    String v11_5;
                    if (v3_17 == null) {
                        v11_5 = 8;
                    } else {
                        v11_5 = 0;
                    }
                    v10_37.setVisibility(v11_5);
                }
            }
            java.util.List v1_0;
            int v43_0;
            int v18_1;
            int v10_22;
            int v10_38 = v0_14.tab;
            if (v10_38 == 0) {
                java.util.Iterator v2_27;
                java.util.Iterator v2_26 = v1_18.h;
                if (v2_26 == null) {
                    v2_27 = 0;
                } else {
                    v2_27 = v2_26.getBookingTime();
                }
                java.util.Iterator v2_28 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v2_27);
                if (v2_28 == null) {
                    v2_28 = "暂无";
                }
                int v4_42 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v1_18.s);
                if (v4_42 == 0) {
                    v4_42 = "暂无";
                }
                String v6_16 = new ou0("下次沟通时间", v2_28, "");
                java.util.Iterator v2_30 = new ou0("客户备注", v4_42, "编辑");
                int v4_43 = new zu0[2];
                v4_43[0] = v6_16;
                v4_43[1] = v2_30;
                java.util.Iterator v2_6 = kotlin.collections.CollectionsKt.mutableListOf(v4_43);
                if (!v1_18.f.c) {
                    v2_6.add(new ou0("时间轴", "", ""));
                    int v4_25 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.CHINA).format(new java.util.Date());
                    String v6_22 = ((Iterable) v1_18.j);
                    boolean v7_35 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_22));
                    String v6_2 = v6_22.iterator();
                    int v10_0 = 0;
                    while (v6_2.hasNext()) {
                        String v12_9 = ((com.yunke.module_api.bean.TimeLineBean) v6_2.next());
                        int v13_7 = v12_9.getCreatedTime();
                        if (v13_7 == 0) {
                            v13_7 = v5_12;
                        }
                        long v14_15;
                        int v13_8 = kotlin.text.StringsKt.take(v13_7, 10);
                        int v23_1 = (kotlin.jvm.internal.Intrinsics.areEqual(v13_8, v10_0) ^ 1);
                        int v10_41 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.c0(v12_9);
                        if ((!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M.contains(Integer.valueOf(v10_41))) || ((v12_9.getCallDuration() == null) || (!v1_18.R(v12_9)))) {
                            v14_15 = 0;
                        } else {
                            v14_15 = 1;
                        }
                        wu0 v29;
                        if (v14_15 == 0) {
                            v29 = v1_18.Z(v12_9);
                        } else {
                            v29 = 0;
                        }
                        int v43_1;
                        int v9_53;
                        java.util.Iterator v45_1;
                        Iterable v44;
                        boolean v24_1;
                        if (v14_15 == 0) {
                            Integer v3_36;
                            v43_1 = v3_17;
                            Integer v3_35 = v12_9.getRecordFile();
                            if (v3_35 == null) {
                                v3_36 = 0;
                            } else {
                                v3_36 = kotlin.text.StringsKt.trim(v3_35).toString();
                            }
                            if (v3_36 == null) {
                                v3_36 = v5_12;
                            }
                            if ((v3_36.length() <= 0) || (kotlin.text.StringsKt.Y(v3_36, "http"))) {
                                Integer v3_48;
                                v44 = v6_2;
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v12_9.getShowRecord(), "1")) {
                                    if (v10_41 == 40) {
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_26;
                                        String v6_26 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.S(v12_9.getRemark());
                                        if (v6_26 != null) {
                                            int v9_47 = v6_26.optString("remark");
                                            v9_47.getClass();
                                            if (kotlin.text.StringsKt.q(v9_47, "聊天")) {
                                                String v6_27 = v6_26.optJSONObject("info");
                                                if (v6_27 != null) {
                                                    int v9_52;
                                                    if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isTestEnv()) {
                                                        v9_52 = "https://qw.yunkecn.com/QwMsg";
                                                    } else {
                                                        v9_52 = "https://testqw.yunkecn.com/QwMsg";
                                                    }
                                                    v24_1 = v14_15;
                                                    v45_1 = v2_6;
                                                    com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_24 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {kotlin.TuplesKt.to("startTime", v6_27.optString("start_time")), kotlin.TuplesKt.to("from_id", v6_27.optString("from_id")), kotlin.TuplesKt.to("toId", v6_27.optString("to_id")), kotlin.TuplesKt.to("type", v6_27.optString("type"))}))), "&", 0, 0, new t70(16), 30);
                                                    java.util.Iterator v2_35 = new StringBuilder();
                                                    v2_35.append(v9_52);
                                                    v2_35.append("?");
                                                    v2_35.append(v0_24);
                                                    v0_26 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.i0(v2_35.toString());
                                                } else {
                                                    v45_1 = v2_6;
                                                    v0_26 = v5_12;
                                                    v24_1 = v14_15;
                                                }
                                            }
                                        }
                                        v9_53 = new qf(v0_26, 4);
                                        int v30_4;
                                        if (!v24_1) {
                                            if (v10_41 == 32) {
                                                com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_28 = v12_9.getFileV();
                                                if (v0_28 == null) {
                                                    v0_28 = kotlin.collections.CollectionsKt.emptyList();
                                                }
                                                com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_29 = ((Iterable) v0_28);
                                                java.util.Iterator v2_39 = new java.util.ArrayList();
                                                com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_30 = v0_29.iterator();
                                                while (v0_30.hasNext()) {
                                                    Integer v3_59 = ((com.yunke.module_api.bean.TimelineFileGroup) v0_30.next());
                                                    String v6_35 = v3_59.getFile();
                                                    if (v6_35 == null) {
                                                        v6_35 = kotlin.collections.CollectionsKt.emptyList();
                                                    }
                                                    String v6_36 = ((Iterable) v6_35);
                                                    long v14_19 = new java.util.ArrayList();
                                                    String v6_37 = v6_36.iterator();
                                                    while (v6_37.hasNext()) {
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_35;
                                                        int v15_22 = ((com.yunke.module_api.bean.TimelineFile) v6_37.next());
                                                        String v26_1 = v0_30;
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_34 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v15_22.getValue());
                                                        if (v0_34 == null) {
                                                            v0_35 = 0;
                                                        } else {
                                                            int v15_24 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v15_22.getFileType());
                                                            if (v15_24 == 0) {
                                                                v15_24 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.G(v0_34);
                                                            }
                                                            v0_35 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.r(v0_34, v15_24);
                                                        }
                                                        if (v0_35 != null) {
                                                            v14_19.add(v0_35);
                                                        }
                                                        v0_30 = v26_1;
                                                    }
                                                    Integer v3_62;
                                                    String v26_0 = v0_30;
                                                    if (!v14_19.isEmpty()) {
                                                        Integer v3_61 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v3_59.getFieldName());
                                                        if (v3_61 == null) {
                                                            v3_61 = v5_12;
                                                        }
                                                        v3_62 = new qu0(v3_61, v14_19);
                                                    } else {
                                                        v3_62 = 0;
                                                    }
                                                    if (v3_62 != null) {
                                                        v2_39.add(v3_62);
                                                    }
                                                    v0_30 = v26_0;
                                                }
                                                v30_4 = new cv0(0, v2_39, 0, 0, 0, 0, 0, 125);
                                            } else {
                                                if (v10_41 == 43) {
                                                    com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_37 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(v12_9.getRemark());
                                                    if (v0_37 != null) {
                                                        int v35_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.X(v0_37, "checkInPicUrls");
                                                        Integer v3_64 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_37, "checkOutRemark");
                                                        if (v3_64.length() <= 0) {
                                                            v3_64 = 0;
                                                        }
                                                        Integer v3_65;
                                                        if (v3_64 == null) {
                                                            v3_65 = 0;
                                                        } else {
                                                            v3_65 = a65.a(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("签退备注："), com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v3_64));
                                                        }
                                                        int v36_4;
                                                        if (v3_65 != null) {
                                                            v36_4 = v3_65;
                                                        } else {
                                                            v36_4 = v5_12;
                                                        }
                                                        v30_4 = new cv0(0, 0, 0, 0, v35_4, v36_4, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.X(v0_37, "checkOutPicUrls"), 15);
                                                    } else {
                                                        v30_4 = new cv0(0, 0, 0, 0, 0, 0, 0, 127);
                                                    }
                                                } else {
                                                    if (v10_41 == 63) {
                                                        Integer v3_68 = v12_9.getAtUserNames();
                                                        if (v3_68 == null) {
                                                            v3_68 = kotlin.collections.CollectionsKt.emptyList();
                                                        }
                                                        Integer v3_69 = ((Iterable) v3_68);
                                                        String v6_39 = new java.util.ArrayList();
                                                        Integer v3_70 = v3_69.iterator();
                                                        while (v3_70.hasNext()) {
                                                            long v14_30 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(((String) v3_70.next()));
                                                            if (v14_30 != 0) {
                                                                v6_39.add(v14_30);
                                                            }
                                                        }
                                                        Integer v3_73 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.o(v12_9.getRemark(), v12_9.getContent()));
                                                        if (v3_73 != null) {
                                                            int v34_6 = v6_39;
                                                            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_42 = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.mapNotNull(kotlin.text.Regex.findAll$default(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.Q, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v3_73, "text"), 0, 2, 0), new t70(v1_18, 12)));
                                                            String v6_44 = ((Iterable) com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.X(v3_73, "annexList"));
                                                            long v14_26 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_44));
                                                            java.util.Iterator v2_48 = v6_44.iterator();
                                                            while (v2_48.hasNext()) {
                                                                String v6_48 = ((String) v2_48.next());
                                                                v14_26.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.r(v6_48, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.G(v6_48)));
                                                            }
                                                            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_50;
                                                            java.util.Iterator v2_50 = v3_73.optJSONObject("positioning");
                                                            Iterable v31_7 = kotlin.collections.CollectionsKt.distinct(((Iterable) kotlin.collections.CollectionsKt.plus(((java.util.Collection) com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.X(v3_73, "imgList")), ((Iterable) v0_42))));
                                                            if (!v14_26.isEmpty()) {
                                                                v0_50 = kotlin.collections.CollectionsKt.listOf(new qu0(v5_12, v14_26));
                                                            } else {
                                                                v0_50 = kotlin.collections.CollectionsKt.emptyList();
                                                            }
                                                            String v32_7 = v0_50;
                                                            int v33_7;
                                                            if (v2_50 == null) {
                                                                v33_7 = 0;
                                                            } else {
                                                                int v36_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v2_50, "address");
                                                                int v35_7 = new vu0(v36_6, v2_50.optDouble("lat", 0), v2_50.optDouble("loc", 0));
                                                                if (v36_6.length() <= 0) {
                                                                } else {
                                                                    v33_7 = v35_7;
                                                                }
                                                            }
                                                            v30_4 = new cv0(v31_7, v32_7, v33_7, v34_6, 0, 0, 0, 112);
                                                        } else {
                                                            v30_4 = new cv0(0, 0, 0, v6_39, 0, 0, 0, 119);
                                                        }
                                                    } else {
                                                        v30_4 = new cv0(0, 0, 0, 0, 0, 0, 0, 127);
                                                    }
                                                }
                                            }
                                        } else {
                                            v30_4 = new cv0(0, 0, 0, 0, 0, 0, 0, 127);
                                        }
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_55 = v30_4;
                                        java.util.Iterator v2_51;
                                        if (!v24_1) {
                                            v2_51 = v1_18.Y(v12_9, v10_41);
                                        } else {
                                            v2_51 = "电话无权限查看";
                                        }
                                        String v20_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.b0(v12_9);
                                        long v14_31 = v12_9.getCreatedTime();
                                        if (v14_31 == 0) {
                                            v14_31 = v5_12;
                                        }
                                        Integer v3_84;
                                        int v15_28 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v12_9.getUserName());
                                        if ((v15_28 != 0) && (!kotlin.text.StringsKt.q(v2_51, "操作人"))) {
                                            v3_84 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("操作人：").concat(v15_28);
                                            if (!kotlin.text.StringsKt.isBlank(v2_51)) {
                                                v3_84 = ec4.c(v3_84, "<br>", v2_51);
                                            }
                                        } else {
                                            v3_84 = v2_51;
                                        }
                                        String v27_3;
                                        int v15_31 = v24_1;
                                        boolean v24_2 = kotlin.jvm.internal.Intrinsics.areEqual(v13_8, v4_25);
                                        String v6_51 = ((String) v9_53.c);
                                        String v27_2 = v12_9.getAi();
                                        if (v27_2 == null) {
                                            v27_3 = 0;
                                        } else {
                                            v27_3 = v27_2.intValue();
                                        }
                                        String v27_4;
                                        if (v27_3 == null) {
                                            v27_4 = 0;
                                        } else {
                                            v27_4 = 1;
                                        }
                                        String v28_4;
                                        if (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v12_9.getSummary()) == null) {
                                            v28_4 = 0;
                                        } else {
                                            v28_4 = 1;
                                        }
                                        String v26_2;
                                        int v30_11 = v3_84;
                                        Iterable v46 = v4_25;
                                        if (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M.contains(Integer.valueOf(v10_41))) {
                                            if (v10_41 != 23) {
                                                if ((v10_41 != 231) && (v10_41 != 232)) {
                                                    if ((v10_41 != 271) && (v10_41 != 272)) {
                                                        v26_2 = 0;
                                                    } else {
                                                        v26_2 = v27_4;
                                                    }
                                                } else {
                                                    if ((v27_4 == null) && (v28_4 == null)) {
                                                    } else {
                                                        v26_2 = 1;
                                                    }
                                                }
                                            } else {
                                                v26_2 = v28_4;
                                            }
                                        } else {
                                            if ((v27_4 == null) || (v12_9.getCallDuration() == null)) {
                                            }
                                        }
                                        String v28_0;
                                        String v27_0;
                                        int v47;
                                        Integer v3_1;
                                        if (v15_31 == 0) {
                                            int v15_32;
                                            if (v29 == null) {
                                                v15_32 = 0;
                                            } else {
                                                v15_32 = 1;
                                            }
                                            long v21_3;
                                            long v21_2 = v12_9.getCallDuration();
                                            if (v21_2 == 0) {
                                                v21_3 = 0;
                                            } else {
                                                v21_3 = v21_2.intValue();
                                            }
                                            if ((v10_41 != 0) && ((v10_41 != 1) && ((v10_41 != 21) && (v10_41 != 31)))) {
                                                if (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L.contains(Integer.valueOf(v10_41))) {
                                                    v47 = v5_12;
                                                    if (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.N.contains(Integer.valueOf(v10_41))) {
                                                        v27_0 = v6_51;
                                                        v28_0 = v12_9;
                                                        v3_1 = v47;
                                                    } else {
                                                        int v4_68;
                                                        Integer v3_101 = new StringBuilder();
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v12_9.getImagesNum(), "个图片");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v12_9.getVoiceCallsNum(), "个语音");
                                                        v27_0 = v6_51;
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v12_9.getVideoCallsNum(), "个视频");
                                                        v28_0 = v12_9;
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v12_9.getRedPacketsNum(), "个红包");
                                                        int v4_67 = v28_0.getTransferNum();
                                                        if (v4_67 == 0) {
                                                            v4_68 = 0;
                                                        } else {
                                                            v4_68 = v4_67.intValue();
                                                        }
                                                        if (v4_68 != 0) {
                                                            v3_101.append("#");
                                                            v3_101.append(v4_68);
                                                            v3_101.append("次转账");
                                                            int v4_71 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v28_0.getTransferAmount());
                                                            if (v4_71 != 0) {
                                                                v3_101.append(",金额");
                                                                v3_101.append(v4_71);
                                                            }
                                                        }
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getVideoNum(), "个视频");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getVoiceNum(), "个语音");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getSendLocationNum(), "个定位");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getVisitingCard(), "个名片");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getFileNum(), "个文件");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getCollateNum(), "个填表");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getLinkNum(), "个链接");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getDocmsgNum(), "个微文档");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getMeetingNum(), "个会议邀请");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getVoteNum(), "个投票");
                                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.g0(v3_101, v28_0.getTodoNum(), "个待办");
                                                        v3_1 = v3_101.toString();
                                                    }
                                                } else {
                                                    Integer v3_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v12_9.getCallDurationDesc());
                                                    if (v3_3 == null) {
                                                        Integer v3_5 = Integer.valueOf(v21_3);
                                                        if (v21_3 <= 0) {
                                                            v3_5 = 0;
                                                        }
                                                        if (v3_5 == null) {
                                                            Integer v3_6 = v12_9.getCallDurationStr();
                                                            if (v3_6 != null) {
                                                                Integer v3_9 = kotlin.text.StringsKt.trim(v3_6).toString();
                                                                if (v3_9 != null) {
                                                                    v3_5 = kotlin.text.StringsKt.toIntOrNull(v3_9);
                                                                    if ((v3_5 != null) && (v3_5.intValue() > 0)) {
                                                                        if (v3_5 == null) {
                                                                            v3_3 = 0;
                                                                        } else {
                                                                            v3_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.u(v3_5.intValue());
                                                                        }
                                                                        int v4_3;
                                                                        int v4_2 = v12_9.getCallDirection();
                                                                        if (v4_2 == 0) {
                                                                            v47 = v5_12;
                                                                            v4_3 = 0;
                                                                        } else {
                                                                            v47 = v5_12;
                                                                            if (v4_2.intValue() != 1) {
                                                                                v4_3 = "呼出";
                                                                            } else {
                                                                                v4_3 = "呼入";
                                                                            }
                                                                        }
                                                                        v3_1 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v3_3, v4_3}))), " | ", 0, 0, 0, 62);
                                                                        v27_0 = v6_51;
                                                                        v28_0 = v12_9;
                                                                        if (v3_1.length() == 0) {
                                                                            if (v15_32 == 0) {
                                                                                v3_1 = v47;
                                                                            } else {
                                                                                v3_1 = "播放录音";
                                                                            }
                                                                        }
                                                                        String v28_1;
                                                                        String v12_0;
                                                                        int v4_7 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L;
                                                                        if ((!v4_7.contains(Integer.valueOf(v10_41))) && (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.N.contains(Integer.valueOf(v10_41)))) {
                                                                            if (v10_41 == 21) {
                                                                                String v5_7 = v28_0.getRemark();
                                                                                if (v5_7 == null) {
                                                                                    v5_7 = v47;
                                                                                }
                                                                                if (!kotlin.text.StringsKt.q(v5_7, "电话")) {
                                                                                    v12_0 = v28_0;
                                                                                    v28_1 = 1;
                                                                                    int v30_0;
                                                                                    int v22_0;
                                                                                    if (!v4_7.contains(Integer.valueOf(v10_41))) {
                                                                                        if ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.N.contains(Integer.valueOf(v10_41))) || ((v10_41 != 31) && (v1_18.f.i))) {
                                                                                            v22_0 = v30_11;
                                                                                            v30_0 = 0;
                                                                                        } else {
                                                                                            v22_0 = v30_11;
                                                                                            v30_0 = 1;
                                                                                        }
                                                                                    } else {
                                                                                        if (v29 == null) {
                                                                                        }
                                                                                    }
                                                                                    Iterable v31_2;
                                                                                    if (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.O.contains(Integer.valueOf(v10_41))) {
                                                                                        v31_2 = v47;
                                                                                    } else {
                                                                                        int v4_17 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v12_0.getSummary());
                                                                                        if (v4_17 != 0) {
                                                                                            v31_2 = v4_17;
                                                                                        }
                                                                                    }
                                                                                    int v35_1;
                                                                                    String v32_2 = ((String) v9_53.d);
                                                                                    int v33_2 = ((ru0) v9_53.b);
                                                                                    int v34_1 = (kotlin.jvm.internal.Intrinsics.areEqual(v12_0.getHideHourTime(), "1") ^ 1);
                                                                                    if ((v10_41 != 63) || (!kotlin.text.StringsKt.o(v2_51, "<a "))) {
                                                                                        v35_1 = 0;
                                                                                    } else {
                                                                                        v35_1 = 1;
                                                                                    }
                                                                                    v7_35.add(new yu0(v20_1, v14_31, v22_0, v23_1, v24_2, v27_0, v26_2, v3_1, v28_1, v29, v30_0, v31_2, v32_2, v33_2, v34_1, v35_1, ((java.util.List) v0_55.a), ((java.util.List) v0_55.b), ((vu0) v0_55.f), ((java.util.List) v0_55.c), v0_55.d, ((String) v0_55.g), v0_55.e));
                                                                                    v10_0 = v13_8;
                                                                                    v3_17 = v43_1;
                                                                                    v6_2 = v44;
                                                                                    v2_6 = v45_1;
                                                                                    v4_25 = v46;
                                                                                    v5_12 = v47;
                                                                                    int v9 = 4;
                                                                                }
                                                                            }
                                                                            v12_0 = v28_0;
                                                                            v28_1 = 0;
                                                                        } else {
                                                                            v12_0 = v28_0;
                                                                            v28_1 = 2;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            v3_5 = 0;
                                                        }
                                                    }
                                                }
                                            } else {
                                                v47 = v5_12;
                                                v27_0 = v6_51;
                                                v28_0 = v12_9;
                                                if (v21_3 <= 0) {
                                                } else {
                                                    v3_1 = "录音时长".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.u(v21_3));
                                                }
                                            }
                                        } else {
                                            v3_1 = v5_12;
                                            v47 = v3_1;
                                            v27_0 = v6_51;
                                            v28_0 = v12_9;
                                        }
                                    } else {
                                        if ((v10_41 != 231) && (v10_41 != 232)) {
                                            if ((v10_41 != 271) && (v10_41 != 272)) {
                                                switch (v10_41) {
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                        break;
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                        break;
                                                    case 23:
                                                    case 24:
                                                    case 25:
                                                        break;
                                                    default:
                                                        switch (v10_41) {
                                                            case 27:
                                                            case 28:
                                                            case 29:
                                                                break;
                                                            case 27:
                                                            case 28:
                                                            case 29:
                                                                break;
                                                            case 27:
                                                            case 28:
                                                            case 29:
                                                                break;
                                                            default:
                                                                v3_48 = new qf(0, 7);
                                                                v45_1 = v2_6;
                                                                v9_53 = v3_48;
                                                                v24_1 = v14_15;
                                                        }
                                                }
                                                v3_48 = v1_18.h0(v12_9, "personal");
                                            }
                                            v3_48 = v1_18.h0(v12_9, "enterprisep");
                                        }
                                    }
                                } else {
                                    v3_48 = new qf(0, 7);
                                }
                            } else {
                                Integer v3_52 = java.net.URLEncoder.encode(v3_36, "UTF-8");
                                int v15_18 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I();
                                v44 = v6_2;
                                String v6_33 = new StringBuilder();
                                v6_33.append(v15_18);
                                v6_33.append("/sub-customer/recordingDetail?file=");
                                v6_33.append(v3_52);
                                v9_53 = new qf(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.i0(v6_33.toString()), 6);
                                v45_1 = v2_6;
                            }
                        } else {
                            v43_1 = v3_17;
                            v9_53 = new qf(0, 7);
                            v45_1 = v2_6;
                            v44 = v6_2;
                        }
                    }
                    java.util.Iterator v45_0 = v2_6;
                    v43_0 = v3_17;
                    v18_1 = 1;
                    if (!v7_35.isEmpty()) {
                        v1_0 = v45_0;
                        v10_22 = 0;
                        v1_0.addAll(v7_35);
                    } else {
                        v10_22 = 0;
                        v1_0 = v45_0;
                        v1_0.add(new uu0("跟进记录", "暂无", 0));
                    }
                } else {
                    v1_0 = v2_6;
                    v43_0 = v3_17;
                    v10_22 = 0;
                    v18_1 = 1;
                }
            } else {
                if (v10_38 == 1) {
                    int v4_30;
                    int v4_26 = v1_18.h;
                    if (v4_26 != 0) {
                        String v6_4 = new java.util.ArrayList();
                        int v8_4 = ((java.util.Collection) v1_18.o);
                        if (v8_4.isEmpty()) {
                            v8_4 = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {kotlin.TuplesKt.to("company", "公司名称"), kotlin.TuplesKt.to("registCapi", "注册资本"), kotlin.TuplesKt.to("comAdress", "公司地址"), kotlin.TuplesKt.to("scope", "经营范围")}));
                        }
                        int v8_11 = ((Iterable) ((java.util.List) v8_4)).iterator();
                        while (v8_11.hasNext()) {
                            int v9_6 = ((kotlin.Pair) v8_11.next());
                            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m(((String) v9_6.component2()), v1_18.B(((String) v9_6.component1()), 1), v6_4);
                        }
                        v6_4.addAll(((java.util.Collection) com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.w(1, v4_26.getCustomValues())));
                        v4_30 = v6_4;
                    } else {
                        v4_30 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    String v6_8;
                    if (!v4_30.isEmpty()) {
                        v6_8 = kotlin.collections.CollectionsKt.listOf(new xu0("企业信息"));
                    } else {
                        v6_8 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    String v5_14;
                    int v8_14 = v1_18.h;
                    if (v8_14 != 0) {
                        if ((v1_18.f.a) && (v1_18.t())) {
                            v5_12 = "编辑";
                        }
                        String v5_13 = new zu0[1];
                        v5_13[0] = new xu0("基本信息", v5_12);
                        v5_14 = kotlin.collections.CollectionsKt.mutableListOf(v5_13);
                        int v9_12 = ((java.util.Collection) v1_18.n);
                        if (v9_12.isEmpty()) {
                            kotlin.Pair v17 = kotlin.TuplesKt.to("email", "邮箱");
                            kotlin.TuplesKt.to("qq", "QQ");
                            kotlin.TuplesKt.to("wechatID", "微信");
                            kotlin.TuplesKt.to("birthday", "生日");
                            kotlin.TuplesKt.to("gender", "性别");
                            kotlin.TuplesKt.to("groups", "群组");
                            kotlin.TuplesKt.to("cellPhone", "手机号");
                            v9_12 = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {v17, kotlin.TuplesKt.to("position", "职位")}));
                        }
                        int v9_23 = ((Iterable) ((java.util.List) v9_12));
                        int v10_20 = new java.util.ArrayList();
                        String v12_1 = v9_23.iterator();
                        while (v12_1.hasNext()) {
                            int v13_3 = v12_1.next();
                            if (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K.contains(((kotlin.Pair) v13_3).getFirst())) {
                                v10_20.add(v13_3);
                            }
                        }
                        String v12_2 = v10_20.size();
                        int v13_2 = 0;
                        while (v13_2 < v12_2) {
                            long v14_0 = v10_20.get(v13_2);
                            v13_2++;
                            long v14_1 = ((kotlin.Pair) v14_0);
                            int v15_1 = ((String) v14_1.component1());
                            long v14_3 = ((String) v14_1.component2());
                            String v16_0 = v1_18.B(v15_1, v7_9);
                            int v15_2 = kotlin.jvm.internal.Intrinsics.areEqual(v15_1, "cellPhone");
                            long v14_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v14_3);
                            if (v14_4 != 0) {
                                java.util.Iterator v2_16 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v16_0);
                                if (v2_16 != null) {
                                    v5_14.add(new uu0(v14_4, v2_16, v15_2));
                                }
                            }
                            v7_9 = 0;
                        }
                        v5_14.addAll(((java.util.Collection) com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.w(0, v8_14.getCustomValues())));
                        if ((!(v9_23 instanceof java.util.Collection)) || (!((java.util.Collection) v9_23).isEmpty())) {
                            java.util.Iterator v2_14 = v9_23.iterator();
                            while (v2_14.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((kotlin.Pair) v2_14.next()).getFirst(), "groupId")) {
                                    String v5_15 = ((java.util.Collection) v5_14);
                                    int v8_20 = new zu0[1];
                                    v8_20[0] = new xu0("微信信息", "关联微信");
                                    java.util.Iterator v2_19 = kotlin.collections.CollectionsKt.mutableListOf(v8_20);
                                    boolean v7_14 = ((Iterable) v1_18.k).iterator();
                                    while (v7_14.hasNext()) {
                                        v2_19.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.H(((com.yunke.module_api.bean.WechatFriendBean) v7_14.next()), "微信ID：", 1));
                                    }
                                    v2_19.add(new xu0("企业微信", "关联企业微信"));
                                    boolean v7_19 = ((Iterable) v1_18.l).iterator();
                                    while (v7_19.hasNext()) {
                                        v2_19.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.H(((com.yunke.module_api.bean.WechatFriendBean) v7_19.next()), "企业微信ID：", 0));
                                    }
                                    java.util.List v1_5;
                                    java.util.Iterator v2_22 = ((java.util.Collection) kotlin.collections.CollectionsKt.plus(v5_15, ((Iterable) v2_19)));
                                    java.util.List v1_1 = v1_18.h;
                                    if (v1_1 != null) {
                                        java.util.List v1_4;
                                        int v8_25 = new zu0[1];
                                        v8_25[0] = new xu0("其他信息");
                                        String v5_18 = kotlin.collections.CollectionsKt.mutableListOf(v8_25);
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("跟进人", v1_1.getUserName(), v5_18);
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("协作人", v1_1.getEditorName(), v5_18);
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("最后一次跟进时间", v1_1.getLastConnectTime(), v5_18);
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("创建时间", v1_1.getCreatedTime(), v5_18);
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("数据来源", v1_1.getCustomerSource(), v5_18);
                                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("地区", v1_1.getRegionName(), v5_18);
                                        java.util.List v1_2 = v1_1.getLastActionTime();
                                        if ((v1_2 != null) && (!kotlin.text.StringsKt.isBlank(v1_2))) {
                                            v1_4 = "已沟通";
                                        } else {
                                            v1_4 = "未沟通";
                                        }
                                        v5_18.add(new uu0("沟通状态", v1_4, 0));
                                        v1_5 = v5_18;
                                    } else {
                                        v1_5 = kotlin.collections.CollectionsKt.emptyList();
                                    }
                                    v1_0 = kotlin.collections.CollectionsKt.plus(((java.util.Collection) kotlin.collections.CollectionsKt.plus(((java.util.Collection) kotlin.collections.CollectionsKt.plus(v2_22, ((Iterable) v1_5))), ((Iterable) v6_8))), ((Iterable) kotlin.collections.CollectionsKt.plus(((java.util.Collection) kotlin.collections.CollectionsKt.plus(v2_22, ((Iterable) v1_5))), ((Iterable) v6_8))));
                                }
                            }
                        }
                        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.m("客户分组", v1_18.A(), v5_14);
                    } else {
                        v5_14 = kotlin.collections.CollectionsKt.emptyList();
                    }
                } else {
                    if (v10_38 == 3) {
                        int v9_28 = new zu0[1];
                        v9_28[0] = new xu0("关联联系人", "添加");
                        int v8_45 = kotlin.collections.CollectionsKt.mutableListOf(v9_28);
                        int v9_31 = ((Iterable) v1_18.u).iterator();
                        while (v9_31.hasNext()) {
                            int v10_28 = ((com.yunke.module_api.bean.RelationContactBean) v9_31.next());
                            String v12_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v10_28.getCellPhone());
                            if (v12_4 == null) {
                                v12_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v10_28.getPhone());
                                if (v12_4 == null) {
                                    v12_4 = "";
                                }
                            }
                            if ((v12_4.length() <= 0) || (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L(v12_4))) {
                                int v13_6 = 0;
                            } else {
                                v13_6 = 1;
                            }
                            long v14_9;
                            if (v13_6 == 0) {
                                v14_9 = "";
                            } else {
                                v14_9 = tm2.L(v12_4);
                            }
                            int v15_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v10_28.getCustomerName());
                            if (v15_5 == 0) {
                                v15_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v10_28.getName());
                                if (v15_5 == 0) {
                                    if (v14_9.length() != 0) {
                                        v15_5 = v14_9;
                                    } else {
                                        v15_5 = "未命名联系人";
                                    }
                                }
                            }
                            if ((v14_9.length() <= 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v14_9, v15_5))) {
                                v14_9 = 0;
                            }
                            int v4_37 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v14_9, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v10_28.getPosition()), com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v10_28.getCompany())}))), "  ", 0, 0, 0, 62);
                            int v10_29 = v10_28.getId();
                            if (v10_29 == 0) {
                                v10_29 = "";
                            }
                            if (v13_6 == 0) {
                                v12_4 = "";
                            }
                            v8_45.add(new su0(v10_29, v15_5, v4_37, v12_4));
                        }
                        if (v1_18.u.isEmpty()) {
                            v8_45.add(new uu0("联系人", "暂无", 0));
                        }
                        v18_1 = 1;
                        v43_0 = v3_17;
                        v10_22 = 0;
                        v1_0 = v8_45;
                    } else {
                        v1_0 = kotlin.collections.CollectionsKt.emptyList();
                        v18_1 = 1;
                        v43_0 = v3_17;
                        v10_22 = 0;
                    }
                }
            }
            java.util.Iterator v2_23;
            this.getAdapter().setList(v1_0);
            if ((v43_0 != 0) || (!v1_0.isEmpty())) {
                v2_23 = v10_22;
            } else {
                v2_23 = v18_1;
            }
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_8 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
            if (v0_8 != null) {
                com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_9 = v0_8.tvEmpty;
                if (v0_9 != null) {
                    String v6_13;
                    if (v2_23 == null) {
                        v6_13 = 8;
                    } else {
                        v6_13 = v10_22;
                    }
                    v0_9.setVisibility(v6_13);
                }
            }
            java.util.List v1_15;
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_12 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
            if (v0_12 == null) {
                v1_15 = this;
            } else {
                com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v0_13 = v0_12.tvEmpty;
                if (v0_13 == null) {
                } else {
                    java.util.Iterator v2_25;
                    v1_15 = this;
                    if (this.tab != 0) {
                        v2_25 = "暂无信息";
                    } else {
                        v2_25 = "暂无跟进记录";
                    }
                    v0_13.setText(v2_25);
                }
            }
            java.util.List v1_16 = v1_15.paintTabs();
            if (v43_0 != 0) {
                v1_16.showWebPage();
            }
        }
        return;
    }

    private final void bindTabs(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p13)
    {
        boolean v1_12;
        java.util.Map$Entry v0_0 = p13.f;
        boolean v1_0 = p13.h;
        if (!v1_0) {
            v1_12 = 0;
        } else {
            v1_12 = v1_0.getId();
        }
        boolean v1_5;
        int v3_7 = 1;
        if ((v1_12) && (v1_12.length() != 0)) {
            v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        boolean v5_5;
        kotlin.Pair v6 = kotlin.TuplesKt.to(Integer.valueOf(0), Boolean.valueOf((this.hideFollowTab() ^ 1)));
        kotlin.TuplesKt.to(Integer.valueOf(1), Boolean.TRUE);
        Boolean v4_4 = Integer.valueOf(3);
        if ((!v0_0.d) || (v1_5)) {
            v5_5 = 0;
        } else {
            v5_5 = 1;
        }
        int v13_5;
        kotlin.TuplesKt.to(v4_4, Boolean.valueOf(v5_5));
        kotlin.TuplesKt.to(Integer.valueOf(2), Boolean.valueOf(p13.t));
        Integer vtmp15 = Integer.valueOf(4);
        if ((!v0_0.e) || (!p13.J())) {
            v13_5 = 0;
        } else {
            v13_5 = 1;
        }
        kotlin.TuplesKt.to(vtmp15, Boolean.valueOf(v13_5));
        int v13_8 = Integer.valueOf(5);
        if ((!v0_0.f) || (v1_5)) {
            v3_7 = 0;
        }
        int v13_10 = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[] {v6, kotlin.TuplesKt.to(v13_8, Boolean.valueOf(v3_7))}));
        java.util.Map$Entry v0_8 = this.tabViews().entrySet().iterator();
        while (v0_8.hasNext()) {
            boolean v1_7 = ((java.util.Map$Entry) v0_8.next());
            int v3_2 = ((Number) v1_7.getKey()).intValue();
            boolean v1_11 = ((android.view.View) ((kotlin.Triple) v1_7.getValue()).getFirst());
            if (v1_11) {
                int v3_6;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_10.get(Integer.valueOf(v3_2)), Boolean.TRUE)) {
                    v3_6 = 8;
                } else {
                    v3_6 = 0;
                }
                v1_11.setVisibility(v3_6);
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_10.get(Integer.valueOf(this.tab)), Boolean.TRUE)) {
            int v13_11 = v13_10.entrySet();
            v13_11.getClass();
            int v13_12 = v13_11.iterator();
            while (v13_12.hasNext()) {
                java.util.Map$Entry v0_3 = ((java.util.Map$Entry) v13_12.next());
                boolean v1_2 = v0_3.getValue();
                v1_2.getClass();
                if (((Boolean) v1_2).booleanValue()) {
                    int v13_1 = v0_3.getKey();
                    v13_1.getClass();
                    this.tab = ((Number) v13_1).intValue();
                    return;
                }
            }
            br2.w("Collection contains no element matching the predicate.");
        }
        return;
    }

    private final void bindTags(java.util.List p7)
    {
        android.widget.LinearLayout v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.LinearLayout v0_2 = v0_1.llCustomerTags;
            if (v0_2 != null) {
                v0_2.removeAllViews();
                java.util.Iterator v7_2 = ((Iterable) p7).iterator();
                while (v7_2.hasNext()) {
                    boolean v1_2 = ((com.yunke.module_api.bean.CustomerTagBean) v7_2.next());
                    android.widget.TextView v2_0 = v1_2.getLabelName();
                    if (v2_0 != null) {
                        if (kotlin.text.StringsKt.isBlank(v2_0)) {
                            v2_0 = 0;
                        }
                        if (v2_0 != null) {
                            int v5 = 0;
                            android.view.View v3_2 = this.getLayoutInflater().inflate(ap3.item_customer_tag, v0_2, 0);
                            ((android.widget.TextView) v3_2.findViewById(jo3.tvTag)).setText(v2_0);
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getActionLabels(), "AI")) {
                                v5 = 8;
                            }
                            ((android.widget.TextView) v3_2.findViewById(jo3.tvAi)).setVisibility(v5);
                            v0_2.addView(v3_2);
                        }
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit c0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$7(p0);
    }

    private final boolean checkCanEdit()
    {
        boolean v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if ((!v0_1) || (v0_1.t())) {
            return 1;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "协作人不允许编辑", 0, 4, 0);
            return 0;
        }
    }

    private final void confirmDelete()
    {
        this.waitingDelete = 1;
        androidx.lifecycle.MutableLiveData v9_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v9_4 != null) {
            ot0 v0_1;
            ot0 v0_8 = v9_4.h;
            if (v0_8 == null) {
                v0_1 = 0;
            } else {
                v0_1 = v0_8.getId();
            }
            if ((v0_1 != null) && (v0_1.length() != 0)) {
                if (v9_4.f.g) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new pv0(v9_4, 0), 2, 0);
                    return;
                } else {
                    v9_4.e.postValue(new ot0(3, 0, 0));
                    return;
                }
            } else {
                v9_4.getToastLd().postValue("暂无客户信息，无法删除");
            }
        }
        return;
    }

    private final void confirmDeleteContact(su0 p5)
    {
        new com.yunke.aioutbound.view.main.customer.detail.CustomerConfirmPopup(this, "删除联系人".concat(p5.b), new l2(12, this, p5)).q();
        return;
    }

    private static final kotlin.Unit confirmDeleteContact$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p9, su0 p10)
    {
        androidx.lifecycle.MutableLiveData v9_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p9.viewModel());
        if (v9_2 != null) {
            int v0_0;
            p10.getClass();
            int v0_1 = v9_2.h;
            if (v0_1 == 0) {
                v0_0 = 0;
            } else {
                v0_0 = v0_1.getId();
            }
            if ((v0_0 != 0) && ((v0_0.length() != 0) && (!kotlin.text.StringsKt.isBlank(p10.a)))) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new iv0(v9_2, v0_0, p10, 0), 2, 0);
            } else {
                v9_2.getToastLd().postValue("暂无联系人信息");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean copyText(CharSequence p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            String v2_2 = p2.toString();
            if (v2_2 == null) {
            } else {
                v2_1 = kotlin.text.StringsKt.trim(v2_2).toString();
            }
        }
        if (v2_1 == null) {
            v2_1 = "";
        }
        if (v2_1.length() > 0) {
            com.yunke.lib_common.util.AppUtil.INSTANCE.copyText(v2_1, this);
        }
        return 1;
    }

    public static synthetic kotlin.Unit d0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$19(p0);
    }

    public static synthetic kotlin.Unit e0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void editRemark()
    {
        if (this.checkCanEdit()) {
            tt0 v1_1;
            tt0 v1_5 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
            String v2 = "";
            if (v1_5 == null) {
                v1_1 = 0;
            } else {
                v1_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v1_5.s);
                if (v1_1 == null) {
                    v1_1 = "";
                }
            }
            if (v1_1 != null) {
                v2 = v1_1;
            }
            jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.CustomerRemarkPopup(this, v2, new tt0(this, 3)), 1);
            return;
        } else {
            return;
        }
    }

    private static final kotlin.Unit editRemark$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p6, String p7)
    {
        p7.getClass();
        androidx.lifecycle.MutableLiveData v6_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p6.viewModel());
        if (v6_2 != null) {
            kotlinx.coroutines.CoroutineScope v0_0;
            p7.getClass();
            kotlinx.coroutines.CoroutineScope v0_2 = v6_2.h;
            if (v0_2 == null) {
                v0_0 = 0;
            } else {
                v0_0 = v0_2.getId();
            }
            if ((v0_0 != null) && (v0_0.length() != 0)) {
                String v7_2 = kotlin.text.StringsKt.trim(p7).toString();
                if (v7_2.length() != 0) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new tv0(v6_2, v7_2, v0_0, 0), 2, 0);
                } else {
                    v6_2.getToastLd().postValue("请输入客户备注");
                }
            } else {
                v6_2.getToastLd().postValue("暂无客户信息");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit f0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, kotlin.Pair p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final void filterTimeline()
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.TimelineFilterPopup(this, kotlin.collections.CollectionsKt.plus(((java.util.Collection) kotlin.collections.CollectionsKt.listOf(kotlin.TuplesKt.to("全部", Integer.valueOf(-1)))), ((Iterable) com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.S)), v0_1.B, new rt0(v0_1, 0)), 0);
            return;
        } else {
            return;
        }
    }

    private static final kotlin.Unit filterTimeline$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p0, java.util.List p1)
    {
        p1.getClass();
        p0.getClass();
        p0.B = p1;
        p0.U(1);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit g0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p0, int p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.pickProgress$lambda$0(p0, p1);
    }

    private final com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter getAdapter()
    {
        return ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter) this.adapter$delegate.getValue());
    }

    private final org.json.JSONObject getPhoneConfig()
    {
        return ((org.json.JSONObject) this.phoneConfig$delegate.getValue());
    }

    public static synthetic kotlin.Unit h0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.showDeleteDialog$lambda$0(p0, p1);
    }

    private final boolean hideFollowButtons()
    {
        int v3_1 = this.getPhoneConfig();
        if ((v3_1 == 0) || (v3_1.optInt("hide_customerdetail_follow_btn", -1) != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean hideFollowTab()
    {
        int v3_1 = this.getPhoneConfig();
        if ((v3_1 == 0) || (v3_1.optInt("hide_customerdetail_follow", -1) != 1)) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean hideOthersCalls(org.json.JSONObject p3)
    {
        int v2_4 = p3.optString("timeLineMsg");
        v2_4.getClass();
        int v0 = 0;
        if (!kotlin.text.StringsKt.isBlank(v2_4)) {
            try {
                int v2_1 = kotlin.Result.constructor-impl(new org.json.JSONObject(v2_4));
            } catch (int v2_2) {
                v2_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            }
            if (kotlin.Result.isFailure-impl(v2_1)) {
                v2_1 = 0;
            }
            int v2_5 = ((org.json.JSONObject) v2_1);
            if (v2_5 != 0) {
                if ((v2_5.optInt("config") == 2) && (v2_5.optInt("item") == 1)) {
                    v0 = 1;
                }
                return v0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static synthetic kotlin.Unit i0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$15(p0);
    }

    private static final kotlin.Unit initData$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, ou0 p1)
    {
        p1.getClass();
        p0.onActionRow(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$1(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p2, xu0 p3)
    {
        p3.getClass();
        String v3_1 = p3.b;
        switch (v3_1.hashCode()) {
            case 893957:
                if (v3_1.equals("添加")) {
                    p2.openAssist("relation", 0);
                } else {
                }
                break;
            case 1045307:
                if (v3_1.equals("编辑")) {
                    p2.openEdit();
                } else {
                }
                break;
            case 653522676:
                if (v3_1.equals("关联微信")) {
                    p2.openAssist("wechat", 0);
                } else {
                }
                break;
            case 843231149:
                if (v3_1.equals("关联企业微信")) {
                    p2.openAssist("qywechat", 0);
                } else {
                }
                break;
            default:
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$10(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, yu0 p1)
    {
        p1.getClass();
        p0.openTimelineLink(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$11(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, yu0 p1)
    {
        p1.getClass();
        p0.playTimelineAudio(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$12(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, android.widget.ImageView p1, java.util.List p2, int p3)
    {
        p1.getClass();
        p2.getClass();
        p0.showTimelineImages(p1, p2, p3);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$13(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, pu0 p1)
    {
        p1.getClass();
        p0.openTimelineFile(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$14(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, vu0 p1)
    {
        p1.getClass();
        p0.openTimelineLocation(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$2(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, su0 p1)
    {
        p1.getClass();
        p0.showContactMenu(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$3(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.filterTimeline();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$4(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.pickTimelineDate();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$5(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p2)
    {
        p2.openAssist("follow", 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$6(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.V();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$7(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.openSms();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$8(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, uu0 p2)
    {
        p2.getClass();
        com.yunke.lib_common.util.AppUtil.INSTANCE.copyText(p2.b, p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit initData$lambda$9(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, tu0 p1)
    {
        p1.getClass();
        p0.openWechatChat(p1.d);
        return kotlin.Unit.INSTANCE;
    }

    private final boolean isBlacklisted(String p9)
    {
        Throwable v1 = 0;
        if (!kotlin.text.StringsKt.isBlank(p9)) {
            try {
                boolean v8_4;
                boolean v8_1 = this.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.blackname/blackname"), 0, "number=?", new String[] {p9}), 0);
            } catch (Throwable v0_4) {
                v8_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
                if (kotlin.Result.isFailure-impl(v8_4)) {
                    v8_4 = Boolean.FALSE;
                }
                return ((Boolean) v8_4).booleanValue();
            }
            if (v8_1) {
                try {
                    int v9_3;
                    if (v8_1.getCount() <= 0) {
                        v9_3 = 0;
                    } else {
                        v9_3 = 1;
                    }
                } catch (Throwable v0_2) {
                    int v9_2 = v0_2;
                    try {
                        throw v9_2;
                    } catch (Throwable v0_3) {
                        kotlin.io.CloseableKt.closeFinally(v8_1, v9_2);
                        throw v0_3;
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v8_1, 0);
                if (v9_3 == 1) {
                    v1 = 1;
                }
            }
            v8_4 = kotlin.Result.constructor-impl(Boolean.valueOf(v1));
        } else {
            return 0;
        }
    }

    public static synthetic kotlin.Unit j0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.pickTimelineDate$lambda$1(p0);
    }

    public static synthetic kotlin.Unit k0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, uu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$8(p0, p1);
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$10(p0);
    }

    public static synthetic kotlin.Unit l0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$17(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, String p1, String p2)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.pickTimelineDate$lambda$0(p0, p1, p2);
    }

    public static synthetic void m0(kotlin.jvm.internal.Ref$BooleanRef p0, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, com.google.android.material.appbar.AppBarLayout p2, int p3)
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.bindCollapseTitle$lambda$0(p0, p1, p2, p3);
        return;
    }

    private final java.util.List moreMenuItems(boolean p6)
    {
        org.json.JSONObject v0 = this.getPhoneConfig();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        String v2_9 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if ((v2_9 == null) || ((v2_9.f.a) && (v2_9.t()))) {
            v1_1.add("编辑客户资料");
        }
        if ((!kotlin.text.StringsKt.q(com.yunke.lib_http.account.AccountManage.INSTANCE.getUrl(), "youao")) && ((v0 == null) || (v0.optInt("hasCustomerGroupAuth", -1) == 1))) {
            v1_1.add("变更分组");
        }
        if (this.showLiveRecord(v0)) {
            v1_1.add("现场录音");
        }
        if ((v0 == null) || (v0.optInt("USE_BLACK_NUMBER", -1) == 1)) {
            String v5_5;
            if (!p6) {
                v5_5 = "加入黑名单";
            } else {
                v5_5 = "移出黑名单";
            }
            v1_1.add(v5_5);
        }
        if ((v0 == null) || (v0.optInt("hide_change_user", 1) == 0)) {
            v1_1.add("变更跟进人");
        }
        if ((v0 == null) || (v0.optInt("hide_collaborator_add", -1) != 1)) {
            v1_1.add("添加协作人");
        }
        if ((v0 == null) || (v0.optInt("hide_collaborator_del", -1) != 1)) {
            v1_1.add("删除协作人");
        }
        if ((v0 == null) || (v0.optInt("can_bind_lables_switch", -1) == 0)) {
            v1_1.add("打标签");
        }
        if ((v0 != null) && (v0.optInt("use_custom_customer_url", -1) == 1)) {
            v1_1.add("订单");
        }
        if ((v0 == null) || (v0.optInt("hasDeleteCustomerAuth", -1) != 0)) {
            v1_1.add("删除该客户");
            return v1_1;
        } else {
            return v1_1;
        }
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit n0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$4(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit o0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$4$1(p0, p1);
    }

    private final void onActionRow(ou0 p2)
    {
        String v2_1 = p2.a;
        switch (v2_1.hashCode()) {
            case 21237045:
                if (v2_1.equals("写跟进")) {
                    this.openAssist("follow", 0);
                    return;
                } else {
                }
            case 26310774:
                if (v2_1.equals("时间轴")) {
                    this.filterTimeline();
                    return;
                } else {
                }
            case 723734102:
                if (v2_1.equals("客户备注")) {
                    this.editRemark();
                    return;
                } else {
                }
            case 1173614287:
                if (v2_1.equals("下次沟通时间")) {
                    this.pickBooking();
                    return;
                } else {
                }
            default:
        }
        return;
    }

    private final void openAssist(String p9, boolean p10)
    {
        java.util.ArrayList v1_0;
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("type", p9);
        java.util.ArrayList v1_13 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        java.util.ArrayList v3_0 = 0;
        if (v1_13 == null) {
            v1_0 = 0;
        } else {
            java.util.ArrayList v1_1 = v1_13.h;
            if (v1_1 == null) {
                v1_0 = 0;
            } else {
                v1_0 = v1_1.getId();
            }
            if (v1_0 == null) {
                v1_0 = "";
            }
        }
        if (v1_0 == null) {
            v1_0 = "";
        }
        java.util.ArrayList v1_5;
        v0_1.putString("id", v1_0);
        java.util.ArrayList v1_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v1_4 == null) {
            v1_5 = 0;
        } else {
            v1_5 = v1_4.T();
        }
        if (v1_5 == null) {
            v1_5 = "";
        }
        v0_1.putString("phoneNumber", v1_5);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p9, "tag")) {
            java.util.ArrayList v1_9 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
            if (v1_9 != null) {
                v3_0 = v1_9.m;
            }
            if (v3_0 == null) {
                v3_0 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.ArrayList v3_1 = ((Iterable) v3_0);
            java.util.ArrayList v1_11 = new java.util.ArrayList();
            java.util.ArrayList v3_2 = v3_1.iterator();
            while (v3_2.hasNext()) {
                int v4_0 = v3_2.next();
                if (com.yunke.module_api.bean.CustomerCreateBeanKt.bindId(((com.yunke.module_api.bean.CustomerTagBean) v4_0)).length() > 0) {
                    v1_11.add(v4_0);
                }
            }
            java.util.ArrayList v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_11));
            int v4_5 = v1_11.size();
            int v5_0 = 0;
            String v6_3 = 0;
            while (v6_3 < v4_5) {
                String v7_0 = v1_11.get(v6_3);
                v6_3++;
                v3_4.add(com.yunke.module_api.bean.CustomerCreateBeanKt.bindId(((com.yunke.module_api.bean.CustomerTagBean) v7_0)));
            }
            v0_1.putStringArrayList("assistTagIds", new java.util.ArrayList(v3_4));
            java.util.ArrayList v3_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_11));
            int v4_9 = v1_11.size();
            while (v5_0 < v4_9) {
                String v6_0 = v1_11.get(v5_0);
                v5_0++;
                String v6_2 = ((com.yunke.module_api.bean.CustomerTagBean) v6_0).getLabelName();
                if (v6_2 == null) {
                    v6_2 = "";
                }
                v3_7.add(v6_2);
            }
            v0_1.putStringArrayList("assistTagNames", new java.util.ArrayList(v3_7));
        }
        if (p10 == null) {
            com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.Companion.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build(qs0.a(p9)).with(v0_1).navigation(this);
            return;
        } else {
            com.yunke.aioutbound.view.main.customer.assist.CustomerAssistActivity.Companion.getClass();
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build(qs0.a(p9)).with(v0_1).navigation(this, 4201);
            return;
        }
    }

    private final void openEdit()
    {
        int v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if ((v0_1 != 0) && ((!v0_1.f.a) || (!v0_1.t()))) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "协作人不允许编辑", 0, 4, 0);
            return;
        } else {
            com.alibaba.android.arouter.facade.Postcard v7_3;
            com.alibaba.android.arouter.facade.Postcard v7_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
            if (v7_2 == null) {
                v7_3 = 0;
            } else {
                v7_3 = v7_2.T();
            }
            if (v7_3 == null) {
                v7_3 = "";
            }
            if (!kotlin.text.StringsKt.isBlank(v7_3)) {
                int v0_4 = new android.os.Bundle();
                v0_4.putString("phoneNumber", v7_3);
                com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/CreateCustomerActivity").with(v0_4).navigation(this, 4202);
                return;
            } else {
                return;
            }
        }
    }

    private final void openPersonnel(yt0 p3)
    {
        this.personPick = p3;
        com.alibaba.android.arouter.facade.Postcard v3_3 = new android.os.Bundle();
        v3_3.putString("type", "pick");
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/PersonnelActivity").with(v3_3).navigation(this);
        return;
    }

    private final void openSms()
    {
        com.yunke.lib_common.util.ToastUtils v1_2;
        com.yunke.lib_common.util.ToastUtils v1_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.T();
        }
        if (v1_2 == null) {
            v1_2 = "";
        }
        if (!kotlin.text.StringsKt.isBlank(v1_2)) {
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v2_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
            if ((v2_2 != null) && (v2_2.J() == 1)) {
                try {
                    this.startActivity(new android.content.Intent("android.intent.action.SENDTO", android.net.Uri.parse("smsto:".concat(v1_2))));
                    Throwable v0_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (Throwable v0_5) {
                    v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
                }
                if (kotlin.Result.exceptionOrNull-impl(v0_4) != null) {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "未找到可发送短信的应用", 0, 4, 0);
                }
                return;
            }
        }
        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "该客户没有保存号码！", 0, 4, 0);
        return;
    }

    private final void openTimelineFile(pu0 p7)
    {
        com.yunke.lib_common.util.ToastUtils v0_0 = p7.b;
        if (!kotlin.text.StringsKt.isBlank(v0_0)) {
            if (!kotlin.text.StringsKt.q(p7.c, "2")) {
                try {
                    this.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(v0_0)));
                    Throwable v7_4 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (com.yunke.lib_common.util.ToastUtils v0_2) {
                    v7_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
                }
                if (kotlin.Result.exceptionOrNull-impl(v7_4) != null) {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "没有可以打开该文件的应用", 0, 4, 0);
                }
            } else {
                com.lxj.xpopup.core.ImageViewerPopupView v6_3 = new fj2(this).c(0, 0, kotlin.collections.CollectionsKt.arrayListOf(new Object[] {v0_0})), new mc4(4));
                v6_3.I = 0;
                v6_3.n();
                return;
            }
        }
        return;
    }

    private final void openTimelineLink(yu0 p11)
    {
        String v0_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            int v1_7 = p11.m;
            int v2_1 = p11.f;
            String v3_8 = p11.n;
            if ((v1_7.length() <= 0) || (v0_4.q(v1_7))) {
                if (v3_8 == null) {
                    java.util.ArrayList v10_3;
                    if (v1_7.length() != 0) {
                        v10_3 = "聊天记录";
                    } else {
                        v10_3 = p11.a;
                    }
                    this.openWeb(v10_3, v2_1);
                    return;
                } else {
                    java.util.ArrayList v10_4 = new java.util.ArrayList;
                    v10_4();
                    kotlin.Pair v11_1 = v3_8.b;
                    String v0_5 = v3_8.a;
                    if ((v3_8.c) && ((v0_5.length() > 0) && (v11_1.length() > 0))) {
                        int v1_5 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                        kotlin.Pair v11_3 = s12.l(qq0.m("userId=", v1_5.getUserId(), "&token=", v1_5.getToken(), "&wxId="), android.net.Uri.encode(v0_5), "&talkerId=", android.net.Uri.encode(v11_1), "&type=4");
                        String v0_7 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I();
                        int v1_10 = new StringBuilder();
                        v1_10.append(v0_7);
                        v1_10.append("/work-phone/transactionalAnalysis?");
                        v1_10.append(v11_3);
                        v10_4.add(kotlin.TuplesKt.to("沟通分析", v1_10.toString()));
                        int v1_14 = new StringBuilder();
                        v1_14.append(v0_7);
                        v1_14.append("/work-phone/communicationTopics?");
                        v1_14.append(v11_3);
                        v10_4.add(kotlin.TuplesKt.to("沟通话题", v1_14.toString()));
                    }
                    v10_4.add(kotlin.TuplesKt.to("沟通记录", v2_1));
                    kotlin.Pair v11_9 = new android.content.Intent(this, com.yunke.aioutbound.view.main.customer.detail.CustomerChatActivity);
                    String v0_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_4));
                    int v1_16 = v10_4.size();
                    int v2_0 = 0;
                    String v3_4 = 0;
                    while (v3_4 < v1_16) {
                        String v4_0 = v10_4.get(v3_4);
                        v3_4++;
                        v0_12.add(((String) ((kotlin.Pair) v4_0).getFirst()));
                    }
                    v11_9.putStringArrayListExtra("titles", new java.util.ArrayList(v0_12));
                    String v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_4));
                    int v1_1 = v10_4.size();
                    while (v2_0 < v1_1) {
                        String v3_0 = v10_4.get(v2_0);
                        v2_0++;
                        v0_1.add(((String) ((kotlin.Pair) v3_0).getSecond()));
                    }
                    java.util.ArrayList v10_1 = new java.util.ArrayList;
                    v10_1(v0_1);
                    v11_9.putStringArrayListExtra("urls", v10_1);
                    this.startActivity(v11_9);
                    return;
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "没有权限查看聊天信息", 0, 4, 0);
                return;
            }
        } else {
            return;
        }
    }

    private final void openTimelineLocation(vu0 p7)
    {
        com.yunke.lib_common.util.ToastUtils v0_0 = p7.b;
        String v2_0 = p7.c;
        int v4_1 = new StringBuilder();
        v4_1.append(v0_0);
        v4_1.append(",");
        v4_1.append(v2_0);
        com.yunke.lib_common.util.ToastUtils v0_7 = v4_1.toString();
        Throwable v7_2 = android.net.Uri.encode(p7.a);
        com.yunke.lib_common.util.ToastUtils v0_1 = qq0.m("geo:", v0_7, "?q=", v0_7, "(");
        v0_1.append(v7_2);
        v0_1.append(")");
        try {
            this.startActivity(new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(v0_1.toString())));
            Throwable v7_7 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (com.yunke.lib_common.util.ToastUtils v0_4) {
            v7_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        }
        if (kotlin.Result.exceptionOrNull-impl(v7_7) != null) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "未找到地图应用", 0, 4, 0);
        }
        return;
    }

    private final void openWeb(String p3, String p4)
    {
        if (!kotlin.text.StringsKt.isBlank(p4)) {
            android.os.Bundle v0_2 = new android.os.Bundle();
            v0_2.putString("url", p4);
            v0_2.putString("title", p3);
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AgreementWebActivity").with(v0_2).navigation(this);
            return;
        } else {
            return;
        }
    }

    private final void openWechatChat(String p15)
    {
        if (!kotlin.text.StringsKt.isBlank(p15)) {
            if (com.yunke.lib_common.util.AppUtil.INSTANCE.isAppInstalled(this, "com.tencent.mm")) {
                try {
                    Throwable v14_1 = new android.content.Intent;
                    v14_1("android.intent.action.MAIN");
                    v14_1.addFlags(268468224);
                    v14_1.putExtra("nofification_type", "new_msg_nofification");
                    v14_1.putExtra("Contact_User", "");
                    v14_1.putExtra("Main_User", p15);
                    v14_1.putExtra("biz_chat_from_scene", 4);
                    v14_1.setComponent(new android.content.ComponentName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI"));
                    this.startActivity(v14_1);
                    Throwable v14_3 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (Throwable v0_9) {
                    v14_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
                }
                if (kotlin.Result.exceptionOrNull-impl(v14_3) != null) {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "未检测到可用软件，请联系管理员。", 0, 4, 0);
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "未检测到可用软件，请联系管理员。", 0, 4, 0);
                return;
            }
        }
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.showMore$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit p0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, yu0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$10(p0, p1);
    }

    private final void paintTabs()
    {
        int v0_1 = android.graphics.Color.parseColor("#0A66FF");
        int v1_1 = android.graphics.Color.parseColor("#A3A3A3");
        java.util.Iterator v2_0 = this.tabViews().entrySet().iterator();
        while (v2_0.hasNext()) {
            android.view.View v3_2 = ((java.util.Map$Entry) v2_0.next());
            int v4_2 = ((Number) v3_2.getKey()).intValue();
            android.view.View v3_4 = ((kotlin.Triple) v3_2.getValue());
            int v5_1 = ((android.widget.TextView) v3_4.getSecond());
            if (v5_1 != 0) {
                int v6_1;
                if (this.tab != v4_2) {
                    v6_1 = v1_1;
                } else {
                    v6_1 = v0_1;
                }
                v5_1.setTextColor(v6_1);
            }
            android.view.View v3_6 = ((android.view.View) v3_4.getThird());
            if (v3_6 != null) {
                int v4_3;
                if (this.tab != v4_2) {
                    v4_3 = 4;
                } else {
                    v4_3 = 0;
                }
                v3_6.setVisibility(v4_3);
            }
        }
        return;
    }

    private static final org.json.JSONObject phoneConfig_delegate$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return p0.readPhoneConfig();
    }

    private final void pickBooking()
    {
        jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.CustomerBookingPopup(this, new tt0(this, 1)), 0);
        return;
    }

    private static final kotlin.Unit pickBooking$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p10, java.util.Calendar p11)
    {
        p11.getClass();
        String v11_6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.CHINA).format(p11.getTime());
        androidx.lifecycle.MutableLiveData v10_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p10.viewModel());
        if (v10_2 != null) {
            java.util.LinkedHashMap v0_6;
            v11_6.getClass();
            String v11_3 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("bookingTime", v11_6), kotlin.TuplesKt.to("actState", Integer.valueOf(1))}));
            java.util.LinkedHashMap v0_5 = v10_2.h;
            if (v0_5 == null) {
                v0_6 = 0;
            } else {
                v0_6 = v0_5.getId();
            }
            if ((v0_6 != null) && (v0_6.length() != 0)) {
                String v2_6;
                java.util.LinkedHashMap v0_10 = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("id", v0_6), kotlin.TuplesKt.to("cellPhone", v10_2.T())}));
                String v2_5 = v10_2.h;
                if (v2_5 == null) {
                    v2_6 = 0;
                } else {
                    v2_6 = v2_5.getCustomerName();
                }
                String v2_7 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v2_6);
                if (v2_7 != null) {
                    v0_10.put("customerName", v2_7);
                }
                v0_10.putAll(v11_3);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v10_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new wv0(v10_2, v0_10, 0), 2, 0);
            } else {
                v10_2.getToastLd().postValue("暂无客户信息");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void pickDeleteSea(java.util.List p4)
    {
        jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.CustomerDeleteSeaPopup(this, p4, new tt0(this, 19)), 0);
        return;
    }

    private static final kotlin.Unit pickDeleteSea$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, com.yunke.module_api.bean.DeleteRuleSea p1)
    {
        String v1_2;
        if (p1 == null) {
            v1_2 = 0;
        } else {
            String v1_1 = p1.getId();
            if (v1_1 == null) {
            } else {
                v1_2 = String.valueOf(v1_1.intValue());
            }
        }
        p0.showDeleteDialog(v1_2);
        return kotlin.Unit.INSTANCE;
    }

    private final void pickEditor()
    {
        java.util.ArrayList v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        java.util.ArrayList v1_0 = 0;
        if (v0_1 != null) {
            java.util.ArrayList v3_4;
            java.util.ArrayList v3_9 = v0_1.h;
            if (v3_9 == null) {
                v3_4 = 0;
            } else {
                java.util.ArrayList v3_3 = v3_9.getEditorID();
                if (v3_3 == null) {
                } else {
                    v3_4 = kotlin.text.StringsKt.S(v3_3, new String[] {",", "，"}), 0, 6);
                }
            }
            if (v3_4 == null) {
                v3_4 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.ArrayList v3_5 = ((Iterable) v3_4);
            String v7_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_5));
            java.util.ArrayList v3_6 = v3_5.iterator();
            while (v3_6.hasNext()) {
                v7_4.add(kotlin.text.StringsKt.trim(((String) v3_6.next())).toString());
            }
            java.util.ArrayList v3_8 = new java.util.ArrayList();
            int v8_7 = v7_4.size();
            int v9_1 = 0;
            while (v9_1 < v8_7) {
                Object v10 = v7_4.get(v9_1);
                v9_1++;
                if (((String) v10).length() > 0) {
                    v3_8.add(v10);
                }
            }
            java.util.ArrayList v0_2 = v0_1.h;
            if (v0_2 != null) {
                java.util.ArrayList v0_3 = v0_2.getEditorName();
                if (v0_3 != null) {
                    v1_0 = kotlin.text.StringsKt.S(v0_3, new String[] {",", "，"}), 0, 6);
                }
            }
            if (v1_0 == null) {
                v1_0 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.ArrayList v1_2 = ((Iterable) v1_0);
            java.util.ArrayList v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_2));
            java.util.ArrayList v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                v0_5.add(kotlin.text.StringsKt.trim(((String) v1_3.next())).toString());
            }
            v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_8));
            int v4_9 = v3_8.size();
            int v5_4 = 0;
            int v6_0 = 0;
            while (v6_0 < v4_9) {
                String v7_0 = v3_8.get(v6_0);
                v6_0++;
                int v8_0 = (v5_4 + 1);
                if (v5_4 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v5_2;
                String v7_1 = ((String) v7_0);
                if ((v5_4 < 0) || (v5_4 >= v0_5.size())) {
                    v5_2 = v7_1;
                } else {
                    v5_2 = v0_5.get(v5_4);
                }
                v1_0.add(kotlin.TuplesKt.to(v7_1, v5_2));
                v5_4 = v8_0;
            }
        }
        if (v1_0 == null) {
            v1_0 = kotlin.collections.CollectionsKt.emptyList();
        }
        if (!v1_0.isEmpty()) {
            java.util.ArrayList v1_5 = ((Iterable) v1_0);
            java.util.ArrayList v0_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_5));
            java.util.ArrayList v1_6 = v1_5.iterator();
            while (v1_6.hasNext()) {
                java.util.ArrayList v3_0 = ((kotlin.Pair) v1_6.next());
                int v4_1 = new jz0(((String) v3_0.getSecond()), 0, 0);
                v4_1.e(((String) v3_0.getFirst()));
                v0_8.add(v4_1);
            }
            java.util.ArrayList v0_9 = kotlin.collections.CollectionsKt.toMutableList(v0_8);
            java.util.ArrayList v1_8 = new com.yunke.aioutbound.dialog.DataListDialog(this);
            v1_8.g(v0_9);
            v1_8.c().setOnItemClickListener(new sb3(11, v1_8, this));
            v1_8.f();
            return;
        } else {
            return;
        }
    }

    private final void pickProgress()
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            java.util.List v2_1 = v0_1.p;
            if (v2_1.isEmpty()) {
                v2_1 = kotlin.collections.MapsKt.toMap(((Iterable) rw0.b));
            }
            java.util.List v2_2 = kotlin.collections.MapsKt.toList(v2_1);
            int v3_0 = v0_1.z;
            if (v3_0 == 0) {
                int v3_1 = v0_1.h;
                if (v3_1 == 0) {
                    v3_0 = 0;
                } else {
                    v3_0 = v3_1.getProgress();
                }
            }
            jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.CustomerProgressPopup(this, v2_2, v3_0, new rt0(v0_1, 1)), 0);
            return;
        } else {
            return;
        }
    }

    private static final kotlin.Unit pickProgress$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p7, int p8)
    {
        String v0_0 = p7.h;
        if (v0_0 != null) {
            String v0_1 = v0_0.getId();
            if (v0_1 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(p7), kotlinx.coroutines.Dispatchers.getIO(), 0, new sv0(p7, p8, v0_1, 0), 2, 0);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void pickTimelineDate()
    {
        jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.TimelineDatePopup(this, new qh(this, 6), new st0(this, 9)), 0);
        return;
    }

    private static final kotlin.Unit pickTimelineDate$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        kotlin.Unit v1_3 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p1.viewModel());
        if (v1_3 != null) {
            v1_3.C = p2.concat(" 00:00:00");
            v1_3.D = p3.concat(" 23:59:59");
            v1_3.U(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit pickTimelineDate$lambda$1(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p2)
    {
        kotlin.Unit v2_3 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p2.viewModel());
        if ((v2_3 != null) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.C, "2000-01-01 00:00:00")) || (v2_3.D != null))) {
            v2_3.C = "2000-01-01 00:00:00";
            v2_3.D = 0;
            v2_3.U(1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void playTimelineAudio(yu0 p14)
    {
        int v0_5 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_5 != 0) {
            if (v0_5.q("listen_recording")) {
                wu0 v13_1 = p14.j;
                if (v13_1 != null) {
                    String v14_1 = v13_1.g();
                    if (!this.playableAudio.contains(v14_1)) {
                        if (!this.checkingAudio) {
                            this.checkingAudio = 1;
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new au0(this, v14_1, v13_1, 0), 3, 0);
                            return;
                        }
                    } else {
                        this.showAudioPlayer(v13_1);
                        return;
                    }
                } else {
                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "这条记录暂无录音", 0, 4, 0);
                    return;
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "您当前没有此操作的权限。请通知您的团队管理员为您授权。", 0, 4, 0);
                return;
            }
        }
        return;
    }

    private final void prepareAiWeb()
    {
        android.webkit.WebViewClient v0_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v0_5 != null) {
            android.webkit.WebViewClient v0_8 = v0_5.wvAi;
            if (v0_8 != null) {
                android.webkit.WebViewClient v0_9 = v0_8.getSettings();
                if (v0_9 != null) {
                    v0_9.setJavaScriptEnabled(1);
                }
            }
        }
        android.webkit.WebViewClient v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v0_2 != null) {
            android.webkit.WebViewClient v0_3 = v0_2.wvAi;
            if (v0_3 != null) {
                android.webkit.WebViewClient v0_4 = v0_3.getSettings();
                if (v0_4 != null) {
                    v0_4.setDomStorageEnabled(1);
                }
            }
        }
        android.webkit.WebView v2_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_2 != null) {
            android.webkit.WebView v2_3 = v2_2.wvAi;
            if (v2_3 != null) {
                v2_3.setWebViewClient(new android.webkit.WebViewClient());
            }
        }
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, su0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$1(p0);
    }

    private final nu0 readOptions()
    {
        nu0 v0_0 = this.getPhoneConfig();
        if (v0_0 != null) {
            int v2_0;
            int v1_0;
            int v1_1 = v0_0;
            int v5 = 1;
            if (v1_1.optInt("customerEditPermission", -1) == 0) {
                v2_0 = v1_1;
                v1_0 = 0;
            } else {
                v2_0 = v1_1;
                v1_0 = 1;
            }
            int v6_2;
            int v2_1;
            if (v2_0.optInt("editCustomer", -1) != 1) {
                v6_2 = v2_0;
                v2_1 = 0;
            } else {
                v6_2 = v2_0;
                v2_1 = 1;
            }
            int v7_2;
            int v3_0;
            if (v6_2.optInt("hide_timeline", -1) != 1) {
                v7_2 = -1;
                v3_0 = 0;
            } else {
                v7_2 = -1;
                v3_0 = 1;
            }
            boolean v10_2;
            boolean v8_2 = kotlin.jvm.internal.Intrinsics.areEqual(v6_2.optString("openRelationContacts"), "1");
            if (v6_2.optInt("use_customer_action", v7_2) != 1) {
                v10_2 = 1;
                v5 = 0;
            } else {
                v10_2 = 1;
            }
            boolean v11_2;
            int v6_3;
            if (v6_2.optInt("xinghuo_h5_url", v7_2) != v10_2) {
                v11_2 = v6_2;
                v6_3 = 0;
            } else {
                v11_2 = v6_2;
                v6_3 = v10_2;
            }
            String v12_2;
            int v7_3;
            if (v11_2.optInt("delRuleFind", v7_2) != v10_2) {
                v12_2 = v7_2;
                v7_3 = 0;
            } else {
                v12_2 = v7_2;
                v7_3 = v10_2;
            }
            int v4_0;
            boolean v13_2;
            boolean v8_3;
            if (v11_2.optInt("workbenchAuth", v12_2) != v10_2) {
                v13_2 = 0;
                v4_0 = v8_2;
                v8_3 = 0;
            } else {
                v13_2 = 0;
                v4_0 = v8_2;
                v8_3 = v10_2;
            }
            if (v11_2.optInt("timeline_hide_call_record_url", v12_2) != v10_2) {
                v10_2 = v13_2;
            }
            return new nu0(v1_0, v2_1, v3_0, v4_0, v5, v6_3, v7_3, v8_3, v10_2, this.hideOthersCalls(v11_2), kotlin.jvm.internal.Intrinsics.areEqual(v11_2.optString("use_migration_api"), "1"));
        } else {
            boolean v15_2 = new nu0;
            v15_2();
            return v15_2;
        }
    }

    private final org.json.JSONObject readPhoneConfig()
    {
        org.json.JSONObject v0_0 = 0;
        try {
            boolean v1_3;
            Object v2_4 = a75.g(this);
        } catch (Object v2_1) {
            Object v2_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1));
            if (!kotlin.Result.isFailure-impl(v2_3)) {
                v0_0 = v2_3;
            }
            return ((org.json.JSONObject) v0_0);
        }
        if (!kotlin.text.StringsKt.isBlank(v2_4)) {
            v1_3 = new org.json.JSONObject(v2_4);
        } else {
            v1_3 = 0;
        }
        v2_3 = kotlin.Result.constructor-impl(v1_3);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$4(p0);
    }

    private final void selectTab(int p1)
    {
        this.tab = p1;
        this.bindPage();
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.V();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.openSms();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$10(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p2)
    {
        p2.openAssist("tag", 0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$11(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        if (p1.checkCanEdit()) {
            p1.pickProgress();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$12(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.V();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final boolean setListener$lambda$13(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, android.view.View p1)
    {
        CharSequence v1_3;
        CharSequence v1_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) p0.viewBinding());
        if (v1_1 == null) {
            v1_3 = 0;
        } else {
            CharSequence v1_2 = v1_1.tvPhone;
            if (v1_2 == null) {
            } else {
                v1_3 = v1_2.getText();
            }
        }
        return p0.copyText(v1_3);
    }

    private static final boolean setListener$lambda$14(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, android.view.View p1)
    {
        CharSequence v1_3;
        CharSequence v1_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) p0.viewBinding());
        if (v1_1 == null) {
            v1_3 = 0;
        } else {
            CharSequence v1_2 = v1_1.tvName;
            if (v1_2 == null) {
            } else {
                v1_3 = v1_2.getText();
            }
        }
        return p0.copyText(v1_3);
    }

    private static final kotlin.Unit setListener$lambda$15(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.V();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$16(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.openSms();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$17(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.e0();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$18(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p1.viewModel());
        if (v0_1 != null) {
            v0_1.n(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$19(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.addEnterpriseWechat();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p1.viewModel());
        if (v0_1 != null) {
            v0_1.n(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$20(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        p0.addEnterpriseWechat();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.e0();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        p1.selectTab(0);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$5(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        p1.selectTab(1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$6(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        p1.selectTab(2);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$7(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        p1.selectTab(3);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$8(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        p1.selectTab(4);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$9(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1)
    {
        p1.selectTab(5);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, Boolean p1)
    {
        p0.bindPage();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, Boolean p1)
    {
        p0.finish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p2, ot0 p3)
    {
        if ((p2.waitingDelete) && (p3 != null)) {
            java.util.List v0_1 = p3.b;
            p2.waitingDelete = 0;
            if (!v0_1.isEmpty()) {
                p2.pickDeleteSea(v0_1);
            } else {
                p2.showDeleteDialog(p3.a);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p1, kotlin.Pair p2)
    {
        if (p2 != null) {
            p1.openWeb(((String) p2.getFirst()), ((String) p2.getSecond()));
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p5, java.util.List p6)
    {
        if (p5.waitingGroups) {
            p5.waitingGroups = 0;
            if ((((java.util.Collection) p6) != null) && (!((java.util.Collection) p6).isEmpty())) {
                java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p6)));
                String v6_2 = ((Iterable) p6).iterator();
                while(true) {
                    String v3_0 = "";
                    if (!v6_2.hasNext()) {
                        break;
                    }
                    com.yunke.aioutbound.view.main.customer.detail.CustomerGroupPopup v2_6 = ((com.yunke.module_api.bean.CustomerGroupBean) v6_2.next());
                    String v4_1 = String.valueOf(v2_6.getId());
                    com.yunke.aioutbound.view.main.customer.detail.CustomerGroupPopup v2_7 = v2_6.getName();
                    if (v2_7 != null) {
                        v3_0 = v2_7;
                    }
                    v1_1.add(kotlin.TuplesKt.to(v4_1, v3_0));
                }
                String v6_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p5.viewModel());
                com.yunke.aioutbound.view.main.customer.detail.CustomerGroupPopup v2_2 = 0;
                if (v6_4 != null) {
                    String v6_5 = v6_4.h;
                    if (v6_5 != null) {
                        v2_2 = v6_5.getGroupId();
                    }
                    String v6_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v2_2);
                    if ((v6_6 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_6, "0"))) {
                        v3_0 = v6_6;
                    }
                    v2_2 = v3_0;
                }
                jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.CustomerGroupPopup(p5, v1_1, v2_2, new tt0(p5, 0)), 0);
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4$1(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p7, String p8)
    {
        p8.getClass();
        kotlin.Unit v7_3 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p7.viewModel());
        if (v7_3 != null) {
            p8.getClass();
            String v0_0 = v7_3.h;
            if (v0_0 != null) {
                String v0_1 = v0_0.getId();
                if (v0_1 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new gv0(v7_3, p8, v0_1, 0), 2, 0);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p16, com.yunke.module_api.bean.PersonnelBean p17)
    {
        p17.getClass();
        int v2_1 = yt0.a;
        if ((p16.personPick != v2_1) && (!p17.isDept())) {
            String v1_3 = p16.personPick;
            p16.personPick = v2_1;
            String v4 = 0;
            if (v1_3 != yt0.b) {
                kotlinx.coroutines.CoroutineScope v6_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p16.viewModel());
                if (v6_1 != null) {
                    int v8_0 = p17.getId();
                    fv0 v9_0 = p17.getName();
                    v8_0.getClass();
                    v9_0.getClass();
                    kotlinx.coroutines.CoroutineScope v0_2 = v6_1.h;
                    if (v0_2 != null) {
                        v4 = v0_2.getId();
                    }
                    kotlinx.coroutines.CoroutineDispatcher v7_0 = v4;
                    if ((v7_0 != null) && ((v7_0.length() != 0) && (!kotlin.text.StringsKt.isBlank(v8_0)))) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new ev0(v6_1, v7_0, v8_0, v9_0, 0), 2, 0);
                    } else {
                        v6_1.getToastLd().postValue("暂无客户信息");
                    }
                }
            } else {
                kotlinx.coroutines.CoroutineScope v0_8 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p16.viewModel());
                if (v0_8 != null) {
                    int v2_3;
                    String v1_1 = p17.getId();
                    v1_1.getClass();
                    int v2_2 = v0_8.h;
                    if (v2_2 == 0) {
                        v2_3 = 0;
                    } else {
                        v2_3 = v2_2.getId();
                    }
                    if ((v2_3 != 0) && ((v2_3.length() != 0) && (!kotlin.text.StringsKt.isBlank(v1_1)))) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_8), kotlinx.coroutines.Dispatchers.getIO(), 0, new fv0(v0_8, v2_3, v1_1, 0), 2, 0);
                    } else {
                        v0_8.getToastLd().postValue("暂无客户信息");
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final void showAudioPlayer(wu0 p11)
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if ((v0_1 != null) && ((!this.isFinishing()) && (!this.isDestroyed()))) {
            String v1_1 = ((Iterable) v0_1.j);
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v3_1 = new java.util.ArrayList();
            String v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                java.util.ArrayList v4_4 = v1_2.next();
                wu0 v5_3 = ((com.yunke.module_api.bean.TimeLineBean) v4_4);
                if ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.c0(v5_3) == 0) || (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.c0(v5_3) == 1)) {
                    v3_1.add(v4_4);
                }
            }
            String v1_4 = new java.util.ArrayList();
            java.util.ArrayList v4_1 = v3_1.size();
            wu0 v5_0 = 0;
            String v6_0 = 0;
            while (v6_0 < v4_1) {
                boolean v7_1 = v3_1.get(v6_0);
                v6_0++;
                boolean v8_1 = ((com.yunke.module_api.bean.TimeLineBean) v7_1);
                if ((v8_1.getCallDuration() == null) || (!v0_1.R(v8_1))) {
                    v1_4.add(v7_1);
                }
            }
            java.util.ArrayList v4_3 = new java.util.ArrayList();
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity v3_2 = v1_4.size();
            while (v5_0 < v3_2) {
                String v6_2 = v1_4.get(v5_0);
                v5_0++;
                String v6_4 = v0_1.Z(((com.yunke.module_api.bean.TimeLineBean) v6_2));
                if (v6_4 != null) {
                    v4_3.add(v6_4);
                }
            }
            new cx0(this, v4_3, p11, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I(), v0_1.q("download_recording")).show();
        }
        return;
    }

    private final void showContactMenu(su0 p5)
    {
        qf v0_1 = kotlin.collections.CollectionsKt.mutableListOf(new jz0[] {new jz0("拨打电话", 0, 0), new jz0("删除联系人", 0, 0)}));
        com.yunke.aioutbound.dialog.DataListDialog v1_2 = new com.yunke.aioutbound.dialog.DataListDialog(this);
        v1_2.g(v0_1);
        v1_2.c().setOnItemClickListener(new qf(v1_2, this, p5, 6));
        v1_2.f();
        return;
    }

    private final void showDeleteDialog(String p5)
    {
        String v0_3;
        String v0_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.C();
        }
        if (v0_3 == null) {
            v0_3 = "";
        }
        new com.yunke.aioutbound.view.main.customer.detail.CustomerConfirmPopup(this, "删除客户".concat(v0_3), new l2(11, this, p5)).q();
        return;
    }

    private static final kotlin.Unit showDeleteDialog$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p10, String p11)
    {
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p10.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v10_2;
            androidx.lifecycle.MutableLiveData v10_5 = v0_1.h;
            if (v10_5 == null) {
                v10_2 = 0;
            } else {
                v10_2 = v10_5.getId();
            }
            if ((v10_2 != null) && (v10_2.length() != 0)) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v0_1, new hv0(v10_2, p11, 0), new u(9, v0_1, v10_2), 0, 1, 0, 0, 0, 116, 0);
            } else {
                v0_1.getToastLd().postValue("暂无客户信息，无法删除");
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean showLiveRecord(org.json.JSONObject p3)
    {
        this = 1;
        if (p3 != 0) {
            int v3_9 = p3.optString("setup_install_apps");
            v3_9.getClass();
            if (!kotlin.text.StringsKt.q(v3_9, "app_live_recording")) {
                try {
                    int v3_4 = kotlin.Result.constructor-impl(Integer.valueOf(new org.json.JSONObject(v3_9).optInt("saler_voice", -1)));
                } catch (int v3_5) {
                    v3_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_5));
                }
                Integer v0_2 = Integer.valueOf(-1);
                if (kotlin.Result.isFailure-impl(v3_4)) {
                    v3_4 = v0_2;
                }
                if (((Number) v3_4).intValue() == 0) {
                    this = 0;
                }
                return this;
            }
        }
        return 1;
    }

    private final void showMore()
    {
        java.util.List v0_4;
        java.util.List v0_3 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_3 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_3.T();
        }
        if (v0_4 == null) {
            v0_4 = "";
        }
        jg4.h0(new com.yunke.aioutbound.view.main.customer.detail.CustomerMorePopup(this, this.moreMenuItems(this.isBlacklisted(v0_4)), new tt0(this, 2)), 0);
        return;
    }

    private static final kotlin.Unit showMore$lambda$0(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p8, String p9)
    {
        p9.getClass();
        switch (p9.hashCode()) {
            case -1280005484:
                if (p9.equals("加入黑名单")) {
                    p8.updateBlacklist(1);
                } else {
                }
                break;
            case -890632279:
                if (p9.equals("删除协作人")) {
                    p8.pickEditor();
                } else {
                }
                break;
            case -876608842:
                if (p9.equals("删除该客户")) {
                    p8.confirmDelete();
                } else {
                }
                break;
            case -831145790:
                if (p9.equals("变更跟进人")) {
                    p8.openPersonnel(yt0.b);
                } else {
                }
                break;
            case -561027142:
                if (p9.equals("移出黑名单")) {
                    p8.updateBlacklist(0);
                } else {
                }
                break;
            case -280528859:
                if (p9.equals("编辑客户资料")) {
                    p8.openEdit();
                } else {
                }
                break;
            case 1129459:
                if (p9.equals("订单")) {
                    void v8_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p8.viewModel());
                    if (v8_4 == 0) {
                    } else {
                        String v9_8 = v8_4.h;
                        if (v9_8 == null) {
                        } else {
                            String v9_9 = v9_8.getId();
                            if (v9_9 != null) {
                                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new ov0(v8_4, v9_9, 0), 2, 0);
                            } else {
                            }
                        }
                    }
                } else {
                }
                break;
            case 25046506:
                if (p9.equals("打标签")) {
                    p8.openAssist("tag", 0);
                } else {
                }
                break;
            case 665445530:
                if (p9.equals("变更分组")) {
                    p8.waitingGroups = 1;
                    void v8_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) p8.viewModel());
                    if (v8_2 == 0) {
                    } else {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v8_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new rv0(v8_2, 0), 2, 0);
                    }
                } else {
                }
                break;
            case 883214408:
                if (p9.equals("添加协作人")) {
                    p8.openPersonnel(yt0.c);
                } else {
                }
                break;
            case 904544840:
                if (p9.equals("现场录音")) {
                    p8.openAssist("record", 0);
                } else {
                }
                break;
            default:
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showTimelineImages(android.widget.ImageView p4, java.util.List p5, int p6)
    {
        if ((!p5.isEmpty()) && ((!this.isFinishing()) && (!this.isDestroyed()))) {
            com.lxj.xpopup.core.ImageViewerPopupView v3_4 = new fj2(this).c(p4, kotlin.ranges.RangesKt.coerceIn(p6, 0, (p5.size() - 1)), new java.util.ArrayList(((java.util.Collection) p5)), new mc4(4));
            v3_4.I = 0;
            v3_4.n();
        }
        return;
    }

    private final void showWebPage()
    {
        String v0_4 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            android.webkit.WebView v1_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
            if (v1_1 != null) {
                android.webkit.WebView v1_2 = v1_1.wvAi;
                if (v1_2 != null) {
                    String v3_0 = 0;
                    if (this.tab == 5) {
                        String v2_6;
                        String v2_5 = v0_4.h;
                        if (v2_5 == null) {
                            v2_6 = 0;
                        } else {
                            v2_6 = v2_5.getId();
                        }
                        if ((v2_6 != null) && ((v2_6.length() != 0) && ((v0_4.v.length() <= 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4.w, v2_6))))) {
                            v0_4.w = v2_6;
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new nv0(v0_4, v2_6, 0), 2, 0);
                        }
                    }
                    String v2_7 = this.tab;
                    String v6_0 = "";
                    if (v2_7 == 2) {
                        String v0_5 = v0_4.h;
                        if (v0_5 != null) {
                            String v0_6 = v0_5.getId();
                            if (v0_6 != null) {
                                if (!kotlin.text.StringsKt.isBlank(v0_6)) {
                                    v3_0 = v0_6;
                                }
                                if (v3_0 != null) {
                                    String v0_7 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                                    String v2_9 = v0_7.getUserId();
                                    String v4_2 = v0_7.getToken();
                                    String v0_8 = v0_7.getCompany();
                                    if (!kotlin.text.StringsKt.isBlank(v0_8)) {
                                        v6_0 = ee.h("&companyCode=", v0_8);
                                    }
                                    String v0_9 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I();
                                    StringBuilder v5_11 = new StringBuilder();
                                    v5_11.append(v0_9);
                                    v5_11.append("/work-phone/customerInsight?userId=");
                                    v5_11.append(v2_9);
                                    v5_11.append("&token=");
                                    v5_11.append(v4_2);
                                    v6_0 = ee.l(v5_11, "&customerId=", v3_0, v6_0);
                                }
                            }
                        }
                    } else {
                        if (v2_7 == 4) {
                            String v0_13 = v0_4.T();
                            if (!kotlin.text.StringsKt.isBlank(v0_13)) {
                                String v2_11 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                                String v3_2 = v2_11.getUserId();
                                String v2_12 = v2_11.getToken();
                                String v0_14 = java.net.URLEncoder.encode(v0_13, "UTF-8");
                                String v4_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I();
                                StringBuilder v5_1 = new StringBuilder();
                                v5_1.append(v4_4);
                                v5_1.append("/customerDynamics/timeline?token=");
                                v5_1.append(v2_12);
                                v5_1.append("&userId=");
                                v5_1.append(v3_2);
                                v6_0 = ee.k(v5_1, "&cellPhone=", v0_14);
                            }
                        } else {
                            if (v2_7 == 5) {
                                v6_0 = v0_4.v;
                            }
                        }
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.loadedWebUrl, v6_0)) {
                        this.loadedWebUrl = v6_0;
                        if (!kotlin.text.StringsKt.isBlank(v6_0)) {
                            String v12_2 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I();
                            String v0_3 = android.webkit.CookieManager.getInstance();
                            v0_3.setAcceptCookie(1);
                            v0_3.setAcceptThirdPartyCookies(v1_2, 1);
                            v0_3.setCookie(v12_2, "token=; Max-Age=0; path=/");
                            v0_3.flush();
                            v1_2.loadUrl(v6_0);
                        } else {
                            v1_2.loadUrl("about:blank");
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$5(p0);
    }

    private final java.util.Map tabViews()
    {
        int v3_0;
        java.util.Map v12_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        Integer vtmp2 = Integer.valueOf(0);
        android.view.View v2 = 0;
        if (v12_4 == null) {
            v3_0 = 0;
        } else {
            v3_0 = v12_4.llTabFollow;
        }
        int v4_0;
        if (v12_4 == null) {
            v4_0 = 0;
        } else {
            v4_0 = v12_4.tvTabFollow;
        }
        int v5_0;
        if (v12_4 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v12_4.vTabFollow;
        }
        int v3_1;
        kotlin.Pair v6 = kotlin.TuplesKt.to(vtmp2, new kotlin.Triple(v3_0, v4_0, v5_0));
        Integer vtmp4 = Integer.valueOf(1);
        if (v12_4 == null) {
            v3_1 = 0;
        } else {
            v3_1 = v12_4.llTabDetail;
        }
        int v4_1;
        if (v12_4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v12_4.tvTabDetail;
        }
        int v5_1;
        if (v12_4 == null) {
            v5_1 = 0;
        } else {
            v5_1 = v12_4.vTabDetail;
        }
        int v3_2;
        kotlin.TuplesKt.to(vtmp4, new kotlin.Triple(v3_1, v4_1, v5_1));
        Integer v0_4 = Integer.valueOf(2);
        if (v12_4 == null) {
            v3_2 = 0;
        } else {
            v3_2 = v12_4.llTabAi;
        }
        int v4_2;
        if (v12_4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v12_4.tvTabAi;
        }
        int v5_2;
        if (v12_4 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v12_4.vTabAi;
        }
        int v3_3;
        kotlin.TuplesKt.to(v0_4, new kotlin.Triple(v3_2, v4_2, v5_2));
        Integer vtmp8 = Integer.valueOf(3);
        if (v12_4 == null) {
            v3_3 = 0;
        } else {
            v3_3 = v12_4.llTabRelated;
        }
        int v4_3;
        if (v12_4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = v12_4.tvTabRelated;
        }
        int v5_3;
        if (v12_4 == null) {
            v5_3 = 0;
        } else {
            v5_3 = v12_4.vTabRelated;
        }
        int v3_4;
        kotlin.TuplesKt.to(vtmp8, new kotlin.Triple(v3_3, v4_3, v5_3));
        Integer vtmp10 = Integer.valueOf(4);
        if (v12_4 == null) {
            v3_4 = 0;
        } else {
            v3_4 = v12_4.llTabDynamics;
        }
        int v4_4;
        if (v12_4 == null) {
            v4_4 = 0;
        } else {
            v4_4 = v12_4.tvTabDynamics;
        }
        int v5_4;
        if (v12_4 == null) {
            v5_4 = 0;
        } else {
            v5_4 = v12_4.vTabDynamics;
        }
        int v3_5;
        kotlin.TuplesKt.to(vtmp10, new kotlin.Triple(v3_4, v4_4, v5_4));
        Integer v0_11 = Integer.valueOf(5);
        if (v12_4 == null) {
            v3_5 = 0;
        } else {
            v3_5 = v12_4.llTabSpark;
        }
        int v4_5;
        if (v12_4 == null) {
            v4_5 = 0;
        } else {
            v4_5 = v12_4.tvTabSpark;
        }
        if (v12_4 != null) {
            v2 = v12_4.vTabSpark;
        }
        return kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v6, kotlin.TuplesKt.to(v0_11, new kotlin.Triple(v3_5, v4_5, v2))}));
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$20(p0);
    }

    private final void updateBlacklist(boolean p10)
    {
        String v0_11;
        String v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_1 == null) {
            v0_11 = 0;
        } else {
            v0_11 = v0_1.T();
        }
        if (v0_11 == null) {
            v0_11 = "";
        }
        if (!kotlin.text.StringsKt.isBlank(v0_11)) {
            String v0_5;
            boolean v2_2 = android.net.Uri.parse("content://com.android.dialer.blackname/blackname");
            if (!p10) {
                this.getContentResolver().delete(v2_2, "number = ?", new String[] {v0_11}));
            } else {
                kotlinx.coroutines.CoroutineScope v3_1 = this.getContentResolver();
                kotlinx.coroutines.CoroutineDispatcher v4_2 = new android.content.ContentValues();
                v4_2.put("number", v0_11);
                android.net.Uri vtmp6 = v3_1.insert(v2_2, v4_2);
            }
            this.sendBroadcast(new android.content.Intent("com.yunke.enterprisep.refresh.blackname").setPackage("com.android.dialer"));
            this.sendBroadcast(new android.content.Intent("com.yunke.blacknumber.callin").setPackage("com.yunke.enterprisep.miui"));
            v0_5 = kotlin.Result.constructor-impl(Boolean.TRUE);
            if (kotlin.Result.isFailure-impl(v0_5)) {
                v0_5 = Boolean.FALSE;
            }
            if (!((Boolean) v0_5).booleanValue()) {
                com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v9_2 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
                if (v9_2 != null) {
                    String v0_16 = v9_2.T();
                    if (!kotlin.text.StringsKt.isBlank(v0_16)) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v9_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new vv0(v9_2, v0_16, p10, 0), 2, 0);
                    }
                }
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "操作成功", 0, 4, 0);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, ou0 p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setListener$lambda$5(p0);
    }

    public static synthetic com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter x()
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.adapter_delegate$lambda$0();
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, android.widget.ImageView p1, java.util.List p2, int p3)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.initData$lambda$12(p0, p1, p2, p3);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public void initData()
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v0_12 = this.getToolBarView();
        if (v0_12 != null) {
            v0_12.setTitleText("客户详情1111111");
        }
        if (!this.hideFollowButtons()) {
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v1_7 = this.getToolBarView();
            if (v1_7 != null) {
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v1_7, "", 0, 0, 6, 0);
            }
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v0_8 = this.getToolBarView();
            if (v0_8 != null) {
                v0_8.setMenuEndIcon(Integer.valueOf(ep3.daohang_gengduo_heise));
            }
        }
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            v0_9.setAddResource(0);
        }
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v0_11 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_11 != null) {
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v1_19 = this.readOptions();
            v1_19.getClass();
            v0_11.f = v1_19;
        }
        if (this.hideFollowTab()) {
            this.tab = 1;
        }
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v0_16 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v0_16 != null) {
            com.yunke.aioutbound.view.main.customer.detail.CustomerDetailAdapter v0_17 = v0_16.recyclerView;
            if (v0_17 != null) {
                v0_17.setAdapter(this.getAdapter());
            }
        }
        this.getAdapter().a = new tt0(this, 5);
        this.getAdapter().h = new tt0(this, 10);
        this.getAdapter().b = new tt0(this, 11);
        this.getAdapter().i = new st0(this, 21);
        this.getAdapter().j = new st0(this, 22);
        this.getAdapter().k = new st0(this, 23);
        this.getAdapter().l = new st0(this, 24);
        this.getAdapter().m = new st0(this, 25);
        this.getAdapter().n = new tt0(this, 13);
        this.getAdapter().o = new tt0(this, 14);
        this.getAdapter().c = new tt0(this, 6);
        this.getAdapter().d = new tt0(this, 7);
        this.getAdapter().e = new wt0(this);
        this.getAdapter().f = new tt0(this, 8);
        this.getAdapter().g = new tt0(this, 9);
        this.prepareAiWeb();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p3 == -1) && (p2 == 4202)) {
            int v2_1;
            if (p4 == null) {
                v2_1 = 0;
            } else {
                v2_1 = p4.getStringExtra("phoneNumber");
            }
            if ((v2_1 != 0) && (!kotlin.text.StringsKt.isBlank(v2_1))) {
                this.phoneNumber = v2_1;
            }
        }
        return;
    }

    public void onDestroy()
    {
        android.webkit.WebView v0_1 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v0_1 != null) {
            android.webkit.WebView v0_2 = v0_1.wvAi;
            if (v0_2 != null) {
                int v1_0;
                v0_2.stopLoading();
                int v1_1 = v0_2.getParent();
                if (!(v1_1 instanceof android.view.ViewGroup)) {
                    v1_0 = 0;
                } else {
                    v1_0 = ((android.view.ViewGroup) v1_1);
                }
                if (v1_0 != 0) {
                    v1_0.removeView(v0_2);
                }
                v0_2.destroy();
            }
        }
        super.onDestroy();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            String v1 = this.phoneNumber;
            if (v1 == null) {
                v1 = "";
            }
            v0_1.N(v1, this.pageLoaded);
        }
        return;
    }

    public void setListener()
    {
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuListener(new b0(this, 7));
        }
        int v2_16;
        this.bindCollapseTitle();
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        int v2_4 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        android.widget.LinearLayout v3 = 0;
        if (v2_4 == 0) {
            v2_16 = 0;
        } else {
            v2_16 = v2_4.ibCall;
        }
        int v2_43;
        v0_1.setOnClickListener(v2_16, new st0(this, 1));
        int v2_39 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_39 == 0) {
            v2_43 = 0;
        } else {
            v2_43 = v2_39.ibSms;
        }
        int v2_46;
        v0_1.setOnClickListener(v2_43, new st0(this, 11));
        int v2_45 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_45 == 0) {
            v2_46 = 0;
        } else {
            v2_46 = v2_45.ibAddWx;
        }
        int v2_50;
        v0_1.setOnClickListener(v2_46, new st0(this, 13));
        int v2_49 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_49 == 0) {
            v2_50 = 0;
        } else {
            v2_50 = v2_49.ibCollect;
        }
        int v2_54;
        v0_1.setOnClickListener(v2_50, new st0(this, 14));
        int v2_53 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_53 == 0) {
            v2_54 = 0;
        } else {
            v2_54 = v2_53.llTabFollow;
        }
        int v2_57;
        v0_1.setOnClickListener(v2_54, new st0(this, 15));
        int v2_56 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_56 == 0) {
            v2_57 = 0;
        } else {
            v2_57 = v2_56.llTabDetail;
        }
        int v2_60;
        v0_1.setOnClickListener(v2_57, new st0(this, 16));
        int v2_59 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_59 == 0) {
            v2_60 = 0;
        } else {
            v2_60 = v2_59.llTabAi;
        }
        int v2_63;
        v0_1.setOnClickListener(v2_60, new st0(this, 17));
        int v2_62 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_62 == 0) {
            v2_63 = 0;
        } else {
            v2_63 = v2_62.llTabRelated;
        }
        int v2_66;
        v0_1.setOnClickListener(v2_63, new st0(this, 18));
        int v2_65 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_65 == 0) {
            v2_66 = 0;
        } else {
            v2_66 = v2_65.llTabDynamics;
        }
        int v2_3;
        v0_1.setOnClickListener(v2_66, new st0(this, 19));
        int v2_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.llTabSpark;
        }
        int v2_7;
        v0_1.setOnClickListener(v2_3, new st0(this, 20));
        int v2_6 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_6 == 0) {
            v2_7 = 0;
        } else {
            v2_7 = v2_6.ivAddTag;
        }
        v0_1.setOnClickListener(v2_7, new st0(this, 2));
        int v2_9 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_9 != 0) {
            int v2_10 = v2_9.layoutProgress;
            if (v2_10 != 0) {
                v2_10.setClickable(1);
            }
        }
        int v2_13;
        int v2_12 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_12 == 0) {
            v2_13 = 0;
        } else {
            v2_13 = v2_12.layoutProgress;
        }
        v0_1.setOnClickListener(v2_13, new st0(this, 3));
        int v2_15 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_15 != 0) {
            int v2_17 = v2_15.recyclerView;
            if (v2_17 != 0) {
                v2_17.addOnScrollListener(new bu0(this));
            }
        }
        int v2_20;
        int v2_19 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_19 == 0) {
            v2_20 = 0;
        } else {
            v2_20 = v2_19.tvPhone;
        }
        v0_1.setOnClickListener(v2_20, new st0(this, 4));
        int v2_22 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_22 != 0) {
            int v2_23 = v2_22.tvPhone;
            if (v2_23 != 0) {
                v2_23.setOnLongClickListener(new vt0(this, 0));
            }
        }
        int v2_25 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_25 != 0) {
            int v2_26 = v2_25.tvName;
            if (v2_26 != 0) {
                v2_26.setOnLongClickListener(new vt0(this, 1));
            }
        }
        int v2_29;
        int v2_28 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_28 == 0) {
            v2_29 = 0;
        } else {
            v2_29 = v2_28.llCall;
        }
        int v2_32;
        v0_1.setOnClickListener(v2_29, new st0(this, 5));
        int v2_31 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_31 == 0) {
            v2_32 = 0;
        } else {
            v2_32 = v2_31.llSms;
        }
        int v2_35;
        v0_1.setOnClickListener(v2_32, new st0(this, 6));
        int v2_34 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v2_34 == 0) {
            v2_35 = 0;
        } else {
            v2_35 = v2_34.llCollect;
        }
        st0 v1_3;
        v0_1.setOnClickListener(v2_35, new st0(this, 7));
        st0 v1_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v1_2 == null) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.llWx;
        }
        st0 v1_6;
        v0_1.setOnClickListener(v1_3, new st0(this, 8));
        st0 v1_5 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.ibQywx;
        }
        v0_1.setOnClickListener(v1_6, new st0(this, 10));
        st0 v1_8 = ((com.yunke.aioutbound.databinding.ActivityCustomerDetailBinding) this.viewBinding());
        if (v1_8 != null) {
            v3 = v1_8.llQywx;
        }
        v0_1.setOnClickListener(v3, new st0(this, 12));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new z(14, new tt0(this, 4)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(14, new tt0(this, 12)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.e;
            if (v0_7 != null) {
                v0_7.observe(this, new z(14, new tt0(this, 15)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(14, new tt0(this, 16)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) this.viewModel());
        if (v0_12 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_12.c;
            if (v0_13 != null) {
                v0_13.observe(this, new z(14, new tt0(this, 17)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_select_personnel").observe(this, new z(14, new tt0(this, 18)));
        return;
    }
}
