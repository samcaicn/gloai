package com.bytedance.sdk.bridge;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: BridgeIndexManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static final List<String> a = new CopyOnWriteArrayList();
    private static final List<k> b = new CopyOnWriteArrayList();

    static void b() {
    }

    public static List<k> a() {
        List<k> list = b;
        list.clear();
        b();
        return list;
    }
}
