package com.yunke.tingwuasr;
public final class TingwuAsrManager$TingwuAsrListener$DefaultImpls {

    public static synthetic void onAsrResult$default(com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener p10, String p11, String p12, long p13, long p15, boolean p17, String p18, int p19, Object p20)
    {
        if (p20 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAsrResult");
        } else {
            String v9;
            if ((p19 & 32) == 0) {
                v9 = p18;
            } else {
                v9 = "";
            }
            p10.onAsrResult(p11, p12, p13, p15, p17, v9);
            return;
        }
    }
}
