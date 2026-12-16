package sun.misc;

import java.io.File;
import java.net.URL;
import sun.net.www.ParseUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class FileURLMapper {
    String path;
    URL url;

    public FileURLMapper(URL url) {
        this.url = url;
    }

    public String getPath() {
        if (this.path != null) {
            return this.path;
        }
        String host = this.url.getHost();
        if (host == null || String.EMPTY.equals(host) || "localhost".equalsIgnoreCase(host)) {
            this.path = this.url.getFile();
            this.path = ParseUtil.decode(this.path);
        }
        return this.path;
    }

    public boolean exists() {
        String s = getPath();
        if (s == null) {
            return false;
        }
        File f = new File(s);
        return f.exists();
    }
}
