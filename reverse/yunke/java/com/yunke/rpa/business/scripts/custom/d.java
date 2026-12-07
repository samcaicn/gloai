package com.yunke.rpa.business.scripts.custom;
public final class d implements n3.c {
    public final String a;
    public final j4.q b;
    public String c;
    public long d;

    public d(String p2, j4.q p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onFoundInLivePageCallback");
        this.a = p2;
        this.b = p3;
        this.c = "";
        return;
    }

    public static final Object c(com.yunke.rpa.business.scripts.custom.d p10, com.yunke.api.live.model.LivePlatform p11, String p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$checkMetaInLivePage$1 v0_1;
        p10.getClass();
        if (!(p13 instanceof com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$checkMetaInLivePage$1)) {
            v0_1 = new com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$checkMetaInLivePage$1(p10, p13);
        } else {
            v0_1 = ((com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$checkMetaInLivePage$1) p13);
            int v1_5 = ((com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$checkMetaInLivePage$1) p13).label;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$checkMetaInLivePage$1) p13).label = (v1_5 - -2147483648);
            }
        }
        int v11_33;
        int v11_1;
        int v11_43;
        Boolean v10_1 = v0_1.result;
        Object v13_1 = kotlin.coroutines.intrinsics.a.e();
        int v6 = 0;
        switch (v0_1.label) {
            case 0:
                kotlin.e.b(v10_1);
                switch (com.yunke.rpa.business.scripts.custom.c.a[p11.ordinal()]) {
                    case 1:
                        Boolean v10_80 = com.yunke.rpa.util.By.a.s(p12).I(kotlin.collections.o.m(new String[] {"直播已结束", "试播已结束"})));
                        v0_1.L$0 = p12;
                        v0_1.label = 1;
                        v10_1 = v10_80.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                Boolean v10_83 = com.yunke.rpa.util.By.a.s(p12).F("开始视频直播");
                                v0_1.L$0 = p12;
                                v0_1.label = 2;
                                v10_1 = v10_83.v(500, v0_1);
                                if (v10_1 != v13_1) {
                                    v11_43 = p12;
                                    if (v10_1 == null) {
                                        Boolean v10_87 = com.yunke.rpa.util.By.a.s(v11_43).g("android.widget.ImageView").i("关闭");
                                        v0_1.L$0 = v11_43;
                                        v0_1.label = 3;
                                        v10_1 = v10_87.v(800, v0_1);
                                        if (v10_1 != v13_1) {
                                            if (v10_1 == null) {
                                                Boolean v10_90 = com.yunke.rpa.util.By.a.s(v11_43).j("在线观众");
                                                v0_1.L$0 = v11_43;
                                                v0_1.label = 4;
                                                v10_1 = v10_90.v(500, v0_1);
                                                if (v10_1 != v13_1) {
                                                    if (v10_1 == null) {
                                                        Boolean v10_93 = com.yunke.rpa.util.By.a.s(v11_43).F("试播中");
                                                        v0_1.L$0 = 0;
                                                        v0_1.label = 5;
                                                        v10_1 = v10_93.v(500, v0_1);
                                                        if (v10_1 != v13_1) {
                                                            if (v10_1 == null) {
                                                                return d4.a.a(1);
                                                            } else {
                                                                return d4.a.a(1);
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return d4.a.a(1);
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return d4.a.a(1);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return d4.a.a(0);
                                    }
                                } else {
                                }
                            } else {
                                return d4.a.a(0);
                            }
                        } else {
                        }
                    case 2:
                        Boolean v10_75 = com.yunke.rpa.util.By.a.s(p12).F("直播已结束");
                        v0_1.label = 12;
                        v10_1 = v10_75.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                return d4.a.a(1);
                            } else {
                                return d4.a.a(0);
                            }
                        } else {
                        }
                    case 3:
                        Boolean v10_70 = com.yunke.rpa.util.By.a.s(p12).F("直播已结束");
                        v0_1.label = 13;
                        v10_1 = v10_70.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                return d4.a.a(1);
                            } else {
                                return d4.a.a(0);
                            }
                        } else {
                        }
                    case 4:
                        Boolean v10_57 = com.yunke.rpa.util.By.a.s(p12).i("关闭直播按钮");
                        v0_1.L$0 = p12;
                        v0_1.label = 7;
                        v10_1 = v10_57.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                Boolean v10_60 = com.yunke.rpa.util.By.a.s(p12).i("开始直播按钮");
                                v0_1.L$0 = p12;
                                v0_1.label = 8;
                                v10_1 = v10_60.v(1000, v0_1);
                                if (v10_1 != v13_1) {
                                    v11_33 = p12;
                                    if (v10_1 == null) {
                                        Boolean v10_63 = com.yunke.rpa.util.By.a.s(v11_33).F("直播已结束");
                                        v0_1.L$0 = 0;
                                        v0_1.label = 9;
                                        v10_1 = v10_63.v(1000, v0_1);
                                        if (v10_1 != v13_1) {
                                            if (v10_1 == null) {
                                                return d4.a.a(1);
                                            } else {
                                                return d4.a.a(0);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return d4.a.a(0);
                                    }
                                } else {
                                }
                            } else {
                                return d4.a.a(1);
                            }
                        } else {
                        }
                    case 5:
                        Boolean v10_48 = com.yunke.rpa.util.By.a.s(p12).F("直播已结束");
                        v0_1.L$0 = p12;
                        v0_1.label = 10;
                        v10_1 = v10_48.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                Boolean v10_51 = com.yunke.rpa.util.By.a.s(p12).G("在线");
                                v0_1.L$0 = 0;
                                v0_1.label = 11;
                                v10_1 = v10_51.v(2000, v0_1);
                                if (v10_1 != v13_1) {
                                    if (v10_1 == null) {
                                        return d4.a.a(0);
                                    } else {
                                        return d4.a.a(1);
                                    }
                                } else {
                                }
                            } else {
                                return d4.a.a(0);
                            }
                        } else {
                        }
                    case 6:
                        Boolean v10_43 = com.yunke.rpa.util.By.a.s(p12).y("com.taobao.live4anchor:id/tv_end_live2");
                        v0_1.label = 14;
                        v10_1 = v10_43.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                return d4.a.a(0);
                            } else {
                                return d4.a.a(1);
                            }
                        } else {
                        }
                    case 7:
                        Boolean v10_39 = com.yunke.rpa.util.By.a.s(p12).K("美团直播ID:").c(0, 200, ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), 500);
                        v0_1.label = 6;
                        v10_1 = v10_39.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 != null) {
                                v6 = 1;
                            }
                            return d4.a.a(v6);
                        } else {
                        }
                    case 8:
                        Boolean v10_33 = com.yunke.rpa.util.By.a.s(p12).A("id/iv_page_close");
                        v0_1.label = 15;
                        v10_1 = v10_33.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                return d4.a.a(0);
                            } else {
                                return d4.a.a(1);
                            }
                        } else {
                        }
                    case 9:
                        Boolean v10_28 = com.yunke.rpa.util.By.a.s(p12).A("id/anchor_room_end");
                        v0_1.label = 16;
                        v10_1 = v10_28.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                return d4.a.a(0);
                            } else {
                                return d4.a.a(1);
                            }
                        } else {
                        }
                    case 10:
                        Boolean v10_17 = com.yunke.base.YKAppContext.Companion;
                        Boolean v10_23 = com.yunke.rpa.util.By.a.s(p12).I(kotlin.collections.o.o(new String[] {v10_17.getContext().getResources().getString(com.yunke.live.R$string.tk_end_now), v10_17.getContext().getResources().getString(com.yunke.live.R$string.tk_end_now_en)})));
                        v0_1.label = 17;
                        v10_1 = v10_23.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 != null) {
                                return d4.a.a(0);
                            } else {
                                return d4.a.a(1);
                            }
                        } else {
                        }
                    case 11:
                        Boolean v10_107 = com.yunke.rpa.util.By.a.s(p12).G("Your live broadcast has ended");
                        v0_1.L$0 = p12;
                        v0_1.label = 18;
                        v10_1 = v10_107.v(1000, v0_1);
                        if (v10_1 != v13_1) {
                            if (v10_1 == null) {
                                Boolean v10_110 = com.yunke.rpa.util.By.a.s(p12).i("Comments will appear here.");
                                v0_1.L$0 = p12;
                                v0_1.label = 19;
                                v10_1 = v10_110.v(1000, v0_1);
                                if (v10_1 != v13_1) {
                                    v11_1 = p12;
                                    if (v10_1 == null) {
                                        Boolean v10_5 = com.yunke.rpa.util.By.a.s(v11_1).g("android.widget.Button").i("Finish");
                                        v0_1.L$0 = v11_1;
                                        v0_1.label = 20;
                                        v10_1 = v10_5.v(1000, v0_1);
                                        if (v10_1 != v13_1) {
                                            if (v10_1 == null) {
                                                Boolean v10_8 = com.yunke.rpa.util.By.a.s(v11_1).F("LIVE");
                                                v0_1.L$0 = v11_1;
                                                v0_1.label = 21;
                                                v10_1 = v10_8.v(1000, v0_1);
                                                if (v10_1 != v13_1) {
                                                    if (v10_1 == null) {
                                                        return d4.a.a(0);
                                                    } else {
                                                        Boolean v10_11 = com.yunke.rpa.util.By.a.s(v11_1).i("Mute Microphone button");
                                                        v0_1.L$0 = 0;
                                                        v0_1.label = 22;
                                                        v10_1 = v10_11.v(500, v0_1);
                                                        if (v10_1 != v13_1) {
                                                            if (v10_1 == null) {
                                                                return d4.a.a(0);
                                                            } else {
                                                                return d4.a.a(1);
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return d4.a.a(1);
                                            }
                                        } else {
                                        }
                                    } else {
                                        return d4.a.a(1);
                                    }
                                } else {
                                }
                            } else {
                                return d4.a.a(0);
                            }
                        } else {
                        }
                    default:
                        return d4.a.a(1);
                }
            case 1:
                p12 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 2:
                v11_43 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 3:
                v11_43 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 4:
                v11_43 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 5:
                kotlin.e.b(v10_1);
                break;
            case 6:
                kotlin.e.b(v10_1);
                break;
            case 7:
                p12 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 8:
                v11_33 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 9:
                kotlin.e.b(v10_1);
                break;
            case 10:
                p12 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 11:
                kotlin.e.b(v10_1);
                break;
            case 12:
                kotlin.e.b(v10_1);
                break;
            case 13:
                kotlin.e.b(v10_1);
                break;
            case 14:
                kotlin.e.b(v10_1);
                break;
            case 15:
                kotlin.e.b(v10_1);
                break;
            case 16:
                kotlin.e.b(v10_1);
                break;
            case 17:
                kotlin.e.b(v10_1);
                break;
            case 18:
                p12 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 19:
                v11_1 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 20:
                v11_1 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 21:
                v11_1 = ((String) v0_1.L$0);
                kotlin.e.b(v10_1);
                break;
            case 22:
                kotlin.e.b(v10_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v13_1;
    }

    public final void a(android.accessibilityservice.AccessibilityService p7, android.view.accessibility.AccessibilityEvent p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "event");
        if (p8.getEventType() == 32) {
            if ((p8.getEventTime() - this.d) < 500) {
                boolean v2_5;
                kotlin.l v7_3 = this.c;
                boolean v2_4 = p8.getPackageName();
                if (!v2_4) {
                    v2_5 = 0;
                } else {
                    v2_5 = v2_4.toString();
                }
                String v3_12;
                String v3_11 = p8.getClassName();
                if (v3_11 == null) {
                    v3_12 = 0;
                } else {
                    v3_12 = v3_11.toString();
                }
                String v4_15 = new StringBuilder();
                v4_15.append(v2_5);
                v4_15.append("/");
                v4_15.append(v3_12);
                if (kotlin.jvm.internal.Intrinsics.areEqual(v7_3, v4_15.toString())) {
                    return;
                }
            }
            kotlin.l v7_9;
            this.d = p8.getEventTime();
            kotlin.l v7_8 = p8.getPackageName();
            if (v7_8 == null) {
                v7_9 = 0;
            } else {
                v7_9 = v7_8.toString();
            }
            boolean v2_9;
            boolean v2_8 = p8.getClassName();
            if (!v2_8) {
                v2_9 = 0;
            } else {
                v2_9 = v2_8.toString();
            }
            kotlin.l v7_15;
            String v3_14 = new StringBuilder();
            v3_14.append(v7_9);
            v3_14.append("/");
            v3_14.append(v2_9);
            this.c = v3_14.toString();
            kotlin.l v7_13 = timber.log.Timber.a.v("custom");
            boolean v0_16 = this.c;
            boolean v2_10 = p8.isFullScreen();
            String v3_16 = new StringBuilder();
            v3_16.append("event:");
            v3_16.append(v0_16);
            v3_16.append(", isFullScreen:");
            v3_16.append(v2_10);
            boolean v2_3 = 0;
            String v3_17 = new Object[0];
            v7_13.k(v3_16.toString(), v3_17);
            kotlin.l v7_14 = p8.getPackageName();
            boolean v0_19 = "";
            if (v7_14 == null) {
                v7_15 = "";
            } else {
                v7_15 = v7_14.toString();
                if (v7_15 == null) {
                }
            }
            String v3_18 = p8.getClassName();
            if (v3_18 != null) {
                String v3_19 = v3_18.toString();
                if (v3_19 != null) {
                    v0_19 = v3_19;
                }
            }
            if ((p8.isFullScreen()) || (!kotlin.text.t.F(v0_19, "android.view.", 0, 2, 0))) {
                Boolean v8_3 = this.a;
                if ((v8_3 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v7_15, v8_3))) {
                    kotlin.l v7_1;
                    Boolean v8_5 = com.yunke.api.live.model.LivePlatformKt.packageToLivePlatform(v7_15);
                    if (v8_5 == null) {
                        v7_1 = 0;
                    } else {
                        switch (com.yunke.rpa.business.scripts.custom.c.a[v8_5.ordinal()]) {
                            case 1:
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.live.LiveBroadcastActivity")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.live.TransparentLiveBroadcastActivity"))) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                            case 2:
                                if (!kotlin.text.t.t(v0_19, "LivePushActivity", 0, 2, 0)) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 3:
                                v2_3 = kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.xingin.alpha.emcee.AlphaEmceeActivity");
                                break;
                            case 4:
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorWithoutAffinityUI")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorAffinityUI"))) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 5:
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.xunmeng.pinduoduo.activity.NewPageActivity")) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 6:
                                if (!kotlin.text.t.F(v0_19, "com.taobao.live4anchor.TBLiveActivity", 0, 2, 0)) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 7:
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.dianping.live.live.mrn.MLiveMRNActivity")) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 8:
                                if (!com.yunke.rpa.business.scripts.shopee.d.d.contains(v0_19)) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 9:
                                if (!com.yunke.rpa.business.scripts.lazada.c.a.contains(v0_19)) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 10:
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.live.LiveBroadcastActivity")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.live.LiveBroadcastSceneWrapperActivity")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.adaptation.saa.SAAActivity")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.adaptation.saa.SAASceneWrapperActivity")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.ss.android.ugc.aweme.main.MainActivity")) && (!kotlin.text.t.F(v0_19, "com.ss.android.ugc.aweme.adaptation.saa.SAA", 0, 2, 0))))))) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            case 11:
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_19, "com.facebook.inspiration.activity.InspirationCameraActivity")) {
                                } else {
                                    this.d(v8_5, v7_15);
                                }
                                break;
                            default:
                        }
                        if (!v2_3) {
                            this.b.invoke(Boolean.FALSE, 0, 0);
                            v7_1 = kotlin.l.a;
                        } else {
                            this.b.invoke(Boolean.TRUE, v8_5, v7_15);
                            return;
                        }
                    }
                    if (v7_1 == null) {
                        this.b.invoke(Boolean.FALSE, 0, 0);
                    }
                }
            }
        }
        return;
    }

    public final boolean b()
    {
        return n3.c$a.a(this);
    }

    public final void d(com.yunke.api.live.model.LivePlatform p7, String p8)
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.custom.CustomLivePlatformListener$startTimerCheck$1(this, p7, p8, 0), 3, 0);
        return;
    }
}
