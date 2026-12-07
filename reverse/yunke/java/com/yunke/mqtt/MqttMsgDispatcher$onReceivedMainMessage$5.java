package com.yunke.mqtt;
final class MqttMsgDispatcher$onReceivedMainMessage$5 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $msg;
    private synthetic Object L$0;
    int label;

    public MqttMsgDispatcher$onReceivedMainMessage$5(String p1, kotlin.coroutines.c p2)
    {
        this.$msg = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$5 v0_1 = new com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$5(this.$msg, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.mqtt.MqttMsgDispatcher$onReceivedMainMessage$5) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Object v4_16 = new IllegalStateException;
            v4_16("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_16;
        } else {
            kotlin.e.b(p5);
            Object v4_15 = com.android.lib.base.utils.e.e(this.$msg, "data");
            timber.log.Timber$a v0_3 = timber.log.Timber.a;
            Object[] v1_6 = new StringBuilder();
            v1_6.append("远程安装APK data:");
            v1_6.append(v4_15);
            com.yunke.base.utils.k v2_1 = new Object[0];
            v0_3.a(v1_6.toString(), v2_1);
            if (v4_15 != null) {
                if (v4_15.length() != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_15);
                    Object v4_18 = ((com.yunke.live.model.info.InstallRemoteApkParam) com.yunke.base.utils.JsonUtils.a.a(v4_15, com.yunke.live.model.info.InstallRemoteApkParam));
                    if (v4_18 != null) {
                        Object[] v1_10 = v4_18.getApkUrl();
                        if (v1_10 != null) {
                            if (v1_10.length() != 0) {
                                Object[] v1_12 = v4_18.getApkUrl();
                                com.yunke.base.utils.k v2_4 = new StringBuilder();
                                v2_4.append("开始下载APK: ");
                                v2_4.append(v1_12);
                                com.yunke.base.utils.k v2_5 = new Object[0];
                                v0_3.a(v2_4.toString(), v2_5);
                                com.yunke.base.utils.k v2_6 = com.yunke.live.business.upgrade.AppDownloadManager.a;
                                v2_6.i(v4_18.getApkUrl(), v4_18.getApkUrl());
                                Object[] v1_15 = com.yunke.base.YKAppContext.Companion;
                                Object v4_20 = v2_6.g(v1_15.getContext(), v4_18.getApkUrl());
                                if (w.b.a(new java.io.File(v4_20))) {
                                    com.yunke.base.utils.k v2_11 = new StringBuilder();
                                    v2_11.append("开始安装APK: ");
                                    v2_11.append(v4_20);
                                    Object[] v3_4 = new Object[0];
                                    v0_3.a(v2_11.toString(), v3_4);
                                    if (!com.yunke.base.utils.k.a.a(v1_15.getContext(), v4_20)) {
                                        Object[] v1_17 = new Object[0];
                                        v0_3.r("远程安装APK: 安装失败", v1_17);
                                    } else {
                                        Object[] v1_18 = new Object[0];
                                        v0_3.a("远程安装APK: 安装请求已发送", v1_18);
                                    }
                                    Object v4_10 = kotlin.Result.constructor-impl(kotlin.l.a);
                                    Object v4_11 = kotlin.Result.exceptionOrNull-impl(v4_10);
                                    if (v4_11 != null) {
                                        Object[] v5_2 = new Object[0];
                                        timber.log.Timber.a.t(v4_11, "远程安装APK异常", v5_2);
                                    }
                                    return kotlin.l.a;
                                } else {
                                    Object[] v1_20 = new StringBuilder();
                                    v1_20.append("远程安装APK: 下载失败，文件不存在: ");
                                    v1_20.append(v4_20);
                                    Object[] v1_0 = new Object[0];
                                    v0_3.r(v1_20.toString(), v1_0);
                                    return kotlin.l.a;
                                }
                            } else {
                            }
                        }
                        Object[] v1_1 = new Object[0];
                        v0_3.r("远程安装APK: APK URL为空", v1_1);
                        return kotlin.l.a;
                    } else {
                        Object[] v1_2 = new Object[0];
                        v0_3.r("远程安装APK: 解析参数失败", v1_2);
                        return kotlin.l.a;
                    }
                } else {
                }
            }
            Object[] v1_4 = new Object[0];
            v0_3.r("远程安装APK: data为空", v1_4);
            return kotlin.l.a;
        }
    }
}
