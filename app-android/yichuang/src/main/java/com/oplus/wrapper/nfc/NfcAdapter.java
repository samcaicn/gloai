package com.oplus.wrapper.nfc;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NfcAdapter {
    private final android.nfc.NfcAdapter mNfcAdapter;

    public NfcAdapter(Context context) {
        this.mNfcAdapter = android.nfc.NfcAdapter.getNfcAdapter(context);
    }

    public android.nfc.NfcAdapter getNfcAdapter() {
        return this.mNfcAdapter;
    }

    public boolean disable(boolean persist) {
        return this.mNfcAdapter.disable(persist);
    }

    public boolean enable() {
        return this.mNfcAdapter.enable();
    }

    public boolean isEnabled() {
        return this.mNfcAdapter.isEnabled();
    }

    public int getAdapterState() {
        return this.mNfcAdapter.getAdapterState();
    }
}
