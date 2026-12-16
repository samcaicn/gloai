package com.motion.core.xmp.properties;

import com.motion.core.xmp.options.PropertyOptions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface XMPPropertyInfo extends XMPProperty {
    String getNamespace();

    @Override // com.motion.core.xmp.properties.XMPProperty
    PropertyOptions getOptions();

    String getPath();

    @Override // com.motion.core.xmp.properties.XMPProperty
    String getValue();
}
