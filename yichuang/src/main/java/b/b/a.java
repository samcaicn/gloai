package b.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.ArrayList;

/* compiled from: BdFile.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends File {

    /* renamed from: a, reason: collision with root package name */
    private static final b.a.b f175a = b.a.b.a();

    @Override // java.io.File
    public /* synthetic */ File[] listFiles(FileFilter fileFilter) {
        return a((FileFilter) ZeusTransformUtils.wrapperContextForParams(fileFilter, FileFilter.class, "com.byted.broadcast.lite"));
    }

    @Override // java.io.File
    public /* synthetic */ File[] listFiles(FilenameFilter filenameFilter) {
        return a((FilenameFilter) ZeusTransformUtils.wrapperContextForParams(filenameFilter, FilenameFilter.class, "com.byted.broadcast.lite"));
    }

    public a(String str) throws b.b.a_.a {
        super(f175a.a(str));
    }

    public a(String str, String str2) throws b.b.a_.a {
        super(f175a.a(str, str2));
    }

    @Override // java.io.File
    public String getParent() {
        String parent = super.getParent();
        if (parent == null) {
            return null;
        }
        try {
            return new a(parent).getPath();
        } catch (b.b.a_.a e) {
            b.d.b.b(e.toString());
            return null;
        }
    }

    @Override // java.io.File
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public a getParentFile() {
        String parent = super.getParent();
        if (parent == null) {
            return null;
        }
        try {
            return new a(parent);
        } catch (b.b.a_.a e) {
            b.d.b.b(e.toString());
            return null;
        }
    }

    @Override // java.io.File
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a getAbsoluteFile() {
        try {
            return new a(getAbsolutePath());
        } catch (b.b.a_.a e) {
            b.d.b.b(e.toString());
            return null;
        }
    }

    @Override // java.io.File
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public a[] listFiles() {
        String[] list = list();
        if (list == null) {
            return null;
        }
        int length = list.length;
        a[] aVarArr = new a[length];
        for (int i = 0; i < length; i++) {
            try {
                aVarArr[i] = new a(getPath(), list[i]);
            } catch (b.b.a_.a e) {
                b.d.b.b(e.toString());
            }
        }
        return aVarArr;
    }

    public a[] a(FilenameFilter filenameFilter) {
        FilenameFilter filenameFilter2 = (FilenameFilter) ZeusTransformUtils.wrapperContextForParams(filenameFilter, FilenameFilter.class, "com.byted.broadcast.lite");
        String[] list = list();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (filenameFilter2 == null || filenameFilter2.accept(this, str)) {
                try {
                    arrayList.add(new a(getPath(), str));
                } catch (b.b.a_.a e) {
                    b.d.b.b(e.toString());
                }
            }
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public a[] a(FileFilter fileFilter) {
        a aVar;
        FileFilter fileFilter2 = (FileFilter) ZeusTransformUtils.wrapperContextForParams(fileFilter, FileFilter.class, "com.byted.broadcast.lite");
        String[] list = list();
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            try {
                aVar = new a(getPath(), str);
            } catch (b.b.a_.a e) {
                b.d.b.b(e.toString());
                aVar = null;
            }
            if (fileFilter2 == null || fileFilter2.accept(aVar)) {
                arrayList.add(aVar);
            }
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }
}
