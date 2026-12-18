package glide.r_.a.q.y;

import android.os.Build;
import android.text.TextUtils;
import com.luxin.yichuang.view.tcq.VerticalScrollTextView;
import glide.r_.a.q.y.k;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: SpeechScrollMatcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k {
    public VerticalScrollTextView.h r;
    public int c = 0;
    public int d = 0;
    public int e = 3;

    /* renamed from: f, reason: collision with root package name */
    public long f400f = 0;
    public int g = 0;
    public float h = 7.0f;
    public long i = 0;
    public float j = 0.6f;
    public int k = 2;
    public boolean l = false;
    public int m = 0;
    public String n = "";
    public long o = 0;
    public int p = 0;
    public int q = 0;
    public final List<d> a = new ArrayList();
    public List<String> b = new ArrayList();

    /* compiled from: SpeechScrollMatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a {
        public int a;
        public int b;
        public int c;
        public String d;

        public a(int i, int i2, int i3, String str) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = str;
        }
    }

    /* compiled from: SpeechScrollMatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public boolean a;
        public int b;
        public int c;
        public float d;

        public b(boolean z, int i, int i2, float f2) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = f2;
        }
    }

    /* compiled from: SpeechScrollMatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c {
        public boolean a;
        public int b;
        public int c;
        public float d;

        public c(boolean z, int i, int i2, float f2) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = f2;
        }
    }

    /* compiled from: SpeechScrollMatcher.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class d {
        public long a;

        public d(String str, long j) {
            this.a = j;
        }
    }

    public static /* synthetic */ boolean B(long j, long j2, d dVar) {
        return j - dVar.a > j2;
    }

    public final boolean A(char c2) {
        return "，。！？；：\"\"''（）【】《》、".indexOf(c2) >= 0 || (c2 >= '!' && c2 <= '/') || ((c2 >= ':' && c2 <= '@') || ((c2 >= '[' && c2 <= '`') || (c2 >= '{' && c2 <= '~')));
    }

    public final int C(String str, String str2, int i) {
        int i2 = 0;
        if (i <= 0) {
            return 0;
        }
        if (i >= str2.length()) {
            return str.length();
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i2 >= str.length()) {
                break;
            }
            char charAt = str.charAt(i2);
            if (Character.isWhitespace(charAt) || A(charAt) || (i3 = i3 + 1) != i) {
                i4 = i2 + 1;
                i2 = i4;
            } else {
                int i5 = i2 + 1;
                glide.w_.a.m.a.b("aaee", "mapCleanedIndexToOriginal_找到的目标:" + charAt);
                while (i5 < str.length()) {
                    char charAt2 = str.charAt(i5);
                    if (!Character.isWhitespace(charAt2) && !A(charAt2)) {
                        break;
                    }
                    i5++;
                }
                glide.w_.a.m.a.b("aaee", "mapCleanedIndexToOriginal_找到的目标:" + charAt);
                i4 = i5;
            }
        }
        return Math.min(i4, str.length());
    }

    public c D(String str, boolean z) {
        b bVar;
        if (TextUtils.isEmpty(str)) {
            return new c(false, this.c, this.d, this.h);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (str.length() > 18) {
            str = str.substring(str.length() - 10);
        } else if (str.length() > 14) {
            str = str.substring(str.length() - 8);
        } else if (str.length() > 6) {
            str = str.substring(str.length() - 6);
        }
        glide.w_.a.m.a.b("aaxa", "要识别的文字_speechText:" + str);
        if (!z && L(str, currentTimeMillis)) {
            glide.w_.a.m.a.b("aaxa", "被拦截了的识别文字_speechText:" + str);
            return new c(false, this.c, this.d, this.h);
        }
        if (z) {
            this.l = true;
        }
        this.a.add(new d(str, currentTimeMillis));
        e(currentTimeMillis);
        if (z && this.l) {
            if (K(str)) {
                glide.w_.a.m.a.b("aaxx", "句末需要进行端点检测_speechText:" + str);
                bVar = k(str);
                glide.w_.a.m.a.b("aaxx", "句末端点检测策略:最终使用_matchInfo.lineInde:" + bVar.b);
                glide.w_.a.m.a.b("aaxx", "句末端点检测策略:最终使用_matchInfo.charIndex:" + bVar.c);
                this.m = this.m + 1;
            } else {
                bVar = new b(true, this.c, this.d, 1.0f);
            }
            this.l = false;
            int i = bVar.b;
            int i2 = this.c;
            if (i == i2 && bVar.c <= this.d) {
                bVar.a = false;
            }
            if (i < i2) {
                bVar.a = false;
            }
        } else {
            long currentTimeMillis2 = System.currentTimeMillis();
            glide.w_.a.m.a.b("aayy", "findBestMatch的识别文字_speechText:" + str);
            b i3 = i(str);
            glide.w_.a.m.a.b("aazs", "findBestMatch的识别时间:" + (System.currentTimeMillis() - currentTimeMillis2));
            glide.w_.a.m.a.b("aayy", "findBestMatch的识别时间:" + (System.currentTimeMillis() - currentTimeMillis2));
            glide.w_.a.m.a.b("aayy", "findBestMatch的识别结果_ matchInfo.isMatched:" + i3.a);
            glide.w_.a.m.a.b("aayy", "findBestMatch的识别结果_ matchInfo.lineIndex:" + i3.b);
            glide.w_.a.m.a.b("aayy", "findBestMatch的识别结果_ matchInfo.charIndex:" + i3.c);
            int i4 = i3.b;
            int i5 = this.c;
            if (i4 == i5 && i3.c <= this.d) {
                i3.a = false;
            }
            if (i4 < i5) {
                i3.a = false;
            }
            if (i3.a) {
                this.m = 0;
            }
            bVar = i3;
        }
        if (!bVar.a) {
            return new c(false, this.c, this.d, this.h);
        }
        if (z) {
            int i6 = bVar.b;
            int i7 = bVar.c;
        }
        VerticalScrollTextView.h hVar = this.r;
        if (hVar != null) {
            hVar.a(str, bVar.b, z);
        }
        this.c = bVar.b;
        this.d = bVar.c;
        this.i = currentTimeMillis;
        O(str, currentTimeMillis, z);
        P(currentTimeMillis, bVar);
        return new c(true, this.c, this.d, this.h);
    }

    public final b E(b bVar, String str) {
        String substring;
        String f2;
        int lastIndexOf;
        if (bVar.a && bVar.b < this.b.size()) {
            String str2 = this.b.get(bVar.b);
            String f3 = f(str);
            if (f3.length() >= 3 && (lastIndexOf = (f2 = f(str2)).lastIndexOf((substring = f3.substring(f3.length() - 3)))) >= 0) {
                int min = Math.min(substring.length(), f2.length() - lastIndexOf);
                int i = lastIndexOf + min;
                if (min >= 2) {
                    int min2 = Math.min(C(str2, f2, i), str2.length());
                    if (a(bVar, bVar.b, min2) <= str.length() + 5) {
                        return new b(true, bVar.b, min2, bVar.d + 0.1f);
                    }
                }
            }
        }
        return bVar;
    }

    public void F() {
        this.a.clear();
        this.c = 0;
        this.d = 0;
        this.f400f = 0L;
        this.g = 0;
        this.h = 7.0f;
        this.i = 0L;
        this.l = false;
        this.m = 0;
        this.n = "";
        this.o = 0L;
        this.p = 0;
        this.q = 0;
    }

    public void G(int i, int i2) {
        int max = Math.max(0, Math.min(i, this.b.size() - 1));
        this.c = max;
        if (max >= this.b.size()) {
            this.d = 0;
        } else {
            String str = this.b.get(this.c);
            this.d = Math.max(0, Math.min(i2, str != null ? str.length() : 0));
        }
    }

    public void H(int i) {
        this.e = Math.max(1, i);
    }

    public void I(VerticalScrollTextView.h hVar) {
        this.r = hVar;
    }

    public void J(List<String> list) {
        this.b = new ArrayList(list);
        F();
    }

    public final boolean K(String str) {
        return this.m < 2 && str.length() >= 4 && !v(str);
    }

    public final boolean L(String str, long j) {
        if (str.equals(this.n)) {
            long j2 = this.o;
            if (j - j2 > 2000) {
                return false;
            }
            int i = this.q + 1;
            this.q = i;
            if (j - j2 < 500 || i >= 1) {
                return true;
            }
        } else {
            this.q = 0;
        }
        return false;
    }

    public final float M(String str, String str2) {
        String str3 = str.length() < str2.length() ? str : str2;
        String str4 = str.length() >= str2.length() ? str : str2;
        int i = 0;
        for (char c2 : str3.toCharArray()) {
            if (str4.indexOf(c2) != -1) {
                i++;
            }
        }
        return i / Math.max(str.length(), str2.length());
    }

    public final b N(String str, int i) {
        int i2;
        String str2;
        String str3 = str;
        if (str.length() > 3 && i + 1 < this.b.size()) {
            String str4 = this.b.get(i);
            String str5 = "";
            int i3 = 1;
            while (true) {
                if (i3 >= 5) {
                    i2 = i;
                    break;
                }
                i2 = i + i3;
                if (i2 < this.b.size()) {
                    str5 = this.b.get(i2);
                    if (!TextUtils.isEmpty(str5)) {
                        break;
                    }
                }
                i3++;
            }
            String substring = str4.substring(Math.max(0, this.d - 4));
            String substring2 = str5.substring(0, Math.min(str5.length(), 10));
            String str6 = substring + substring2;
            String f2 = f(str6);
            String f3 = f(substring);
            int length = f3.length();
            glide.w_.a.m.a.b("aaee", "tryCrossLineMatch_combinedText:" + str6);
            if (f2.length() >= str.length()) {
                int i4 = 0;
                while (i4 <= f2.length() - str.length()) {
                    String substring3 = f2.substring(i4, str.length() + i4);
                    float c2 = c(substring3, str3);
                    glide.w_.a.m.a.b("aaee", "tryCrossLineMatch_substring:" + substring3);
                    glide.w_.a.m.a.b("aaee", "tryCrossLineMatch_cleanedSpeech:" + str3);
                    glide.w_.a.m.a.b("aaee", "tryCrossLineMatch_similarity:" + c2);
                    if (c2 > this.j) {
                        int length2 = str.length() + i4;
                        if (length2 <= length) {
                            int C = C(substring, f3, length2);
                            glide.w_.a.m.a.b("aaee", "tryCrossLineMatch当前行_remainingCurrentLine:" + substring);
                            glide.w_.a.m.a.b("aaee", "tryCrossLineMatch当前行_cleanedCurrentRemaining:" + f3);
                            glide.w_.a.m.a.b("aaee", "tryCrossLineMatch当前行_endPositionInCombined:" + length2);
                            glide.w_.a.m.a.b("aaee", "tryCrossLineMatch当前行_finalIndex:" + C);
                            if (this.b.get(i).length() >= C) {
                                return new b(true, i, C, c2);
                            }
                        } else {
                            int i5 = length2 - length;
                            String f4 = f(substring2);
                            if (i5 <= f4.length()) {
                                int C2 = C(substring2, f4, i5);
                                StringBuilder sb = new StringBuilder();
                                str2 = substring;
                                sb.append("tryCrossLineMatch下一行_nextLinePrefix:");
                                sb.append(substring2);
                                glide.w_.a.m.a.b("aaee", sb.toString());
                                glide.w_.a.m.a.b("aaee", "tryCrossLineMatch下一行_cleanedNextLinePrefix:" + f4);
                                glide.w_.a.m.a.b("aaee", "tryCrossLineMatch下一行_positionInNextLineCleaned:" + i5);
                                int min = Math.min(C2, str5.length());
                                glide.w_.a.m.a.b("aaee", "tryCrossLineMatch下一行_positionInNextLineCleaned:" + min);
                                if (this.b.get(i2).length() >= min) {
                                    return new b(true, i2, min, c2);
                                }
                                i4++;
                                str3 = str;
                                substring = str2;
                            }
                        }
                    }
                    str2 = substring;
                    i4++;
                    str3 = str;
                    substring = str2;
                }
            }
            return new b(false, i, 0, 0.0f);
        }
        return new b(false, i, 0, 0.0f);
    }

    public final void O(String str, long j, boolean z) {
        if (str.equals(this.n)) {
            this.p++;
        } else {
            this.p = 1;
            this.q = 0;
        }
        this.n = str;
        this.o = j;
        if (z) {
            this.p = 0;
            this.q = 0;
        }
    }

    public final void P(long j, b bVar) {
        int i = 0;
        for (int i2 = 0; i2 < bVar.b; i2++) {
            if (i2 < this.b.size()) {
                i += this.b.get(i2).length();
            }
        }
        int i3 = i + bVar.c;
        long j2 = this.f400f;
        if (j2 > 0 && j > j2) {
            float f2 = ((float) (j - j2)) / 1000.0f;
            int i4 = i3 - this.g;
            if (f2 > 0.0f && i4 > 0) {
                float f3 = ((i4 / f2) * 0.3f) + (0.7f * this.h);
                this.h = f3;
                this.h = Math.max(1.0f, Math.min(20.0f, f3));
            }
        }
        this.f400f = j;
        this.g = i3;
    }

    public final int a(b bVar, int i, int i2) {
        int i3 = bVar.b;
        if (i3 == i) {
            return Math.abs(i2 - bVar.c);
        }
        int min = Math.min(i3, i);
        int max = Math.max(bVar.b, i);
        int i4 = 0;
        while (min <= max && min < this.b.size()) {
            String str = this.b.get(min);
            i4 += min == bVar.b ? Math.max(0, str.length() - bVar.c) : min == i ? Math.max(0, i2) : str.length();
            min++;
        }
        return i4;
    }

    public final int b(String str, String str2) {
        int length = str.length();
        int length2 = str2.length();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) int.class, length + 1, length2 + 1);
        for (int i = 0; i <= length; i++) {
            iArr[i][0] = i;
        }
        for (int i2 = 0; i2 <= length2; i2++) {
            iArr[0][i2] = i2;
        }
        for (int i3 = 1; i3 <= length; i3++) {
            for (int i4 = 1; i4 <= length2; i4++) {
                int i5 = i3 - 1;
                int i6 = i4 - 1;
                if (str.charAt(i5) == str2.charAt(i6)) {
                    iArr[i3][i4] = iArr[i5][i6];
                } else {
                    iArr[i3][i4] = Math.min(Math.min(iArr[i5][i4], iArr[i3][i6]), iArr[i5][i6]) + 1;
                }
            }
        }
        return iArr[length][length2];
    }

    public final float c(String str, String str2) {
        float f2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0.0f;
        }
        int abs = Math.abs(str.length() - str2.length());
        int max = Math.max(str.length(), str2.length());
        if (str.contains(str2) || str2.contains(str)) {
            f2 = abs;
        } else {
            if (abs > Math.min(str.length(), str2.length())) {
                return M(str, str2);
            }
            f2 = b(str, str2);
        }
        return 1.0f - (f2 / max);
    }

    public final String d(String str) {
        if (!this.n.isEmpty()) {
            if (str.contains(this.n)) {
                return str.replace(this.n, "");
            }
            float M = M(str, this.n);
            glide.w_.a.m.a.b("aazz", "findBestMatch_lastMatchedSpeechText:" + this.n);
            glide.w_.a.m.a.b("aazz", "findBestMatch_speechText:" + str);
            glide.w_.a.m.a.b("aazz", "findBestMatch_similarity:" + M);
            if (M >= 0.5f) {
                return r(this.n, str);
            }
        }
        return "";
    }

    public final void e(final long j) {
        if (Build.VERSION.SDK_INT >= 24) {
            final long j2 = 30000;
            this.a.removeIf(new Predicate() { // from class: glide.r_.a.q.y.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return k.B(j, j2, (k.d) obj);
                }
            });
        }
    }

    public final String f(String str) {
        return TextUtils.isEmpty(str) ? "" : g(str).replaceAll("[\\s\\p{Punct}]+", "").toLowerCase();
    }

    public final String g(String str) {
        return str.replaceAll("零", "0").replaceAll("一", "1").replaceAll("二", "2").replaceAll("三", "3").replaceAll("四", "4").replaceAll("五", "5").replaceAll("六", "6").replaceAll("七", "7").replaceAll("八", "8").replaceAll("九", "9").replaceAll("十", "10");
    }

    public final int h(String str) {
        int i;
        glide.w_.a.m.a.b("aaxx", "当前行_currentMatchedLine：" + this.c);
        glide.w_.a.m.a.b("aaxx", "当前行_currentMatchedChar：" + this.d);
        return (this.c >= this.b.size() || this.d >= str.length() || (i = this.c) <= 0) ? this.c : i - 1;
    }

    public final b i(String str) {
        float f2;
        boolean z;
        int C;
        glide.w_.a.m.a.b("aaxa", "findBestMatch_speechText:" + str);
        if (this.b.isEmpty()) {
            this.n = str;
            return new b(false, 0, 0, 0.0f);
        }
        String f3 = f(str);
        if (f3.length() < this.k) {
            this.n = str;
            return new b(false, this.c, this.d, 0.0f);
        }
        String d2 = d(str);
        glide.w_.a.m.a.b("aaee", "getDifferentSuffix_completeSpeech:" + d2);
        if (!TextUtils.isEmpty(d2)) {
            int size = this.b.size();
            int i = this.c;
            if (size > i) {
                String str2 = this.b.get(i);
                String f4 = f(str2);
                int indexOf = f4.indexOf(d2);
                glide.w_.a.m.a.b("aaee", "简单匹配当前行_cleanedIndex:" + indexOf);
                if (indexOf >= 0 && (C = C(str2, f4, indexOf + d2.length())) <= str2.length() && C > this.d) {
                    glide.w_.a.m.a.b("aaee", "简单匹配当前行_endIndex:" + C);
                    this.n = str;
                    return new b(true, this.c, C, 0.85f);
                }
            }
            b N = N(f3, this.c);
            if (N.a) {
                glide.w_.a.m.a.b("aaee", "tryCrossLineMatch_matchInfo.lineIndex:" + N.b + ",matchInfo.charIndex:" + N.c);
                return N;
            }
        }
        this.n = str;
        b bVar = new b(false, this.c, this.d, 0.0f);
        b l = l(f3);
        if (l.a) {
            f2 = l.d;
            bVar = l;
        } else {
            f2 = 0.0f;
        }
        glide.w_.a.m.a.b("aatr", "findCurrentLineContinuousMatch_bestMatch.lineIndex:" + bVar.b);
        glide.w_.a.m.a.b("aatr", "findCurrentLineContinuousMatch_bestMatch.charIndex:" + bVar.c);
        if (f2 > this.j * 0.9f) {
            bVar.a = true;
            return bVar;
        }
        for (int i2 = this.c; i2 < this.c + 3 && i2 < this.b.size(); i2++) {
            if (TextUtils.isEmpty(this.b.get(i2))) {
                z = true;
                break;
            }
        }
        z = false;
        int min = z ? Math.min(this.b.size() - 1, this.c + this.e + 1) : Math.min(this.b.size() - 1, this.c + this.e);
        glide.w_.a.m.a.b("aaxa", "findBestMatch_currentMatchedLine:" + this.c);
        glide.w_.a.m.a.b("aaxa", "findBestMatch_searchEndLine:" + min);
        glide.w_.a.m.a.b("aaee", "findMatchInLineWithCrossLine_执行了多行查找:");
        for (int i3 = this.c; i3 <= min; i3++) {
            if (!TextUtils.isEmpty(this.b.get(i3))) {
                b n = n(f3, i3);
                if (n.a && n.d > f2 && z(n, f3)) {
                    float f5 = n.d;
                    if (i3 == this.c && f5 > this.j * 1.0f) {
                        n.a = true;
                        return n;
                    }
                    f2 = f5;
                    bVar = n;
                }
            }
        }
        if (f2 < this.j) {
            return new b(false, this.c, this.d, 0.0f);
        }
        bVar.a = true;
        return bVar;
    }

    public final b j(String str, String str2, List<a> list) {
        int length = str.length();
        int length2 = str2.length();
        int min = Math.min(length, length2);
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        for (int i3 = this.k; i3 <= min; i3++) {
            for (int i4 = 0; i4 <= length2 - i3; i4++) {
                int i5 = i4 + i3;
                float c2 = c(str, str2.substring(i4, i5));
                a t = t(list, i5);
                if (t != null) {
                    int i6 = t.a;
                    int i7 = this.c;
                    if (i6 > i7 || (i6 == i7 && p(t, i5) >= this.d)) {
                        c2 += 0.1f;
                    }
                    if (c2 > f2) {
                        i = t.a;
                        i2 = p(t, i5);
                        f2 = c2;
                    }
                }
            }
        }
        return new b(f2 >= this.j, i, i2, f2);
    }

    public final b k(String str) {
        float f2 = 0.0f;
        if (this.b.isEmpty()) {
            return new b(false, 0, 0, 0.0f);
        }
        String f3 = f(str);
        char c2 = 2;
        if (f3.length() < 2) {
            return i(str);
        }
        int i = 4;
        String substring = f3.length() > 8 ? f3.substring(f3.length() - 6) : f3.length() > 4 ? f3.substring(f3.length() / 3) : f3;
        glide.w_.a.m.a.b("aaxx", "句末端点检测策略_使用的搜索文本_speechEndPart:" + substring);
        b bVar = new b(false, this.c, this.d, 0.0f);
        int min = Math.min(2, this.e);
        int h = h(substring);
        int i2 = 1;
        int min2 = Math.min(this.b.size() - 1, min + h);
        glide.w_.a.m.a.b("aaxx", "calculateSimilarity_startLine:" + h);
        while (h <= min2) {
            b[] bVarArr = new b[i];
            glide.w_.a.m.a.b("aaxx", "calculateSimilarity_lineIndex:" + h);
            String str2 = this.b.get(h);
            if (!TextUtils.isEmpty(str2)) {
                f(str2);
                bVarArr[c2] = m(substring, h, 1.1f);
            }
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= i) {
                    break;
                }
                b bVar2 = bVarArr[i3];
                i4 += i2;
                if (bVar2 != null) {
                    glide.w_.a.m.a.b("aaxx", "句末端点检测策略:" + i4 + "_candidate.lineInde:" + bVar2.b);
                    glide.w_.a.m.a.b("aaxx", "句末端点检测策略:" + i4 + "_candidate.charIndex:" + bVar2.c);
                }
                if (bVar2 != null && bVar2.a && bVar2.d > f2 && !w(bVar2) && y(bVar2, f3)) {
                    f2 = bVar2.d;
                    if (h == this.c && f2 > this.j * 1.3f) {
                        bVar = bVar2;
                        break;
                    }
                    bVar = bVar2;
                }
                i3++;
                i = 4;
                i2 = 1;
            }
            if (h == this.c && f2 > this.j * 1.3f) {
                break;
            }
            h++;
            c2 = 2;
            i = 4;
            i2 = 1;
        }
        float f4 = this.j;
        if (f2 < 1.2f * f4 && this.c > 0 && f2 < f4) {
            int min3 = Math.min(this.d + (f3.length() / 3), this.c < this.b.size() ? this.b.get(this.c).length() : this.d);
            int i5 = this.c;
            float f5 = this.j;
            bVar = new b(true, i5, min3, f5);
            f2 = f5;
        }
        if (!bVar.a || f2 < this.j * 0.8f) {
            return bVar;
        }
        if (w(bVar)) {
            int i6 = this.d;
            bVar = new b(true, this.c, Math.max(i6, Math.min((f3.length() / 3) + i6, this.c < this.b.size() ? this.b.get(this.c).length() : this.d)), f2 * 0.9f);
        }
        if (x(bVar, str)) {
            return new b(true, this.c, Math.min(this.d + (str.length() / 2), this.c < this.b.size() ? this.b.get(this.c).length() : this.d), f2 * 0.9f);
        }
        b E = E(bVar, str);
        if (!E.a || x(E, str)) {
            return new b(true, bVar.b, Math.min(bVar.c, this.d + f3.length() + 3), bVar.d);
        }
        return E;
    }

    public final b l(String str) {
        if (this.c >= this.b.size() || this.d < 0) {
            return new b(false, this.c, this.d, 0.0f);
        }
        String str2 = this.b.get(this.c);
        if (TextUtils.isEmpty(str2) || this.d >= str2.length()) {
            return new b(false, this.c, this.d, 0.0f);
        }
        glide.w_.a.m.a.b("aatr", "findCurrentLineContinuousMatch_currentMatchedChar:" + this.d);
        String f2 = f(str);
        String substring = str2.substring(this.d);
        String f3 = f(substring);
        return (f3.length() < 2 || f2.length() < 2) ? new b(false, this.c, this.d, 0.0f) : o(f2, f3, substring);
    }

    public final b m(String str, int i, float f2) {
        String str2;
        int i2;
        int i3;
        int i4 = this.c;
        if ((i == i4 || i == i4 - 1 || i == i4 + 1) && i < this.b.size()) {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList = new ArrayList();
            int min = Math.min(2, this.b.size() - i);
            int i5 = i + min;
            int i6 = this.c;
            if (i5 > i6 + 2) {
                min = Math.max(0, (i6 + 2) - i);
            }
            int i7 = 0;
            for (int i8 = i; i8 < Math.min(this.b.size(), i + min); i8++) {
                if (TextUtils.isEmpty(this.b.get(i8))) {
                    i7++;
                }
            }
            int min2 = Math.min(min + i7, this.b.size() - i);
            for (int i9 = 0; i9 < min2; i9++) {
                int i10 = i + i9;
                if (i10 >= this.b.size()) {
                    break;
                }
                String str3 = this.b.get(i10);
                String f3 = f(str3);
                arrayList.add(new a(i10, sb.length(), sb.length() + f3.length(), str3));
                sb.append(f3);
            }
            String sb2 = sb.toString();
            if (sb2.length() < this.k) {
                return new b(false, i, 0, 0.0f);
            }
            int length = str.length();
            int length2 = sb2.length();
            int i11 = this.c;
            int max = i != i11 ? i11 < this.b.size() ? Math.max(0, this.b.get(this.c).length() - 4) : 0 : Math.max(0, this.d - 3);
            int min3 = Math.min(length2, max + length + 4);
            glide.w_.a.m.a.b("aaxx", "calculateSimilarity_crossLineString:" + sb2);
            glide.w_.a.m.a.b("aaxx", "calculateSimilarity_searchStartPos:" + max);
            glide.w_.a.m.a.b("aaxx", "calculateSimilarity_startLineIndex:" + i);
            int min4 = Math.min(3, length);
            int i12 = i;
            int i13 = 0;
            float f4 = 0.0f;
            while (min4 <= Math.min(length, length2)) {
                int i14 = max;
                while (true) {
                    if (i14 > Math.min(min3, length2 - min4)) {
                        str2 = sb2;
                        i2 = length;
                        i3 = max;
                        break;
                    }
                    int i15 = i14 + min4;
                    int i16 = i13;
                    String substring = sb2.substring(i14, i15);
                    str2 = sb2;
                    float c2 = c(str, substring) * f2;
                    i2 = length;
                    StringBuilder sb3 = new StringBuilder();
                    i3 = max;
                    sb3.append("calculateSimilarity_searchText:");
                    sb3.append(str);
                    glide.w_.a.m.a.b("aaxx", sb3.toString());
                    glide.w_.a.m.a.b("aaxx", "calculateSimilarity_textWindow:" + substring);
                    glide.w_.a.m.a.b("aaxx", "calculateSimilarity_similarity:" + c2);
                    float f5 = c2 + ((((float) i15) / ((float) length2)) * 0.1f);
                    a t = t(arrayList, i15);
                    if (t != null) {
                        float max2 = Math.max(0.0f, f5 - (Math.abs(t.a - this.c) * 0.1f));
                        if (max2 > f4) {
                            i12 = t.a;
                            i13 = p(t, i15);
                            f4 = max2;
                        } else {
                            i13 = i16;
                        }
                        if (max2 > 1.0f) {
                            break;
                        }
                    } else {
                        i13 = i16;
                    }
                    i14++;
                    length = i2;
                    sb2 = str2;
                    max = i3;
                }
                min4++;
                length = i2;
                sb2 = str2;
                max = i3;
            }
            b bVar = new b(f4 >= this.j * 1.0f, i12, i13, f4);
            return (!bVar.a || u(bVar, str)) ? bVar : new b(false, i, 0, 0.0f);
        }
        return new b(false, i, 0, 0.0f);
    }

    public final b n(String str, int i) {
        if (i >= this.b.size()) {
            return new b(false, i, 0, 0.0f);
        }
        b bVar = new b(false, i, 0, 0.0f);
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int min = Math.min(3, this.b.size() - i);
        for (int i2 = 0; i2 < min; i2++) {
            int i3 = i + i2;
            if (i3 >= this.b.size()) {
                break;
            }
            String str2 = this.b.get(i3);
            String f2 = f(str2);
            arrayList.add(new a(i3, sb.length(), sb.length() + f2.length(), str2));
            sb.append(f2);
        }
        String sb2 = sb.toString();
        if (sb2.length() < this.k) {
            return bVar.a ? bVar : new b(false, i, 0, 0.0f);
        }
        b j = j(str, sb2, arrayList);
        return (!j.a || (bVar.a && j.d <= bVar.d)) ? bVar.a ? bVar : new b(false, i, 0, 0.0f) : j;
    }

    public final b o(String str, String str2, String str3) {
        int min = Math.min(str.length(), str2.length());
        glide.w_.a.m.a.b("aatr", "findTailAlignMatch_speech:" + str);
        glide.w_.a.m.a.b("aatr", "findTailAlignMatch_remaining:" + str2);
        glide.w_.a.m.a.b("aatr", "findTailAlignMatch_maxPossibleMatch:" + min);
        int min2 = Math.min(min, 10);
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (min2 < 2) {
                min2 = i;
                break;
            }
            if (min2 <= str.length() && min2 <= str2.length()) {
                String substring = str.substring(str.length() - min2);
                String substring2 = str2.substring(0, min2);
                float c2 = c(substring, substring2);
                glide.w_.a.m.a.b("aatr", "findTailAlignMatch_len" + min2 + "_speechTail:" + substring + ", textHead:" + substring2 + ", similarity:" + c2);
                if (substring.equals(substring2)) {
                    c2 += 0.6f;
                    glide.w_.a.m.a.b("aatr", "findTailAlignMatch_perfect_match_bonus:" + c2);
                } else if (str2.startsWith(substring)) {
                    c2 += 0.4f;
                    glide.w_.a.m.a.b("aatr", "findTailAlignMatch_startsWith_bonus:" + c2);
                }
                if (c2 >= 0.75f) {
                    i2 = str.length() - min2;
                    glide.w_.a.m.a.b("aatr", "findTailAlignMatch_high_quality_found: similarity=" + c2 + ", length=" + min2);
                    f2 = c2;
                    break;
                }
                if (c2 > f2) {
                    i2 = str.length() - min2;
                    glide.w_.a.m.a.b("aatr", "findTailAlignMatch_update_best: similarity=" + c2 + ", length=" + min2);
                    i = min2;
                    f2 = c2;
                }
            }
            min2--;
        }
        glide.w_.a.m.a.b("aatr", "findTailAlignMatch_final: bestSimilarity=" + f2 + ", bestMatchLength=" + min2 + ", bestSpeechStartIndex=" + i2);
        if (f2 <= 0.7f || min2 < 2) {
            return new b(false, this.c, this.d, 0.0f);
        }
        int C = C(str3, str2, min2);
        int i3 = this.d;
        int i4 = C + i3;
        if (i4 >= i3) {
            i3 = i4;
        }
        return new b(true, this.c, i3, f2 + 0.3f);
    }

    public final int p(a aVar, int i) {
        int i2 = i - aVar.b;
        String str = aVar.d;
        return C(str, f(str), i2);
    }

    public float q() {
        return this.h;
    }

    public final String r(String str, String str2) {
        int min = Math.min(str.length(), str2.length());
        for (int i = 0; i < min; i++) {
            String substring = str.substring(i);
            if (str2.startsWith(substring) && str2.contains(substring)) {
                return str2.replace(substring, "");
            }
        }
        return "";
    }

    public long s() {
        return this.i;
    }

    public final a t(List<a> list, int i) {
        for (a aVar : list) {
            if (i >= aVar.b && i <= aVar.c) {
                return aVar;
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public final boolean u(b bVar, String str) {
        if (!bVar.a) {
            return false;
        }
        int i = bVar.b - this.c;
        if (i == 0) {
            Math.abs(bVar.c - this.d);
        } else if (i <= 0) {
            return false;
        }
        return (i <= 1 || str.length() >= i * 5) && i <= 2;
    }

    public final boolean v(String str) {
        if (this.b.isEmpty() || this.c >= this.b.size() || this.d < 0) {
            return false;
        }
        if (this.d > this.b.get(this.c).length()) {
            return false;
        }
        String f2 = f(str);
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        int i2 = this.d - 1;
        glide.w_.a.m.a.b("aaee", "判断是否端点修复_currentMatchedChar:" + this.d);
        while (sb.length() < f2.length() && i >= 0) {
            String str2 = this.b.get(i);
            while (i2 >= 0 && sb.length() < f2.length()) {
                char charAt = str2.charAt(i2);
                if (!Character.isWhitespace(charAt) && !A(charAt)) {
                    sb.insert(0, charAt);
                }
                i2--;
            }
            if (sb.length() < f2.length() && i - 1 >= 0) {
                i2 = this.b.get(i).length() - 1;
            }
        }
        if (sb.length() != f2.length()) {
            return false;
        }
        glide.w_.a.m.a.b("aaee", "判断是否端点修复_collectedText:" + sb.toString());
        glide.w_.a.m.a.b("aaee", "判断是否端点修复_cleanedSpeechText:" + f2);
        if (sb.length() > 0 && f2.length() > 0 && sb.charAt(sb.length() - 1) != f2.charAt(f2.length() - 1)) {
            return false;
        }
        float c2 = c(sb.toString(), f2);
        glide.w_.a.m.a.b("aaee", "判断是否端点修复_similarity:" + c2);
        return c2 >= 0.7f;
    }

    public final boolean w(b bVar) {
        if (!bVar.a) {
            return false;
        }
        int i = bVar.b;
        int i2 = this.c;
        if (i < i2) {
            return true;
        }
        return i == i2 && bVar.c < this.d;
    }

    public final boolean x(b bVar, String str) {
        int max;
        if (!bVar.a) {
            return false;
        }
        int i = bVar.b;
        int i2 = this.c;
        if (i > i2) {
            int max2 = i2 < this.b.size() ? Math.max(0, this.b.get(this.c).length() - this.d) + 0 : 0;
            for (int i3 = this.c + 1; i3 < bVar.b; i3++) {
                if (i3 < this.b.size()) {
                    max2 += this.b.get(i3).length();
                }
            }
            max = max2 + bVar.c;
        } else {
            if (i != i2) {
                return true;
            }
            max = Math.max(0, bVar.c - this.d);
        }
        return max > str.length() * 3 || bVar.b - this.c > 2;
    }

    public final boolean y(b bVar, String str) {
        if (!bVar.a) {
            return false;
        }
        int abs = Math.abs(bVar.b - this.c);
        if (abs == 0) {
            return true;
        }
        if (abs > 1) {
            if (str.length() < 6) {
                return false;
            }
            if (str.length() < abs * 4) {
                return false;
            }
        }
        return abs != 1 || (str.length() >= 3 && bVar.d >= this.j * 1.1f);
    }

    public final boolean z(b bVar, String str) {
        boolean z;
        if (!bVar.a) {
            return false;
        }
        int abs = Math.abs(bVar.b - this.c);
        if (abs <= 1) {
            return true;
        }
        for (int i = this.c; i < this.c + 3 && i < this.b.size(); i++) {
            if (TextUtils.isEmpty(this.b.get(i))) {
                z = true;
                break;
            }
        }
        z = false;
        if (z) {
            if (abs > this.e + 1) {
                return false;
            }
        } else if (abs > this.e) {
            return false;
        }
        return abs <= 2 || str.length() <= 5;
    }
}
