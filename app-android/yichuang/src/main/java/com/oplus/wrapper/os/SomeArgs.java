package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SomeArgs {
    private final com.android.internal.os.SomeArgs mSomeArgs;

    private SomeArgs(com.android.internal.os.SomeArgs someArgs) {
        this.mSomeArgs = someArgs;
    }

    public static SomeArgs obtain() {
        return new SomeArgs(com.android.internal.os.SomeArgs.obtain());
    }

    public Object getArg1() {
        return this.mSomeArgs.arg1;
    }

    public void setArg1(Object arg1) {
        this.mSomeArgs.arg1 = arg1;
    }

    public int getArgi1() {
        return this.mSomeArgs.argi1;
    }

    public void setArgi1(int argi1) {
        this.mSomeArgs.argi1 = argi1;
    }

    public int getArgi2() {
        return this.mSomeArgs.argi2;
    }

    public void setArgi2(int arg1) {
        this.mSomeArgs.argi2 = arg1;
    }

    public int getArgi3() {
        return this.mSomeArgs.argi3;
    }

    public void setArgi3(int arg1) {
        this.mSomeArgs.argi3 = arg1;
    }

    public void recycle() {
        this.mSomeArgs.recycle();
    }
}
