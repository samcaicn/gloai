package androidx.sqlite.db;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SimpleSQLiteQuery implements SupportSQLiteQuery {
    private final Object[] mBindArgs;
    private final String mQuery;

    public SimpleSQLiteQuery(String str, Object[] objArr) {
        this.mQuery = str;
        this.mBindArgs = objArr;
    }

    public SimpleSQLiteQuery(String str) {
        this(str, null);
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public String getSql() {
        return this.mQuery;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public void bindTo(SupportSQLiteProgram supportSQLiteProgram) {
        bind((SupportSQLiteProgram) ZeusTransformUtils.wrapperContextForParams(supportSQLiteProgram, SupportSQLiteProgram.class, "com.byted.broadcast.lite"), this.mBindArgs);
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public int getArgCount() {
        Object[] objArr = this.mBindArgs;
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    public static void bind(SupportSQLiteProgram supportSQLiteProgram, Object[] objArr) {
        SupportSQLiteProgram supportSQLiteProgram2 = (SupportSQLiteProgram) ZeusTransformUtils.wrapperContextForParams(supportSQLiteProgram, SupportSQLiteProgram.class, "com.byted.broadcast.lite");
        if (objArr == null) {
            return;
        }
        int length = objArr.length;
        int i = 0;
        while (i < length) {
            Object obj = objArr[i];
            i++;
            bind(supportSQLiteProgram2, i, obj);
        }
    }

    private static void bind(SupportSQLiteProgram supportSQLiteProgram, int i, Object obj) {
        SupportSQLiteProgram supportSQLiteProgram2 = (SupportSQLiteProgram) ZeusTransformUtils.wrapperContextForParams(supportSQLiteProgram, SupportSQLiteProgram.class, "com.byted.broadcast.lite");
        if (obj == null) {
            supportSQLiteProgram2.bindNull(i);
            return;
        }
        if (obj instanceof byte[]) {
            supportSQLiteProgram2.bindBlob(i, (byte[]) obj);
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Float.class)) {
            supportSQLiteProgram2.bindDouble(i, ((Float) ZeusTransformUtils.preCheckCast(obj, Float.class, "com.byted.broadcast.lite")).floatValue());
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Double.class)) {
            supportSQLiteProgram2.bindDouble(i, ((Double) ZeusTransformUtils.preCheckCast(obj, Double.class, "com.byted.broadcast.lite")).doubleValue());
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
            supportSQLiteProgram2.bindLong(i, ((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")).longValue());
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            supportSQLiteProgram2.bindLong(i, ((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite")).intValue());
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Short.class)) {
            supportSQLiteProgram2.bindLong(i, ((Short) ZeusTransformUtils.preCheckCast(obj, Short.class, "com.byted.broadcast.lite")).shortValue());
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Byte.class)) {
            supportSQLiteProgram2.bindLong(i, ((Byte) ZeusTransformUtils.preCheckCast(obj, Byte.class, "com.byted.broadcast.lite")).byteValue());
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            supportSQLiteProgram2.bindString(i, (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            supportSQLiteProgram2.bindLong(i, ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 1L : 0L);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }
}
