package com.bytedance.bdinstall;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.ag;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONException;

/* compiled from: BaseWorker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class i {
    final Context a;
    final ai b;
    protected j c;
    private int d;
    private long e;
    private boolean f;
    private ag.a.InterfaceC0039a g;

    public abstract void a(int i);

    public abstract void a(boolean z);

    public abstract boolean a();

    public abstract long b();

    public abstract long[] c();

    public abstract boolean d() throws JSONException;

    public abstract boolean e();

    public abstract String f();

    public abstract void g();

    /* JADX INFO: Access modifiers changed from: package-private */
    public long j() {
        return 60000L;
    }

    public i(Context context, ai aiVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = 0;
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = aiVar;
        this.c = j.a(String.valueOf(aiVar.a()));
    }

    public i(Context context, ai aiVar, long j) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = 0;
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = aiVar;
        this.e = j;
        this.c = j.a(String.valueOf(aiVar.a()));
    }

    public void h() {
        this.f = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final a k() {
        boolean z;
        long j;
        int i = 1;
        int i2 = 0;
        r2 = 0;
        boolean z2 = 0;
        boolean z3 = !a() || com.bytedance.bdinstall.l_.l.a(this.a);
        a aVar = new a();
        if (!z3) {
            j = 60000;
            q.c("network not ready. delay 60000 ms do " + f());
        } else {
            long b = this.e + b();
            long currentTimeMillis = System.currentTimeMillis();
            if (b <= 1000 + currentTimeMillis) {
                try {
                    z = d();
                } catch (Exception e) {
                    q.a(e);
                    z = false;
                }
                if (z) {
                    aVar.d = this.d;
                    this.d = 0;
                    this.e = System.currentTimeMillis();
                    j = b();
                } else {
                    long[] c = c();
                    int i3 = this.d;
                    int i4 = i3 + 1;
                    this.d = i4;
                    int length = i3 % c.length;
                    long j2 = c[length];
                    if (length == c.length - 1) {
                        aVar.d = i4;
                        j = j2;
                        i = 0;
                        i2 = 4;
                    } else {
                        j = j2;
                        i = 0;
                        i2 = 3;
                    }
                }
                q.c(f() + " worked:" + z + " " + j, null);
                int i5 = i2;
                z2 = i;
                i = i5;
            } else {
                j = b - currentTimeMillis;
                i = 2;
                q.a("time not ready. need " + j);
            }
        }
        aVar.b = i;
        aVar.a = z2;
        aVar.c = j;
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends i> T l() {
        this.e = 0L;
        return this;
    }

    public void a(ag.a.InterfaceC0039a interfaceC0039a) {
        this.g = (ag.a.InterfaceC0039a) ZeusTransformUtils.wrapperContextForParams(interfaceC0039a, ag.a.InterfaceC0039a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public ag.a.InterfaceC0039a m() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseWorker.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        boolean a = false;
        int b = 0;
        long c = 0;
        int d = 0;

        a() {
        }
    }
}
