package sun.nio.fs;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.spi.FileTypeDetector;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class AbstractFileTypeDetector extends FileTypeDetector {
    private static final String TSPECIALS = "()<>@,;:/[]?=\\\"";

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String implProbeContentType(Path path) throws IOException;

    @Override // java.nio.file.spi.FileTypeDetector
    public final String probeContentType(Path file) throws IOException {
        if (file == null) {
            throw new NullPointerException("'file' is null");
        }
        String result = implProbeContentType(file);
        if (result == null) {
            return null;
        }
        return parse(result);
    }

    private static String parse(String s) {
        int slash = s.indexOf(47);
        int semicolon = s.indexOf(59);
        if (slash < 0) {
            return null;
        }
        String type = s.substring(0, slash).trim().toLowerCase(Locale.ENGLISH);
        if (!isValidToken(type)) {
            return null;
        }
        String subtype = (semicolon < 0 ? s.substring(slash + 1) : s.substring(slash + 1, semicolon)).trim().toLowerCase(Locale.ENGLISH);
        if (!isValidToken(subtype)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(type.length() + subtype.length() + 1);
        sb.append(type);
        sb.append('/');
        sb.append(subtype);
        return sb.toString();
    }

    private static boolean isTokenChar(char c) {
        return c > ' ' && c < 127 && TSPECIALS.indexOf(c) < 0;
    }

    private static boolean isValidToken(String s) {
        int len = s.length();
        if (len == 0) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            if (!isTokenChar(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
