package com.lynx.react.bridge;

import androidx.collection.ArrayMap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JavaOnlyMap extends HashMap<String, Object> implements ReadableMap, WritableMap {
    public static JavaOnlyMap a(Map map) {
        return new JavaOnlyMap((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private JavaOnlyMap(Map map) {
        super((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public JavaOnlyMap() {
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean hasKey(String str) {
        return containsKey(str);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean isNull(String str) {
        return get(str) == null;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean getBoolean(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return ((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equalsIgnoreCase("true") || ((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equalsIgnoreCase("yes");
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != 0;
        }
        if (obj == null) {
            throw new NullPointerException("key: " + str);
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to java.lang.Boolean, key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public double getDouble(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1.0d : 0.0d;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Double.parseDouble((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("String cannot be cast to double, key: " + str + ", value: " + obj);
            }
        }
        if (obj == null) {
            throw new NullPointerException("key: " + str);
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to java.lang.Number, key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public long getLong(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1L : 0L;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Long.parseLong((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("String cannot be cast to long int, key: " + str + ", value: " + obj);
            }
        }
        if (obj == null) {
            throw new NullPointerException("key: " + str);
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to java.lang.Long, key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public int getInt(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1 : 0;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Integer.parseInt((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (NumberFormatException unused) {
                throw new IllegalArgumentException("String cannot be cast to int, key: " + str + ", value: " + obj);
            }
        }
        if (obj == null) {
            throw new NullPointerException("key: " + str);
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to java.lang.Number, key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public String getString(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? "true" : "false";
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString();
        }
        if (obj == null) {
            return null;
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to java.lang.String, key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableMap getMap(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, ReadableMap.class)) {
            return (ReadableMap) ZeusTransformUtils.preCheckCast(obj, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (obj == null) {
            return null;
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to " + ReadableMap.class.getName() + ", key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public boolean getBoolean(String str, boolean z) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != 0;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            if (((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equalsIgnoreCase("true") || ((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equalsIgnoreCase("yes")) {
                return true;
            }
            if (((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equalsIgnoreCase("false") || ((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equalsIgnoreCase("no")) {
                return false;
            }
        }
        return z;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public double getDouble(String str, double d) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1.0d : 0.0d;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Double.parseDouble((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return d;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public int getInt(String str, int i) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1 : 0;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Integer.parseInt((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return i;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public long getLong(String str, long j) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, Number.class)) {
            return ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? 1L : 0L;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            try {
                return Long.parseLong((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return j;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public String getString(String str, String str2) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return ZeusTransformUtils.instanceOf(obj, Boolean.class) ? ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue() ? "true" : "false" : ZeusTransformUtils.instanceOf(obj, Number.class) ? ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toString() : str2;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableArray getArray(String str, ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object obj = get(str);
        return ZeusTransformUtils.instanceOf(obj, ReadableArray.class) ? (ReadableArray) ZeusTransformUtils.preCheckCast(obj, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : readableArray2;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableMap getMap(String str, ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object obj = get(str);
        return ZeusTransformUtils.instanceOf(obj, ReadableMap.class) ? (ReadableMap) ZeusTransformUtils.preCheckCast(obj, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : readableMap2;
    }

    ArrayList<String> getKeys() {
        return new ArrayList<>(keySet());
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public JavaOnlyArray getArray(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, JavaOnlyArray.class)) {
            return (JavaOnlyArray) ZeusTransformUtils.preCheckCast(obj, JavaOnlyArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (obj == null) {
            return null;
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to " + JavaOnlyArray.class.getName() + ", key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public byte[] getByteArray(String str, byte[] bArr) {
        Object obj = get(str);
        return obj instanceof byte[] ? (byte[]) obj : bArr;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public byte[] getByteArray(String str) {
        Object obj = get(str);
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj == null) {
            return null;
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to " + byte[].class.getName() + ", key: " + str + ", value: " + obj);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public PiperData getPiperData(String str, PiperData piperData) {
        Object obj = get(str);
        return ZeusTransformUtils.instanceOf(obj, PiperData.class) ? (PiperData) ZeusTransformUtils.preCheckCast(obj, PiperData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : piperData;
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public PiperData getPiperData(String str) {
        Object obj = get(str);
        if (ZeusTransformUtils.instanceOf(obj, PiperData.class)) {
            return (PiperData) ZeusTransformUtils.preCheckCast(obj, PiperData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (obj == null) {
            return null;
        }
        throw new ClassCastException(obj.getClass().getName() + " cannot be cast to " + PiperData.class.getName() + ", key: " + str);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public a getDynamic(String str) {
        return c.a(this, str);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableType getType(String str) {
        Object obj = get(str);
        if (obj == null) {
            return ReadableType.Null;
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return ReadableType.Int;
        }
        if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            return ReadableType.Long;
        }
        if (ZeusTransformUtils.instanceOf(obj, Number.class) || ZeusTransformUtils.instanceOf(obj, Character.class)) {
            return ReadableType.Number;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return ReadableType.String;
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ReadableType.Boolean;
        }
        if (ZeusTransformUtils.instanceOf(obj, ReadableMap.class)) {
            return ReadableType.Map;
        }
        if (ZeusTransformUtils.instanceOf(obj, ReadableArray.class)) {
            return ReadableType.Array;
        }
        if (obj instanceof byte[]) {
            return ReadableType.ByteArray;
        }
        if (ZeusTransformUtils.instanceOf(obj, PiperData.class)) {
            return ReadableType.PiperData;
        }
        if (ZeusTransformUtils.instanceOf(obj, a.class)) {
            return ((a) ZeusTransformUtils.preCheckCast(obj, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getType();
        }
        throw new IllegalArgumentException("Invalid value " + obj.toString() + " for key " + str + "contained in JavaOnlyMap");
    }

    public int getTypeIndex(String str) {
        return getType(str).ordinal();
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ReadableMapKeySetIterator keySetIterator() {
        return new ReadableMapKeySetIterator() { // from class: com.lynx.react.bridge.JavaOnlyMap.1
            Iterator<String> a;

            {
                this.a = JavaOnlyMap.this.keySet().iterator();
            }

            @Override // com.lynx.react.bridge.ReadableMapKeySetIterator
            public boolean hasNextKey() {
                return this.a.hasNext();
            }

            @Override // com.lynx.react.bridge.ReadableMapKeySetIterator
            public String nextKey() {
                return (String) ZeusTransformUtils.preCheckCast(this.a.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        };
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putBoolean(String str, boolean z) {
        put(str, Boolean.valueOf(z));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putDouble(String str, double d) {
        put(str, Double.valueOf(d));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putInt(String str, int i) {
        put(str, Integer.valueOf(i));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putLong(String str, long j) {
        put(str, Long.valueOf(j));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putString(String str, String str2) {
        put(str, str2);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putNull(String str) {
        put(str, null);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putMap(String str, WritableMap writableMap) {
        put(str, (WritableMap) ZeusTransformUtils.wrapperContextForParams(writableMap, WritableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map, com.lynx.react.bridge.ReadableMap
    public int size() {
        return super.size();
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void merge(ReadableMap readableMap) {
        putAll((JavaOnlyMap) ZeusTransformUtils.preCheckCast((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), JavaOnlyMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putArray(String str, WritableArray writableArray) {
        put(str, (WritableArray) ZeusTransformUtils.wrapperContextForParams(writableArray, WritableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putByteArrayAsString(byte[] bArr, byte[] bArr2) {
        put(new String(bArr), new String(bArr2));
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putByteArray(String str, byte[] bArr) {
        put(str, bArr);
    }

    @Override // com.lynx.react.bridge.WritableMap
    public void putPiperData(String str, PiperData piperData) {
        put(str, piperData);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public HashMap<String, Object> toHashMap() {
        return new HashMap<>(this);
    }

    @Override // com.lynx.react.bridge.ReadableMap
    public ArrayMap<String, Object> toArrayMap() {
        ArrayMap<String, Object> arrayMap = new ArrayMap<>();
        arrayMap.putAll(this);
        return arrayMap;
    }

    private static JavaOnlyMap create() {
        return new JavaOnlyMap();
    }
}
