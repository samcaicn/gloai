package com.gyf.immersionbar;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import f.n.a.g;
import f.n.a.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class SupportRequestManagerFragment extends Fragment {
    public i a;

    public g a(Object obj) {
        if (this.a == null) {
            this.a = new i(obj);
        }
        return this.a.b();
    }

    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        i iVar = this.a;
        if (iVar != null) {
            iVar.c(getResources().getConfiguration());
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        i iVar = this.a;
        if (iVar != null) {
            iVar.d(configuration);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        i iVar = this.a;
        if (iVar != null) {
            iVar.e();
            this.a = null;
        }
    }

    public void onResume() {
        super.onResume();
        i iVar = this.a;
        if (iVar != null) {
            iVar.f();
        }
    }
}
