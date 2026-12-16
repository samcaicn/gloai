package WV;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.HttpURLConnection;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JD {
    public final C0733at a = new Object();

    public static void a(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str);
    }

    public static String b(File file) {
        FileReader fileReader = new FileReader(file);
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null && !readLine.trim().isEmpty()) {
                    String trim = readLine.trim();
                    if (trim.startsWith("--") && trim.length() >= 10) {
                        if (trim.matches("^[a-zA-Z0-9-]*$")) {
                            String substring = trim.substring(2);
                            bufferedReader.close();
                            fileReader.close();
                            return substring;
                        }
                        throw new RuntimeException("File has an illegal MIME boundary: ".concat(trim));
                    }
                    throw new RuntimeException("File does not have a MIME boundary");
                }
                throw new RuntimeException("File does not have a MIME boundary");
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            try {
                fileReader.close();
            } catch (Throwable unused2) {
            }
            throw th2;
        }
    }
}
