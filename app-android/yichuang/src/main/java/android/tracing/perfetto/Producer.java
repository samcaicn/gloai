package android.tracing.perfetto;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class Producer {
    private static native void nativePerfettoProducerInit(int i, int i2);

    public static void init(InitArguments args) {
        nativePerfettoProducerInit(args.backends, args.shmemSizeHintKb);
    }
}
