package com.facebook.cache.disk;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: SettableCacheEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements com.facebook.cache.a.b {
    private static final Object a = new Object();
    private static i b;
    private static int c;
    private com.facebook.cache.a.d d;
    private String e;
    private long f;
    private long g;
    private long h;
    private IOException i;
    private c.a j;
    private i k;

    public static i a() {
        synchronized (a) {
            i iVar = b;
            if (iVar != null) {
                b = iVar.k;
                iVar.k = null;
                c--;
                return iVar;
            }
            return new i();
        }
    }

    private i() {
    }

    public i a(com.facebook.cache.a.d dVar) {
        this.d = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public i a(String str) {
        this.e = str;
        return this;
    }

    public i a(long j) {
        this.f = j;
        return this;
    }

    public i b(long j) {
        this.h = j;
        return this;
    }

    public i c(long j) {
        this.g = j;
        return this;
    }

    public i a(IOException iOException) {
        this.i = iOException;
        return this;
    }

    public i a(c.a aVar) {
        this.j = aVar;
        return this;
    }

    public void b() {
        synchronized (a) {
            if (c < 5) {
                c();
                c++;
                i iVar = b;
                if (iVar != null) {
                    this.k = iVar;
                }
                b = this;
            }
        }
    }

    private void c() {
        this.d = null;
        this.e = null;
        this.f = 0L;
        this.g = 0L;
        this.h = 0L;
        this.i = null;
        this.j = null;
    }
}
