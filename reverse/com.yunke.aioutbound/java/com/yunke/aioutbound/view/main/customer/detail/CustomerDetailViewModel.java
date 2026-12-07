package com.yunke.aioutbound.view.main.customer.detail;
public final class CustomerDetailViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public static final java.util.Set K;
    public static final java.util.List L;
    public static final java.util.List M;
    public static final java.util.List N;
    public static final java.util.List O;
    public static final kotlin.text.Regex P;
    public static final kotlin.text.Regex Q;
    public static final java.util.LinkedHashMap R;
    public static final java.util.List S;
    public Integer A;
    public volatile java.util.List B;
    public volatile String C;
    public volatile String D;
    public volatile String E;
    public volatile boolean F;
    public volatile boolean G;
    public final java.util.concurrent.atomic.AtomicInteger H;
    public final java.util.concurrent.atomic.AtomicInteger I;
    public final java.util.concurrent.atomic.AtomicInteger J;
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public nu0 f;
    public String g;
    public volatile com.yunke.module_api.bean.PlanCustomerBean h;
    public volatile boolean i;
    public volatile java.util.List j;
    public volatile java.util.List k;
    public volatile java.util.List l;
    public volatile java.util.List m;
    public volatile java.util.List n;
    public volatile java.util.List o;
    public volatile java.util.Map p;
    public volatile java.util.Map q;
    public volatile String r;
    public volatile String s;
    public volatile boolean t;
    public volatile java.util.List u;
    public volatile String v;
    public volatile String w;
    public volatile Boolean x;
    public volatile String y;
    public Integer z;

    static CustomerDetailViewModel()
    {
        String v2 = "lastConnectTime";
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K = kotlin.collections.SetsKt.setOf(new String[] {"userName", "regionName"}));
        String v5_4 = Integer.valueOf(231);
        Integer v6_0 = Integer.valueOf(232);
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L = kotlin.collections.CollectionsKt.listOf(new Integer[] {v5_4, v6_0, Integer.valueOf(271), Integer.valueOf(272)}));
        String v1_23 = Integer.valueOf(0);
        String v2_0 = Integer.valueOf(1);
        String v3_3 = Integer.valueOf(21);
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M = kotlin.collections.CollectionsKt.listOf(new Integer[] {v1_23, v2_0, v3_3}));
        String v4_5 = Integer.valueOf(23);
        Integer.valueOf(24);
        Integer.valueOf(25);
        Integer.valueOf(27);
        Integer.valueOf(28);
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.N = kotlin.collections.CollectionsKt.listOf(new Integer[] {v4_5, Integer.valueOf(29)}));
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.O = kotlin.collections.CollectionsKt.listOf(new Integer[] {v1_23, v6_0}));
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P = new kotlin.text.Regex("\\d+\\*+\\d+|\\d{11,}");
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.Q = new kotlin.text.Regex("<img\\b[^>]*?\\bsrc\\s*=\\s*[\"\']?([^\"\'\\s>]+)[\"\']?[^>]*>", kotlin.text.RegexOption.IGNORE_CASE);
        java.util.List v0_36 = Integer.valueOf(10003);
        String v5_6 = kotlin.TuplesKt.to("AI洞察进度变更", v0_36);
        Integer v6_2 = Integer.valueOf(51);
        kotlin.Pair v7_2 = kotlin.TuplesKt.to("AI客户数据补全", v6_2);
        kotlin.Pair v9 = kotlin.TuplesKt.to("AI数据补全", v6_2);
        Integer v10_1 = Integer.valueOf(650);
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.R = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[] {v5_6, v7_2, v9, kotlin.TuplesKt.to("AI建客", v10_1), kotlin.TuplesKt.to("AI电话分析", Integer.valueOf(52))}));
        kotlin.Pair v12_1 = kotlin.TuplesKt.to("电话沟通", v1_23);
        kotlin.TuplesKt.to("微信沟通", v4_5);
        kotlin.TuplesKt.to("短信沟通", Integer.valueOf(4));
        kotlin.TuplesKt.to("添加客户", Integer.valueOf(8));
        kotlin.TuplesKt.to("修改客户", Integer.valueOf(9));
        kotlin.TuplesKt.to("添加客户备注", Integer.valueOf(7));
        kotlin.TuplesKt.to("写跟进", Integer.valueOf(63));
        kotlin.TuplesKt.to("现场录音", v3_3);
        kotlin.TuplesKt.to("划入公海", Integer.valueOf(30));
        kotlin.TuplesKt.to("变更跟进人", Integer.valueOf(11));
        kotlin.TuplesKt.to("添加协作人", Integer.valueOf(26));
        kotlin.TuplesKt.to("AI建客", v10_1);
        kotlin.TuplesKt.to("AI洞察进度变更", v0_36);
        kotlin.TuplesKt.to("AI数据补全", v6_2);
        kotlin.TuplesKt.to("加微信", Integer.valueOf(41));
        kotlin.TuplesKt.to("自动分配", Integer.valueOf(33));
        com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.S = kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {v12_1, kotlin.TuplesKt.to("客户拜访", Integer.valueOf(43))}));
        return;
    }

    public CustomerDetailViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new nu0();
        this.g = "";
        this.j = kotlin.collections.CollectionsKt.emptyList();
        this.k = kotlin.collections.CollectionsKt.emptyList();
        this.l = kotlin.collections.CollectionsKt.emptyList();
        this.m = kotlin.collections.CollectionsKt.emptyList();
        this.n = kotlin.collections.CollectionsKt.emptyList();
        this.o = kotlin.collections.CollectionsKt.emptyList();
        this.p = kotlin.collections.MapsKt.emptyMap();
        this.q = kotlin.collections.MapsKt.emptyMap();
        this.u = kotlin.collections.CollectionsKt.emptyList();
        this.v = "";
        this.B = kotlin.collections.CollectionsKt.emptyList();
        this.C = "2000-01-01 00:00:00";
        this.H = new java.util.concurrent.atomic.AtomicInteger();
        this.I = new java.util.concurrent.atomic.AtomicInteger();
        this.J = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    public static java.util.List D(java.util.List p6)
    {
        java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
        java.util.List v6_4 = ((Iterable) p6).iterator();
        while (v6_4.hasNext()) {
            com.yunke.module_api.bean.TimeLineBean v1_1 = ((com.yunke.module_api.bean.TimeLineBean) v6_4.next());
            com.yunke.module_api.bean.TimeLineBean v2_0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.c0(v1_1);
            int v3_0 = v1_1.getCreatedTime();
            if (v3_0 == 0) {
                v3_0 = "";
            }
            com.yunke.module_api.bean.TimeLineBean v2_2;
            int v4_1 = new StringBuilder();
            v4_1.append(v2_0);
            v4_1.append("|");
            v4_1.append(v3_0);
            int v3_1 = v4_1.toString();
            int v4_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v1_1.getId());
            if (v4_3 == 0) {
                int v4_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v1_1.getMsgId());
                if (v4_5 == 0) {
                    v2_2 = v1_1;
                } else {
                    v2_2 = qq0.h("msg|", v3_1, "|", v4_5);
                }
            } else {
                v2_2 = qq0.h("id|", v3_1, "|", v4_3);
            }
            int v3_3 = ((com.yunke.module_api.bean.TimeLineBean) v0_1.get(v2_2));
            if ((v3_3 == 0) || (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.a0(v1_1) > com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.a0(v3_3))) {
                v0_1.put(v2_2, v1_1);
            }
        }
        java.util.List v6_5 = v0_1.values();
        v6_5.getClass();
        return kotlin.collections.CollectionsKt.toList(((Iterable) v6_5));
    }

    public static kotlin.Pair F(com.yunke.module_api.bean.ShowFieldItem p5)
    {
        String v0_0 = p5.getShowField();
        if ((v0_0 != null) && ((v0_0.isDelete() != 1) && (v0_0.isShow() != 0))) {
            String v1_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_0.getFieldCode());
            if ((v1_1 != null) && (!kotlin.collections.SetsKt.setOf(new String[] {"groupId", "region", "adPlatform"})).contains(v1_1))) {
                String v2_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_0.getShowName());
                if (v2_5 == null) {
                    v2_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_0.getSysName());
                    if (v2_5 == null) {
                        v2_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p5.getFn());
                        if (v2_5 == null) {
                            return 0;
                        }
                    }
                }
                return kotlin.TuplesKt.to(v1_1, v2_5);
            }
        }
        return 0;
    }

    public static String G(String p1)
    {
        String v1_10 = kotlin.text.StringsKt.c0(kotlin.text.StringsKt.i0(p1, "?"));
        String v0_12 = java.util.Locale.ROOT;
        v0_12.getClass();
        String v1_21 = v1_10.toLowerCase(v0_12);
        v1_21.getClass();
        switch (v1_21.hashCode()) {
            case 96980:
                if (v1_21.equals("avi")) {
                    return "4";
                } else {
                }
            case 99640:
                if (v1_21.equals("doc")) {
                    return "1";
                } else {
                }
            case 102340:
                if (v1_21.equals("gif")) {
                    return "2";
                } else {
                }
            case 105441:
                if (v1_21.equals("jpg")) {
                    return "2";
                } else {
                }
            case 108184:
                if (v1_21.equals("mkv")) {
                    return "4";
                } else {
                }
            case 108272:
                if (v1_21.equals("mp3")) {
                    return "3";
                } else {
                }
            case 108273:
                if (v1_21.equals("mp4")) {
                    return "4";
                } else {
                }
            case 108308:
                if (v1_21.equals("mov")) {
                    return "4";
                } else {
                }
            case 109967:
                if (v1_21.equals("ogg")) {
                    return "3";
                } else {
                }
            case 110834:
                if (v1_21.equals("pdf")) {
                    return "1";
                } else {
                }
            case 111145:
                if (v1_21.equals("png")) {
                    return "2";
                } else {
                }
            case 111220:
                if (v1_21.equals("ppt")) {
                    return "1";
                } else {
                }
            case 115312:
                if (v1_21.equals("txt")) {
                    return "1";
                } else {
                }
            case 117484:
                if (v1_21.equals("wav")) {
                    return "3";
                } else {
                }
            case 118783:
                if (v1_21.equals("xls")) {
                    return "1";
                } else {
                }
            case 3088960:
                if (v1_21.equals("docx")) {
                    return "1";
                } else {
                }
            case 3145576:
                if (v1_21.equals("flac")) {
                    return "3";
                } else {
                }
            case 3268712:
                if (v1_21.equals("jpeg")) {
                    return "2";
                } else {
                }
            case 3447940:
                if (v1_21.equals("pptx")) {
                    return "1";
                } else {
                }
            case 3682393:
                if (v1_21.equals("xlsx")) {
                    return "1";
                } else {
                }
            default:
        }
        return "0";
    }

    public static tu0 H(com.yunke.module_api.bean.WechatFriendBean p6, String p7, boolean p8)
    {
        String v4 = com.yunke.module_api.bean.CustomerCreateBeanKt.cardWxId(p6);
        tu0 v0_3 = com.yunke.module_api.bean.CustomerCreateBeanKt.cardName(p6);
        if (kotlin.text.StringsKt.isBlank(v0_3)) {
            v0_3 = "微信好友";
        }
        String v7_1;
        String v1_1 = v0_3;
        if (!kotlin.text.StringsKt.isBlank(v4)) {
            v7_1 = a65.a(p7, v4);
        } else {
            v7_1 = "";
        }
        String v3;
        String v6_1 = p6.getFriendImg();
        if (v6_1 != null) {
            v3 = v6_1;
        } else {
            v3 = "";
        }
        return new tu0(v1_1, v7_1, v3, v4, p8);
    }

    public static String I()
    {
        String v2_0 = kotlin.text.StringsKt.P(kotlin.text.StringsKt.trim(com.yunke.lib_http.account.AccountManage.INSTANCE.getUrl()).toString(), "http://", "https://");
        String v1_8;
        String v1_2;
        String v6_1 = new java.net.URI(v2_0);
        String v7 = v6_1.getHost();
        if (v7 != null) {
            String v1_1;
            if (v6_1.getPort() != -1) {
                StringBuilder v8_1 = v6_1.getPort();
                StringBuilder v9_2 = new StringBuilder(":");
                v9_2.append(v8_1);
                v1_1 = v9_2.toString();
            } else {
                v1_1 = "";
            }
            String v6_2 = v6_1.getScheme();
            StringBuilder v8_3 = new StringBuilder();
            v8_3.append(v6_2);
            v8_3.append("://");
            v8_3.append(v7);
            v8_3.append(v1_1);
            v1_2 = v8_3.toString();
        } else {
            String v1_3 = new char[1];
            v1_3[0] = 47;
            String v1_5 = kotlin.text.StringsKt.i0(kotlin.text.StringsKt.trimEnd(v2_0, v1_3), "/yunkeCellPhone");
            String v6_4 = new char[1];
            v6_4[0] = 47;
            v1_2 = kotlin.text.StringsKt.trimEnd(v1_5, v6_4);
        }
        v1_8 = kotlin.Result.constructor-impl(v1_2);
        if (kotlin.Result.exceptionOrNull-impl(v1_8) != null) {
            String v1_9 = new char[1];
            v1_9[0] = 47;
            String v0_1 = kotlin.text.StringsKt.i0(kotlin.text.StringsKt.trimEnd(v2_0, v1_9), "/yunkeCellPhone");
            String v1_11 = new char[1];
            v1_11[0] = 47;
            v1_8 = kotlin.text.StringsKt.trimEnd(v0_1, v1_11);
        }
        return ((String) v1_8);
    }

    public static String K(String p2)
    {
        return kotlin.text.StringsKt.P(kotlin.text.StringsKt.P(p2, "\r\n", "<br>"), "\n", "<br>");
    }

    public static boolean L(String p2)
    {
        if (((!kotlin.text.StringsKt.Y(p2, "9")) || (p2.length() != 14)) && (!kotlin.text.StringsKt.Y(p2, "tj"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static org.json.JSONObject M(String p4)
    {
        org.json.JSONObject v4_1;
        org.json.JSONObject v0_0 = 0;
        if (p4 == null) {
            v4_1 = 0;
        } else {
            org.json.JSONObject v4_11 = kotlin.text.StringsKt.trim(p4).toString();
            if (v4_11 == null) {
            } else {
                v4_1 = kotlin.text.StringsKt.J(v4_11, "﻿");
            }
        }
        org.json.JSONObject v1_0 = "";
        if (v4_1 == null) {
            v4_1 = "";
        }
        if (v4_1.length() != 0) {
            if ((kotlin.text.StringsKt.Y(v4_1, "\"")) && (kotlin.text.StringsKt.u(v4_1, "\""))) {
                org.json.JSONObject v4_4;
                org.json.JSONObject v4_7;
                org.json.JSONObject v4_2 = new org.json.JSONTokener(v4_1).nextValue();
                if (!(v4_2 instanceof String)) {
                    v4_4 = 0;
                } else {
                    v4_4 = ((String) v4_2);
                }
                v4_7 = kotlin.Result.constructor-impl(v4_4);
                if (kotlin.Result.isFailure-impl(v4_7)) {
                    v4_7 = 0;
                }
                org.json.JSONObject v4_9;
                org.json.JSONObject v4_8 = ((String) v4_7);
                if (v4_8 == null) {
                    v4_9 = 0;
                } else {
                    v4_9 = kotlin.text.StringsKt.trim(v4_8).toString();
                }
                if (v4_9 != null) {
                    v1_0 = v4_9;
                }
                v4_1 = v1_0;
            }
            if (kotlin.text.StringsKt.Y(v4_1, "{")) {
                try {
                    org.json.JSONObject v4_12 = kotlin.Result.constructor-impl(new org.json.JSONObject(v4_1));
                } catch (org.json.JSONObject v4_13) {
                    v4_12 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_13));
                }
                if (!kotlin.Result.isFailure-impl(v4_12)) {
                    v0_0 = v4_12;
                }
                return ((org.json.JSONObject) v0_0);
            }
        }
        return 0;
    }

    public static String O(String p1, String p2)
    {
        if ((p2.length() != 0) && (kotlin.text.StringsKt.q(p1, p2))) {
            return kotlin.text.StringsKt.P(p1, p2, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(p2));
        } else {
            return p1;
        }
    }

    public static String P(String p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = kotlin.text.StringsKt.trim(p2).toString();
        }
        if (v2_1 == null) {
            v2_1 = "";
        }
        if ((v2_1.length() != 0) && (!kotlin.text.StringsKt.v(v2_1, "null"))) {
            return v2_1;
        } else {
            return 0;
        }
    }

    public static Integer Q(Object p3)
    {
        String v0_1 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        if (!kotlin.text.StringsKt.isBlank(v0_1)) {
            Integer v3_1;
            if (!(p3 instanceof java.util.Map)) {
                if (!(p3 instanceof String)) {
                    v3_1 = 0;
                } else {
                    v3_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(((String) p3));
                }
            } else {
                try {
                    Integer v3_4 = kotlin.Result.constructor-impl(new org.json.JSONObject(((java.util.Map) p3)));
                } catch (Integer v3_5) {
                    v3_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_5));
                }
                if (kotlin.Result.isFailure-impl(v3_4)) {
                    v3_4 = 0;
                }
                v3_1 = ((org.json.JSONObject) v3_4);
            }
            if (v3_1 != null) {
                return Integer.valueOf(v3_1.optInt(v0_1));
            }
        }
        return 0;
    }

    public static org.json.JSONObject S(String p2)
    {
        Object v2_3;
        org.json.JSONObject v0_0 = 0;
        if (p2 == null) {
            v2_3 = 0;
        } else {
            v2_3 = kotlin.text.StringsKt.trim(p2).toString();
        }
        if (v2_3 == null) {
            v2_3 = "";
        }
        if (kotlin.text.StringsKt.Y(v2_3, "{")) {
            try {
                Object v2_1 = kotlin.Result.constructor-impl(new org.json.JSONObject(v2_3));
            } catch (Object v2_2) {
                v2_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            }
            if (!kotlin.Result.isFailure-impl(v2_1)) {
                v0_0 = v2_1;
            }
            return ((org.json.JSONObject) v0_0);
        } else {
            return 0;
        }
    }

    public static String W(org.json.JSONObject p1, String p2)
    {
        int v1_1;
        if (!p1.isNull(p2)) {
            int v1_2 = p1.optString(p2);
            v1_2.getClass();
            v1_1 = kotlin.text.StringsKt.trim(v1_2).toString();
            if (kotlin.text.StringsKt.v(v1_1, "null")) {
                v1_1 = 0;
            }
            if (v1_1 == 0) {
                v1_1 = "";
            }
        }
        return v1_1;
    }

    public static java.util.List X(org.json.JSONObject p2, String p3)
    {
        java.util.List v2_1 = p2.optJSONArray(p3);
        if (v2_1 != null) {
            java.util.Iterator v3_3 = kotlin.ranges.RangesKt.until(0, v2_1.length());
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            java.util.Iterator v3_1 = v3_3.iterator();
            while (v3_1.hasNext()) {
                String v1_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v2_1.optString(((kotlin.collections.IntIterator) v3_1).nextInt()));
                if (v1_5 != null) {
                    v0_2.add(v1_5);
                }
            }
            return v0_2;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public static int a0(com.yunke.module_api.bean.TimeLineBean p6)
    {
        int v1_4;
        int v0_0 = p6.getSummary();
        p6.getRecordFile();
        p6.getCallUrl();
        p6.getRemark();
        p6.getRemarkRecord();
        int v0_3 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {v0_0, p6.getContent()})));
        int v2 = 0;
        if ((!(v0_3 instanceof java.util.Collection)) || (!((java.util.Collection) v0_3).isEmpty())) {
            int v0_4 = v0_3.iterator();
            v1_4 = 0;
            while (v0_4.hasNext()) {
                if (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(((String) v0_4.next())) != null) {
                    v1_4++;
                    if (v1_4 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v1_4 = 0;
        }
        int v0_6;
        int v0_5 = p6.getAi();
        if (v0_5 == 0) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.intValue();
        }
        int v0_7;
        if (v0_6 == 0) {
            v0_7 = 0;
        } else {
            v0_7 = 1;
        }
        int v6_2;
        int v1_5 = (v1_4 + v0_7);
        int v6_1 = p6.getCallDuration();
        if (v6_1 == 0) {
            v6_2 = 0;
        } else {
            v6_2 = v6_1.intValue();
        }
        if (v6_2 > 0) {
            v2 = 1;
        }
        return (v1_5 + v2);
    }

    public static final void b(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p59)
    {
        p59.getClass();
        com.yunke.module_db.bean.CustomerDbBean v2_0 = 0;
        int v0_1;
        int v0_7 = com.yunke.module_db.manage.CustomerDbManage.INSTANCE.query(p59.g);
        if (v0_7 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.module_db.bean.CustomerDbBean) kotlin.collections.CollectionsKt.firstOrNull(v0_7));
        }
        int v0_5 = kotlin.Result.constructor-impl(v0_1);
        if (!kotlin.Result.isFailure-impl(v0_5)) {
            v2_0 = v0_5;
        }
        com.yunke.module_api.bean.PlanCustomerBean v3_0;
        com.yunke.module_db.bean.CustomerDbBean v2_1 = ((com.yunke.module_db.bean.CustomerDbBean) v2_0);
        if (v2_1 != null) {
            v3_0 = new com.yunke.module_api.bean.PlanCustomerBean(v2_1.getId(), v2_1.getCustomerName(), v2_1.getCellPhone(), 0, 0, 0, v2_1.getPosition(), 0, 0, v2_1.getGroupName(), v2_1.getCompany(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1608, 524287, 0);
        } else {
            v3_0 = new com.yunke.module_api.bean.PlanCustomerBean(0, 0, p59.g, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -5, 524287, 0);
        }
        p59.h = v3_0;
        p59.i = 0;
        return;
    }

    public static String b0(com.yunke.module_api.bean.TimeLineBean p2)
    {
        String v0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.d0(p2);
        String v2_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p2.getUserName());
        if (v2_4 != null) {
            String v2_2 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.P(v0, v2_4, "")).toString();
            if (v2_2.length() != 0) {
                return v2_2;
            }
        }
        return v0;
    }

    public static final Object c(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p6, String p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        com.yunke.aioutbound.view.main.customer.detail.a v0_1;
        p6.getClass();
        if (!(p8 instanceof com.yunke.aioutbound.view.main.customer.detail.a)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.a(p6, p8);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.a) p8);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.a) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.a) p8).label = (v1_2 - -2147483648);
            }
        }
        boolean v6_9;
        String v8_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        qe v2_0 = v0_1.label;
        Boolean v3_0 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                if ((p7 != null) && (p7.length() != 0)) {
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p7);
                    v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    qe.a.getClass();
                    v8_1 = qe.t().selectAiByCustomerId(p7, v0_1);
                    if (v8_1 != v1_1) {
                        v6_9 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v8_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p6 = ((String) v0_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        } catch (boolean v6_7) {
            v6_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_7));
        }
        if (kotlin.Result.isFailure-impl(v6_9)) {
            v6_9 = 0;
        }
        boolean v6_10 = ((com.yunke.lib_http.bean.ResultBean) v6_9);
        if ((v6_10) && ((kotlin.jvm.internal.Intrinsics.areEqual(v6_10.getCode(), "10000")) || (v6_10.getSuccess()))) {
            v3_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(kotlin.jvm.internal.Intrinsics.areEqual(v6_10.getData(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1)));
        }
        return v3_0;
    }

    public static int c0(com.yunke.module_api.bean.TimeLineBean p4)
    {
        Integer v0_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p4.getTimeLineTypeName());
        if (v0_1 == null) {
            v0_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p4.getTitle());
            if (v0_1 == null) {
                v0_1 = "";
            }
        }
        java.util.Iterator v1_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.R.entrySet();
        v1_1.getClass();
        java.util.Iterator v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            java.util.Map$Entry v2_1 = v1_2.next();
            boolean v3_2 = ((java.util.Map$Entry) v2_1).getKey();
            v3_2.getClass();
            if (kotlin.text.StringsKt.q(v0_1, ((CharSequence) v3_2))) {
            }
            java.util.Map$Entry v2_2 = ((java.util.Map$Entry) v2_1);
            if (v2_2 != null) {
                Integer v0_3 = ((Integer) v2_2.getValue());
                if (v0_3 != null) {
                    return v0_3.intValue();
                }
            }
            int v4_1 = p4.getTimeLineType();
            if (v4_1 == 0) {
                return 0;
            } else {
                return v4_1.intValue();
            }
        }
        v2_1 = 0;
    }

    public static final Object d(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p5, String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.aioutbound.view.main.customer.detail.b v0_1;
        p5.getClass();
        if (!(p7 instanceof com.yunke.aioutbound.view.main.customer.detail.b)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.b(p5, p7);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.b) p7);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.b) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.b) p7).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_9;
        String v7_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_1.label;
        java.util.List v3_0 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                if ((p6) && (p6.length() != 0)) {
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                    v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p5);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    v7_1 = qe.a.v(p6, v0_1);
                    if (v7_1 != v1_1) {
                        v5_9 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v7_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p5 = ((String) v0_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (java.util.List v5_7) {
            v5_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_7));
        }
        if (kotlin.Result.isFailure-impl(v5_9)) {
            v5_9 = 0;
        }
        java.util.List v5_10 = ((com.yunke.lib_http.bean.ResultBean) v5_9);
        if ((v5_10 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v5_10.getCode(), "10000")) || (v5_10.getSuccess()))) {
            java.util.List v5_12 = ((java.util.List) v5_10.getData());
            if (v5_12 == null) {
                v5_12 = kotlin.collections.CollectionsKt.emptyList();
            }
            v3_0 = v5_12;
        }
        return v3_0;
    }

    public static String d0(com.yunke.module_api.bean.TimeLineBean p2)
    {
        int v0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.c0(p2);
        if (v0 != 63) {
            int v1_19 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p2.getTimeLineTypeName());
            if (v1_19 == 0) {
                if ((v0 == 0) || ((v0 == 1) || (v0 == 2))) {
                    return "电话沟通";
                } else {
                    if (v0 == 11) {
                        return "变更跟进人";
                    } else {
                        if (v0 != 12) {
                            if (v0 != 21) {
                                if (v0 == 33) {
                                    return "自动分配";
                                } else {
                                    if (v0 == 43) {
                                        return "客户拜访";
                                    } else {
                                        if (v0 == 51) {
                                            return "AI客户数据补全";
                                        } else {
                                            if (v0 != 107) {
                                                if (v0 != 650) {
                                                    if (v0 == 10003) {
                                                        return "AI洞察进度变更";
                                                    } else {
                                                        if (v0 == 231) {
                                                            return "微信语音";
                                                        } else {
                                                            if (v0 == 232) {
                                                                return "微信视频";
                                                            } else {
                                                                if (v0 == 271) {
                                                                    return "企微语音";
                                                                } else {
                                                                    if (v0 == 272) {
                                                                        return "企微视频";
                                                                    } else {
                                                                        if ((v0 != 1001) && (v0 != 1002)) {
                                                                            switch (v0) {
                                                                                case 4:
                                                                                case 5:
                                                                                    return "短信沟通";
                                                                                case 6:
                                                                                case 7:
                                                                                    break;
                                                                                case 6:
                                                                                case 7:
                                                                                    break;
                                                                                case 8:
                                                                                    return "添加客户";
                                                                                case 9:
                                                                                    return "修改客户";
                                                                                default:
                                                                                    switch (v0) {
                                                                                        case 23:
                                                                                        case 24:
                                                                                        case 25:
                                                                                            return "微信沟通";
                                                                                        case 26:
                                                                                            return "添加协作人";
                                                                                        case 27:
                                                                                        case 28:
                                                                                        case 29:
                                                                                            return "企微沟通";
                                                                                        case 30:
                                                                                            return "划入公海";
                                                                                        case 31:
                                                                                            break;
                                                                                        default:
                                                                                            String v2_22 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p2.getTitle());
                                                                                            if (v2_22 == null) {
                                                                                                v2_22 = "跟进记录";
                                                                                            }
                                                                                            return v2_22;
                                                                                    }
                                                                                    return "现场录音";
                                                                            }
                                                                            return "添加客户备注";
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                return "AI建客";
                                            }
                                            return "添加客户备注";
                                        }
                                    }
                                }
                            }
                            return "现场录音";
                        }
                        return "短信沟通";
                    }
                }
            } else {
                return v1_19;
            }
        } else {
            return "写跟进";
        }
    }

    public static final Object e(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p5, String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.aioutbound.view.main.customer.detail.c v0_1;
        p5.getClass();
        if (!(p7 instanceof com.yunke.aioutbound.view.main.customer.detail.c)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.c(p5, p7);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.c) p7);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.c) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.c) p7).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_9;
        String v7_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_1.label;
        java.util.List v4 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                if ((p6) && ((p6.length() != 0) && (p5.f.d))) {
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                    v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p5);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    v7_1 = qe.a.I(p6, v0_1);
                    if (v7_1 != v1_1) {
                        v5_9 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v7_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p5 = ((String) v0_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (java.util.List v5_7) {
            v5_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_7));
        }
        if (kotlin.Result.isFailure-impl(v5_9)) {
            v5_9 = 0;
        }
        java.util.List v5_10 = ((com.yunke.lib_http.bean.ResultBean) v5_9);
        if ((v5_10 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v5_10.getCode(), "10000")) || (v5_10.getSuccess()))) {
            java.util.List v5_12 = ((com.yunke.module_api.bean.RelationContactPage) v5_10.getData());
            if (v5_12 != null) {
                v4 = v5_12.getList();
            }
            if (v4 == null) {
                v4 = kotlin.collections.CollectionsKt.emptyList();
            }
        }
        return v4;
    }

    public static final Object f(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p5, String p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.aioutbound.view.main.customer.detail.d v0_1;
        p5.getClass();
        if (!(p7 instanceof com.yunke.aioutbound.view.main.customer.detail.d)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.d(p5, p7);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.d) p7);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.d) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.d) p7).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v5_10;
        boolean v7_2 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_1.label;
        java.util.ArrayList v3_0 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_2);
                if ((p6 != null) && (p6.length() != 0)) {
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                    v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p5);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    qe.a.getClass();
                    v7_2 = qe.t().getLabelByCustomerId(p6, v0_1);
                    if (v7_2 != v1_1) {
                        v5_10 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v7_2));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p5 = ((String) v0_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v7_2);
                }
            }
        } catch (java.util.Iterator v5_8) {
            v5_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_8));
        }
        if (kotlin.Result.isFailure-impl(v5_10)) {
            v5_10 = 0;
        }
        java.util.Iterator v5_11 = ((com.yunke.lib_http.bean.ResultBean) v5_10);
        if ((v5_11 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v5_11.getCode(), "10000")) || (v5_11.getSuccess()))) {
            java.util.Iterator v5_13 = ((java.util.List) v5_11.getData());
            if (v5_13 == null) {
                v5_13 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.Iterator v5_14 = ((Iterable) v5_13);
            v3_0 = new java.util.ArrayList();
            java.util.Iterator v5_15 = v5_14.iterator();
            while (v5_15.hasNext()) {
                Object v6_6 = v5_15.next();
                boolean v7_9 = ((com.yunke.module_api.bean.CustomerTagBean) v6_6).getLabelName();
                if ((v7_9) && (!kotlin.text.StringsKt.isBlank(v7_9))) {
                    v3_0.add(v6_6);
                }
            }
        }
        return v3_0;
    }

    public static String f0(String p1)
    {
        if (p1.length() != 0) {
            return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.v(p1, "#006AFF");
        } else {
            return "";
        }
    }

    public static final Object g(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p5, String p6, String p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        com.yunke.aioutbound.view.main.customer.detail.f v0_1;
        p5.getClass();
        if (!(p8 instanceof com.yunke.aioutbound.view.main.customer.detail.f)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.f(p5, p8);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.f) p8);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.f) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.f) p8).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_10;
        Object v8_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_0 = v0_1.label;
        java.util.List v3_0 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                if ((p6) && ((p6.length() != 0) && (!kotlin.text.StringsKt.isBlank(p7)))) {
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p6);
                    v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p7);
                    v0_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p5);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    v8_1 = qe.a.w(p7, p6, v0_1);
                    if (v8_1 != v1_1) {
                        v5_10 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v8_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.collections.CollectionsKt.emptyList();
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p5 = ((String) v0_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        } catch (java.util.List v5_8) {
            v5_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_8));
        }
        if (kotlin.Result.isFailure-impl(v5_10)) {
            v5_10 = 0;
        }
        java.util.List v5_11 = ((com.yunke.lib_http.bean.ResultBean) v5_10);
        if ((v5_11 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v5_11.getCode(), "10000")) || (v5_11.getSuccess()))) {
            java.util.List v5_13 = ((java.util.List) v5_11.getData());
            if (v5_13 == null) {
                v5_13 = kotlin.collections.CollectionsKt.emptyList();
            }
            v3_0 = v5_13;
        }
        return v3_0;
    }

    public static final void g0(StringBuilder p1, Integer p2, String p3)
    {
        if ((p2 != 0) && (p2.intValue() != 0)) {
            p1.append("#");
            p1.append(p2.intValue());
            p1.append(p3);
        }
        return;
    }

    public static final Object h(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        boolean v0_1;
        p7.getClass();
        if (!(p8 instanceof com.yunke.aioutbound.view.main.customer.detail.g)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.g(p7, p8);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.g) p8);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.g) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.g) p8).label = (v1_2 - -2147483648);
            }
        }
        Boolean v8_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_1.label;
        com.yunke.lib_http.bean.ResultBean v3_0 = 0;
        int v4 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                Boolean v8_2 = p7.f;
                if (((v8_2.b) || (v8_2.j)) && (p7.x == null)) {
                    String v2_3 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p7);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    v8_1 = qe.a.R(v2_3, v0_1);
                    if (v8_1 != v1_1) {
                        Boolean v8_8 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v8_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        } catch (Boolean v8_6) {
            v8_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v8_6));
        }
        if (!kotlin.Result.isFailure-impl(v8_8)) {
            v3_0 = v8_8;
        }
        kotlin.Unit v7_3;
        com.yunke.lib_http.bean.ResultBean v3_1 = ((com.yunke.lib_http.bean.ResultBean) v3_0);
        if (v3_1 == null) {
            v7_3 = kotlin.Unit.INSTANCE;
        } else {
            Boolean v8_11 = ((com.yunke.module_api.bean.UserInfoBean) v3_1.getData());
            if (v8_11 == null) {
            } else {
                Boolean v8_12 = v8_11.getUserType();
                if (v8_12 == null) {
                } else {
                    if (v8_12.intValue() != 0) {
                        v4 = 1;
                    }
                    p7.x = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4);
                    v7_3 = kotlin.Unit.INSTANCE;
                }
            }
        }
        return v7_3;
    }

    public static final Object i(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p4, kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        com.yunke.aioutbound.view.main.customer.detail.h v0_1;
        p4.getClass();
        if (!(p5 instanceof com.yunke.aioutbound.view.main.customer.detail.h)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.h(p4, p5);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.h) p5);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.h) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.h) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.Map v5_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            if (p4.p.isEmpty()) {
                v0_1.label = 1;
                v5_1 = rw0.a.a(v0_1);
                if (v5_1 == v1_1) {
                    return v1_1;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.util.Map v5_5 = ((java.util.List) v5_1);
        if (v5_5 != null) {
            p4.p = kotlin.collections.MapsKt.toMap(((Iterable) v5_5));
        }
        return kotlin.Unit.INSTANCE;
    }

    public static String i0(String p5)
    {
        if (!kotlin.text.StringsKt.q(p5, "token=")) {
            String v1_0;
            String v0_3 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            String v1_1 = v0_3.getCompany();
            if (!kotlin.text.StringsKt.isBlank(v1_1)) {
                v1_0 = ee.h("&companyCode=", v1_1);
            } else {
                v1_0 = "";
            }
            String v2_1 = "?";
            if (kotlin.text.StringsKt.q(p5, "?")) {
                v2_1 = "&";
            }
            String v3_1 = v0_3.getUserId();
            String v0_2 = v0_3.getToken();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append(p5);
            v4_1.append(v2_1);
            v4_1.append("userId=");
            v4_1.append(v3_1);
            v4_1.append("&token=");
            return ee.k(v4_1, v0_2, v1_0);
        } else {
            return p5;
        }
    }

    public static final Object j(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        java.util.ArrayList v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.aioutbound.view.main.customer.detail.i)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.i(p5, p6);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.i) p6);
            kotlin.Pair v1_10 = ((com.yunke.aioutbound.view.main.customer.detail.i) p6).label;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.i) p6).label = (v1_10 - -2147483648);
            }
        }
        java.util.Iterator v6_10;
        java.util.Iterator v6_5 = v0_1.result;
        kotlin.Pair v1_9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.module_api.service.ApiService v2_0 = v0_1.label;
        com.yunke.module_api.bean.ShowFieldsData v3_0 = 0;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v6_5);
                java.util.Iterator v6_6 = qe.a;
                v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p5);
                v0_1.I$0 = 0;
                v0_1.label = 1;
                v6_6.getClass();
                v6_5 = qe.t().getIsShowFields(v6_6.getResponseBody("{}"), v0_1);
                if (v6_5 != v1_9) {
                    v6_10 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v6_5));
                } else {
                    return v1_9;
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_5);
                }
            }
        } catch (java.util.Iterator v6_8) {
            v6_10 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_8));
        }
        if (kotlin.Result.isFailure-impl(v6_10)) {
            v6_10 = 0;
        }
        java.util.Iterator v6_12 = ((com.yunke.lib_http.bean.ResultBean) v6_10);
        if ((v6_12 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v6_12.getCode(), "10000")) || (v6_12.getSuccess()))) {
            v3_0 = ((com.yunke.module_api.bean.ShowFieldsData) v6_12.getData());
        }
        kotlin.Unit v5_1;
        if (v3_0 != null) {
            java.util.Iterator v6_14 = v3_0.getCustomerResult();
            if (v6_14 == null) {
                v6_14 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.Iterator v6_17 = ((Iterable) kotlin.collections.CollectionsKt.sortedWith(((Iterable) v6_14), new wr(10)));
            java.util.ArrayList v0_15 = new java.util.ArrayList();
            java.util.Iterator v6_18 = v6_17.iterator();
            while (v6_18.hasNext()) {
                kotlin.Pair v1_8 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.F(((com.yunke.module_api.bean.ShowFieldItem) v6_18.next()));
                if (v1_8 != null) {
                    v0_15.add(v1_8);
                }
            }
            p5.n = v0_15;
            java.util.Iterator v6_19 = v3_0.getCompanyResult();
            if (v6_19 == null) {
                v6_19 = kotlin.collections.CollectionsKt.emptyList();
            }
            java.util.Iterator v6_3 = ((Iterable) kotlin.collections.CollectionsKt.sortedWith(((Iterable) v6_19), new wr(11)));
            java.util.ArrayList v0_5 = new java.util.ArrayList();
            java.util.Iterator v6_4 = v6_3.iterator();
            while (v6_4.hasNext()) {
                kotlin.Pair v1_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.F(((com.yunke.module_api.bean.ShowFieldItem) v6_4.next()));
                if (v1_5 != null) {
                    v0_5.add(v1_5);
                }
            }
            p5.o = v0_5;
            v5_1 = kotlin.Unit.INSTANCE;
        } else {
            v5_1 = kotlin.Unit.INSTANCE;
        }
        return v5_1;
    }

    public static final Object k(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        boolean v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.aioutbound.view.main.customer.detail.j)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.j(p5, p6);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.j) p6);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.j) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.j) p6).label = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        String v3_0 = 0;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v6_1);
                if (p5.f.h) {
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p5);
                    v0_1.I$0 = 0;
                    v0_1.label = 1;
                    v6_1 = qe.a.W(v0_1);
                    if (v6_1 != v1_1) {
                        Object v6_7 = kotlin.Result.constructor-impl(((String) v6_1));
                    } else {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_0 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        } catch (Object v6_5) {
            v6_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_5));
        }
        if (!kotlin.Result.isFailure-impl(v6_7)) {
            v3_0 = v6_7;
        }
        String v3_1 = ((String) v3_0);
        if (v3_1 != null) {
            p5.y = v3_1;
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final Object l(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p7, com.yunke.module_api.bean.PlanCustomerBean p8, kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        java.util.ArrayList v0_1;
        p7.getClass();
        if (!(p9 instanceof com.yunke.aioutbound.view.main.customer.detail.k)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.detail.k(p7, p9);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.detail.k) p9);
            Throwable v1_2 = ((com.yunke.aioutbound.view.main.customer.detail.k) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.k) p9).label = (v1_2 - -2147483648);
            }
        }
        Throwable v9_13;
        Throwable v9_6;
        Throwable v1_3;
        kotlin.Unit v8_10;
        Throwable v9_7 = v0_1.result;
        Throwable v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Pair v2_6 = v0_1.label;
        try {
            if (v2_6 == null) {
                kotlin.ResultKt.throwOnFailure(v9_7);
                Throwable v9_9 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p8.getGroupName());
                if (v9_9 == null) {
                    v9_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p8.getGroupId());
                    if ((v9_6 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v9_6, "0"))) {
                        v9_6 = 0;
                    }
                    if (v9_6 != null) {
                        if (p7.q.isEmpty()) {
                            try {
                                v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p8);
                                v0_1.L$1 = v9_6;
                                v0_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p7);
                                v0_1.L$3 = p7;
                                v0_1.I$0 = 0;
                                v0_1.label = 1;
                                kotlin.Unit v8_8 = qe.a.d0(v0_1);
                            } catch (kotlin.Unit v8_9) {
                                v1_3 = v9_6;
                                Throwable v9_11 = v8_9;
                                v8_10 = p7;
                                v9_13 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_11));
                                if (kotlin.Result.isFailure-impl(v9_13)) {
                                    v9_13 = 0;
                                }
                                Throwable v9_2;
                                Throwable v9_15 = ((com.yunke.lib_http.bean.ResultBean) v9_13);
                                if (v9_15 == null) {
                                    v9_2 = 0;
                                } else {
                                    v9_2 = ((java.util.List) v9_15.getData());
                                }
                                if (v9_2 == null) {
                                    v9_2 = kotlin.collections.CollectionsKt.emptyList();
                                }
                                Throwable v9_3 = ((Iterable) v9_2);
                                java.util.ArrayList v0_3 = new java.util.ArrayList();
                                Throwable v9_4 = v9_3.iterator();
                                while (v9_4.hasNext()) {
                                    kotlin.Pair v2_5;
                                    kotlin.Pair v2_2 = ((com.yunke.module_api.bean.CustomerGroupBean) v9_4.next());
                                    int v3_0 = v2_2.getId();
                                    if (v3_0 == 0) {
                                        v2_5 = 0;
                                    } else {
                                        int v3_1 = String.valueOf(v3_0.longValue());
                                        if (v3_1 == 0) {
                                        } else {
                                            if (kotlin.text.StringsKt.isBlank(v3_1)) {
                                                v3_1 = 0;
                                            }
                                            if (v3_1 != 0) {
                                                kotlin.Pair v2_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v2_2.getName());
                                                if (v2_4 != null) {
                                                    v2_5 = kotlin.TuplesKt.to(v3_1, v2_4);
                                                }
                                            }
                                        }
                                    }
                                    if (v2_5 != null) {
                                        v0_3.add(v2_5);
                                    }
                                }
                                v8_10.q = kotlin.collections.MapsKt.toMap(v0_3);
                                v9_6 = v1_3;
                            }
                            if (v8_8 != v1_1) {
                                v1_3 = v9_6;
                                v9_7 = v8_8;
                                v8_10 = p7;
                                v9_13 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v9_7));
                            } else {
                                return v1_1;
                            }
                        }
                    } else {
                        p7.r = 0;
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    p7.r = v9_9;
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v2_6 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v8_10 = ((com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel) v0_1.L$3);
                    v1_3 = ((String) v0_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v9_7);
                }
            }
        } catch (Throwable v9_11) {
        }
        p7.r = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(((String) p7.q.get(v9_6)));
        return kotlin.Unit.INSTANCE;
    }

    public static void m(String p2, String p3, java.util.List p4)
    {
        String v2_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p2);
        if (v2_1 != null) {
            String v3_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p3);
            if (v3_1 != null) {
                p4.add(new uu0(v2_1, v3_1, 0));
                return;
            }
        }
        return;
    }

    public static String o(String p4, String p5)
    {
        String v4_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p4);
        String v5_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p5);
        java.util.Iterator v0_0 = ((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v4_1, v5_1}))).iterator();
        while (v0_0.hasNext()) {
            String v1_1 = v0_0.next();
            boolean v2_4 = kotlin.text.StringsKt.J(kotlin.text.StringsKt.trim(((String) v1_1)).toString(), "﻿");
            if ((kotlin.text.StringsKt.Y(v2_4, "{")) || (kotlin.text.StringsKt.Y(v2_4, "["))) {
            }
            String v1_2 = ((String) v1_1);
            if (v1_2 != null) {
                return v1_2;
            } else {
                if (v4_1 != null) {
                    return v4_1;
                } else {
                    return v5_1;
                }
            }
        }
        v1_1 = 0;
    }

    public static pu0 r(String p3, String p4)
    {
        String v0_2 = kotlin.text.StringsKt.f0(kotlin.text.StringsKt.i0(p3, "?"), "/");
        try {
            pu0 v1_0 = kotlin.Result.constructor-impl(android.net.Uri.decode(v0_2));
        } catch (pu0 v1_1) {
            v1_0 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_1));
        }
        if (!kotlin.Result.isFailure-impl(v1_0)) {
            v0_2 = v1_0;
        }
        v0_2.getClass();
        return new pu0(((String) v0_2), p3, p4);
    }

    public static String s(String p2)
    {
        return ee.i("<font color=\'#0A66FF\'>", p2, "</font>");
    }

    public static String u(int p2)
    {
        String v0_0 = (p2 / 60);
        String v2_4 = kotlin.text.StringsKt.G(2, String.valueOf((p2 % 60)));
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append(v0_0);
        v1_2.append(":");
        v1_2.append(v2_4);
        return v1_2.toString();
    }

    public static String v(String p3, String p4)
    {
        return s12.k("<font color=\'", p4, "\'>", p3, "</font>");
    }

    public static java.util.List w(int p7, String p8)
    {
        if ((p8 != null) && (!kotlin.text.StringsKt.isBlank(p8))) {
            try {
                java.util.List v7_2;
                boolean v0_3 = new org.json.JSONArray(p8);
                java.util.List v8_2 = kotlin.collections.CollectionsKt.createListBuilder();
                int v1 = v0_3.length();
                int v3 = 0;
            } catch (java.util.List v7_3) {
                v7_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_3));
                java.util.List v8_1 = kotlin.collections.CollectionsKt.emptyList();
                if (kotlin.Result.isFailure-impl(v7_2)) {
                    v7_2 = v8_1;
                }
                return ((java.util.List) v7_2);
            }
            while (v3 < v1) {
                String v4_0 = v0_3.optJSONObject(v3);
                if (v4_0 != null) {
                    String v5_2;
                    String v5_1 = v4_0.opt("type");
                    if (v5_1 == null) {
                        v5_2 = "0";
                    } else {
                        v5_2 = v5_1.toString();
                        if (v5_2 == null) {
                        }
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v5_2, String.valueOf(p7))) {
                        String v5_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v4_0.optString("fn"));
                        if (v5_6 != null) {
                            String v4_2 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.x(v4_0));
                            if (v4_2 != null) {
                                v8_2.add(new uu0(v5_6, v4_2, 0));
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
                v3++;
            }
            v7_2 = kotlin.Result.constructor-impl(kotlin.collections.CollectionsKt.build(v8_2));
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public static String x(org.json.JSONObject p11)
    {
        Object v0_1 = p11.optJSONArray("multiContacts");
        int v1_0 = 0;
        boolean v2_0 = 0;
        if ((v0_1 != null) && (v0_1.length() > 0)) {
            java.util.ArrayList v3_1 = kotlin.ranges.RangesKt.until(0, v0_1.length());
            String v4_1 = new java.util.ArrayList();
            java.util.ArrayList v3_2 = v3_1.iterator();
            while (v3_2.hasNext()) {
                String v6_3;
                java.util.ArrayList v5_4 = v0_1.optJSONObject(((kotlin.collections.IntIterator) v3_2).nextInt());
                if (v5_4 != null) {
                    v6_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v5_4.optString("optionText"));
                    if (v6_3 != null) {
                        java.util.ArrayList v5_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v5_4.optString("optionName"));
                        if (v5_6 != null) {
                            v6_3 = ec4.c(v5_6, "：", v6_3);
                        }
                    } else {
                        v6_3 = 0;
                    }
                }
                if (v6_3 != null) {
                    v4_1.add(v6_3);
                }
            }
            if (!v4_1.isEmpty()) {
                return kotlin.collections.CollectionsKt.o(v4_1, "\n", 0, 0, 0, 62);
            }
        }
        String v11_2 = p11.opt("v");
        if (v11_2 != null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_2, org.json.JSONObject.NULL)) {
                v2_0 = v11_2;
            }
            if (v2_0) {
                if (!(v2_0 instanceof org.json.JSONArray)) {
                    return kotlin.text.StringsKt.trim(kotlin.text.StringsKt.i0(kotlin.text.StringsKt.K(kotlin.text.StringsKt.J(v2_0.toString(), "["), "]"), "###")).toString();
                } else {
                    boolean v2_1 = ((org.json.JSONArray) v2_0);
                    String v11_11 = kotlin.ranges.RangesKt.until(0, v2_1.length());
                    java.util.ArrayList v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v11_11));
                    String v11_12 = v11_11.iterator();
                    while (v11_12.hasNext()) {
                        String v4_7 = v2_1.optString(((kotlin.collections.IntIterator) v11_12).nextInt());
                        v4_7.getClass();
                        v3_4.add(kotlin.text.StringsKt.i0(v4_7, "###"));
                    }
                    java.util.ArrayList v5_9 = new java.util.ArrayList();
                    String v11_13 = v3_4.size();
                    while (v1_0 < v11_13) {
                        Object v0_7 = v3_4.get(v1_0);
                        v1_0++;
                        if (!kotlin.text.StringsKt.isBlank(((String) v0_7))) {
                            v5_9.add(v0_7);
                        }
                    }
                    return kotlin.collections.CollectionsKt.o(v5_9, ",", 0, 0, 0, 62);
                }
            }
        }
        return "";
    }

    public static final String z(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel p2, org.json.JSONObject p3)
    {
        String v0_0;
        String v2_0 = 0;
        if (p3 == null) {
            v0_0 = 0;
        } else {
            v0_0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(p3, "内容");
        }
        if (v0_0 == null) {
            v0_0 = "";
        }
        if ((p3 != null) && (v0_0.length() != 0)) {
            v2_0 = ec4.c(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.s(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(p3, "字段")), "：", v0_0);
        }
        return v2_0;
    }

    public final String A()
    {
        int v0_0 = this.h;
        if (v0_0 != 0) {
            boolean v2_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_0.getGroupName());
            if (!v2_4) {
                boolean v2_0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(this.r);
                if (!v2_0) {
                    int v0_2 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_0.getGroupId());
                    if (v0_2 != 0) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "0")) {
                            v0_2 = 0;
                        }
                        if (v0_2 != 0) {
                            String v3_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(((String) this.q.get(v0_2)));
                            if (v3_4 != null) {
                                return v3_4;
                            } else {
                                return v0_2;
                            }
                        }
                    }
                } else {
                    return v2_0;
                }
            } else {
                return v2_4;
            }
        }
        return 0;
    }

    public final String B(String p5, boolean p6)
    {
        com.yunke.module_api.bean.PlanCustomerBean v0 = this.h;
        if (v0 != null) {
            String v4_1;
            switch (p5.hashCode()) {
                case -1990689889:
                    if (p5.equals("regionName")) {
                        v4_1 = v0.getRegionName();
                    } else {
                        v4_1 = 0;
                    }
                    break;
                case -1870959763:
                    if (p5.equals("registCapi")) {
                        v4_1 = v0.getRegistCapi();
                    }
                    break;
                case -1727440447:
                    if (p5.equals("employeesNum")) {
                        v4_1 = v0.getEmployeesNum();
                    }
                    break;
                case -1249512767:
                    if (p5.equals("gender")) {
                        v4_1 = v0.getGender();
                    }
                    break;
                case -1237460524:
                    if (p5.equals("groups")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0.getGroups(), "1")) {
                            v4_1 = v0.getGroups();
                        } else {
                            v4_1 = "客户";
                        }
                    }
                    break;
                case -1194513177:
                    if (p5.equals("mainProduce")) {
                        v4_1 = v0.getMainProduce();
                    }
                    break;
                case -750376607:
                    if (p5.equals("adPlatformName")) {
                        v4_1 = v0.getAdPlatformName();
                    }
                    break;
                case -682073407:
                    if (p5.equals("wechatID")) {
                        v4_1 = v0.getWechatID();
                    }
                    break;
                case -501137927:
                    if (p5.equals("operName")) {
                        v4_1 = v0.getOperName();
                    }
                    break;
                case -489909803:
                    if (p5.equals("createdTime")) {
                        if (p6 == null) {
                            v4_1 = v0.getCreatedTime();
                        } else {
                            v4_1 = v0.getCreateTimeStr();
                        }
                    }
                    break;
                case -266666762:
                    if (p5.equals("userName")) {
                        v4_1 = v0.getUserName();
                    }
                    break;
                case 3616:
                    if (p5.equals("qq")) {
                        v4_1 = v0.getQq();
                    }
                    break;
                case 96619420:
                    if (p5.equals("email")) {
                        v4_1 = v0.getEmail();
                    }
                    break;
                case 109264468:
                    if (p5.equals("scope")) {
                        v4_1 = v0.getScope();
                    }
                    break;
                case 127156702:
                    if (p5.equals("industry")) {
                        v4_1 = v0.getIndustry();
                    }
                    break;
                case 293428218:
                    if (p5.equals("groupId")) {
                        v4_1 = this.A();
                    }
                    break;
                case 747804969:
                    if (p5.equals("position")) {
                        v4_1 = v0.getPosition();
                    }
                    break;
                case 783201284:
                    if (p5.equals("telephone")) {
                        v4_1 = v0.getTelephone();
                    }
                    break;
                case 880497713:
                    if (p5.equals("econKind")) {
                        v4_1 = v0.getEconKind();
                    }
                    break;
                case 900157321:
                    if (p5.equals("customerName")) {
                        v4_1 = v0.getCustomerName();
                    }
                    break;
                case 949334479:
                    if (p5.equals("comInfo")) {
                        v4_1 = v0.getComInfo();
                    }
                    break;
                case 949673051:
                    if (p5.equals("comType")) {
                        v4_1 = v0.getComType();
                    }
                    break;
                case 950484093:
                    if (p5.equals("company")) {
                        v4_1 = v0.getCompany();
                    }
                    break;
                case 1069376125:
                    if (p5.equals("birthday")) {
                        v4_1 = v0.getBirthday();
                    }
                    break;
                case 1539450711:
                    if (p5.equals("comAdress")) {
                        v4_1 = v0.getComAdress();
                    }
                    break;
                case 1616007468:
                    if (p5.equals("cellPhone")) {
                        v4_1 = v0.getCellPhone();
                    }
                    break;
                case 1909754738:
                    if (p5.equals("customerSerial")) {
                        String v4_8 = v0.getCustomerSerial();
                        if (v4_8 == null) {
                        } else {
                            v4_1 = String.valueOf(v4_8.intValue());
                        }
                    }
                    break;
                default:
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(p5, "cellPhone")) {
                String v4_30 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v4_1);
                if ((v4_30 != null) && (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L(v4_30))) {
                    v4_1 = tm2.L(v4_30);
                } else {
                    return 0;
                }
            }
            return v4_1;
        }
        return 0;
    }

    public final String C()
    {
        int v0_3;
        int v0_0 = this.h;
        if (v0_0 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_0.getCustomerName();
        }
        int v0_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_3);
        boolean v1_1 = this.T();
        if ((v0_5 == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_5, v1_1))) {
            String v2_2;
            String v2_1 = this.T();
            if ((!kotlin.text.StringsKt.isBlank(v2_1)) && (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L(v2_1))) {
                v2_2 = tm2.L(v2_1);
            } else {
                v2_2 = "";
            }
            if (v2_2.length() == 0) {
                v2_2 = "未命名客户";
            }
            return v2_2;
        } else {
            return v0_5;
        }
    }

    public final Object E(String p19, String p20, Boolean p21, kotlin.coroutines.jvm.internal.ContinuationImpl p22)
    {
        Object v4_1;
        String v2_0 = p19;
        Boolean v3_1 = p21;
        if (!(p22 instanceof com.yunke.aioutbound.view.main.customer.detail.e)) {
            v4_1 = new com.yunke.aioutbound.view.main.customer.detail.e(this, p22);
        } else {
            v4_1 = ((com.yunke.aioutbound.view.main.customer.detail.e) p22);
            int v5_8 = ((com.yunke.aioutbound.view.main.customer.detail.e) p22).label;
            if ((v5_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.detail.e) p22).label = (v5_8 - -2147483648);
            }
        }
        int v5_0;
        String v2_1;
        String v10_1;
        String v2_2;
        int v5_7;
        java.util.List v9_0;
        String v6_2;
        int v5_3;
        int v15_0;
        com.yunke.aioutbound.view.main.customer.detail.e v11 = v4_1;
        Throwable v0_7 = v11.result;
        Object v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_5 = v11.label;
        String v6_0 = "";
        v15_0 = 0;
        try {
            if (v5_5 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_7);
                if ((p19 != null) && ((p19.length() != 0) && (!this.f.c))) {
                    if (p20 != null) {
                        v5_0 = p20;
                    } else {
                        v5_0 = this.D;
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p21, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0))) {
                        v15_0 = 0;
                        v6_2 = p19;
                        v2_1 = p20;
                        String v8_6 = v5_0;
                        String v7_3 = this.C;
                        java.util.List v9_3 = this.B;
                        v11.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_2);
                        v11.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_1);
                        v11.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_1);
                        v11.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_6);
                        v11.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(this);
                        v11.L$5 = v15_0;
                        v11.I$0 = 0;
                        v11.label = 3;
                        v0_7 = qe.a.B(v6_2, v7_3, v8_6, v9_3, "", v11);
                        if (v0_7 != v4_2) {
                            Throwable v0_29 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_7));
                            String v8_8 = v0_29;
                            if (kotlin.Result.isFailure-impl(v8_8)) {
                                v8_8 = v15_0;
                            }
                            String v8_9 = ((com.yunke.lib_http.bean.ResultBean) v8_8);
                            if ((v8_9 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(v8_9.getCode(), "10000")) || (v8_9.getSuccess()))) {
                                com.yunke.module_api.bean.TimelinePage v1_11 = ((com.yunke.module_api.bean.TimelinePage) v8_9.getData());
                                if (v1_11 == null) {
                                    v1_11 = new com.yunke.module_api.bean.TimelinePage(v15_0, v15_0, 3, v15_0);
                                }
                                return new dv0(v1_11, 0);
                            }
                        } else {
                            return v4_2;
                        }
                    } else {
                        if (!this.f.k) {
                            v10_1 = "";
                            v6_2 = p19;
                            v2_1 = p20;
                            if (v10_1.length() <= 0) {
                                v15_0 = 0;
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_1, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1))) {
                                }
                            } else {
                                try {
                                    String v16 = this.C;
                                    java.util.List v9_2 = this.B;
                                    v11.L$0 = v6_2;
                                    try {
                                        v11.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_1);
                                        v11.L$2 = v3_1;
                                        v11.L$3 = v5_0;
                                        v11.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_1);
                                        v11.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(this);
                                        v11.I$0 = 0;
                                        v11.label = 2;
                                        String v8_0 = v5_0;
                                        v15_0 = 0;
                                        int v5_2 = qe.a;
                                        try {
                                            v0_7 = v5_2.B(v6_2, v16, v8_0, v9_2, v10_1, v11);
                                        } catch (Throwable v0_6) {
                                            v5_3 = v2_1;
                                            v2_2 = v8_0;
                                            Throwable v0_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
                                            String v8_4 = v0_9;
                                            if (kotlin.Result.isFailure-impl(v8_4)) {
                                                v8_4 = v15_0;
                                            }
                                            String v8_5 = ((com.yunke.lib_http.bean.ResultBean) v8_4);
                                            if ((v8_5 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_5.getCode(), "10000")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_5.getCode(), "200")) && (!v8_5.getSuccess())))) {
                                                v5_0 = v2_2;
                                                v2_1 = v5_3;
                                            } else {
                                                com.yunke.module_api.bean.TimelinePage v1_3 = ((com.yunke.module_api.bean.TimelinePage) v8_5.getData());
                                                if (v1_3 == null) {
                                                    v1_3 = new com.yunke.module_api.bean.TimelinePage(v15_0, v15_0, 3, v15_0);
                                                }
                                                return new dv0(v1_3, 1);
                                            }
                                        }
                                        if (v0_7 != v4_2) {
                                            v5_3 = v2_1;
                                            v2_2 = v8_0;
                                            try {
                                                v0_9 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_7));
                                            } catch (Throwable v0_6) {
                                            }
                                        }
                                    } catch (Throwable v0_6) {
                                        v8_0 = v5_2;
                                        v15_0 = 0;
                                    }
                                } catch (Throwable v0_6) {
                                    v15_0 = 0;
                                    v8_0 = v5_0;
                                }
                            }
                        } else {
                            try {
                                v11.L$0 = p19;
                                v11.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p20);
                                v11.L$2 = p21;
                                v11.L$3 = v5_0;
                                v11.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(this);
                                v11.I$0 = 0;
                                v11.label = 1;
                                v0_7 = qe.a.C(v11);
                            } catch (Throwable v0_2) {
                                v9_0 = v5_0;
                                v5_7 = p20;
                                Throwable v0_1 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
                                if (!kotlin.Result.isFailure-impl(v0_1)) {
                                    v6_0 = v0_1;
                                }
                                v10_1 = ((String) v6_0);
                                v6_2 = v2_0;
                                v2_1 = v5_7;
                                v5_0 = v9_0;
                            }
                            if (v0_7 != v4_2) {
                                v9_0 = v5_0;
                                v5_7 = p20;
                                try {
                                    v0_1 = kotlin.Result.constructor-impl(((String) v0_7));
                                } catch (Throwable v0_2) {
                                }
                            }
                        }
                    }
                } else {
                    return new dv0(new com.yunke.module_api.bean.TimelinePage(0, 0, 3, 0), 0);
                }
            } else {
                if (v5_5 == 1) {
                    String v2_10 = ((String) v11.L$3);
                    v3_1 = ((Boolean) v11.L$2);
                    v5_7 = ((String) v11.L$1);
                    java.util.List v9_7 = ((String) v11.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v9_0 = v2_10;
                        v2_0 = v9_7;
                    } catch (Throwable v0_2) {
                        String v17_2 = v9_0;
                        v9_0 = v2_0;
                        v2_0 = v17_2;
                    }
                } else {
                    if (v5_5 == 2) {
                        String v2 = ((String) v11.L$4);
                        v2_2 = ((String) v11.L$3);
                        v3_1 = ((Boolean) v11.L$2);
                        v5_3 = ((String) v11.L$1);
                        v6_2 = ((String) v11.L$0);
                        try {
                            kotlin.ResultKt.throwOnFailure(v0_7);
                            v15_0 = 0;
                        } catch (Throwable v0_6) {
                            v15_0 = 0;
                        }
                    } else {
                        if (v5_5 != 3) {
                            br2.j("call to \'resume\' before \'invoke\' with coroutine");
                            return 0;
                        } else {
                            com.yunke.module_api.bean.TimelinePage v1 = ((String) v11.L$3);
                            v1 = ((String) v11.L$1);
                            try {
                                kotlin.ResultKt.throwOnFailure(v0_7);
                                v15_0 = 0;
                            } catch (Throwable v0_27) {
                                v15_0 = 0;
                                v0_29 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_27));
                            }
                        }
                    }
                }
            }
        } catch (Throwable v0_27) {
        }
        return v15_0;
    }

    public final boolean J()
    {
        int v1_1 = this.T();
        if ((kotlin.text.StringsKt.isBlank(v1_1)) || (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L(v1_1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void N(String p7, boolean p8)
    {
        p7.getClass();
        kotlinx.coroutines.CoroutineScope v0_2 = new StringBuilder();
        kotlinx.coroutines.CoroutineDispatcher v1_2 = p7.length();
        int v2_1 = 0;
        while (v2_1 < v1_2) {
            lv0 v3_2 = p7.charAt(v2_1);
            if (Character.isDigit(v3_2)) {
                v0_2.append(v3_2);
            }
            v2_1++;
        }
        kotlinx.coroutines.CoroutineScope v0_1 = v0_2.toString();
        if (v0_1.length() == 0) {
            v0_1 = kotlin.text.StringsKt.trim(p7).toString();
        }
        this.g = v0_1;
        if (v0_1.length() != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new lv0(p8, this, this.I.incrementAndGet(), 0), 2, 0);
            return;
        } else {
            this.getToastLd().postValue("号码为空");
            return;
        }
    }

    public final boolean R(com.yunke.module_api.bean.TimeLineBean p2)
    {
        if ((!this.f.j) || ((kotlin.jvm.internal.Intrinsics.areEqual(this.x, Boolean.TRUE)) || (kotlin.jvm.internal.Intrinsics.areEqual(p2.getUserId(), com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId())))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final String T()
    {
        int v0_0 = this.h;
        if (v0_0 != 0) {
            int v0_1 = v0_0.getCellPhone();
            if (v0_1 != 0) {
                if (kotlin.text.StringsKt.isBlank(v0_1)) {
                    v0_1 = 0;
                }
                if (v0_1 != 0) {
                    return v0_1;
                }
            }
        }
        return this.g;
    }

    public final void U(boolean p13)
    {
        kotlinx.coroutines.CoroutineScope v0_6;
        kotlinx.coroutines.CoroutineScope v0_0 = this.h;
        if (v0_0 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_0.getId();
        }
        int v4 = v0_6;
        if ((v4 != 0) && ((v4.length() != 0) && (!this.f.c))) {
            int v5 = this.J.incrementAndGet();
            this.H.incrementAndGet();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new qv0(p13, this, v4, v5, 0), 2, 0);
        }
        return;
    }

    public final void V()
    {
        if (this.J()) {
            int v1_0;
            String v0_2 = this.T();
            int v1_1 = this.h;
            if (v1_1 == 0) {
                v1_0 = 0;
            } else {
                v1_0 = v1_1.getCustomerName();
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new kv0(this, v0_2, v1_0, 0), 3, 0);
            return;
        } else {
            this.getToastLd().postValue("该客户没有保存号码！");
            return;
        }
    }

    public final String Y(com.yunke.module_api.bean.TimeLineBean p17, int p18)
    {
        java.util.Iterator v2_30 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getUserName());
        String v3_5 = "";
        if (v2_30 == null) {
            v2_30 = "";
        }
        String v4_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getRemark());
        if (v4_3 == null) {
            v4_3 = "";
        }
        String v4_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.O(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v4_3), v2_30);
        java.util.Collection v5_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.O(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.d0(p17), v2_30);
        StringBuilder v6_4 = p17.getCallDuration();
        String v7_0 = 0;
        if ((p18 != 0) && (p18 != 1)) {
            if (p18 != 21) {
                if (p18 != 31) {
                    if ((p18 != 4) && ((p18 != 5) && (p18 != 12))) {
                        if (p18 != 8) {
                            int v11_2 = 0;
                            if (p18 != 9) {
                                if (p18 != 11) {
                                    if (p18 != 22) {
                                        if ((p18 != 23) && ((p18 != 24) && ((p18 != 25) && ((p18 != 27) && ((p18 != 28) && (p18 != 29)))))) {
                                            if (p18 != 26) {
                                                if (p18 != 30) {
                                                    if (p18 != 40) {
                                                        if ((p18 != 41) && (p18 != 42)) {
                                                            if (p18 != 53) {
                                                                if (p18 != 43) {
                                                                    if (p18 != 63) {
                                                                        if (!com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.L.contains(Integer.valueOf(p18))) {
                                                                            if (p18 != 10003) {
                                                                                if (p18 != 51) {
                                                                                    if ((p18 != 52) && (p18 != 64)) {
                                                                                        if ((p18 != 65) && ((p18 != 650) && ((p18 != 1001) && (p18 != 1002)))) {
                                                                                            if (v4_5.length() != 0) {
                                                                                                return v4_5;
                                                                                            } else {
                                                                                                String v0_28 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getContent());
                                                                                                if (v0_28 != null) {
                                                                                                    v3_5 = v0_28;
                                                                                                }
                                                                                                return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v3_5);
                                                                                            }
                                                                                        } else {
                                                                                            org.json.JSONObject v1_13 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.o(p17.getContent(), p17.getRemark());
                                                                                            if (v1_13 != null) {
                                                                                                v7_0 = v1_13;
                                                                                            } else {
                                                                                                org.json.JSONObject v1_15 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getUserName());
                                                                                                if (v1_15 != null) {
                                                                                                    v7_0 = "操作人：".concat(v1_15);
                                                                                                }
                                                                                            }
                                                                                            return this.p(v7_0, 1);
                                                                                        }
                                                                                    } else {
                                                                                        return this.p(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.o(p17.getContent(), p17.getRemark()), 0);
                                                                                    }
                                                                                } else {
                                                                                    org.json.JSONObject v1_20;
                                                                                    org.json.JSONObject v1_19 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.o(p17.getContent(), p17.getRemark());
                                                                                    if (v1_19 == null) {
                                                                                        v1_20 = 0;
                                                                                    } else {
                                                                                        v1_20 = kotlin.text.StringsKt.trim(v1_19).toString();
                                                                                    }
                                                                                    if (v1_20 != null) {
                                                                                        v3_5 = v1_20;
                                                                                    }
                                                                                    if (v3_5.length() != 0) {
                                                                                        org.json.JSONObject v1_23 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(v3_5);
                                                                                        if (v1_23 != null) {
                                                                                            String v0_37 = kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) this.y(v1_23.opt("客户字段"))));
                                                                                            java.util.Iterator v2_15 = kotlin.collections.CollectionsKt.listOf(new String[] {"预计下次跟进日期", "客户备注"})).iterator();
                                                                                            while (v2_15.hasNext()) {
                                                                                                String v3_9 = ((String) v2_15.next());
                                                                                                String v4_6 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v1_23, v3_9);
                                                                                                if (v4_6.length() <= 0) {
                                                                                                    v4_6 = 0;
                                                                                                }
                                                                                                if (v4_6 != null) {
                                                                                                    java.util.Collection v5_5 = ((java.util.Collection) v0_37);
                                                                                                    String v3_10 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.s(v3_9);
                                                                                                    StringBuilder v6_3 = new StringBuilder();
                                                                                                    v6_3.append(v3_10);
                                                                                                    v6_3.append("：");
                                                                                                    v6_3.append(v4_6);
                                                                                                    v5_5.add(v6_3.toString());
                                                                                                }
                                                                                            }
                                                                                            return kotlin.collections.CollectionsKt.o(((Iterable) v0_37), "<br>", 0, 0, 0, 62);
                                                                                        } else {
                                                                                            return v3_5;
                                                                                        }
                                                                                    } else {
                                                                                        return "暂无客户信息";
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                String v0_42 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.o(p17.getRemark(), p17.getContent()));
                                                                                if (v0_42 != null) {
                                                                                    org.json.JSONObject v1_29 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"操作人：".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.s("AI"))}));
                                                                                    java.util.Iterator v2_17 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_42, "oldProgress");
                                                                                    String v3_14 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_42, "progress");
                                                                                    if ((v2_17.length() <= 0) || (v3_14.length() <= 0)) {
                                                                                        if (v3_14.length() <= 0) {
                                                                                            if (v2_17.length() > 0) {
                                                                                                ((java.util.Collection) v1_29).add("沟通进度：".concat(v2_17));
                                                                                            }
                                                                                        } else {
                                                                                            ((java.util.Collection) v1_29).add("沟通进度：".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.s(v3_14)));
                                                                                        }
                                                                                    } else {
                                                                                        String v4_11 = ((java.util.Collection) v1_29);
                                                                                        String v3_20 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.s(v3_14);
                                                                                        StringBuilder v6_6 = new StringBuilder("沟通进度：");
                                                                                        v6_6.append(v2_17);
                                                                                        v6_6.append(" 修改为 ");
                                                                                        v6_6.append(v3_20);
                                                                                        v4_11.add(v6_6.toString());
                                                                                    }
                                                                                    String v0_43 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_42, "according");
                                                                                    if (v0_43.length() > 0) {
                                                                                        v7_0 = v0_43;
                                                                                    }
                                                                                    if (v7_0 != null) {
                                                                                        ((java.util.Collection) v1_29).add("判断依据：".concat(v7_0));
                                                                                    }
                                                                                    return kotlin.collections.CollectionsKt.o(((Iterable) v1_29), "<br>", 0, 0, 0, 62);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            String v0_51 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {a65.a(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30), v5_6), v4_5})));
                                                                            org.json.JSONObject v1_31 = new java.util.ArrayList();
                                                                            String v0_52 = v0_51.iterator();
                                                                            while (v0_52.hasNext()) {
                                                                                java.util.Iterator v2_29 = v0_52.next();
                                                                                if (((String) v2_29).length() > 0) {
                                                                                    v1_31.add(v2_29);
                                                                                }
                                                                            }
                                                                            return kotlin.collections.CollectionsKt.o(v1_31, "<br>", 0, 0, 0, 62);
                                                                        }
                                                                    } else {
                                                                        String v0_56 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.o(p17.getRemark(), p17.getContent()));
                                                                        if (v0_56 != null) {
                                                                            String v0_60 = kotlin.text.StringsKt.trim(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.Q.replace(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_56, "text"), "")).toString();
                                                                            if ((!kotlin.text.StringsKt.p(v0_60, 60)) || (!kotlin.text.StringsKt.p(v0_60, 62))) {
                                                                                v0_60 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v0_60);
                                                                            }
                                                                            if (v2_30.length() <= 0) {
                                                                                v2_30 = 0;
                                                                            }
                                                                            org.json.JSONObject v1_40;
                                                                            if (v2_30 == null) {
                                                                                v1_40 = 0;
                                                                            } else {
                                                                                v1_40 = "操作人：".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30));
                                                                            }
                                                                            if (v0_60.length() > 0) {
                                                                                v7_0 = v0_60;
                                                                            }
                                                                            return kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v1_40, v7_0}))), "<br>", 0, 0, 0, 62);
                                                                        } else {
                                                                            if (v4_5.length() != 0) {
                                                                                return v4_5;
                                                                            } else {
                                                                                String v0_66 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getContent());
                                                                                if (v0_66 != null) {
                                                                                    v3_5 = v0_66;
                                                                                }
                                                                                return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v3_5);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    String v0_69 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(p17.getRemark());
                                                                    if (v0_69 != null) {
                                                                        int v10_3 = new java.util.ArrayList();
                                                                        if (v2_30.length() > 0) {
                                                                            v10_3.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("操作人：").concat(v2_30));
                                                                        }
                                                                        org.json.JSONObject v1_48 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.CHINA);
                                                                        java.util.Iterator v2_35 = v0_69.optLong("checkInTime");
                                                                        if (v2_35 > 0) {
                                                                            StringBuilder v6_17 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("签到时间：");
                                                                            java.util.Iterator v2_36 = v1_48.format(new java.util.Date(v2_35));
                                                                            String v3_30 = new StringBuilder();
                                                                            v3_30.append(v6_17);
                                                                            v3_30.append(v2_36);
                                                                            v10_3.add(v3_30.toString());
                                                                        }
                                                                        java.util.Iterator v2_39 = v0_69.optLong("checkOutTime");
                                                                        if (v2_39 > 0) {
                                                                            String v4_18 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("签退时间：");
                                                                            org.json.JSONObject v1_49 = v1_48.format(new java.util.Date(v2_39));
                                                                            java.util.Iterator v2_41 = new StringBuilder();
                                                                            v2_41.append(v4_18);
                                                                            v2_41.append(v1_49);
                                                                            v10_3.add(v2_41.toString());
                                                                        }
                                                                        org.json.JSONObject v1_52 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_69, "durationDisplay");
                                                                        if ((v1_52.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_52, "0"))) {
                                                                            v10_3.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("停留时长：").concat(v1_52));
                                                                        }
                                                                        org.json.JSONObject v1_55 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_69, "checkInLocation");
                                                                        if (v1_55.length() > 0) {
                                                                            v10_3.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("签到位置：").concat(v1_55));
                                                                        }
                                                                        String v0_70 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v0_69, "checkInRemark");
                                                                        if (v0_70.length() > 0) {
                                                                            org.json.JSONObject v1_60 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("签到备注：");
                                                                            String v0_71 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v0_70);
                                                                            java.util.Iterator v2_51 = new StringBuilder();
                                                                            v2_51.append(v1_60);
                                                                            v2_51.append(v0_71);
                                                                            v10_3.add(v2_51.toString());
                                                                        }
                                                                        return kotlin.collections.CollectionsKt.o(v10_3, "<br>", 0, 0, 0, 62);
                                                                    } else {
                                                                        return v4_5;
                                                                    }
                                                                }
                                                            } else {
                                                                if (v2_30.length() <= 0) {
                                                                    v2_30 = 0;
                                                                }
                                                                String v0_75;
                                                                if (v2_30 == null) {
                                                                    v0_75 = 0;
                                                                } else {
                                                                    v0_75 = "操作人:".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30));
                                                                }
                                                                org.json.JSONObject v1_63;
                                                                org.json.JSONObject v1_62 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getWechatId());
                                                                if (v1_62 == null) {
                                                                    v1_63 = 0;
                                                                } else {
                                                                    v1_63 = "WhatsApp：".concat(v1_62);
                                                                }
                                                                java.util.Iterator v2_55;
                                                                java.util.Iterator v2_54 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getRefStatusMsg());
                                                                if (v2_54 == null) {
                                                                    v2_55 = 0;
                                                                } else {
                                                                    v2_55 = "微信添加状态:".concat(v2_54);
                                                                }
                                                                String v3_32 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getErrMsg());
                                                                if (v3_32 != null) {
                                                                    v7_0 = "添加异常信息:".concat(v3_32);
                                                                }
                                                                return kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v0_75, v1_63, v2_55, v7_0}))), "<br>", 0, 0, 0, 62);
                                                            }
                                                        } else {
                                                            if (v2_30.length() <= 0) {
                                                                v2_30 = 0;
                                                            }
                                                            String v0_81;
                                                            if (v2_30 == null) {
                                                                v0_81 = 0;
                                                            } else {
                                                                v0_81 = "操作人:".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30));
                                                            }
                                                            org.json.JSONObject v1_68;
                                                            org.json.JSONObject v1_67 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getFriendNickName());
                                                            if (v1_67 == null) {
                                                                v1_68 = 0;
                                                            } else {
                                                                v1_68 = "客户微信昵称:".concat(v1_67);
                                                            }
                                                            java.util.Iterator v2_60;
                                                            java.util.Iterator v2_59 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getRefStatusMsg());
                                                            if (v2_59 == null) {
                                                                v2_60 = 0;
                                                            } else {
                                                                v2_60 = "微信添加状态:".concat(v2_59);
                                                            }
                                                            String v3_35 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getErrMsg());
                                                            if (v3_35 != null) {
                                                                v7_0 = "添加异常信息:".concat(v3_35);
                                                            }
                                                            return kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v0_81, v1_68, v2_60, v7_0}))), "<br>", 0, 0, 0, 62);
                                                        }
                                                    } else {
                                                        String v0_88;
                                                        String v0_86 = p17.getRemark();
                                                        org.json.JSONObject v1_71 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.S(v0_86);
                                                        if (v1_71 != null) {
                                                            v0_88 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v1_71, "remark");
                                                        } else {
                                                            v0_88 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(v0_86);
                                                            if (v0_88 == null) {
                                                                v0_88 = "";
                                                            }
                                                        }
                                                        if (!kotlin.text.StringsKt.q(v0_88, "聊天")) {
                                                            if (v1_71 != null) {
                                                                org.json.JSONObject v1_72 = v1_71.optJSONArray("info");
                                                                if (v1_72 != null) {
                                                                    java.util.Iterator v2_66 = kotlin.ranges.RangesKt.until(0, v1_72.length());
                                                                    String v4_22 = new java.util.ArrayList();
                                                                    java.util.Iterator v2_67 = v2_66.iterator();
                                                                    while (v2_67.hasNext()) {
                                                                        java.util.Collection v5_23 = v1_72.optJSONObject(((kotlin.collections.IntIterator) v2_67).nextInt());
                                                                        if (v5_23 != null) {
                                                                            v4_22.add(v5_23);
                                                                        }
                                                                    }
                                                                    v7_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_22));
                                                                    org.json.JSONObject v1_74 = v4_22.size();
                                                                    while (v11_2 < v1_74) {
                                                                        java.util.Collection v5_19;
                                                                        java.util.Iterator v2_71 = v4_22.get(v11_2);
                                                                        v11_2++;
                                                                        java.util.Iterator v2_72 = ((org.json.JSONObject) v2_71);
                                                                        java.util.Collection v5_18 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v2_72, "old_value");
                                                                        StringBuilder v6_34 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v2_72, "title");
                                                                        if (v5_18.length() != 0) {
                                                                            v5_19 = v5_18.concat(" 修改为 ");
                                                                        } else {
                                                                            v5_19 = "";
                                                                        }
                                                                        java.util.Iterator v2_73 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.W(v2_72, "value");
                                                                        Iterable v8_10 = new StringBuilder();
                                                                        v8_10.append(v6_34);
                                                                        v8_10.append(":");
                                                                        v8_10.append(v5_19);
                                                                        v8_10.append(v2_73);
                                                                        v7_0.add(v8_10.toString());
                                                                    }
                                                                }
                                                            }
                                                            if (v7_0 == null) {
                                                                v7_0 = kotlin.collections.CollectionsKt.emptyList();
                                                            }
                                                            String v0_93 = ((Iterable) kotlin.collections.CollectionsKt.plus(((java.util.Collection) kotlin.collections.CollectionsKt.listOf(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v0_88))), ((Iterable) v7_0)));
                                                            String v4_24 = new java.util.ArrayList();
                                                            String v0_94 = v0_93.iterator();
                                                            while (v0_94.hasNext()) {
                                                                org.json.JSONObject v1_78 = v0_94.next();
                                                                if (((String) v1_78).length() > 0) {
                                                                    v4_24.add(v1_78);
                                                                }
                                                            }
                                                            String v0_95 = kotlin.collections.CollectionsKt.o(v4_24, "<br>", 0, 0, 0, 62);
                                                            if (v0_95.length() != 0) {
                                                                return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.v(v0_95, "#777777");
                                                            }
                                                        } else {
                                                            return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.v(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v0_88), "#66A6FF");
                                                        }
                                                    }
                                                } else {
                                                    return v5_6;
                                                }
                                            } else {
                                                String v0_100 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getTimeLineShow());
                                                if (v0_100 == null) {
                                                    return v4_5;
                                                } else {
                                                    org.json.JSONObject v1_80 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30);
                                                    java.util.Iterator v2_76 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getModifyAfterName());
                                                    if (v2_76 != null) {
                                                        v3_5 = v2_76;
                                                    }
                                                    return ec4.c(v1_80, v0_100, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v3_5));
                                                }
                                            }
                                        } else {
                                            String v0_103 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getCustomerName());
                                            if ((v0_103 != null) && (kotlin.text.StringsKt.q(v4_5, v0_103))) {
                                                org.json.JSONObject v1_84;
                                                if (v0_103.length() < 7) {
                                                    v1_84 = v0_103;
                                                } else {
                                                    while (v11_2 < v0_103.length()) {
                                                        if (Character.isDigit(v0_103.charAt(v11_2))) {
                                                            v11_2++;
                                                        }
                                                    }
                                                    v1_84 = tm2.L(v0_103);
                                                }
                                                v4_5 = kotlin.text.StringsKt.P(v4_5, v0_103, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.v(v1_84, "#ffb258"));
                                            }
                                            if (v4_5.length() <= 0) {
                                                v4_5 = 0;
                                            }
                                            String v0_107;
                                            String v0_106 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getKeyword());
                                            if (v0_106 == null) {
                                                v0_107 = 0;
                                            } else {
                                                v0_107 = "关键词：".concat(v0_106);
                                            }
                                            org.json.JSONObject v1_90 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getSensitiveWord());
                                            if (v1_90 != null) {
                                                v7_0 = "敏感词：".concat(v1_90);
                                            }
                                            return kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v4_5, v0_107, v7_0}))), "<br>", 0, 0, 0, 62);
                                        }
                                    } else {
                                        String v0_111 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30);
                                        org.json.JSONObject v1_94 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getRemarkRecord());
                                        if (v1_94 != null) {
                                            v3_5 = v1_94;
                                        }
                                        return a65.a(v0_111, com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v3_5));
                                    }
                                } else {
                                    String v0_114 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getModifyBeforeName());
                                    org.json.JSONObject v1_97 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getModifyAfterName());
                                    if ((v0_114 == null) || (v1_97 == null)) {
                                        return v4_5;
                                    } else {
                                        return qq0.i(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v2_30), "将跟进人由", com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v0_114), "变更为", com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0(v1_97));
                                    }
                                }
                            } else {
                                String v0_117 = p17.getModifyDetail();
                                if (v0_117 == null) {
                                    v0_117 = kotlin.collections.CollectionsKt.emptyList();
                                }
                                String v0_118 = ((Iterable) v0_117);
                                org.json.JSONObject v1_100 = new java.util.ArrayList();
                                String v0_119 = v0_118.iterator();
                                while (v0_119.hasNext()) {
                                    java.util.Iterator v2_102 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(((String) v0_119.next()));
                                    if (v2_102 != null) {
                                        v1_100.add(v2_102);
                                    }
                                }
                                if (!v1_100.isEmpty()) {
                                    String v0_122 = ((Iterable) kotlin.collections.CollectionsKt.listOf(v4_5));
                                    java.util.Iterator v2_84 = new java.util.ArrayList();
                                    String v0_123 = v0_122.iterator();
                                    while (v0_123.hasNext()) {
                                        String v3_51 = v0_123.next();
                                        if (((String) v3_51).length() > 0) {
                                            v2_84.add(v3_51);
                                        }
                                    }
                                    String v0_125 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_100));
                                    String v3_41 = v1_100.size();
                                    String v4_27 = 0;
                                    while (v4_27 < v3_41) {
                                        java.util.Collection v5_26 = v1_100.get(v4_27);
                                        v4_27++;
                                        v0_125.add(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(((String) v5_26)));
                                    }
                                    String v0_129 = kotlin.text.StringsKt.P(kotlin.text.StringsKt.P(kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.plus(v2_84, v0_125)), "<br>", 0, 0, 0, 62), "群组： 1 ", "群组： ".concat(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.f0("客户"))), "--->", " 修改为 ");
                                    org.json.JSONObject v1_111 = kotlin.sequences.SequencesKt.distinct(kotlin.sequences.SequencesKt.map(kotlin.text.Regex.findAll$default(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P, v0_129, 0, 2, 0), new t70(13))).iterator();
                                    while (v1_111.hasNext()) {
                                        java.util.Iterator v2_96 = ((String) v1_111.next());
                                        if ((!kotlin.text.StringsKt.Y(v2_96, "9")) || (v2_96.length() != 14)) {
                                            if (!kotlin.text.StringsKt.q(v2_96, "*")) {
                                                v0_129 = kotlin.text.StringsKt.P(v0_129, v2_96, tm2.L(v2_96));
                                            }
                                        } else {
                                            v0_129 = kotlin.text.StringsKt.P(v0_129, v2_96, "空");
                                        }
                                    }
                                    return v0_129;
                                } else {
                                    if (v4_5.length() != 0) {
                                        return v4_5;
                                    } else {
                                        String v0_132 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getContent());
                                        if (v0_132 != null) {
                                            v3_5 = v0_132;
                                        }
                                        return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v3_5);
                                    }
                                }
                            }
                        } else {
                            if (v4_5.length() == 0) {
                                v4_5 = "添加此客户";
                            }
                            String v0_135 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.v(this.C(), "#ffb258");
                            org.json.JSONObject v1_114 = new StringBuilder();
                            v1_114.append(v4_5);
                            v1_114.append(" ");
                            v1_114.append(v0_135);
                            return v1_114.toString();
                        }
                    } else {
                        String v0_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getContent());
                        if (v0_3 == null) {
                            return v4_5;
                        } else {
                            String v0_4 = android.text.TextUtils.htmlEncode(v0_3);
                            v0_4.getClass();
                            return ee.h("短信内容：", com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v0_4));
                        }
                    }
                } else {
                    if (v6_4 != null) {
                        if (v6_4.intValue() > 0) {
                            String v0_10;
                            String v0_9 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getLabel());
                            if (v0_9 == null) {
                                v0_10 = 0;
                            } else {
                                v0_10 = "标签：".concat(v0_9);
                            }
                            org.json.JSONObject v1_4 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getStatus());
                            if (v1_4 != null) {
                                v7_0 = "类型：".concat(v1_4);
                            }
                            return kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {v0_10, v7_0}))), "<br>", 0, 0, 0, 62);
                        }
                        return v4_5;
                    }
                }
                return "";
            } else {
                if (v6_4 == null) {
                    String v0_17 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {v5_6, v4_5})));
                    org.json.JSONObject v1_8 = new java.util.ArrayList();
                    String v0_18 = v0_17.iterator();
                    while (v0_18.hasNext()) {
                        java.util.Iterator v2_6 = v0_18.next();
                        if (((String) v2_6).length() > 0) {
                            v1_8.add(v2_6);
                        }
                    }
                    return kotlin.collections.CollectionsKt.o(v1_8, "<br>", 0, 0, 0, 62);
                }
            }
            return v4_5;
        } else {
            String v0_21 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getRemark());
            if (v0_21 != null) {
                String v0_25 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getRemarkRecord()), v0_21}))), " | ", 0, 0, 0, 62);
                if (v0_25 != null) {
                    String v0_27 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.O(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v0_25), v2_30);
                    if (v0_27 != null) {
                        return v0_27;
                    }
                }
            }
            String v0_30 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p17.getContent());
            if (v0_30 != null) {
                if (p17.getTimeLineType() == null) {
                    v7_0 = v0_30;
                }
                if (v7_0 != null) {
                    return com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.K(v7_0);
                }
            }
        }
        return v5_6;
    }

    public final wu0 Z(com.yunke.module_api.bean.TimeLineBean p14)
    {
        int v0_1 = ((Iterable) kotlin.collections.CollectionsKt.listOf(new String[] {p14.getRecordFile(), p14.getCallUrl()}))).iterator();
        while (v0_1.hasNext()) {
            String v1_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(((String) v0_1.next()));
            if (v1_1 != null) {
            }
            if (v1_1 != null) {
                int v6;
                if (!kotlin.text.StringsKt.Y(v1_1, "http")) {
                    v6 = 0;
                } else {
                    v6 = v1_1;
                }
                if (v6 != 0) {
                    String v4;
                    int v0_4 = p14.getId();
                    if (v0_4 != 0) {
                        v4 = v0_4;
                    } else {
                        v4 = "";
                    }
                    int v7_2;
                    String v5 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOfNotNull(new String[] {com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p14.getCreatedTime()), com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.b0(p14)}))), "_", 0, 0, 0, 62);
                    int v0_10 = p14.getCallDuration();
                    int v2_2 = 0;
                    if (v0_10 == 0) {
                        v7_2 = 0;
                    } else {
                        v7_2 = v0_10.intValue();
                    }
                    int v0_14;
                    int v8_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.c0(p14);
                    int v0_12 = p14.getAi();
                    if (v0_12 == 0) {
                        v0_14 = 0;
                    } else {
                        v0_14 = v0_12.intValue();
                    }
                    if (v0_14 != 0) {
                        v2_2 = 1;
                    }
                    String v11_1;
                    int v9_1 = v2_2;
                    String v10_1 = this.C();
                    String v13_1 = p14.getUserName();
                    if (v13_1 != null) {
                        v11_1 = v13_1;
                    } else {
                        v11_1 = "";
                    }
                    return new wu0(v4, v5, v6, v7_2, v8_1, v9_1, v10_1, v11_1);
                }
            }
            return 0;
        }
        v1_1 = 0;
    }

    public final void e0()
    {
        String v0_2;
        String v0_0 = this.h;
        if (v0_0 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_0.getId();
        }
        if ((v0_2 != null) && (v0_2.length() != 0)) {
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new uv0(v0_2, 0), new av0(this, (this.i ^ 1)), 0, 1, 0, 0, 0, 116, 0);
            return;
        } else {
            this.getToastLd().postValue("暂无客户信息");
            return;
        }
    }

    public final qf h0(com.yunke.module_api.bean.TimeLineBean p16, String p17)
    {
        qf v1_3 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p16.getWechatId());
        StringBuilder v2_6 = "";
        if (v1_3 == null) {
            v1_3 = "";
        }
        kotlin.Pair v3_0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p16.getTalker());
        if (v3_0 == null) {
            v3_0 = "";
        }
        Iterable v4_3;
        if (com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(p16.getSummary()) == null) {
            v4_3 = 0;
        } else {
            v4_3 = 1;
        }
        Iterable v4_5;
        ru0 v0_1 = new ru0(v1_3, v3_0, v4_3);
        kotlin.Pair v3_2 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.I();
        Iterable v4_4 = p16.getTalkerDetailUrl();
        if (v4_4 == null) {
            v4_5 = 0;
        } else {
            v4_5 = kotlin.text.StringsKt.trim(v4_4).toString();
        }
        if (v4_5 != null) {
            v2_6 = v4_5;
        }
        Iterable v4_0 = "?";
        String v7_1 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.P(kotlin.text.StringsKt.i0(v2_6, "?"));
        if (v7_1 == null) {
            v7_1 = a65.a(v3_2, "/talkingRecord/wechattalking");
        } else {
            if (!kotlin.text.StringsKt.Y(v7_1, "http")) {
                kotlin.Pair v5_2 = new char[1];
                v5_2[0] = 47;
                v7_1 = ec4.c(v3_2, "/", kotlin.text.StringsKt.trimStart(v7_1, v5_2));
            }
        }
        String v15_5;
        StringBuilder v2_7 = kotlin.text.StringsKt.Z(v2_6, "?");
        if (!kotlin.text.StringsKt.Y(v2_7, "wechatId")) {
            String v15_1 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[] {kotlin.TuplesKt.to("wechatId", p16.getWechatId()), kotlin.TuplesKt.to("friendId", p16.getTalker()), kotlin.TuplesKt.to("start", p16.getStartTime()), kotlin.TuplesKt.to("end", p16.getEndTime()), kotlin.TuplesKt.to("sensitiveWords", p16.getSensitiveWord())}))), "&", 0, 0, new t70(this, 15), 30);
            if (kotlin.text.StringsKt.q(v7_1, "?")) {
                v4_0 = "&";
            }
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v7_1);
            v2_2.append(v4_0);
            v2_2.append(v15_1);
            v2_2.append("&wechattype=");
            v2_2.append(p17);
            v15_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.i0(v2_2.toString());
        } else {
            String v15_9 = kotlin.collections.CollectionsKt.o(((Iterable) kotlin.text.StringsKt.S(v2_7, new String[] {"&"}), 0, 6)), "&", 0, 0, new t70(14), 30);
            StringBuilder v2_4 = new StringBuilder();
            v2_4.append(v7_1);
            v2_4.append("?");
            v2_4.append(v15_9);
            v15_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.i0(v2_4.toString());
        }
        return new qf(v15_5, "view_wechat_chat_records", v0_1);
    }

    public final void n(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailActivity p4)
    {
        p4.getClass();
        String v0 = this.T();
        if (this.J()) {
            String v3_1;
            String v3_3 = this.h;
            if (v3_3 == null) {
                v3_1 = 0;
            } else {
                v3_1 = v3_3.getCustomerName();
            }
            if (v3_1 == null) {
                v3_1 = "";
            }
            v0.getClass();
            com.yunke.module_api.bean.HangupTaskConfigBean v1_2 = tm2.o(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType());
            if (v1_2 != null) {
                p35.a(p4, v3_1, v0, v1_2);
            }
            return;
        } else {
            this.getToastLd().postValue("该客户没有保存号码！");
            return;
        }
    }

    public final String p(String p12, boolean p13)
    {
        if (p12 != null) {
            org.json.JSONObject v0 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.M(p12);
            if (v0 != null) {
                java.util.ArrayList v1_1 = new java.util.ArrayList();
                java.util.Iterator v12_1 = v0.keys();
                v12_1.getClass();
                while (v12_1.hasNext()) {
                    int v3_2;
                    String v2_5 = ((String) v12_1.next());
                    int v3_5 = v0.opt(v2_5);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_5, "客户字段")) {
                        if (!(v3_5 instanceof org.json.JSONObject)) {
                            if (!(v3_5 instanceof org.json.JSONArray)) {
                                if (!(v3_5 instanceof String)) {
                                    v3_2 = kotlin.collections.CollectionsKt.emptyList();
                                } else {
                                    int v3_10 = ((Iterable) kotlin.collections.CollectionsKt.listOf(kotlin.text.StringsKt.trim(((String) v3_5)).toString()));
                                    int v4_14 = new java.util.ArrayList();
                                    int v3_11 = v3_10.iterator();
                                    while (v3_11.hasNext()) {
                                        int v5_7 = v3_11.next();
                                        if (((String) v5_7).length() > 0) {
                                            v4_14.add(v5_7);
                                        }
                                    }
                                    v3_2 = v4_14;
                                }
                            } else {
                                int v3_12 = ((org.json.JSONArray) v3_5);
                                int v5_8 = 0;
                                int v4_16 = kotlin.ranges.RangesKt.until(0, v3_12.length());
                                int v6_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_16));
                                int v4_17 = v4_16.iterator();
                                while (v4_17.hasNext()) {
                                    Object v7_8 = v3_12.optString(((kotlin.collections.IntIterator) v4_17).nextInt());
                                    v7_8.getClass();
                                    v6_6.add(kotlin.text.StringsKt.trim(v7_8).toString());
                                }
                                v3_2 = new java.util.ArrayList();
                                int v4_18 = v6_6.size();
                                while (v5_8 < v4_18) {
                                    Object v7_4 = v6_6.get(v5_8);
                                    v5_8++;
                                    if (((String) v7_4).length() > 0) {
                                        v3_2.add(v7_4);
                                    }
                                }
                            }
                        } else {
                            int v3_0 = ((org.json.JSONObject) v3_5);
                            int v4_0 = v3_0.keys();
                            v4_0.getClass();
                            v3_2 = kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.mapNotNull(kotlin.sequences.SequencesKt.asSequence(v4_0), new bv0(this, v3_0)));
                        }
                    } else {
                        if (!p13) {
                            v3_2 = kotlin.collections.CollectionsKt.emptyList();
                        } else {
                            v3_2 = this.y(v3_5);
                        }
                    }
                    if (!((java.util.Collection) v3_2).isEmpty()) {
                        int v3_3 = kotlin.collections.CollectionsKt.o(((Iterable) v3_2), "<br>", 0, 0, 0, 62);
                        int v4_6 = new StringBuilder("<b>");
                        v4_6.append(v2_5);
                        v4_6.append("</b><br>");
                        v4_6.append(v3_3);
                        v1_1.add(v4_6.toString());
                    }
                }
                return kotlin.collections.CollectionsKt.o(v1_1, "<br><br>", 0, 0, 0, 62);
            } else {
                return p12;
            }
        } else {
            return "暂无数据";
        }
    }

    public final boolean q(String p3)
    {
        p3.getClass();
        int v2_1 = this.y;
        if ((v2_1 != 0) && (v2_1.length() != 0)) {
            StringBuilder v0_2 = new StringBuilder("\"code\":\"");
            v0_2.append(p3);
            v0_2.append("\"");
            if (!kotlin.text.StringsKt.q(v2_1, v0_2.toString())) {
                return 0;
            }
        }
        return 1;
    }

    public final boolean t()
    {
        if ((this.f.b) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.x, Boolean.TRUE))) {
            String v0_2 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
            int v4_1 = this.h;
            if ((!kotlin.text.StringsKt.isBlank(v0_2)) && (v4_1 != 0)) {
                boolean v2_1 = v4_1.getUserKey();
                String v3 = "";
                if (!v2_1) {
                    v2_1 = "";
                }
                if (!kotlin.text.StringsKt.q(v2_1, v0_2)) {
                    int v4_2 = v4_1.getEditorID();
                    if (v4_2 != 0) {
                        v3 = v4_2;
                    }
                    return (kotlin.text.StringsKt.q(v3, v0_2) ^ 1);
                }
            }
        }
        return 1;
    }

    public final java.util.List y(Object p4)
    {
        if (!(p4 instanceof String)) {
            if (!(p4 instanceof org.json.JSONArray)) {
                if (!(p4 instanceof org.json.JSONObject)) {
                    return kotlin.collections.CollectionsKt.emptyList();
                } else {
                    return kotlin.collections.CollectionsKt.listOfNotNull(com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.z(this, ((org.json.JSONObject) p4)));
                }
            } else {
                Object v0_3 = kotlin.ranges.RangesKt.until(0, ((org.json.JSONArray) p4).length());
                int v1_2 = new java.util.ArrayList();
                Object v0_4 = v0_3.iterator();
                while (v0_4.hasNext()) {
                    String v2_5 = com.yunke.aioutbound.view.main.customer.detail.CustomerDetailViewModel.z(this, ((org.json.JSONArray) p4).optJSONObject(((kotlin.collections.IntIterator) v0_4).nextInt()));
                    if (v2_5 != null) {
                        v1_2.add(v2_5);
                    }
                }
                return v1_2;
            }
        } else {
            java.util.List v3_6 = ((Iterable) kotlin.collections.CollectionsKt.listOf(kotlin.text.StringsKt.trim(((String) p4)).toString()));
            org.json.JSONObject v4_4 = new java.util.ArrayList();
            java.util.List v3_7 = v3_6.iterator();
            while (v3_7.hasNext()) {
                Object v0_7 = v3_7.next();
                if (((String) v0_7).length() > 0) {
                    v4_4.add(v0_7);
                }
            }
            return v4_4;
        }
    }
}
