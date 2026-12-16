package com.ss.android.videoshop.fullscreen;

import android.content.Context;
import android.provider.Settings;
import android.view.OrientationEventListener;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakContainer;
import com.ss.android.videoshop.log.VideoLogger;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* compiled from: ScreenOrientationHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    final WeakContainer<b> a;
    private int b;
    private a c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f407d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f408e;

    public c(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.b = 9;
        this.a = new WeakContainer<>();
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f407d = wrapperContext;
        try {
            this.c = new a(this, wrapperContext);
        } catch (Exception e2) {
            Logger.throwException(e2);
        }
    }

    public int a() {
        a aVar = this.c;
        if (aVar == null) {
            return -1;
        }
        return aVar.b;
    }

    /* compiled from: ScreenOrientationHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private class a extends OrientationEventListener {
        final /* synthetic */ c a;
        private int b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(com.ss.android.videoshop.fullscreen.c r3, android.content.Context r4) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                r2.a = r3
                r2.<init>(r4)
                r3 = -1
                r2.b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.fullscreen.c.a.<init>(com.ss.android.videoshop.fullscreen.c, android.content.Context):void");
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            int a;
            if (i < 0 || i >= 360 || this.b == (a = a(i)) || a == -1) {
                return;
            }
            this.b = a;
            VideoLogger.d("ScreenOrientationHelper", "onOrientationChanged:" + com.ss.android.videoshop.utils.c.a(a));
            Iterator it = this.a.a.iterator();
            while (it.hasNext()) {
                ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite")).c(a);
            }
        }

        private int a(int i) {
            if (i <= this.a.b || 360 - i <= this.a.b) {
                return 1;
            }
            if (Math.abs(i - 90) <= this.a.b) {
                return 8;
            }
            if (Math.abs(i + NetError.ERR_TLS13_DOWNGRADE_DETECTED) <= this.a.b) {
                return 9;
            }
            return Math.abs(i + (-270)) <= this.a.b ? 0 : -1;
        }
    }

    public void b() {
        if (this.f408e) {
            return;
        }
        try {
            a aVar = this.c;
            if (aVar != null) {
                aVar.enable();
                this.f408e = true;
            }
        } catch (IllegalStateException e2) {
            Logger.throwException(e2);
        }
    }

    public void c() {
        a aVar;
        if (this.f408e && (aVar = this.c) != null) {
            aVar.disable();
            this.f408e = false;
        }
    }

    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            this.a.add(bVar2);
        }
    }

    public void b(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            this.a.remove(bVar2);
        }
    }

    public boolean d() {
        try {
            return Settings.System.getInt(this.f407d.getContentResolver(), "accelerometer_rotation", 0) == 1;
        } catch (Exception unused) {
            return false;
        }
    }
}
