package jxl.biff;

import common.Logger;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import jxl.WorkbookSettings;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class EncodedURLHelper {
    public static /* synthetic */ Class class$jxl$biff$EncodedURLHelper;
    private static byte endOfSubdirectory;
    private static Logger logger;
    private static byte msDosDriveLetter;
    private static byte parentDirectory;
    private static byte sameDrive;
    private static byte unencodedUrl;

    static {
        Class cls = class$jxl$biff$EncodedURLHelper;
        if (cls == null) {
            cls = class$("jxl.biff.EncodedURLHelper");
            class$jxl$biff$EncodedURLHelper = cls;
        }
        logger = Logger.getLogger(cls);
        msDosDriveLetter = (byte) 1;
        sameDrive = (byte) 2;
        endOfSubdirectory = (byte) 3;
        parentDirectory = (byte) 4;
        unencodedUrl = (byte) 5;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    public static byte[] getEncodedURL(String str, WorkbookSettings workbookSettings) {
        if (str.startsWith("http:")) {
            return getURL(str, workbookSettings);
        }
        return getFile(str, workbookSettings);
    }

    private static byte[] getFile(String str, WorkbookSettings workbookSettings) {
        int i2;
        int max;
        String substring;
        int i3;
        ByteArray byteArray = new ByteArray();
        if (str.charAt(1) == ':') {
            byteArray.add(msDosDriveLetter);
            byteArray.add((byte) str.charAt(0));
            i2 = 2;
        } else {
            if (str.charAt(0) == '\\' || str.charAt(0) == '/') {
                byteArray.add(sameDrive);
            }
            i2 = 0;
        }
        while (true) {
            if (str.charAt(i2) != '\\' && str.charAt(i2) != '/') {
                break;
            }
            i2++;
        }
        while (i2 < str.length()) {
            int indexOf = str.indexOf(47, i2);
            int indexOf2 = str.indexOf(92, i2);
            if (indexOf != -1 && indexOf2 != -1) {
                max = Math.min(indexOf, indexOf2);
            } else {
                max = (indexOf == -1 || indexOf2 == -1) ? Math.max(indexOf, indexOf2) : 0;
            }
            if (max == -1) {
                substring = str.substring(i2);
                i3 = str.length();
            } else {
                substring = str.substring(i2, max);
                i3 = max + 1;
            }
            if (!substring.equals(DefaultDnsRecordDecoder.ROOT)) {
                if (substring.equals("..")) {
                    byteArray.add(parentDirectory);
                } else {
                    byteArray.add(StringHelper.getBytes(substring, workbookSettings));
                }
            }
            if (i3 < str.length()) {
                byteArray.add(endOfSubdirectory);
            }
            i2 = i3;
        }
        return byteArray.getBytes();
    }

    private static byte[] getURL(String str, WorkbookSettings workbookSettings) {
        ByteArray byteArray = new ByteArray();
        byteArray.add(unencodedUrl);
        byteArray.add((byte) str.length());
        byteArray.add(StringHelper.getBytes(str, workbookSettings));
        return byteArray.getBytes();
    }
}
