package com.lynx.tasm.b_;

import android.graphics.Rect;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;

/* compiled from: LynxTouchEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends d {
    private a a;
    private a b;
    private a c;

    /* compiled from: LynxTouchEvent.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        float a;
        float b;

        public a() {
            this.a = 0.0f;
            this.b = 0.0f;
        }

        public a(float f, float f2) {
            this.a = f;
            this.b = f2;
        }

        public float a() {
            return this.a;
        }

        public float b() {
            return this.b;
        }

        public a a(Rect rect, Rect rect2) {
            return new a((rect.left - rect2.left) + this.a, (rect.top - rect2.top) + this.b);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !ZeusTransformUtils.instanceOf(obj, a.class)) {
                return false;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return Float.compare(aVar.a, this.a) == 0 && Float.compare(aVar.b, this.b) == 0;
        }

        public int hashCode() {
            return Arrays.hashCode(new float[]{this.a, this.b});
        }

        public String toString() {
            return "Point{x=" + this.a + ", y=" + this.b + '}';
        }
    }

    public i(int i, String str, a aVar, a aVar2, a aVar3) {
        super(i, str);
        this.a = aVar;
        this.b = aVar2;
        this.c = aVar3;
    }

    public a a() {
        return this.a;
    }

    public a b() {
        return this.b;
    }

    public a e() {
        return this.c;
    }
}
