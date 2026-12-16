package com.ss.ugc.effectplatform.download;

import kotlin.Metadata;

/* compiled from: DownloadResult.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dR\"\u0010\u0003\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/ss/ugc/effectplatform/download/DownloadResult;", "", "()V", "downloadException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "getDownloadException", "()Ljava/lang/Exception;", "setDownloadException", "(Ljava/lang/Exception;)V", "downloadTimeMillsCost", "", "getDownloadTimeMillsCost", "()J", "setDownloadTimeMillsCost", "(J)V", "fetchInputStreamTimeMillsCost", "getFetchInputStreamTimeMillsCost", "setFetchInputStreamTimeMillsCost", "fileSize", "getFileSize", "setFileSize", "unzipTimeMillsCost", "getUnzipTimeMillsCost", "setUnzipTimeMillsCost", "writeToDiskTimeMillsCost", "getWriteToDiskTimeMillsCost", "setWriteToDiskTimeMillsCost", "isSuccess", "", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.d.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DownloadResult {
    private long a;
    private long b;
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private long f1123d;

    /* renamed from: e, reason: collision with root package name */
    private long f1124e;

    /* renamed from: f, reason: collision with root package name */
    private Exception f1125f;

    /* renamed from: a, reason: from getter */
    public final long getA() {
        return this.a;
    }

    public final void a(long j) {
        this.a = j;
    }

    /* renamed from: b, reason: from getter */
    public final long getB() {
        return this.b;
    }

    public final void b(long j) {
        this.b = j;
    }

    /* renamed from: c, reason: from getter */
    public final long getC() {
        return this.c;
    }

    public final void c(long j) {
        this.c = j;
    }

    /* renamed from: d, reason: from getter */
    public final long getF1123d() {
        return this.f1123d;
    }

    public final void d(long j) {
        this.f1123d = j;
    }

    /* renamed from: e, reason: from getter */
    public final long getF1124e() {
        return this.f1124e;
    }

    public final void e(long j) {
        this.f1124e = j;
    }

    public final void a(Exception exc) {
        this.f1125f = exc;
    }

    /* renamed from: f, reason: from getter */
    public final Exception getF1125f() {
        return this.f1125f;
    }

    public final boolean g() {
        return this.f1125f == null;
    }
}
