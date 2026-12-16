package kotlin.io;

import com.ss.texturerender.TextureRenderKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;

/* compiled from: ReadWrite.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u0017\u0010\u0000\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0087\b\u001a\u001c\u0010\u0007\u001a\u00020\b*\u00020\u00022\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u001e\u0010\n\u001a\u00020\u000b*\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\r\u001a\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010*\u00020\u0001\u001a\n\u0010\u0011\u001a\u00020\u0012*\u00020\u0013\u001a\u0010\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015*\u00020\u0002\u001a\n\u0010\u0016\u001a\u00020\u000e*\u00020\u0002\u001a\u0017\u0010\u0016\u001a\u00020\u000e*\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0087\b\u001a\r\u0010\u0019\u001a\u00020\u001a*\u00020\u000eH\u0087\b\u001a5\u0010\u001b\u001a\u0002H\u001c\"\u0004\b\u0000\u0010\u001c*\u00020\u00022\u0018\u0010\u001d\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0010\u0012\u0004\u0012\u0002H\u001c0\rH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"buffered", "Ljava/io/BufferedReader;", "Ljava/io/Reader;", "bufferSize", "", "Ljava/io/BufferedWriter;", "Ljava/io/Writer;", "copyTo", "", "out", "forEachLine", "", TextureRenderKeys.KEY_IS_ACTION, "Lkotlin/Function1;", "", "lineSequence", "Lkotlin/sequences/Sequence;", "readBytes", "", "Ljava/net/URL;", "readLines", "", "readText", "charset", "Ljava/nio/charset/Charset;", "reader", "Ljava/io/StringReader;", "useLines", "T", "block", "(Ljava/io/Reader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class n {

    /* compiled from: ReadWrite.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function1<String, ab> {
        final /* synthetic */ ArrayList<String> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ArrayList<String> arrayList) {
            super(1);
            this.a = arrayList;
        }

        public final void a(String it) {
            kotlin.jvm.internal.l.e(it, "it");
            this.a.add(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ ab invoke(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    public static final List<String> a(Reader reader) {
        kotlin.jvm.internal.l.e(reader, "<this>");
        ArrayList arrayList = new ArrayList();
        a(reader, (Function1) ZeusTransformUtils.preCheckCast(new a(arrayList), Function1.class, "com.byted.broadcast.lite"));
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }

    public static final Sequence<String> a(BufferedReader bufferedReader) {
        kotlin.jvm.internal.l.e(bufferedReader, "<this>");
        return kotlin.sequences.h.a((Sequence) ZeusTransformUtils.preCheckCast(new LinesSequence(bufferedReader), Sequence.class, "com.byted.broadcast.lite"));
    }

    public static final String b(Reader reader) {
        kotlin.jvm.internal.l.e(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        a(reader, (Writer) ZeusTransformUtils.preCheckCast(stringWriter, Writer.class, "com.byted.broadcast.lite"), 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        kotlin.jvm.internal.l.c(stringWriter2, "buffer.toString()");
        return stringWriter2;
    }

    public static /* synthetic */ long a(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return a(reader, writer, i);
    }

    public static final long a(Reader reader, Writer out, int i) {
        kotlin.jvm.internal.l.e(reader, "<this>");
        kotlin.jvm.internal.l.e(out, "out");
        char[] cArr = new char[i];
        int read = reader.read(cArr);
        long j = 0;
        while (read >= 0) {
            out.write(cArr, 0, read);
            j += read;
            read = reader.read(cArr);
        }
        return j;
    }

    public static final void a(Reader reader, Function1<? super String, ab> function1) {
        Function1 action = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(reader, "<this>");
        kotlin.jvm.internal.l.e(action, "action");
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(reader, BufferedReader.class) ? (BufferedReader) ZeusTransformUtils.preCheckCast(reader, BufferedReader.class, "com.byted.broadcast.lite") : new BufferedReader(reader, 8192), Closeable.class, "com.byted.broadcast.lite");
        try {
            Iterator<String> a2 = a((BufferedReader) ZeusTransformUtils.preCheckCast(closeable, BufferedReader.class, "com.byted.broadcast.lite")).a();
            while (a2.hasNext()) {
                action.invoke(a2.next());
            }
            ab abVar = ab.a;
            c.a(closeable, null);
        } finally {
        }
    }
}
