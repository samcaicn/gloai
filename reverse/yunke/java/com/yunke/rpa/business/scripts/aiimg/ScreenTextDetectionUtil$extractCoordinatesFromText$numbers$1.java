package com.yunke.rpa.business.scripts.aiimg;
final class ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1 INSTANCE;

    static ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1()
    {
        com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1.INSTANCE = new com.yunke.rpa.business.scripts.aiimg.ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1();
        return;
    }

    public ScreenTextDetectionUtil$extractCoordinatesFromText$numbers$1()
    {
        super(1);
        return;
    }

    public final Float invoke(kotlin.text.j p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return Float.valueOf(Float.parseFloat(p1.getValue()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.text.j) p1));
    }
}
