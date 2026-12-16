package q.e.f;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.impl.AndroidLoggerAdapter;

/* compiled from: AndroidLoggerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a implements q.e.a {
    public final ConcurrentMap<String, q.e.b> a = new ConcurrentHashMap();

    public static String b(String str) {
        int length = str.length();
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            int i2 = lastIndexOf + 1;
            if (length - i2 <= 23) {
                return str.substring(i2);
            }
        }
        return '*' + str.substring((length - 23) + 1);
    }

    public static String c(String str) {
        if (str == null) {
            return "null";
        }
        int length = str.length();
        if (length <= 23) {
            return str;
        }
        StringBuilder sb = new StringBuilder(26);
        int i2 = 0;
        int i3 = 0;
        do {
            int indexOf = str.indexOf(46, i2);
            if (indexOf == -1) {
                int i4 = length - i2;
                if (i3 != 0 && i3 + i4 <= 23) {
                    sb.append((CharSequence) str, i2, length);
                    return sb.toString();
                }
                return b(str);
            }
            sb.append(str.charAt(i2));
            if (indexOf - i2 > 1) {
                sb.append('*');
            }
            sb.append('.');
            i2 = indexOf + 1;
            i3 = sb.length();
        } while (i3 <= 23);
        return b(str);
    }

    @Override // q.e.a
    public q.e.b a(String str) {
        String c = c(str);
        q.e.b bVar = this.a.get(c);
        if (bVar != null) {
            return bVar;
        }
        q.e.b androidLoggerAdapter = new AndroidLoggerAdapter(c);
        q.e.b putIfAbsent = this.a.putIfAbsent(c, androidLoggerAdapter);
        return putIfAbsent == null ? androidLoggerAdapter : putIfAbsent;
    }
}
