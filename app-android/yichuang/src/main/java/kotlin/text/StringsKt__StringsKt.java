package kotlin.text;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import l.i.q;
import l.m.b.f;
import l.n.c;
import l.n.e;
import l.o.a;
import l.p.b;
import l.p.l;

/* compiled from: Strings.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_17_035.dex */
public class StringsKt__StringsKt extends l {
    public static final a<String> A(final CharSequence charSequence, String[] strArr, boolean z, int i) {
        glide.f(charSequence, "$this$splitToSequence");
        glide.f(strArr, "delimiters");
        return l.o.f.d(y(charSequence, strArr, 0, z, i, 2, null), new Function1<c, String>() { // from class: kotlin.text.StringsKt__StringsKt$splitToSequence$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final String invoke(c cVar) {
                glide.f(cVar, "it");
                return StringsKt__StringsKt.C(charSequence, cVar);
            }
        });
    }

    public static /* synthetic */ a B(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return A(charSequence, strArr, z, i);
    }

    public static final String C(CharSequence charSequence, c cVar) {
        glide.f(charSequence, "$this$substring");
        glide.f(cVar, "range");
        return charSequence.subSequence(cVar.g().intValue(), cVar.f().intValue() + 1).toString();
    }

    public static final boolean k(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        glide.f(charSequence, "$this$contains");
        glide.f(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (t(charSequence, (String) charSequence2, 0, z, 2, null) >= 0) {
                return true;
            }
        } else if (r(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) >= 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean l(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return k(charSequence, charSequence2, z);
    }

    public static final Pair<Integer, String> m(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        if (!z && collection.size() == 1) {
            String str = (String) q.o(collection);
            int t = !z2 ? t(charSequence, str, i, false, 4, null) : w(charSequence, str, i, false, 4, null);
            if (t < 0) {
                return null;
            }
            return l.f.a(Integer.valueOf(t), str);
        }
        c cVar = !z2 ? new c(e.a(i, 0), charSequence.length()) : e.d(e.b(i, n(charSequence)), 0);
        if (charSequence instanceof String) {
            int a = cVar.a();
            int b = cVar.b();
            int c = cVar.c();
            if (c < 0 ? a >= b : a <= b) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        String str2 = (String) obj2;
                        if (l.e(str2, 0, (String) charSequence, a, str2.length(), z)) {
                            break;
                        }
                    }
                    String str3 = (String) obj2;
                    if (str3 == null) {
                        if (a == b) {
                            break;
                        }
                        a += c;
                    } else {
                        return l.f.a(Integer.valueOf(a), str3);
                    }
                }
            }
        } else {
            int a2 = cVar.a();
            int b2 = cVar.b();
            int c2 = cVar.c();
            if (c2 < 0 ? a2 >= b2 : a2 <= b2) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it2.next();
                        String str4 = (String) obj;
                        if (z(str4, 0, charSequence, a2, str4.length(), z)) {
                            break;
                        }
                    }
                    String str5 = (String) obj;
                    if (str5 == null) {
                        if (a2 == b2) {
                            break;
                        }
                        a2 += c2;
                    } else {
                        return l.f.a(Integer.valueOf(a2), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final int n(CharSequence charSequence) {
        glide.f(charSequence, "$this$lastIndex");
        return charSequence.length() - 1;
    }

    public static final int o(CharSequence charSequence, char c, int i, boolean z) {
        glide.f(charSequence, "$this$indexOf");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(c, i);
        }
        return u(charSequence, new char[]{c}, i, z);
    }

    public static final int p(CharSequence charSequence, String str, int i, boolean z) {
        glide.f(charSequence, "$this$indexOf");
        glide.f(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        return r(charSequence, str, i, charSequence.length(), z, false, 16, null);
    }

    public static final int q(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        c d;
        if (!z2) {
            d = new c(e.a(i, 0), e.b(i2, charSequence.length()));
        } else {
            d = e.d(e.b(i, n(charSequence)), e.a(i2, 0));
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int a = d.a();
            int b = d.b();
            int c = d.c();
            if (c >= 0) {
                if (a > b) {
                    return -1;
                }
            } else if (a < b) {
                return -1;
            }
            while (!l.e((String) charSequence2, 0, (String) charSequence, a, charSequence2.length(), z)) {
                if (a == b) {
                    return -1;
                }
                a += c;
            }
            return a;
        }
        int a2 = d.a();
        int b2 = d.b();
        int c2 = d.c();
        if (c2 >= 0) {
            if (a2 > b2) {
                return -1;
            }
        } else if (a2 < b2) {
            return -1;
        }
        while (!z(charSequence2, 0, charSequence, a2, charSequence2.length(), z)) {
            if (a2 == b2) {
                return -1;
            }
            a2 += c2;
        }
        return a2;
    }

    public static /* synthetic */ int r(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return q(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static /* synthetic */ int s(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o(charSequence, c, i, z);
    }

    public static /* synthetic */ int t(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return p(charSequence, str, i, z);
    }

    public static final int u(CharSequence charSequence, char[] cArr, int i, boolean z) {
        boolean z2;
        glide.f(charSequence, "$this$indexOfAny");
        glide.f(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(l.i.f.j(cArr), i);
        }
        int a = e.a(i, 0);
        int n = n(charSequence);
        if (a > n) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(a);
            int length = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z2 = false;
                    break;
                }
                if (b.a(cArr[i2], charAt, z)) {
                    z2 = true;
                    break;
                }
                i2++;
            }
            if (z2) {
                return a;
            }
            if (a == n) {
                return -1;
            }
            a++;
        }
    }

    public static final int v(CharSequence charSequence, String str, int i, boolean z) {
        glide.f(charSequence, "$this$lastIndexOf");
        glide.f(str, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(str, i);
        }
        return q(charSequence, str, i, 0, z, true);
    }

    public static /* synthetic */ int w(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = n(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return v(charSequence, str, i, z);
    }

    public static final a<c> x(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        if (i2 >= 0) {
            final List c = l.i.e.c(strArr);
            return new l.p.c(charSequence, i, i2, new l.m.a.b<CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>() { // from class: kotlin.text.StringsKt__StringsKt$rangesDelimitedBy$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke((CharSequence) obj, ((Number) obj2).intValue());
                }

                public final Pair<Integer, Integer> invoke(CharSequence charSequence2, int i3) {
                    Pair m;
                    glide.f(charSequence2, "$receiver");
                    m = StringsKt__StringsKt.m(charSequence2, c, i3, z, false);
                    if (m != null) {
                        return l.f.a(m.getFirst(), Integer.valueOf(((String) m.getSecond()).length()));
                    }
                    return null;
                }
            });
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    public static /* synthetic */ a y(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return x(charSequence, strArr, i, z, i2);
    }

    public static final boolean z(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        glide.f(charSequence, "$this$regionMatchesImpl");
        glide.f(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!b.a(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }
}
