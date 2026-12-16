package com.android.framework.protobuf;

@CheckReturnValue
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
final class NewInstanceSchemaLite implements NewInstanceSchema {
    @Override // com.android.framework.protobuf.NewInstanceSchema
    public Object newInstance(Object defaultInstance) {
        return ((GeneratedMessageLite) defaultInstance).newMutableInstance();
    }
}
