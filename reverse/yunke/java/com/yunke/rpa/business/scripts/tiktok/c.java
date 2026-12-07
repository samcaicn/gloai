package com.yunke.rpa.business.scripts.tiktok;
public final class c implements n3.c {
    public final long a;
    public final String b;
    public String c;

    public c(long p2, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        this.a = p2;
        this.b = p4;
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p13, android.view.accessibility.AccessibilityEvent p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "event");
        String v5 = 0;
        if (p14.getEventType() != 32) {
            if (p14.getEventType() != 4096) {
                if ((p14.getEventType() == 2048) && ((com.yunke.api.live.d.a.a()) && (kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), "android.widget.TextView")))) {
                    Throwable v12_11 = p14.getSource();
                    if (v12_11 != null) {
                        timber.log.Timber$a v13_17 = v12_11.getViewIdResourceName();
                        Throwable v0_3 = new StringBuilder();
                        v0_3.append(com.yunke.rpa.business.scripts.tiktok.b.a);
                        v0_3.append(":id/text");
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v13_17, v0_3.toString())) {
                            try {
                                Throwable v12_12 = v12_11.getText();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_12);
                            } catch (Throwable v0_6) {
                                timber.log.Timber.a.s(v0_6);
                            }
                            if (v12_12.length() > 0) {
                                Throwable v12_13 = v12_12.toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v12_13, "content");
                                try {
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.tiktok.TikTokScript$onEnter$1$1(v12_13, 0), 3, 0);
                                    return;
                                } catch (Throwable v0_5) {
                                    timber.log.Timber.a.s(v0_5);
                                }
                            }
                        }
                    }
                }
            } else {
                if (((kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), "androidx.recyclerview.widget.RecyclerView")) && ((p14.getSource() != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(this.c, "com.ss.android.ugc.aweme.live.LiveBroadcastActivity")) || ((kotlin.jvm.internal.Intrinsics.areEqual(this.c, "com.ss.android.ugc.aweme.live.LiveBroadcastSceneWrapperActivity")) || ((kotlin.jvm.internal.Intrinsics.areEqual(this.c, "com.ss.android.ugc.aweme.adaptation.saa.SAAActivity")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.c, "com.ss.android.ugc.aweme.adaptation.saa.SAASceneWrapperActivity"))))))) && (com.yunke.api.live.d.a.a())) {
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$3(p14, 0), 3, 0);
                    return;
                }
            }
        } else {
            timber.log.Timber$a v13_1 = p14.getClassName();
            if (v13_1 != null) {
                v5 = v13_1.toString();
            }
            this.c = v5;
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), "com.ss.android.ugc.aweme.live.LiveBroadcastActivity")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), "com.ss.android.ugc.aweme.live.LiveBroadcastSceneWrapperActivity")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), "com.ss.android.ugc.aweme.adaptation.saa.SAAActivity")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), "com.ss.android.ugc.aweme.adaptation.saa.SAASceneWrapperActivity"))))) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p14.getClassName(), com.yunke.rpa.business.scripts.tiktok.b.a)) {
                    com.yunke.rpa.business.scripts.f.c(com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$2.INSTANCE);
                    return;
                }
            } else {
                com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$1(this));
                return;
            }
        }
        return;
    }

    public final boolean b()
    {
        return com.yunke.api.live.d.a.a();
    }
}
