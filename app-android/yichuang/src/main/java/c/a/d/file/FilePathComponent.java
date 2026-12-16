package c.a.d.file;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FilePath.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lbytekn/foundation/io/file/FilePathComponent;", "", "component", "", "(Ljava/lang/String;)V", "getComponent", "()Ljava/lang/String;", "file", "Ljava/io/File;", "byAppending", "toString", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FilePathComponent {

    /* renamed from: a, reason: collision with root package name */
    private final File f272a;

    /* renamed from: b, reason: collision with root package name */
    private final String f273b;

    public FilePathComponent(String str) {
        this.f273b = str;
        this.f272a = str != null ? new File(str).getAbsoluteFile() : null;
    }

    /* renamed from: a, reason: from getter */
    public final String getF273b() {
        return this.f273b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[component=");
        sb.append(this.f273b);
        sb.append(", canonicalPath=");
        File file = this.f272a;
        sb.append(file != null ? file.getCanonicalPath() : null);
        sb.append(", absolutePath=");
        File file2 = this.f272a;
        sb.append(file2 != null ? file2.getAbsolutePath() : null);
        sb.append(']');
        return sb.toString();
    }

    public final FilePathComponent a(String str) {
        l.d(str, "component");
        if (this.f272a == null) {
            return null;
        }
        File absoluteFile = new File(this.f272a.getAbsolutePath(), str).getAbsoluteFile();
        l.b(absoluteFile, "File(file.absolutePath, component).absoluteFile");
        return new FilePathComponent(absoluteFile.getAbsolutePath());
    }
}
