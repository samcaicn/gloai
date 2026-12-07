package com.yunke.helper.citypicker.db;
public class DBManager {
    private static final int c = 1024;
    private String a;
    private android.content.Context b;

    public DBManager(android.content.Context p4)
    {
        this.b = p4;
        StringBuilder v0_1 = new StringBuilder();
        String v1 = java.io.File.separator;
        v0_1.append(v1);
        v0_1.append("data");
        v0_1.append(android.os.Environment.getDataDirectory().getAbsolutePath());
        v0_1.append(v1);
        v0_1.append(p4.getPackageName());
        v0_1.append(v1);
        v0_1.append("databases");
        v0_1.append(v1);
        this.a = v0_1.toString();
        this.a();
        return;
    }

    private void a()
    {
        int v0_2 = new java.io.File(this.a);
        if (!v0_2.exists()) {
            v0_2.mkdirs();
        }
        java.io.InputStream v1_13 = new StringBuilder();
        v1_13.append(this.a);
        v1_13.append("china_cities.db");
        int v0_1 = new java.io.File(v1_13.toString());
        if (v0_1.exists()) {
            v0_1.delete();
        }
        java.io.InputStream v1_4 = new StringBuilder();
        v1_4.append(this.a);
        v1_4.append("china_cities_v2.db");
        int v0_4 = new java.io.File(v1_4.toString());
        try {
            if (!v0_4.exists()) {
                java.io.InputStream v1_11 = this.b.getResources().getAssets().open("china_cities_v2.db");
                java.io.FileOutputStream v2_5 = new java.io.FileOutputStream(v0_4);
                byte[] v3 = new byte[1024];
                while(true) {
                    int v5 = v1_11.read(v3, 0, 1024);
                    if (v5 <= 0) {
                        break;
                    }
                    v2_5.write(v3, 0, v5);
                }
                v2_5.flush();
                v2_5.close();
                v1_11.close();
            }
        } catch (java.io.IOException) {
        }
        return;
    }

    public java.util.List b()
    {
        com.yunke.helper.citypicker.db.DBManager$a v0_1 = new StringBuilder();
        v0_1.append(this.a);
        v0_1.append("china_cities_v2.db");
        com.yunke.helper.citypicker.db.DBManager$a v0_2 = android.database.sqlite.SQLiteDatabase.openOrCreateDatabase(v0_1.toString(), 0);
        android.database.Cursor v2_1 = v0_2.rawQuery("select * from cities", 0);
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        while (v2_1.moveToNext()) {
            v3_1.add(new y2.a(v2_1.getString(v2_1.getColumnIndex("c_name")), v2_1.getString(v2_1.getColumnIndex("c_province")), v2_1.getString(v2_1.getColumnIndex("c_pinyin")), v2_1.getString(v2_1.getColumnIndex("c_code"))));
        }
        v2_1.close();
        v0_2.close();
        java.util.Collections.sort(v3_1, new com.yunke.helper.citypicker.db.DBManager$a(this, 0));
        return v3_1;
    }

    public java.util.List c(String p9)
    {
        android.database.sqlite.SQLiteDatabase v0_1 = new StringBuilder();
        v0_1.append(this.a);
        v0_1.append("china_cities_v2.db");
        android.database.sqlite.SQLiteDatabase v0_2 = android.database.sqlite.SQLiteDatabase.openOrCreateDatabase(v0_1.toString(), 0);
        java.util.ArrayList v2_1 = new StringBuilder();
        v2_1.append("%");
        v2_1.append(p9);
        v2_1.append("%");
        java.util.ArrayList v2_2 = v2_1.toString();
        String v4_1 = new StringBuilder();
        v4_1.append(p9);
        v4_1.append("%");
        com.yunke.helper.citypicker.db.DBManager$a v9_3 = v0_2.rawQuery("select * from cities where c_name like ? or c_pinyin like ? ", new String[] {v2_2, v4_1.toString()}));
        java.util.ArrayList v2_5 = new java.util.ArrayList();
        while (v9_3.moveToNext()) {
            v2_5.add(new y2.a(v9_3.getString(v9_3.getColumnIndex("c_name")), v9_3.getString(v9_3.getColumnIndex("c_province")), v9_3.getString(v9_3.getColumnIndex("c_pinyin")), v9_3.getString(v9_3.getColumnIndex("c_code"))));
        }
        v9_3.close();
        v0_2.close();
        java.util.Collections.sort(v2_5, new com.yunke.helper.citypicker.db.DBManager$a(this, 0));
        return v2_5;
    }
}
