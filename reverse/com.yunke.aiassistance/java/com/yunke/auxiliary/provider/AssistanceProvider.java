package com.yunke.auxiliary.provider;
public final class AssistanceProvider extends android.content.ContentProvider {
    private final String TAG;

    public AssistanceProvider()
    {
        this.TAG = "AssistanceProvider";
        return;
    }

    public android.os.Bundle call(String p7, String p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "method");
        com.yunke.auxiliary.util.LogUtil.w(this.TAG, new StringBuilder("method=").append(p7).toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "analysisData")) {
            return super.call(p7, p8, p9);
        } else {
            try {
                android.os.Bundle v7_4;
                if (com.yunke.auxiliary.AuxiliaryUtil.isAutoSummaryEnabled()) {
                    String v8_2;
                    v7_4 = new android.os.Bundle();
                    if (p9 == 0) {
                        v8_2 = "";
                    } else {
                        v8_2 = p9.getString("phone");
                        if (v8_2 == null) {
                        }
                    }
                    int v9_2;
                    int v9_1 = com.yunke.auxiliary.service.CallingDataManage.getData(v8_2);
                    com.yunke.auxiliary.util.LogUtil.w(this.TAG, new StringBuilder("analysisData  phone=").append(v8_2).append("  bean=").append(v9_1).toString());
                    if (v9_1 == 0) {
                        v9_2 = 0;
                    } else {
                        v9_2 = new com.google.gson.Gson().toJson(v9_1);
                    }
                    v7_4.putString("jsonData", v9_2);
                } else {
                    v7_4 = new android.os.Bundle();
                }
            } catch (android.os.Bundle v7_6) {
                com.yunke.auxiliary.util.LogUtil.e(this.TAG, new StringBuilder("analysisData error: ").append(v7_6.getMessage()).toString());
                v7_4 = new android.os.Bundle();
            } catch (android.os.Bundle v7_11) {
                com.yunke.auxiliary.service.CallingDataManage.clearData();
                com.yunke.auxiliary.util.LogUtil.e(this.TAG, "analysisData clearData");
                throw v7_11;
            }
            com.yunke.auxiliary.service.CallingDataManage.clearData();
            com.yunke.auxiliary.util.LogUtil.e(this.TAG, "analysisData clearData");
            return v7_4;
        }
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public String getType(android.net.Uri p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uri");
        return 0;
    }

    public android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public boolean onCreate()
    {
        return 1;
    }

    public android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 0;
    }
}
