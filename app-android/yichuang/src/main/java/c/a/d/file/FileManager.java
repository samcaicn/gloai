package c.a.d.file;

import android.util.Base64;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.e.d;
import kotlin.e.n;
import kotlin.io.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: FileManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u0010\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001c\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001e\u001a\u00020\u0004J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004J\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010\u0004J\u0018\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u0013\u001a\u00020\u0014J\u0016\u0010&\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u0016J\u0016\u0010&\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0016J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\u0016\u0010(\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\u0012\u0010)\u001a\u0004\u0018\u00010%2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u0010\u0010)\u001a\u0004\u0018\u00010%2\u0006\u0010\u001e\u001a\u00020\u0004J\u001c\u0010*\u001a\u0004\u0018\u00010+2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010,\u001a\u00020\u0016J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u0016J\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u0018J\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u0004J\u001a\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u00020\u0014J\u001a\u0010.\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020\u0014J\u0010\u00100\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0018J\u000e\u00100\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0004J\u001a\u00101\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u000e\u00102\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0018J\u000e\u00102\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0004J\u0016\u00103\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004J*\u00106\u001a\u0002072\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\u0014J*\u00106\u001a\u0002072\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00042\b\b\u0002\u00109\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\u0014J2\u00106\u001a\u0002072\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00142\b\b\u0002\u0010,\u001a\u00020\u0016H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006:"}, d2 = {"Lbytekn/foundation/io/file/FileManager;", "", "()V", "defaultCacheDir", "", "getDefaultCacheDir", "()Ljava/lang/String;", "separator", "getSeparator", "buildStats", "Lbytekn/foundation/io/file/FileMeta;", "file", "Ljava/io/File;", "closeQuietly", "", "closeable", "Lbytekn/foundation/io/file/KnCloseable;", "contentEncoding2Charset", "Ljava/nio/charset/Charset;", "contentEncoding", "Lbytekn/foundation/io/file/ContentEncoding;", "copyFile", "", "srcPathComponent", "Lbytekn/foundation/io/file/FilePathComponent;", "destPathComponent", "srcPath", "destPath", "exists", "pathComponent", "path", "fileName", "getFileChildrenList", "", "filePath", "inputStreamToString", "inputStream", "Lbytekn/foundation/io/file/FileInputStream;", "mkdir", "recursive", "moveFile", "openFileInputStream", "openFileOutputStream", "Lbytekn/foundation/io/file/FileOutputStream;", "append", "readDir", "readFile", "encoding", "remove", "renameFile", "touch", "unzip", "zipFilePath", "unzipFileFolderPath", "writeFile", "", "contents", "create", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FileManager {

    /* renamed from: a, reason: collision with root package name */
    public static final FileManager f259a = new FileManager();

    /* renamed from: b, reason: collision with root package name */
    private static final String f260b;

    /* renamed from: c, reason: collision with root package name */
    private static final String f261c;

    public static /* synthetic */ long a(FileManager fileManager, String str, String str2, boolean z, ContentEncoding contentEncoding, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            contentEncoding = ContentEncoding.Utf8;
        }
        return fileManager.a(str, str2, z, contentEncoding);
    }

    public static /* synthetic */ FileOutputStream a(FileManager fileManager, FilePathComponent filePathComponent, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return fileManager.a(filePathComponent, z);
    }

    public static /* synthetic */ FileOutputStream a(FileManager fileManager, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return fileManager.b(str, z);
    }

    public static /* synthetic */ String a(FileManager fileManager, FileInputStream fileInputStream, ContentEncoding contentEncoding, int i, Object obj) {
        if ((i & 2) != 0) {
            contentEncoding = ContentEncoding.Utf8;
        }
        return fileManager.a(fileInputStream, contentEncoding);
    }

    static {
        String str = File.separator;
        l.b(str, "File.separator");
        f260b = str;
        f261c = "";
    }

    private FileManager() {
    }

    public final String a() {
        return f260b;
    }

    public final List<FileMeta> a(String str) {
        l.d(str, "path");
        File[] listFiles = new File(str).getAbsoluteFile().listFiles();
        if (listFiles == null) {
            return null;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(listFiles.length), Collection.class, "com.byted.broadcast.lite");
        for (File file : listFiles) {
            FileManager fileManager = f259a;
            l.b(file, "it");
            collection.add(fileManager.a(file));
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    public final List<String> b(String str) {
        File absoluteFile;
        Boolean valueOf;
        if (str == null || (absoluteFile = new File(str).getAbsoluteFile()) == null || !absoluteFile.exists()) {
            return null;
        }
        if (!absoluteFile.isDirectory()) {
            return s.a();
        }
        List<String> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        File[] listFiles = absoluteFile.listFiles();
        if (listFiles != null) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(listFiles.length), Collection.class, "com.byted.broadcast.lite");
            for (File file : listFiles) {
                l.b(file, "it");
                if (file.isDirectory()) {
                    String name = file.getName();
                    l.b(name, "it.name");
                    if (!n.c((CharSequence) ZeusTransformUtils.preCheckCast(name, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("__MACOSX", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        List<String> b2 = f259a.b(file.getAbsolutePath());
                        valueOf = b2 != null ? Boolean.valueOf(list.addAll((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite"))) : null;
                    } else {
                        valueOf = ab.a;
                    }
                } else {
                    String absolutePath = file.getAbsolutePath();
                    l.b(absolutePath, "it.absolutePath");
                    valueOf = Boolean.valueOf(list.add(absolutePath));
                }
                collection.add(valueOf);
            }
        }
        return list;
    }

    public final FileMeta c(String str) {
        l.d(str, "path");
        return a(new File(str));
    }

    public final String d(String str) {
        if (str != null) {
            return new File(str).getName();
        }
        return null;
    }

    public final FileMeta a(FilePathComponent filePathComponent) {
        String f273b;
        if (filePathComponent == null || (f273b = filePathComponent.getF273b()) == null) {
            return null;
        }
        return c(f273b);
    }

    private final FileMeta a(File file) {
        FileType fileType = (FileType) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(new a(file), Function0.class, "com.byted.broadcast.lite")).invoke(), FileType.class, "com.byted.broadcast.lite");
        String name = file.getName();
        l.b(name, "file.name");
        return new FileMeta(name, new FilePathComponent(file.getAbsolutePath()), new FilePathComponent(file.getCanonicalPath()), Double.valueOf(0.0d), Double.valueOf(file.lastModified()), Long.valueOf(file.length()), fileType);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lbytekn/foundation/io/file/FileType;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: c.a.d.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends m implements Function0<FileType> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f262a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(File file) {
            super(0);
            this.f262a = file;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FileType invoke() {
            return this.f262a.isDirectory() ? FileType.Directory : this.f262a.isFile() ? FileType.Regular : FileType.Unknown;
        }
    }

    public final String a(String str, ContentEncoding contentEncoding) {
        l.d(str, "path");
        l.d(contentEncoding, "encoding");
        File absoluteFile = new File(str).getAbsoluteFile();
        String a2 = s.a((Iterable) ZeusTransformUtils.preCheckCast(kotlin.io.n.a((Reader) ZeusTransformUtils.preCheckCast(new BufferedReader((Reader) ZeusTransformUtils.preCheckCast(new InputStreamReader((InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream(absoluteFile), InputStream.class, "com.byted.broadcast.lite"), (Charset) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(new c(contentEncoding), Function0.class, "com.byted.broadcast.lite")).invoke(), Charset.class, "com.byted.broadcast.lite")), Reader.class, "com.byted.broadcast.lite")), Reader.class, "com.byted.broadcast.lite")), Iterable.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("\n", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (contentEncoding != ContentEncoding.Base64) {
            return a2;
        }
        byte[] decode = Base64.decode(a2, 0);
        l.b(decode, "Base64.decode(content, Base64.DEFAULT)");
        return new String(decode, d.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/nio/charset/Charset;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: c.a.d.a.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m implements Function0<Charset> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ContentEncoding f264a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentEncoding contentEncoding) {
            super(0);
            this.f264a = contentEncoding;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Charset invoke() {
            if (e.f265a[this.f264a.ordinal()] == 1) {
                return d.f;
            }
            return d.b;
        }
    }

    private final long a(String str, String str2, boolean z, ContentEncoding contentEncoding, boolean z2) {
        String str3;
        File absoluteFile = new File(str).getAbsoluteFile();
        if (!absoluteFile.exists()) {
            if (!z) {
                return 0L;
            }
            absoluteFile.createNewFile();
        }
        if (contentEncoding == ContentEncoding.Base64) {
            if (z2) {
                StringBuilder sb = new StringBuilder();
                String a2 = a(str, ContentEncoding.Base64);
                if (a2 == null) {
                    a2 = "";
                }
                sb.append(a2);
                sb.append(str2);
                str2 = sb.toString();
            }
            Charset charset = d.b;
            if (str2 == null) {
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str2.getBytes(charset);
            l.b(bytes, "(this as java.lang.String).getBytes(charset)");
            str3 = Base64.encodeToString(bytes, 0);
            l.b(str3, "Base64.encodeToString(so…s.UTF_8), Base64.DEFAULT)");
            z2 = false;
        } else {
            if (e.f266b[contentEncoding.ordinal()] == 1) {
                Charset charset2 = d.b;
                if (str2 == null) {
                    throw new u("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes2 = str2.getBytes(charset2);
                l.b(bytes2, "(this as java.lang.String).getBytes(charset)");
                str2 = new String(bytes2, d.f);
            }
            str3 = str2;
        }
        try {
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new OutputStreamWriter((OutputStream) ZeusTransformUtils.preCheckCast(new FileOutputStream(absoluteFile, z2), OutputStream.class, "com.byted.broadcast.lite")), Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                OutputStreamWriter outputStreamWriter = (OutputStreamWriter) ZeusTransformUtils.preCheckCast(closeable, OutputStreamWriter.class, "com.byted.broadcast.lite");
                outputStreamWriter.write(str3);
                outputStreamWriter.flush();
                ab abVar = ab.a;
                kotlin.io.c.a(closeable, th);
                return str3.length();
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public final long a(String str, String str2, boolean z, ContentEncoding contentEncoding) {
        l.d(str, "path");
        l.d(str2, "contents");
        l.d(contentEncoding, "encoding");
        return a(str, str2, z, contentEncoding, false);
    }

    public final boolean e(String str) {
        l.d(str, "path");
        return new File(str).getAbsoluteFile().createNewFile();
    }

    public final boolean b(FilePathComponent filePathComponent) {
        l.d(filePathComponent, "pathComponent");
        String f273b = filePathComponent.getF273b();
        if (f273b != null) {
            return e(f273b);
        }
        return false;
    }

    public final boolean a(String str, boolean z) {
        l.d(str, "path");
        File absoluteFile = new File(str).getAbsoluteFile();
        return z ? absoluteFile.mkdirs() : absoluteFile.mkdir();
    }

    public final boolean f(String str) {
        if (str != null) {
            return new File(str).getAbsoluteFile().exists();
        }
        return false;
    }

    public final boolean c(FilePathComponent filePathComponent) {
        String f273b;
        if (filePathComponent == null || (f273b = filePathComponent.getF273b()) == null) {
            return false;
        }
        return f(f273b);
    }

    public final boolean g(String str) {
        l.d(str, "path");
        File file = new File(str);
        if (file.exists()) {
            File absoluteFile = file.getAbsoluteFile();
            l.b(absoluteFile, "file.absoluteFile");
            if (h.d(absoluteFile)) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(FilePathComponent filePathComponent) {
        String f273b;
        if (filePathComponent == null || (f273b = filePathComponent.getF273b()) == null) {
            return false;
        }
        return g(f273b);
    }

    public final boolean a(String str, String str2) {
        l.d(str, "srcPath");
        l.d(str2, "destPath");
        return new File(str).getAbsoluteFile().renameTo(new File(str2).getAbsoluteFile());
    }

    public final boolean a(FilePathComponent filePathComponent, FilePathComponent filePathComponent2) {
        if (filePathComponent == null || filePathComponent2 == null) {
            return false;
        }
        if (c(filePathComponent2)) {
            d(filePathComponent2);
        }
        File file = new File(filePathComponent.getF273b());
        File file2 = new File(filePathComponent2.getF273b());
        if (file.exists()) {
            return file.renameTo(file2);
        }
        return false;
    }

    public final FileInputStream h(String str) {
        l.d(str, "path");
        FileInputStream fileInputStream = new FileInputStream(new File(str).getAbsoluteFile());
        FileInputStream fileInputStream2 = new FileInputStream();
        fileInputStream2.a((InputStream) ZeusTransformUtils.preCheckCast(fileInputStream, InputStream.class, "com.byted.broadcast.lite"));
        return fileInputStream2;
    }

    public final FileInputStream e(FilePathComponent filePathComponent) {
        String f273b;
        if (filePathComponent == null || (f273b = filePathComponent.getF273b()) == null) {
            return null;
        }
        return h(f273b);
    }

    public final FileOutputStream b(String str, boolean z) {
        l.d(str, "path");
        FileOutputStream fileOutputStream = new FileOutputStream(new File(str).getAbsoluteFile(), z);
        FileOutputStream fileOutputStream2 = new FileOutputStream();
        fileOutputStream2.a(fileOutputStream);
        return fileOutputStream2;
    }

    public final FileOutputStream a(FilePathComponent filePathComponent, boolean z) {
        String f273b;
        if (filePathComponent == null || (f273b = filePathComponent.getF273b()) == null) {
            return null;
        }
        return b(f273b, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/nio/charset/Charset;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: c.a.d.a.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function0<Charset> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ContentEncoding f263a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ContentEncoding contentEncoding) {
            super(0);
            this.f263a = contentEncoding;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Charset invoke() {
            if (e.f267c[this.f263a.ordinal()] == 1) {
                return d.f;
            }
            return d.b;
        }
    }

    private final Charset a(ContentEncoding contentEncoding) {
        return (Charset) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(new b(contentEncoding), Function0.class, "com.byted.broadcast.lite")).invoke(), Charset.class, "com.byted.broadcast.lite");
    }

    public final String a(FileInputStream fileInputStream, ContentEncoding contentEncoding) {
        l.d(fileInputStream, "inputStream");
        l.d(contentEncoding, "contentEncoding");
        Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(new InputStreamReader(fileInputStream.a(), a(contentEncoding).name()), Closeable.class, "com.byted.broadcast.lite");
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
        try {
            InputStreamReader inputStreamReader = (InputStreamReader) ZeusTransformUtils.preCheckCast(closeable, InputStreamReader.class, "com.byted.broadcast.lite");
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            for (int read = inputStreamReader.read(cArr); read != -1; read = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, read);
            }
            String stringWriter2 = stringWriter.toString();
            l.b(stringWriter2, "writer.toString()");
            kotlin.io.c.a(closeable, th);
            return stringWriter2;
        } finally {
        }
    }

    public final boolean b(String str, String str2) {
        String canonicalPath;
        ZipInputStream zipInputStream;
        l.d(str, "zipFilePath");
        l.d(str2, "unzipFileFolderPath");
        ZipInputStream zipInputStream2 = (ZipInputStream) ZeusTransformUtils.preCheckCast((Object) null, ZipInputStream.class, "com.byted.broadcast.lite");
        File file = new File(str2);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            l.b(absolutePath, "dir.absolutePath");
            g(absolutePath);
        }
        try {
            try {
                canonicalPath = file.getCanonicalPath();
                zipInputStream = new ZipInputStream((InputStream) ZeusTransformUtils.preCheckCast(new BufferedInputStream((InputStream) ZeusTransformUtils.preCheckCast(new FileInputStream(str), InputStream.class, "com.byted.broadcast.lite")), InputStream.class, "com.byted.broadcast.lite"));
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                l.b(name, "szName");
                if (n.c((CharSequence) ZeusTransformUtils.preCheckCast(name, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("../", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    File file2 = new File(file, name);
                    String canonicalPath2 = file2.getCanonicalPath();
                    l.b(canonicalPath2, "canonicalDestPath");
                    l.b(canonicalPath, "canonicalDirPath");
                    if (!n.b(canonicalPath2, canonicalPath, false, 2, (Object) null)) {
                        throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnzipException("Entry is outside of the target dir: " + nextEntry.getName()), Throwable.class, "com.byted.broadcast.lite"));
                    }
                    if (nextEntry.isDirectory()) {
                        file2.mkdirs();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null && !parentFile.exists()) {
                            parentFile.mkdirs();
                        } else if (file2.exists()) {
                            file2.delete();
                        }
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream((OutputStream) ZeusTransformUtils.preCheckCast(new FileOutputStream(file2), OutputStream.class, "com.byted.broadcast.lite"));
                        w.b bVar = new w.b();
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int read = zipInputStream.read(bArr);
                            bVar.a = read;
                            if (read == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, bVar.a);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    }
                }
            }
            try {
                zipInputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return true;
        } catch (IOException e3) {
            e = e3;
            zipInputStream2 = zipInputStream;
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new UnzipException(message), Throwable.class, "com.byted.broadcast.lite"));
        } catch (Throwable th2) {
            th = th2;
            zipInputStream2 = zipInputStream;
            if (zipInputStream2 != null) {
                try {
                    zipInputStream2.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    public final void a(KnCloseable knCloseable) {
        KnCloseable knCloseable2 = (KnCloseable) ZeusTransformUtils.wrapperContextForParams(knCloseable, KnCloseable.class, "com.byted.broadcast.lite");
        l.d(knCloseable2, "closeable");
        try {
            knCloseable2.b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
