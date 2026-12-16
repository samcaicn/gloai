package com.oplus.wrapper.app.contentsuggestions;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class ContentSelection {
    private final android.app.contentsuggestions.ContentSelection mContentSelection;

    public ContentSelection(String selectionId, Bundle extras) {
        this.mContentSelection = new android.app.contentsuggestions.ContentSelection(selectionId, extras);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ContentSelection(android.app.contentsuggestions.ContentSelection contentSelection) {
        this.mContentSelection = contentSelection;
    }

    public String getId() {
        return this.mContentSelection.getId();
    }

    public Bundle getExtras() {
        return this.mContentSelection.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public android.app.contentsuggestions.ContentSelection getContentSelection() {
        return this.mContentSelection;
    }
}
