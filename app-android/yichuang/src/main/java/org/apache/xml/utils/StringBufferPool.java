package org.apache.xml.utils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class StringBufferPool {
    private static ObjectPool m_stringBufPool = new ObjectPool(FastStringBuffer.class);

    public static synchronized FastStringBuffer get() {
        FastStringBuffer fastStringBuffer;
        synchronized (StringBufferPool.class) {
            fastStringBuffer = (FastStringBuffer) m_stringBufPool.getInstance();
        }
        return fastStringBuffer;
    }

    public static synchronized void free(FastStringBuffer sb) {
        synchronized (StringBufferPool.class) {
            sb.setLength(0);
            m_stringBufPool.freeInstance(sb);
        }
    }
}
