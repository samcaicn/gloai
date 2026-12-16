package c.a.d.file;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: TotalLengthOutputStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J \u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lbytekn/foundation/io/file/TotalLengthOutputStream;", "Lbytekn/foundation/io/file/FileOutputStream;", "fileOutputStream", "(Lbytekn/foundation/io/file/FileOutputStream;)V", "<set-?>", "", "length", "getLength", "()J", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "flush", "write", "buffer", "", "offset", "", "count", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TotalLengthOutputStream extends FileOutputStream {

    /* renamed from: b, reason: collision with root package name */
    private long f278b;

    /* renamed from: c, reason: collision with root package name */
    private final FileOutputStream f279c;

    public TotalLengthOutputStream(FileOutputStream fileOutputStream) {
        l.d(fileOutputStream, "fileOutputStream");
        this.f279c = fileOutputStream;
    }

    /* renamed from: d, reason: from getter */
    public final long getF278b() {
        return this.f278b;
    }

    @Override // c.a.d.file.FileOutputStream
    public void a(byte[] bArr, int i, int i2) {
        l.d(bArr, "buffer");
        this.f279c.a(bArr, i, i2);
        this.f278b += i2;
    }

    @Override // c.a.d.file.FileOutputStream
    public void c() {
        this.f279c.c();
    }

    @Override // c.a.d.file.FileOutputStream, c.a.d.file.KnCloseable
    public void b() {
        this.f279c.b();
    }
}
