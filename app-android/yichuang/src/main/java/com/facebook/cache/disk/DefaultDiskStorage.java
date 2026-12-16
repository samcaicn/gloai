package com.facebook.cache.disk;

import android.os.Environment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.cache.a.a;
import com.facebook.cache.a.j;
import com.facebook.cache.disk.c;
import com.facebook.common.c.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DefaultDiskStorage implements com.facebook.cache.disk.c {
    private final File c;
    private final boolean d;
    private final File e;
    private final com.facebook.cache.a.a f;
    private final com.facebook.common.time.a g;
    private static final Class<?> b = DefaultDiskStorage.class;
    static final long a = TimeUnit.MINUTES.toMillis(30);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface FileType {
        public static final String CONTENT = ".cnt";
        public static final String TEMP = ".tmp";
    }

    public DefaultDiskStorage(File file, int i, com.facebook.cache.a.a aVar) {
        com.facebook.cache.a.a aVar2 = (com.facebook.cache.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.cache.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(file);
        this.c = file;
        this.d = a(file, aVar2);
        this.e = new File(file, a(i));
        this.f = aVar2;
        g();
        this.g = com.facebook.common.time.c.b();
    }

    private static boolean a(File file, com.facebook.cache.a.a aVar) {
        String str;
        com.facebook.cache.a.a aVar2 = (com.facebook.cache.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.cache.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = false;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory != null) {
                String file2 = externalStorageDirectory.toString();
                try {
                    str = file.getCanonicalPath();
                } catch (IOException e2) {
                    e = e2;
                    str = null;
                }
                try {
                    z = str.contains(file2);
                } catch (IOException e3) {
                    e = e3;
                    aVar2.a(a.EnumC0114a.OTHER, b, "failed to read folder to check if external: " + str, e);
                    return z;
                }
            }
        } catch (Exception e4) {
            aVar2.a(a.EnumC0114a.OTHER, b, "failed to get the external storage directory!", e4);
        }
        return z;
    }

    static String a(int i) {
        return String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "%s.ols%d.%d", "v2", 100, Integer.valueOf(i));
    }

    @Override // com.facebook.cache.disk.c
    public boolean a() {
        return this.d;
    }

    private void g() {
        boolean z = true;
        if (this.c.exists()) {
            if (this.e.exists()) {
                z = false;
            } else {
                com.facebook.common.c.a.b(this.c);
            }
        }
        if (z) {
            try {
                com.facebook.common.c.c.a(this.e);
            } catch (c.a unused) {
                this.f.a(a.EnumC0114a.WRITE_CREATE_DIR, b, "version directory could not be created: " + this.e, null);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class d extends IOException {
        public final long a;
        public final long b;

        public d(long j, long j2) {
            super("File was not written completely. Expected: " + j + ", found: " + j2);
            this.a = j;
            this.b = j2;
        }
    }

    File a(String str) {
        return new File(f(str));
    }

    private String d(String str) {
        return this.e + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    private File e(String str) {
        return new File(d(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a implements com.facebook.common.c.b {
        private final List<c.a> b;

        @Override // com.facebook.common.c.b
        public void a(File file) {
        }

        @Override // com.facebook.common.c.b
        public void c(File file) {
        }

        private a() {
            this.b = new ArrayList();
        }

        @Override // com.facebook.common.c.b
        public void b(File file) {
            c b = DefaultDiskStorage.this.b(file);
            if (b == null || b.a != FileType.CONTENT) {
                return;
            }
            this.b.add(new b(b.b, file));
        }

        public List<c.a> a() {
            return Collections.unmodifiableList(this.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class f implements com.facebook.common.c.b {
        private boolean b;

        private f() {
        }

        @Override // com.facebook.common.c.b
        public void a(File file) {
            if (this.b || !file.equals(DefaultDiskStorage.this.e)) {
                return;
            }
            this.b = true;
        }

        @Override // com.facebook.common.c.b
        public void b(File file) {
            if (this.b && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // com.facebook.common.c.b
        public void c(File file) {
            if (!DefaultDiskStorage.this.c.equals(file) && !this.b) {
                file.delete();
            }
            if (this.b && file.equals(DefaultDiskStorage.this.e)) {
                this.b = false;
            }
        }

        private boolean d(File file) {
            c b = DefaultDiskStorage.this.b(file);
            if (b == null) {
                return false;
            }
            if (b.a == FileType.TEMP) {
                return e(file);
            }
            com.facebook.common.internal.h.b(b.a == FileType.CONTENT);
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > DefaultDiskStorage.this.g.a() - DefaultDiskStorage.a;
        }
    }

    @Override // com.facebook.cache.disk.c
    public void b() {
        com.facebook.common.c.a.a(this.c, new f());
    }

    private void a(File file, String str) throws IOException {
        try {
            com.facebook.common.c.c.a(file);
        } catch (c.a e2) {
            this.f.a(a.EnumC0114a.WRITE_CREATE_DIR, b, str, e2);
            throw e2;
        }
    }

    @Override // com.facebook.cache.disk.c
    public c.b insert(String str, Object obj) throws IOException {
        c cVar = new c(FileType.TEMP, str);
        File e2 = e(cVar.b);
        if (!e2.exists()) {
            a(e2, "insert");
        }
        try {
            return new e(str, cVar.a(e2));
        } catch (IOException e3) {
            this.f.a(a.EnumC0114a.WRITE_CREATE_TEMPFILE, b, "insert", e3);
            throw e3;
        }
    }

    @Override // com.facebook.cache.disk.c
    public com.facebook.a.a a(String str, Object obj) {
        File a2 = a(str);
        if (!a2.exists()) {
            return null;
        }
        a2.setLastModified(this.g.a());
        return com.facebook.a.b.a(a2);
    }

    private String f(String str) {
        c cVar = new c(FileType.CONTENT, str);
        return cVar.a(d(cVar.b));
    }

    @Override // com.facebook.cache.disk.c
    public boolean b(String str, Object obj) {
        return query(str, false);
    }

    private boolean query(String str, boolean z) {
        File a2 = a(str);
        boolean exists = a2.exists();
        if (z && exists) {
            a2.setLastModified(this.g.a());
        }
        return exists;
    }

    @Override // com.facebook.cache.disk.c
    public long a(c.a aVar) {
        return a(((b) ZeusTransformUtils.preCheckCast((c.a) ZeusTransformUtils.wrapperContextForParams(aVar, c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c().c());
    }

    @Override // com.facebook.cache.disk.c
    public long b(String str) {
        return a(a(str));
    }

    private long a(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    @Override // com.facebook.cache.disk.c
    public void c() {
        com.facebook.common.c.a.a(this.c);
    }

    @Override // com.facebook.cache.disk.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public List<c.a> e() throws IOException {
        a aVar = new a();
        com.facebook.common.c.a.a(this.e, aVar);
        return aVar.a();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class b implements c.a {
        private final String a;
        private final com.facebook.a.b b;
        private long c;
        private long d;

        private b(String str, File file) {
            com.facebook.common.internal.h.a(file);
            this.a = (String) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = com.facebook.a.b.a(file);
            this.c = -1L;
            this.d = -1L;
        }

        @Override // com.facebook.cache.disk.c.a
        public String a() {
            return this.a;
        }

        @Override // com.facebook.cache.disk.c.a
        public long b() {
            if (this.d < 0) {
                this.d = this.b.c().lastModified();
            }
            return this.d;
        }

        public com.facebook.a.b c() {
            return this.b;
        }

        @Override // com.facebook.cache.disk.c.a
        public long d() {
            if (this.c < 0) {
                this.c = this.b.b();
            }
            return this.c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c b(File file) {
        c b2 = c.b(file);
        if (b2 != null && e(b2.b).equals(file.getParentFile())) {
            return b2;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String g(String str) {
        if (FileType.CONTENT.equals(str)) {
            return FileType.CONTENT;
        }
        if (FileType.TEMP.equals(str)) {
            return FileType.TEMP;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        public final String a;
        public final String b;

        private c(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public String toString() {
            return this.a + "(" + this.b + ")";
        }

        public String a(String str) {
            return str + File.separator + this.b + this.a;
        }

        public File a(File file) throws IOException {
            return File.createTempFile(this.b + ".", FileType.TEMP, file);
        }

        @Nullable
        public static c b(File file) {
            String g;
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            if (lastIndexOf <= 0 || (g = DefaultDiskStorage.g(name.substring(lastIndexOf))) == null) {
                return null;
            }
            String substring = name.substring(0, lastIndexOf);
            if (g.equals(FileType.TEMP)) {
                int lastIndexOf2 = substring.lastIndexOf(46);
                if (lastIndexOf2 <= 0) {
                    return null;
                }
                substring = substring.substring(0, lastIndexOf2);
            }
            return new c(g, substring);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class e implements c.b {
        final File a;
        private final String c;

        public e(String str, File file) {
            this.c = str;
            this.a = file;
        }

        @Override // com.facebook.cache.disk.c.b
        public void a(j jVar, Object obj) throws IOException {
            j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.a);
                try {
                    com.facebook.common.internal.c cVar = new com.facebook.common.internal.c(fileOutputStream);
                    jVar2.a(cVar);
                    cVar.flush();
                    long a = cVar.a();
                    fileOutputStream.close();
                    if (this.a.length() != a) {
                        throw new d(a, this.a.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e) {
                DefaultDiskStorage.this.f.a(a.EnumC0114a.WRITE_UPDATE_FILE_NOT_FOUND, DefaultDiskStorage.b, "updateResource", e);
                throw e;
            }
        }

        @Override // com.facebook.cache.disk.c.b
        public com.facebook.a.a a(Object obj) throws IOException {
            a.EnumC0114a enumC0114a;
            File a = DefaultDiskStorage.this.a(this.c);
            try {
                com.facebook.common.c.c.a(this.a, a);
                if (a.exists()) {
                    a.setLastModified(DefaultDiskStorage.this.g.a());
                }
                return com.facebook.a.b.a(a);
            } catch (c.d e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    enumC0114a = a.EnumC0114a.WRITE_RENAME_FILE_OTHER;
                } else if (ZeusTransformUtils.instanceOf(cause, c.C0115c.class)) {
                    enumC0114a = a.EnumC0114a.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND;
                } else if (ZeusTransformUtils.instanceOf(cause, FileNotFoundException.class)) {
                    enumC0114a = a.EnumC0114a.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND;
                } else {
                    enumC0114a = a.EnumC0114a.WRITE_RENAME_FILE_OTHER;
                }
                DefaultDiskStorage.this.f.a(enumC0114a, DefaultDiskStorage.b, "commit", e);
                throw e;
            }
        }

        @Override // com.facebook.cache.disk.c.b
        public boolean a() {
            return !this.a.exists() || this.a.delete();
        }
    }
}
