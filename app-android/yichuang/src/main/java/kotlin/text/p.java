package kotlin.text;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;

/* compiled from: Indent.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\u001a!\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0002\b\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0002¢\u0006\u0002\b\u0007\u001a\u0014\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u001aJ\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0082\b¢\u0006\u0002\b\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u001a\u001e\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002\u001a\f\u0010\u0013\u001a\u00020\u0002*\u00020\u0002H\u0007\u001a\u0016\u0010\u0014\u001a\u00020\u0002*\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0007¨\u0006\u0015"}, d2 = {"getIndentFunction", "Lkotlin/Function1;", "", "indent", "getIndentFunction$StringsKt__IndentKt", "indentWidth", "", "indentWidth$StringsKt__IndentKt", "prependIndent", "reindent", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "reindent$StringsKt__IndentKt", "replaceIndent", "newIndent", "replaceIndentByMargin", "marginPrefix", "trimIndent", "trimMargin", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xi = MediaPlayer.MEDIA_PLAYER_DEFAULT_RENDER, xs = "kotlin/text/StringsKt")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class p extends o {
    public static final String a(String str) {
        l.e(str, "<this>");
        return n.a(str, "");
    }

    public static final String a(String str, String newIndent) {
        String str2;
        l.e(str, "<this>");
        l.e(newIndent, "newIndent");
        List<String> f2 = n.f((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(f2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"))) {
                collection.add(obj);
            }
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            collection2.add(Integer.valueOf(b((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))));
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(s.q((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")), Integer.class, "com.byted.broadcast.lite");
        int i = 0;
        int intValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * f2.size());
        Function1<String, String> c = c(newIndent);
        int a2 = s.a((List) f2);
        Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(f2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj2 : iterable3) {
            int i2 = i + 1;
            if (i < 0) {
                s.b();
            }
            String str3 = (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite");
            if ((i == 0 || i == a2) && n.a((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"))) {
                str3 = null;
            } else {
                String c2 = n.c(str3, intValue);
                if (c2 != null && (str2 = (String) ZeusTransformUtils.preCheckCast(c.invoke(c2), String.class, "com.byted.broadcast.lite")) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                collection3.add(str3);
            }
            i = i2;
        }
        String sb = ((StringBuilder) ZeusTransformUtils.preCheckCast(s.a((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"), (Appendable) ZeusTransformUtils.preCheckCast(new StringBuilder(length), Appendable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("\n", CharSequence.class, "com.byted.broadcast.lite"), null, null, 0, null, null, 124, null), StringBuilder.class, "com.byted.broadcast.lite")).toString();
        l.c(sb, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return sb;
    }

    private static final int b(String str) {
        int length = ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!kotlin.text.a.a(r0.charAt(i))) {
                break;
            }
            i++;
        }
        return i == -1 ? str.length() : i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Indent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "line", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a extends Lambda implements Function1<String, String> {
        public static final a a = new a();

        a() {
            super(1);
        }

        public final String a(String line) {
            l.e(line, "line");
            return line;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ String invoke(String str) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Indent.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "line", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends Lambda implements Function1<String, String> {
        final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.a = str;
        }

        public final String a(String line) {
            l.e(line, "line");
            return this.a + line;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ String invoke(String str) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }
    }

    private static final Function1<String, String> c(String str) {
        return ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0 ? (Function1) ZeusTransformUtils.preCheckCast(a.a, Function1.class, "com.byted.broadcast.lite") : (Function1) ZeusTransformUtils.preCheckCast(new b(str), Function1.class, "com.byted.broadcast.lite");
    }
}
