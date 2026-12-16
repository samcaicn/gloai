package q.b.b;

import javax.annotation.Nullable;
import org.jsoup.helper.ValidationException;

/* compiled from: Validate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e {
    public static void a(String str) {
        throw new ValidationException(str);
    }

    public static void b(boolean z) {
        if (z) {
            throw new ValidationException("Must be false");
        }
    }

    public static void c(boolean z, String str) {
        if (z) {
            throw new ValidationException(str);
        }
    }

    public static void d(boolean z) {
        if (!z) {
            throw new ValidationException("Must be true");
        }
    }

    public static void e(boolean z, String str) {
        if (!z) {
            throw new ValidationException(str);
        }
    }

    public static void f(Object[] objArr) {
        g(objArr, "Array must not contain any null objects");
    }

    public static void g(Object[] objArr, String str) {
        for (Object obj : objArr) {
            if (obj == null) {
                throw new ValidationException(str);
            }
        }
    }

    public static void h(@Nullable String str) {
        if (str == null || str.length() == 0) {
            throw new ValidationException("String must not be empty");
        }
    }

    public static void i(@Nullable String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new ValidationException(str2);
        }
    }

    public static void j(@Nullable String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new ValidationException(String.format("The '%s' parameter must not be empty.", str2));
        }
    }

    public static void k(@Nullable Object obj) {
        if (obj == null) {
            throw new ValidationException("Object must not be null");
        }
    }

    public static void l(@Nullable Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(str);
        }
    }

    public static void m(@Nullable Object obj, String str) {
        if (obj == null) {
            throw new ValidationException(String.format("The parameter '%s' must not be null.", str));
        }
    }
}
