package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* compiled from: ISchemaHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface d<T extends BaseSchemaModel> {
    boolean canHandle(Uri uri);

    boolean handle(Context context, Uri uri, T t);
}
