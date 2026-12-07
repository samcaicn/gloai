package com.yunke.helper.accessibility.screenstate;
public final class ScreenStateDelegate implements com.yunke.rpa.accessibilty.AccessibilityDelegate {
    public static final com.yunke.helper.accessibility.screenstate.ScreenStateDelegate$Companion d = None;
    public static final int e = 0;
    private static final String f = "com.android.systemui";
    private static final String g = "com.tencent.mm";
    private static final String h = "android.inputmethodservice.SoftInputWindow";
    private static final kotlinx.coroutines.flow.MutableSharedFlow i;
    private static final kotlinx.coroutines.flow.SharedFlow j;
    private final java.util.Set a;
    private final String b;
    private String c;

    static ScreenStateDelegate()
    {
        com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.d = new com.yunke.helper.accessibility.screenstate.ScreenStateDelegate$Companion(0);
        com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.e = 8;
        kotlinx.coroutines.flow.SharedFlow v0_1 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(0, 32, kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST, 1, 0);
        com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.i = v0_1;
        com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.j = kotlinx.coroutines.flow.FlowKt.asSharedFlow(v0_1);
        return;
    }

    public ScreenStateDelegate()
    {
        return;
    }

    public static final synthetic kotlinx.coroutines.flow.SharedFlow c()
    {
        return com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.j;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableSharedFlow d()
    {
        return com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.i;
    }

    private final boolean e(android.accessibilityservice.AccessibilityService p3, String p4, String p5)
    {
        int v0_1 = 1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "android.inputmethodservice.SoftInputWindow")) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p4, p3.getPackageName())) && (!kotlin.jvm.internal.Intrinsics.areEqual(p4, "com.tencent.mm"))) {
                boolean v3_5;
                boolean v3_1 = p3.getWindows();
                if (!v3_1) {
                    v0_1 = 0;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "windows");
                    if (!v3_1.isEmpty()) {
                        boolean v3_2 = v3_1.iterator();
                        while (v3_2.hasNext()) {
                            if (((android.view.accessibility.AccessibilityWindowInfo) v3_2.next()).getType() == 2) {
                            }
                        }
                    } else {
                    }
                }
                v3_5 = kotlin.Result.constructor-impl(Boolean.valueOf(v0_1));
                if (kotlin.Result.isFailure-impl(v3_5)) {
                    v3_5 = Boolean.FALSE;
                }
                return ((Boolean) v3_5).booleanValue();
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public void a(android.accessibilityservice.AccessibilityService p7, android.view.accessibility.AccessibilityEvent p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "event");
        if (p8.getEventType() == 32) {
            String v0_4 = p8.getPackageName();
            if (v0_4 != null) {
                String v0_1 = v0_4.toString();
                if (v0_1 != null) {
                    com.yunke.helper.accessibility.screenstate.ScreenStateEvent$KeyboardShown v8_2;
                    com.yunke.helper.accessibility.screenstate.ScreenStateEvent$KeyboardShown v8_1 = p8.getClassName();
                    if (v8_1 == null) {
                        v8_2 = 0;
                    } else {
                        v8_2 = v8_1.toString();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "com.android.systemui")) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, p7.getPackageName())) {
                            int v2_4;
                            if (v8_2 != null) {
                                v2_4 = v8_2;
                            } else {
                                v2_4 = "";
                            }
                            if (!kotlin.text.StringsKt.endsWith$default(v2_4, "Activity", 0, 2, 0)) {
                                return;
                            }
                        }
                        if (!this.e(p7, v0_1, v8_2)) {
                            kotlinx.coroutines.flow.MutableSharedFlow v7_3 = new StringBuilder();
                            v7_3.append(v0_1);
                            v7_3.append("|");
                            v7_3.append(v8_2);
                            kotlinx.coroutines.flow.MutableSharedFlow v7_4 = v7_3.toString();
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_4, this.c)) {
                                this.c = v7_4;
                                kotlinx.coroutines.flow.MutableSharedFlow v7_6 = new StringBuilder();
                                v7_6.append("AssistReply [Screen] [CHANGED] pkg=");
                                v7_6.append(v0_1);
                                v7_6.append(" class=");
                                v7_6.append(v8_2);
                                com.yunke.util.j.d(v7_6.toString());
                                com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.i.tryEmit(new com.yunke.helper.accessibility.screenstate.ScreenStateEvent$Changed(v0_1, v8_2));
                            }
                        } else {
                            com.yunke.util.j.d("AssistReply [Screen] [KEYBOARD_SHOWN]");
                            com.yunke.helper.accessibility.screenstate.ScreenStateDelegate.i.tryEmit(com.yunke.helper.accessibility.screenstate.ScreenStateEvent$KeyboardShown.b);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public java.util.Set b()
    {
        return this.a;
    }

    public String getPackageName()
    {
        return this.b;
    }
}
