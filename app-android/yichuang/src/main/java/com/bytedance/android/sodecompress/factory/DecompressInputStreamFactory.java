package com.bytedance.android.sodecompress.factory;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.android.sodecompress.log.Log;
import com.bytedance.android.sodecompress.model.Pair;
import com.bytedance.android.sodecompress.utils.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DecompressInputStreamFactory {
    private static final String CLASS_NAME_FOR_XZ = "com.bytedance.android.sodecompress.xz.SsXzInputStream";
    private static final String CLASS_NAME_FOR_ZSTD = "com.github.luben.zstd.ZstdInputStream";
    private static final String TAG = "DecompressInputStreamFactory";
    private static Map<String, Pair<Class<? extends InputStream>, List<Class<?>>>> registerStream = new HashMap();

    static {
        try {
            register(MagicNumber.XZ, ZeusTransformUtils.forName(CLASS_NAME_FOR_XZ, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), InputStream.class);
        } catch (ClassNotFoundException unused) {
        }
        try {
            register(MagicNumber.ZSTD, ZeusTransformUtils.forName(CLASS_NAME_FOR_ZSTD, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), InputStream.class);
        } catch (ClassNotFoundException unused2) {
        }
    }

    public static void register(String str, Class<? extends InputStream> cls) {
        registerStream.put(str, new Pair<>(cls, null));
    }

    public static void register(String str, Class<? extends InputStream> cls, Class<?>... clsArr) {
        registerStream.put(str, new Pair<>(cls, Arrays.asList(clsArr)));
    }

    public static void register(Class<? extends InputStream> cls, Class<?>... clsArr) {
        register(cls.getSimpleName(), cls, clsArr);
    }

    public static void register(Class<? extends InputStream> cls) {
        register(cls.getSimpleName(), cls);
    }

    public static boolean isRegistered(String str) {
        return registerStream.keySet().contains(str);
    }

    public static InputStream getStream(String str, Object... objArr) {
        Class cls;
        Constructor constructor;
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(registerStream.get(str), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (pair == null || (cls = (Class) ZeusTransformUtils.preCheckCast(pair.getFirst(), Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        Class<?>[] clsArr = (Class[]) ((List) ZeusTransformUtils.preCheckCast(pair.getSecond(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toArray();
        try {
            if (clsArr == null) {
                constructor = cls.getConstructor(new Class[0]);
            } else {
                constructor = cls.getConstructor(clsArr);
            }
        } catch (NoSuchMethodException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can not find match constructor for ");
            sb.append(cls.getName());
            sb.append(" with params ");
            sb.append(clsArr == null ? "" : StringUtils.convertToString(clsArr));
            Log.e(TAG, sb.toString());
            constructor = null;
        }
        if (constructor == null) {
            return null;
        }
        try {
            return (InputStream) ZeusTransformUtils.preCheckCast(constructor.newInstance(objArr), InputStream.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can not new an instance for ");
            sb2.append(cls.getName());
            sb2.append(" with params ");
            sb2.append(clsArr != null ? StringUtils.convertToString(clsArr) : "");
            Log.e(TAG, sb2.toString());
            return null;
        }
    }
}
