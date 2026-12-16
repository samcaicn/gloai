package com.android.internal.app;

import android.content.Intent;
import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IChooserActivityWrapper {
    default ViewGroup getCreateContentPreviewView(ViewGroup parent) {
        return null;
    }

    default void hideStickyContentPreview() {
    }

    default Object getNearbySharingTarget(Intent originalIntent) {
        return null;
    }

    default boolean shouldNearbyShareBeFirstInRankedRow() {
        return false;
    }
}
