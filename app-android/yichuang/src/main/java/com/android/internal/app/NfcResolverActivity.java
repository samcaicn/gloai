package com.android.internal.app;

import android.R;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.nfc.Flags;
import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class NfcResolverActivity extends ResolverActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.app.ResolverActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        if (!Flags.enableNfcMainline()) {
            super_onCreate(savedInstanceState);
            finish();
            return;
        }
        Intent intent = getIntent();
        Intent target = (Intent) intent.getParcelableExtra("android.intent.extra.INTENT", Intent.class);
        ArrayList<ResolveInfo> rList = intent.getParcelableArrayListExtra("android.nfc.extra.RESOLVE_INFOS", ResolveInfo.class);
        CharSequence title = intent.getExtras().getCharSequence("android.intent.extra.TITLE", getResources().getText(R.string.config_defaultAccessibilityService));
        super.onCreate(savedInstanceState, target, title, null, rList, false);
    }
}
