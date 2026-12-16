package com.facebook.imagepipeline.memory;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: MemoryPooledByteBufferFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class x implements com.facebook.common.f.i {
    private final com.facebook.common.f.l a;
    private final u b;

    public x(u uVar, com.facebook.common.f.l lVar) {
        this.b = uVar;
        this.a = lVar;
    }

    @Override // com.facebook.common.f.i
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w a(InputStream inputStream) throws IOException {
        y yVar = new y(this.b);
        try {
            return a(inputStream, yVar);
        } finally {
            yVar.close();
        }
    }

    @Override // com.facebook.common.f.i
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w a(byte[] bArr) {
        y yVar = new y(this.b, bArr.length);
        try {
            try {
                yVar.write(bArr, 0, bArr.length);
                return yVar.a();
            } catch (IOException e) {
                throw com.facebook.common.internal.m.b(e);
            }
        } finally {
            yVar.close();
        }
    }

    @Override // com.facebook.common.f.i
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w a(InputStream inputStream, int i) throws IOException {
        y yVar = new y(this.b, i);
        try {
            return a(inputStream, yVar);
        } finally {
            yVar.close();
        }
    }

    w a(InputStream inputStream, y yVar) throws IOException {
        this.a.a(inputStream, yVar);
        return yVar.a();
    }

    @Override // com.facebook.common.f.i
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y a() {
        return new y(this.b);
    }

    @Override // com.facebook.common.f.i
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y a(int i) {
        return new y(this.b, i);
    }
}
