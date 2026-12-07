package com.yunke.rpa.business.scripts.xhs;
final class XHSListener$onAccessibilityEvent$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.rpa.business.scripts.xhs.c this$0;

    public XHSListener$onAccessibilityEvent$2(com.yunke.rpa.business.scripts.xhs.c p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        int v0_4 = this.this$0;
        timber.log.Timber$a v2_1 = v0_4.a;
        kotlinx.coroutines.m0 v4_1 = v0_4.b;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v4_1, "liveTaskId");
        if (!com.yunke.rpa.business.scripts.xhs.f.j) {
            try {
                int v0_10 = com.yunke.rpa.util.By.a;
                com.yunke.rpa.model.db.EndLiveEntity v1_2 = v0_10.x("封面曝光").s(5000);
            } catch (int v0_3) {
                timber.log.Timber.a.e(v0_3);
                return;
            }
            if (v1_2 != null) {
                com.yunke.rpa.model.db.EndLiveEntity v1_4 = v1_2.parent();
                if (v1_4 != null) {
                    com.yunke.rpa.model.db.EndLiveEntity v1_5 = v1_4.parent();
                    if (v1_5 != null) {
                        com.yunke.rpa.model.db.EndLiveEntity v1_6 = v1_5.parent();
                        if (v1_6 != null) {
                            int v0_7 = v1_6.find(v0_10.a("DFS").g("android.widget.TextView"));
                            if (v0_7 != 0) {
                                if (!v0_7.isEmpty()) {
                                    if (v0_7.size() >= 11) {
                                        com.yunke.rpa.business.scripts.xhs.f.j = 1;
                                        int v7_3 = new Object[0];
                                        timber.log.Timber.a.a("触发直播结束页面", v7_3);
                                        com.yunke.rpa.business.scripts.xhs.f.a = 0;
                                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
                                        com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
                                        com.yunke.rpa.business.scripts.xhs.f.f = 0;
                                        com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.xhs.XHSScript$captureLiveData2$1$1(v4_1, 0), 3, 0);
                                        int v5_8 = v0_7.size();
                                        String v8_4 = 0;
                                        String v9_4 = 0;
                                        String v10_3 = 0;
                                        int v7_2 = 0;
                                        while (v7_2 < v5_8) {
                                            boolean v11_2 = ((com.yunke.rpa.model.UiObject) v0_7.get(v7_2)).text();
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v11_2, "收获薯钻")) || ((v7_2 <= 0) || (v9_4 != null))) {
                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v11_2, "新增粉丝")) || ((v7_2 <= 0) || (v8_4 != null))) {
                                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v11_2, "观看人数")) && ((v7_2 > 0) && (v10_3 == null))) {
                                                        v10_3 = ((com.yunke.rpa.model.UiObject) v0_7.get((v7_2 - 1))).text();
                                                    }
                                                } else {
                                                    v8_4 = ((com.yunke.rpa.model.UiObject) v0_7.get((v7_2 - 1))).text();
                                                }
                                            } else {
                                                v9_4 = ((com.yunke.rpa.model.UiObject) v0_7.get((v7_2 - 1))).text();
                                            }
                                            v7_2++;
                                        }
                                        com.yunke.rpa.model.db.EndLiveEntity v1_13 = new com.yunke.rpa.model.db.EndLiveEntity(v2_1, v4_1, v8_4, 0, 0, v9_4, v10_3, 0, 0, 0, 0, 0, 0, 0, 16128, 0);
                                        int v0_1 = new Object[0];
                                        timber.log.Timber.a.a(v1_13.toString(), v0_1);
                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.xhs.XHSScript$captureLiveData2$1$2(v1_13, 0), 3, 0);
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                }
            } else {
            }
        }
        return;
    }
}
