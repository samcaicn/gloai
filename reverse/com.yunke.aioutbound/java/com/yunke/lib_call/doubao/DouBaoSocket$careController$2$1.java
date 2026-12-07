package com.yunke.lib_call.doubao;
public final class DouBaoSocket$careController$2$1 implements wi0 {

    public DouBaoSocket$careController$2$1()
    {
        return;
    }

    public final void a(String p2)
    {
        p2.getClass();
        String v1_0 = new StringBuilder;
        v1_0("[关怀模式] 软豁免：\'");
        v1_0.append(p2);
        v1_0.append("\'，AI 继续说，不打断");
        com.yunke.lib_common.util.LogUtil.w("DoubaoSocket", v1_0.toString());
        l71.A = "";
        zz4.i("[关怀模式] SOFT_KEEP");
        return;
    }

    public final void b(String p3)
    {
        ec4.o("[关怀模式] 升级硬打断 reason=", p3, "，执行原 450 流程", "DoubaoSocket");
        l71.q(1);
        return;
    }

    public final String c()
    {
        return l71.z;
    }

    public final void d(long p2, yi0 p4)
    {
        p4.getClass();
        l71.A = "";
        ec4.t(ec4.g(p2, "[关怀模式] OBSERVING 启动，kind=", p4.name(), "，TTS 剩余="), "ms", "DoubaoSocket");
        return;
    }

    public final String e()
    {
        return l71.A;
    }
}
