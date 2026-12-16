package com.bytedance.falconx.statistic.sql;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.geckox.gson.GsonUtil;
import com.bytedance.geckox.utils.AppUtils;
import com.bytedance.geckox.utils.CloseableUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FalconXStatisticDBHelper extends SQLiteOpenHelper {
    private static final String INFO = "INFO";
    private static volatile FalconXStatisticDBHelper INSTANCE = null;
    private static final String TABLE_NAME = "STATISTIC";

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FalconXStatisticDBHelper(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = getDBName(r4)
            r1 = 0
            r2 = 1
            r3.<init>(r4, r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.falconx.statistic.sql.FalconXStatisticDBHelper.<init>(android.content.Context):void");
    }

    public static FalconXStatisticDBHelper getInstance(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (INSTANCE != null) {
            return INSTANCE;
        }
        synchronized (FalconXStatisticDBHelper.class) {
            if (INSTANCE == null) {
                INSTANCE = new FalconXStatisticDBHelper(context2);
            }
        }
        return INSTANCE;
    }

    private static String getDBName(Context context) {
        return "falconx-statistic-" + AppUtils.getProcessName((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists STATISTIC (id integer primary key autoincrement,INFO text)");
    }

    public void save(InterceptorModel interceptorModel) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(INFO, GsonUtil.inst().gson().toJson(interceptorModel));
        getWritableDatabase().insert(TABLE_NAME, null, contentValues);
    }

    public List<InterceptorModel> getAll() {
        Cursor query = getWritableDatabase().query(TABLE_NAME, new String[]{INFO}, null, null, null, null, null);
        if (query == null) {
            return null;
        }
        try {
            query.moveToFirst();
            ArrayList arrayList = new ArrayList();
            while (query.moveToNext()) {
                arrayList.add(GsonUtil.inst().gson().fromJson(query.getString(query.getColumnIndex(INFO)), InterceptorModel.class));
            }
            return arrayList;
        } finally {
            CloseableUtils.close(query);
        }
    }

    public void clean() {
        getWritableDatabase().delete(TABLE_NAME, null, null);
    }

    public int getCount() {
        Cursor rawQuery = getWritableDatabase().rawQuery("select count(*) from STATISTIC", null);
        int i = 0;
        if (rawQuery != null && rawQuery.moveToFirst()) {
            i = rawQuery.getInt(0);
        }
        CloseableUtils.close(rawQuery);
        return i;
    }
}
