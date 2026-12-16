package com.android.i18n.phonenumbers.metadata.source;

import com.android.i18n.phonenumbers.metadata.source.MetadataContainer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_69_039.dex */
public interface MetadataBootstrappingGuard<T extends MetadataContainer> {
    T getOrBootstrap(String str);
}
