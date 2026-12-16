package android.service.quickaccesswallet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface GetWalletCardsCallback {
    void onFailure(GetWalletCardsError getWalletCardsError);

    void onSuccess(GetWalletCardsResponse getWalletCardsResponse);
}
