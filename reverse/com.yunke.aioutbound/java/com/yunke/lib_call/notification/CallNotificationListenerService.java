package com.yunke.lib_call.notification;
public final class CallNotificationListenerService extends android.service.notification.NotificationListenerService {

    public CallNotificationListenerService()
    {
        return;
    }

    public final void onNotificationPosted(android.service.notification.StatusBarNotification p9)
    {
        if (p9 != null) {
            String v8_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if ((v8_0.isNormalAppMode()) && (!v8_0.isTutuMode())) {
                String v8_11 = p9.getPackageName();
                if (v8_11 != null) {
                    v40 v0_1 = ((Iterable) q60.a);
                    if ((!(v0_1 instanceof java.util.Collection)) || (!((java.util.Collection) v0_1).isEmpty())) {
                        v40 v0_13 = v0_1.iterator();
                        while (v0_13.hasNext()) {
                            if (kotlin.text.StringsKt.o(v8_11, ((String) v0_13.next()))) {
                                v40 v0_2;
                                v40 v0_19 = p9.getNotification();
                                if (v0_19 != null) {
                                    int v4_5;
                                    boolean v2_10 = v0_19.extras;
                                    String v3_8 = new java.util.LinkedHashSet();
                                    if (!v2_10) {
                                        v4_5 = 0;
                                    } else {
                                        v4_5 = v2_10.getCharSequence("android.title");
                                    }
                                    int v4_7;
                                    w40.a(v3_8, v4_5);
                                    if (!v2_10) {
                                        v4_7 = 0;
                                    } else {
                                        v4_7 = v2_10.getCharSequence("android.title.big");
                                    }
                                    int v4_9;
                                    w40.a(v3_8, v4_7);
                                    if (!v2_10) {
                                        v4_9 = 0;
                                    } else {
                                        v4_9 = v2_10.getCharSequence("android.text");
                                    }
                                    int v4_11;
                                    w40.a(v3_8, v4_9);
                                    if (!v2_10) {
                                        v4_11 = 0;
                                    } else {
                                        v4_11 = v2_10.getCharSequence("android.subText");
                                    }
                                    int v4_13;
                                    w40.a(v3_8, v4_11);
                                    if (!v2_10) {
                                        v4_13 = 0;
                                    } else {
                                        v4_13 = v2_10.getCharSequence("android.infoText");
                                    }
                                    int v4_15;
                                    w40.a(v3_8, v4_13);
                                    if (!v2_10) {
                                        v4_15 = 0;
                                    } else {
                                        v4_15 = v2_10.getCharSequence("android.bigText");
                                    }
                                    boolean v2_11;
                                    w40.a(v3_8, v4_15);
                                    if (!v2_10) {
                                        v2_11 = 0;
                                    } else {
                                        v2_11 = v2_10.getCharSequence("android.summaryText");
                                    }
                                    String v3_2;
                                    w40.a(v3_8, v2_11);
                                    w40.a(v3_8, v0_19.tickerText);
                                    v40 v0_21 = kotlin.collections.CollectionsKt.toList(v3_8);
                                    boolean v2_14 = kotlin.collections.CollectionsKt.o(((Iterable) v0_21), " ", 0, 0, 0, 62);
                                    int v4_0 = 0;
                                    String v3_11 = kotlin.text.Regex.find$default(w40.a, v2_14, 0, 2, 0);
                                    if (v3_11 == null) {
                                        boolean v2_0 = kotlin.text.Regex.find$default(w40.b, v2_14, 0, 2, 0);
                                        if (v2_0) {
                                            boolean v2_1 = v2_0.getValue();
                                            if (v2_1) {
                                                v3_2 = kotlin.text.StringsKt.P(kotlin.text.StringsKt.P(v2_1, " ", ""), "-", "");
                                                String v5_1 = kotlin.text.StringsKt.P(v3_2, "+", "");
                                                boolean v6_1 = v5_1.length();
                                                if ((6 > v6_1) || (v6_1 >= 16)) {
                                                    v3_2 = 0;
                                                    v0_2 = new v40(v3_2, ((String) kotlin.collections.CollectionsKt.firstOrNull(v0_21)), v0_21);
                                                    boolean v2_8 = v0_2.a;
                                                    String v3_6 = v0_2.b;
                                                    v40 v0_4 = v0_2.c;
                                                    String v8_1 = ec4.h("onNotificationPosted pkg=", p9.getId(), v8_11, " id=", " phone=");
                                                    qq0.x(v8_1, v2_8, " label=", v3_6, " texts=");
                                                    v8_1.append(v0_4);
                                                    com.yunke.lib_common.util.LogUtil.w("CallNotifListener", v8_1.toString());
                                                    String v8_3 = hy.a;
                                                    if ((v2_8) && (v2_8.length() != 0)) {
                                                        if ((v8_3 != r60.c) && (v8_3 != r60.d)) {
                                                            p70.t(v2_8);
                                                            hy.k(v2_8);
                                                            return;
                                                        } else {
                                                            if ((p70.j != com.yunke.module_api.bean.CallTypeEnum.CALL_IN) || (p70.i().length() != 0)) {
                                                                break;
                                                            }
                                                            v40 v0_12 = new StringBuilder("补回填来电号码: ");
                                                            v0_12.append(v2_8);
                                                            v0_12.append(" (status=");
                                                            v0_12.append(v8_3);
                                                            v0_12.append(")");
                                                            com.yunke.lib_common.util.LogUtil.w("CallNotifListener", v0_12.toString());
                                                            p70.t(v2_8);
                                                            return;
                                                        }
                                                    } else {
                                                        String v8_6 = g2.M();
                                                        v40 v0_17 = tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()).getAllowIncomingDuringTask();
                                                        boolean v2_9 = ay.d();
                                                        if ((v8_6 == null) || ((v0_17 != null) || (v2_9))) {
                                                            if (!ay.d()) {
                                                                break;
                                                            }
                                                            com.yunke.lib_common.util.LogUtil.w("CallNotifListener", "通知无号码且处于双向外呼回拨期待窗口，交由回拨链路处理");
                                                            break;
                                                        } else {
                                                            com.yunke.lib_common.util.LogUtil.w("CallNotifListener", "通知无号码，但间隙内不允许接听，按拒接处理");
                                                            hy.k(0);
                                                            return;
                                                        }
                                                    }
                                                }
                                                while (v4_0 < v5_1.length()) {
                                                    if (Character.isDigit(v5_1.charAt(v4_0))) {
                                                        v4_0++;
                                                    }
                                                }
                                                if (!kotlin.text.StringsKt.Y(v3_2, "+")) {
                                                    v3_2 = v5_1;
                                                }
                                            }
                                        }
                                    } else {
                                        String v3_0 = v3_11.getGroupValues();
                                        if (v3_0 == null) {
                                        } else {
                                            v3_2 = ((String) kotlin.collections.CollectionsKt.getOrNull(v3_0, 1));
                                            if (v3_2 == null) {
                                            }
                                        }
                                    }
                                } else {
                                    v0_2 = new v40(0, 0, kotlin.collections.CollectionsKt.emptyList());
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public final void onNotificationRemoved(android.service.notification.StatusBarNotification p1)
    {
        return;
    }
}
