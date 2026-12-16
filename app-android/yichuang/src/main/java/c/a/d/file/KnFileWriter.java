package c.a.d.file;

import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Writer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: KnFileWriter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\t\u001a\u00020\u0006H\u0016J\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lbytekn/foundation/io/file/KnFileWriter;", "Lbytekn/foundation/io/file/KnCloseable;", "writer", "Ljava/io/Writer;", "(Ljava/io/Writer;)V", "append", "", "csa", "", ILivePushWrapper.ClickTypeWrapper.CLOSE, "flush", "write", "buf", "", "c", "", "str", "", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class KnFileWriter implements KnCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final Writer f277a;

    public KnFileWriter(Writer writer) {
        l.d(writer, "writer");
        this.f277a = writer;
    }

    public final void a(String str) {
        l.d(str, "str");
        this.f277a.write(str);
    }

    public final void a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
        l.d(charSequence2, "csa");
        this.f277a.append(charSequence2);
    }

    public final void a() {
        this.f277a.flush();
    }

    @Override // c.a.d.file.KnCloseable
    public void b() {
        this.f277a.close();
    }
}
