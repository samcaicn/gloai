package com.bytedance.android.livesdkapi.depend.model.broadcast;

import com.bytedance.android.livesdkapi.depend.model.Sticker;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveParamsListener {
    int addComposerNodes(String[] strArr);

    int addComposerNodesWithExtra(String[] strArr, String[] strArr2);

    void changeBottomIconShowing(boolean z);

    void changeTouchStickerState(boolean z);

    void filterItemClick(int i);

    @Deprecated
    String getLiveFilter();

    void onCloseButtonClick();

    void onReverseCamera(int i);

    void onReverseMirror();

    void onShowBackground(boolean z, String str, int i);

    void onStickerCancel(Sticker sticker, String str);

    void onStickerChosen(Sticker sticker, String str);

    void onStickerViewDismiss(String str);

    void onStickerViewShow(String str);

    void onViewCreated();

    int removeComposerNodes(String[] strArr);

    int setComposerMode(int i, int i2);

    int setComposerNodes(String[] strArr);

    int setComposerNodesWithExtra(String[] strArr, String[] strArr2);

    int setComposerResourcePath(String str);

    int updateComposerNode(String str, String str2, float f);
}
