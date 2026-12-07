package com.yunke.lib_call.accessibility;
public final class CallAccessibilityService extends android.accessibilityservice.AccessibilityService {
    public static volatile com.yunke.lib_call.accessibility.CallAccessibilityService o;
    public static volatile String p;
    public p60 a;
    public boolean b;
    public String c;
    public long d;
    public final long e;
    public long f;
    public final android.os.Handler g;
    public final g4 h;
    public int i;
    public long j;
    public final long k;
    public final int l;
    public final long m;
    public String n;

    public CallAccessibilityService()
    {
        this.a = p60.a;
        this.e = 300;
        this.g = new android.os.Handler(android.os.Looper.getMainLooper());
        this.h = new g4(this, 14);
        this.k = 500;
        this.l = 4;
        this.m = 2000;
        return;
    }

    public static boolean b(android.view.accessibility.AccessibilityNodeInfo p6, boolean p7)
    {
        if (!p6.isClickable()) {
            android.view.accessibility.AccessibilityNodeInfo v6_1 = p6.getParent();
            int v4 = 0;
            while ((v6_1 != null) && (v4 < 5)) {
                if (!v6_1.isClickable()) {
                    v6_1 = v6_1.getParent();
                    v4++;
                } else {
                    android.view.accessibility.AccessibilityNodeInfo v6_2 = v6_1.performAction(16);
                    StringBuilder v0_2 = new StringBuilder("点击免提按钮父节点(depth=");
                    v0_2.append(v4);
                    v0_2.append("): clicked=");
                    v0_2.append(v6_2);
                    v0_2.append(", enable=");
                    ec4.v(v0_2, p7, "CallAccessibilityService");
                    return v6_2;
                }
            }
            return 0;
        } else {
            android.view.accessibility.AccessibilityNodeInfo v6_3 = p6.performAction(16);
            ec4.q("点击免提按钮: clicked=", v6_3, ", enable=", p7, "CallAccessibilityService");
            return v6_3;
        }
    }

    public static Boolean c(String p2)
    {
        if ((p2) && (p2.length() != 0)) {
            if ((!kotlin.text.StringsKt.q(p2, "已开启")) && ((!kotlin.text.StringsKt.q(p2, "已打开")) && ((!kotlin.text.StringsKt.q(p2, "enabled")) && ((!kotlin.text.StringsKt.o(p2, "on")) || (!kotlin.text.StringsKt.o(p2, "speaker")))))) {
                if ((kotlin.text.StringsKt.q(p2, "已关闭")) || ((kotlin.text.StringsKt.q(p2, "未开启")) || ((kotlin.text.StringsKt.q(p2, "disabled")) || ((kotlin.text.StringsKt.o(p2, "off")) && (kotlin.text.StringsKt.o(p2, "speaker")))))) {
                    return Boolean.FALSE;
                }
            } else {
                return Boolean.TRUE;
            }
        }
        return 0;
    }

    public final void a()
    {
        android.view.accessibility.AccessibilityNodeInfo v2 = this.getRootInActiveWindow();
        if (v2 != null) {
            p60 v3 = q60.b(v2);
            if (this.c == null) {
                String v4_0 = q60.c(v2);
                this.c = v4_0;
                if (v4_0 != null) {
                    com.yunke.lib_call.accessibility.CallAccessibilityService.p = v4_0;
                    String v4_1 = this.c;
                    StringBuilder v5_1 = new StringBuilder("保存电话号码供挂断检测使用: ");
                    v5_1.append(v4_1);
                    com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", v5_1.toString());
                }
            }
            if (v3 != this.a) {
                this.f(v3);
            }
            v2.recycle();
            return;
        } else {
            return;
        }
    }

    public final boolean d(android.view.accessibility.AccessibilityNodeInfo p10, boolean p11)
    {
        int v0 = 0;
        if (p10 != null) {
            int v1_0 = kotlin.collections.CollectionsKt.listOf(new String[] {"免提", "扬声器", "Speaker", "speaker"})).iterator();
            while (v1_0.hasNext()) {
                String v2_3 = p10.findAccessibilityNodeInfosByText(((String) v1_0.next()));
                StringBuilder v3_1 = ((java.util.Collection) v2_3);
                if ((v3_1 != null) && (!v3_1.isEmpty())) {
                    String v2_4 = v2_3.iterator();
                    if (v2_4.hasNext()) {
                        int v1_3;
                        String v10_4 = ((android.view.accessibility.AccessibilityNodeInfo) v2_4.next());
                        int v1_2 = v10_4.getContentDescription();
                        if (v1_2 == 0) {
                            v1_3 = 0;
                        } else {
                            v1_3 = v1_2.toString();
                        }
                        String v2_6 = v10_4.getViewIdResourceName();
                        StringBuilder v3_5 = v10_4.getText();
                        String v4_0 = v10_4.isChecked();
                        String v5_0 = v10_4.isSelected();
                        boolean v6 = v10_4.isClickable();
                        StringBuilder v7_1 = new StringBuilder("找到免提按钮: text=");
                        v7_1.append(v3_5);
                        v7_1.append(", desc=");
                        v7_1.append(v1_3);
                        v7_1.append(", resourceId=");
                        qq0.y(v7_1, v2_6, ", isChecked=", v4_0, ", isSelected=");
                        v7_1.append(v5_0);
                        v7_1.append(", clickable=");
                        v7_1.append(v6);
                        com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", v7_1.toString());
                        if ((v2_6 != null) && (v2_6.length() != 0)) {
                            this.n = v2_6;
                            boolean v9_4 = new android.graphics.Rect;
                            v9_4();
                            v10_4.getBoundsInScreen(v9_4);
                            StringBuilder v3_13 = new StringBuilder("缓存免提按钮: resourceId=");
                            v3_13.append(v2_6);
                            v3_13.append(", bounds=");
                            v3_13.append(v9_4);
                            com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", v3_13.toString());
                        }
                        boolean v9_6 = com.yunke.lib_call.accessibility.CallAccessibilityService.c(v1_3);
                        if (!v9_6) {
                            if ((v10_4.isChecked()) || (v10_4.isSelected())) {
                                v0 = 1;
                            }
                        } else {
                            v0 = v9_6.booleanValue();
                        }
                        if (v0 != p11) {
                            return com.yunke.lib_call.accessibility.CallAccessibilityService.b(v10_4, p11);
                        } else {
                            boolean v9_2 = new StringBuilder;
                            v9_2("免提已经是目标状态(");
                            v9_2.append(p11);
                            v9_2.append(")，跳过点击");
                            com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", v9_2.toString());
                            return 1;
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final boolean e(boolean p4)
    {
        String v0_0 = this.getWindows();
        if (v0_0 != null) {
            String v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                Boolean v1_1 = ((android.view.accessibility.AccessibilityWindowInfo) v0_1.next()).getRoot();
                if (v1_1 != null) {
                    boolean v2_1;
                    boolean v2_0 = v1_1.getPackageName();
                    if (!v2_0) {
                        v2_1 = "";
                    } else {
                        v2_1 = v2_0.toString();
                        if (!v2_1) {
                        }
                    }
                    if (q60.d(v2_1)) {
                        boolean v2_3 = this.n;
                        v2_3.getClass();
                        Boolean v1_2 = v1_1.findAccessibilityNodeInfosByViewId(v2_3);
                        boolean v2_5 = ((java.util.Collection) v1_2);
                        if ((v2_5) && (!v2_5.isEmpty())) {
                            Boolean v1_3 = v1_2.iterator();
                            if (v1_3.hasNext()) {
                                String v0_3;
                                int v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_3.next());
                                String v0_2 = v3_2.getContentDescription();
                                if (v0_2 == null) {
                                    v0_3 = 0;
                                } else {
                                    v0_3 = v0_2.toString();
                                }
                                String v0_4 = com.yunke.lib_call.accessibility.CallAccessibilityService.c(v0_3);
                                if ((v0_4 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, Boolean.valueOf(p4)))) {
                                    return com.yunke.lib_call.accessibility.CallAccessibilityService.b(v3_2, p4);
                                } else {
                                    int v3_4 = new StringBuilder;
                                    v3_4("缓存命中: 免提已经是目标状态(");
                                    v3_4.append(p4);
                                    v3_4.append(")，跳过");
                                    com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", v3_4.toString());
                                    return 1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final void f(p60 p19)
    {
        String v1_0 = this;
        StringBuilder v6_7 = System.currentTimeMillis();
        long v8_4 = (v6_7 - this.d);
        if (v8_4 >= this.e) {
            this.d = v6_7;
            long v10_1 = this.a;
            try {
                String v0_17 = this.getSystemService("phone");
                v0_17.getClass();
                String v0_19 = ((android.telephony.TelephonyManager) v0_17).getCallState();
            } catch (String v0_20) {
                long v16_1 = 0;
                v0_20.printStackTrace();
                if (v10_1 == p60.d) {
                    String v0_24 = p60.b;
                    if (p19 == v0_24) {
                        String v2_2 = this.f;
                        StringBuilder v6_0 = (v6_7 - v2_2);
                        if ((v6_0 >= 3000) || (v2_2 <= v16_1)) {
                            if (v8_4 <= 2000) {
                                ec4.l(v8_4, "忽略无效的状态变化: CONNECTED -> DIALING（挂断中的瞬态，间隔 ", "ms）", "CallAccessibilityService");
                                return;
                            } else {
                                ec4.l(v8_4, "CONNECTED -> DIALING 但间隔 ", "ms，判定为新通话", "CallAccessibilityService");
                                this.a = v0_24;
                                this.c = 0;
                                this.b = 1;
                                com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", "检测到去电拨号（新通话）: null");
                                hy.n(this.c);
                                return;
                            }
                        } else {
                            ec4.l(v6_0, "忽略 CONNECTED -> DIALING：距最近挂断仅 ", "ms（UI 残留）", "CallAccessibilityService");
                            return;
                        }
                    }
                }
                this.a = p19;
                String v0_25 = this.c;
                StringBuilder v6_6 = new StringBuilder("通话状态变化: ");
                v6_6.append(v10_1);
                v6_6.append(" -> ");
                v6_6.append(p19);
                v6_6.append(", 号码: ");
                v6_6.append(v0_25);
                com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", v6_6.toString());
                String v0_27 = p19.ordinal();
                if (v0_27 != null) {
                    if (v0_27 == 1) {
                        if ((v10_1 != p60.a) && (v10_1 != p60.e)) {
                            String v0_31 = new StringBuilder("忽略非法的 DIALING 状态变化（从 ");
                            v0_31.append(v10_1);
                            v0_31.append("）");
                            com.yunke.lib_common.util.LogUtil.w("CallAccessibilityService", v0_31.toString());
                            return;
                        } else {
                            qq0.r("检测到去电拨号: ", this.c, "CallAccessibilityService");
                            hy.n(this.c);
                            return;
                        }
                    } else {
                        if (v0_27 == 2) {
                            com.yunke.lib_common.util.LogUtil.w("CallAccessibilityService", "检测到 RINGING 状态，但不处理（由 PhoneStateListener 负责）");
                            return;
                        } else {
                            if (v0_27 == 3) {
                                qq0.r("检测到通话接通: ", this.c, "CallAccessibilityService");
                                hy.b(this, this.c);
                                return;
                            } else {
                                if (v0_27 != 4) {
                                    wq1.q();
                                    return;
                                }
                            }
                        }
                    }
                }
                String v0_38 = p60.b;
                if (v10_1 != v0_38) {
                    com.yunke.lib_common.util.LogUtil.w("CallAccessibilityService", "检测到 IDLE/DISCONNECTED 状态，重置内部状态（挂断广播由 PhoneStateListener 负责）");
                    this.f = System.currentTimeMillis();
                    this.a = p60.a;
                    this.c = 0;
                    this.b = 0;
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallAccessibilityService", "忽略 DIALING -> IDLE 状态变化（可能是 UI 刷新）");
                    this.a = v0_38;
                    return;
                }
            }
            if ((v0_19 == 1) || ((v0_19 == 2) || ((p19 != p60.b) && (p19 != p60.d)))) {
                v16_1 = 0;
            } else {
                if ((v6_7 - this.j) >= this.m) {
                    String v0_9;
                    this.j = v6_7;
                    long v8_2 = this.f;
                    if (v8_2 <= 0) {
                        v0_9 = "未知";
                    } else {
                        StringBuilder v6_1 = (v6_7 - v8_2);
                        String v0_11 = new StringBuilder();
                        v0_11.append(v6_1);
                        v0_11.append("ms");
                        v0_9 = v0_11.toString();
                    }
                    StringBuilder v6_4 = new StringBuilder("忽略界面残留: ");
                    v6_4.append(v10_1);
                    v6_4.append(" -> ");
                    v6_4.append(p19);
                    v6_4.append("，系统电话已空闲，不上报去电/接通（距最近挂断 ");
                    s12.y(v6_4, v0_9, "）", "CallAccessibilityService");
                }
                if (v10_1 == p60.a) {
                    this.c = 0;
                    com.yunke.lib_call.accessibility.CallAccessibilityService.p = 0;
                }
                this.i = this.l;
                this.g.removeCallbacks(this.h);
                v1_0.g.postDelayed(v1_0.h, this.k);
                return;
            }
        } else {
            return;
        }
    }

    public final void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent p3)
    {
        String v0_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if ((v0_0.isNormalAppMode()) && ((!v0_0.isTutuMode()) && (p3))) {
            String v0_5 = p3.getPackageName();
            if (v0_5 != null) {
                String v0_1 = v0_5.toString();
                if (v0_1 != null) {
                    boolean v3_1 = p3.getEventType();
                    if (q60.d(v0_1)) {
                        System.currentTimeMillis();
                        if (v3_1 == 32) {
                            com.yunke.lib_common.util.LogUtil.w("CallAccessibilityService", "InCallUI 窗口状态变化: ".concat(v0_1));
                            this.b = 1;
                            this.a();
                        } else {
                            if ((v3_1 == 2048) && (this.b)) {
                                this.a();
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final void onCreate()
    {
        super.onCreate();
        com.yunke.lib_call.accessibility.CallAccessibilityService.o = this;
        com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", "无障碍服务已创建");
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        this.g.removeCallbacks(this.h);
        com.yunke.lib_call.accessibility.CallAccessibilityService.o = 0;
        com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", "无障碍服务已销毁");
        return;
    }

    public final void onInterrupt()
    {
        com.yunke.lib_common.util.LogUtil.w("CallAccessibilityService", "无障碍服务被中断");
        return;
    }

    public final void onServiceConnected()
    {
        super.onServiceConnected();
        com.yunke.lib_common.util.LogUtil.i("CallAccessibilityService", "无障碍服务已连接");
        return;
    }
}
