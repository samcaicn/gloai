package com.yunke.module_api.bean;
public abstract class KhbResult {
    public static final com.yunke.module_api.bean.KhbResult$Companion Companion = None;
    private static final java.util.Set GONE_CODES = None;
    public static final int NO_NETWORK = 255;

    static KhbResult()
    {
        com.yunke.module_api.bean.KhbResult.Companion = new com.yunke.module_api.bean.KhbResult$Companion(0);
        com.yunke.module_api.bean.KhbResult.GONE_CODES = kotlin.collections.SetsKt.setOf(new String[] {"binding_gone", "unknown binding"}));
        return;
    }

    private KhbResult()
    {
        return;
    }

    public synthetic KhbResult(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic java.util.Set access$getGONE_CODES$cp()
    {
        return com.yunke.module_api.bean.KhbResult.GONE_CODES;
    }

    public final com.yunke.module_api.bean.KhbResult$Failure failureOrNull()
    {
        if (!(this instanceof com.yunke.module_api.bean.KhbResult$Failure)) {
            return 0;
        } else {
            return ((com.yunke.module_api.bean.KhbResult$Failure) this);
        }
    }

    public final Object successOrNull()
    {
        Object v2_1;
        if (!(this instanceof com.yunke.module_api.bean.KhbResult$Success)) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.module_api.bean.KhbResult$Success) this);
        }
        if (v2_1 == null) {
            return 0;
        } else {
            return v2_1.getData();
        }
    }
}
