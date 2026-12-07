package com.yunke.helper.stellar;
public final class StellarViewModel extends androidx.lifecycle.ViewModel {
    public static final int f = 8;
    private final kotlinx.coroutines.flow.StateFlow a;
    private final kotlinx.coroutines.flow.MutableStateFlow b;
    private final kotlinx.coroutines.flow.MutableStateFlow c;
    private final kotlinx.coroutines.flow.MutableStateFlow d;
    private final kotlinx.coroutines.flow.MutableStateFlow e;

    static StellarViewModel()
    {
        return;
    }

    public StellarViewModel()
    {
        this.a = com.yunke.helper.stellar.StellarManager.a.f();
        this.b = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow("ls -la /sdcard");
        this.c = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow("");
        this.d = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.e = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(0);
        return;
    }

    public final void a()
    {
        this.e.setValue(0);
        return;
    }

    public final void b()
    {
        this.n("settings put global cached_apps_freezer disabled", "关闭freezer");
        return;
    }

    public final void c()
    {
        this.n("settings put global cached_apps_freezer enabled", "开启freezer");
        return;
    }

    public final void d(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlinx.coroutines.flow.MutableStateFlow v8_7 = kotlin.text.StringsKt.trim(((String) this.b.getValue())).toString();
        if (v8_7.length() != 0) {
            if ((this.a.getValue() instanceof com.yunke.helper.stellar.StellarState$Connected)) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.stellar.StellarViewModel$a(this, v8_7, 0), 3, 0);
                return;
            } else {
                this.e.setValue("Stellar 服务未就绪");
                return;
            }
        } else {
            this.e.setValue("请输入命令");
            return;
        }
    }

    public final kotlinx.coroutines.flow.MutableStateFlow e()
    {
        return this.b;
    }

    public final kotlinx.coroutines.flow.MutableStateFlow f()
    {
        return this.d;
    }

    public final kotlinx.coroutines.flow.MutableStateFlow g()
    {
        return this.c;
    }

    public final kotlinx.coroutines.flow.StateFlow h()
    {
        return this.a;
    }

    public final kotlinx.coroutines.flow.MutableStateFlow i()
    {
        return this.e;
    }

    public final void j(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        if (!com.yunke.helper.stellar.StellarManager.a.h(p2)) {
            this.e.setValue("未安装 Stellar 管理器");
        }
        return;
    }

    public final void k()
    {
        this.n("settings get global cached_apps_freezer", "查询freezer");
        return;
    }

    public final void l(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        com.yunke.helper.stellar.StellarManager.a.b(p2);
        return;
    }

    public final void m(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        String v0_2 = com.yunke.helper.stellar.StellarManager.a;
        if (!v0_2.k()) {
            com.yunke.helper.stellar.StellarManager.j(v0_2, 0, 1, 0);
            return;
        } else {
            v0_2.h(p4);
            this.e.setValue("请在管理器中手动授权后返回");
            return;
        }
    }

    public final void n(String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "cmd");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "label");
        if ((this.a.getValue() instanceof com.yunke.helper.stellar.StellarState$Connected)) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.helper.stellar.StellarViewModel$b(this, p8, p7, 0), 3, 0);
            return;
        } else {
            this.e.setValue("Stellar 服务未就绪");
            return;
        }
    }
}
