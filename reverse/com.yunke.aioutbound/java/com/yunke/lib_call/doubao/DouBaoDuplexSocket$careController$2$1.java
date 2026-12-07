package com.yunke.lib_call.doubao;
public final class DouBaoDuplexSocket$careController$2$1 implements wi0 {

    public DouBaoDuplexSocket$careController$2$1()
    {
        return;
    }

    public final void a(String p2)
    {
        p2.getClass();
        String v1_0 = new StringBuilder;
        v1_0("[关怀模式] 软豁免: \'");
        v1_0.append(p2);
        v1_0.append("\'");
        com.yunke.lib_common.util.LogUtil.w("DouBaoDuplexSocket", v1_0.toString());
        q61.L = "";
        zz4.i("[关怀模式] SOFT_KEEP");
        return;
    }

    public final void b(String p2)
    {
        com.yunke.lib_common.util.LogUtil.w("DouBaoDuplexSocket", "[关怀模式] duplex 升级打断 reason=".concat(p2));
        q61.q("care-upgrade:".concat(p2));
        return;
    }

    public final String c()
    {
        return q61.K;
    }

    public final void d(long p2, yi0 p4)
    {
        p4.getClass();
        q61.L = "";
        ec4.t(ec4.g(p2, "[关怀模式] OBSERVING kind=", p4.name(), " pending="), "ms", "DouBaoDuplexSocket");
        return;
    }

    public final String e()
    {
        return q61.L;
    }
}
