package com.yunke.helper;
public class OperationInfoService extends android.app.IntentService {
    private static final java.util.List a;

    static OperationInfoService()
    {
        String v3 = "50";
        String v5 = "92";
        String v7 = "6";
        String v9 = "4";
        String v11 = "53";
        String v13 = "8";
        String v15 = "9";
        String v17 = "55";
        String v19 = "11";
        String v21 = "21";
        String v23 = "14";
        String v25 = "79";
        String v27 = "94";
        String v29 = "18";
        String v31 = "68";
        String v33 = "42";
        String v35 = "26";
        String v37 = "40";
        String v39 = "86";
        String v41 = "81";
        String v43 = "200";
        String v45 = "202";
        String v47 = "204";
        String v49 = "97";
        String v51 = "112";
        String v53 = "115";
        String v55 = "118";
        String v57 = "120";
        String v59 = "125";
        String v61 = "127";
        String v63 = "129";
        String v65 = "131";
        String v67 = "133";
        String v69 = "135";
        String v71 = "138";
        String v73 = "140";
        String v75 = "141";
        String v77 = "143";
        String v79 = "145";
        com.yunke.helper.OperationInfoService.a = java.util.Arrays.asList(new String[] {"16", "148"}));
        return;
    }

    public OperationInfoService()
    {
        super("OperationInfoService");
        return;
    }

    public static void a(android.content.Context p2, String p3)
    {
        if (com.yunke.helper.OperationInfoService.a.contains(p3)) {
            android.content.Intent v0_3 = new android.content.Intent(p2, com.yunke.helper.OperationInfoService);
            v0_3.putExtra("type", p3);
            p2.startService(v0_3);
        }
        return;
    }

    public static void b(android.content.Context p2, String p3, String p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.OperationInfoService);
        v0_1.putExtra("type", p3);
        v0_1.putExtra("materialId", p4);
        p2.startService(v0_1);
        return;
    }

    protected void onHandleIntent(android.content.Intent p4)
    {
        if (p4 != null) {
            com.yunke.helper.OperationInfoService$b v0_4 = p4.getStringExtra("type");
            retrofit2.Call v4_7 = p4.getStringExtra("materialId");
            if ((android.text.TextUtils.isEmpty(v4_7)) || (android.text.TextUtils.isEmpty(v0_4))) {
                if (!android.text.TextUtils.isEmpty(v0_4)) {
                    com.yunke.common.net.d.witchNewWxz().m(new com.yunke.common.net.request.SaveOperationBody().setOperationType(v0_4)).enqueue(new com.yunke.helper.OperationInfoService$b(this));
                }
            } else {
                com.yunke.common.net.d.witchNewWxz().U0(new com.yunke.common.net.request.SaveMaterilaCountBody().setMaterialId(v4_7).setMaterialType(v0_4)).enqueue(new com.yunke.helper.OperationInfoService$a(this));
                return;
            }
        }
        return;
    }
}
