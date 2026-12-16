package com.bytedance.vmsdk.jsbridge.utils;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JavaOnlyArray extends ArrayList<Object> implements ReadableArray, WritableArray {
    private static final String TAG = "JavaOnlyArray";

    public static JavaOnlyArray from(List list) {
        return new JavaOnlyArray((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static JavaOnlyArray of(Object... objArr) {
        return new JavaOnlyArray(Arrays.asList(objArr));
    }

    public static JavaOnlyArray deepClone(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray2.size();
        for (int i = 0; i < size; i++) {
            switch (AnonymousClass1.a[readableArray2.getType(i).ordinal()]) {
                case 1:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray2.getBoolean(i));
                    break;
                case 3:
                    javaOnlyArray.pushInt(readableArray2.getInt(i));
                    break;
                case 4:
                    javaOnlyArray.pushLong(readableArray2.getLong(i));
                    break;
                case 5:
                    javaOnlyArray.pushDouble(readableArray2.getDouble(i));
                    break;
                case 6:
                    javaOnlyArray.pushString(readableArray2.getString(i));
                    break;
                case 7:
                    javaOnlyArray.pushMap(JavaOnlyMap.deepClone(readableArray2.getMap(i)));
                    break;
                case 8:
                    javaOnlyArray.pushArray(deepClone(readableArray2.getArray(i)));
                    break;
                case 9:
                    javaOnlyArray.pushByteArray((byte[]) readableArray2.getByteArray(i).clone());
                    break;
            }
        }
        return javaOnlyArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ReadableType.Int.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ReadableType.Long.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ReadableType.Number.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ReadableType.String.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ReadableType.Map.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ReadableType.Array.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[ReadableType.ByteArray.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public JavaOnlyArray(List list) {
        super((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public JavaOnlyArray() {
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List, com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public int size() {
        return super.size();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public boolean isNull(int i) {
        return get(i) == null;
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public double getDouble(int i) {
        return ((Number) ZeusTransformUtils.preCheckCast(get(i), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).doubleValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public byte getByte(int i) {
        return ((Number) ZeusTransformUtils.preCheckCast(get(i), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).byteValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public short getShort(int i) {
        return ((Number) ZeusTransformUtils.preCheckCast(get(i), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).shortValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public long getLong(int i) {
        return ((Number) ZeusTransformUtils.preCheckCast(get(i), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public char getChar(int i) {
        return (char) ((Number) ZeusTransformUtils.preCheckCast(get(i), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).shortValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public int getInt(int i) {
        return ((Number) ZeusTransformUtils.preCheckCast(get(i), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public String getString(int i) {
        return (String) ZeusTransformUtils.preCheckCast(get(i), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public JavaOnlyArray getArray(int i) {
        return (JavaOnlyArray) ZeusTransformUtils.preCheckCast(get(i), JavaOnlyArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public boolean getBoolean(int i) {
        return ((Boolean) ZeusTransformUtils.preCheckCast(get(i), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public JavaOnlyMap getMap(int i) {
        return (JavaOnlyMap) ZeusTransformUtils.preCheckCast(get(i), JavaOnlyMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public byte[] getByteArray(int i) {
        return (byte[]) get(i);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public b getDynamic(int i) {
        return c.a(this, i);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public ReadableType getType(int i) {
        Object obj = get(i);
        if (obj == null) {
            return ReadableType.Null;
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            return ReadableType.Boolean;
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
        if (ZeusTransformUtils.instanceOf(obj, ReadableArray.class)) {
            return ReadableType.Array;
        }
        if (ZeusTransformUtils.instanceOf(obj, ReadableMap.class)) {
            return ReadableType.Map;
        }
        if (obj instanceof byte[]) {
            return ReadableType.ByteArray;
        }
        return null;
    }

    public int getTypeIndex(int i) {
        return getType(i).ordinal();
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushBoolean(boolean z) {
        add(Boolean.valueOf(z));
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushDouble(double d) {
        add(Double.valueOf(d));
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushInt(int i) {
        add(Integer.valueOf(i));
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushLong(long j) {
        add(Long.valueOf(j));
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushString(String str) {
        add(str);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushArray(WritableArray writableArray) {
        add((WritableArray) ZeusTransformUtils.wrapperContextForParams(writableArray, WritableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushMap(WritableMap writableMap) {
        add((WritableMap) ZeusTransformUtils.wrapperContextForParams(writableMap, WritableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushNull() {
        add(null);
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.WritableArray
    public void pushByteArray(byte[] bArr) {
        add(bArr);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        super.clear();
    }

    public JSONArray toJSONArray() {
        JSONArray jSONArray = new JSONArray();
        int size = size();
        for (int i = 0; i < size; i++) {
            Object obj = get(i);
            try {
                if (getType(i) == ReadableType.Map) {
                    jSONArray.put(((JavaOnlyMap) ZeusTransformUtils.preCheckCast(obj, JavaOnlyMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toJSONObject());
                } else if (getType(i) == ReadableType.Array) {
                    jSONArray.put(((JavaOnlyArray) ZeusTransformUtils.preCheckCast(obj, JavaOnlyArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toJSONArray());
                } else {
                    jSONArray.put(obj);
                }
            } catch (Exception e) {
                Log.e(TAG, e.toString());
            }
        }
        return jSONArray;
    }

    @Override // com.bytedance.vmsdk.jsbridge.utils.ReadableArray
    public ArrayList<Object> toArrayList() {
        return new ArrayList<>(this);
    }

    public Object getAt(int i) {
        return get(i);
    }

    private static JavaOnlyArray create() {
        return new JavaOnlyArray();
    }
}
