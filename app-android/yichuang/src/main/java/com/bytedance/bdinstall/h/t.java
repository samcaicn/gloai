package com.bytedance.bdinstall.h;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CountDownLatch;

/* compiled from: ServiceBlockBinder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class t<SERVICE, RESULT> {
    private final CountDownLatch a;
    private final Intent b;
    private final b<SERVICE, RESULT> c;
    private final Context d;

    /* compiled from: ServiceBlockBinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface b<T, RESULT> {
        RESULT a(T t) throws Exception;

        T b(IBinder iBinder);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(Context context, Intent intent, b<SERVICE, RESULT> bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b<SERVICE, RESULT> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = intent;
        this.c = bVar2;
        this.a = new CountDownLatch(1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RESULT a() {
        t<SERVICE, RESULT>.a aVar;
        try {
            aVar = new a(this, this.a, this.c);
        } catch (Throwable th) {
            th = th;
            aVar = null;
        }
        if (!ZeusTransformUtils.bindService(this.d, this.b, aVar, 1, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            a(null);
            return null;
        }
        this.a.await();
        try {
            return this.c.a(aVar.a);
        } catch (Throwable th2) {
            th = th2;
            try {
                th.printStackTrace();
                return null;
            } finally {
                a(aVar);
            }
        }
    }

    private void a(t<SERVICE, RESULT>.a aVar) {
        if (aVar != null) {
            try {
                ZeusTransformUtils.unbindService(this.d, aVar, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* compiled from: ServiceBlockBinder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a implements ServiceConnection {
        SERVICE a;
        final /* synthetic */ t b;
        private final CountDownLatch c;
        private final b<SERVICE, RESULT> d;

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
        }

        a(t tVar, CountDownLatch countDownLatch, b<SERVICE, RESULT> bVar) {
            b<SERVICE, RESULT> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = tVar;
            this.c = countDownLatch;
            this.d = bVar2;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder iBinder2 = (IBinder) ZeusTransformUtils.wrapperContextForParams(iBinder, IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.bytedance.bdinstall.q.a("Oaid#ServiceBlockBinder#onServiceConnected " + componentName);
            try {
                try {
                    this.a = this.d.b(iBinder2);
                    this.c.countDown();
                } catch (Throwable th) {
                    try {
                        th.printStackTrace();
                        com.bytedance.bdinstall.q.a("Oaid#ServiceBlockBinder#onServiceConnected #Throwable " + th);
                        this.c.countDown();
                    } catch (Throwable th2) {
                        try {
                            this.c.countDown();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.bytedance.bdinstall.q.a("Oaid#ServiceBlockBinder#onServiceDisconnected" + componentName);
            try {
                this.c.countDown();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
