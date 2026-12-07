package com.yunke.shenlanvoice.Utils;
public class UIAppManager {
    public static java.util.ArrayList ACTIVITY_LIST = None;
    public static int FRONT_ACTIVITY_COUNT = 0;
    public static final int REQUEST_CODE_INVALID = 255;
    public static java.util.ArrayList SING_ACTIVITY_LIST;
    private static String mActivityJumpTag;
    private static long mClickTime;

    static UIAppManager()
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST = new java.util.ArrayList();
        com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST = new java.util.ArrayList();
        com.yunke.shenlanvoice.Utils.UIAppManager.FRONT_ACTIVITY_COUNT = 0;
        return;
    }

    public UIAppManager()
    {
        return;
    }

    private static void addActivity(android.app.Activity p1)
    {
        java.util.ArrayList v0_0 = com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST;
        if ((v0_0 != null) && (!v0_0.contains(p1))) {
            com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST.add(p1);
        }
        return;
    }

    public static void addSingleActivity(android.app.Activity p1)
    {
        java.util.ArrayList v0_0 = com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST;
        if ((v0_0 != null) && (!v0_0.contains(p1))) {
            com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST.add(p1);
        }
        return;
    }

    public static boolean checkDoubleClick(android.content.Intent p8)
    {
        String v8_2;
        int v1 = 1;
        if (p8.getComponent() == null) {
            if (p8.getAction() != null) {
                v8_2 = p8.getAction();
                if ((v8_2.equals(com.yunke.shenlanvoice.Utils.UIAppManager.mActivityJumpTag)) && (com.yunke.shenlanvoice.Utils.UIAppManager.mClickTime >= (android.os.SystemClock.uptimeMillis() - 500))) {
                    v1 = 0;
                }
                com.yunke.shenlanvoice.Utils.UIAppManager.mActivityJumpTag = v8_2;
                com.yunke.shenlanvoice.Utils.UIAppManager.mClickTime = android.os.SystemClock.uptimeMillis();
            }
        } else {
            v8_2 = p8.getComponent().getClassName();
        }
        return v1;
    }

    public static void finishAll()
    {
        android.util.Log.e("finish", "finishAll ---- finishAll");
        int v0_4 = com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST;
        if ((v0_4 != 0) && (!v0_4.isEmpty())) {
            int v0_1 = com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST.size();
            if (v0_1 > 0) {
                int v1_1 = 0;
                while (v1_1 < v0_1) {
                    ((android.app.Activity) com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST.get(v1_1)).finish();
                    v1_1++;
                }
            }
            com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST.clear();
            com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST = 0;
        }
        return;
    }

    public static void finishSingleActivity()
    {
        android.util.Log.e("finish", "finishSingleActivity ---- finishSingleActivity");
        java.util.ArrayList v0_3 = com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST;
        if ((v0_3 != null) && (!v0_3.isEmpty())) {
            java.util.ArrayList v0_1 = com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST.size();
            if (v0_1 > null) {
                int v1_1 = 0;
                while (v1_1 < v0_1) {
                    ((android.app.Activity) com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST.get(v1_1)).finish();
                    v1_1++;
                }
            }
            com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST.clear();
        }
        return;
    }

    public static void onCreate(android.app.Activity p0)
    {
        if (com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST == null) {
            com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST = new java.util.ArrayList();
        }
        return;
    }

    public static void onDestory(android.app.Activity p4)
    {
        android.util.Log.e("打印", new StringBuilder().append(com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST).append(" === activity === ").append(p4).toString());
        java.util.ArrayList v0_3 = com.yunke.shenlanvoice.Utils.UIAppManager.ACTIVITY_LIST;
        if (v0_3 != null) {
            v0_3.remove(p4);
        }
        android.util.Log.e("打印", new StringBuilder().append(com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST).append(" === activity === ").append(p4).toString());
        java.util.ArrayList v0_10 = com.yunke.shenlanvoice.Utils.UIAppManager.SING_ACTIVITY_LIST;
        if (v0_10 != null) {
            v0_10.remove(p4);
        }
        return;
    }

    public static void onPause(android.app.Activity p0)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.FRONT_ACTIVITY_COUNT = (com.yunke.shenlanvoice.Utils.UIAppManager.FRONT_ACTIVITY_COUNT - 1);
        return;
    }

    public static void onResume(android.app.Activity p0)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.FRONT_ACTIVITY_COUNT = (com.yunke.shenlanvoice.Utils.UIAppManager.FRONT_ACTIVITY_COUNT + 1);
        return;
    }

    public static void start(android.app.Activity p0, androidx.fragment.app.Fragment p1, Class p2, android.os.Bundle p3, int p4, int p5, int p6, int p7)
    {
        if (p1 != null) {
            p0 = p1.getActivity();
        }
        if (p0 != null) {
            android.content.Intent v1_2 = new android.content.Intent(p0, p2);
            if (p3) {
                v1_2.putExtras(p3);
            }
            if (p7 != -1) {
                v1_2.setFlags(p7);
            }
            if (com.yunke.shenlanvoice.Utils.UIAppManager.checkDoubleClick(v1_2)) {
                if (-1 != p4) {
                    p0.startActivityForResult(v1_2, p4);
                } else {
                    p0.startActivity(v1_2);
                }
            }
            com.yunke.shenlanvoice.Utils.UIAppManager.addActivity(p0);
        }
        return;
    }

    public static void start(android.app.Activity p8, Class p9)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, 0, -1, 0, 0, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, int p10)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, 0, p10, 0, 0, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, int p10, int p11)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, 0, -1, p10, p11, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, int p10, int p11, int p12)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, 0, p10, p11, p12, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, android.os.Bundle p10)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, p10, -1, 0, 0, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, android.os.Bundle p10, int p11)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, p10, p11, 0, 0, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, android.os.Bundle p10, int p11, int p12)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, p10, -1, p11, p12, -1);
        return;
    }

    public static void start(android.app.Activity p8, Class p9, android.os.Bundle p10, int p11, int p12, int p13)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, p10, p11, p12, p13, -1);
        return;
    }

    public static void start(androidx.fragment.app.Fragment p8, Class p9)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(0, p8, p9, 0, -1, 0, 0, -1);
        return;
    }

    public static void start(androidx.fragment.app.Fragment p8, Class p9, int p10)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(0, p8, p9, 0, p10, 0, 0, -1);
        return;
    }

    public static void start(androidx.fragment.app.Fragment p8, Class p9, android.os.Bundle p10)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(0, p8, p9, p10, -1, 0, 0, -1);
        return;
    }

    public static void start(androidx.fragment.app.Fragment p8, Class p9, android.os.Bundle p10, int p11)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(0, p8, p9, p10, p11, 0, 0, -1);
        return;
    }

    public static void startFlag(android.app.Activity p8, Class p9, int p10)
    {
        com.yunke.shenlanvoice.Utils.UIAppManager.start(p8, 0, p9, 0, -1, 0, 0, p10);
        return;
    }
}
