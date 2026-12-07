package com.yunke.helper.ui.logsummary.viewmodel;
public final class LogSummeryViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int h = 8;
    private androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final androidx.lifecycle.MutableLiveData g;

    static LogSummeryViewModel()
    {
        return;
    }

    public LogSummeryViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_3;
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        v0_3.setValue(Integer.valueOf(0));
        return;
    }

    private final com.yunke.common.net.entity.PostLogModel a(int p7, String p8, String p9, int p10, int p11)
    {
        int v8_1;
        int v1_0 = 0;
        if (p7 != 1) {
            v8_1 = 0;
        } else {
            v8_1 = this.c(p8);
        }
        if (p7 == 1) {
            v1_0 = this.c(p9);
        }
        String v3 = v1_0;
        Integer v4 = Integer.valueOf(p10);
        if (p7 != 2) {
            p11 = 0;
        }
        return new com.yunke.common.net.entity.PostLogModel(p7, v8_1, v3, v4, Integer.valueOf(p11));
    }

    static synthetic com.yunke.common.net.entity.PostLogModel b(com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel p1, int p2, String p3, String p4, int p5, int p6, int p7, Object p8)
    {
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = java.util.Calendar.getInstance().get(1);
        }
        if ((p7 & 16) != 0) {
            p6 = (java.util.Calendar.getInstance().get(2) + 1);
        }
        return p1.a(p2, p3, p4, p5, p6);
    }

    private final String c(String p9)
    {
        try {
            String v2;
            if (!kotlin.text.StringsKt.isBlank(p9)) {
                v2 = p9;
                String v9_1 = kotlin.text.StringsKt.split$default(p9, new String[] {"-"}), 0, 0, 6, 0);
                if (v9_1.size() == 3) {
                    String v1_4 = ((String) v9_1.get(0));
                    String v3_4 = kotlin.text.StringsKt.padStart(((String) v9_1.get(1)), 2, 48);
                    String v9_4 = kotlin.text.StringsKt.padStart(((String) v9_1.get(2)), 2, 48);
                    StringBuilder v4_2 = new StringBuilder();
                    v4_2.append(v1_4);
                    v4_2.append("-");
                    v4_2.append(v3_4);
                    v4_2.append("-");
                    v4_2.append(v9_4);
                    return v4_2.toString();
                }
            } else {
                v2 = p9;
            }
        } catch (Exception) {
        } catch (Exception) {
        }
        return v2;
    }

    private final void m()
    {
        int v0_2 = ((Integer) this.b.getValue());
        if (v0_2 != 0) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel$loadData$1(v0_2.intValue(), this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.a;
    }

    public final void f(com.yunke.common.net.entity.PostLogModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "postLogModel");
        com.yunke.common.net.d.witchNewWxz().a1(p2).enqueue(new com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel$getLogHistory$1(this));
        return;
    }

    public final void g()
    {
        this.f(new com.yunke.common.net.entity.PostLogModel(0, 0, 0, 0, 0, 30, 0));
        return;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.c;
    }

    public final androidx.lifecycle.MutableLiveData j()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData k()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData l()
    {
        return this.f;
    }

    public final void n(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "start");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "end");
        this.d.setValue(p2);
        this.e.setValue(p3);
        this.m();
        return;
    }

    public final void o(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void p(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "time");
        this.c.setValue(p2);
        return;
    }

    public final void q(int p2)
    {
        this.b.setValue(Integer.valueOf(p2));
        return;
    }

    public final void r(int p2)
    {
        this.f.setValue(Integer.valueOf(p2));
        this.m();
        return;
    }

    public final void s(int p2, int p3)
    {
        this.f.setValue(Integer.valueOf(p2));
        this.g.setValue(Integer.valueOf(p3));
        this.m();
        return;
    }
}
