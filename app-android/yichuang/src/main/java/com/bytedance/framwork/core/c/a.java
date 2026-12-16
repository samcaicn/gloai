package com.bytedance.framwork.core.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: LogHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a {
    private String a;
    private c b;
    protected String c;
    protected b d;
    protected d e;
    private long f;

    /* compiled from: LogHandler.java */
    /* renamed from: com.bytedance.framwork.core.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class AbstractC0062a implements b {
        @Override // com.bytedance.framwork.core.c.a.b
        public int c() {
            return 4;
        }

        @Override // com.bytedance.framwork.core.c.a.b
        public long d() {
            return 15000L;
        }

        @Override // com.bytedance.framwork.core.c.a.b
        public String e() {
            return null;
        }

        @Override // com.bytedance.framwork.core.c.a.b
        public long f() {
            return DateDef.WEEK;
        }
    }

    /* compiled from: LogHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        String a();

        List<String> b();

        int c();

        long d();

        String e();

        long f();
    }

    /* compiled from: LogHandler.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        boolean a();

        long b();

        boolean c();
    }

    public void a(byte[] bArr, boolean z) {
    }

    public abstract boolean a(String str, byte[] bArr);

    public long a() {
        return this.f;
    }

    public void a(long j) {
        this.f = j;
    }

    public a(Context context, b bVar, c cVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = bVar2;
        this.b = cVar2;
        if (bVar2 == null) {
            throw new IllegalArgumentException("config is null.");
        }
        if (cVar2 == null) {
            throw new IllegalArgumentException("responseConfig is null");
        }
        String a = bVar2.a();
        this.c = a;
        if (TextUtils.isEmpty(a)) {
            throw new IllegalArgumentException("type is empty.");
        }
        d a2 = d.a(context2);
        this.e = a2;
        a2.a(this.c, this);
    }

    public boolean a(String str) {
        return a(com.bytedance.framwork.core.c.c.a(str));
    }

    public boolean a(byte[] bArr) {
        return this.e.a(this.c, bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c c() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.a;
    }

    public void b(String str) {
        this.a = str;
    }
}
