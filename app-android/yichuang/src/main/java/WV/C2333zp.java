package WV;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentManager$LaunchedFragmentInfo;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2333zp {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0301Lp b;

    public /* synthetic */ C2333zp(C0301Lp c0301Lp, int i) {
        this.a = i;
        this.b = c0301Lp;
    }

    public final void a(Object obj) {
        int i;
        switch (this.a) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    if (((Boolean) arrayList.get(i2)).booleanValue()) {
                        i = 0;
                    } else {
                        i = -1;
                    }
                    iArr[i2] = i;
                }
                C0301Lp c0301Lp = this.b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) c0301Lp.F.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    return;
                }
                C0508Tp c0508Tp = c0301Lp.c;
                String str = fragmentManager$LaunchedFragmentInfo.a;
                if (c0508Tp.c(str) == null) {
                    AbstractC2269yp.a("Permission request result delivered for unknown Fragment ", str, "FragmentManager");
                    return;
                }
                return;
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                C0301Lp c0301Lp2 = this.b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) c0301Lp2.F.pollLast();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    return;
                }
                C0508Tp c0508Tp2 = c0301Lp2.c;
                String str2 = fragmentManager$LaunchedFragmentInfo2.a;
                AbstractComponentCallbacksC1117gp c = c0508Tp2.c(str2);
                if (c == null) {
                    AbstractC2269yp.a("Activity result delivered for unknown Fragment ", str2, "FragmentManager");
                    return;
                } else {
                    c.s(fragmentManager$LaunchedFragmentInfo2.b, activityResult.a, activityResult.b);
                    return;
                }
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                C0301Lp c0301Lp3 = this.b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) c0301Lp3.F.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    return;
                }
                C0508Tp c0508Tp3 = c0301Lp3.c;
                String str3 = fragmentManager$LaunchedFragmentInfo3.a;
                AbstractComponentCallbacksC1117gp c2 = c0508Tp3.c(str3);
                if (c2 == null) {
                    AbstractC2269yp.a("Intent Sender result delivered for unknown Fragment ", str3, "FragmentManager");
                    return;
                } else {
                    c2.s(fragmentManager$LaunchedFragmentInfo3.b, activityResult2.a, activityResult2.b);
                    return;
                }
        }
    }
}
