package com.yunke.shenlanvoice.activity;
public class U_VoiceLiebiaoActivity extends com.yunke.shenlanvoice.activity.BaseImmActivity implements android.view.View$OnClickListener {
    private com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter adapter;
    private java.util.List allPage;
    private String company_Name;
    private String createtime;
    private com.yunke.shenlanvoice.weight.VoiceXianChangShowPop currentPopup;
    private String customer_Name;
    private boolean isButtonAnimating;
    private android.widget.LinearLayout ll_ematy;
    private android.widget.EditText mCompanyName;
    private android.widget.EditText mEtCompany;
    private android.widget.ImageView mIvRight;
    private android.widget.ImageView mIvRightLeft;
    private android.widget.LinearLayout mLlShaixuan;
    private android.widget.RelativeLayout mLlXuanze;
    private android.widget.TextView mTitleView;
    private android.widget.ImageView mTvBack;
    private android.widget.TextView mTvChongzhi;
    private android.widget.TextView mTvGeshu;
    private android.widget.TextView mTvQuanbushanchu;
    private android.widget.TextView mTvQuanbuxuanze;
    private android.widget.TextView mTvRiqi;
    private android.widget.TextView mTvShaixuan;
    private android.widget.TextView mTvWancheng;
    private int pageIndex;
    private final int pageSize;
    private android.widget.RelativeLayout rlGongsi;
    private com.scwang.smart.refresh.layout.SmartRefreshLayout swipeToLoadLayout;
    private androidx.recyclerview.widget.RecyclerView swipe_target;
    private android.os.Vibrator vibrator;

    public U_VoiceLiebiaoActivity()
    {
        this.pageSize = 10;
        this.customer_Name = "";
        this.company_Name = "";
        this.createtime = "";
        this.allPage = new java.util.ArrayList();
        this.pageIndex = 1;
        this.isButtonAnimating = 0;
        return;
    }

    static synthetic void access$000(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        p0.jumpbaocunyemianzhanshi(p1);
        return;
    }

    static synthetic void access$100(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        p0.jumpluyintingquyemianzhanshi(p1);
        return;
    }

    static synthetic boolean access$1002(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0, boolean p1)
    {
        p0.isButtonAnimating = p1;
        return p1;
    }

    static synthetic android.widget.LinearLayout access$1100(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        return p0.mLlShaixuan;
    }

    static synthetic void access$200(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        p0.jisuanXuanzeCount();
        return;
    }

    static synthetic void access$300(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        p0.shanchuVoiceLuyin(p1);
        return;
    }

    static synthetic com.scwang.smart.refresh.layout.SmartRefreshLayout access$400(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        return p0.swipeToLoadLayout;
    }

    static synthetic java.util.List access$500(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        return p0.allPage;
    }

    static synthetic com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter access$600(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        return p0.adapter;
    }

    static synthetic int access$700(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        return p0.pageIndex;
    }

    static synthetic int access$710(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p2)
    {
        int v0 = p2.pageIndex;
        p2.pageIndex = (v0 - 1);
        return v0;
    }

    static synthetic void access$800(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        p0.delVoices(p1);
        return;
    }

    static synthetic android.widget.RelativeLayout access$900(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p0)
    {
        return p0.mLlXuanze;
    }

    private void changeTime()
    {
        com.bigkoo.pickerview.view.TimePickerView v0_4 = new com.bigkoo.pickerview.builder.TimePickerBuilder(this, new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda1(this)).setDate(java.util.Calendar.getInstance());
        boolean[] v1_4 = new boolean[6];
        v1_4 = {1, 1, 1, 0, 0, 0};
        v0_4.setType(v1_4).build().show();
        return;
    }

    private void delVoices(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p3)
    {
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$4 v0_1 = new java.util.ArrayList();
        if (p3 == null) {
            String v3_2 = ((java.util.List) this.allPage.stream().filter(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda7.INSTANCE).collect(java.util.stream.Collectors.toList()));
            if (v3_2.size() != 0) {
                v3_2.forEach(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda5(v0_1));
            } else {
                com.yunke.shenlanvoice.Utils.MSToast.showCenter(this.getString(2131558479));
                return;
            }
        } else {
            v0_1.add(p3.getId());
        }
        String v3_7 = new java.util.HashMap();
        v3_7.put("ids", v0_1);
        com.yunke.shenlanvoice.http.IRequest.post(this, "/yunkeCellPhone/voice/v1/delLoveRecording", v3_7).execute(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$4(this));
        return;
    }

    private void getLoadDataFromNet()
    {
        com.yunke.shenlanvoice.http.PostRequest v0_1 = new java.util.HashMap();
        if (!android.text.TextUtils.isEmpty(this.customer_Name)) {
            v0_1.put("customer_Name", this.customer_Name);
        }
        if (!android.text.TextUtils.isEmpty(this.company_Name)) {
            v0_1.put("company_Name", this.company_Name);
        }
        if ((!android.text.TextUtils.isEmpty(this.createtime)) && (!this.createtime.equals(" 00:00:00"))) {
            v0_1.put("createtime", this.createtime);
        }
        v0_1.put("pageSize", "10");
        v0_1.put("pageIndex", new StringBuilder().append(this.pageIndex).append("").toString());
        com.yunke.shenlanvoice.http.IRequest.post(this, "/yunkeCellPhone/voice/v1/queryvoicelist", v0_1, 1).execute(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$2(this));
        return;
    }

    private void hideFilterPanel()
    {
        android.animation.ObjectAnimator v2_1 = new float[2];
        v2_1 = {1065353216, 0};
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$6 v0_4 = android.animation.ObjectAnimator.ofFloat(this.mLlShaixuan, "alpha", v2_1);
        android.animation.AnimatorSet v3_6 = new float[2];
        v3_6 = {0, -1035468800};
        android.animation.ObjectAnimator v2_0 = android.animation.ObjectAnimator.ofFloat(this.mLlShaixuan, "translationY", v3_6);
        v0_4.setDuration(200);
        v2_0.setDuration(200);
        v2_0.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());
        android.animation.AnimatorSet v3_4 = new android.animation.AnimatorSet();
        android.animation.Animator[] v1_1 = new android.animation.Animator[2];
        v1_1[0] = v0_4;
        v1_1[1] = v2_0;
        v3_4.playTogether(v1_1);
        v3_4.addListener(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$6(this));
        v3_4.start();
        return;
    }

    private void initSwipRefresh()
    {
        this.swipeToLoadLayout.setOnRefreshListener(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda3(this));
        this.swipeToLoadLayout.setOnLoadMoreListener(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda2(this));
        return;
    }

    private void initUserInteractionOptimization()
    {
        this.vibrator = ((android.os.Vibrator) this.getSystemService("vibrator"));
        this.setupTouchFeedback();
        return;
    }

    private void jisuanXuanzeCount()
    {
        long v3_0;
        if (this.allPage.size() <= 0) {
            v3_0 = 0;
        } else {
            v3_0 = this.allPage.stream().filter(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda7.INSTANCE).count();
        }
        int v1_2;
        this.mTvGeshu.setText(android.text.Html.fromHtml(new StringBuilder().append("共计 <font colot=\'#FF6262\'>").append(v3_0).append("</font> 条录音").toString()));
        if (v3_0 <= 0) {
            v1_2 = 8;
        } else {
            v1_2 = 0;
        }
        this.mLlXuanze.setVisibility(v1_2);
        return;
    }

    private void jumpbaocunyemianzhanshi(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p5)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunkelib.newitem.yingyong.salesvoice.activity.U_VoiceSaveActivity"));
        v0_1.putExtra("dataBeanStr", com.yunke.shenlanvoice.http.GsonUtils.toJson(p5));
        this.startActivityForResult(v0_1, 1110);
        return;
    }

    private void jumpluyintingquyemianzhanshi(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p3)
    {
        if (!android.text.TextUtils.isEmpty(p3.getVoice_Url())) {
            com.yunke.shenlanvoice.weight.VoiceXianChangShowPop v0_3 = new com.yunke.shenlanvoice.weight.VoiceXianChangShowPop(this);
            this.currentPopup = v0_3;
            v0_3.setVoicePageAndPage(p3, this.allPage);
            v0_3.showPopup();
            return;
        } else {
            com.yunke.shenlanvoice.Utils.MSToast.showCenter("录音生成中，请等待！");
            return;
        }
    }

    static synthetic void lambda$delVoices$4(java.util.List p0, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        p0.add(p1.getId());
        return;
    }

    static synthetic void lambda$onClick$2(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        p1.setSelect(0);
        return;
    }

    static synthetic boolean lambda$setupViewTouchFeedback$6(android.view.View p3, android.view.MotionEvent p4)
    {
        android.view.animation.OvershootInterpolator v4_1 = p4.getAction();
        if (v4_1 == null) {
            p3.animate().scaleX(1064514355).scaleY(1064514355).setDuration(100).setInterpolator(0).start();
        } else {
            if ((v4_1 == 1) || (v4_1 == 3)) {
                p3.animate().scaleX(1065353216).scaleY(1065353216).setDuration(100).setInterpolator(new android.view.animation.OvershootInterpolator(1067030938)).start();
            }
        }
        return 0;
    }

    private void performButtonClickAnimation(android.view.View p6)
    {
        if ((p6 != null) && (!this.isButtonAnimating)) {
            this.isButtonAnimating = 1;
            android.animation.ObjectAnimator v2_1 = new float[4];
            v2_1 = {1065353216, 1064514355, 1065772646, 1065353216};
            android.animation.ObjectAnimator v2_0 = android.animation.ObjectAnimator.ofFloat(p6, "scaleX", v2_1);
            android.animation.AnimatorSet v1_0 = new float[4];
            v1_0 = {1065353216, 1064514355, 1065772646, 1065353216};
            com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$5 v6_1 = android.animation.ObjectAnimator.ofFloat(p6, "scaleY", v1_0);
            v2_0.setDuration(200);
            v6_1.setDuration(200);
            v2_0.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());
            v6_1.setInterpolator(new android.view.animation.AccelerateDecelerateInterpolator());
            android.animation.AnimatorSet v1_6 = new android.animation.AnimatorSet();
            android.animation.Animator[] v3_3 = new android.animation.Animator[2];
            v3_3[0] = v2_0;
            v3_3[1] = v6_1;
            v1_6.playTogether(v3_3);
            v1_6.addListener(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$5(this));
            v1_6.start();
        }
        return;
    }

    private void reset()
    {
        this.mTvRiqi.setText("");
        this.mCompanyName.setText("");
        this.mEtCompany.setText("");
        return;
    }

    private void setupTouchFeedback()
    {
        android.view.View[] v1 = new android.view.View[5];
        int v3 = 0;
        v1[0] = this.mTvBack;
        v1[1] = this.mTvShaixuan;
        v1[2] = this.mTvRiqi;
        v1[3] = this.mTvChongzhi;
        v1[4] = this.mTvWancheng;
        while (v3 < 5) {
            android.view.View v2_2 = v1[v3];
            if (v2_2 != null) {
                this.setupViewTouchFeedback(v2_2);
            }
            v3++;
        }
        return;
    }

    private void setupViewTouchFeedback(android.view.View p2)
    {
        p2.setOnTouchListener(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda0.INSTANCE);
        return;
    }

    private void shanchuVoiceLuyin(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p3)
    {
        com.yunke.shenlanvoice.weight.VoiceDelPop v0_1 = new com.yunke.shenlanvoice.weight.VoiceDelPop(this);
        v0_1.showPopup();
        v0_1.setPopListener(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$3(this, p3));
        return;
    }

    private void showFilterPanel()
    {
        this.mLlShaixuan.setVisibility(0);
        this.mLlShaixuan.setAlpha(0);
        this.mLlShaixuan.setTranslationY(-1035468800);
        android.animation.ObjectAnimator v3_0 = new float[2];
        v3_0 = {0, 1065353216};
        int v0_1 = android.animation.ObjectAnimator.ofFloat(this.mLlShaixuan, "alpha", v3_0);
        android.animation.AnimatorSet v4_1 = new float[2];
        v4_1 = {-1035468800, 0};
        android.animation.ObjectAnimator v3_2 = android.animation.ObjectAnimator.ofFloat(this.mLlShaixuan, "translationY", v4_1);
        v0_1.setDuration(300);
        v3_2.setDuration(300);
        v3_2.setInterpolator(new android.view.animation.OvershootInterpolator(1067030938));
        android.animation.AnimatorSet v4_6 = new android.animation.AnimatorSet();
        android.animation.Animator[] v2_1 = new android.animation.Animator[2];
        v2_1[0] = v0_1;
        v2_1[1] = v3_2;
        v4_6.playTogether(v2_1);
        v4_6.start();
        return;
    }

    private void successRequest()
    {
        this.customer_Name = this.mCompanyName.getText().toString();
        this.company_Name = this.mEtCompany.getText().toString();
        this.createtime = new StringBuilder().append(this.mTvRiqi.getText().toString()).append(" 00:00:00").toString();
        this.pageIndex = 1;
        this.allPage = new java.util.ArrayList();
        this.swipeToLoadLayout.autoRefresh();
        this.mLlShaixuan.setVisibility(8);
        return;
    }

    private void toggleFilterPanel()
    {
        if (this.mLlShaixuan.getVisibility() != 8) {
            this.hideFilterPanel();
        } else {
            this.showFilterPanel();
        }
        return;
    }

    public void initData()
    {
        this.mTitleView.setText("录音列表");
        this.mTvShaixuan.setText("筛选");
        com.scwang.smart.refresh.layout.SmartRefreshLayout v0_4 = new com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter(this);
        this.adapter = v0_4;
        this.swipe_target.setAdapter(v0_4);
        this.swipeToLoadLayout.autoRefresh();
        return;
    }

    public void initImmersionBar()
    {
        com.gyf.immersionbar.ImmersionBar.with(this).titleBar(2131231120).statusBarDarkFont(1).navigationBarColor(2131034278).navigationBarDarkIcon(int v1_1).fitsSystemWindows(1).init();
        return;
    }

    protected void initView()
    {
        super.initView();
        boolean v0_36 = ((android.widget.ImageView) this.findViewById(2131230926));
        this.mTvBack = v0_36;
        int v1 = 0;
        v0_36.setVisibility(0);
        this.mTvBack.setImageResource(2131492877);
        this.mTitleView = ((android.widget.TextView) this.findViewById(2131231160));
        this.mTvShaixuan = ((android.widget.TextView) this.findViewById(2131231151));
        this.swipe_target = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(2131231088));
        this.swipeToLoadLayout = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) this.findViewById(2131231087));
        this.mTvRiqi = ((android.widget.TextView) this.findViewById(2131231154));
        this.mEtCompany = ((android.widget.EditText) this.findViewById(2131230881));
        this.mCompanyName = ((android.widget.EditText) this.findViewById(2131230835));
        this.mTvChongzhi = ((android.widget.TextView) this.findViewById(2131231137));
        this.mTvWancheng = ((android.widget.TextView) this.findViewById(2131231161));
        this.mLlShaixuan = ((android.widget.LinearLayout) this.findViewById(2131230950));
        this.ll_ematy = ((android.widget.LinearLayout) this.findViewById(2131230946));
        this.swipe_target.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        this.rlGongsi = ((android.widget.RelativeLayout) this.findViewById(2131231019));
        this.mIvRight = ((android.widget.ImageView) this.findViewById(2131230928));
        this.mIvRightLeft = ((android.widget.ImageView) this.findViewById(2131230929));
        this.mTvQuanbuxuanze = ((android.widget.TextView) this.findViewById(2131231148));
        this.mTvGeshu = ((android.widget.TextView) this.findViewById(2131231141));
        this.mTvQuanbushanchu = ((android.widget.TextView) this.findViewById(2131231147));
        this.mLlXuanze = ((android.widget.RelativeLayout) this.findViewById(2131230953));
        this.mTvQuanbushanchu.setOnClickListener(this);
        this.mTvQuanbuxuanze.setOnClickListener(this);
        this.mTvShaixuan.setVisibility(8);
        this.mIvRight.setImageResource(2131165337);
        this.mIvRight.setOnClickListener(this);
        this.mIvRight.setVisibility(0);
        this.mIvRightLeft.setImageResource(2131165335);
        this.mIvRightLeft.setOnClickListener(this);
        this.initSwipRefresh();
        this.initUserInteractionOptimization();
        if (com.yunke.shenlanvoice.http.PhoneUtil.getInstance().isShenLan()) {
            this.rlGongsi.setVisibility(8);
        }
        if (!com.yunke.shenlanvoice.http.PhoneUtil.getInstance().live_recording_del()) {
            v1 = 8;
        }
        this.mIvRightLeft.setVisibility(v1);
        return;
    }

    public synthetic void lambda$changeTime$5$U_VoiceLiebiaoActivity(java.util.Date p2, android.view.View p3)
    {
        this.mTvRiqi.setText(new java.text.SimpleDateFormat("yyyy-MM-dd").format(p2));
        return;
    }

    public synthetic void lambda$initSwipRefresh$0$U_VoiceLiebiaoActivity(com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        this.pageIndex = 1;
        this.allPage.clear();
        this.getLoadDataFromNet();
        return;
    }

    public synthetic void lambda$initSwipRefresh$1$U_VoiceLiebiaoActivity(com.scwang.smart.refresh.layout.api.RefreshLayout p1)
    {
        this.pageIndex = (this.pageIndex + 1);
        this.getLoadDataFromNet();
        return;
    }

    public synthetic void lambda$onClick$3$U_VoiceLiebiaoActivity(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p2)
    {
        boolean v0_3;
        if (android.text.TextUtils.isEmpty(p2.getCustomer_Name())) {
            v0_3 = this.mTvQuanbuxuanze.isSelected();
        } else {
            v0_3 = 0;
        }
        p2.setSelect(v0_3);
        return;
    }

    protected void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        if (p2 == 10000) {
            this.pageIndex = 1;
            this.allPage.clear();
            this.getLoadDataFromNet();
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        this.performButtonClickAnimation(p3);
        int v3_1 = p3.getId();
        if (v3_1 != 2131230926) {
            if (v3_1 != 2131230928) {
                if (v3_1 != 2131231154) {
                    if (v3_1 != 2131231137) {
                        if (v3_1 != 2131231161) {
                            if (v3_1 != 2131230946) {
                                if (v3_1 != 2131230929) {
                                    if (v3_1 != 2131231148) {
                                        if (v3_1 == 2131231147) {
                                            this.shanchuVoiceLuyin(0);
                                        }
                                    } else {
                                        int v3_3 = this.mTvQuanbuxuanze;
                                        v3_3.setSelected((v3_3.isSelected() ^ 1));
                                        int v3_4 = this.allPage;
                                        if (v3_4 != 0) {
                                            v3_4.forEach(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda4(this));
                                        }
                                        this.adapter.notifyDataSetChanged();
                                        this.jisuanXuanzeCount();
                                    }
                                } else {
                                    int v3_6 = this.adapter;
                                    v3_6.setSelected((v3_6.isSelected() ^ 1));
                                    if (!this.adapter.isSelected()) {
                                        this.mLlXuanze.setVisibility(8);
                                        int v3_10 = this.allPage;
                                        if (v3_10 != 0) {
                                            v3_10.forEach(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$$ExternalSyntheticLambda6.INSTANCE);
                                        }
                                        this.adapter.notifyDataSetChanged();
                                    }
                                }
                            } else {
                                this.hideFilterPanel();
                            }
                        } else {
                            this.successRequest();
                        }
                    } else {
                        this.reset();
                    }
                } else {
                    this.changeTime();
                }
            } else {
                this.adapter.setSelected(0);
                this.mLlXuanze.setVisibility(8);
                this.toggleFilterPanel();
            }
        } else {
            this.finish();
        }
        return;
    }

    protected void onDestroy()
    {
        com.yunke.shenlanvoice.weight.VoiceXianChangShowPop v0_0 = this.currentPopup;
        if ((v0_0 != null) && (v0_0.isShow())) {
            this.currentPopup.dismiss();
        }
        super.onDestroy();
        return;
    }

    public boolean onKeyDown(int p2, android.view.KeyEvent p3)
    {
        if (p2 == 4) {
            this.finish();
        }
        return super.onKeyDown(p2, p3);
    }

    protected int setContentView()
    {
        return 2131427373;
    }

    protected void setListener()
    {
        this.mTvBack.setOnClickListener(this);
        this.mTvShaixuan.setOnClickListener(this);
        this.mTvRiqi.setOnClickListener(this);
        this.mTvChongzhi.setOnClickListener(this);
        this.mTvWancheng.setOnClickListener(this);
        this.ll_ematy.setOnClickListener(this);
        this.adapter.setListener(new com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity$1(this));
        return;
    }
}
