package android.filterfw.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class Program {
    public abstract Object getHostValue(String str);

    public abstract void process(Frame[] frameArr, Frame frame);

    public abstract void setHostValue(String str, Object obj);

    public void process(Frame input, Frame output) {
        Frame[] inputs = {input};
        process(inputs, output);
    }

    public void reset() {
    }
}
