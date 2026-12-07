package com.yunke.module_auxiliary.provider;
public final class AuxiliaryProvider extends android.content.ContentProvider {
    private final String TAG;

    public AuxiliaryProvider()
    {
        this.TAG = "CallingService:AuxiliaryProvider";
        return;
    }

    public android.os.Bundle call(String p7, String p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "method");
        android.os.Bundle v1_6 = this.TAG;
        String v2_7 = new StringBuilder("method=");
        v2_7.append(p7);
        com.yunke.module_auxiliary.util.LogUtil.w(v1_6, v2_7.toString());
        android.os.Bundle v1_1 = p7.hashCode();
        if (v1_1 == -1748776794) {
            if (p7.equals("analysisData")) {
                try {
                    String v2_2;
                    android.os.Bundle v1_5 = new android.os.Bundle();
                } catch (String v0_1) {
                    v0_1.printStackTrace();
                }
                if (p9 == null) {
                    v2_2 = "";
                } else {
                    v2_2 = p9.getString("phone");
                    if (v2_2 == null) {
                    }
                }
                com.yunke.module_auxiliary.http.bean.AnalysisResultBean v3_0 = com.yunke.module_auxiliary.service.CallingDataManage.getData(v2_2);
                String v4 = this.TAG;
                StringBuilder v5_1 = new StringBuilder("analysisData  phone=");
                v5_1.append(v2_2);
                v5_1.append("  bean=");
                v5_1.append(v3_0);
                com.yunke.module_auxiliary.util.LogUtil.w(v4, v5_1.toString());
                v1_5.putString("jsonData", new com.google.gson.Gson().toJson(v3_0));
                return v1_5;
            }
        } else {
            if (v1_1 == -1542056814) {
                if (p7.equals("isOpenAuxiliary")) {
                    String v7_2;
                    if (!com.yunke.module_auxiliary.AuxiliaryUtil.isOpenAuxiliary()) {
                        v7_2 = "0";
                    } else {
                        v7_2 = "1";
                    }
                    com.yunke.module_auxiliary.util.LogUtil.w(this.TAG, "是否开启AI实时辅助  isOpen=".concat(v7_2));
                    android.os.Bundle v8_3 = new android.os.Bundle();
                    v8_3.putString("isOpen", v7_2);
                    return v8_3;
                }
            } else {
                if ((v1_1 == 887337293) && (p7.equals("showWindow"))) {
                    com.yunke.module_auxiliary.util.WindowManage.showAuxiliaryWindow(com.yunke.module_auxiliary.AuxiliaryUtil.getContext());
                }
            }
        }
        return super.call(p7, p8, p9);
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uri");
        return 1;
    }

    public String getType(android.net.Uri p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uri");
        return "vnd.android.cursor.dir/vnd.com.yunke.module_auxiliary.data";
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
        return 1;
    }
}
