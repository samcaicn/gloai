package com.yunke.rpa.business.scripts.xhs;
public final class c implements n3.c {
    public final long a;
    public final String b;
    public long c;
    public String d;
    public String e;
    public long f;
    public String g;
    public long h;
    public final kotlin.c i;

    public c(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        this.d = "";
        this.e = "";
        this.g = "";
        this.i = kotlin.d.a(new com.yunke.rpa.business.scripts.xhs.XHSListener$errorHandler$2(this));
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p10, android.view.accessibility.AccessibilityEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "event");
        if (p11.getEventType() != 4096) {
            if (p11.getEventType() != 32) {
                if (p11.getEventType() == 2048) {
                    if ((p11.getEventTime() - this.f) < 500) {
                        String v0_9;
                        CharSequence v10_23 = this.g;
                        String v0_8 = p11.getClassName();
                        if (v0_8 == null) {
                            v0_9 = 0;
                        } else {
                            v0_9 = v0_8.toString();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v10_23, v0_9)) {
                            return;
                        }
                    }
                    CharSequence v10_26;
                    this.f = p11.getEventTime();
                    CharSequence v10_25 = p11.getClassName();
                    if (v10_25 == null) {
                        v10_26 = 0;
                    } else {
                        v10_26 = v10_25.toString();
                    }
                    this.g = v10_26;
                    if ((com.yunke.api.live.d.a.a()) && ((kotlin.jvm.internal.Intrinsics.areEqual(this.e, "com.xingin.alpha.emcee.AlphaEmceeActivity")) && ((kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "androidx.recyclerview.widget.RecyclerView")) && (p11.getSource() != null)))) {
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.xhs.XHSListener$onAccessibilityEvent$3(p11, 0), 3, 0);
                    }
                }
            } else {
                if ((p11.getEventTime() - this.c) < 500) {
                    String v0_14;
                    CharSequence v10_32 = this.d;
                    String v0_13 = p11.getClassName();
                    if (v0_13 == null) {
                        v0_14 = 0;
                    } else {
                        v0_14 = v0_13.toString();
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v10_32, v0_14)) {
                        return;
                    }
                }
                CharSequence v10_35;
                this.c = p11.getEventTime();
                CharSequence v10_34 = p11.getClassName();
                if (v10_34 == null) {
                    v10_35 = 0;
                } else {
                    v10_35 = v10_34.toString();
                }
                this.d = v10_35;
                String v0_3 = 1;
                if (p11.isFullScreen()) {
                    CharSequence v10_5;
                    CharSequence v10_4 = p11.getClassName();
                    if (v10_4 == null) {
                        v10_5 = 0;
                    } else {
                        v10_5 = v10_4.toString();
                    }
                    this.e = v10_5;
                } else {
                    CharSequence v10_1 = p11.getClassName();
                    if ((v10_1 == null) || (kotlin.text.StringsKt__StringsKt.F0(v10_1, "android.", 0, 2, 0) != 1)) {
                    }
                }
                CharSequence v10_6 = p11.getClassName();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_6, "com.xingin.alpha.end.endpage.EmceeEndLiveActivity")) {
                    v0_3 = kotlin.jvm.internal.Intrinsics.areEqual(v10_6, "com.xingin.reactnative.ui.XhsReactActivity");
                }
                if (v0_3 == null) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v10_6, "com.xingin.alpha.emcee.guide.AlphaEmceeWarningDialog")) {
                        com.yunke.rpa.business.scripts.xhs.a v9_3 = ((com.yunke.rpa.business.scripts.xhs.a) this.i.getValue());
                        CharSequence v10_8 = p11.getSource();
                        v9_3.getClass();
                        if (v10_8 != null) {
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.xhs.XHSErrorHandler$onFoundAlphaEmceeWarningDialog$1(v9_3, v10_8.getText(), 0), 3, 0);
                            return;
                        }
                    }
                } else {
                    com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.xhs.XHSListener$onAccessibilityEvent$2(this));
                    return;
                }
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "androidx.recyclerview.widget.RecyclerView")) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "com.android.launcher.Launcher")) && ((System.currentTimeMillis() - this.h) > 10000)) {
                    this.h = System.currentTimeMillis();
                    com.yunke.rpa.business.scripts.xhs.a v9_6 = ((com.yunke.rpa.business.scripts.xhs.a) this.i.getValue());
                    v9_6.getClass();
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.xhs.XHSErrorHandler$onFoundBackToLauncher$1(v9_6, 0), 3, 0);
                    return;
                }
            } else {
                if ((p11.getSource() != null) && (com.yunke.api.live.d.a.a())) {
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.xhs.XHSListener$onAccessibilityEvent$1(p11, 0), 3, 0);
                    return;
                }
            }
        }
        return;
    }

    public final boolean b()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "com.xingin.alpha.emcee.AlphaEmceeActivity")) {
            return 0;
        } else {
            return 1;
        }
    }
}
