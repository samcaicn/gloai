package com.lynx.tasm.behavior.shadow.text;

import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.DecimalFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RawTextShadowNode extends ShadowNode {
    private String a = null;
    private boolean b = false;

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public boolean b() {
        return true;
    }

    /* renamed from: com.lynx.tasm.behavior.shadow.text.RawTextShadowNode$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.Int.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ReadableType.Long.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ReadableType.Number.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ReadableType.Boolean.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ReadableType.Null.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @LynxProp(name = FirstChargeCheck.FirstChargeCheckExtra.RichTextModel.TEXT_MODEL)
    public void setText(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        switch (AnonymousClass1.a[aVar2.getType().ordinal()]) {
            case 1:
                this.a = aVar2.f();
                break;
            case 2:
            case 3:
                this.a = String.valueOf(aVar2.d());
                break;
            case 4:
                this.a = b(aVar2.c());
                break;
            case 5:
                this.a = String.valueOf(aVar2.b());
                break;
            case 6:
                this.a = null;
                break;
        }
        g();
    }

    @LynxProp(name = "pseudo")
    public void setPsuedo(boolean z) {
        this.b = z;
    }

    public static String a(double d) {
        return new DecimalFormat("###################.###########").format(d);
    }

    public static String b(double d) {
        if (d < 9.223372036854776E18d && d > -9.223372036854776E18d) {
            long floor = (long) Math.floor(d);
            if (d == floor) {
                return String.valueOf(floor);
            }
        }
        return a(d);
    }

    public String a() {
        return this.a;
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public String toString() {
        return m() + " [text: " + this.a + "]";
    }

    public boolean c() {
        return this.b;
    }
}
