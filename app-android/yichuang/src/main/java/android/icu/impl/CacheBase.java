package android.icu.impl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class CacheBase<K, V, D> {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract V createInstance(K k, D d);

    public abstract V getInstance(K k, D d);
}
