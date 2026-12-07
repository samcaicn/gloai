package com.yunke.helper.floating;
public final class PanelDescriptor {
    public static final int f = 8;
    private final String a;
    private final com.yunke.helper.floating.PanelConfig b;
    private final kotlin.reflect.KClass c;
    private final kotlin.jvm.functions.Function1 d;
    private final kotlin.jvm.functions.Function3 e;

    static PanelDescriptor()
    {
        return;
    }

    public PanelDescriptor(String p2, com.yunke.helper.floating.PanelConfig p3, kotlin.reflect.KClass p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function3 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "contentFactory");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        return;
    }

    public synthetic PanelDescriptor(String p17, com.yunke.helper.floating.PanelConfig p18, kotlin.reflect.KClass p19, kotlin.jvm.functions.Function1 p20, kotlin.jvm.functions.Function3 p21, int p22, kotlin.jvm.internal.DefaultConstructorMarker p23)
    {
        com.yunke.helper.floating.PanelConfig v4_0;
        if ((p22 & 2) == 0) {
            v4_0 = p18;
        } else {
            v4_0 = new com.yunke.helper.floating.PanelConfig(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        }
        this(p17, v4_0, p19, p20, p21);
        return;
    }

    public static final synthetic kotlin.jvm.functions.Function3 b(com.yunke.helper.floating.PanelDescriptor p0)
    {
        return p0.e;
    }

    public final kotlin.jvm.functions.Function2 a(androidx.lifecycle.ViewModel p3)
    {
        return androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1149923211, 1, new com.yunke.helper.floating.PanelDescriptor$a(this, p3));
    }

    public final androidx.lifecycle.ViewModel c(androidx.lifecycle.ViewModelStoreOwner p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "owner");
        kotlin.reflect.KClass v0_1 = this.c;
        if (v0_1 != null) {
            kotlin.jvm.functions.Function1 v2 = this.d;
            if (v2 != null) {
                return new androidx.lifecycle.ViewModelProvider(p5, new com.yunke.helper.floating.PanelDescriptor$createViewModel$1(v2, p5)).get(kotlin.jvm.JvmClassMappingKt.getJavaClass(v0_1));
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.helper.floating.PanelConfig d()
    {
        return this.b;
    }

    public final String e()
    {
        return this.a;
    }
}
