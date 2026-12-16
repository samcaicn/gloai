package com.facebook.cache.disk;

import com.facebook.cache.a.j;
import java.io.IOException;
import java.util.Collection;

/* compiled from: DiskStorage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface c {

    /* compiled from: DiskStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        String a();

        long b();

        long d();
    }

    /* compiled from: DiskStorage.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        com.facebook.a.a a(Object obj) throws IOException;

        void a(j jVar, Object obj) throws IOException;

        boolean a();
    }

    long a(a aVar) throws IOException;

    com.facebook.a.a a(String str, Object obj) throws IOException;

    boolean a();

    long b(String str) throws IOException;

    void b();

    boolean b(String str, Object obj) throws IOException;

    void c() throws IOException;

    Collection<a> e() throws IOException;

    b insert(String str, Object obj) throws IOException;
}
