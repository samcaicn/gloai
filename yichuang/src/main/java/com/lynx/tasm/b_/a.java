package com.lynx.tasm.b_;

import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: EventsListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    public a(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public static Map<String, a> a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null) {
            return null;
        }
        ArrayMap arrayMap = new ArrayMap();
        for (int i = 0; i < readableArray2.size(); i++) {
            ReadableMap map = readableArray2.getMap(i);
            String string = map.getString("name");
            a aVar = (a) ZeusTransformUtils.preCheckCast(arrayMap.get(string), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null) {
                aVar = new a(string, map.getString("type"), map.getString("function"), map.getString("lepusType"), map.getString("lepusFunction"));
            } else {
                if (aVar.b == null && aVar.c == null) {
                    aVar.b = map.getString("type");
                    aVar.b = map.getString("function");
                }
                if (aVar.d == null && aVar.e == null) {
                    aVar.d = map.getString("lepusType");
                    aVar.e = map.getString("lepusFunction");
                }
            }
            arrayMap.put(aVar.a, aVar);
        }
        return arrayMap;
    }
}
