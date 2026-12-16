package android.database.sqlite;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface ISQLiteConnectionExt {
    default void updateConfig(boolean isInMemoryDb, boolean isReadOnlyDb) {
    }

    default boolean isInMemoryDb() {
        return false;
    }

    default boolean isReadOnlyDb() {
        return false;
    }
}
