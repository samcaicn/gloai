package com.yunke.helper.ui.contactAddress;
public final class ContactAddressUtil {
    public static final int d = 8;
    private final String a;
    private final String b;
    private final android.net.Uri c;

    static ContactAddressUtil()
    {
        return;
    }

    public ContactAddressUtil()
    {
        this.a = "data1";
        this.b = "display_name";
        android.net.Uri v0_2 = android.provider.ContactsContract$CommonDataKinds$Phone.CONTENT_URI;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "CONTENT_URI");
        this.c = v0_2;
        return;
    }

    public final java.util.List a(android.content.Context p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.HashMap v1_1 = new java.util.HashMap();
        String v3_4 = android.provider.ContactsContract$Contacts.CONTENT_URI;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "CONTENT_URI");
        android.content.ContentResolver v2_0 = p12.getContentResolver();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "context.contentResolver");
        android.database.Cursor v12_2 = v2_0.query(v3_4, 0, 0, 0, 0);
        if (v12_2 == null) {
            return v0_2;
        }
        while (v12_2.moveToNext()) {
            String v3_3 = v12_2.getString(v12_2.getColumnIndex("_id"));
            if (!v1_1.containsKey(v3_3)) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "contactId");
                v1_1.put(v3_3, v3_3);
                com.yunke.repository.db.table.PhoneAddressBookModel v10_1 = new com.yunke.repository.db.table.PhoneAddressBookModel();
                v10_1.setName(v12_2.getString(v12_2.getColumnIndex("display_name")));
                android.content.ContentResolver v4_7 = new StringBuilder();
                v4_7.append("contact_id = ");
                v4_7.append(v3_3);
                android.content.ContentResolver v4_8 = v2_0;
                android.content.ContentResolver v2_1 = v4_8.query(android.provider.ContactsContract$CommonDataKinds$Phone.CONTENT_URI, 0, v4_7.toString(), 0, 0);
                if (v2_1 != null) {
                    while (v2_1.moveToNext()) {
                        String v3_8 = v2_1.getString(v2_1.getColumnIndex("data1"));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "phoneNumber");
                        v10_1.setPhone(v3_8);
                    }
                    v2_1.close();
                }
                v0_2.add(v10_1);
                v2_0 = v4_8;
            }
        }
        v12_2.close();
        return v0_2;
    }

    public final String b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.a;
    }

    public final java.util.List d(android.content.Context p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "context");
        java.util.ArrayList v1_2 = new java.util.ArrayList();
        try {
            android.database.Cursor v2_2 = p18.getContentResolver();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "context.contentResolver");
            android.database.Cursor v2_0 = v2_2.query(this.c, new String[] {this.a, this.b}), 0, 0, 0);
        } catch (Exception) {
            return v1_2;
        }
        if (v2_0 == null) {
            return v1_2;
        }
        while (v2_0.moveToNext()) {
            String v3_4 = v2_0.getString(v2_0.getColumnIndex(this.b));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "cursor.getString(cursor.getColumnIndex(NAME))");
            com.yunke.repository.db.table.PhoneAddressBookModel v5_2 = v2_0.getString(v2_0.getColumnIndex(this.a));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "cursor.getString(cursor.getColumnIndex(NUM))");
            String v4_7 = kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(kotlin.text.StringsKt.replace$default(v5_2, "-", "", 0, 4, 0), " ", "", 0, 4, 0), "+86", "", 0, 4, 0);
            com.yunke.repository.db.table.PhoneAddressBookModel v5_5 = new com.yunke.repository.db.table.PhoneAddressBookModel();
            v5_5.setPhone(v4_7);
            v5_5.setName(v3_4);
            v1_2.add(v5_5);
        }
        return v1_2;
    }

    public final java.util.List e(android.content.Context p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "context");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        android.database.Cursor v2_0 = p19.getContentResolver().query(android.provider.ContactsContract$Contacts.CONTENT_URI, 0, 0, 0, 0);
        if (v2_0 != null) {
            while (v2_0.moveToNext()) {
                com.yunke.repository.db.table.PhoneAddressBookModel v3_2 = new com.yunke.repository.db.table.PhoneAddressBookModel();
                android.database.Cursor v4_3 = v2_0.getString(v2_0.getColumnIndex("_id"));
                v3_2.setName(v2_0.getString(v2_0.getColumnIndex("display_name")));
                String v6_0 = p19.getContentResolver();
                java.util.Date v5_5 = new StringBuilder();
                v5_5.append("contact_id=");
                v5_5.append(v4_3);
                android.database.Cursor v4_4 = v6_0.query(android.provider.ContactsContract$CommonDataKinds$Phone.CONTENT_URI, 0, v5_5.toString(), 0, 0);
                if (v4_4 != null) {
                    while (v4_4.moveToNext()) {
                        String v6_1 = v4_4.getString(v4_4.getColumnIndex("data1"));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "phone");
                        String v12 = kotlin.text.StringsKt.replace$default(v6_1, "-", "", 0, 4, 0);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "phone");
                        String v6_3 = kotlin.text.StringsKt.replace$default(v12, " ", "", 0, 4, 0);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "phone");
                        v3_2.setPhone(v6_3);
                    }
                }
                if (!android.text.TextUtils.isEmpty(v3_2.getPhone())) {
                    v3_2.setCreateTime(new java.util.Date());
                    v0_2.add(v3_2);
                }
                if (v4_4 != null) {
                    v4_4.close();
                }
            }
        }
        if (v2_0 != null) {
            v2_0.close();
        }
        return v0_2;
    }

    public final boolean f(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "string");
        int v0_1 = p6.length();
        int v2 = 0;
        while (v2 < v0_1) {
            char v3 = p6.charAt(v2);
            if ((19968 <= v3) && (v3 < 40869)) {
                v2++;
            } else {
                return 0;
            }
        }
        return 1;
    }
}
