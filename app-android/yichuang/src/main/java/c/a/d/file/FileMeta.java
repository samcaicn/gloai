package c.a.d.file;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FileMeta.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010#\u001a\u00020\rHÆ\u0003JZ\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006,"}, d2 = {"Lbytekn/foundation/io/file/FileMeta;", "", "name", "", "absolutePath", "Lbytekn/foundation/io/file/FilePathComponent;", "canonicalPath", "createdAt", "", "modifiedAt", "size", "", "type", "Lbytekn/foundation/io/file/FileType;", "(Ljava/lang/String;Lbytekn/foundation/io/file/FilePathComponent;Lbytekn/foundation/io/file/FilePathComponent;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Lbytekn/foundation/io/file/FileType;)V", "getAbsolutePath", "()Lbytekn/foundation/io/file/FilePathComponent;", "getCanonicalPath", "getCreatedAt", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getModifiedAt", "getName", "()Ljava/lang/String;", "getSize", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getType", "()Lbytekn/foundation/io/file/FileType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Lbytekn/foundation/io/file/FilePathComponent;Lbytekn/foundation/io/file/FilePathComponent;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Lbytekn/foundation/io/file/FileType;)Lbytekn/foundation/io/file/FileMeta;", "equals", "", "other", "hashCode", "", "toString", "kn_io_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.d.a.f, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final /* data */ class FileMeta {

    /* renamed from: a, reason: collision with root package name and from toString */
    private final String name;

    /* renamed from: b, reason: collision with root package name and from toString */
    private final FilePathComponent absolutePath;

    /* renamed from: c, reason: collision with root package name and from toString */
    private final FilePathComponent canonicalPath;

    /* renamed from: d, reason: from toString */
    private final Double createdAt;

    /* renamed from: e, reason: from toString */
    private final Double modifiedAt;

    /* renamed from: f, reason: from toString */
    private final Long size;

    /* renamed from: g, reason: from toString */
    private final FileType type;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, FileMeta.class)) {
            return false;
        }
        FileMeta fileMeta = (FileMeta) ZeusTransformUtils.preCheckCast(other, FileMeta.class, "com.byted.broadcast.lite");
        return l.a(this.name, fileMeta.name) && l.a(this.absolutePath, fileMeta.absolutePath) && l.a(this.canonicalPath, fileMeta.canonicalPath) && l.a(this.createdAt, fileMeta.createdAt) && l.a(this.modifiedAt, fileMeta.modifiedAt) && l.a(this.size, fileMeta.size) && l.a(this.type, fileMeta.type);
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        FilePathComponent filePathComponent = this.absolutePath;
        int hashCode2 = (hashCode + (filePathComponent != null ? filePathComponent.hashCode() : 0)) * 31;
        FilePathComponent filePathComponent2 = this.canonicalPath;
        int hashCode3 = (hashCode2 + (filePathComponent2 != null ? filePathComponent2.hashCode() : 0)) * 31;
        Double d = this.createdAt;
        int hashCode4 = (hashCode3 + (d != null ? d.hashCode() : 0)) * 31;
        Double d2 = this.modifiedAt;
        int hashCode5 = (hashCode4 + (d2 != null ? d2.hashCode() : 0)) * 31;
        Long l = this.size;
        int hashCode6 = (hashCode5 + (l != null ? l.hashCode() : 0)) * 31;
        FileType fileType = this.type;
        return hashCode6 + (fileType != null ? fileType.hashCode() : 0);
    }

    public String toString() {
        return "FileMeta(name=" + this.name + ", absolutePath=" + this.absolutePath + ", canonicalPath=" + this.canonicalPath + ", createdAt=" + this.createdAt + ", modifiedAt=" + this.modifiedAt + ", size=" + this.size + ", type=" + this.type + ")";
    }

    public FileMeta(String str, FilePathComponent filePathComponent, FilePathComponent filePathComponent2, Double d, Double d2, Long l, FileType fileType) {
        l.d(str, "name");
        l.d(filePathComponent, "absolutePath");
        l.d(filePathComponent2, "canonicalPath");
        l.d(fileType, "type");
        this.name = str;
        this.absolutePath = filePathComponent;
        this.canonicalPath = filePathComponent2;
        this.createdAt = d;
        this.modifiedAt = d2;
        this.size = l;
        this.type = fileType;
    }

    /* renamed from: a, reason: from getter */
    public final FilePathComponent getAbsolutePath() {
        return this.absolutePath;
    }

    /* renamed from: b, reason: from getter */
    public final Long getSize() {
        return this.size;
    }

    public final FileType getType() {
        return this.type;
    }
}
