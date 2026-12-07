package com.yunke.whats4b.util;
public class WhatsAppUtil {
    private static final String TAG = "WhatsAppUtil";
    public static final com.yunke.whats4b.util.WhatsAppUtil whatsAppUtil;
    private android.os.Handler handler;
    private java.util.List listKuaiShouDir;

    static WhatsAppUtil()
    {
        com.yunke.whats4b.util.WhatsAppUtil.whatsAppUtil = new com.yunke.whats4b.util.WhatsAppUtil();
        return;
    }

    public WhatsAppUtil()
    {
        this.handler = 0;
        this.listKuaiShouDir = 0;
        return;
    }

    public static declared_synchronized int batchInsert(net.sqlcipher.database.SQLiteDatabase p8, String p9, android.content.ContentValues[] p10)
    {
        int v1 = 0;
        try {
            if ((p8 != null) && ((p8.isOpen()) && ((p10 != null) && (p10.length != 0)))) {
                try {
                    p8.beginTransaction();
                    StringBuilder v2_0 = p10.length;
                    int v3_0 = 0;
                    try {
                        while (v1 < v2_0) {
                            String v4_0 = p10[v1];
                            if ((v4_0 != null) && (v4_0.size() != 0)) {
                                try {
                                    p8.insertOrThrow(p9, 0, v4_0);
                                    v3_0++;
                                } catch (String v4_1) {
                                    com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("batchInsert single caught > ").append(v4_1.toString()).toString());
                                }
                            }
                            v1++;
                        }
                    } catch (Exception v9_1) {
                        v1 = v3_0;
                        com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("batchInsert caught > ").append(v9_1.toString()).toString());
                        p8.endTransaction();
                        return v1;
                    }
                    p8.setTransactionSuccessful();
                    p8.endTransaction();
                    return v3_0;
                } catch (Exception v9_1) {
                } catch (Exception v9_5) {
                    p8.endTransaction();
                    throw v9_5;
                }
            } else {
                return 0;
            }
        } catch (Throwable v8_1) {
            throw v8_1;
        }
    }

    public static declared_synchronized int batchInsertLocal(android.database.sqlite.SQLiteDatabase p8, String p9, android.content.ContentValues[] p10)
    {
        int v1 = 0;
        try {
            if ((p8 != null) && ((p8.isOpen()) && ((p10 != null) && (p10.length != 0)))) {
                try {
                    p8.beginTransaction();
                    StringBuilder v2_0 = p10.length;
                    int v3_0 = 0;
                    try {
                        while (v1 < v2_0) {
                            String v4_0 = p10[v1];
                            if ((v4_0 != null) && (v4_0.size() != 0)) {
                                try {
                                    p8.insertOrThrow(p9, 0, v4_0);
                                    v3_0++;
                                } catch (String v4_1) {
                                    com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("batchInsertLocal single caught > ").append(v4_1.toString()).toString());
                                }
                            }
                            v1++;
                        }
                    } catch (Exception v9_1) {
                        v1 = v3_0;
                        com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("batchInsertLocal caught > ").append(v9_1.toString()).toString());
                        p8.endTransaction();
                        return v1;
                    }
                    p8.setTransactionSuccessful();
                    p8.endTransaction();
                    return v3_0;
                } catch (Exception v9_1) {
                } catch (Exception v9_5) {
                    p8.endTransaction();
                    throw v9_5;
                }
            } else {
                return 0;
            }
        } catch (Throwable v8_1) {
            throw v8_1;
        }
    }

    public static javax.net.ssl.SSLSocketFactory createSslSocketFactory(android.content.Context p4)
    {
        try {
            javax.net.ssl.SSLContext v1_1 = javax.net.ssl.SSLContext.getInstance("TLS");
            javax.net.ssl.TrustManager[] v2_1 = new javax.net.ssl.TrustManager[1];
            v2_1[0] = com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p4);
            v1_1.init(0, v2_1, new java.security.SecureRandom());
            javax.net.ssl.SSLSocketFactory v0_1 = v1_1.getSocketFactory();
        } catch (Exception v4_3) {
            v4_3.printStackTrace();
        }
        return v0_1;
    }

    public static declared_synchronized java.util.List diffDeletedContacts(android.content.Context p4, com.yunke.whats4b.database.DBManager p5, String p6, String p7)
    {
        try {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            String v5_7 = p5.getWhatsAppFriendIds(p7);
            String v6_5 = com.yunke.whats4b.util.WhatsAppUtil.queryUserSimpleInfoIds(p6, p7);
        } catch (String v5_14) {
            throw v5_14;
        }
        if (v5_7 != null) {
            if (v6_5 != null) {
                String v7_1 = v5_7.iterator();
                while (v7_1.hasNext()) {
                    String v1_6 = ((String) v7_1.next());
                    if ((!android.text.TextUtils.isEmpty(v1_6)) && (!v6_5.contains(v1_6))) {
                        v0_1.add(v1_6);
                    }
                }
                com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("diffDeletedContacts oldSize:").append(v5_7.size()).append(",newSize:").append(v6_5.size()).append(",deleted:").append(v0_1.size()).append(",ids:").append(v0_1).toString());
                return v0_1;
            } else {
            }
        }
        String v5_11;
        StringBuilder vtmp3 = new StringBuilder().append("diffDeletedContacts: read ids failed, oldNull=");
        boolean v2_4 = 1;
        if (v5_7 != null) {
            v5_11 = 0;
        } else {
            v5_11 = 1;
        }
        StringBuilder vtmp7 = vtmp3.append(v5_11).append(", newNull=");
        if (v6_5 != null) {
            v2_4 = 0;
        } else {
        }
        com.yunke.util.YunkeLog.e("WhatsAppUtil", vtmp7.append(v2_4).toString());
        return v0_1;
    }

    public static declared_synchronized java.util.List diffDeletedContacts(android.content.Context p4, String p5, String p6, String p7)
    {
        try {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            String v5_7 = com.yunke.whats4b.util.WhatsAppUtil.queryUserSimpleInfoIds(p5, p7);
            String v6_5 = com.yunke.whats4b.util.WhatsAppUtil.queryUserSimpleInfoIds(p6, p7);
        } catch (String v5_14) {
            throw v5_14;
        }
        if (v5_7 != null) {
            if (v6_5 != null) {
                String v7_1 = v5_7.iterator();
                while (v7_1.hasNext()) {
                    String v1_6 = ((String) v7_1.next());
                    if ((!android.text.TextUtils.isEmpty(v1_6)) && (!v6_5.contains(v1_6))) {
                        v0_1.add(v1_6);
                    }
                }
                com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("diffDeletedContacts oldSize:").append(v5_7.size()).append(",newSize:").append(v6_5.size()).append(",deleted:").append(v0_1.size()).append(",ids:").append(v0_1).toString());
                return v0_1;
            } else {
            }
        }
        String v5_11;
        StringBuilder vtmp3 = new StringBuilder().append("diffDeletedContacts: read ids failed, oldNull=");
        boolean v2_4 = 1;
        if (v5_7 != null) {
            v5_11 = 0;
        } else {
            v5_11 = 1;
        }
        StringBuilder vtmp7 = vtmp3.append(v5_11).append(", newNull=");
        if (v6_5 != null) {
            v2_4 = 0;
        } else {
        }
        com.yunke.util.YunkeLog.e("WhatsAppUtil", vtmp7.append(v2_4).toString());
        return v0_1;
    }

    public static declared_synchronized android.content.ContentValues[] getContacts(android.content.Context p22, String p23, String p24, com.yunke.whats4b.database.DBManager p25)
    {
        try {
            StringBuilder v1_8 = new java.io.File(p23);
            int v8_1 = 0;
        } catch (StringBuilder v0_7) {
            throw v0_7;
        }
        if (v1_8.exists()) {
            try {
                int v9 = net.sqlcipher.database.SQLiteDatabase.openOrCreateDatabase(v1_8, "", 0, 0);
                try {
                    StringBuilder v1_9;
                    com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesLong(p22, 0, "contactTime", p24, 0);
                    int v11_7 = System.currentTimeMillis();
                    StringBuilder v1_5 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesLong(p22, 0, "WhatsAppContactFullTime2", p24, 0);
                } catch (StringBuilder v0_3) {
                    net.sqlcipher.Cursor v3_0 = 0;
                    com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("getContacts caught > ").append(v0_3.toString()).toString());
                    if (v3_0 != null) {
                        v3_0.close();
                    }
                    if (v9 != 0) {
                        v9.close();
                    }
                    return 0;
                } catch (StringBuilder v0_2) {
                    v8_1 = 0;
                    if (v8_1 != 0) {
                        v8_1.close();
                    }
                    if (v9 != 0) {
                        v9.close();
                    }
                    throw v0_2;
                }
                if (v1_5 == 0) {
                    v1_9 = 1;
                } else {
                    if ((v11_7 - v1_5) < 14400000) {
                        v1_9 = 0;
                    } else {
                    }
                }
                StringBuilder v1_11;
                String v2_6;
                java.util.HashSet v15_1 = new java.util.HashSet();
                if (v1_9 == null) {
                    StringBuilder v1_10;
                    if (p25 != 0) {
                        v1_10 = p25;
                    } else {
                        v1_10 = com.yunke.whats4b.database.DBManager.getInstance(p22);
                    }
                    v2_6 = v1_10.getWhatsAppFriendIds(p24);
                    v1_11 = v1_10.getWhatsAppFriendIdNicknames(p24);
                } else {
                    com.yunke.whats4b.util.SharedPreferenceUtil.saveSharedpreferenceLong(p22, 0, "WhatsAppContactFullTime2", p24, v11_7);
                    v1_11 = 0;
                    v2_6 = 0;
                }
                v3_0 = v9.rawQuery("select * from wa_contacts where is_whatsapp_user = 1 order by _id asc", 0);
                if (v3_0 != null) {
                    try {
                        int v4_4 = v3_0.getCount();
                        com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("getContacts size is:").append(v4_4).toString());
                    } catch (StringBuilder v0_3) {
                    }
                    if (v4_4 > 0) {
                        android.content.ContentValues[] v5_4 = new android.content.ContentValues[v4_4];
                        int v6_0 = 0;
                        while (v3_0.moveToNext()) {
                            int v25_1;
                            int v14_4;
                            String v10_1 = new android.content.ContentValues();
                            int v11_2 = v3_0.getString(v3_0.getColumnIndex("jid"));
                            int v14_2 = v3_0.getString(v3_0.getColumnIndex("display_name"));
                            if (!android.text.TextUtils.isEmpty(v14_2)) {
                                v25_1 = v14_2;
                                v14_4 = v25_1;
                            } else {
                                v25_1 = v14_2;
                                if (v3_0.getColumnIndex("wa_name") == -1) {
                                } else {
                                    v14_4 = v3_0.getString(v3_0.getColumnIndex("wa_name"));
                                }
                            }
                            if ((android.text.TextUtils.isEmpty(v11_2)) || (android.text.TextUtils.isEmpty(p24))) {
                                int v12 = 0;
                            } else {
                                if (!p24.equals(v11_2)) {
                                    if ((v2_6 == null) || ((!v2_6.contains(v11_2)) || ((v1_11 == null) || (!v1_11.contains(new StringBuilder().append(v11_2).append(v14_4).toString()))))) {
                                        if (v15_1.add(v11_2)) {
                                            v10_1.put("whats_app_user_id", p24);
                                            v10_1.put("whats_app_friend_id", v11_2);
                                            v10_1.put("avatar", "");
                                            v10_1.put("gender", Integer.valueOf(0));
                                            v10_1.put("friend_time", "");
                                            v10_1.put("status", Integer.valueOf(1));
                                            v10_1.put("nickname", v14_4);
                                            if (v6_0 <= (v4_4 - 1)) {
                                                v5_4[v6_0] = v10_1;
                                            }
                                            v6_0++;
                                        } else {
                                            com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("getContacts duplicate jid skipped:").append(v11_2).toString());
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            }
                        }
                        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharedpreferenceLong(p22, 0, "contactTime", new StringBuilder().append("temp").append(p24).toString(), 0);
                        if (v3_0 != null) {
                            v3_0.close();
                        }
                        if (v9 != 0) {
                            v9.close();
                        }
                        return v5_4;
                    } else {
                        if (v3_0 != null) {
                            v3_0.close();
                        }
                        if (v9 != 0) {
                            v9.close();
                        }
                        return 0;
                    }
                } else {
                    if (v3_0 != null) {
                        v3_0.close();
                    }
                    if (v9 != 0) {
                        v9.close();
                    }
                    return 0;
                }
            } catch (StringBuilder v0_3) {
                v3_0 = 0;
                v9 = 0;
            } catch (StringBuilder v0_2) {
                v8_1 = 0;
                v9 = 0;
            } catch (StringBuilder v0_2) {
                v8_1 = v3_0;
            }
        } else {
            return 0;
        }
    }

    public static declared_synchronized android.content.ContentValues getLoginUser(android.content.Context p5, String p6, com.yunke.whats4b.bean.WhatsAppLoginUser p7)
    {
        try {
            String v6_1;
            android.content.ContentValues v0_1 = new android.content.ContentValues();
            v0_1.put("whats_app_user_id", p6);
        } catch (String v6_8) {
            throw v6_8;
        }
        if (!android.text.TextUtils.isEmpty(p7.getName())) {
            v6_1 = p7.getName();
        } else {
            v6_1 = "";
        }
        String v6_4;
        v0_1.put("nickname", v6_1);
        if (!android.text.TextUtils.isEmpty(p7.getBindPhone())) {
            v6_4 = p7.getBindPhone();
        } else {
            v6_4 = "";
        }
        String v6_6;
        v0_1.put("mobile", v6_4);
        if (p7.getLastChatTime() <= 0) {
            v6_6 = "";
        } else {
            v6_6 = String.valueOf(p7.getLastChatTime());
        }
        v0_1.put("phone_message_last_time", v6_6);
        v0_1.put("avatar", "");
        v0_1.put("gender", Integer.valueOf(0));
        return v0_1;
    }

    public static declared_synchronized android.content.ContentValues getLoginUser(android.content.Context p10, String p11, String p12, String p13)
    {
        try {
            android.content.ContentValues v1_2 = new java.io.File(p11);
            android.content.ContentValues v3 = 0;
        } catch (int v10_2) {
            throw v10_2;
        }
        if (v1_2.exists()) {
            try {
                com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(p11, p10);
                int v10_1 = net.sqlcipher.database.SQLiteDatabase.openOrCreateDatabase(v1_2, "", 0, 0);
                try {
                    int v11_1 = v10_1.rawQuery(new StringBuilder().append("select * from wa_contacts where jid = \'").append(p12).append("\'").toString(), 0);
                } catch (String v12_2) {
                    v11_1 = 0;
                    com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("getLoginUser caught > ").append(v12_2.toString()).toString());
                    if (v11_1 != 0) {
                        v11_1.close();
                    }
                    if (v10_1 != 0) {
                        v10_1.close();
                    }
                    return 0;
                } catch (String v12_1) {
                    if (v3 != null) {
                        v3.close();
                    }
                    if (v10_1 != 0) {
                        v10_1.close();
                    }
                    throw v12_1;
                }
                if (v11_1 != 0) {
                    try {
                        android.content.ContentValues v1_4 = v11_1.getCount();
                        com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("getLoginUser size is:").append(v1_4).toString());
                    } catch (String v12_2) {
                    }
                    if (v1_4 > null) {
                        if (v11_1.moveToNext()) {
                            android.content.ContentValues v1_7 = new android.content.ContentValues();
                            String v2_15 = v11_1.getString(v11_1.getColumnIndex("jid"));
                            String v6_2 = v11_1.getString(v11_1.getColumnIndex("display_name"));
                            if ((android.text.TextUtils.isEmpty(v6_2)) && (v11_1.getColumnIndex("wa_name") != -1)) {
                                v6_2 = v11_1.getString(v11_1.getColumnIndex("wa_name"));
                            }
                            com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("getContacts whats_app_user_id:").append(v2_15).append(",avatar:").append("").append(",gender:").append(0).append(",nickname:").append(v6_2).append(",phoneMessageLastTime:").append(p13).toString());
                            v1_7.put("whats_app_user_id", p12);
                            v1_7.put("phone_message_last_time", p13);
                            v1_7.put("avatar", "");
                            v1_7.put("gender", Integer.valueOf(0));
                            v1_7.put("nickname", v6_2);
                            v3 = v1_7;
                        }
                        if (v11_1 != 0) {
                            v11_1.close();
                        }
                        if (v10_1 != 0) {
                            v10_1.close();
                        }
                        return v3;
                    } else {
                        if (v11_1 != 0) {
                            v11_1.close();
                        }
                        if (v10_1 != 0) {
                            v10_1.close();
                        }
                        return 0;
                    }
                } else {
                    if (v11_1 != 0) {
                        v11_1.close();
                    }
                    if (v10_1 != 0) {
                        v10_1.close();
                    }
                    return 0;
                }
            } catch (String v12_2) {
                v10_1 = 0;
                v11_1 = 0;
            } catch (String v12_1) {
                v10_1 = 0;
            } catch (String v12_1) {
                v3 = v11_1;
            }
        } else {
            return 0;
        }
    }

    public static net.sqlcipher.database.SQLiteDatabase getTableCreationScripts(String p3)
    {
        com.yunke.util.YunkeLog.d("WhatsAppUtil", new StringBuilder().append("getTableCreationScripts: ").append(p3).toString());
        Throwable v0_3 = new java.io.File(p3);
        if (!v0_3.getParentFile().exists()) {
            v0_3.getParentFile().mkdirs();
        }
        if (v0_3.exists()) {
            v0_3.delete();
            com.yunke.util.YunkeLog.d("WhatsAppUtil", new StringBuilder().append("getTableCreationScripts delete old db: ").append(v0_3.getName()).toString());
        }
        net.sqlcipher.database.SQLiteDatabase v3_11 = net.sqlcipher.database.SQLiteDatabase.openOrCreateDatabase(v0_3, 0, 0);
        v3_11.beginTransaction();
        try {
            com.yunke.whats4b.util.WhatsAppUtil.getTableCreationScripts(v3_11);
            v3_11.setTransactionSuccessful();
            v3_11.endTransaction();
            return v3_11;
        } catch (Throwable v0_5) {
            v3_11.endTransaction();
            throw v0_5;
        }
    }

    private static net.sqlcipher.database.SQLiteDatabase getTableCreationScripts(net.sqlcipher.database.SQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE  IF NOT EXISTS whats_app_users (id INTEGER PRIMARY KEY AUTOINCREMENT, whats_app_user_id TEXT default \'\', mobile TEXT default \'\', nickname TEXT default \'\', avatar TEXT default \'\', address TEXT default \'\', gender INTEGER default \'0\',  \nbirthday_date TEXT default \'0\', remark TEXT default \'\', other TEXT default \'\', rid TEXT default \'\',  phone_message_last_time TEXT default \'\')");
        p1.execSQL("CREATE TABLE  IF NOT EXISTS whats_app_user_friends (whats_app_user_id TEXT default \'\', whats_app_friend_id TEXT PRIMARY KEY, status INTEGER default \'0\', friend_time TEXT default \'0\', mobile TEXT default \'\', nickname TEXT default \'\', avatar TEXT default \'\', address TEXT default \'\', gender INTEGER default \'0\',  \nbirthday_date TEXT default \'0\', remark TEXT default \'\', other TEXT default \'\', rid TEXT default \'\',  follow_status INTEGER default \'-1\')");
        p1.execSQL("CREATE TABLE  IF NOT EXISTS whats_app_messages (whats_app_user_id TEXT, keyId TEXT, friendUid TEXT, key_from_me INTEGER, status INTEGER, data TEXT default \'\', timestamp TEXT, media_url TEXT, media_mine_type TEXT, media_wa_type TEXT, media_size INTEGER, media_name TEXT, media_caption TEXT, media_duration INTEGER, media_enc_hash TEXT, quotedId TEXT default \'\', isComment INTEGER, isTip INTEGER, chatRoomTalker TEXT default \'\', timezone TEXT)");
        return p1;
    }

    public static com.yunke.whats4b.util.WhatsAppUtil getWhatsAppUtil()
    {
        return com.yunke.whats4b.util.WhatsAppUtil.whatsAppUtil;
    }

    public static declared_synchronized int insert(net.sqlcipher.database.SQLiteDatabase p3, String p4, android.content.ContentValues p5)
    {
        try {
            if ((p3 != null) && (p3.isOpen())) {
                try {
                    p3.insertOrThrow(p4, 0, p5);
                    return 1;
                } catch (String v3_1) {
                    com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("insert caught > ").append(v3_1.toString()).toString());
                    return 0;
                }
            } else {
                return 0;
            }
        } catch (String v3_5) {
            throw v3_5;
        }
    }

    static synthetic boolean lambda$requestDomainUrl$1(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadWhatsAppDB$0(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    private static java.util.Set queryUserSimpleInfoIds(String p6, String p7)
    {
        int v0_1 = new java.io.File(p6);
        int v1 = 0;
        if (v0_1.exists()) {
            try {
                int v6_1 = net.sqlcipher.database.SQLiteDatabase.openOrCreateDatabase(v0_1, "", 0, 0);
                try {
                    int v0_2 = v6_1.rawQuery("select * from wa_contacts where is_whatsapp_user = 1 order by _id asc", 0);
                } catch (Exception v7_1) {
                    v0_2 = 0;
                    com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("queryUserSimpleInfoIds caught > ").append(v7_1.toString()).toString());
                    if (v0_2 != 0) {
                        v0_2.close();
                    }
                    if (v6_1 != 0) {
                        v6_1.close();
                    }
                    return 0;
                } catch (Exception v7_2) {
                    if (v1 != 0) {
                        v1.close();
                    }
                    if (v6_1 != 0) {
                        v6_1.close();
                    }
                    throw v7_2;
                }
                if (v0_2 != 0) {
                    try {
                        java.util.HashSet v2_1 = new java.util.HashSet();
                        int v3_1 = v0_2.getColumnIndex("jid");
                    } catch (Exception v7_1) {
                    }
                    while (v0_2.moveToNext()) {
                        if (v3_1 >= 0) {
                            String v4_1 = v0_2.getString(v3_1);
                            if (!android.text.TextUtils.isEmpty(v4_1)) {
                                if ((android.text.TextUtils.isEmpty(p7)) || (!p7.equals(v4_1))) {
                                    v2_1.add(v4_1);
                                } else {
                                }
                            }
                        }
                    }
                    if (v0_2 != 0) {
                        v0_2.close();
                    }
                    if (v6_1 != 0) {
                        v6_1.close();
                    }
                    return v2_1;
                } else {
                    if (v0_2 != 0) {
                        v0_2.close();
                    }
                    if (v6_1 != 0) {
                        v6_1.close();
                    }
                    return 0;
                }
            } catch (Exception v7_1) {
                v6_1 = 0;
                v0_2 = 0;
            } catch (Exception v7_2) {
                v6_1 = 0;
            } catch (Exception v7_2) {
                v1 = v0_2;
            }
        } else {
            return 0;
        }
    }

    public static java.util.List splitContentValues(android.content.ContentValues[] p6, int p7)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if ((p6 != null) && (p6.length != 0)) {
            if (p7 <= 0) {
                p7 = 1;
            }
            java.util.List v1_1 = java.util.Arrays.asList(p6);
            int v2_1 = 0;
            while (v2_1 < p6.length) {
                int v3_1 = (v2_1 + p7);
                v0_1.add(new java.util.ArrayList(v1_1.subList(v2_1, Math.min(v3_1, p6.length))));
                v2_1 = v3_1;
            }
        }
        return v0_1;
    }

    public static java.util.List splitContentValuesArray(android.content.ContentValues[] p4, int p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if ((p4 != null) && (p4.length != 0)) {
            if (p5 <= 0) {
                p5 = 1;
            }
            int v1_2 = 0;
            while (v1_2 < p4.length) {
                int v2_0 = (v1_2 + p5);
                v0_1.add(((android.content.ContentValues[]) java.util.Arrays.copyOfRange(p4, v1_2, Math.min(v2_0, p4.length))));
                v1_2 = v2_0;
            }
        }
        return v0_1;
    }

    public static java.util.List splitStringArray(java.util.List p5, int p6)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if ((p5 != null) && (p5.size() != 0)) {
            if (p6 <= 0) {
                p6 = 1;
            }
            int v1_1 = 0;
            while (v1_1 < p5.size()) {
                int v2_1 = (v1_1 + p6);
                v0_1.add(new java.util.ArrayList(p5.subList(v1_1, Math.min(v2_1, p5.size()))));
                v1_1 = v2_1;
            }
        }
        return v0_1;
    }

    public static javax.net.ssl.X509TrustManager x509TrustManager(android.content.Context p0)
    {
        return new com.yunke.whats4b.util.WhatsAppUtil$3();
    }

    public void checkRequestDomain()
    {
        com.geek.thread.GeekThreadManager.getInstance().execute(new com.yunke.whats4b.util.WhatsAppUtil$1(this, com.geek.thread.ThreadPriority.REAL_TIME), com.geek.thread.ThreadType.REAL_TIME_THREAD);
        return;
    }

    public android.content.ContentValues[] getWhatsAppMessageContentValues(java.util.List p11, String p12)
    {
        if ((p11 != null) && (p11.size() > 0)) {
            try {
                String v1_4 = p11.size();
                android.content.ContentValues[] v2 = new android.content.ContentValues[v1_4];
                Exception v11_2 = p11.iterator();
                int v4 = 0;
            } catch (Exception v11_1) {
                com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("getWhatsAppMessageContentValues caught > ").append(v11_1.toString()).toString(), v11_1);
            }
            while (v11_2.hasNext()) {
                String v8_24;
                int v5_4 = ((com.yunke.whats4b.bean.WhatsAppMessage) v11_2.next());
                android.content.ContentValues v6_1 = new android.content.ContentValues();
                v6_1.put("whats_app_user_id", p12);
                v6_1.put("keyId", v5_4.getKeyId());
                v6_1.put("friendUid", v5_4.getFriendUid());
                v6_1.put("key_from_me", Integer.valueOf(v5_4.getKey_from_me()));
                v6_1.put("status", Integer.valueOf(v5_4.getStatus()));
                v6_1.put("data", v5_4.getData());
                v6_1.put("timestamp", v5_4.getTimestamp());
                v6_1.put("media_url", v5_4.getMedia_url());
                v6_1.put("media_mine_type", v5_4.getMedia_mine_type());
                v6_1.put("media_wa_type", v5_4.getMedia_wa_type());
                v6_1.put("media_size", Integer.valueOf(v5_4.getMedia_size()));
                v6_1.put("media_name", v5_4.getMedia_name());
                v6_1.put("media_caption", v5_4.getMedia_caption());
                v6_1.put("media_duration", Integer.valueOf(v5_4.getMedia_duration()));
                v6_1.put("media_enc_hash", v5_4.getMedia_enc_hash());
                v6_1.put("quotedId", v5_4.getQuotedId());
                if (!v5_4.isComment()) {
                    v8_24 = 0;
                } else {
                    v8_24 = 1;
                }
                String v8_1;
                v6_1.put("isComment", Integer.valueOf(v8_24));
                if (!v5_4.isTip()) {
                    v8_1 = 0;
                } else {
                    v8_1 = 1;
                }
                v6_1.put("isTip", Integer.valueOf(v8_1));
                v6_1.put("chatRoomTalker", v5_4.getChatRoomTalker());
                v6_1.put("timezone", v5_4.getTimezone());
                if (v4 <= (v1_4 - 1)) {
                    v2[v4] = v6_1;
                }
                v4++;
            }
            return v2;
        }
        return 0;
    }

    public declared_synchronized void requestDomainUrl(android.content.Context p5, String p6)
    {
        try {
            String v0_0 = com.yunke.whats4b.util.YunkeUtil.isNetworkAvailable(p5);
            com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("start get domain url, network available :").append(v0_0).append(":").append(p6).toString());
        } catch (Exception v5_2) {
            throw v5_2;
        }
        if (v0_0 != null) {
            try {
                new okhttp3.OkHttpClient$Builder().connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS).readTimeout(30, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p5), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p5)).hostnameVerifier(com.yunke.whats4b.util.-$$Lambda$WhatsAppUtil$Y5pAtON9SXAp6nc3Mk0BUd0tLXk.INSTANCE).build().newCall(new okhttp3.Request$Builder().url(new StringBuilder().append("https://ykphone.yunkecn.com/yunkeCellPhone/initial/getRequestDomain").append(new StringBuilder().append("?imei=").append(p6).append("&platform=10&package=").append(p5.getPackageName()).toString()).toString()).build()).enqueue(new com.yunke.whats4b.util.WhatsAppUtil$2(this, p5));
            } catch (Exception v5_1) {
                com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("requestDomainUrl: caught exception -> ").append(v5_1.toString()).toString(), v5_1);
            }
        }
        return;
    }

    public void setHandler(android.os.Handler p1)
    {
        this.handler = p1;
        return;
    }

    public declared_synchronized void uploadWhatsAppDB(android.content.Context p10, java.io.File p11, android.os.Handler p12, String p13, long p14)
    {
        try {
            com.yunke.util.YunkeLog.v("WhatsAppUtil", "uploadWhatsAppDB");
            try {
                if (com.yunke.whats4b.NetRequest.getNetRequest().isNetAvilible(p10)) {
                    if ((p11 != 0) && (p11.exists())) {
                        if (!p11.isDirectory()) {
                            long v0_4 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p10);
                            String v1_8 = "";
                            String v2_4 = "";
                            if ((v0_4 != 0) && (v0_4.length >= 3)) {
                                v1_8 = v0_4[0];
                                v2_4 = v0_4[1];
                            }
                            if (!android.text.TextUtils.isEmpty(v1_8)) {
                                if (!android.text.TextUtils.isEmpty(v2_4)) {
                                    long v0_14 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p10, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                    String v4_5 = new StringBuilder().append(v0_14).append("WhatsAppUpload/businessUploadSqlite").toString();
                                    com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("uploadWhatsAppDB whatsAppDomainUrl:").append(v0_14).append(",url:").append(v4_5).toString());
                                    if (!android.text.TextUtils.isEmpty(v0_14)) {
                                        long v0_26 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p10), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p10)).hostnameVerifier(com.yunke.whats4b.util.-$$Lambda$WhatsAppUtil$zDXD0lXh40uNPN4bElwW0MhdCK8.INSTANCE).build();
                                        String v3_15 = okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), p11);
                                        String v5_7 = com.yunke.whats4b.util.YunkeUtil.getIMEI(p10);
                                        long v11_8 = v0_26.newCall(new okhttp3.Request$Builder().addHeader("token", v2_4).addHeader("userId", v1_8).addHeader("imei", v5_7).url(v4_5).post(new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM).addFormDataPart("whatsAppFile", p11.getName(), v3_15).addFormDataPart("appCode", "whatsapp").addFormDataPart("appVersion", com.yunke.whats4b.util.YunkeUtil.getPackageVersionName(p10, p10.getPackageName())).addFormDataPart("imei", v5_7).addFormDataPart("socialAppUserId", p11.getName().replace(".db", "")).build()).build()).execute();
                                        if (v11_8.isSuccessful()) {
                                            long v11_10 = v11_8.body().string();
                                            com.yunke.util.YunkeLog.v("WhatsAppUtil", new StringBuilder().append("uploadWhatsAppDB result：").append(v11_10).append(":").toString());
                                            if (!android.text.TextUtils.isEmpty(v11_10)) {
                                                if (!new org.json.JSONObject(v11_10).optString("code").equals("10000")) {
                                                } else {
                                                    int v10_1 = com.yunke.whats4b.database.DBManager.getInstance(p10);
                                                    if (p14 > v10_1.queryWhatsAppMessageTime(p13)) {
                                                        v10_1.updateWhatsAppMessageTime(p13, p14);
                                                    }
                                                    if (p12 == null) {
                                                    } else {
                                                        p12.sendEmptyMessage(700);
                                                    }
                                                }
                                            } else {
                                                return;
                                            }
                                        } else {
                                            com.yunke.util.YunkeLog.e("WhatsAppUtil", "uploadWhatsAppDB 请求失败");
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                }
                            }
                            return;
                        } else {
                        }
                    }
                    com.yunke.util.YunkeLog.e("WhatsAppUtil", "uploadWhatsAppDB invalid file.");
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("WhatsAppUtil", "uploadWhatsAppDB net inavail.");
                    return;
                }
            } catch (int v10_5) {
                com.yunke.util.YunkeLog.e("WhatsAppUtil", new StringBuilder().append("uploadWhatsAppDB caught > ").append(v10_5.toString()).toString(), v10_5);
            }
            return;
        } catch (int v10_6) {
            throw v10_6;
        }
    }
}
