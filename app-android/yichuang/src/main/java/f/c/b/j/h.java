package f.c.b.j;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alipay.android.app.IRemoteServiceCallback;
import f.c.b.j.e;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h extends IRemoteServiceCallback.Stub {
    public final /* synthetic */ e a;

    public h(e eVar) {
        this.a = eVar;
    }

    public boolean isHideLoadingScreen() {
        return false;
    }

    public void payEnd(boolean z, String str) {
    }

    public void startActivity(String str, String str2, int i, Bundle bundle) {
        Activity activity;
        e.a aVar;
        Activity activity2;
        Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            bundle.putInt("CallingPid", i);
            intent.putExtras(bundle);
        } catch (Exception unused) {
        }
        intent.setClassName(str, str2);
        activity = this.a.a;
        if (activity != null) {
            activity2 = this.a.a;
            activity2.startActivity(intent);
        }
        aVar = this.a.f814e;
        aVar.b();
    }
}
