package com.yunke.live.business.probe;
final class LiveProbeController$fingerprint$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.business.probe.LiveProbeController$fingerprint$3 INSTANCE;

    static LiveProbeController$fingerprint$3()
    {
        com.yunke.live.business.probe.LiveProbeController$fingerprint$3.INSTANCE = new com.yunke.live.business.probe.LiveProbeController$fingerprint$3();
        return;
    }

    public LiveProbeController$fingerprint$3()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(byte p2)
    {
        String v1_1 = String.format(java.util.Locale.US, "%02x", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(p2)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "format(...)");
        return v1_1;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Number) p1).byteValue());
    }
}
