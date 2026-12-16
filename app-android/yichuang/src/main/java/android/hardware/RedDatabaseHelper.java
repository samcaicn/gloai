package android.hardware;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Slog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RedDatabaseHelper extends SQLiteOpenHelper {
    public static final String COLUMN_DATE = "date";
    public static final String COLUMN_ID = "count";
    public static final String COLUMN_NOTES = "notes";
    public static final String COLUMN_OPERATION = "operation";
    public static final String COLUMN_STATUS = "status";
    public static final String COLUMN_TYPE = "type";
    public static final String COLUMN_USERID = "userid";
    private static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS RED_logs (count INTEGER PRIMARY KEY AUTOINCREMENT,type TEXT NOT NULL,userid INTEGER NOT NULL,operation TEXT NOT NULL,status INTEGER NOT NULL,date TEXT NOT NULL,notes TEXT);";
    private static final String DATABASE_NAME = "REDLog.db";
    private static final int DATABASE_VERSION = 1;
    public static final String TABLE_NAME = "RED_logs";
    private static final String TAG = "RedDatabaseHelper";

    public RedDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
        Slog.d(TAG, "Table created successfully.");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS RED_logs");
        onCreate(db);
        Slog.d(TAG, "Table onUpgrade successfully.");
    }
}
