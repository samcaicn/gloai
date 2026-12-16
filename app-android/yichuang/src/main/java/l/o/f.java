package l.o;

import kotlin.jvm.functions.Function1;

/* compiled from: _Sequences.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f extends e {
    public static final <T, A extends Appendable> A a(a<? extends T> aVar, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        l.m.b.f.f(aVar, "$this$joinTo");
        l.m.b.f.f(a, "buffer");
        l.m.b.f.f(charSequence, "separator");
        l.m.b.f.f(charSequence2, "prefix");
        l.m.b.f.f(charSequence3, "postfix");
        l.m.b.f.f(charSequence4, "truncated");
        a.append(charSequence2);
        int i3 = 0;
        for (T t2 : aVar) {
            i3++;
            if (i3 > 1) {
                a.append(charSequence);
            }
            if (i2 >= 0 && i3 > i2) {
                break;
            }
            l.p.d.a(a, t2, function1);
        }
        if (i2 >= 0 && i3 > i2) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final <T> String b(a<? extends T> aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, Function1<? super T, ? extends CharSequence> function1) {
        l.m.b.f.f(aVar, "$this$joinToString");
        l.m.b.f.f(charSequence, "separator");
        l.m.b.f.f(charSequence2, "prefix");
        l.m.b.f.f(charSequence3, "postfix");
        l.m.b.f.f(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        a(aVar, sb, charSequence, charSequence2, charSequence3, i2, charSequence4, function1);
        String sb2 = sb.toString();
        l.m.b.f.b(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static /* synthetic */ String c(a aVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i2, CharSequence charSequence4, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i3 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i3 & 4) == 0 ? charSequence3 : "";
        int i4 = (i3 & 8) != 0 ? -1 : i2;
        if ((i3 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i3 & 32) != 0) {
            function1 = null;
        }
        return b(aVar, charSequence, charSequence5, charSequence6, i4, charSequence7, function1);
    }

    public static final <T, R> a<R> d(a<? extends T> aVar, Function1<? super T, ? extends R> function1) {
        l.m.b.f.f(aVar, "$this$map");
        l.m.b.f.f(function1, "transform");
        return new g(aVar, function1);
    }
}
