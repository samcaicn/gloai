package com.yunke.rpa.business.datareport;
public final class h {
    public final com.yunke.api.live.model.LiveInfo a;
    public final java.util.concurrent.atomic.AtomicBoolean b;
    public final com.yunke.rpa.data.h c;
    public String d;
    public String e;
    public String f;

    public h(com.yunke.api.live.model.LiveInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        this.a = p2;
        this.b = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.c = new com.yunke.rpa.data.h();
        return;
    }

    public final com.yunke.api.live.model.LiveLoginInfo a()
    {
        com.yunke.api.live.model.LiveLoginInfo v3_3;
        com.yunke.base.utils.JsonUtils v0_6 = com.yunke.api.live.model.LivePlatform.DY;
        if (this.a.getTaskInfo().getLivePlatform().getValue() != v0_6.getValue()) {
            v3_3 = com.yunke.api.live.model.LivePlatform.TIKTOK.getValue();
        } else {
            v3_3 = v0_6.getValue();
        }
        com.yunke.base.utils.JsonUtils v0_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        Class v1_1 = new StringBuilder();
        v1_1.append("home_platform_login_info");
        v1_1.append(v3_3);
        com.yunke.api.live.model.LiveLoginInfo v3_6 = v0_3.b(v1_1.toString());
        if ((v3_6 != null) && (v3_6.length() != 0)) {
            return ((com.yunke.api.live.model.LiveLoginInfo) com.yunke.base.utils.JsonUtils.a.a(v3_6, com.yunke.api.live.model.LiveLoginInfo));
        } else {
            return 0;
        }
    }

    public final Object b(kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.rpa.business.datareport.StatusDataReportService$getUploadUserDataRequest$1)) {
            v0_2 = new com.yunke.rpa.business.datareport.StatusDataReportService$getUploadUserDataRequest$1(this, p14);
        } else {
            v0_2 = ((com.yunke.rpa.business.datareport.StatusDataReportService$getUploadUserDataRequest$1) p14);
            com.yunke.api.live.model.LiveLoginInfo v1_2 = ((com.yunke.rpa.business.datareport.StatusDataReportService$getUploadUserDataRequest$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.datareport.StatusDataReportService$getUploadUserDataRequest$1) p14).label = (v1_2 - -2147483648);
            }
        }
        long v13_9;
        String v0_4;
        Object v14_2;
        com.yunke.api.live.model.LiveLoginInfo v1_3;
        Object v14_1 = v0_2.result;
        com.yunke.api.live.model.LiveLoginInfo v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.model.OssUploadManager v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v14_1);
            v14_2 = this.a();
            if (v14_2 == null) {
                return 0;
            } else {
                this.f = v14_2.getId();
                com.yunke.rpa.model.UploadUserDataRequest v6_3 = v14_2.getHeadUrl();
                if ((v6_3 != null) && (v6_3.length() != 0)) {
                    com.yunke.rpa.model.UploadUserDataRequest v6_5 = v14_2.getHeadUrl();
                    if ((v6_5 != null) && (!kotlin.text.t.F(v6_5, "http", 0, 2, 0))) {
                        com.yunke.rpa.model.UploadUserDataRequest v6_6 = v14_2.getHeadUrl();
                        if (v6_6 == null) {
                            v6_6 = "";
                        }
                        v0_2.L$0 = this;
                        v0_2.L$1 = v14_2;
                        v0_2.L$2 = "";
                        v0_2.label = 1;
                        String v0_3 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadFile(v6_6, v0_2);
                        if (v0_3 != v1_1) {
                            v1_3 = v14_2;
                            v14_1 = v0_3;
                            v0_4 = this;
                            v13_9 = "";
                            Object v14_4 = ((String) v14_1);
                            if (v14_4 != null) {
                                long v13_12 = new StringBuilder;
                                v13_12();
                                v13_12.append("https://yk-livem-cdn.yunkecn.com/");
                                v13_12.append(v14_4);
                                v13_9 = v13_12.toString();
                            }
                            com.yunke.base.model.OssUploadManager v2_7 = new StringBuilder();
                            v2_7.append("--headUrl--");
                            v2_7.append(v13_9);
                            Object[] v3_2 = new Object[0];
                            timber.log.Timber.a.a(v2_7.toString(), v3_2);
                            v14_2 = v1_3;
                        } else {
                            return v1_1;
                        }
                        if (v13_9.length() == 0) {
                            v13_9 = "https://yk-livem-cdn.yunkecn.com/livepatch/20250405/A32C12739C7546999117D2842C7E2844/ae0a9abcd8364ab148486157cb90cbb7.png";
                        }
                        long v13_3;
                        String v9 = v13_9;
                        long v13_1 = v14_2.getId();
                        if ((v13_1 != 0) && (v13_1.length() != 0)) {
                            v13_3 = v14_2.getId();
                        } else {
                            v13_3 = "default-id";
                        }
                        String v8_0 = v13_3;
                        long v13_4 = v14_2.getId();
                        if (v13_4 == 0) {
                            v13_4 = "";
                        }
                        String v7_0;
                        v0_4.c(v13_4);
                        long v13_5 = v14_2.getName();
                        if (v13_5 != 0) {
                            v7_0 = v13_5;
                        } else {
                            v7_0 = "";
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_0);
                        String v11 = v0_4.d;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v11);
                        return new com.yunke.rpa.model.UploadUserDataRequest(v7_0, v8_0, v9, "", v11, String.valueOf(v0_4.a.getTaskInfo().getTaskId()));
                    }
                }
                v0_4 = this;
                v13_9 = "";
            }
        } else {
            if (v2_0 != 1) {
                long v13_10 = new IllegalStateException;
                v13_10("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_10;
            } else {
                v13_9 = ((String) v0_2.L$2);
                v1_3 = ((com.yunke.api.live.model.LiveLoginInfo) v0_2.L$1);
                v0_4 = ((com.yunke.rpa.business.datareport.h) v0_2.L$0);
                kotlin.e.b(v14_1);
            }
        }
    }

    public final void c(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        String v3_2 = this.a();
        if (v3_2 != null) {
            v3_2.setLiveId(p4);
            y.d v4_2 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            String v0_2 = com.yunke.api.live.model.LivePlatform.DY.getValue();
            com.yunke.base.utils.JsonUtils v1_1 = new StringBuilder();
            v1_1.append("home_platform_login_info");
            v1_1.append(v0_2);
            v4_2.putString(v1_1.toString(), com.yunke.base.utils.JsonUtils.a.d(v3_2));
        }
        return;
    }

    public final void d()
    {
        int v2_1 = new Object[0];
        timber.log.Timber.a.v("StatusDataReportService").k("start()", v2_1);
        if (this.b.compareAndSet(0, 1)) {
            int v0_7;
            int v0_6 = com.yunke.rpa.business.datareport.f.a[this.a.getTaskInfo().getLivePlatform().ordinal()];
            if (v0_6 == 1) {
                v0_7 = "14";
            } else {
                if (v0_6 == 2) {
                    v0_7 = "12";
                } else {
                    return;
                }
            }
            this.d = v0_7;
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.datareport.StatusDataReportService$uploadUserData$1(this, 0), 3, 0);
        }
        return;
    }

    public final void e()
    {
        if (this.b.compareAndSet(1, 0)) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.v("StatusDataReportService").k("stop()", v1_1);
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.datareport.StatusDataReportService$uploadEnd$1(this, 0), 3, 0);
        }
        return;
    }
}
