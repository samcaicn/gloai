package java.nio.file.attribute;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DosFileAttributes extends BasicFileAttributes {
    boolean isArchive();

    boolean isHidden();

    boolean isReadOnly();

    boolean isSystem();
}
