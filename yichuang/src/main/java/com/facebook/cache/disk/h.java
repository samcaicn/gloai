package com.facebook.cache.disk;

import com.facebook.cache.a.j;
import java.io.IOException;

/* compiled from: FileCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface h extends com.facebook.common.a.a {
    long a();

    com.facebook.a.a a(com.facebook.cache.a.d dVar);

    long b();

    void b(com.facebook.cache.a.d dVar);

    boolean c(com.facebook.cache.a.d dVar);

    boolean d(com.facebook.cache.a.d dVar);

    com.facebook.a.a insert(com.facebook.cache.a.d dVar, j jVar) throws IOException;
}
