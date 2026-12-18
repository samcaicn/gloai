package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Typeface;
import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: TypefaceCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class z {
    private static final ArrayMap<String, Typeface[]> a = new ArrayMap<>();
    private static final ArrayMap<Typeface, Typeface[]> b = new ArrayMap<>();
    private static final String[] c = {"", "_bold", "_italic", "_bold_italic"};
    private static final String[] d = {".ttf", ".otf"};
    private static final List<a> e = new ArrayList();

    /* compiled from: TypefaceCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        Typeface a(String str, int i);
    }

    /* compiled from: TypefaceCache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(Typeface typeface, int i);
    }

    public static synchronized void a(String str, int i, Typeface typeface) {
        synchronized (z.class) {
            ArrayMap<String, Typeface[]> arrayMap = a;
            Typeface[] typefaceArr = (Typeface[]) arrayMap.get(str);
            if (typefaceArr == null) {
                typefaceArr = new Typeface[4];
                arrayMap.put(str, typefaceArr);
            }
            typefaceArr[i] = typeface;
            b.put(typeface, typefaceArr);
        }
    }

    public static synchronized Typeface a(com.lynx.tasm.behavior.j jVar, String str, int i) {
        synchronized (z.class) {
            com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Typeface[] typefaceArr = (Typeface[]) a.get(str);
            if (typefaceArr != null && typefaceArr[i] != null) {
                return typefaceArr[i];
            }
            Iterator<a> it = e.iterator();
            while (it.hasNext()) {
                Typeface a2 = ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, i);
                if (a2 != null) {
                    a(str, i, a2);
                    return a2;
                }
            }
            Typeface a3 = com.lynx.tasm.c_.c.a().a(jVar2, str, i, (b) null);
            if (a3 != null) {
                return a3;
            }
            LLog.a("TypefaceCache", "Can't not find typeface for fontFamily: " + str + " in lynx.");
            return null;
        }
    }
}
