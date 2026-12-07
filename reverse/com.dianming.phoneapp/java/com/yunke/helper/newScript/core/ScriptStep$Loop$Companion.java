package com.yunke.helper.newScript.core;
public final class ScriptStep$Loop$Companion {

    private ScriptStep$Loop$Companion()
    {
        return;
    }

    public synthetic ScriptStep$Loop$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic com.yunke.helper.newScript.core.ScriptStep$Loop b(com.yunke.helper.newScript.core.ScriptStep$Loop$Companion p9, String p10, java.util.List p11, kotlin.jvm.functions.Function3 p12, kotlin.jvm.functions.Function4 p13, com.yunke.helper.newScript.core.LoopErrorStrategy p14, kotlin.jvm.functions.Function2 p15, boolean p16, int p17, int p18, Object p19)
    {
        if ((p18 & 4) != 0) {
            p12 = new com.yunke.helper.newScript.core.ScriptStep$Loop$Companion$a(p11);
        }
        com.yunke.helper.newScript.core.LoopErrorStrategy v5;
        if ((p18 & 16) == 0) {
            v5 = p14;
        } else {
            v5 = com.yunke.helper.newScript.core.LoopErrorStrategy.a;
        }
        kotlin.jvm.functions.Function2 v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = 0;
        }
        boolean v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        int v8;
        if ((p18 & 128) == 0) {
            v8 = p17;
        } else {
            v8 = 1;
        }
        return p9.a(p10, p11, p12, p13, v5, v6, v7, v8);
    }

    public final com.yunke.helper.newScript.core.ScriptStep$Loop a(String p13, java.util.List p14, kotlin.jvm.functions.Function3 p15, kotlin.jvm.functions.Function4 p16, com.yunke.helper.newScript.core.LoopErrorStrategy p17, kotlin.jvm.functions.Function2 p18, boolean p19, int p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "items");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "itemName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "itemSteps");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onItemError");
        return new com.yunke.helper.newScript.core.ScriptStep$Loop(p13, new com.yunke.helper.newScript.core.ScriptStep$Loop$Companion$b(new kotlin.jvm.internal.Ref$BooleanRef(), p14, 0), p15, p16, p17, p18, p19, p20, 0, p13);
    }
}
