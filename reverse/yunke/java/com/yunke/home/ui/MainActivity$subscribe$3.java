package com.yunke.home.ui;
final class MainActivity$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.MainActivity this$0;

    public MainActivity$subscribe$3(com.yunke.home.ui.MainActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        String v1 = 0;
        if (!(p4 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, com.android.lib.base.data.a.a)) {
                if (!(p4 instanceof p.a)) {
                    if ((p4 instanceof p.c)) {
                        com.yunke.home.ui.MainActivity.w(this.this$0, 0);
                        com.yunke.home.ui.MainActivity v3_3 = com.yunke.home.ui.MainActivity.q(this.this$0);
                        if (v3_3 != null) {
                            v3_3.p();
                        }
                    }
                } else {
                    com.yunke.home.ui.MainActivity v4_6 = ((com.yunke.home.model.response.VersionInfo) ((p.a) p4).c());
                    if (com.yunke.home.ui.MainActivity.q(this.this$0) != null) {
                        boolean v0_4 = com.yunke.home.ui.MainActivity.q(this.this$0);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                        if ((v0_4.B()) && (com.yunke.home.ui.MainActivity.r(this.this$0) != null)) {
                            boolean v0_10 = com.yunke.home.ui.MainActivity.r(this.this$0);
                            if ((v0_10) && (v0_10.getVersionCode() == v4_6.getVersionCode())) {
                                boolean v0_15;
                                boolean v0_13 = com.yunke.home.ui.MainActivity.r(this.this$0);
                                if (!v0_13) {
                                    v0_15 = 0;
                                } else {
                                    v0_15 = v0_13.getVersion();
                                }
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_15, v4_6.getVersion())) {
                                    boolean v0_18 = com.yunke.home.ui.MainActivity.r(this.this$0);
                                    if ((v0_18) && (v0_18.getForceUpgrade() == v4_6.getForceUpgrade())) {
                                        boolean v0_23;
                                        boolean v0_21 = com.yunke.home.ui.MainActivity.r(this.this$0);
                                        if (!v0_21) {
                                            v0_23 = 0;
                                        } else {
                                            v0_23 = v0_21.getUrl();
                                        }
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_23, v4_6.getUrl())) {
                                            boolean v0_26 = com.yunke.home.ui.MainActivity.r(this.this$0);
                                            if (v0_26) {
                                                v1 = v0_26.getDescription();
                                            }
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1, v4_6.getDescription())) {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    com.yunke.home.ui.MainActivity.w(this.this$0, v4_6);
                    boolean v0_31 = com.yunke.home.ui.MainActivity.q(this.this$0);
                    if (v0_31) {
                        v0_31.p();
                    }
                    com.yunke.home.ui.MainActivity.y(this.this$0, v4_6);
                    return;
                }
            }
            return;
        } else {
            com.yunke.home.ui.MainActivity v4_2 = com.yunke.home.ui.MainActivity.q(this.this$0);
            if (v4_2 != null) {
                v4_2.p();
            }
            com.yunke.home.ui.MainActivity.w(this.this$0, 0);
            return;
        }
    }
}
