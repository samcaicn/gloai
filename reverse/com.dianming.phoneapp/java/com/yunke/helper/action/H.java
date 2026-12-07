package com.yunke.helper.action;
public class H {
    private static final java.util.List mPopList;
    private static final com.yunke.helper.action.H ourInstance;
    private java.util.HashMap mActions;
    private boolean mMatchCurrentRealUi;
    private android.util.SparseArray mTaskMethods;
    private long mUpdateTime;
    private com.yunke.helper.action.ActionService service;

    static H()
    {
        com.yunke.helper.action.H.ourInstance = new com.yunke.helper.action.H();
        String v3 = "an3.";
        String v5 = "wr3.";
        String v7 = "by3.";
        String v9 = "h14.";
        String v11 = "p64.";
        String v13 = "k64.";
        String v15 = "tc4.";
        String v17 = "xf4.";
        String v19 = "yj4.";
        com.yunke.helper.action.H.mPopList = java.util.Arrays.asList(new String[] {"se3.", "tr4."}));
        return;
    }

    private H()
    {
        this.mTaskMethods = new android.util.SparseArray();
        this.mActions = new java.util.HashMap();
        return;
    }

    static bridge synthetic java.util.HashMap a(com.yunke.helper.action.H p0)
    {
        return p0.mActions;
    }

    static bridge synthetic boolean b(com.yunke.helper.action.H p0, String[] p1)
    {
        return p0.uiClassNamesContains(p1);
    }

    static bridge synthetic boolean c(com.yunke.helper.action.H p0, String p1)
    {
        return p0.uiStartsWith(p1);
    }

    public static com.yunke.helper.action.H getInstance()
    {
        return com.yunke.helper.action.H.ourInstance;
    }

    private boolean uiClassNamesContains(String[] p4)
    {
        java.util.Iterator v0_1 = com.yunke.helper.action.H.mPopList.iterator();
        while (v0_1.hasNext()) {
            if (java.util.Arrays.asList(p4).contains(((String) v0_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    private boolean uiStartsWith(String p3)
    {
        java.util.Iterator v0_1 = com.yunke.helper.action.H.mPopList.iterator();
        while (v0_1.hasNext()) {
            if (p3.startsWith(((String) v0_1.next()))) {
                return 1;
            }
        }
        return 0;
    }

    public com.yunke.helper.action.ActionService createService()
    {
        if (this.service == null) {
            this.service = ((com.yunke.helper.action.ActionService) reflect.Proxy.newProxyInstance(com.yunke.helper.action.ActionService.getClassLoader(), new Class[] {com.yunke.helper.action.ActionService}), new com.yunke.helper.action.H$1(this)));
        }
        return this.service;
    }

    public void excuteServiceMethods(int p11, android.view.accessibility.AccessibilityEvent p12)
    {
        reflect.Method v0_5 = ((java.util.List) this.mTaskMethods.get(p11));
        if (v0_5 == null) {
            v0_5 = new java.util.ArrayList();
            Object[] v2_0 = com.yunke.helper.action.ActionService.getDeclaredMethods();
            java.util.List v3_0 = v2_0.length;
            int v4_0 = 0;
            while (v4_0 < v3_0) {
                String v5_0 = v2_0[v4_0];
                String v6_3 = ((com.yunke.helper.annotation.TASK_IDS) v5_0.getAnnotation(com.yunke.helper.annotation.TASK_IDS)).value();
                int v8 = 0;
                while (v8 < v6_3.length) {
                    if (v6_3[v8] != p11) {
                        v8++;
                    } else {
                        v0_5.add(v5_0);
                        break;
                    }
                }
                v4_0++;
            }
            this.mTaskMethods.put(p11, v0_5);
            com.yunke.helper.action.WechatCurrentActivity.j().k(((java.util.List) this.mTaskMethods.get(p11)), p11);
        }
        if (p12.getEventType() == 32) {
            String v11_5 = com.yunke.helper.action.WechatCurrentActivity.j().i();
            if (android.text.TextUtils.isEmpty(v11_5)) {
                String v11_7 = new StringBuilder();
                v11_7.append("准备执行Actions,识别页面为 null222 ,原始页面：");
                v11_7.append(p12.getClassName());
                com.yunke.util.j.c("wxz", v11_7.toString());
                java.util.Objects.toString(p12.getClassName());
            } else {
                if (android.text.TextUtils.equals(v11_5, p12.getClassName())) {
                    com.yunke.helper.action.ActionService v1_6 = new StringBuilder();
                    v1_6.append("准备执行Actions,识别页面和原始相同 ,实际页面：");
                    v1_6.append(v11_5);
                    com.yunke.util.j.c("wxz", v1_6.toString());
                    this.mMatchCurrentRealUi = 1;
                    if (p12 == null) {
                        return;
                    } else {
                        String v11_1 = v0_5.iterator();
                        while (v11_1.hasNext()) {
                            ((reflect.Method) v11_1.next()).invoke(com.yunke.helper.action.H.getInstance().createService(), new Object[] {p12}));
                        }
                        return;
                    }
                } else {
                    if (this.mMatchCurrentRealUi) {
                        java.util.Objects.toString(p12.getClassName());
                        Object[] v2_12 = new StringBuilder();
                        v2_12.append("准备执行Actions,识别页面和原始不同 ,原始页面：");
                        v2_12.append(p12.getClassName());
                        v2_12.append(" ,实际页面：");
                        v2_12.append(v11_5);
                        com.yunke.util.j.c("wxz", v2_12.toString());
                        this.mMatchCurrentRealUi = 0;
                        p12 = com.yunke.helper.task.data.ObtainWindowStateChangeEvent.obtainEvent(v11_5);
                    } else {
                        java.util.Objects.toString(p12.getClassName());
                        com.yunke.helper.action.ActionService v1_9 = new StringBuilder();
                        v1_9.append("准备执行Actions,识别页面和原始不同 ,原始页面：");
                        v1_9.append(p12.getClassName());
                        v1_9.append(" ,实际页面：");
                        v1_9.append(v11_5);
                        v1_9.append(" ,这是连续第二次不同，放弃执行这次...");
                        com.yunke.util.j.c("wxz", v1_9.toString());
                        this.mMatchCurrentRealUi = 1;
                    }
                }
            }
            p12 = 0;
        }
    }

    public long getUpdateTime()
    {
        return this.mUpdateTime;
    }

    public void releaseActions()
    {
        this.mActions.clear();
        return;
    }

    public void updateOpreateTime()
    {
        this.mUpdateTime = System.currentTimeMillis();
        return;
    }

    public void updateOpreateTimeForward(long p3)
    {
        this.mUpdateTime = Math.max((System.currentTimeMillis() + p3), this.mUpdateTime);
        return;
    }

    public void updateOpreateTimeForwards(long p5)
    {
        this.mUpdateTime = (Math.max((System.currentTimeMillis() + p5), this.mUpdateTime) + p5);
        return;
    }
}
