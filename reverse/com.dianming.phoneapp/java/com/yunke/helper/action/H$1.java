package com.yunke.helper.action;
 class H$1 implements java.lang.reflect.InvocationHandler {
    final synthetic com.yunke.helper.action.H a;

    H$1(com.yunke.helper.action.H p1)
    {
        this.a = p1;
        return;
    }

    public Object invoke(Object p11, reflect.Method p12, Object[] p13)
    {
        com.yunke.helper.action.Action v11_0 = 0;
        StringBuilder v13_2 = ((android.view.accessibility.AccessibilityEvent) p13[0]);
        String v0_1 = v13_2.getClassName().toString();
        com.yunke.helper.action.ActionAssertEntity v1_1 = ((com.yunke.helper.action.ActionAssertEntity) com.yunke.helper.action.H.a(this.a).get(p12));
        if (v1_1 == null) {
            if (p12.getAnnotations() == null) {
                throw new IllegalArgumentException("you should identify the required annotations!");
            } else {
                String[] v7;
                String v6;
                com.yunke.helper.action.ActionAssertEntity v1_6 = ((com.yunke.helper.annotation.RUN) p12.getAnnotation(com.yunke.helper.annotation.RUN)).value();
                int v3_0 = v1_6.getAnnotations();
                int v4 = -1;
                if (v3_0 == 0) {
                    v6 = 0;
                    v7 = 0;
                } else {
                    int v5 = v3_0.length;
                    v6 = 0;
                    v7 = 0;
                    while (v11_0 < v5) {
                        com.yunke.helper.annotation.EVENT_CLASSES v8_0 = v3_0[v11_0];
                        if (!(v8_0 instanceof com.yunke.helper.annotation.EVENT_TYPE)) {
                            if (!(v8_0 instanceof com.yunke.helper.annotation.EVENT_CLASS)) {
                                if ((v8_0 instanceof com.yunke.helper.annotation.EVENT_CLASSES)) {
                                    v7 = ((com.yunke.helper.annotation.EVENT_CLASSES) v8_0).value();
                                }
                            } else {
                                v6 = ((com.yunke.helper.annotation.EVENT_CLASS) v8_0).value();
                            }
                        } else {
                            v4 = ((com.yunke.helper.annotation.EVENT_TYPE) v8_0).value();
                        }
                        v11_0++;
                    }
                }
                if (v4 < 0) {
                    StringBuilder v13_4 = new StringBuilder();
                    v13_4.append("类 ");
                    v13_4.append(v1_6.getName());
                    v13_4.append("必须指定一个触发事件的类型 EVENT_TYPE 来过滤触发的事件");
                    throw new IllegalArgumentException(v13_4.toString());
                } else {
                    if ((android.text.TextUtils.isEmpty(v6)) && ((v7 == null) || (v7.length == 0))) {
                        StringBuilder v13_6 = new StringBuilder();
                        v13_6.append("类 ");
                        v13_6.append(v1_6.getName());
                        v13_6.append("必须指定一个类名 EVENT_CLASS 来过滤触发的事件");
                        throw new IllegalArgumentException(v13_6.toString());
                    } else {
                        com.yunke.helper.action.Action v11_37 = com.yunke.helper.action.H.a(this.a);
                        v1_1 = new com.yunke.helper.action.ActionAssertEntity().d(v4).b(v6).c(v7).a(((com.yunke.helper.action.Action) v1_6.newInstance()));
                        v11_37.put(p12, v1_1);
                    }
                }
            }
        }
        if ((v1_1.h() != v13_2.getEventType()) || (v1_1.g() == null)) {
            if (!android.text.TextUtils.equals(v1_1.f(), v0_1)) {
                if (((!com.yunke.helper.task.TaskId.assertTaskId(53)) && (!com.yunke.helper.task.TaskId.assertTaskId(61))) || ((!v0_1.startsWith("com.tencent.mm.plugin.appbrand.ui.AppBrandUI")) || (!"com.tencent.mm.plugin.appbrand.ui.AppBrandUI".equals(v1_1.f())))) {
                    if ((v1_1.h() == v13_2.getEventType()) && ((v1_1.g() != null) && ((com.yunke.helper.action.H.b(this.a, v1_1.g())) && (com.yunke.helper.action.H.c(this.a, v0_1))))) {
                        v1_1.e().getClass();
                        com.yunke.helper.w0.g();
                        v1_1.e().a(v13_2);
                    }
                } else {
                    com.yunke.helper.w0.g();
                    v1_1.e().a(v13_2);
                }
            } else {
                String[] v12_6;
                com.yunke.helper.action.Action v11_21 = new StringBuilder();
                if (v1_1.g() == null) {
                    v12_6 = v1_1.f();
                } else {
                    v12_6 = java.util.Arrays.toString(v1_1.g());
                }
                v11_21.append(v12_6);
                v11_21.append("-");
                v11_21.append(v1_1.e().getClass().getSimpleName());
                com.yunke.util.j.c("wxz", v11_21.toString());
                if (v1_1.g() == null) {
                    v1_1.f();
                } else {
                    java.util.Arrays.toString(v1_1.g());
                }
                v1_1.e().getClass();
                com.yunke.helper.w0.g();
                v1_1.e().a(v13_2);
            }
        } else {
            if (!java.util.Arrays.asList(v1_1.g()).contains(v0_1)) {
            }
        }
        return 0;
    }
}
