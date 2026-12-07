package com.yunke.api.live;
final class UplinkSpeedProber$probeAsync$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $url;

    public UplinkSpeedProber$probeAsync$1(String p1)
    {
        this.$url = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        try {
            String v2_3 = kotlin.Result.constructor-impl(com.yunke.api.live.UplinkSpeedProber.a.a(this.$url));
        } catch (String v2_8) {
            v2_3 = kotlin.Result.constructor-impl(kotlin.e.a(v2_8));
        }
        String v2_4 = kotlin.Result.exceptionOrNull-impl(v2_3);
        if (v2_4 != null) {
            String v2_5 = v2_4.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("probe failed: ");
            v0_2.append(v2_5);
            android.util.Log.w("UplinkSpeedProber", v0_2.toString());
        }
        return;
    }
}
