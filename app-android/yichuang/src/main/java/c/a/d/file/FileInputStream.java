package c.a.d.file;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FileInputStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lbytekn/foundation/io/file/FileInputStream;", "Lbytekn/foundation/io/file/KnCloseable;", "()V", "inputStream", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "setInputStream", "(Ljava/io/InputStream;)V", "available", "", ILivePushWrapper.ClickTypeWrapper.CLOSE, "", "read", "", "b", "", "offset", "len", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FileInputStream implements KnCloseable {

    /* renamed from: a, reason: collision with root package name */
    public InputStream f258a;

    public final InputStream a() {
        InputStream inputStream = this.f258a;
        if (inputStream == null) {
            l.c("inputStream");
        }
        return inputStream;
    }

    public final void a(InputStream inputStream) {
        l.d(inputStream, "<set-?>");
        this.f258a = inputStream;
    }

    @Override // c.a.d.file.KnCloseable
    public void b() {
        InputStream inputStream = this.f258a;
        if (inputStream == null) {
            l.c("inputStream");
        }
        inputStream.close();
    }

    public int a(byte[] bArr, int i, int i2) {
        l.d(bArr, "b");
        InputStream inputStream = this.f258a;
        if (inputStream == null) {
            l.c("inputStream");
        }
        return inputStream.read(bArr, i, i2);
    }
}
