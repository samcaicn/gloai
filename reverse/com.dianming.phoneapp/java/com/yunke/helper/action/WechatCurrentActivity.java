package com.yunke.helper.action;
public class WechatCurrentActivity {
    private static final com.yunke.helper.action.WechatCurrentActivity j;
    private static final java.util.List k;
    private long a;
    private boolean b;
    private android.os.Handler c;
    private String d;
    private java.util.HashMap e;
    private java.util.HashMap f;
    private java.util.HashMap g;
    private java.util.HashSet h;
    public boolean i;

    static WechatCurrentActivity()
    {
        com.yunke.helper.action.WechatCurrentActivity.j = new com.yunke.helper.action.WechatCurrentActivity();
        String v3 = "an3.";
        String v5 = "wr3.";
        String v7 = "by3.";
        String v9 = "h14.";
        String v11 = "p64.";
        String v13 = "k64.";
        String v15 = "tc4.";
        String v17 = "xf4.";
        String v19 = "yj4.";
        com.yunke.helper.action.WechatCurrentActivity.k = java.util.Arrays.asList(new String[] {"se3.", "tr4."}));
        return;
    }

    private WechatCurrentActivity()
    {
        this.c = new android.os.Handler(android.os.Looper.getMainLooper());
        this.e = new java.util.HashMap();
        this.f = new java.util.HashMap();
        this.g = new java.util.HashMap();
        this.h = new java.util.HashSet();
        this.i = 0;
        return;
    }

    public static synthetic void a(com.yunke.helper.action.WechatCurrentActivity p0, String p1)
    {
        p0.A(p1);
        p0.b = 1;
        return;
    }

    private void b(reflect.Field p4)
    {
        java.util.HashSet v0_8 = ((com.yunke.helper.annotation.UI_TITLE) p4.getAnnotation(com.yunke.helper.annotation.UI_TITLE));
        if (v0_8 == null) {
            java.util.HashSet v0_13 = ((com.yunke.helper.annotation.UI_CONDITION) p4.getAnnotation(com.yunke.helper.annotation.UI_CONDITION));
            if (v0_13 == null) {
                if (((com.yunke.helper.annotation.UI_CONDITION_NONE) p4.getAnnotation(com.yunke.helper.annotation.UI_CONDITION_NONE)) == null) {
                    return;
                } else {
                    this.h.add(((String) p4.get(com.yunke.helper.util.WechatUI)));
                    return;
                }
            } else {
                this.f.put(((String) p4.get(com.yunke.helper.util.WechatUI)), ((com.yunke.helper.condition.Condition) v0_13.value().newInstance()));
                return;
            }
        } else {
            java.util.HashSet v0_10 = v0_8.value();
            if (android.text.TextUtils.isEmpty(v0_10)) {
                return;
            } else {
                this.e.put(((String) p4.get(com.yunke.helper.util.WechatUI)), v0_10);
                return;
            }
        }
    }

    private java.util.Set c(java.util.List p7)
    {
        java.util.HashSet v0_1 = new java.util.HashSet();
        java.util.Iterator v7_1 = p7.iterator();
        while (v7_1.hasNext()) {
            otation.Annotation[] v1_4 = ((com.yunke.helper.annotation.RUN) ((reflect.Method) v7_1.next()).getAnnotation(com.yunke.helper.annotation.RUN)).value().getAnnotations();
            int v2_1 = v1_4.length;
            int v3 = 0;
            while (v3 < v2_1) {
                java.util.List v4_0 = v1_4[v3];
                if (!(v4_0 instanceof com.yunke.helper.annotation.EVENT_CLASS)) {
                    if ((v4_0 instanceof com.yunke.helper.annotation.EVENT_CLASSES)) {
                        v0_1.addAll(java.util.Arrays.asList(((com.yunke.helper.annotation.EVENT_CLASSES) v4_0).value()));
                    }
                } else {
                    v0_1.add(((com.yunke.helper.annotation.EVENT_CLASS) v4_0).value());
                }
                v3++;
            }
        }
        return v0_1;
    }

    public static String d()
    {
        String v1_2 = new StringBuilder();
        v1_2.append("获取由getAccessibilityActivityPage触发的当前Activity页面获取");
        v1_2.append(m3.d.a().b());
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return m3.d.a().b();
    }

    public static String e()
    {
        String v1_2 = new StringBuilder();
        v1_2.append("获取由getAccessibilityPage触发的当前页面获取");
        v1_2.append(m3.d.a().c());
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return m3.d.a().c();
    }

    public static String f()
    {
        String v1_2 = new StringBuilder();
        v1_2.append("获取由Accessibility触发的当前页面获取");
        v1_2.append(com.yunke.helper.action.WechatCurrentActivity.j().d);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        return com.yunke.helper.action.WechatCurrentActivity.j().d;
    }

    private java.util.HashSet g()
    {
        return this.h;
    }

    private java.util.HashMap h()
    {
        return this.f;
    }

    public static com.yunke.helper.action.WechatCurrentActivity j()
    {
        return com.yunke.helper.action.WechatCurrentActivity.j;
    }

    private java.util.HashMap m()
    {
        return this.e;
    }

    public static boolean p(String p4)
    {
        if (com.yunke.helper.util.g.a) {
            if (com.yunke.helper.task.TaskId.get().mCurrentId >= 0) {
                if (!com.yunke.helper.action.WechatCurrentActivity.j().g().contains(p4)) {
                    java.util.HashMap v0_6 = ((String) com.yunke.helper.action.WechatCurrentActivity.j().m().get(p4));
                    if (!android.text.TextUtils.isEmpty(v0_6)) {
                        com.yunke.helper.condition.Condition v2_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
                        if (v2_2 != null) {
                            com.yunke.helper.condition.Condition v2_3 = com.yunke.helper.accessibility.n.g0(v2_2);
                            if (!android.text.TextUtils.isEmpty(v2_3)) {
                                android.text.TextUtils.equals(v0_6, v2_3);
                                return android.text.TextUtils.equals(v0_6, v2_3);
                            }
                        }
                    }
                    com.yunke.helper.condition.Condition v2_7;
                    java.util.HashMap v0_11 = ((java.util.HashMap) com.yunke.helper.action.WechatCurrentActivity.j().l().get(Integer.valueOf(com.yunke.helper.task.TaskId.get().mCurrentId)));
                    if (v0_11 == null) {
                        v2_7 = 0;
                    } else {
                        v2_7 = ((com.yunke.helper.condition.Condition) v0_11.get(p4));
                    }
                    if (v0_11 == null) {
                        v2_7 = ((com.yunke.helper.condition.Condition) com.yunke.helper.action.WechatCurrentActivity.j().h().get(p4));
                    }
                    if ((v2_7 == null) || (!v2_7.c())) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    com.yunke.helper.action.WechatCurrentActivity.f();
                    return android.text.TextUtils.equals(p4, com.yunke.helper.action.WechatCurrentActivity.f());
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean q(String p2)
    {
        try {
            String v1_1;
            switch (p2.hashCode()) {
                case -1960170608:
                    if (!p2.equals("com.tencent.mm.plugin.profile.ui.ContactInfoUI")) {
                        v1_1 = -1;
                        switch (v1_1) {
                            case 0:
                                return new com.yunke.helper.condition.ConditionMain().c();
                            case 1:
                                return new com.yunke.helper.condition.ConditionMainSearch().c();
                            case 2:
                                return new com.yunke.helper.condition.ConditionFriendContacInfo().c();
                            case 3:
                                return new com.yunke.helper.condition.ConditionSendAddNews().c();
                            case 4:
                                return new com.yunke.helper.condition.ConditionChatting().c();
                            case 5:
                                return new com.yunke.helper.condition.ConditionNearbyFriendsTabLay().c();
                            case 6:
                                return new com.yunke.helper.condition.ConditionPeopleCircle().c();
                            case 7:
                                return new com.yunke.helper.condition.ConditionFriendCircle().c();
                            case 8:
                                return com.yunke.helper.action.WechatCurrentActivity.x("新的朋友", p2);
                            case 9:
                                return com.yunke.helper.action.WechatCurrentActivity.x("查看手机通讯录", p2);
                            default:
                        }
                    } else {
                        v1_1 = 2;
                    }
                    break;
                case -1944831423:
                    if (!p2.equals("com.tencent.mm.plugin.account.bind.ui.MobileFriendUI")) {
                    } else {
                        v1_1 = 9;
                    }
                    break;
                case -1665944712:
                    if (!p2.equals("com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI11")) {
                    } else {
                        v1_1 = 5;
                    }
                    break;
                case 120500827:
                    if (!p2.equals("com.tencent.mm.plugin.profile.ui.SayHiWithSnsPermissionUI")) {
                    } else {
                        v1_1 = 3;
                    }
                    break;
                case 256008612:
                    if (!p2.equals("com.tencent.mm.plugin.fts.ui.FTSMainUI")) {
                    } else {
                        v1_1 = 1;
                    }
                    break;
                case 675834838:
                    if (!p2.equals("com.tencent.mm.plugin.sns.ui.SnsUserUI")) {
                    } else {
                        v1_1 = 6;
                    }
                    break;
                case 831517504:
                    if (!p2.equals("com.tencent.mm.ui.chatting.ChattingUI")) {
                    } else {
                        v1_1 = 4;
                    }
                    break;
                case 1013397304:
                    if (!p2.equals("com.tencent.mm.plugin.subapp.ui.friend.FMessageConversationUI")) {
                    } else {
                        v1_1 = 8;
                    }
                    break;
                case 1617560950:
                    if (!p2.equals("com.tencent.mm.ui.LauncherUI")) {
                    } else {
                        v1_1 = 0;
                    }
                    break;
                case 1994393452:
                    if (!p2.equals("com.tencent.mm.plugin.sns.ui.SnsTimeLineUI")) {
                    } else {
                        v1_1 = 7;
                    }
                    break;
                default:
            }
        } catch (Exception) {
        }
        return 0;
    }

    public static boolean r()
    {
        if (com.yunke.helper.util.g.a) {
            int v0_2 = com.yunke.helper.action.WechatCurrentActivity.f();
            if (!android.text.TextUtils.isEmpty(v0_2)) {
                java.util.Iterator v2_0 = com.yunke.helper.action.WechatCurrentActivity.k.iterator();
                while (v2_0.hasNext()) {
                    if (v0_2.startsWith(((String) v2_0.next()))) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static boolean s(String p3)
    {
        if (com.yunke.helper.util.g.a) {
            if (!android.text.TextUtils.isEmpty(p3)) {
                java.util.Iterator v0_3 = com.yunke.helper.action.WechatCurrentActivity.k.iterator();
                while (v0_3.hasNext()) {
                    if (p3.startsWith(((String) v0_3.next()))) {
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static boolean t()
    {
        boolean v0_0 = com.yunke.helper.action.WechatCurrentActivity.e();
        String v2_3 = new StringBuilder();
        v2_3.append("---className---");
        v2_3.append(v0_0);
        com.yunke.util.LogUtils.a.c(v2_3.toString());
        if ((v0_0) && (!android.text.TextUtils.isEmpty(v0_0))) {
            if (!v0_0.contains("com.tencent.mm")) {
                if ((!v0_0.endsWith(".launcher.Launcher")) && ((!v0_0.endsWith(".launcher2.Launcher")) && ((!v0_0.endsWith("Launchercom.miui.home")) && ((!v0_0.startsWith("com.android.launcher3.")) && ((!v0_0.startsWith("com.android.launcher.")) && ((!v0_0.startsWith("com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity")) && ((!v0_0.startsWith("com.tencent.mm")) && ((!v0_0.contains(".android.launcher")) && ((!v0_0.contains("com.android.systemui")) && ((!v0_0.contains("com.bbk.launcher2")) && (!v0_0.startsWith("com.whatsapp")))))))))))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean w()
    {
        if ((android.text.TextUtils.isEmpty(com.yunke.helper.action.WechatCurrentActivity.f())) || (!com.yunke.helper.action.WechatCurrentActivity.f().startsWith("com.tencent.mm"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private static boolean x(String p1, String p2)
    {
        String v2_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
        if (v2_1 != null) {
            String v2_2 = com.yunke.helper.accessibility.n.g0(v2_1);
            if (!android.text.TextUtils.isEmpty(v2_2)) {
                android.text.TextUtils.equals(p1, v2_2);
                return android.text.TextUtils.equals(p1, v2_2);
            }
        }
        return 0;
    }

    private void y(reflect.Field p3, java.util.Set p4, int p5)
    {
        com.yunke.helper.condition.Condition v0_5 = ((com.yunke.helper.annotation.UI_CONDITION) p3.getAnnotation(com.yunke.helper.annotation.UI_CONDITION));
        if (v0_5 != null) {
            java.util.HashMap v3_3 = ((String) p3.get(com.yunke.helper.util.WechatUI));
            if (p4.contains(v3_3)) {
                java.util.HashMap v4_4 = ((java.util.HashMap) this.g.get(Integer.valueOf(p5)));
                if (v4_4 == null) {
                    v4_4 = new java.util.HashMap();
                }
                v4_4.put(v3_3, ((com.yunke.helper.condition.Condition) v0_5.value().newInstance()));
                this.g.put(Integer.valueOf(p5), v4_4);
            }
        }
        return;
    }

    private void z(java.util.Set p5, int p6)
    {
        if (!p5.isEmpty()) {
            reflect.Field[] v0_2 = com.yunke.helper.util.WechatUI.getDeclaredFields();
            int v1 = v0_2.length;
            int v2 = 0;
            while (v2 < v1) {
                this.y(v0_2[v2], p5, p6);
                v2++;
            }
            java.util.Iterator v5_2 = ((java.util.HashMap) this.g.get(Integer.valueOf(p6)));
            if (v5_2 != null) {
                java.util.Iterator v5_4 = v5_2.keySet().iterator();
                while (v5_4.hasNext()) {
                    v5_4.next();
                }
            }
        }
        return;
    }

    public void A(String p3)
    {
        this.b = 0;
        this.a = System.currentTimeMillis();
        this.d = p3;
        if (com.yunke.helper.a0.n().p() != null) {
            com.yunke.helper.a0.n().p().y(p3);
        }
        return;
    }

    public void B(String p3)
    {
        this.b = 0;
        this.a = System.currentTimeMillis();
        this.d = p3;
        return;
    }

    public void C(String p3)
    {
        this.c.post(new com.yunke.helper.action.d(this, p3));
        return;
    }

    public String i()
    {
        java.util.Objects.toString(Thread.currentThread());
        android.os.Looper.getMainLooper().getThread().getId();
        Thread.currentThread().getId();
        android.os.Looper.getMainLooper().getThread().getId();
        String v0_5 = com.yunke.helper.action.WechatCurrentActivity.f();
        if (!com.yunke.helper.action.WechatCurrentActivity.p(v0_5)) {
            java.util.Iterator v1_2 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
            if (v1_2 != null) {
                java.util.Map$Entry v2_2 = this.e.entrySet().iterator();
                while (v2_2.hasNext()) {
                    boolean v3_9 = ((java.util.Map$Entry) v2_2.next());
                    if (android.text.TextUtils.equals(((CharSequence) v3_9.getValue()), com.yunke.helper.accessibility.n.g0(v1_2))) {
                        return ((String) v3_9.getKey());
                    }
                }
            }
            if (com.yunke.helper.task.TaskId.get().mCurrentId >= 0) {
                java.util.Iterator v1_7 = ((java.util.HashMap) this.g.get(Integer.valueOf(com.yunke.helper.task.TaskId.get().mCurrentId)));
                if (v1_7 != null) {
                    java.util.Iterator v1_9 = v1_7.entrySet().iterator();
                    while (v1_9.hasNext()) {
                        java.util.Map$Entry v2_11 = ((java.util.Map$Entry) v1_9.next());
                        v2_11.getKey();
                        if (((com.yunke.helper.condition.Condition) v2_11.getValue()).c()) {
                            return ((String) v2_11.getKey());
                        }
                    }
                }
                java.util.Iterator v1_12 = this.f.entrySet().iterator();
                while (v1_12.hasNext()) {
                    java.util.Map$Entry v2_9 = ((java.util.Map$Entry) v1_12.next());
                    if (((com.yunke.helper.condition.Condition) v2_9.getValue()).c()) {
                        return ((String) v2_9.getKey());
                    }
                }
            }
            if (!com.yunke.helper.action.WechatCurrentActivity.r()) {
                return 0;
            }
        }
        return v0_5;
    }

    public void k(java.util.List p3, int p4)
    {
        if (p3 != null) {
            try {
                if (this.g.get(Integer.valueOf(p4)) != null) {
                    return;
                } else {
                    this.z(this.c(p3), p4);
                    return;
                }
            } catch (java.util.Set v3_2) {
                v3_2.getMessage();
            }
        }
        return;
    }

    public java.util.HashMap l()
    {
        return this.g;
    }

    public long n()
    {
        return this.a;
    }

    public void o()
    {
        reflect.Field[] v0_1 = com.yunke.helper.util.WechatUI.getDeclaredFields();
        int v1 = v0_1.length;
        int v2 = 0;
        while (v2 < v1) {
            this.b(v0_1[v2]);
            v2++;
        }
        return;
    }

    public boolean u()
    {
        return this.b;
    }

    public boolean v()
    {
        if (!com.yunke.helper.action.WechatCurrentActivity.p(com.yunke.helper.action.WechatCurrentActivity.f())) {
            int v0_7 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ACTIVITY_TITLE_BAR_TITLE);
            if (v0_7 != 0) {
                boolean v2_2 = this.e.entrySet().iterator();
                while (v2_2.hasNext()) {
                    if (android.text.TextUtils.equals(((CharSequence) ((java.util.Map$Entry) v2_2.next()).getValue()), com.yunke.helper.accessibility.n.g0(v0_7))) {
                        return 1;
                    }
                }
            }
            int v0_3 = this.f.entrySet().iterator();
            while (v0_3.hasNext()) {
                if (((com.yunke.helper.condition.Condition) ((java.util.Map$Entry) v0_3.next()).getValue()).c()) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }
}
