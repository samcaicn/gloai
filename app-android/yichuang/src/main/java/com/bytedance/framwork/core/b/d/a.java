package com.bytedance.framwork.core.b.d;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.apm.SDKMonitorUtils;
import com.bytedance.framwork.core.c.a;
import com.bytedance.geckox.net.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URL;
import java.util.List;

/* compiled from: DefaultLogSendImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements b {
    com.bytedance.framwork.core.c.a a;
    volatile long b;
    boolean c;
    int d;
    Context e;
    String f;
    int g;
    volatile long h;
    volatile long i;
    String j;
    private boolean k;

    public a(Context context, final String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = true;
        this.f = str;
        this.e = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = new com.bytedance.framwork.core.c.a(this, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new a.AbstractC0062a() { // from class: com.bytedance.framwork.core.b.d.a.1
            @Override // com.bytedance.framwork.core.c.a.b
            public String a() {
                return str + "sdk_monitor";
            }

            @Override // com.bytedance.framwork.core.c.a.b
            public List<String> b() {
                return com.bytedance.framwork.core.b.b.c.a(str, "sdk_monitor");
            }

            @Override // com.bytedance.framwork.core.c.a.AbstractC0062a, com.bytedance.framwork.core.c.a.b
            public int c() {
                return com.bytedance.framwork.core.b.b.c.d(str);
            }

            @Override // com.bytedance.framwork.core.c.a.AbstractC0062a, com.bytedance.framwork.core.c.a.b
            public long d() {
                return com.bytedance.framwork.core.b.b.c.e(str);
            }

            @Override // com.bytedance.framwork.core.c.a.AbstractC0062a, com.bytedance.framwork.core.c.a.b
            public String e() {
                List<String> b;
                if (TextUtils.isEmpty(a.this.j) || (b = b()) == null || b.size() <= 0) {
                    return null;
                }
                try {
                    return Api.SCHEMA_HTTPS + a.this.j + new URL((String) ZeusTransformUtils.preCheckCast(b.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPath();
                } catch (Throwable unused) {
                    return null;
                }
            }
        }, new a.c() { // from class: com.bytedance.framwork.core.b.d.a.2
            @Override // com.bytedance.framwork.core.c.a.c
            public boolean a() {
                return com.bytedance.framwork.core.b.b.c.f(str);
            }

            @Override // com.bytedance.framwork.core.c.a.c
            public long b() {
                return a.this.g();
            }

            @Override // com.bytedance.framwork.core.c.a.c
            public boolean c() {
                return a.this.c;
            }
        }, str) { // from class: com.bytedance.framwork.core.b.d.a.3
            final /* synthetic */ String a;
            final /* synthetic */ a b;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    java.lang.Class<com.bytedance.framwork.core.c.a$b> r0 = com.bytedance.framwork.core.c.a.b.class
                    java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                    com.bytedance.framwork.core.c.a$b r5 = (com.bytedance.framwork.core.c.a.b) r5
                    java.lang.Class<com.bytedance.framwork.core.c.a$c> r0 = com.bytedance.framwork.core.c.a.c.class
                    java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                    com.bytedance.framwork.core.c.a$c r6 = (com.bytedance.framwork.core.c.a.c) r6
                    r2.b = r3
                    r2.a = r7
                    r2.<init>(r4, r5, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.b.d.a.AnonymousClass3.<init>(com.bytedance.framwork.core.b.d.a, android.content.Context, com.bytedance.framwork.core.c.a$b, com.bytedance.framwork.core.c.a$c, java.lang.String):void");
            }

            @Override // com.bytedance.framwork.core.c.a
            public boolean a(String str2, byte[] bArr) {
                if (d.a(this.a) != null) {
                    e sendLog = d.a(this.a).sendLog(str2, bArr);
                    this.b.c((String) null);
                    if (sendLog == null || sendLog.a <= 0) {
                        this.b.b();
                        this.b.c = true;
                    } else {
                        this.b.c = false;
                        if (sendLog.a == 200 && sendLog.b != null) {
                            if ("success".equals(sendLog.b.opt("message"))) {
                                this.b.c();
                                String optString = sendLog.b.optString("redirect");
                                long optLong = sendLog.b.optLong("delay");
                                if (!TextUtils.isEmpty(optString)) {
                                    this.b.c(optString);
                                }
                                if (optLong > 0) {
                                    this.b.a(optLong);
                                }
                                return true;
                            }
                            boolean equals = "drop data".equals(sendLog.b.opt("message"));
                            boolean equals2 = "drop all data".equals(sendLog.b.opt("message"));
                            String optString2 = sendLog.b.optString("redirect");
                            long optLong2 = sendLog.b.optLong("delay");
                            if (!TextUtils.isEmpty(optString2)) {
                                this.b.c(optString2);
                            }
                            if (optLong2 > 0) {
                                this.b.a(optLong2);
                            }
                            if (equals) {
                                this.b.d();
                            } else {
                                this.b.e();
                            }
                            if (equals2) {
                                this.b.f();
                            }
                            return false;
                        }
                        if (500 <= sendLog.a && sendLog.a <= 600) {
                            this.b.a();
                            return false;
                        }
                    }
                }
                return false;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.k) {
            int i = this.d;
            if (i == 0) {
                this.b = 300000L;
                this.d++;
            } else if (i == 1) {
                this.b = 900000L;
                this.d++;
            } else if (i == 2) {
                this.b = 1800000L;
                this.d++;
            } else {
                this.b = 1800000L;
                this.d++;
            }
            SDKMonitorUtils.getInstance(this.f).setCollectDelay(this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.k) {
            int i = this.g;
            if (i == 0) {
                this.h = 30000L;
                this.g++;
            } else if (i == 1) {
                this.h = 60000L;
                this.g++;
            } else if (i == 2) {
                this.h = AppConstants.BLOCK_WV_NETWORK_DELAY_MILLIS;
                this.g++;
            } else if (i == 3) {
                this.h = 240000L;
                this.g++;
            } else {
                this.h = 300000L;
                this.g++;
            }
            SDKMonitorUtils.getInstance(this.f).setCollectDelay(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.k) {
            SDKMonitorUtils.getInstance(this.f).restoreCollectDelay();
            SDKMonitorUtils.getInstance(this.f).setStopCollect(false);
            this.d = 0;
            this.b = 0L;
            this.g = 0;
            this.h = 0L;
            this.i = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.k) {
            a();
            SDKMonitorUtils.getInstance(this.f).setStopCollect(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.k) {
            SDKMonitorUtils.getInstance(this.f).setStopCollect(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.k) {
            a();
            SDKMonitorUtils.getInstance(this.f).setStopCollect(true);
            SDKMonitorUtils.getInstance(this.f).deleteAllLogs();
            SDKMonitorUtils.getInstance(this.f).dropAllData();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        if (this.k) {
            this.j = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        if (this.k) {
            this.i = j * 1000;
            SDKMonitorUtils.getInstance(this.f).setCollectDelay(this.i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g() {
        if (!this.k) {
            return 0L;
        }
        long j = this.b > this.h ? this.b : this.h;
        return j > this.i ? j : this.i;
    }

    @Override // com.bytedance.framwork.core.b.d.b
    public boolean a(String str) {
        return this.a.a(str);
    }

    public void b(String str) {
        this.a.b(str);
    }
}
