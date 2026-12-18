package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* compiled from: MediaType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class v {
    private static final Pattern a = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private static final Pattern b = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    private final String c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1595d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1596e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    private final String f1597f;

    private v(String str, String str2, String str3, @Nullable String str4) {
        this.c = str;
        this.f1595d = str2;
        this.f1596e = str3;
        this.f1597f = str4;
    }

    @Nullable
    public static v a(String str) {
        Matcher matcher = a.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String lowerCase = matcher.group(1).toLowerCase(Locale.US);
        String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
        Matcher matcher2 = b.matcher(str);
        String str2 = null;
        for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String group = matcher2.group(1);
            if (group != null && group.equalsIgnoreCase("charset")) {
                String group2 = matcher2.group(2);
                if (group2 != null) {
                    if (group2.startsWith("'") && group2.endsWith("'") && group2.length() > 2) {
                        group2 = group2.substring(1, group2.length() - 1);
                    }
                } else {
                    group2 = matcher2.group(3);
                }
                if (str2 != null && !group2.equalsIgnoreCase(str2)) {
                    return null;
                }
                str2 = group2;
            }
        }
        return new v(str, lowerCase, lowerCase2, str2);
    }

    public String a() {
        return this.f1595d;
    }

    public String b() {
        return this.f1596e;
    }

    @Nullable
    public Charset c() {
        return a((Charset) null);
    }

    @Nullable
    public Charset a(@Nullable Charset charset) {
        try {
            String str = this.f1597f;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String toString() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        return ZeusTransformUtils.instanceOf(obj, v.class) && ((v) ZeusTransformUtils.preCheckCast(obj, v.class, "com.byted.broadcast.lite")).c.equals(this.c);
    }

    public int hashCode() {
        return this.c.hashCode();
    }
}
