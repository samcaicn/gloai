package com.bytedance.android.livesdkapi.depend.prefs;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.m.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PropertyCache {
    private static Map<String, Map<String, Object>> cachePropertyMaps = new HashMap();
    private static Gson gson = GsonHelper.get();

    public static <T> T getValue(Property<T> property) {
        if (property == null) {
            return null;
        }
        if (property.getType() == Boolean.class) {
            return (T) Boolean.valueOf(getBoolean(property.getSpName(), property.getName(), ((Boolean) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()));
        }
        if (property.getType() == Integer.class || property.getType() == Short.class) {
            return (T) Integer.valueOf(getInteger(property.getSpName(), property.getName(), ((Integer) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
        }
        if (property.getType() == Float.class) {
            return (T) Float.valueOf(getFloat(property.getSpName(), property.getName(), ((Float) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue()));
        }
        if (property.getType() == Long.class) {
            return (T) Long.valueOf(getLong(property.getSpName(), property.getName(), ((Long) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue()));
        }
        if (property.getType() == Double.class) {
            return (T) Double.valueOf(getDouble(property.getSpName(), property.getName(), ((Double) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), Double.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue()));
        }
        if (property.getType() == String.class) {
            return (T) getString(property.getSpName(), property.getName(), (String) ZeusTransformUtils.preCheckCast(property.getDefaultValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return (T) getObject(property.getSpName(), property.getName(), property.getType(), property.getDefaultValue());
    }

    public static <T> T getObject(String str, String str2, Class<T> cls, T t) {
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(cachePropertyMaps.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map == null) {
            map = new HashMap<>();
            cachePropertyMaps.put(str, map);
        }
        try {
            if (map.containsKey(str2)) {
                return (T) map.get(str2);
            }
            T t2 = (T) gson.fromJson(getSharedPreferences(str).getString(str2, ""), (Class) cls);
            if (t2 == null) {
                map.remove(str2);
                return t;
            }
            map.put(str2, t2);
            return t2;
        } catch (Exception e) {
            e.printStackTrace();
            map.remove(str2);
            return t;
        }
    }

    public static boolean getBoolean(String str, boolean z) {
        return getBoolean("tt_live_sdk", str, z);
    }

    public static int getInteger(String str, int i) {
        return getInteger("tt_live_sdk", str, i);
    }

    public static long getLong(String str, long j) {
        return getLong("tt_live_sdk", str, j);
    }

    public static String getString(String str, String str2) {
        return getString("tt_live_sdk", str, str2);
    }

    public static float getFloat(String str, float f) {
        return getFloat("tt_live_sdk", str, f);
    }

    public static double getDouble(String str, double d) {
        return getDouble("tt_live_sdk", str, d);
    }

    public static boolean getBoolean(String str, String str2, boolean z) {
        return getSharedPreferences(str).getBoolean(str2, z);
    }

    public static int getInteger(String str, String str2, int i) {
        return getSharedPreferences(str).getInt(str2, i);
    }

    public static long getLong(String str, String str2, long j) {
        return getSharedPreferences(str).getLong(str2, j);
    }

    public static String getString(String str, String str2, String str3) {
        return getSharedPreferences(str).getString(str2, str3);
    }

    public static float getFloat(String str, String str2, float f) {
        return getSharedPreferences(str).getFloat(str2, f);
    }

    public static double getDouble(String str, String str2, double d) {
        try {
            return Double.parseDouble(getSharedPreferences(str).getString(str2, String.valueOf(d)));
        } catch (Exception e) {
            e.printStackTrace();
            return d;
        }
    }

    public static void setBoolean(String str, boolean z) {
        setBoolean("tt_live_sdk", str, z);
    }

    public static void setInteger(String str, int i) {
        setInteger("tt_live_sdk", str, i);
    }

    public static void setLong(String str, long j) {
        setLong("tt_live_sdk", str, j);
    }

    public static void setString(String str, String str2) {
        setString("tt_live_sdk", str, str2);
    }

    public static void setFloat(String str, float f) {
        setFloat("tt_live_sdk", str, f);
    }

    public static void setDouble(String str, double d) {
        setDouble("tt_live_sdk", str, d);
    }

    public static void setBoolean(String str, String str2, boolean z) {
        getSharedPreferences(str).edit().putBoolean(str2, z).apply();
    }

    public static void setInteger(String str, String str2, int i) {
        getSharedPreferences(str).edit().putInt(str2, i).apply();
    }

    public static void setLong(String str, String str2, long j) {
        getSharedPreferences(str).edit().putLong(str2, j).apply();
    }

    public static void setString(String str, String str2, String str3) {
        getSharedPreferences(str).edit().putString(str2, str3).apply();
    }

    public static void setFloat(String str, String str2, float f) {
        getSharedPreferences(str).edit().putFloat(str2, f).apply();
    }

    public static void setDouble(String str, String str2, double d) {
        getSharedPreferences(str).edit().putString(str2, String.valueOf(d)).apply();
    }

    public static <T> void setValue(Property<T> property, T t) {
        if (property == null) {
            return;
        }
        String spName = property.getSpName();
        if (t == null) {
            getSharedPreferences(spName).edit().remove(property.getName()).apply();
            return;
        }
        if (property.getType() == Boolean.class) {
            setBoolean(spName, property.getName(), ((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
            return;
        }
        if (property.getType() == Integer.class) {
            setInteger(spName, property.getName(), ((Integer) ZeusTransformUtils.preCheckCast(t, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
            return;
        }
        if (property.getType() == Float.class) {
            setFloat(spName, property.getName(), ((Float) ZeusTransformUtils.preCheckCast(t, Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue());
            return;
        }
        if (property.getType() == Long.class) {
            setLong(spName, property.getName(), ((Long) ZeusTransformUtils.preCheckCast(t, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
            return;
        }
        if (property.getType() == Double.class) {
            setDouble(spName, property.getName(), ((Double) ZeusTransformUtils.preCheckCast(t, Double.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue());
            return;
        }
        if (property.getType() == String.class) {
            setString(spName, property.getName(), (String) ZeusTransformUtils.preCheckCast(t, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(cachePropertyMaps.get(spName), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map != null) {
            map.put(property.getName(), t);
        }
        getSharedPreferences(spName).edit().putString(property.getName(), gson.toJson(t)).apply();
    }

    private static SharedPreferences getSharedPreferences(String str) {
        return ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences(str, 0);
    }
}
