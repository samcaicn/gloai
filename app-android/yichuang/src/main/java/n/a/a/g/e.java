package n.a.a.g;

import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import n.a.a.d.f;
import n.a.a.d.l;
import net.lingala.zip4j.exception.ZipException;

/* compiled from: Zip4jUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class e {
    public static void A(File file) {
        if (file != null) {
            if (x() && file.exists()) {
                try {
                    Runtime runtime = Runtime.getRuntime();
                    StringBuffer stringBuffer = new StringBuffer("attrib +H \"");
                    stringBuffer.append(file.getAbsolutePath());
                    stringBuffer.append("\"");
                    runtime.exec(stringBuffer.toString());
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            return;
        }
        throw new ZipException("input file is null. cannot set hidden file attribute");
    }

    public static void B(File file) {
        if (file != null) {
            if (file.exists()) {
                file.setReadOnly();
                return;
            }
            return;
        }
        throw new ZipException("input file is null. cannot set read only file attribute");
    }

    public static void C(File file) {
        if (file != null) {
            if (x() && file.exists()) {
                try {
                    Runtime runtime = Runtime.getRuntime();
                    StringBuffer stringBuffer = new StringBuffer("attrib +S \"");
                    stringBuffer.append(file.getAbsolutePath());
                    stringBuffer.append("\"");
                    runtime.exec(stringBuffer.toString());
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            return;
        }
        throw new ZipException("input file is null. cannot set archive file attribute");
    }

    public static boolean a(File file) {
        if (file != null) {
            return file.exists();
        }
        throw new ZipException("cannot check if file exists: input file is null");
    }

    public static boolean b(String str) {
        if (v(str)) {
            return a(new File(str));
        }
        throw new ZipException("path is null");
    }

    public static boolean c(String str) {
        if (v(str)) {
            if (b(str)) {
                try {
                    return new File(str).canRead();
                } catch (Exception unused) {
                    throw new ZipException("cannot read zip file");
                }
            }
            StringBuffer stringBuffer = new StringBuffer("file does not exist: ");
            stringBuffer.append(str);
            throw new ZipException(stringBuffer.toString());
        }
        throw new ZipException("path is null");
    }

    public static boolean d(String str) {
        if (v(str)) {
            File file = new File(str);
            if (file.exists()) {
                if (file.isDirectory()) {
                    if (file.canWrite()) {
                        return true;
                    }
                    throw new ZipException("no write access to output folder");
                }
                throw new ZipException("output folder is not valid");
            }
            try {
                file.mkdirs();
                if (file.isDirectory()) {
                    if (file.canWrite()) {
                        return true;
                    }
                    throw new ZipException("no write access to destination folder");
                }
                throw new ZipException("output folder is not valid");
            } catch (Exception unused) {
                throw new ZipException("Cannot create destination folder");
            }
        }
        throw new ZipException(new NullPointerException("output path is null"));
    }

    public static byte[] e(String str) {
        try {
            String g2 = g(str);
            if (g2.equals("Cp850")) {
                return str.getBytes("Cp850");
            }
            if (g2.equals("UTF8")) {
                return str.getBytes("UTF8");
            }
            return str.getBytes();
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        } catch (Exception e) {
            throw new ZipException(e);
        }
    }

    public static String f(byte[] bArr, boolean z) {
        if (z) {
            try {
                return new String(bArr, "UTF8");
            } catch (UnsupportedEncodingException unused) {
                return new String(bArr);
            }
        }
        return j(bArr);
    }

    public static String g(String str) {
        if (str != null) {
            try {
                return str.equals(new String(str.getBytes("Cp850"), "Cp850")) ? "Cp850" : str.equals(new String(str.getBytes("UTF8"), "UTF8")) ? "UTF8" : c.a;
            } catch (UnsupportedEncodingException unused) {
                return c.a;
            } catch (Exception unused2) {
                return c.a;
            }
        }
        throw new ZipException("input string is null, cannot detect charset");
    }

    public static long h(int i2) {
        int i3 = (i2 & 31) * 2;
        int i4 = (i2 >> 5) & 63;
        int i5 = (i2 >> 11) & 31;
        int i6 = (i2 >> 16) & 31;
        int i7 = ((i2 >> 21) & 15) - 1;
        int i8 = ((i2 >> 25) & 127) + 1980;
        Calendar calendar = Calendar.getInstance();
        calendar.set(i8, i7, i6, i5, i4, i3);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static long[] i() {
        return new long[]{67324752, 134695760, 33639248, 101010256, 84233040, 134630224, 134695760, 117853008, 101075792, 1, 39169};
    }

    public static String j(byte[] bArr) {
        try {
            return new String(bArr, "Cp850");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    public static int k(String str) {
        if (v(str)) {
            return l(str, g(str));
        }
        throw new ZipException("input string is null, cannot calculate encoded String length");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.nio.ByteBuffer] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.nio.ByteBuffer] */
    public static int l(String str, String str2) {
        if (v(str)) {
            if (v(str2)) {
                try {
                    if (str2.equals("Cp850")) {
                        str = ByteBuffer.wrap(str.getBytes("Cp850"));
                    } else if (str2.equals("UTF8")) {
                        str = ByteBuffer.wrap(str.getBytes("UTF8"));
                    } else {
                        str = ByteBuffer.wrap(str.getBytes(str2));
                    }
                } catch (UnsupportedEncodingException unused) {
                    str = ByteBuffer.wrap(str.getBytes());
                } catch (Exception e) {
                    throw new ZipException(e);
                }
                return str.limit();
            }
            throw new ZipException("encoding is not defined, cannot calculate string length");
        }
        throw new ZipException("input string is null, cannot calculate encoded String length");
    }

    public static f m(l lVar, String str) {
        if (lVar != null) {
            if (v(str)) {
                f n2 = n(lVar, str);
                if (n2 != null) {
                    return n2;
                }
                String replaceAll = str.replaceAll("\\\\", "/");
                f n3 = n(lVar, replaceAll);
                return n3 == null ? n(lVar, replaceAll.replaceAll("/", "\\\\")) : n3;
            }
            StringBuffer stringBuffer = new StringBuffer("file name is null, cannot determine file header for fileName: ");
            stringBuffer.append(str);
            throw new ZipException(stringBuffer.toString());
        }
        StringBuffer stringBuffer2 = new StringBuffer("zip model is null, cannot determine file header for fileName: ");
        stringBuffer2.append(str);
        throw new ZipException(stringBuffer2.toString());
    }

    public static f n(l lVar, String str) {
        if (lVar != null) {
            if (v(str)) {
                if (lVar.b() != null) {
                    if (lVar.b().a() != null) {
                        if (lVar.b().a().size() <= 0) {
                            return null;
                        }
                        ArrayList a = lVar.b().a();
                        for (int i2 = 0; i2 < a.size(); i2++) {
                            f fVar = (f) a.get(i2);
                            String k2 = fVar.k();
                            if (v(k2) && str.equalsIgnoreCase(k2)) {
                                return fVar;
                            }
                        }
                        return null;
                    }
                    StringBuffer stringBuffer = new StringBuffer("file Headers are null, cannot determine file header with exact match for fileName: ");
                    stringBuffer.append(str);
                    throw new ZipException(stringBuffer.toString());
                }
                StringBuffer stringBuffer2 = new StringBuffer("central directory is null, cannot determine file header with exact match for fileName: ");
                stringBuffer2.append(str);
                throw new ZipException(stringBuffer2.toString());
            }
            StringBuffer stringBuffer3 = new StringBuffer("file name is null, cannot determine file header with exact match for fileName: ");
            stringBuffer3.append(str);
            throw new ZipException(stringBuffer3.toString());
        }
        StringBuffer stringBuffer4 = new StringBuffer("zip model is null, cannot determine file header with exact match for fileName: ");
        stringBuffer4.append(str);
        throw new ZipException(stringBuffer4.toString());
    }

    public static long o(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                return -1L;
            }
            return file.length();
        }
        throw new ZipException("input file is null, cannot calculate file length");
    }

    public static String p(File file) {
        if (file != null) {
            if (file.isDirectory()) {
                return null;
            }
            return file.getName();
        }
        throw new ZipException("input file is null, cannot get file name");
    }

    public static ArrayList q(File file, boolean z) {
        if (file != null) {
            ArrayList arrayList = new ArrayList();
            List asList = Arrays.asList(file.listFiles());
            if (!file.canRead()) {
                return arrayList;
            }
            for (int i2 = 0; i2 < asList.size(); i2++) {
                File file2 = (File) asList.get(i2);
                if (file2.isHidden() && !z) {
                    return arrayList;
                }
                arrayList.add(file2);
                if (file2.isDirectory()) {
                    arrayList.addAll(q(file2, z));
                }
            }
            return arrayList;
        }
        throw new ZipException("input path is null, cannot read files in the directory");
    }

    public static int r(l lVar, f fVar) {
        if (lVar != null && fVar != null) {
            if (lVar.b() != null) {
                if (lVar.b().a() != null) {
                    if (lVar.b().a().size() <= 0) {
                        return -1;
                    }
                    String k2 = fVar.k();
                    if (v(k2)) {
                        ArrayList a = lVar.b().a();
                        for (int i2 = 0; i2 < a.size(); i2++) {
                            String k3 = ((f) a.get(i2)).k();
                            if (v(k3) && k2.equalsIgnoreCase(k3)) {
                                return i2;
                            }
                        }
                        return -1;
                    }
                    throw new ZipException("file name in file header is empty or null, cannot determine index of file header");
                }
                throw new ZipException("file Headers are null, cannot determine index of file header");
            }
            throw new ZipException("central directory is null, ccannot determine index of file header");
        }
        throw new ZipException("input parameters is null, cannot determine index of file header");
    }

    public static long s(File file, TimeZone timeZone) {
        if (file != null) {
            if (file.exists()) {
                return file.lastModified();
            }
            throw new ZipException("input file does not exist, cannot read last modified file time");
        }
        throw new ZipException("input file is null, cannot read last modified file time");
    }

    public static String t(String str, String str2, String str3) {
        String p2;
        if (v(str)) {
            if (v(str3)) {
                String path = new File(str3).getPath();
                String str4 = c.b;
                if (!path.endsWith(str4)) {
                    StringBuffer stringBuffer = new StringBuffer(String.valueOf(path));
                    stringBuffer.append(str4);
                    path = stringBuffer.toString();
                }
                String substring = str.substring(path.length());
                if (substring.startsWith(System.getProperty("file.separator"))) {
                    substring = substring.substring(1);
                }
                File file = new File(str);
                if (file.isDirectory()) {
                    StringBuffer stringBuffer2 = new StringBuffer(String.valueOf(substring.replaceAll("\\\\", "/")));
                    stringBuffer2.append("/");
                    p2 = stringBuffer2.toString();
                } else {
                    StringBuffer stringBuffer3 = new StringBuffer(String.valueOf(substring.substring(0, substring.lastIndexOf(file.getName())).replaceAll("\\\\", "/")));
                    stringBuffer3.append(file.getName());
                    p2 = stringBuffer3.toString();
                }
            } else {
                File file2 = new File(str);
                if (file2.isDirectory()) {
                    StringBuffer stringBuffer4 = new StringBuffer(String.valueOf(file2.getName()));
                    stringBuffer4.append("/");
                    p2 = stringBuffer4.toString();
                } else {
                    p2 = p(new File(str));
                }
            }
            if (v(str2)) {
                StringBuffer stringBuffer5 = new StringBuffer(String.valueOf(str2));
                stringBuffer5.append(p2);
                p2 = stringBuffer5.toString();
            }
            if (v(p2)) {
                return p2;
            }
            throw new ZipException("Error determining file name");
        }
        throw new ZipException("input file path/name is empty, cannot calculate relative file name");
    }

    public static String u(String str) {
        if (v(str)) {
            if (str.indexOf(System.getProperty("file.separator")) >= 0) {
                str = str.substring(str.lastIndexOf(System.getProperty("file.separator")));
            }
            return str.indexOf(DefaultDnsRecordDecoder.ROOT) > 0 ? str.substring(0, str.lastIndexOf(DefaultDnsRecordDecoder.ROOT)) : str;
        }
        throw new ZipException("zip file name is empty or null, cannot determine zip file name");
    }

    public static boolean v(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static boolean w(String str) {
        if (v(str)) {
            try {
                new String("a".getBytes(), str);
                return true;
            } catch (UnsupportedEncodingException unused) {
                return false;
            } catch (Exception e) {
                throw new ZipException(e);
            }
        }
        throw new ZipException("charset is null or empty, cannot check if it is supported");
    }

    public static boolean x() {
        return System.getProperty("os.name").toLowerCase().indexOf("win") >= 0;
    }

    public static long y(long j2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j2);
        if (calendar.get(1) < 1980) {
            return 2162688L;
        }
        return (calendar.get(13) >> 1) | ((r5 - 1980) << 25) | ((calendar.get(2) + 1) << 21) | (calendar.get(5) << 16) | (calendar.get(11) << 11) | (calendar.get(12) << 5);
    }

    public static void z(File file) {
        if (file != null) {
            if (x() && file.exists()) {
                try {
                    if (file.isDirectory()) {
                        Runtime runtime = Runtime.getRuntime();
                        StringBuffer stringBuffer = new StringBuffer("attrib +A \"");
                        stringBuffer.append(file.getAbsolutePath());
                        stringBuffer.append("\"");
                        runtime.exec(stringBuffer.toString());
                    } else {
                        Runtime runtime2 = Runtime.getRuntime();
                        StringBuffer stringBuffer2 = new StringBuffer("attrib +A \"");
                        stringBuffer2.append(file.getAbsolutePath());
                        stringBuffer2.append("\"");
                        runtime2.exec(stringBuffer2.toString());
                    }
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            return;
        }
        throw new ZipException("input file is null. cannot set archive file attribute");
    }
}
