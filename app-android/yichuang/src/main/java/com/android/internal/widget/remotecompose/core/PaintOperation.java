package com.android.internal.widget.remotecompose.core;

import com.android.internal.widget.remotecompose.core.RemoteContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public abstract class PaintOperation implements Operation {
    public abstract void paint(PaintContext paintContext);

    @Override // com.android.internal.widget.remotecompose.core.Operation
    public void apply(RemoteContext context) {
        if (context.getMode() == RemoteContext.ContextMode.PAINT && context.getPaintContext() != null) {
            paint(context.getPaintContext());
        }
    }

    @Override // com.android.internal.widget.remotecompose.core.Operation
    public String deepToString(String indent) {
        return indent + toString();
    }
}
