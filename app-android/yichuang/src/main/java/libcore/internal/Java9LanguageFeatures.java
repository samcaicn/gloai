package libcore.internal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class Java9LanguageFeatures {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
    public interface Person {
        String name();

        default boolean isPalindrome() {
            return name().equals(reverse(name()));
        }

        default boolean isPalindromeIgnoreCase() {
            return name().equalsIgnoreCase(reverse(name()));
        }

        private default String reverse(String s) {
            return new StringBuilder(s).reverse().toString();
        }
    }

    @SafeVarargs
    public static <T> String toListString(T... values) {
        return toString(values).toString();
    }

    @SafeVarargs
    private static <T> List<String> toString(T... values) {
        List<String> result = new ArrayList<>();
        for (T value : values) {
            result.add(value.toString());
        }
        return result;
    }

    public <T> AtomicReference<T> createReference(T content) {
        return new AtomicReference<T>(content) { // from class: libcore.internal.Java9LanguageFeatures.1
        };
    }

    public static byte[] copy(byte[] bytes) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStream = new ByteArrayInputStream(bytes);
        while (true) {
            try {
                int value = inputStream.read();
                if (value != -1) {
                    byteArrayOutputStream.write(value);
                } else {
                    inputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }
}
