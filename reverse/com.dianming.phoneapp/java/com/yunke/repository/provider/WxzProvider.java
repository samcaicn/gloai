package com.yunke.repository.provider;
public final class WxzProvider extends android.content.ContentProvider {
    private static final String AUTHORITY_SUFFIX = ".wxzprovider";
    public static final com.yunke.repository.provider.WxzProvider$Companion Companion = None;
    private static final int FUN_CONFIG_ADD = 1;
    private static final int FUN_CONFIG_QUERY = 2;
    public static final String TABLE_WXZ_CONFIG = "wxz_config_table";
    private final kotlin.Lazy matcher$delegate;
    private String providerAuthority;

    static WxzProvider()
    {
        com.yunke.repository.provider.WxzProvider.Companion = new com.yunke.repository.provider.WxzProvider$Companion(0);
        return;
    }

    public WxzProvider()
    {
        this.matcher$delegate = kotlin.LazyKt.lazy(com.yunke.repository.provider.WxzProvider$matcher$2.INSTANCE);
        return;
    }

    private final android.content.UriMatcher getMatcher()
    {
        return ((android.content.UriMatcher) this.matcher$delegate.getValue());
    }

    private final String getTableName(android.net.Uri p2)
    {
        int v2_2 = this.getMatcher().match(p2);
        if ((v2_2 == 1) || (v2_2 == 2)) {
            return "wxz_config_table";
        } else {
            return 0;
        }
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public String getType(android.net.Uri p8)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "uri");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.getTableName(p8), "wxz_config_table")) {
            v0_1 = 0;
        } else {
            v0_1 = "config";
        }
        String v2_0 = p8.getPath();
        if ((v2_0 == null) || (kotlin.text.StringsKt.contains$default(v2_0, "/all", 0, 2, 0) != 1)) {
            String v8_1 = p8.getPath();
            if ((v8_1 == null) || (kotlin.text.StringsKt.contains$default(v8_1, "/item", 0, 2, 0) != 1)) {
                return 0;
            } else {
                String v8_4 = new StringBuilder();
                v8_4.append("vnd.android.cursor.item/");
                v8_4.append(v0_1);
                return v8_4.toString();
            }
        } else {
            String v8_7 = new StringBuilder();
            v8_7.append("vnd.android.cursor.dir/");
            v8_7.append(v0_1);
            return v8_7.toString();
        }
    }

    public android.net.Uri insert(android.net.Uri p5, android.content.ContentValues p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "uri");
        if (this.getMatcher().match(p5) == 1) {
            int v6_1;
            long v0_1 = this.getContext();
            if (v0_1 == 0) {
                v6_1 = 0;
            } else {
                v6_1 = Long.valueOf(com.yunke.repository.db.AppDB.Companion.get(v0_1).getOpenHelper().getWritableDatabase().insert(this.getTableName(p5), 5, p6));
            }
            if (v6_1 != 0) {
                return android.content.ContentUris.withAppendedId(p5, v6_1.longValue());
            }
        }
        return 0;
    }

    public boolean onCreate()
    {
        android.content.UriMatcher v0_0 = this.getContext();
        if (v0_0 != null) {
            android.content.UriMatcher v0_5 = v0_0.getPackageName();
            String v1_4 = new StringBuilder();
            v1_4.append(v0_5);
            v1_4.append(".wxzprovider");
            this.providerAuthority = v1_4.toString();
            android.content.UriMatcher v0_2 = this.getMatcher();
            String v1_0 = this.providerAuthority;
            String v2 = 0;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("providerAuthority");
                v1_0 = 0;
            }
            v0_2.addURI(v1_0, "config/add", 1);
            android.content.UriMatcher v0_3 = this.getMatcher();
            String v1_1 = this.providerAuthority;
            if (v1_1 != null) {
                v2 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("providerAuthority");
            }
            v0_3.addURI(v2, "config/query", 2);
            return 1;
        } else {
            return 0;
        }
    }

    public android.database.Cursor query(android.net.Uri p4, String[] p5, String p6, String[] p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "uri");
        if (this.getMatcher().match(p4) == 2) {
            android.database.Cursor v4_1 = this.getTableName(p4);
            androidx.sqlite.db.SupportSQLiteDatabase v0_1 = this.getContext();
            if (v0_1 != null) {
                return com.yunke.repository.db.AppDB.Companion.get(v0_1).getOpenHelper().getReadableDatabase().query(androidx.sqlite.db.SupportSQLiteQueryBuilder.builder(v4_1).selection(p6, p7).columns(p5).orderBy(p8).create());
            }
        }
        return 0;
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }
}
