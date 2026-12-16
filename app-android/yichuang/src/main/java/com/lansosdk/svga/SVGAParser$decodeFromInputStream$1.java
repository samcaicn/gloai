package com.lansosdk.svga;

import com.lansosdk.svga.SVGAParser;
import f.q.b.j.f.c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import l.h;

/* compiled from: SVGAParser.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SVGAParser$decodeFromInputStream$1 implements Runnable {
    public final /* synthetic */ SVGAParser a;
    public final /* synthetic */ InputStream b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SVGAParser.c d;
    public final /* synthetic */ String e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SVGAParser.d f1f;
    public final /* synthetic */ boolean g;

    /* compiled from: SVGAParser.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static final class a implements Runnable {
        public final /* synthetic */ byte[] a;
        public final /* synthetic */ SVGAParser$decodeFromInputStream$1 b;

        public a(byte[] bArr, SVGAParser$decodeFromInputStream$1 sVGAParser$decodeFromInputStream$1) {
            this.a = bArr;
            this.b = sVGAParser$decodeFromInputStream$1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            File d = SVGACache.c.d(this.b.c);
            try {
                File file = d.exists() ^ true ? d : null;
                if (file != null) {
                    file.createNewFile();
                }
                new FileOutputStream(d).write(this.a);
                h hVar = h.a;
            } catch (Exception e) {
                c.a.c("SVGAParser", "create cache file fail.", e);
                d.delete();
            }
        }
    }

    public SVGAParser$decodeFromInputStream$1(SVGAParser sVGAParser, InputStream inputStream, String str, SVGAParser.c cVar, String str2, SVGAParser.d dVar, boolean z) {
        this.a = sVGAParser;
        this.b = inputStream;
        this.c = str;
        this.d = cVar;
        this.e = str2;
        this.f1f = dVar;
        this.g = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r3 != false) goto L10;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lansosdk.svga.SVGAParser$decodeFromInputStream$1.run():void");
    }
}
