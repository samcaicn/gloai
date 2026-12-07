package com.yunke.helper.accessibility;
public abstract class BaseMsgControl implements com.yunke.rpa.accessibilty.AccessibilityDelegate {
    public static final int j = 8;
    private final android.content.Context a;
    private final String b;
    private final boolean c;
    private final java.util.List d;
    private final long e;
    private final java.util.concurrent.atomic.AtomicBoolean f;
    private final long g;
    private int h;
    private long i;

    static BaseMsgControl()
    {
        return;
    }

    public BaseMsgControl(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mContext");
        this.a = p3;
        int v3_7 = this.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "this::class.java.simpleName");
        this.b = v3_7;
        this.c = 1;
        this.d = kotlin.collections.CollectionsKt.emptyList();
        this.e = 900000;
        this.f = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.g = 120000;
        this.h = -1;
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicBoolean c(com.yunke.helper.accessibility.BaseMsgControl p0)
    {
        return p0.f;
    }

    public static final synthetic long d(com.yunke.helper.accessibility.BaseMsgControl p2)
    {
        return p2.g;
    }

    public static final synthetic boolean e(com.yunke.helper.accessibility.BaseMsgControl p0, com.yunke.repository.db.table.MsgKeywordModel p1)
    {
        return p0.r(p1);
    }

    private final boolean n()
    {
        if ((!com.yunke.login.l0.A().x()) && (!com.yunke.common.utils.b0.n())) {
            return 0;
        } else {
            return 1;
        }
    }

    static synthetic Object p(com.yunke.helper.accessibility.BaseMsgControl p7, String p8, String p9, kotlin.coroutines.Continuation p10)
    {
        java.util.List v8_1 = com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.h(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryUtil.a, p7.a, p8, p9, 0, 8, 0);
        if (!v8_1.isEmpty()) {
            String v7_1 = p7.b;
            String v9_2 = com.blankj.utilcode.util.k0.v(v8_1);
            StringBuilder v10_1 = new StringBuilder();
            v10_1.append(v7_1);
            v10_1.append(" 匹配内容-");
            v10_1.append(p9);
            v10_1.append("-命中-");
            v10_1.append(v9_2);
            com.yunke.util.j.c(v7_1, v10_1.toString());
        }
        return v8_1;
    }

    private final boolean r(com.yunke.repository.db.table.MsgKeywordModel p4)
    {
        if ((!android.text.TextUtils.isEmpty(p4.getMessage())) && (!android.text.TextUtils.isEmpty(p4.getCombinationMsg()))) {
            int v0_1 = this.h();
            if ((v0_1 == 0) || (!v0_1.isEmpty())) {
                int v0_2 = v0_1.iterator();
                while (v0_2.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_2.next()), p4.getMessage())) {
                    }
                    return 0;
                }
            }
            if ((!android.text.TextUtils.isEmpty(p4.getCustomerWxNickName())) || ((!android.text.TextUtils.isEmpty(p4.getUserWxNickName())) && (p4.getType() == 2))) {
                return 1;
            }
        }
        return 0;
    }

    public final void a(android.accessibilityservice.AccessibilityService p8, android.view.accessibility.AccessibilityEvent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "event");
        if ((!com.yunke.common.utils.b0.b("key_usage_permissions", 0)) && ((com.yunke.common.utils.b0.b("key_script_library_setting", 1)) && ((com.yunke.common.utils.b0.b("key_script_library_window_setting", 1)) && ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0))))) {
            int v1_0 = System.currentTimeMillis();
            com.yunke.helper.accessibility.BaseMsgControl$a v3_2 = 2;
            if ((v1_0 - this.i) > this.e) {
                int v8_11;
                if (!this.n()) {
                    v8_11 = 1;
                } else {
                    v8_11 = 2;
                }
                this.h = v8_11;
                int v5_1 = this.b;
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append(v5_1);
                v6_1.append("-------- 刷新 VIP 状态--");
                v6_1.append(v8_11);
                com.yunke.util.LogUtils.a.c(v6_1.toString());
                this.i = v1_0;
            }
            if (this.h == -1) {
                if (!this.n()) {
                    v3_2 = 1;
                }
                this.h = v3_2;
            }
            if (this.h > 1) {
                if (this.f.compareAndSet(0, 1)) {
                    kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.accessibility.BaseMsgControl$a(this, 0), 3, 0);
                    return;
                } else {
                    String v9_2 = this.b;
                    kotlinx.coroutines.CoroutineScope v0_4 = new StringBuilder();
                    v0_4.append(v9_2);
                    v0_4.append("-------- 管线在跑，丢弃本事件");
                    com.yunke.util.LogUtils.a.c(v0_4.toString());
                    return;
                }
            } else {
                String v9_5 = this.b;
                kotlinx.coroutines.CoroutineScope v0_6 = new StringBuilder();
                v0_6.append(v9_5);
                v0_6.append("-------- 当前用户无话术库权限或非 VIP");
                com.yunke.util.LogUtils.a.c(v0_6.toString());
                return;
            }
        } else {
            return;
        }
    }

    public final java.util.Set b()
    {
        return kotlin.collections.SetsKt.setOf(Integer.valueOf(4096));
    }

    protected abstract Object f(boolean p0, kotlin.coroutines.Continuation p1);

    protected final android.content.Context g()
    {
        return this.a;
    }

    public abstract String getPackageName();

    protected java.util.List h()
    {
        return this.d;
    }

    public abstract int i();

    public boolean j()
    {
        return this.c;
    }

    protected final String k()
    {
        return this.b;
    }

    public abstract boolean l();

    public abstract boolean m();

    protected Object o(String p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.accessibility.BaseMsgControl.p(this, p1, p2, p3);
    }

    protected void q(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "toShow");
        com.yunke.helper.ui.windows.Windows.P(com.yunke.helper.ui.windows.Windows.a, p8, 0, 0, 6, 0);
        return;
    }
}
