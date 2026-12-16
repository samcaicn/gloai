package com.bytedance.android.livesdk.schema.interfaces;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.livesdk.schema.interfaces.BaseSchemaModel;

/* compiled from: IHandlerWithCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface a<T extends BaseSchemaModel> extends d<T> {
    boolean a(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener);
}
