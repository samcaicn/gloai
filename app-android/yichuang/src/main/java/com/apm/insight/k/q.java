package com.apm.insight.k;

import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class q extends GZIPOutputStream {
    public q(OutputStream outputStream) {
        super(outputStream);
    }

    public void a() {
        super.close();
    }

    public void b() {
        super.finish();
    }

    @Override // java.util.zip.DeflaterOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.util.zip.GZIPOutputStream, java.util.zip.DeflaterOutputStream
    public void finish() {
    }
}
