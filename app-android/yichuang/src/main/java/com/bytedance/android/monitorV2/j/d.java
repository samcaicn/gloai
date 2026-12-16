package com.bytedance.android.monitorV2.j;

import android.content.Context;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidRegex;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: HybridSettingManagerImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d extends b implements g {
    com.bytedance.android.monitorV2.hybridSetting.entity.c a;
    private Timer d;
    private h e;
    private volatile boolean c = false;
    private volatile com.bytedance.android.monitorV2.hybridSetting.entity.d b = new com.bytedance.android.monitorV2.hybridSetting.entity.d();

    public d(com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        this.a = cVar;
    }

    private void a(com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        try {
            Field declaredField = TTNetInit.class.getDeclaredField("sNotifiedColdStartFinsish");
            declaredField.setAccessible(true);
            if (declaredField.getBoolean(null)) {
                this.e = new com.bytedance.android.monitorV2.net.a(cVar);
                com.bytedance.android.monitorV2.l.b.b("HybridSettingRequestService_init", "setting request use ttnet");
            } else {
                this.e = new e(cVar);
                com.bytedance.android.monitorV2.l.b.b("HybridSettingRequestService_init", "setting request use default cause by ttnet not init");
            }
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
            this.e = new e(cVar);
            com.bytedance.android.monitorV2.l.b.c("HybridSettingRequestService_init", "setting request use default cause by Throwable");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        if (this.e == null) {
            a(this.a);
        }
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public void a(Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            com.bytedance.android.monitorV2.l.b.c("HybridSettingRequestService_init", "init error, no context");
        } else {
            if (this.c) {
                return;
            }
            this.c = true;
            HybridMonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitorV2.j.d.1
                @Override // java.lang.Runnable
                public void run() {
                    d.this.a();
                    com.bytedance.android.monitorV2.hybridSetting.entity.d a = d.this.e.a();
                    if (a != null) {
                        d.this.b = a;
                    }
                    int b = d.this.b != null ? (int) ((d.this.e.b() + d.this.b.d) - (System.currentTimeMillis() / 1000)) : 0;
                    if (b <= 0) {
                        com.bytedance.android.monitorV2.l.b.b("HybridSettingRequestService_init", "monitor setting init right now");
                        d.this.a(true);
                        return;
                    }
                    com.bytedance.android.monitorV2.l.b.b("HybridSettingRequestService_init", "monitor setting init after " + b + " secs");
                    HashMap hashMap = new HashMap();
                    hashMap.put("setting_id", String.valueOf(d.this.b.e));
                    InternalWatcher.a.a(null, "startup_init", hashMap, null);
                    d.this.a(b);
                }
            });
            a(new f() { // from class: com.bytedance.android.monitorV2.j.d.2
                @Override // com.bytedance.android.monitorV2.j.f
                public void update(int i) {
                    d.this.a(i);
                }
            });
        }
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public com.bytedance.android.monitorV2.hybridSetting.entity.a b() {
        if (this.b != null && this.b.a != null) {
            return this.b.a;
        }
        return new com.bytedance.android.monitorV2.hybridSetting.entity.a();
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public com.bytedance.android.monitorV2.hybridSetting.entity.e c() {
        if (this.b != null && this.b.b != null) {
            return this.b.b;
        }
        return new com.bytedance.android.monitorV2.hybridSetting.entity.e();
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public List<BidRegex> d() {
        if (this.b == null || this.b.a == null || this.b.a.c == null) {
            return new ArrayList();
        }
        return this.b.a.c;
    }

    public void a(int i) {
        if (i > 0) {
            if (this.d == null) {
                this.d = new PthreadTimer("HybridSettingManagerImpl");
            }
            com.bytedance.android.monitorV2.l.b.b("HybridSettingRequestService_update", "monitor setting update after " + i + " secs");
            this.d.schedule(new TimerTask() { // from class: com.bytedance.android.monitorV2.j.d.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    d.this.g();
                }
            }, (long) (i * 1000));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final boolean z) {
        HybridMonitorExecutor.a.a(new Runnable() { // from class: com.bytedance.android.monitorV2.j.d.4
            @Override // java.lang.Runnable
            public void run() {
                d.this.a();
                com.bytedance.android.monitorV2.hybridSetting.entity.d c = d.this.e.c();
                if (c != null) {
                    d.this.b = c;
                    com.bytedance.android.monitorV2.l.b.a("HybridSettingRequestService", d.this.b.b.toString());
                    com.bytedance.android.monitorV2.l.b.b("HybridSettingRequestService_update", "monitor setting update succeeded");
                    d dVar = d.this;
                    dVar.a(dVar.b.d);
                } else {
                    com.bytedance.android.monitorV2.l.b.c("HybridSettingRequestService_update", "monitor setting update failed");
                    d.this.a(600);
                }
                if (z) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("setting_id", String.valueOf(d.this.b.e));
                    InternalWatcher.a.a(null, "startup_init", hashMap, null);
                }
            }
        });
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public Map<String, Integer> e() {
        if (this.b.f != null) {
            return this.b.f;
        }
        return new HashMap();
    }

    @Override // com.bytedance.android.monitorV2.j.g
    public com.bytedance.android.monitorV2.hybridSetting.entity.c f() {
        return this.a;
    }
}
