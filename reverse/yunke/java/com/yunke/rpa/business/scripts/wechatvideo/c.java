package com.yunke.rpa.business.scripts.wechatvideo;
public final class c implements n3.c {
    public static final java.util.List k;
    public final long a;
    public final String b;
    public long c;
    public long d;
    public String e;
    public long f;
    public String g;
    public final kotlin.c h;
    public final kotlin.c i;
    public final Runnable j;

    static c()
    {
        com.yunke.rpa.business.scripts.wechatvideo.c.k = kotlin.collections.o.m(new String[] {"com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorWithoutAffinityUI", "com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorAffinityUI"}));
        return;
    }

    public c(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        this.e = "";
        this.g = "";
        this.h = kotlin.d.a(com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$mainHandler$2.INSTANCE);
        this.i = kotlin.d.a(new com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$errorHandler$2(this));
        this.j = new com.yunke.rpa.business.scripts.wechatvideo.b(this);
        return;
    }

    public static final void c(com.yunke.rpa.business.scripts.wechatvideo.c p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$checkLiveStopTask$1$1(p1));
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p10, android.view.accessibility.AccessibilityEvent p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "event");
        if (p11.getEventType() != 2048) {
            if (p11.getEventType() != 4096) {
                if (p11.getEventType() == 32) {
                    if ((p11.getEventTime() - this.d) < 500) {
                        long v0_10;
                        long v10_15 = this.e;
                        long v0_9 = p11.getClassName();
                        if (v0_9 == 0) {
                            v0_10 = 0;
                        } else {
                            v0_10 = v0_9.toString();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v10_15, v0_10)) {
                            return;
                        }
                    }
                    long v10_18;
                    this.d = p11.getEventTime();
                    long v10_17 = p11.getClassName();
                    if (v10_17 == 0) {
                        v10_18 = 0;
                    } else {
                        v10_18 = v10_17.toString();
                    }
                    this.e = v10_18;
                    if (kotlin.collections.CollectionsKt___CollectionsKt.T(com.yunke.rpa.business.scripts.wechatvideo.c.k, v10_18)) {
                        ((android.os.Handler) this.h.getValue()).removeCallbacks(this.j);
                        ((android.os.Handler) this.h.getValue()).postDelayed(this.j, 2000);
                    }
                    long v10_28;
                    long v10_27 = p11.getText();
                    if (v10_27 == 0) {
                        v10_28 = 0;
                    } else {
                        v10_28 = v10_27.toString();
                    }
                    long v0_16 = p11.getClassName();
                    if ((v0_16 == 0) || (kotlin.text.StringsKt__StringsKt.F0(v0_16, "com.tencent.mm.ui.widget.dialog", 0, 2, 0) != 1)) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "com.android.launcher.Launcher")) {
                            ((com.yunke.rpa.business.scripts.wechatvideo.e) this.i.getValue()).getClass();
                            if ((v10_28 != 0) && ((v10_28.length() != 0) && ((kotlin.text.StringsKt__StringsKt.K(v10_28, "真人出镜", 0, 2, 0)) || (kotlin.text.StringsKt__StringsKt.K(v10_28, "口述以下内容", 0, 2, 0))))) {
                                com.yunke.rpa.business.scripts.wechatvideo.e v9_3 = ((com.yunke.rpa.business.scripts.wechatvideo.e) this.i.getValue());
                                v9_3.getClass();
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundShowDialog$1(v9_3, v10_28, 0), 3, 0);
                            }
                        } else {
                            if ((System.currentTimeMillis() - this.c) > 15000) {
                                this.c = System.currentTimeMillis();
                                com.yunke.rpa.business.scripts.wechatvideo.e v9_6 = ((com.yunke.rpa.business.scripts.wechatvideo.e) this.i.getValue());
                                v9_6.getClass();
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundBackToLauncher$1(v9_6, 0), 3, 0);
                                return;
                            }
                        }
                    } else {
                        com.yunke.rpa.business.scripts.wechatvideo.e v9_9 = ((com.yunke.rpa.business.scripts.wechatvideo.e) this.i.getValue());
                        v9_9.getClass();
                        if (v10_28 != 0) {
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundShowDialog$1(v9_9, v10_28, 0), 3, 0);
                            return;
                        }
                    }
                }
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "androidx.recyclerview.widget.RecyclerView")) {
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$onAccessibilityEvent$3(0), 3, 0);
                    return;
                }
            }
        } else {
            if ((p11.getEventTime() - this.f) < 800) {
                long v0_6;
                long v10_8 = this.g;
                long v0_5 = p11.getClassName();
                if (v0_5 == 0) {
                    v0_6 = 0;
                } else {
                    v0_6 = v0_5.toString();
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v10_8, v0_6)) {
                    return;
                }
            }
            long v10_11;
            this.f = p11.getEventTime();
            long v10_10 = p11.getClassName();
            if (v10_10 == 0) {
                v10_11 = 0;
            } else {
                v10_11 = v10_10.toString();
            }
            this.g = v10_11;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "androidx.recyclerview.widget.RecyclerView")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p11.getClassName(), "android.widget.FrameLayout")) {
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$onAccessibilityEvent$2(0), 3, 0);
                    return;
                }
            } else {
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WeChatVideoListener$onAccessibilityEvent$1(0), 3, 0);
                return;
            }
        }
        return;
    }

    public final boolean b()
    {
        return 1;
    }
}
