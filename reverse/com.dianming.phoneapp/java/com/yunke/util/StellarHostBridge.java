package com.yunke.util;
public interface StellarHostBridge {

    public abstract boolean a();

    public abstract boolean clearAndInputText(String p0, String p1, kotlin.jvm.functions.Function2 p2);

    public abstract boolean click(String p0, int p1, int p2, kotlin.jvm.functions.Function2 p3);

    public abstract boolean doubleClick(String p0, int p1, int p2, kotlin.jvm.functions.Function2 p3);

    public abstract int getScreenHeight();

    public abstract int getScreenWidth();

    public abstract void init(android.content.Context p0);

    public abstract boolean inputText(String p0, String p1, kotlin.jvm.functions.Function2 p2);

    public abstract boolean inputTextAt(String p0, int p1, int p2, String p3, kotlin.jvm.functions.Function2 p4);

    public abstract boolean longClick(String p0, int p1, int p2, long p3, kotlin.jvm.functions.Function2 p4);

    public abstract boolean longClick(String p0, int p1, int p2, kotlin.jvm.functions.Function2 p3);

    public abstract boolean pressKey(String p0, int p1, kotlin.jvm.functions.Function2 p2);

    public abstract boolean pressKeyCombo(String p0, int[] p1, kotlin.jvm.functions.Function2 p2);

    public abstract void registerObserver();

    public abstract boolean swipe(String p0, int p1, int p2, int p3, int p4, long p5, kotlin.jvm.functions.Function2 p6);

    public abstract boolean swipe(String p0, int p1, int p2, int p3, int p4, kotlin.jvm.functions.Function2 p5);

    public abstract boolean swipePath(String p0, int[] p1, int[] p2, long p3, kotlin.jvm.functions.Function2 p4);

    public abstract void unregisterObserver();
}
