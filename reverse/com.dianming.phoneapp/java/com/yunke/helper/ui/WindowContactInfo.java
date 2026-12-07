package com.yunke.helper.ui;
public class WindowContactInfo extends android.widget.FrameLayout {
    private net.lucode.hackware.magicindicator.MagicIndicator a;
    private androidx.viewpager.widget.ViewPager b;
    private com.yunke.helper.ui.WxCustomerBaseInfo c;
    private com.yunke.helper.ui.WxCustomerCompanyInfo d;
    private com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.LinearLayout j;
    private com.liuguangqiang.swipeback.SwipeBackLayout k;
    private java.util.List l;
    private androidx.viewpager.widget.PagerAdapter m;
    private com.yunke.common.net.request.WxCustomerBody n;

    public WindowContactInfo(android.content.Context p1)
    {
        super(p1);
        super.p(p1);
        return;
    }

    public static synthetic void a(com.yunke.common.net.request.WxCustomerBody p3)
    {
        android.content.Intent v0_1 = new android.content.Intent(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.WindowDataUpdateService);
        v0_1.putExtra("type", " function_contact_info");
        v0_1.putExtra("data", p3);
        com.yunke.helper.UiApp.mContext.startService(v0_1);
        return;
    }

    public static synthetic boolean b(android.view.View p0, android.view.DragEvent p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R(" function_contact_info");
        return 0;
    }

    public static synthetic void c(com.yunke.helper.ui.WindowContactInfo p1)
    {
        p1.setVisibility(0);
        return;
    }

    public static synthetic void d(android.view.View p1)
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().R(" function_contact_info");
        return;
    }

    static bridge synthetic androidx.viewpager.widget.PagerAdapter e(com.yunke.helper.ui.WindowContactInfo p0)
    {
        return p0.m;
    }

    static bridge synthetic com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo f(com.yunke.helper.ui.WindowContactInfo p0)
    {
        return p0.e;
    }

    static bridge synthetic androidx.viewpager.widget.ViewPager g(com.yunke.helper.ui.WindowContactInfo p0)
    {
        return p0.b;
    }

    static bridge synthetic com.yunke.common.net.request.WxCustomerBody h(com.yunke.helper.ui.WindowContactInfo p0)
    {
        return p0.n;
    }

    static bridge synthetic void i(com.yunke.helper.ui.WindowContactInfo p0, com.yunke.helper.ui.WxCustomerCompanyInfo p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void j(com.yunke.helper.ui.WindowContactInfo p0, com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo p1)
    {
        p0.e = p1;
        return;
    }

    static bridge synthetic void k(com.yunke.helper.ui.WindowContactInfo p0, com.yunke.helper.ui.WxCustomerBaseInfo p1)
    {
        p0.c = p1;
        return;
    }

    static synthetic void l(com.yunke.helper.ui.WindowContactInfo p0, int p1)
    {
        super.setVisibility(p1);
        return;
    }

    private void m(java.util.List p8)
    {
        java.util.List v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        this.l = new java.util.ArrayList();
        com.yunke.helper.card.CustomeFiledCellphoneTextCard v8_10 = p8.iterator();
        android.widget.LinearLayout v2_6 = 0;
        String v3 = 0;
        while (v8_10.hasNext()) {
            android.view.View v4_8 = ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v8_10.next());
            if (!"customerName".equals(v4_8.getFieldCode())) {
                if (!"cellPhone".equals(v4_8.getFieldCode())) {
                    if (!"0".equals(v4_8.getType())) {
                        if (!"1".equals(v4_8.getType())) {
                            if ("4".equals(v4_8.getType())) {
                                v0_1.add(v4_8);
                            }
                        } else {
                            this.l.add(v4_8);
                        }
                    } else {
                        v1_1.add(v4_8);
                    }
                } else {
                    v3 = v4_8;
                }
            } else {
                v2_6 = v4_8;
            }
        }
        this.j.removeAllViews();
        if (v2_6 != null) {
            com.yunke.helper.card.CustomeFiledCellphoneTextCard v8_3 = new com.yunke.helper.card.CustomeFiledUserNameTextCard(this.j, this.getContext());
            this.j.addView(v8_3.itemView);
            v8_3.a(v2_6);
            v2_6.toString();
        }
        com.yunke.helper.card.CustomeFiledCellphoneTextCard v8_5 = com.yunke.common.utils.b0.e("key_hide_phone_setting", 0);
        int vtmp11 = com.yunke.common.utils.b0.e("key_service_phone_setting", 0);
        if ((v3 != null) && ((v8_5 != 1) && (vtmp11 != 1))) {
            com.yunke.helper.card.CustomeFiledCellphoneTextCard v8_7 = new com.yunke.helper.card.CustomeFiledCellphoneTextCard(this.j, this.getContext());
            this.j.addView(v8_7.itemView);
            v8_7.a(v3);
            v3.toString();
        }
        com.yunke.helper.card.CustomeFiledCellphoneTextCard v8_8 = this.c;
        if (v8_8 != null) {
            v8_8.e(v0_1, v1_1);
        }
        com.yunke.helper.card.CustomeFiledCellphoneTextCard v8_9 = this.d;
        if (v8_9 != null) {
            v8_9.c(this.l);
        }
        return;
    }

    private void n(java.util.List p6, com.yunke.common.net.entity.YunkeContactInfoEntity$InfoBean p7, java.util.List p8, String p9, String p10, String p11)
    {
        if (p6 != null) {
            java.util.Iterator v6_1 = p6.iterator();
            while (v6_1.hasNext()) {
                com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity v0_2 = ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v6_1.next());
                v0_2.setCustomerWechatNickname(p9);
                v0_2.setWechatAlias(com.yunke.helper.a0.n().o());
                v0_2.setCustomerWechatAlias(p10);
                v0_2.setCustomerWechatArea(p11);
                if ((!"0".equals(v0_2.getDefine())) || (p7 == null)) {
                    if (("1".equals(v0_2.getDefine())) && (p8 != null)) {
                        java.util.List v1_6 = p8.iterator();
                        while (v1_6.hasNext()) {
                            com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity v2_4 = ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v1_6.next());
                            if (android.text.TextUtils.equals(v0_2.getFieldCode(), v2_4.getId())) {
                                v0_2.setId(v2_4.getId());
                                v0_2.setFieldName(v2_4.getFieldName());
                                v0_2.setItemValue(v2_4.getItemValue());
                                v0_2.setValues(v2_4.getValues());
                                v0_2.setOptionvalue(v2_4.getOptionvalue());
                                v0_2.setOptions(v2_4.getOptions());
                                break;
                            }
                        }
                    }
                } else {
                    if (!android.text.TextUtils.isEmpty(v0_2.getFieldCode())) {
                        java.util.List v1_16 = com.yunke.common.net.entity.YunkeContactInfoEntity$InfoBean.getDeclaredField(v0_2.getFieldCode());
                        v1_16.setAccessible(1);
                        com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity v2_8 = new java.util.ArrayList();
                        java.util.List v1_17 = v1_16.get(p7);
                        if (v1_17 != null) {
                            v2_8.add(((String) v1_17));
                        }
                        v0_2.setValues(v2_8);
                    }
                }
            }
        }
        return;
    }

    private void o(com.yunke.common.net.request.WxCustomerBody p9, com.yunke.common.net.entity.YunkeContactInfoEntity p10)
    {
        com.yunke.common.net.entity.YunkeContactInfoEntity$FieldNameBean v0 = p10.getFieldName();
        com.yunke.common.net.entity.YunkeContactInfoEntity$InfoBean v3 = p10.getInfo();
        java.util.List v4 = p10.getCustomValues();
        this.n(v0.getWxz(), v3, v4, p9.getCustomerWechatNickname(), p9.getCustomerWechatAlias(), p9.getCustomerWechatArea()).n(v0.getStaticResult(), v3, v4, p9.getCustomerWechatNickname(), p9.getCustomerWechatAlias(), p9.getCustomerWechatArea()).n(v0.getStaticRunState(), v3, v4, p9.getCustomerWechatNickname(), p9.getCustomerWechatAlias(), p9.getCustomerWechatArea()).n(v0.getCustomerResult(), v3, v4, p9.getCustomerWechatNickname(), p9.getCustomerWechatAlias(), p9.getCustomerWechatArea()).n(v0.getCompanyResult(), v3, v4, p9.getCustomerWechatNickname(), p9.getCustomerWechatAlias(), p9.getCustomerWechatArea());
        java.util.ArrayList v9_2 = new java.util.ArrayList();
        this.s(v9_2, v0.getWxz());
        this.s(v9_2, v0.getStaticResult());
        this.s(v9_2, v0.getStaticRunState());
        this.s(v9_2, v0.getCustomerResult());
        this.s(v9_2, v0.getCompanyResult());
        this.m(v9_2);
        return;
    }

    private void p(android.content.Context p3)
    {
        android.view.LayoutInflater.from(p3).inflate(2131560530, this);
        this.findViewById(2131364358).setOnClickListener(new com.yunke.helper.ui.c9());
        this.f = ((android.widget.TextView) this.findViewById(2131365770));
        this.j = ((android.widget.LinearLayout) this.findViewById(2131364024));
        java.util.ArrayList v0_9 = ((com.liuguangqiang.swipeback.SwipeBackLayout) this.findViewById(2131362831));
        this.k = v0_9;
        v0_9.setDragEdge(com.liuguangqiang.swipeback.SwipeBackLayout$d.a);
        this.k.setFinishAnchor(1120403456);
        this.k.setOnLayoutDismissListener(new com.yunke.helper.ui.d9());
        java.util.ArrayList v0_14 = ((android.view.ViewGroup$MarginLayoutParams) this.k.getLayoutParams());
        v0_14.leftMargin = com.yunke.helper.ui.DpUtil.c(this.getContext());
        v0_14.width = com.yunke.helper.ui.DpUtil.c(this.getContext());
        this.k.setLayoutParams(v0_14);
        this.g = ((android.widget.TextView) this.findViewById(2131366200));
        this.h = ((android.widget.TextView) this.findViewById(2131366145));
        this.i = ((android.widget.TextView) this.findViewById(2131365054));
        this.a = ((net.lucode.hackware.magicindicator.MagicIndicator) this.findViewById(2131364798));
        this.b = ((androidx.viewpager.widget.ViewPager) this.findViewById(2131366345));
        java.util.ArrayList v0_33 = new java.util.ArrayList();
        v0_33.add("基本信息");
        v0_33.add("企业信息");
        this.r(v0_33, p3);
        return;
    }

    private void q(android.content.Context p2)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(p2);
        v0_1.setAdjustMode(1);
        v0_1.setAdapter(new com.yunke.helper.ui.WindowContactInfo$1(this));
        this.a.setNavigator(v0_1);
        return;
    }

    private void r(java.util.List p3, android.content.Context p4)
    {
        this.b.setOffscreenPageLimit(2);
        com.yunke.helper.ui.WindowContactInfo$2 v0_2 = new com.yunke.helper.ui.WindowContactInfo$2(this, p3, p4);
        this.m = v0_2;
        this.b.setAdapter(v0_2);
        this.q(p4);
        net.lucode.hackware.magicindicator.e.a(this.a, this.b);
        return;
    }

    private void s(java.util.List p1, java.util.List p2)
    {
        if (p2 != null) {
            p1.addAll(p2);
        }
        return;
    }

    private void setHeadInfo(com.yunke.common.net.request.WxCustomerBody p5)
    {
        if (!android.text.TextUtils.isEmpty(p5.getCustomerWechatRemark())) {
            this.f.setText(p5.getCustomerWechatRemark());
            if (!android.text.TextUtils.isEmpty(p5.getCustomerWechatNickname())) {
                this.g.setVisibility(0);
            } else {
                this.g.setVisibility(8);
            }
        } else {
            this.g.setVisibility(8);
            this.f.setText(p5.getCustomerWechatNickname());
        }
        android.widget.TextView v0_8 = com.yunke.common.utils.b0.e("key_service_wxid_setting", 0);
        if ((!android.text.TextUtils.isEmpty(p5.getCustomerWechatAlias())) && (v0_8 != 1)) {
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        if (!android.text.TextUtils.isEmpty(p5.getCustomerWechatArea())) {
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
        this.g.setText(String.format("昵称: %s", new Object[] {p5.getCustomerWechatNickname()})));
        this.h.setText(String.format("微信号: %s", new Object[] {p5.getCustomerWechatAlias()})));
        this.i.setText(String.format("地区: %s", new Object[] {p5.getCustomerWechatArea()})));
        return;
    }

    protected void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.e9(this), 100);
        return;
    }

    public void onCompanyQueryComplete(com.yunke.common.net.entity.QiXinCompanyDetailEntity p8)
    {
        if (this.l != null) {
            com.yunke.helper.ui.WindowContactInfo$4 v0_6 = new java.util.HashMap();
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            com.yunke.common.net.request.WxCustomerEditBody v2_4 = this.l.iterator();
            while (v2_4.hasNext()) {
                java.util.List v4_3;
                com.yunke.common.net.request.WxCustomerEditBody$CustomeFileValue v3_6 = ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v2_4.next());
                if (!v3_6.getFieldCode().equals("company")) {
                    v4_3 = 0;
                } else {
                    v4_3 = p8.getName();
                    v3_6.setValues(java.util.Collections.singletonList(v4_3));
                }
                if (v3_6.getFieldCode().equals("comAdress")) {
                    v4_3 = p8.getAddress();
                    v3_6.setValues(java.util.Collections.singletonList(v4_3));
                }
                if (v3_6.getFieldCode().equals("econKind")) {
                    v4_3 = p8.getEcon_kind();
                    v3_6.setValues(java.util.Collections.singletonList(v4_3));
                }
                if (v3_6.getFieldCode().equals("operName")) {
                    v4_3 = p8.getOper_name();
                    v3_6.setValues(java.util.Collections.singletonList(v4_3));
                }
                if (v3_6.getFieldCode().equals("registCapi")) {
                    v4_3 = p8.getRegist_capi();
                    v3_6.setValues(java.util.Collections.singletonList(v4_3));
                }
                if (v3_6.getFieldCode().equals("scope")) {
                    v4_3 = p8.getScope();
                    v3_6.setValues(java.util.Collections.singletonList(v4_3));
                }
                if (v4_3 != null) {
                    v0_6.put("wechatAlias", v3_6.getWechatAlias());
                    v0_6.put("wechatNickname", v3_6.getCustomerWechatNickname());
                    v0_6.put("customerWechatAlias", v3_6.getCustomerWechatAlias());
                    v0_6.put("customerWechatArea", v3_6.getCustomerWechatArea());
                    if (!"0".equals(v3_6.getDefine())) {
                        if ("1".equals(v3_6.getDefine())) {
                            v1_1.add(new com.yunke.common.net.request.WxCustomerEditBody$CustomeFileValue().id(v3_6.getId()).values(com.yunke.helper.ui.a9.a(v4_3)));
                        }
                    } else {
                        v0_6.put(v3_6.getFieldCode(), v4_3);
                    }
                }
            }
            retrofit2.Call v8_1 = this.d;
            if (v8_1 != null) {
                v8_1.c(this.l);
            }
            com.yunke.common.net.d.with().e0(new com.yunke.common.net.request.WxCustomerEditBody().info(v0_6).customFieldValues(v1_1)).enqueue(new com.yunke.helper.ui.WindowContactInfo$4(this));
        }
        return;
    }

    public void onCustomerInfo(com.yunke.common.net.entity.YunkeContactInfoEntity p2)
    {
        if (p2 != null) {
            this.o(this.n, p2);
        }
        return;
    }

    protected void onDetachedFromWindow()
    {
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        super.onDetachedFromWindow();
        return;
    }

    public void onGetWeChatBody(com.yunke.common.net.request.WxCustomerBody p2)
    {
        com.yunke.util.GsonUtils.a.d(p2);
        this.n = p2;
        com.yunke.helper.ui.window.WindowWxCustomerSelectLableInfo v0_1 = this.e;
        if ((v0_1 != null) && (v0_1.d())) {
            this.e.e(p2);
        }
        return;
    }

    public void onRepeatFriend(com.yunke.common.net.entity.DataIntEntity p3)
    {
        if ((p3 != null) && (p3.getData() == 1)) {
            this.j.addView(new com.yunke.helper.card.CustomeFiledRepeatFriendCard(this.j, this.getContext()).itemView);
        }
        return;
    }

    public void setVisibility(int p3)
    {
        if (p3 == null) {
            super.setVisibility(p3);
        }
        com.liuguangqiang.swipeback.SwipeBackLayout v3_2;
        android.view.ViewGroup$MarginLayoutParams v0_3 = new android.transition.AutoTransition();
        v0_3.addListener(new com.yunke.helper.ui.WindowContactInfo$3(this, p3));
        android.transition.TransitionManager.beginDelayedTransition(this, v0_3);
        android.view.ViewGroup$MarginLayoutParams v0_1 = ((android.view.ViewGroup$MarginLayoutParams) this.k.getLayoutParams());
        if (p3 != null) {
            v3_2 = com.yunke.helper.ui.DpUtil.c(this.getContext());
        } else {
            v3_2 = 0;
        }
        v0_1.leftMargin = v3_2;
        this.k.setLayoutParams(v0_1);
        return;
    }

    public void t(com.yunke.common.net.request.WxCustomerBody p4, int p5)
    {
        com.yunke.helper.ui.b9 v0_0 = com.yunke.util.GsonUtils.a;
        v0_0.d(p4);
        long v1_2 = new StringBuilder();
        v1_2.append("WindowContactInfo--");
        v1_2.append(v0_0.d(p4));
        com.yunke.util.j.c("wxz", v1_2.toString());
        this.n = p4;
        com.yunke.helper.ui.b9 v0_2 = this.b;
        if (v0_2 != null) {
            v0_2.setCurrentItem(p5);
        }
        android.os.Handler v5_1 = this.c;
        if (v5_1 != null) {
            v5_1.d();
        }
        android.os.Handler v5_2 = this.d;
        if (v5_2 != null) {
            v5_2.b();
        }
        android.os.Handler v5_3 = this.e;
        if (v5_3 != null) {
            v5_3.e(p4);
        }
        this.setHeadInfo(p4);
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.b9(p4), 500);
        return;
    }

    public void u()
    {
        return;
    }
}
