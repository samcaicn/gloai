package o;

import gov.nist.core.Separators;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* compiled from: MediaType.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f83337d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f83338e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a, reason: collision with root package name */
    public final String f83339a;

    /* renamed from: b, reason: collision with root package name */
    public final String f83340b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f83341c;

    public c0(String str, String str2, String str3, @Nullable String str4) {
        this.f83339a = str;
        this.f83340b = str2;
        this.f83341c = str4;
    }

    public static c0 c(String str) {
        Matcher matcher = f83337d.matcher(str);
        if (!matcher.lookingAt()) {
            throw new IllegalArgumentException("No subtype found for: \"" + str + StringUtil.DOUBLE_QUOTE);
        }
        String group = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = group.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        String str2 = null;
        Matcher matcher2 = f83338e.matcher(str);
        for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                throw new IllegalArgumentException("Parameter is not formatted correctly: \"" + str.substring(end) + "\" for: \"" + str + StringUtil.DOUBLE_QUOTE);
            }
            String group2 = matcher2.group(1);
            if (group2 != null && group2.equalsIgnoreCase("charset")) {
                String group3 = matcher2.group(2);
                if (group3 == null) {
                    group3 = matcher2.group(3);
                } else if (group3.startsWith(Separators.QUOTE) && group3.endsWith(Separators.QUOTE) && group3.length() > 2) {
                    group3 = group3.substring(1, group3.length() - 1);
                }
                if (str2 != null && !group3.equalsIgnoreCase(str2)) {
                    throw new IllegalArgumentException("Multiple charsets defined: \"" + str2 + "\" and: \"" + group3 + "\" for: \"" + str + StringUtil.DOUBLE_QUOTE);
                }
                str2 = group3;
            }
        }
        return new c0(str, lowerCase, lowerCase2, str2);
    }

    @Nullable
    public static c0 d(String str) {
        try {
            return c(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Nullable
    public Charset a() {
        return b(null);
    }

    @Nullable
    public Charset b(@Nullable Charset charset) {
        try {
            String str = this.f83341c;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }

    public String e() {
        return this.f83340b;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof c0) && ((c0) obj).f83339a.equals(this.f83339a);
    }

    public int hashCode() {
        return this.f83339a.hashCode();
    }

    public String toString() {
        return this.f83339a;
    }
}
