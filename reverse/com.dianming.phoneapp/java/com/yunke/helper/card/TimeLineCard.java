package com.yunke.helper.card;
public class TimeLineCard extends com.yunke.helper.card.CustomeYunkeCard {
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.LinearLayout h;
    private android.widget.LinearLayout i;
    private android.widget.LinearLayout j;
    private android.widget.LinearLayout k;
    private com.yunke.helper.ui.ColorFontTextView l;
    private com.yunke.helper.ui.VoicePlayView m;
    private android.widget.LinearLayout n;
    private android.widget.TextView o;
    private android.widget.TextView p;
    private android.widget.TextView q;
    private android.widget.LinearLayout r;
    private android.widget.LinearLayout s;
    private android.widget.LinearLayout t;

    public TimeLineCard(android.view.ViewGroup p2, android.content.Context p3)
    {
        super(2131558954, p2, p3);
        super.d = ((android.widget.TextView) super.itemView.findViewById(2131366045));
        super.l = ((com.yunke.helper.ui.ColorFontTextView) super.itemView.findViewById(2131366050));
        super.i = ((android.widget.LinearLayout) super.itemView.findViewById(2131364012));
        super.g = ((android.widget.TextView) super.itemView.findViewById(2131365941));
        super.k = ((android.widget.LinearLayout) super.itemView.findViewById(2131364027));
        super.e = ((android.widget.TextView) super.itemView.findViewById(2131365295));
        super.h = ((android.widget.LinearLayout) super.itemView.findViewById(2131363990));
        super.f = ((android.widget.TextView) super.itemView.findViewById(2131365509));
        super.m = ((com.yunke.helper.ui.VoicePlayView) super.itemView.findViewById(2131366276));
        super.j = ((android.widget.LinearLayout) super.itemView.findViewById(2131364023));
        super.n = ((android.widget.LinearLayout) super.itemView.findViewById(2131363926));
        super.r = ((android.widget.LinearLayout) super.itemView.findViewById(2131363956));
        super.o = ((android.widget.TextView) super.itemView.findViewById(2131365270));
        super.p = ((android.widget.TextView) super.itemView.findViewById(2131365558));
        super.s = ((android.widget.LinearLayout) super.itemView.findViewById(2131364034));
        super.q = ((android.widget.TextView) super.itemView.findViewById(2131366210));
        super.t = ((android.widget.LinearLayout) super.itemView.findViewById(2131364020));
        return;
    }

    private void f(com.yunke.common.net.entity.TimeLineEntity p10, String p11, String p12, boolean p13)
    {
        if ((p10.getCallDuration() == null) || (p10.getCallDuration().intValue() <= 0)) {
            this.k.setVisibility(8);
            this.e.setVisibility(8);
            this.e.setText("");
            this.l.setTextColor(androidx.core.content.ContextCompat.getColor(this.b, 2131100631));
            if (android.text.TextUtils.isEmpty(p10.getUserName())) {
                this.l.setText(p12);
                return;
            } else {
                if (p13 == null) {
                    com.yunke.helper.ui.ColorFontTextView v10_10 = p10.getUserName();
                    int v11_9 = v10_10.length();
                    if (v10_10.length() > 10) {
                        int v11_11 = new StringBuilder();
                        v11_11.append(v10_10.substring(0, 10));
                        v11_11.append("...");
                        v10_10 = v11_11.toString();
                        v11_9 = v10_10.length();
                    }
                    StringBuilder v0_13 = new StringBuilder();
                    v0_13.append(v10_10);
                    v0_13.append(p12);
                    android.text.SpannableStringBuilder v13_6 = new android.text.SpannableStringBuilder(v0_13.toString());
                    v13_6.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.b, 2131099722)), 0, v11_9, 33);
                    this.l.setText(v13_6);
                    return;
                } else {
                    this.l.setText(p12);
                    return;
                }
            }
        } else {
            if (!android.text.TextUtils.isEmpty(p10.getRecordFile())) {
                this.k.setVisibility(0);
            }
            this.e.setVisibility(0);
            int v12_18 = p10.getCallDuration().intValue();
            StringBuilder v0_14 = (v12_18 / 60);
            int v12_19 = (v12_18 % 60);
            if (v12_19 <= 0) {
                v12_19 = 1;
            }
            int v6_2 = this.e;
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("时长 ");
            v7_1.append(String.format("%2d:%2d", new Object[] {Integer.valueOf(v0_14), Integer.valueOf(v12_19)})).replaceAll(" ", "0"));
            v6_2.setText(v7_1.toString());
            this.l.setTextColor(androidx.core.content.ContextCompat.getColor(this.b, 2131100670));
            if (android.text.TextUtils.isEmpty(p10.getUserName())) {
                this.l.setText(p11);
                return;
            } else {
                if (p13 == null) {
                    com.yunke.helper.ui.ColorFontTextView v10_2 = p10.getUserName();
                    int v12_8 = v10_2.length();
                    if (v10_2.length() > 10) {
                        int v12_10 = new StringBuilder();
                        v12_10.append(v10_2.substring(0, 10));
                        v12_10.append("...");
                        v10_2 = v12_10.toString();
                        v12_8 = v10_2.length();
                    }
                    StringBuilder v0_8 = new StringBuilder();
                    v0_8.append(v10_2);
                    v0_8.append(p11);
                    android.text.SpannableStringBuilder v13_3 = new android.text.SpannableStringBuilder(v0_8.toString());
                    v13_3.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.b, 2131099722)), 0, v12_8, 33);
                    this.l.setText(v13_3);
                    return;
                } else {
                    this.l.setText(p11);
                    return;
                }
            }
        }
    }

    private void g()
    {
        this.e.setVisibility(8);
        this.i.setVisibility(8);
        this.f.setVisibility(8);
        this.h.setVisibility(8);
        this.j.setVisibility(8);
        this.m.setVisibility(8);
        this.k.setVisibility(8);
        return;
    }

    private void i(String p3, com.yunke.common.net.entity.TimeLineEntity p4)
    {
        this.n.setVisibility(8);
        if (android.text.TextUtils.isEmpty(p4.getRemark())) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
            return;
        } else {
            this.h.setVisibility(0);
            this.f.setVisibility(0);
            android.widget.TextView v0_3 = this.f;
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append(p3);
            v1_3.append(p4.getRemark());
            v0_3.setText(v1_3.toString());
            return;
        }
    }

    private void j(String p4, com.yunke.common.net.entity.TimeLineEntity p5, boolean p6)
    {
        this.l.setTextColor(androidx.core.content.ContextCompat.getColor(this.b, 2131100631));
        if (android.text.TextUtils.isEmpty(p5.getUserName())) {
            this.l.setText(p4);
            return;
        } else {
            if (p6 == 0) {
                int v5_2 = p5.getUserName();
                int v6_1 = v5_2.length();
                if (v5_2.length() > 10) {
                    int v6_3 = new StringBuilder();
                    v6_3.append(v5_2.substring(0, 10));
                    v6_3.append("...");
                    v5_2 = v6_3.toString();
                    v6_1 = v5_2.length();
                }
                int v2_3 = new StringBuilder();
                v2_3.append(v5_2);
                v2_3.append(p4);
                android.text.SpannableStringBuilder v0_3 = new android.text.SpannableStringBuilder(v2_3.toString());
                v0_3.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.b, 2131099722)), 0, v6_1, 33);
                this.l.setText(v0_3);
                return;
            } else {
                this.l.setText(p4);
                return;
            }
        }
    }

    private void k(com.yunke.common.net.entity.TimeLineEntity p7)
    {
        this.l.setTextColor(androidx.core.content.ContextCompat.getColor(this.b, 2131100631));
        if ((android.text.TextUtils.isEmpty(p7.getRemark())) || ((p7.getTimeLineType().intValue() != 23) && ((p7.getTimeLineType().intValue() != 24) && (p7.getTimeLineType().intValue() != 25)))) {
            this.l.setText("");
        } else {
            if (!com.yunke.helper.x0.c(p7.getCustomerName())) {
                this.l.f(p7.getRemark(), p7.getCustomerName(), "null").e("#ffb258");
            } else {
                this.l.f(p7.getRemark(), p7.getCustomerName(), "null").e("#ffb258");
            }
        }
        if ((android.text.TextUtils.isEmpty(p7.getKeyword())) && (android.text.TextUtils.isEmpty(p7.getSensitiveWord()))) {
            this.j.setVisibility(8);
        } else {
            android.widget.LinearLayout v0_32 = new StringBuffer();
            if (!android.text.TextUtils.isEmpty(p7.getKeyword())) {
                String v4_16 = new StringBuilder();
                v4_16.append("关键词：");
                v4_16.append(p7.getKeyword());
                v0_32.append(v4_16.toString());
            }
            if (!android.text.TextUtils.isEmpty(p7.getSensitiveWord())) {
                if (android.text.TextUtils.isEmpty(v0_32.toString())) {
                    String v4_23 = new StringBuilder();
                    v4_23.append("敏感词：");
                    v4_23.append(p7.getSensitiveWord());
                    v0_32.append(v4_23.toString());
                } else {
                    String v4_2 = new StringBuilder();
                    v4_2.append("\n敏感词：");
                    v4_2.append(p7.getSensitiveWord());
                    v0_32.append(v4_2.toString());
                }
            }
            this.j.setVisibility(0);
            this.j.removeAllViews();
            String v4_7 = new android.widget.TextView(this.b);
            v4_7.setTextSize(1094713344);
            v4_7.setTextColor(-16777216);
            v4_7.setText(v0_32);
            this.j.addView(v4_7);
        }
        this.l.setOnClickListener(new com.yunke.helper.card.TimeLineCard$b(this, p7));
        if ((p7.getImagesNum() == 0) && ((p7.getRedPacketsNum() == 0) && ((p7.getVoiceCallsNum() == 0) && ((p7.getVideoCallsNum() == 0) && ((p7.getTransferNum() == 0) && (p7.getFileNum() == 0)))))) {
            this.n.setVisibility(8);
            return;
        } else {
            android.widget.LinearLayout v0_12 = new StringBuffer();
            if (p7.getImagesNum() != 0) {
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("#");
                v3_2.append(p7.getImagesNum());
                v3_2.append("个图片");
                v0_12.append(v3_2.toString());
            }
            if (p7.getVoiceCallsNum() != 0) {
                StringBuilder v3_6 = new StringBuilder();
                v3_6.append("#");
                v3_6.append(p7.getVoiceCallsNum());
                v3_6.append("语音通话");
                v0_12.append(v3_6.toString());
            }
            if (p7.getVideoCallsNum() != 0) {
                StringBuilder v3_10 = new StringBuilder();
                v3_10.append("#");
                v3_10.append(p7.getVideoCallsNum());
                v3_10.append("视频通话");
                v0_12.append(v3_10.toString());
            }
            if (p7.getRedPacketsNum() != 0) {
                StringBuilder v3_14 = new StringBuilder();
                v3_14.append("#");
                v3_14.append(p7.getRedPacketsNum());
                v3_14.append("个红包");
                v0_12.append(v3_14.toString());
            }
            if (p7.getTransferNum() != 0) {
                StringBuilder v3_18 = new StringBuilder();
                v3_18.append("#");
                v3_18.append(p7.getTransferNum());
                v3_18.append("次转账");
                v0_12.append(v3_18.toString());
                if (!android.text.TextUtils.isEmpty(p7.getTransferAmount())) {
                    StringBuilder v3_23 = new StringBuilder();
                    v3_23.append(",金额");
                    v3_23.append(p7.getTransferAmount());
                    v0_12.append(v3_23.toString());
                }
            }
            if (p7.getFileNum() != 0) {
                StringBuilder v3_27 = new StringBuilder();
                v3_27.append("#");
                v3_27.append(p7.getFileNum());
                v3_27.append("个文件");
                v0_12.append(v3_27.toString());
            }
            this.n.setVisibility(0);
            this.n.removeAllViews();
            android.widget.TextView v7_8 = new android.widget.TextView(this.b);
            v7_8.setTextSize(1094713344);
            v7_8.setTextColor(androidx.core.content.ContextCompat.getColor(this.b, 2131099720));
            v7_8.setText(v0_12);
            this.n.addView(v7_8);
            return;
        }
    }

    private void l(String p3, com.yunke.common.net.entity.TimeLineEntity p4, boolean p5)
    {
        this.n.setVisibility(8);
        this.j(p3, p4, p5);
        return;
    }

    private void m(String p1, com.yunke.common.net.entity.TimeLineEntity p2, boolean p3)
    {
        this.j(p1, p2, p3);
        return;
    }

    private void n(String p3, com.yunke.common.net.entity.TimeLineEntity p4, boolean p5)
    {
        this.n.setVisibility(8);
        this.j(p3, p4, p5);
        return;
    }

    private void o(com.yunke.common.net.entity.TimeLineEntity p1)
    {
        this.k(p1);
        return;
    }

    protected bridge synthetic void b(x2.b p1)
    {
        this.e(((com.yunke.common.net.entity.TimeLineEntity) p1));
        return;
    }

    protected bridge synthetic void d(android.view.View p1, x2.b p2)
    {
        this.h(p1, ((com.yunke.common.net.entity.TimeLineEntity) p2));
        return;
    }

    protected void e(com.yunke.common.net.entity.TimeLineEntity p23)
    {
        void v0_0 = this;
        String v3_22 = 0;
        if (android.text.TextUtils.isEmpty(p23.getYear())) {
            if (android.text.TextUtils.isEmpty(p23.getDay())) {
                this.s.setVisibility(8);
                this.r.setVisibility(8);
                this.t.setVisibility(0);
                if (!android.text.TextUtils.isEmpty(p23.getCreatedTime())) {
                    com.yunke.helper.ui.ColorFontTextView v2_29 = java.util.Calendar.getInstance();
                    int v9_11 = java.util.Calendar.getInstance();
                    v2_29.setTime(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p23.getCreatedTime()));
                    String v10_5 = new StringBuffer();
                    if (v2_29.get(1) != v9_11.get(1)) {
                        if (v2_29.get(1) != v9_11.get(1)) {
                            v10_5.append(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault()).format(v2_29.getTime()));
                        } else {
                            v10_5.append(new java.text.SimpleDateFormat("MM-dd HH:mm", java.util.Locale.getDefault()).format(v2_29.getTime()));
                        }
                    } else {
                        if (v2_29.get(2) != v9_11.get(2)) {
                        } else {
                            if (v2_29.get(5) != v9_11.get(5)) {
                            } else {
                                v10_5.append("今天 ");
                                v10_5.append(new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(v2_29.getTime()));
                            }
                        }
                    }
                    this.d.setText(v10_5);
                } else {
                    this.d.setText("");
                    if ((android.text.TextUtils.isEmpty(p23.getUserId())) || (!p23.getUserId().equals(com.yunke.login.l0.C().getUserId()))) {
                        com.yunke.helper.ui.ColorFontTextView v2_5 = 0;
                    } else {
                        v2_5 = 1;
                    }
                    if (p23.getTimeLineType() != null) {
                        v0_0 = this.g();
                        int v9_4 = p23.getTimeLineType().intValue();
                        int v13_0 = 33;
                        int v14_0 = 2131099722;
                        int v8_0 = 1094713344;
                        switch (v9_4) {
                            case 0:
                                v0_0 = v0_0.i("电话备注：", p23).f(p23, "呼出电话", "呼出电话未接通", v2_5);
                                break;
                            case 1:
                                v0_0 = v0_0.i("电话备注：", p23).f(p23, "呼入电话", "呼入电话未接通", v2_5);
                                break;
                            case 2:
                                v0_0 = v0_0.m("发送邮件", p23, v2_5).i("", p23);
                                break;
                            case 3:
                                void v0_3 = v0_0.m("发送邮件", p23, v2_5);
                                if (!android.text.TextUtils.isEmpty(p23.getTitle())) {
                                    v0_3.h.setVisibility(0);
                                    v0_3.f.setVisibility(0);
                                    v0_3.m.setVisibility(8);
                                    com.yunke.helper.ui.ColorFontTextView v2_67 = v0_3.f;
                                    String v3_49 = new StringBuilder();
                                    v3_49.append("邮件标题：");
                                    v3_49.append(p23.getTitle());
                                    v2_67.setText(v3_49.toString());
                                } else {
                                    v0_3.h.setVisibility(8);
                                    v0_3.f.setVisibility(8);
                                    v0_3.m.setVisibility(8);
                                }
                                v0_0 = v0_3.i("", p23);
                                break;
                            case 4:
                                v0_0 = v0_0.m("发送短信", p23, v2_5).i("", p23);
                                if (!android.text.TextUtils.isEmpty(p23.getContent())) {
                                    v0_0.h.setVisibility(0);
                                    v0_0.f.setVisibility(0);
                                    v0_0.m.setVisibility(8);
                                    com.yunke.helper.ui.ColorFontTextView v2_51 = v0_0.f;
                                    String v3_39 = new StringBuilder();
                                    v3_39.append("短信内容：");
                                    v3_39.append(p23.getContent());
                                    v2_51.setText(v3_39.toString());
                                } else {
                                    if (!android.text.TextUtils.isEmpty(p23.getTitle())) {
                                        v0_0.h.setVisibility(0);
                                        v0_0.f.setVisibility(0);
                                        v0_0.m.setVisibility(8);
                                        com.yunke.helper.ui.ColorFontTextView v2_57 = v0_0.f;
                                        String v3_43 = new StringBuilder();
                                        v3_43.append("短信标题：");
                                        v3_43.append(p23.getTitle());
                                        v2_57.setText(v3_43.toString());
                                    } else {
                                        v0_0.h.setVisibility(8);
                                        v0_0.f.setVisibility(8);
                                        v0_0.m.setVisibility(8);
                                    }
                                }
                                break;
                            case 5:
                                v0_0 = v0_0.m("群发短信", p23, v2_5).i("", p23);
                                if (!android.text.TextUtils.isEmpty(p23.getTitle())) {
                                    v0_0.h.setVisibility(0);
                                    v0_0.f.setVisibility(0);
                                    v0_0.m.setVisibility(8);
                                    com.yunke.helper.ui.ColorFontTextView v2_42 = v0_0.f;
                                    String v3_33 = new StringBuilder();
                                    v3_33.append("短信标题：");
                                    v3_33.append(p23.getTitle());
                                    v2_42.setText(v3_33.toString());
                                } else {
                                    v0_0.h.setVisibility(8);
                                    v0_0.f.setVisibility(8);
                                    v0_0.m.setVisibility(8);
                                }
                                break;
                            case 6:
                                v0_0 = v0_0.l("添加客户备注", p23, v2_5);
                                break;
                            case 7:
                                v0_0 = v0_0.l("添加客户备注", p23, v2_5);
                                if (!android.text.TextUtils.isEmpty(p23.getRemark())) {
                                    v0_0.j.setVisibility(0);
                                    v0_0.j.removeAllViews();
                                    com.yunke.helper.ui.ColorFontTextView v2_35 = new android.widget.TextView(v0_0.b);
                                    v2_35.setTextSize(1094713344);
                                    v2_35.setTextColor(-16777216);
                                    v2_35.setText(p23.getRemark());
                                    v0_0.j.addView(v2_35);
                                } else {
                                    v0_0.j.setVisibility(8);
                                }
                                break;
                            case 8:
                                v0_0 = v0_0.l("添加此客户", p23, v2_5);
                                break;
                            case 9:
                                v0_0 = v0_0.l("修改客户信息", p23, v2_5);
                                v0_0.n.setVisibility(8);
                                if (p23.getModifyDetail() == null) {
                                    v0_0.j.setVisibility(8);
                                } else {
                                    if (p23.getModifyDetail().size() <= 0) {
                                        v0_0.j.setVisibility(8);
                                    } else {
                                        v0_0.j.setVisibility(0);
                                        v0_0.j.removeAllViews();
                                        int v5_13 = p23.getModifyDetail().iterator();
                                        while (v5_13.hasNext()) {
                                            int v14_1;
                                            int v13_1;
                                            int v9_7 = ((String) v5_13.next());
                                            int v18_0 = v3_22;
                                            android.widget.TextView v12_2 = new android.widget.TextView(v0_0.b);
                                            v12_2.setTextColor(android.graphics.Color.parseColor("#999999"));
                                            v12_2.setTextSize(v8_0);
                                            if (android.text.TextUtils.isEmpty(v9_7)) {
                                                v14_1 = v13_0;
                                                v13_1 = v14_0;
                                            } else {
                                                if ((!v9_7.contains("：")) || (!v9_7.contains("--->"))) {
                                                    if (!v9_7.contains("：")) {
                                                        String v3_11 = v9_7;
                                                        int v9_8 = " ";
                                                    } else {
                                                        if (!v9_7.equals("群组：1")) {
                                                            String v4_1;
                                                            int v9_9 = v9_7.split("：");
                                                            int v13_7 = new StringBuilder();
                                                            v13_7.append(v9_9[v18_0]);
                                                            v13_7.append("：");
                                                            String v3_12 = v13_7.toString();
                                                            if (v9_9.length != 2) {
                                                                v9_8 = v3_12;
                                                                v4_1 = " ";
                                                            } else {
                                                                int v9_10 = v9_9[1];
                                                                if (!v3_12.contains("群组")) {
                                                                    String v4_4 = new StringBuilder();
                                                                    v4_4.append(v3_12);
                                                                    v4_4.append("空");
                                                                    v3_12 = v4_4.toString();
                                                                    v4_1 = v9_10;
                                                                } else {
                                                                    if (!v9_10.contains("1")) {
                                                                        v3_12 = "群组：客户";
                                                                    } else {
                                                                        v4_1 = v9_10.replace("1", "客户");
                                                                    }
                                                                }
                                                                v9_8 = v3_12;
                                                            }
                                                            v3_11 = v4_1;
                                                        } else {
                                                            v3_11 = "";
                                                            v9_8 = "";
                                                        }
                                                    }
                                                } else {
                                                    String v3_14 = v9_7.split("--->");
                                                    v9_8 = v3_14[v18_0];
                                                    if ((v9_8.contains("群组")) && (v9_8.contains("1"))) {
                                                        v9_8 = v9_8.replace("1", "客户");
                                                    }
                                                    if (v9_8.contains("null")) {
                                                        v9_8 = v9_8.replace("null", "空");
                                                    }
                                                    if (v3_14.length != 2) {
                                                        v3_11 = "\" \"";
                                                    } else {
                                                        v3_11 = v3_14[1];
                                                        if ((v9_8.contains("群组")) && (v3_11.contains("1"))) {
                                                            v3_11 = v3_11.replace("1", "客户");
                                                        }
                                                    }
                                                }
                                                if ((android.text.TextUtils.isEmpty(v9_8)) || (android.text.TextUtils.isEmpty(v3_11))) {
                                                    v13_1 = 2131099722;
                                                    v14_1 = 33;
                                                } else {
                                                    String v3_18;
                                                    int v8_4 = new StringBuilder();
                                                    v8_4.append("\"");
                                                    v8_4.append(v9_8);
                                                    v8_4.append("\"修改为\"");
                                                    v8_4.append(v3_11);
                                                    v8_4.append("\"");
                                                    String v4_11 = new android.text.SpannableStringBuilder(v8_4.toString());
                                                    if (v2_5 == null) {
                                                        v13_1 = 2131099722;
                                                        v3_18 = new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131099722));
                                                    } else {
                                                        v3_18 = new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131099710));
                                                        v13_1 = 2131099722;
                                                    }
                                                    v14_1 = 33;
                                                    v4_11.setSpan(v3_18, (v9_8.length() + 5), v4_11.length(), 33);
                                                    v12_2.setText(v4_11);
                                                }
                                                v0_0.j.addView(v12_2);
                                            }
                                            v14_0 = v13_1;
                                            v13_0 = v14_1;
                                            v3_22 = v18_0;
                                            v8_0 = 1094713344;
                                        }
                                    }
                                }
                                break;
                            case 10:
                                v0_0 = v0_0.n("删除客户", p23, v2_5);
                                break;
                            case 11:
                                v0_0 = v0_0.l("跟进人变更", p23, v2_5);
                                if (!android.text.TextUtils.isEmpty(p23.getRemark())) {
                                    com.yunke.helper.ui.ColorFontTextView v2_20;
                                    v0_0.j.setVisibility(0);
                                    v0_0.j.removeAllViews();
                                    int v6_6 = new android.widget.TextView(v0_0.b);
                                    v6_6.setTextSize(1094713344);
                                    v6_6.setTextColor(-16777216);
                                    int v5_4 = new android.text.SpannableStringBuilder(p23.getRemark());
                                    if (v2_5 == null) {
                                        v2_20 = new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131099722));
                                    } else {
                                        v2_20 = new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131099710));
                                    }
                                    v5_4.setSpan(v2_20, 0, p23.getRemark().length(), 33);
                                    v6_6.setText(v5_4);
                                    v0_0.j.addView(v6_6);
                                } else {
                                    v0_0.j.setVisibility(8);
                                }
                                break;
                            case 12:
                                v0_0 = v0_0.l("收到短信", p23, v2_5);
                                if (!android.text.TextUtils.isEmpty(p23.getContent())) {
                                    v0_0.h.setVisibility(0);
                                    v0_0.f.setVisibility(0);
                                    v0_0.m.setVisibility(8);
                                    com.yunke.helper.ui.ColorFontTextView v2_13 = v0_0.f;
                                    String v3_1 = new StringBuilder();
                                    v3_1.append("短信内容：");
                                    v3_1.append(p23.getContent());
                                    v2_13.setText(v3_1.toString());
                                } else {
                                    v0_0.h.setVisibility(8);
                                    v0_0.f.setVisibility(8);
                                    v0_0.m.setVisibility(8);
                                }
                                break;
                            default:
                                switch (v9_4) {
                                    case 21:
                                        v0_0 = v0_0.i("备注：", p23);
                                        if (!android.text.TextUtils.isEmpty(p23.getRecordFile())) {
                                            int v5_22;
                                            v0_0.k.setVisibility(0);
                                            v0_0.e.setVisibility(0);
                                            if (p23.getCallDuration() == null) {
                                                v5_22 = 0;
                                            } else {
                                                v5_22 = p23.getCallDuration().intValue();
                                            }
                                            int v8_11;
                                            int v6_9 = (v5_22 / 60);
                                            int v5_24 = (v5_22 % 60);
                                            if (v5_24 <= 0) {
                                                v8_11 = 1;
                                            } else {
                                                v8_11 = v5_24;
                                            }
                                            int v5_25 = v0_0.e;
                                            android.text.SpannableStringBuilder v7_10 = new StringBuilder();
                                            v7_10.append("时长 ");
                                            v7_10.append(String.format("%2d:%2d", new Object[] {Integer.valueOf(v6_9), Integer.valueOf(v8_11)})).replaceAll(" ", "0"));
                                            v5_25.setText(v7_10.toString());
                                            v0_0.l.setTextColor(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131100670));
                                            if (android.text.TextUtils.isEmpty(p23.getUserName())) {
                                                v0_0.l.setText("添加拜访录音");
                                            } else {
                                                if (v2_5 == null) {
                                                    com.yunke.helper.ui.ColorFontTextView v2_86 = p23.getUserName();
                                                    int v5_29 = v2_86.length();
                                                    if (v2_86.length() > 10) {
                                                        int v5_31 = new StringBuilder();
                                                        v5_31.append(v2_86.substring(0, 10));
                                                        v5_31.append("...");
                                                        v2_86 = v5_31.toString();
                                                        v5_29 = v2_86.length();
                                                    }
                                                    int v8_17 = new StringBuilder();
                                                    v8_17.append(v2_86);
                                                    v8_17.append("添加拜访录音");
                                                    android.text.SpannableStringBuilder v7_14 = new android.text.SpannableStringBuilder(v8_17.toString());
                                                    v7_14.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131099722)), 0, v5_29, 33);
                                                    v0_0.l.setText(v7_14);
                                                } else {
                                                    v0_0.l.setText("添加拜访录音");
                                                }
                                            }
                                        }
                                        break;
                                    case 22:
                                        v0_0 = v0_0.l("添加通话备注", p23, v2_5);
                                        if (!android.text.TextUtils.isEmpty(p23.getRemarkRecord())) {
                                            v0_0.j.setVisibility(0);
                                            v0_0.j.removeAllViews();
                                            com.yunke.helper.ui.ColorFontTextView v2_83 = new android.widget.TextView(v0_0.b);
                                            v2_83.setTextSize(1094713344);
                                            v2_83.setTextColor(-16777216);
                                            v2_83.setText(p23.getRemarkRecord());
                                            v0_0.j.addView(v2_83);
                                        } else {
                                            v0_0.j.setVisibility(8);
                                        }
                                        break;
                                    case 23:
                                        this.o(p23);
                                        break;
                                    case 24:
                                        this.o(p23);
                                        break;
                                    case 25:
                                        this.o(p23);
                                        break;
                                    case 26:
                                        v0_0.n.setVisibility(8);
                                        v0_0.l.setTextColor(androidx.core.content.ContextCompat.getColor(v0_0.b, 2131100631));
                                        if (!android.text.TextUtils.isEmpty(p23.getRemark())) {
                                            v0_0.l.setText(new android.text.SpannableStringBuilder(p23.getRemark()));
                                        } else {
                                            v0_0.l.setText("协作人变更");
                                        }
                                        break;
                                    default:
                                }
                        }
                    }
                    if ((!android.text.TextUtils.isEmpty(p23.getShowRecord())) && ("1".equals(p23.getShowRecord()))) {
                        v0_0.k.setVisibility(8);
                        v0_0.e.setVisibility(8);
                        v0_0.f.setVisibility(8);
                    }
                    v0_0.k.setOnClickListener(new com.yunke.helper.card.TimeLineCard$a(v0_0, p23));
                    return;
                }
            } else {
                this.s.setVisibility(8);
                this.r.setVisibility(0);
                this.t.setVisibility(8);
                this.o.setText(p23.getDay());
                this.p.setText(p23.getMonth());
                return;
            }
        } else {
            this.s.setVisibility(0);
            this.r.setVisibility(8);
            this.t.setVisibility(8);
            this.q.setText(p23.getYear());
            return;
        }
    }

    protected void h(android.view.View p1, com.yunke.common.net.entity.TimeLineEntity p2)
    {
        return;
    }
}
