package android.net.connectivity.com.android.net.module.util;

import android.net.ProxyInfo;
import android.net.connectivity.com.android.net.module.util.IBpfMap;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Base64;
import android.util.Pair;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.function.BiFunction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BpfDump {
    private static final String BASE64_DELIMITER = ",";

    public static <K extends Struct, V extends Struct> String toBase64EncodedString(K key, V value) {
        byte[] keyBytes = key.writeToBytes();
        String keyBase64Str = Base64.encodeToString(keyBytes, 0).replace("\n", ProxyInfo.LOCAL_EXCL_LIST);
        byte[] valueBytes = value.writeToBytes();
        String valueBase64Str = Base64.encodeToString(valueBytes, 0).replace("\n", ProxyInfo.LOCAL_EXCL_LIST);
        return keyBase64Str + BASE64_DELIMITER + valueBase64Str;
    }

    private static <T extends Struct> T parseStruct(Class<T> structClass, String base64Str) {
        byte[] bytes = Base64.decode(base64Str, 0);
        ByteBuffer byteBuffer = ByteBuffer.wrap(bytes);
        byteBuffer.order(ByteOrder.nativeOrder());
        return (T) Struct.parse(structClass, byteBuffer);
    }

    public static <K extends Struct, V extends Struct> Pair<K, V> fromBase64EncodedString(Class<K> keyClass, Class<V> valueClass, String base64Str) {
        String[] keyValueStrs = base64Str.split(BASE64_DELIMITER);
        if (keyValueStrs.length != 2) {
            throw new IllegalArgumentException("Invalid base64Str (" + base64Str + "), base64Str must contain exactly one delimiter '" + BASE64_DELIMITER + "'");
        }
        return new Pair<>(parseStruct(keyClass, keyValueStrs[0]), parseStruct(valueClass, keyValueStrs[1]));
    }

    public static <K extends Struct, V extends Struct> void dumpRawMap(IBpfMap<K, V> map, final PrintWriter pw) {
        try {
            if (map == null) {
                pw.println("BPF map is null");
            } else if (map.isEmpty()) {
                pw.println("No entries");
            } else {
                map.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: android.net.connectivity.com.android.net.module.util.BpfDump$$ExternalSyntheticLambda0
                    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap.ThrowingBiConsumer
                    public final void accept(Object obj, Object obj2) {
                        pw.println(BpfDump.toBase64EncodedString((Struct) obj, (Struct) obj2));
                    }
                });
            }
        } catch (ErrnoException e) {
            pw.println("Map dump end with error: " + Os.strerror(e.errno));
        }
    }

    public static <K extends Struct, V extends Struct> void dumpMap(IBpfMap<K, V> map, PrintWriter pw, String mapName, BiFunction<K, V, String> entryToString) {
        dumpMap(map, pw, mapName, ProxyInfo.LOCAL_EXCL_LIST, entryToString);
    }

    public static <K extends Struct, V extends Struct> void dumpMap(IBpfMap<K, V> map, final PrintWriter pw, String mapName, String header, final BiFunction<K, V, String> entryToString) {
        pw.println(mapName + ":");
        if (!header.isEmpty()) {
            pw.println("  " + header);
        }
        try {
            map.forEach(new IBpfMap.ThrowingBiConsumer() { // from class: android.net.connectivity.com.android.net.module.util.BpfDump$$ExternalSyntheticLambda1
                @Override // android.net.connectivity.com.android.net.module.util.IBpfMap.ThrowingBiConsumer
                public final void accept(Object obj, Object obj2) {
                    BpfDump.lambda$dumpMap$1(pw, entryToString, (Struct) obj, (Struct) obj2);
                }
            });
        } catch (ErrnoException e) {
            pw.println("Map dump end with error: " + Os.strerror(e.errno));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$dumpMap$1(PrintWriter pw, BiFunction entryToString, Struct key, Struct value) throws ErrnoException {
        if (value != null) {
            pw.println("  " + ((String) entryToString.apply(key, value)));
        } else {
            pw.println("Entry is deleted while dumping, iterating from first entry");
        }
    }

    public static <K extends Struct, V extends Struct> void dumpMapStatus(IBpfMap<K, V> map, PrintWriter pw, String mapName, String path) {
        if (map != null) {
            pw.println(mapName + ": OK");
            return;
        }
        try {
            Os.access(path, OsConstants.R_OK);
            pw.println(mapName + ": NULL(map is pinned to " + path + ")");
        } catch (ErrnoException e) {
            pw.println(mapName + ": NULL(map is not pinned to " + path + ": " + Os.strerror(e.errno) + ")");
        }
    }
}
