package com.yunke.rpa.business.scripts.douyin;
public final class h implements n3.c {
    public final long a;
    public final String b;
    public final java.util.List c;
    public final kotlin.c d;
    public long e;
    public String f;
    public String g;
    public long h;

    public h(long p30, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "liveTaskId");
        com.yunke.rpa.business.scripts.douyin.h v0_1 = ;
v0_1.a = p30;
        v0_1.b = p32;
        String v3 = "com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity";
        String v5 = "com.bytedance.android.livesdk.widget.LiveBottomSheetDialog";
        String v7 = "com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMessageDialog";
        String v9 = "com.bytedance.android.live.room.discovery.AnchorPerfMonitorDialogNew";
        String v11 = "com.bytedance.android.livesdk.widget.LiveLoadingDialog";
        String v13 = "com.bytedance.android.livesdk.gift.platform.business.effect.giftview.a.a";
        String v15 = "com.bytedance.ies.bullet.container.popup.ui.draggable.DraggableDialog";
        String v17 = "com.ss.android.ugc.aweme.main.MainActivity";
        String v19 = "com.ss.android.ugc.aweme.splash.SplashActivityVip";
        String v21 = "com.android.ttcjpaysdk";
        String v23 = "com.bytedance.android.livesdk.chatroom.viewmodule.toolbar";
        String v25 = "com.bytedance.android.live.liveinteract.setting";
        v0_1.c = kotlin.collections.o.m(new String[] {"com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AnchorToolbarButtonMoreDialog", "com.bytedance.android.livesdk.chatroom.ui.ar"}));
        v0_1.d = kotlin.d.a(com.yunke.rpa.business.scripts.douyin.DyListener$dyErrorHandler$2.INSTANCE);
        v0_1.f = "";
        v0_1.g = "";
        return;
    }

    public final void a(android.accessibilityservice.AccessibilityService p17, android.view.accessibility.AccessibilityEvent p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
        int v5_0 = 1;
        if (p18.getEventType() != 32) {
            if (p18.getEventType() != 4096) {
                p18.getEventType();
                return;
            } else {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p18.getClassName(), "androidx.recyclerview.widget.RecyclerView")) {
                    kotlinx.coroutines.m0 v2_8;
                    if (com.yunke.rpa.business.websocket.k.d.c != 2) {
                        v2_8 = 0;
                    } else {
                        v2_8 = 1;
                    }
                    if ((v2_8 == null) && ((com.yunke.api.live.d.a.a()) && (p18.getSource() != null))) {
                        kotlinx.coroutines.m0 v2_31;
                        kotlinx.coroutines.m0 v2_27 = this.g;
                        if ((v2_27 == null) || (kotlin.text.t.t(v2_27, "Dialog", 0, 2, 0) != 1)) {
                            v2_31 = 0;
                        } else {
                            v2_31 = 1;
                        }
                        if (v2_31 == null) {
                            com.yunke.rpa.business.scripts.douyin.b v0_37 = this.g;
                            if ((v0_37 == null) || (kotlin.text.t.t(v0_37, "DialogV2", 0, 2, 0) != 1)) {
                                v5_0 = 0;
                            }
                            if (v5_0 == 0) {
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DyListener$onAccessibilityEvent$4(p18, 0), 3, 0);
                            }
                        }
                    }
                }
            }
        } else {
            if ((p18.getEventTime() - this.e) < 1000) {
                String v4_42;
                boolean v3_52 = this.f;
                String v4_41 = p18.getClassName();
                if (v4_41 == null) {
                    v4_42 = 0;
                } else {
                    v4_42 = v4_41.toString();
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_52, v4_42)) {
                    return;
                }
            }
            boolean v3_57;
            this.e = p18.getEventTime();
            boolean v3_56 = p18.getClassName();
            if (!v3_56) {
                v3_57 = 0;
            } else {
                v3_57 = v3_56.toString();
            }
            this.f = v3_57;
            if ((kotlin.jvm.internal.Intrinsics.areEqual(p18.getClassName(), "com.android.launcher.Launcher")) && ((System.currentTimeMillis() - this.h) > 10000)) {
                this.h = System.currentTimeMillis();
                ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue()).getClass();
                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundBackToLauncher$1(0), 3, 0);
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(p18.getPackageName(), com.yunke.rpa.business.scripts.douyin.m.r())) {
                if (p18.isFullScreen()) {
                    boolean v3_13;
                    boolean v3_12 = p18.getClassName();
                    if (!v3_12) {
                        v3_13 = 0;
                    } else {
                        v3_13 = v3_12.toString();
                    }
                    this.g = v3_13;
                } else {
                    boolean v3_10 = p18.getClassName();
                    if ((!v3_10) || (kotlin.text.StringsKt__StringsKt.F0(v3_10, "android.", 0, 2, 0) != 1)) {
                    }
                }
                String v4_5;
                boolean v3_14 = p18.getClassName();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.ss.android.ugc.aweme.live.LiveBroadcastActivity")) {
                    v4_5 = kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.ss.android.ugc.aweme.live.TransparentLiveBroadcastActivity");
                } else {
                    v4_5 = 1;
                }
                if (v4_5 == null) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.android.annie.dialog.NoMarginSheetBaseDialog")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.android.anniex.container.popup.SheetBaseDialog")) {
                                String v4_15;
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.bdturing.BdTuringVerifyActivity")) {
                                    v4_15 = kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.bdturing.BdTuringQaSmsVerifyActivity");
                                } else {
                                    v4_15 = 1;
                                }
                                if (v4_15 == null) {
                                    String v4_19;
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.bdturing.livedetect.TuringLiveDetectActivity")) {
                                        v4_19 = kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.bdturing.livedetect.TuringLiveDetectGuideActivity");
                                    } else {
                                        v4_19 = 1;
                                    }
                                    if (v4_19 == null) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "com.bytedance.android.livesdk.widget.LiveDialog")) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_14, "android.app.Dialog")) {
                                                boolean v3_18 = this.c.iterator();
                                                while (v3_18.hasNext()) {
                                                    kotlinx.coroutines.m0 v9_7;
                                                    String v4_24 = v3_18.next();
                                                    kotlinx.coroutines.m0 v9_5 = ((String) v4_24);
                                                    int v10_1 = p18.getClassName();
                                                    if (v10_1 == 0) {
                                                        v9_7 = 0;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_1);
                                                        if (kotlin.text.StringsKt__StringsKt.K(v10_1, v9_5, 0, 2, 0) != 1) {
                                                        } else {
                                                            v9_7 = 1;
                                                        }
                                                    }
                                                    if (v9_7 != null) {
                                                    }
                                                    if ((v4_24 == null) && (!kotlin.collections.CollectionsKt___CollectionsKt.T(this.c, p18.getClassName()))) {
                                                        boolean v3_24;
                                                        boolean v3_21 = p18.getClassName();
                                                        if ((!v3_21) || (kotlin.text.StringsKt__StringsKt.F0(v3_21, "android.widget.", 0, 2, 0) != 1)) {
                                                            v3_24 = 0;
                                                        } else {
                                                            v3_24 = 1;
                                                        }
                                                        if (!v3_24) {
                                                            boolean v3_27;
                                                            boolean v3_25 = p18.getClassName();
                                                            if ((!v3_25) || (kotlin.text.StringsKt__StringsKt.F0(v3_25, "android.view.View", 0, 2, 0) != 1)) {
                                                                v3_27 = 0;
                                                            } else {
                                                                v3_27 = 1;
                                                            }
                                                            if (!v3_27) {
                                                                boolean v3_30;
                                                                boolean v3_28 = p18.getClassName();
                                                                if ((!v3_28) || (kotlin.text.StringsKt__StringsKt.F0(v3_28, "com.bytedance.android.livesdk.widget", 0, 2, 0) != 1)) {
                                                                    v3_30 = 0;
                                                                } else {
                                                                    v3_30 = 1;
                                                                }
                                                                if (!v3_30) {
                                                                    boolean v3_31 = p18.getClassName();
                                                                    if ((!v3_31) || (kotlin.text.StringsKt__StringsKt.F0(v3_31, "com.bytedance.android.live.broadcast.dialog", 0, 2, 0) != 1)) {
                                                                        v5_0 = 0;
                                                                    }
                                                                    if (v5_0 == 0) {
                                                                        com.yunke.rpa.business.scripts.douyin.b v0_3 = ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue());
                                                                        v0_3.getClass();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                                                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundUnknownPage$1(p18, v0_3, 0), 3, 0);
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                v4_24 = 0;
                                            } else {
                                                com.yunke.rpa.business.scripts.douyin.b v0_6 = ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue());
                                                v0_6.getClass();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                                                try {
                                                    kotlinx.coroutines.m0 v1_2 = p18.getText().toString();
                                                    com.yunke.rpa.business.scripts.douyin.b v0_7 = v0_6.a;
                                                } catch (com.yunke.rpa.business.scripts.douyin.b v0_11) {
                                                    timber.log.Timber.a.s(v0_11);
                                                }
                                                if ((v0_7 == null) || (!v0_7.isEmpty())) {
                                                    com.yunke.rpa.business.scripts.douyin.b v0_8 = v0_7.iterator();
                                                    while (v0_8.hasNext()) {
                                                        if (kotlin.text.StringsKt__StringsKt.K(v1_2, ((String) v0_8.next()), 0, 2, 0)) {
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                }
                                                if (kotlin.text.StringsKt__StringsKt.K(v1_2, "房间被封禁", 0, 2, 0)) {
                                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundAndroidDialog$2(0), 3, 0);
                                                    return;
                                                }
                                            }
                                        } else {
                                            ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue()).getClass();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                                            try {
                                                com.yunke.rpa.business.scripts.douyin.b v0_18 = kotlin.text.StringsKt__StringsKt.m0(kotlin.text.StringsKt__StringsKt.o0(p18.getText().toString(), "["), "]");
                                            } catch (com.yunke.rpa.business.scripts.douyin.b v0_19) {
                                                timber.log.Timber.a.s(v0_19);
                                            }
                                            if ((!kotlin.text.StringsKt__StringsKt.K(v0_18, "关播提示", 0, 2, 0)) && ((!kotlin.text.StringsKt__StringsKt.K(v0_18, "确定要结束试播吗？", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v0_18, "确定要结束直播", 0, 2, 0)))) {
                                                if (!kotlin.text.StringsKt__StringsKt.K(v0_18, "确定结束直播", 0, 2, 0)) {
                                                    kotlinx.coroutines.m0 v1_6;
                                                    kotlinx.coroutines.m0 v1_5 = p18.getClassName();
                                                    if (v1_5 == null) {
                                                        v1_6 = 0;
                                                    } else {
                                                        v1_6 = v1_5.toString();
                                                    }
                                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$uploadUnknownPage$1(v0_18, v1_6, 0), 3, 0);
                                                    return;
                                                } else {
                                                }
                                            }
                                        }
                                    } else {
                                        ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue()).getClass();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleTuringLiveDetectGuide$1(0), 3, 0);
                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleTuringLiveDetectGuide$2(0), 3, 0);
                                        return;
                                    }
                                } else {
                                    ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue()).getClass();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleBdTuringLiveDetectGuide$1(0), 3, 0);
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onHandleBdTuringLiveDetectGuide$2(0), 3, 0);
                                    return;
                                }
                            } else {
                                boolean v3_43 = ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue());
                                v3_43.getClass();
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundNoMarginSheetBaseDialog$1(v3_43, 0), 3, 0);
                                ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue()).getClass();
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundSheetBaseDialog$1(0), 3, 0);
                                return;
                            }
                        } else {
                            com.yunke.rpa.business.scripts.douyin.b v0_33 = ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue());
                            v0_33.getClass();
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundNoMarginSheetBaseDialog$1(v0_33, 0), 3, 0);
                            return;
                        }
                    } else {
                        com.yunke.rpa.business.scripts.douyin.b v0_36 = ((com.yunke.rpa.business.scripts.douyin.b) this.d.getValue());
                        v0_36.getClass();
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "event");
                        kotlinx.coroutines.m0 v1_12 = p18.getText().toString();
                        if ((v1_12.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_12, "[]"))) {
                            boolean v3_45 = "变现违规提醒";
                            if (!kotlin.text.t.F(v1_12, "[违规通知,", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "多次未挂载组件的情况下进行商品/服务宣传或售卖将被断播", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "宣传中存在需证明的信息，请在内容中展示相关证明材料，如 地理认证标识、专利、销量排名等, 多次资质&证书信息缺失将被断播", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "将被断播", 0, 2, 0)) {
                                            if ((!kotlin.text.StringsKt__StringsKt.K(v1_12, "多次直播间中长时间无互动或互动单一重复将被断播", 0, 2, 0)) && (!kotlin.text.StringsKt__StringsKt.K(v1_12, "为了保障用户更好的观看体验，请根据用户评论、直播间主题等内容积极给予用户反馈", 0, 2, 0))) {
                                                if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "播放内容包含录制素材", 0, 2, 0)) {
                                                    if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "讲解回放功能说明", 0, 2, 0)) {
                                                        if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "准备好正式开播了吗", 0, 2, 0)) {
                                                            if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "关播提示", 0, 2, 0)) {
                                                                if (!kotlin.text.t.F(v1_12, "可邀请好友进入直播间", 0, 2, 0)) {
                                                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$4(v0_36, v1_12, 0), 3, 0);
                                                                    return;
                                                                } else {
                                                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$3(v0_36, 0), 3, 0);
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$2(v0_36, 0), 3, 0);
                                                            return;
                                                        }
                                                    } else {
                                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRoomCenterDialog$1(v0_36, 0), 3, 0);
                                                        return;
                                                    }
                                                } else {
                                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundRecordVideoTips$1(v0_36, v1_12, 0), 3, 0);
                                                    return;
                                                }
                                            } else {
                                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$onFoundInteractionTips$1(v0_36, v1_12, 0), 3, 0);
                                                return;
                                            }
                                        } else {
                                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1(v0_36, "断播提醒", v1_12, 0), 3, 0);
                                            return;
                                        }
                                    } else {
                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1(v0_36, "资质证明提醒", v1_12, 0), 3, 0);
                                        return;
                                    }
                                } else {
                                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1(v0_36, "变现违规提醒", v1_12, 0), 3, 0);
                                    return;
                                }
                            } else {
                                int v5_8 = new Object[0];
                                timber.log.Timber.a.r("违规通知", v5_8);
                                if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "多次未挂载组件的情况下进行商品/服务宣传或售卖将被断播", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt__StringsKt.K(v1_12, "存在录播的行为", 0, 2, 0)) {
                                        v3_45 = "";
                                    } else {
                                        v3_45 = "录播违规提醒";
                                    }
                                }
                                kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DYErrorHandler$handleViolation$1(v0_36, v3_45, v1_12, 0), 3, 0);
                                return;
                            }
                        }
                    }
                } else {
                    com.yunke.rpa.business.scripts.f.c(new com.yunke.rpa.business.scripts.douyin.DyListener$onAccessibilityEvent$1(this));
                    if (com.yunke.api.live.d.a.a()) {
                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.scripts.douyin.DyListener$onAccessibilityEvent$2(p18, 0), 3, 0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final boolean b()
    {
        return 0;
    }
}
