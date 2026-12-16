package c.a.d.file;

import androidx.appcompat.widget.ActivityChooserView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ByteArrayOutputStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J&\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003J\u0006\u0010\u0018\u001a\u00020\u0010J\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\u0019\u001a\u00020\u0006J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u001e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003J\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0003R\u001a\u0010\u0005\u001a\u00020\u0006X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0004¨\u0006\u001f"}, d2 = {"Lbytekn/foundation/io/file/ByteArrayOutputStream;", "", "size", "", "(I)V", "buf", "", "getBuf", "()[B", "setBuf", "([B)V", "count", "getCount", "()I", "setCount", "ensureCapacity", "", "minCapacity", "grow", "read", "b", "srcOffset", "desOffset", "len", "reset", "toByteArray", "toString", "", "write", "off", "Companion", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ByteArrayOutputStream {

    /* renamed from: b, reason: collision with root package name */
    private byte[] f253b;

    /* renamed from: c, reason: collision with root package name */
    private int f254c;

    /* renamed from: a, reason: collision with root package name */
    public static final a f252a = new a(null);
    private static final int d = d;
    private static final int d = d;

    public ByteArrayOutputStream() {
        this(0, 1, null);
    }

    public ByteArrayOutputStream(int i) {
        if (!(i >= 0)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("Negative initial size: " + i).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        this.f253b = new byte[i];
    }

    public /* synthetic */ ByteArrayOutputStream(int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? 32 : i);
    }

    /* renamed from: a, reason: from getter */
    public final byte[] getF253b() {
        return this.f253b;
    }

    /* renamed from: b, reason: from getter */
    public final int getF254c() {
        return this.f254c;
    }

    private final void a(int i) {
        if (i - this.f253b.length > 0) {
            b(i);
        }
    }

    private final void b(int i) {
        int length = this.f253b.length << 1;
        if (length - i < 0) {
            length = i;
        }
        if (length - d > 0) {
            length = f252a.a(i);
        }
        byte[] copyOf = Arrays.copyOf(this.f253b, length);
        l.b(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        this.f253b = copyOf;
    }

    public final void a(byte[] bArr, int i, int i2) {
        l.d(bArr, "b");
        if (i >= 0 && i <= bArr.length && i2 >= 0) {
            int i3 = i + i2;
            if (i3 - bArr.length <= 0) {
                a(this.f254c + i2);
                j.a(bArr, this.f253b, this.f254c, i, i3);
                this.f254c += i2;
                return;
            }
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IndexOutOfBoundsException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    public final byte[] c() {
        byte[] copyOf = Arrays.copyOf(this.f253b, this.f254c);
        l.b(copyOf, "java.util.Arrays.copyOf(this, newSize)");
        return copyOf;
    }

    public String toString() {
        return this.f253b.toString();
    }

    /* compiled from: ByteArrayOutputStream.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lbytekn/foundation/io/file/ByteArrayOutputStream$Companion;", "", "()V", "MAX_ARRAY_SIZE", "", "hugeCapacity", "minCapacity", "kn_io_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.d.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int a(int i) {
            if (i >= 0) {
                return i > ByteArrayOutputStream.d ? ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED : ByteArrayOutputStream.d;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("out of memory!".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }
}
