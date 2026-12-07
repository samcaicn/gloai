package com.yunke.helper.ui.wxMessageReceiver;
public class NewMessageReceiver extends android.content.BroadcastReceiver {

    public NewMessageReceiver()
    {
        return;
    }

    public static android.content.ContentValues a(android.os.Bundle p5)
    {
        android.content.ContentValues v0_1 = new android.content.ContentValues();
        java.util.Iterator v1_1 = p5.keySet().iterator();
        while (v1_1.hasNext()) {
            String v2_1 = ((String) v1_1.next());
            byte[] v3_0 = p5.get(v2_1);
            java.util.Objects.toString(v3_0);
            if (!(v3_0 instanceof String)) {
                if (!(v3_0 instanceof Integer)) {
                    if (!(v3_0 instanceof Long)) {
                        if (!(v3_0 instanceof Float)) {
                            if (!(v3_0 instanceof Double)) {
                                if (!(v3_0 instanceof Boolean)) {
                                    if ((v3_0 instanceof byte[])) {
                                        v0_1.put(v2_1, ((byte[]) v3_0));
                                    }
                                } else {
                                    v0_1.put(v2_1, ((Boolean) v3_0));
                                }
                            } else {
                                v0_1.put(v2_1, ((Double) v3_0));
                            }
                        } else {
                            v0_1.put(v2_1, ((Float) v3_0));
                        }
                    } else {
                        v0_1.put(v2_1, ((Long) v3_0));
                    }
                } else {
                    v0_1.put(v2_1, ((Integer) v3_0));
                }
            } else {
                v0_1.put(v2_1, ((String) v3_0));
            }
        }
        return v0_1;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        return;
    }
}
