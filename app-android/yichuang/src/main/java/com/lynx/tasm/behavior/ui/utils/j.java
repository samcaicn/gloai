package com.lynx.tasm.behavior.ui.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TransformRaw.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private final int a;
    private final float b;
    private final int c;
    private final float d;
    private final int e;
    private final float f;
    private final int g;

    private j(int i, float f, int i2, float f2, int i3, float f3, int i4) {
        this.a = i;
        this.b = f;
        this.c = i2;
        this.d = f2;
        this.e = i3;
        this.f = f3;
        this.g = i4;
    }

    public int a() {
        return this.a;
    }

    public float b() {
        return this.b;
    }

    public boolean c() {
        return this.c == 1;
    }

    public float d() {
        return this.d;
    }

    public boolean e() {
        return this.e == 1;
    }

    public float f() {
        return this.f;
    }

    public boolean g() {
        return this.g == 1;
    }

    public boolean h() {
        return c() || e() || g();
    }

    public static List<j> a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null || readableArray2.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readableArray2.size(); i++) {
            ReadableArray array = readableArray2.getArray(i);
            if (array.size() < 7) {
                LLog.a(new IllegalArgumentException("transform params is error."));
            } else {
                arrayList.add(new j(array.getInt(0), (float) array.getDouble(1), array.getInt(2), (float) array.getDouble(3), array.getInt(4), (float) array.getDouble(5), array.getInt(6)));
            }
        }
        return arrayList;
    }

    public static List<j> a(int[] iArr, float[] fArr) {
        ArrayList arrayList = null;
        if (iArr != null && iArr.length != 0) {
            if (iArr.length * 3 != fArr.length) {
                return null;
            }
            arrayList = new ArrayList();
            int i = 0;
            int i2 = 0;
            while (i < iArr.length) {
                arrayList.add(new j(iArr[i], fArr[i2], 0, fArr[i2 + 1], 0, fArr[i2 + 2], 0));
                i++;
                i2 += 3;
            }
        }
        return arrayList;
    }

    public static boolean a(List<j> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null && !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((j) ZeusTransformUtils.preCheckCast(it.next(), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h()) {
                    return true;
                }
            }
        }
        return false;
    }
}
