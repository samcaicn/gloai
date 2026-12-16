package c.a.d.file;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: KnFileOutStreamWriter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lbytekn/foundation/io/file/KnFileOutStreamWriter;", "Lbytekn/foundation/io/file/KnFileWriter;", "outputStream", "Lbytekn/foundation/io/file/FileOutputStream;", "contentEncoding", "Lbytekn/foundation/io/file/ContentEncoding;", "(Lbytekn/foundation/io/file/FileOutputStream;Lbytekn/foundation/io/file/ContentEncoding;)V", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class KnFileOutStreamWriter extends KnFileWriter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KnFileOutStreamWriter(FileOutputStream fileOutputStream, ContentEncoding contentEncoding) {
        super((Writer) ZeusTransformUtils.preCheckCast(new OutputStreamWriter((OutputStream) ZeusTransformUtils.preCheckCast(fileOutputStream.a(), OutputStream.class, "com.byted.broadcast.lite")), Writer.class, "com.byted.broadcast.lite"));
        l.d(fileOutputStream, "outputStream");
        l.d(contentEncoding, "contentEncoding");
    }
}
