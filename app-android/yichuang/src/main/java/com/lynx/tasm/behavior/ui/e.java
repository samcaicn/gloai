package com.lynx.tasm.behavior.ui;

import android.graphics.Color;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShadowData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e {
    public int a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g = 0;

    public String toString() {
        return "ShadowData: Color: red " + Color.red(this.a) + " green: " + Color.green(this.a) + " blue: " + Color.blue(Color.blue(this.a)) + " OffsetX: " + this.b + " offsetY: " + this.c + " blurRadius: " + this.d + " spreadRadius: " + this.e + "option: " + this.g;
    }

    public boolean a() {
        return this.g == 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) ZeusTransformUtils.preCheckCast(obj, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this.a == eVar.a && Float.compare(eVar.b, this.b) == 0 && Float.compare(eVar.c, this.c) == 0 && Float.compare(eVar.d, this.d) == 0 && Float.compare(eVar.e, this.e) == 0 && Float.compare(eVar.f, this.f) == 0 && this.g == eVar.g;
    }

    public int hashCode() {
        int i = ((this.g * 31) + this.a) * 31;
        float f = this.b;
        int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.c;
        int floatToIntBits2 = (floatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
        float f3 = this.d;
        int floatToIntBits3 = (floatToIntBits2 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0)) * 31;
        float f4 = this.e;
        int floatToIntBits4 = (floatToIntBits3 + (f4 != 0.0f ? Float.floatToIntBits(f4) : 0)) * 31;
        float f5 = this.f;
        return floatToIntBits4 + (f5 != 0.0f ? Float.floatToIntBits(f5) : 0);
    }

    public static List<e> a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null || readableArray2.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readableArray2.size(); i++) {
            ReadableArray array = readableArray2.getArray(i);
            e eVar = new e();
            eVar.b = (float) array.getDouble(0);
            eVar.c = (float) array.getDouble(1);
            float f = (float) array.getDouble(2);
            eVar.d = f;
            eVar.f = f * 1.25f;
            eVar.e = (float) array.getDouble(3);
            eVar.g = (int) array.getDouble(4);
            eVar.a = (int) array.getLong(5);
            if (a(eVar)) {
                arrayList.add(eVar);
            }
        }
        return arrayList;
    }

    private static boolean a(e eVar) {
        return ((eVar.b == 0.0f && eVar.c == 0.0f && eVar.d == 0.0f && eVar.e == 0.0f) || Color.alpha(eVar.a) == 0 || eVar.d < 0.0f) ? false : true;
    }
}
