package com.yunke.lib_call.dialer.assist;
public final class CallAssistSession$onCustomerFinal$1 {
    public final synthetic String a;

    public CallAssistSession$onCustomerFinal$1(String p1)
    {
        this.a = p1;
        return;
    }

    public final void a(String p2, String p3)
    {
        if ((p3 != null) && (p3.length() != 0)) {
            v20.h = p3;
        }
        kotlinx.coroutines.flow.MutableStateFlow v3_1 = v20.c;
        if (kotlin.jvm.internal.Intrinsics.areEqual(((x20) v3_1.getValue()).a, this.a)) {
            v3_1.setValue(x20.a(((x20) v3_1.getValue()), p2, w20.d));
        }
        return;
    }

    public final void b(String p3)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = v20.c;
        if (kotlin.jvm.internal.Intrinsics.areEqual(((x20) v0.getValue()).a, this.a)) {
            v0.setValue(x20.a(((x20) v0.getValue()), p3, w20.c));
        }
        return;
    }

    public final void c(String p4, boolean p5)
    {
        s12.w("AI suggest error insufficient=", " reason=", p4, "CallAssistSession", p5);
        if (p5 == null) {
            kotlinx.coroutines.flow.MutableStateFlow v4_1 = v20.c;
            if (kotlin.jvm.internal.Intrinsics.areEqual(((x20) v4_1.getValue()).a, this.a)) {
                x20 v3_3 = new x20;
                v3_3(w20.a, 3);
                v4_1.setValue(v3_3);
            }
            return;
        } else {
            v20.b();
            return;
        }
    }
}
