package androidx.room;

import android.database.Cursor;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.Callback {
    private DatabaseConfiguration mConfiguration;
    private final Delegate mDelegate;
    private final String mIdentityHash;
    private final String mLegacyHash;

    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str, String str2) {
        super(delegate.version);
        this.mConfiguration = databaseConfiguration;
        this.mDelegate = delegate;
        this.mIdentityHash = str;
        this.mLegacyHash = str2;
    }

    public RoomOpenHelper(DatabaseConfiguration databaseConfiguration, Delegate delegate, String str) {
        this(databaseConfiguration, delegate, "", str);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onConfigure(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.onConfigure((SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
        SupportSQLiteDatabase supportSQLiteDatabase2 = (SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite");
        updateIdentity(supportSQLiteDatabase2);
        this.mDelegate.createAllTables(supportSQLiteDatabase2);
        this.mDelegate.onCreate(supportSQLiteDatabase2);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onUpgrade(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        boolean z;
        List<Migration> findMigrationPath;
        SupportSQLiteDatabase supportSQLiteDatabase2 = (SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite");
        DatabaseConfiguration databaseConfiguration = this.mConfiguration;
        if (databaseConfiguration == null || (findMigrationPath = databaseConfiguration.migrationContainer.findMigrationPath(i, i2)) == null) {
            z = false;
        } else {
            Iterator<Migration> it = findMigrationPath.iterator();
            while (it.hasNext()) {
                ((Migration) ZeusTransformUtils.preCheckCast(it.next(), Migration.class, "com.byted.broadcast.lite")).migrate(supportSQLiteDatabase2);
            }
            this.mDelegate.validateMigration(supportSQLiteDatabase2);
            updateIdentity(supportSQLiteDatabase2);
            z = true;
        }
        if (z) {
            return;
        }
        DatabaseConfiguration databaseConfiguration2 = this.mConfiguration;
        if (databaseConfiguration2 != null && !databaseConfiguration2.isMigrationRequiredFrom(i)) {
            this.mDelegate.dropAllTables(supportSQLiteDatabase2);
            this.mDelegate.createAllTables(supportSQLiteDatabase2);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onDowngrade(SupportSQLiteDatabase supportSQLiteDatabase, int i, int i2) {
        onUpgrade((SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite"), i, i2);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
    public void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
        SupportSQLiteDatabase supportSQLiteDatabase2 = (SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite");
        super.onOpen(supportSQLiteDatabase2);
        checkIdentity(supportSQLiteDatabase2);
        this.mDelegate.onOpen(supportSQLiteDatabase2);
        this.mConfiguration = null;
    }

    private void checkIdentity(SupportSQLiteDatabase supportSQLiteDatabase) {
        SupportSQLiteDatabase supportSQLiteDatabase2 = (SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite");
        if (hasRoomMasterTable(supportSQLiteDatabase2)) {
            Cursor query = supportSQLiteDatabase2.query(new SimpleSQLiteQuery(RoomMasterTable.READ_QUERY));
            try {
                r1 = query.moveToFirst() ? query.getString(0) : null;
            } finally {
                query.close();
            }
        }
        if (!this.mIdentityHash.equals(r1) && !this.mLegacyHash.equals(r1)) {
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
        }
    }

    private void updateIdentity(SupportSQLiteDatabase supportSQLiteDatabase) {
        SupportSQLiteDatabase supportSQLiteDatabase2 = (SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite");
        createMasterTableIfNotExists(supportSQLiteDatabase2);
        supportSQLiteDatabase2.execSQL(RoomMasterTable.createInsertQuery(this.mIdentityHash));
    }

    private void createMasterTableIfNotExists(SupportSQLiteDatabase supportSQLiteDatabase) {
        ((SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite")).execSQL(RoomMasterTable.CREATE_QUERY);
    }

    private static boolean hasRoomMasterTable(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor query = ((SupportSQLiteDatabase) ZeusTransformUtils.wrapperContextForParams(supportSQLiteDatabase, SupportSQLiteDatabase.class, "com.byted.broadcast.lite")).query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (query.moveToFirst()) {
                if (query.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            query.close();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class Delegate {
        public final int version;

        public abstract void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void onCreate(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void onOpen(SupportSQLiteDatabase supportSQLiteDatabase);

        public abstract void validateMigration(SupportSQLiteDatabase supportSQLiteDatabase);

        public Delegate(int i) {
            this.version = i;
        }
    }
}
