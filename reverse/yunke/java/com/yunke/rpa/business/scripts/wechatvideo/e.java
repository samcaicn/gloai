package com.yunke.rpa.business.scripts.wechatvideo;
public final class e {
    public static final kotlin.text.Regex c;
    public static final kotlin.text.Regex d;
    public final String a;
    public long b;

    static e()
    {
        com.yunke.rpa.business.scripts.wechatvideo.e.c = new kotlin.text.Regex("\“([^\”]+)\”");
        com.yunke.rpa.business.scripts.wechatvideo.e.d = new kotlin.text.Regex("我在视频号开播，当前时间是\\s*\\d{1,2}点\\d{1,2}分");
        return;
    }

    public e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveTaskId");
        this.a = p2;
        return;
    }

    public final Object a(String p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        kotlinx.coroutines.m0 v0_6;
        if (!(p13 instanceof com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundRecordLiveVerify$1)) {
            v0_6 = new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundRecordLiveVerify$1(this, p13);
        } else {
            v0_6 = ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundRecordLiveVerify$1) p13);
            int v1_8 = ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundRecordLiveVerify$1) p13).label;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundRecordLiveVerify$1) p13).label = (v1_8 - -2147483648);
            }
        }
        String v13_7;
        com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$onFoundRecordLiveVerify$1 v7 = v0_6;
        String v13_1 = v7.result;
        kotlinx.coroutines.m0 v0_4 = kotlin.coroutines.intrinsics.a.e();
        int v1_3 = v7.label;
        if (v1_3 == 0) {
            kotlin.e.b(v13_1);
            int v1_4 = System.currentTimeMillis();
            if ((v1_4 - this.b) >= 60000) {
                com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$pushSpeakContent$1 v3_4;
                this.b = v1_4;
                int v1_6 = new StringBuilder();
                v1_6.append("发现录播验证提示：");
                v1_6.append(p12);
                int v2_2 = new Object[0];
                timber.log.Timber.a.r(v1_6.toString(), v2_2);
                v13_7 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
                if (v13_7 == null) {
                    v3_4 = 0;
                } else {
                    v3_4 = v13_7.getRealRoomCode();
                }
                int v1_11 = new com.yunke.api.live.errlog.ErrorLogUploadRepository();
                int v2_5 = com.yunke.base.YKAppContext.Companion.getContext();
                int v5_3 = new StringBuilder();
                v5_3.append("录播验证提醒：");
                v5_3.append(p12);
                String v6_1 = v5_3.toString();
                v7.L$0 = this;
                v7.L$1 = p12;
                v7.L$2 = v13_7;
                v7.label = 1;
                if (v1_11.i(v2_5, v3_4, com.yunke.api.live.model.LivePlatform.WX_VIDEO, "platform_warning", v6_1, v7) == v0_4) {
                    return v0_4;
                }
            } else {
                int v12_3 = new Object[0];
                timber.log.Timber.a.a("录播验证提示短时间内已处理，跳过", v12_3);
                return kotlin.l.a;
            }
        } else {
            if (v1_3 != 1) {
                int v11_14 = new IllegalStateException;
                v11_14("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_14;
            } else {
                int v11_16 = ((com.yunke.api.live.model.LiveInfo) v7.L$2);
                p12 = ((String) v7.L$1);
                kotlinx.coroutines.m0 v0_9 = ((com.yunke.rpa.business.scripts.wechatvideo.e) v7.L$0);
                kotlin.e.b(v13_1);
                v13_7 = v11_16;
                this = v0_9;
            }
        }
        if (!com.yunke.api.home.e.a.r()) {
            int v12_6 = new Object[0];
            timber.log.Timber.a.a("视频号自动真人验证未开启，跳过口播", v12_6);
        } else {
            int v11_7;
            this.getClass();
            int v11_2 = kotlin.text.Regex.find$default(com.yunke.rpa.business.scripts.wechatvideo.e.c, p12, 0, 2, 0);
            if (v11_2 == 0) {
                int v11_9 = kotlin.text.Regex.find$default(com.yunke.rpa.business.scripts.wechatvideo.e.d, p12, 0, 2, 0);
                if (v11_9 == 0) {
                    v11_7 = 0;
                } else {
                    v11_7 = v11_9.getValue();
                }
            } else {
                int v11_3 = v11_2.a();
                if (v11_3 == 0) {
                } else {
                    int v11_5 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.e0(v11_3, 1));
                    if (v11_5 == 0) {
                    } else {
                        v11_7 = kotlin.text.StringsKt__StringsKt.T0(v11_5).toString();
                        if (v11_7 == 0) {
                        } else {
                            if (v11_7.length() <= 0) {
                                v11_7 = 0;
                            }
                            if (v11_7 == 0) {
                            }
                        }
                    }
                }
            }
            if (v11_7 == 0) {
                int v12_1 = new Object[0];
                timber.log.Timber.a.r("未能从录播验证文案中提取口播内容", v12_1);
            } else {
                if (v13_7 != null) {
                    int v12_2 = v13_7.getHumanRoomId();
                    if (v12_2 != 0) {
                        if (v12_2.length() <= 0) {
                            v12_2 = 0;
                        }
                        if (v12_2 != 0) {
                            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.scripts.wechatvideo.WechatVideoErrorHandler$pushSpeakContent$1(v13_7, v12_2, v11_7, 0), 3, 0);
                        }
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
