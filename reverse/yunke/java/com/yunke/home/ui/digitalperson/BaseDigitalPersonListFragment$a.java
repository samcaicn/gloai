package com.yunke.home.ui.digitalperson;
public final class BaseDigitalPersonListFragment$a extends android.content.BroadcastReceiver {
    public final synthetic com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment a;

    public BaseDigitalPersonListFragment$a(com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "intent");
        if ((p4.getAction() != null) && (p4.getExtras() != null)) {
            try {
                int v3_8 = p4.getExtras();
            } catch (com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment v2_2) {
                timber.log.Timber.a.s(v2_2);
                return;
            }
            if (v3_8 != 0) {
                int v3_2 = ((com.yunke.api.home.model.HBXData) v3_8.getParcelable("data"));
                if (v3_2 != 0) {
                    int v3_5;
                    String v0_1 = new StringBuilder();
                    v0_1.append("onReceive：");
                    v0_1.append(v3_2);
                    Object[] v1_2 = new Object[0];
                    timber.log.Timber.a.a(v0_1.toString(), v1_2);
                    this.a.e0();
                    com.yunke.home.ui.digitalperson.BaseDigitalPersonListFragment v2_1 = this.a;
                    int v3_4 = v3_2.getContent();
                    if (v3_4 == 0) {
                        v3_5 = 0;
                    } else {
                        v3_5 = v3_4.getScript_id();
                    }
                    v2_1.a0(v3_5);
                } else {
                }
            }
        }
        return;
    }
}
